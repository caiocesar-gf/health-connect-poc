package com.project.healthconnect.data.health.domain.model

import java.time.Instant

data class HealthSnapshot(
    val generatedAt: Instant,
    val periodStart: Instant,
    val periodEnd: Instant,
    val activities: List<HealthActivity>,
    val metrics: List<HealthMetric>,
    val aggregate: AggregateSummary,
    val linkedSources: List<DataSource>
)
