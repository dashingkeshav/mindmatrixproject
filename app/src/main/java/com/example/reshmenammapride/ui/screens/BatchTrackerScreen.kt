package com.example.reshmenammapride.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.reshmenammapride.presentation.viewmodel.MainViewModel
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BatchTrackerScreen(navController: NavController, viewModel: MainViewModel) {
    val batches by viewModel.allBatches.collectAsState()
    var showAddDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Batch Tracker") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddDialog = true }) {
                Text("+")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            items(batches) { batch ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Name: ${batch.batchName}", style = MaterialTheme.typography.titleMedium)
                        Text("Breed: ${batch.breedType}")
                        val df = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                        Text("Start: ${df.format(Date(batch.startDate))}")
                        Text("Status: ${if (batch.isCompleted) "Completed" else "Active"}")
                        
                        if (!batch.isCompleted) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Button(onClick = { viewModel.completeBatch(batch) }) {
                                Text("Mark as Completed")
                            }
                        }
                    }
                }
            }
        }
    }

    if (showAddDialog) {
        var batchName by remember { mutableStateOf("") }
        var breedType by remember { mutableStateOf("") }
        var traysCount by remember { mutableStateOf("") }

        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            title = { Text("New Batch") },
            text = {
                Column {
                    OutlinedTextField(
                        value = batchName,
                        onValueChange = { batchName = it },
                        label = { Text("Batch Name") }
                    )
                    OutlinedTextField(
                        value = breedType,
                        onValueChange = { breedType = it },
                        label = { Text("Breed Type") }
                    )
                    OutlinedTextField(
                        value = traysCount,
                        onValueChange = { traysCount = it },
                        label = { Text("Number of Trays") }
                    )
                }
            },
            confirmButton = {
                Button(onClick = {
                    if (batchName.isNotBlank() && traysCount.toIntOrNull() != null) {
                        viewModel.addBatch(
                            batchName = batchName,
                            breedType = breedType,
                            startDate = System.currentTimeMillis(),
                            harvestDate = System.currentTimeMillis() + 28L * 24 * 60 * 60 * 1000, // Approx 28 days
                            traysCount = traysCount.toInt()
                        )
                        showAddDialog = false
                    }
                }) {
                    Text("Add")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}
