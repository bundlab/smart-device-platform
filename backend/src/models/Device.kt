package models

import kotlinx.serialization.Serializable

@Serializable
data class Device(
    val id:Int = 0,
    val deviceName:String,
    val battery:Int,
    val wifiStatus:Boolean,
    val bluetoothStatus:Boolean
)