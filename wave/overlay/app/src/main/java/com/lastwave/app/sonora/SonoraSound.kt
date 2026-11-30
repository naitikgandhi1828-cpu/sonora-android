/*
 * Sonora Wave: LastWave + Sonora 1.9's sound (equalizer, effects, output).
 *
 * SPDX-License-Identifier: GPL-3.0-only
 */

package com.lastwave.app.sonora

import android.content.Context
import android.content.SharedPreferences
import android.media.AudioDeviceCallback
import android.media.AudioDeviceInfo
import android.media.AudioManager
import android.os.Handler
import android.os.HandlerThread
import android.os.Looper
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

/** One band of Sonora's equalizer; [type] is the EQBandType ordinal (0 = Peak … 10 = Res High Shelf). */
data class SonoraBand(
    val id: String = UUID.randomUUID().toString(),
    val frequency: Float,
    val gain: Float = 0f,
    val bandwidth: Float = 1f,
    val type: Int = 0,
    val bypass: Boolean = false,
)

data class SonoraPreset(val name: String, val preampDB: Float, val bands: List<SonoraBand>, val builtIn: Boolean)

/**
 * Everything on Sonora 1.9's Equalizer, Effects and Output tabs that feeds its
 * DSP, with Sonora's own defaults (AppSettings).
 */
data class SonoraSoundState(
    /** Sonora Wave's master switch: off = LastWave's sound, untouched. */
    val soundOn: Boolean = false,
    // Equalizer
    val eqEnabled: Boolean = false,
    val eqPreampDB: Double = 0.0,
    val eqBands: List<SonoraBand> = SonoraSound.defaultFlat,
    val presetName: String = "Flat",
    val eqAutoPreamp: Boolean = true,
    val eqPerDevice: Boolean = true,
    val userPresets: List<SonoraPreset> = emptyList(),
    // Tone
    val toneEnabled: Boolean = false,
    val bassDB: Double = 0.0,
    val trebleDB: Double = 0.0,
    val bassFrequency: Double = 120.0,
    val trebleFrequency: Double = 6000.0,
    // Reverb (0 Studio, 1 Classic, 2 Lite). Classic/Lite defaults = preset "Scene".
    val reverbEnabled: Boolean = false,
    val reverbEngine: Int = 0,
    val reverbPresetName: String = "Scene",
    val reverbMix: Double = 0.45,
    val reverbDamp: Double = 0.41,
    val reverbFilter: Double = 0.7,
    val reverbFade: Double = 0.5,
    val reverbPreDelay: Double = 0.12,
    val reverbPreDelayMix: Double = 0.43,
    val reverbSize: Double = 0.24,
    val reverbClarity: Double = 0.6,
    val reverbBassDistance: Double = 0.6,
    // Studio reverb defaults = preset "Chamber".
    val studioPresetName: String = "Chamber",
    val studioMix: Double = 0.3,
    val studioDecay: Double = 1.6,
    val studioSize: Double = 0.45,
    val studioPreDelayMS: Double = 15.0,
    val studioBassDecay: Double = 1.2,
    val studioTrebleDecay: Double = 0.55,
    val studioLowCut: Double = 70.0,
    val studioHighCut: Double = 9000.0,
    val studioDiffusion: Double = 0.8,
    val studioModulation: Double = 0.3,
    val studioEarly: Double = 0.45,
    val studioWidth: Double = 1.0,
    val studioPresence: Double = 0.75,
    /** Not saved, as in Sonora: freeze is a live hold of the current tail. */
    val studioFreeze: Boolean = false,
    // Spatial
    val spatialEnabled: Boolean = false,
    val spatialAmount: Double = 60.0,
    val spatialWidth: Double = 1.25,
    val spatialCrossfeed: Double = 45.0,
    val spatialDepth: Double = 40.0,
    val spatialElevation: Double = 35.0,
    // Stereo field
    val stereoWidth: Double = 1.0,
    val balance: Double = 0.0,
    val monoDownmix: Boolean = false,
    // Output
    val limiterEnabled: Boolean = true,
    val limiterThresholdDB: Double = -0.5,
    val limiterReleaseMS: Double = 120.0,
    val masterPreampDB: Double = 0.0,
)

/**
 * Sonora's sound settings for Sonora Wave, in their own preferences file (same
 * keys as Sonora 1.9), so they never touch LastWave's own EQ.
 *
 * Construction is cheap and never blocks: Sonora's code loads on a background
 * thread and [presets] fills in when it is ready.
 */
class SonoraSound private constructor(context: Context) {
    private val app = context.applicationContext
    private val prefs: SharedPreferences = app.getSharedPreferences("sonora_eq", Context.MODE_PRIVATE)
    private val io = Handler(HandlerThread("SonoraSound").apply { start() }.looper)

    private val _state = MutableStateFlow(read())
    val state: StateFlow<SonoraSoundState> = _state

    data class Presets(
        val eq: List<SonoraPreset> = emptyList(),
        val reverb: List<ReverbPresetValues> = emptyList(),
        val studio: List<StudioPresetValues> = emptyList(),
        val spatial: List<SpatialPresetValues> = emptyList(),
        val bandTypes: List<String> = FALLBACK_TYPES,
        val engines: List<Pair<String, String>> = FALLBACK_ENGINES,
        val loaded: Boolean = false,
        val failed: Boolean = false,
    )

    private val _presets = MutableStateFlow(Presets())
    val presets: StateFlow<Presets> = _presets

    /** Current output, Sonora-style ("Bluetooth|Pixel Buds"), and its display name. */
    private val _route = MutableStateFlow(OutputRoute("Speaker|Phone Speaker", "Phone Speaker"))
    val route: StateFlow<OutputRoute> = _route

    val dsp: SonoraDsp.Api? get() = SonoraDsp.ready()

    init {
        soundOn.value = _state.value.soundOn
        CoroutineScope(Dispatchers.Default).launch { _state.collect { soundOn.value = it.soundOn } }
        io.post {
            val api = SonoraDsp.load(app)
            _presets.value = if (api == null) Presets(failed = true) else runCatching {
                Presets(api.builtInPresets(), api.reverbPresets(), api.studioPresets(), api.spatialPresets(),
                    api.bandTypeLabels, api.reverbEngineInfo, loaded = true)
            }.getOrElse { Presets(failed = true) }
        }
        Handler(Looper.getMainLooper()).post(::watchRoutes)
    }

    fun edit(change: (SonoraSoundState) -> SonoraSoundState) {
        _state.update(change)
        scheduleWrite()
    }

    // --- Equalizer -------------------------------------------------------

    /** What Sonora does when an EQ preset is tapped: its bands, its pre-amp, its name, and EQ on. */
    fun applyPreset(p: SonoraPreset) = edit {
        val flat = defaultFlat
        val bands = p.bands.take(flat.size) + flat.drop(p.bands.size)
        it.copy(eqBands = bands, eqPreampDB = p.preampDB.toDouble(), presetName = p.name, eqEnabled = true)
    }

    fun savePreset(name: String) = edit { s ->
        val p = SonoraPreset(name, s.eqPreampDB.toFloat(), s.eqBands, builtIn = false)
        val i = s.userPresets.indexOfFirst { it.name == name }
        val list = if (i >= 0) s.userPresets.toMutableList().also { it[i] = p } else listOf(p) + s.userPresets
        s.copy(userPresets = list, presetName = name)
    }

    fun deletePreset(name: String) = edit { s -> s.copy(userPresets = s.userPresets.filterNot { it.name == name }) }

    fun resetEq() = edit { it.copy(eqBands = defaultFlat.map { b -> b.copy(id = UUID.randomUUID().toString()) }, eqPreampDB = 0.0, presetName = "Flat") }

    // --- Effects (AppSettings.apply(ReverbPreset / StudioReverbPreset), applySpatialPreset) --

    fun applyReverb(p: ReverbPresetValues) = edit {
        it.copy(reverbMix = p.mix, reverbDamp = p.damp, reverbFilter = p.filter, reverbFade = p.fade,
            reverbPreDelay = p.preDelay, reverbPreDelayMix = p.preDelayMix, reverbSize = p.size, reverbPresetName = p.name)
    }

    fun applyStudio(p: StudioPresetValues) = edit {
        it.copy(studioMix = p.mix, studioDecay = p.decay, studioSize = p.size, studioPreDelayMS = p.preDelayMS,
            studioBassDecay = p.bassDecay, studioTrebleDecay = p.trebleDecay, studioLowCut = p.lowCut,
            studioHighCut = p.highCut, studioDiffusion = p.diffusion, studioModulation = p.modulation,
            studioEarly = p.early, studioWidth = p.width, studioPresence = p.presence, studioPresetName = p.name)
    }

    fun applySpatial(p: SpatialPresetValues) = edit {
        it.copy(spatialAmount = p.amount, spatialWidth = p.width, spatialCrossfeed = p.crossfeed,
            spatialDepth = p.depth, spatialElevation = p.elevation)
    }

    // --- Separate EQ per device (Sonora's EQRouteMemory) ------------------

    data class OutputRoute(val key: String, val label: String)

    private data class EqSnapshot(val enabled: Boolean, val preampDB: Double, val bands: List<SonoraBand>, val presetName: String)

    private fun watchRoutes() {
        val am = app.getSystemService(AudioManager::class.java) ?: return
        val onChange = {
            val next = currentRoute(am)
            val prev = _route.value
            if (next.key != prev.key) {
                _route.value = next
                switchEq(prev.key, next.key)
            }
        }
        am.registerAudioDeviceCallback(object : AudioDeviceCallback() {
            override fun onAudioDevicesAdded(added: Array<out AudioDeviceInfo>?) = onChange()
            override fun onAudioDevicesRemoved(removed: Array<out AudioDeviceInfo>?) = onChange()
        }, Handler(Looper.getMainLooper()))
        _route.value = currentRoute(am)
    }

    /** Keeps each output's EQ: store the old route's, restore the new one's if it has one. */
    private fun switchEq(from: String, to: String) {
        val s = _state.value
        if (!s.eqPerDevice) return
        val book = routeBook().apply { put(from, snapshotJson(EqSnapshot(s.eqEnabled, s.eqPreampDB, s.eqBands, s.presetName))) }
        val saved = book.optJSONObject(to)?.let { o ->
            runCatching { EqSnapshot(o.getBoolean("enabled"), o.getDouble("preampDB"), bandsFrom(o.getJSONArray("bands")), o.getString("presetName")) }.getOrNull()
        }
        prefs.edit().putString("eqRoutes", book.toString()).apply()
        if (saved != null) {
            edit { it.copy(eqEnabled = saved.enabled, eqPreampDB = saved.preampDB, eqBands = saved.bands, presetName = saved.presetName) }
        }
    }

    private fun routeBook(): JSONObject = prefs.getString("eqRoutes", null)?.let { runCatching { JSONObject(it) }.getOrNull() } ?: JSONObject()

    private fun snapshotJson(e: EqSnapshot) = JSONObject().put("enabled", e.enabled).put("preampDB", e.preampDB)
        .put("bands", bandsTo(e.bands)).put("presetName", e.presetName)

    // --- Storage -----------------------------------------------------------

    private val writeNow = Runnable { write(_state.value) }

    // Slider drags fire ~60 edits a second; writing JSON to disk on each was janky.
    private fun scheduleWrite() {
        io.removeCallbacks(writeNow)
        io.postDelayed(writeNow, 400)
    }

    private fun read(): SonoraSoundState {
        val p = prefs
        val d = SonoraSoundState()
        fun b(k: String, v: Boolean) = p.getBoolean(k, v)
        fun n(k: String, v: Double) = if (p.contains(k)) java.lang.Double.longBitsToDouble(p.getLong(k, v.toRawBits())) else v
        fun str(k: String, v: String) = p.getString(k, v) ?: v
        val bands = p.getString("eqBands", null)?.let { runCatching { bandsFrom(JSONArray(it)) }.getOrNull() }
            ?.takeIf { it.size == defaultFlat.size } ?: defaultFlat
        val users = p.getString("eqUserPresets", null)?.let { json ->
            runCatching {
                val a = JSONArray(json)
                List(a.length()) { i ->
                    val o = a.getJSONObject(i)
                    SonoraPreset(o.getString("name"), o.getDouble("preampDB").toFloat(), bandsFrom(o.getJSONArray("bands")), false)
                }
            }.getOrNull()
        }.orEmpty()
        val eqOn = b("eqOn", d.eqEnabled)
        return SonoraSoundState(
            // Sonora Wave 1.0 had no master switch: its EQ switch was the master.
            soundOn = b("wave.on", eqOn || SonoraFlavor.SOUND_ON_DEFAULT),
            eqEnabled = eqOn, eqPreampDB = n("eqPreamp", d.eqPreampDB), eqBands = bands,
            presetName = str("eqPresetName", d.presetName), eqAutoPreamp = b("eqAutoPre", d.eqAutoPreamp),
            eqPerDevice = b("eqPerDev", d.eqPerDevice), userPresets = users,
            toneEnabled = b("toneOn", d.toneEnabled), bassDB = n("bass", d.bassDB), trebleDB = n("treble", d.trebleDB),
            bassFrequency = n("bassFreq", d.bassFrequency), trebleFrequency = n("trebleFreq", d.trebleFrequency),
            reverbEnabled = b("revOn", d.reverbEnabled), reverbEngine = p.getInt("revEngine", d.reverbEngine),
            reverbPresetName = str("revPreset", d.reverbPresetName), reverbMix = n("revMix2", d.reverbMix),
            reverbDamp = n("revDamp2", d.reverbDamp), reverbFilter = n("revFilter", d.reverbFilter),
            reverbFade = n("revFade", d.reverbFade), reverbPreDelay = n("revPre2", d.reverbPreDelay),
            reverbPreDelayMix = n("revPreMix", d.reverbPreDelayMix), reverbSize = n("revSize", d.reverbSize),
            reverbClarity = n("revClarity", d.reverbClarity).coerceIn(0.0, 1.0),
            reverbBassDistance = n("revBassDist", d.reverbBassDistance).coerceIn(0.0, 1.0),
            studioPresetName = str("stPreset", d.studioPresetName), studioMix = n("stMix", d.studioMix),
            studioDecay = n("stDecay", d.studioDecay), studioSize = n("stSize", d.studioSize),
            studioPreDelayMS = n("stPre", d.studioPreDelayMS), studioBassDecay = n("stBass", d.studioBassDecay),
            studioTrebleDecay = n("stTreb", d.studioTrebleDecay), studioLowCut = n("stLowCut", d.studioLowCut),
            studioHighCut = n("stHighCut", d.studioHighCut), studioDiffusion = n("stDiff", d.studioDiffusion),
            studioModulation = n("stMod", d.studioModulation), studioEarly = n("stEarly", d.studioEarly),
            studioWidth = n("stWidth", d.studioWidth), studioPresence = n("stPresence", d.studioPresence).coerceIn(0.0, 1.0),
            spatialEnabled = b("spOn", d.spatialEnabled), spatialAmount = n("spAmt", d.spatialAmount),
            spatialWidth = n("spWidth", d.spatialWidth), spatialCrossfeed = n("spXf", d.spatialCrossfeed),
            spatialDepth = n("spDepth", d.spatialDepth), spatialElevation = n("spElev", d.spatialElevation),
            stereoWidth = n("width", d.stereoWidth), balance = n("balance", d.balance), monoDownmix = b("mono", d.monoDownmix),
            limiterEnabled = b("limOn", d.limiterEnabled), limiterThresholdDB = n("limThr", d.limiterThresholdDB),
            limiterReleaseMS = n("limRel", d.limiterReleaseMS), masterPreampDB = n("masterPreamp", d.masterPreampDB),
        )
    }

    private fun write(s: SonoraSoundState) {
        val users = JSONArray().apply {
            s.userPresets.forEach { u -> put(JSONObject().put("name", u.name).put("preampDB", u.preampDB.toDouble()).put("bands", bandsTo(u.bands))) }
        }
        prefs.edit().apply {
            fun n(k: String, v: Double) = putLong(k, v.toRawBits())
            putBoolean("wave.on", s.soundOn)
            putBoolean("eqOn", s.eqEnabled); n("eqPreamp", s.eqPreampDB); putString("eqBands", bandsTo(s.eqBands).toString())
            putString("eqPresetName", s.presetName); putBoolean("eqAutoPre", s.eqAutoPreamp); putBoolean("eqPerDev", s.eqPerDevice)
            putString("eqUserPresets", users.toString())
            putBoolean("toneOn", s.toneEnabled); n("bass", s.bassDB); n("treble", s.trebleDB)
            n("bassFreq", s.bassFrequency); n("trebleFreq", s.trebleFrequency)
            putBoolean("revOn", s.reverbEnabled); putInt("revEngine", s.reverbEngine); putString("revPreset", s.reverbPresetName)
            n("revMix2", s.reverbMix); n("revDamp2", s.reverbDamp); n("revFilter", s.reverbFilter); n("revFade", s.reverbFade)
            n("revPre2", s.reverbPreDelay); n("revPreMix", s.reverbPreDelayMix); n("revSize", s.reverbSize)
            n("revClarity", s.reverbClarity); n("revBassDist", s.reverbBassDistance)
            putString("stPreset", s.studioPresetName); n("stMix", s.studioMix); n("stDecay", s.studioDecay); n("stSize", s.studioSize)
            n("stPre", s.studioPreDelayMS); n("stBass", s.studioBassDecay); n("stTreb", s.studioTrebleDecay)
            n("stLowCut", s.studioLowCut); n("stHighCut", s.studioHighCut); n("stDiff", s.studioDiffusion)
            n("stMod", s.studioModulation); n("stEarly", s.studioEarly); n("stWidth", s.studioWidth); n("stPresence", s.studioPresence)
            putBoolean("spOn", s.spatialEnabled); n("spAmt", s.spatialAmount); n("spWidth", s.spatialWidth)
            n("spXf", s.spatialCrossfeed); n("spDepth", s.spatialDepth); n("spElev", s.spatialElevation)
            n("width", s.stereoWidth); n("balance", s.balance); putBoolean("mono", s.monoDownmix)
            putBoolean("limOn", s.limiterEnabled); n("limThr", s.limiterThresholdDB); n("limRel", s.limiterReleaseMS)
            n("masterPreamp", s.masterPreampDB)
        }.apply()
    }

    companion object {
        @Volatile private var instance: SonoraSound? = null

        /**
         * Sonora's master switch, for LastWave's engine: while it is on,
         * Studio Master Clarity (LastWave's always-on tone shaping: bass +3 dB,
         * presence +4 dB, air +5 dB, wider stereo) is paused, so Sonora's EQ
         * gets the same untouched audio it gets in Sonora.
         */
        val soundOn = MutableStateFlow(false)

        fun get(context: Context): SonoraSound =
            instance ?: synchronized(this) { instance ?: SonoraSound(context).also { instance = it } }

        /** Sonora's EQPreset.flatBands(): 31 Hz low shelf, peaks, 16 kHz high shelf, 1 octave. */
        val defaultFlat: List<SonoraBand> = listOf(31f, 62f, 125f, 250f, 500f, 1000f, 2000f, 4000f, 8000f, 16000f)
            .mapIndexed { i, hz -> SonoraBand(id = "b$i", frequency = hz, type = if (i == 0) 3 else if (i == 9) 4 else 0) }

        private val FALLBACK_TYPES = listOf(
            "Peak", "Low Pass", "High Pass", "Low Shelf", "High Shelf", "Res Low Pass",
            "Res High Pass", "Band Pass", "Notch", "Res Low Shelf", "Res High Shelf",
        )
        private val FALLBACK_ENGINES = listOf("Studio" to "", "Classic" to "", "Lite" to "")

        /** Sonora's route naming (PcmDecoder): which output is playing, by Android's own priority. */
        fun currentRoute(am: AudioManager): OutputRoute {
            val devices = am.getDevices(AudioManager.GET_DEVICES_OUTPUTS)
            fun kind(t: Int) = when (t) {
                AudioDeviceInfo.TYPE_BLUETOOTH_A2DP, 23, 26, 27, 30 -> "Bluetooth"
                AudioDeviceInfo.TYPE_USB_DEVICE, AudioDeviceInfo.TYPE_USB_ACCESSORY, AudioDeviceInfo.TYPE_USB_HEADSET -> "USB"
                AudioDeviceInfo.TYPE_WIRED_HEADSET, AudioDeviceInfo.TYPE_WIRED_HEADPHONES -> "Wired"
                AudioDeviceInfo.TYPE_HDMI, AudioDeviceInfo.TYPE_HDMI_ARC, 29 -> "HDMI"
                AudioDeviceInfo.TYPE_BUS -> "Car"
                else -> null
            }
            val order = listOf("Bluetooth", "USB", "Wired", "HDMI", "Car")
            val best = devices.mapNotNull { d -> kind(d.type)?.let { it to d } }.minByOrNull { order.indexOf(it.first) }
                ?: return OutputRoute("Speaker|Phone Speaker", "Phone Speaker")
            val (k, d) = best
            val name = if (k == "Wired") "Headphones" else d.productName?.toString()?.trim().orEmpty().ifEmpty { "Output" }
            return OutputRoute("$k|$name", name)
        }

        internal fun bandsTo(bands: List<SonoraBand>) = JSONArray().apply {
            bands.forEach { b ->
                put(JSONObject().put("id", b.id).put("frequency", b.frequency.toDouble()).put("gain", b.gain.toDouble())
                    .put("bandwidth", b.bandwidth.toDouble()).put("type", b.type).put("bypass", b.bypass))
            }
        }

        internal fun bandsFrom(a: JSONArray) = List(a.length()) { i ->
            val o = a.getJSONObject(i)
            SonoraBand(
                id = o.optString("id", UUID.randomUUID().toString()),
                frequency = o.getDouble("frequency").toFloat(), gain = o.getDouble("gain").toFloat(),
                bandwidth = o.getDouble("bandwidth").toFloat(), type = o.optInt("type", 0), bypass = o.optBoolean("bypass", false),
            )
        }
    }
}
