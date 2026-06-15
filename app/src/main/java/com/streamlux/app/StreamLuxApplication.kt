package com.streamlux.app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

import com.startapp.sdk.adsbase.StartAppSDK

@HiltAndroidApp
class StreamLuxApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        // Initialize Start.io Ads
        StartAppSDK.init(this, "196771162", false)
    }
}
