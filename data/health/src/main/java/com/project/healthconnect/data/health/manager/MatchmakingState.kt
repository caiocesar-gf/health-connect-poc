package com.project.healthconnect.data.health.manager

sealed class MatchmakingState {
    object Available : MatchmakingState()
    /** Fallback: user must connect sources manually in the Health Connect app. */
    object Unavailable : MatchmakingState()
}
