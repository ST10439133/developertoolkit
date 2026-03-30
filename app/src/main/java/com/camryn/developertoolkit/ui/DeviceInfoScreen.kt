package com.camryn.developertoolkit.ui

import android.os.Build
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DeviceInfoScreen() {

    val androidVersion = Build.VERSION.RELEASE
    val sdk = Build.VERSION.SDK_INT
    val model = Build.MODEL

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text("Device Information", style = MaterialTheme.typography.headlineMedium)

        Text("Android Version: $androidVersion")
        Text("SDK Level: $sdk")
        Text("Device Model: $model")
    }
}