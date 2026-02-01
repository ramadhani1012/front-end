package com.videostreaming.app

import android.app.Application
import com.videostreaming.app.data.api.RetrofitClient
import com.videostreaming.app.utils.SessionManager

class VideoStreamingApplication : Application() {

    lateinit var sessionManager: SessionManager
        private set

    override fun onCreate() {
        super.onCreate()
        instance = this
        sessionManager = SessionManager(this)
        RetrofitClient.initialize(sessionManager)
    }

    companion object {
        private lateinit var instance: VideoStreamingApplication

        fun getInstance(): VideoStreamingApplication = instance
    }
}
