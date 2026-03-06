package com.smarttoilet.app.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.navArgument
import com.smarttoilet.app.presentation.admin.AdminAnalyticsScreen
import com.smarttoilet.app.presentation.admin.AdminDashboardScreen
import com.smarttoilet.app.presentation.admin.AdminReportsScreen
import com.smarttoilet.app.presentation.admin.AdminSystemScreen
import com.smarttoilet.app.presentation.auth.LoginScreen
import com.smarttoilet.app.presentation.staff.StaffDashboardScreen
import com.smarttoilet.app.presentation.staff.StaffToiletDetailScreen
import com.smarttoilet.app.presentation.supervisor.SupervisorAnalyticsScreen
import com.smarttoilet.app.presentation.supervisor.SupervisorAlertsScreen
import com.smarttoilet.app.presentation.supervisor.SupervisorDashboardScreen
import com.smarttoilet.app.presentation.supervisor.SupervisorToiletDetailScreen

/**
 * Main navigation host for the app.
 * Contains nested nav graphs for Auth, Staff, Supervisor, and Admin.
 * The startDestination is always the auth graph; after login, the user
 * is navigated to the appropriate role-specific graph.
 */
@Composable
fun SmartToiletNavHost(
    navController: NavHostController,
    startDestination: String,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        // ===== Auth Navigation Graph =====
        navigation(
            startDestination = Screen.Login.route,
            route = NavGraphs.AUTH
        ) {
            composable(Screen.Login.route) {
                LoginScreen(
                    onLoginSuccess = { role ->
                        // Navigate to role-specific graph, clearing auth from back stack
                        val destination = when (role) {
                            "STAFF" -> NavGraphs.STAFF
                            "SUPERVISOR" -> NavGraphs.SUPERVISOR
                            "ADMIN" -> NavGraphs.ADMIN
                            else -> NavGraphs.STAFF
                        }
                        navController.navigate(destination) {
                            popUpTo(NavGraphs.AUTH) { inclusive = true }
                        }
                    }
                )
            }
        }

        // ===== Staff Navigation Graph =====
        navigation(
            startDestination = Screen.StaffDashboard.route,
            route = NavGraphs.STAFF
        ) {
            composable(Screen.StaffDashboard.route) {
                StaffDashboardScreen(
                    onToiletClick = { toiletId ->
                        navController.navigate(Screen.StaffToiletDetail.createRoute(toiletId))
                    },
                    onLogout = {
                        navController.navigate(NavGraphs.AUTH) {
                            popUpTo(NavGraphs.STAFF) { inclusive = true }
                        }
                    }
                )
            }
            composable(
                route = Screen.StaffToiletDetail.route,
                arguments = listOf(navArgument("toiletId") { type = NavType.StringType })
            ) { backStackEntry ->
                val toiletId = backStackEntry.arguments?.getString("toiletId") ?: ""
                StaffToiletDetailScreen(
                    toiletId = toiletId,
                    onNavigateBack = { navController.popBackStack() }
                )
            }
        }

        // ===== Supervisor Navigation Graph =====
        navigation(
            startDestination = Screen.SupervisorDashboard.route,
            route = NavGraphs.SUPERVISOR
        ) {
            composable(Screen.SupervisorDashboard.route) {
                SupervisorDashboardScreen(
                    onNavigateToToiletDetail = { toiletId ->
                        navController.navigate(Screen.SupervisorToiletDetail.createRoute(toiletId))
                    },
                    onNavigateToAnalytics = {
                        navController.navigate(Screen.SupervisorAnalytics.route)
                    },
                    onNavigateToAlerts = {
                        navController.navigate(Screen.SupervisorAlerts.route)
                    },
                    onLogout = {
                        navController.navigate(NavGraphs.AUTH) {
                            popUpTo(NavGraphs.SUPERVISOR) { inclusive = true }
                        }
                    }
                )
            }
            composable(
                route = Screen.SupervisorToiletDetail.route,
                arguments = listOf(navArgument("toiletId") { type = NavType.StringType })
            ) { backStackEntry ->
                val toiletId = backStackEntry.arguments?.getString("toiletId") ?: ""
                SupervisorToiletDetailScreen(
                    toiletId = toiletId,
                    onNavigateBack = { navController.popBackStack() }
                )
            }
            composable(Screen.SupervisorAnalytics.route) {
                SupervisorAnalyticsScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }
            composable(Screen.SupervisorAlerts.route) {
                SupervisorAlertsScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }
        }

        // ===== Admin Navigation Graph =====
        navigation(
            startDestination = Screen.AdminDashboard.route,
            route = NavGraphs.ADMIN
        ) {
            composable(Screen.AdminDashboard.route) {
                AdminDashboardScreen(
                    onNavigateToReports = {
                        navController.navigate(Screen.AdminReports.route)
                    },
                    onNavigateToAnalytics = {
                        navController.navigate(Screen.AdminAnalytics.route)
                    },
                    onNavigateToSystem = {
                        navController.navigate(Screen.AdminSystem.route)
                    },
                    onLogout = {
                        navController.navigate(NavGraphs.AUTH) {
                            popUpTo(NavGraphs.ADMIN) { inclusive = true }
                        }
                    }
                )
            }
            composable(Screen.AdminReports.route) {
                AdminReportsScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }
            composable(Screen.AdminAnalytics.route) {
                AdminAnalyticsScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }
            composable(Screen.AdminSystem.route) {
                AdminSystemScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }
        }
    }
}
