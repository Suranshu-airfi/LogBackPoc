package com.airfi.logbackandroidpoc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.airfi.logbackandroidpoc.ui.screen.LoggingScreen
import com.airfi.logbackandroidpoc.ui.theme.LogBackAndroidPOCTheme
import com.airfi.logbackandroidpoc.utils.LogUploader
import java.util.concurrent.TimeUnit

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LogBackAndroidPOCTheme {
                // Schedule auto log upload
                val uploadRequest = PeriodicWorkRequestBuilder<LogUploader>(15, TimeUnit.MINUTES).build()
                WorkManager.getInstance(this).enqueueUniquePeriodicWork(
                    "logUploader",
                    ExistingPeriodicWorkPolicy.UPDATE,
                    uploadRequest
                )

                setContent {
                    LoggingScreen()
                }
            }
        }
    }
}