package com.example

import android.graphics.Color as AndroidColor
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Mic
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.i18n.DanoStrings
import com.example.model.AppLanguage
import com.example.model.DailyGoalOption
import com.example.model.HugoMood
import com.example.model.MainTab
import com.example.ui.components.DanoSoundTrigger
import com.example.ui.components.HugoMascot
import com.example.ui.components.LocalDanoSound
import com.example.ui.components.LocalHugoAccessory
import com.example.ui.components.RubyShopDialog
import com.example.ui.components.StreakHubDialog
import com.example.ui.screens.ExerciseScreen
import com.example.ui.screens.InteractiveStoryScreen
import com.example.ui.screens.LearningPathScreen
import com.example.ui.screens.OnboardingScreen
import com.example.ui.screens.PracticeScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.RoleplayConversationScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.TimedChallengeScreen
import com.example.ui.theme.DanishRed
import com.example.ui.theme.DanishRedSoft
import com.example.ui.theme.DanoBg
import com.example.ui.theme.DanoBorder
import com.example.ui.theme.DanoSurface
import com.example.ui.theme.DanoTextMuted
import com.example.ui.theme.DanoTheme
import com.example.ui.theme.DanoWhite
import com.example.viewmodel.DanoViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT)
        )
        setContent {
            val viewModel: DanoViewModel = viewModel()
            DanoAppRoot(viewModel = viewModel)
        }
    }
}

private data class TabMeta(
    val tab: MainTab,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val tag: String
)

@Composable
private fun DanoAppRoot(viewModel: DanoViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val speechState by viewModel.speechState.collectAsStateWithLifecycle()
    val lexiconEntries by viewModel.lexiconEntries.collectAsStateWithLifecycle()
    val lexiconLoaded by viewModel.lexiconLoaded.collectAsStateWithLifecycle()
    val language = uiState.settings.language

    DanoTheme(language = language) {
        CompositionLocalProvider(
            LocalDanoSound provides DanoSoundTrigger { viewModel.audioService.playTap() },
            LocalHugoAccessory provides uiState.progress.equippedHugoAccessory
        ) {
            when {
                !uiState.isLoaded -> {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(DanoBg),
                        contentAlignment = Alignment.Center
                    ) {
                        HugoMascot(size = 140.dp, mood = HugoMood.IDLE)
                    }
                }

                !uiState.progress.onboardingCompleted -> {
                    OnboardingScreen(
                        language = language,
                        onToggleLanguage = { viewModel.toggleLanguage() },
                        onPlayTap = { viewModel.audioService.playTap() },
                        onComplete = { goal, level, daily ->
                            viewModel.completeOnboarding(goal, level, daily)
                        }
                    )
                }

                uiState.activeSession != null -> {
                    ExerciseScreen(
                        session = uiState.activeSession!!,
                        hearts = uiState.progress.hearts,
                        streakDays = uiState.progress.streakDays,
                        streakHistoryDates = uiState.progress.streakHistoryDates,
                        language = language,
                        speechState = speechState,
                        showHeartsRefillDialog = uiState.showHeartsRefillDialog,
                        onSpeakWord = { text, isDanish, slow ->
                            viewModel.audioService.speakWord(text, isDanish, slow)
                        },
                        onPlayCombo = { viewModel.audioService.playCombo() },
                        onStartListening = { expected ->
                            viewModel.speechService.startListening(expected)
                        },
                        onStopListening = { viewModel.speechService.stopListening() },
                        onResetSpeech = { viewModel.speechService.resetState() },
                        onRecordCorrect = { wordId, isPron ->
                            viewModel.recordCorrectAnswer(wordId, isPron)
                        },
                        onRecordWrong = { wordId -> viewModel.recordWrongAnswer(wordId) },
                        onAdvance = { viewModel.advanceExercise() },
                        onStartQuickRefill = { viewModel.startQuickHeartRefill() },
                        onDismissHeartsRefill = { viewModel.dismissHeartsRefillDialog() },
                        onCloseSession = { viewModel.closeSession() }
                    )
                }

                uiState.activeTimedChallengeWorldId != null -> {
                    TimedChallengeScreen(
                        worldId = uiState.activeTimedChallengeWorldId!!,
                        timeBoosterCount = uiState.progress.timeBoosterCount,
                        language = language,
                        onSpeakWord = { text, isDanish ->
                            viewModel.audioService.speakWord(text, isDanish, false)
                        },
                        onPlayCorrect = { viewModel.audioService.playCorrect() },
                        onPlayWrong = { viewModel.audioService.playWrong() },
                        onUseTimeBooster = { viewModel.consumeTimeBooster() },
                        onFinishChallenge = { matches -> viewModel.completeTimedChallenge(matches) },
                        onClose = { viewModel.closeTimedChallenge() }
                    )
                }

                uiState.activeStory != null -> {
                    InteractiveStoryScreen(
                        story = uiState.activeStory!!,
                        language = language,
                        onSpeakDanish = { text, slow -> viewModel.audioService.speakWord(text, true, slow) },
                        onPlayCorrect = { viewModel.audioService.playCorrect() },
                        onPlayWrong = { viewModel.audioService.playWrong() },
                        onCompleteStory = { viewModel.completeStory(it) },
                        onClose = { viewModel.closeStory() }
                    )
                }

                uiState.activeRoleplay != null -> {
                    RoleplayConversationScreen(
                        scenario = uiState.activeRoleplay!!,
                        language = language,
                        onSpeakDanish = { text, slow -> viewModel.audioService.speakWord(text, true, slow) },
                        onPlayCorrect = { viewModel.audioService.playCorrect() },
                        onPlayWrong = { viewModel.audioService.playWrong() },
                        onCompleteRoleplay = { viewModel.completeRoleplay(it) },
                        onClose = { viewModel.closeRoleplay() }
                    )
                }

                else -> {
                    BackHandler(enabled = uiState.selectedTab != MainTab.HOME) {
                        viewModel.selectTab(MainTab.HOME)
                    }

                    val tabs = remember {
                        listOf(
                            TabMeta(MainTab.HOME, Icons.Filled.Home, Icons.Outlined.Home, "nav_home"),
                            TabMeta(MainTab.PRACTICE, Icons.Filled.Mic, Icons.Outlined.Mic, "nav_practice"),
                            TabMeta(MainTab.PROFILE, Icons.Filled.Person, Icons.Outlined.Person, "nav_profile"),
                            TabMeta(MainTab.SETTINGS, Icons.Filled.Settings, Icons.Outlined.Settings, "nav_settings")
                        )
                    }

                    BoxWithConstraints(modifier = Modifier.fillMaxSize().background(DanoBg)) {
                        val useRail = maxWidth >= 700.dp

                        val tabContent: @Composable (Modifier) -> Unit = { contentMod ->
                            Box(modifier = contentMod.fillMaxSize()) {
                                when (uiState.selectedTab) {
                                    MainTab.HOME -> LearningPathScreen(
                                        progress = uiState.progress,
                                        language = language,
                                        selectedWorldId = uiState.selectedWorldId,
                                        guidebookChapter = uiState.guidebookChapter,
                                        showHeartsRefillDialog = uiState.showHeartsRefillDialog,
                                        pendingWorldCelebrationId = uiState.pendingWorldCelebrationId,
                                        onSelectWorld = { viewModel.selectWorld(it) },
                                        onOpenStreakHub = { viewModel.openStreakHub() },
                                        onOpenRubyShop = { viewModel.openRubyShop() },
                                        onLessonClick = { viewModel.startLesson(it) },
                                        onStartLegendaryLesson = { viewModel.startLegendaryLesson(it) },
                                        onStartGoalFocusPractice = { viewModel.startGoalFocusPractice() },
                                        onOpenTimedChallenge = { viewModel.openTimedChallenge(it) },
                                        onLockedLessonClick = { viewModel.audioService.playWrong() },
                                        onOpenGuidebook = { viewModel.openGuidebook(it) },
                                        onCloseGuidebook = { viewModel.closeGuidebook() },
                                        onOpenHeartsRefill = {
                                            if (uiState.progress.hearts < 5) {
                                                viewModel.startQuickHeartRefill()
                                            } else {
                                                viewModel.openRubyShop()
                                            }
                                        },
                                        onDismissHeartsRefill = { viewModel.dismissHeartsRefillDialog() },
                                        onStartQuickRefill = { viewModel.startQuickHeartRefill() },
                                        onDismissWorldCelebration = { enter ->
                                            viewModel.dismissWorldCelebration(enter)
                                        },
                                        onSpeakDanish = { viewModel.audioService.speakDanish(it) },
                                        onSpeakPersian = { viewModel.audioService.speakPersian(it) }
                                    )

                                    MainTab.PRACTICE -> PracticeScreen(
                                        progress = uiState.progress,
                                        language = language,
                                        speechState = speechState,
                                        lexiconEntries = lexiconEntries,
                                        lexiconLoaded = lexiconLoaded,
                                        onSpeakWord = { text, isDanish, slow ->
                                            viewModel.audioService.speakWord(text, isDanish, slow)
                                        },
                                        onStartListening = { expected ->
                                            viewModel.speechService.startListening(expected)
                                        },
                                        onStopListening = { viewModel.speechService.stopListening() },
                                        onResetSpeech = { viewModel.speechService.resetState() },
                                        onRecordPronunciationPass = {
                                            viewModel.recordCorrectAnswer(null, isPronunciation = true)
                                        },
                                        onStartMistakeReview = { viewModel.startMistakeReview() },
                                        onStartDictionaryMatch = { viewModel.startDictionaryMatch() },
                                        onStartListeningPractice = { viewModel.startListeningPractice() },
                                        onOpenStory = { viewModel.openStory(it) },
                                        onOpenRoleplay = { viewModel.openRoleplay(it) }
                                    )

                                    MainTab.PROFILE -> ProfileScreen(
                                        progress = uiState.progress,
                                        language = language,
                                        onUpdatePlan = { g, lvl, d -> viewModel.updateStudyPlan(g, lvl, d) },
                                        onClaimDailyQuest = { viewModel.claimDailyQuest(it) },
                                        onClaimMonthlyBadge = { viewModel.claimMonthlyBadge() },
                                        onOpenStreakHub = { viewModel.openStreakHub() },
                                        onOpenRubyShop = { viewModel.openRubyShop() }
                                    )

                                    MainTab.SETTINGS -> SettingsScreen(
                                        settings = uiState.settings,
                                        progress = uiState.progress,
                                        onSetLanguage = { viewModel.setLanguage(it) },
                                        onSetSoundEffects = { viewModel.setSoundEffectsEnabled(it) },
                                        onSetWordTts = { viewModel.setWordTtsEnabled(it) },
                                        onSetMicExercises = { viewModel.setMicExercisesEnabled(it) },
                                        onUpdateLevel = { lvl ->
                                            viewModel.updateStudyPlan(
                                                uiState.progress.goal,
                                                lvl,
                                                DailyGoalOption.fromMinutes(uiState.progress.dailyMinutes)
                                            )
                                        },
                                        onUpdateDailyOption = { d ->
                                            viewModel.updateStudyPlan(uiState.progress.goal, uiState.progress.level, d)
                                        },
                                        onUpdateGoal = { g ->
                                            viewModel.updateStudyPlan(
                                                g,
                                                uiState.progress.level,
                                                DailyGoalOption.fromMinutes(uiState.progress.dailyMinutes)
                                            )
                                        },
                                        onResetProgress = { viewModel.resetAllProgress() }
                                    )
                                }
                            }
                        }

                        if (useRail) {
                            Row(modifier = Modifier.fillMaxSize()) {
                                NavigationRail(
                                    containerColor = DanoSurface,
                                    modifier = Modifier
                                        .fillMaxHeight()
                                        .border(1.dp, DanoBorder)
                                ) {
                                    tabs.forEach { item ->
                                        val selected = uiState.selectedTab == item.tab
                                        val label = tabLabel(item.tab, language)
                                        NavigationRailItem(
                                            selected = selected,
                                            onClick = { viewModel.selectTab(item.tab) },
                                            icon = {
                                                Icon(
                                                    imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                                    contentDescription = label
                                                )
                                            },
                                            label = { Text(label, style = MaterialTheme.typography.labelSmall) },
                                            colors = NavigationRailItemDefaults.colors(
                                                selectedIconColor = DanishRed,
                                                selectedTextColor = DanoWhite,
                                                indicatorColor = DanishRedSoft,
                                                unselectedIconColor = DanoTextMuted,
                                                unselectedTextColor = DanoTextMuted
                                            ),
                                            modifier = Modifier.testTag(item.tag)
                                        )
                                    }
                                }
                                Scaffold(
                                    containerColor = DanoBg,
                                    contentWindowInsets = WindowInsets(0, 0, 0, 0)
                                ) { inner ->
                                    tabContent(Modifier.padding(inner))
                                }
                            }
                        } else {
                            Scaffold(
                                containerColor = DanoBg,
                                contentWindowInsets = WindowInsets(0, 0, 0, 0),
                                bottomBar = {
                                    NavigationBar(
                                        containerColor = DanoSurface,
                                        tonalElevation = 0.dp,
                                        windowInsets = WindowInsets.navigationBars,
                                        modifier = Modifier.border(1.dp, DanoBorder)
                                    ) {
                                        tabs.forEach { item ->
                                            val selected = uiState.selectedTab == item.tab
                                            val label = tabLabel(item.tab, language)
                                            NavigationBarItem(
                                                selected = selected,
                                                onClick = { viewModel.selectTab(item.tab) },
                                                icon = {
                                                    Icon(
                                                        imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                                        contentDescription = label
                                                    )
                                                },
                                                label = {
                                                    Text(
                                                        text = label,
                                                        style = MaterialTheme.typography.labelSmall,
                                                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                                        maxLines = 1
                                                    )
                                                },
                                                colors = NavigationBarItemDefaults.colors(
                                                    selectedIconColor = DanishRed,
                                                    selectedTextColor = DanoWhite,
                                                    indicatorColor = DanishRedSoft,
                                                    unselectedIconColor = DanoTextMuted,
                                                    unselectedTextColor = DanoTextMuted
                                                ),
                                                modifier = Modifier.testTag(item.tag)
                                            )
                                        }
                                    }
                                }
                            ) { innerPadding ->
                                tabContent(Modifier.padding(innerPadding))
                            }
                        }

                        // Global Streak Hub & Ruby Shop Modals
                        if (uiState.showStreakHub) {
                            StreakHubDialog(
                                progress = uiState.progress,
                                lang = language,
                                onBuyStreakFreeze = { viewModel.buyStreakFreeze() },
                                onClaimStreakGoal = { viewModel.claimStreakGoal(it) },
                                onDismiss = { viewModel.closeStreakHub() }
                            )
                        }

                        if (uiState.showRubyShop) {
                            RubyShopDialog(
                                progress = uiState.progress,
                                lang = language,
                                onBuyStreakFreeze = { viewModel.buyStreakFreeze() },
                                onBuyHeartRefill = { viewModel.buyHeartRefill() },
                                onBuyTimeBooster = { viewModel.buyTimeBooster() },
                                onBuyOrToggleAccessory = { id, price -> viewModel.buyOrToggleAccessory(id, price) },
                                onDismiss = { viewModel.closeRubyShop() }
                            )
                        }
                    }
                }
            }
        }
    }
}

private fun tabLabel(tab: MainTab, lang: AppLanguage): String = when (tab) {
    MainTab.HOME -> DanoStrings.tabHome(lang)
    MainTab.PRACTICE -> DanoStrings.tabPractice(lang)
    MainTab.PROFILE -> DanoStrings.tabProfile(lang)
    MainTab.SETTINGS -> DanoStrings.tabSettings(lang)
}
