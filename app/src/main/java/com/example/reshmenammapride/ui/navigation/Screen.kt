package com.example.reshmenammapride.ui.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Home : Screen("home")
    object BatchTracker : Screen("batch_tracker")
    object ClimateEntry : Screen("climate_entry")
    object Reports : Screen("reports")
    object Settings : Screen("settings")
}
