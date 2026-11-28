/*
 * Sonora Wave: LastWave + Sonora 1.9's equalizer.
 *
 * SPDX-License-Identifier: GPL-3.0-only
 */

package com.lastwave.app.sonora

import android.content.Context
import android.content.SharedPreferences
import kotlinx.coroutines.flow.MutableStateFlow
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

data class SonoraPreset(
    val name: String,
    val preampDB: Float,
    val bands: List<SonoraBand>,
    val builtIn: Boolean,
)

/** The Sonora settings that feed its DSP, with Sonora 1.9's defaults. */
data class SonoraEqState(
    val eqEnabled: Boolean = false,
    val eqPreampDB: Double = 0.0,
    val eqBands: List<SonoraBand>,
    val presetName: String = "Flat",
    val eqAutoPreamp: Boolean = true,
    val userPresets: List<SonoraPreset> = emptyList(),
    val toneEnabled: Boolean = false,
    val bassDB: Double = 0.0,
    val trebleDB: Double = 0.0,
    val bassFrequency: Double = 120.0,
    val trebleFrequency: Double = 6000.0,
    val limiterEnabled: Boolean = true,
    val limiterThresholdDB: Double = -0.5,
    val limiterReleaseMS: Double = 120.0,
    val masterPreampDB: Double = 0.0,
    val stereoWidth: Double = 1.0,
    val balance: Double = 0.0,
    val monoDownmix: Boolean = false,
)

/**
 * Sonora's equalizer settings for Sonora Wave. Keys and defaults are Sonora
 * 1.9's own (AppSettings: "eqOn", "eqPreamp", "eqBands", …), kept in a separate
 * preferences file so they never touch LastWave's equalizer.
 */
class SonoraEq private constructor(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("sonora_eq", Context.MODE_PRIVATE)
    val dsp: SonoraDsp.Api? = SonoraDsp.api(context)

    /** Sonora's own built-in presets (Flat, Acoustic, Bass Boost, …). */
    val builtInPresets: List<SonoraPreset> = runCatching { dsp?.builtInPresets() }.getOrNull().orEmpty()
    val bandTypeLabels: List<String> = dsp?.bandTypeLabels ?: FALLBACK_TYPES
    private val flat: List<SonoraBand> = runCatching { dsp?.flatBands() }.getOrNull() ?: fallbackFlat()

    private val _state = MutableStateFlow(read())
    val state: StateFlow<SonoraEqState> = _state

    val isAvailable: Boolean get() = dsp != null

    fun flatBands(): List<SonoraBand> = flat.map { it.copy(id = UUID.randomUUID().toString()) }

    fun edit(change: (SonoraEqState) -> SonoraEqState) {
        _state.update(change)
        write(_state.value)
    }

    /** What Sonora does when a preset is tapped: its bands, its pre-amp, its name, and EQ on. */
    fun applyPreset(p: SonoraPreset) = edit {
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

    fun reset() = edit { it.copy(eqBands = flatBands(), eqPreampDB = 0.0, presetName = "Flat") }

    private fun read(): SonoraEqState {
        val p = prefs
        val d = SonoraEqState(eqBands = flat)
        val bands = p.getString("eqBands", null)?.let { runCatching { bandsFrom(JSONArray(it)) }.getOrNull() }
            ?.takeIf { it.size == flat.size } ?: flat
        val users = p.getString("eqUserPresets", null)?.let { json ->
            runCatching {
                val a = JSONArray(json)
                List(a.length()) { i ->
                    val o = a.getJSONObject(i)
                    SonoraPreset(o.getString("name"), o.getDouble("preampDB").toFloat(), bandsFrom(o.getJSONArray("bands")), false)
                }
            }.getOrNull()
        }.orEmpty()
        fun dbl(k: String, v: Double) = java.lang.Double.longBitsToDouble(p.getLong(k, v.toRawBits()))
        return SonoraEqState(
            eqEnabled = p.getBoolean("eqOn", d.eqEnabled),
            eqPreampDB = dbl("eqPreamp", d.eqPreampDB),
            eqBands = bands,
            presetName = p.getString("eqPresetName", d.presetName) ?: d.presetName,
            eqAutoPreamp = p.getBoolean("eqAutoPre", d.eqAutoPreamp),
            userPresets = users,
            toneEnabled = p.getBoolean("toneOn", d.toneEnabled),
            bassDB = dbl("bass", d.bassDB),
            trebleDB = dbl("treble", d.trebleDB),
            bassFrequency = dbl("bassFreq", d.bassFrequency),
            trebleFrequency = dbl("trebleFreq", d.trebleFrequency),
            limiterEnabled = p.getBoolean("limOn", d.limiterEnabled),
            limiterThresholdDB = dbl("limThr", d.limiterThresholdDB),
            limiterReleaseMS = dbl("limRel", d.limiterReleaseMS),
            masterPreampDB = dbl("masterPreamp", d.masterPreampDB),
            stereoWidth = dbl("width", d.stereoWidth),
            balance = dbl("balance", d.balance),
            monoDownmix = p.getBoolean("mono", d.monoDownmix),
        )
    }

    private fun write(s: SonoraEqState) {
        val users = JSONArray().apply {
            s.userPresets.forEach { u ->
                put(JSONObject().put("name", u.name).put("preampDB", u.preampDB.toDouble()).put("bands", bandsTo(u.bands)))
            }
        }
        prefs.edit().apply {
            putBoolean("eqOn", s.eqEnabled)
            putLong("eqPreamp", s.eqPreampDB.toRawBits())
            putString("eqBands", bandsTo(s.eqBands).toString())
            putString("eqPresetName", s.presetName)
            putBoolean("eqAutoPre", s.eqAutoPreamp)
            putString("eqUserPresets", users.toString())
            putBoolean("toneOn", s.toneEnabled)
            putLong("bass", s.bassDB.toRawBits())
            putLong("treble", s.trebleDB.toRawBits())
            putLong("bassFreq", s.bassFrequency.toRawBits())
            putLong("trebleFreq", s.trebleFrequency.toRawBits())
            putBoolean("limOn", s.limiterEnabled)
            putLong("limThr", s.limiterThresholdDB.toRawBits())
            putLong("limRel", s.limiterReleaseMS.toRawBits())
            putLong("masterPreamp", s.masterPreampDB.toRawBits())
            putLong("width", s.stereoWidth.toRawBits())
            putLong("balance", s.balance.toRawBits())
            putBoolean("mono", s.monoDownmix)
        }.apply()
    }

    private fun bandsTo(bands: List<SonoraBand>) = JSONArray().apply {
        bands.forEach { b ->
            put(
                JSONObject().put("id", b.id).put("frequency", b.frequency.toDouble()).put("gain", b.gain.toDouble())
                    .put("bandwidth", b.bandwidth.toDouble()).put("type", b.type).put("bypass", b.bypass),
            )
        }
    }

    private fun bandsFrom(a: JSONArray) = List(a.length()) { i ->
        val o = a.getJSONObject(i)
        SonoraBand(
            id = o.optString("id", UUID.randomUUID().toString()),
            frequency = o.getDouble("frequency").toFloat(),
            gain = o.getDouble("gain").toFloat(),
            bandwidth = o.getDouble("bandwidth").toFloat(),
            type = o.optInt("type", 0),
            bypass = o.optBoolean("bypass", false),
        )
    }

    companion object {
        @Volatile private var instance: SonoraEq? = null

        fun get(context: Context): SonoraEq =
            instance ?: synchronized(this) { instance ?: SonoraEq(context.applicationContext).also { instance = it } }

        private val FALLBACK_TYPES = listOf(
            "Peak", "Low Pass", "High Pass", "Low Shelf", "High Shelf", "Res Low Pass",
            "Res High Pass", "Band Pass", "Notch", "Res Low Shelf", "Res High Shelf",
        )

        // Sonora's flatBands(): 31 Hz low shelf, peaks, 16 kHz high shelf, 1 octave.
        private fun fallbackFlat(): List<SonoraBand> {
            val f = listOf(31f, 62f, 125f, 250f, 500f, 1000f, 2000f, 4000f, 8000f, 16000f)
            return f.mapIndexed { i, hz -> SonoraBand(frequency = hz, type = if (i == 0) 3 else if (i == f.lastIndex) 4 else 0) }
        }
    }
}
