package com.example.library.kiosk

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("library-kiosk-lite", "engine ready=$ok ($message)") }
    }
}
