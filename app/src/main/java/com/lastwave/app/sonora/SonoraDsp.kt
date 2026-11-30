/*
 * Sonora Wave: LastWave + Sonora 1.9's sound (equalizer, effects, output).
 *
 * SPDX-License-Identifier: GPL-3.0-only
 */

package com.lastwave.app.sonora

import android.content.Context
import android.util.Log
import dalvik.system.DexClassLoader
import java.io.File
import java.lang.reflect.Constructor
import java.lang.reflect.Field
import java.lang.reflect.Method

/**
 * Sonora 1.9's own audio code, running unchanged.
 *
 * `assets/sonora19/sonora19.dex` is the `classes.dex` of the Sonora 1.9 APK,
 * byte for byte. It is loaded in its own class loader (parent: the Android
 * framework only), so Sonora's bundled Kotlin/Coil/AndroidX copies never mix
 * with LastWave's, and every sample is processed by Sonora's original
 * bytecode: EQ filter design (EqResponse), filter bank (BiquadBank), tone,
 * reverb engines (HallReverbUnit, FreeverbUnit, ReverbUnit), spatial
 * (SpatialUnit), limiter and stereo stage (SonoraDspUnit), and the chain that
 * drives them (DspEngine / DSPChain).
 *
 * Nothing here re-implements any of that; this file only finds the classes
 * and calls them. Names are the ones in Sonora's release build (its optimizer
 * merged DSPChain into `coil.request.RequestService`, built with
 * `RequestService(7)` exactly as Sonora's PlaybackEngine does).
 */
object SonoraDsp {
    private const val TAG = "SonoraDsp"
    private const val ASSET = "sonora19/sonora19.dex"

    @Volatile private var loaded: Api? = null
    @Volatile private var failed = false

    /** Already-loaded API, or null. Never blocks. */
    fun ready(): Api? = loaded

    /** Loads Sonora's code if needed (slow the first time: call off the main thread). */
    fun load(context: Context): Api? {
        loaded?.let { return it }
        if (failed) return null
        synchronized(this) {
            loaded?.let { return it }
            if (failed) return null
            return try {
                Api(classLoader(context.applicationContext)).also { loaded = it }
            } catch (t: Throwable) {
                failed = true
                Log.e(TAG, "Could not load Sonora 1.9's audio code; Sonora sound is off", t)
                null
            }
        }
    }

    /**
     * A file-backed loader, not an in-memory one: ART JIT-compiles and
     * background-compiles a dex file on disk, so Sonora's per-sample loops
     * don't run in the interpreter on the audio thread.
     */
    private fun classLoader(context: Context): ClassLoader {
        val version = runCatching {
            context.packageManager.getPackageInfo(context.packageName, 0).lastUpdateTime
        }.getOrDefault(0L)
        val dir = File(context.codeCacheDir, "sonora19").apply { mkdirs() }
        val dex = File(dir, "sonora19-$version.dex")
        if (!dex.isFile) {
            dir.listFiles()?.forEach { it.delete() }
            val tmp = File(dir, "tmp.dex")
            context.assets.open(ASSET).use { input -> tmp.outputStream().use { input.copyTo(it) } }
            check(tmp.renameTo(dex)) { "could not place Sonora's dex" }
        }
        // Android 14 refuses to load a writable dex file.
        dex.setReadOnly()
        val parent = Context::class.java.classLoader ?: ClassLoader.getSystemClassLoader().parent
        return DexClassLoader(dex.absolutePath, null, null, parent)
    }

    /** Reflection handles into Sonora's classes. */
    class Api(private val loader: ClassLoader) {
        private fun cls(name: String): Class<*> = Class.forName(name, true, loader)
        /** Any other Sonora class (tag reader / writer, see library/SonoraTags.kt). */
        fun sonoraClass(name: String): Class<*> = cls(name)
        private fun Any.d(field: String): Double = javaClass.getField(field).getDouble(this)
        private fun Any.s(field: String): String = javaClass.getField(field).get(this) as String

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
        private val spatialPresetClass = cls("com.sonora.player.settings.SpatialPreset")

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
        private val bandTypes: List<Any> = values(bandTypeClass)
        private val reverbEngines: List<Any> = values(reverbEngineClass)
        private val filtersMethod: Method =
            responseClass.getMethod("filters", List::class.java, Double::class.javaPrimitiveType)
        private val responseMethod: Method = responseClass.getMethod(
            "responseDB",
            Double::class.javaPrimitiveType,
            java.util.ArrayList::class.java,
            Double::class.javaPrimitiveType,
        )

        private fun values(c: Class<*>): List<Any> = (c.getMethod("values").invoke(null) as Array<*>).map { it!! }

        /** Band type labels in Sonora's order ("Peak", "Low Pass", …, "Res High Shelf"). */
        val bandTypeLabels: List<String> = bandTypes.map { runCatching { it.s("label") }.getOrDefault(it.toString()) }

        /** Reverb engines in Sonora's order: Studio, Classic, Lite, with Sonora's descriptions. */
        val reverbEngineInfo: List<Pair<String, String>> = reverbEngines.map { e ->
            runCatching { e.s("label") to e.s("blurb") }.getOrDefault(e.toString() to "")
        }

        fun newBand(b: SonoraBand): Any = bandCtor.newInstance(
            b.id, b.frequency, b.gain, b.bandwidth, bandTypes[b.type.coerceIn(0, bandTypes.size - 1)], b.bypass,
        )

        private fun toApp(band: Any): SonoraBand {
            val c = band.javaClass
            return SonoraBand(
                id = c.getField("id").get(band) as String,
                frequency = c.getField("frequency").getFloat(band),
                gain = c.getField("gain").getFloat(band),
                bandwidth = c.getField("bandwidth").getFloat(band),
                type = bandTypes.indexOf(c.getField("type").get(band)).coerceAtLeast(0),
                bypass = c.getField("bypass").getBoolean(band),
            )
        }

        /** Sonora's ten default bands: low shelf, eight peaks, high shelf. */
        fun flatBands(): List<SonoraBand> =
            (presetCompanionClass.getMethod("flatBands").invoke(null) as List<*>).map { toApp(it!!) }

        /** Sonora 1.9's built-in EQ presets, exactly as shipped. */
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

        /** Classic / Lite reverb presets (Studio, Small Room, …, Stadium). */
        fun reverbPresets(): List<ReverbPresetValues> =
            (reverbPresetClass.getField("all").get(null) as List<*>).map { p ->
                p!!.run {
                    ReverbPresetValues(s("name"), d("mix"), d("damp"), d("filter"), d("fade"), d("preDelay"), d("preDelayMix"), d("size"))
                }
            }

        /** Studio reverb presets (Vocal Booth, Drum Room, …), with Sonora's presence for each. */
        fun studioPresets(): List<StudioPresetValues> =
            (studioPresetClass.getField("all").get(null) as List<*>).map { p ->
                p!!.run {
                    StudioPresetValues(
                        s("name"), d("mix"), d("decay"), d("size"), d("preDelayMS"), d("bassDecay"), d("trebleDecay"),
                        d("lowCut"), d("highCut"), d("diffusion"), d("modulation"), d("early"), d("width"),
                        studioPresetClass.getMethod("getPresence").invoke(this) as Double,
                    )
                }
            }

        /** Spatial presets (Subtle, Headphones, Wide, Concert Hall). */
        fun spatialPresets(): List<SpatialPresetValues> = values(spatialPresetClass).map { p ->
            p.run { SpatialPresetValues(s("label"), d("amount"), d("width"), d("crossfeed"), d("depth"), d("elevation")) }
        }

        /** Sonora's `DspParams.from(AppSettings, sourceGain)` argument list, filled from [s]. */
        fun params(s: SonoraSoundState): Any = paramsCtor.newInstance(
            0.0, s.eqEnabled, s.eqBands.map(::newBand), s.eqPreampDB, s.eqAutoPreamp,
            s.toneEnabled, s.bassDB, s.trebleDB, s.bassFrequency, s.trebleFrequency,
            s.reverbEnabled, reverbEngines[s.reverbEngine.coerceIn(0, reverbEngines.size - 1)],
            s.reverbMix, s.reverbDamp, s.reverbFilter, s.reverbFade, s.reverbPreDelay, s.reverbPreDelayMix, s.reverbSize,
            s.reverbClarity, s.reverbBassDistance,
            s.studioMix, s.studioDecay, s.studioSize, s.studioPreDelayMS, s.studioBassDecay, s.studioTrebleDecay,
            s.studioLowCut, s.studioHighCut, s.studioDiffusion, s.studioModulation, s.studioEarly, s.studioWidth,
            s.studioPresence, s.studioFreeze,
            s.spatialEnabled, s.spatialAmount, s.spatialWidth, s.spatialCrossfeed, s.spatialDepth, s.spatialElevation,
            s.stereoWidth, s.balance, s.monoDownmix,
            s.limiterEnabled, s.limiterThresholdDB, s.limiterReleaseMS, s.masterPreampDB,
        )

        /** Sonora's own EQ response (dB) of [bands] at each frequency. */
        fun response(bands: List<SonoraBand>, freqs: DoubleArray, sampleRate: Double = 48000.0): DoubleArray {
            val filters = filtersMethod.invoke(null, bands.map(::newBand), sampleRate)
            return DoubleArray(freqs.size) { i -> responseMethod.invoke(null, freqs[i], filters, sampleRate) as Double }
        }

        // --- Sonora's duplicate rules (library/DuplicateFinder) ---------------

        private val finderClass = cls("com.sonora.player.library.DuplicateFinder")
        private val rawTagsClass = cls("com.sonora.player.library.DuplicateFinder\$RawTags")
        private val songKeyClass = cls("com.sonora.player.library.SongKey")
        private val trackClass = cls("com.sonora.player.library.Track")
        private val rawTagsCtor: Constructor<*> = rawTagsClass.getConstructor(
            String::class.java, String::class.java, String::class.java, String::class.java, String::class.java,
        )
        private val keyMethod: Method = finderClass.getMethod("key", rawTagsClass)
        private val signatureMethod: Method = finderClass.getMethod("signature", songKeyClass, Double::class.javaPrimitiveType)
        private val isBetterMethod: Method = finderClass.getMethod("isBetter", trackClass, trackClass)
        private val trackCtor: Constructor<*> = trackClass.constructors.first {
            it.parameterTypes.size == 36 && it.parameterTypes[0] == String::class.java
        }

        /**
         * Sonora's duplicate signature: its normalized title/artist/album key
         * (drops "feat.", "(Remastered)", "copy (2)", track numbers, …) plus the
         * duration in whole seconds. Same signature = the same song.
         */
        fun duplicateSignature(title: String, artist: String, albumArtist: String, album: String, fileName: String, durationSec: Double): String =
            signatureMethod.invoke(null, keyMethod.invoke(null, rawTagsCtor.newInstance(title, artist, albumArtist, album, fileName)), durationSec) as String

        /** Sonora's loose identity for "possible duplicates": title without labels like "(Remastered)", primary artist. */
        fun looseKey(title: String, artist: String, albumArtist: String, album: String, fileName: String): String {
            val k = keyMethod.invoke(null, rawTagsCtor.newInstance(title, artist, albumArtist, album, fileName))!!
            fun f(n: String) = songKeyClass.getField(n).get(k) as String
            return f("looseTitle") + "\u001f" + f("primaryArtist")
        }

        /** A Sonora Track carrying what its "which copy is better" rule looks at. */
        fun qualityTrack(id: String, path: String, title: String, artist: String, album: String, durationSec: Double, fileSize: Long, ext: String): Any =
            trackCtor.newInstance(
                id, null, path.substringAfterLast('/'), path, title, artist, "", album, "", "",
                null, null, null, null, "", null,
                durationSec, 0.0, 2, null, null, fileSize, ext.lowercase(), "",
                null, null, null, null, null, 0L, 0L, 0, null, 0, null, false,
            )

        /** Sonora's DuplicateFinder.isBetter: lossless first, then quality, then tags. */
        fun isBetter(a: Any, than: Any): Boolean = isBetterMethod.invoke(null, a, than) as Boolean

        fun newChain(): Chain = Chain(chainCtor.newInstance(7))

        /** One Sonora DSPChain (= one DspEngine with its own filter and reverb state). */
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

            /** What Sonora does on a seek/flush: start the filters and reverb clean. */
            fun reset() {
                engineResetNanos.setLong(engine, System.nanoTime())
                engineResetPending.setBoolean(engine, true)
            }
        }
    }
}

data class ReverbPresetValues(
    val name: String, val mix: Double, val damp: Double, val filter: Double, val fade: Double,
    val preDelay: Double, val preDelayMix: Double, val size: Double,
)

data class StudioPresetValues(
    val name: String, val mix: Double, val decay: Double, val size: Double, val preDelayMS: Double,
    val bassDecay: Double, val trebleDecay: Double, val lowCut: Double, val highCut: Double,
    val diffusion: Double, val modulation: Double, val early: Double, val width: Double, val presence: Double,
)

data class SpatialPresetValues(
    val name: String, val amount: Double, val width: Double, val crossfeed: Double, val depth: Double, val elevation: Double,
)
