package com.project.healthconnect

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.project.healthconnect.ui.theme.HealthconnectTheme

/**
 * Handles ACTION_SHOW_PERMISSIONS_RATIONALE and VIEW_PERMISSION_USAGE (Android 14+).
 * Placeholder — real content added in the UI phase.
 */
class PrivacyPolicyRationaleActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HealthconnectTheme {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Health Connect — Permission Rationale")
                }
            }
        }
    }
}
