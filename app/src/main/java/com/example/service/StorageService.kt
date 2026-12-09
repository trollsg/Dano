package com.example.service

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.AppLanguage
import com.example.model.CurrentLevel
import com.example.model.LearningGoal
import com.example.model.UserProgress
import com.example.model.UserSettings
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject

private val Context.danoDataStore by preferencesDataStore(name = "dano_local_store")

class StorageService(private val context: Context) {

    private object Keys {
        val PROGRESS_JSON = stringPreferencesKey("progress_json")
        val LANGUAGE = stringPreferencesKey("ui_language")
        val SOUND_FX = booleanPreferencesKey("sound_fx")
        val WORD_TTS = booleanPreferencesKey("word_tts")
        val MIC_ENABLED = booleanPreferencesKey("mic_enabled")
    }

    val progressFlow: Flow<UserProgress> = context.danoDataStore.data.map { prefs ->
        parseProgress(prefs[Keys.PROGRESS_JSON])
    }

    val settingsFlow: Flow<UserSettings> = context.danoDataStore.data.map { prefs ->
        val lang = if (prefs[Keys.LANGUAGE] == "DA") AppLanguage.DA else AppLanguage.FA
        UserSettings(
            language = lang,
            soundEffectsEnabled = prefs[Keys.SOUND_FX] ?: true,
            wordTtsEnabled = prefs[Keys.WORD_TTS] ?: true,
            micExercisesEnabled = prefs[Keys.MIC_ENABLED] ?: true
        )
    }

    suspend fun saveProgress(progress: UserProgress) {
        context.danoDataStore.edit { prefs ->
            prefs[Keys.PROGRESS_JSON] = encodeProgress(progress)
        }
    }

    suspend fun saveSettings(settings: UserSettings) {
        context.danoDataStore.edit { prefs ->
            prefs[Keys.LANGUAGE] = if (settings.language == AppLanguage.DA) "DA" else "FA"
            prefs[Keys.SOUND_FX] = settings.soundEffectsEnabled
            prefs[Keys.WORD_TTS] = settings.wordTtsEnabled
            prefs[Keys.MIC_ENABLED] = settings.micExercisesEnabled
        }
    }

    suspend fun resetAllProgress() {
        context.danoDataStore.edit { prefs ->
            prefs.remove(Keys.PROGRESS_JSON)
        }
    }

    private fun encodeProgress(p: UserProgress): String {
        val obj = JSONObject()
        obj.put("onboardingCompleted", p.onboardingCompleted)
        obj.put("goal", p.goal.id)
        obj.put("level", p.level.id)
        obj.put("dailyMinutes", p.dailyMinutes)
        obj.put("totalXp", p.totalXp)
        obj.put("todayXp", p.todayXp)
        obj.put("lastPracticeDate", p.lastPracticeDate)
        obj.put("streakDays", p.streakDays)
        obj.put("streakHistoryDates", JSONArray(p.streakHistoryDates.toList()))
        obj.put("frozenDates", JSONArray(p.frozenDates.toList()))
        obj.put("hearts", p.hearts)
        obj.put("completedLessonIds", JSONArray(p.completedLessonIds.toList()))
        obj.put("legendaryLessonIds", JSONArray(p.legendaryLessonIds.toList()))
        obj.put("mistakeWordIds", JSONArray(p.mistakeWordIds.toList()))
        obj.put("learnedWordIds", JSONArray(p.learnedWordIds.toList()))
        obj.put("pronunciationPassedCount", p.pronunciationPassedCount)
        obj.put("chestClaimedLessonIds", JSONArray(p.chestClaimedLessonIds.toList()))

        obj.put("rubies", p.rubies)
        obj.put("streakFreezes", p.streakFreezes)
        obj.put("claimedStreakGoals", JSONArray(p.claimedStreakGoals.toList()))
        obj.put("xpBoostUntilEpochMs", p.xpBoostUntilEpochMs)
        obj.put("ownedHugoAccessories", JSONArray(p.ownedHugoAccessories.toList()))
        obj.put("equippedHugoAccessory", p.equippedHugoAccessory)
        obj.put("timeBoosterCount", p.timeBoosterCount)

        obj.put("weeklyXp", p.weeklyXp)
        obj.put("leagueTier", p.leagueTier)
        obj.put("dailyQuestDate", p.dailyQuestDate)
        obj.put("dailyLessonsDone", p.dailyLessonsDone)
        obj.put("dailyPerfectLessons", p.dailyPerfectLessons)
        obj.put("claimedDailyQuestIds", JSONArray(p.claimedDailyQuestIds.toList()))
        obj.put("monthlyQuestsCompleted", p.monthlyQuestsCompleted)
        obj.put("monthlyBadgeClaimed", p.monthlyBadgeClaimed)

        obj.put("completedStoryIds", JSONArray(p.completedStoryIds.toList()))
        obj.put("completedRoleplayIds", JSONArray(p.completedRoleplayIds.toList()))
        return obj.toString()
    }

    private fun parseProgress(raw: String?): UserProgress {
        if (raw.isNullOrBlank()) return UserProgress()
        return try {
            val obj = JSONObject(raw)
            UserProgress(
                onboardingCompleted = obj.optBoolean("onboardingCompleted", false),
                goal = LearningGoal.fromId(obj.optString("goal", "migration")),
                level = CurrentLevel.fromId(obj.optString("level", "zero")),
                dailyMinutes = obj.optInt("dailyMinutes", 10),
                totalXp = obj.optInt("totalXp", 0),
                todayXp = obj.optInt("todayXp", 0),
                lastPracticeDate = obj.optString("lastPracticeDate", ""),
                streakDays = obj.optInt("streakDays", 0),
                streakHistoryDates = readStringSet(obj.optJSONArray("streakHistoryDates")),
                frozenDates = readStringSet(obj.optJSONArray("frozenDates")),
                hearts = obj.optInt("hearts", 5).coerceIn(0, 5),
                completedLessonIds = readIntSet(obj.optJSONArray("completedLessonIds")),
                legendaryLessonIds = readIntSet(obj.optJSONArray("legendaryLessonIds")),
                mistakeWordIds = readStringSet(obj.optJSONArray("mistakeWordIds")),
                learnedWordIds = readStringSet(obj.optJSONArray("learnedWordIds")),
                pronunciationPassedCount = obj.optInt("pronunciationPassedCount", 0),
                chestClaimedLessonIds = readIntSet(obj.optJSONArray("chestClaimedLessonIds")),
                rubies = obj.optInt("rubies", 120),
                streakFreezes = obj.optInt("streakFreezes", 1).coerceIn(0, 2),
                claimedStreakGoals = readIntSet(obj.optJSONArray("claimedStreakGoals")),
                xpBoostUntilEpochMs = obj.optLong("xpBoostUntilEpochMs", 0L),
                ownedHugoAccessories = readStringSet(obj.optJSONArray("ownedHugoAccessories")),
                equippedHugoAccessory = obj.optString("equippedHugoAccessory", ""),
                timeBoosterCount = obj.optInt("timeBoosterCount", 0),
                weeklyXp = obj.optInt("weeklyXp", 0),
                leagueTier = obj.optInt("leagueTier", 0).coerceIn(0, 4),
                dailyQuestDate = obj.optString("dailyQuestDate", ""),
                dailyLessonsDone = obj.optInt("dailyLessonsDone", 0),
                dailyPerfectLessons = obj.optInt("dailyPerfectLessons", 0),
                claimedDailyQuestIds = readStringSet(obj.optJSONArray("claimedDailyQuestIds")),
                monthlyQuestsCompleted = obj.optInt("monthlyQuestsCompleted", 0),
                monthlyBadgeClaimed = obj.optBoolean("monthlyBadgeClaimed", false),
                completedStoryIds = readStringSet(obj.optJSONArray("completedStoryIds")),
                completedRoleplayIds = readStringSet(obj.optJSONArray("completedRoleplayIds"))
            )
        } catch (_: Exception) {
            UserProgress()
        }
    }

    private fun readStringSet(arr: JSONArray?): Set<String> {
        if (arr == null) return emptySet()
        val set = mutableSetOf<String>()
        for (i in 0 until arr.length()) {
            set.add(arr.optString(i))
        }
        return set
    }

    private fun readIntSet(arr: JSONArray?): Set<Int> {
        if (arr == null) return emptySet()
        val set = mutableSetOf<Int>()
        for (i in 0 until arr.length()) {
            set.add(arr.optInt(i))
        }
        return set
    }
}
