package com.example.data

import android.content.Context
import com.example.model.CurrentLevel
import com.example.model.LearningGoal
import com.example.model.VocabItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext
import java.io.BufferedReader
import java.io.InputStreamReader
import java.util.zip.GZIPInputStream

data class LexiconEntry(
    val id: String,
    val danish: String,
    val persian: String,
    val phoneticFa: String,
    val posFa: String,
    val posDa: String,
    val category: String,
    val level: Int,
    val emoji: String
) {
    fun toVocabItem(chapterId: Int = 0): VocabItem = VocabItem(
        id = id,
        chapterId = chapterId,
        danish = danish,
        phoneticFa = phoneticFa,
        persian = persian,
        emoji = emoji
    )
}

data class LexiconCategoryMeta(
    val id: String,
    val titleFa: String,
    val titleDa: String,
    val emoji: String
)

/**
 * High-performance in-memory repository for the 20,000+ Danish-to-Persian lexicon
 * loaded asynchronously from assets/dano_lexicon.tsv.gz.
 */
object LexiconRepository {

    private val _entries = MutableStateFlow<List<LexiconEntry>>(emptyList())
    val entries: StateFlow<List<LexiconEntry>> = _entries.asStateFlow()

    private val _isLoaded = MutableStateFlow(false)
    val isLoaded: StateFlow<Boolean> = _isLoaded.asStateFlow()

    @Volatile
    private var byDanishLower: Map<String, LexiconEntry> = emptyMap()

    @Volatile
    private var byIdMap: Map<String, LexiconEntry> = emptyMap()

    @Volatile
    private var byCategoryMap: Map<String, List<LexiconEntry>> = emptyMap()

    val categories: List<LexiconCategoryMeta> = listOf(
        LexiconCategoryMeta("all", "همه واژگان", "Alle ord", "📚"),
        LexiconCategoryMeta("basics", "پایه و سلام", "Grundord", "👋"),
        LexiconCategoryMeta("daily", "روزمره و زمان", "Hverdag", "☀️"),
        LexiconCategoryMeta("food", "خوراکی و نوشیدنی", "Mad og drikke", "🍽️"),
        LexiconCategoryMeta("family", "خانواده و افراد", "Familie", "👨‍👩‍👧"),
        LexiconCategoryMeta("home", "خانه و زندگی", "Hjem og bolig", "🏠"),
        LexiconCategoryMeta("work", "کار و مشاغل", "Arbejde", "💼"),
        LexiconCategoryMeta("study", "تحصیل و دانش", "Studier", "🎓"),
        LexiconCategoryMeta("travel", "سفر و حمل‌ونقل", "Rejse og trafik", "🚆"),
        LexiconCategoryMeta("health", "سلامت و بدن", "Sundhed", "🩺"),
        LexiconCategoryMeta("nature", "طبیعت و آب‌وهوا", "Natur og vejr", "🌿"),
        LexiconCategoryMeta("city", "شهر و جامعه", "By og samfund", "🏙️"),
        LexiconCategoryMeta("clothing", "پوشاک و خرید", "Tøj og indkøb", "🛍️"),
        LexiconCategoryMeta("tech", "فناوری و رسانه", "Teknologi", "💻"),
        LexiconCategoryMeta("culture", "فرهنگ و احساسات", "Kultur", "🕯️"),
        LexiconCategoryMeta("finance", "مالی و اقتصاد", "Økonomi", "💰"),
        LexiconCategoryMeta("numbers", "اعداد و شمارش", "Tal", "🔢")
    )

    val totalCount: Int
        get() = _entries.value.size

    suspend fun ensureLoaded(context: Context) {
        if (_isLoaded.value) return
        withContext(Dispatchers.IO) {
            if (_isLoaded.value) return@withContext
            val loaded = ArrayList<LexiconEntry>(20_500)
            val lowerIndex = HashMap<String, LexiconEntry>(26_000)
            val idIndex = HashMap<String, LexiconEntry>(26_000)
            val catGroups = HashMap<String, MutableList<LexiconEntry>>()

            try {
                context.assets.open("dano_lexicon.tsv.gz").use { raw ->
                    GZIPInputStream(raw).use { gz ->
                        BufferedReader(InputStreamReader(gz, Charsets.UTF_8)).use { br ->
                            var line = br.readLine()
                            while (line != null) {
                                val parts = line.split('\t')
                                if (parts.size >= 9) {
                                    val entry = LexiconEntry(
                                        id = parts[0],
                                        danish = parts[1],
                                        persian = parts[2],
                                        phoneticFa = parts[3],
                                        posFa = parts[4],
                                        posDa = parts[5],
                                        category = parts[6],
                                        level = parts[7].toIntOrNull() ?: 1,
                                        emoji = parts[8]
                                    )
                                    loaded.add(entry)
                                    lowerIndex[entry.danish.lowercase()] = entry
                                    idIndex[entry.id] = entry
                                    catGroups.getOrPut(entry.category) { mutableListOf() }.add(entry)
                                }
                                line = br.readLine()
                            }
                        }
                    }
                }
            } catch (_: Exception) {
                // Graceful fallback to core curriculum vocabulary if asset stream is unavailable
                CurriculumData.allVocabulary.forEachIndexed { idx, v ->
                    val entry = LexiconEntry(
                        id = v.id,
                        danish = v.danish,
                        persian = v.persian,
                        phoneticFa = v.phoneticFa,
                        posFa = "واژه",
                        posDa = "Ord",
                        category = "basics",
                        level = ((v.chapterId - 1) / 3) + 1,
                        emoji = v.emoji
                    )
                    loaded.add(entry)
                    lowerIndex[entry.danish.lowercase()] = entry
                    idIndex[entry.id] = entry
                    catGroups.getOrPut("basics") { mutableListOf() }.add(entry)
                }
            }

            byDanishLower = lowerIndex
            byIdMap = idIndex
            byCategoryMap = catGroups
            _entries.value = loaded
            _isLoaded.value = true
        }
    }

    fun findById(id: String): LexiconEntry? = byIdMap[id]

    fun lookupPersianMeaning(danishWord: String): String? {
        val clean = danishWord.trim()
            .trim(',', '.', '!', '?', '«', '»', '"', '\'', ':', ';', '(', ')')
            .lowercase()
        if (clean.isBlank()) return null
        byDanishLower[clean]?.let { return it.persian }

        // Common Danish suffix stripping fallback
        val suffixes = listOf("erne", "ene", "et", "en", "er", "e", "s")
        for (suf in suffixes) {
            if (clean.length > suf.length + 2 && clean.endsWith(suf)) {
                val stem = clean.removeSuffix(suf)
                byDanishLower[stem]?.let { return it.persian }
                byDanishLower[stem + "e"]?.let { return it.persian }
            }
        }
        return null
    }

    fun search(
        query: String,
        category: String = "all",
        maxLevel: Int = 5,
        limit: Int = 250
    ): List<LexiconEntry> {
        val source = if (category == "all") {
            _entries.value
        } else {
            byCategoryMap[category].orEmpty()
        }
        val q = query.trim().lowercase()
        if (q.isEmpty()) {
            return if (maxLevel >= 5) {
                source.take(limit)
            } else {
                source.asSequence().filter { it.level <= maxLevel }.take(limit).toList()
            }
        }

        // Prioritize prefix matches on Danish or Persian, then substring matches
        val prefixMatches = mutableListOf<LexiconEntry>()
        val containsMatches = mutableListOf<LexiconEntry>()
        for (item in source) {
            if (item.level > maxLevel) continue
            val daLower = item.danish.lowercase()
            val faLower = item.persian.lowercase()
            if (daLower.startsWith(q) || faLower.startsWith(q)) {
                prefixMatches.add(item)
                if (prefixMatches.size >= limit) break
            } else if (
                daLower.contains(q) ||
                faLower.contains(q) ||
                item.phoneticFa.contains(q, ignoreCase = true)
            ) {
                if (containsMatches.size < limit) {
                    containsMatches.add(item)
                }
            }
        }
        return (prefixMatches + containsMatches).take(limit)
    }

    /**
     * Returns authentic domain-specific vocabulary tailored to the user's chosen LearningGoal & CurrentLevel!
     */
    fun vocabForGoal(
        goal: LearningGoal,
        level: CurrentLevel,
        count: Int = 12,
        seed: Int = 0
    ): List<VocabItem> {
        val targetCats = when (goal) {
            LearningGoal.MIGRATION -> listOf("home", "city", "health", "daily")
            LearningGoal.STUDY -> listOf("study", "basics", "tech")
            LearningGoal.WORK -> listOf("work", "finance", "tech")
            LearningGoal.TRAVEL -> listOf("travel", "food", "city")
            LearningGoal.CULTURE -> listOf("culture", "family", "food")
            LearningGoal.BRAIN -> listOf("nature", "study", "numbers", "culture")
        }
        val maxLvl = when (level) {
            CurrentLevel.ZERO -> 1
            CurrentLevel.SOME_WORDS -> 2
            CurrentLevel.BASIC_CONVERSATION -> 4
        }
        // Prefer clean base/lemma words (non-definite, non-compound first for beginners)
        val pool = targetCats.flatMap { cat ->
            byCategoryMap[cat].orEmpty().filter { entry ->
                entry.level <= maxLvl &&
                    !entry.danish.contains(' ') &&
                    (level != CurrentLevel.ZERO || !entry.posFa.contains("معرفه") && !entry.posFa.contains("ترکیبی"))
            }
        }
        if (pool.isEmpty()) {
            return CurriculumData.chapters.first().vocabulary.take(count)
        }
        val rng = kotlin.random.Random(seed + goal.ordinal * 97 + level.ordinal * 31)
        return pool.shuffled(rng).distinctBy { it.danish.lowercase() }.take(count).map { it.toVocabItem() }
    }
}
