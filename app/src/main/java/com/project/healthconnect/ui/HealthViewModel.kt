package com.project.healthconnect.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.project.healthconnect.data.health.domain.model.HealthSnapshot
import com.project.healthconnect.data.health.domain.model.MetricType
import com.project.healthconnect.data.health.domain.usecase.BuildHealthSnapshotUseCase
import com.project.healthconnect.data.health.manager.HealthConnectManager
import com.project.healthconnect.data.health.manager.MatchmakingState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.temporal.ChronoUnit

class HealthViewModel(
    private val manager: HealthConnectManager,
    private val buildSnapshot: BuildHealthSnapshotUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<HealthUiState>(HealthUiState.Idle)
    val state: StateFlow<HealthUiState> = _state.asStateFlow()

    fun load() {
        if (!manager.isAvailable()) {
            Log.w("HealthSnapshot", "Health Connect not available")
            _state.value = HealthUiState.Unavailable
            return
        }
        viewModelScope.launch {
            _state.value = HealthUiState.Loading
            runCatching {
                val end = Instant.now()
                val start = end.minus(30, ChronoUnit.DAYS)
                Log.d("HealthSnapshot", "reading data $start → $end")
                buildSnapshot(start, end)
            }.onSuccess { snapshot ->
                Log.d("HealthSnapshot", snapshotToJson(snapshot))
                _state.value = HealthUiState.Ready(snapshot, manager.getMatchmakingState())
            }.onFailure { e ->
                Log.e("HealthSnapshot", "load failed: ${e::class.simpleName} — ${e.message}", e)
                _state.value = if (e is SecurityException) {
                    HealthUiState.PermissionsNeeded
                } else {
                    HealthUiState.Error(e.message ?: e::class.simpleName ?: "Unknown error")
                }
            }
        }
    }

    fun onPermissionsResult(granted: Set<String>) {
        Log.d("HealthSnapshot", "onPermissionsResult granted=${granted.size} permissions")
        load()
    }

    private fun snapshotToJson(s: HealthSnapshot): String {
        val weight = s.metrics.lastOrNull { it.type == MetricType.WEIGHT_KG }
        val height = s.metrics.lastOrNull { it.type == MetricType.HEIGHT_M }
        val bodyFat = s.metrics.lastOrNull { it.type == MetricType.BODY_FAT_PERCENTAGE }
        val agg = s.aggregate
        return buildString {
            appendLine("{")
            appendLine("  \"platform\": \"android\",")
            appendLine("  \"source\": \"health_connect\",")
            appendLine("  \"captured_at\": \"${s.generatedAt}\",")
            appendLine("  \"period\": { \"start\": \"${s.periodStart}\", \"end\": \"${s.periodEnd}\" },")
            appendLine("  \"profile\": {")
            weight?.let { appendLine("    \"weight_kg\": ${it.value},") }
            height?.let { appendLine("    \"height_m\": ${it.value},") }
            bodyFat?.let { appendLine("    \"body_fat_pct\": ${it.value}") }
            appendLine("  },")
            appendLine("  \"aggregate\": {")
            agg.totalSteps?.let { appendLine("    \"steps\": $it,") }
            agg.totalDistanceMeters?.let { appendLine("    \"distance_km\": ${"%.2f".format(it / 1000.0)},") }
            agg.totalCaloriesBurned?.let { appendLine("    \"calories_kcal\": ${"%.0f".format(it)}") }
            appendLine("  },")
            appendLine("  \"activities_count\": ${s.activities.size},")
            appendLine("  \"sleep_sessions_count\": ${s.metrics.count { it.type == MetricType.SLEEP_DURATION }},")
            append("  \"linked_sources\": [${s.linkedSources.joinToString { "\"${it.packageName}\"" }}]")
            append("\n}")
        }
    }
}
