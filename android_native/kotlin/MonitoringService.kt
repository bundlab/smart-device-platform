package com.smartdevice.app

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.os.BatteryManager
import android.content.Context

class MonitoringService : Service() {

    override fun onBind(intent: Intent?): IBinder? {
        return null
    }

    override fun onStartCommand(
        intent: Intent?,
        flags: Int,
        startId: Int
    ): Int {

        val batteryManager =
            getSystemService(Context.BATTERY_SERVICE)
                    as BatteryManager

        val batteryLevel =
            batteryManager.getIntProperty(
                BatteryManager.BATTERY_PROPERTY_CAPACITY
            )

        println("Battery: $batteryLevel")

        return START_STICKY
    }
}