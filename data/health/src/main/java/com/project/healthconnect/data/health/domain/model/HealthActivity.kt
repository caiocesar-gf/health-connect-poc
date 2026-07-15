package com.project.healthconnect.data.health.domain.model

import java.time.Instant

data class HealthActivity(
    val id: String,
    val startTime: Instant,
    val endTime: Instant,
    val exerciseType: ExerciseType,
    val title: String?,
    val heartRateSamples: List<HeartRateSample>,
    val steps: Long?,
    val distanceMeters: Double?,
    val totalCaloriesBurned: Double?,
    val activeCaloriesBurned: Double?,
    val elevationGainedMeters: Double?,
    val swimmingStrokes: Long?,
    val avgPedalingCadenceRpm: Double?,
    val floorsClimbed: Double?,
    val avgSpeedMps: Double?,
    /** Package names of apps that wrote data for this session. */
    val sources: List<String>
)
