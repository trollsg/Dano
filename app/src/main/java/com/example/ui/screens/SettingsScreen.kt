package com.example.ui.screens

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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DeleteForever
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.i18n.DanoStrings
import com.example.model.AppLanguage
import com.example.model.CurrentLevel
import com.example.model.DailyGoalOption
import com.example.model.LearningGoal
import com.example.model.UserProgress
import com.example.model.UserSettings
import com.example.ui.components.DanishFlagBadge
import com.example.ui.components.IranFlagBadge
import com.example.ui.components.TactileButton
import com.example.ui.components.TactileCard
import com.example.ui.theme.DanishRed
import com.example.ui.theme.DanishRedSoft
import com.example.ui.theme.DanoBg
import com.example.ui.theme.DanoBorder
import com.example.ui.theme.DanoError
import com.example.ui.theme.DanoErrorDark
import com.example.ui.theme.DanoGold
import com.example.ui.theme.DanoSurface
import com.example.ui.theme.DanoTextMuted
import com.example.ui.theme.DanoTextSecondary
import com.example.ui.theme.DanoWhite

@Composable
fun SettingsScreen(
    settings: UserSettings,
    progress: UserProgress,
    onSetLanguage: (AppLanguage) -> Unit,
    onSetSoundEffects: (Boolean) -> Unit,
    onSetWordTts: (Boolean) -> Unit,
    onSetMicExercises: (Boolean) -> Unit,
    onUpdateLevel: (CurrentLevel) -> Unit,
    onUpdateDailyOption: (DailyGoalOption) -> Unit,
    onUpdateGoal: (LearningGoal) -> Unit,
    onResetProgress: () -> Unit
) {
    val language = settings.language
    var resetDialogStep by remember { mutableIntStateOf(0) } // 0=hidden, 1=step1, 2=step2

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
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = DanoStrings.settingsTitle(language),
                style = MaterialTheme.typography.headlineMedium,
                color = DanoWhite,
                fontWeight = FontWeight.ExtraBold
            )

            // 1. Instant UI Language Switcher (FA RTL <-> DA LTR)
            TactileCard(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(Icons.Filled.Language, contentDescription = null, tint = DanishRed)
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = DanoStrings.uiLanguageTitle(language),
                                style = MaterialTheme.typography.titleMedium,
                                color = DanoWhite,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = DanoStrings.uiLanguageDesc(language),
                                style = MaterialTheme.typography.bodySmall,
                                color = DanoTextSecondary
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        LanguageOptionButton(
                            label = DanoStrings.langPersianLabel(),
                            selected = language == AppLanguage.FA,
                            flag = { IranFlagBadge(size = 22.dp) },
                            onClick = { onSetLanguage(AppLanguage.FA) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("settings_lang_fa")
                        )
                        LanguageOptionButton(
                            label = DanoStrings.langDanishLabel(),
                            selected = language == AppLanguage.DA,
                            flag = { DanishFlagBadge(size = 22.dp) },
                            onClick = { onSetLanguage(AppLanguage.DA) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("settings_lang_da")
                        )
                    }
                }
            }

            // 2. Audio & Microphone Toggles
            TactileCard(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    SettingToggleRow(
                        icon = Icons.Filled.MusicNote,
                        title = DanoStrings.soundEffectsTitle(language),
                        subtitle = DanoStrings.soundEffectsDesc(language),
                        checked = settings.soundEffectsEnabled,
                        onCheckedChange = onSetSoundEffects,
                        tag = "toggle_sound_fx"
                    )
                    SettingToggleRow(
                        icon = Icons.Filled.RecordVoiceOver,
                        title = DanoStrings.wordTtsTitle(language),
                        subtitle = DanoStrings.wordTtsDesc(language),
                        checked = settings.wordTtsEnabled,
                        onCheckedChange = onSetWordTts,
                        tag = "toggle_word_tts"
                    )
                    SettingToggleRow(
                        icon = Icons.Filled.Mic,
                        title = DanoStrings.micToggleTitle(language),
                        subtitle = DanoStrings.micToggleDesc(language),
                        checked = settings.micExercisesEnabled,
                        onCheckedChange = onSetMicExercises,
                        tag = "toggle_mic_exercises"
                    )
                }
            }

            // 3. Daily Study Time & Learning Goal Quick Settings
            TactileCard(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = DanoStrings.studyPlanSectionTitle(language),
                        style = MaterialTheme.typography.titleMedium,
                        color = DanoWhite,
                        fontWeight = FontWeight.Bold
                    )

                    // Real Danish Level & Placement Selector
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        CurrentLevel.entries.forEach { lvl ->
                            val isSelected = progress.level == lvl
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(if (isSelected) DanishRedSoft else DanoBg)
                                    .border(
                                        width = if (isSelected) 1.5.dp else 1.dp,
                                        color = if (isSelected) DanishRed else DanoBorder,
                                        shape = RoundedCornerShape(12.dp)
                                    )
                                    .clickable { onUpdateLevel(lvl) }
                                    .padding(horizontal = 12.dp, vertical = 10.dp)
                                    .testTag("settings_level_${lvl.id}"),
                                verticalArrangement = Arrangement.spacedBy(2.dp)
                            ) {
                                Text(
                                    text = DanoStrings.levelLabel(lvl, language),
                                    style = MaterialTheme.typography.titleSmall,
                                    color = DanoWhite,
                                    fontWeight = FontWeight.ExtraBold
                                )
                                Text(
                                    text = DanoStrings.levelPlacementSummary(lvl, language),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isSelected) DanoGold else DanoTextSecondary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    // Daily time selector
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        DailyGoalOption.entries.forEach { opt ->
                            val isSelected = progress.dailyMinutes == opt.minutes
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(if (isSelected) DanishRedSoft else DanoBg)
                                    .border(
                                        width = if (isSelected) 1.5.dp else 1.dp,
                                        color = if (isSelected) DanishRed else DanoBorder,
                                        shape = RoundedCornerShape(12.dp)
                                    )
                                    .clickable { onUpdateDailyOption(opt) }
                                    .padding(vertical = 10.dp, horizontal = 4.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = DanoStrings.formatNumber(opt.minutes, language),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = if (isSelected) DanoWhite else DanoTextSecondary,
                                    fontWeight = FontWeight.ExtraBold
                                )
                                Text(
                                    text = DanoStrings.pick(language, "دقیقه", "min"),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isSelected) DanoGold else DanoTextMuted
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    // Learning Goal compact selector
                    LearningGoal.entries.chunked(2).forEach { pair ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            pair.forEach { g ->
                                val selected = progress.goal == g
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(if (selected) DanishRedSoft else DanoBg)
                                        .border(1.dp, if (selected) DanishRed else DanoBorder, RoundedCornerShape(12.dp))
                                        .clickable { onUpdateGoal(g) }
                                        .padding(horizontal = 10.dp, vertical = 10.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = DanoStrings.goalLabel(g, language),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (selected) DanoWhite else DanoTextSecondary,
                                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 4. Two-Step Reset Progress Button
            TactileButton(
                text = DanoStrings.resetProgressButton(language),
                onClick = { resetDialogStep = 1 },
                containerColor = DanoError,
                shadowColor = DanoErrorDark,
                leadingIcon = {
                    Icon(Icons.Filled.DeleteForever, contentDescription = null, tint = DanoWhite)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("settings_reset_btn")
            )

            Spacer(modifier = Modifier.height(18.dp))

            // 5. Mandatory Exact Subtle Footer Signature (verbatim, centered, #64748B / 0.45 alpha)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp, bottom = 24.dp)
                    .alpha(0.45f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = DanoStrings.FOOTER_SIGNATURE_LINE_1,
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp),
                    color = DanoTextMuted,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = DanoStrings.FOOTER_SIGNATURE_LINE_2,
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                    color = DanoTextMuted,
                    textAlign = TextAlign.Center
                )
            }
        }

        // Two-Step Reset Confirmation Dialogs
        if (resetDialogStep == 1) {
            AlertDialog(
                onDismissRequest = { resetDialogStep = 0 },
                containerColor = DanoSurface,
                titleContentColor = DanoWhite,
                textContentColor = DanoTextSecondary,
                title = { Text(DanoStrings.resetStep1Title(language), fontWeight = FontWeight.Bold) },
                text = { Text(DanoStrings.resetStep1Body(language)) },
                confirmButton = {
                    TextButton(onClick = { resetDialogStep = 2 }) {
                        Text(DanoStrings.confirmResetStep1(language), color = DanoError, fontWeight = FontWeight.Bold)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { resetDialogStep = 0 }) {
                        Text(DanoStrings.cancelLabel(language), color = DanoWhite)
                    }
                }
            )
        } else if (resetDialogStep == 2) {
            AlertDialog(
                onDismissRequest = { resetDialogStep = 0 },
                containerColor = DanoSurface,
                titleContentColor = DanoError,
                textContentColor = DanoTextSecondary,
                title = { Text(DanoStrings.resetStep2Title(language), fontWeight = FontWeight.ExtraBold) },
                text = { Text(DanoStrings.resetStep2Body(language)) },
                confirmButton = {
                    TextButton(onClick = {
                        resetDialogStep = 0
                        onResetProgress()
                    }) {
                        Text(DanoStrings.confirmResetStep2(language), color = DanoError, fontWeight = FontWeight.ExtraBold)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { resetDialogStep = 0 }) {
                        Text(DanoStrings.cancelLabel(language), color = DanoWhite)
                    }
                }
            )
        }
    }
}

@Composable
private fun LanguageOptionButton(
    label: String,
    selected: Boolean,
    flag: @Composable () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(if (selected) DanishRedSoft else DanoBg)
            .border(
                width = if (selected) 1.8.dp else 1.dp,
                color = if (selected) DanishRed else DanoBorder,
                shape = RoundedCornerShape(14.dp)
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        flag()
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = if (selected) DanoWhite else DanoTextSecondary,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun SettingToggleRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    tag: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Icon(icon, contentDescription = null, tint = DanishRed)
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = DanoWhite,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = DanoTextSecondary
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = DanoWhite,
                checkedTrackColor = DanishRed,
                uncheckedThumbColor = DanoTextMuted,
                uncheckedTrackColor = DanoBg,
                uncheckedBorderColor = DanoBorder
            ),
            modifier = Modifier.testTag(tag)
        )
    }
}
