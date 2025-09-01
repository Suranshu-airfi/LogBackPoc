package com.airfi.logbackandroidpoc.utils

import android.content.Context
import androidx.work.Worker
import androidx.work.WorkerParameters
import com.airfi.logbackandroidpoc.data.ConfigRepository
import java.io.File
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream

class LogUploader(context: Context, params: WorkerParameters) : Worker(context, params) {
    override fun doWork(): Result {
        // coroutine worker can also be used for better results
        if (!ConfigRepository.autoUploadEnabled) return Result.success()

        val logsDir = File(applicationContext.filesDir, "logs")
        val zipFile = File(applicationContext.cacheDir, "logs.zip")

        ZipOutputStream(zipFile.outputStream()).use { zos ->
            logsDir.listFiles()?.forEach { file ->
                zos.putNextEntry(ZipEntry(file.name))
                file.inputStream().copyTo(zos)
                zos.closeEntry()
            }
        }

        AppLogger.i("Logs zipped at: ${zipFile.absolutePath}")
        return Result.success()
    }
}
