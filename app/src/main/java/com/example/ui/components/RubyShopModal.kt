package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.StoriesRoleplayData
import com.example.i18n.DanoStrings
import com.example.model.AppLanguage
import com.example.model.HugoMood
import com.example.model.UserProgress
import com.example.ui.theme.DanishRed
import com.example.ui.theme.DanishRedDark
import com.example.ui.theme.DanoBg
import com.example.ui.theme.DanoBorder
import com.example.ui.theme.DanoGold
import com.example.ui.theme.DanoGoldDark
import com.example.ui.theme.DanoGreen
import com.example.ui.theme.DanoGreenDark
import com.example.ui.theme.DanoSky
import com.example.ui.theme.DanoSkyDark
import com.example.ui.theme.DanoSurface
import com.example.ui.theme.DanoTextSecondary
import com.example.ui.theme.DanoViolet
import com.example.ui.theme.DanoWhite

@Composable
fun RubyShopDialog(
    progress: UserProgress,
    lang: AppLanguage,
    onBuyStreakFreeze: () -> Unit,
    onBuyHeartRefill: () -> Unit,
    onBuyTimeBooster: () -> Unit,
    onBuyOrToggleAccessory: (String, Int) -> Unit,
    onDismiss: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 22.dp)
                .clip(RoundedCornerShape(26.dp))
                .background(DanoBg)
                .border(1.5.dp, DanoBorder, RoundedCornerShape(26.dp))
                .verticalScroll(rememberScrollState())
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header + Ruby balance pill
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = DanoStrings.shopTitle(lang),
                        style = MaterialTheme.typography.titleLarge,
                        color = DanoWhite,
                        fontWeight = FontWeight.Black
                    )
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(DanoSurface)
                            .border(1.2.dp, DanishRed, RoundedCornerShape(50))
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = "💎 ${DanoStrings.formatNumber(progress.rubies, lang)}",
                            style = MaterialTheme.typography.labelLarge,
                            color = DanoWhite,
                            fontWeight = FontWeight.Black
                        )
                    }
                }
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier.testTag("close_ruby_shop_btn")
                ) {
                    Icon(Icons.Filled.Close, contentDescription = DanoStrings.closeLabel(lang), tint = DanoTextSecondary)
                }
            }

            // Live Hugo Preview wearing equipped accessory
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(DanoSurface)
                    .border(1.2.dp, DanoBorder, RoundedCornerShape(20.dp))
                    .padding(vertical = 10.dp),
                contentAlignment = Alignment.Center
            ) {
                HugoMascot(
                    size = 116.dp,
                    mood = HugoMood.CHEER,
                    shopAccessoryOverride = progress.equippedHugoAccessory
                )
            }

            // Section 1: Power-ups
            Text(
                text = DanoStrings.shopPowerupsSection(lang),
                style = MaterialTheme.typography.titleMedium,
                color = DanoWhite,
                fontWeight = FontWeight.ExtraBold
            )

            ShopPowerupCard(
                icon = Icons.Filled.AcUnit,
                accent = DanoSky,
                shadow = DanoSkyDark,
                title = DanoStrings.streakFreezeTitle(lang),
                subtitle = "${DanoStrings.streakFreezeOwned(progress.streakFreezes, lang)} • ${DanoStrings.streakFreezeDesc(lang)}",
                price = 60,
                isFull = progress.streakFreezes >= 2,
                canAfford = progress.rubies >= 60,
                lang = lang,
                tag = "shop_buy_freeze",
                onClick = onBuyStreakFreeze
            )

            ShopPowerupCard(
                icon = Icons.Filled.Favorite,
                accent = DanishRed,
                shadow = DanishRedDark,
                title = DanoStrings.shopHeartRefillTitle(lang),
                subtitle = DanoStrings.shopHeartRefillDesc(lang),
                price = 40,
                isFull = progress.hearts >= 5,
                canAfford = progress.rubies >= 40,
                lang = lang,
                tag = "shop_buy_hearts",
                onClick = onBuyHeartRefill
            )

            ShopPowerupCard(
                icon = Icons.Filled.Timer,
                accent = DanoGold,
                shadow = DanoGoldDark,
                title = "${DanoStrings.shopTimeBoosterTitle(lang)} (${DanoStrings.formatNumber(progress.timeBoosterCount, lang)})",
                subtitle = DanoStrings.shopTimeBoosterDesc(lang),
                price = 50,
                isFull = false,
                canAfford = progress.rubies >= 50,
                lang = lang,
                tag = "shop_buy_time_booster",
                onClick = onBuyTimeBooster
            )

            // Section 2: Decorative Hugo Accessories
            Text(
                text = DanoStrings.shopAccessoriesSection(lang),
                style = MaterialTheme.typography.titleMedium,
                color = DanoWhite,
                fontWeight = FontWeight.ExtraBold
            )

            StoriesRoleplayData.hugoAccessories.forEach { acc ->
                val owned = progress.ownedHugoAccessories.contains(acc.id)
                val equipped = progress.equippedHugoAccessory == acc.id
                val canAfford = progress.rubies >= acc.priceRubies

                TactileCard(
                    selected = equipped,
                    accentColor = if (equipped) DanoGreen else DanoViolet
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(DanoBg)
                                .border(1.dp, DanoBorder, RoundedCornerShape(14.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = acc.emoji, style = MaterialTheme.typography.headlineSmall)
                        }
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Text(
                                text = if (lang == AppLanguage.FA) acc.titleFa else acc.titleDa,
                                style = MaterialTheme.typography.titleSmall,
                                color = DanoWhite,
                                fontWeight = FontWeight.ExtraBold
                            )
                            Text(
                                text = if (lang == AppLanguage.FA) acc.descFa else acc.descDa,
                                style = MaterialTheme.typography.bodySmall,
                                color = DanoTextSecondary
                            )
                        }
                        TactileButton(
                            text = when {
                                equipped -> DanoStrings.shopUnequipLabel(lang)
                                owned -> DanoStrings.shopEquipLabel(lang)
                                else -> "💎 ${DanoStrings.formatNumber(acc.priceRubies, lang)}"
                            },
                            enabled = owned || canAfford,
                            containerColor = when {
                                equipped -> DanoSurface
                                owned -> DanoGreen
                                else -> DanishRed
                            },
                            shadowColor = when {
                                equipped -> DanoBorder
                                owned -> DanoGreenDark
                                else -> DanishRedDark
                            },
                            contentColor = DanoWhite,
                            depth = 4.dp,
                            onClick = { onBuyOrToggleAccessory(acc.id, acc.priceRubies) },
                            modifier = Modifier.testTag("shop_acc_${acc.id}")
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ShopPowerupCard(
    icon: ImageVector,
    accent: Color,
    shadow: Color,
    title: String,
    subtitle: String,
    price: Int,
    isFull: Boolean,
    canAfford: Boolean,
    lang: AppLanguage,
    tag: String,
    onClick: () -> Unit
) {
    TactileCard(accentColor = accent) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(accent.copy(alpha = 0.2f))
                        .border(1.2.dp, accent, RoundedCornerShape(14.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, contentDescription = null, tint = accent, modifier = Modifier.size(24.dp))
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleSmall,
                        color = DanoWhite,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = DanoTextSecondary
                    )
                }
            }
            TactileButton(
                text = when {
                    isFull -> DanoStrings.shopOwnedFull(lang)
                    !canAfford -> "${DanoStrings.notEnoughRubies(lang)} (💎 ${DanoStrings.formatNumber(price, lang)})"
                    else -> "${DanoStrings.shopBuyLabel(price, lang)} 💎"
                },
                enabled = !isFull && canAfford,
                containerColor = accent,
                shadowColor = shadow,
                contentColor = if (accent == DanoGold || accent == DanoSky) DanoBg else DanoWhite,
                onClick = onClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag(tag)
            )
        }
    }
}
