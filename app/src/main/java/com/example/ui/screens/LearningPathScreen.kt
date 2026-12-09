package com.example.ui.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.data.CurriculumData
import com.example.i18n.DanoStrings
import com.example.model.AppLanguage
import com.example.model.ChapterInfo
import com.example.model.DailyGoalOption
import com.example.model.HugoMood
import com.example.model.LessonNode
import com.example.model.LessonType
import com.example.model.UserProgress
import com.example.model.WorldAccessory
import com.example.model.WorldInfo
import com.example.ui.components.DanishFlagBadge
import com.example.ui.components.GlossyProgressBar
import com.example.ui.components.HugoMascot
import com.example.ui.components.LocalDanoSound
import com.example.ui.components.TactileButton
import com.example.ui.components.TreasureChestGraphic
import com.example.ui.components.WorldAtmosphereBanner
import com.example.ui.components.WorldAtmosphericBackground
import com.example.ui.components.worldAccentColor
import com.example.ui.components.worldDarkLedgeColor
import com.example.ui.theme.DanishRed
import com.example.ui.theme.DanishRedDark
import com.example.ui.theme.DanishRedSoft
import com.example.ui.theme.DanoBg
import com.example.ui.theme.DanoBorder
import com.example.ui.theme.DanoGold
import com.example.ui.theme.DanoGoldDark
import com.example.ui.theme.DanoGoldSoft
import com.example.ui.theme.DanoGreen
import com.example.ui.theme.DanoGreenDark
import com.example.ui.theme.DanoSurface
import com.example.ui.theme.DanoTextMuted
import com.example.ui.theme.DanoTextSecondary
import com.example.ui.theme.DanoViolet
import com.example.ui.theme.DanoWhite
import com.example.viewmodel.DanoViewModel
import kotlinx.coroutines.delay
import kotlin.math.sin

@Composable
fun LearningPathScreen(
    progress: UserProgress,
    language: AppLanguage,
    selectedWorldId: Int,
    guidebookChapter: ChapterInfo?,
    showHeartsRefillDialog: Boolean,
    pendingWorldCelebrationId: Int?,
    onSelectWorld: (Int) -> Unit,
    onOpenStreakHub: () -> Unit,
    onOpenRubyShop: () -> Unit,
    onLessonClick: (LessonNode) -> Unit,
    onStartLegendaryLesson: (LessonNode) -> Unit,
    onStartGoalFocusPractice: () -> Unit,
    onOpenTimedChallenge: (Int) -> Unit,
    onLockedLessonClick: () -> Unit,
    onOpenGuidebook: (ChapterInfo) -> Unit,
    onCloseGuidebook: () -> Unit,
    onOpenHeartsRefill: () -> Unit,
    onDismissHeartsRefill: () -> Unit,
    onStartQuickRefill: () -> Unit,
    onDismissWorldCelebration: (Boolean) -> Unit,
    onSpeakDanish: (String) -> Unit,
    onSpeakPersian: (String) -> Unit
) {
    val world = CurriculumData.worldsById[selectedWorldId] ?: CurriculumData.worlds.first()
    val chapters = CurriculumData.chaptersForWorld(world.id)
    val passedIds = remember(progress.completedLessonIds, progress.placedLessonIds) {
        CurriculumData.allPassedLessonIds(progress)
    }
    val highestUnlocked = CurriculumData.highestUnlockedLessonId(progress)
    val worldAccent = worldAccentColor(world.id)
    val worldLedge = worldDarkLedgeColor(world.id)

    var selectedCompletedLesson by remember { mutableStateOf<LessonNode?>(null) }

    val completedInWorld = CurriculumData.allLessons
        .count { it.worldId == world.id && passedIds.contains(it.id) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DanoBg),
        contentAlignment = Alignment.TopCenter
    ) {
        WorldAtmosphericBackground(worldId = world.id)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 620.dp)
        ) {
            TopMapHeaderBar(
                progress = progress,
                language = language,
                onStreakClick = onOpenStreakHub,
                onRubiesClick = onOpenRubyShop,
                onHeartsClick = onOpenHeartsRefill
            )

            WorldSwitcherRow(
                selectedWorldId = selectedWorldId,
                progress = progress,
                language = language,
                onSelectWorld = onSelectWorld
            )

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 14.dp, end = 14.dp, top = 8.dp, bottom = 36.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                item(key = "world_banner_${world.id}") {
                    WorldAtmosphereBanner(
                        world = world,
                        language = language,
                        completedInWorld = completedInWorld
                    )
                }

                item(key = "goal_focus_card_${progress.goal.id}_${progress.level.id}") {
                    PersonalGoalFocusCard(
                        progress = progress,
                        language = language,
                        onStartGoalFocus = onStartGoalFocusPractice
                    )
                }

                chapters.forEach { chapter ->
                    val lessons = CurriculumData.lessonsForChapter(chapter.id)
                    val completedInChapter = lessons.count { passedIds.contains(it.id) }

                    item(key = "chapter_header_${chapter.id}") {
                        Tactile3DChapterBanner(
                            chapter = chapter,
                            completedCount = completedInChapter,
                            accentColor = worldAccent,
                            ledgeColor = worldLedge,
                            language = language,
                            onGuidebookClick = { onOpenGuidebook(chapter) }
                        )
                    }

                    items(
                        items = lessons,
                        key = { "lesson_${it.id}" }
                    ) { lesson ->
                        val isCompleted = passedIds.contains(lesson.id)
                        val isLegendary = progress.legendaryLessonIds.contains(lesson.id)
                        val isCurrent = lesson.id == highestUnlocked
                        val isUnlocked = lesson.id <= highestUnlocked
                        val isChestClaimed = progress.chestClaimedLessonIds.contains(lesson.id)

                        WindingSCurveLessonRow(
                            lesson = lesson,
                            isCompleted = isCompleted,
                            isLegendary = isLegendary,
                            isCurrent = isCurrent,
                            isUnlocked = isUnlocked,
                            isChestClaimed = isChestClaimed,
                            accentColor = worldAccent,
                            ledgeColor = worldLedge,
                            worldAccessory = world.accessory,
                            language = language,
                            showConnectorBelow = lesson.stepInChapter < 15,
                            onTimedChallengeClick = { onOpenTimedChallenge(world.id) },
                            onClick = {
                                when {
                                    !isUnlocked -> onLockedLessonClick()
                                    isCompleted -> selectedCompletedLesson = lesson
                                    else -> onLessonClick(lesson)
                                }
                            }
                        )
                    }
                }
            }
        }

        // Completed Node Quick Popover: Review vs Legendary 2x Challenge!
        if (selectedCompletedLesson != null) {
            val target = selectedCompletedLesson!!
            val alreadyLegendary = progress.legendaryLessonIds.contains(target.id)
            CompletedNodeActionDialog(
                lesson = target,
                isAlreadyLegendary = alreadyLegendary,
                language = language,
                onReview = {
                    selectedCompletedLesson = null
                    onLessonClick(target)
                },
                onStartLegendary = {
                    selectedCompletedLesson = null
                    onStartLegendaryLesson(target)
                },
                onDismiss = { selectedCompletedLesson = null }
            )
        }

        if (guidebookChapter != null) {
            ChapterGuidebookDialog(
                chapter = guidebookChapter,
                language = language,
                onDismiss = onCloseGuidebook,
                onSpeakDanish = onSpeakDanish,
                onSpeakPersian = onSpeakPersian
            )
        }

        if (showHeartsRefillDialog) {
            HeartsRefillDialog(
                language = language,
                onDismiss = onDismissHeartsRefill,
                onStartRefill = onStartQuickRefill
            )
        }

        if (pendingWorldCelebrationId != null) {
            val unlockedWorld = CurriculumData.worldsById[pendingWorldCelebrationId]
            if (unlockedWorld != null) {
                WorldUnlockedCelebrationDialog(
                    world = unlockedWorld,
                    language = language,
                    onEnterWorld = { onDismissWorldCelebration(true) },
                    onStay = { onDismissWorldCelebration(false) }
                )
            }
        }
    }
}

@Composable
private fun TopMapHeaderBar(
    progress: UserProgress,
    language: AppLanguage,
    onStreakClick: () -> Unit,
    onRubiesClick: () -> Unit,
    onHeartsClick: () -> Unit
) {
    val dailyOption = DailyGoalOption.fromMinutes(progress.dailyMinutes)
    val todayKey = remember { DanoViewModel.todayDateKey() }
    val lessonsToday = if (progress.dailyQuestDate == todayKey) progress.dailyLessonsDone else 0
    val sound = LocalDanoSound.current

    Surface(
        color = DanoSurface.copy(alpha = 0.96f),
        tonalElevation = 0.dp,
        modifier = Modifier
            .fillMaxWidth()
            .border(width = 1.dp, color = DanoBorder)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Danish Flag + Real Active Level Badge (No XP / No Dano Score!)
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(DanoBg)
                        .border(1.2.dp, DanoBorder, RoundedCornerShape(50))
                        .padding(horizontal = 10.dp, vertical = 5.dp)
                        .testTag("dano_level_badge")
                ) {
                    DanishFlagBadge(size = 20.dp)
                    Text(
                        text = DanoStrings.levelBadgeShort(progress.level, language),
                        style = MaterialTheme.typography.labelMedium,
                        color = DanoWhite,
                        fontWeight = FontWeight.Black
                    )
                }

                // Right gamification pills: Streak Hub, Rubies Shop, Hearts
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(DanoGoldSoft)
                            .border(1.2.dp, DanoGold.copy(alpha = 0.6f), RoundedCornerShape(50))
                            .clickable {
                                sound.playTap()
                                onStreakClick()
                            }
                            .padding(horizontal = 9.dp, vertical = 5.dp)
                            .testTag("top_streak_pill"),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.LocalFireDepartment,
                            contentDescription = DanoStrings.streakHubTitle(language),
                            tint = DanoGold,
                            modifier = Modifier.size(17.dp)
                        )
                        Text(
                            text = DanoStrings.formatNumber(progress.streakDays, language),
                            style = MaterialTheme.typography.labelLarge,
                            color = DanoGold,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }

                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(DanoBg)
                            .border(1.2.dp, DanishRed.copy(alpha = 0.55f), RoundedCornerShape(50))
                            .clickable {
                                sound.playTap()
                                onRubiesClick()
                            }
                            .padding(horizontal = 9.dp, vertical = 5.dp)
                            .testTag("top_rubies_pill"),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Text(text = "💎", style = MaterialTheme.typography.labelMedium)
                        Text(
                            text = DanoStrings.formatNumber(progress.rubies, language),
                            style = MaterialTheme.typography.labelLarge,
                            color = DanoWhite,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }

                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(DanishRedSoft)
                            .border(1.2.dp, DanishRed.copy(alpha = 0.55f), RoundedCornerShape(50))
                            .clickable {
                                sound.playTap()
                                onHeartsClick()
                            }
                            .padding(horizontal = 9.dp, vertical = 5.dp)
                            .testTag("top_hearts_pill"),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Favorite,
                            contentDescription = null,
                            tint = DanishRed,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = DanoStrings.formatNumber(progress.hearts, language),
                            style = MaterialTheme.typography.labelLarge,
                            color = DanoWhite,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
            }

            // Daily Lessons Progress Bar (no XP!)
            val dailyFraction = (lessonsToday.toFloat() / dailyOption.suggestedLessons.coerceAtLeast(1).toFloat()).coerceIn(0f, 1f)
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Star,
                    contentDescription = null,
                    tint = DanoGold,
                    modifier = Modifier.size(16.dp)
                )
                GlossyProgressBar(
                    progress = dailyFraction,
                    height = 10.dp,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = DanoStrings.dailyLessonsProgress(lessonsToday, dailyOption.suggestedLessons, language),
                    style = MaterialTheme.typography.labelSmall,
                    color = DanoTextSecondary,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun PersonalGoalFocusCard(
    progress: UserProgress,
    language: AppLanguage,
    onStartGoalFocus: () -> Unit
) {
    val dailyOption = DailyGoalOption.fromMinutes(progress.dailyMinutes)
    Surface(
        color = DanoSurface,
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.4.dp, DanishRed.copy(alpha = 0.55f)),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("personal_goal_focus_card")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Text(
                        text = "🎯 ${DanoStrings.personalFocusTitle(progress.goal, language)}",
                        style = MaterialTheme.typography.titleSmall,
                        color = DanoWhite,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = "${DanoStrings.levelPlacementSummary(progress.level, language)} · ${DanoStrings.exercisesUnit(dailyOption.exercisesPerLesson, language)}",
                        style = MaterialTheme.typography.labelSmall,
                        color = DanoGold,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            TactileButton(
                text = DanoStrings.personalFocusButton(language),
                onClick = onStartGoalFocus,
                containerColor = DanishRed,
                shadowColor = DanishRedDark,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("start_goal_focus_btn")
            )
        }
    }
}

@Composable
private fun WorldSwitcherRow(
    selectedWorldId: Int,
    progress: UserProgress,
    language: AppLanguage,
    onSelectWorld: (Int) -> Unit
) {
    val sound = LocalDanoSound.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 14.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        CurriculumData.worlds.forEach { w ->
            val unlocked = CurriculumData.isWorldUnlocked(w.id, progress)
            val isSelected = w.id == selectedWorldId
            val accent = worldAccentColor(w.id)
            val ledge = worldDarkLedgeColor(w.id)
            val shape = RoundedCornerShape(16.dp)

            Box(
                modifier = Modifier
                    .clickable {
                        sound.playTap()
                        onSelectWorld(w.id)
                    }
                    .testTag("world_chip_${w.id}")
            ) {
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .padding(top = 4.dp)
                        .clip(shape)
                        .background(if (isSelected) ledge else Color(0xFF0A0D12))
                )
                Row(
                    modifier = Modifier
                        .padding(bottom = 4.dp)
                        .clip(shape)
                        .background(if (isSelected) accent else DanoSurface)
                        .border(1.2.dp, if (isSelected) DanoWhite.copy(alpha = 0.25f) else DanoBorder, shape)
                        .padding(horizontal = 13.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    if (!unlocked) {
                        Icon(
                            imageVector = Icons.Filled.Lock,
                            contentDescription = null,
                            tint = if (isSelected) DanoWhite else DanoTextMuted,
                            modifier = Modifier.size(14.dp)
                        )
                    }
                    Text(
                        text = "${DanoStrings.worldLabel(w.id, language)} · ${DanoStrings.pick(language, w.titleFa, w.titleDa)}",
                        style = MaterialTheme.typography.labelMedium,
                        color = if (isSelected) DanoWhite else if (unlocked) DanoTextSecondary else DanoTextMuted,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }
        }
    }
}

@Composable
private fun Tactile3DChapterBanner(
    chapter: ChapterInfo,
    completedCount: Int,
    accentColor: Color,
    ledgeColor: Color,
    language: AppLanguage,
    onGuidebookClick: () -> Unit
) {
    val sound = LocalDanoSound.current
    val shape = RoundedCornerShape(22.dp)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 14.dp, bottom = 8.dp)
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .padding(top = 6.dp)
                .clip(shape)
                .background(ledgeColor)
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 6.dp)
                .clip(shape)
                .background(
                    Brush.horizontalGradient(
                        listOf(
                            accentColor.copy(alpha = 0.92f),
                            accentColor.copy(alpha = 0.74f)
                        )
                    )
                )
                .border(1.5.dp, DanoWhite.copy(alpha = 0.22f), shape)
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(DanoBg.copy(alpha = 0.35f))
                                .padding(horizontal = 8.dp, vertical = 3.dp)
                        ) {
                            Text(
                                text = DanoStrings.chapterLabel(chapter.id, language),
                                style = MaterialTheme.typography.labelMedium,
                                color = DanoWhite,
                                fontWeight = FontWeight.ExtraBold
                            )
                        }
                        Text(
                            text = "${DanoStrings.formatNumber(completedCount, language)}/${DanoStrings.formatNumber(15, language)}",
                            style = MaterialTheme.typography.labelSmall,
                            color = DanoWhite.copy(alpha = 0.88f),
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text(
                        text = DanoStrings.pick(language, chapter.titleFa, chapter.titleDa),
                        style = MaterialTheme.typography.titleLarge,
                        color = DanoWhite,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = DanoStrings.pick(language, chapter.subtitleFa, chapter.subtitleDa),
                        style = MaterialTheme.typography.bodySmall,
                        color = DanoWhite.copy(alpha = 0.86f)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                val guideShape = RoundedCornerShape(14.dp)
                Box(
                    modifier = Modifier
                        .clickable {
                            sound.playTap()
                            onGuidebookClick()
                        }
                        .testTag("guidebook_btn_${chapter.id}")
                ) {
                    Box(
                        modifier = Modifier
                            .matchParentSize()
                            .padding(top = 4.dp)
                            .clip(guideShape)
                            .background(DanoBg.copy(alpha = 0.55f))
                    )
                    Column(
                        modifier = Modifier
                            .padding(bottom = 4.dp)
                            .clip(guideShape)
                            .background(DanoBg.copy(alpha = 0.28f))
                            .border(1.4.dp, DanoWhite.copy(alpha = 0.38f), guideShape)
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.MenuBook,
                            contentDescription = DanoStrings.guidebookButton(language),
                            tint = DanoWhite,
                            modifier = Modifier.size(22.dp)
                        )
                        Text(
                            text = DanoStrings.guidebookButton(language),
                            style = MaterialTheme.typography.labelSmall,
                            color = DanoWhite,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun WindingSCurveLessonRow(
    lesson: LessonNode,
    isCompleted: Boolean,
    isLegendary: Boolean,
    isCurrent: Boolean,
    isUnlocked: Boolean,
    isChestClaimed: Boolean,
    accentColor: Color,
    ledgeColor: Color,
    worldAccessory: WorldAccessory,
    language: AppLanguage,
    showConnectorBelow: Boolean,
    onTimedChallengeClick: () -> Unit,
    onClick: () -> Unit
) {
    val sound = LocalDanoSound.current
    val xShiftDp = (sin((lesson.stepInChapter - 1) * 0.85) * 86.0).dp
    val nextXShiftDp = (sin(lesson.stepInChapter * 0.85) * 86.0).dp

    val infinite = rememberInfiniteTransition(label = "node_anim_${lesson.id}")
    val calloutBounce by infinite.animateFloat(
        initialValue = 0f,
        targetValue = -8f,
        animationSpec = infiniteRepeatable(tween(700, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "callout_bounce"
    )
    val ringExpand by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1500, easing = LinearEasing), RepeatMode.Restart),
        label = "ring_expand"
    )

    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val nodePressY by animateDpAsState(
        targetValue = if (isPressed) 5.dp else 0.dp,
        animationSpec = spring(stiffness = Spring.StiffnessHigh),
        label = "node_press"
    )

    val isChest = lesson.type == LessonType.PRONUNCIATION_CHEST || lesson.type == LessonType.DIALOGUE_CHEST
    val isExam = lesson.type == LessonType.CHAPTER_FINAL_EXAM

    val (capColor, nodeLedge, iconTint) = when {
        isLegendary -> Triple(DanoViolet, Color(0xFF6B21A8), DanoGold)
        isCompleted -> Triple(DanoGold, DanoGoldDark, DanoBg)
        isCurrent -> Triple(DanishRed, DanishRedDark, DanoWhite)
        isUnlocked && isExam -> Triple(DanoGold, DanoGoldDark, DanoBg)
        isUnlocked -> Triple(accentColor, ledgeColor, DanoWhite)
        else -> Triple(DanoSurface, Color(0xFF0A0D12), DanoTextMuted)
    }

    val nodeIcon = when {
        !isUnlocked -> Icons.Filled.Lock
        isLegendary -> Icons.Filled.EmojiEvents
        isExam -> Icons.Filled.EmojiEvents
        isCompleted -> Icons.Filled.Check
        isCurrent -> Icons.Filled.Flag
        else -> Icons.Filled.Star
    }

    // Companion Hugo beside bends (steps 3, 9, 14) & Timed Speed Challenge beside bends (steps 6, 12)!
    val showHugoCompanion = lesson.stepInChapter == 3 || lesson.stepInChapter == 9 || lesson.stepInChapter == 14
    val showTimedChallengeNode = lesson.stepInChapter == 6 || lesson.stepInChapter == 12
    val oppositeShift = if (xShiftDp.value >= 0f) (-100).dp else 100.dp

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (isCurrent) {
            Column(
                modifier = Modifier
                    .offset(x = xShiftDp, y = calloutBounce.dp)
                    .padding(bottom = 2.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(14.dp))
                        .background(DanoWhite)
                        .border(2.dp, DanishRed, RoundedCornerShape(14.dp))
                        .padding(horizontal = 16.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = DanoStrings.startStepLabel(language),
                        style = MaterialTheme.typography.titleSmall,
                        color = DanishRed,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
                Canvas(modifier = Modifier.size(width = 14.dp, height = 8.dp)) {
                    val tri = Path().apply {
                        moveTo(0f, 0f)
                        lineTo(size.width, 0f)
                        lineTo(size.width / 2f, size.height)
                        close()
                    }
                    drawPath(tri, DanishRed)
                }
            }
        }

        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            if (showConnectorBelow) {
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(104.dp)
                        .offset(y = 48.dp)
                ) {
                    val startX = size.width / 2f + xShiftDp.toPx()
                    val endX = size.width / 2f + nextXShiftDp.toPx()
                    val midY = size.height * 0.52f
                    val road = Path().apply {
                        moveTo(startX, 14f)
                        cubicTo(startX, midY, endX, midY, endX, size.height)
                    }
                    if (isCompleted) {
                        drawPath(
                            path = road,
                            color = (if (isLegendary) DanoViolet else DanoGold).copy(alpha = 0.25f),
                            style = Stroke(width = 18f, cap = StrokeCap.Round)
                        )
                    }
                    drawPath(
                        path = road,
                        color = when {
                            isLegendary -> DanoViolet
                            isCompleted -> DanoGold.copy(alpha = 0.80f)
                            else -> DanoBorder
                        },
                        style = Stroke(
                            width = 8f,
                            cap = StrokeCap.Round,
                            pathEffect = if (isCompleted) null else PathEffect.dashPathEffect(floatArrayOf(14f, 14f))
                        )
                    )
                }
            }

            if (showHugoCompanion) {
                Box(
                    modifier = Modifier.offset(x = oppositeShift, y = (-4).dp),
                    contentAlignment = Alignment.Center
                ) {
                    HugoMascot(
                        size = 100.dp,
                        mood = if (isCompleted) HugoMood.CHEER else HugoMood.IDLE,
                        accessory = worldAccessory
                    )
                }
            } else if (showTimedChallengeNode) {
                // Timed Speed Challenge button beside the winding curve!
                Column(
                    modifier = Modifier
                        .offset(x = oppositeShift)
                        .clickable {
                            sound.playTap()
                            onTimedChallengeClick()
                        }
                        .testTag("map_timed_challenge_${lesson.id}"),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Box(
                        modifier = Modifier.size(width = 58.dp, height = 63.dp),
                        contentAlignment = Alignment.TopCenter
                    ) {
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .offset(y = 5.dp)
                                .clip(CircleShape)
                                .background(DanoGoldDark)
                        )
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .clip(CircleShape)
                                .background(Brush.verticalGradient(listOf(DanoGold, Color(0xFFD97706))))
                                .border(2.dp, DanoWhite.copy(alpha = 0.4f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Bolt,
                                contentDescription = DanoStrings.timedChallengeMapLabel(language),
                                tint = DanoBg,
                                modifier = Modifier.size(30.dp)
                            )
                        }
                    }
                    Text(
                        text = DanoStrings.timedChallengeMapLabel(language),
                        style = MaterialTheme.typography.labelSmall,
                        color = DanoGold,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }

            Column(
                modifier = Modifier.offset(x = xShiftDp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                val outerSize = if (isExam) 96.dp else 88.dp
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.size(outerSize)
                ) {
                    if (isCurrent) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val cx = size.width / 2f
                            val cy = size.height / 2f
                            val baseR = size.minDimension * 0.36f
                            val r1 = baseR + ringExpand * (size.minDimension * 0.17f)
                            drawCircle(
                                color = DanishRed.copy(alpha = (1f - ringExpand) * 0.72f),
                                radius = r1,
                                center = Offset(cx, cy),
                                style = Stroke(width = 4.5f)
                            )
                            val phase2 = (ringExpand + 0.5f) % 1f
                            val r2 = baseR + phase2 * (size.minDimension * 0.17f)
                            drawCircle(
                                color = DanoWhite.copy(alpha = (1f - phase2) * 0.42f),
                                radius = r2,
                                center = Offset(cx, cy),
                                style = Stroke(width = 2.5f)
                            )
                        }
                    } else if (isLegendary) {
                        Box(
                            modifier = Modifier
                                .size(outerSize - 4.dp)
                                .clip(CircleShape)
                                .border(2.5.dp, DanoGold, CircleShape)
                        )
                    } else if (isCompleted && isExam) {
                        Box(
                            modifier = Modifier
                                .size(outerSize - 6.dp)
                                .clip(CircleShape)
                                .border(2.5.dp, DanoGold.copy(alpha = 0.7f), CircleShape)
                        )
                    }

                    val btnSize = if (isExam) 78.dp else 72.dp
                    val depth = 6.dp
                    Box(
                        modifier = Modifier
                            .size(width = btnSize, height = btnSize + depth)
                            .clickable(
                                interactionSource = interactionSource,
                                indication = null,
                                onClick = {
                                    sound.playTap()
                                    onClick()
                                }
                            )
                            .testTag("lesson_node_${lesson.id}"),
                        contentAlignment = Alignment.TopCenter
                    ) {
                        Box(
                            modifier = Modifier
                                .size(btnSize)
                                .offset(y = depth)
                                .clip(CircleShape)
                                .background(nodeLedge)
                        )
                        Box(
                            modifier = Modifier
                                .size(btnSize)
                                .offset(y = nodePressY)
                                .clip(CircleShape)
                                .background(capColor)
                                .border(
                                    width = if (isUnlocked) 2.2.dp else 1.4.dp,
                                    color = if (isLegendary) DanoGold else if (isUnlocked) DanoWhite.copy(alpha = 0.30f) else DanoBorder,
                                    shape = CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            if (isUnlocked) {
                                Box(
                                    modifier = Modifier
                                        .size(width = btnSize * 0.48f, height = 10.dp)
                                        .align(Alignment.TopCenter)
                                        .offset(y = 6.dp)
                                        .clip(RoundedCornerShape(50))
                                        .background(DanoWhite.copy(alpha = 0.25f))
                                )
                            }

                            if (isChest && !isLegendary) {
                                TreasureChestGraphic(
                                    isClaimed = isChestClaimed || isCompleted,
                                    isUnlocked = isUnlocked,
                                    size = 46.dp
                                )
                            } else {
                                Icon(
                                    imageVector = nodeIcon,
                                    contentDescription = DanoStrings.stepLabel(lesson.stepInChapter, language),
                                    tint = iconTint,
                                    modifier = Modifier.size(if (isExam) 36.dp else 30.dp)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "${DanoStrings.stepLabel(lesson.stepInChapter, language)} · ${DanoStrings.pick(language, lesson.titleFa, lesson.titleDa)}",
                    style = MaterialTheme.typography.labelSmall,
                    color = when {
                        isLegendary -> DanoViolet
                        isCurrent -> DanoWhite
                        isCompleted -> DanoGold
                        else -> DanoTextMuted
                    },
                    fontWeight = if (isCurrent || isExam || isChest || isLegendary) FontWeight.ExtraBold else FontWeight.SemiBold,
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.widthIn(max = 175.dp)
                )
            }
        }
    }
}

@Composable
private fun CompletedNodeActionDialog(
    lesson: LessonNode,
    isAlreadyLegendary: Boolean,
    language: AppLanguage,
    onReview: () -> Unit,
    onStartLegendary: () -> Unit,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            color = DanoSurface,
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(1.5.dp, if (isAlreadyLegendary) DanoViolet else DanoGold),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = if (isAlreadyLegendary) "👑" else "⭐",
                    style = MaterialTheme.typography.displaySmall
                )
                Text(
                    text = "${DanoStrings.stepLabel(lesson.stepInChapter, language)} · ${DanoStrings.pick(language, lesson.titleFa, lesson.titleDa)}",
                    style = MaterialTheme.typography.titleLarge,
                    color = DanoWhite,
                    fontWeight = FontWeight.Black,
                    textAlign = TextAlign.Center
                )
                if (isAlreadyLegendary) {
                    Text(
                        text = DanoStrings.legendaryCompletedBadge(language),
                        style = MaterialTheme.typography.labelLarge,
                        color = DanoViolet,
                        fontWeight = FontWeight.ExtraBold
                    )
                }

                TactileButton(
                    text = "👑 ${DanoStrings.legendaryButton(language)}",
                    containerColor = DanoViolet,
                    shadowColor = Color(0xFF6B21A8),
                    onClick = onStartLegendary,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("start_legendary_btn")
                )

                TactileButton(
                    text = DanoStrings.reviewStepLabel(language),
                    containerColor = DanoBg,
                    shadowColor = DanoBorder,
                    onClick = onReview,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("review_completed_btn")
                )
            }
        }
    }
}

@Composable
private fun ChapterGuidebookDialog(
    chapter: ChapterInfo,
    language: AppLanguage,
    onDismiss: () -> Unit,
    onSpeakDanish: (String) -> Unit,
    onSpeakPersian: (String) -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            color = DanoSurface,
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(1.5.dp, DanoBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.MenuBook,
                        contentDescription = null,
                        tint = DanishRed,
                        modifier = Modifier.size(26.dp)
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = DanoStrings.guidebookTitle(language),
                            style = MaterialTheme.typography.titleLarge,
                            color = DanoWhite,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            text = DanoStrings.pick(language, chapter.titleFa, chapter.titleDa),
                            style = MaterialTheme.typography.bodySmall,
                            color = DanoTextSecondary
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Column(
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    chapter.grammarNotes.forEach { note ->
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(16.dp))
                                .background(DanoBg)
                                .border(1.dp, DanoBorder, RoundedCornerShape(16.dp))
                                .padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = DanoStrings.pick(language, note.titleFa, note.titleDa),
                                style = MaterialTheme.typography.titleMedium,
                                color = DanoGold,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = DanoStrings.pick(language, note.bodyFa, note.bodyDa),
                                style = MaterialTheme.typography.bodyMedium,
                                color = DanoTextSecondary
                            )
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(DanishRedSoft)
                                    .clickable { onSpeakDanish(note.exampleDa) }
                                    .padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = note.exampleDa,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = DanoWhite,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.weight(1f)
                                )
                                Icon(
                                    imageVector = Icons.Filled.VolumeUp,
                                    contentDescription = null,
                                    tint = DanishRed,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            Text(
                                text = note.exampleFa,
                                style = MaterialTheme.typography.bodySmall,
                                color = DanoGreen,
                                modifier = Modifier.clickable { onSpeakPersian(note.exampleFa) }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                TactileButton(
                    text = DanoStrings.closeLabel(language),
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
private fun WorldUnlockedCelebrationDialog(
    world: WorldInfo,
    language: AppLanguage,
    onEnterWorld: () -> Unit,
    onStay: () -> Unit
) {
    Dialog(onDismissRequest = onStay) {
        Surface(
            color = DanoSurface,
            shape = RoundedCornerShape(26.dp),
            border = BorderStroke(2.dp, DanoGold),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                HugoMascot(size = 140.dp, mood = HugoMood.CHEER, accessory = world.accessory)
                Text(
                    text = DanoStrings.worldUnlockedTitle(language),
                    style = MaterialTheme.typography.headlineMedium,
                    color = DanoGold,
                    fontWeight = FontWeight.Black,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "${DanoStrings.worldLabel(world.id, language)} · ${DanoStrings.pick(language, world.titleFa, world.titleDa)}",
                    style = MaterialTheme.typography.titleLarge,
                    color = DanoWhite,
                    fontWeight = FontWeight.ExtraBold,
                    textAlign = TextAlign.Center
                )
                TactileButton(
                    text = DanoStrings.worldUnlockedAction(language),
                    onClick = onEnterWorld,
                    containerColor = DanoGreen,
                    shadowColor = DanoGreenDark,
                    modifier = Modifier.fillMaxWidth()
                )
                TactileButton(
                    text = DanoStrings.closeLabel(language),
                    onClick = onStay,
                    containerColor = DanoBg,
                    shadowColor = DanoBorder,
                    contentColor = DanoTextSecondary,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
