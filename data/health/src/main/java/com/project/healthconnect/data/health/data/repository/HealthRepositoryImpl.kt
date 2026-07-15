package com.project.healthconnect.data.health.data.repository

import com.project.healthconnect.data.health.data.source.HealthConnectDataSource
import com.project.healthconnect.data.health.domain.model.AggregateSummary
import com.project.healthconnect.data.health.domain.model.DataSource
import com.project.healthconnect.data.health.domain.model.HealthActivity
import com.project.healthconnect.data.health.domain.model.HealthMetric
import com.project.healthconnect.data.health.domain.repository.HealthRepository
import java.time.Instant

class HealthRepositoryImpl(
    private val dataSource: HealthConnectDataSource
) : HealthRepository {

    override suspend fun readExerciseSessions(start: Instant, end: Instant): List<HealthActivity> =
        dataSource.readExerciseSessions(start, end)

    override suspend fun readSleepSessions(start: Instant, end: Instant): List<HealthMetric> =
        dataSource.readSleepSessions(start, end)

    override suspend fun readBodyMetrics(start: Instant, end: Instant): List<HealthMetric> =
        dataSource.readBodyMetrics(start, end)

    override suspend fun aggregateSummary(start: Instant, end: Instant): AggregateSummary =
        dataSource.aggregateSummary(start, end)

    override suspend fun discoverDataSources(): List<DataSource> =
        dataSource.discoverDataSources()
}
