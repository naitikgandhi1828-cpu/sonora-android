/*
 * Sonora Wave: LastWave + Sonora 1.9's sound (equalizer, effects, output).
 *
 * SPDX-License-Identifier: GPL-3.0-only
 */

package com.lastwave.app.sonora

import android.util.Log
import java.nio.ByteBuffer
import java.nio.ByteOrder

/**
 * Runs Sonora's DSP chain on one player's processed output. One stage per
 * audio sink, so each crossfade deck keeps its own filter and reverb state,
 * the same way every Sonora player owns one DSPChain.
 *
 * Renderer thread only.
 */
class SonoraSoundStage(private val sound: SonoraSound) {
    private var chain: SonoraDsp.Api.Chain? = null
    private var floats = FloatArray(0)
    private var rate = 0
    private var channels = 0
    private var appliedState: SonoraSoundState? = null
    // Like Sonora's chainFailed: a throwing chain stays off until restart.
    private var failed = false
    private var offFrames = 0L

    /** Processes [output] (interleaved native-order Float32) in place. */
    fun process(output: ByteBuffer, channelCount: Int, sampleRate: Int) {
        if (failed || channelCount !in 1..2 || sampleRate <= 0) return
        val state = sound.state.value
        // Never touched the sound and the switch is off: nothing to do, no copies.
        if (chain == null && !state.soundOn) return
        // Switched off: let Sonora glide out and its reverb tail ring for
        // 8 s, then drop the chain so playback costs nothing extra.
        if (!state.soundOn && sampleRate > 0) {
            offFrames += output.remaining() / 4 / channelCount
            if (offFrames > sampleRate * 8L) {
                chain = null
                appliedState = null
                rate = 0
                return
            }
        } else {
            offFrames = 0
        }
        val api = sound.dsp ?: return // Sonora's code still loading: pass through
        val samples = output.duplicate().order(ByteOrder.nativeOrder()).asFloatBuffer()
        val total = samples.remaining()
        val frames = total / channelCount
        if (frames == 0) return
        try {
            val c = chain ?: api.newChain().also { chain = it }
            val formatChanged = sampleRate != rate || channelCount != channels
            if (formatChanged) {
                rate = sampleRate
                channels = channelCount
                c.configure(sampleRate, channelCount)
            }
            if (formatChanged || state !== appliedState) {
                c.update(api.params(effective(state)))
                appliedState = state
            }
            if (floats.size < total) floats = FloatArray(total)
            samples.mark()
            samples.get(floats, 0, total)
            c.process(floats, frames)
            samples.reset()
            samples.put(floats, 0, total)
        } catch (t: Throwable) {
            failed = true
            Log.e("SonoraSoundStage", "Sonora effect chain failed; Sonora sound is off until the app restarts", t)
        }
    }

    fun reset() {
        if (!failed) runCatching { chain?.reset() }
    }

    companion object {
        /** Sonora's mono rule: both channels get the same samples. [pcm] holds [frames] Float32 mono frames from 0 and has room for stereo. */
        fun monoToStereo(pcm: ByteBuffer, frames: Int) {
            for (i in frames - 1 downTo 0) { // backwards, so nothing is overwritten before it is read
                val v = pcm.getFloat(i * 4)
                pcm.putFloat(i * 8, v)
                pcm.putFloat(i * 8 + 4, v)
            }
        }

        /**
         * The master switch gates all of Sonora: its limiter is on by default and
         * must not touch LastWave's sound until the user turns Sonora on. Off =
         * neutral params, so Sonora's own chain glides out (reverb tail included)
         * and then passes audio through untouched.
         */
        private fun effective(s: SonoraSoundState) = if (s.soundOn) s else s.copy(
            eqEnabled = false, toneEnabled = false, reverbEnabled = false, spatialEnabled = false,
            limiterEnabled = false, masterPreampDB = 0.0, stereoWidth = 1.0, balance = 0.0, monoDownmix = false,
        )
    }
}
