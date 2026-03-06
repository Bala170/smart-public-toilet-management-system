package com.smarttoilet.app.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.navigation.compose.rememberNavController
import com.smarttoilet.app.presentation.common.components.LoadingScreen
import com.smarttoilet.app.presentation.common.theme.SmartToiletTheme
import com.smarttoilet.app.presentation.navigation.NavGraphs
import com.smarttoilet.app.presentation.navigation.SmartToiletNavHost
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        installSplashScreen().apply {
            setKeepOnScreenCondition { viewModel.uiState.value.isLoading }
        }
        enableEdgeToEdge()

        setContent {
            SmartToiletTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    val navController = rememberNavController()
                    val uiState by viewModel.uiState.collectAsState()

                    if (uiState.isLoading) {
                        LoadingScreen()
                    } else {
                        val startDestination = if (uiState.isLoggedIn) {
                            when (uiState.user?.role?.name) {
                                "STAFF" -> NavGraphs.STAFF
                                "SUPERVISOR" -> NavGraphs.SUPERVISOR
                                "ADMIN" -> NavGraphs.ADMIN
                                else -> NavGraphs.AUTH // Should not happen
                            }
                        } else {
                            NavGraphs.AUTH
                        }

                        SmartToiletNavHost(
                            navController = navController,
                            startDestination = startDestination
                        )
                    }
                }
            }
        }
    }
}
