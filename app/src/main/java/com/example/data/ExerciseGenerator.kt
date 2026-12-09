package com.example.data

import com.example.model.AppLanguage
import com.example.model.ChapterInfo
import com.example.model.ChoiceOption
import com.example.model.Exercise
import com.example.model.LessonNode
import com.example.model.LessonType
import com.example.model.SentenceItem
import com.example.model.VocabItem
import kotlin.random.Random

object ExerciseGenerator {

    fun generateForLesson(
        lesson: LessonNode,
        includeMicExercises: Boolean,
        isLegendary: Boolean = false
    ): List<Exercise> {
        val chapter = CurriculumData.chaptersById[lesson.chapterId]
            ?: CurriculumData.chapters.first()
        val seed = lesson.id * 7919 + chapter.id * 31 + if (isLegendary) 997 else 0
        val rng = Random(seed)
        val vocabs = chapter.vocabulary
        val sentences = chapter.sentences

        if (isLegendary) {
            return buildLegendaryChallenge(lesson, chapter, vocabs, sentences, includeMicExercises, rng)
        }

        return when (lesson.type) {
            LessonType.VOCABULARY -> buildVocabularyLesson(lesson, chapter, vocabs, sentences, rng)
            LessonType.PRONUNCIATION_CHEST -> buildPronunciationChestLesson(lesson, chapter, vocabs, sentences, includeMicExercises, rng)
            LessonType.GRAMMAR_BUILDER -> buildGrammarLesson(lesson, chapter, vocabs, sentences, rng)
            LessonType.DIALOGUE_CHEST -> buildDialogueLesson(lesson, chapter, vocabs, sentences, includeMicExercises, rng)
            LessonType.MIXED_PRACTICE -> buildMixedLesson(lesson, chapter, vocabs, sentences, includeMicExercises, rng)
            LessonType.CHAPTER_FINAL_EXAM -> buildChapterFinalExam(lesson, chapter, vocabs, sentences, includeMicExercises, rng)
        }
    }

    fun generateQuickRefillSession(learnedWordIds: Set<String>): List<Exercise> {
        val rng = Random(System.currentTimeMillis())
        val pool = if (learnedWordIds.size >= 4) {
            learnedWordIds.mapNotNull { CurriculumData.vocabById[it] }.shuffled(rng)
        } else {
            CurriculumData.chapters.first().vocabulary.shuffled(rng)
        }
        val selected = pool.take(4)
        val list = mutableListOf<Exercise>()
        selected.take(2).forEachIndexed { idx, v ->
            list.add(makeListeningChoice("refill_lc_$idx", v, CurriculumData.allVocabulary, rng))
        }
        list.add(Exercise.MatchingPairs("refill_match", selected))
        val sampleSentence = CurriculumData.chapters.first().sentences.random(rng)
        list.add(makeWordBank("refill_wb", sampleSentence, toDanish = true, rng = rng))
        return list
    }

    fun generateMistakeReviewSession(
        mistakeWordIds: Set<String>,
        includeMicExercises: Boolean
    ): List<Exercise> {
        val rng = Random(System.currentTimeMillis())
        val targets = mistakeWordIds.mapNotNull { CurriculumData.vocabById[it] }.shuffled(rng).take(6)
        if (targets.isEmpty()) return generateQuickRefillSession(emptySet())

        val list = mutableListOf<Exercise>()
        targets.forEachIndexed { idx, vocab ->
            list.add(Exercise.WordCard("mistake_wc_$idx", vocab))
            list.add(makeListeningChoice("mistake_lc_$idx", vocab, CurriculumData.allVocabulary, rng))
            if (includeMicExercises && idx < 2) {
                list.add(
                    Exercise.SpeechPractice(
                        exerciseId = "mistake_sp_$idx",
                        targetDanish = vocab.danish,
                        persianMeaning = vocab.persian,
                        phoneticFa = vocab.phoneticFa,
                        wordId = vocab.id
                    )
                )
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
            learnedWordIds.mapNotNull { CurriculumData.vocabById[it] }.shuffled(rng)
        } else {
            CurriculumData.allVocabulary.take(36).shuffled(rng)
        }
        return pool.take(7).mapIndexed { idx, vocab ->
            makeListeningChoice("listen_only_$idx", vocab, CurriculumData.allVocabulary, rng)
        }
    }

    /**
     * Quick Matching Practice right from My Dictionary!
     */
    fun generateDictionaryMatchSession(learnedWordIds: Set<String>): List<Exercise> {
        val rng = Random(System.currentTimeMillis())
        val pool = if (learnedWordIds.size >= 4) {
            learnedWordIds.mapNotNull { CurriculumData.vocabById[it] }.shuffled(rng)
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

    // Legendary Challenge: harder mix, no word cards, higher speed & precision!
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

    private fun buildVocabularyLesson(
        lesson: LessonNode,
        chapter: ChapterInfo,
        vocabs: List<VocabItem>,
        sentences: List<SentenceItem>,
        rng: Random
    ): List<Exercise> {
        val offset = ((lesson.stepInChapter - 1) * 3) % vocabs.size
        val slice = (0 until 4).map { vocabs[(offset + it) % vocabs.size] }
        val sentence = sentences[(lesson.stepInChapter - 1) % sentences.size]

        return listOf(
            Exercise.WordCard("l${lesson.id}_wc1", slice[0]),
            Exercise.WordCard("l${lesson.id}_wc2", slice[1]),
            makeListeningChoice("l${lesson.id}_lc1", slice[0], vocabs, rng),
            Exercise.WordCard("l${lesson.id}_wc3", slice[2]),
            Exercise.MatchingPairs("l${lesson.id}_mp1", slice),
            makeWordBank("l${lesson.id}_wb1", sentence, toDanish = false, rng = rng)
        )
    }

    private fun buildPronunciationChestLesson(
        lesson: LessonNode,
        chapter: ChapterInfo,
        vocabs: List<VocabItem>,
        sentences: List<SentenceItem>,
        includeMic: Boolean,
        rng: Random
    ): List<Exercise> {
        val list = mutableListOf<Exercise>()
        val pickedVocabs = vocabs.shuffled(rng).take(4)
        val pickedSentences = sentences.shuffled(rng).take(2)

        list.add(makeListeningChoice("l${lesson.id}_lc1", pickedVocabs[0], vocabs, rng))
        if (includeMic) {
            list.add(
                Exercise.SpeechPractice(
                    exerciseId = "l${lesson.id}_sp1",
                    targetDanish = pickedVocabs[0].danish,
                    persianMeaning = pickedVocabs[0].persian,
                    phoneticFa = pickedVocabs[0].phoneticFa,
                    wordId = pickedVocabs[0].id
                )
            )
            list.add(
                Exercise.SpeechPractice(
                    exerciseId = "l${lesson.id}_sp2",
                    targetDanish = pickedSentences[0].danish,
                    persianMeaning = pickedSentences[0].persian,
                    phoneticFa = pickedSentences[0].phoneticFa
                )
            )
        } else {
            list.add(makeListeningChoice("l${lesson.id}_lc2", pickedVocabs[1], vocabs, rng))
        }
        list.add(Exercise.MatchingPairs("l${lesson.id}_mp1", pickedVocabs))
        list.add(makeWordBank("l${lesson.id}_wb1", pickedSentences[1], toDanish = true, rng = rng))
        if (includeMic) {
            list.add(
                Exercise.SpeechPractice(
                    exerciseId = "l${lesson.id}_sp3",
                    targetDanish = pickedVocabs[2].danish,
                    persianMeaning = pickedVocabs[2].persian,
                    phoneticFa = pickedVocabs[2].phoneticFa,
                    wordId = pickedVocabs[2].id
                )
            )
        }
        return list
    }

    private fun buildGrammarLesson(
        lesson: LessonNode,
        chapter: ChapterInfo,
        vocabs: List<VocabItem>,
        sentences: List<SentenceItem>,
        rng: Random
    ): List<Exercise> {
        val idx = (lesson.stepInChapter - 6) * 2
        val s1 = sentences[idx % sentences.size]
        val s2 = sentences[(idx + 1) % sentences.size]
        val s3 = sentences[(idx + 2) % sentences.size]
        val v1 = vocabs[(idx + 4) % vocabs.size]
        val v2 = vocabs[(idx + 5) % vocabs.size]

        return listOf(
            Exercise.WordCard("l${lesson.id}_wc1", v1),
            makeFillBlank("l${lesson.id}_fb1", s1, rng),
            makeWordBank("l${lesson.id}_wb1", s2, toDanish = true, rng = rng),
            makeListeningChoice("l${lesson.id}_lc1", v2, vocabs, rng),
            makeFillBlank("l${lesson.id}_fb2", s3, rng),
            makeWordBank("l${lesson.id}_wb2", s1, toDanish = false, rng = rng)
        )
    }

    private fun buildDialogueLesson(
        lesson: LessonNode,
        chapter: ChapterInfo,
        vocabs: List<VocabItem>,
        sentences: List<SentenceItem>,
        includeMic: Boolean,
        rng: Random
    ): List<Exercise> {
        val list = mutableListOf<Exercise>()
        val s1 = sentences[3 % sentences.size]
        val s2 = sentences[5 % sentences.size]
        val dialogueTurn = chapter.dialogue.getOrNull(1) ?: chapter.dialogue.first()

        list.add(makeListeningChoice("l${lesson.id}_lc1", vocabs[6 % vocabs.size], vocabs, rng))
        list.add(makeFillBlank("l${lesson.id}_fb1", s1, rng))
        list.add(makeWordBank("l${lesson.id}_wb1", s2, toDanish = true, rng = rng))
        if (includeMic) {
            list.add(
                Exercise.SpeechPractice(
                    exerciseId = "l${lesson.id}_sp1",
                    targetDanish = dialogueTurn.danish,
                    persianMeaning = dialogueTurn.persian,
                    phoneticFa = dialogueTurn.phoneticFa
                )
            )
        }
        list.add(Exercise.MatchingPairs("l${lesson.id}_mp1", vocabs.shuffled(rng).take(4)))
        list.add(makeWordBank("l${lesson.id}_wb2", s1, toDanish = false, rng = rng))
        return list
    }

    private fun buildMixedLesson(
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

        list.add(makeListeningChoice("l${lesson.id}_lc1", vList[0], vocabs, rng))
        list.add(makeFillBlank("l${lesson.id}_fb1", sList[0], rng))
        list.add(makeWordBank("l${lesson.id}_wb1", sList[1], toDanish = true, rng = rng))
        list.add(Exercise.MatchingPairs("l${lesson.id}_mp1", vList.take(4)))
        if (includeMic) {
            list.add(
                Exercise.SpeechPractice(
                    exerciseId = "l${lesson.id}_sp1",
                    targetDanish = sList[2].danish,
                    persianMeaning = sList[2].persian,
                    phoneticFa = sList[2].phoneticFa
                )
            )
        }
        list.add(makeWordBank("l${lesson.id}_wb2", sList[3 % sList.size], toDanish = false, rng = rng))
        list.add(makeFillBlank("l${lesson.id}_fb2", sList[4 % sList.size], rng))
        return list
    }

    // Step 15: Comprehensive Chapter Final Exam (10-12 mixed questions from lessons 1..14)
    private fun buildChapterFinalExam(
        lesson: LessonNode,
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
        exam.add(makeFillBlank("exam_${chapter.id}_3", sShuffled[1], rng))
        exam.add(Exercise.MatchingPairs("exam_${chapter.id}_4", vShuffled.take(4)))
        exam.add(makeListeningChoice("exam_${chapter.id}_5", vShuffled[4 % vShuffled.size], vocabs, rng))
        exam.add(makeWordBank("exam_${chapter.id}_6", sShuffled[2], toDanish = false, rng = rng))
        exam.add(makeFillBlank("exam_${chapter.id}_7", sShuffled[3], rng))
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

    private fun makeListeningChoice(
        id: String,
        target: VocabItem,
        pool: List<VocabItem>,
        rng: Random
    ): Exercise.ListeningChoice {
        val distractors = pool.filter { it.id != target.id }.shuffled(rng).take(3)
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
