package com.example.data

import com.example.model.AppLanguage
import com.example.model.ChapterInfo
import com.example.model.ChoiceOption
import com.example.model.CurrentLevel
import com.example.model.DailyGoalOption
import com.example.model.Exercise
import com.example.model.LearningGoal
import com.example.model.LessonNode
import com.example.model.LessonType
import com.example.model.SentenceItem
import com.example.model.VocabItem
import kotlin.random.Random

object ExerciseGenerator {

    fun generateForLesson(
        lesson: LessonNode,
        includeMicExercises: Boolean,
        isLegendary: Boolean = false,
        userLevel: CurrentLevel = CurrentLevel.ZERO,
        goal: LearningGoal = LearningGoal.MIGRATION,
        dailyOption: DailyGoalOption = DailyGoalOption.REGULAR
    ): List<Exercise> {
        val chapter = CurriculumData.chaptersById[lesson.chapterId]
            ?: CurriculumData.chapters.first()
        val seed = lesson.id * 7919 + chapter.id * 31 + userLevel.ordinal * 13 +
            goal.ordinal * 7 + if (isLegendary) 997 else 0
        val rng = Random(seed)
        val vocabs = chapter.vocabulary
        val sentences = chapter.sentences
        val targetCount = dailyOption.exercisesPerLesson

        if (isLegendary) {
            return buildLegendaryChallenge(lesson, chapter, vocabs, sentences, includeMicExercises, rng)
        }

        return when (lesson.type) {
            LessonType.VOCABULARY -> buildVocabularyLesson(
                lesson = lesson,
                vocabs = vocabs,
                sentences = sentences,
                includeMic = includeMicExercises,
                userLevel = userLevel,
                targetCount = targetCount,
                rng = rng
            )
            LessonType.PRONUNCIATION_CHEST -> buildPronunciationChestLesson(
                lesson = lesson,
                vocabs = vocabs,
                includeMic = includeMicExercises,
                userLevel = userLevel,
                targetCount = targetCount,
                rng = rng
            )
            LessonType.GRAMMAR_BUILDER -> buildGrammarLesson(
                lesson = lesson,
                vocabs = vocabs,
                sentences = sentences,
                userLevel = userLevel,
                targetCount = targetCount,
                rng = rng
            )
            LessonType.DIALOGUE_CHEST -> buildDialogueLesson(
                lesson = lesson,
                chapter = chapter,
                vocabs = vocabs,
                sentences = sentences,
                includeMic = includeMicExercises,
                targetCount = targetCount,
                rng = rng
            )
            LessonType.MIXED_PRACTICE -> buildMixedLesson(
                lesson = lesson,
                vocabs = vocabs,
                sentences = sentences,
                includeMic = includeMicExercises,
                userLevel = userLevel,
                goal = goal,
                targetCount = targetCount,
                rng = rng
            )
            LessonType.CHAPTER_FINAL_EXAM -> buildChapterFinalExam(
                chapter = chapter,
                vocabs = vocabs,
                sentences = sentences,
                includeMic = includeMicExercises,
                rng = rng
            )
        }
    }

    /**
     * Real Goal-Tailored Practice Session powered by the 20,000+ LexiconRepository!
     * Strictly follows Teach-Before-Test ordering and honors user's DailyGoalOption exercise count.
     */
    fun generateGoalFocusSession(
        goal: LearningGoal,
        userLevel: CurrentLevel,
        dailyOption: DailyGoalOption,
        includeMicExercises: Boolean,
        seed: Int = (System.currentTimeMillis() / 1000L).toInt()
    ): List<Exercise> {
        val rng = Random(seed)
        val rawPool = LexiconRepository.vocabForGoal(goal, userLevel, count = 8, seed = seed)
        val pool = if (rawPool.size >= 4) rawPool else CurriculumData.chapters.first().vocabulary.take(6)
        val targetCount = dailyOption.exercisesPerLesson
        val list = mutableListOf<Exercise>()

        val w0 = pool[0]
        val w1 = pool[1 % pool.size]
        val w2 = pool[2 % pool.size]
        val w3 = pool[3 % pool.size]

        // Teach-before-test sequence tailored to user's CurrentLevel
        if (userLevel == CurrentLevel.ZERO) {
            list.add(Exercise.WordCard("gf_wc0", w0))
            list.add(makeListeningChoice("gf_lc0", w0, pool, rng))
            list.add(Exercise.WordCard("gf_wc1", w1))
            list.add(makeSingleWordBank("gf_wb0", w0, pool, toDanish = true, rng = rng))
            list.add(Exercise.WordCard("gf_wc2", w2))
            list.add(Exercise.MatchingPairs("gf_mp1", listOf(w0, w1, w2).distinctBy { it.id }))
            list.add(makeListeningChoice("gf_lc1", w1, pool, rng))
            list.add(Exercise.WordCard("gf_wc3", w3))
            list.add(makeSingleWordBank("gf_wb1", w2, pool, toDanish = false, rng = rng))
            if (includeMicExercises) {
                list.add(makeSpeechForVocab("gf_sp0", w0))
            } else {
                list.add(Exercise.MatchingPairs("gf_mp2", listOf(w0, w1, w2, w3).distinctBy { it.id }))
            }
        } else if (userLevel == CurrentLevel.SOME_WORDS) {
            list.add(Exercise.WordCard("gf_wc0", w0))
            list.add(Exercise.WordCard("gf_wc1", w1))
            list.add(makeListeningChoice("gf_lc0", w0, pool, rng))
            list.add(makeSingleWordBank("gf_wb0", w1, pool, toDanish = true, rng = rng))
            list.add(Exercise.WordCard("gf_wc2", w2))
            list.add(Exercise.MatchingPairs("gf_mp1", listOf(w0, w1, w2).distinctBy { it.id }))
            list.add(makeSingleWordBank("gf_wb1", w2, pool, toDanish = true, rng = rng))
            list.add(Exercise.WordCard("gf_wc3", w3))
            list.add(makeListeningChoice("gf_lc1", w3, pool, rng))
            if (includeMicExercises) {
                list.add(makeSpeechForVocab("gf_sp0", w1))
            } else {
                list.add(Exercise.MatchingPairs("gf_mp2", listOf(w0, w1, w2, w3).distinctBy { it.id }))
            }
        } else {
            // BASIC_CONVERSATION: minimal cards, active production & recognition
            list.add(Exercise.WordCard("gf_wc0", w0))
            list.add(makeListeningChoice("gf_lc0", w0, pool, rng))
            list.add(makeSingleWordBank("gf_wb0", w0, pool, toDanish = true, rng = rng))
            list.add(Exercise.WordCard("gf_wc1", w1))
            list.add(makeSingleWordBank("gf_wb1", w1, pool, toDanish = true, rng = rng))
            list.add(Exercise.WordCard("gf_wc2", w2))
            list.add(Exercise.MatchingPairs("gf_mp1", listOf(w0, w1, w2).distinctBy { it.id }))
            if (includeMicExercises) {
                list.add(makeSpeechForVocab("gf_sp0", w2))
            } else {
                list.add(makeListeningChoice("gf_lc1", w2, pool, rng))
            }
            list.add(Exercise.WordCard("gf_wc3", w3))
            list.add(makeSingleWordBank("gf_wb2", w3, pool, toDanish = true, rng = rng))
        }

        return list.take(targetCount)
    }

    private fun resolveVocabById(id: String): VocabItem? =
        CurriculumData.vocabById[id] ?: LexiconRepository.findById(id)?.toVocabItem()

    fun generateQuickRefillSession(learnedWordIds: Set<String>): List<Exercise> {
        val rng = Random(System.currentTimeMillis())
        val pool = if (learnedWordIds.size >= 4) {
            learnedWordIds.mapNotNull { resolveVocabById(it) }.shuffled(rng)
        } else {
            CurriculumData.chapters.first().vocabulary.take(6).shuffled(rng)
        }
        val selected = if (pool.size >= 3) pool.take(4) else CurriculumData.chapters.first().vocabulary.take(4)
        val distractorPool = (pool + CurriculumData.chapters.first().vocabulary).distinctBy { it.id }
        val list = mutableListOf<Exercise>()
        selected.take(2).forEachIndexed { idx, v ->
            list.add(makeListeningChoice("refill_lc_$idx", v, distractorPool, rng))
        }
        list.add(Exercise.MatchingPairs("refill_match", selected))
        list.add(makeSingleWordBank("refill_wb", selected.first(), distractorPool, toDanish = true, rng = rng))
        return list
    }

    fun generateMistakeReviewSession(
        mistakeWordIds: Set<String>,
        includeMicExercises: Boolean
    ): List<Exercise> {
        val rng = Random(System.currentTimeMillis())
        val targets = mistakeWordIds.mapNotNull { resolveVocabById(it) }.shuffled(rng).take(6)
        if (targets.isEmpty()) return generateQuickRefillSession(emptySet())

        val distractorPool = (targets + CurriculumData.allVocabulary.take(40)).distinctBy { it.id }
        val list = mutableListOf<Exercise>()
        targets.forEachIndexed { idx, vocab ->
            list.add(Exercise.WordCard("mistake_wc_$idx", vocab))
            list.add(makeListeningChoice("mistake_lc_$idx", vocab, distractorPool, rng))
            if (includeMicExercises && idx < 2) {
                list.add(makeSpeechForVocab("mistake_sp_$idx", vocab))
            }
        }
        if (targets.size >= 3) {
            list.add(Exercise.MatchingPairs("mistake_match", targets.take(4)))
        }
        return list
    }

    /**
     * Dedicated Audio-Only Listening Practice for Practice Hub!
     */
    fun generateListeningOnlySession(learnedWordIds: Set<String>): List<Exercise> {
        val rng = Random(System.currentTimeMillis())
        val pool = if (learnedWordIds.size >= 6) {
            learnedWordIds.mapNotNull { resolveVocabById(it) }.shuffled(rng)
        } else {
            CurriculumData.allVocabulary.take(36).shuffled(rng)
        }
        val distractorPool = (pool + CurriculumData.allVocabulary.take(36)).distinctBy { it.id }
        return pool.take(7).mapIndexed { idx, vocab ->
            makeListeningChoice("listen_only_$idx", vocab, distractorPool, rng)
        }
    }

    /**
     * Quick Matching Practice right from My Dictionary!
     */
    fun generateDictionaryMatchSession(learnedWordIds: Set<String>): List<Exercise> {
        val rng = Random(System.currentTimeMillis())
        val pool = if (learnedWordIds.size >= 4) {
            learnedWordIds.mapNotNull { resolveVocabById(it) }.shuffled(rng)
        } else {
            CurriculumData.chapters.first().vocabulary.shuffled(rng)
        }
        val chunks = pool.chunked(4).filter { it.size >= 3 }.take(3)
        if (chunks.isEmpty()) return listOf(Exercise.MatchingPairs("dict_match_0", pool.take(4)))
        return chunks.mapIndexed { idx, items ->
            Exercise.MatchingPairs("dict_match_$idx", items)
        }
    }

    /**
     * Smart "Explain My Answer" generator returning clear, concise Persian or Danish grammar explanations!
     */
    fun explainExercise(
        exercise: Exercise,
        chapter: ChapterInfo?,
        lang: AppLanguage
    ): String {
        val chapterTip = chapter?.grammarNotes?.firstOrNull()

        return when (exercise) {
            is Exercise.WordBank -> {
                val ans = exercise.fullAnswerText
                val lower = ans.lowercase()
                when {
                    exercise.targetTokens.size <= 2 -> if (lang == AppLanguage.FA) {
                        "معنی دقیق «${exercise.promptText}» به صورت «$ans» است. یک بار دیگر با صدای بلند تکرارش کن تا در حافظه‌ات بماند!"
                    } else {
                        "«${exercise.promptText}» betyder præcis «$ans». Gentag ordet højt for at huske det bedre!"
                    }
                    lower.contains(" ikke ") -> if (lang == AppLanguage.FA) {
                        "در جملات خبری دانمارکی، قید منفی «ikke» معمولاً بلافاصله بعد از فعل اصلی می‌آید. جمله درست: «$ans»."
                    } else {
                        "I danske hovedsætninger placeres «ikke» normalt lige efter udsagnsordet. Rigtigt: «$ans»."
                    }
                    lower.startsWith("hvad ") || lower.startsWith("hvor ") || lower.startsWith("hvordan ") || lower.startsWith("hvornår ") -> if (lang == AppLanguage.FA) {
                        "در جملات پرسشی با کلمه پرسشی (مثل hvad / hvor / hvordan)، قانون V2 برقرار است؛ یعنی فعل باید دقیقاً در جایگاه دوم جمله بیاید: «$ans»."
                    } else {
                        "Efter et spørgeord (hvad, hvor, hvordan) står udsagnsordet altid på andenpladsen (V2-reglen): «$ans»."
                    }
                    lower.contains(" et ") -> if (lang == AppLanguage.FA) {
                        "در دانمارکی اسم‌ها دو جنس دارند (en و et). در این جمله از حرف تعریف خنثی «et» استفاده شده است. ترتیب درست: «$ans»."
                    } else {
                        "På dansk findes intetkøn (et) og fælleskøn (en). Her bruges «et». Rigtig rækkefølge: «$ans»."
                    }
                    chapterTip != null -> if (lang == AppLanguage.FA) {
                        "${chapterTip.bodyFa}\nنمونه درست: «$ans»"
                    } else {
                        "${chapterTip.bodyDa}\nRigtigt svar: «$ans»"
                    }
                    else -> if (lang == AppLanguage.FA) {
                        "در دانمارکی جایگاه فعل معمولاً کلمه دوم جمله است (قانون V2). به ترتیب درست دقت کن: «$ans»."
                    } else {
                        "På dansk står udsagnsordet som regel på andenpladsen (V2). Bemærk rækkefølgen: «$ans»."
                    }
                }
            }

            is Exercise.FillBlank -> {
                val correct = exercise.correctAnswer
                val lower = correct.lowercase()
                when {
                    lower == "en" || lower == "et" -> if (lang == AppLanguage.FA) {
                        "اسم‌های دانمارکی یا با «en» (جنس مشترک) و یا با «et» (جنس خنثی) می‌آیند. برای این اسم، «$correct» شکل درست است."
                    } else {
                        "Dette navneord bruger kendeordet «$correct». Husk at lære kendeordet sammen med ordet!"
                    }
                    lower == "er" || lower == "har" || lower == "kan" || lower == "vil" || lower == "skal" -> if (lang == AppLanguage.FA) {
                        "فعل‌های زمان حال در دانمارکی برای تمام ضمایر (من، تو، او، ما...) یکسان صرف می‌شوند! در این جمله فعل درست «$correct» است."
                    } else {
                        "Udsagnsord i nutid har samme form for alle personer på dansk! Her passer «$correct»."
                    }
                    chapterTip != null -> if (lang == AppLanguage.FA) {
                        "کلمه درست «$correct» است. نکته فصل: ${chapterTip.bodyFa}"
                    } else {
                        "Det rigtige ord er «$correct». Tip: ${chapterTip.bodyDa}"
                    }
                    else -> if (lang == AppLanguage.FA) {
                        "بر اساس معنی جمله («${exercise.persianTranslation}»)، کلمه درست در جای خالی «$correct» است."
                    } else {
                        "Ud fra betydningen passer ordet «$correct» bedst i denne sætning."
                    }
                }
            }

            is Exercise.ListeningChoice -> {
                val correctOpt = exercise.options.getOrNull(exercise.correctIndex)?.text.orEmpty()
                if (lang == AppLanguage.FA) {
                    "عبارت شنیده‌شده «${exercise.audioDanish}» (تلفظ تقریبی: ${exercise.audioPhoneticFa}) به معنی «$correctOpt» است. روی دکمه آهسته بزن تا با دقت بیشتری بشنوی!"
                } else {
                    "Du hørte «${exercise.audioDanish}», som betyder «$correctOpt». Brug den langsomme knap for at høre udtalen tydeligere!"
                }
            }

            is Exercise.SpeechPractice -> {
                if (lang == AppLanguage.FA) {
                    "در دانمارکی حروف آخر بعضی کلمات نرم یا خفیف تلفظ می‌شوند. تلفظ تقریبی «${exercise.targetDanish}» به صورت «${exercise.phoneticFa}» است."
                } else {
                    "På dansk udtales nogle endelser blødt. Lyt til «${exercise.targetDanish}» i langsom hastighed og prøv igen!"
                }
            }

            else -> {
                if (lang == AppLanguage.FA) {
                    "دقت کن هر کلمه دانمارکی دقیقاً با معنی فارسی خودش جفت شود. تمرین دوباره باعث تثبیت در حافظه می‌شود!"
                } else {
                    "Sørg for at matche hvert dansk ord med dets præcise betydning!"
                }
            }
        }
    }

    // ==================== STRICT TEACH-BEFORE-TEST LESSON BUILDERS ====================

    /**
     * Steps 1..4 (VOCABULARY):
     * - STRICTLY introduces 3 words per step (Step 1 = [0..2], Step 2 = [3..5], Step 3 = [6..8], Step 4 = [9..11]).
     * - NEVER asks unseen multi-word sentences in Steps 1, 2, or 3!
     * - MatchingPairs ONLY uses words ALREADY introduced in this step (or prior steps of the same chapter).
     * - Honors both `userLevel` (intro pacing) and `targetCount` (5 / 6 / 8 / 10 exercises from DailyGoalOption).
     */
    private fun buildVocabularyLesson(
        lesson: LessonNode,
        vocabs: List<VocabItem>,
        sentences: List<SentenceItem>,
        includeMic: Boolean,
        userLevel: CurrentLevel,
        targetCount: Int,
        rng: Random
    ): List<Exercise> {
        val stepIndex = (lesson.stepInChapter - 1).coerceIn(0, 3)
        val startIdx = (stepIndex * 3).coerceAtMost((vocabs.size - 3).coerceAtLeast(0))
        val w0 = vocabs[startIdx % vocabs.size]
        val w1 = vocabs[(startIdx + 1) % vocabs.size]
        val w2 = vocabs[(startIdx + 2) % vocabs.size]
        val stepTriple = listOf(w0, w1, w2).distinctBy { it.id }

        // Words learned in earlier steps of this exact chapter (always empty on Step 1!)
        val priorLearned = if (startIdx > 0) vocabs.subList(0, startIdx.coerceAtMost(vocabs.size)) else emptyList()
        val knownSoFar = (priorLearned + stepTriple).distinctBy { it.id }
        // Safe pool for multiple-choice distractors (simple single chapter words, never hard sentences)
        val safeDistractorPool = vocabs.take(maxOf(6, knownSoFar.size))

        val list = mutableListOf<Exercise>()

        when (userLevel) {
            CurrentLevel.ZERO -> {
                // Ultra-gentle step-by-step scaffolding: teach word -> immediately practice that word -> combine!
                list.add(Exercise.WordCard("l${lesson.id}_wc0", w0))
                list.add(makeListeningChoice("l${lesson.id}_lc0", w0, safeDistractorPool, rng))
                list.add(Exercise.WordCard("l${lesson.id}_wc1", w1))
                list.add(makeListeningChoice("l${lesson.id}_lc1", w1, safeDistractorPool, rng))
                list.add(Exercise.WordCard("l${lesson.id}_wc2", w2))
                // Exercise 6 (matches REGULAR=6): Matching ONLY the 3 words just introduced!
                list.add(Exercise.MatchingPairs("l${lesson.id}_mp1", stepTriple))
                // Exercises 7..10 (for SERIOUS=8 / PRO=10): single-word recall & speech ONLY on already-taught words!
                list.add(makeSingleWordBank("l${lesson.id}_wb0", w0, safeDistractorPool, toDanish = false, rng = rng))
                list.add(makeSingleWordBank("l${lesson.id}_wb1", w2, safeDistractorPool, toDanish = true, rng = rng))
                if (includeMic) {
                    list.add(makeSpeechForVocab("l${lesson.id}_sp0", w0))
                } else {
                    list.add(makeListeningChoice("l${lesson.id}_lc2", w2, safeDistractorPool, rng))
                }
                val reviewPairs = (stepTriple + priorLearned.takeLast(1)).distinctBy { it.id }.take(4)
                list.add(Exercise.MatchingPairs("l${lesson.id}_mp2", reviewPairs))
            }

            CurrentLevel.SOME_WORDS -> {
                // Slightly brisker recall while still strictly teaching before testing
                list.add(Exercise.WordCard("l${lesson.id}_wc0", w0))
                list.add(Exercise.WordCard("l${lesson.id}_wc1", w1))
                list.add(makeListeningChoice("l${lesson.id}_lc0", w0, safeDistractorPool, rng))
                list.add(Exercise.WordCard("l${lesson.id}_wc2", w2))
                list.add(Exercise.MatchingPairs("l${lesson.id}_mp1", stepTriple))
                list.add(makeSingleWordBank("l${lesson.id}_wb0", w1, safeDistractorPool, toDanish = true, rng = rng))
                list.add(makeListeningChoice("l${lesson.id}_lc2", w2, safeDistractorPool, rng))
                list.add(makeSingleWordBank("l${lesson.id}_wb1", w2, safeDistractorPool, toDanish = false, rng = rng))
                if (includeMic) {
                    list.add(makeSpeechForVocab("l${lesson.id}_sp0", w1))
                } else {
                    list.add(makeListeningChoice("l${lesson.id}_lc3", w1, safeDistractorPool, rng))
                }
                val reviewPairs = (stepTriple + priorLearned.takeLast(1)).distinctBy { it.id }.take(4)
                list.add(Exercise.MatchingPairs("l${lesson.id}_mp2", reviewPairs))
            }

            CurrentLevel.BASIC_CONVERSATION -> {
                // Active recall & production first, minimal passive intro cards
                list.add(Exercise.WordCard("l${lesson.id}_wc0", w0))
                list.add(makeListeningChoice("l${lesson.id}_lc0", w0, safeDistractorPool, rng))
                list.add(Exercise.WordCard("l${lesson.id}_wc1", w1))
                list.add(makeSingleWordBank("l${lesson.id}_wb0", w1, safeDistractorPool, toDanish = true, rng = rng))
                list.add(Exercise.WordCard("l${lesson.id}_wc2", w2))
                list.add(Exercise.MatchingPairs("l${lesson.id}_mp1", stepTriple))
                list.add(makeSingleWordBank("l${lesson.id}_wb1", w2, safeDistractorPool, toDanish = true, rng = rng))
                if (includeMic) {
                    list.add(makeSpeechForVocab("l${lesson.id}_sp0", w2))
                } else {
                    list.add(makeListeningChoice("l${lesson.id}_lc2", w2, safeDistractorPool, rng))
                }
                list.add(makeSingleWordBank("l${lesson.id}_wb2", w0, safeDistractorPool, toDanish = false, rng = rng))
                // Only on Step 4 (after all 12 words introduced) allow the shortest 2..3 word sentence
                val shortestSentence = sentences.minByOrNull { it.danishTokens.size }
                if (stepIndex == 3 && shortestSentence != null && shortestSentence.danishTokens.size <= 3) {
                    list.add(makeWordBank("l${lesson.id}_wb_short", shortestSentence, toDanish = false, rng = rng))
                } else {
                    val reviewPairs = (stepTriple + priorLearned.takeLast(1)).distinctBy { it.id }.take(4)
                    list.add(Exercise.MatchingPairs("l${lesson.id}_mp2", reviewPairs))
                }
            }
        }

        // If targetCount == 5 (LIGHT 5 min), ensure we end on a satisfying MatchingPairs of ONLY already-introduced words!
        if (targetCount == 5 && userLevel == CurrentLevel.ZERO) {
            return listOf(
                Exercise.WordCard("l${lesson.id}_wc0", w0),
                makeListeningChoice("l${lesson.id}_lc0", w0, safeDistractorPool, rng),
                Exercise.WordCard("l${lesson.id}_wc1", w1),
                makeSingleWordBank("l${lesson.id}_wb0", w1, safeDistractorPool, toDanish = false, rng = rng),
                Exercise.MatchingPairs("l${lesson.id}_mp_light", listOf(w0, w1, w2).take(2).let { two ->
                    if (priorLearned.isNotEmpty()) (two + priorLearned.last()).distinctBy { it.id } else two
                })
            )
        }

        return list.take(targetCount)
    }

    /**
     * Step 5 (PRONUNCIATION_CHEST):
     * Strictly practices listening, matching, and speaking ONLY on the chapter vocabulary already taught in Steps 1..4!
     * Never springs complex multi-word unseen sentences on beginners!
     */
    private fun buildPronunciationChestLesson(
        lesson: LessonNode,
        vocabs: List<VocabItem>,
        includeMic: Boolean,
        userLevel: CurrentLevel,
        targetCount: Int,
        rng: Random
    ): List<Exercise> {
        val taughtPool = vocabs.take(12).ifEmpty { vocabs }
        val picked = taughtPool.shuffled(rng)
        val p0 = picked[0]
        val p1 = picked[1 % picked.size]
        val p2 = picked[2 % picked.size]
        val p3 = picked[3 % picked.size]
        val p4 = picked[4 % picked.size]
        val p5 = picked[5 % picked.size]

        val list = mutableListOf<Exercise>()
        list.add(makeListeningChoice("l${lesson.id}_lc1", p0, taughtPool, rng))
        if (includeMic) {
            list.add(makeSpeechForVocab("l${lesson.id}_sp1", p0))
        } else {
            list.add(makeSingleWordBank("l${lesson.id}_wb1", p0, taughtPool, toDanish = false, rng = rng))
        }
        list.add(makeListeningChoice("l${lesson.id}_lc2", p1, taughtPool, rng))
        list.add(Exercise.MatchingPairs("l${lesson.id}_mp1", listOf(p0, p1, p2, p3).distinctBy { it.id }))
        if (includeMic) {
            list.add(makeSpeechForVocab("l${lesson.id}_sp2", p2))
        } else {
            list.add(makeSingleWordBank("l${lesson.id}_wb2", p2, taughtPool, toDanish = true, rng = rng))
        }
        list.add(makeSingleWordBank("l${lesson.id}_wb3", p3, taughtPool, toDanish = userLevel != CurrentLevel.ZERO, rng = rng))
        list.add(makeListeningChoice("l${lesson.id}_lc3", p4, taughtPool, rng))
        if (includeMic) {
            list.add(makeSpeechForVocab("l${lesson.id}_sp3", p4))
        } else {
            list.add(makeSingleWordBank("l${lesson.id}_wb4", p4, taughtPool, toDanish = false, rng = rng))
        }
        list.add(makeListeningChoice("l${lesson.id}_lc4", p5, taughtPool, rng))
        list.add(Exercise.MatchingPairs("l${lesson.id}_mp2", listOf(p2, p3, p4, p5).distinctBy { it.id }))

        return list.take(targetCount)
    }

    /**
     * Steps 6..9 (GRAMMAR_BUILDER):
     * Sorts chapter sentences by token count ascending so Step 6 starts with the SHORTEST/SIMPLEST sentences
     * and gradually progresses to longer sentences in Steps 8..9!
     */
    private fun buildGrammarLesson(
        lesson: LessonNode,
        vocabs: List<VocabItem>,
        sentences: List<SentenceItem>,
        userLevel: CurrentLevel,
        targetCount: Int,
        rng: Random
    ): List<Exercise> {
        val sortedSentences = sentences.sortedBy { it.danishTokens.size }
        val stepOffset = (lesson.stepInChapter - 6).coerceIn(0, 3)

        // Progressive window across sorted sentences: Step 6 = shortest, Step 9 = longest
        val baseIdx = ((stepOffset * sortedSentences.size) / 4).coerceIn(0, (sortedSentences.size - 1).coerceAtLeast(0))
        val s0 = sortedSentences[baseIdx % sortedSentences.size]
        val s1 = sortedSentences[(baseIdx + 1) % sortedSentences.size]
        val s2 = sortedSentences[(baseIdx + 2) % sortedSentences.size]
        val v0 = vocabs[(stepOffset * 3) % vocabs.size]
        val v1 = vocabs[(stepOffset * 3 + 1) % vocabs.size]

        val list = mutableListOf<Exercise>()
        // Warm up with a word before building sentences (especially gentle for ZERO level)
        if (userLevel == CurrentLevel.ZERO) {
            list.add(Exercise.WordCard("l${lesson.id}_wc0", v0))
        } else {
            list.add(makeListeningChoice("l${lesson.id}_lc0", v0, vocabs, rng))
        }
        // Step 6 translates DA->FA first (recognition), then FillBlank, then FA->DA (production)
        list.add(makeWordBank("l${lesson.id}_wb0", s0, toDanish = stepOffset > 0, rng = rng))
        list.add(makeFillBlank("l${lesson.id}_fb0", s0, rng))
        list.add(makeListeningChoice("l${lesson.id}_lc1", v1, vocabs, rng))
        list.add(makeWordBank("l${lesson.id}_wb1", s1, toDanish = true, rng = rng))
        list.add(makeFillBlank("l${lesson.id}_fb1", s1, rng))
        list.add(makeWordBank("l${lesson.id}_wb2", s2, toDanish = false, rng = rng))
        list.add(makeFillBlank("l${lesson.id}_fb2", s2, rng))
        list.add(Exercise.MatchingPairs("l${lesson.id}_mp1", vocabs.shuffled(rng).take(4)))
        list.add(makeWordBank("l${lesson.id}_wb3", s2, toDanish = true, rng = rng))

        return list.take(targetCount)
    }

    /**
     * Step 10 (DIALOGUE_CHEST):
     * Realistic dialogue turns + chapter sentences & vocabulary.
     */
    private fun buildDialogueLesson(
        lesson: LessonNode,
        chapter: ChapterInfo,
        vocabs: List<VocabItem>,
        sentences: List<SentenceItem>,
        includeMic: Boolean,
        targetCount: Int,
        rng: Random
    ): List<Exercise> {
        val sortedSentences = sentences.sortedBy { it.danishTokens.size }
        val s1 = sortedSentences[sortedSentences.size / 2]
        val s2 = sortedSentences[(sortedSentences.size / 2 + 1) % sortedSentences.size]
        val s3 = sortedSentences[(sortedSentences.size - 1).coerceAtLeast(0)]
        val dialogueTurn1 = chapter.dialogue.getOrNull(1) ?: chapter.dialogue.first()
        val dialogueTurn2 = chapter.dialogue.getOrNull(2) ?: chapter.dialogue.last()

        val list = mutableListOf<Exercise>()
        list.add(makeListeningChoice("l${lesson.id}_lc1", vocabs[6 % vocabs.size], vocabs, rng))
        list.add(makeFillBlank("l${lesson.id}_fb1", s1, rng))
        list.add(makeWordBank("l${lesson.id}_wb1", s2, toDanish = true, rng = rng))
        if (includeMic) {
            list.add(
                Exercise.SpeechPractice(
                    exerciseId = "l${lesson.id}_sp1",
                    targetDanish = dialogueTurn1.danish,
                    persianMeaning = dialogueTurn1.persian,
                    phoneticFa = dialogueTurn1.phoneticFa
                )
            )
        } else {
            list.add(makeListeningChoice("l${lesson.id}_lc2", vocabs[8 % vocabs.size], vocabs, rng))
        }
        list.add(Exercise.MatchingPairs("l${lesson.id}_mp1", vocabs.shuffled(rng).take(4)))
        list.add(makeWordBank("l${lesson.id}_wb2", s1, toDanish = false, rng = rng))
        list.add(makeFillBlank("l${lesson.id}_fb2", s3, rng))
        if (includeMic) {
            list.add(
                Exercise.SpeechPractice(
                    exerciseId = "l${lesson.id}_sp2",
                    targetDanish = dialogueTurn2.danish,
                    persianMeaning = dialogueTurn2.persian,
                    phoneticFa = dialogueTurn2.phoneticFa
                )
            )
        } else {
            list.add(makeWordBank("l${lesson.id}_wb3", s3, toDanish = true, rng = rng))
        }
        list.add(makeListeningChoice("l${lesson.id}_lc3", vocabs[10 % vocabs.size], vocabs, rng))
        list.add(makeWordBank("l${lesson.id}_wb4", s2, toDanish = false, rng = rng))

        return list.take(targetCount)
    }

    /**
     * Steps 11..14 (MIXED_PRACTICE):
     * Combines full chapter mastery with 1 goal-relevant bonus word from the 20,000+ lexicon
     * (always introduced via WordCard first before being practiced!).
     */
    private fun buildMixedLesson(
        lesson: LessonNode,
        vocabs: List<VocabItem>,
        sentences: List<SentenceItem>,
        includeMic: Boolean,
        userLevel: CurrentLevel,
        goal: LearningGoal,
        targetCount: Int,
        rng: Random
    ): List<Exercise> {
        val vList = vocabs.shuffled(rng)
        val sList = sentences.shuffled(rng)
        val goalBonus = LexiconRepository.vocabForGoal(goal, userLevel, count = 2, seed = lesson.id * 17)
        val list = mutableListOf<Exercise>()

        list.add(makeListeningChoice("l${lesson.id}_lc1", vList[0], vocabs, rng))
        list.add(makeFillBlank("l${lesson.id}_fb1", sList[0], rng))
        list.add(makeWordBank("l${lesson.id}_wb1", sList[1 % sList.size], toDanish = true, rng = rng))
        list.add(Exercise.MatchingPairs("l${lesson.id}_mp1", vList.take(4)))

        // Inject a goal-tailored word from the 20k lexicon (taught first!)
        val bonusWord = goalBonus.firstOrNull()
        if (bonusWord != null && targetCount >= 6) {
            list.add(Exercise.WordCard("l${lesson.id}_goal_wc", bonusWord))
            list.add(makeListeningChoice("l${lesson.id}_goal_lc", bonusWord, vocabs + goalBonus, rng))
        } else {
            list.add(makeWordBank("l${lesson.id}_wb2", sList[2 % sList.size], toDanish = false, rng = rng))
            list.add(makeFillBlank("l${lesson.id}_fb2", sList[3 % sList.size], rng))
        }

        if (includeMic) {
            list.add(
                Exercise.SpeechPractice(
                    exerciseId = "l${lesson.id}_sp1",
                    targetDanish = sList[2 % sList.size].danish,
                    persianMeaning = sList[2 % sList.size].persian,
                    phoneticFa = sList[2 % sList.size].phoneticFa
                )
            )
        } else {
            list.add(makeWordBank("l${lesson.id}_wb3", sList[2 % sList.size], toDanish = false, rng = rng))
        }
        list.add(makeFillBlank("l${lesson.id}_fb3", sList[3 % sList.size], rng))
        list.add(makeWordBank("l${lesson.id}_wb4", sList[4 % sList.size], toDanish = true, rng = rng))
        list.add(Exercise.MatchingPairs("l${lesson.id}_mp2", vList.drop(4).take(4).ifEmpty { vList.take(4) }))

        return list.take(targetCount)
    }

    // Legendary Challenge: harder mix, no word cards, precision mastery!
    private fun buildLegendaryChallenge(
        lesson: LessonNode,
        chapter: ChapterInfo,
        vocabs: List<VocabItem>,
        sentences: List<SentenceItem>,
        includeMic: Boolean,
        rng: Random
    ): List<Exercise> {
        val vList = vocabs.shuffled(rng)
        val sList = sentences.shuffled(rng)
        val list = mutableListOf<Exercise>()

        list.add(makeWordBank("leg_${lesson.id}_1", sList[0], toDanish = true, rng = rng))
        list.add(makeFillBlank("leg_${lesson.id}_2", sList[1 % sList.size], rng))
        list.add(makeListeningChoice("leg_${lesson.id}_3", vList[0], vocabs, rng))
        list.add(makeWordBank("leg_${lesson.id}_4", sList[2 % sList.size], toDanish = false, rng = rng))
        list.add(Exercise.MatchingPairs("leg_${lesson.id}_5", vList.take(4)))
        list.add(makeFillBlank("leg_${lesson.id}_6", sList[3 % sList.size], rng))
        if (includeMic) {
            list.add(
                Exercise.SpeechPractice(
                    exerciseId = "leg_${lesson.id}_7",
                    targetDanish = sList[4 % sList.size].danish,
                    persianMeaning = sList[4 % sList.size].persian,
                    phoneticFa = sList[4 % sList.size].phoneticFa
                )
            )
        } else {
            list.add(makeWordBank("leg_${lesson.id}_7b", sList[4 % sList.size], toDanish = true, rng = rng))
        }
        return list
    }

    // Step 15: Comprehensive Chapter Final Exam (10-12 mixed questions from the chapter)
    private fun buildChapterFinalExam(
        chapter: ChapterInfo,
        vocabs: List<VocabItem>,
        sentences: List<SentenceItem>,
        includeMic: Boolean,
        rng: Random
    ): List<Exercise> {
        val vShuffled = vocabs.shuffled(rng)
        val sShuffled = sentences.shuffled(rng)
        val exam = mutableListOf<Exercise>()

        exam.add(makeListeningChoice("exam_${chapter.id}_1", vShuffled[0], vocabs, rng))
        exam.add(makeWordBank("exam_${chapter.id}_2", sShuffled[0], toDanish = true, rng = rng))
        exam.add(makeFillBlank("exam_${chapter.id}_3", sShuffled[1 % sShuffled.size], rng))
        exam.add(Exercise.MatchingPairs("exam_${chapter.id}_4", vShuffled.take(4)))
        exam.add(makeListeningChoice("exam_${chapter.id}_5", vShuffled[4 % vShuffled.size], vocabs, rng))
        exam.add(makeWordBank("exam_${chapter.id}_6", sShuffled[2 % sShuffled.size], toDanish = false, rng = rng))
        exam.add(makeFillBlank("exam_${chapter.id}_7", sShuffled[3 % sShuffled.size], rng))
        if (includeMic) {
            exam.add(
                Exercise.SpeechPractice(
                    exerciseId = "exam_${chapter.id}_8",
                    targetDanish = sShuffled[4 % sShuffled.size].danish,
                    persianMeaning = sShuffled[4 % sShuffled.size].persian,
                    phoneticFa = sShuffled[4 % sShuffled.size].phoneticFa
                )
            )
        } else {
            exam.add(makeListeningChoice("exam_${chapter.id}_8b", vShuffled[5 % vShuffled.size], vocabs, rng))
        }
        exam.add(makeWordBank("exam_${chapter.id}_9", sShuffled[5 % sShuffled.size], toDanish = true, rng = rng))
        exam.add(Exercise.MatchingPairs("exam_${chapter.id}_10", vShuffled.drop(4).take(4).ifEmpty { vShuffled.take(4) }))
        exam.add(makeFillBlank("exam_${chapter.id}_11", sShuffled[6 % sShuffled.size], rng))
        if (includeMic) {
            exam.add(
                Exercise.SpeechPractice(
                    exerciseId = "exam_${chapter.id}_12",
                    targetDanish = chapter.dialogue.first().danish,
                    persianMeaning = chapter.dialogue.first().persian,
                    phoneticFa = chapter.dialogue.first().phoneticFa
                )
            )
        }
        return exam
    }

    // ==================== ATOMIC EXERCISE CONSTRUCTORS ====================

    private fun makeSpeechForVocab(id: String, vocab: VocabItem): Exercise.SpeechPractice =
        Exercise.SpeechPractice(
            exerciseId = id,
            targetDanish = vocab.danish,
            persianMeaning = vocab.persian,
            phoneticFa = vocab.phoneticFa,
            wordId = vocab.id
        )

    private fun makeListeningChoice(
        id: String,
        target: VocabItem,
        pool: List<VocabItem>,
        rng: Random
    ): Exercise.ListeningChoice {
        val distractors = pool
            .filter { it.id != target.id && it.persian != target.persian }
            .distinctBy { it.persian }
            .shuffled(rng)
            .take(3)
        val combined = (listOf(target) + distractors).shuffled(rng)
        val correctIndex = combined.indexOfFirst { it.id == target.id }
        return Exercise.ListeningChoice(
            exerciseId = id,
            audioDanish = target.danish,
            audioPhoneticFa = target.phoneticFa,
            promptEmoji = target.emoji,
            options = combined.map { ChoiceOption(text = it.persian, isDanish = false) },
            correctIndex = correctIndex,
            wordId = target.id
        )
    }

    /**
     * Builds a gentle single-word / short-phrase WordBank strictly for a single taught VocabItem!
     * Ensures beginners in Steps 1..4 NEVER face an unseen multi-word sentence.
     */
    private fun makeSingleWordBank(
        id: String,
        target: VocabItem,
        pool: List<VocabItem>,
        toDanish: Boolean,
        rng: Random
    ): Exercise.WordBank {
        val targetTokens = if (toDanish) {
            target.danish.trim().split(" ").filter { it.isNotBlank() }
        } else {
            listOf(target.persian)
        }
        val distractors = pool
            .filter { it.id != target.id && it.persian != target.persian && it.danish != target.danish }
            .shuffled(rng)
            .take(3)
            .map { if (toDanish) it.danish.trim().split(" ").first() else it.persian }
            .filter { it !in targetTokens }
            .distinct()
            .take(3)

        val bank = (targetTokens + distractors).shuffled(rng)
        return Exercise.WordBank(
            exerciseId = id,
            promptText = if (toDanish) target.persian else target.danish,
            promptIsDanish = !toDanish,
            promptPhoneticFa = target.phoneticFa,
            targetTokens = targetTokens,
            bankTokens = bank,
            answerIsDanish = toDanish,
            fullAnswerText = if (toDanish) target.danish else target.persian,
            wordId = target.id
        )
    }

    private fun makeWordBank(
        id: String,
        sentence: SentenceItem,
        toDanish: Boolean,
        rng: Random
    ): Exercise.WordBank {
        val targetTokens = if (toDanish) sentence.danishTokens else sentence.persianTokens
        val extraDistractors = if (toDanish) {
            sentence.blankDistractors.take(2)
        } else {
            listOf("فردا", "همیشه", "امروز").filter { it !in targetTokens }.take(2)
        }
        val bank = (targetTokens + extraDistractors).shuffled(rng)
        return Exercise.WordBank(
            exerciseId = id,
            promptText = if (toDanish) sentence.persian else sentence.danish,
            promptIsDanish = !toDanish,
            promptPhoneticFa = sentence.phoneticFa,
            targetTokens = targetTokens,
            bankTokens = bank,
            answerIsDanish = toDanish,
            fullAnswerText = if (toDanish) sentence.danish else sentence.persian
        )
    }

    private fun makeFillBlank(
        id: String,
        sentence: SentenceItem,
        rng: Random
    ): Exercise.FillBlank {
        val idx = sentence.danish.indexOf(sentence.blankAnswer)
        val before = if (idx >= 0) sentence.danish.substring(0, idx).trimEnd() else sentence.danish
        val after = if (idx >= 0) sentence.danish.substring(idx + sentence.blankAnswer.length).trimStart() else ""
        val options = (listOf(sentence.blankAnswer) + sentence.blankDistractors).distinct().shuffled(rng)
        return Exercise.FillBlank(
            exerciseId = id,
            sentenceBeforeBlank = before,
            sentenceAfterBlank = after,
            fullDanishSentence = sentence.danish,
            persianTranslation = sentence.persian,
            options = options,
            correctAnswer = sentence.blankAnswer
        )
    }
}
