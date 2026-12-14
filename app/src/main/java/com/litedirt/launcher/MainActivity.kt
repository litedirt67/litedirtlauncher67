package com.litedirt.launcher

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

internal val Ink = Color(0xFF101411)
internal val Panel = Color(0xFF1A211C)
internal val PanelRaised = Color(0xFF222B25)
internal val Lime = Color(0xFFB4EA58)
internal val Muted = Color(0xFF9BA69C)
internal val Versions = listOf("1.21.4", "1.20.1", "1.16.5")

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { LauncherApp() }
    }
}

private enum class Destination(val label: String, val icon: ImageVector) {
    Home("Home", Icons.Filled.Home),
    Versions("Versions", Icons.Filled.ViewList),
    Library("Library", Icons.Filled.FolderOpen),
    Settings("Settings", Icons.Filled.Settings),
}

private enum class ActiveDialog { Version, Profile, Launch }

@Composable
private fun LauncherApp() {
    var destination by rememberSaveable { mutableStateOf(Destination.Home) }
    var selectedVersion by rememberSaveable { mutableStateOf(Versions.first()) }
    var playerName by rememberSaveable { mutableStateOf("Player") }
    var dialog by remember { mutableStateOf<ActiveDialog?>(null) }
    var keepSignedIn by rememberSaveable { mutableStateOf(true) }
    var notifications by rememberSaveable { mutableStateOf(false) }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Lime,
            onPrimary = Ink,
            background = Ink,
            surface = Panel,
            onSurface = Color(0xFFF2F5EF),
            secondary = Lime,
        ),
    ) {
        Scaffold(
            containerColor = Ink,
            topBar = { ZalithTopBar("litedirtLauncher") },
            bottomBar = {
                NavigationBar(containerColor = Panel) {
                    Destination.entries.forEach { item ->
                        NavigationBarItem(
                            selected = destination == item,
                            onClick = { destination = item },
                            icon = { Icon(item.icon, contentDescription = item.label) },
                            label = { Text(item.label) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Lime,
                                selectedTextColor = Lime,
                                indicatorColor = PanelRaised,
                                unselectedIconColor = Muted,
                                unselectedTextColor = Muted,
                            ),
                        )
                    }
                }
            },
        ) { padding ->
            Box(Modifier.fillMaxSize().padding(padding)) {
                when (destination) {
                    Destination.Home -> HomeScreen(
                        playerName = playerName,
                        selectedVersion = selectedVersion,
                        onVersionClick = { destination = Destination.Versions },
                        onLaunchClick = { dialog = ActiveDialog.Launch },
                        onVersionsClick = { destination = Destination.Versions },
                        onLibraryClick = { destination = Destination.Library },
                    )
                    Destination.Versions -> ZalithVersionScreen { selectedVersion = it }
                    Destination.Library -> ZalithModInstallScreen { destination = Destination.Home }
                    Destination.Settings -> SettingsScreen(
                        keepSignedIn = keepSignedIn,
                        onKeepSignedInChange = { keepSignedIn = it },
                        notifications = notifications,
                        onNotificationsChange = { notifications = it },
                    )
                }
            }
        }

        when (dialog) {
            ActiveDialog.Launch -> AlertDialog(
                onDismissRequest = { dialog = null },
                title = { Text("Turnip renderer recommended") },
                text = { Text("Turnip + Vulkan is recommended for Adreno. Mojolauncher Mesa/LTW remains the compatibility fallback. Full runtime launch integration is still in progress.") },
                confirmButton = { TextButton(onClick = { dialog = null }) { Text("Continue") } },
                containerColor = PanelRaised,
            )
            ActiveDialog.Profile -> ProfileDialog(currentName = playerName, onDismiss = { dialog = null }, onSave = { playerName = it.trim().ifBlank { "Player" }; dialog = null })
            ActiveDialog.Version -> Unit
            null -> Unit
        }
    }
}
