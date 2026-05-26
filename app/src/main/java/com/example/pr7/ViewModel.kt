package com.example.pr7

import android.app.Application
import android.bluetooth.BluetoothDevice
import androidx.lifecycle.AndroidViewModel
import com.example.pr7.BLE.BleManager
import com.example.pr7.BLE.BleScanner
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class BleViewModel(application: Application) : AndroidViewModel(application) {

    private val _devices = MutableStateFlow<List<BluetoothDevice>>(emptyList())
    val devices = _devices.asStateFlow()

    private val _heartRate = MutableStateFlow<Int?>(null)
    val heartRate = _heartRate.asStateFlow()

    private val scanner = BleScanner(application) { device ->
        _devices.value = _devices.value + device
    }

    private val manager = BleManager(application) { hr ->
        _heartRate.value = hr
    }

    fun startScan() {
        scanner.startScan()
    }

    fun connect(device: BluetoothDevice) {
        manager.connect(device)
    }
}