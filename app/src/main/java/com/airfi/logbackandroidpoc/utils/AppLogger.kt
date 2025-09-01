package com.airfi.logbackandroidpoc.utils

import com.airfi.logbackandroidpoc.data.ConfigRepository
import org.slf4j.LoggerFactory

object AppLogger {
    private val logger = LoggerFactory.getLogger("AppLogger")

    fun d(message: String) {
        if (ConfigRepository.loggingEnabled) logger.debug(message)
    }

    fun i(message: String) {
        if (ConfigRepository.loggingEnabled) logger.info(message)
    }

    fun w(message: String) {
        if (ConfigRepository.loggingEnabled) logger.warn(message)
    }

    fun e(message: String, throwable: Throwable? = null) {
        if (ConfigRepository.loggingEnabled) logger.error(message, throwable)
    }
}
