package com.project.healthconnect.data.health.data.source

import androidx.health.connect.client.HealthConnectClient
import androidx.health.connect.client.records.ActiveCaloriesBurnedRecord
import androidx.health.connect.client.records.BodyFatRecord
import androidx.health.connect.client.records.DistanceRecord
import androidx.health.connect.client.records.ExerciseSessionRecord
import androidx.health.connect.client.records.HeartRateRecord
import androidx.health.connect.client.records.HeightRecord
import androidx.health.connect.client.records.SleepSessionRecord
import androidx.health.connect.client.records.StepsRecord
import androidx.health.connect.client.records.TotalCaloriesBurnedRecord
import androidx.health.connect.client.records.WeightRecord
import androidx.health.connect.client.request.AggregateRequest
import androidx.health.connect.client.request.ReadRecordsRequest
import androidx.health.connect.client.time.TimeRangeFilter
import com.project.healthconnect.data.health.data.mapper.toDomain
import com.project.healthconnect.data.health.data.mapper.toSamples
import com.project.healthconnect.data.health.domain.model.AggregateSummary
import com.project.healthconnect.data.health.domain.model.DataSource
import com.project.healthconnect.data.health.domain.model.HealthActivity
import com.project.healthconnect.data.health.domain.model.HealthMetric
import java.time.Instant
import java.time.temporal.ChronoUnit

class HealthConnectDataSourceImpl(
    private val client: HealthConnectClient
) : HealthConnectDataSource {

    override suspend fun readExerciseSessions(start: Instant, end: Instant): List<HealthActivity> {
        val filter = TimeRangeFilter.between(start, end)

        val sessions = client.readRecords(
            ReadRecordsRequest(ExerciseSessionRecord::class, filter)
        ).records

        val hrRecords = client.readRecords(
            ReadRecordsRequest(HeartRateRecord::class, filter)
        ).records

        return sessions.map { session ->
            session.toDomain(hrRecords.toSamples(session.startTime, session.endTime))
        }
    }

    override suspend fun readSleepSessions(start: Instant, end: Instant): List<HealthMetric> =
        client.readRecords(
            ReadRecordsRequest(SleepSessionRecord::class, TimeRangeFilter.between(start, end))
        ).records.map { it.toDomain() }

    override suspend fun readBodyMetrics(start: Instant, end: Instant): List<HealthMetric> {
        val filter = TimeRangeFilter.between(start, end)
        return client.readRecords(ReadRecordsRequest(WeightRecord::class, filter)).records.map { it.toDomain() } +
            client.readRecords(ReadRecordsRequest(HeightRecord::class, filter)).records.map { it.toDomain() } +
            client.readRecords(ReadRecordsRequest(BodyFatRecord::class, filter)).records.map { it.toDomain() }
    }

    override suspend fun aggregateSummary(start: Instant, end: Instant): AggregateSummary {
        val result = client.aggregate(
            AggregateRequest(
                metrics = setOf(
                    StepsRecord.COUNT_TOTAL,
                    DistanceRecord.DISTANCE_TOTAL,
                    TotalCaloriesBurnedRecord.ENERGY_TOTAL,
                    ActiveCaloriesBurnedRecord.ACTIVE_CALORIES_TOTAL
                ),
                timeRangeFilter = TimeRangeFilter.between(start, end)
            )
        )
        return AggregateSummary(
            periodStart = start,
            periodEnd = end,
            totalSteps = result[StepsRecord.COUNT_TOTAL],
            totalDistanceMeters = result[DistanceRecord.DISTANCE_TOTAL]?.inMeters,
            totalCaloriesBurned = result[TotalCaloriesBurnedRecord.ENERGY_TOTAL]?.inKilocalories,
            totalActiveCaloriesBurned = result[ActiveCaloriesBurnedRecord.ACTIVE_CALORIES_TOTAL]?.inKilocalories
        )
    }

    override suspend fun discoverDataSources(): List<DataSource> {
        val filter = TimeRangeFilter.between(
            Instant.now().minus(30, ChronoUnit.DAYS),
            Instant.now()
        )
        val origins = (
            client.readRecords(ReadRecordsRequest(ExerciseSessionRecord::class, filter, pageSize = 50)).records +
                client.readRecords(ReadRecordsRequest(WeightRecord::class, filter, pageSize = 10)).records
            )
            .map { it.metadata.dataOrigin.packageName }
            .toSet()

        return origins.map { DataSource(packageName = it, appName = null, isLinked = true) }
    }
}
