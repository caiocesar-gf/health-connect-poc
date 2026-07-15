package com.project.healthconnect.data.health.domain.usecase

import com.project.healthconnect.data.health.domain.model.HealthActivity
import com.project.healthconnect.data.health.domain.model.HealthMetric
import com.project.healthconnect.data.health.domain.repository.HealthRepository
import java.time.Instant

data class HealthData(
    val activities: List<HealthActivity>,
    val sleepMetrics: List<HealthMetric>,
    val bodyMetrics: List<HealthMetric>
)

class ReadHealthDataUseCase(private val repository: HealthRepository) {

    suspend operator fun invoke(start: Instant, end: Instant): HealthData = HealthData(
        activities = repository.readExerciseSessions(start, end),
        sleepMetrics = repository.readSleepSessions(start, end),
        bodyMetrics = repository.readBodyMetrics(start, end)
    )
}
