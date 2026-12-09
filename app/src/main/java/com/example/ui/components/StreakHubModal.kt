package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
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
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.StoriesRoleplayData
import com.example.i18n.DanoStrings
import com.example.model.AppLanguage
import com.example.model.UserProgress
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
import com.example.ui.theme.DanoSky
import com.example.ui.theme.DanoSkyDark
import com.example.ui.theme.DanoSurface
import com.example.ui.theme.DanoSurfaceElevated
import com.example.ui.theme.DanoTextMuted
import com.example.ui.theme.DanoTextSecondary
import com.example.ui.theme.DanoWhite
import com.example.viewmodel.DanoViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

@Composable
fun StreakHubDialog(
    progress: UserProgress,
    lang: AppLanguage,
    onBuyStreakFreeze: () -> Unit,
    onClaimStreakGoal: (Int) -> Unit,
    onDismiss: () -> Unit
) {
    var calendarMode by remember { mutableIntStateOf(0) } // 0 = Weekly, 1 = Monthly

    val infinite = rememberInfiniteTransition(label = "living_flame")
    val flamePulse by infinite.animateFloat(
        initialValue = 0.92f,
        targetValue = 1.12f,
        animationSpec = infiniteRepeatable(tween(900, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "flame_pulse"
    )
    // Brightness & intensity scales up as streak increases!
    val intensity = (0.45f + (progress.streakDays.coerceAtMost(30) / 30f) * 0.55f)

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 24.dp)
                .clip(RoundedCornerShape(26.dp))
                .background(DanoBg)
                .border(1.5.dp, DanoBorder, RoundedCornerShape(26.dp))
                .verticalScroll(rememberScrollState())
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = DanoStrings.streakHubTitle(lang),
                    style = MaterialTheme.typography.titleLarge,
                    color = DanoWhite,
                    fontWeight = FontWeight.Black
                )
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier.testTag("close_streak_hub_button")
                ) {
                    Icon(Icons.Filled.Close, contentDescription = DanoStrings.closeLabel(lang), tint = DanoTextSecondary)
                }
            }

            // Living Flame Hero Card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(22.dp))
                    .background(
                        Brush.verticalGradient(
                            listOf(
                                Color(0xFF331418),
                                DanoSurface
                            )
                        )
                    )
                    .border(1.5.dp, DanishRed.copy(alpha = 0.55f), RoundedCornerShape(22.dp))
                    .padding(20.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier.size(92.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Canvas(modifier = Modifier.size(92.dp)) {
                            drawCircle(
                                brush = Brush.radialGradient(
                                    colors = listOf(
                                        DanoGold.copy(alpha = 0.55f * intensity * flamePulse),
                                        DanishRed.copy(alpha = 0.35f * intensity),
                                        Color.Transparent
                                    ),
                                    center = Offset(size.width / 2f, size.height / 2f),
                                    radius = size.minDimension * 0.52f * flamePulse
                                ),
                                radius = size.minDimension * 0.52f * flamePulse,
                                center = Offset(size.width / 2f, size.height / 2f)
                            )
                        }
                        Icon(
                            imageVector = Icons.Filled.LocalFireDepartment,
                            contentDescription = null,
                            tint = if (progress.streakDays >= 7) DanoGold else DanishRed,
                            modifier = Modifier.size((52f * flamePulse).dp)
                        )
                    }
                    Text(
                        text = DanoStrings.formatNumber(progress.streakDays, lang),
                        style = MaterialTheme.typography.displayMedium,
                        color = DanoWhite,
                        fontWeight = FontWeight.Black
                    )
                    Text(
                        text = DanoStrings.streakDaysCounter(progress.streakDays, lang),
                        style = MaterialTheme.typography.titleMedium,
                        color = DanoGold,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // Weekly / Monthly Calendar Toggle
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(DanoSurface)
                    .border(1.dp, DanoBorder, RoundedCornerShape(14.dp))
                    .padding(4.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                listOf(
                    0 to DanoStrings.weeklyViewTab(lang),
                    1 to DanoStrings.monthlyViewTab(lang)
                ).forEach { (idx, label) ->
                    val selected = calendarMode == idx
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(10.dp))
                            .background(if (selected) DanishRed else Color.Transparent)
                            .clickable { calendarMode = idx }
                            .padding(vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelLarge,
                            color = if (selected) DanoWhite else DanoTextSecondary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // Calendar Content
            TactileCard {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    if (calendarMode == 0) {
                        WeeklyStreakRow(progress = progress, lang = lang)
                    } else {
                        MonthlyStreakGrid(progress = progress, lang = lang)
                    }

                    // Color Legend
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        LegendDot(color = DanishRed, label = DanoStrings.legendPracticed(lang))
                        LegendDot(color = DanoSky, label = DanoStrings.legendFrozen(lang))
                        LegendDot(color = DanoBorder, label = DanoStrings.legendMissed(lang))
                    }
                }
            }

            // Streak Freeze Shield Card (Up to 2 icy shields)
            TactileCard(accentColor = DanoSky, selected = progress.streakFreezes > 0) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(DanoSky.copy(alpha = 0.2f))
                                    .border(1.2.dp, DanoSky, RoundedCornerShape(14.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Filled.AcUnit, contentDescription = null, tint = DanoSky, modifier = Modifier.size(24.dp))
                            }
                            Column {
                                Text(
                                    text = DanoStrings.streakFreezeTitle(lang),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = DanoWhite,
                                    fontWeight = FontWeight.ExtraBold
                                )
                                Text(
                                    text = DanoStrings.streakFreezeOwned(progress.streakFreezes, lang),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = DanoSky,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        // Visual shield slots (2 slots)
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            repeat(2) { slot ->
                                val filled = slot < progress.streakFreezes
                                Box(
                                    modifier = Modifier
                                        .size(26.dp)
                                        .clip(CircleShape)
                                        .background(if (filled) DanoSky else DanoSurfaceElevated)
                                        .border(1.dp, if (filled) DanoWhite else DanoBorder, CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        Icons.Filled.AcUnit,
                                        contentDescription = null,
                                        tint = if (filled) DanoBg else DanoTextMuted,
                                        modifier = Modifier.size(14.dp)
                                    )
                                }
                            }
                        }
                    }

                    Text(
                        text = DanoStrings.streakFreezeDesc(lang),
                        style = MaterialTheme.typography.bodySmall,
                        color = DanoTextSecondary
                    )

                    val canBuy = progress.streakFreezes < 2 && progress.rubies >= 60
                    TactileButton(
                        text = if (progress.streakFreezes >= 2) {
                            DanoStrings.shopOwnedFull(lang)
                        } else if (progress.rubies < 60) {
                            "${DanoStrings.notEnoughRubies(lang)} (💎 ${DanoStrings.formatNumber(60, lang)})"
                        } else {
                            "${DanoStrings.shopBuyLabel(60, lang)} 💎"
                        },
                        enabled = canBuy,
                        containerColor = DanoSky,
                        shadowColor = DanoSkyDark,
                        contentColor = DanoBg,
                        onClick = onBuyStreakFreeze,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("buy_streak_freeze_hub_btn")
                    )
                }
            }

            // Streak Goals (7, 14, 30, 100 days)
            Text(
                text = DanoStrings.streakGoalsTitle(lang),
                style = MaterialTheme.typography.titleMedium,
                color = DanoWhite,
                fontWeight = FontWeight.ExtraBold
            )

            StoriesRoleplayData.streakGoals.forEach { goal ->
                val reached = progress.streakDays >= goal.targetDays
                val claimed = progress.claimedStreakGoals.contains(goal.targetDays)
                val ratio = (progress.streakDays.toFloat() / goal.targetDays.toFloat()).coerceIn(0f, 1f)

                TactileCard(
                    selected = reached && !claimed,
                    accentColor = DanoGold
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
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
                                Text(text = goal.emoji, style = MaterialTheme.typography.headlineSmall)
                                Column {
                                    Text(
                                        text = if (lang == AppLanguage.FA) goal.titleFa else goal.titleDa,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = DanoWhite,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = "${DanoStrings.formatNumber(progress.streakDays.coerceAtMost(goal.targetDays), lang)} / ${DanoStrings.daysUnit(goal.targetDays, lang)}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = DanoTextSecondary
                                    )
                                }
                            }
                            Text(
                                text = "+${DanoStrings.formatNumber(goal.rubyReward, lang)} 💎",
                                style = MaterialTheme.typography.labelLarge,
                                color = DanoGold,
                                fontWeight = FontWeight.Black
                            )
                        }

                        GlossyProgressBar(
                            progress = ratio.coerceAtLeast(0.05f),
                            height = 10.dp,
                            fillBrush = Brush.horizontalGradient(listOf(DanoGold, DanishRed))
                        )

                        if (reached && !claimed) {
                            TactileButton(
                                text = DanoStrings.claimReward(lang),
                                containerColor = DanoGold,
                                shadowColor = DanoGoldDark,
                                contentColor = DanoBg,
                                onClick = { onClaimStreakGoal(goal.targetDays) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("claim_streak_goal_${goal.targetDays}")
                            )
                        } else if (claimed) {
                            Text(
                                text = "✓ ${DanoStrings.claimedLabel(lang)}",
                                style = MaterialTheme.typography.labelMedium,
                                color = DanoGreen,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun WeeklyStreakRow(
    progress: UserProgress,
    lang: AppLanguage
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        for (i in 6 downTo 0) {
            val dateKey = DanoViewModel.offsetDateKey(-i)
            val cal = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, -i) }
            val dow = (cal.get(Calendar.DAY_OF_WEEK) + 5) % 7
            val practiced = progress.streakHistoryDates.contains(dateKey)
            val frozen = !practiced && progress.frozenDates.contains(dateKey)

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = DanoStrings.weekdayShort(dow, lang),
                    style = MaterialTheme.typography.labelMedium,
                    color = if (i == 0) DanoWhite else DanoTextSecondary,
                    fontWeight = if (i == 0) FontWeight.ExtraBold else FontWeight.Medium
                )
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(
                            when {
                                practiced -> DanishRed
                                frozen -> DanoSky
                                else -> DanoBg
                            }
                        )
                        .border(
                            width = if (i == 0) 2.dp else 1.2.dp,
                            color = when {
                                practiced -> DanoGold
                                frozen -> DanoWhite
                                i == 0 -> DanishRed
                                else -> DanoBorder
                            },
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    when {
                        practiced -> Icon(Icons.Filled.LocalFireDepartment, contentDescription = null, tint = DanoWhite, modifier = Modifier.size(20.dp))
                        frozen -> Icon(Icons.Filled.AcUnit, contentDescription = null, tint = DanoBg, modifier = Modifier.size(18.dp))
                        else -> Text(
                            text = DanoStrings.formatNumber(cal.get(Calendar.DAY_OF_MONTH), lang),
                            style = MaterialTheme.typography.labelSmall,
                            color = DanoTextMuted
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun MonthlyStreakGrid(
    progress: UserProgress,
    lang: AppLanguage
) {
    val sdf = remember { SimpleDateFormat("yyyy-MM-dd", Locale.US) }
    val todayCal = remember { Calendar.getInstance() }
    val daysInMonth = todayCal.getActualMaximum(Calendar.DAY_OF_MONTH)
    val todayDay = todayCal.get(Calendar.DAY_OF_MONTH)
    val baseYear = todayCal.get(Calendar.YEAR)
    val baseMonth = todayCal.get(Calendar.MONTH)

    val weeks = (1..daysInMonth).chunked(7)
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        weeks.forEach { weekDays ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                weekDays.forEach { dayNum ->
                    val cal = Calendar.getInstance().apply { set(baseYear, baseMonth, dayNum) }
                    val key = sdf.format(cal.time)
                    val practiced = progress.streakHistoryDates.contains(key)
                    val frozen = !practiced && progress.frozenDates.contains(key)
                    val isFuture = dayNum > todayDay

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(34.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(
                                when {
                                    practiced -> DanishRed
                                    frozen -> DanoSky
                                    isFuture -> DanoBg.copy(alpha = 0.4f)
                                    else -> DanoSurfaceElevated
                                }
                            )
                            .border(
                                width = if (dayNum == todayDay) 1.6.dp else 1.dp,
                                color = if (dayNum == todayDay) DanoGold else DanoBorder,
                                shape = RoundedCornerShape(10.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        if (practiced) {
                            Icon(Icons.Filled.Check, contentDescription = null, tint = DanoWhite, modifier = Modifier.size(16.dp))
                        } else if (frozen) {
                            Icon(Icons.Filled.AcUnit, contentDescription = null, tint = DanoBg, modifier = Modifier.size(15.dp))
                        } else {
                            Text(
                                text = DanoStrings.formatNumber(dayNum, lang),
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isFuture) DanoTextMuted.copy(alpha = 0.45f) else DanoTextSecondary,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
                repeat(7 - weekDays.size) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun LegendDot(color: Color, label: String) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(5.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .clip(CircleShape)
                .background(color)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = DanoTextSecondary
        )
    }
}
