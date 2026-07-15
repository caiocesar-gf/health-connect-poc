package com.project.healthconnect.ui

import com.project.healthconnect.data.health.domain.model.HealthSnapshot
import com.project.healthconnect.data.health.manager.MatchmakingState

sealed class HealthUiState {
    object Idle : HealthUiState()
    object Loading : HealthUiState()
    object Unavailable : HealthUiState()
    object PermissionsNeeded : HealthUiState()
    data class Ready(val snapshot: HealthSnapshot, val matchmaking: MatchmakingState) : HealthUiState()
    data class Error(val message: String) : HealthUiState()
}
