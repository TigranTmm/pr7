package com.example.pr7.BLE

import android.annotation.SuppressLint
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothGatt
import android.bluetooth.BluetoothGattCallback
import android.bluetooth.BluetoothGattCharacteristic
import android.bluetooth.BluetoothGattDescriptor
import android.bluetooth.BluetoothProfile
import android.content.Context
import com.example.pr7.BLE.BleUuid.CCCD
import com.example.pr7.BLE.BleUuid.HEART_RATE_CHAR
import com.example.pr7.BLE.BleUuid.HEART_RATE_SERVICE

class BleManager(
    private val context: Context,
    private val onHeartRate: (Int) -> Unit
) {

    private var gatt: BluetoothGatt? = null

    @SuppressLint("MissingPermission")
    fun connect(device: BluetoothDevice) {

        gatt = device.connectGatt(context, false, object : BluetoothGattCallback() {

            override fun onConnectionStateChange(
                gatt: BluetoothGatt,
                status: Int,
                newState: Int
            ) {
                if (newState == BluetoothProfile.STATE_CONNECTED) {
                    gatt.discoverServices()
                }
            }

            override fun onServicesDiscovered(gatt: BluetoothGatt, status: Int) {

                val service = gatt.getService(HEART_RATE_SERVICE) ?: return
                val characteristic = service.getCharacteristic(HEART_RATE_CHAR) ?: return

                gatt.setCharacteristicNotification(characteristic, true)

                val descriptor = characteristic.getDescriptor(CCCD) ?: return
                descriptor.value = BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE

                gatt.writeDescriptor(descriptor)
            }

            override fun onCharacteristicChanged(
                gatt: BluetoothGatt,
                characteristic: BluetoothGattCharacteristic
            ) {
                if (characteristic.uuid == HEART_RATE_CHAR) {
                    val hr = parseHeartRate(characteristic.value)
                    onHeartRate(hr)
                }
            }
        })
    }

    private fun parseHeartRate(data: ByteArray): Int {
        return data.getOrNull(1)?.toInt()?.and(0xFF) ?: 0
    }
}