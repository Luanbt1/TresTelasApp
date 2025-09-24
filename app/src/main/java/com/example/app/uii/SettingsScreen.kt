package com.example.app.uii

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.exemplo.app.data.PreferencesRepository
import kotlinx.coroutines.launch

@Composable
fun SettingsScreen(
    repo: PreferencesRepository,
    onBack: () -> Unit
) {
    val scope = rememberCoroutineScope()
    val dark by repo.darkTheme.collectAsState(initial = false)
    val notif by repo.notifications.collectAsState(initial = true)
    val name by repo.name.collectAsState(initial = "")

    Scaffold(topBar = {
        SmallTopAppBar(navigationIcon = {
            IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, contentDescription = "voltar") }
        })
    }) { inner ->
        Column(
            modifier = Modifier
                .padding(inner)
                .padding(24.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(text = "Preferências do usuário", style = MaterialTheme.typography.titleMedium)

            OutlinedTextField(
                value = name,
                onValueChange = { new -> scope.launch { repo.setName(new) } },
                label = { Text("Nome") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Tema escuro")
                Switch(checked = dark, onCheckedChange = { scope.launch { repo.setDarkTheme(it) } })
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Notificações")
                Switch(checked = notif, onCheckedChange = { scope.launch { repo.setNotifications(it) } })
            }

            Spacer(Modifier.height(12.dp))
            Text(
                "As mudanças são salvas automaticamente com DataStore.",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}