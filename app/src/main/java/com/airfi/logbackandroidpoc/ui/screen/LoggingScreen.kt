package com.airfi.logbackandroidpoc.ui.screen


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.airfi.logbackandroidpoc.ui.viewmodel.LoggingViewModel
import com.airfi.logbackandroidpoc.utils.AppLogger

@Composable
fun LoggingScreen(vm: LoggingViewModel = viewModel()) {
    val state by vm.uiState.collectAsState()

    Column(
        Modifier
            .padding(16.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Logging Demo", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(24.dp))
        Button(onClick = { AppLogger.d("Debug log message") }) {
            Text("Log Debug")
        }
        Spacer(Modifier.height(8.dp))
        Button(onClick = { AppLogger.e("Error log message") }) {
            Text("Log Error")
        }
        Spacer(Modifier.height(8.dp))
        Button(onClick = { AppLogger.i("Info log message") }) {
            Text("Log Info")
        }
        Spacer(Modifier.height(8.dp))
        Button(onClick = { AppLogger.w("Warn log message") }) {
            Text("Log Warn")
        }
        Spacer(Modifier.height(8.dp))
        Button(onClick = {
            repeat(20000) {
                AppLogger.w("Warn log message")
            }
        }) {
            Text("Fill the file with logs")
        }
        Spacer(Modifier.height(16.dp))

        Row {
            Checkbox(checked = state.loggingEnabled, onCheckedChange = {
                vm.toggleLogging(it)
            })
            Text("Enable Logging")
        }

        Row {
            Checkbox(checked = state.fileLoggingEnabled, onCheckedChange = {
                vm.toggleFileLogging(it)
            })
            Text("Enable File Logging")
        }

        Row {
            Checkbox(
                checked = state.autoUploadEnabled, onCheckedChange = { vm.toggleAutoUpload(it) })
            Text("Enable Auto Upload")
        }
    }
}
