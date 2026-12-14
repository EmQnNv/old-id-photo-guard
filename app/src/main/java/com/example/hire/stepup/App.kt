package com.example.hire.stepup

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("old-id-photo-guard", "engine ready=$ok ($message)") }
    }
}
