package com.example.benevolat

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class BenevolatApp : Application() {
    override fun onCreate() {
        super.onCreate()
        // Supprimez totalement l'appel à FacebookSdk.sdkInitialize ici
    }
}