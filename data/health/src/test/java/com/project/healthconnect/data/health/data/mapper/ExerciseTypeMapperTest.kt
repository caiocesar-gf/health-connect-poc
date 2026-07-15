package com.project.healthconnect.data.health.data.mapper

import androidx.health.connect.client.records.ExerciseSessionRecord
import com.project.healthconnect.data.health.domain.model.ExerciseType
import org.junit.Assert.assertEquals
import org.junit.Test

class ExerciseTypeMapperTest {

    @Test
    fun `running maps to RUNNING`() {
        assertEquals(ExerciseType.RUNNING, ExerciseSessionRecord.EXERCISE_TYPE_RUNNING.toExerciseType())
    }

    @Test
    fun `treadmill maps to RUNNING`() {
        assertEquals(ExerciseType.RUNNING, ExerciseSessionRecord.EXERCISE_TYPE_RUNNING_TREADMILL.toExerciseType())
    }

    @Test
    fun `biking maps to CYCLING`() {
        assertEquals(ExerciseType.CYCLING, ExerciseSessionRecord.EXERCISE_TYPE_BIKING.toExerciseType())
    }

    @Test
    fun `stationary bike maps to CYCLING`() {
        assertEquals(ExerciseType.CYCLING, ExerciseSessionRecord.EXERCISE_TYPE_BIKING_STATIONARY.toExerciseType())
    }

    @Test
    fun `pool swimming maps to SWIMMING`() {
        assertEquals(ExerciseType.SWIMMING, ExerciseSessionRecord.EXERCISE_TYPE_SWIMMING_POOL.toExerciseType())
    }

    @Test
    fun `open water swimming maps to SWIMMING`() {
        assertEquals(ExerciseType.SWIMMING, ExerciseSessionRecord.EXERCISE_TYPE_SWIMMING_OPEN_WATER.toExerciseType())
    }

    @Test
    fun `walking maps to WALKING`() {
        assertEquals(ExerciseType.WALKING, ExerciseSessionRecord.EXERCISE_TYPE_WALKING.toExerciseType())
    }

    @Test
    fun `hiking maps to HIKING`() {
        assertEquals(ExerciseType.HIKING, ExerciseSessionRecord.EXERCISE_TYPE_HIKING.toExerciseType())
    }

    @Test
    fun `strength training maps to STRENGTH_TRAINING`() {
        assertEquals(ExerciseType.STRENGTH_TRAINING, ExerciseSessionRecord.EXERCISE_TYPE_STRENGTH_TRAINING.toExerciseType())
    }

    @Test
    fun `unknown type maps to OTHER`() {
        assertEquals(ExerciseType.OTHER, 9999.toExerciseType())
    }
}
