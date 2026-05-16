package com.example.reshmenammapride.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.reshmenammapride.domain.logic.SericultureLogic
import com.example.reshmenammapride.presentation.viewmodel.MainViewModel
import com.example.reshmenammapride.ui.components.ClimateDial
import com.example.reshmenammapride.ui.navigation.Screen
import java.util.concurrent.TimeUnit

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController, viewModel: MainViewModel) {
    val activeBatch by viewModel.activeBatch.collectAsState()
    val latestEntry by viewModel.latestClimateEntry.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Reshme-Namma Pride") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate(Screen.ClimateEntry.route) }) {
                Icon(Icons.Default.Add, contentDescription = "Add Climate Entry")
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (activeBatch == null) {
                Text("No active batch found.", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = { navController.navigate(Screen.BatchTracker.route) }) {
                    Text("Start New Batch")
                }
            } else {
                val batch = activeBatch!!
                val daysActive = TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis() - batch.startDate).toInt()
                val currentStage = SericultureLogic.determineInstarStage(daysActive)

                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Current Batch: ${batch.batchName}", fontWeight = FontWeight.Bold)
                        Text("Breed: ${batch.breedType}")
                        Text("Stage: ${currentStage.displayName} (Day $daysActive)")
                        Text("Trays: ${batch.traysCount}")
                        Spacer(modifier = Modifier.height(8.dp))
                        
                        val harvestProgress = (daysActive.toFloat() / 28f).coerceIn(0f, 1f)
                        val daysLeft = maxOf(0, 28 - daysActive)
                        Text(
                            text = "Harvest in approx. $daysLeft days",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        LinearProgressIndicator(
                            progress = harvestProgress,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .padding(top = 4.dp),
                            color = MaterialTheme.colorScheme.primary,
                            trackColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                if (latestEntry != null) {
                    val entry = latestEntry!!
                    ClimateDial(
                        temperature = entry.temperature,
                        humidity = entry.humidity,
                        safetyLevel = entry.safetyLevel
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("AI Smart Advice", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSecondaryContainer)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(entry.advice)
                        }
                    }
                } else {
                    Text("No climate data logged yet.")
                }

                Spacer(modifier = Modifier.height(32.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    Button(onClick = { navController.navigate(Screen.BatchTracker.route) }) {
                        Text("Batches")
                    }
                    Button(onClick = { navController.navigate(Screen.Reports.route) }) {
                        Text("Reports")
                    }
                    Button(onClick = { navController.navigate(Screen.Settings.route) }) {
                        Text("Settings")
                    }
                }
            }
        }
    }
}
