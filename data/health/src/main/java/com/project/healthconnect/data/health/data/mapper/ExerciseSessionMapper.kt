package com.project.healthconnect.data.health.data.mapper

import androidx.health.connect.client.records.ExerciseSessionRecord
import com.project.healthconnect.data.health.domain.model.HealthActivity
import com.project.healthconnect.data.health.domain.model.HeartRateSample

internal fun ExerciseSessionRecord.toDomain(
    heartRateSamples: List<HeartRateSample> = emptyList()
): HealthActivity = HealthActivity(
    id = metadata.id,
    startTime = startTime,
    endTime = endTime,
    exerciseType = exerciseType.toExerciseType(),
    title = title,
    heartRateSamples = heartRateSamples,
    steps = null,
    distanceMeters = null,
    totalCaloriesBurned = null,
    activeCaloriesBurned = null,
    elevationGainedMeters = null,
    swimmingStrokes = null,
    avgPedalingCadenceRpm = null,
    floorsClimbed = null,
    avgSpeedMps = null,
    sources = listOf(metadata.dataOrigin.packageName)
)
