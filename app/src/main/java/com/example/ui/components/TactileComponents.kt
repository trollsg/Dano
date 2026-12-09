package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ui.theme.DanishRed
import com.example.ui.theme.DanishRedDark
import com.example.ui.theme.DanishRedSoft
import com.example.ui.theme.DanoBg
import com.example.ui.theme.DanoBorder
import com.example.ui.theme.DanoGold
import com.example.ui.theme.DanoSurface
import com.example.ui.theme.DanoTextMuted
import com.example.ui.theme.DanoWhite

fun interface DanoSoundTrigger {
    fun playTap()
}

val LocalDanoSound = compositionLocalOf { DanoSoundTrigger {} }

/**
 * Duolingo-grade Tactile 3D Button with 5.5dp physical darker bottom thickness, rounded-2xl corners,
 * glossy top rim highlight, physical downward press compression, and automatic pop sound!
 */
@Composable
fun TactileButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    containerColor: Color = DanishRed,
    shadowColor: Color = DanishRedDark,
    contentColor: Color = DanoWhite,
    cornerRadius: Dp = 18.dp,
    depth: Dp = 5.5.dp,
    leadingIcon: (@Composable () -> Unit)? = null
) {
    val sound = LocalDanoSound.current
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val pressOffset by animateDpAsState(
        targetValue = if (isPressed && enabled) (depth - 1.dp) else 0.dp,
        animationSpec = spring(stiffness = Spring.StiffnessHigh, dampingRatio = Spring.DampingRatioNoBouncy),
        label = "tactile_btn_press"
    )

    val actualBg = if (enabled) containerColor else DanoSurface
    val actualShadow = if (enabled) shadowColor else DanoBorder
    val actualText = if (enabled) contentColor else DanoTextMuted
    val shape = RoundedCornerShape(cornerRadius)

    Box(
        modifier = modifier
            .defaultMinSize(minHeight = 56.dp)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                enabled = enabled,
                onClick = {
                    sound.playTap()
                    onClick()
                }
            )
    ) {
        // 3D Bottom physical thickness layer
        Box(
            modifier = Modifier
                .matchParentSize()
                .padding(top = depth)
                .clip(shape)
                .background(actualShadow)
        )
        // Top tactile cap that physically translates down on press
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = depth)
                .offset(y = pressOffset)
                .defaultMinSize(minHeight = 50.dp)
                .clip(shape)
                .background(actualBg)
                .border(1.dp, DanoWhite.copy(alpha = if (enabled) 0.16f else 0.04f), shape)
        ) {
            // Subtle glossy top specular rim
            if (enabled) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp)
                        .padding(horizontal = 14.dp, vertical = 3.dp)
                        .clip(RoundedCornerShape(50))
                        .background(DanoWhite.copy(alpha = 0.15f))
                        .align(Alignment.TopCenter)
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .defaultMinSize(minHeight = 50.dp)
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (leadingIcon != null) {
                    leadingIcon()
                    Box(modifier = Modifier.size(8.dp))
                }
                Text(
                    text = text,
                    style = MaterialTheme.typography.labelLarge,
                    color = actualText,
                    fontWeight = FontWeight.ExtraBold,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

/**
 * Tactile 3D Card with 5dp physical bottom thickness that visibly depresses when clickable!
 */
@Composable
fun TactileCard(
    modifier: Modifier = Modifier,
    selected: Boolean = false,
    accentColor: Color = DanishRed,
    depth: Dp = 5.dp,
    onClick: (() -> Unit)? = null,
    content: @Composable BoxScope.() -> Unit
) {
    val sound = LocalDanoSound.current
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val pressOffset by animateDpAsState(
        targetValue = if (isPressed && onClick != null) (depth - 1.dp) else 0.dp,
        animationSpec = spring(stiffness = Spring.StiffnessHigh),
        label = "tactile_card_press"
    )

    val shape = RoundedCornerShape(18.dp)
    val borderColor = if (selected) accentColor else DanoBorder
    val bgColor = if (selected) accentColor.copy(alpha = 0.16f) else DanoSurface
    val ledgeColor = if (selected) accentColor.copy(alpha = 0.65f) else Color(0xFF0A0D12)

    val clickableMod = if (onClick != null) {
        Modifier.clickable(
            interactionSource = interactionSource,
            indication = null,
            onClick = {
                sound.playTap()
                onClick()
            }
        )
    } else {
        Modifier
    }

    Box(modifier = modifier.then(clickableMod)) {
        // 3D darker bottom lip
        Box(
            modifier = Modifier
                .matchParentSize()
                .padding(top = depth)
                .clip(shape)
                .background(ledgeColor)
        )
        // Top card face
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = depth)
                .offset(y = pressOffset)
                .clip(shape)
                .background(bgColor)
                .border(BorderStroke(if (selected) 2.dp else 1.4.dp, borderColor), shape),
            content = content
        )
    }
}

/**
 * Tactile 3D Word Bank Chip with physical 4dp bottom ledge and spring press!
 */
@Composable
fun TactileWordChip(
    text: String,
    highlighted: Boolean,
    dimmed: Boolean = false,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val sound = LocalDanoSound.current
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val depth = 4.dp
    val pressOffset by animateDpAsState(
        targetValue = if (isPressed && !dimmed) 3.dp else 0.dp,
        animationSpec = spring(stiffness = Spring.StiffnessHigh),
        label = "word_chip_press"
    )

    val shape = RoundedCornerShape(16.dp)
    val bg = when {
        dimmed -> DanoBg
        highlighted -> DanishRedSoft
        else -> DanoSurface
    }
    val ledge = when {
        dimmed -> DanoBorder.copy(alpha = 0.25f)
        highlighted -> DanishRedDark
        else -> Color(0xFF0A0D12)
    }
    val border = when {
        dimmed -> DanoBorder.copy(alpha = 0.35f)
        highlighted -> DanishRed
        else -> DanoBorder
    }

    Box(
        modifier = modifier.clickable(
            interactionSource = interactionSource,
            indication = null,
            enabled = !dimmed,
            onClick = {
                sound.playTap()
                onClick()
            }
        )
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .padding(top = depth)
                .clip(shape)
                .background(ledge)
        )
        Box(
            modifier = Modifier
                .padding(bottom = depth)
                .offset(y = pressOffset)
                .clip(shape)
                .background(bg)
                .border(1.5.dp, border, shape)
                .padding(horizontal = 16.dp, vertical = 11.dp)
        ) {
            Text(
                text = text,
                style = MaterialTheme.typography.titleSmall,
                color = if (dimmed) DanoTextMuted.copy(alpha = 0.22f) else DanoWhite,
                fontWeight = FontWeight.ExtraBold
            )
        }
    }
}

/**
 * Duolingo-style Glossy Progress Bar with specular top light highlight and animated shimmer!
 */
@Composable
fun GlossyProgressBar(
    progress: Float,
    modifier: Modifier = Modifier,
    height: Dp = 16.dp,
    fillBrush: Brush = Brush.horizontalGradient(listOf(DanishRed, Color(0xFFF43F5E), DanoGold))
) {
    val animatedProgress by animateFloatAsState(
        targetValue = progress.coerceIn(0.04f, 1f),
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow),
        label = "glossy_progress"
    )
    val infinite = rememberInfiniteTransition(label = "bar_shimmer")
    val shimmerX by infinite.animateFloat(
        initialValue = -0.3f,
        targetValue = 1.3f,
        animationSpec = infiniteRepeatable(tween(2400, easing = LinearEasing), RepeatMode.Restart),
        label = "shimmer_x"
    )

    Box(
        modifier = modifier
            .height(height)
            .clip(RoundedCornerShape(50))
            .background(DanoSurface)
            .border(1.2.dp, DanoBorder, RoundedCornerShape(50))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(animatedProgress)
                .fillMaxHeight()
                .clip(RoundedCornerShape(50))
                .background(fillBrush)
        ) {
            // Top glossy specular reflection stripe
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(height * 0.34f)
                    .padding(horizontal = 8.dp, vertical = 2.dp)
                    .clip(RoundedCornerShape(50))
                    .background(DanoWhite.copy(alpha = 0.36f))
                    .align(Alignment.TopCenter)
            )
            // Animated sweeping light shimmer
            Canvas(modifier = Modifier.matchParentSize()) {
                val glowWidth = size.width * 0.28f
                val startX = shimmerX * size.width
                drawRect(
                    brush = Brush.horizontalGradient(
                        colors = listOf(Color.Transparent, DanoWhite.copy(alpha = 0.30f), Color.Transparent),
                        startX = startX,
                        endX = startX + glowWidth
                    )
                )
            }
        }
    }
}

@Composable
fun DanishFlagBadge(
    modifier: Modifier = Modifier,
    size: Dp = 24.dp
) {
    Canvas(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .border(1.dp, DanoWhite.copy(alpha = 0.25f), CircleShape)
    ) {
        drawRect(color = DanishRed)
        val crossThick = this.size.height * 0.18f
        drawRect(
            color = DanoWhite,
            topLeft = Offset(0f, (this.size.height - crossThick) / 2f),
            size = Size(this.size.width, crossThick)
        )
        drawRect(
            color = DanoWhite,
            topLeft = Offset(this.size.width * 0.30f, 0f),
            size = Size(crossThick, this.size.height)
        )
    }
}

@Composable
fun IranFlagBadge(
    modifier: Modifier = Modifier,
    size: Dp = 24.dp
) {
    Canvas(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .border(1.dp, DanoWhite.copy(alpha = 0.25f), CircleShape)
    ) {
        val h = this.size.height / 3f
        drawRect(color = Color(0xFF239F40), topLeft = Offset(0f, 0f), size = Size(this.size.width, h))
        drawRect(color = DanoWhite, topLeft = Offset(0f, h), size = Size(this.size.width, h))
        drawRect(color = Color(0xFFDA0000), topLeft = Offset(0f, h * 2f), size = Size(this.size.width, h))
        drawCircle(
            color = Color(0xFFDA0000),
            radius = this.size.minDimension * 0.11f,
            center = Offset(this.size.width / 2f, this.size.height / 2f)
        )
    }
}

@Composable
fun LiveAudioWaveform(
    isListening: Boolean,
    rmsLevel: Float,
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "wave")
    val phase by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(550, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "wave_phase"
    )

    val multipliers = listOf(0.45f, 0.72f, 0.95f, 0.60f, 1.0f, 0.65f, 0.90f, 0.70f, 0.42f)

    Row(
        modifier = modifier.height(44.dp),
        horizontalArrangement = Arrangement.spacedBy(5.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        multipliers.forEachIndexed { idx, base ->
            val dynamic = if (isListening) {
                val osc = if (idx % 2 == 0) phase else (1f - phase)
                (0.25f + (rmsLevel.coerceIn(0.15f, 1f) * 0.55f + osc * 0.35f) * base).coerceIn(0.18f, 1f)
            } else {
                0.18f
            }
            Box(
                modifier = Modifier
                    .size(width = 5.dp, height = (40f * dynamic).dp)
                    .clip(RoundedCornerShape(50))
                    .background(if (isListening) DanishRed else DanoBorder)
            )
        }
    }
}
