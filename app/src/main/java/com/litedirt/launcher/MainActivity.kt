package com.litedirt.launcher

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

internal val Versions = listOf("1.21.4", "1.20.1", "1.16.5")

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(7, 17, 26)
        window.navigationBarColor = android.graphics.Color.rgb(7, 17, 26)
        setContent { LauncherApp() }
    }
}

private enum class Destination(val label: String, val glyph: WindGlyph) {
    Home("Home", WindGlyph.Home),
    Versions("Versions", WindGlyph.Versions),
    Library("Library", WindGlyph.Library),
    Settings("Settings", WindGlyph.Settings),
}

@Composable
private fun LauncherApp() {
    var destination by rememberSaveable { mutableStateOf(Destination.Home) }
    var selectedVersion by rememberSaveable { mutableStateOf(Versions.first()) }
    var playerName by rememberSaveable { mutableStateOf("Player") }
    var showProfile by remember { mutableStateOf(false) }
    var showLaunchInfo by remember { mutableStateOf(false) }
    var renderer by rememberSaveable { mutableStateOf("Mojo · LTW") }
    var keepSignedIn by rememberSaveable { mutableStateOf(true) }
    var notifications by rememberSaveable { mutableStateOf(false) }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Aqua,
            onPrimary = Ink,
            secondary = Mint,
            background = Night,
            surface = PanelRaised,
            onSurface = TextPrimary,
            onSurfaceVariant = Muted,
        ),
    ) {
        Box(Modifier.fillMaxSize()) {
            WindBackground()
            Scaffold(
                containerColor = Color.Transparent,
                topBar = { WindHeader(playerName) { showProfile = true } },
                bottomBar = {
                    WindNavigationBar(destination) { destination = it }
                },
            ) { padding ->
                Box(Modifier.fillMaxSize().padding(padding)) {
                    when (destination) {
                        Destination.Home -> HomeScreen(
                            playerName = playerName,
                            selectedVersion = selectedVersion,
                            renderer = renderer,
                            onVersionClick = { destination = Destination.Versions },
                            onLaunchClick = { showLaunchInfo = true },
                            onVersionsClick = { destination = Destination.Versions },
                            onLibraryClick = { destination = Destination.Library },
                            onRendererChange = { renderer = it },
                        )
                        Destination.Versions -> ZalithVersionScreen(
                            selectedVersion = selectedVersion,
                            onInstallClick = { selectedVersion = it },
                        )
                        Destination.Library -> ZalithDownloadScreen()
                        Destination.Settings -> SettingsScreen(
                            renderer = renderer,
                            onRendererChange = { renderer = it },
                            keepSignedIn = keepSignedIn,
                            onKeepSignedInChange = { keepSignedIn = it },
                            notifications = notifications,
                            onNotificationsChange = { notifications = it },
                        )
                    }
                }
            }
        }

        if (showProfile) {
            ProfileDialog(
                currentName = playerName,
                onDismiss = { showProfile = false },
                onSave = {
                    playerName = it.trim().ifBlank { "Player" }
                    showProfile = false
                },
            )
        }
        if (showLaunchInfo) {
            AlertDialog(
                onDismissRequest = { showLaunchInfo = false },
                title = { Text("Runtime connection in progress") },
                text = {
                    Text(
                        "This WindUI screen is a design preview. The release APK runs the Zalith-based launcher; profile, renderer, and library controls here are not connected to its game runtime yet.",
                        color = Muted,
                    )
                },
                confirmButton = {
                    TextButton(onClick = { showLaunchInfo = false }) { Text("Got it") }
                },
                containerColor = PanelRaised,
                titleContentColor = TextPrimary,
            )
        }
    }
}

@Composable
private fun WindHeader(playerName: String, onProfileClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp, top = 10.dp, bottom = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        BrandMark(Modifier.size(42.dp))
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f)) {
            Text("LITEDIRT", color = Aqua, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.2.sp)
            Text("Launcher", color = TextPrimary, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
        }
        Surface(
            onClick = onProfileClick,
            shape = CircleShape,
            color = PanelRaised,
            border = androidx.compose.foundation.BorderStroke(1.dp, GlassLine),
        ) {
            Box(Modifier.size(42.dp), contentAlignment = Alignment.Center) {
                Text(playerName.take(1).uppercase(), color = Mint, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun WindNavigationBar(selected: Destination, onSelect: (Destination) -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp),
        shape = RoundedCornerShape(24.dp),
        color = Panel.copy(alpha = 0.96f),
        border = androidx.compose.foundation.BorderStroke(1.dp, GlassLine),
        shadowElevation = 18.dp,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 5.dp, vertical = 5.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Destination.entries.forEach { item ->
                val isSelected = selected == item
                Surface(
                    onClick = { onSelect(item) },
                    shape = RoundedCornerShape(18.dp),
                    color = if (isSelected) Aqua.copy(alpha = 0.13f) else Color.Transparent,
                    modifier = Modifier.weight(1f),
                ) {
                    Column(
                        modifier = Modifier.height(54.dp).padding(vertical = 5.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                    ) {
                        WindGlyphIcon(item.glyph, Modifier.size(21.dp), if (isSelected) Aqua else Muted, item.label)
                        Spacer(Modifier.height(2.dp))
                        Text(item.label, color = if (isSelected) Aqua else Muted, fontSize = 10.sp, fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal)
                    }
                }
            }
        }
    }
}

@Composable
internal fun ProfileDialog(currentName: String, onDismiss: () -> Unit, onSave: (String) -> Unit) {
    var name by remember(currentName) { mutableStateOf(currentName) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Local profile") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Choose a display name for this preview. Account sign-in is not connected.", color = Muted)
                androidx.compose.material3.OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Player name") },
                    singleLine = true,
                )
            }
        },
        confirmButton = { TextButton(onClick = { onSave(name) }) { Text("Save") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } },
        containerColor = PanelRaised,
        titleContentColor = TextPrimary,
    )
}
