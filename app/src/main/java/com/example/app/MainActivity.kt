package com.example.app

import android.R.attr.type
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

import androidx.navigation.compose.rememberNavController
import com.exemplo.app.data.PreferencesRepository
import com.example.app.uii.LoginScreen
import com.example.app.uii.WelcomeScreen
import com.example.app.uii.SettingsScreen
import kotlinx.coroutines.launch
import androidx.navigation.navArgument

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val appCtx = LocalContext.current
            val repo = remember { PreferencesRepository(appCtx) }
            val dark by repo.darkTheme.collectAsState(initial = false)

            MaterialTheme(colorScheme = if (dark) darkColorScheme() else lightColorScheme()) {
                val nav = rememberNavController()
                NavHost(navController = nav, startDestination = "login") {
                    composable("login") {
                        val scope = rememberCoroutineScope()
                        LoginScreen(
                            onSubmit = { name -> nav.navigate("welcome/$name") },
                            saveName = { name -> scope.launch { repo.setName(name) } },
                            repo = repo,
                            goSettings = { nav.navigate("settings") }
                        )
                    }
                    composable(
                        route = "welcome/{username}",
                        arguments = listOf(navArgument("username") { type = NavType.StringType })
                    ) { backStackEntry ->
                        val user = backStackEntry.arguments?.getString("username").orEmpty()
                        WelcomeScreen(
                            userName = user,
                            onGoSettings = { nav.navigate("settings") },
                            onLogout = { nav.popBackStack(route = "login", inclusive = false) }
                        )
                    }
                    composable("settings") {
                        SettingsScreen(
                            repo = repo,
                            onBack = { nav.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}