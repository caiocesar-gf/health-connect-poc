package com.project.healthconnect.data.health.domain.usecase

import com.project.healthconnect.data.health.domain.model.HealthSnapshot
import java.time.Instant

class BuildHealthSnapshotUseCase(
    private val readHealthData: ReadHealthDataUseCase,
    private val aggregateSummary: AggregateSummaryUseCase,
    private val discoverSources: DiscoverSourcesUseCase
) {

    suspend operator fun invoke(start: Instant, end: Instant): HealthSnapshot {
        val data = readHealthData(start, end)
        return HealthSnapshot(
            generatedAt = Instant.now(),
            periodStart = start,
            periodEnd = end,
            activities = data.activities,
            metrics = data.sleepMetrics + data.bodyMetrics,
            aggregate = aggregateSummary(start, end),
            linkedSources = discoverSources()
        )
    }
}
