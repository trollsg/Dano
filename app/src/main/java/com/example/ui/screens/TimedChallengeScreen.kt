package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.CurriculumData
import com.example.i18n.DanoStrings
import com.example.model.AppLanguage
import com.example.model.HugoMood
import com.example.model.VocabItem
import com.example.ui.components.CelebrationConfettiCanvas
import com.example.ui.components.GlossyProgressBar
import com.example.ui.components.HugoMascot
import com.example.ui.components.TactileButton
import com.example.ui.components.TactileCard
import com.example.ui.theme.DanishRed
import com.example.ui.theme.DanishRedDark
import com.example.ui.theme.DanoBg
import com.example.ui.theme.DanoBorder
import com.example.ui.theme.DanoError
import com.example.ui.theme.DanoGold
import com.example.ui.theme.DanoGoldDark
import com.example.ui.theme.DanoGreen
import com.example.ui.theme.DanoGreenDark
import com.example.ui.theme.DanoSurface
import com.example.ui.theme.DanoTextSecondary
import com.example.ui.theme.DanoWhite
import kotlinx.coroutines.delay

/**
 * 60-second Speed Matching Timed Challenge launched beside map bends!
 */
@Composable
fun TimedChallengeScreen(
    worldId: Int,
    timeBoosterCount: Int,
    language: AppLanguage,
    onSpeakWord: (String, Boolean) -> Unit,
    onPlayCorrect: () -> Unit,
    onPlayWrong: () -> Unit,
    onUseTimeBooster: () -> Boolean,
    onFinishChallenge: (Int) -> Unit,
    onClose: () -> Unit
) {
    val worldVocab = remember(worldId) {
        val chapters = CurriculumData.worldsById[worldId]?.chapterIds.orEmpty()
        val list = chapters.flatMap { CurriculumData.chaptersById[it]?.vocabulary.orEmpty() }
        if (list.size >= 8) list.shuffled() else CurriculumData.allVocabulary.shuffled()
    }

    var secondsLeft by remember { mutableIntStateOf(60) }
    var isFinished by remember { mutableStateOf(false) }
    var totalMatches by remember { mutableIntStateOf(0) }
    var waveIndex by remember { mutableIntStateOf(0) }

    val currentWave = remember(waveIndex, worldVocab) {
        val start = (waveIndex * 4) % worldVocab.size
        (0 until 4).map { worldVocab[(start + it) % worldVocab.size] }
    }
    val shuffledRight = remember(waveIndex, currentWave) { currentWave.shuffled() }
    val matchedInWave = remember(waveIndex) { mutableStateListOf<String>() }
    var selectedLeft by remember(waveIndex) { mutableStateOf<VocabItem?>(null) }
    var selectedRight by remember(waveIndex) { mutableStateOf<VocabItem?>(null) }

    BackHandler { onClose() }

    LaunchedEffect(isFinished) {
        while (!isFinished && secondsLeft > 0) {
            delay(1000L)
            secondsLeft -= 1
            if (secondsLeft <= 0) {
                isFinished = true
                onFinishChallenge(totalMatches)
            }
        }
    }

    if (isFinished) {
        val earnedXp = (totalMatches * 8).coerceIn(20, 120)
        val earnedRubies = if (totalMatches >= 8) 25 else 10
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(DanoBg)
                .statusBarsPadding()
                .navigationBarsPadding(),
            contentAlignment = Alignment.Center
        ) {
            if (totalMatches >= 6) CelebrationConfettiCanvas()
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 500.dp)
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                HugoMascot(size = 164.dp, mood = if (totalMatches >= 4) HugoMood.CHEER else HugoMood.IDLE)
                Text(
                    text = if (totalMatches >= 8) DanoStrings.timedVictoryTitle(language) else DanoStrings.timedFinishTitle(language),
                    style = MaterialTheme.typography.headlineLarge,
                    color = DanoWhite,
                    fontWeight = FontWeight.Black,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = DanoStrings.timedMatchesCount(totalMatches, language),
                    style = MaterialTheme.typography.titleLarge,
                    color = DanoGold,
                    fontWeight = FontWeight.ExtraBold
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    TactileCard(accentColor = DanoGold, selected = true, modifier = Modifier.weight(1f)) {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(14.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "+${DanoStrings.formatNumber(earnedXp, language)}",
                                style = MaterialTheme.typography.headlineSmall,
                                color = DanoGold,
                                fontWeight = FontWeight.Black
                            )
                            Text(
                                text = DanoStrings.earnedXpShortLabel(language),
                                style = MaterialTheme.typography.labelMedium,
                                color = DanoTextSecondary
                            )
                        }
                    }
                    TactileCard(accentColor = DanishRed, selected = true, modifier = Modifier.weight(1f)) {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(14.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "+${DanoStrings.formatNumber(earnedRubies, language)} 💎",
                                style = MaterialTheme.typography.headlineSmall,
                                color = DanishRed,
                                fontWeight = FontWeight.Black
                            )
                            Text(
                                text = DanoStrings.earnedRubiesShortLabel(language),
                                style = MaterialTheme.typography.labelMedium,
                                color = DanoTextSecondary
                            )
                        }
                    }
                }
                TactileButton(
                    text = DanoStrings.backToMap(language),
                    containerColor = DanoGreen,
                    shadowColor = DanoGreenDark,
                    onClick = onClose,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("timed_done_btn")
                )
            }
        }
        return
    }

    fun tryMatch(left: VocabItem?, right: VocabItem?) {
        if (left == null || right == null) return
        if (left.id == right.id) {
            onPlayCorrect()
            matchedInWave.add(left.id)
            totalMatches += 1
            selectedLeft = null
            selectedRight = null
            if (matchedInWave.size == currentWave.size) {
                waveIndex += 1
            }
        } else {
            onPlayWrong()
            selectedLeft = null
            selectedRight = null
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DanoBg)
            .statusBarsPadding()
            .navigationBarsPadding(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Top bar: Close + Timer bar + Remaining seconds
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                IconButton(onClick = onClose, modifier = Modifier.testTag("timed_close_btn")) {
                    Icon(Icons.Filled.Close, contentDescription = DanoStrings.closeLabel(language), tint = DanoTextSecondary)
                }

                GlossyProgressBar(
                    progress = (secondsLeft / 60f).coerceIn(0.02f, 1f),
                    height = 16.dp,
                    fillBrush = if (secondsLeft <= 15) {
                        Brush.horizontalGradient(listOf(DanoError, DanishRed))
                    } else {
                        Brush.horizontalGradient(listOf(DanoGold, DanishRed))
                    },
                    modifier = Modifier.weight(1f)
                )

                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(if (secondsLeft <= 15) DanoError.copy(alpha = 0.25f) else DanoSurface)
                        .border(1.2.dp, if (secondsLeft <= 15) DanoError else DanoGold, RoundedCornerShape(50))
                        .padding(horizontal = 10.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Filled.Timer, contentDescription = null, tint = if (secondsLeft <= 15) DanoError else DanoGold, modifier = Modifier.size(16.dp))
                    Text(
                        text = DanoStrings.timedTimeLeft(secondsLeft, language),
                        style = MaterialTheme.typography.labelLarge,
                        color = DanoWhite,
                        fontWeight = FontWeight.Black
                    )
                }
            }

            // Title & Match Counter
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = DanoStrings.timedChallengeTitle(language),
                    style = MaterialTheme.typography.titleLarge,
                    color = DanoWhite,
                    fontWeight = FontWeight.Black
                )
                Text(
                    text = DanoStrings.timedMatchesCount(totalMatches, language),
                    style = MaterialTheme.typography.titleSmall,
                    color = DanoGold,
                    fontWeight = FontWeight.ExtraBold
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Two-column rapid matching grid
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    currentWave.forEach { item ->
                        val matched = item.id in matchedInWave
                        val selected = selectedLeft?.id == item.id
                        TactileCard(
                            selected = selected || matched,
                            accentColor = if (matched) DanoGreen else DanishRed,
                            onClick = if (matched) null else ({
                                onSpeakWord(item.danish, true)
                                selectedLeft = item
                                tryMatch(item, selectedRight)
                            }),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 20.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = item.danish,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = if (matched) DanoGreen.copy(alpha = 0.45f) else DanoWhite,
                                    fontWeight = FontWeight.ExtraBold,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    shuffledRight.forEach { item ->
                        val matched = item.id in matchedInWave
                        val selected = selectedRight?.id == item.id
                        TactileCard(
                            selected = selected || matched,
                            accentColor = if (matched) DanoGreen else DanishRed,
                            onClick = if (matched) null else ({
                                onSpeakWord(item.persian, false)
                                selectedRight = item
                                tryMatch(selectedLeft, item)
                            }),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 20.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = item.persian,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = if (matched) DanoGreen.copy(alpha = 0.45f) else DanoWhite,
                                    fontWeight = FontWeight.Bold,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }
            }

            // Optional Extra Time Booster button
            if (timeBoosterCount > 0) {
                TactileButton(
                    text = "⏱️ ${DanoStrings.timedUseBooster(timeBoosterCount, language)}",
                    containerColor = DanoGold,
                    shadowColor = DanoGoldDark,
                    contentColor = DanoBg,
                    onClick = {
                        if (onUseTimeBooster()) {
                            secondsLeft += 15
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("use_time_booster_btn")
                )
            }
        }
    }
}
