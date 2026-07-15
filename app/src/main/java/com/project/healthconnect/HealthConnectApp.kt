package com.project.healthconnect

import android.app.Application
import com.project.healthconnect.data.health.di.healthModule
import com.project.healthconnect.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class HealthConnectApp : Application() {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@HealthConnectApp)
            modules(healthModule, appModule)
        }
    }
}
