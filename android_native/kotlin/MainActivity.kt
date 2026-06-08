package com.smartdevice.app

import android.content.Intent
import io.flutter.embedding.android.FlutterActivity

class MainActivity : FlutterActivity() {

    override fun onStart() {
        super.onStart()

        startService(
            Intent(
                this,
                MonitoringService::class.java
            )
        )
    }
}