/*
 * Sonora Wave: LastWave + Sonora 1.9's equalizer.
 *
 * SPDX-License-Identifier: GPL-3.0-only
 */

package com.lastwave.app.sonora

import android.util.Log
import java.nio.ByteBuffer
import java.nio.ByteOrder

/**
 * Runs Sonora's DSP chain on one player's processed output. One stage per
 * audio sink, so each crossfade deck keeps its own filter state, the same way
 * every Sonora player owns one DSPChain.
 *
 * Renderer thread only, except [reset] (also renderer thread, from flush()).
 */
class SonoraEqStage(private val eq: SonoraEq) {
    private val chain: SonoraDsp.Api.Chain? = runCatching { eq.dsp?.newChain() }.getOrNull()
    private var floats = FloatArray(0)
    private var rate = 0
    private var channels = 0
    private var appliedState: SonoraEqState? = null
    private var appliedParams: Any? = null
    // Like Sonora's chainFailed: a throwing chain stays off until restart.
    @Volatile private var failed = chain == null

    /** Processes [output] (interleaved native-order Float32) in place. */
    fun process(output: ByteBuffer, channelCount: Int, sampleRate: Int) {
        val c = chain ?: return
        if (failed || channelCount !in 1..2 || sampleRate <= 0) return
        val state = eq.state.value
        val samples = output.duplicate().order(ByteOrder.nativeOrder()).asFloatBuffer()
        val total = samples.remaining()
        val frames = total / channelCount
        if (frames == 0) return
        try {
            val formatChanged = sampleRate != rate || channelCount != channels
            if (formatChanged) {
                rate = sampleRate
                channels = channelCount
                c.configure(sampleRate, channelCount)
            }
            if (formatChanged || state !== appliedState) {
                val params = if (state === appliedState) appliedParams!! else eq.dsp!!.params(effective(state))
                c.update(params)
                appliedState = state
                appliedParams = params
            }
            if (floats.size < total) floats = FloatArray(total)
            samples.mark()
            samples.get(floats, 0, total)
            c.process(floats, frames)
            samples.reset()
            samples.put(floats, 0, total)
        } catch (t: Throwable) {
            failed = true
            Log.e("SonoraEqStage", "Sonora effect chain failed; Sonora EQ is off until the app restarts", t)
        }
    }

    fun reset() {
        if (!failed) runCatching { chain?.reset() }
    }

    private companion object {
        /**
         * The Sonora EQ switch gates the whole Sonora stage: its limiter is on by
         * default, and must not touch LastWave's sound until the user turns
         * Sonora's EQ on. Off = neutral params, so Sonora's own chain glides out
         * and then passes audio through untouched.
         */
        fun effective(s: SonoraEqState) = if (s.eqEnabled) s else s.copy(
            toneEnabled = false, limiterEnabled = false, masterPreampDB = 0.0,
            stereoWidth = 1.0, balance = 0.0, monoDownmix = false,
        )
    }
}
