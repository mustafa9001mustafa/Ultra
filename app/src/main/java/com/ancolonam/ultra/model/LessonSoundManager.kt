package com.ancolonam.ultra.util

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlin.concurrent.thread
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin

object LessonSoundManager {

    private const val SAMPLE_RATE = 44100
    private const val LEADING_SILENCE_MS = 55

    fun playTransition() {
        playSequence(
            listOf(
                ToneNote(freqStart = 420.0, freqEnd = 680.0, durationMs = 85, volume = 0.28)
            )
        )
    }

    fun playCorrect() {
        playSequence(
            listOf(
                ToneNote(freqStart = 587.33, freqEnd = 587.33, durationMs = 95, volume = 0.40),
                ToneNote(freqStart = 880.00, freqEnd = 880.00, durationMs = 190, volume = 0.45)
            )
        )
    }

    fun playWrong() {
        playSequence(
            listOf(
                ToneNote(freqStart = 310.0, freqEnd = 260.0, durationMs = 130, volume = 0.38),
                ToneNote(freqStart = 240.0, freqEnd = 195.0, durationMs = 190, volume = 0.38)
            )
        )
    }

    fun playComplete() {
        playSequence(
            listOf(
                ToneNote(freqStart = 523.25, freqEnd = 523.25, durationMs = 110, volume = 0.24),
                ToneNote(freqStart = 659.25, freqEnd = 659.25, durationMs = 180, volume = 0.28)
            )
        )
    }

    private data class ToneNote(
        val freqStart: Double,
        val freqEnd: Double,
        val durationMs: Int,
        val volume: Double
    )

    private fun playSequence(notes: List<ToneNote>) {
        thread(start = true) {
            var audioTrack: AudioTrack? = null
            try {
                val buffer = buildPcmBuffer(notes)
                audioTrack = AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_GAME)
                            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                            .build()
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                            .setSampleRate(SAMPLE_RATE)
                            .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                            .build()
                    )
                    .setBufferSizeInBytes(buffer.size * 2)
                    .setTransferMode(AudioTrack.MODE_STATIC)
                    .build()

                audioTrack.write(buffer, 0, buffer.size)
                audioTrack.play()

                val totalDurationMs = LEADING_SILENCE_MS + notes.sumOf { it.durationMs }
                Thread.sleep((totalDurationMs + 140).toLong())
            } catch (_: Exception) {
            } finally {
                try {
                    audioTrack?.stop()
                    audioTrack?.release()
                } catch (_: Exception) {
                }
            }
        }
    }

    private fun buildPcmBuffer(notes: List<ToneNote>): ShortArray {
        val silenceSamples = (SAMPLE_RATE * LEADING_SILENCE_MS) / 1000
        val notesSamples = notes.sumOf { (SAMPLE_RATE * it.durationMs) / 1000 }
        val buffer = ShortArray(silenceSamples + notesSamples)
        var offset = silenceSamples

        for (note in notes) {
            val count = (SAMPLE_RATE * note.durationMs) / 1000
            var phase = 0.0
            for (i in 0 until count) {
                val progress = i.toDouble() / count
                val currentFreq = note.freqStart + (note.freqEnd - note.freqStart) * progress
                val attack = (i / (SAMPLE_RATE * 0.008)).coerceAtMost(1.0)
                val decay = exp(-3.2 * progress)
                val amplitude = note.volume * attack * decay
                val wave = sin(phase) * 0.85 + sin(phase * 2.0) * 0.15

                buffer[offset + i] = (wave * amplitude * Short.MAX_VALUE).toInt().toShort()
                phase += 2.0 * PI * currentFreq / SAMPLE_RATE
            }
            offset += count
        }

        return buffer
    }
}