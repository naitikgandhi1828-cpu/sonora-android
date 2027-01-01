/*
 * Sonora Wave: LastWave + Sonora 1.9's sound and library tools.
 *
 * SPDX-License-Identifier: GPL-3.0-only
 */

package com.lastwave.app.ui.sonora

import com.lastwave.app.sonora.SonoraFlavor
import android.app.Activity
import android.graphics.Bitmap
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material.icons.outlined.MusicNote
import androidx.compose.material.icons.outlined.PhotoLibrary
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.compose.AsyncImage
import com.lastwave.app.data.generate.isLocalAudioPath
import com.lastwave.app.playback.PlayableTrack
import com.lastwave.app.sonora.library.SonoraLibrary
import com.lastwave.app.sonora.library.SonoraTags
import com.lastwave.app.sonora.library.SonoraWaveEntryPoint
import com.lastwave.app.ui.common.TrackMenuTarget
import dagger.hilt.android.EntryPointAccessors
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/** Opens Sonora's Edit Tags for a local song from anywhere (track menus, Now Playing). */
object SonoraTagEditing {
    val EditIcon: ImageVector get() = Icons.Outlined.Edit

    private val request = MutableStateFlow<String?>(null)

    fun open(url: String) { request.value = url }

    /** The local song a track menu is for, or null (streamed songs have no file to edit). */
    fun editUrl(target: TrackMenuTarget, playable: PlayableTrack?): String? {
        val fromTarget = (target as? TrackMenuTarget.Track)?.url
        return listOf(fromTarget, playable?.playbackUrl).firstOrNull { isLocalAudioPath(it) }
    }

    fun titleOf(target: TrackMenuTarget, playable: PlayableTrack?): String =
        playable?.title?.takeIf { it.isNotBlank() } ?: (target as? TrackMenuTarget.Track)?.name.orEmpty().ifBlank { "This song" }

    /** Placed once at the app's root. */
    @Composable
    fun Host() {
        val url by request.collectAsState()
        url?.let { u -> TagEditorScreen(u, onClose = { request.value = null }) }
    }
}

private fun toast(context: android.content.Context, s: String) = Toast.makeText(context, s, Toast.LENGTH_LONG).show()

@Composable
private fun TagEditorScreen(url: String, onClose: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    // A save must finish even if the screen goes away.
    fun bg(block: suspend CoroutineScope.() -> Unit) { scope.launch { withContext(NonCancellable) { block() } } }

    var song by remember(url) { mutableStateOf<SonoraTags.Song?>(null) }
    var loadError by remember(url) { mutableStateOf<String?>(null) }
    var tags by remember(url) { mutableStateOf(SonoraTags.Tags()) }
    var cover by remember(url) { mutableStateOf<SonoraTags.Cover>(SonoraTags.Cover.Keep) }
    var preview by remember(url) { mutableStateOf<Bitmap?>(null) }
    var coverMessage by remember(url) { mutableStateOf<String?>(null) }
    var saving by remember { mutableStateOf(false) }
    var busyCover by remember { mutableStateOf(false) }
    var showAutoFill by remember { mutableStateOf(false) }
    var showFindCover by remember { mutableStateOf(false) }
    var confirmDiscard by remember { mutableStateOf(false) }

    LaunchedEffect(url) {
        runCatching { SonoraTags.load(context, url) }
            .onSuccess { s ->
                song = s
                tags = s.tags
                preview = SonoraTags.preview(s.artwork)
            }
            .onFailure { loadError = it.message ?: "Couldn't open this song." }
    }

    fun close() {
        song?.let(SonoraTags::discard)
        onClose()
    }
    val changed = song != null && (tags != song!!.tags || cover != SonoraTags.Cover.Keep)

    fun takeCover(data: ByteArray?, message: String) = bg {
        val bmp = SonoraTags.preview(data)
        withContext(Dispatchers.Main) {
            if (data == null || bmp == null) {
                coverMessage = "That picture couldn't be loaded."
            } else {
                cover = SonoraTags.Cover.Replace(data)
                preview = bmp
                coverMessage = message
            }
            busyCover = false
        }
    }

    fun saved(art: String?) {
        val s = song ?: return
        val player = EntryPointAccessors.fromApplication(context.applicationContext, SonoraWaveEntryPoint::class.java).musicPlayer()
        SonoraTags.showInPlayer(player, s.track.url, tags, art)
        toast(context, if (s.writable) "Saved into the file." else "Saved in ${SonoraFlavor.NAME}'s library.")
        close()
    }

    val permission = rememberLauncherForActivityResult(ActivityResultContracts.StartIntentSenderForResult()) { r ->
        val s = song ?: return@rememberLauncherForActivityResult
        if (r.resultCode != Activity.RESULT_OK) {
            saving = false
            toast(context, "Not saved: Android needs your permission to change this song.")
            return@rememberLauncherForActivityResult
        }
        bg {
            runCatching { SonoraTags.finishSave(context, s, tags, cover) }
                .onSuccess { art -> withContext(Dispatchers.Main) { saved(art) } }
                .onFailure { withContext(Dispatchers.Main) { saving = false; toast(context, it.message ?: "Couldn't save.") } }
        }
    }

    fun save() {
        val s = song ?: return
        saving = true
        bg {
            runCatching { SonoraTags.save(context, s, tags, cover) }
                .onSuccess { art -> withContext(Dispatchers.Main) { saved(art) } }
                .onFailure { e ->
                    withContext(Dispatchers.Main) {
                        if (e is SonoraTags.NeedsPermission) {
                            permission.launch(IntentSenderRequest.Builder(e.intentSender).build())
                        } else {
                            saving = false
                            toast(context, e.message ?: "Couldn't save.")
                        }
                    }
                }
        }
    }

    val photoPicker = rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
        if (uri != null) {
            busyCover = true
            bg {
                val data = SonoraTags.readPhoto(context, uri)
                takeCover(data, "Cover chosen. Tap Save to keep it.")
            }
        }
    }

    Dialog(
        onDismissRequest = { if (changed) confirmDiscard = true else close() },
        properties = DialogProperties(usePlatformDefaultWidth = false, decorFitsSystemWindows = false),
    ) {
        BackHandler { if (changed) confirmDiscard = true else close() }
        Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.surfaceContainerLowest) {
            Column(Modifier.fillMaxSize().windowInsetsPadding(WindowInsets.systemBars).imePadding()) {
                Row(Modifier.fillMaxWidth().padding(horizontal = 4.dp, vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                    TextButton(onClick = { if (changed) confirmDiscard = true else close() }) { Text("Cancel") }
                    Text("Edit Tags", Modifier.weight(1f), textAlign = TextAlign.Center, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    TextButton(enabled = changed && !saving, onClick = ::save) { Text("Save", fontWeight = FontWeight.SemiBold) }
                }
                val s = song
                when {
                    loadError != null -> Box(Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) { Text(loadError!!) }
                    s == null -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
                    else -> Column(
                        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp).padding(bottom = 24.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Column(Modifier.fillMaxWidth().padding(top = 8.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(s.file.label, style = MaterialTheme.typography.titleSmall, maxLines = 2, overflow = TextOverflow.Ellipsis, textAlign = TextAlign.Center)
                            Text(s.formatLabel, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        if (!s.writable) {
                            Note("Sonora saves tags into MP3, FLAC and M4A files. For this ${s.ext.uppercase().ifBlank { "file" }}, your changes are kept in ${SonoraFlavor.NAME}'s library and the file stays as it is.")
                        }
                        Button(onClick = { showAutoFill = true }, modifier = Modifier.fillMaxWidth()) {
                            Icon(Icons.Outlined.AutoAwesome, null, Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("Auto-fill from Internet")
                        }

                        Section("ARTWORK") {
                            Box(Modifier.fillMaxWidth().padding(12.dp), contentAlignment = Alignment.Center) {
                                val shape = RoundedCornerShape(10.dp)
                                val m = Modifier.size(180.dp).clip(shape)
                                when {
                                    preview != null && cover !is SonoraTags.Cover.Remove ->
                                        Image(preview!!.asImageBitmap(), "Cover", m, contentScale = ContentScale.Crop)
                                    cover == SonoraTags.Cover.Keep && s.artwork == null && s.track.artworkUrl != null ->
                                        AsyncImage(model = s.track.artworkUrl, contentDescription = "Cover", contentScale = ContentScale.Crop, modifier = m)
                                    else -> Box(m.background(MaterialTheme.colorScheme.surfaceContainerHigh), contentAlignment = Alignment.Center) {
                                        Icon(Icons.Outlined.MusicNote, null, Modifier.size(56.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }
                                if (busyCover) CircularProgressIndicator()
                            }
                            Divider()
                            ActionRow(Icons.Outlined.PhotoLibrary, "Choose from Photos", enabled = !busyCover) {
                                photoPicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                            }
                            Divider()
                            ActionRow(Icons.Outlined.Search, "Find Cover Online", enabled = !busyCover) { showFindCover = true }
                            Divider()
                            val hasCover = cover is SonoraTags.Cover.Replace || (cover == SonoraTags.Cover.Keep && (s.artwork != null || s.track.artworkUrl != null))
                            ActionRow(Icons.Outlined.Delete, "Remove Cover", danger = true, enabled = hasCover && !busyCover) {
                                cover = SonoraTags.Cover.Remove
                                preview = null
                                coverMessage = "Cover will be removed. Tap Save to keep it."
                            }
                        }
                        coverMessage?.let { Note(it) }

                        Section("SONG") {
                            FieldRow("Title", tags.title) { tags = tags.copy(title = it) }
                            Divider()
                            FieldRow("Artist", tags.artist) { tags = tags.copy(artist = it) }
                            Divider()
                            FieldRow("Composer", tags.composer) { tags = tags.copy(composer = it) }
                            Divider()
                            PairRow("Track", tags.trackNumber, tags.trackTotal, { tags = tags.copy(trackNumber = it) }, { tags = tags.copy(trackTotal = it) })
                        }
                        Section("ALBUM") {
                            FieldRow("Album", tags.album) { tags = tags.copy(album = it) }
                            Divider()
                            FieldRow("Album Artist", tags.albumArtist) { tags = tags.copy(albumArtist = it) }
                            Divider()
                            FieldRow("Genre", tags.genre) { tags = tags.copy(genre = it) }
                            Divider()
                            FieldRow("Year", tags.year, number = true) { tags = tags.copy(year = it) }
                            Divider()
                            FieldRow("Disc", tags.discNumber, number = true) { tags = tags.copy(discNumber = it) }
                        }
                        Section("MORE") {
                            FieldRow("Comment", tags.comment) { tags = tags.copy(comment = it) }
                            Divider()
                            FieldRow("Lyrics", tags.lyrics, multiLine = true) { tags = tags.copy(lyrics = it) }
                        }
                    }
                }
            }
            if (saving) Box(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.scrim.copy(alpha = 0.35f)), contentAlignment = Alignment.Center) {
                Surface(shape = RoundedCornerShape(16.dp), tonalElevation = 6.dp) {
                    Row(Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
                        CircularProgressIndicator(Modifier.size(24.dp))
                        Spacer(Modifier.width(14.dp))
                        Text("Saving…")
                    }
                }
            }
        }
    }

    val s = song
    if (showAutoFill && s != null) AutoFillDialog(
        initialQuery = SonoraTags.query(tags, s.file.label),
        onDismiss = { showAutoFill = false },
        onPick = { m ->
            showAutoFill = false
            busyCover = m.coverUrl != null
            bg {
                val full = SonoraTags.complete(m)
                withContext(Dispatchers.Main) { tags = SonoraTags.apply(tags, full) }
                full.coverUrl?.let { takeCover(SonoraTags.download(it), "Filled from ${m.source}. Tap Save to keep it.") }
                    ?: withContext(Dispatchers.Main) { coverMessage = "Filled from ${m.source}. Tap Save to keep it." }
            }
        },
    )
    if (showFindCover && s != null) FindCoverDialog(
        album = tags.album.ifBlank { tags.title },
        artist = tags.albumArtist.ifBlank { tags.artist },
        onDismiss = { showFindCover = false },
        onPick = { c ->
            showFindCover = false
            busyCover = true
            bg { takeCover(SonoraTags.download(c.fullUrl) ?: SonoraTags.download(c.thumbUrl), "Cover chosen. Tap Save to keep it.") }
        },
    )
    if (confirmDiscard) AlertDialog(
        onDismissRequest = { confirmDiscard = false },
        title = { Text("Discard changes?") },
        text = { Text("Your edits to this song's tags haven't been saved.") },
        confirmButton = { TextButton(onClick = { confirmDiscard = false; close() }) { Text("Discard") } },
        dismissButton = { TextButton(onClick = { confirmDiscard = false }) { Text("Keep Editing") } },
    )
}

@Composable
private fun AutoFillDialog(initialQuery: String, onDismiss: () -> Unit, onPick: (SonoraTags.Match) -> Unit) {
    var query by remember { mutableStateOf(initialQuery) }
    var results by remember { mutableStateOf<List<SonoraTags.Match>?>(null) }
    var searching by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    fun search() {
        if (query.isBlank()) return
        searching = true
        scope.launch { results = SonoraTags.lookup(query.trim()); searching = false }
    }
    LaunchedEffect(Unit) { search() }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Auto-fill from Internet") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(query, { query = it }, singleLine = true, modifier = Modifier.fillMaxWidth(),
                    trailingIcon = { TextButton(onClick = ::search) { Text("Search") } })
                Note("Only this search text is sent (iTunes, Deezer).")
                when {
                    searching -> Box(Modifier.fillMaxWidth().padding(16.dp), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
                    results?.isEmpty() == true -> Note("No matches. Try fewer words.")
                    results != null -> LazyColumn(Modifier.heightIn(max = 380.dp)) {
                        items(results!!) { m ->
                            Row(Modifier.fillMaxWidth().clickable { onPick(m) }.padding(vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                                AsyncImage(model = m.coverThumb, contentDescription = null, contentScale = ContentScale.Crop,
                                    modifier = Modifier.size(48.dp).clip(RoundedCornerShape(6.dp)).background(MaterialTheme.colorScheme.surfaceContainerHigh))
                                Column(Modifier.padding(start = 12.dp).weight(1f)) {
                                    Text(m.title, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                    Note(listOf(m.artist, m.album, m.year).filter { it.isNotBlank() }.joinToString(" · "))
                                }
                                Text(m.source, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("Close") } },
    )
}

@Composable
private fun FindCoverDialog(album: String, artist: String, onDismiss: () -> Unit, onPick: (SonoraLibrary.CoverCandidate) -> Unit) {
    var found by remember { mutableStateOf<List<SonoraLibrary.CoverCandidate>?>(null) }
    LaunchedEffect(album, artist) { found = SonoraLibrary.searchCovers(album, artist) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Find Cover Online") },
        text = {
            Column {
                Note("$album · $artist")
                when {
                    found == null -> Box(Modifier.fillMaxWidth().padding(16.dp), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
                    found!!.isEmpty() -> Note("No covers found. Fill in Album and Artist, then try again.")
                    else -> LazyVerticalGrid(GridCells.Fixed(3), Modifier.heightIn(max = 380.dp), horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(found!!, key = { it.fullUrl }) { c ->
                            Column(Modifier.clickable { onPick(c) }) {
                                AsyncImage(model = c.thumbUrl, contentDescription = c.title, contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxWidth().aspectRatio(1f).clip(RoundedCornerShape(6.dp)))
                                Text(c.source, style = MaterialTheme.typography.labelSmall, maxLines = 1)
                            }
                        }
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("Close") } },
    )
}

// --- Grouped rows, like Sonora's form ----------------------------------------------

@Composable
private fun Section(title: String, content: @Composable () -> Unit) {
    Text(title, Modifier.padding(start = 12.dp, top = 12.dp), style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
    Surface(shape = RoundedCornerShape(14.dp), color = MaterialTheme.colorScheme.surfaceContainer, modifier = Modifier.fillMaxWidth()) {
        Column { content() }
    }
}

@Composable
private fun Divider() = HorizontalDivider(Modifier.padding(start = 16.dp), color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))

@Composable
private fun ActionRow(icon: ImageVector, label: String, danger: Boolean = false, enabled: Boolean = true, onClick: () -> Unit) {
    val color = when {
        !enabled -> MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
        danger -> MaterialTheme.colorScheme.error
        else -> MaterialTheme.colorScheme.primary
    }
    Row(Modifier.fillMaxWidth().clickable(enabled = enabled, onClick = onClick).padding(horizontal = 16.dp, vertical = 14.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, Modifier.size(20.dp), tint = color)
        Spacer(Modifier.width(12.dp))
        Text(label, color = color)
    }
}

@Composable
private fun FieldRow(label: String, value: String, number: Boolean = false, multiLine: Boolean = false, onChange: (String) -> Unit) {
    Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp), verticalAlignment = if (multiLine) Alignment.Top else Alignment.CenterVertically) {
        Text(label, Modifier.width(104.dp), style = MaterialTheme.typography.bodyLarge)
        Input(value, if (number) { s -> onChange(s.filter(Char::isDigit).take(4)) } else onChange, Modifier.weight(1f), number, multiLine)
    }
}

@Composable
private fun PairRow(label: String, a: String, b: String, onA: (String) -> Unit, onB: (String) -> Unit) {
    Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(label, Modifier.width(104.dp), style = MaterialTheme.typography.bodyLarge)
        Input(a, { onA(it.filter(Char::isDigit).take(4)) }, Modifier.width(56.dp), number = true, placeholder = "–")
        Text("of", Modifier.padding(horizontal = 10.dp), color = MaterialTheme.colorScheme.onSurfaceVariant)
        Input(b, { onB(it.filter(Char::isDigit).take(4)) }, Modifier.width(56.dp), number = true, placeholder = "–")
    }
}

@Composable
private fun Input(value: String, onChange: (String) -> Unit, modifier: Modifier, number: Boolean = false, multiLine: Boolean = false, placeholder: String = "") {
    val style = MaterialTheme.typography.bodyLarge.merge(TextStyle(color = MaterialTheme.colorScheme.onSurface))
    BasicTextField(
        value = value,
        onValueChange = onChange,
        modifier = modifier,
        singleLine = !multiLine,
        minLines = if (multiLine) 3 else 1,
        textStyle = style,
        cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
        keyboardOptions = if (number) KeyboardOptions(keyboardType = KeyboardType.Number) else KeyboardOptions.Default,
        decorationBox = { inner ->
            Box {
                if (value.isEmpty() && placeholder.isNotEmpty()) Text(placeholder, style = style.copy(color = MaterialTheme.colorScheme.onSurfaceVariant))
                inner()
            }
        },
    )
}

@Composable
private fun Note(text: String) =
    Text(text, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
