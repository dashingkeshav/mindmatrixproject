package com.example.reshmenammapride.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import com.example.reshmenammapride.presentation.viewmodel.MainViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Share

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportsScreen(navController: NavController, viewModel: MainViewModel) {
    val entries by viewModel.currentBatchEntries.collectAsState()
    val activeBatch by viewModel.activeBatch.collectAsState()
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Reports") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                ),
                actions = {
                    if (entries.isNotEmpty()) {
                        IconButton(onClick = { exportToCsv(context, activeBatch?.batchName ?: "batch", entries) }) {
                            Icon(Icons.Default.Share, contentDescription = "Export CSV", tint = MaterialTheme.colorScheme.onPrimary)
                        }
                    }
                }
            )
        }
    ) { padding ->
        if (entries.isEmpty()) {
            Box(modifier = Modifier.padding(padding).fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
                Text("No data available.")
            }
        } else {
            LazyColumn(modifier = Modifier.padding(padding).padding(16.dp)) {
                items(entries) { entry ->
                    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            val df = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
                            Text(df.format(Date(entry.timestamp)), style = MaterialTheme.typography.labelSmall)
                            Text("Temp: ${entry.temperature}°C, Humidity: ${entry.humidity}%")
                            Text("Safety: ${entry.safetyLevel}")
                        }
                    }
                }
            }
        }
    }
}

fun exportToCsv(context: android.content.Context, batchName: String, entries: List<com.example.reshmenammapride.data.local.entity.ClimateEntryEntity>) {
    try {
        val fileName = "Report_${batchName}_${System.currentTimeMillis()}.csv"
        val path = android.os.Environment.getExternalStoragePublicDirectory(android.os.Environment.DIRECTORY_DOWNLOADS)
        val file = java.io.File(path, fileName)
        
        val writer = java.io.FileWriter(file)
        writer.append("Timestamp,Temperature (C),Humidity (%),Safety Level,Advice\n")
        
        val df = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
        for (entry in entries) {
            val time = df.format(Date(entry.timestamp))
            val safeAdvice = entry.advice.replace(",", " ") // prevent CSV breaking
            writer.append("$time,${entry.temperature},${entry.humidity},${entry.safetyLevel},\"$safeAdvice\"\n")
        }
        writer.flush()
        writer.close()
        
        android.widget.Toast.makeText(context, "Exported to Downloads: $fileName", android.widget.Toast.LENGTH_LONG).show()
    } catch (e: Exception) {
        e.printStackTrace()
        android.widget.Toast.makeText(context, "Export failed: ${e.message}", android.widget.Toast.LENGTH_SHORT).show()
    }
}
