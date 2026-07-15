package com.project.healthconnect

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.project.healthconnect.data.health.manager.HealthConnectManager
import com.project.healthconnect.ui.HealthScreen
import com.project.healthconnect.ui.HealthViewModel
import com.project.healthconnect.ui.theme.HealthconnectTheme
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainActivity : ComponentActivity() {

    private val viewModel: HealthViewModel by viewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val requestPermissions = registerForActivityResult(
            HealthConnectManager.permissionsContract
        ) { granted -> viewModel.onPermissionsResult(granted) }

        enableEdgeToEdge()
        setContent {
            HealthconnectTheme {
                val state by viewModel.state.collectAsState()
                Scaffold(modifier = Modifier.fillMaxSize()) { padding ->
                    HealthScreen(
                        state = state,
                        onLoad = { viewModel.load() },
                        onRequestPermissions = {
                            requestPermissions.launch(HealthConnectManager.PERMISSIONS)
                        },
                        modifier = Modifier.padding(padding)
                    )
                }
            }
        }
    }
}
