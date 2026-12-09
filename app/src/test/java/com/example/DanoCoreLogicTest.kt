package com.example

import com.example.data.CurriculumData
import com.example.data.ExerciseGenerator
import com.example.model.CurrentLevel
import com.example.model.DailyGoalOption
import com.example.model.Exercise
import com.example.model.LearningGoal
import com.example.model.UserProgress
import com.example.viewmodel.DanoViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.BufferedReader
import java.io.File
import java.io.FileInputStream
import java.io.InputStreamReader
import java.util.zip.GZIPInputStream

class DanoCoreLogicTest {

    @Test
    fun lexiconAssetHasOver15000UniqueEntries() {
        val candidates = listOf(
            File("src/main/assets/dano_lexicon.tsv.gz"),
            File("app/src/main/assets/dano_lexicon.tsv.gz")
        )
        val assetFile = candidates.firstOrNull { it.exists() }
        assertTrue("dano_lexicon.tsv.gz must exist in assets", assetFile != null)

        val uniqueDanish = HashSet<String>(21_000)
        var validRows = 0
        FileInputStream(assetFile!!).use { fis ->
            GZIPInputStream(fis).use { gz ->
                BufferedReader(InputStreamReader(gz, Charsets.UTF_8)).use { br ->
                    var line = br.readLine()
                    while (line != null) {
                        val cols = line.split('\t')
                        if (cols.size >= 9 && cols[1].isNotBlank() && cols[2].isNotBlank()) {
                            uniqueDanish.add(cols[1].lowercase())
                            validRows += 1
                        }
                        line = br.readLine()
                    }
                }
            }
        }
        assertTrue("Expected at least 15,000 lexicon rows, got $validRows", validRows >= 15_000)
        assertTrue("Expected at least 15,000 unique Danish entries, got ${uniqueDanish.size}", uniqueDanish.size >= 15_000)
    }

    @Test
    fun step1BeginnerLessonStrictlyTeachesBeforeTestingAndNeverAsksHardSentences() {
        val lesson1 = CurriculumData.lessonsById[1]!!
        val ch1Sentences = CurriculumData.chaptersById[1]!!.sentences.map { it.danish.lowercase() }.toSet()

        val exercises = ExerciseGenerator.generateForLesson(
            lesson = lesson1,
            includeMicExercises = true,
            isLegendary = false,
            userLevel = CurrentLevel.ZERO,
            goal = LearningGoal.MIGRATION,
            dailyOption = DailyGoalOption.PRO // 10 exercises
        )

        assertEquals(10, exercises.size)

        val introducedWordIds = mutableSetOf<String>()
        exercises.forEach { ex ->
            when (ex) {
                is Exercise.WordCard -> introducedWordIds.add(ex.vocab.id)
                is Exercise.ListeningChoice -> {
                    assertTrue(
                        "ListeningChoice tested word ${ex.wordId} before WordCard introduction!",
                        ex.wordId in introducedWordIds
                    )
                }
                is Exercise.MatchingPairs -> {
                    ex.pairs.forEach { pair ->
                        assertTrue(
                            "MatchingPairs included unintroduced word ${pair.danish} (${pair.id})!",
                            pair.id in introducedWordIds
                        )
                    }
                }
                is Exercise.WordBank -> {
                    assertFalse(
                        "Step 1 must NEVER ask a complex chapter sentence: ${ex.promptText}",
                        ex.promptText.lowercase() in ch1Sentences || ex.fullAnswerText.lowercase() in ch1Sentences
                    )
                    assertTrue(
                        "Step 1 WordBank must stay simple (<= 2 tokens), got ${ex.targetTokens}",
                        ex.targetTokens.size <= 2
                    )
                }
                else -> Unit
            }
        }
    }

    @Test
    fun levelPlacementActuallyUnlocksCorrectStartingChapterAndWorld() {
        val base = UserProgress()

        val (zeroProg, zeroWorld) = DanoViewModel.applyLevelPlacement(base, CurrentLevel.ZERO)
        assertEquals(1, zeroWorld)
        assertEquals(1, CurriculumData.highestUnlockedLessonId(zeroProg))
        assertFalse(CurriculumData.isWorldUnlocked(2, zeroProg))

        val (someProg, someWorld) = DanoViewModel.applyLevelPlacement(base, CurrentLevel.SOME_WORDS)
        assertEquals(1, someWorld)
        assertEquals(16, CurriculumData.highestUnlockedLessonId(someProg)) // Chapter 2, Step 1!
        assertTrue(someProg.learnedWordIds.isNotEmpty())

        val (convProg, convWorld) = DanoViewModel.applyLevelPlacement(base, CurrentLevel.BASIC_CONVERSATION)
        assertEquals(2, convWorld)
        assertEquals(46, CurriculumData.highestUnlockedLessonId(convProg)) // World 2, Chapter 4, Step 1!
        assertTrue(CurriculumData.isWorldUnlocked(2, convProg))
    }

    @Test
    fun dailyTimeOptionActuallyControlsExerciseCountPerLesson() {
        val lesson2 = CurriculumData.lessonsById[2]!!
        DailyGoalOption.entries.forEach { opt ->
            val generated = ExerciseGenerator.generateForLesson(
                lesson = lesson2,
                includeMicExercises = false,
                isLegendary = false,
                userLevel = CurrentLevel.ZERO,
                goal = LearningGoal.WORK,
                dailyOption = opt
            )
            assertEquals(
                "Expected ${opt.exercisesPerLesson} exercises for ${opt.name}",
                opt.exercisesPerLesson,
                generated.size
            )
        }
    }
}
