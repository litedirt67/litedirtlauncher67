package com.litedirt.launcher

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

internal val Night = Color(0xFF07111A)
internal val Panel = Color(0xD9162530)
internal val PanelRaised = Color(0xE51D303A)
internal val Ink = Color(0xFF07111A)
internal val TextPrimary = Color(0xFFEAF6F5)
internal val Muted = Color(0xFF91A9AE)
internal val Aqua = Color(0xFF73E9D4)
internal val Mint = Color(0xFFB4F18B)
internal val Violet = Color(0xFF9E9EFF)
internal val GlassLine = Color(0x29FFFFFF)

internal enum class WindGlyph {
    Home, Versions, Library, Settings, Play, Download, Profile, Chevron, Check,
    Search, Spark, Cube, Back, Mods, Globe, Shader, Folder, Plus
}

@Composable
internal fun WindBackground(modifier: Modifier = Modifier) {
    val transition = rememberInfiniteTransition(label = "fluid-background")
    val drift by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 9000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "fluid-drift",
    )
    Canvas(modifier.fillMaxSize()) {
        drawRect(Brush.verticalGradient(listOf(Color(0xFF0A1921), Night, Color(0xFF0B111B))))
        val firstCenter = androidx.compose.ui.geometry.Offset(size.width * (0.12f + drift * 0.22f), size.height * 0.12f)
        val secondCenter = androidx.compose.ui.geometry.Offset(size.width * (0.92f - drift * 0.16f), size.height * 0.56f)
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Aqua.copy(alpha = 0.18f), Aqua.copy(alpha = 0.045f), Color.Transparent),
                center = firstCenter,
                radius = size.minDimension * 0.72f,
            ),
            radius = size.minDimension * 0.72f,
            center = firstCenter,
        )
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Violet.copy(alpha = 0.12f), Violet.copy(alpha = 0.035f), Color.Transparent),
                center = secondCenter,
                radius = size.minDimension * 0.62f,
            ),
            radius = size.minDimension * 0.62f,
            center = secondCenter,
        )
    }
}

@Composable
internal fun GlassPanel(
    modifier: Modifier = Modifier,
    shape: RoundedCornerShape = RoundedCornerShape(24.dp),
    content: @Composable BoxScope.() -> Unit,
) {
    Surface(
        modifier = modifier.border(1.dp, GlassLine, shape),
        shape = shape,
        color = Panel,
        shadowElevation = 12.dp,
    ) {
        Box(contentAlignment = Alignment.Center, content = content)
    }
}

@Composable
internal fun BrandMark(modifier: Modifier = Modifier) {
    androidx.compose.foundation.Image(
        painter = painterResource(R.drawable.litedirt_launcher_mark),
        contentDescription = "litedirtLauncher mark",
        modifier = modifier,
    )
}

@Composable
internal fun WindGlyphIcon(
    glyph: WindGlyph,
    modifier: Modifier = Modifier,
    tint: Color = TextPrimary,
    description: String? = null,
) {
    Canvas(
        modifier.semantics {
            if (description != null) contentDescription = description
        },
    ) {
        val unit = size.minDimension / 24f
        val ox = (size.width - size.minDimension) / 2f
        val oy = (size.height - size.minDimension) / 2f
        translate(ox, oy) {
            scale(unit, unit, pivot = androidx.compose.ui.geometry.Offset.Zero) {
                val line = Stroke(width = 1.8f, cap = StrokeCap.Round, join = StrokeJoin.Round)
                fun path(vararg points: Float): Path = Path().apply {
                    if (points.size >= 4) {
                        moveTo(points[0], points[1])
                        for (i in 2 until points.size step 2) lineTo(points[i], points[i + 1])
                    }
                }
                fun segment(x1: Float, y1: Float, x2: Float, y2: Float) {
                    drawLine(tint, androidx.compose.ui.geometry.Offset(x1, y1), androidx.compose.ui.geometry.Offset(x2, y2), 1.8f, cap = StrokeCap.Round)
                }
                when (glyph) {
                    WindGlyph.Home -> {
                        drawPath(path(3f, 11f, 12f, 4f, 21f, 11f, 19f, 11f, 19f, 20f, 14f, 20f, 14f, 15f, 10f, 15f, 10f, 20f, 5f, 20f, 5f, 11f, 3f, 11f), tint, style = line)
                    }
                    WindGlyph.Versions -> {
                        listOf(7f, 12f, 17f).forEach { y ->
                            drawCircle(tint, 1f, androidx.compose.ui.geometry.Offset(5f, y))
                            segment(9f, y, 20f, y)
                        }
                    }
                    WindGlyph.Library -> {
                        drawRoundRect(tint, androidx.compose.ui.geometry.Offset(4f, 4f), androidx.compose.ui.geometry.Size(7f, 7f), androidx.compose.ui.geometry.CornerRadius(2f), style = line)
                        drawRoundRect(tint, androidx.compose.ui.geometry.Offset(13f, 4f), androidx.compose.ui.geometry.Size(7f, 7f), androidx.compose.ui.geometry.CornerRadius(2f), style = line)
                        drawRoundRect(tint, androidx.compose.ui.geometry.Offset(4f, 13f), androidx.compose.ui.geometry.Size(7f, 7f), androidx.compose.ui.geometry.CornerRadius(2f), style = line)
                        drawRoundRect(tint, androidx.compose.ui.geometry.Offset(13f, 13f), androidx.compose.ui.geometry.Size(7f, 7f), androidx.compose.ui.geometry.CornerRadius(2f), style = line)
                    }
                    WindGlyph.Settings -> {
                        drawCircle(tint, 7.5f, androidx.compose.ui.geometry.Offset(12f, 12f), style = line)
                        drawCircle(tint, 2.3f, androidx.compose.ui.geometry.Offset(12f, 12f), style = line)
                        listOf(0f, 45f, 90f, 135f).forEach { angle ->
                            val radians = Math.toRadians(angle.toDouble())
                            val dx = kotlin.math.cos(radians).toFloat()
                            val dy = kotlin.math.sin(radians).toFloat()
                            segment(12f - dx * 10f, 12f - dy * 10f, 12f + dx * 10f, 12f + dy * 10f)
                        }
                    }
                    WindGlyph.Play -> drawPath(path(8f, 5f, 19f, 12f, 8f, 19f, 8f, 5f), tint)
                    WindGlyph.Download -> {
                        segment(12f, 4f, 12f, 15f)
                        drawPath(path(7f, 11f, 12f, 16f, 17f, 11f), tint, style = line)
                        drawRoundRect(tint, androidx.compose.ui.geometry.Offset(4f, 18f), androidx.compose.ui.geometry.Size(16f, 2f), androidx.compose.ui.geometry.CornerRadius(1f))
                    }
                    WindGlyph.Profile -> {
                        drawCircle(tint, 3.5f, androidx.compose.ui.geometry.Offset(12f, 8f), style = line)
                        drawArc(tint, 200f, 140f, false, androidx.compose.ui.geometry.Offset(4f, 12f), androidx.compose.ui.geometry.Size(16f, 11f), style = line)
                    }
                    WindGlyph.Chevron -> drawPath(path(9f, 6f, 15f, 12f, 9f, 18f), tint, style = line)
                    WindGlyph.Check -> drawPath(path(5f, 12f, 10f, 17f, 19f, 7f), tint, style = line)
                    WindGlyph.Search -> {
                        drawCircle(tint, 6.5f, androidx.compose.ui.geometry.Offset(10.5f, 10.5f), style = line)
                        segment(15.5f, 15.5f, 21f, 21f)
                    }
                    WindGlyph.Spark -> {
                        drawPath(path(12f, 2f, 14f, 9f, 22f, 12f, 14f, 15f, 12f, 22f, 10f, 15f, 2f, 12f, 10f, 9f, 12f, 2f), tint, style = line)
                    }
                    WindGlyph.Cube -> {
                        drawPath(path(12f, 3f, 20f, 7.5f, 20f, 16.5f, 12f, 21f, 4f, 16.5f, 4f, 7.5f, 12f, 3f), tint, style = line)
                        segment(4f, 7.5f, 12f, 12f)
                        segment(20f, 7.5f, 12f, 12f)
                        segment(12f, 12f, 12f, 21f)
                    }
                    WindGlyph.Back -> drawPath(path(15f, 5f, 8f, 12f, 15f, 19f), tint, style = line)
                    WindGlyph.Mods -> {
                        drawRoundRect(tint, androidx.compose.ui.geometry.Offset(4f, 4f), androidx.compose.ui.geometry.Size(16f, 16f), androidx.compose.ui.geometry.CornerRadius(4f), style = line)
                        segment(8f, 9f, 16f, 9f)
                        segment(8f, 15f, 16f, 15f)
                    }
                    WindGlyph.Globe -> {
                        drawCircle(tint, 9f, androidx.compose.ui.geometry.Offset(12f, 12f), style = line)
                        drawOval(tint, androidx.compose.ui.geometry.Offset(8f, 3f), androidx.compose.ui.geometry.Size(8f, 18f), style = line)
                        segment(3f, 12f, 21f, 12f)
                    }
                    WindGlyph.Shader -> {
                        drawPath(path(12f, 3f, 20f, 12f, 12f, 21f, 4f, 12f, 12f, 3f), tint, style = line)
                        drawCircle(tint, 1.5f, androidx.compose.ui.geometry.Offset(12f, 12f))
                    }
                    WindGlyph.Folder -> {
                        drawPath(path(3f, 7f, 3f, 18f, 21f, 18f, 21f, 7f, 12f, 7f, 10f, 5f, 3f, 5f, 3f, 7f), tint, style = line)
                    }
                    WindGlyph.Plus -> {
                        segment(12f, 5f, 12f, 19f)
                        segment(5f, 12f, 19f, 12f)
                    }
                }
            }
        }
    }
}

@Composable
internal fun GlassChip(
    label: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    color: Color = Aqua,
    horizontalPadding: Dp = 10.dp,
) {
    Surface(
        modifier = modifier.border(1.dp, color.copy(alpha = 0.24f), RoundedCornerShape(100.dp)),
        shape = RoundedCornerShape(100.dp),
        color = color.copy(alpha = 0.09f),
        contentColor = color,
    ) {
        Box(contentAlignment = Alignment.Center) {
            androidx.compose.foundation.layout.Row(
                Modifier.padding(horizontal = horizontalPadding, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                content = { label() },
            )
        }
    }
}
