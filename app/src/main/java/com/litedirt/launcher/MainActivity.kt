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
import androidx.compose.ui.unit.dp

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
            Column(Modifier.fillMaxSize().padding(padding)) {
                Header(playerName, onProfileClick = { dialog = ActiveDialog.Profile })
                Box(Modifier.fillMaxSize()) {
                    when (destination) {
                        Destination.Home -> HomeScreen(
                            playerName = playerName,
                            selectedVersion = selectedVersion,
                            onVersionClick = { dialog = ActiveDialog.Version },
                            onLaunchClick = { dialog = ActiveDialog.Launch },
                            onVersionsClick = { destination = Destination.Versions },
                            onLibraryClick = { destination = Destination.Library },
                        )
                        Destination.Versions -> VersionsScreen(selectedVersion) { selectedVersion = it }
                        Destination.Library -> LibraryScreen { destination = Destination.Versions }
                        Destination.Settings -> SettingsScreen(
                            keepSignedIn = keepSignedIn,
                            onKeepSignedInChange = { keepSignedIn = it },
                            notifications = notifications,
                            onNotificationsChange = { notifications = it },
                        )
                    }
                }
            }
        }

        when (dialog) {
            ActiveDialog.Version -> AlertDialog(
                onDismissRequest = { dialog = null },
                title = { Text("Choose a version") },
                text = {
                    Column {
                        Versions.forEach { version ->
                            TextButton(
                                onClick = { selectedVersion = version; dialog = null },
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                Text(version, modifier = Modifier.weight(1f))
                                if (version == selectedVersion) Icon(Icons.Filled.Check, contentDescription = "Selected")
                            }
                        }
                        Text("Preview profiles only — game files are not installed yet.", color = Muted)
                    }
                },
                confirmButton = { TextButton(onClick = { dialog = null }) { Text("Close") } },
                containerColor = PanelRaised,
            )
            ActiveDialog.Profile -> ProfileDialog(
                currentName = playerName,
                onDismiss = { dialog = null },
                onSave = { playerName = it.trim().ifBlank { "Player" }; dialog = null },
            )
            ActiveDialog.Launch -> AlertDialog(
                onDismissRequest = { dialog = null },
                title = { Text("Launcher engine not connected") },
                text = {
                    Text("This is the new litedirtLauncher interface. Pojav-compatible runtime and account integration still need to be added before games can launch.")
                },
                confirmButton = { TextButton(onClick = { dialog = null }) { Text("Got it") } },
                containerColor = PanelRaised,
            )
            null -> Unit
        }
    }
}
