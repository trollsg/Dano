package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.Icon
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.StoriesRoleplayData
import com.example.i18n.DanoStrings
import com.example.model.AppLanguage
import com.example.model.DailyQuestItem
import com.example.model.UserProgress
import com.example.ui.components.GlossyProgressBar
import com.example.ui.components.TactileButton
import com.example.ui.components.TactileCard
import com.example.ui.theme.DanishRed
import com.example.ui.theme.DanishRedDark
import com.example.ui.theme.DanishRedSoft
import com.example.ui.theme.DanoBg
import com.example.ui.theme.DanoBorder
import com.example.ui.theme.DanoError
import com.example.ui.theme.DanoGold
import com.example.ui.theme.DanoGoldDark
import com.example.ui.theme.DanoGreen
import com.example.ui.theme.DanoGreenDark
import com.example.ui.theme.DanoSky
import com.example.ui.theme.DanoSurface
import com.example.ui.theme.DanoSurfaceElevated
import com.example.ui.theme.DanoTextMuted
import com.example.ui.theme.DanoTextSecondary
import com.example.ui.theme.DanoViolet
import com.example.ui.theme.DanoWhite
import com.example.viewmodel.DanoViewModel

@Composable
fun LeaguesQuestsScreen(
    progress: UserProgress,
    language: AppLanguage,
    onClaimDailyQuest: (DailyQuestItem) -> Unit,
    onClaimMonthlyBadge: () -> Unit,
    onOpenRubyShop: () -> Unit
) {
    var selectedSubTab by remember { mutableIntStateOf(0) } // 0 = Weekly League, 1 = Daily & Monthly Quests

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DanoBg),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 620.dp)
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header + Ruby Shop Shortcut
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = DanoStrings.leagueScreenTitle(language),
                    style = MaterialTheme.typography.headlineSmall,
                    color = DanoWhite,
                    fontWeight = FontWeight.Black
                )

                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(DanoSurface)
                        .border(1.4.dp, DanishRed.copy(alpha = 0.7f), RoundedCornerShape(50))
                        .clickable { onOpenRubyShop() }
                        .padding(horizontal = 12.dp, vertical = 7.dp)
                        .testTag("league_open_shop_btn"),
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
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

            // Segmented Switcher (Weekly League vs Quests)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(DanoSurface)
                    .border(1.2.dp, DanoBorder, RoundedCornerShape(16.dp))
                    .padding(4.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                listOf(
                    0 to DanoStrings.leagueTabLabel(language),
                    1 to DanoStrings.questsTabLabel(language)
                ).forEach { (idx, label) ->
                    val active = selectedSubTab == idx
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (active) DanishRed else Color.Transparent)
                            .clickable { selectedSubTab = idx }
                            .padding(vertical = 10.dp)
                            .testTag("league_subtab_$idx"),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelLarge,
                            color = if (active) DanoWhite else DanoTextSecondary,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
            }

            if (selectedSubTab == 0) {
                WeeklyLeagueSection(progress = progress, language = language)
            } else {
                QuestsSection(
                    progress = progress,
                    language = language,
                    onClaimDailyQuest = onClaimDailyQuest,
                    onClaimMonthlyBadge = onClaimMonthlyBadge
                )
            }
        }
    }
}

@Composable
private fun WeeklyLeagueSection(
    progress: UserProgress,
    language: AppLanguage
) {
    val tierColors = listOf(
        Color(0xFFCD7F32), // Bronze
        Color(0xFFCBD5E1), // Silver
        DanoGold,          // Gold
        DanishRed,         // Ruby
        DanoSky            // Diamond
    )
    val tierEmojis = listOf("🥉", "🥈", "🥇", "💎", "👑")
    val standings = remember(progress.leagueTier, progress.weeklyXp) {
        StoriesRoleplayData.buildWeeklyLeagueStandings(progress.leagueTier, progress.weeklyXp)
    }

    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(10.dp),
        contentPadding = PaddingValues(bottom = 28.dp)
    ) {
        // Tier Showcase Strip
        item {
            TactileCard(accentColor = tierColors[progress.leagueTier], selected = true) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        for (t in 0..4) {
                            val isCurrent = t == progress.leagueTier
                            Box(
                                modifier = Modifier
                                    .size(if (isCurrent) 54.dp else 40.dp)
                                    .clip(CircleShape)
                                    .background(if (isCurrent) tierColors[t].copy(alpha = 0.25f) else DanoBg)
                                    .border(
                                        width = if (isCurrent) 2.2.dp else 1.dp,
                                        color = if (t <= progress.leagueTier) tierColors[t] else DanoBorder,
                                        shape = CircleShape
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = tierEmojis[t],
                                    style = if (isCurrent) MaterialTheme.typography.headlineSmall else MaterialTheme.typography.titleMedium
                                )
                            }
                        }
                    }

                    Text(
                        text = DanoStrings.leagueTierName(progress.leagueTier, language),
                        style = MaterialTheme.typography.headlineSmall,
                        color = tierColors[progress.leagueTier],
                        fontWeight = FontWeight.Black
                    )
                }
            }
        }

        // Promotion Zone Header
        item {
            Text(
                text = DanoStrings.promotionZoneLabel(language),
                style = MaterialTheme.typography.labelLarge,
                color = DanoGreen,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier.padding(top = 4.dp, start = 4.dp)
            )
        }

        itemsIndexed(standings) { index, comp ->
            val rank = index + 1
            if (index == 7) {
                Text(
                    text = DanoStrings.demotionZoneLabel(language),
                    style = MaterialTheme.typography.labelLarge,
                    color = DanoError,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.padding(top = 6.dp, bottom = 6.dp, start = 4.dp)
                )
            }

            val rowAccent = when {
                comp.isCurrentUser -> DanishRed
                rank <= 3 -> DanoGreen
                rank >= 8 -> DanoError
                else -> DanoBorder
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(if (comp.isCurrentUser) DanishRedSoft else DanoSurface)
                    .border(
                        width = if (comp.isCurrentUser) 2.dp else 1.dp,
                        color = if (comp.isCurrentUser) DanishRed else rowAccent.copy(alpha = 0.35f),
                        shape = RoundedCornerShape(16.dp)
                    )
                    .padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(
                            when (rank) {
                                1 -> DanoGold
                                2 -> Color(0xFFCBD5E1)
                                3 -> Color(0xFFCD7F32)
                                else -> DanoBg
                            }
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = DanoStrings.formatNumber(rank, language),
                        style = MaterialTheme.typography.labelLarge,
                        color = if (rank <= 3) DanoBg else DanoTextSecondary,
                        fontWeight = FontWeight.Black
                    )
                }

                Text(text = comp.avatarEmoji, style = MaterialTheme.typography.headlineSmall)

                Text(
                    text = if (comp.isCurrentUser) DanoStrings.youLabel(language)
                    else DanoStrings.pick(language, comp.nameFa, comp.nameDa),
                    style = MaterialTheme.typography.titleSmall,
                    color = DanoWhite,
                    fontWeight = if (comp.isCurrentUser) FontWeight.Black else FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )

                Text(
                    text = DanoStrings.pointsUnit(comp.weeklyXp, language),
                    style = MaterialTheme.typography.labelLarge,
                    color = if (comp.isCurrentUser) DanoGold else DanoTextSecondary,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }
    }
}

@Composable
private fun QuestsSection(
    progress: UserProgress,
    language: AppLanguage,
    onClaimDailyQuest: (DailyQuestItem) -> Unit,
    onClaimMonthlyBadge: () -> Unit
) {
    val quests = remember(progress.todayXp, progress.dailyLessonsDone, progress.dailyPerfectLessons, progress.dailyQuestDate) {
        DanoViewModel.buildDailyQuests(progress)
    }

    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(bottom = 28.dp)
    ) {
        // Monthly Challenge Hero Card
        item {
            val done = progress.monthlyQuestsCompleted.coerceAtMost(20)
            val canClaim = done >= 20 && !progress.monthlyBadgeClaimed

            TactileCard(accentColor = DanoViolet, selected = true) {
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
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = DanoStrings.monthlyChallengeTitle(language),
                                style = MaterialTheme.typography.titleMedium,
                                color = DanoWhite,
                                fontWeight = FontWeight.Black
                            )
                            Text(
                                text = DanoStrings.monthlyBadgeName(language),
                                style = MaterialTheme.typography.labelMedium,
                                color = DanoViolet,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .clip(CircleShape)
                                .background(DanoViolet.copy(alpha = 0.25f))
                                .border(1.5.dp, DanoViolet, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Filled.EmojiEvents, contentDescription = null, tint = DanoGold, modifier = Modifier.size(28.dp))
                        }
                    }

                    GlossyProgressBar(
                        progress = (done / 20f).coerceAtLeast(0.05f),
                        height = 14.dp,
                        fillBrush = Brush.horizontalGradient(listOf(DanoViolet, DanoSky, DanoGreen))
                    )

                    Text(
                        text = DanoStrings.monthlyChallengeProgress(done, 20, language),
                        style = MaterialTheme.typography.labelMedium,
                        color = DanoTextSecondary
                    )

                    if (canClaim) {
                        TactileButton(
                            text = "${DanoStrings.claimReward(language)} (+${DanoStrings.formatNumber(150, language)} 💎)",
                            containerColor = DanoGold,
                            shadowColor = DanoGoldDark,
                            contentColor = DanoBg,
                            onClick = onClaimMonthlyBadge,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("claim_monthly_badge_btn")
                        )
                    } else if (progress.monthlyBadgeClaimed) {
                        Text(
                            text = "✓ ${DanoStrings.claimedLabel(language)}",
                            style = MaterialTheme.typography.labelLarge,
                            color = DanoGreen,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
            }
        }

        item {
            Text(
                text = DanoStrings.dailyQuestsTitle(language),
                style = MaterialTheme.typography.titleMedium,
                color = DanoWhite,
                fontWeight = FontWeight.ExtraBold
            )
        }

        itemsIndexed(quests) { _, quest ->
            val completed = quest.current >= quest.target
            val claimed = progress.claimedDailyQuestIds.contains(quest.id)
            val ratio = (quest.current.toFloat() / quest.target.toFloat()).coerceIn(0f, 1f)

            TactileCard(
                selected = completed && !claimed,
                accentColor = if (quest.grantsXpBoost) DanoViolet else DanoGold
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(text = quest.emoji, style = MaterialTheme.typography.headlineSmall)
                            Column {
                                Text(
                                    text = DanoStrings.pick(language, quest.titleFa, quest.titleDa),
                                    style = MaterialTheme.typography.titleSmall,
                                    color = DanoWhite,
                                    fontWeight = FontWeight.ExtraBold
                                )
                                Text(
                                    text = "${DanoStrings.formatNumber(quest.current, language)} / ${DanoStrings.formatNumber(quest.target, language)}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = DanoTextSecondary
                                )
                            }
                        }

                        Column(horizontalAlignment = Alignment.End) {
                            Text(
                                text = "+${DanoStrings.formatNumber(quest.rubyReward, language)} 💎",
                                style = MaterialTheme.typography.labelLarge,
                                color = DanoGold,
                                fontWeight = FontWeight.Black
                            )
                            if (quest.grantsXpBoost) {
                                Text(
                                    text = "⚡ ۲×",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = DanoViolet,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            }
                        }
                    }

                    GlossyProgressBar(
                        progress = ratio.coerceAtLeast(0.05f),
                        height = 12.dp,
                        fillBrush = Brush.horizontalGradient(
                            if (quest.grantsXpBoost) listOf(DanoViolet, DanishRed) else listOf(DanoGold, DanishRed)
                        )
                    )

                    if (completed && !claimed) {
                        TactileButton(
                            text = DanoStrings.claimReward(language),
                            containerColor = DanoGreen,
                            shadowColor = DanoGreenDark,
                            onClick = { onClaimDailyQuest(quest) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("claim_quest_${quest.id}")
                        )
                    } else if (claimed) {
                        Text(
                            text = "✓ ${DanoStrings.claimedLabel(language)}",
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
