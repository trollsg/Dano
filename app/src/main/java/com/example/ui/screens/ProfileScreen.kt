package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.data.CurriculumData
import com.example.i18n.DanoStrings
import com.example.model.AppLanguage
import com.example.model.DailyGoalOption
import com.example.model.HugoMood
import com.example.model.LearningGoal
import com.example.model.UserProgress
import com.example.ui.components.DanishFlagBadge
import com.example.ui.components.HugoMascot
import com.example.ui.components.TactileButton
import com.example.ui.components.TactileCard
import com.example.ui.theme.DanishRed
import com.example.ui.theme.DanishRedSoft
import com.example.ui.theme.DanoBg
import com.example.ui.theme.DanoBorder
import com.example.ui.theme.DanoGold
import com.example.ui.theme.DanoGoldSoft
import com.example.ui.theme.DanoGreen
import com.example.ui.theme.DanoGreenSoft
import com.example.ui.theme.DanoSky
import com.example.ui.theme.DanoSurface
import com.example.ui.theme.DanoTextMuted
import com.example.ui.theme.DanoTextSecondary
import com.example.ui.theme.DanoViolet
import com.example.ui.theme.DanoWhite
import com.example.viewmodel.DanoViewModel
import java.util.Calendar

@Composable
fun ProfileScreen(
    progress: UserProgress,
    language: AppLanguage,
    onUpdatePlan: (LearningGoal, DailyGoalOption) -> Unit,
    onOpenStreakHub: () -> Unit,
    onOpenRubyShop: () -> Unit
) {
    var showEditPlanDialog by remember { mutableStateOf(false) }

    val dailyOption = DailyGoalOption.fromMinutes(progress.dailyMinutes)
    val badges = remember(progress) { CurriculumData.computeBadges(progress) }
    val danoScore = remember(progress) { DanoViewModel.computeDanoScore(progress) }
    val highestLesson = CurriculumData.highestUnlockedLessonId(progress)
    val activeWorldId = CurriculumData.lessonsById[highestLesson]?.worldId ?: 1
    val accessory = CurriculumData.worldsById[activeWorldId]?.accessory
        ?: CurriculumData.worlds.first().accessory

    val daysPerWorld = (45.0 / dailyOption.suggestedLessons).toInt().coerceAtLeast(7)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DanoBg)
            .statusBarsPadding(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 620.dp)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = DanoStrings.profileTitle(language),
                    style = MaterialTheme.typography.headlineMedium,
                    color = DanoWhite,
                    fontWeight = FontWeight.Black
                )

                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(DanoSurface)
                        .border(1.2.dp, DanishRed, RoundedCornerShape(50))
                        .clickable { onOpenRubyShop() }
                        .padding(horizontal = 12.dp, vertical = 7.dp)
                        .testTag("profile_ruby_shop_btn"),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Filled.Storefront, contentDescription = null, tint = DanishRed, modifier = Modifier.size(18.dp))
                    Text(
                        text = "💎 ${DanoStrings.formatNumber(progress.rubies, language)}",
                        style = MaterialTheme.typography.labelLarge,
                        color = DanoWhite,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }

            // Hero Card with Hugo (wearing equipped shop accessory!) + Dano Score + Daily Goal
            TactileCard(selected = true, accentColor = DanishRed, modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    HugoMascot(size = 108.dp, mood = HugoMood.IDLE, accessory = accessory)
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            DanishFlagBadge(size = 20.dp)
                            Text(
                                text = "${DanoStrings.danoScoreLabel(language)}: ${DanoStrings.formatNumber(danoScore, language)}",
                                style = MaterialTheme.typography.labelLarge,
                                color = DanoGold,
                                fontWeight = FontWeight.Black
                            )
                        }
                        Text(
                            text = DanoStrings.goalLabel(progress.goal, language),
                            style = MaterialTheme.typography.titleMedium,
                            color = DanoWhite,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            text = DanoStrings.dailyGoalProgress(progress.todayXp, dailyOption.xpTarget, language),
                            style = MaterialTheme.typography.bodySmall,
                            color = DanoTextSecondary,
                            fontWeight = FontWeight.Bold
                        )
                        val fraction = (progress.todayXp.toFloat() / dailyOption.xpTarget.toFloat()).coerceIn(0f, 1f)
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(10.dp)
                                .clip(RoundedCornerShape(50))
                                .background(DanoBg)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(fraction)
                                    .height(10.dp)
                                    .clip(RoundedCornerShape(50))
                                    .background(Brush.horizontalGradient(listOf(DanishRed, DanoGold)))
                            )
                        }
                    }
                }
            }

            // Learning Stat Tiles
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatTile(
                    emoji = "🔥",
                    value = DanoStrings.formatNumber(progress.streakDays, language),
                    label = DanoStrings.statStreak(language),
                    accent = DanoGold,
                    onClick = onOpenStreakHub,
                    modifier = Modifier.weight(1f)
                )
                StatTile(
                    emoji = "⭐",
                    value = DanoStrings.formatNumber(progress.totalXp, language),
                    label = DanoStrings.statTotalXp(language),
                    accent = DanishRed,
                    modifier = Modifier.weight(1f)
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatTile(
                    emoji = "🗺️",
                    value = "${DanoStrings.formatNumber(progress.completedLessonIds.size, language)}/${DanoStrings.formatNumber(225, language)}",
                    label = DanoStrings.statLessons(language),
                    accent = DanoGreen,
                    modifier = Modifier.weight(1f)
                )
                StatTile(
                    emoji = "👑",
                    value = DanoStrings.formatNumber(progress.legendaryLessonIds.size, language),
                    label = DanoStrings.statLegendary(language),
                    accent = DanoViolet,
                    modifier = Modifier.weight(1f)
                )
            }

            // Clickable Weekly Streak Calendar Card -> Opens Full Streak Hub (Weekly + Monthly + Freeze)
            WeeklyStreakCard(
                streakHistoryDates = progress.streakHistoryDates,
                frozenDates = progress.frozenDates,
                language = language,
                onClick = onOpenStreakHub
            )

            // Personalized Plan Card
            TactileCard(modifier = Modifier.fillMaxWidth()) {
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
                        Text(
                            text = DanoStrings.myPlanTitle(language),
                            style = MaterialTheme.typography.titleMedium,
                            color = DanoWhite,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Row(
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .background(DanishRedSoft)
                                .clickable { showEditPlanDialog = true }
                                .padding(horizontal = 10.dp, vertical = 6.dp)
                                .testTag("profile_edit_plan_btn"),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(Icons.Filled.Edit, contentDescription = null, tint = DanishRed, modifier = Modifier.size(15.dp))
                            Text(
                                text = DanoStrings.editPlan(language),
                                style = MaterialTheme.typography.labelSmall,
                                color = DanoWhite,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    PlanDetailLine(DanoStrings.planDailyTarget(language), DanoStrings.pointsUnit(dailyOption.xpTarget, language), DanoGold)
                    PlanDetailLine(DanoStrings.planLessonsPerDay(language), DanoStrings.lessonsUnit(dailyOption.suggestedLessons, language), DanoGreen)
                    PlanDetailLine(DanoStrings.planWorldEstimate(language), DanoStrings.daysUnit(daysPerWorld, language), DanoWhite)
                }
            }

            // Achievements / Badges Grid
            Text(
                text = DanoStrings.badgesTitle(language),
                style = MaterialTheme.typography.titleLarge,
                color = DanoWhite,
                fontWeight = FontWeight.ExtraBold
            )

            badges.chunked(2).forEach { rowBadges ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowBadges.forEach { badge ->
                        TactileCard(
                            selected = badge.isUnlocked,
                            accentColor = DanoGold,
                            modifier = Modifier
                                .weight(1f)
                                .alpha(if (badge.isUnlocked) 1f else 0.45f)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(text = badge.emoji, style = MaterialTheme.typography.headlineLarge)
                                Text(
                                    text = DanoStrings.pick(language, badge.titleFa, badge.titleDa),
                                    style = MaterialTheme.typography.titleSmall,
                                    color = if (badge.isUnlocked) DanoGold else DanoWhite,
                                    fontWeight = FontWeight.ExtraBold,
                                    textAlign = TextAlign.Center
                                )
                                Text(
                                    text = DanoStrings.pick(language, badge.descFa, badge.descDa),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = DanoTextSecondary,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))
        }

        if (showEditPlanDialog) {
            EditPlanDialog(
                currentGoal = progress.goal,
                currentDaily = dailyOption,
                language = language,
                onDismiss = { showEditPlanDialog = false },
                onSave = { newGoal, newDaily ->
                    onUpdatePlan(newGoal, newDaily)
                    showEditPlanDialog = false
                }
            )
        }
    }
}

@Composable
private fun StatTile(
    emoji: String,
    value: String,
    label: String,
    accent: Color,
    onClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    TactileCard(onClick = onClick, modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(text = emoji, style = MaterialTheme.typography.titleLarge)
                Text(
                    text = value,
                    style = MaterialTheme.typography.headlineSmall,
                    color = accent,
                    fontWeight = FontWeight.ExtraBold
                )
            }
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = DanoTextSecondary
            )
        }
    }
}

@Composable
private fun WeeklyStreakCard(
    streakHistoryDates: Set<String>,
    frozenDates: Set<String>,
    language: AppLanguage,
    onClick: () -> Unit
) {
    val last7 = remember(streakHistoryDates, frozenDates) {
        (-6..0).map { offset ->
            val key = DanoViewModel.offsetDateKey(offset)
            val cal = Calendar.getInstance()
            cal.add(Calendar.DAY_OF_YEAR, offset)
            val dow = cal.get(Calendar.DAY_OF_WEEK)
            val mon0 = (dow + 5) % 7
            Triple(key, mon0, streakHistoryDates.contains(key))
        }
    }

    TactileCard(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = DanoStrings.weeklyStreakTitle(language),
                    style = MaterialTheme.typography.titleMedium,
                    color = DanoWhite,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = DanoStrings.streakHubTitle(language),
                    style = MaterialTheme.typography.labelMedium,
                    color = DanoGold,
                    fontWeight = FontWeight.Bold
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                last7.forEach { (key, mon0, active) ->
                    val frozen = !active && frozenDates.contains(key)
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(
                                    when {
                                        active -> DanoGoldSoft
                                        frozen -> DanoSky.copy(alpha = 0.25f)
                                        else -> DanoBg
                                    }
                                )
                                .border(
                                    width = 1.5.dp,
                                    color = when {
                                        active -> DanoGold
                                        frozen -> DanoSky
                                        else -> DanoBorder
                                    },
                                    shape = CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            if (frozen) {
                                Icon(
                                    imageVector = Icons.Filled.AcUnit,
                                    contentDescription = null,
                                    tint = DanoSky,
                                    modifier = Modifier.size(18.dp)
                                )
                            } else {
                                Icon(
                                    imageVector = Icons.Filled.LocalFireDepartment,
                                    contentDescription = null,
                                    tint = if (active) DanoGold else DanoTextMuted.copy(alpha = 0.35f),
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                        Text(
                            text = DanoStrings.weekdayShort(mon0, language),
                            style = MaterialTheme.typography.labelSmall,
                            color = if (active) DanoGold else if (frozen) DanoSky else DanoTextSecondary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PlanDetailLine(label: String, value: String, color: Color) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(DanoBg)
            .padding(horizontal = 12.dp, vertical = 9.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, style = MaterialTheme.typography.bodySmall, color = DanoTextSecondary)
        Text(value, style = MaterialTheme.typography.titleSmall, color = color, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun EditPlanDialog(
    currentGoal: LearningGoal,
    currentDaily: DailyGoalOption,
    language: AppLanguage,
    onDismiss: () -> Unit,
    onSave: (LearningGoal, DailyGoalOption) -> Unit
) {
    var goal by remember { mutableStateOf(currentGoal) }
    var daily by remember { mutableStateOf(currentDaily) }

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
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = DanoStrings.editPlan(language),
                    style = MaterialTheme.typography.titleLarge,
                    color = DanoWhite,
                    fontWeight = FontWeight.ExtraBold
                )

                Column(
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = DanoStrings.qGoalTitle(language),
                        style = MaterialTheme.typography.labelLarge,
                        color = DanoGold
                    )
                    LearningGoal.entries.forEach { g ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(if (g == goal) DanishRedSoft else DanoBg)
                                .border(1.dp, if (g == goal) DanishRed else DanoBorder, RoundedCornerShape(12.dp))
                                .clickable { goal = g }
                                .padding(horizontal = 12.dp, vertical = 10.dp)
                        ) {
                            Text(
                                text = DanoStrings.goalLabel(g, language),
                                style = MaterialTheme.typography.bodyMedium,
                                color = DanoWhite,
                                fontWeight = if (g == goal) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = DanoStrings.qTimeTitle(language),
                        style = MaterialTheme.typography.labelLarge,
                        color = DanoGold
                    )
                    DailyGoalOption.entries.forEach { opt ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(if (opt == daily) DanoGreenSoft else DanoBg)
                                .border(1.dp, if (opt == daily) DanoGreen else DanoBorder, RoundedCornerShape(12.dp))
                                .clickable { daily = opt }
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = DanoStrings.dailyOptionTitle(opt, language),
                                style = MaterialTheme.typography.bodyMedium,
                                color = DanoWhite
                            )
                            Text(
                                text = DanoStrings.pointsUnit(opt.xpTarget, language),
                                style = MaterialTheme.typography.labelMedium,
                                color = DanoGold,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                TactileButton(
                    text = DanoStrings.continueLabel(language),
                    onClick = { onSave(goal, daily) },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
