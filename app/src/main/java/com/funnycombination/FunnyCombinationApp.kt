package com.funnycombination

import android.app.Application
import com.jakewharton.threetenabp.AndroidThreeTen
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class FunnyCombinationApp: Application() {
    
    override fun onCreate() {
        super.onCreate()
        AndroidThreeTen.init(this)
    }
}