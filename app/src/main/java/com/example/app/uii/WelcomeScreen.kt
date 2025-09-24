package com.example.app.uii

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun WelcomeScreen(
    userName: String,
    onGoSettings: () -> Unit,
    onLogout: () -> Unit
) {
    Scaffold(topBar = { SmallTopAppBar() { Text("Bem-vindo") } }) { inner ->
        Column(
            modifier = Modifier
                .padding(inner)
                .padding(24.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Olá, $userName!", style = MaterialTheme.typography.headlineMedium)
            Spacer(Modifier.height(24.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedButton(onClick = onGoSettings) { Text("Configurações") }
                Button(onClick = onLogout) { Text("Sair") }
            }
        }
    }
}