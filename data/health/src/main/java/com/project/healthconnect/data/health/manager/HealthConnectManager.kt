package com.project.healthconnect.data.health.manager

import android.content.Context
import androidx.health.connect.client.HealthConnectClient
import androidx.health.connect.client.PermissionController

class HealthConnectManager(
    private val context: Context,
    private val client: HealthConnectClient
) {

    companion object {
        val permissionsContract = PermissionController.createRequestPermissionResultContract()

        val PERMISSIONS = setOf(
            "android.permission.health.READ_EXERCISE",
            "android.permission.health.READ_HEART_RATE",
            "android.permission.health.READ_STEPS",
            "android.permission.health.READ_DISTANCE",
            "android.permission.health.READ_TOTAL_CALORIES_BURNED",
            "android.permission.health.READ_ACTIVE_CALORIES_BURNED",
            "android.permission.health.READ_SPEED",
            "android.permission.health.READ_ELEVATION_GAINED",
            "android.permission.health.READ_CYCLING_PEDALING_CADENCE",
            "android.permission.health.READ_FLOORS_CLIMBED",
            "android.permission.health.READ_SLEEP",
            "android.permission.health.READ_WEIGHT",
            "android.permission.health.READ_BODY_FAT",
            "android.permission.health.READ_HEIGHT"
        )
    }

    fun isAvailable(): Boolean =
        HealthConnectClient.getSdkStatus(context) == HealthConnectClient.SDK_AVAILABLE

    suspend fun getGrantedPermissions(): Set<String> =
        client.permissionController.getGrantedPermissions()

    suspend fun hasAllPermissions(): Boolean =
        getGrantedPermissions().containsAll(PERMISSIONS)

    // TODO: enable when HealthConnectFeatures.FEATURE_MATCHMAKING is confirmed in stable SDK.
    fun getMatchmakingState(): MatchmakingState = MatchmakingState.Unavailable
}
