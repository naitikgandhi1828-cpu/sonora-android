/*
 * Sonora Wave: LastWave + Sonora 1.9's sound (equalizer, effects, output).
 *
 * SPDX-License-Identifier: GPL-3.0-only
 */

package com.lastwave.app.ui.sonora

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.AlertDialog
import com.lastwave.app.ui.sonora.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.lastwave.app.sonora.SonoraBand
import com.lastwave.app.sonora.SonoraSound
import com.lastwave.app.sonora.SonoraSoundState
import java.util.Locale
import kotlin.math.abs
import kotlin.math.ln
import kotlin.math.exp
import kotlin.math.pow

private const val GAIN_RANGE = 12f // Sonora's band faders: -12 … +12 dB
private val TABS = listOf("Equalizer", "Effects", "Output", "Library") // Sonora's Sound tabs + its library tools

/** Sonora 1.9's Sound screen (Equalizer, Effects, Output) and library tools. Separate from LastWave's own EQ. */
@Composable
fun SonoraSoundDialog(onDismiss: () -> Unit) {
    val sound = SonoraSound.get(LocalContext.current)
    val s by sound.state.collectAsState()
    val presets by sound.presets.collectAsState()
    val bitPerfect by SonoraSound.bitPerfect.collectAsState()
    var tab by rememberSaveable { mutableIntStateOf(0) }

    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false, decorFitsSystemWindows = false)) {
        Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.surface) {
            Column(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding()) {
                Row(Modifier.padding(horizontal = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onDismiss) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back") }
                    Text("Sonora", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                    Switch(checked = s.soundOn, onCheckedChange = { on -> sound.edit { it.copy(soundOn = on) } }, modifier = Modifier.padding(end = 12.dp))
                }
                LazyRow(Modifier.padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(TABS.size) { i -> val t = TABS[i]; FilterChip(selected = tab == i, onClick = { tab = i }, label = { Text(t) }) }
                }
                if (presets.failed) {
                    Text(
                        "Sonora's audio engine couldn't load on this device, so these settings have no effect.",
                        color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(16.dp),
                    )
                } else if (!s.soundOn && tab < 3) {
                    Text(
                        "Sonora sound is off: you hear LastWave's own sound. Turn on the switch above to hear these settings.",
                        style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    )
                } else if (bitPerfect && tab < 3) {
                    Text(
                        "Bit-Perfect is on, and it skips every equalizer, Sonora's too. Turn it off in Settings → Audio & Playback to hear these settings.",
                        color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    )
                }
                Column(
                    Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(20.dp),
                ) {
                    when (tab) {
                        0 -> EqualizerTab(sound, s, presets)
                        1 -> EffectsTab(sound, s, presets)
                        2 -> OutputTab(sound, s)
                        else -> LibraryTab()
                    }
                    Spacer(Modifier.height(24.dp))
                }
            }
        }
    }
}

// --- Equalizer -------------------------------------------------------------

@Composable
private fun EqualizerTab(sound: SonoraSound, s: SonoraSoundState, presets: SonoraSound.Presets) {
    var selected by remember { mutableStateOf<Int?>(null) }
    var saving by remember { mutableStateOf(false) }
    var deleting by remember { mutableStateOf<String?>(null) }
    val route by sound.route.collectAsState()
    fun bands(change: (List<SonoraBand>) -> List<SonoraBand>) =
        sound.edit { it.copy(eqBands = change(it.eqBands), presetName = "Custom") }

    Card("Equalizer", s.eqEnabled, { v -> sound.edit { it.copy(eqEnabled = v) } }, subtitle = s.presetName) {
        EqCurve(sound, s)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(presets.eq + s.userPresets, key = { (if (it.builtIn) "b:" else "u:") + it.name }) { p ->
                PresetChip(p.name, s.presetName == p.name, { sound.applyPreset(p) }, if (p.builtIn) null else ({ deleting = p.name }))
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            TextButton(onClick = { saving = true }) { Text("Save preset") }
            TextButton(onClick = { sound.resetEq(); selected = null }) { Text("Reset") }
        }
        Row(Modifier.fillMaxWidth()) {
            s.eqBands.forEachIndexed { i, b ->
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.weight(1f)) {
                    Text("%+.1f".format(Locale.ROOT, b.gain), style = MaterialTheme.typography.labelSmall)
                    VerticalFader(b.gain, !b.bypass) { g -> bands { l -> l.mapIndexed { j, x -> if (j == i) x.copy(gain = g) else x } } }
                    Text(
                        hzShort(b.frequency.toDouble()),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = if (selected == i) FontWeight.Bold else FontWeight.Normal,
                        color = if (selected == i) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.pointerInput(i) { detectTapGestures { selected = if (selected == i) null else i } }.padding(vertical = 8.dp),
                    )
                }
            }
        }
        selected?.let { i ->
            s.eqBands.getOrNull(i)?.let { b -> BandDetail(i, b, presets.bandTypes) { nb -> bands { l -> l.mapIndexed { j, x -> if (j == i) nb else x } } } }
        }
    }
    Card("Pre-amp") {
        LinSlider("Pre-amp", s.eqPreampDB, -12.0..12.0, ::db) { v -> sound.edit { it.copy(eqPreampDB = v, presetName = "Custom") } }
        SwitchRow("Auto pre-amp", "Lowers the level so boosted bands don't clip", s.eqAutoPreamp) { v -> sound.edit { it.copy(eqAutoPreamp = v) } }
    }
    Card("Device") {
        SwitchRow("Separate EQ per device", "Now playing on: ${route.label}", s.eqPerDevice) { v -> sound.edit { it.copy(eqPerDevice = v) } }
    }

    if (saving) {
        var name by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { saving = false },
            title = { Text("Save preset") },
            text = { OutlinedTextField(name, { name = it }, singleLine = true, label = { Text("Name") }) },
            confirmButton = { TextButton(enabled = name.isNotBlank(), onClick = { sound.savePreset(name.trim()); saving = false }) { Text("Save") } },
            dismissButton = { TextButton(onClick = { saving = false }) { Text("Cancel") } },
        )
    }
    deleting?.let { name ->
        AlertDialog(
            onDismissRequest = { deleting = null },
            title = { Text("Delete \"$name\"?") },
            confirmButton = { TextButton(onClick = { sound.deletePreset(name); deleting = null }) { Text("Delete") } },
            dismissButton = { TextButton(onClick = { deleting = null }) { Text("Cancel") } },
        )
    }
}

/** EQ response from Sonora's own EqResponse.responseDB, plus the pre-amp. */
@Composable
private fun EqCurve(sound: SonoraSound, s: SonoraSoundState) {
    val freqs = remember { DoubleArray(96) { i -> 20.0 * 1000.0.pow(i / 95.0) } }
    val curve = remember(s.eqBands, sound.dsp) { runCatching { sound.dsp?.response(s.eqBands, freqs) }.getOrNull() }
    val line = MaterialTheme.colorScheme.primary
    val grid = MaterialTheme.colorScheme.outlineVariant
    val preamp = s.eqPreampDB.toFloat()
    val on = s.eqEnabled && s.soundOn
    Canvas(Modifier.fillMaxWidth().height(120.dp).clip(RoundedCornerShape(16.dp)).background(MaterialTheme.colorScheme.surfaceContainer)) {
        val mid = size.height / 2
        val perDb = size.height / (2 * (GAIN_RANGE + 6))
        drawLine(grid, Offset(0f, mid), Offset(size.width, mid))
        val c = curve ?: return@Canvas
        val path = Path()
        c.forEachIndexed { i, v ->
            val x = size.width * i / (c.size - 1)
            val y = mid - ((v.toFloat() + preamp).coerceIn(-GAIN_RANGE - 6, GAIN_RANGE + 6)) * perDb
            if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }
        drawPath(path, line.copy(alpha = if (on) 1f else 0.35f), style = Stroke(width = 2.dp.toPx()))
    }
}

@Composable
private fun VerticalFader(value: Float, enabled: Boolean, onChange: (Float) -> Unit) {
    val track = MaterialTheme.colorScheme.surfaceContainerHighest
    val fill = MaterialTheme.colorScheme.primary.copy(alpha = if (enabled) 1f else 0.35f)
    val latest by rememberUpdatedState(onChange)
    // Sonora's fader: no steps, and a small catch at 0 dB.
    fun toGain(y: Float, h: Float) = ((0.5f - y / h) * 2 * GAIN_RANGE).coerceIn(-GAIN_RANGE, GAIN_RANGE).let { if (abs(it) < 0.6f) 0f else it }
    Box(
        Modifier.width(36.dp).height(170.dp)
            .pointerInput(Unit) { detectTapGestures { latest(toGain(it.y, size.height.toFloat())) } }
            .pointerInput(Unit) { detectVerticalDragGestures { change, _ -> latest(toGain(change.position.y, size.height.toFloat())) } },
    ) {
        Canvas(Modifier.fillMaxSize()) {
            val x = size.width / 2
            val w = 4.dp.toPx()
            drawLine(track, Offset(x, 0f), Offset(x, size.height), strokeWidth = w)
            val y = size.height * (0.5f - value / (2 * GAIN_RANGE))
            drawLine(fill, Offset(x, size.height / 2), Offset(x, y), strokeWidth = w)
            drawCircle(fill, radius = 8.dp.toPx(), center = Offset(x, y))
        }
    }
}

@Composable
private fun BandDetail(index: Int, b: SonoraBand, types: List<String>, onChange: (SonoraBand) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text("Band ${index + 1}", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(types.size) { t -> FilterChip(selected = b.type == t, onClick = { onChange(b.copy(type = t)) }, label = { Text(types[t]) }) }
        }
        LogSlider("Frequency", b.frequency.toDouble(), 20.0, 20000.0, ::hz) { onChange(b.copy(frequency = it.toFloat())) }
        LinSlider("Bandwidth (Q)", b.bandwidth.toDouble(), 0.05..5.0, { "%.2f oct".format(Locale.ROOT, it) }) { onChange(b.copy(bandwidth = it.toFloat())) }
        SwitchRow("Bypass this band", null, b.bypass) { onChange(b.copy(bypass = it)) }
    }
}

// --- Effects ---------------------------------------------------------------

@Composable
private fun EffectsTab(sound: SonoraSound, s: SonoraSoundState, presets: SonoraSound.Presets) {
    Card("Tone", s.toneEnabled, { v -> sound.edit { it.copy(toneEnabled = v) } }) {
        LinSlider("Bass", s.bassDB, -18.0..18.0, ::db) { v -> sound.edit { it.copy(bassDB = v) } }
        LinSlider("Bass Corner", s.bassFrequency, 40.0..400.0, ::hz) { v -> sound.edit { it.copy(bassFrequency = v) } }
        LinSlider("Treble", s.trebleDB, -18.0..18.0, ::db) { v -> sound.edit { it.copy(trebleDB = v) } }
        LinSlider("Treble Corner", s.trebleFrequency, 2000.0..14000.0, ::hz) { v -> sound.edit { it.copy(trebleFrequency = v) } }
    }

    Card("Reverb", s.reverbEnabled, { v -> sound.edit { it.copy(reverbEnabled = v) } }) {
        Text("Engine", style = MaterialTheme.typography.bodyMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            presets.engines.forEachIndexed { i, (label, _) ->
                FilterChip(selected = s.reverbEngine == i, onClick = { sound.edit { it.copy(reverbEngine = i) } }, label = { Text(label) })
            }
        }
        presets.engines.getOrNull(s.reverbEngine)?.second?.takeIf { it.isNotBlank() }?.let {
            Text(it, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        if (s.reverbEngine == 0) StudioReverb(sound, s, presets) else ClassicReverb(sound, s, presets)
    }

    Card("Spatial", s.spatialEnabled, { v -> sound.edit { it.copy(spatialEnabled = v) } }) {
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(presets.spatial, key = { it.name }) { p ->
                val on = s.spatialAmount == p.amount && s.spatialWidth == p.width && s.spatialCrossfeed == p.crossfeed &&
                    s.spatialDepth == p.depth && s.spatialElevation == p.elevation
                FilterChip(selected = on, onClick = { sound.applySpatial(p) }, label = { Text(p.name) })
            }
        }
        LinSlider("Amount", s.spatialAmount, 0.0..100.0, ::pct0) { v -> sound.edit { it.copy(spatialAmount = v) } }
        LinSlider("Width", s.spatialWidth, 0.0..2.0, ::times) { v -> sound.edit { it.copy(spatialWidth = v) } }
        LinSlider("Crossfeed", s.spatialCrossfeed, 0.0..100.0, ::pct0) { v -> sound.edit { it.copy(spatialCrossfeed = v) } }
        LinSlider("Room Depth", s.spatialDepth, 0.0..100.0, ::pct0) { v -> sound.edit { it.copy(spatialDepth = v) } }
        LinSlider("Height", s.spatialElevation, 0.0..100.0, ::pct0) { v -> sound.edit { it.copy(spatialElevation = v) } }
    }

    Card("Stereo Field") {
        LinSlider("Width", s.stereoWidth, 0.0..2.0, { "%.0f%%".format(Locale.ROOT, it * 100) }) { v -> sound.edit { it.copy(stereoWidth = v) } }
        LinSlider("Balance", s.balance, -1.0..1.0, ::balance) { v -> sound.edit { it.copy(balance = v) } }
        SwitchRow("Mono", null, s.monoDownmix) { v -> sound.edit { it.copy(monoDownmix = v) } }
    }
    Text(
        "Speed and pitch are in the player's Audio sheet.",
        style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
}

/** Sonora's Studio reverb: presets, Freeze, then Space / Character / Tone. */
@Composable
private fun StudioReverb(sound: SonoraSound, s: SonoraSoundState, presets: SonoraSound.Presets) {
    fun st(change: (SonoraSoundState) -> SonoraSoundState) = sound.edit { change(it).copy(studioPresetName = "Custom") }
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items(presets.studio, key = { it.name }) { p ->
            FilterChip(selected = s.studioPresetName == p.name, onClick = { sound.applyStudio(p) }, label = { Text(p.name) })
        }
    }
    SwitchRow("Freeze", "Holds the current tail", s.studioFreeze) { v -> sound.edit { it.copy(studioFreeze = v) } }
    Section("Space")
    LinSlider("Mix", s.studioMix, 0.0..1.0, ::pct) { v -> st { it.copy(studioMix = v) } }
    LogSlider("Decay", s.studioDecay, 0.2, 20.0, { "%.2f s".format(Locale.ROOT, it) }) { v -> st { it.copy(studioDecay = v) } }
    LinSlider("Size", s.studioSize, 0.0..1.0, ::pct) { v -> st { it.copy(studioSize = v) } }
    LinSlider("Pre-delay", s.studioPreDelayMS, 0.0..250.0, ::ms) { v -> st { it.copy(studioPreDelayMS = v) } }
    LinSlider("Singer in the room", s.studioPresence, 0.0..1.0, ::pct) { v -> st { it.copy(studioPresence = v) } }
    Section("Character")
    LinSlider("Diffusion", s.studioDiffusion, 0.0..1.0, ::pct) { v -> st { it.copy(studioDiffusion = v) } }
    LinSlider("Modulation", s.studioModulation, 0.0..1.0, ::pct) { v -> st { it.copy(studioModulation = v) } }
    LinSlider("Early reflections", s.studioEarly, 0.0..1.0, ::pct) { v -> st { it.copy(studioEarly = v) } }
    LinSlider("Width", s.studioWidth, 0.0..1.0, ::pct) { v -> st { it.copy(studioWidth = v) } }
    LinSlider("Clarity", s.reverbClarity, 0.0..1.0, ::pct) { v -> sound.edit { it.copy(reverbClarity = v) } }
    LinSlider("Bass Distance", s.reverbBassDistance, 0.0..1.0, ::pct) { v -> sound.edit { it.copy(reverbBassDistance = v) } }
    Section("Tone")
    LinSlider("Bass decay", s.studioBassDecay, 0.5..2.0, ::times) { v -> st { it.copy(studioBassDecay = v) } }
    LinSlider("Treble decay", s.studioTrebleDecay, 0.1..1.0, ::times) { v -> st { it.copy(studioTrebleDecay = v) } }
    LogSlider("Low cut", s.studioLowCut, 20.0, 600.0, ::hz) { v -> st { it.copy(studioLowCut = v) } }
    LogSlider("High cut", s.studioHighCut, 1000.0, 20000.0, ::hz) { v -> st { it.copy(studioHighCut = v) } }
}

/** Sonora's Classic / Lite reverb controls (ClassicReverbControls). */
@Composable
private fun ClassicReverb(sound: SonoraSound, s: SonoraSoundState, presets: SonoraSound.Presets) {
    fun rv(change: (SonoraSoundState) -> SonoraSoundState) = sound.edit { change(it).copy(reverbPresetName = "Custom") }
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items(presets.reverb, key = { it.name }) { p ->
            FilterChip(selected = s.reverbPresetName == p.name, onClick = { sound.applyReverb(p) }, label = { Text(p.name) })
        }
    }
    LinSlider("Clarity", s.reverbClarity, 0.0..1.0, ::pct) { v -> sound.edit { it.copy(reverbClarity = v) } }
    LinSlider("Bass Distance", s.reverbBassDistance, 0.0..1.0, ::pct) { v -> sound.edit { it.copy(reverbBassDistance = v) } }
    LinSlider("Damp", s.reverbDamp, 0.0..1.0, ::pct) { v -> rv { it.copy(reverbDamp = v) } }
    LinSlider("Filter", s.reverbFilter, 0.0..1.0, ::pct) { v -> rv { it.copy(reverbFilter = v) } }
    LinSlider("Fade", s.reverbFade, 0.0..1.0, ::pct) { v -> rv { it.copy(reverbFade = v) } }
    LinSlider("Pre-Delay", s.reverbPreDelay, 0.0..1.0, ::pct) { v -> rv { it.copy(reverbPreDelay = v) } }
    LinSlider("Pre-Delay Mix", s.reverbPreDelayMix, 0.0..1.0, ::pct) { v -> rv { it.copy(reverbPreDelayMix = v) } }
    LinSlider("Size", s.reverbSize, 0.0..1.0, ::pct) { v -> rv { it.copy(reverbSize = v) } }
    LinSlider("Mix", s.reverbMix, 0.0..1.0, ::pct) { v -> rv { it.copy(reverbMix = v) } }
}

// --- Output ----------------------------------------------------------------

@Composable
private fun OutputTab(sound: SonoraSound, s: SonoraSoundState) {
    val route by sound.route.collectAsState()
    Card("Exact Sonora sound") {
        SwitchRow(
            "Only Sonora's sound",
            "Same sound as the Sonora app. Pauses LastWave's equalizer, AutoEQ, reverb, sound modules and spatial effect, and keeps the phone's own equalizer out.",
            s.onlySonora,
        ) { v -> sound.edit { it.copy(onlySonora = v) } }
    }
    Card("Device") {
        Text(route.label, style = MaterialTheme.typography.bodyLarge)
        Text(
            "Bit-Perfect and USB exclusive output bypass Sonora sound, as they bypass all of LastWave's effects.",
            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
    Card("Gain") {
        LinSlider("Pre-amp", s.masterPreampDB, -24.0..12.0, ::db) { v -> sound.edit { it.copy(masterPreampDB = v) } }
    }
    Card("Limiter", s.limiterEnabled, { v -> sound.edit { it.copy(limiterEnabled = v) } }) {
        LinSlider("Ceiling", s.limiterThresholdDB, -12.0..0.0, ::db) { v -> sound.edit { it.copy(limiterThresholdDB = v) } }
        LinSlider("Release", s.limiterReleaseMS, 10.0..600.0, ::ms) { v -> sound.edit { it.copy(limiterReleaseMS = v) } }
    }
    Text(
        "Replay Gain: LastWave's Loudness normalization (Settings → Audio) handles track levels.",
        style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
}

// --- Parts -----------------------------------------------------------------

@Composable
private fun Card(
    title: String,
    checked: Boolean? = null,
    onChecked: (Boolean) -> Unit = {},
    subtitle: String? = null,
    content: @Composable () -> Unit,
) {
    SonoraSurface(shape = RoundedCornerShape(20.dp), color = MaterialTheme.colorScheme.surfaceContainerLow, modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    subtitle?.let { Text(it, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant) }
                }
                if (checked != null) Switch(checked = checked, onCheckedChange = onChecked)
            }
            content()
        }
    }
}

@Composable
private fun Section(title: String) {
    Text(title, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(top = 8.dp))
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun PresetChip(name: String, selected: Boolean, onClick: () -> Unit, onLongClick: (() -> Unit)?) {
    if (onLongClick == null) {
        FilterChip(selected = selected, onClick = onClick, label = { Text(name) })
    } else {
        // FilterChip swallows long-press, so user presets get a plain pill that can be deleted.
        Surface(
            shape = RoundedCornerShape(8.dp),
            color = if (selected) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surfaceContainerHigh,
            modifier = Modifier.height(32.dp).clip(RoundedCornerShape(8.dp)).combinedClickable(onClick = onClick, onLongClick = onLongClick),
        ) {
            Box(Modifier.padding(horizontal = 12.dp), contentAlignment = Alignment.Center) { Text(name, style = MaterialTheme.typography.labelLarge) }
        }
    }
}

@Composable
private fun SwitchRow(title: String, subtitle: String?, checked: Boolean, onChange: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth().padding(vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.bodyMedium)
            subtitle?.let { Text(it, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant) }
        }
        Switch(checked = checked, onCheckedChange = onChange)
    }
}

@Composable
private fun LinSlider(title: String, value: Double, range: ClosedFloatingPointRange<Double>, format: (Double) -> String, onChange: (Double) -> Unit) {
    SliderRow(title, format(value), ((value - range.start) / (range.endInclusive - range.start)).toFloat()) { p ->
        onChange(range.start + p * (range.endInclusive - range.start))
    }
}

/** Sonora's LogSlider: equal steps per octave (decay, cut-offs, frequency). */
@Composable
private fun LogSlider(title: String, value: Double, min: Double, max: Double, format: (Double) -> String, onChange: (Double) -> Unit) {
    val span = ln(max / min)
    SliderRow(title, format(value), (ln(value.coerceIn(min, max) / min) / span).toFloat()) { p -> onChange(min * exp(p * span)) }
}

@Composable
private fun SliderRow(title: String, shown: String, position: Float, onPosition: (Double) -> Unit) {
    Column {
        Row(Modifier.fillMaxWidth()) {
            Text(title, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
            Text(shown, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Slider(value = position.coerceIn(0f, 1f), onValueChange = { onPosition(it.toDouble()) })
    }
}

private fun db(v: Double) = "%+.1f dB".format(Locale.ROOT, v)
private fun hz(f: Double) = if (f >= 1000) "%.1f kHz".format(Locale.ROOT, f / 1000).replace(".0 kHz", " kHz") else "%.0f Hz".format(Locale.ROOT, f)
private fun hzShort(f: Double) = if (f >= 1000) "%.0fk".format(Locale.ROOT, f / 1000) else "%.0f".format(Locale.ROOT, f)
private fun pct(v: Double) = "%.0f%%".format(Locale.ROOT, v * 100)
private fun pct0(v: Double) = "%.0f".format(Locale.ROOT, v)
private fun ms(v: Double) = "%.0f ms".format(Locale.ROOT, v)
private fun times(v: Double) = "%.2f×".format(Locale.ROOT, v)
private fun balance(v: Double) = when {
    kotlin.math.abs(v) < 0.01 -> "Center"
    v < 0 -> "L %.0f".format(Locale.ROOT, -v * 100)
    else -> "R %.0f".format(Locale.ROOT, v * 100)
}

