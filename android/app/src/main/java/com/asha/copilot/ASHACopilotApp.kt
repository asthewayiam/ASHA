package com.asha.copilot

import android.app.Application
import android.util.Log

/**
 * ASHA Copilot Application class.
 * 
 * Initializes core components:
 * - Room database (lazy singleton)
 * - AI model pre-loading (background thread)
 * - WorkManager for sync scheduling
 */
class ASHACopilotApp : Application() {

    companion object {
        private const val TAG = "ASHACopilot"
        
        lateinit var instance: ASHACopilotApp
            private set
    }

    override fun onCreate() {
        super.onCreate()
        instance = this
        Log.i(TAG, "ASHA Copilot initialized — offline-first mode active")
    }
}

