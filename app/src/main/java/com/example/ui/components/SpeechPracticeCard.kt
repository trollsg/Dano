package com.example.ui.components

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.i18n.DanoStrings
import com.example.model.AppLanguage
import com.example.model.HugoMood
import com.example.model.WorldAccessory
import com.example.service.SpeechUiState
import com.example.ui.theme.DanishRed
import com.example.ui.theme.DanishRedDark
import com.example.ui.theme.DanoBorder
import com.example.ui.theme.DanoError
import com.example.ui.theme.DanoErrorSoft
import com.example.ui.theme.DanoGold
import com.example.ui.theme.DanoGreen
import com.example.ui.theme.DanoGreenSoft
import com.example.ui.theme.DanoSurface
import com.example.ui.theme.DanoTextSecondary
import com.example.ui.theme.DanoWhite

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SpeechPracticeCard(
    targetDanish: String,
    persianMeaning: String,
    phoneticFa: String,
    language: AppLanguage,
    speechState: SpeechUiState,
    accessory: WorldAccessory = WorldAccessory.VILLAGE_SCARF,
    hintsEnabled: Boolean = true,
    onSpeakDanish: (String, Boolean) -> Unit,
    onSpeakPersian: (String) -> Unit,
    onStartListening: () -> Unit,
    onStopListening: () -> Unit,
    onRetry: () -> Unit,
    onSkip: (() -> Unit)? = null
) {
    val context = LocalContext.current
    var permissionDenied by remember { mutableStateOf(false) }

    val micPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        permissionDenied = !granted
        if (granted) {
            onStartListening()
        }
    }

    val evaluation = speechState.evaluation
    val hugoMood = when {
        speechState.isListening -> HugoMood.LISTENING
        evaluation?.passed == true -> HugoMood.CHEER
        evaluation != null && !evaluation.passed -> HugoMood.EMPATHY
        else -> HugoMood.IDLE
    }

    val infinite = rememberInfiniteTransition(label = "mic_pulse")
    val micScale by infinite.animateFloat(
        initialValue = 1f,
        targetValue = 1.12f,
        animationSpec = infiniteRepeatable(tween(650, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "mic_scale"
    )

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        HugoMascot(
            size = 116.dp,
            mood = hugoMood,
            accessory = accessory,
            audioLevel = speechState.rmsLevel
        )

        // Target Phrase Card with dotted-underline hints + ONLY minimal Speaker & Turtle buttons
        TactileCard(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (evaluation != null && evaluation.wordStatuses.isNotEmpty()) {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        evaluation.wordStatuses.forEach { ws ->
                            val bg = if (ws.isMatched) DanoGreenSoft else DanoErrorSoft
                            val fg = if (ws.isMatched) DanoGreen else DanoError
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(bg)
                                    .border(1.dp, fg.copy(alpha = 0.55f), RoundedCornerShape(10.dp))
                                    .clickable { onSpeakDanish(ws.word, false) }
                                    .padding(horizontal = 10.dp, vertical = 5.dp)
                            ) {
                                Text(
                                    text = ws.word,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = fg,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            }
                        }
                    }
                } else {
                    DanishSentenceWithHints(
                        sentence = targetDanish,
                        hintsEnabled = hintsEnabled,
                        onSpeakWord = { w -> onSpeakDanish(w, false) },
                        textStyle = MaterialTheme.typography.headlineMedium
                    )
                }

                Text(
                    text = persianMeaning,
                    style = MaterialTheme.typography.bodyMedium,
                    color = DanoTextSecondary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.clickable { onSpeakPersian(persianMeaning) }
                )

                // ONLY two minimal audio buttons: Speaker (normal) & Turtle (slow)
                MinimalAudioControls(
                    lang = language,
                    onPlayNormal = { onSpeakDanish(targetDanish, false) },
                    onPlaySlow = { onSpeakDanish(targetDanish, true) }
                )
            }
        }

        // Live Audio Waveform
        LiveAudioWaveform(
            isListening = speechState.isListening,
            rmsLevel = speechState.rmsLevel
        )

        // Large Crimson Microphone Button
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(86.dp)
                .scale(if (speechState.isListening) micScale else 1f)
                .clip(CircleShape)
                .background(if (speechState.isListening) DanoError else DanishRed)
                .border(4.dp, DanishRedDark, CircleShape)
                .clickable {
                    if (speechState.isListening) {
                        onStopListening()
                    } else {
                        val hasPerm = ContextCompat.checkSelfPermission(
                            context,
                            Manifest.permission.RECORD_AUDIO
                        ) == PackageManager.PERMISSION_GRANTED
                        if (hasPerm) {
                            onStartListening()
                        } else {
                            micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                        }
                    }
                }
                .testTag("speech_mic_button")
        ) {
            Icon(
                imageVector = if (speechState.isListening) Icons.Filled.Stop else Icons.Filled.Mic,
                contentDescription = DanoStrings.speechPrompt(language),
                tint = DanoWhite,
                modifier = Modifier.size(38.dp)
            )
        }

        when {
            speechState.isListening -> {
                Text(
                    text = DanoStrings.listeningNow(language),
                    style = MaterialTheme.typography.titleSmall,
                    color = DanishRed,
                    fontWeight = FontWeight.Bold
                )
                if (speechState.partialText.isNotBlank()) {
                    Text(
                        text = speechState.partialText,
                        style = MaterialTheme.typography.bodyMedium,
                        color = DanoWhite
                    )
                }
            }
            permissionDenied -> {
                Text(
                    text = DanoStrings.micPermissionNeeded(language),
                    style = MaterialTheme.typography.bodySmall,
                    color = DanoError,
                    textAlign = TextAlign.Center
                )
            }
            speechState.isUnavailable -> {
                Text(
                    text = DanoStrings.speechUnavailable(language),
                    style = MaterialTheme.typography.bodySmall,
                    color = DanoGold,
                    textAlign = TextAlign.Center
                )
            }
            evaluation != null -> {
                val color = if (evaluation.passed) DanoGreen else DanoError
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(if (evaluation.passed) DanoGreenSoft else DanoErrorSoft)
                        .border(1.dp, color.copy(alpha = 0.5f), RoundedCornerShape(14.dp))
                        .padding(12.dp)
                ) {
                    Text(
                        text = DanoStrings.speechSimilarity(evaluation.similarityPercent, language),
                        style = MaterialTheme.typography.titleMedium,
                        color = color,
                        fontWeight = FontWeight.ExtraBold
                    )
                    if (evaluation.recognizedText.isNotBlank()) {
                        Text(
                            text = DanoStrings.youSaid(evaluation.recognizedText, language),
                            style = MaterialTheme.typography.bodySmall,
                            color = DanoTextSecondary,
                            textAlign = TextAlign.Center
                        )
                    }
                    if (!evaluation.passed) {
                        Spacer(modifier = Modifier.height(4.dp))
                        TactileButton(
                            text = DanoStrings.tryAgain(language),
                            onClick = onRetry,
                            containerColor = DanoSurface,
                            shadowColor = DanoBorder,
                            modifier = Modifier.fillMaxWidth(0.7f)
                        )
                    }
                }
            }
        }

        if (onSkip != null) {
            Text(
                text = DanoStrings.cantSpeakNow(language),
                style = MaterialTheme.typography.labelMedium,
                color = DanoTextSecondary,
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .clickable { onSkip() }
                    .padding(horizontal = 12.dp, vertical = 8.dp)
                    .testTag("speech_skip_btn")
            )
        }
    }
}
