package com.example.pr7

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@Composable
fun AppRoot(viewModel: BleViewModel) {

    var connected by remember { mutableStateOf(false) }

    if (!connected) {

        ScanScreen(
            viewModel = viewModel,
            onDeviceClick = { device ->
                viewModel.connect(device)
                connected = true
            }
        )

    } else {

        HeartRateScreen(viewModel)
    }
}