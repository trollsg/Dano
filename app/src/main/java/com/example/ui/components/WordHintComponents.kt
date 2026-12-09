package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties
import com.example.data.StoriesRoleplayData
import com.example.i18n.DanoStrings
import com.example.model.AppLanguage
import com.example.ui.theme.DanishRed
import com.example.ui.theme.DanishRedDark
import com.example.ui.theme.DanishRedSoft
import com.example.ui.theme.DanoBorder
import com.example.ui.theme.DanoBorderBright
import com.example.ui.theme.DanoGold
import com.example.ui.theme.DanoSky
import com.example.ui.theme.DanoSurface
import com.example.ui.theme.DanoSurfaceElevated
import com.example.ui.theme.DanoTextSecondary
import com.example.ui.theme.DanoWhite

/**
 * Duolingo-style Danish sentence renderer with subtle dotted underlines under each word.
 * - When hintsEnabled = true (learning steps & new words): tapping a word speaks it in Danish
 *   AND opens a crisp dark popover bubble right beneath that word showing its Persian meaning(s).
 * - When hintsEnabled = false (harder steps 11-14, reviews, Step 15 exam, Legendary): renders
 *   cleanly without dotted underlines or translation popups (still speaks word on tap).
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DanishSentenceWithHints(
    sentence: String,
    hintsEnabled: Boolean,
    onSpeakWord: (String) -> Unit,
    modifier: Modifier = Modifier,
    textStyle: TextStyle = MaterialTheme.typography.titleLarge,
    textColor: Color = DanoWhite
) {
    val words = remember(sentence) {
        sentence.trim().split(Regex("\\s+")).filter { it.isNotBlank() }
    }
    var activeWordIndex by remember(sentence) { mutableStateOf<Int?>(null) }

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        FlowRow(
            modifier = modifier,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            words.forEachIndexed { idx, rawWord ->
                val meaning = remember(rawWord) { StoriesRoleplayData.lookupPersianMeaning(rawWord) }
                val showUnderline = hintsEnabled && meaning != null
                val isSelected = activeWordIndex == idx && showUnderline

                Box {
                    Text(
                        text = rawWord,
                        style = textStyle,
                        fontWeight = FontWeight.ExtraBold,
                        color = if (isSelected) DanishRed else textColor,
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .clickable {
                                onSpeakWord(rawWord.trim(',', '.', '!', '?', '«', '»', '"', ':', ';'))
                                if (showUnderline) {
                                    activeWordIndex = if (activeWordIndex == idx) null else idx
                                }
                            }
                            .then(
                                if (showUnderline) {
                                    Modifier.drawBehind {
                                        val y = size.height + 2.dp.toPx()
                                        drawLine(
                                            color = if (isSelected) DanishRed else DanoTextSecondary.copy(alpha = 0.65f),
                                            start = Offset(0f, y),
                                            end = Offset(size.width, y),
                                            strokeWidth = 1.6.dp.toPx(),
                                            pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 6f), 0f)
                                        )
                                    }
                                } else {
                                    Modifier
                                }
                            )
                            .padding(horizontal = 2.dp, vertical = 2.dp)
                    )

                    if (isSelected && meaning != null) {
                        Popup(
                            alignment = Alignment.BottomCenter,
                            offset = IntOffset(0, 74),
                            onDismissRequest = { activeWordIndex = null },
                            properties = PopupProperties(focusable = false)
                        ) {
                            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                                Column(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(14.dp))
                                        .background(DanoSurfaceElevated)
                                        .border(1.5.dp, DanishRed.copy(alpha = 0.7f), RoundedCornerShape(14.dp))
                                        .padding(horizontal = 12.dp, vertical = 8.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = meaning,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = DanoWhite,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

/**
 * Minimal Duolingo-style Dual Audio Controls: ONLY Speaker (Normal) & Turtle (Slow), zero text clutter!
 */
@Composable
fun MinimalAudioControls(
    lang: AppLanguage,
    onPlayNormal: () -> Unit,
    onPlaySlow: () -> Unit,
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    val normalSize = if (compact) 44.dp else 48.dp
    val slowSize = if (compact) 42.dp else 46.dp
    val normalDesc = DanoStrings.audioNormalDesc(lang)
    val slowDesc = DanoStrings.audioSlowDesc(lang)

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Normal Speed Speaker Icon Button (3D tactile circle)
        Box(
            modifier = Modifier
                .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
                .testTag("audio_normal_icon_btn")
                .semantics { contentDescription = normalDesc }
                .clickable(onClick = onPlayNormal),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(normalSize)
                    .clip(CircleShape)
                    .background(DanishRedDark)
                    .padding(bottom = 3.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(normalSize)
                        .clip(CircleShape)
                        .background(DanishRed)
                        .border(1.dp, DanoWhite.copy(alpha = 0.22f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.VolumeUp,
                        contentDescription = normalDesc,
                        tint = DanoWhite,
                        modifier = Modifier.size(if (compact) 20.dp else 22.dp)
                    )
                }
            }
        }

        // Slow Speed Turtle Icon Button (3D tactile circle with crisp vector turtle)
        Box(
            modifier = Modifier
                .defaultMinSize(minWidth = 48.dp, minHeight = 48.dp)
                .testTag("audio_slow_icon_btn")
                .semantics { contentDescription = slowDesc }
                .clickable(onClick = onPlaySlow),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(slowSize)
                    .clip(CircleShape)
                    .background(Color(0xFF0A0D12))
                    .padding(bottom = 3.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(slowSize)
                        .clip(CircleShape)
                        .background(DanoSurface)
                        .border(1.4.dp, DanoBorderBright, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    TurtleIcon(
                        tint = DanoSky,
                        modifier = Modifier.size(if (compact) 21.dp else 23.dp)
                    )
                }
            }
        }
    }
}

/**
 * Clean minimal vector Turtle glyph for Slow Pronunciation playback.
 */
@Composable
fun TurtleIcon(
    tint: Color = DanoSky,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        // Shell dome
        drawArc(
            color = tint,
            startAngle = 180f,
            sweepAngle = 180f,
            useCenter = true,
            topLeft = Offset(w * 0.12f, h * 0.24f),
            size = Size(w * 0.62f, h * 0.60f)
        )
        // Shell inner pattern
        drawArc(
            color = Color(0xFF0E1116).copy(alpha = 0.45f),
            startAngle = 195f,
            sweepAngle = 150f,
            useCenter = false,
            topLeft = Offset(w * 0.22f, h * 0.34f),
            size = Size(w * 0.42f, h * 0.36f),
            style = Stroke(width = w * 0.06f, cap = StrokeCap.Round)
        )
        // Cute turtle head extending right
        drawCircle(
            color = tint,
            radius = w * 0.13f,
            center = Offset(w * 0.84f, h * 0.48f)
        )
        // Neck connector
        drawLine(
            color = tint,
            start = Offset(w * 0.68f, h * 0.54f),
            end = Offset(w * 0.80f, h * 0.50f),
            strokeWidth = w * 0.11f,
            cap = StrokeCap.Round
        )
        // Two little feet
        drawLine(
            color = tint,
            start = Offset(w * 0.26f, h * 0.56f),
            end = Offset(w * 0.24f, h * 0.74f),
            strokeWidth = w * 0.10f,
            cap = StrokeCap.Round
        )
        drawLine(
            color = tint,
            start = Offset(w * 0.58f, h * 0.56f),
            end = Offset(w * 0.60f, h * 0.74f),
            strokeWidth = w * 0.10f,
            cap = StrokeCap.Round
        )
    }
}
