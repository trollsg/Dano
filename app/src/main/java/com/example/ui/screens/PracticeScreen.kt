package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.ChatBubble
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.CurriculumData
import com.example.data.LexiconEntry
import com.example.data.LexiconRepository
import com.example.data.StoriesRoleplayData
import com.example.i18n.DanoStrings
import com.example.model.AppLanguage
import com.example.model.HugoMood
import com.example.model.InteractiveStory
import com.example.model.RoleplayScenario
import com.example.model.UserProgress
import com.example.model.VocabItem
import com.example.service.SpeechUiState
import com.example.ui.components.HugoMascot
import com.example.ui.components.SpeechPracticeCard
import com.example.ui.components.TactileButton
import com.example.ui.components.TactileCard
import com.example.ui.theme.DanishRed
import com.example.ui.theme.DanishRedDark
import com.example.ui.theme.DanishRedSoft
import com.example.ui.theme.DanoBg
import com.example.ui.theme.DanoBorder
import com.example.ui.theme.DanoGold
import com.example.ui.theme.DanoGoldDark
import com.example.ui.theme.DanoGreen
import com.example.ui.theme.DanoGreenDark
import com.example.ui.theme.DanoSky
import com.example.ui.theme.DanoSkyDark
import com.example.ui.theme.DanoSurface
import com.example.ui.theme.DanoTextMuted
import com.example.ui.theme.DanoTextSecondary
import com.example.ui.theme.DanoViolet
import com.example.ui.theme.DanoWhite

/**
 * Complete 5-Section Duolingo-style Practice Hub:
 * 1. Mistakes Review
 * 2. My Dictionary (+ Search + Quick Matching Practice)
 * 3. Dedicated Listening & Speaking Studio
 * 4. Interactive Short Stories
 * 5. Conversation Roleplay Scenarios
 */
@Composable
fun PracticeScreen(
    progress: UserProgress,
    language: AppLanguage,
    speechState: SpeechUiState,
    lexiconEntries: List<LexiconEntry>,
    lexiconLoaded: Boolean,
    onSpeakWord: (String, Boolean, Boolean) -> Unit,
    onStartListening: (String) -> Unit,
    onStopListening: () -> Unit,
    onResetSpeech: () -> Unit,
    onRecordPronunciationPass: () -> Unit,
    onStartMistakeReview: () -> Unit,
    onStartDictionaryMatch: () -> Unit,
    onStartListeningPractice: () -> Unit,
    onOpenStory: (InteractiveStory) -> Unit,
    onOpenRoleplay: (RoleplayScenario) -> Unit
) {
    var selectedSubTab by remember { mutableIntStateOf(0) }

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
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Text(
                text = DanoStrings.practiceTitle(language),
                style = MaterialTheme.typography.headlineMedium,
                color = DanoWhite,
                fontWeight = FontWeight.Black
            )

            Spacer(modifier = Modifier.height(12.dp))

            // 5-Section Practice Hub Selector
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                PracticeTabChip(
                    label = DanoStrings.practiceMistakesTab(language),
                    icon = Icons.Filled.Replay,
                    selected = selectedSubTab == 0,
                    language = language,
                    badgeCount = progress.mistakeWordIds.size,
                    onClick = { onResetSpeech(); selectedSubTab = 0 },
                    modifier = Modifier.testTag("practice_tab_mistakes")
                )
                PracticeTabChip(
                    label = DanoStrings.practiceDictionaryTab(language),
                    icon = Icons.Filled.MenuBook,
                    selected = selectedSubTab == 1,
                    language = language,
                    onClick = { onResetSpeech(); selectedSubTab = 1 },
                    modifier = Modifier.testTag("practice_tab_dictionary")
                )
                PracticeTabChip(
                    label = DanoStrings.practiceAudioTab(language),
                    icon = Icons.Filled.Headphones,
                    selected = selectedSubTab == 2,
                    language = language,
                    onClick = { selectedSubTab = 2 },
                    modifier = Modifier.testTag("practice_tab_audio")
                )
                PracticeTabChip(
                    label = DanoStrings.practiceStoriesTab(language),
                    icon = Icons.Filled.AutoStories,
                    selected = selectedSubTab == 3,
                    language = language,
                    onClick = { onResetSpeech(); selectedSubTab = 3 },
                    modifier = Modifier.testTag("practice_tab_stories")
                )
                PracticeTabChip(
                    label = DanoStrings.practiceRoleplayTab(language),
                    icon = Icons.Filled.ChatBubble,
                    selected = selectedSubTab == 4,
                    language = language,
                    onClick = { onResetSpeech(); selectedSubTab = 4 },
                    modifier = Modifier.testTag("practice_tab_roleplay")
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            when (selectedSubTab) {
                0 -> MistakeBankView(
                    progress = progress,
                    language = language,
                    onSpeakDanish = { onSpeakWord(it, true, false) },
                    onSpeakPersian = { onSpeakWord(it, false, false) },
                    onStartReview = onStartMistakeReview
                )
                1 -> PersonalDictionaryView(
                    progress = progress,
                    lexiconEntries = lexiconEntries,
                    lexiconLoaded = lexiconLoaded,
                    language = language,
                    onSpeakDanish = { onSpeakWord(it, true, false) },
                    onSpeakPersian = { onSpeakWord(it, false, false) },
                    onStartQuickMatch = onStartDictionaryMatch
                )
                2 -> DedicatedListeningAndSpeakingView(
                    language = language,
                    speechState = speechState,
                    onStartListeningPractice = onStartListeningPractice,
                    onSpeakWord = onSpeakWord,
                    onStartListening = onStartListening,
                    onStopListening = onStopListening,
                    onResetSpeech = onResetSpeech,
                    onRecordPronunciationPass = onRecordPronunciationPass
                )
                3 -> StoriesListView(
                    completedIds = progress.completedStoryIds,
                    language = language,
                    onOpenStory = onOpenStory
                )
                else -> RoleplaysListView(
                    completedIds = progress.completedRoleplayIds,
                    language = language,
                    onOpenRoleplay = onOpenRoleplay
                )
            }
        }
    }
}

@Composable
private fun PracticeTabChip(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    language: AppLanguage,
    badgeCount: Int = 0,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(if (selected) DanishRed else DanoSurface)
            .border(1.2.dp, if (selected) DanishRed else DanoBorder, RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = if (selected) DanoWhite else DanoTextSecondary,
            modifier = Modifier.size(16.dp)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = if (selected) DanoWhite else DanoTextSecondary,
            fontWeight = FontWeight.ExtraBold,
            maxLines = 1
        )
        if (badgeCount > 0 && !selected) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(DanishRed)
                    .padding(horizontal = 6.dp, vertical = 1.dp)
            ) {
                Text(
                    text = DanoStrings.formatNumber(badgeCount, language),
                    style = MaterialTheme.typography.labelSmall,
                    color = DanoWhite,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun DedicatedListeningAndSpeakingView(
    language: AppLanguage,
    speechState: SpeechUiState,
    onStartListeningPractice: () -> Unit,
    onSpeakWord: (String, Boolean, Boolean) -> Unit,
    onStartListening: (String) -> Unit,
    onStopListening: () -> Unit,
    onResetSpeech: () -> Unit,
    onRecordPronunciationPass: () -> Unit
) {
    val phrases = remember {
        CurriculumData.chapters.flatMap { ch ->
            ch.sentences.take(3).map { Triple(it.danish, it.persian, it.phoneticFa) }
        }
    }
    var phraseIdx by remember { mutableIntStateOf(0) }
    var countedPassForIdx by remember { mutableIntStateOf(-1) }
    val current = phrases[phraseIdx % phrases.size]

    LaunchedEffect(speechState.evaluation, phraseIdx) {
        val eval = speechState.evaluation
        if (eval?.passed == true && countedPassForIdx != phraseIdx) {
            countedPassForIdx = phraseIdx
            onRecordPronunciationPass()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Dedicated Audio-Only Listening Practice Launcher
        TactileCard(accentColor = DanoSky, selected = true) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Filled.Headphones, contentDescription = null, tint = DanoSky, modifier = Modifier.size(28.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = DanoStrings.dedicatedListeningTitle(language),
                            style = MaterialTheme.typography.titleMedium,
                            color = DanoWhite,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            text = DanoStrings.dedicatedListeningDesc(language),
                            style = MaterialTheme.typography.bodySmall,
                            color = DanoTextSecondary
                        )
                    }
                }
                TactileButton(
                    text = DanoStrings.startListeningBtn(language),
                    containerColor = DanoSky,
                    shadowColor = DanoSkyDark,
                    contentColor = DanoBg,
                    onClick = onStartListeningPractice,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("start_listening_practice_btn")
                )
            }
        }

        // Dedicated Speaking Practice Studio
        Text(
            text = DanoStrings.dedicatedSpeakingTitle(language),
            style = MaterialTheme.typography.titleMedium,
            color = DanoWhite,
            fontWeight = FontWeight.ExtraBold
        )

        SpeechPracticeCard(
            targetDanish = current.first,
            persianMeaning = current.second,
            phoneticFa = current.third,
            language = language,
            speechState = speechState,
            hintsEnabled = true,
            onSpeakDanish = { text, slow -> onSpeakWord(text, true, slow) },
            onSpeakPersian = { text -> onSpeakWord(text, false, false) },
            onStartListening = { onStartListening(current.first) },
            onStopListening = onStopListening,
            onRetry = {
                onResetSpeech()
                onStartListening(current.first)
            }
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            TactileButton(
                text = DanoStrings.prevPhrase(language),
                onClick = {
                    onResetSpeech()
                    phraseIdx = if (phraseIdx > 0) phraseIdx - 1 else phrases.lastIndex
                },
                containerColor = DanoSurface,
                shadowColor = DanoBorder,
                modifier = Modifier.weight(1f)
            )
            TactileButton(
                text = DanoStrings.nextPhrase(language),
                onClick = {
                    onResetSpeech()
                    phraseIdx = (phraseIdx + 1) % phrases.size
                },
                modifier = Modifier.weight(1f)
            )
        }
        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
private fun StoriesListView(
    completedIds: Set<String>,
    language: AppLanguage,
    onOpenStory: (InteractiveStory) -> Unit
) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        items(StoriesRoleplayData.stories, key = { it.id }) { story ->
            val done = completedIds.contains(story.id)
            TactileCard(
                selected = done,
                accentColor = if (done) DanoGreen else DanishRed,
                onClick = { onOpenStory(story) },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("story_card_${story.id}")
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(DanoBg)
                            .border(1.2.dp, if (done) DanoGreen else DanishRed.copy(alpha = 0.5f), RoundedCornerShape(16.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = story.emoji, style = MaterialTheme.typography.headlineMedium)
                    }
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = DanoStrings.pick(language, story.levelTagFa, story.levelTagDa),
                                style = MaterialTheme.typography.labelSmall,
                                color = DanoGold,
                                fontWeight = FontWeight.ExtraBold
                            )
                            if (done) {
                                Text(
                                    text = "✓ ${DanoStrings.storyCompletedBadge(language)}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = DanoGreen,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                        Text(
                            text = DanoStrings.pick(language, story.titleFa, story.titleDa),
                            style = MaterialTheme.typography.titleMedium,
                            color = DanoWhite,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            text = DanoStrings.pick(language, story.subtitleFa, story.subtitleDa),
                            style = MaterialTheme.typography.bodySmall,
                            color = DanoTextSecondary
                        )
                    }
                    Text(
                        text = "+${DanoStrings.formatNumber(story.rubyReward, language)} 💎",
                        style = MaterialTheme.typography.labelLarge,
                        color = DanoGold,
                        fontWeight = FontWeight.Black
                    )
                }
            }
        }
    }
}

@Composable
private fun RoleplaysListView(
    completedIds: Set<String>,
    language: AppLanguage,
    onOpenRoleplay: (RoleplayScenario) -> Unit
) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        items(StoriesRoleplayData.roleplays, key = { it.id }) { rp ->
            val done = completedIds.contains(rp.id)
            TactileCard(
                selected = done,
                accentColor = if (done) DanoGreen else DanoViolet,
                onClick = { onOpenRoleplay(rp) },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("roleplay_card_${rp.id}")
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(DanoBg)
                            .border(1.2.dp, if (done) DanoGreen else DanoViolet.copy(alpha = 0.6f), RoundedCornerShape(16.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = rp.partnerEmoji, style = MaterialTheme.typography.headlineMedium)
                    }
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = DanoStrings.pick(language, rp.partnerNameFa, rp.partnerNameDa),
                                style = MaterialTheme.typography.labelSmall,
                                color = DanoViolet,
                                fontWeight = FontWeight.ExtraBold
                            )
                            if (done) {
                                Text(
                                    text = "✓ ${DanoStrings.roleplayCompletedBadge(language)}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = DanoGreen,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                        Text(
                            text = DanoStrings.pick(language, rp.titleFa, rp.titleDa),
                            style = MaterialTheme.typography.titleMedium,
                            color = DanoWhite,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            text = DanoStrings.pick(language, rp.settingFa, rp.settingDa),
                            style = MaterialTheme.typography.bodySmall,
                            color = DanoTextSecondary
                        )
                    }
                    Text(
                        text = "+${DanoStrings.formatNumber(rp.rubyReward, language)} 💎",
                        style = MaterialTheme.typography.labelLarge,
                        color = DanoGold,
                        fontWeight = FontWeight.Black
                    )
                }
            }
        }
    }
}

@Composable
private fun MistakeBankView(
    progress: UserProgress,
    language: AppLanguage,
    onSpeakDanish: (String) -> Unit,
    onSpeakPersian: (String) -> Unit,
    onStartReview: () -> Unit
) {
    val mistakeItems = remember(progress.mistakeWordIds) {
        progress.mistakeWordIds.mapNotNull { id ->
            CurriculumData.vocabById[id] ?: LexiconRepository.findById(id)?.toVocabItem()
        }
    }

    if (mistakeItems.isEmpty()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            HugoMascot(size = 148.dp, mood = HugoMood.CHEER)
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = DanoStrings.noMistakesTitle(language),
                style = MaterialTheme.typography.headlineMedium,
                color = DanoWhite,
                fontWeight = FontWeight.ExtraBold,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = DanoStrings.noMistakesDesc(language),
                style = MaterialTheme.typography.bodyMedium,
                color = DanoTextSecondary,
                textAlign = TextAlign.Center
            )
        }
    } else {
        Column(modifier = Modifier.fillMaxSize()) {
            TactileButton(
                text = DanoStrings.startMistakeReview(language),
                onClick = onStartReview,
                containerColor = DanoGreen,
                shadowColor = DanoGreenDark,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp)
                    .testTag("start_mistake_review_btn")
            )

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(mistakeItems, key = { it.id }) { item ->
                    DictionaryWordCard(
                        item = item,
                        onSpeakDanish = onSpeakDanish,
                        onSpeakPersian = onSpeakPersian
                    )
                }
            }
        }
    }
}

@Composable
private fun PersonalDictionaryView(
    progress: UserProgress,
    lexiconEntries: List<LexiconEntry>,
    lexiconLoaded: Boolean,
    language: AppLanguage,
    onSpeakDanish: (String) -> Unit,
    onSpeakPersian: (String) -> Unit,
    onStartQuickMatch: () -> Unit
) {
    var query by remember { mutableStateOf("") }
    var showAllLexicon by remember { mutableStateOf(true) }
    var selectedCategory by remember { mutableStateOf("all") }

    val learnedItems = remember(progress.learnedWordIds, lexiconLoaded) {
        val explicit = progress.learnedWordIds.mapNotNull { id ->
            CurriculumData.vocabById[id] ?: LexiconRepository.findById(id)?.toVocabItem()
        }
        if (explicit.isNotEmpty()) explicit else CurriculumData.chapters.first().vocabulary.take(8)
    }

    val allSearchResults = remember(query, selectedCategory, lexiconEntries.size, showAllLexicon) {
        if (!showAllLexicon) emptyList()
        else LexiconRepository.search(query = query, category = selectedCategory, maxLevel = 5, limit = 250)
    }

    val filteredLearned = remember(learnedItems, query, showAllLexicon) {
        if (showAllLexicon) emptyList()
        else if (query.isBlank()) learnedItems
        else learnedItems.filter {
            it.danish.contains(query, ignoreCase = true) ||
                it.persian.contains(query, ignoreCase = true) ||
                it.phoneticFa.contains(query, ignoreCase = true)
        }
    }

    val totalLexiconCount = lexiconEntries.size.coerceAtLeast(CurriculumData.allVocabulary.size)

    Column(modifier = Modifier.fillMaxSize()) {
        // Quick Matching Practice CTA directly inside Dictionary!
        TactileButton(
            text = "⚡ ${DanoStrings.quickMatchDictionaryBtn(language)}",
            containerColor = DanoGold,
            shadowColor = DanoGoldDark,
            contentColor = DanoBg,
            onClick = onStartQuickMatch,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 10.dp)
                .testTag("dictionary_quick_match_btn")
        )

        // Mode Toggle: Full 20,000+ Lexicon vs My Learned Words
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(14.dp))
                    .background(if (showAllLexicon) DanishRed else DanoSurface)
                    .border(1.2.dp, if (showAllLexicon) DanishRed else DanoBorder, RoundedCornerShape(14.dp))
                    .clickable { showAllLexicon = true }
                    .padding(vertical = 10.dp, horizontal = 8.dp)
                    .testTag("dict_mode_all"),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = DanoStrings.dictionaryAllWordsTab(totalLexiconCount, language),
                    style = MaterialTheme.typography.labelLarge,
                    color = if (showAllLexicon) DanoWhite else DanoTextSecondary,
                    fontWeight = FontWeight.ExtraBold,
                    maxLines = 1
                )
            }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(14.dp))
                    .background(if (!showAllLexicon) DanishRed else DanoSurface)
                    .border(1.2.dp, if (!showAllLexicon) DanishRed else DanoBorder, RoundedCornerShape(14.dp))
                    .clickable { showAllLexicon = false }
                    .padding(vertical = 10.dp, horizontal = 8.dp)
                    .testTag("dict_mode_learned"),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = DanoStrings.dictionaryMyWordsTab(learnedItems.size, language),
                    style = MaterialTheme.typography.labelLarge,
                    color = if (!showAllLexicon) DanoWhite else DanoTextSecondary,
                    fontWeight = FontWeight.ExtraBold,
                    maxLines = 1
                )
            }
        }

        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            placeholder = {
                Text(
                    DanoStrings.searchWordsHint(language),
                    style = MaterialTheme.typography.bodyMedium,
                    color = DanoTextMuted
                )
            },
            leadingIcon = {
                Icon(Icons.Filled.Search, contentDescription = null, tint = DanoTextSecondary)
            },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = DanoSurface,
                unfocusedContainerColor = DanoSurface,
                focusedBorderColor = DanishRed,
                unfocusedBorderColor = DanoBorder,
                focusedTextColor = DanoWhite,
                unfocusedTextColor = DanoWhite
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 10.dp)
                .testTag("dictionary_search_input")
        )

        if (showAllLexicon) {
            // Category filter chips across the 20,000+ lexicon
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(bottom = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                LexiconRepository.categories.forEach { cat ->
                    val selected = selectedCategory == cat.id
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (selected) DanishRedSoft else DanoSurface)
                            .border(1.dp, if (selected) DanishRed else DanoBorder, RoundedCornerShape(12.dp))
                            .clickable { selectedCategory = cat.id }
                            .padding(horizontal = 10.dp, vertical = 6.dp)
                            .testTag("dict_cat_${cat.id}"),
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = cat.emoji, style = MaterialTheme.typography.labelMedium)
                        Text(
                            text = DanoStrings.pick(language, cat.titleFa, cat.titleDa),
                            style = MaterialTheme.typography.labelSmall,
                            color = if (selected) DanoWhite else DanoTextSecondary,
                            fontWeight = if (selected) FontWeight.ExtraBold else FontWeight.SemiBold
                        )
                    }
                }
            }

            Text(
                text = DanoStrings.dictionaryResultsBanner(allSearchResults.size, totalLexiconCount, language),
                style = MaterialTheme.typography.labelSmall,
                color = DanoGold,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(allSearchResults, key = { it.id }) { entry ->
                    LexiconWordCard(
                        entry = entry,
                        language = language,
                        onSpeakDanish = onSpeakDanish,
                        onSpeakPersian = onSpeakPersian
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(filteredLearned, key = { it.id }) { item ->
                    DictionaryWordCard(
                        item = item,
                        onSpeakDanish = onSpeakDanish,
                        onSpeakPersian = onSpeakPersian
                    )
                }
            }
        }
    }
}

@Composable
private fun LexiconWordCard(
    entry: LexiconEntry,
    language: AppLanguage,
    onSpeakDanish: (String) -> Unit,
    onSpeakPersian: (String) -> Unit
) {
    TactileCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(text = entry.emoji, style = MaterialTheme.typography.headlineSmall)

            Column(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(10.dp))
                    .clickable { onSpeakDanish(entry.danish) }
                    .padding(4.dp),
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = entry.danish,
                        style = MaterialTheme.typography.titleMedium,
                        color = DanoWhite,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Icon(
                        imageVector = Icons.Filled.VolumeUp,
                        contentDescription = null,
                        tint = DanishRed,
                        modifier = Modifier.size(16.dp)
                    )
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(DanoBg)
                            .border(1.dp, DanoBorder, RoundedCornerShape(6.dp))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = DanoStrings.pick(language, entry.posFa, entry.posDa),
                            style = MaterialTheme.typography.labelSmall,
                            color = DanoTextSecondary
                        )
                    }
                    Text(
                        text = entry.phoneticFa,
                        style = MaterialTheme.typography.bodySmall,
                        color = DanoGold
                    )
                }
            }

            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(DanishRedSoft.copy(alpha = 0.65f))
                    .clickable { onSpeakPersian(entry.persian) }
                    .padding(horizontal = 10.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Text(
                    text = entry.persian,
                    style = MaterialTheme.typography.titleSmall,
                    color = DanoGreen,
                    fontWeight = FontWeight.Bold
                )
                Icon(
                    imageVector = Icons.Filled.VolumeUp,
                    contentDescription = null,
                    tint = DanoGreen,
                    modifier = Modifier.size(14.dp)
                )
            }
        }
    }
}

@Composable
private fun DictionaryWordCard(
    item: VocabItem,
    onSpeakDanish: (String) -> Unit,
    onSpeakPersian: (String) -> Unit
) {
    TactileCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(text = item.emoji, style = MaterialTheme.typography.headlineMedium)

            Column(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(10.dp))
                    .clickable { onSpeakDanish(item.danish) }
                    .padding(4.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = item.danish,
                        style = MaterialTheme.typography.titleMedium,
                        color = DanoWhite,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Icon(
                        imageVector = Icons.Filled.VolumeUp,
                        contentDescription = null,
                        tint = DanishRed,
                        modifier = Modifier.size(16.dp)
                    )
                }
                Text(
                    text = item.phoneticFa,
                    style = MaterialTheme.typography.bodySmall,
                    color = DanoGold
                )
            }

            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(DanishRedSoft.copy(alpha = 0.65f))
                    .clickable { onSpeakPersian(item.persian) }
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = item.persian,
                    style = MaterialTheme.typography.titleSmall,
                    color = DanoGreen,
                    fontWeight = FontWeight.Bold
                )
                Icon(
                    imageVector = Icons.Filled.VolumeUp,
                    contentDescription = null,
                    tint = DanoGreen,
                    modifier = Modifier.size(15.dp)
                )
            }
        }
    }
}
