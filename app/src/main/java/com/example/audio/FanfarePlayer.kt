package com.example.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlin.math.abs
import kotlin.math.min

/**
 * Synthesizes the celebratory 6-note triangle-wave fanfare (C5-E5-G5-C6-G5-C6)
 * for the August tandem paragliding surprise without external audio assets.
 */
object FanfarePlayer {
    private data class Note(val freqHz: Double, val startSec: Double, val durationSec: Double)

    private val fanfareNotes = listOf(
        Note(523.25, 0.00, 0.16),
        Note(659.25, 0.15, 0.16),
        Note(783.99, 0.30, 0.20),
        Note(1046.50, 0.50, 0.48),
        Note(783.99, 0.96, 0.14),
        Note(1046.50, 1.12, 0.65)
    )

    suspend fun playFanfare() = withContext(Dispatchers.Default) {
        try {
            val sampleRate = 22050
            val totalSeconds = 1.85
            val totalSamples = (sampleRate * totalSeconds).toInt()
            val pcm = ShortArray(totalSamples)

            for (note in fanfareNotes) {
                val startSample = (note.startSec * sampleRate).toInt()
                val noteSamples = (note.durationSec * sampleRate).toInt()
                val attackSamples = (0.025 * sampleRate).toInt().coerceAtLeast(1)

                for (i in 0 until noteSamples) {
                    val idx = startSample + i
                    if (idx >= totalSamples) break
                    val t = i.toDouble() / sampleRate
                    // Triangle wave in [-1, 1]
                    val phase = (t * note.freqHz) % 1.0
                    val tri = 4.0 * abs(phase - 0.5) - 1.0

                    val env = if (i < attackSamples) {
                        i.toDouble() / attackSamples
                    } else {
                        val decayProgress = (i - attackSamples).toDouble() / (noteSamples - attackSamples).coerceAtLeast(1)
                        (1.0 - decayProgress) * (1.0 - decayProgress)
                    }

                    val sampleVal = (tri * env * 0.26 * Short.MAX_VALUE).toInt()
                    val mixed = pcm[idx].toInt() + sampleVal
                    pcm[idx] = mixed.coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
                }
            }

            val minBuf = AudioTrack.getMinBufferSize(
                sampleRate,
                AudioFormat.CHANNEL_OUT_MONO,
                AudioFormat.ENCODING_PCM_16BIT
            )
            val bufferSize = maxOf(minBuf, pcm.size * 2)

            val track = AudioTrack.Builder()
                .setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                        .build()
                )
                .setAudioFormat(
                    AudioFormat.Builder()
                        .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                        .setSampleRate(sampleRate)
                        .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                        .build()
                )
                .setTransferMode(AudioTrack.MODE_STATIC)
                .setBufferSizeInBytes(bufferSize)
                .build()

            track.write(pcm, 0, pcm.size)
            track.play()
            val waitMs = min(2000L, (totalSeconds * 1000).toLong() + 80L)
            kotlinx.coroutines.delay(waitMs)
            track.stop()
            track.release()
        } catch (_: Exception) {
            // Audio device unavailable in headless/muted environments — fail gracefully
        }
    }
}
