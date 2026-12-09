package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.CurriculumData
import com.example.data.ExerciseGenerator
import com.example.data.LexiconEntry
import com.example.data.LexiconRepository
import com.example.data.StoriesRoleplayData
import com.example.model.AppLanguage
import com.example.model.ChapterInfo
import com.example.model.CurrentLevel
import com.example.model.DailyGoalOption
import com.example.model.DailyQuestItem
import com.example.model.Exercise
import com.example.model.InteractiveStory
import com.example.model.LearningGoal
import com.example.model.LessonNode
import com.example.model.LessonType
import com.example.model.MainTab
import com.example.model.RoleplayScenario
import com.example.model.UserProgress
import com.example.model.UserSettings
import com.example.service.AudioService
import com.example.service.SpeechRecognitionService
import com.example.service.SpeechUiState
import com.example.service.StorageService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

enum class SessionMode {
    LESSON,
    LEGENDARY,
    GOAL_FOCUS,
    HEART_REFILL,
    MISTAKE_REVIEW,
    LISTENING_PRACTICE,
    DICTIONARY_MATCH
}

data class ActiveSession(
    val mode: SessionMode,
    val lesson: LessonNode? = null,
    val chapter: ChapterInfo? = null,
    val goalFocus: LearningGoal? = null,
    val exercises: List<Exercise> = emptyList(),
    val currentIndex: Int = 0,
    val sessionMistakes: Int = 0,
    val isCompleted: Boolean = false,
    val earnedRubies: Int = 0,
    val chestBonusRubies: Int = 0,
    val wordsPracticedCount: Int = 0,
    val streakIncreasedToday: Boolean = false,
    val newlyUnlockedWorldId: Int? = null
) {
    /**
     * Word hints (dotted underline + instant Persian popover) are enabled in learning steps (1..10)
     * and Goal Focus sessions, and automatically disabled in harder steps (11..14), Step 15 Final Exam,
     * Legendary challenges, and Review/Practice modes!
     */
    val wordHintsEnabled: Boolean
        get() = (mode == SessionMode.GOAL_FOCUS) ||
            (mode == SessionMode.LESSON &&
                lesson != null &&
                lesson.stepInChapter <= 10 &&
                lesson.type != LessonType.CHAPTER_FINAL_EXAM &&
                lesson.type != LessonType.MIXED_PRACTICE)
}

data class DanoUiState(
    val isLoaded: Boolean = false,
    val progress: UserProgress = UserProgress(),
    val settings: UserSettings = UserSettings(),
    val selectedTab: MainTab = MainTab.HOME,
    val selectedWorldId: Int = 1,
    val activeSession: ActiveSession? = null,
    val activeTimedChallengeWorldId: Int? = null,
    val activeStory: InteractiveStory? = null,
    val activeRoleplay: RoleplayScenario? = null,
    val guidebookChapter: ChapterInfo? = null,
    val showStreakHub: Boolean = false,
    val showRubyShop: Boolean = false,
    val showHeartsRefillDialog: Boolean = false,
    val pendingWorldCelebrationId: Int? = null
)

class DanoViewModel(application: Application) : AndroidViewModel(application) {

    private val storageService = StorageService(application)
    val audioService = AudioService(application)
    val speechService = SpeechRecognitionService(application)

    private val _uiState = MutableStateFlow(DanoUiState())
    val uiState: StateFlow<DanoUiState> = _uiState.asStateFlow()

    val speechState: StateFlow<SpeechUiState> = speechService.state
    val lexiconEntries: StateFlow<List<LexiconEntry>> = LexiconRepository.entries
    val lexiconLoaded: StateFlow<Boolean> = LexiconRepository.isLoaded

    init {
        viewModelScope.launch {
            LexiconRepository.ensureLoaded(application)
        }
        viewModelScope.launch {
            combine(storageService.progressFlow, storageService.settingsFlow) { progress, settings ->
                progress to settings
            }.collect { (rawProgress, settings) ->
                val (normalizedProgress, mutated) = normalizeDailyState(rawProgress)
                if (mutated) {
                    storageService.saveProgress(normalizedProgress)
                }
                audioService.soundEffectsEnabled = settings.soundEffectsEnabled
                audioService.wordTtsEnabled = settings.wordTtsEnabled

                val currentHighestLesson = CurriculumData.highestUnlockedLessonId(normalizedProgress)
                val defaultWorld = CurriculumData.lessonsById[currentHighestLesson]?.worldId ?: 1

                _uiState.update { state ->
                    state.copy(
                        isLoaded = true,
                        progress = normalizedProgress,
                        settings = settings,
                        selectedWorldId = if (!state.isLoaded) defaultWorld else state.selectedWorldId
                    )
                }
            }
        }
    }

    /**
     * Normalizes daily quests and AUTOMATICALLY consumes 1 Streak Freeze shield
     * if the user missed exactly 1 day (yesterday) and owns a freeze shield!
     */
    private fun normalizeDailyState(p: UserProgress): Pair<UserProgress, Boolean> {
        val today = todayDateKey()
        var updated = p
        var mutated = false

        if (updated.dailyQuestDate != today) {
            updated = updated.copy(
                dailyQuestDate = today,
                dailyLessonsDone = 0,
                dailyPerfectLessons = 0,
                claimedDailyQuestIds = emptySet()
            )
            mutated = true
        }

        if (updated.lastPracticeDate.isBlank()) return updated to mutated

        val yesterday = offsetDateKey(-1)
        val twoDaysAgo = offsetDateKey(-2)

        val (newStreak, newFreezes, newFrozenDates) = when {
            updated.lastPracticeDate == today || updated.lastPracticeDate == yesterday -> {
                Triple(updated.streakDays, updated.streakFreezes, updated.frozenDates)
            }
            updated.frozenDates.contains(yesterday) -> {
                Triple(updated.streakDays, updated.streakFreezes, updated.frozenDates)
            }
            updated.lastPracticeDate == twoDaysAgo && updated.streakFreezes > 0 && updated.streakDays > 0 -> {
                mutated = true
                Triple(
                    updated.streakDays,
                    (updated.streakFreezes - 1).coerceAtLeast(0),
                    updated.frozenDates + yesterday
                )
            }
            else -> {
                Triple(0, updated.streakFreezes, updated.frozenDates)
            }
        }

        if (newStreak != updated.streakDays ||
            newFreezes != updated.streakFreezes ||
            newFrozenDates != updated.frozenDates
        ) {
            updated = updated.copy(
                streakDays = newStreak,
                streakFreezes = newFreezes,
                frozenDates = newFrozenDates
            )
        }
        return updated to mutated
    }

    fun selectTab(tab: MainTab) {
        audioService.playTap()
        _uiState.update { it.copy(selectedTab = tab) }
    }

    fun selectWorld(worldId: Int) {
        audioService.playTap()
        _uiState.update { it.copy(selectedWorldId = worldId.coerceIn(1, 5)) }
    }

    fun openGuidebook(chapter: ChapterInfo) {
        audioService.playTap()
        _uiState.update { it.copy(guidebookChapter = chapter) }
    }

    fun closeGuidebook() {
        audioService.playTap()
        _uiState.update { it.copy(guidebookChapter = null) }
    }

    fun openStreakHub() {
        audioService.playTap()
        _uiState.update { it.copy(showStreakHub = true) }
    }

    fun closeStreakHub() {
        audioService.playTap()
        _uiState.update { it.copy(showStreakHub = false) }
    }

    fun openRubyShop() {
        audioService.playTap()
        _uiState.update { it.copy(showRubyShop = true) }
    }

    fun closeRubyShop() {
        audioService.playTap()
        _uiState.update { it.copy(showRubyShop = false) }
    }

    fun dismissHeartsRefillDialog() {
        _uiState.update { it.copy(showHeartsRefillDialog = false) }
    }

    fun dismissWorldCelebration(enterNewWorld: Boolean) {
        val targetWorld = _uiState.value.pendingWorldCelebrationId
        _uiState.update { state ->
            state.copy(
                pendingWorldCelebrationId = null,
                selectedWorldId = if (enterNewWorld && targetWorld != null) targetWorld else state.selectedWorldId
            )
        }
    }

    // ==================== REAL Onboarding & Plan Personalization ====================

    fun completeOnboarding(goal: LearningGoal, level: CurrentLevel, dailyOption: DailyGoalOption) {
        audioService.playLessonComplete()
        val (placedProgress, startWorldId) = applyLevelPlacement(
            current = _uiState.value.progress.copy(
                onboardingCompleted = true,
                goal = goal,
                dailyMinutes = dailyOption.minutes,
                hearts = 5,
                dailyQuestDate = todayDateKey()
            ),
            level = level
        )
        _uiState.update { it.copy(selectedWorldId = startWorldId) }
        persistProgress(placedProgress)
    }

    fun updateStudyPlan(goal: LearningGoal, level: CurrentLevel, dailyOption: DailyGoalOption) {
        audioService.playTap()
        val prevLevel = _uiState.value.progress.level
        val base = _uiState.value.progress.copy(
            goal = goal,
            dailyMinutes = dailyOption.minutes
        )
        val (updated, startWorldId) = applyLevelPlacement(base, level)
        if (level != prevLevel) {
            val highestLesson = CurriculumData.highestUnlockedLessonId(updated)
            val targetWorld = CurriculumData.lessonsById[highestLesson]?.worldId ?: startWorldId
            _uiState.update { it.copy(selectedWorldId = targetWorld) }
        }
        persistProgress(updated)
    }

    // ==================== Settings ====================
    fun setLanguage(language: AppLanguage) {
        audioService.playTap()
        val updated = _uiState.value.settings.copy(language = language)
        persistSettings(updated)
    }

    fun toggleLanguage() {
        val next = if (_uiState.value.settings.language == AppLanguage.FA) AppLanguage.DA else AppLanguage.FA
        setLanguage(next)
    }

    fun setSoundEffectsEnabled(enabled: Boolean) {
        val updated = _uiState.value.settings.copy(soundEffectsEnabled = enabled)
        audioService.soundEffectsEnabled = enabled
        if (enabled) audioService.playTap()
        persistSettings(updated)
    }

    fun setWordTtsEnabled(enabled: Boolean) {
        audioService.playTap()
        val updated = _uiState.value.settings.copy(wordTtsEnabled = enabled)
        audioService.wordTtsEnabled = enabled
        persistSettings(updated)
    }

    fun setMicExercisesEnabled(enabled: Boolean) {
        audioService.playTap()
        val updated = _uiState.value.settings.copy(micExercisesEnabled = enabled)
        persistSettings(updated)
    }

    fun resetAllProgress() {
        audioService.playTap()
        viewModelScope.launch {
            storageService.resetAllProgress()
            _uiState.update {
                it.copy(
                    progress = UserProgress(),
                    selectedTab = MainTab.HOME,
                    selectedWorldId = 1,
                    activeSession = null,
                    activeTimedChallengeWorldId = null,
                    activeStory = null,
                    activeRoleplay = null,
                    guidebookChapter = null,
                    showStreakHub = false,
                    showRubyShop = false,
                    showHeartsRefillDialog = false,
                    pendingWorldCelebrationId = null
                )
            }
        }
    }

    // ==================== Ruby Shop & Streak Goals ====================
    fun buyStreakFreeze() {
        val current = _uiState.value.progress
        if (current.streakFreezes >= 2 || current.rubies < 60) {
            audioService.playWrong()
            return
        }
        audioService.playCorrect()
        persistProgress(
            current.copy(
                rubies = current.rubies - 60,
                streakFreezes = (current.streakFreezes + 1).coerceAtMost(2)
            )
        )
    }

    fun buyHeartRefill() {
        val current = _uiState.value.progress
        if (current.hearts >= 5 || current.rubies < 40) {
            audioService.playWrong()
            return
        }
        audioService.playCorrect()
        persistProgress(
            current.copy(
                rubies = current.rubies - 40,
                hearts = 5
            )
        )
        _uiState.update { it.copy(showHeartsRefillDialog = false) }
    }

    fun buyTimeBooster() {
        val current = _uiState.value.progress
        if (current.rubies < 50) {
            audioService.playWrong()
            return
        }
        audioService.playCorrect()
        persistProgress(
            current.copy(
                rubies = current.rubies - 50,
                timeBoosterCount = current.timeBoosterCount + 1
            )
        )
    }

    fun buyOrToggleAccessory(accessoryId: String, price: Int) {
        val current = _uiState.value.progress
        if (current.ownedHugoAccessories.contains(accessoryId)) {
            audioService.playTap()
            val nextEquip = if (current.equippedHugoAccessory == accessoryId) "" else accessoryId
            persistProgress(current.copy(equippedHugoAccessory = nextEquip))
        } else {
            if (current.rubies < price) {
                audioService.playWrong()
                return
            }
            audioService.playLessonComplete()
            persistProgress(
                current.copy(
                    rubies = current.rubies - price,
                    ownedHugoAccessories = current.ownedHugoAccessories + accessoryId,
                    equippedHugoAccessory = accessoryId
                )
            )
        }
    }

    fun claimStreakGoal(targetDays: Int) {
        val current = _uiState.value.progress
        val goal = StoriesRoleplayData.streakGoals.find { it.targetDays == targetDays } ?: return
        if (current.streakDays < goal.targetDays || current.claimedStreakGoals.contains(targetDays)) return
        audioService.playLessonComplete()
        persistProgress(
            current.copy(
                rubies = current.rubies + goal.rubyReward,
                claimedStreakGoals = current.claimedStreakGoals + targetDays
            )
        )
    }

    // ==================== Daily & Monthly Milestones (Rubies Only, Zero XP) ====================
    fun claimDailyQuest(quest: DailyQuestItem) {
        val current = _uiState.value.progress
        if (quest.current < quest.target || current.claimedDailyQuestIds.contains(quest.id)) return
        audioService.playLessonComplete()
        persistProgress(
            current.copy(
                rubies = current.rubies + quest.rubyReward,
                claimedDailyQuestIds = current.claimedDailyQuestIds + quest.id,
                monthlyQuestsCompleted = current.monthlyQuestsCompleted + 1
            )
        )
    }

    fun claimMonthlyBadge() {
        val current = _uiState.value.progress
        if (current.monthlyQuestsCompleted < 20 || current.monthlyBadgeClaimed) return
        audioService.playWorldUnlock()
        persistProgress(
            current.copy(
                monthlyBadgeClaimed = true,
                rubies = current.rubies + 150
            )
        )
    }

    // ==================== Stories, Roleplays & Timed Challenges ====================
    fun openTimedChallenge(worldId: Int) {
        audioService.playTap()
        _uiState.update { it.copy(activeTimedChallengeWorldId = worldId) }
    }

    fun closeTimedChallenge() {
        _uiState.update { it.copy(activeTimedChallengeWorldId = null) }
    }

    fun consumeTimeBooster(): Boolean {
        val current = _uiState.value.progress
        if (current.timeBoosterCount <= 0) return false
        audioService.playCorrect()
        persistProgress(current.copy(timeBoosterCount = current.timeBoosterCount - 1))
        return true
    }

    fun completeTimedChallenge(matchesCount: Int) {
        val rubyEarned = if (matchesCount >= 8) 25 else 10
        applyActivityProgress(
            rubyBonus = rubyEarned,
            countsAsLesson = true,
            isPerfect = matchesCount >= 10
        )
    }

    fun openStory(story: InteractiveStory) {
        audioService.playTap()
        _uiState.update { it.copy(activeStory = story) }
    }

    fun closeStory() {
        _uiState.update { it.copy(activeStory = null) }
    }

    fun completeStory(story: InteractiveStory) {
        audioService.playLessonComplete()
        applyActivityProgress(
            rubyBonus = story.rubyReward,
            countsAsLesson = true,
            isPerfect = true,
            extraTransform = { it.copy(completedStoryIds = it.completedStoryIds + story.id) }
        )
    }

    fun openRoleplay(scenario: RoleplayScenario) {
        audioService.playTap()
        _uiState.update { it.copy(activeRoleplay = scenario) }
    }

    fun closeRoleplay() {
        _uiState.update { it.copy(activeRoleplay = null) }
    }

    fun completeRoleplay(scenario: RoleplayScenario) {
        audioService.playLessonComplete()
        applyActivityProgress(
            rubyBonus = scenario.rubyReward,
            countsAsLesson = true,
            isPerfect = true,
            extraTransform = { it.copy(completedRoleplayIds = it.completedRoleplayIds + scenario.id) }
        )
    }

    // ==================== Session Lifecycle ====================
    fun startLesson(lesson: LessonNode) {
        val progress = _uiState.value.progress
        val highest = CurriculumData.highestUnlockedLessonId(progress)
        if (lesson.id > highest) {
            audioService.playWrong()
            return
        }
        if (progress.hearts <= 0) {
            audioService.playWrong()
            _uiState.update { it.copy(showHeartsRefillDialog = true) }
            return
        }
        audioService.playTap()
        speechService.resetState()
        val chapter = CurriculumData.chaptersById[lesson.chapterId]
        val dailyOption = DailyGoalOption.fromMinutes(progress.dailyMinutes)
        val exercises = ExerciseGenerator.generateForLesson(
            lesson = lesson,
            includeMicExercises = _uiState.value.settings.micExercisesEnabled,
            isLegendary = false,
            userLevel = progress.level,
            goal = progress.goal,
            dailyOption = dailyOption
        )
        _uiState.update {
            it.copy(
                activeSession = ActiveSession(
                    mode = SessionMode.LESSON,
                    lesson = lesson,
                    chapter = chapter,
                    exercises = exercises
                )
            )
        }
    }

    fun startLegendaryLesson(lesson: LessonNode) {
        val progress = _uiState.value.progress
        if (!CurriculumData.allPassedLessonIds(progress).contains(lesson.id)) return
        if (progress.hearts <= 0) {
            audioService.playWrong()
            _uiState.update { it.copy(showHeartsRefillDialog = true) }
            return
        }
        audioService.playTap()
        speechService.resetState()
        val chapter = CurriculumData.chaptersById[lesson.chapterId]
        val dailyOption = DailyGoalOption.fromMinutes(progress.dailyMinutes)
        val exercises = ExerciseGenerator.generateForLesson(
            lesson = lesson,
            includeMicExercises = _uiState.value.settings.micExercisesEnabled,
            isLegendary = true,
            userLevel = progress.level,
            goal = progress.goal,
            dailyOption = dailyOption
        )
        _uiState.update {
            it.copy(
                activeSession = ActiveSession(
                    mode = SessionMode.LEGENDARY,
                    lesson = lesson,
                    chapter = chapter,
                    exercises = exercises
                )
            )
        }
    }

    fun startGoalFocusPractice() {
        val progress = _uiState.value.progress
        audioService.playTap()
        speechService.resetState()
        val dailyOption = DailyGoalOption.fromMinutes(progress.dailyMinutes)
        val exercises = ExerciseGenerator.generateGoalFocusSession(
            goal = progress.goal,
            userLevel = progress.level,
            dailyOption = dailyOption,
            includeMicExercises = _uiState.value.settings.micExercisesEnabled
        )
        _uiState.update {
            it.copy(
                activeSession = ActiveSession(
                    mode = SessionMode.GOAL_FOCUS,
                    goalFocus = progress.goal,
                    exercises = exercises
                )
            )
        }
    }

    fun startQuickHeartRefill() {
        audioService.playTap()
        speechService.resetState()
        val exercises = ExerciseGenerator.generateQuickRefillSession(_uiState.value.progress.learnedWordIds)
        _uiState.update {
            it.copy(
                showHeartsRefillDialog = false,
                activeSession = ActiveSession(
                    mode = SessionMode.HEART_REFILL,
                    exercises = exercises
                )
            )
        }
    }

    fun startMistakeReview() {
        val mistakes = _uiState.value.progress.mistakeWordIds
        if (mistakes.isEmpty()) return
        audioService.playTap()
        speechService.resetState()
        val exercises = ExerciseGenerator.generateMistakeReviewSession(
            mistakeWordIds = mistakes,
            includeMicExercises = _uiState.value.settings.micExercisesEnabled
        )
        _uiState.update {
            it.copy(
                activeSession = ActiveSession(
                    mode = SessionMode.MISTAKE_REVIEW,
                    exercises = exercises
                )
            )
        }
    }

    fun startListeningPractice() {
        audioService.playTap()
        speechService.resetState()
        val exercises = ExerciseGenerator.generateListeningOnlySession(_uiState.value.progress.learnedWordIds)
        _uiState.update {
            it.copy(
                activeSession = ActiveSession(
                    mode = SessionMode.LISTENING_PRACTICE,
                    exercises = exercises
                )
            )
        }
    }

    fun startDictionaryMatch() {
        audioService.playTap()
        speechService.resetState()
        val exercises = ExerciseGenerator.generateDictionaryMatchSession(_uiState.value.progress.learnedWordIds)
        _uiState.update {
            it.copy(
                activeSession = ActiveSession(
                    mode = SessionMode.DICTIONARY_MATCH,
                    exercises = exercises
                )
            )
        }
    }

    fun recordCorrectAnswer(wordId: String?, isPronunciation: Boolean = false) {
        audioService.playCorrect()
        val current = _uiState.value.progress
        var updated = current
        if (wordId != null) {
            updated = updated.copy(
                learnedWordIds = updated.learnedWordIds + wordId,
                mistakeWordIds = updated.mistakeWordIds - wordId
            )
        }
        if (isPronunciation) {
            updated = updated.copy(pronunciationPassedCount = updated.pronunciationPassedCount + 1)
        }
        if (updated != current) {
            persistProgress(updated)
        }
    }

    fun recordWrongAnswer(wordId: String?) {
        audioService.playWrong()
        val session = _uiState.value.activeSession ?: return
        val current = _uiState.value.progress
        val deductHeart = session.mode == SessionMode.LESSON || session.mode == SessionMode.LEGENDARY
        val newHearts = if (deductHeart) (current.hearts - 1).coerceAtLeast(0) else current.hearts
        val newMistakes = if (wordId != null) current.mistakeWordIds + wordId else current.mistakeWordIds

        persistProgress(current.copy(hearts = newHearts, mistakeWordIds = newMistakes))
        _uiState.update { state ->
            state.copy(
                activeSession = state.activeSession?.copy(
                    sessionMistakes = state.activeSession.sessionMistakes + 1
                ),
                showHeartsRefillDialog = deductHeart && newHearts == 0
            )
        }
    }

    fun advanceExercise() {
        speechService.resetState()
        val session = _uiState.value.activeSession ?: return
        val nextIndex = session.currentIndex + 1
        if (nextIndex < session.exercises.size) {
            _uiState.update {
                it.copy(activeSession = session.copy(currentIndex = nextIndex))
            }
        } else {
            finishSession(session)
        }
    }

    private fun finishSession(session: ActiveSession) {
        val current = _uiState.value.progress
        val today = todayDateKey()
        val yesterday = offsetDateKey(-1)
        val firstPracticeToday = current.lastPracticeDate != today

        val newStreak = when {
            !firstPracticeToday -> current.streakDays.coerceAtLeast(1)
            current.lastPracticeDate == yesterday || current.frozenDates.contains(yesterday) -> current.streakDays + 1
            else -> 1
        }

        val sessionWordIds = session.exercises.flatMap { ex ->
            when (ex) {
                is Exercise.MatchingPairs -> ex.pairs.map { it.id }
                else -> listOfNotNull(ex.relatedWordId)
            }
        }.toSet()
        val chapterWordIds = session.chapter?.vocabulary?.take(6)?.map { it.id }?.toSet().orEmpty()
        val wordsCount = sessionWordIds.size.coerceAtLeast(3)
        val isPerfect = session.sessionMistakes == 0

        when (session.mode) {
            SessionMode.GOAL_FOCUS,
            SessionMode.HEART_REFILL,
            SessionMode.MISTAKE_REVIEW,
            SessionMode.LISTENING_PRACTICE,
            SessionMode.DICTIONARY_MATCH -> {
                audioService.playLessonComplete()
                val rubiesEarned = if (session.mode == SessionMode.GOAL_FOCUS) 18 else 12
                val updated = current.copy(
                    hearts = if (session.mode == SessionMode.HEART_REFILL) 5 else current.hearts,
                    rubies = current.rubies + rubiesEarned,
                    learnedWordIds = current.learnedWordIds + sessionWordIds,
                    lastPracticeDate = today,
                    streakDays = newStreak,
                    streakHistoryDates = current.streakHistoryDates + today,
                    dailyQuestDate = today,
                    dailyLessonsDone = (if (current.dailyQuestDate == today) current.dailyLessonsDone else 0) + 1,
                    dailyPerfectLessons = (if (current.dailyQuestDate == today) current.dailyPerfectLessons else 0) + if (isPerfect) 1 else 0
                )
                persistProgress(updated)
                _uiState.update {
                    it.copy(
                        activeSession = session.copy(
                            isCompleted = true,
                            earnedRubies = rubiesEarned,
                            wordsPracticedCount = wordsCount,
                            streakIncreasedToday = firstPracticeToday
                        )
                    )
                }
            }

            SessionMode.LEGENDARY -> {
                val lesson = session.lesson ?: return
                audioService.playWorldUnlock()
                val rubiesEarned = 35
                val updated = current.copy(
                    rubies = current.rubies + rubiesEarned,
                    lastPracticeDate = today,
                    streakDays = newStreak,
                    streakHistoryDates = current.streakHistoryDates + today,
                    legendaryLessonIds = current.legendaryLessonIds + lesson.id,
                    learnedWordIds = current.learnedWordIds + sessionWordIds + chapterWordIds,
                    dailyQuestDate = today,
                    dailyLessonsDone = (if (current.dailyQuestDate == today) current.dailyLessonsDone else 0) + 1,
                    dailyPerfectLessons = (if (current.dailyQuestDate == today) current.dailyPerfectLessons else 0) + if (isPerfect) 1 else 0
                )
                persistProgress(updated)
                _uiState.update {
                    it.copy(
                        activeSession = session.copy(
                            isCompleted = true,
                            earnedRubies = rubiesEarned,
                            wordsPracticedCount = wordsCount,
                            streakIncreasedToday = firstPracticeToday
                        )
                    )
                }
            }

            SessionMode.LESSON -> {
                val lesson = session.lesson ?: return
                val isChest = lesson.type == LessonType.PRONUNCIATION_CHEST ||
                    lesson.type == LessonType.DIALOGUE_CHEST
                val isChapterExam = lesson.type == LessonType.CHAPTER_FINAL_EXAM
                val chestBonusRubies = if (isChest && !current.chestClaimedLessonIds.contains(lesson.id)) 20 else 0
                val baseRubies = if (isChapterExam) 35 else 15
                val totalRubies = baseRubies + chestBonusRubies

                val prevUnlockedWorlds = (1..5).filter { CurriculumData.isWorldUnlocked(it, current) }.toSet()
                val newCompleted = current.completedLessonIds + lesson.id

                val updated = current.copy(
                    rubies = current.rubies + totalRubies,
                    lastPracticeDate = today,
                    streakDays = newStreak,
                    streakHistoryDates = current.streakHistoryDates + today,
                    completedLessonIds = newCompleted,
                    learnedWordIds = current.learnedWordIds + sessionWordIds + chapterWordIds,
                    chestClaimedLessonIds = if (chestBonusRubies > 0) {
                        current.chestClaimedLessonIds + lesson.id
                    } else {
                        current.chestClaimedLessonIds
                    },
                    dailyQuestDate = today,
                    dailyLessonsDone = (if (current.dailyQuestDate == today) current.dailyLessonsDone else 0) + 1,
                    dailyPerfectLessons = (if (current.dailyQuestDate == today) current.dailyPerfectLessons else 0) + if (isPerfect) 1 else 0
                )
                val nowUnlockedWorlds = (1..5).filter { CurriculumData.isWorldUnlocked(it, updated) }.toSet()
                val newlyUnlockedWorld = (nowUnlockedWorlds - prevUnlockedWorlds).firstOrNull()

                if (newlyUnlockedWorld != null) {
                    audioService.playWorldUnlock()
                } else {
                    audioService.playLessonComplete()
                }

                persistProgress(updated)
                _uiState.update {
                    it.copy(
                        activeSession = session.copy(
                            isCompleted = true,
                            earnedRubies = totalRubies,
                            chestBonusRubies = chestBonusRubies,
                            wordsPracticedCount = wordsCount,
                            streakIncreasedToday = firstPracticeToday,
                            newlyUnlockedWorldId = newlyUnlockedWorld
                        )
                    )
                }
            }
        }
    }

    private fun applyActivityProgress(
        rubyBonus: Int,
        countsAsLesson: Boolean,
        isPerfect: Boolean,
        extraTransform: (UserProgress) -> UserProgress = { it }
    ) {
        val current = _uiState.value.progress
        val today = todayDateKey()
        val yesterday = offsetDateKey(-1)
        val firstPracticeToday = current.lastPracticeDate != today

        val newStreak = when {
            !firstPracticeToday -> current.streakDays.coerceAtLeast(1)
            current.lastPracticeDate == yesterday || current.frozenDates.contains(yesterday) -> current.streakDays + 1
            else -> 1
        }

        val updated = extraTransform(
            current.copy(
                rubies = current.rubies + rubyBonus,
                lastPracticeDate = today,
                streakDays = newStreak,
                streakHistoryDates = current.streakHistoryDates + today,
                dailyQuestDate = today,
                dailyLessonsDone = (if (current.dailyQuestDate == today) current.dailyLessonsDone else 0) + if (countsAsLesson) 1 else 0,
                dailyPerfectLessons = (if (current.dailyQuestDate == today) current.dailyPerfectLessons else 0) + if (isPerfect) 1 else 0
            )
        )
        persistProgress(updated)
    }

    fun closeSession() {
        val unlockedWorld = _uiState.value.activeSession?.newlyUnlockedWorldId
        speechService.resetState()
        _uiState.update {
            it.copy(
                activeSession = null,
                pendingWorldCelebrationId = unlockedWorld ?: it.pendingWorldCelebrationId
            )
        }
    }

    private fun persistProgress(progress: UserProgress) {
        _uiState.update { it.copy(progress = progress) }
        viewModelScope.launch {
            storageService.saveProgress(progress)
        }
    }

    private fun persistSettings(settings: UserSettings) {
        _uiState.update { it.copy(settings = settings) }
        viewModelScope.launch {
            storageService.saveSettings(settings)
        }
    }

    override fun onCleared() {
        super.onCleared()
        audioService.release()
        speechService.release()
    }

    companion object {
        fun todayDateKey(): String = offsetDateKey(0)

        fun offsetDateKey(daysOffset: Int): String {
            val cal = Calendar.getInstance()
            cal.add(Calendar.DAY_OF_YEAR, daysOffset)
            val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
            return sdf.format(cal.time)
        }

        /**
         * REAL Placement Engine:
         * - ZERO: Starts at World 1, Chapter 1, Lesson 1 (no pre-placed lessons).
         * - SOME_WORDS: Places past Chapter 1 (Lessons 1..15), starts at World 1, Chapter 2 (Lesson 16),
         *   and adds Chapter 1 foundational vocabulary to learnedWordIds.
         * - BASIC_CONVERSATION: Places past World 1 (Lessons 1..45), unlocks World 2 immediately,
         *   starts at World 2, Chapter 4 (Lesson 46), and adds Chapters 1..3 vocabulary to learnedWordIds.
         */
        fun applyLevelPlacement(current: UserProgress, level: CurrentLevel): Pair<UserProgress, Int> {
            return when (level) {
                CurrentLevel.ZERO -> {
                    current.copy(
                        level = level,
                        placedLessonIds = emptySet()
                    ) to 1
                }
                CurrentLevel.SOME_WORDS -> {
                    val ch1Vocab = CurriculumData.chaptersById[1]?.vocabulary?.map { it.id }.orEmpty()
                    current.copy(
                        level = level,
                        placedLessonIds = (1..15).toSet(),
                        learnedWordIds = current.learnedWordIds + ch1Vocab
                    ) to 1
                }
                CurrentLevel.BASIC_CONVERSATION -> {
                    val w1Vocab = (1..3).flatMap { chId ->
                        CurriculumData.chaptersById[chId]?.vocabulary?.map { it.id }.orEmpty()
                    }
                    current.copy(
                        level = level,
                        placedLessonIds = (1..45).toSet(),
                        learnedWordIds = current.learnedWordIds + w1Vocab
                    ) to 2
                }
            }
        }

        fun buildDailyQuests(p: UserProgress): List<DailyQuestItem> {
            val today = todayDateKey()
            val lessonsToday = if (p.dailyQuestDate == today) p.dailyLessonsDone else 0
            val perfectToday = if (p.dailyQuestDate == today) p.dailyPerfectLessons else 0

            return listOf(
                DailyQuestItem(
                    id = "q_lesson_1",
                    titleFa = "۱ مرحله یا تمرین امروز کامل کن",
                    titleDa = "Fuldfør 1 trin eller øvelse i dag",
                    current = lessonsToday.coerceAtMost(1),
                    target = 1,
                    rubyReward = 20,
                    emoji = "🔥"
                ),
                DailyQuestItem(
                    id = "q_lessons_2",
                    titleFa = "۲ مرحله یا تمرین کامل کن",
                    titleDa = "Gennemfør 2 trin eller øvelser",
                    current = lessonsToday.coerceAtMost(2),
                    target = 2,
                    rubyReward = 35,
                    emoji = "🎯"
                ),
                DailyQuestItem(
                    id = "q_perfect_1",
                    titleFa = "۱ تمرین بی‌نقص بدون اشتباه کامل کن",
                    titleDa = "Fuldfør 1 fejlfri øvelse",
                    current = perfectToday.coerceAtMost(1),
                    target = 1,
                    rubyReward = 45,
                    emoji = "💎"
                )
            )
        }
    }
}
