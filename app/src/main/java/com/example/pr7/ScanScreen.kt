package com.example.pr7

import android.bluetooth.BluetoothDevice
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ScanScreen(
    viewModel: BleViewModel,
    onDeviceClick: (BluetoothDevice) -> Unit
) {

    val devices by viewModel.devices.collectAsState()

    Column {

        Button(
            onClick = { viewModel.startScan() }
        ) {
            Text("Start Scan")
        }

        LazyColumn {

            items(devices) { device ->

                Text(
                    text = device.name ?: device.address,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            onDeviceClick(device)
                        }
                        .padding(16.dp)
                )
            }
        }
    }
}