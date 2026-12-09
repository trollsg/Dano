package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.FlightTakeoff
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.i18n.DanoStrings
import com.example.model.AppLanguage
import com.example.model.CurrentLevel
import com.example.model.DailyGoalOption
import com.example.model.HugoMood
import com.example.model.LearningGoal
import com.example.model.WorldAccessory
import com.example.ui.components.DanishFlagBadge
import com.example.ui.components.HugoMascot
import com.example.ui.components.IranFlagBadge
import com.example.ui.components.TactileButton
import com.example.ui.components.TactileCard
import com.example.ui.theme.DanishRed
import com.example.ui.theme.DanishRedSoft
import com.example.ui.theme.DanoBg
import com.example.ui.theme.DanoBorder
import com.example.ui.theme.DanoGold
import com.example.ui.theme.DanoGreen
import com.example.ui.theme.DanoSurface
import com.example.ui.theme.DanoTextMuted
import com.example.ui.theme.DanoTextSecondary
import com.example.ui.theme.DanoWhite
import kotlinx.coroutines.delay

@Composable
fun OnboardingScreen(
    language: AppLanguage,
    onToggleLanguage: () -> Unit,
    onPlayTap: () -> Unit,
    onComplete: (LearningGoal, CurrentLevel, DailyGoalOption) -> Unit
) {
    var step by remember { mutableIntStateOf(0) } // 0=Welcome, 1=Goal, 2=Level, 3=Time, 4=Building, 5=PlanReady
    var selectedGoal by remember { mutableStateOf(LearningGoal.MIGRATION) }
    var selectedLevel by remember { mutableStateOf(CurrentLevel.ZERO) }
    var selectedDaily by remember { mutableStateOf(DailyGoalOption.REGULAR) }

    BackHandler(enabled = step in 1..3 || step == 5) {
        onPlayTap()
        step = if (step == 5) 3 else step - 1
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(ColorBgTop, DanoBg, DanoBg)
                )
            )
            .statusBarsPadding()
            .navigationBarsPadding(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 580.dp)
                .padding(horizontal = 20.dp, vertical = 14.dp)
        ) {
            // Top bar: Back + Progress + Language pill
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                if (step in 1..3) {
                    IconButton(
                        onClick = {
                            onPlayTap()
                            step -= 1
                        },
                        modifier = Modifier.testTag("onboarding_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = DanoStrings.backLabel(language),
                            tint = DanoTextSecondary
                        )
                    }
                    LinearProgressIndicator(
                        progress = { step / 3f },
                        modifier = Modifier
                            .weight(1f)
                            .padding(horizontal = 12.dp)
                            .height(10.dp)
                            .clip(RoundedCornerShape(50)),
                        color = DanishRed,
                        trackColor = DanoSurface,
                        strokeCap = StrokeCap.Round
                    )
                } else {
                    Spacer(modifier = Modifier.width(8.dp))
                }

                // Instant FA <-> DA switcher pill
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(DanoSurface)
                        .border(1.dp, DanoBorder, RoundedCornerShape(50))
                        .clickable { onToggleLanguage() }
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                        .testTag("onboarding_lang_toggle"),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    DanishFlagBadge(size = 20.dp)
                    IranFlagBadge(size = 20.dp)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            AnimatedContent(
                targetState = step,
                transitionSpec = { fadeIn(tween(240)) togetherWith fadeOut(tween(180)) },
                modifier = Modifier.weight(1f),
                label = "onboarding_step"
            ) { currentStep ->
                when (currentStep) {
                    0 -> WelcomeStep(
                        language = language,
                        onStart = {
                            onPlayTap()
                            step = 1
                        }
                    )
                    1 -> GoalSelectionStep(
                        language = language,
                        selectedGoal = selectedGoal,
                        onSelect = {
                            onPlayTap()
                            selectedGoal = it
                        },
                        onNext = {
                            onPlayTap()
                            step = 2
                        }
                    )
                    2 -> LevelSelectionStep(
                        language = language,
                        selectedLevel = selectedLevel,
                        onSelect = {
                            onPlayTap()
                            selectedLevel = it
                        },
                        onNext = {
                            onPlayTap()
                            step = 3
                        }
                    )
                    3 -> DailyTimeStep(
                        language = language,
                        selectedDaily = selectedDaily,
                        onSelect = {
                            onPlayTap()
                            selectedDaily = it
                        },
                        onNext = {
                            onPlayTap()
                            step = 4
                        }
                    )
                    4 -> BuildingPlanStep(
                        language = language,
                        onFinished = { step = 5 }
                    )
                    else -> PlanReadyStep(
                        language = language,
                        goal = selectedGoal,
                        level = selectedLevel,
                        dailyOption = selectedDaily,
                        onFinish = { onComplete(selectedGoal, selectedLevel, selectedDaily) }
                    )
                }
            }
        }
    }
}

private val ColorBgTop = androidx.compose.ui.graphics.Color(0xFF171320)

@Composable
private fun WelcomeStep(
    language: AppLanguage,
    onStart: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Spacer(modifier = Modifier.height(10.dp))

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Subtle Danish letters accent row
            Row(horizontalArrangement = Arrangement.spacedBy(18.dp)) {
                listOf("Æ", "Ø", "Å").forEach { letter ->
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(DanishRedSoft)
                            .border(1.dp, DanishRed.copy(alpha = 0.45f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = letter,
                            style = MaterialTheme.typography.titleMedium,
                            color = DanishRed,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
            }

            HugoMascot(
                size = 210.dp,
                mood = HugoMood.CHEER,
                accessory = WorldAccessory.VILLAGE_SCARF
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = DanoStrings.brandName(language),
                    style = MaterialTheme.typography.displayLarge,
                    color = DanoWhite,
                    fontWeight = FontWeight.ExtraBold
                )
                DanishFlagBadge(size = 30.dp)
            }

            Text(
                text = DanoStrings.brandTagline(language),
                style = MaterialTheme.typography.titleMedium,
                color = DanishRed,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = DanoStrings.welcomeSubtitle(language),
                style = MaterialTheme.typography.bodyLarge,
                color = DanoTextSecondary,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 12.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        TactileButton(
            text = DanoStrings.startJourney(language),
            onClick = onStart,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp)
                .testTag("onboarding_start_button")
        )
    }
}

@Composable
private fun GoalSelectionStep(
    language: AppLanguage,
    selectedGoal: LearningGoal,
    onSelect: (LearningGoal) -> Unit,
    onNext: () -> Unit
) {
    val goals: List<Pair<LearningGoal, ImageVector>> = listOf(
        LearningGoal.MIGRATION to Icons.Filled.Home,
        LearningGoal.STUDY to Icons.Filled.School,
        LearningGoal.WORK to Icons.Filled.Work,
        LearningGoal.TRAVEL to Icons.Filled.FlightTakeoff,
        LearningGoal.CULTURE to Icons.Filled.People,
        LearningGoal.BRAIN to Icons.Filled.Psychology
    )

    Column(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            HugoMascot(size = 110.dp, mood = HugoMood.IDLE)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = DanoStrings.qGoalTitle(language),
                style = MaterialTheme.typography.headlineMedium,
                color = DanoWhite,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.ExtraBold
            )
            Spacer(modifier = Modifier.height(18.dp))

            // 2-column grid matching attached reference design
            goals.chunked(2).forEach { rowItems ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowItems.forEach { (goal, icon) ->
                        val isSelected = goal == selectedGoal
                        TactileCard(
                            selected = isSelected,
                            onClick = { onSelect(goal) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("goal_card_${goal.id}")
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 18.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(46.dp)
                                        .clip(RoundedCornerShape(14.dp))
                                        .background(if (isSelected) DanishRed else DanishRedSoft),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = icon,
                                        contentDescription = DanoStrings.goalLabel(goal, language),
                                        tint = if (isSelected) DanoWhite else DanishRed,
                                        modifier = Modifier.size(26.dp)
                                    )
                                }
                                Text(
                                    text = DanoStrings.goalLabel(goal, language),
                                    style = MaterialTheme.typography.titleSmall,
                                    color = DanoWhite,
                                    textAlign = TextAlign.Center,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }

        TactileButton(
            text = DanoStrings.continueLabel(language),
            onClick = onNext,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp)
                .testTag("goal_continue_button")
        )
    }
}

@Composable
private fun LevelSelectionStep(
    language: AppLanguage,
    selectedLevel: CurrentLevel,
    onSelect: (CurrentLevel) -> Unit,
    onNext: () -> Unit
) {
    val emojis = mapOf(
        CurrentLevel.ZERO to "🌱",
        CurrentLevel.SOME_WORDS to "📖",
        CurrentLevel.BASIC_CONVERSATION to "💬"
    )

    Column(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            HugoMascot(size = 115.dp, mood = HugoMood.IDLE)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = DanoStrings.qLevelTitle(language),
                style = MaterialTheme.typography.headlineMedium,
                color = DanoWhite,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.ExtraBold
            )
            Spacer(modifier = Modifier.height(18.dp))

            CurrentLevel.entries.forEach { lvl ->
                TactileCard(
                    selected = lvl == selectedLevel,
                    onClick = { onSelect(lvl) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                        .testTag("level_card_${lvl.id}")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Text(text = emojis[lvl] ?: "🌟", style = MaterialTheme.typography.headlineMedium)
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = DanoStrings.levelLabel(lvl, language),
                                style = MaterialTheme.typography.titleMedium,
                                color = DanoWhite,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = DanoStrings.levelDesc(lvl, language),
                                style = MaterialTheme.typography.bodySmall,
                                color = DanoTextSecondary
                            )
                        }
                    }
                }
            }
        }

        TactileButton(
            text = DanoStrings.continueLabel(language),
            onClick = onNext,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp)
                .testTag("level_continue_button")
        )
    }
}

@Composable
private fun DailyTimeStep(
    language: AppLanguage,
    selectedDaily: DailyGoalOption,
    onSelect: (DailyGoalOption) -> Unit,
    onNext: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            HugoMascot(size = 115.dp, mood = HugoMood.IDLE)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = DanoStrings.qTimeTitle(language),
                style = MaterialTheme.typography.headlineMedium,
                color = DanoWhite,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.ExtraBold
            )
            Spacer(modifier = Modifier.height(18.dp))

            DailyGoalOption.entries.forEach { opt ->
                val isSelected = opt == selectedDaily
                TactileCard(
                    selected = isSelected,
                    onClick = { onSelect(opt) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                        .testTag("daily_card_${opt.minutes}")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = DanoStrings.dailyOptionTitle(opt, language),
                                style = MaterialTheme.typography.titleMedium,
                                color = DanoWhite,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = DanoStrings.dailyOptionSubtitle(opt, language),
                                style = MaterialTheme.typography.bodySmall,
                                color = if (isSelected) DanoGold else DanoTextSecondary
                            )
                        }
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(if (isSelected) DanishRed else DanoBg)
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = DanoStrings.exercisesUnit(opt.exercisesPerLesson, language),
                                style = MaterialTheme.typography.labelMedium,
                                color = if (isSelected) DanoWhite else DanoGold,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }

        TactileButton(
            text = DanoStrings.continueLabel(language),
            onClick = onNext,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp)
                .testTag("time_continue_button")
        )
    }
}

@Composable
private fun BuildingPlanStep(
    language: AppLanguage,
    onFinished: () -> Unit
) {
    var progress by remember { mutableFloatStateOf(0.08f) }

    LaunchedEffect(Unit) {
        val steps = 20
        for (i in 1..steps) {
            delay(85)
            progress = i / steps.toFloat()
        }
        delay(180)
        onFinished()
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        HugoMascot(size = 185.dp, mood = HugoMood.PLANNING)
        Spacer(modifier = Modifier.height(22.dp))
        Text(
            text = DanoStrings.buildingPlanText(language),
            style = MaterialTheme.typography.headlineMedium,
            color = DanoWhite,
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(20.dp))
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth(0.78f)
                .height(12.dp)
                .clip(RoundedCornerShape(50)),
            color = DanishRed,
            trackColor = DanoSurface,
            strokeCap = StrokeCap.Round
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = "${DanoStrings.formatNumber((progress * 100).toInt(), language)}${if (language == AppLanguage.FA) "٪" else "%"}",
            style = MaterialTheme.typography.titleMedium,
            color = DanoGold,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun PlanReadyStep(
    language: AppLanguage,
    goal: LearningGoal,
    level: CurrentLevel,
    dailyOption: DailyGoalOption,
    onFinish: () -> Unit
) {
    val remainingLessons = when (level) {
        CurrentLevel.ZERO -> 225
        CurrentLevel.SOME_WORDS -> 210
        CurrentLevel.BASIC_CONVERSATION -> 180
    }
    val totalDays = (remainingLessons.toDouble() / dailyOption.suggestedLessons).toInt().coerceAtLeast(15)

    Column(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            HugoMascot(size = 150.dp, mood = HugoMood.CHEER)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = DanoStrings.planReadyTitle(language),
                style = MaterialTheme.typography.headlineLarge,
                color = DanoWhite,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.ExtraBold
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = DanoStrings.goalLabel(goal, language),
                style = MaterialTheme.typography.titleSmall,
                color = DanishRed,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(18.dp))

            TactileCard(
                selected = true,
                accentColor = DanoGold,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    PlanMetricRow(
                        label = DanoStrings.planStartPointLabel(language),
                        value = DanoStrings.levelPlacementSummary(level, language),
                        valueColor = DanoGold
                    )
                    PlanMetricRow(
                        label = DanoStrings.planLessonsPerDay(language),
                        value = DanoStrings.lessonsUnit(dailyOption.suggestedLessons, language),
                        valueColor = DanoGreen
                    )
                    PlanMetricRow(
                        label = DanoStrings.planExercisesPerLesson(language),
                        value = DanoStrings.exercisesUnit(dailyOption.exercisesPerLesson, language),
                        valueColor = DanoWhite
                    )
                    PlanMetricRow(
                        label = DanoStrings.planTotalEstimate(language),
                        value = DanoStrings.daysUnit(totalDays, language),
                        valueColor = DanishRed
                    )
                }
            }
        }

        TactileButton(
            text = DanoStrings.letsGo(language),
            onClick = onFinish,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp)
                .testTag("onboarding_finish_button")
        )
    }
}

@Composable
private fun PlanMetricRow(
    label: String,
    value: String,
    valueColor: androidx.compose.ui.graphics.Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(DanoBg.copy(alpha = 0.7f))
            .padding(horizontal = 14.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = DanoTextSecondary
        )
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium,
            color = valueColor,
            fontWeight = FontWeight.ExtraBold
        )
    }
}
