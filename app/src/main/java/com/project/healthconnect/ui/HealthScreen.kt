package com.project.healthconnect.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.project.healthconnect.data.health.domain.model.HealthActivity
import com.project.healthconnect.data.health.domain.model.HealthMetric
import com.project.healthconnect.data.health.domain.model.HealthSnapshot
import com.project.healthconnect.data.health.domain.model.MetricType
import com.project.healthconnect.data.health.manager.MatchmakingState
import java.time.ZoneId
import java.time.format.DateTimeFormatter

private val dateFmt = DateTimeFormatter.ofPattern("dd/MM HH:mm").withZone(ZoneId.systemDefault())

@Composable
fun HealthScreen(
    state: HealthUiState,
    onLoad: () -> Unit,
    onRequestPermissions: () -> Unit,
    modifier: Modifier = Modifier
) {
    LaunchedEffect(Unit) { onLoad() }

    when (state) {
        is HealthUiState.Idle,
        is HealthUiState.Loading -> {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        is HealthUiState.Unavailable -> {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Health Connect not available on this device.")
            }
        }

        is HealthUiState.PermissionsNeeded -> {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Health Connect permissions required.")
                    Spacer(Modifier.height(16.dp))
                    Button(onClick = onRequestPermissions) {
                        Text("Grant Permissions")
                    }
                }
            }
        }

        is HealthUiState.Error -> {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Error: ${state.message}", color = MaterialTheme.colorScheme.error)
            }
        }

        is HealthUiState.Ready -> {
            val s = state.snapshot
            val hasData = s.activities.isNotEmpty() || s.metrics.isNotEmpty() ||
                s.aggregate.totalSteps != null || s.linkedSources.isNotEmpty()
            if (hasData) {
                SnapshotContent(s, state.matchmaking)
            } else {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(24.dp)) {
                        Text("No data found in the last 30 days.")
                        Spacer(Modifier.height(8.dp))
                        Text(
                            "Make sure Garmin Connect is synced with Health Connect.",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SnapshotContent(snapshot: HealthSnapshot, matchmaking: MatchmakingState) {
    val bodyMetrics = snapshot.metrics.filter { it.type != MetricType.SLEEP_DURATION }
    val sleepMetrics = snapshot.metrics.filter { it.type == MetricType.SLEEP_DURATION }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        item { Spacer(Modifier.height(16.dp)) }

        item { SectionHeader("Sources") }
        if (snapshot.linkedSources.isEmpty()) {
            item { DataRow("No sources linked yet") }
        } else {
            items(snapshot.linkedSources) { src ->
                DataRow(src.packageName)
            }
        }
        item {
            val mmLabel = if (matchmaking is MatchmakingState.Available) "Available" else "Unavailable (connect manually in HC app)"
            DataRow("Matchmaking: $mmLabel")
        }

        item { SectionHeader("Last 30 days — Aggregate") }
        item {
            val agg = snapshot.aggregate
            Column {
                agg.totalSteps?.let { DataRow("Steps", "$it") }
                agg.totalDistanceMeters?.let { DataRow("Distance", "${"%.1f".format(it / 1000.0)} km") }
                agg.totalCaloriesBurned?.let { DataRow("Total calories", "${"%.0f".format(it)} kcal") }
                agg.totalActiveCaloriesBurned?.let { DataRow("Active calories", "${"%.0f".format(it)} kcal") }
            }
        }

        if (bodyMetrics.isNotEmpty()) {
            item { SectionHeader("Body Metrics") }
            items(bodyMetrics) { MetricRow(it) }
        }

        if (snapshot.activities.isNotEmpty()) {
            item { SectionHeader("Activities (${snapshot.activities.size})") }
            items(snapshot.activities) { ActivityRow(it) }
        }

        if (sleepMetrics.isNotEmpty()) {
            item { SectionHeader("Sleep (${sleepMetrics.size} sessions)") }
            items(sleepMetrics) { SleepRow(it) }
        }

        item { Spacer(Modifier.height(32.dp)) }
    }
}

@Composable
private fun SectionHeader(title: String) {
    Column {
        Spacer(Modifier.height(12.dp))
        Text(title, style = MaterialTheme.typography.titleSmall)
        HorizontalDivider(Modifier.padding(vertical = 4.dp))
    }
}

@Composable
private fun DataRow(label: String, value: String = "") {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, style = MaterialTheme.typography.bodyMedium)
        if (value.isNotEmpty()) Text(value, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
private fun MetricRow(metric: HealthMetric) {
    val label = when (metric.type) {
        MetricType.WEIGHT_KG -> "Weight"
        MetricType.HEIGHT_M -> "Height"
        MetricType.BODY_FAT_PERCENTAGE -> "Body fat"
        MetricType.SLEEP_DURATION -> "Sleep"
    }
    val value = "${"%.1f".format(metric.value)} ${metric.unit}"
    DataRow("$label  ${dateFmt.format(metric.startTime)}", value)
}

@Composable
private fun ActivityRow(activity: HealthActivity) {
    val durationMin = java.time.Duration.between(activity.startTime, activity.endTime).toMinutes()
    val avgHr = activity.heartRateSamples
        .takeIf { it.isNotEmpty() }
        ?.map { it.beatsPerMinute }
        ?.average()
        ?.let { " · ${"%.0f".format(it)} bpm" }
        ?: ""
    DataRow(
        "${activity.exerciseType.name.lowercase().replaceFirstChar { it.uppercase() }}  ${dateFmt.format(activity.startTime)}",
        "${durationMin}min$avgHr"
    )
}

@Composable
private fun SleepRow(metric: HealthMetric) {
    val h = (metric.value / 60).toInt()
    val m = (metric.value % 60).toInt()
    DataRow(dateFmt.format(metric.startTime), "${h}h ${m}m")
}
