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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.i18n.DanoStrings
import com.example.model.AppLanguage
import com.example.model.InteractiveStory
import com.example.model.RoleplayScenario
import com.example.model.StoryStep
import com.example.ui.components.DanishSentenceWithHints
import com.example.ui.components.GlossyProgressBar
import com.example.ui.components.MinimalAudioControls
import com.example.ui.components.TactileButton
import com.example.ui.components.TactileCard
import com.example.ui.theme.DanishRed
import com.example.ui.theme.DanoBg
import com.example.ui.theme.DanoBorder
import com.example.ui.theme.DanoError
import com.example.ui.theme.DanoGold
import com.example.ui.theme.DanoGreen
import com.example.ui.theme.DanoGreenDark
import com.example.ui.theme.DanoSurface
import com.example.ui.theme.DanoTextSecondary
import com.example.ui.theme.DanoWhite

/**
 * Interactive Short Story Player: advances line-by-line with TTS audio, dotted-underline hints,
 * and inline comprehension questions!
 */
@Composable
fun InteractiveStoryScreen(
    story: InteractiveStory,
    language: AppLanguage,
    onSpeakDanish: (String, Boolean) -> Unit,
    onPlayCorrect: () -> Unit,
    onPlayWrong: () -> Unit,
    onCompleteStory: (InteractiveStory) -> Unit,
    onClose: () -> Unit
) {
    var revealedCount by remember(story.id) { mutableIntStateOf(1) }
    var answeredQuestionCorrectly by remember(story.id, revealedCount) { mutableStateOf(false) }
    var wrongSelectionIdx by remember(story.id, revealedCount) { mutableIntStateOf(-1) }
    val listState = rememberLazyListState()

    BackHandler { onClose() }

    val currentStep = story.steps.getOrNull(revealedCount - 1)
    val waitingOnQuestion = currentStep is StoryStep.Question && !answeredQuestionCorrectly
    val isLastStep = revealedCount >= story.steps.size

    LaunchedEffect(revealedCount) {
        if (currentStep is StoryStep.Line) {
            onSpeakDanish(currentStep.danishText, false)
        }
        if (revealedCount > 1) {
            listState.animateScrollToItem((revealedCount - 1).coerceAtLeast(0))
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
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                IconButton(onClick = onClose, modifier = Modifier.testTag("story_close_btn")) {
                    Icon(Icons.Filled.Close, contentDescription = DanoStrings.closeLabel(language), tint = DanoTextSecondary)
                }
                GlossyProgressBar(
                    progress = revealedCount.toFloat() / story.steps.size.coerceAtLeast(1),
                    height = 14.dp,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = story.emoji,
                    style = MaterialTheme.typography.headlineSmall
                )
            }

            Text(
                text = DanoStrings.pick(language, story.titleFa, story.titleDa),
                style = MaterialTheme.typography.headlineSmall,
                color = DanoWhite,
                fontWeight = FontWeight.Black
            )

            LazyColumn(
                state = listState,
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                itemsIndexed(story.steps.take(revealedCount)) { idx, step ->
                    when (step) {
                        is StoryStep.Line -> {
                            TactileCard {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Text(text = step.avatarEmoji, style = MaterialTheme.typography.headlineMedium)
                                        Text(
                                            text = DanoStrings.pick(language, step.speakerFa, step.speakerDa),
                                            style = MaterialTheme.typography.labelLarge,
                                            color = DanishRed,
                                            fontWeight = FontWeight.ExtraBold,
                                            modifier = Modifier.weight(1f)
                                        )
                                        MinimalAudioControls(
                                            lang = language,
                                            compact = true,
                                            onPlayNormal = { onSpeakDanish(step.danishText, false) },
                                            onPlaySlow = { onSpeakDanish(step.danishText, true) }
                                        )
                                    }
                                    DanishSentenceWithHints(
                                        sentence = step.danishText,
                                        hintsEnabled = true,
                                        onSpeakWord = { w -> onSpeakDanish(w, false) },
                                        textStyle = MaterialTheme.typography.titleMedium
                                    )
                                    Text(
                                        text = step.persianTranslation,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = DanoTextSecondary
                                    )
                                }
                            }
                        }

                        is StoryStep.Question -> {
                            val isActiveQuestion = idx == revealedCount - 1
                            val options = if (language == AppLanguage.FA) step.optionsFa else step.optionsDa
                            TactileCard(accentColor = DanoGold, selected = isActiveQuestion) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Text(
                                        text = DanoStrings.pick(language, step.promptFa, step.promptDa),
                                        style = MaterialTheme.typography.titleMedium,
                                        color = DanoGold,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                    options.forEachIndexed { optIdx, text ->
                                        val isRightAnswered = (!isActiveQuestion || answeredQuestionCorrectly) && optIdx == step.correctIndex
                                        val isWrongTap = isActiveQuestion && wrongSelectionIdx == optIdx
                                        TactileCard(
                                            selected = isRightAnswered || isWrongTap,
                                            accentColor = when {
                                                isRightAnswered -> DanoGreen
                                                isWrongTap -> DanoError
                                                else -> DanoBorder
                                            },
                                            onClick = if (isActiveQuestion && !answeredQuestionCorrectly) ({
                                                if (optIdx == step.correctIndex) {
                                                    answeredQuestionCorrectly = true
                                                    wrongSelectionIdx = -1
                                                    onPlayCorrect()
                                                } else {
                                                    wrongSelectionIdx = optIdx
                                                    onPlayWrong()
                                                }
                                            }) else null,
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Text(
                                                text = text,
                                                style = MaterialTheme.typography.titleSmall,
                                                color = DanoWhite,
                                                fontWeight = FontWeight.Bold,
                                                modifier = Modifier.padding(14.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            TactileButton(
                text = if (isLastStep) {
                    "${DanoStrings.storyFinishBtn(language)} (+${DanoStrings.formatNumber(story.rubyReward, language)} 💎)"
                } else {
                    DanoStrings.storyNextLine(language)
                },
                enabled = !waitingOnQuestion,
                containerColor = if (isLastStep) DanoGreen else DanishRed,
                shadowColor = if (isLastStep) DanoGreenDark else com.example.ui.theme.DanishRedDark,
                onClick = {
                    if (isLastStep) {
                        onCompleteStory(story)
                        onClose()
                    } else {
                        revealedCount += 1
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("story_next_btn")
            )
        }
    }
}

/**
 * Interactive Multi-Turn Conversation Roleplay Screen!
 */
@Composable
fun RoleplayConversationScreen(
    scenario: RoleplayScenario,
    language: AppLanguage,
    onSpeakDanish: (String, Boolean) -> Unit,
    onPlayCorrect: () -> Unit,
    onPlayWrong: () -> Unit,
    onCompleteRoleplay: (RoleplayScenario) -> Unit,
    onClose: () -> Unit
) {
    var turnIdx by remember(scenario.id) { mutableIntStateOf(0) }
    var selectedChoiceIdx by remember(scenario.id, turnIdx) { mutableIntStateOf(-1) }
    var passedTurn by remember(scenario.id, turnIdx) { mutableStateOf(false) }

    BackHandler { onClose() }

    val turn = scenario.turns.getOrNull(turnIdx) ?: return
    val isLastTurn = turnIdx >= scenario.turns.lastIndex

    LaunchedEffect(turnIdx) {
        onSpeakDanish(turn.partnerDanish, false)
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
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                IconButton(onClick = onClose, modifier = Modifier.testTag("roleplay_close_btn")) {
                    Icon(Icons.Filled.Close, contentDescription = DanoStrings.closeLabel(language), tint = DanoTextSecondary)
                }
                GlossyProgressBar(
                    progress = (turnIdx + 1).toFloat() / scenario.turns.size.coerceAtLeast(1),
                    height = 14.dp,
                    modifier = Modifier.weight(1f)
                )
                Text(text = scenario.partnerEmoji, style = MaterialTheme.typography.headlineSmall)
            }

            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = DanoStrings.pick(language, scenario.titleFa, scenario.titleDa),
                    style = MaterialTheme.typography.headlineSmall,
                    color = DanoWhite,
                    fontWeight = FontWeight.Black
                )
                Text(
                    text = DanoStrings.pick(language, scenario.settingFa, scenario.settingDa),
                    style = MaterialTheme.typography.bodySmall,
                    color = DanoTextSecondary
                )
            }

            // Partner Speech Card
            TactileCard(accentColor = DanishRed, selected = true) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(text = scenario.partnerEmoji, style = MaterialTheme.typography.headlineSmall)
                            Text(
                                text = DanoStrings.pick(language, scenario.partnerNameFa, scenario.partnerNameDa),
                                style = MaterialTheme.typography.titleSmall,
                                color = DanishRed,
                                fontWeight = FontWeight.ExtraBold
                            )
                        }
                        MinimalAudioControls(
                            lang = language,
                            compact = true,
                            onPlayNormal = { onSpeakDanish(turn.partnerDanish, false) },
                            onPlaySlow = { onSpeakDanish(turn.partnerDanish, true) }
                        )
                    }

                    DanishSentenceWithHints(
                        sentence = turn.partnerDanish,
                        hintsEnabled = true,
                        onSpeakWord = { w -> onSpeakDanish(w, false) },
                        textStyle = MaterialTheme.typography.titleLarge
                    )

                    Text(
                        text = turn.partnerPersian,
                        style = MaterialTheme.typography.bodySmall,
                        color = DanoTextSecondary
                    )
                }
            }

            Text(
                text = DanoStrings.pick(language, turn.promptFa, turn.promptDa),
                style = MaterialTheme.typography.titleMedium,
                color = DanoGold,
                fontWeight = FontWeight.ExtraBold
            )

            // User Response Choices
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                turn.choices.forEachIndexed { idx, choice ->
                    val isSelected = selectedChoiceIdx == idx
                    val isCorrectChoice = idx == turn.correctIndex
                    val accent = when {
                        isSelected && isCorrectChoice -> DanoGreen
                        isSelected && !isCorrectChoice -> DanoError
                        else -> DanoBorder
                    }

                    TactileCard(
                        selected = isSelected,
                        accentColor = accent,
                        onClick = {
                            selectedChoiceIdx = idx
                            onSpeakDanish(choice.danish, false)
                            if (isCorrectChoice) {
                                passedTurn = true
                                onPlayCorrect()
                            } else {
                                onPlayWrong()
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("rp_choice_$idx")
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = choice.danish,
                                style = MaterialTheme.typography.titleSmall,
                                color = DanoWhite,
                                fontWeight = FontWeight.ExtraBold
                            )
                            Text(
                                text = choice.persian,
                                style = MaterialTheme.typography.bodySmall,
                                color = DanoTextSecondary
                            )
                            if (isSelected) {
                                Text(
                                    text = DanoStrings.pick(language, choice.feedbackFa, choice.feedbackDa),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (isCorrectChoice) DanoGreen else DanoError,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            TactileButton(
                text = if (isLastTurn) {
                    "${DanoStrings.roleplayFinishBtn(language)} (+${DanoStrings.formatNumber(scenario.rubyReward, language)} 💎)"
                } else {
                    DanoStrings.continueLabel(language)
                },
                enabled = passedTurn,
                containerColor = DanoGreen,
                shadowColor = DanoGreenDark,
                onClick = {
                    if (isLastTurn) {
                        onCompleteRoleplay(scenario)
                        onClose()
                    } else {
                        turnIdx += 1
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("roleplay_next_btn")
            )
        }
    }
}
