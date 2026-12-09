package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.data.CurriculumData
import com.example.data.ExerciseGenerator
import com.example.i18n.DanoStrings
import com.example.model.AppLanguage
import com.example.model.DialogueTurn
import com.example.model.Exercise
import com.example.model.HugoMood
import com.example.model.LessonType
import com.example.model.WorldAccessory
import com.example.service.SpeechUiState
import com.example.ui.components.CelebrationConfettiCanvas
import com.example.ui.components.DanishSentenceWithHints
import com.example.ui.components.GlossyProgressBar
import com.example.ui.components.HugoMascot
import com.example.ui.components.MinimalAudioControls
import com.example.ui.components.SpeechPracticeCard
import com.example.ui.components.TactileButton
import com.example.ui.components.TactileCard
import com.example.ui.components.TactileWordChip
import com.example.ui.theme.DanishRed
import com.example.ui.theme.DanishRedDark
import com.example.ui.theme.DanishRedSoft
import com.example.ui.theme.DanoBg
import com.example.ui.theme.DanoBorder
import com.example.ui.theme.DanoError
import com.example.ui.theme.DanoErrorDark
import com.example.ui.theme.DanoGold
import com.example.ui.theme.DanoGoldDark
import com.example.ui.theme.DanoGoldSoft
import com.example.ui.theme.DanoGreen
import com.example.ui.theme.DanoGreenDark
import com.example.ui.theme.DanoGreenSoft
import com.example.ui.theme.DanoSurface
import com.example.ui.theme.DanoSurfaceElevated
import com.example.ui.theme.DanoTextMuted
import com.example.ui.theme.DanoTextSecondary
import com.example.ui.theme.DanoViolet
import com.example.ui.theme.DanoWhite
import com.example.viewmodel.ActiveSession
import com.example.viewmodel.SessionMode
import kotlinx.coroutines.delay
import java.util.Calendar
import kotlin.math.roundToInt

private enum class FeedbackState { NONE, CORRECT, WRONG }

@Composable
fun ExerciseScreen(
    session: ActiveSession,
    hearts: Int,
    streakDays: Int,
    streakHistoryDates: Set<String>,
    language: AppLanguage,
    speechState: SpeechUiState,
    showHeartsRefillDialog: Boolean,
    onSpeakWord: (String, Boolean, Boolean) -> Unit,
    onPlayCombo: () -> Unit,
    onStartListening: (String) -> Unit,
    onStopListening: () -> Unit,
    onResetSpeech: () -> Unit,
    onRecordCorrect: (String?, Boolean) -> Unit,
    onRecordWrong: (String?) -> Unit,
    onAdvance: () -> Unit,
    onStartQuickRefill: () -> Unit,
    onDismissHeartsRefill: () -> Unit,
    onCloseSession: () -> Unit
) {
    var showExitConfirm by remember { mutableStateOf(false) }
    var consecutiveCorrect by remember(session.lesson?.id, session.mode) { mutableIntStateOf(0) }
    var showComboBanner by remember { mutableStateOf(false) }
    var showDedicatedStreakScreen by remember(session.isCompleted) { mutableStateOf(false) }

    val shakeOffset = remember { Animatable(0f) }

    BackHandler(enabled = !session.isCompleted) {
        showExitConfirm = true
    }

    val accessory = session.lesson?.worldId?.let { CurriculumData.worldsById[it]?.accessory }
        ?: WorldAccessory.VILLAGE_SCARF

    if (session.isCompleted) {
        if (showDedicatedStreakScreen) {
            DedicatedStreakCelebrationScreen(
                streakDays = streakDays,
                streakHistoryDates = streakHistoryDates,
                language = language,
                accessory = accessory,
                onContinue = onCloseSession
            )
        } else {
            LessonCompletedCelebrationScreen(
                session = session,
                language = language,
                accessory = accessory,
                onContinue = {
                    if (session.streakIncreasedToday) {
                        showDedicatedStreakScreen = true
                    } else {
                        onCloseSession()
                    }
                }
            )
        }
        return
    }

    val exercise = session.exercises.getOrNull(session.currentIndex) ?: return
    val progressRatio = (session.currentIndex + 1).toFloat() / session.exercises.size.coerceAtLeast(1)
    val hintsEnabled = session.wordHintsEnabled

    var feedback by remember(exercise.id) { mutableStateOf(FeedbackState.NONE) }
    var showExplanation by remember(exercise.id) { mutableStateOf(false) }
    var expectedAnswerHint by remember(exercise.id) { mutableStateOf("") }
    var selectedChoiceIdx by remember(exercise.id) { mutableIntStateOf(-1) }
    var selectedBlankOption by remember(exercise.id) { mutableStateOf<String?>(null) }
    val selectedBankIndices = remember(exercise.id) { mutableStateListOf<Int>() }
    val matchedPairIds = remember(exercise.id) { mutableStateListOf<String>() }
    var selectedLeftId by remember(exercise.id) { mutableStateOf<String?>(null) }
    var selectedRightId by remember(exercise.id) { mutableStateOf<String?>(null) }
    var speechReported by remember(exercise.id) { mutableStateOf(false) }

    val activeHugoMood = when (feedback) {
        FeedbackState.CORRECT -> HugoMood.CHEER
        FeedbackState.WRONG -> HugoMood.EMPATHY
        FeedbackState.NONE -> HugoMood.IDLE
    }

    LaunchedEffect(feedback, exercise.id) {
        if (feedback == FeedbackState.WRONG) {
            val pattern = listOf(-16f, 14f, -10f, 8f, -4f, 0f)
            for (target in pattern) {
                shakeOffset.animateTo(target, animationSpec = tween(40))
            }
        }
    }

    LaunchedEffect(exercise.id) {
        showComboBanner = false
        when (exercise) {
            is Exercise.WordCard -> onSpeakWord(exercise.vocab.danish, true, false)
            is Exercise.ListeningChoice -> onSpeakWord(exercise.audioDanish, true, false)
            is Exercise.SpeechPractice -> onSpeakWord(exercise.targetDanish, true, false)
            is Exercise.WordBank -> if (exercise.promptIsDanish) onSpeakWord(exercise.promptText, true, false)
            else -> Unit
        }
    }

    fun handleScoredCorrect(wordId: String?, isPronunciation: Boolean) {
        consecutiveCorrect += 1
        feedback = FeedbackState.CORRECT
        onRecordCorrect(wordId, isPronunciation)
        if (consecutiveCorrect >= 3 && consecutiveCorrect % 3 == 0) {
            showComboBanner = true
            onPlayCombo()
        }
    }

    fun handleScoredWrong(wordId: String?, hint: String) {
        consecutiveCorrect = 0
        showComboBanner = false
        showExplanation = false
        expectedAnswerHint = hint
        feedback = FeedbackState.WRONG
        onRecordWrong(wordId)
    }

    LaunchedEffect(speechState.evaluation, exercise.id) {
        val eval = speechState.evaluation
        if (exercise is Exercise.SpeechPractice && eval != null && !speechReported) {
            if (eval.passed) {
                speechReported = true
                handleScoredCorrect(exercise.wordId, true)
            }
        }
    }

    val canCheck = when (exercise) {
        is Exercise.WordCard -> true
        is Exercise.WordBank -> selectedBankIndices.isNotEmpty()
        is Exercise.ListeningChoice -> selectedChoiceIdx >= 0
        is Exercise.MatchingPairs -> matchedPairIds.size == exercise.pairs.size
        is Exercise.FillBlank -> selectedBlankOption != null
        is Exercise.SpeechPractice -> feedback == FeedbackState.CORRECT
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
                .offset { IntOffset(shakeOffset.value.roundToInt(), 0) }
        ) {
            // Top Glossy Progress Bar + Hearts
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                IconButton(
                    onClick = { showExitConfirm = true },
                    modifier = Modifier.testTag("exercise_close_btn")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = DanoStrings.closeLabel(language),
                        tint = DanoTextSecondary
                    )
                }

                GlossyProgressBar(
                    progress = progressRatio,
                    height = 16.dp,
                    fillBrush = if (session.mode == SessionMode.LEGENDARY) {
                        Brush.horizontalGradient(listOf(DanoViolet, DanoGold))
                    } else {
                        Brush.horizontalGradient(listOf(DanishRed, Color(0xFFF43F5E), DanoGold))
                    },
                    modifier = Modifier.weight(1f)
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(DanishRedSoft)
                        .border(1.2.dp, DanishRed.copy(alpha = 0.5f), RoundedCornerShape(50))
                        .padding(horizontal = 10.dp, vertical = 5.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Favorite,
                        contentDescription = null,
                        tint = DanishRed,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = DanoStrings.formatNumber(hearts, language),
                        style = MaterialTheme.typography.labelLarge,
                        color = DanoWhite,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }

            // 3-in-a-Row Fiery Combo Streak Banner
            AnimatedVisibility(
                visible = showComboBanner,
                enter = scaleIn(spring(dampingRatio = Spring.DampingRatioMediumBouncy)) + fadeIn(),
                exit = fadeOut()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 18.dp, vertical = 4.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Brush.horizontalGradient(listOf(DanishRed, DanoGold)))
                        .padding(horizontal = 16.dp, vertical = 9.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = DanoStrings.comboStreakBanner(consecutiveCorrect, language),
                        style = MaterialTheme.typography.titleMedium,
                        color = DanoWhite,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }

            // Scrollable Exercise Content (Clean, minimal, intuitive!)
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 18.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                when {
                    session.mode == SessionMode.LEGENDARY -> {
                        SpecialTagBanner("👑 ${DanoStrings.legendaryModeBadge(language)}", DanoGold)
                    }
                    session.mode == SessionMode.HEART_REFILL -> {
                        SpecialTagBanner(DanoStrings.refillHeartsHeader(language), DanoGreen)
                    }
                    session.lesson?.type == LessonType.CHAPTER_FINAL_EXAM -> {
                        SpecialTagBanner(DanoStrings.finalExamBadge(language), DanoGold)
                    }
                    session.lesson?.type == LessonType.DIALOGUE_CHEST && session.currentIndex == 0 && session.chapter != null -> {
                        DialogueSceneCard(
                            turns = session.chapter.dialogue,
                            language = language,
                            hintsEnabled = hintsEnabled,
                            onSpeakDanish = { onSpeakWord(it, true, false) },
                            onSpeakPersian = { onSpeakWord(it, false, false) }
                        )
                    }
                }

                when (exercise) {
                    is Exercise.WordCard -> WordCardView(
                        exercise = exercise,
                        hugoMood = activeHugoMood,
                        accessory = accessory,
                        language = language,
                        onSpeakDanish = { text, slow -> onSpeakWord(text, true, slow) },
                        onSpeakPersian = { text -> onSpeakWord(text, false, false) }
                    )

                    is Exercise.WordBank -> WordBankView(
                        exercise = exercise,
                        selectedIndices = selectedBankIndices,
                        hintsEnabled = hintsEnabled,
                        hugoMood = activeHugoMood,
                        accessory = accessory,
                        language = language,
                        enabled = feedback == FeedbackState.NONE,
                        onSpeakDanish = { text, slow -> onSpeakWord(text, true, slow) },
                        onSpeakPersian = { text -> onSpeakWord(text, false, false) },
                        onToggleBankIndex = { idx ->
                            val token = exercise.bankTokens[idx]
                            onSpeakWord(token, exercise.answerIsDanish, false)
                            if (idx in selectedBankIndices) selectedBankIndices.remove(idx)
                            else selectedBankIndices.add(idx)
                        },
                        onRemoveSelected = { idx ->
                            val token = exercise.bankTokens[idx]
                            onSpeakWord(token, exercise.answerIsDanish, false)
                            selectedBankIndices.remove(idx)
                        }
                    )

                    is Exercise.ListeningChoice -> ListeningChoiceView(
                        exercise = exercise,
                        selectedIdx = selectedChoiceIdx,
                        feedback = feedback,
                        hintsEnabled = hintsEnabled,
                        audioOnly = session.mode == SessionMode.LISTENING_PRACTICE,
                        hugoMood = activeHugoMood,
                        accessory = accessory,
                        language = language,
                        onSpeakDanish = { text, slow -> onSpeakWord(text, true, slow) },
                        onSelectOption = { idx ->
                            val opt = exercise.options[idx]
                            onSpeakWord(opt.text, opt.isDanish, false)
                            if (feedback == FeedbackState.NONE) {
                                selectedChoiceIdx = idx
                            }
                        }
                    )

                    is Exercise.MatchingPairs -> MatchingPairsView(
                        exercise = exercise,
                        matchedIds = matchedPairIds,
                        selectedLeftId = selectedLeftId,
                        selectedRightId = selectedRightId,
                        hugoMood = activeHugoMood,
                        accessory = accessory,
                        language = language,
                        onTapDanish = { item ->
                            onSpeakWord(item.danish, true, false)
                            if (item.id in matchedPairIds) return@MatchingPairsView
                            selectedLeftId = item.id
                            if (selectedRightId != null) {
                                if (selectedRightId == item.id) {
                                    matchedPairIds.add(item.id)
                                    selectedLeftId = null
                                    selectedRightId = null
                                    if (matchedPairIds.size == exercise.pairs.size) {
                                        handleScoredCorrect(item.id, false)
                                    } else {
                                        onRecordCorrect(item.id, false)
                                    }
                                } else {
                                    consecutiveCorrect = 0
                                    onRecordWrong(item.id)
                                    selectedLeftId = null
                                    selectedRightId = null
                                }
                            }
                        },
                        onTapPersian = { item ->
                            onSpeakWord(item.persian, false, false)
                            if (item.id in matchedPairIds) return@MatchingPairsView
                            selectedRightId = item.id
                            if (selectedLeftId != null) {
                                if (selectedLeftId == item.id) {
                                    matchedPairIds.add(item.id)
                                    selectedLeftId = null
                                    selectedRightId = null
                                    if (matchedPairIds.size == exercise.pairs.size) {
                                        handleScoredCorrect(item.id, false)
                                    } else {
                                        onRecordCorrect(item.id, false)
                                    }
                                } else {
                                    consecutiveCorrect = 0
                                    onRecordWrong(selectedLeftId)
                                    selectedLeftId = null
                                    selectedRightId = null
                                }
                            }
                        }
                    )

                    is Exercise.FillBlank -> FillBlankView(
                        exercise = exercise,
                        selectedOption = selectedBlankOption,
                        feedback = feedback,
                        hintsEnabled = hintsEnabled,
                        hugoMood = activeHugoMood,
                        accessory = accessory,
                        language = language,
                        onSpeakDanish = { text, slow -> onSpeakWord(text, true, slow) },
                        onSpeakPersian = { onSpeakWord(it, false, false) },
                        onSelectOption = { opt ->
                            onSpeakWord(opt, true, false)
                            if (feedback == FeedbackState.NONE) {
                                selectedBlankOption = opt
                            }
                        }
                    )

                    is Exercise.SpeechPractice -> SpeechPracticeCard(
                        targetDanish = exercise.targetDanish,
                        persianMeaning = exercise.persianMeaning,
                        phoneticFa = exercise.phoneticFa,
                        language = language,
                        speechState = speechState,
                        accessory = accessory,
                        hintsEnabled = hintsEnabled,
                        onSpeakDanish = { text, slow -> onSpeakWord(text, true, slow) },
                        onSpeakPersian = { text -> onSpeakWord(text, false, false) },
                        onStartListening = { onStartListening(exercise.targetDanish) },
                        onStopListening = onStopListening,
                        onRetry = {
                            onResetSpeech()
                            onStartListening(exercise.targetDanish)
                        },
                        onSkip = {
                            onResetSpeech()
                            onAdvance()
                        }
                    )
                }
            }

            // Bottom Primary Check Button
            if (feedback == FeedbackState.NONE && exercise !is Exercise.SpeechPractice) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 18.dp, vertical = 12.dp)
                ) {
                    val buttonText = if (exercise is Exercise.WordCard) {
                        DanoStrings.gotItNext(language)
                    } else {
                        DanoStrings.checkAnswer(language)
                    }
                    TactileButton(
                        text = buttonText,
                        enabled = canCheck,
                        onClick = {
                            when (exercise) {
                                is Exercise.WordCard -> {
                                    onRecordCorrect(exercise.vocab.id, false)
                                    onAdvance()
                                }
                                is Exercise.WordBank -> {
                                    val chosen = selectedBankIndices.map { exercise.bankTokens[it] }
                                    val isRight = chosen.joinToString(" ").trim().equals(
                                        exercise.targetTokens.joinToString(" ").trim(),
                                        ignoreCase = true
                                    )
                                    if (isRight) {
                                        handleScoredCorrect(exercise.wordId, false)
                                    } else {
                                        handleScoredWrong(exercise.wordId, exercise.fullAnswerText)
                                    }
                                }
                                is Exercise.ListeningChoice -> {
                                    if (selectedChoiceIdx == exercise.correctIndex) {
                                        handleScoredCorrect(exercise.wordId, false)
                                    } else {
                                        handleScoredWrong(exercise.wordId, exercise.options[exercise.correctIndex].text)
                                    }
                                }
                                is Exercise.FillBlank -> {
                                    if (selectedBlankOption == exercise.correctAnswer) {
                                        handleScoredCorrect(exercise.wordId, false)
                                    } else {
                                        handleScoredWrong(exercise.wordId, exercise.correctAnswer)
                                    }
                                }
                                is Exercise.MatchingPairs -> onAdvance()
                                is Exercise.SpeechPractice -> Unit
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("exercise_check_btn")
                    )
                }
            }
        }

        // Slide-up Bottom Feedback Sheet with "Explain My Answer" ("چرا اشتباه بود؟") on Wrong!
        AnimatedVisibility(
            visible = feedback != FeedbackState.NONE,
            enter = slideInVertically(
                initialOffsetY = { it },
                animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMediumLow)
            ) + fadeIn(tween(180)),
            exit = slideOutVertically { it } + fadeOut(),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .widthIn(max = 600.dp)
        ) {
            val isCorrect = feedback == FeedbackState.CORRECT
            val sheetBg = if (isCorrect) Color(0xFF0E291B) else Color(0xFF2D1016)
            val sheetBorder = if (isCorrect) DanoGreen else DanoError

            Surface(
                color = sheetBg,
                border = BorderStroke(2.dp, sheetBorder),
                shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
                shadowElevation = 18.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(sheetBorder),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (isCorrect) Icons.Filled.Check else Icons.Filled.Close,
                                contentDescription = null,
                                tint = DanoWhite,
                                modifier = Modifier.size(28.dp)
                            )
                        }

                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = if (isCorrect) {
                                    DanoStrings.correctBannerTitle(language, session.currentIndex + consecutiveCorrect)
                                } else {
                                    DanoStrings.wrongBannerTitle(language)
                                },
                                style = MaterialTheme.typography.headlineSmall,
                                color = sheetBorder,
                                fontWeight = FontWeight.ExtraBold
                            )
                            if (!isCorrect && expectedAnswerHint.isNotBlank()) {
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(DanoBg.copy(alpha = 0.6f))
                                        .padding(horizontal = 10.dp, vertical = 6.dp)
                                ) {
                                    Text(
                                        text = DanoStrings.correctAnswerWas(expectedAnswerHint, language),
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = DanoWhite,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }

                        HugoMascot(
                            size = 72.dp,
                            mood = if (isCorrect) HugoMood.CHEER else HugoMood.EMPATHY,
                            accessory = accessory
                        )
                    }

                    // "Explain My Answer" compact button & expandable explanation card
                    if (!isCorrect) {
                        Row(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(DanoBg.copy(alpha = 0.65f))
                                .border(1.2.dp, DanoGold.copy(alpha = 0.65f), RoundedCornerShape(12.dp))
                                .clickable { showExplanation = !showExplanation }
                                .padding(horizontal = 12.dp, vertical = 8.dp)
                                .testTag("explain_my_answer_btn"),
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Lightbulb,
                                contentDescription = null,
                                tint = DanoGold,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = DanoStrings.explainMyAnswerButton(language),
                                style = MaterialTheme.typography.labelLarge,
                                color = DanoGold,
                                fontWeight = FontWeight.ExtraBold
                            )
                        }

                        AnimatedVisibility(
                            visible = showExplanation,
                            enter = expandVertically() + fadeIn()
                        ) {
                            val explanation = remember(exercise.id, language) {
                                ExerciseGenerator.explainExercise(exercise, session.chapter, language)
                            }
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(DanoSurfaceElevated)
                                    .border(1.2.dp, DanoGold.copy(alpha = 0.45f), RoundedCornerShape(16.dp))
                                    .padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = DanoStrings.explainMyAnswerTitle(language),
                                    style = MaterialTheme.typography.labelLarge,
                                    color = DanoGold,
                                    fontWeight = FontWeight.ExtraBold
                                )
                                Text(
                                    text = explanation,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = DanoWhite
                                )
                            }
                        }
                    }

                    TactileButton(
                        text = DanoStrings.continueLabel(language),
                        onClick = onAdvance,
                        containerColor = if (isCorrect) DanoGreen else DanoError,
                        shadowColor = if (isCorrect) DanoGreenDark else DanoErrorDark,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("exercise_next_btn")
                    )
                }
            }
        }

        if (showExitConfirm) {
            AlertDialog(
                onDismissRequest = { showExitConfirm = false },
                containerColor = DanoSurface,
                titleContentColor = DanoWhite,
                textContentColor = DanoTextSecondary,
                title = { Text(DanoStrings.leaveLesson(language), fontWeight = FontWeight.Bold) },
                text = { Text(DanoStrings.exitLessonConfirm(language)) },
                confirmButton = {
                    TextButton(onClick = {
                        showExitConfirm = false
                        onCloseSession()
                    }) {
                        Text(DanoStrings.leaveLesson(language), color = DanoError, fontWeight = FontWeight.Bold)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showExitConfirm = false }) {
                        Text(DanoStrings.stayHere(language), color = DanoWhite)
                    }
                }
            )
        }

        if (showHeartsRefillDialog) {
            HeartsRefillDialog(
                language = language,
                onDismiss = {
                    onDismissHeartsRefill()
                    onCloseSession()
                },
                onStartRefill = onStartQuickRefill
            )
        }
    }
}

@Composable
private fun SpecialTagBanner(text: String, color: Color) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(color.copy(alpha = 0.16f))
            .border(1.2.dp, color.copy(alpha = 0.55f), RoundedCornerShape(14.dp))
            .padding(horizontal = 14.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            color = color,
            fontWeight = FontWeight.ExtraBold
        )
    }
}

@Composable
private fun DialogueSceneCard(
    turns: List<DialogueTurn>,
    language: AppLanguage,
    hintsEnabled: Boolean,
    onSpeakDanish: (String) -> Unit,
    onSpeakPersian: (String) -> Unit
) {
    TactileCard(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            turns.forEach { turn ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(DanoBg)
                        .border(1.dp, DanoBorder, RoundedCornerShape(14.dp))
                        .padding(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Text(text = turn.avatarEmoji, style = MaterialTheme.typography.headlineMedium)
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = DanoStrings.pick(language, turn.speakerFa, turn.speakerDa),
                            style = MaterialTheme.typography.labelMedium,
                            color = DanishRed,
                            fontWeight = FontWeight.Bold
                        )
                        DanishSentenceWithHints(
                            sentence = turn.danish,
                            hintsEnabled = hintsEnabled,
                            onSpeakWord = onSpeakDanish,
                            textStyle = MaterialTheme.typography.titleSmall
                        )
                        Text(
                            text = turn.persian,
                            style = MaterialTheme.typography.bodySmall,
                            color = DanoTextSecondary,
                            modifier = Modifier.clickable { onSpeakPersian(turn.persian) }
                        )
                    }
                    IconButton(onClick = { onSpeakDanish(turn.danish) }) {
                        Icon(Icons.Filled.VolumeUp, contentDescription = null, tint = DanishRed, modifier = Modifier.size(20.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun WordCardView(
    exercise: Exercise.WordCard,
    hugoMood: HugoMood,
    accessory: WorldAccessory,
    language: AppLanguage,
    onSpeakDanish: (String, Boolean) -> Unit,
    onSpeakPersian: (String) -> Unit
) {
    val v = exercise.vocab
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            HugoMascot(size = 86.dp, mood = hugoMood, accessory = accessory)
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = DanoStrings.newWordLabel(language),
                    style = MaterialTheme.typography.labelLarge,
                    color = DanishRed,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = "${DanoStrings.persianPronunciation(language)} ${v.phoneticFa}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = DanoGold,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        TactileCard(
            selected = true,
            accentColor = DanishRed,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(text = v.emoji, style = MaterialTheme.typography.displayLarge)
                Text(
                    text = v.danish,
                    style = MaterialTheme.typography.displayMedium,
                    color = DanoWhite,
                    fontWeight = FontWeight.ExtraBold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.clickable { onSpeakDanish(v.danish, false) }
                )
                MinimalAudioControls(
                    lang = language,
                    onPlayNormal = { onSpeakDanish(v.danish, false) },
                    onPlaySlow = { onSpeakDanish(v.danish, true) }
                )
            }
        }

        TactileCard(
            onClick = { onSpeakPersian(v.persian) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = DanoStrings.persianMeaningLabel(language),
                        style = MaterialTheme.typography.labelMedium,
                        color = DanoTextSecondary
                    )
                    Text(
                        text = v.persian,
                        style = MaterialTheme.typography.headlineMedium,
                        color = DanoGreen,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
                Icon(Icons.Filled.VolumeUp, contentDescription = null, tint = DanoGreen, modifier = Modifier.size(24.dp))
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun WordBankView(
    exercise: Exercise.WordBank,
    selectedIndices: List<Int>,
    hintsEnabled: Boolean,
    hugoMood: HugoMood,
    accessory: WorldAccessory,
    language: AppLanguage,
    enabled: Boolean,
    onSpeakDanish: (String, Boolean) -> Unit,
    onSpeakPersian: (String) -> Unit,
    onToggleBankIndex: (Int) -> Unit,
    onRemoveSelected: (Int) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = if (exercise.answerIsDanish) DanoStrings.translateToDanish(language)
            else DanoStrings.translateToPersian(language),
            style = MaterialTheme.typography.titleLarge,
            color = DanoWhite,
            fontWeight = FontWeight.ExtraBold
        )

        // Hugo + Sentence bubble (with dotted-underline Danish word hints + ONLY minimal Speaker & Turtle buttons!)
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            HugoMascot(size = 82.dp, mood = hugoMood, accessory = accessory)

            Column(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(20.dp))
                    .background(DanoSurface)
                    .border(1.5.dp, DanoBorder, RoundedCornerShape(20.dp))
                    .padding(horizontal = 14.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (exercise.promptIsDanish) {
                    DanishSentenceWithHints(
                        sentence = exercise.promptText,
                        hintsEnabled = hintsEnabled,
                        onSpeakWord = { w -> onSpeakDanish(w, false) },
                        textStyle = MaterialTheme.typography.titleLarge
                    )
                    MinimalAudioControls(
                        lang = language,
                        compact = true,
                        onPlayNormal = { onSpeakDanish(exercise.promptText, false) },
                        onPlaySlow = { onSpeakDanish(exercise.promptText, true) }
                    )
                } else {
                    Text(
                        text = exercise.promptText,
                        style = MaterialTheme.typography.titleLarge,
                        color = DanoWhite,
                        fontWeight = FontWeight.ExtraBold,
                        modifier = Modifier.clickable { onSpeakPersian(exercise.promptText) }
                    )
                }
            }
        }

        // Clean Answer Tray (no clutter filler hint text!)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(18.dp))
                .background(DanoSurface)
                .border(1.5.dp, DanoBorder, RoundedCornerShape(18.dp))
                .padding(14.dp)
        ) {
            if (selectedIndices.isEmpty()) {
                Spacer(modifier = Modifier.height(42.dp))
            } else {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    selectedIndices.forEach { bankIdx ->
                        TactileWordChip(
                            text = exercise.bankTokens[bankIdx],
                            highlighted = true,
                            onClick = { if (enabled) onRemoveSelected(bankIdx) }
                        )
                    }
                }
            }
        }

        // Tactile 3D Word Bank Pool
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(9.dp, Alignment.CenterHorizontally),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            exercise.bankTokens.forEachIndexed { idx, token ->
                val isUsed = idx in selectedIndices
                TactileWordChip(
                    text = token,
                    highlighted = false,
                    dimmed = isUsed,
                    onClick = { if (enabled && !isUsed) onToggleBankIndex(idx) }
                )
            }
        }
    }
}

@Composable
private fun ListeningChoiceView(
    exercise: Exercise.ListeningChoice,
    selectedIdx: Int,
    feedback: FeedbackState,
    hintsEnabled: Boolean,
    audioOnly: Boolean,
    hugoMood: HugoMood,
    accessory: WorldAccessory,
    language: AppLanguage,
    onSpeakDanish: (String, Boolean) -> Unit,
    onSelectOption: (Int) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = DanoStrings.listeningPrompt(language),
            style = MaterialTheme.typography.titleLarge,
            color = DanoWhite,
            fontWeight = FontWeight.ExtraBold,
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            HugoMascot(size = 84.dp, mood = hugoMood, accessory = accessory)

            Column(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(20.dp))
                    .background(DanoSurface)
                    .border(1.5.dp, DanoBorder, RoundedCornerShape(20.dp))
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (!audioOnly) {
                    DanishSentenceWithHints(
                        sentence = exercise.audioDanish,
                        hintsEnabled = hintsEnabled,
                        onSpeakWord = { w -> onSpeakDanish(w, false) },
                        textStyle = MaterialTheme.typography.titleLarge
                    )
                }
                MinimalAudioControls(
                    lang = language,
                    onPlayNormal = { onSpeakDanish(exercise.audioDanish, false) },
                    onPlaySlow = { onSpeakDanish(exercise.audioDanish, true) }
                )
            }
        }

        exercise.options.forEachIndexed { idx, opt ->
            val isSelected = idx == selectedIdx
            val accent = when {
                feedback != FeedbackState.NONE && idx == exercise.correctIndex -> DanoGreen
                feedback == FeedbackState.WRONG && isSelected -> DanoError
                else -> DanishRed
            }
            TactileCard(
                selected = isSelected || (feedback != FeedbackState.NONE && idx == exercise.correctIndex),
                accentColor = accent,
                onClick = { onSelectOption(idx) },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("choice_opt_$idx")
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = opt.text,
                        style = MaterialTheme.typography.titleMedium,
                        color = DanoWhite,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f)
                    )
                    Icon(Icons.Filled.VolumeUp, contentDescription = null, tint = DanoTextMuted, modifier = Modifier.size(18.dp))
                }
            }
        }
    }
}

@Composable
private fun MatchingPairsView(
    exercise: Exercise.MatchingPairs,
    matchedIds: List<String>,
    selectedLeftId: String?,
    selectedRightId: String?,
    hugoMood: HugoMood,
    accessory: WorldAccessory,
    language: AppLanguage,
    onTapDanish: (com.example.model.VocabItem) -> Unit,
    onTapPersian: (com.example.model.VocabItem) -> Unit
) {
    val shuffledRight = remember(exercise.id) { exercise.pairs.shuffled() }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            HugoMascot(size = 76.dp, mood = hugoMood, accessory = accessory)
            Text(
                text = DanoStrings.matchingPrompt(language),
                style = MaterialTheme.typography.titleLarge,
                color = DanoWhite,
                fontWeight = FontWeight.ExtraBold
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                exercise.pairs.forEach { item ->
                    val matched = item.id in matchedIds
                    val selected = selectedLeftId == item.id
                    TactileCard(
                        selected = selected || matched,
                        accentColor = if (matched) DanoGreen else DanishRed,
                        onClick = { onTapDanish(item) },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 16.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = item.danish,
                                style = MaterialTheme.typography.titleSmall,
                                color = if (matched) DanoGreen else DanoWhite,
                                fontWeight = FontWeight.ExtraBold,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                shuffledRight.forEach { item ->
                    val matched = item.id in matchedIds
                    val selected = selectedRightId == item.id
                    TactileCard(
                        selected = selected || matched,
                        accentColor = if (matched) DanoGreen else DanishRed,
                        onClick = { onTapPersian(item) },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 16.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = item.persian,
                                style = MaterialTheme.typography.titleSmall,
                                color = if (matched) DanoGreen else DanoWhite,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FillBlankView(
    exercise: Exercise.FillBlank,
    selectedOption: String?,
    feedback: FeedbackState,
    hintsEnabled: Boolean,
    hugoMood: HugoMood,
    accessory: WorldAccessory,
    language: AppLanguage,
    onSpeakDanish: (String, Boolean) -> Unit,
    onSpeakPersian: (String) -> Unit,
    onSelectOption: (String) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = DanoStrings.fillBlankPrompt(language),
            style = MaterialTheme.typography.titleLarge,
            color = DanoWhite,
            fontWeight = FontWeight.ExtraBold
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            HugoMascot(size = 82.dp, mood = hugoMood, accessory = accessory)

            Column(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(20.dp))
                    .background(DanoSurface)
                    .border(1.5.dp, DanoBorder, RoundedCornerShape(20.dp))
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val displaySentence = buildString {
                    if (exercise.sentenceBeforeBlank.isNotBlank()) {
                        append(exercise.sentenceBeforeBlank)
                        append(" ")
                    }
                    append(selectedOption ?: "____")
                    if (exercise.sentenceAfterBlank.isNotBlank()) {
                        append(" ")
                        append(exercise.sentenceAfterBlank)
                    }
                }
                DanishSentenceWithHints(
                    sentence = displaySentence,
                    hintsEnabled = hintsEnabled,
                    onSpeakWord = { w -> if (!w.contains("_")) onSpeakDanish(w, false) },
                    textStyle = MaterialTheme.typography.titleLarge
                )
                Text(
                    text = exercise.persianTranslation,
                    style = MaterialTheme.typography.bodyMedium,
                    color = DanoTextSecondary,
                    modifier = Modifier.clickable { onSpeakPersian(exercise.persianTranslation) }
                )
                MinimalAudioControls(
                    lang = language,
                    compact = true,
                    onPlayNormal = { onSpeakDanish(exercise.fullDanishSentence, false) },
                    onPlaySlow = { onSpeakDanish(exercise.fullDanishSentence, true) }
                )
            }
        }

        exercise.options.forEachIndexed { idx, opt ->
            val isSelected = selectedOption == opt
            val accent = when {
                feedback != FeedbackState.NONE && opt == exercise.correctAnswer -> DanoGreen
                feedback == FeedbackState.WRONG && isSelected -> DanoError
                else -> DanishRed
            }
            TactileCard(
                selected = isSelected || (feedback != FeedbackState.NONE && opt == exercise.correctAnswer),
                accentColor = accent,
                onClick = { onSelectOption(opt) },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("blank_opt_$idx")
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 16.dp, horizontal = 18.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = opt,
                        style = MaterialTheme.typography.titleLarge,
                        color = DanoWhite,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }
        }
    }
}

@Composable
private fun LessonCompletedCelebrationScreen(
    session: ActiveSession,
    language: AppLanguage,
    accessory: WorldAccessory,
    onContinue: () -> Unit
) {
    val totalXp = session.earnedXp + session.chestBonusXp
    val totalQ = session.exercises.size.coerceAtLeast(1)
    val accuracy = (((totalQ - session.sessionMistakes).coerceAtLeast(0) * 100f) / totalQ).toInt().coerceIn(50, 100)

    var animateCounters by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { animateCounters = true }

    val animatedXp by animateIntAsState(
        targetValue = if (animateCounters) totalXp else 0,
        animationSpec = tween(durationMillis = 850, easing = FastOutSlowInEasing),
        label = "xp_count"
    )
    val animatedRubies by animateIntAsState(
        targetValue = if (animateCounters) session.earnedRubies else 0,
        animationSpec = tween(durationMillis = 850, easing = FastOutSlowInEasing),
        label = "ruby_count"
    )
    val animatedAccuracy by animateIntAsState(
        targetValue = if (animateCounters) accuracy else 0,
        animationSpec = tween(durationMillis = 850, easing = FastOutSlowInEasing),
        label = "acc_count"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DanoBg)
            .statusBarsPadding()
            .navigationBarsPadding(),
        contentAlignment = Alignment.Center
    ) {
        CelebrationConfettiCanvas()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 520.dp)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            HugoMascot(
                size = 190.dp,
                mood = HugoMood.CHEER,
                accessory = accessory
            )

            Spacer(modifier = Modifier.height(14.dp))

            val headline = when {
                session.mode == SessionMode.LEGENDARY -> DanoStrings.legendaryCompleteTitle(language)
                session.lesson?.type == LessonType.CHAPTER_FINAL_EXAM -> DanoStrings.examPassedTitle(language)
                else -> DanoStrings.lessonCompleteTitle(language)
            }
            Text(
                text = headline,
                style = MaterialTheme.typography.headlineLarge,
                color = DanoWhite,
                fontWeight = FontWeight.Black,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(20.dp))

            // 3 Tactile Animated Stat Cards (XP, Rubies, Accuracy)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                CelebrationStatCard(
                    title = DanoStrings.earnedXpShortLabel(language),
                    value = "+${DanoStrings.formatNumber(animatedXp, language)}",
                    accentColor = DanoGold,
                    modifier = Modifier.weight(1f)
                )
                CelebrationStatCard(
                    title = DanoStrings.earnedRubiesShortLabel(language),
                    value = "+${DanoStrings.formatNumber(animatedRubies, language)} 💎",
                    accentColor = DanishRed,
                    modifier = Modifier.weight(1f)
                )
                CelebrationStatCard(
                    title = DanoStrings.accuracyLabel(language),
                    value = "${DanoStrings.formatNumber(animatedAccuracy, language)}${if (language == AppLanguage.FA) "٪" else "%"}",
                    accentColor = DanoGreen,
                    modifier = Modifier.weight(1f)
                )
            }

            if (session.chestBonusXp > 0) {
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(DanoGoldSoft)
                        .border(1.4.dp, DanoGold, RoundedCornerShape(16.dp))
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Filled.CardGiftcard, contentDescription = null, tint = DanoGold, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.size(8.dp))
                    Text(
                        text = DanoStrings.chestBonusLabel(session.chestBonusXp, language),
                        style = MaterialTheme.typography.titleSmall,
                        color = DanoGold,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }

            if (session.xpBoostGranted) {
                Spacer(modifier = Modifier.height(10.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(DanoViolet.copy(alpha = 0.2f))
                        .border(1.4.dp, DanoViolet, RoundedCornerShape(16.dp))
                        .padding(12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "⚡ ${DanoStrings.xpBoostGrantedLabel(language)}",
                        style = MaterialTheme.typography.titleSmall,
                        color = DanoWhite,
                        fontWeight = FontWeight.ExtraBold,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            TactileButton(
                text = if (session.streakIncreasedToday) DanoStrings.continueLabel(language) else DanoStrings.backToMap(language),
                onClick = onContinue,
                containerColor = if (session.mode == SessionMode.LEGENDARY) DanoGold else DanoGreen,
                shadowColor = if (session.mode == SessionMode.LEGENDARY) DanoGoldDark else DanoGreenDark,
                contentColor = if (session.mode == SessionMode.LEGENDARY) DanoBg else DanoWhite,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("lesson_complete_continue_btn")
            )
        }
    }
}

/**
 * Dedicated Separate Cinematic Streak Celebration Screen triggered after the first lesson of each day!
 * Features igniting flame, incrementing streak counter, ticking off today's weekday, and dancing Hugo.
 */
@Composable
private fun DedicatedStreakCelebrationScreen(
    streakDays: Int,
    streakHistoryDates: Set<String>,
    language: AppLanguage,
    accessory: WorldAccessory,
    onContinue: () -> Unit
) {
    var ignited by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        delay(260)
        ignited = true
    }

    val startVal = (streakDays - 1).coerceAtLeast(0)
    val animatedStreak by animateIntAsState(
        targetValue = if (ignited) streakDays else startVal,
        animationSpec = tween(durationMillis = 750, easing = FastOutSlowInEasing),
        label = "streak_inc"
    )
    val infinite = rememberInfiniteTransition(label = "ignite_flame")
    val pulse by infinite.animateFloat(
        initialValue = 0.94f,
        targetValue = 1.12f,
        animationSpec = infiniteRepeatable(tween(800, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "pulse"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(listOf(Color(0xFF2B0E14), DanoBg))
            )
            .statusBarsPadding()
            .navigationBarsPadding(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 520.dp)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Igniting Giant Flame + Radiance
            Box(
                modifier = Modifier.size(150.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.size(150.dp)) {
                    val glowR = size.minDimension * 0.50f * (if (ignited) pulse else 0.6f)
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                DanoGold.copy(alpha = 0.65f),
                                DanishRed.copy(alpha = 0.35f),
                                Color.Transparent
                            ),
                            center = Offset(size.width / 2f, size.height / 2f),
                            radius = glowR
                        ),
                        radius = glowR,
                        center = Offset(size.width / 2f, size.height / 2f)
                    )
                }
                Icon(
                    imageVector = Icons.Filled.LocalFireDepartment,
                    contentDescription = null,
                    tint = if (ignited) DanoGold else DanishRed,
                    modifier = Modifier
                        .size(92.dp)
                        .scale(if (ignited) pulse else 0.8f)
                )
            }

            Text(
                text = DanoStrings.formatNumber(animatedStreak, language),
                style = MaterialTheme.typography.displayLarge,
                color = DanoWhite,
                fontWeight = FontWeight.Black
            )

            Text(
                text = DanoStrings.streakCelebrationTitle(animatedStreak, language),
                style = MaterialTheme.typography.headlineSmall,
                color = DanoGold,
                fontWeight = FontWeight.ExtraBold,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = DanoStrings.streakCelebrationSub(language),
                style = MaterialTheme.typography.bodyMedium,
                color = DanoTextSecondary,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(20.dp))

            // 7-Day Weekday Strip ticking off today!
            TactileCard(accentColor = DanoGold, selected = true) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    for (i in 6 downTo 0) {
                        val dateKey = com.example.viewmodel.DanoViewModel.offsetDateKey(-i)
                        val cal = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, -i) }
                        val dow = (cal.get(Calendar.DAY_OF_WEEK) + 5) % 7
                        val isToday = i == 0
                        val active = (isToday && ignited) || (!isToday && streakHistoryDates.contains(dateKey))

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = DanoStrings.weekdayShort(dow, language),
                                style = MaterialTheme.typography.labelMedium,
                                color = if (isToday) DanoGold else DanoTextSecondary,
                                fontWeight = FontWeight.Bold
                            )
                            Box(
                                modifier = Modifier
                                    .size(34.dp)
                                    .scale(if (isToday && ignited) 1.12f else 1f)
                                    .clip(CircleShape)
                                    .background(if (active) DanishRed else DanoBg)
                                    .border(1.5.dp, if (active) DanoGold else DanoBorder, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                if (active) {
                                    Icon(Icons.Filled.Check, contentDescription = null, tint = DanoWhite, modifier = Modifier.size(18.dp))
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            HugoMascot(
                size = 132.dp,
                mood = HugoMood.CHEER,
                accessory = accessory
            )

            Spacer(modifier = Modifier.height(20.dp))

            TactileButton(
                text = DanoStrings.backToMap(language),
                onClick = onContinue,
                containerColor = DanishRed,
                shadowColor = DanishRedDark,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("streak_celebration_done_btn")
            )
        }
    }
}

@Composable
private fun CelebrationStatCard(
    title: String,
    value: String,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .background(accentColor)
            .padding(2.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.labelSmall,
            color = DanoBg,
            fontWeight = FontWeight.Black,
            modifier = Modifier.padding(vertical = 4.dp)
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(DanoSurface)
                .padding(vertical = 12.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                color = accentColor,
                fontWeight = FontWeight.Black
            )
        }
    }
}

@Composable
fun HeartsRefillDialog(
    language: AppLanguage,
    onDismiss: () -> Unit,
    onStartRefill: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = DanoSurface,
        titleContentColor = DanoWhite,
        textContentColor = DanoTextSecondary,
        title = {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                HugoMascot(size = 104.dp, mood = HugoMood.EMPATHY)
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = DanoStrings.heartsRefillTitle(language),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.ExtraBold,
                    textAlign = TextAlign.Center
                )
            }
        },
        text = {
            Text(
                text = DanoStrings.heartsRefillDesc(language),
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        },
        confirmButton = {
            TactileButton(
                text = DanoStrings.startQuickRefill(language),
                onClick = onStartRefill,
                containerColor = DanoGreen,
                shadowColor = DanoGreenDark,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("hearts_refill_start_btn")
            )
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(DanoStrings.closeLabel(language), color = DanoTextSecondary)
            }
        }
    )
}
