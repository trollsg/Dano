package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Icon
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
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.model.HugoMood
import com.example.model.WorldAccessory
import com.example.ui.theme.DanishRed
import com.example.ui.theme.DanishRedDark
import com.example.ui.theme.DanoBg
import com.example.ui.theme.DanoBorder
import com.example.ui.theme.DanoGold
import com.example.ui.theme.DanoGoldDark
import com.example.ui.theme.DanoGreen
import com.example.ui.theme.DanoSky
import com.example.ui.theme.DanoSurface
import com.example.ui.theme.DanoViolet
import com.example.ui.theme.DanoWhite
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

val LocalHugoAccessory = androidx.compose.runtime.compositionLocalOf { "" }

@Composable
fun HugoMascot(
    modifier: Modifier = Modifier,
    size: Dp = 150.dp,
    mood: HugoMood = HugoMood.IDLE,
    accessory: WorldAccessory = WorldAccessory.VILLAGE_SCARF,
    audioLevel: Float = 0f,
    shopAccessoryOverride: String? = null
) {
    val activeShopAccessory = shopAccessoryOverride ?: LocalHugoAccessory.current
    val infinite = rememberInfiniteTransition(label = "hugo_anim")

    val breath by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1900, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "breath"
    )

    val headBob by infinite.animateFloat(
        initialValue = -1f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2700, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "head_bob"
    )

    val blinkCycle by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3400, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "blink"
    )

    val flap by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = if (mood == HugoMood.CHEER) 240 else 1350,
                easing = FastOutSlowInEasing
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = "flap"
    )

    val confettiPhase by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1350, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "confetti"
    )

    val isBlinking = blinkCycle > 0.93f

    Box(modifier = modifier.size(size)) {
        Canvas(modifier = Modifier.size(size)) {
            val w = this.size.width
            val h = this.size.height
            val cx = w * 0.50f
            val cy = h * 0.56f

            val bounceOffset = when (mood) {
                HugoMood.CHEER -> -h * 0.085f * flap
                HugoMood.IDLE -> -h * 0.022f * breath
                HugoMood.LISTENING -> -h * 0.018f * breath
                HugoMood.PLANNING -> -h * 0.014f * sin(flap * PI.toFloat())
                HugoMood.EMPATHY -> h * 0.016f * breath
            }

            // Aurora Cape shop accessory or World 5 Aurora Halo
            if (activeShopAccessory == "aurora_cape") {
                val capePath = Path().apply {
                    moveTo(cx - w * 0.16f, h * 0.45f + bounceOffset)
                    quadraticTo(cx - w * 0.40f, h * 0.68f + bounceOffset, cx - w * 0.30f, h * 0.84f)
                    lineTo(cx + w * 0.30f, h * 0.84f)
                    quadraticTo(cx + w * 0.40f, h * 0.68f + bounceOffset, cx + w * 0.16f, h * 0.45f + bounceOffset)
                    close()
                }
                drawPath(
                    path = capePath,
                    brush = Brush.verticalGradient(
                        listOf(DanoViolet.copy(alpha = 0.85f), DanoSky.copy(alpha = 0.72f), DanoGreen.copy(alpha = 0.60f))
                    )
                )
            }
            if (accessory == WorldAccessory.AURORA_CROWN || activeShopAccessory == "aurora_cape") {
                drawArc(
                    brush = Brush.horizontalGradient(
                        listOf(
                            DanoGreen.copy(alpha = 0.52f),
                            DanoSky.copy(alpha = 0.52f),
                            DanoViolet.copy(alpha = 0.50f)
                        )
                    ),
                    startAngle = 192f,
                    sweepAngle = 156f,
                    useCenter = false,
                    topLeft = Offset(w * 0.05f, h * 0.03f),
                    size = Size(w * 0.90f, h * 0.62f),
                    style = Stroke(width = w * 0.075f, cap = StrokeCap.Round)
                )
            } else {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            (if (mood == HugoMood.CHEER) DanoGold else DanishRed).copy(alpha = 0.25f),
                            Color.Transparent
                        ),
                        center = Offset(cx, cy),
                        radius = w * 0.49f
                    ),
                    radius = w * 0.49f,
                    center = Offset(cx, cy)
                )
            }

            // Dynamic ground shadow (shrinks when Hugo jumps!)
            val shadowScale = if (mood == HugoMood.CHEER) 1f - 0.18f * flap else 1f - 0.04f * breath
            drawOval(
                color = Color.Black.copy(alpha = 0.42f),
                topLeft = Offset(cx - w * 0.27f * shadowScale, h * 0.85f),
                size = Size(w * 0.54f * shadowScale, h * 0.085f)
            )

            // Red, White & Gold Confetti burst when cheering
            if (mood == HugoMood.CHEER) {
                drawDanishConfetti(w, h, confettiPhase)
            }

            // Listening Sound Waves reacting to live audio level
            if (mood == HugoMood.LISTENING) {
                val pulse = 0.35f + audioLevel.coerceIn(0f, 1f) * 0.65f
                for (ring in 1..3) {
                    val radius = w * (0.08f + ring * 0.068f) * (0.85f + 0.25f * pulse)
                    drawArc(
                        color = DanishRed.copy(alpha = (0.92f - ring * 0.22f) * pulse),
                        startAngle = -45f,
                        sweepAngle = 90f,
                        useCenter = false,
                        topLeft = Offset(cx + w * 0.17f - radius, h * 0.22f + bounceOffset - radius),
                        size = Size(radius * 2f, radius * 2f),
                        style = Stroke(width = w * 0.024f, cap = StrokeCap.Round)
                    )
                }
            }

            // Cute Webbed Slate Feet
            val footColor = Color(0xFF475569)
            val footHighlight = Color(0xFF64748B)
            drawLine(footColor, Offset(cx - w * 0.085f, h * 0.74f + bounceOffset), Offset(cx - w * 0.11f, h * 0.85f), strokeWidth = w * 0.032f, cap = StrokeCap.Round)
            drawLine(footColor, Offset(cx + w * 0.085f, h * 0.74f + bounceOffset), Offset(cx + w * 0.11f, h * 0.85f), strokeWidth = w * 0.032f, cap = StrokeCap.Round)
            drawOval(footColor, Offset(cx - w * 0.20f, h * 0.83f), Size(w * 0.145f, h * 0.048f))
            drawOval(footHighlight, Offset(cx - w * 0.18f, h * 0.835f), Size(w * 0.08f, h * 0.02f))
            drawOval(footColor, Offset(cx + w * 0.055f, h * 0.83f), Size(w * 0.145f, h * 0.048f))
            drawOval(footHighlight, Offset(cx + w * 0.075f, h * 0.835f), Size(w * 0.08f, h * 0.02f))

            // Right Expressive Feathered Wing (waving / flapping / cupping ear)
            val rightWingAngle = when (mood) {
                HugoMood.CHEER -> -42f - flap * 34f
                HugoMood.LISTENING -> -56f - breath * 9f
                HugoMood.PLANNING -> -16f - flap * 14f
                HugoMood.EMPATHY -> 14f
                HugoMood.IDLE -> -14f - breath * 12f
            }
            rotate(degrees = rightWingAngle, pivot = Offset(cx + w * 0.14f, h * 0.56f + bounceOffset)) {
                val wingPath = Path().apply {
                    moveTo(cx + w * 0.11f, h * 0.53f + bounceOffset)
                    cubicTo(
                        cx + w * 0.35f, h * 0.42f + bounceOffset,
                        cx + w * 0.47f, h * 0.25f + bounceOffset,
                        cx + w * 0.38f, h * 0.20f + bounceOffset
                    )
                    cubicTo(
                        cx + w * 0.32f, h * 0.23f + bounceOffset,
                        cx + w * 0.28f, h * 0.30f + bounceOffset,
                        cx + w * 0.24f, h * 0.38f + bounceOffset
                    )
                    cubicTo(
                        cx + w * 0.29f, h * 0.42f + bounceOffset,
                        cx + w * 0.26f, h * 0.57f + bounceOffset,
                        cx + w * 0.15f, h * 0.67f + bounceOffset
                    )
                    close()
                }
                drawPath(
                    path = wingPath,
                    brush = Brush.linearGradient(
                        listOf(DanoWhite, Color(0xFFDBE6F4)),
                        start = Offset(cx + w * 0.12f, h * 0.22f),
                        end = Offset(cx + w * 0.42f, h * 0.66f)
                    )
                )
                drawPath(wingPath, DanoWhite, style = Stroke(width = w * 0.015f))
            }

            // Left Fluffy Wing
            val leftWingAngle = when (mood) {
                HugoMood.CHEER -> 38f + flap * 30f
                HugoMood.EMPATHY -> -10f
                else -> 6f + breath * 8f
            }
            rotate(degrees = leftWingAngle, pivot = Offset(cx - w * 0.17f, h * 0.58f + bounceOffset)) {
                drawOval(
                    brush = Brush.verticalGradient(listOf(DanoWhite, Color(0xFFCBD8EB))),
                    topLeft = Offset(cx - w * 0.34f, h * 0.50f + bounceOffset),
                    size = Size(w * 0.24f, h * 0.21f)
                )
            }

            // Plump Pearlescent Swan Body
            drawOval(
                brush = Brush.radialGradient(
                    colors = listOf(DanoWhite, Color(0xFFF1F5F9), Color(0xFFCBD8EB)),
                    center = Offset(cx - w * 0.05f, h * 0.56f + bounceOffset),
                    radius = w * 0.36f
                ),
                topLeft = Offset(cx - w * 0.25f, h * 0.47f + bounceOffset),
                size = Size(w * 0.50f, h * 0.33f)
            )
            // Soft chest highlight
            drawOval(
                color = DanoWhite.copy(alpha = 0.72f),
                topLeft = Offset(cx - w * 0.14f, h * 0.52f + bounceOffset),
                size = Size(w * 0.22f, h * 0.14f)
            )

            // Neck & Head with expressive tilt + gentle living bob
            val headTilt = when (mood) {
                HugoMood.EMPATHY -> -15f + headBob * 2.5f
                HugoMood.LISTENING -> 9f + headBob * 2f
                HugoMood.CHEER -> headBob * 5.5f
                HugoMood.PLANNING -> -5f + headBob * 2f
                HugoMood.IDLE -> headBob * 3.5f
            }
            rotate(degrees = headTilt, pivot = Offset(cx, h * 0.48f + bounceOffset)) {
                // Graceful Neck
                drawRoundRect(
                    brush = Brush.horizontalGradient(listOf(Color(0xFFE2E8F0), DanoWhite, Color(0xFFE2E8F0))),
                    topLeft = Offset(cx - w * 0.088f, h * 0.28f + bounceOffset),
                    size = Size(w * 0.176f, h * 0.24f),
                    cornerRadius = CornerRadius(w * 0.085f, w * 0.085f)
                )

                // Cute Round Swan Head
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(DanoWhite, Color(0xFFF1F5F9), Color(0xFFDCE5F2)),
                        center = Offset(cx - w * 0.04f, h * 0.21f + bounceOffset),
                        radius = w * 0.20f
                    ),
                    radius = w * 0.16f,
                    center = Offset(cx, h * 0.25f + bounceOffset)
                )

                // Fluffy Top Feather Tuft
                drawOval(
                    color = DanoWhite,
                    topLeft = Offset(cx - w * 0.052f, h * 0.075f + bounceOffset),
                    size = Size(w * 0.075f, h * 0.055f)
                )
                drawOval(
                    color = Color(0xFFF1F5F9),
                    topLeft = Offset(cx + w * 0.005f, h * 0.088f + bounceOffset),
                    size = Size(w * 0.055f, h * 0.042f)
                )

                // Warm Glowing Rosy Cheeks
                drawOval(
                    color = Color(0xFFFF6B8A).copy(alpha = if (mood == HugoMood.CHEER) 0.48f else 0.30f),
                    topLeft = Offset(cx - w * 0.145f, h * 0.275f + bounceOffset),
                    size = Size(w * 0.078f, h * 0.042f)
                )
                drawOval(
                    color = Color(0xFFFF6B8A).copy(alpha = if (mood == HugoMood.CHEER) 0.48f else 0.30f),
                    topLeft = Offset(cx + w * 0.067f, h * 0.275f + bounceOffset),
                    size = Size(w * 0.078f, h * 0.042f)
                )

                // Big Glossy Expressive Eyes!
                val leftEye = Offset(cx - w * 0.068f, h * 0.228f + bounceOffset)
                val rightEye = Offset(cx + w * 0.068f, h * 0.228f + bounceOffset)
                val eyeR = w * 0.036f

                when {
                    mood == HugoMood.CHEER -> {
                        // Joyful sparkling left eye + cheerful curved wink right eye
                        drawGlossyEye(leftEye, eyeR)
                        drawArc(
                            color = DanoBg,
                            startAngle = 195f,
                            sweepAngle = 150f,
                            useCenter = false,
                            topLeft = rightEye - Offset(eyeR * 1.1f, eyeR * 0.55f),
                            size = Size(eyeR * 2.2f, eyeR * 1.5f),
                            style = Stroke(width = w * 0.022f, cap = StrokeCap.Round)
                        )
                    }
                    isBlinking -> {
                        drawLine(DanoBg, leftEye - Offset(eyeR, 0f), leftEye + Offset(eyeR, 0f), strokeWidth = w * 0.020f, cap = StrokeCap.Round)
                        drawLine(DanoBg, rightEye - Offset(eyeR, 0f), rightEye + Offset(eyeR, 0f), strokeWidth = w * 0.020f, cap = StrokeCap.Round)
                    }
                    mood == HugoMood.EMPATHY -> {
                        // Big empathetic slightly surprised glossy eyes + gentle worried brows
                        drawGlossyEye(leftEye, eyeR * 1.08f)
                        drawGlossyEye(rightEye, eyeR * 1.08f)
                        drawLine(
                            Color(0xFF475569),
                            Offset(leftEye.x - eyeR, leftEye.y - eyeR * 1.45f),
                            Offset(leftEye.x + eyeR * 0.7f, leftEye.y - eyeR * 1.85f),
                            strokeWidth = w * 0.015f,
                            cap = StrokeCap.Round
                        )
                        drawLine(
                            Color(0xFF475569),
                            Offset(rightEye.x + eyeR, rightEye.y - eyeR * 1.45f),
                            Offset(rightEye.x - eyeR * 0.7f, rightEye.y - eyeR * 1.85f),
                            strokeWidth = w * 0.015f,
                            cap = StrokeCap.Round
                        )
                    }
                    else -> {
                        drawGlossyEye(leftEye, eyeR)
                        drawGlossyEye(rightEye, eyeR)
                    }
                }

                // Adorable Shaded Orange Swan Beak
                val beakPath = Path().apply {
                    moveTo(cx - w * 0.072f, h * 0.280f + bounceOffset)
                    quadraticTo(cx, h * 0.252f + bounceOffset, cx + w * 0.072f, h * 0.280f + bounceOffset)
                    quadraticTo(cx, h * 0.352f + bounceOffset, cx - w * 0.072f, h * 0.280f + bounceOffset)
                    close()
                }
                drawPath(
                    path = beakPath,
                    brush = Brush.verticalGradient(
                        listOf(Color(0xFFFFA94D), Color(0xFFF97316), Color(0xFFEA580C)),
                        startY = h * 0.255f + bounceOffset,
                        endY = h * 0.355f + bounceOffset
                    )
                )
                // Glossy beak shine
                drawOval(
                    color = DanoWhite.copy(alpha = 0.45f),
                    topLeft = Offset(cx - w * 0.032f, h * 0.273f + bounceOffset),
                    size = Size(w * 0.042f, h * 0.016f)
                )
                // Expressive smile / empathy mouth line
                if (mood == HugoMood.EMPATHY) {
                    drawArc(
                        color = Color(0xFF7C2D12),
                        startAngle = 210f,
                        sweepAngle = 120f,
                        useCenter = false,
                        topLeft = Offset(cx - w * 0.042f, h * 0.298f + bounceOffset),
                        size = Size(w * 0.084f, h * 0.030f),
                        style = Stroke(width = w * 0.014f, cap = StrokeCap.Round)
                    )
                } else {
                    drawArc(
                        color = Color(0xFF7C2D12),
                        startAngle = 15f,
                        sweepAngle = 150f,
                        useCenter = false,
                        topLeft = Offset(cx - w * 0.052f, h * 0.276f + bounceOffset),
                        size = Size(w * 0.104f, h * 0.038f),
                        style = Stroke(width = w * 0.014f, cap = StrokeCap.Round)
                    )
                }

                // Planning Mode or Shop Golden Glasses
                if (mood == HugoMood.PLANNING || activeShopAccessory == "golden_glasses") {
                    drawCircle(DanoGold, w * 0.052f, leftEye, style = Stroke(width = w * 0.016f))
                    drawCircle(DanoGold, w * 0.052f, rightEye, style = Stroke(width = w * 0.016f))
                    drawLine(DanoGold, leftEye + Offset(w * 0.052f, 0f), rightEye - Offset(w * 0.052f, 0f), strokeWidth = w * 0.015f)
                }

                // Shop Head Accessories (take visual priority when equipped)
                when (activeShopAccessory) {
                    "viking_hat" -> {
                        val hy = h * 0.12f + bounceOffset
                        // Metallic dome
                        drawArc(
                            color = Color(0xFF94A3B8),
                            startAngle = 180f,
                            sweepAngle = 180f,
                            useCenter = true,
                            topLeft = Offset(cx - w * 0.145f, hy - h * 0.07f),
                            size = Size(w * 0.29f, h * 0.15f)
                        )
                        // Gold band
                        drawRoundRect(
                            color = DanoGold,
                            topLeft = Offset(cx - w * 0.15f, hy - h * 0.005f),
                            size = Size(w * 0.30f, h * 0.032f),
                            cornerRadius = CornerRadius(w * 0.015f, w * 0.015f)
                        )
                        // Cute white Viking horns
                        drawArc(
                            color = Color(0xFFF8FAFC),
                            startAngle = 135f,
                            sweepAngle = 120f,
                            useCenter = false,
                            topLeft = Offset(cx - w * 0.24f, hy - h * 0.11f),
                            size = Size(w * 0.13f, h * 0.12f),
                            style = Stroke(width = w * 0.028f, cap = StrokeCap.Round)
                        )
                        drawArc(
                            color = Color(0xFFF8FAFC),
                            startAngle = -75f,
                            sweepAngle = 120f,
                            useCenter = false,
                            topLeft = Offset(cx + w * 0.11f, hy - h * 0.11f),
                            size = Size(w * 0.13f, h * 0.12f),
                            style = Stroke(width = w * 0.028f, cap = StrokeCap.Round)
                        )
                    }
                    "nordic_beret" -> {
                        val by = h * 0.10f + bounceOffset
                        drawOval(
                            color = DanishRed,
                            topLeft = Offset(cx - w * 0.17f, by - h * 0.04f),
                            size = Size(w * 0.34f, h * 0.095f)
                        )
                        drawOval(
                            color = DanishRedDark,
                            topLeft = Offset(cx - w * 0.14f, by + h * 0.02f),
                            size = Size(w * 0.28f, h * 0.032f)
                        )
                        drawLine(
                            DanishRedDark,
                            Offset(cx, by - h * 0.04f),
                            Offset(cx + w * 0.03f, by - h * 0.075f),
                            strokeWidth = w * 0.02f,
                            cap = StrokeCap.Round
                        )
                    }
                    else -> {
                        // World Head Accessories
                        when (accessory) {
                            WorldAccessory.UNIVERSITY_BOOKS -> {
                                val capY = h * 0.10f + bounceOffset
                                val capPath = Path().apply {
                                    moveTo(cx, capY - h * 0.044f)
                                    lineTo(cx + w * 0.155f, capY)
                                    lineTo(cx, capY + h * 0.044f)
                                    lineTo(cx - w * 0.155f, capY)
                                    close()
                                }
                                drawPath(capPath, Color(0xFF1E293B))
                                drawPath(capPath, DanoGold, style = Stroke(width = w * 0.014f))
                                drawLine(DanoGold, Offset(cx + w * 0.14f, capY), Offset(cx + w * 0.165f, capY + h * 0.088f), strokeWidth = w * 0.016f, cap = StrokeCap.Round)
                            }
                            WorldAccessory.AURORA_CROWN -> {
                                val crownY = h * 0.105f + bounceOffset
                                val crownPath = Path().apply {
                                    moveTo(cx - w * 0.10f, crownY + h * 0.025f)
                                    lineTo(cx - w * 0.08f, crownY - h * 0.055f)
                                    lineTo(cx - w * 0.03f, crownY - h * 0.010f)
                                    lineTo(cx, crownY - h * 0.072f)
                                    lineTo(cx + w * 0.03f, crownY - h * 0.010f)
                                    lineTo(cx + w * 0.08f, crownY - h * 0.055f)
                                    lineTo(cx + w * 0.10f, crownY + h * 0.025f)
                                    close()
                                }
                                drawPath(crownPath, DanoGold)
                                drawPath(crownPath, DanoGoldDark, style = Stroke(width = w * 0.012f))
                            }
                            else -> Unit
                        }
                    }
                }
            }

            // Detailed Knitted Danish Crimson Scarf with Fringed Tassels!
            val scarfY = h * 0.425f + bounceOffset
            val scarfSway = headBob * 3.5f
            rotate(degrees = scarfSway, pivot = Offset(cx + w * 0.06f, scarfY + h * 0.05f)) {
                drawRoundRect(
                    brush = Brush.verticalGradient(listOf(DanishRed, DanishRedDark)),
                    topLeft = Offset(cx + w * 0.025f, scarfY + h * 0.052f),
                    size = Size(w * 0.115f, h * 0.185f),
                    cornerRadius = CornerRadius(w * 0.032f, w * 0.032f)
                )
                // Nordic fair-isle knit zigzag pattern on hanging tail
                drawLine(DanoWhite.copy(alpha = 0.9f), Offset(cx + w * 0.036f, scarfY + h * 0.145f), Offset(cx + w * 0.128f, scarfY + h * 0.145f), strokeWidth = w * 0.016f)
                drawLine(DanoWhite.copy(alpha = 0.85f), Offset(cx + w * 0.036f, scarfY + h * 0.180f), Offset(cx + w * 0.128f, scarfY + h * 0.180f), strokeWidth = w * 0.012f)
                // Fringed tassels
                for (t in 0..3) {
                    val tx = cx + w * (0.042f + t * 0.026f)
                    drawLine(
                        DanishRed,
                        Offset(tx, scarfY + h * 0.235f),
                        Offset(tx, scarfY + h * 0.268f),
                        strokeWidth = w * 0.013f,
                        cap = StrokeCap.Round
                    )
                }
            }
            // Main Scarf Collar Wrap
            drawRoundRect(
                brush = Brush.verticalGradient(listOf(Color(0xFFF43F5E), DanishRed, DanishRedDark)),
                topLeft = Offset(cx - w * 0.142f, scarfY),
                size = Size(w * 0.284f, h * 0.095f),
                cornerRadius = CornerRadius(w * 0.048f, w * 0.048f)
            )
            // White Danish Cross knit detail on scarf wrap
            drawLine(DanoWhite.copy(alpha = 0.95f), Offset(cx - w * 0.105f, scarfY + h * 0.047f), Offset(cx + w * 0.105f, scarfY + h * 0.047f), strokeWidth = w * 0.018f, cap = StrokeCap.Round)
            drawLine(DanoWhite.copy(alpha = 0.95f), Offset(cx - w * 0.035f, scarfY + h * 0.012f), Offset(cx - w * 0.035f, scarfY + h * 0.082f), strokeWidth = w * 0.018f, cap = StrokeCap.Round)

            // Shop Royal Bowtie accessory
            if (activeShopAccessory == "red_bowtie") {
                val bty = scarfY + h * 0.048f
                val leftTri = Path().apply {
                    moveTo(cx, bty)
                    lineTo(cx - w * 0.12f, bty - h * 0.045f)
                    lineTo(cx - w * 0.12f, bty + h * 0.045f)
                    close()
                }
                val rightTri = Path().apply {
                    moveTo(cx, bty)
                    lineTo(cx + w * 0.12f, bty - h * 0.045f)
                    lineTo(cx + w * 0.12f, bty + h * 0.045f)
                    close()
                }
                drawPath(leftTri, DanoGold)
                drawPath(rightTri, DanoGold)
                drawCircle(DanishRed, w * 0.028f, Offset(cx, bty))
            }

            // Side World Accessory Props
            when (accessory) {
                WorldAccessory.COPENHAGEN_BIKE -> {
                    val bx = cx - w * 0.31f
                    val by = h * 0.72f
                    drawCircle(DanoSky, w * 0.078f, Offset(bx, by), style = Stroke(width = w * 0.020f))
                    drawCircle(DanoWhite, w * 0.020f, Offset(bx, by))
                }
                WorldAccessory.CASTLE_KEY -> {
                    val kx = cx - w * 0.31f
                    val ky = h * 0.67f
                    drawCircle(DanoGold, w * 0.045f, Offset(kx, ky), style = Stroke(width = w * 0.019f))
                    drawLine(DanoGold, Offset(kx, ky + w * 0.045f), Offset(kx, ky + w * 0.135f), strokeWidth = w * 0.019f, cap = StrokeCap.Round)
                    drawLine(DanoGold, Offset(kx, ky + w * 0.105f), Offset(kx + w * 0.038f, ky + w * 0.105f), strokeWidth = w * 0.017f, cap = StrokeCap.Round)
                }
                else -> Unit
            }

            if (mood == HugoMood.PLANNING) {
                val nx = cx - w * 0.34f
                val ny = h * 0.55f + bounceOffset
                drawRoundRect(DanoWhite, Offset(nx, ny), Size(w * 0.15f, h * 0.17f), CornerRadius(w * 0.025f, w * 0.025f))
                drawLine(DanishRed, Offset(nx + w * 0.026f, ny + h * 0.045f), Offset(nx + w * 0.122f, ny + h * 0.045f), strokeWidth = w * 0.015f, cap = StrokeCap.Round)
                drawLine(Color(0xFF64748B), Offset(nx + w * 0.026f, ny + h * 0.088f), Offset(nx + w * 0.105f, ny + h * 0.088f), strokeWidth = w * 0.015f, cap = StrokeCap.Round)
                drawLine(Color(0xFF64748B), Offset(nx + w * 0.026f, ny + h * 0.128f), Offset(nx + w * 0.095f, ny + h * 0.128f), strokeWidth = w * 0.015f, cap = StrokeCap.Round)
            }
        }
    }
}

private fun DrawScope.drawGlossyEye(center: Offset, radius: Float) {
    // Deep velvet pupil
    drawCircle(color = Color(0xFF0B0E14), radius = radius, center = center)
    // Subtle deep blue lower iris sheen
    drawArc(
        color = Color(0xFF334155),
        startAngle = 25f,
        sweepAngle = 130f,
        useCenter = false,
        topLeft = center - Offset(radius * 0.72f, radius * 0.72f),
        size = Size(radius * 1.44f, radius * 1.44f),
        style = Stroke(width = radius * 0.22f, cap = StrokeCap.Round)
    )
    // Primary big glossy specular catchlight
    drawCircle(
        color = DanoWhite,
        radius = radius * 0.38f,
        center = center + Offset(-radius * 0.28f, -radius * 0.30f)
    )
    // Secondary tiny sparkle catchlight
    drawCircle(
        color = DanoWhite.copy(alpha = 0.85f),
        radius = radius * 0.16f,
        center = center + Offset(radius * 0.32f, radius * 0.26f)
    )
}

private fun DrawScope.drawDanishConfetti(w: Float, h: Float, phase: Float) {
    val particles = listOf(
        Triple(0.10f, 0.14f, DanishRed),
        Triple(0.86f, 0.12f, DanoWhite),
        Triple(0.18f, 0.32f, DanoGold),
        Triple(0.82f, 0.34f, DanishRed),
        Triple(0.08f, 0.50f, DanoWhite),
        Triple(0.90f, 0.48f, DanoGold),
        Triple(0.28f, 0.08f, DanishRed),
        Triple(0.72f, 0.08f, DanoWhite),
        Triple(0.42f, 0.05f, DanoGold),
        Triple(0.58f, 0.06f, DanishRed)
    )
    particles.forEachIndexed { idx, (px, py, color) ->
        val drift = ((phase + idx * 0.11f) % 1f)
        val y = (py + drift * 0.28f) * h
        val x = (px + sin(drift * 2f * PI.toFloat() + idx) * 0.045f) * w
        val alpha = (1f - drift).coerceIn(0.15f, 1f)
        rotate(degrees = drift * 360f + idx * 35f, pivot = Offset(x, y)) {
            drawRoundRect(
                color = color.copy(alpha = alpha),
                topLeft = Offset(x, y),
                size = Size(w * 0.042f, w * 0.024f),
                cornerRadius = CornerRadius(4f, 4f)
            )
        }
    }
}

/**
 * Animated Hugo Speech Bubble for Exercise prompts!
 */
@Composable
fun HugoSpeechBubble(
    text: String,
    subtitle: String? = null,
    mood: HugoMood = HugoMood.IDLE,
    accessory: WorldAccessory = WorldAccessory.VILLAGE_SCARF,
    onBubbleClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val sound = LocalDanoSound.current
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        HugoMascot(
            size = 86.dp,
            mood = mood,
            accessory = accessory
        )

        Box(
            modifier = Modifier
                .weight(1f)
                .clip(RoundedCornerShape(20.dp))
                .background(DanoSurface)
                .border(1.6.dp, DanoBorder, RoundedCornerShape(20.dp))
                .then(
                    if (onBubbleClick != null) {
                        Modifier.clickable {
                            sound.playTap()
                            onBubbleClick()
                        }
                    } else Modifier
                )
                .padding(horizontal = 14.dp, vertical = 12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Text(
                        text = text,
                        style = MaterialTheme.typography.titleMedium,
                        color = DanoWhite,
                        fontWeight = FontWeight.ExtraBold
                    )
                    if (!subtitle.isNullOrBlank()) {
                        Text(
                            text = subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = DanoGold,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
                if (onBubbleClick != null) {
                    Icon(
                        imageVector = Icons.Filled.VolumeUp,
                        contentDescription = null,
                        tint = DanishRed,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
        }
    }
}

/**
 * Graphical 3D Treasure Chest for Steps 5 & 10 on the winding map!
 */
@Composable
fun TreasureChestGraphic(
    isClaimed: Boolean,
    isUnlocked: Boolean,
    size: Dp = 52.dp,
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "chest_sparkle")
    val glow by infinite.animateFloat(
        initialValue = 0.55f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1100, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "glow"
    )

    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height

        val bodyColor = when {
            isClaimed -> Color(0xFFB45309)
            isUnlocked -> Color(0xFF92400E)
            else -> Color(0xFF2B3240)
        }
        val lidColor = when {
            isClaimed -> DanoGold
            isUnlocked -> Color(0xFFD97706)
            else -> Color(0xFF394254)
        }
        val trimColor = if (isUnlocked || isClaimed) DanoGold else Color(0xFF64748B)

        if (isUnlocked && !isClaimed) {
            drawCircle(
                brush = Brush.radialGradient(
                    listOf(DanoGold.copy(alpha = 0.42f * glow), Color.Transparent),
                    center = Offset(w * 0.5f, h * 0.5f),
                    radius = w * 0.52f
                ),
                radius = w * 0.52f,
                center = Offset(w * 0.5f, h * 0.5f)
            )
        }

        // Chest Lower Box
        drawRoundRect(
            color = bodyColor,
            topLeft = Offset(w * 0.14f, h * 0.46f),
            size = Size(w * 0.72f, h * 0.38f),
            cornerRadius = CornerRadius(w * 0.08f, w * 0.08f)
        )
        // Chest Lid
        drawRoundRect(
            color = lidColor,
            topLeft = Offset(w * 0.11f, h * 0.24f),
            size = Size(w * 0.78f, h * 0.26f),
            cornerRadius = CornerRadius(w * 0.12f, w * 0.12f)
        )
        // Golden Vertical Straps
        drawRect(trimColor, Offset(w * 0.25f, h * 0.24f), Size(w * 0.08f, h * 0.60f))
        drawRect(trimColor, Offset(w * 0.67f, h * 0.24f), Size(w * 0.08f, h * 0.60f))
        // Horizontal Trim Seam
        drawRect(trimColor, Offset(w * 0.11f, h * 0.46f), Size(w * 0.78f, h * 0.06f))
        // Center Lock Clasp
        drawRoundRect(
            color = if (isClaimed) DanoGreen else DanoWhite,
            topLeft = Offset(w * 0.43f, h * 0.42f),
            size = Size(w * 0.14f, h * 0.16f),
            cornerRadius = CornerRadius(w * 0.04f, w * 0.04f)
        )
    }
}

/**
 * Full-screen continuous raining Danish confetti for the Celebration Screen!
 */
@Composable
fun CelebrationConfettiCanvas(modifier: Modifier = Modifier) {
    val infinite = rememberInfiniteTransition(label = "rain_confetti")
    val t by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(4200, easing = LinearEasing), RepeatMode.Restart),
        label = "t"
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val palette = listOf(DanishRed, DanoWhite, DanoGold, DanoGreen, Color(0xFFFF6B8A))
        for (i in 0 until 42) {
            val seed = (i * 73 + 17) % 100
            val speed = 0.75f + (i % 4) * 0.22f
            val yProgress = ((t * speed + seed / 100f) % 1f)
            val baseX = ((i * 37) % 94 + 3) / 100f
            val sway = sin((yProgress * 4f * PI + i).toDouble()).toFloat() * 0.035f
            val x = (baseX + sway) * w
            val y = yProgress * (h + 60f) - 30f
            val color = palette[i % palette.size]
            val rectW = 10f + (i % 4) * 4f
            val rectH = 6f + (i % 3) * 3f
            val spin = (yProgress * 540f + i * 29f) * if (i % 2 == 0) 1f else -1f
            rotate(degrees = spin, pivot = Offset(x, y)) {
                drawRoundRect(
                    color = color.copy(alpha = 0.88f),
                    topLeft = Offset(x - rectW / 2f, y - rectH / 2f),
                    size = Size(rectW, rectH),
                    cornerRadius = CornerRadius(3f, 3f)
                )
            }
        }
    }
}
