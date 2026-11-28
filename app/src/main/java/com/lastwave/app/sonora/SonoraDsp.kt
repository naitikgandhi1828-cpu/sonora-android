/*
 * Sonora Wave: LastWave + Sonora 1.9's equalizer.
 *
 * SPDX-License-Identifier: GPL-3.0-only
 */

package com.lastwave.app.sonora

import android.content.Context
import android.util.Log
import dalvik.system.InMemoryDexClassLoader
import java.lang.reflect.Constructor
import java.lang.reflect.Field
import java.lang.reflect.Method
import java.nio.ByteBuffer

/**
 * Sonora 1.9's own audio code, running unchanged.
 *
 * `assets/sonora19/sonora19.dex` is the `classes.dex` of the Sonora 1.9 APK,
 * byte for byte. It is loaded in its own class loader (parent: the Android
 * framework only), so Sonora's bundled Kotlin/Coil/AndroidX copies never mix
 * with LastWave's, and every sample is processed by Sonora's original
 * bytecode: its EQ filter design (EqResponse), filter bank (BiquadBank), tone
 * shelves, pre-amp, auto pre-amp, limiter and stereo stage (DspEngine,
 * SonoraDspUnit) and the chain that drives them (DSPChain).
 *
 * Nothing here re-implements any of that; this file only finds the classes
 * and calls them. Names below are the ones in Sonora's release build (its
 * optimizer merged DSPChain into `coil.request.RequestService`, built with
 * `RequestService(7)` exactly as Sonora's PlaybackEngine does).
 */
object SonoraDsp {
    private const val TAG = "SonoraDsp"
    private const val ASSET = "sonora19/sonora19.dex"

    @Volatile private var loaded: Api? = null
    @Volatile private var failed = false

    /** Null if Sonora's code could not be loaded on this device. */
    fun api(context: Context): Api? {
        loaded?.let { return it }
        if (failed) return null
        synchronized(this) {
            loaded?.let { return it }
            if (failed) return null
            return try {
                Api(load(context.applicationContext)).also { loaded = it }
            } catch (t: Throwable) {
                failed = true
                Log.e(TAG, "Could not load Sonora 1.9's audio code; Sonora EQ is off", t)
                null
            }
        }
    }

    private fun load(context: Context): ClassLoader {
        val bytes = context.assets.open(ASSET).use { it.readBytes() }
        val buffer = ByteBuffer.allocateDirect(bytes.size).put(bytes).apply { flip() }
        // Parent = framework classes only, so nothing of LastWave's leaks in.
        val parent = Context::class.java.classLoader ?: ClassLoader.getSystemClassLoader().parent
        return InMemoryDexClassLoader(buffer, parent)
    }

    /** Reflection handles into Sonora's classes. */
    class Api(private val loader: ClassLoader) {
        private fun cls(name: String): Class<*> = Class.forName(name, true, loader)

        private val chainClass = cls("coil.request.RequestService")
        private val engineClass = cls("com.sonora.player.audio.dsp.DspEngine")
        private val paramsClass = cls("com.sonora.player.audio.dsp.DspParams")
        private val bandClass = cls("com.sonora.player.settings.EQBand")
        private val bandTypeClass = cls("com.sonora.player.settings.EQBandType")
        private val presetClass = cls("com.sonora.player.settings.EQPreset")
        private val presetCompanionClass = cls("com.sonora.player.settings.EQPreset\$Companion")
        private val responseClass = cls("com.sonora.player.audio.dsp.EqResponse")
        private val reverbEngineClass = cls("com.sonora.player.settings.ReverbEngine")
        private val reverbPresetClass = cls("com.sonora.player.settings.ReverbPreset")
        private val studioPresetClass = cls("com.sonora.player.settings.StudioReverbPreset")

        private val chainCtor: Constructor<*> = chainClass.getConstructor(Int::class.javaPrimitiveType)
        private val chainEngine: Field = chainClass.getField("systemCallbacks")
        private val chainUpdate: Method = chainClass.getMethod("update", Any::class.java)
        private val chainProcess: Method =
            chainClass.getMethod("process", FloatArray::class.java, Int::class.javaPrimitiveType)
        private val engineConfigure: Method =
            engineClass.getMethod("configure", Int::class.javaPrimitiveType, Int::class.javaPrimitiveType)
        private val engineResetNanos: Field = engineClass.getField("resetNanos")
        private val engineResetPending: Field = engineClass.getField("resetPending")
        private val paramsCtor: Constructor<*> = paramsClass.constructors.first { it.parameterTypes.size == 48 }
        private val bandCtor: Constructor<*> = bandClass.getConstructor(
            String::class.java,
            Float::class.javaPrimitiveType,
            Float::class.javaPrimitiveType,
            Float::class.javaPrimitiveType,
            bandTypeClass,
            Boolean::class.javaPrimitiveType,
        )
        private val bandTypes: Array<Any> = (bandTypeClass.getMethod("values").invoke(null) as Array<*>).map { it!! }.toTypedArray()
        private val filtersMethod: Method =
            responseClass.getMethod("filters", List::class.java, Double::class.javaPrimitiveType)
        private val responseMethod: Method = responseClass.getMethod(
            "responseDB",
            Double::class.javaPrimitiveType,
            java.util.ArrayList::class.java,
            Double::class.javaPrimitiveType,
        )
        private val globalGainMethod: Method = paramsClass.getMethod("eqGlobalGainDB", Double::class.javaPrimitiveType)

        private val reverbStudio: Any = reverbEngineClass.getField("studio").get(null)!!
        private val reverbScene: Any = reverbPresetClass.getField("scene").get(null)!!
        private val studioChamber: Any = studioPresetClass.getField("chamber").get(null)!!

        /** Band type labels in Sonora's order ("Peak", "Low Pass", …, "Res High Shelf"). */
        val bandTypeLabels: List<String> = bandTypes.map { t ->
            runCatching { bandTypeClass.getField("label").get(t) as String }.getOrDefault(t.toString())
        }

        private fun d(obj: Any, field: String): Double = obj.javaClass.getField(field).getDouble(obj)

        // Sonora's defaults for the reverb fields (AppSettings: revPreset "scene",
        // stPreset "chamber"). Reverb stays off in Sonora Wave; the values only
        // fill the parameter list the same way Sonora does.
        private val rv = doubleArrayOf(
            d(reverbScene, "mix"), d(reverbScene, "damp"), d(reverbScene, "filter"), d(reverbScene, "fade"),
            d(reverbScene, "preDelay"), d(reverbScene, "preDelayMix"), d(reverbScene, "size"),
        )
        private val st = doubleArrayOf(
            d(studioChamber, "mix"), d(studioChamber, "decay"), d(studioChamber, "size"),
            d(studioChamber, "preDelayMS"), d(studioChamber, "bassDecay"), d(studioChamber, "trebleDecay"),
            d(studioChamber, "lowCut"), d(studioChamber, "highCut"), d(studioChamber, "diffusion"),
            d(studioChamber, "modulation"), d(studioChamber, "early"), d(studioChamber, "width"),
            studioPresetClass.getMethod("getPresence").invoke(studioChamber) as Double,
        )

        fun newBand(b: SonoraBand): Any = bandCtor.newInstance(
            b.id, b.frequency, b.gain, b.bandwidth, bandTypes[b.type.coerceIn(0, bandTypes.size - 1)], b.bypass,
        )

        private fun toApp(band: Any): SonoraBand {
            val c = band.javaClass
            val type = c.getField("type").get(band)
            return SonoraBand(
                id = c.getField("id").get(band) as String,
                frequency = c.getField("frequency").getFloat(band),
                gain = c.getField("gain").getFloat(band),
                bandwidth = c.getField("bandwidth").getFloat(band),
                type = bandTypes.indexOf(type).coerceAtLeast(0),
                bypass = c.getField("bypass").getBoolean(band),
            )
        }

        /** Sonora's ten default bands: low shelf, eight peaks, high shelf. */
        fun flatBands(): List<SonoraBand> =
            (presetCompanionClass.getMethod("flatBands").invoke(null) as List<*>).map { toApp(it!!) }

        /** Sonora 1.9's built-in presets, exactly as shipped. */
        fun builtInPresets(): List<SonoraPreset> =
            (presetClass.getField("builtIns").get(null) as List<*>).map { p ->
                val c = p!!.javaClass
                SonoraPreset(
                    name = c.getField("name").get(p) as String,
                    preampDB = c.getField("preampDB").getFloat(p),
                    bands = (c.getField("bands").get(p) as List<*>).map { toApp(it!!) },
                    builtIn = true,
                )
            }

        /**
         * Sonora's `DspParams.from(AppSettings, sourceGain)` argument list,
         * filled from [s]. Source gain (ReplayGain) is 0: LastWave's own
         * loudness stage handles that.
         */
        fun params(s: SonoraEqState): Any = paramsCtor.newInstance(
            0.0, s.eqEnabled, s.eqBands.map(::newBand), s.eqPreampDB, s.eqAutoPreamp,
            s.toneEnabled, s.bassDB, s.trebleDB, s.bassFrequency, s.trebleFrequency,
            false, reverbStudio,
            rv[0], rv[1], rv[2], rv[3], rv[4], rv[5], rv[6],
            0.6, 0.6,
            st[0], st[1], st[2], st[3], st[4], st[5], st[6], st[7], st[8], st[9], st[10], st[11], st[12],
            false,
            false, 60.0, 1.25, 45.0, 40.0, 35.0,
            s.stereoWidth, s.balance, s.monoDownmix,
            s.limiterEnabled, s.limiterThresholdDB, s.limiterReleaseMS, s.masterPreampDB,
        )

        fun globalGainDb(params: Any, sampleRate: Double): Double = globalGainMethod.invoke(params, sampleRate) as Double

        /** Sonora's own EQ response (dB) of [bands] at each frequency. */
        fun response(bands: List<SonoraBand>, freqs: DoubleArray, sampleRate: Double = 48000.0): DoubleArray {
            val filters = filtersMethod.invoke(null, bands.map(::newBand), sampleRate)
            return DoubleArray(freqs.size) { i -> responseMethod.invoke(null, freqs[i], filters, sampleRate) as Double }
        }

        fun newChain(): Chain = Chain(chainCtor.newInstance(7))

        /** One Sonora DSPChain (= one DspEngine with its own filter state). */
        inner class Chain(private val chain: Any) {
            private val engine: Any = chainEngine.get(chain)!!

            fun configure(sampleRate: Int, channels: Int) {
                engineConfigure.invoke(engine, sampleRate, channels)
            }

            fun update(params: Any) {
                chainUpdate.invoke(chain, params)
            }

            /** [samples] interleaved Float32, processed in place. */
            fun process(samples: FloatArray, frames: Int) {
                chainProcess.invoke(chain, samples, frames)
            }

            /** What Sonora does on a seek/flush: start the filters clean. */
            fun reset() {
                engineResetNanos.setLong(engine, System.nanoTime())
                engineResetPending.setBoolean(engine, true)
            }
        }
    }
}
