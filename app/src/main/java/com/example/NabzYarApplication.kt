package com.example

import android.app.Application
import android.util.Log
import com.example.firebase.configureAppCheck
import com.google.firebase.FirebaseApp

class NabzYarApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        try {
            if (FirebaseApp.getApps(this).isEmpty()) {
                FirebaseApp.initializeApp(this)
            }
            configureAppCheck(this, null)
        } catch (t: Throwable) {
            Log.e("NabzYarApp", "Non-fatal error during Firebase initialization", t)
        }
    }
}
