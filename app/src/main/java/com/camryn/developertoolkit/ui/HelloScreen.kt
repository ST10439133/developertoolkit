package com.camryn.developertoolkit.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.camryn.developertoolkit.viewmodel.ClientViewModel

@Composable
fun HelloScreen(
    clientVm: ClientViewModel,
    onBack: () -> Unit
) {
    val state = clientVm.uiState.collectAsState().value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Welcome", style = MaterialTheme.typography.headlineMedium)

        Spacer(Modifier.height(20.dp))

        Text(
            text = "Hello, ${state.name} ${state.surname}",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(Modifier.height(24.dp))

        OutlinedButton(onClick = onBack) {
            Text("Back")
        }
    }
}