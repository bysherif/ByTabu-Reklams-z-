package com.example.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin

/**
 * Lightweight offline PCM synthesizer for crisp, studio-grade game sound effects
 * (no background music — only tactile UI/game effects).
 */
class GameSfxEngine {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val sampleRate = 44100

    private data class ToneNote(
        val freqStart: Double,
        val freqEnd: Double = freqStart,
        val durationMs: Int,
        val delayMs: Int = 0,
        val volume: Double = 0.45,
        val harmonic: Double = 0.22
    )

    // Pre-synthesized buffers so playback has zero latency during fast gameplay
    private val correctPcm: ShortArray by lazy {
        // Bright ascending major triad chime (C5 -> E5 -> G5)
        synthesizeSequence(
            listOf(
                ToneNote(523.25, 523.25, durationMs = 110, delayMs = 0, volume = 0.42, harmonic = 0.28),
                ToneNote(659.25, 659.25, durationMs = 120, delayMs = 65, volume = 0.44, harmonic = 0.25),
                ToneNote(783.99, 783.99, durationMs = 190, delayMs = 130, volume = 0.48, harmonic = 0.22)
            )
        )
    }

    private val tabooPcm: ShortArray by lazy {
        // Distinct low descending board-game buzzer (no harsh phone beep)
        synthesizeSequence(
            listOf(
                ToneNote(230.0, 175.0, durationMs = 170, delayMs = 0, volume = 0.52, harmonic = 0.55),
                ToneNote(170.0, 125.0, durationMs = 210, delayMs = 120, volume = 0.55, harmonic = 0.60)
            )
        )
    }

    private val passPcm: ShortArray by lazy {
        // Smooth soft downward swoosh/whoosh transition
        synthesizeSequence(
            listOf(
                ToneNote(460.0, 310.0, durationMs = 140, delayMs = 0, volume = 0.36, harmonic = 0.14)
            )
        )
    }

    private val transitionPcm: ShortArray by lazy {
        // Delicate crystalline UI / turn transition chime
        synthesizeSequence(
            listOf(
                ToneNote(440.0, 587.33, durationMs = 120, delayMs = 0, volume = 0.30, harmonic = 0.18),
                ToneNote(659.25, 880.0, durationMs = 150, delayMs = 70, volume = 0.28, harmonic = 0.15)
            )
        )
    }

    private val tickPcm: ShortArray by lazy {
        // Subtle crisp countdown tick
        synthesizeSequence(
            listOf(
                ToneNote(880.0, 740.0, durationMs = 55, delayMs = 0, volume = 0.25, harmonic = 0.10)
            )
        )
    }

    private val timeUpPcm: ShortArray by lazy {
        // Clear 3-pulse end-of-turn chime
        synthesizeSequence(
            listOf(
                ToneNote(587.33, 587.33, durationMs = 130, delayMs = 0, volume = 0.46, harmonic = 0.25),
                ToneNote(493.88, 493.88, durationMs = 130, delayMs = 140, volume = 0.46, harmonic = 0.25),
                ToneNote(392.00, 370.00, durationMs = 260, delayMs = 280, volume = 0.50, harmonic = 0.30)
            )
        )
    }

    private val victoryPcm: ShortArray by lazy {
        // Crisp celebratory 4-note fanfare
        synthesizeSequence(
            listOf(
                ToneNote(523.25, 523.25, durationMs = 110, delayMs = 0, volume = 0.40, harmonic = 0.26),
                ToneNote(659.25, 659.25, durationMs = 110, delayMs = 95, volume = 0.42, harmonic = 0.26),
                ToneNote(783.99, 783.99, durationMs = 120, delayMs = 190, volume = 0.44, harmonic = 0.26),
                ToneNote(1046.50, 1046.50, durationMs = 300, delayMs = 290, volume = 0.48, harmonic = 0.24)
            )
        )
    }

    fun playCorrect() = playAsync(correctPcm)
    fun playTaboo() = playAsync(tabooPcm)
    fun playPass() = playAsync(passPcm)
    fun playTransition() = playAsync(transitionPcm)
    fun playTick() = playAsync(tickPcm)
    fun playTimeUp() = playAsync(timeUpPcm)
    fun playVictory() = playAsync(victoryPcm)

    private fun playAsync(pcm: ShortArray) {
        scope.launch {
            runCatching {
                val byteSize = pcm.size * 2
                val minBuf = AudioTrack.getMinBufferSize(
                    sampleRate,
                    AudioFormat.CHANNEL_OUT_MONO,
                    AudioFormat.ENCODING_PCM_16BIT
                ).coerceAtLeast(byteSize)

                val track = AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_GAME)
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
                    .setBufferSizeInBytes(minBuf)
                    .setTransferMode(AudioTrack.MODE_STATIC)
                    .build()

                track.write(pcm, 0, pcm.size)
                track.play()
                val playDurationMs = (pcm.size * 1000L) / sampleRate + 60L
                kotlinx.coroutines.delay(playDurationMs)
                track.stop()
                track.release()
            }
        }
    }

    private fun synthesizeSequence(notes: List<ToneNote>): ShortArray {
        val totalMs = notes.maxOfOrNull { it.delayMs + it.durationMs } ?: 100
        val totalSamples = ((totalMs / 1000.0) * sampleRate).toInt().coerceAtLeast(1)
        val mix = DoubleArray(totalSamples)

        notes.forEach { note ->
            val startIdx = ((note.delayMs / 1000.0) * sampleRate).toInt()
            val len = ((note.durationMs / 1000.0) * sampleRate).toInt().coerceAtLeast(1)
            var phase = 0.0
            for (i in 0 until len) {
                val idx = startIdx + i
                if (idx >= totalSamples) break
                val t = i.toDouble() / len.toDouble()
                val freq = note.freqStart + (note.freqEnd - note.freqStart) * t
                phase += (2.0 * PI * freq) / sampleRate

                // Smooth attack (first 8%) + exponential decay envelope for clean pop-free audio
                val attack = (t / 0.08).coerceIn(0.0, 1.0)
                val decay = exp(-3.4 * t)
                val env = attack * decay

                val fundamental = sin(phase)
                val overtone = sin(phase * 2.0) * note.harmonic
                val softThird = sin(phase * 3.0) * (note.harmonic * 0.35)
                mix[idx] += (fundamental + overtone + softThird) * env * note.volume
            }
        }

        return ShortArray(totalSamples) { idx ->
            val clamped = mix[idx].coerceIn(-0.95, 0.95)
            (clamped * Short.MAX_VALUE).toInt().toShort()
        }
    }

    fun release() {
        scope.cancel()
    }
}
