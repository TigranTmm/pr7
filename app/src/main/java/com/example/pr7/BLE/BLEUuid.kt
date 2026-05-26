package com.example.pr7.BLE

import java.util.UUID

object BleUuid {
    val HEART_RATE_SERVICE: UUID =
        UUID.fromString("0000180d-0000-1000-8000-00805f9b34fb")

    val HEART_RATE_CHAR: UUID =
        UUID.fromString("00002a37-0000-1000-8000-00805f9b34fb")

    val CCCD: UUID =
        UUID.fromString("00002902-0000-1000-8000-00805f9b34fb")
}