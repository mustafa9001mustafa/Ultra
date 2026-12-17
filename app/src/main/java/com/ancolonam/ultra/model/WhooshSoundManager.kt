package com.ancolonam.ultra.util

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin
import kotlin.random.Random

object WhooshSoundManager {

    fun playOnboardingWhoosh() {
        playSynthesizedWind(
            durationMs = 460,
            startCutoff = 180f,
            peakCutoff = 1450f,
            endCutoff = 220f,
            volume = 0.55f
        )
    }

    fun playMainEntranceWhoosh() {
        playSynthesizedWind(
            durationMs = 360,
            startCutoff = 320f,
            peakCutoff = 2200f,
            endCutoff = 140f,
            volume = 0.65f
        )
    }

    fun playElectronicAssembly() {
        Thread {
            try {
                val sampleRate = 44100
                val durationMs = 520
                val numSamples = (sampleRate * durationMs) / 1000
                val buffer = ShortArray(numSamples)
                val random = Random(System.nanoTime())

                var phase = 0.0
                var subPhase = 0.0
                var bandPass = 0f
                var lowPass = 0f

                for (i in 0 until numSamples) {
                    val t = i.toFloat() / numSamples

                    val sweepFreq = 260.0 + (1150.0 * t * t)
                    phase += (2.0 * PI * sweepFreq) / sampleRate
                    subPhase += (2.0 * PI * (sweepFreq * 0.5)) / sampleRate

                    val synthWave = (sin(phase) * 0.65 + sin(subPhase) * 0.35).toFloat()
                    val pulseMod = if ((i / 650) % 2 == 0) 1.0f else 0.72f
                    val sweepEnv = sin(PI * t).toFloat() * exp(-1.4f * t)

                    val airCutoff = 600f + 2400f * sin(PI * t).toFloat()
                    val f = (2.0 * sin(PI * airCutoff / sampleRate)).toFloat().coerceIn(0.01f, 0.85f)
                    val white = random.nextFloat() * 2f - 1f
                    lowPass += f * bandPass
                    val highPass = white - lowPass - 0.3f * bandPass
                    bandPass += f * highPass

                    val lockStart = 0.72f
                    val lockSignal = if (t > lockStart) {
                        val lt = (t - lockStart) / (1f - lockStart)
                        val lockEnv = exp(-9f * lt)
                        val lockTone = sin(2.0 * PI * 1480.0 * lt).toFloat()
                        lockTone * lockEnv * 0.85f
                    } else {
                        0f
                    }

                    val mixed = (synthWave * pulseMod * sweepEnv * 0.45f) +
                            (bandPass * sweepEnv * 0.35f) +
                            lockSignal

                    val sample = (mixed * 0.65f * Short.MAX_VALUE)
                        .toInt()
                        .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt())
                    buffer[i] = sample.toShort()
                }

                val audioTrack = AudioTrack.Builder()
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
                    .setBufferSizeInBytes(buffer.size * 2)
                    .setTransferMode(AudioTrack.MODE_STATIC)
                    .build()

                audioTrack.write(buffer, 0, buffer.size)
                audioTrack.play()

                Thread.sleep(durationMs.toLong() + 80L)
                audioTrack.release()
            } catch (_: Exception) {
            }
        }.start()
    }

    private fun playSynthesizedWind(
        durationMs: Int,
        startCutoff: Float,
        peakCutoff: Float,
        endCutoff: Float,
        volume: Float
    ) {
        Thread {
            try {
                val sampleRate = 44100
                val numSamples = (sampleRate * durationMs) / 1000
                val buffer = ShortArray(numSamples)
                val random = Random(System.nanoTime())

                var lowPass = 0f
                var bandPass = 0f

                for (i in 0 until numSamples) {
                    val t = i.toFloat() / numSamples
                    val envelope = sin(PI * t).toFloat() * exp(-1.1f * t)

                    val freq = if (t < 0.42f) {
                        val p = t / 0.42f
                        startCutoff + (peakCutoff - startCutoff) * p
                    } else {
                        val p = (t - 0.42f) / 0.58f
                        peakCutoff + (endCutoff - peakCutoff) * p
                    }

                    val f = (2.0 * sin(PI * freq / sampleRate)).toFloat().coerceIn(0.01f, 0.85f)
                    val white = random.nextFloat() * 2f - 1f

                    lowPass += f * bandPass
                    val highPass = white - lowPass - 0.35f * bandPass
                    bandPass += f * highPass

                    val sample = (bandPass * envelope * volume * Short.MAX_VALUE)
                        .toInt()
                        .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt())
                    buffer[i] = sample.toShort()
                }

                val audioTrack = AudioTrack.Builder()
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
                    .setBufferSizeInBytes(buffer.size * 2)
                    .setTransferMode(AudioTrack.MODE_STATIC)
                    .build()

                audioTrack.write(buffer, 0, buffer.size)
                audioTrack.play()

                Thread.sleep(durationMs.toLong() + 80L)
                audioTrack.release()
            } catch (_: Exception) {
            }
        }.start()
    }
}