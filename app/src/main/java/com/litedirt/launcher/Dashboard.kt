package com.litedirt.launcher

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
internal fun DashboardScreen(
    playerName: String,
    selectedVersion: String,
    onVersionChange: (String) -> Unit,
    onPlay: () -> Unit,
    onAccounts: () -> Unit,
    onMods: () -> Unit,
    onTouchControls: () -> Unit,
) {
    BoxWithConstraints(Modifier.fillMaxSize()) {
        val wide = maxWidth >= 820.dp
        Column(
            Modifier.fillMaxSize().padding(horizontal = if (wide) 22.dp else 15.dp, vertical = 13.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Box(
                Modifier
                    .fillMaxWidth()
                    .weight(if (wide) 1f else 0f, fill = wide)
                    .heightIn(min = if (wide) 300.dp else 0.dp)
                    .then(if (wide) Modifier else Modifier.height(350.dp)),
            ) {
                GameHero(
                    selectedVersion = selectedVersion,
                    onVersionChange = onVersionChange,
                    onPlay = onPlay,
                    wide = wide,
                )
            }
            if (wide) {
                Row(Modifier.fillMaxWidth().height(132.dp), horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                    DashboardInfoCard(
                        modifier = Modifier.weight(1f).fillMaxHeight(),
                        title = "Account",
                        value = playerName.ifBlank { "Local profile" },
                        detail = "Local profile · sign-in not connected",
                        glyph = WindGlyph.Account,
                        action = "Profiles",
                        onClick = onAccounts,
                    )
                    DashboardInfoCard(
                        modifier = Modifier.weight(1f).fillMaxHeight(),
                        title = "Mods & Addons",
                        value = "Manage game content",
                        detail = "Browse mods, packs, worlds & shaders",
                        glyph = WindGlyph.Cube,
                        action = "Open library",
                        onClick = onMods,
                    )
                    DashboardInfoCard(
                        modifier = Modifier.weight(1f).fillMaxHeight(),
                        title = "Touch Controls",
                        value = "Mobile layout",
                        detail = "On-screen control setup",
                        glyph = WindGlyph.Touch,
                        action = "Preview",
                        onClick = onTouchControls,
                    )
                }
            } else {
                Row(
                    Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    DashboardInfoCard(
                        modifier = Modifier.width(235.dp).height(132.dp),
                        title = "Account",
                        value = playerName.ifBlank { "Local profile" },
                        detail = "Local profile · sign-in not connected",
                        glyph = WindGlyph.Account,
                        action = "Profiles",
                        onClick = onAccounts,
                    )
                    DashboardInfoCard(
                        modifier = Modifier.width(235.dp).height(132.dp),
                        title = "Mods & Addons",
                        value = "Manage game content",
                        detail = "Browse mods, packs & shaders",
                        glyph = WindGlyph.Cube,
                        action = "Open library",
                        onClick = onMods,
                    )
                    DashboardInfoCard(
                        modifier = Modifier.width(235.dp).height(132.dp),
                        title = "Touch Controls",
                        value = "Mobile layout",
                        detail = "On-screen control setup",
                        glyph = WindGlyph.Touch,
                        action = "Customize",
                        onClick = onTouchControls,
                    )
                }
                Text(
                    "WindUI preview · runtime connection in progress",
                    color = Muted,
                    fontSize = 10.sp,
                    modifier = Modifier.align(Alignment.CenterHorizontally).padding(top = 5.dp),
                )
            }
        }
    }
}

@Composable
private fun GameHero(
    selectedVersion: String,
    onVersionChange: (String) -> Unit,
    onPlay: () -> Unit,
    wide: Boolean,
) {
    var versionsOpen by rememberSaveable { mutableStateOf(false) }
    val versionOptions = listOf("1.21.4", "1.20.1", "1.16.5")
    Box(
        Modifier.fillMaxSize()
            .clip(RoundedCornerShape(if (wide) 26.dp else 22.dp))
            .border(1.dp, Color(0x7796A9B8), RoundedCornerShape(if (wide) 26.dp else 22.dp)),
    ) {
        VoxelLandscape(Modifier.fillMaxSize())
        Box(
            Modifier.fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        0f to Color.Transparent,
                        0.35f to Color(0x1807131F),
                        1f to Color(0xE807111A),
                    ),
                ),
        )
        if (wide) {
            Row(
                Modifier.align(Alignment.BottomStart).fillMaxWidth().padding(horizontal = 24.dp, vertical = 21.dp),
                verticalAlignment = Alignment.Bottom,
            ) {
                Column(Modifier.weight(1f)) {
                    Text("MINECRAFT JAVA EDITION", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(5.dp))
                    Text("Sample profile · game runtime not connected", color = Color(0xFFD0D7DE), fontSize = 13.sp)
                }
                VersionPicker(selectedVersion, versionOptions, versionsOpen, { versionsOpen = it }, onVersionChange)
                Spacer(Modifier.width(10.dp))
                PlayButton(onPlay)
            }
        } else {
            Column(
                Modifier.align(Alignment.BottomStart).fillMaxWidth().padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Text("MINECRAFT JAVA EDITION", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Bold)
                Text("Sample profile · game runtime not connected", color = Color(0xFFD0D7DE), fontSize = 12.sp)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.weight(1f)) {
                        VersionPicker(selectedVersion, versionOptions, versionsOpen, { versionsOpen = it }, onVersionChange)
                    }
                    Spacer(Modifier.width(10.dp))
                    PlayButton(onPlay)
                }
            }
        }
    }
}

@Composable
private fun VersionPicker(
    selectedVersion: String,
    versions: List<String>,
    expanded: Boolean,
    onExpandedChange: (Boolean) -> Unit,
    onVersionChange: (String) -> Unit,
) {
    Box {
        Surface(
            onClick = { onExpandedChange(true) },
            shape = RoundedCornerShape(13.dp),
            color = Color(0xD91B2732),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x7793A7B8)),
        ) {
            Row(Modifier.padding(horizontal = 13.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("$selectedVersion · sample", color = Color.White, fontSize = 12.sp, maxLines = 1)
                Spacer(Modifier.width(7.dp))
                WindGlyphIcon(WindGlyph.Chevron, Modifier.size(16.dp), Color.White)
            }
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { onExpandedChange(false) }) {
            versions.forEach { version ->
                DropdownMenuItem(
                    text = { Text("$version · sample profile") },
                    onClick = {
                        onVersionChange(version)
                        onExpandedChange(false)
                    },
                )
            }
        }
    }
}

@Composable
private fun PlayButton(onClick: () -> Unit) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(15.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xCC2B4658), contentColor = Color.White),
        border = androidx.compose.foundation.BorderStroke(1.5.dp, Color(0xFFB8E5FF)),
    ) {
        WindGlyphIcon(WindGlyph.Play, Modifier.size(19.dp), Color.White)
        Spacer(Modifier.width(7.dp))
        Text("PLAY", fontSize = 14.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
    }
}

@Composable
private fun DashboardInfoCard(
    modifier: Modifier,
    title: String,
    value: String,
    detail: String,
    glyph: WindGlyph,
    action: String,
    onClick: () -> Unit,
) {
    Surface(
        modifier = modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(19.dp),
        color = Color(0xD91B2732),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x668D9AA8)),
    ) {
        Column(Modifier.fillMaxSize().padding(horizontal = 15.dp, vertical = 12.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                WindGlyphIcon(glyph, Modifier.size(20.dp), Color(0xFFB9D2E0))
                Spacer(Modifier.width(8.dp))
                Text(title, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, modifier = Modifier.weight(1f))
                Text(action, color = Color(0xFFD4E3ED), fontSize = 10.sp)
            }
            Text(value, color = Color(0xFFF0F4F7), fontSize = 13.sp, fontWeight = FontWeight.Medium, maxLines = 1)
            Text(detail, color = Color(0xFFAEBCC8), fontSize = 10.sp, maxLines = 2, lineHeight = 14.sp)
        }
    }
}

@Composable
internal fun VoxelLandscape(modifier: Modifier = Modifier) {
    Canvas(modifier) {
        drawRect(Brush.verticalGradient(listOf(Color(0xFF7089A1), Color(0xFFEDC99B), Color(0xFF536953))))
        val sun = Offset(size.width * 0.83f, size.height * 0.22f)
        drawCircle(Color(0xFFFFE7B5).copy(alpha = 0.86f), radius = size.minDimension * 0.085f, center = sun)
        drawMountain(
            listOf(0f to .54f, .14f to .27f, .22f to .43f, .31f to .19f, .42f to .52f, .53f to .34f, .64f to .57f, .75f to .28f, .9f to .51f, 1f to .36f, 1f to .74f, 0f to .74f),
            Color(0xFF667783),
        )
        drawMountain(
            listOf(0f to .65f, .12f to .44f, .23f to .61f, .36f to .39f, .48f to .64f, .62f to .43f, .76f to .63f, .89f to .38f, 1f to .6f, 1f to .82f, 0f to .82f),
            Color(0xFF536657),
        )
        drawRect(Color(0xFF405A44), topLeft = Offset(0f, size.height * .64f), size = Size(size.width, size.height * .36f))
        drawRect(Color(0xFF405F70), topLeft = Offset(size.width * .38f, size.height * .74f), size = Size(size.width * .28f, size.height * .12f))
        drawRect(Color(0xFF557B88), topLeft = Offset(size.width * .44f, size.height * .79f), size = Size(size.width * .21f, size.height * .045f))
        val blocks = listOf(
            Triple(.08f, .57f, Color(0xFF5F764C)), Triple(.13f, .62f, Color(0xFF708657)),
            Triple(.24f, .68f, Color(0xFF496344)), Triple(.31f, .61f, Color(0xFF6D8150)),
            Triple(.71f, .67f, Color(0xFF657D4C)), Triple(.79f, .6f, Color(0xFF718654)),
            Triple(.89f, .69f, Color(0xFF506A46)), Triple(.94f, .61f, Color(0xFF788B58)),
            Triple(.37f, .64f, Color(0xFF8A7659)), Triple(.65f, .62f, Color(0xFF8A7659)),
        )
        blocks.forEach { (x, y, color) ->
            val w = size.width * if (x < .2f || x > .85f) .075f else .06f
            val h = size.height * .07f
            drawRect(color, Offset(size.width * x, size.height * y), Size(w, h))
            drawRect(color.copy(alpha = .8f), Offset(size.width * x, size.height * y - h * .72f), Size(w, h * .72f))
        }
        drawTree(.055f, .66f, .115f)
        drawTree(.19f, .68f, .09f)
        drawTree(.77f, .66f, .1f)
        drawTree(.92f, .67f, .13f)
        drawRect(
            Brush.verticalGradient(listOf(Color.Transparent, Color(0x16081119))),
            topLeft = Offset.Zero,
            size = size,
        )
    }
}

@Composable
internal fun AccountsScreen(playerName: String, onEdit: () -> Unit) {
    Column(
        Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 17.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        ScreenHeading("Accounts", "Manage the local profile shown in this preview.")
        GlassPanel(Modifier.fillMaxWidth(), RoundedCornerShape(20.dp)) {
            Row(
                Modifier.fillMaxWidth().padding(17.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Surface(
                    shape = RoundedCornerShape(13.dp),
                    color = Color(0xFF344657),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x7796A9B8)),
                ) {
                    Box(Modifier.size(50.dp), contentAlignment = Alignment.Center) {
                        Text(playerName.take(1).uppercase(), color = Color.White, fontWeight = FontWeight.Bold, fontSize = 21.sp)
                    }
                }
                Spacer(Modifier.width(13.dp))
                Column(Modifier.weight(1f)) {
                    Text(playerName, color = TextPrimary, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                    Text("Local display profile", color = Muted, fontSize = 11.sp)
                    Text("Microsoft sign-in is not connected.", color = Muted, fontSize = 10.sp)
                }
                TextButton(onClick = onEdit) { Text("Edit name") }
            }
        }
        Text("No online status or account connection is reported by this UI preview.", color = Muted, fontSize = 11.sp, lineHeight = 16.sp)
    }
}

private fun DrawScope.drawMountain(points: List<Pair<Float, Float>>, color: Color) {
    val path = Path()
    points.forEachIndexed { index, (x, y) ->
        val point = Offset(size.width * x, size.height * y)
        if (index == 0) path.moveTo(point.x, point.y) else path.lineTo(point.x, point.y)
    }
    path.close()
    drawPath(path, color)
    val snow = Path().apply {
        points.filterIndexed { index, _ -> index < 5 }.forEachIndexed { index, (x, y) ->
            val point = Offset(size.width * x, size.height * (y + .045f))
            if (index == 0) moveTo(point.x, point.y) else lineTo(point.x, point.y)
        }
    }
    drawPath(snow, Color(0xFFCAD0CC).copy(alpha = .35f), style = Stroke(width = size.height * .008f))
}

private fun DrawScope.drawTree(x: Float, y: Float, scale: Float) {
    val trunkWidth = size.width * scale * .14f
    val trunkHeight = size.height * scale * .55f
    val trunkX = size.width * x
    val trunkY = size.height * y
    drawRect(Color(0xFF554A3B), Offset(trunkX, trunkY), Size(trunkWidth, trunkHeight))
    val leaf = Color(0xFF344D39)
    val leafLight = Color(0xFF536B43)
    val blockW = size.width * scale * .37f
    val blockH = size.height * scale * .27f
    drawRect(leaf, Offset(trunkX - blockW * .34f, trunkY - blockH), Size(blockW, blockH))
    drawRect(leafLight, Offset(trunkX + blockW * .24f, trunkY - blockH * 1.65f), Size(blockW, blockH))
    drawRect(leaf, Offset(trunkX - blockW * .12f, trunkY - blockH * 2.1f), Size(blockW, blockH))
    drawRect(leaf.copy(alpha = .8f), Offset(trunkX - blockW * .7f, trunkY - blockH * .45f), Size(blockW * .5f, blockH * .65f))
}
