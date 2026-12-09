package com.example.model

enum class AppLanguage {
    FA, // Persian (default, RTL)
    DA  // Danish (LTR)
}

enum class LearningGoal(val id: String) {
    MIGRATION("migration"),
    STUDY("study"),
    WORK("work"),
    TRAVEL("travel"),
    CULTURE("culture"),
    BRAIN("brain");

    companion object {
        fun fromId(id: String): LearningGoal = entries.find { it.id == id } ?: MIGRATION
    }
}

enum class CurrentLevel(val id: String) {
    ZERO("zero"),
    SOME_WORDS("some_words"),
    BASIC_CONVERSATION("basic_conversation");

    companion object {
        fun fromId(id: String): CurrentLevel = entries.find { it.id == id } ?: ZERO
    }
}

enum class DailyGoalOption(val minutes: Int, val xpTarget: Int, val suggestedLessons: Int) {
    LIGHT(5, 30, 1),
    REGULAR(10, 60, 2),
    SERIOUS(15, 100, 3),
    PRO(20, 150, 5);

    companion object {
        fun fromMinutes(minutes: Int): DailyGoalOption =
            entries.find { it.minutes == minutes } ?: REGULAR
    }
}

enum class HugoMood {
    IDLE,
    CHEER,
    EMPATHY,
    LISTENING,
    PLANNING
}

enum class WorldAccessory {
    VILLAGE_SCARF,
    COPENHAGEN_BIKE,
    UNIVERSITY_BOOKS,
    CASTLE_KEY,
    AURORA_CROWN
}

enum class LessonType {
    VOCABULARY,          // Steps 1-4
    PRONUNCIATION_CHEST, // Step 5
    GRAMMAR_BUILDER,     // Steps 6-9
    DIALOGUE_CHEST,      // Step 10
    MIXED_PRACTICE,      // Steps 11-14
    CHAPTER_FINAL_EXAM   // Step 15
}

data class VocabItem(
    val id: String,
    val chapterId: Int,
    val danish: String,
    val phoneticFa: String,
    val persian: String,
    val emoji: String
)

data class SentenceItem(
    val id: String,
    val chapterId: Int,
    val danish: String,
    val persian: String,
    val danishTokens: List<String>,
    val persianTokens: List<String>,
    val blankAnswer: String,
    val blankDistractors: List<String>,
    val phoneticFa: String
)

data class DialogueTurn(
    val speakerDa: String,
    val speakerFa: String,
    val avatarEmoji: String,
    val danish: String,
    val persian: String,
    val phoneticFa: String
)

data class GrammarNote(
    val titleFa: String,
    val titleDa: String,
    val bodyFa: String,
    val bodyDa: String,
    val exampleDa: String,
    val exampleFa: String
)

data class ChapterInfo(
    val id: Int, // 1..15
    val worldId: Int, // 1..5
    val orderInWorld: Int, // 1..3
    val titleFa: String,
    val titleDa: String,
    val subtitleFa: String,
    val subtitleDa: String,
    val grammarNotes: List<GrammarNote>,
    val vocabulary: List<VocabItem>,
    val sentences: List<SentenceItem>,
    val dialogue: List<DialogueTurn>
)

data class WorldInfo(
    val id: Int, // 1..5
    val titleFa: String,
    val titleDa: String,
    val themeDescFa: String,
    val themeDescDa: String,
    val accessory: WorldAccessory,
    val chapterIds: List<Int>
)

data class LessonNode(
    val id: Int, // 1..225
    val worldId: Int,
    val chapterId: Int,
    val stepInChapter: Int, // 1..15
    val type: LessonType,
    val titleFa: String,
    val titleDa: String,
    val xpReward: Int
)

sealed class Exercise(val id: String, val relatedWordId: String? = null) {
    data class WordCard(
        val exerciseId: String,
        val vocab: VocabItem
    ) : Exercise(exerciseId, vocab.id)

    data class WordBank(
        val exerciseId: String,
        val promptText: String,
        val promptIsDanish: Boolean,
        val promptPhoneticFa: String,
        val targetTokens: List<String>,
        val bankTokens: List<String>,
        val answerIsDanish: Boolean,
        val fullAnswerText: String,
        val wordId: String? = null
    ) : Exercise(exerciseId, wordId)

    data class ListeningChoice(
        val exerciseId: String,
        val audioDanish: String,
        val audioPhoneticFa: String,
        val promptEmoji: String,
        val options: List<ChoiceOption>,
        val correctIndex: Int,
        val wordId: String? = null
    ) : Exercise(exerciseId, wordId)

    data class MatchingPairs(
        val exerciseId: String,
        val pairs: List<VocabItem>
    ) : Exercise(exerciseId, pairs.firstOrNull()?.id)

    data class FillBlank(
        val exerciseId: String,
        val sentenceBeforeBlank: String,
        val sentenceAfterBlank: String,
        val fullDanishSentence: String,
        val persianTranslation: String,
        val options: List<String>,
        val correctAnswer: String,
        val wordId: String? = null
    ) : Exercise(exerciseId, wordId)

    data class SpeechPractice(
        val exerciseId: String,
        val targetDanish: String,
        val persianMeaning: String,
        val phoneticFa: String,
        val wordId: String? = null
    ) : Exercise(exerciseId, wordId)
}

data class ChoiceOption(
    val text: String,
    val isDanish: Boolean
)

data class WordMatchStatus(
    val word: String,
    val isMatched: Boolean
)

data class SpeechEvaluation(
    val recognizedText: String,
    val similarityPercent: Int,
    val passed: Boolean,
    val wordStatuses: List<WordMatchStatus>
)

data class UserSettings(
    val language: AppLanguage = AppLanguage.FA,
    val soundEffectsEnabled: Boolean = true,
    val wordTtsEnabled: Boolean = true,
    val micExercisesEnabled: Boolean = true
)

data class UserProgress(
    val onboardingCompleted: Boolean = false,
    val goal: LearningGoal = LearningGoal.MIGRATION,
    val level: CurrentLevel = CurrentLevel.ZERO,
    val dailyMinutes: Int = 10,
    val totalXp: Int = 0,
    val todayXp: Int = 0,
    val lastPracticeDate: String = "",
    val streakDays: Int = 0,
    val streakHistoryDates: Set<String> = emptySet(),
    val frozenDates: Set<String> = emptySet(),
    val hearts: Int = 5,
    val completedLessonIds: Set<Int> = emptySet(),
    val legendaryLessonIds: Set<Int> = emptySet(),
    val mistakeWordIds: Set<String> = emptySet(),
    val learnedWordIds: Set<String> = emptySet(),
    val pronunciationPassedCount: Int = 0,
    val chestClaimedLessonIds: Set<Int> = emptySet(),
    // Pro gamification economy & retention
    val rubies: Int = 120,
    val streakFreezes: Int = 1,
    val claimedStreakGoals: Set<Int> = emptySet(),
    val xpBoostUntilEpochMs: Long = 0L,
    val ownedHugoAccessories: Set<String> = emptySet(),
    val equippedHugoAccessory: String = "",
    val timeBoosterCount: Int = 0,
    // Weekly Leagues & Quests
    val weeklyXp: Int = 0,
    val leagueTier: Int = 0, // 0=Bronze, 1=Silver, 2=Gold, 3=Ruby, 4=Diamond
    val dailyQuestDate: String = "",
    val dailyLessonsDone: Int = 0,
    val dailyPerfectLessons: Int = 0,
    val claimedDailyQuestIds: Set<String> = emptySet(),
    val monthlyQuestsCompleted: Int = 0,
    val monthlyBadgeClaimed: Boolean = false,
    // Stories & Roleplays
    val completedStoryIds: Set<String> = emptySet(),
    val completedRoleplayIds: Set<String> = emptySet()
)

data class BadgeInfo(
    val id: String,
    val titleFa: String,
    val titleDa: String,
    val descFa: String,
    val descDa: String,
    val emoji: String,
    val isUnlocked: Boolean
)

data class StreakGoalReward(
    val targetDays: Int,
    val rubyReward: Int,
    val titleFa: String,
    val titleDa: String,
    val emoji: String
)

data class HugoShopAccessory(
    val id: String,
    val titleFa: String,
    val titleDa: String,
    val descFa: String,
    val descDa: String,
    val priceRubies: Int,
    val emoji: String
)

data class InteractiveStory(
    val id: String,
    val titleFa: String,
    val titleDa: String,
    val subtitleFa: String,
    val subtitleDa: String,
    val emoji: String,
    val levelTagFa: String,
    val levelTagDa: String,
    val xpReward: Int,
    val steps: List<StoryStep>
)

sealed class StoryStep {
    data class Line(
        val speakerFa: String,
        val speakerDa: String,
        val avatarEmoji: String,
        val danishText: String,
        val persianTranslation: String
    ) : StoryStep()

    data class Question(
        val promptFa: String,
        val promptDa: String,
        val optionsFa: List<String>,
        val optionsDa: List<String>,
        val correctIndex: Int
    ) : StoryStep()
}

data class RoleplayScenario(
    val id: String,
    val titleFa: String,
    val titleDa: String,
    val settingFa: String,
    val settingDa: String,
    val partnerNameFa: String,
    val partnerNameDa: String,
    val partnerEmoji: String,
    val xpReward: Int,
    val turns: List<RoleplayTurn>
)

data class RoleplayTurn(
    val partnerDanish: String,
    val partnerPersian: String,
    val promptFa: String,
    val promptDa: String,
    val choices: List<RoleplayChoice>,
    val correctIndex: Int
)

data class RoleplayChoice(
    val danish: String,
    val persian: String,
    val feedbackFa: String,
    val feedbackDa: String
)

data class LeagueCompetitor(
    val nameFa: String,
    val nameDa: String,
    val avatarEmoji: String,
    val weeklyXp: Int,
    val isCurrentUser: Boolean = false
)

data class DailyQuestItem(
    val id: String,
    val titleFa: String,
    val titleDa: String,
    val current: Int,
    val target: Int,
    val rubyReward: Int,
    val grantsXpBoost: Boolean,
    val emoji: String
)

enum class MainTab {
    HOME,
    PRACTICE,
    LEAGUE,
    PROFILE,
    SETTINGS
}
