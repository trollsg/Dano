package com.example.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.i18n.DanoStrings
import com.example.model.AppLanguage
import com.example.model.HugoMood
import com.example.model.WorldInfo
import com.example.ui.theme.DanishRed
import com.example.ui.theme.DanishRedDark
import com.example.ui.theme.DanoBg
import com.example.ui.theme.DanoBorder
import com.example.ui.theme.DanoGold
import com.example.ui.theme.DanoGoldDark
import com.example.ui.theme.DanoGreen
import com.example.ui.theme.DanoGreenDark
import com.example.ui.theme.DanoSky
import com.example.ui.theme.DanoSkyDark
import com.example.ui.theme.DanoTextSecondary
import com.example.ui.theme.DanoViolet
import com.example.ui.theme.DanoWhite
import com.example.ui.theme.World1Accent
import com.example.ui.theme.World1SkyBottom
import com.example.ui.theme.World1SkyTop
import com.example.ui.theme.World2Accent
import com.example.ui.theme.World2SkyBottom
import com.example.ui.theme.World2SkyTop
import com.example.ui.theme.World3Accent
import com.example.ui.theme.World3SkyBottom
import com.example.ui.theme.World3SkyTop
import com.example.ui.theme.World4Accent
import com.example.ui.theme.World4SkyBottom
import com.example.ui.theme.World4SkyTop
import com.example.ui.theme.World5Accent
import com.example.ui.theme.World5SkyBottom
import com.example.ui.theme.World5SkyTop
import kotlin.math.PI
import kotlin.math.sin

fun worldAccentColor(worldId: Int): Color = when (worldId) {
    1 -> World1Accent
    2 -> World2Accent
    3 -> World3Accent
    4 -> World4Accent
    else -> World5Accent
}

fun worldDarkLedgeColor(worldId: Int): Color = when (worldId) {
    1 -> DanishRedDark
    2 -> DanoSkyDark
    3 -> DanoGoldDark
    4 -> Color(0xFF6B21A8)
    else -> DanoGreenDark
}

/**
 * Full-screen living atmospheric backdrop rendered behind the winding S-curve map!
 * Each of the 5 worlds has its own ambient motion (snowflakes, Nyhavn silhouettes,
 * university motes, castle skyline, or undulating Aurora Borealis curtains).
 */
@Composable
fun WorldAtmosphericBackground(
    worldId: Int,
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "world_bg_ambient")
    val drift by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(9000, easing = LinearEasing), RepeatMode.Restart),
        label = "drift"
    )
    val pulse by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(4200, easing = LinearEasing), RepeatMode.Reverse),
        label = "pulse"
    )

    val topGlow = when (worldId) {
        1 -> Color(0xFF1A121C)
        2 -> Color(0xFF0E1B29)
        3 -> Color(0xFF1B1626)
        4 -> Color(0xFF181224)
        else -> Color(0xFF0A2126)
    }

    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        drawRect(Brush.verticalGradient(listOf(topGlow, DanoBg, DanoBg)))

        // Twinkling Nordic starfield shared subtly across dark skies
        for (i in 0 until 24) {
            val sx = ((i * 41 + 13) % 94 + 3) / 100f * w
            val sy = ((i * 29 + 7) % 88 + 4) / 100f * h
            val alpha = if (i % 2 == 0) 0.08f + pulse * 0.22f else 0.28f - pulse * 0.18f
            drawCircle(DanoWhite.copy(alpha = alpha), radius = 1.8f + (i % 3), center = Offset(sx, sy))
        }

        when (worldId) {
            1 -> {
                // Gently falling Nordic snowflakes + faint village pine & cottage silhouette at bottom
                for (i in 0 until 18) {
                    val fx = (((i * 53) % 96 + 2) / 100f + sin(drift * 2f * PI.toFloat() + i) * 0.025f) * w
                    val fy = (((drift + i * 0.13f) % 1f)) * h
                    drawCircle(DanoWhite.copy(alpha = 0.16f), radius = 2.5f + (i % 3) * 1.1f, center = Offset(fx, fy))
                }
                // Faint Nordic pine silhouettes
                val baseY = h * 0.96f
                listOf(0.08f, 0.20f, 0.82f, 0.93f).forEachIndexed { idx, px ->
                    val treeH = h * (0.10f + (idx % 2) * 0.04f)
                    val path = Path().apply {
                        moveTo(w * px, baseY - treeH)
                        lineTo(w * (px - 0.06f), baseY)
                        lineTo(w * (px + 0.06f), baseY)
                        close()
                    }
                    drawPath(path, DanishRed.copy(alpha = 0.06f))
                }
            }

            2 -> {
                // Subtle Copenhagen Nyhavn gabled house silhouettes + canal reflections
                val baseY = h * 0.92f
                val houseColors = listOf(DanishRed, DanoGold, DanoSky, DanoGreen)
                for (i in 0 until 6) {
                    val hx = w * (0.04f + i * 0.16f)
                    val hw = w * 0.14f
                    val hh = h * (0.11f + (i % 3) * 0.025f)
                    drawRect(houseColors[i % 4].copy(alpha = 0.06f), Offset(hx, baseY - hh), Size(hw, hh))
                    drawRect(DanoGold.copy(alpha = 0.09f + pulse * 0.06f), Offset(hx + hw * 0.35f, baseY - hh * 0.65f), Size(hw * 0.28f, hh * 0.22f))
                }
                // Shimmering water reflections
                for (r in 0..3) {
                    val ry = h * (0.28f + r * 0.18f)
                    val shift = sin(drift * 2f * PI.toFloat() + r) * 24f
                    drawLine(
                        DanoSky.copy(alpha = 0.07f),
                        Offset(w * 0.12f + shift, ry),
                        Offset(w * 0.44f + shift, ry),
                        strokeWidth = 4f,
                        cap = StrokeCap.Round
                    )
                }
            }

            3 -> {
                // Soft rising golden study motes + faint university dome outline
                for (i in 0 until 14) {
                    val mx = ((i * 67 + 9) % 92 + 4) / 100f * w
                    val my = (1f - ((drift * 0.7f + i * 0.17f) % 1f)) * h
                    drawCircle(DanoGold.copy(alpha = 0.12f), radius = 3.2f, center = Offset(mx, my))
                }
                drawArc(
                    color = DanoGold.copy(alpha = 0.06f),
                    startAngle = 180f,
                    sweepAngle = 180f,
                    useCenter = true,
                    topLeft = Offset(w * 0.25f, h * 0.80f),
                    size = Size(w * 0.50f, h * 0.28f)
                )
            }

            4 -> {
                // Danish castle spires silhouette + subtle glowing metro curve
                val spireBase = h * 0.94f
                listOf(0.14f, 0.50f, 0.86f).forEach { sx ->
                    val spire = Path().apply {
                        moveTo(w * sx, spireBase - h * 0.16f)
                        lineTo(w * (sx - 0.055f), spireBase)
                        lineTo(w * (sx + 0.055f), spireBase)
                        close()
                    }
                    drawPath(spire, DanoViolet.copy(alpha = 0.08f))
                }
                drawArc(
                    color = DanoViolet.copy(alpha = 0.07f),
                    startAngle = 200f,
                    sweepAngle = 140f,
                    useCenter = false,
                    topLeft = Offset(-w * 0.1f, h * 0.35f),
                    size = Size(w * 1.2f, h * 0.45f),
                    style = Stroke(width = 6f, cap = StrokeCap.Round)
                )
            }

            else -> {
                // World 5: Flowing animated emerald-teal-violet Aurora Borealis curtains!
                for (band in 0..2) {
                    val yBase = h * (0.18f + band * 0.24f)
                    val auroraPath = Path().apply {
                        moveTo(-40f, yBase)
                        cubicTo(
                            w * 0.30f, yBase - h * (0.09f + pulse * 0.05f),
                            w * 0.65f, yBase + h * (0.09f - pulse * 0.05f),
                            w + 40f, yBase - h * 0.04f
                        )
                    }
                    drawPath(
                        path = auroraPath,
                        brush = Brush.horizontalGradient(
                            listOf(
                                DanoGreen.copy(alpha = 0.14f + pulse * 0.07f),
                                DanoSky.copy(alpha = 0.12f),
                                DanoViolet.copy(alpha = 0.14f)
                            )
                        ),
                        style = Stroke(width = 64f, cap = StrokeCap.Round)
                    )
                }
            }
        }
    }
}

@Composable
fun WorldAtmosphereBanner(
    world: WorldInfo,
    language: AppLanguage,
    completedInWorld: Int,
    modifier: Modifier = Modifier
) {
    val accent = worldAccentColor(world.id)
    val infinite = rememberInfiniteTransition(label = "world_sky")
    val shimmer by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(4500, easing = LinearEasing), RepeatMode.Reverse),
        label = "shimmer"
    )

    val (topSky, bottomSky) = when (world.id) {
        1 -> World1SkyTop to World1SkyBottom
        2 -> World2SkyTop to World2SkyBottom
        3 -> World3SkyTop to World3SkyBottom
        4 -> World4SkyTop to World4SkyBottom
        else -> World5SkyTop to World5SkyBottom
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(152.dp)
            .clip(RoundedCornerShape(22.dp))
            .border(1.4.dp, accent.copy(alpha = 0.55f), RoundedCornerShape(22.dp))
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawRect(Brush.verticalGradient(listOf(topSky, bottomSky)))
            drawStars(shimmer)
            when (world.id) {
                1 -> drawDanishVillageScene()
                2 -> drawNyhavnCanalScene(shimmer)
                3 -> drawCopenhagenUniversityScene()
                4 -> drawDanishCastleCityScene()
                else -> drawAuroraCoastScene(shimmer)
            }
        }

        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Text(
                    text = DanoStrings.worldLabel(world.id, language),
                    style = MaterialTheme.typography.labelMedium,
                    color = accent,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = DanoStrings.pick(language, world.titleFa, world.titleDa),
                    style = MaterialTheme.typography.headlineMedium,
                    color = DanoWhite,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = DanoStrings.pick(language, world.themeDescFa, world.themeDescDa),
                    style = MaterialTheme.typography.bodySmall,
                    color = DanoTextSecondary,
                    maxLines = 2
                )
                Text(
                    text = "${DanoStrings.formatNumber(completedInWorld, language)} / ${DanoStrings.formatNumber(45, language)} ${DanoStrings.pick(language, "مرحله", "trin")}",
                    style = MaterialTheme.typography.labelSmall,
                    color = DanoGold,
                    fontWeight = FontWeight.Bold
                )
            }

            HugoMascot(
                size = 108.dp,
                mood = HugoMood.IDLE,
                accessory = world.accessory
            )
        }
    }
}

private fun DrawScope.drawStars(shimmer: Float) {
    val stars = listOf(0.08f to 0.16f, 0.22f to 0.10f, 0.41f to 0.18f, 0.62f to 0.12f, 0.78f to 0.22f, 0.91f to 0.14f)
    stars.forEachIndexed { idx, (sx, sy) ->
        val a = if (idx % 2 == 0) 0.25f + shimmer * 0.55f else 0.75f - shimmer * 0.45f
        drawCircle(DanoWhite.copy(alpha = a), radius = 2.4f, center = Offset(size.width * sx, size.height * sy))
    }
}

private fun DrawScope.drawDanishVillageScene() {
    val w = size.width
    val h = size.height
    drawOval(Color(0xFF14211D), Offset(-w * 0.1f, h * 0.68f), Size(w * 0.65f, h * 0.55f))
    drawOval(Color(0xFF182722), Offset(w * 0.42f, h * 0.72f), Size(w * 0.72f, h * 0.50f))
    val cx = w * 0.14f
    val cy = h * 0.60f
    drawRect(DanishRed.copy(alpha = 0.55f), Offset(cx, cy), Size(w * 0.11f, h * 0.28f))
    val roof = Path().apply {
        moveTo(cx - 8f, cy)
        lineTo(cx + w * 0.055f, cy - h * 0.16f)
        lineTo(cx + w * 0.11f + 8f, cy)
        close()
    }
    drawPath(roof, Color(0xFF7F1D1D))
    drawRect(DanoGold.copy(alpha = 0.85f), Offset(cx + w * 0.03f, cy + h * 0.08f), Size(w * 0.025f, h * 0.08f))
}

private fun DrawScope.drawNyhavnCanalScene(shimmer: Float) {
    val w = size.width
    val h = size.height
    val colors = listOf(Color(0xFF9F1239), Color(0xFFB45309), Color(0xFF1D4ED8), Color(0xFF0F766E))
    colors.forEachIndexed { i, c ->
        val x = w * (0.05f + i * 0.085f)
        drawRect(c.copy(alpha = 0.42f), Offset(x, h * 0.50f), Size(w * 0.075f, h * 0.30f))
        drawRect(DanoGold.copy(alpha = 0.55f), Offset(x + 8f, h * 0.58f), Size(10f, 12f))
    }
    drawRect(Color(0xFF0B192C), Offset(0f, h * 0.78f), Size(w, h * 0.22f))
    drawLine(
        DanoSky.copy(alpha = 0.35f + shimmer * 0.3f),
        Offset(w * 0.08f, h * 0.87f),
        Offset(w * 0.45f, h * 0.87f),
        strokeWidth = 3f,
        cap = StrokeCap.Round
    )
}

private fun DrawScope.drawCopenhagenUniversityScene() {
    val w = size.width
    val h = size.height
    drawRect(Color(0xFF252136), Offset(w * 0.06f, h * 0.54f), Size(w * 0.34f, h * 0.38f))
    drawArc(DanoGold.copy(alpha = 0.35f), 180f, 180f, true, Offset(w * 0.14f, h * 0.36f), Size(w * 0.18f, h * 0.36f))
    for (i in 0..3) {
        drawRoundRect(
            DanoGold.copy(alpha = 0.45f),
            Offset(w * (0.09f + i * 0.075f), h * 0.63f),
            Size(w * 0.035f, h * 0.15f),
            CornerRadius(8f, 8f)
        )
    }
}

private fun DrawScope.drawDanishCastleCityScene() {
    val w = size.width
    val h = size.height
    drawRect(Color(0xFF2A1F38), Offset(w * 0.08f, h * 0.55f), Size(w * 0.24f, h * 0.38f))
    val spire = Path().apply {
        moveTo(w * 0.12f, h * 0.55f)
        lineTo(w * 0.16f, h * 0.28f)
        lineTo(w * 0.20f, h * 0.55f)
        close()
    }
    drawPath(spire, DanoViolet.copy(alpha = 0.48f))
    drawLine(DanoBorder, Offset(0f, h * 0.88f), Offset(w, h * 0.88f), strokeWidth = 5f)
}

private fun DrawScope.drawAuroraCoastScene(shimmer: Float) {
    val w = size.width
    val h = size.height
    val wavePath = Path().apply {
        moveTo(0f, h * 0.42f)
        cubicTo(
            w * 0.28f, h * (0.12f + shimmer * 0.15f),
            w * 0.58f, h * (0.55f - shimmer * 0.15f),
            w, h * 0.26f
        )
    }
    drawPath(
        path = wavePath,
        brush = Brush.horizontalGradient(
            listOf(DanoGreen.copy(alpha = 0.55f), DanoSky.copy(alpha = 0.5f), DanoViolet.copy(alpha = 0.45f))
        ),
        style = Stroke(width = 28f, cap = StrokeCap.Round)
    )
    drawRect(Color(0xFF0A1D24), Offset(0f, h * 0.80f), Size(w, h * 0.20f))
}
