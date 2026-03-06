package com.smarttoilet.app.presentation.navigation

/**
 * Sealed class defining all navigation routes in the app.
 * Organized into nested groups per user role with a shared auth flow.
 */
sealed class Screen(val route: String) {
    // Auth
    data object Login : Screen("login")

    // Staff screens
    data object StaffDashboard : Screen("staff_dashboard")
    data object StaffToiletDetail : Screen("staff_toilet_detail/{toiletId}") {
        fun createRoute(toiletId: String) = "staff_toilet_detail/$toiletId"
    }

    // Supervisor screens
    data object SupervisorDashboard : Screen("supervisor_dashboard")
    data object SupervisorAnalytics : Screen("supervisor_analytics")
    data object SupervisorToiletDetail : Screen("supervisor_toilet_detail/{toiletId}") {
        fun createRoute(toiletId: String) = "supervisor_toilet_detail/$toiletId"
    }
    data object SupervisorAlerts : Screen("supervisor_alerts")

    // Admin screens
    data object AdminDashboard : Screen("admin_dashboard")
    data object AdminReports : Screen("admin_reports")
    data object AdminAnalytics : Screen("admin_analytics")
    data object AdminSystem : Screen("admin_system")
}

/**
 * Navigation graph route for nested graph grouping.
 */
object NavGraphs {
    const val AUTH = "auth_graph"
    const val STAFF = "staff_graph"
    const val SUPERVISOR = "supervisor_graph"
    const val ADMIN = "admin_graph"
}
