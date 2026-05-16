package com.example.reshmenammapride.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.reshmenammapride.domain.logic.SericultureLogic
import com.example.reshmenammapride.presentation.viewmodel.MainViewModel
import java.util.concurrent.TimeUnit

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClimateEntryScreen(navController: NavController, viewModel: MainViewModel) {
    var tempInput by remember { mutableStateOf("") }
    var humidityInput by remember { mutableStateOf("") }
    val activeBatch by viewModel.activeBatch.collectAsState()
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Log Climate") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            if (activeBatch == null) {
                Text("No active batch found. Please create a batch first.")
                return@Scaffold
            }

            OutlinedTextField(
                value = tempInput,
                onValueChange = { tempInput = it },
                label = { Text("Temperature (°C)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = humidityInput,
                onValueChange = { humidityInput = it },
                label = { Text("Humidity (%)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(24.dp))
            
            Button(
                onClick = {
                    val temp = tempInput.toFloatOrNull()
                    val hum = humidityInput.toFloatOrNull()

                    if (temp != null && hum != null) {
                        if (temp in 10f..45f && hum in 20f..100f) {
                            val daysActive = TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis() - activeBatch!!.startDate).toInt()
                            val stage = SericultureLogic.determineInstarStage(daysActive)
                            val adviceResult = SericultureLogic.generateAdvice(stage, temp, hum)

                            viewModel.addClimateEntry(
                                batchId = activeBatch!!.id,
                                temp = temp,
                                humidity = hum,
                                advice = adviceResult.advice,
                                safetyLevel = adviceResult.safetyLevel
                            )
                            navController.popBackStack()
                        } else {
                            Toast.makeText(context, "Invalid values. Temp: 10-45, Humidity: 20-100", Toast.LENGTH_SHORT).show()
                        }
                    } else {
                        Toast.makeText(context, "Please enter valid numbers", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save Entry")
            }
        }
    }
}
