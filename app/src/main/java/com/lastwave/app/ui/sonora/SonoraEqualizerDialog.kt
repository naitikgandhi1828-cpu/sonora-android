/*
 * Sonora Wave: LastWave + Sonora 1.9's equalizer.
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilterChip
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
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
import com.lastwave.app.sonora.SonoraEq
import com.lastwave.app.sonora.SonoraEqState
import java.util.Locale
import kotlin.math.log10
import kotlin.math.pow

private const val GAIN_RANGE = 12f // Sonora's band faders: -12 … +12 dB

/** Sonora 1.9's equalizer, full screen. Separate from LastWave's own EQ. */
@Composable
fun SonoraEqualizerDialog(onDismiss: () -> Unit) {
    val eq = SonoraEq.get(LocalContext.current)
    val s by eq.state.collectAsState()
    var selected by remember { mutableStateOf<Int?>(null) }
    var saving by remember { mutableStateOf(false) }
    var deleting by remember { mutableStateOf<String?>(null) }

    fun bands(change: (List<SonoraBand>) -> List<SonoraBand>) =
        eq.edit { it.copy(eqBands = change(it.eqBands), presetName = "Custom") }

    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.surface) {
            Column(
                Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding()
                    .verticalScroll(rememberScrollState()).padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                    Column(Modifier.weight(1f)) {
                        Text("Sonora Equalizer", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                        Text(s.presetName, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(checked = s.eqEnabled, onCheckedChange = { on -> eq.edit { it.copy(eqEnabled = on) } })
                }

                if (!eq.isAvailable) {
                    Text(
                        "Sonora's audio engine couldn't load on this device, so this equalizer has no effect.",
                        color = MaterialTheme.colorScheme.error,
                    )
                }

                EqCurve(eq, s)

                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(eq.builtInPresets + s.userPresets, key = { (if (it.builtIn) "b:" else "u:") + it.name }) { p ->
                        PresetChip(
                            name = p.name,
                            selected = s.presetName == p.name,
                            onClick = { eq.applyPreset(p) },
                            onLongClick = if (p.builtIn) null else ({ deleting = p.name }),
                        )
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    TextButton(onClick = { saving = true }) { Text("Save preset") }
                    TextButton(onClick = { eq.reset(); selected = null }) { Text("Reset") }
                }

                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    s.eqBands.forEachIndexed { i, b ->
                        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.weight(1f)) {
                            Text(fmtGain(b.gain), style = MaterialTheme.typography.labelSmall)
                            VerticalFader(
                                value = b.gain,
                                enabled = !b.bypass,
                                onChange = { g -> bands { l -> l.mapIndexed { j, x -> if (j == i) x.copy(gain = g) else x } } },
                            )
                            Text(
                                fmtHz(b.frequency),
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = if (selected == i) FontWeight.Bold else FontWeight.Normal,
                                color = if (selected == i) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.clip(RoundedCornerShape(4.dp))
                                    .pointerInput(i) { detectTapGestures { selected = if (selected == i) null else i } }
                                    .padding(vertical = 8.dp),
                            )
                        }
                    }
                }

                selected?.let { i -> s.eqBands.getOrNull(i)?.let { b -> BandDetail(i, b, eq.bandTypeLabels) { nb -> bands { l -> l.mapIndexed { j, x -> if (j == i) nb else x } } } } }

                Section("Pre-amp") {
                    ValueSlider("Pre-amp", s.eqPreampDB, -12.0..12.0, ::fmtDb) { v -> eq.edit { it.copy(eqPreampDB = v) } }
                    SwitchRow("Auto pre-amp", "Lowers the level so boosted bands don't clip", s.eqAutoPreamp) { v -> eq.edit { it.copy(eqAutoPreamp = v) } }
                }

                Section("Tone") {
                    SwitchRow("Tone", null, s.toneEnabled) { v -> eq.edit { it.copy(toneEnabled = v) } }
                    ValueSlider("Bass", s.bassDB, -12.0..12.0, ::fmtDb) { v -> eq.edit { it.copy(bassDB = v) } }
                    ValueSlider("Bass Corner", s.bassFrequency, 40.0..400.0, { fmtHz(it.toFloat()) }) { v -> eq.edit { it.copy(bassFrequency = v) } }
                    ValueSlider("Treble", s.trebleDB, -12.0..12.0, ::fmtDb) { v -> eq.edit { it.copy(trebleDB = v) } }
                    ValueSlider("Treble Corner", s.trebleFrequency, 2000.0..16000.0, { fmtHz(it.toFloat()) }) { v -> eq.edit { it.copy(trebleFrequency = v) } }
                }

                Section("Output") {
                    SwitchRow("Limiter", null, s.limiterEnabled) { v -> eq.edit { it.copy(limiterEnabled = v) } }
                    ValueSlider("Ceiling", s.limiterThresholdDB, -6.0..0.0, ::fmtDb) { v -> eq.edit { it.copy(limiterThresholdDB = v) } }
                    ValueSlider("Release", s.limiterReleaseMS, 20.0..500.0, { "%.0f ms".format(Locale.ROOT, it) }) { v -> eq.edit { it.copy(limiterReleaseMS = v) } }
                    ValueSlider("Master", s.masterPreampDB, -12.0..12.0, ::fmtDb) { v -> eq.edit { it.copy(masterPreampDB = v) } }
                }

                Section("Stereo Field") {
                    ValueSlider("Width", s.stereoWidth, 0.0..2.0, { "%.0f%%".format(Locale.ROOT, it * 100) }) { v -> eq.edit { it.copy(stereoWidth = v) } }
                    ValueSlider("Balance", s.balance, -1.0..1.0, ::fmtBalance) { v -> eq.edit { it.copy(balance = v) } }
                    SwitchRow("Mono", null, s.monoDownmix) { v -> eq.edit { it.copy(monoDownmix = v) } }
                }
                Spacer(Modifier.height(24.dp))
            }
        }
    }

    if (saving) {
        var name by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { saving = false },
            title = { Text("Save preset") },
            text = { OutlinedTextField(name, { name = it }, singleLine = true, label = { Text("Name") }) },
            confirmButton = {
                TextButton(enabled = name.isNotBlank(), onClick = { eq.savePreset(name.trim()); saving = false }) { Text("Save") }
            },
            dismissButton = { TextButton(onClick = { saving = false }) { Text("Cancel") } },
        )
    }
    deleting?.let { name ->
        AlertDialog(
            onDismissRequest = { deleting = null },
            title = { Text("Delete \"$name\"?") },
            confirmButton = { TextButton(onClick = { eq.deletePreset(name); deleting = null }) { Text("Delete") } },
            dismissButton = { TextButton(onClick = { deleting = null }) { Text("Cancel") } },
        )
    }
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

/** EQ response from Sonora's own EqResponse.responseDB, plus the pre-amp. */
@Composable
private fun EqCurve(eq: SonoraEq, s: SonoraEqState) {
    val freqs = remember { DoubleArray(120) { i -> 20.0 * 1000.0.pow(i / 119.0) } }
    val curve = remember(s.eqBands) { runCatching { eq.dsp?.response(s.eqBands, freqs) }.getOrNull() }
    val line = MaterialTheme.colorScheme.primary
    val grid = MaterialTheme.colorScheme.outlineVariant
    val preamp = s.eqPreampDB.toFloat()
    Canvas(Modifier.fillMaxWidth().height(140.dp).clip(RoundedCornerShape(16.dp)).background(MaterialTheme.colorScheme.surfaceContainer)) {
        val mid = size.height / 2
        val perDb = size.height / (2 * (GAIN_RANGE + 6))
        drawLine(grid, Offset(0f, mid), Offset(size.width, mid))
        val c = curve ?: return@Canvas
        val path = Path()
        c.forEachIndexed { i, db ->
            val x = size.width * i / (c.size - 1)
            val y = mid - ((db.toFloat() + preamp).coerceIn(-GAIN_RANGE - 6, GAIN_RANGE + 6)) * perDb
            if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }
        drawPath(path, line.copy(alpha = if (s.eqEnabled) 1f else 0.35f), style = Stroke(width = 2.dp.toPx()))
    }
}

@Composable
private fun VerticalFader(value: Float, enabled: Boolean, onChange: (Float) -> Unit) {
    val track = MaterialTheme.colorScheme.surfaceContainerHighest
    val fill = MaterialTheme.colorScheme.primary.copy(alpha = if (enabled) 1f else 0.35f)
    fun toGain(y: Float, h: Float) = ((0.5f - y / h) * 2 * GAIN_RANGE).coerceIn(-GAIN_RANGE, GAIN_RANGE).let { (it * 2).toInt() / 2f }
    Box(
        Modifier.width(36.dp).height(180.dp)
            .pointerInput(Unit) { detectTapGestures { onChange(toGain(it.y, size.height.toFloat())) } }
            .pointerInput(Unit) {
                detectVerticalDragGestures { change, _ -> onChange(toGain(change.position.y, size.height.toFloat())) }
            },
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
    Section("Band ${index + 1}") {
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(types.size) { t -> FilterChip(selected = b.type == t, onClick = { onChange(b.copy(type = t)) }, label = { Text(types[t]) }) }
        }
        // Frequency on a log scale, 20 Hz … 20 kHz.
        val pos = (log10(b.frequency / 20f) / 3f).coerceIn(0f, 1f)
        Text("Frequency  ${fmtHz(b.frequency)}", style = MaterialTheme.typography.bodyMedium)
        Slider(value = pos, onValueChange = { p -> onChange(b.copy(frequency = (20f * 1000f.pow(p)).let { (it * 10).toInt() / 10f })) })
        Text("Bandwidth  %.2f oct".format(Locale.ROOT, b.bandwidth), style = MaterialTheme.typography.bodyMedium)
        Slider(value = b.bandwidth, valueRange = 0.05f..5f, onValueChange = { onChange(b.copy(bandwidth = it)) })
        SwitchRow("Bypass this band", null, b.bypass) { onChange(b.copy(bypass = it)) }
    }
}

@Composable
private fun Section(title: String, content: @Composable () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(title, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
        content()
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
private fun ValueSlider(
    title: String,
    value: Double,
    range: ClosedFloatingPointRange<Double>,
    format: (Double) -> String,
    onChange: (Double) -> Unit,
) {
    Column {
        Row(Modifier.fillMaxWidth()) {
            Text(title, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
            Text(format(value), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Slider(
            value = value.toFloat().coerceIn(range.start.toFloat(), range.endInclusive.toFloat()),
            valueRange = range.start.toFloat()..range.endInclusive.toFloat(),
            onValueChange = { onChange(it.toDouble()) },
        )
    }
}

private fun fmtGain(v: Float) = "%+.1f".format(Locale.ROOT, v)
private fun fmtDb(v: Double) = "%+.1f dB".format(Locale.ROOT, v)
private fun fmtHz(f: Float) = if (f >= 1000f) "%.1fk".format(Locale.ROOT, f / 1000f).replace(".0k", "k") else "%.0f".format(Locale.ROOT, f)
private fun fmtBalance(v: Double) = when {
    kotlin.math.abs(v) < 0.01 -> "Center"
    v < 0 -> "L %.0f".format(Locale.ROOT, -v * 100)
    else -> "R %.0f".format(Locale.ROOT, v * 100)
}
