package com.project.healthconnect.data.health.domain.usecase

import com.project.healthconnect.data.health.domain.model.AggregateSummary
import com.project.healthconnect.data.health.domain.repository.HealthRepository
import java.time.Instant

class AggregateSummaryUseCase(private val repository: HealthRepository) {

    suspend operator fun invoke(start: Instant, end: Instant): AggregateSummary =
        repository.aggregateSummary(start, end)
}
