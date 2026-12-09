package com.example.service

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import com.example.model.SpeechEvaluation
import com.example.model.WordMatchStatus
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.math.max
import kotlin.math.min

data class SpeechUiState(
    val isListening: Boolean = false,
    val rmsLevel: Float = 0f,
    val partialText: String = "",
    val evaluation: SpeechEvaluation? = null,
    val isUnavailable: Boolean = false
)

class SpeechRecognitionService(private val context: Context) {

    private val mainHandler = Handler(Looper.getMainLooper())
    private var recognizer: SpeechRecognizer? = null
    private var currentExpectedDanish: String = ""

    private val _state = MutableStateFlow(SpeechUiState())
    val state: StateFlow<SpeechUiState> = _state.asStateFlow()

    fun resetState() {
        stopListening()
        _state.value = SpeechUiState()
    }

    fun startListening(expectedDanish: String) {
        currentExpectedDanish = expectedDanish
        mainHandler.post {
            if (!SpeechRecognizer.isRecognitionAvailable(context)) {
                _state.value = SpeechUiState(isUnavailable = true)
                return@post
            }
            try {
                recognizer?.destroy()
                val sr = SpeechRecognizer.createSpeechRecognizer(context)
                recognizer = sr
                sr.setRecognitionListener(object : RecognitionListener {
                    override fun onReadyForSpeech(params: Bundle?) {
                        _state.value = _state.value.copy(
                            isListening = true,
                            isUnavailable = false,
                            partialText = "",
                            evaluation = null
                        )
                    }

                    override fun onBeginningOfSpeech() {}

                    override fun onRmsChanged(rmsdB: Float) {
                        val normalized = ((rmsdB + 2f) / 12f).coerceIn(0.08f, 1f)
                        _state.value = _state.value.copy(rmsLevel = normalized)
                    }

                    override fun onBufferReceived(buffer: ByteArray?) {}

                    override fun onEndOfSpeech() {
                        _state.value = _state.value.copy(isListening = false, rmsLevel = 0f)
                    }

                    override fun onError(error: Int) {
                        val unavailable = error == SpeechRecognizer.ERROR_RECOGNIZER_BUSY ||
                            error == SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS ||
                            error == SpeechRecognizer.ERROR_CLIENT ||
                            error == SpeechRecognizer.ERROR_LANGUAGE_UNAVAILABLE ||
                            error == SpeechRecognizer.ERROR_LANGUAGE_NOT_SUPPORTED
                        _state.value = _state.value.copy(
                            isListening = false,
                            rmsLevel = 0f,
                            isUnavailable = unavailable && _state.value.partialText.isBlank(),
                            evaluation = if (_state.value.partialText.isNotBlank()) {
                                evaluateDanishSpeech(currentExpectedDanish, _state.value.partialText)
                            } else {
                                _state.value.evaluation
                            }
                        )
                    }

                    override fun onResults(results: Bundle?) {
                        val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION).orEmpty()
                        val best = matches
                            .map { evaluateDanishSpeech(currentExpectedDanish, it) }
                            .maxByOrNull { it.similarityPercent }
                            ?: evaluateDanishSpeech(currentExpectedDanish, _state.value.partialText)

                        _state.value = _state.value.copy(
                            isListening = false,
                            rmsLevel = 0f,
                            evaluation = best
                        )
                    }

                    override fun onPartialResults(partialResults: Bundle?) {
                        val partial = partialResults
                            ?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                            ?.firstOrNull()
                            .orEmpty()
                        if (partial.isNotBlank()) {
                            _state.value = _state.value.copy(partialText = partial)
                        }
                    }

                    override fun onEvent(eventType: Int, params: Bundle?) {}
                })

                val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                    putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                    putExtra(RecognizerIntent.EXTRA_LANGUAGE, "da-DK")
                    putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, "da-DK")
                    putExtra(RecognizerIntent.EXTRA_ONLY_RETURN_LANGUAGE_PREFERENCE, "da-DK")
                    putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
                    putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 4)
                }
                sr.startListening(intent)
            } catch (_: Exception) {
                _state.value = SpeechUiState(isUnavailable = true)
            }
        }
    }

    fun stopListening() {
        mainHandler.post {
            try {
                recognizer?.stopListening()
            } catch (_: Exception) {
            }
            _state.value = _state.value.copy(isListening = false, rmsLevel = 0f)
        }
    }

    fun release() {
        mainHandler.post {
            try {
                recognizer?.destroy()
                recognizer = null
            } catch (_: Exception) {
            }
        }
    }

    companion object {
        fun evaluateDanishSpeech(expected: String, recognized: String): SpeechEvaluation {
            val cleanExpected = normalizeDanish(expected)
            val cleanRecognized = normalizeDanish(recognized)

            if (cleanRecognized.isBlank()) {
                val words = expected.split(" ").filter { it.isNotBlank() }
                return SpeechEvaluation(
                    recognizedText = "",
                    similarityPercent = 0,
                    passed = false,
                    wordStatuses = words.map { WordMatchStatus(it, false) }
                )
            }

            val fullSim = similarityRatio(cleanExpected, cleanRecognized)
            val expectedDisplayWords = expected.split(" ").filter { it.isNotBlank() }
            val recognizedTokens = cleanRecognized.split(" ").filter { it.isNotBlank() }

            val statuses = expectedDisplayWords.map { displayWord ->
                val normTarget = normalizeDanish(displayWord)
                val bestWordSim = recognizedTokens.maxOfOrNull { tok ->
                    similarityRatio(normTarget, tok)
                } ?: 0f
                // Lenient beginner accent threshold per word
                WordMatchStatus(word = displayWord, isMatched = bestWordSim >= 0.65f)
            }

            val wordMatchRatio = if (statuses.isEmpty()) 0f else {
                statuses.count { it.isMatched }.toFloat() / statuses.size.toFloat()
            }
            val blendedPercent = ((fullSim * 0.55f + wordMatchRatio * 0.45f) * 100f)
                .toInt()
                .coerceIn(0, 100)

            return SpeechEvaluation(
                recognizedText = recognized.trim(),
                similarityPercent = blendedPercent,
                passed = blendedPercent >= 68,
                wordStatuses = statuses
            )
        }

        private fun normalizeDanish(input: String): String {
            return input.lowercase()
                .replace(Regex("[^a-zæøå0-9\\s]"), "")
                .replace(Regex("\\s+"), " ")
                .trim()
        }

        private fun similarityRatio(a: String, b: String): Float {
            if (a.isEmpty() && b.isEmpty()) return 1f
            val maxLen = max(a.length, b.length)
            if (maxLen == 0) return 1f
            val dist = levenshtein(a, b)
            return (1f - dist.toFloat() / maxLen.toFloat()).coerceIn(0f, 1f)
        }

        private fun levenshtein(a: String, b: String): Int {
            val dp = Array(a.length + 1) { IntArray(b.length + 1) }
            for (i in 0..a.length) dp[i][0] = i
            for (j in 0..b.length) dp[0][j] = j
            for (i in 1..a.length) {
                for (j in 1..b.length) {
                    val cost = if (a[i - 1] == b[j - 1]) 0 else 1
                    dp[i][j] = min(
                        min(dp[i - 1][j] + 1, dp[i][j - 1] + 1),
                        dp[i - 1][j - 1] + cost
                    )
                }
            }
            return dp[a.length][b.length]
        }
    }
}
