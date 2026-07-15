package com.project.healthconnect.data.health.data.source

import com.project.healthconnect.data.health.domain.model.AggregateSummary
import com.project.healthconnect.data.health.domain.model.DataSource
import com.project.healthconnect.data.health.domain.model.HealthActivity
import com.project.healthconnect.data.health.domain.model.HealthMetric
import java.time.Instant

/** Isolates the Health Connect SDK from the domain layer. */
interface HealthConnectDataSource {

    suspend fun readExerciseSessions(start: Instant, end: Instant): List<HealthActivity>

    suspend fun readSleepSessions(start: Instant, end: Instant): List<HealthMetric>

    /** Reads WeightRecord, BodyFatRecord, HeightRecord. */
    suspend fun readBodyMetrics(start: Instant, end: Instant): List<HealthMetric>

    /** Uses aggregate() to avoid double-counting from multiple sources. */
    suspend fun aggregateSummary(start: Instant, end: Instant): AggregateSummary

    /** Returns unique data origins found in recent records. */
    suspend fun discoverDataSources(): List<DataSource>
}
