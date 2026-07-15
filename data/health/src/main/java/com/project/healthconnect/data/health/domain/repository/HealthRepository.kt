package com.project.healthconnect.data.health.domain.repository

import com.project.healthconnect.data.health.domain.model.AggregateSummary
import com.project.healthconnect.data.health.domain.model.DataSource
import com.project.healthconnect.data.health.domain.model.HealthActivity
import com.project.healthconnect.data.health.domain.model.HealthMetric
import java.time.Instant

interface HealthRepository {

    suspend fun readExerciseSessions(start: Instant, end: Instant): List<HealthActivity>

    suspend fun readSleepSessions(start: Instant, end: Instant): List<HealthMetric>

    /** Reads WeightRecord, HeightRecord, BodyFatRecord. */
    suspend fun readBodyMetrics(start: Instant, end: Instant): List<HealthMetric>

    /** Uses aggregate() to avoid double-counting across sources. */
    suspend fun aggregateSummary(start: Instant, end: Instant): AggregateSummary

    suspend fun discoverDataSources(): List<DataSource>
}
