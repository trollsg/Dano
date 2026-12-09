package com.example.service

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import android.speech.tts.TextToSpeech
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import java.util.Locale
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin

class AudioService(private val context: Context) {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private var tts: TextToSpeech? = null
    @Volatile
    private var ttsReady = false

    @Volatile
    var soundEffectsEnabled: Boolean = true
    @Volatile
    var wordTtsEnabled: Boolean = true

    private val danishLocale = Locale("da", "DK")
    private val persianLocale = Locale("fa", "IR")

    init {
        try {
            tts = TextToSpeech(context.applicationContext) { status ->
                if (status == TextToSpeech.SUCCESS) {
                    ttsReady = true
                }
            }
        } catch (_: Exception) {
            ttsReady = false
        }
    }

    fun speakDanish(text: String, slow: Boolean = false) {
        if (!wordTtsEnabled || text.isBlank()) return
        speakInternal(text, danishLocale, if (slow) 0.58f else 0.94f)
    }

    fun speakPersian(text: String) {
        if (!wordTtsEnabled || text.isBlank()) return
        speakInternal(text, persianLocale, 0.96f)
    }

    fun speakWord(text: String, isDanish: Boolean, slow: Boolean = false) {
        if (isDanish) speakDanish(text, slow) else speakPersian(text)
    }

    private fun speakInternal(text: String, locale: Locale, rate: Float) {
        val engine = tts ?: return
        if (!ttsReady) return
        try {
            val availability = engine.isLanguageAvailable(locale)
            if (availability >= TextToSpeech.LANG_AVAILABLE) {
                engine.language = locale
            } else {
                engine.language = Locale.forLanguageTag(locale.toLanguageTag())
            }
            engine.setSpeechRate(rate)
            engine.setPitch(1.02f)
            engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, "dano_${System.nanoTime()}")
        } catch (_: Exception) {
            // Ignore gracefully if TTS engine is unavailable in headless environments
        }
    }

    fun playTap() {
        hapticTick()
        if (!soundEffectsEnabled) return
        playSynthesizedNotes(
            listOf(
                Note(520.0, 22, 0.24),
                Note(860.0, 28, 0.18)
            )
        )
    }

    fun playCombo() {
        hapticSuccess()
        if (!soundEffectsEnabled) return
        playSynthesizedNotes(
            listOf(
                Note(659.25, 75, 0.30),
                Note(783.99, 75, 0.32),
                Note(1046.50, 95, 0.36),
                Note(1318.51, 180, 0.38)
            )
        )
    }

    fun playCorrect() {
        hapticSuccess()
        if (!soundEffectsEnabled) return
        playSynthesizedNotes(
            listOf(
                Note(523.25, 85, 0.32),  // C5
                Note(659.25, 90, 0.34),  // E5
                Note(783.99, 100, 0.36), // G5
                Note(1046.50, 175, 0.34) // C6 sparkle
            )
        )
    }

    fun playWrong() {
        hapticError()
        if (!soundEffectsEnabled) return
        playSynthesizedNotes(
            listOf(
                Note(260.0, 110, 0.32),
                Note(196.0, 170, 0.30)
            )
        )
    }

    fun playLessonComplete() {
        hapticSuccess()
        if (!soundEffectsEnabled) return
        playSynthesizedNotes(
            listOf(
                Note(523.25, 100, 0.30),
                Note(659.25, 100, 0.32),
                Note(783.99, 110, 0.34),
                Note(1046.50, 260, 0.38)
            )
        )
    }

    fun playWorldUnlock() {
        hapticSuccess()
        if (!soundEffectsEnabled) return
        playSynthesizedNotes(
            listOf(
                Note(392.00, 120, 0.30),
                Note(523.25, 120, 0.32),
                Note(659.25, 130, 0.34),
                Note(783.99, 150, 0.36),
                Note(1046.50, 320, 0.40)
            )
        )
    }

    private data class Note(val freqHz: Double, val durationMs: Int, val volume: Double)

    private fun playSynthesizedNotes(notes: List<Note>) {
        scope.launch {
            try {
                val sampleRate = 22050
                val totalSamples = notes.sumOf { (sampleRate * it.durationMs) / 1000 }
                if (totalSamples <= 0) return@launch
                val buffer = ShortArray(totalSamples)
                var offset = 0
                for (note in notes) {
                    val count = (sampleRate * note.durationMs) / 1000
                    for (i in 0 until count) {
                        val t = i.toDouble() / sampleRate
                        val attack = (i / 140.0).coerceAtMost(1.0)
                        val decay = exp(-4.2 * i.toDouble() / count.coerceAtLeast(1))
                        val env = attack * decay
                        val wave = sin(2.0 * PI * note.freqHz * t) * 0.78 +
                            sin(4.0 * PI * note.freqHz * t) * 0.22
                        val sample = (wave * env * note.volume * Short.MAX_VALUE)
                            .toInt()
                            .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt())
                        if (offset + i < buffer.size) {
                            buffer[offset + i] = sample.toShort()
                        }
                    }
                    offset += count
                }
                val minBuf = AudioTrack.getMinBufferSize(
                    sampleRate,
                    AudioFormat.CHANNEL_OUT_MONO,
                    AudioFormat.ENCODING_PCM_16BIT
                )
                val track = AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
                            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                            .build()
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                            .setSampleRate(sampleRate)
                            .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                            .build()
                    )
                    .setBufferSizeInBytes(maxOf(minBuf, buffer.size * 2))
                    .setTransferMode(AudioTrack.MODE_STATIC)
                    .build()

                track.write(buffer, 0, buffer.size)
                track.play()
                val waitMs = notes.sumOf { it.durationMs }.toLong() + 80L
                kotlinx.coroutines.delay(waitMs)
                track.stop()
                track.release()
            } catch (_: Exception) {
                // Non-fatal if device audio output is restricted
            }
        }
    }

    private fun hapticTick() = vibrateMs(18L)
    private fun hapticSuccess() = vibrateMs(35L)
    private fun hapticError() = vibrateMs(75L)

    @Suppress("DEPRECATION")
    private fun vibrateMs(durationMs: Long) {
        try {
            val vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                val mgr = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
                mgr?.defaultVibrator
            } else {
                context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
            } ?: return

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                vibrator.vibrate(VibrationEffect.createOneShot(durationMs, VibrationEffect.DEFAULT_AMPLITUDE))
            } else {
                vibrator.vibrate(durationMs)
            }
        } catch (_: Exception) {
            // Ignore on devices without vibrator
        }
    }

    fun release() {
        try {
            tts?.stop()
            tts?.shutdown()
        } catch (_: Exception) {
        }
    }
}
