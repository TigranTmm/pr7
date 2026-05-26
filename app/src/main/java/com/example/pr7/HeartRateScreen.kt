package com.example.pr7

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.unit.sp

@Composable
fun HeartRateScreen(viewModel: BleViewModel) {

    val hr by viewModel.heartRate.collectAsState()

    Text(
        text = "Heart Rate: ${hr ?: "--"} bpm",
        fontSize = 28.sp
    )
}