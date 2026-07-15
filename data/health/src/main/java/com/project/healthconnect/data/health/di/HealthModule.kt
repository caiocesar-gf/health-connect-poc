package com.project.healthconnect.data.health.di

import androidx.health.connect.client.HealthConnectClient
import com.project.healthconnect.data.health.data.repository.HealthRepositoryImpl
import com.project.healthconnect.data.health.data.source.HealthConnectDataSource
import com.project.healthconnect.data.health.data.source.HealthConnectDataSourceImpl
import com.project.healthconnect.data.health.domain.repository.HealthRepository
import com.project.healthconnect.data.health.domain.usecase.AggregateSummaryUseCase
import com.project.healthconnect.data.health.domain.usecase.BuildHealthSnapshotUseCase
import com.project.healthconnect.data.health.domain.usecase.DiscoverSourcesUseCase
import com.project.healthconnect.data.health.domain.usecase.ReadHealthDataUseCase
import com.project.healthconnect.data.health.manager.HealthConnectManager
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val healthModule = module {

    single { HealthConnectClient.getOrCreate(androidContext()) }

    single { HealthConnectManager(androidContext(), get()) }

    single<HealthConnectDataSource> { HealthConnectDataSourceImpl(get()) }

    single<HealthRepository> { HealthRepositoryImpl(get()) }

    factory { ReadHealthDataUseCase(get()) }
    factory { AggregateSummaryUseCase(get()) }
    factory { DiscoverSourcesUseCase(get()) }
    factory { BuildHealthSnapshotUseCase(get(), get(), get()) }
}
