package com.project.healthconnect.data.health.data.mapper

import androidx.health.connect.client.records.ExerciseSessionRecord
import com.project.healthconnect.data.health.domain.model.ExerciseType

internal fun Int.toExerciseType(): ExerciseType = when (this) {
    ExerciseSessionRecord.EXERCISE_TYPE_RUNNING,
    ExerciseSessionRecord.EXERCISE_TYPE_RUNNING_TREADMILL -> ExerciseType.RUNNING

    ExerciseSessionRecord.EXERCISE_TYPE_BIKING,
    ExerciseSessionRecord.EXERCISE_TYPE_BIKING_STATIONARY -> ExerciseType.CYCLING

    ExerciseSessionRecord.EXERCISE_TYPE_SWIMMING_POOL,
    ExerciseSessionRecord.EXERCISE_TYPE_SWIMMING_OPEN_WATER -> ExerciseType.SWIMMING

    ExerciseSessionRecord.EXERCISE_TYPE_WALKING -> ExerciseType.WALKING

    ExerciseSessionRecord.EXERCISE_TYPE_HIKING -> ExerciseType.HIKING

    ExerciseSessionRecord.EXERCISE_TYPE_STRENGTH_TRAINING,
    ExerciseSessionRecord.EXERCISE_TYPE_WEIGHTLIFTING -> ExerciseType.STRENGTH_TRAINING

    else -> ExerciseType.OTHER
}
