package com.example.reshmenammapride.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.reshmenammapride.data.local.ReshmeDatabase
import com.example.reshmenammapride.data.repository.SericultureRepository
import com.example.reshmenammapride.presentation.viewmodel.MainViewModel
import com.example.reshmenammapride.presentation.viewmodel.MainViewModelFactory
import com.example.reshmenammapride.ui.screens.*

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    val context = LocalContext.current
    val database = ReshmeDatabase.getDatabase(context)
    val repository = SericultureRepository(database.batchDao(), database.climateEntryDao())
    val factory = MainViewModelFactory(repository)
    val mainViewModel: MainViewModel = viewModel(factory = factory)

    NavHost(navController = navController, startDestination = Screen.Splash.route) {
        composable(Screen.Splash.route) {
            SplashScreen(navController)
        }
        composable(Screen.Home.route) {
            HomeScreen(navController, mainViewModel)
        }
        composable(Screen.BatchTracker.route) {
            BatchTrackerScreen(navController, mainViewModel)
        }
        composable(Screen.ClimateEntry.route) {
            ClimateEntryScreen(navController, mainViewModel)
        }
        composable(Screen.Reports.route) {
            ReportsScreen(navController, mainViewModel)
        }
        composable(Screen.Settings.route) {
            SettingsScreen(navController)
        }
    }
}
