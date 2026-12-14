package com.example.hotel.gallery

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("guest-face-book", "engine ready=$ok ($message)") }
    }
}
