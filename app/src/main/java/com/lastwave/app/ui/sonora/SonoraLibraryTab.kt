/*
 * Sonora Wave: LastWave + Sonora 1.9's sound and library tools.
 *
 * SPDX-License-Identifier: GPL-3.0-only
 */

package com.lastwave.app.ui.sonora

import kotlinx.coroutines.Dispatchers
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.produceState
import com.lastwave.app.sonora.SonoraFlavor
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.text.format.DateUtils
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import com.lastwave.app.ui.sonora.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import com.lastwave.app.ui.sonora.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material3.Icon
import coil.compose.AsyncImage
import com.lastwave.app.data.generate.isLocalAudioPath
import com.lastwave.app.playback.MusicPlayer
import com.lastwave.app.playback.PlayableTrack
import com.lastwave.app.sonora.drive.SonoraDrive
import com.lastwave.app.sonora.library.SonoraLibrary
import com.lastwave.app.sonora.library.VideoToAudio
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/** Sonora 1.9's library tools: duplicates, covers, video to audio, Google Drive. */
@Composable
internal fun LibraryTab() {
    val context = LocalContext.current
    // Work that changes files must finish even if the screen closes.
    val scope = rememberCoroutineScope()
    fun bg(block: suspend CoroutineScope.() -> Unit) {
        scope.launch { withContext(NonCancellable) { block() } }
    }

    DownloadLocationCard(::bg)
    if (SonoraLibrary.needsSonoraFolder(context)) SonoraFolderCard()
    DuplicatesCard(::bg)
    CoversCard(::bg)
    VideoCard(::bg)
    DriveCard(::bg)
}

private fun toast(context: Context, s: String) = Toast.makeText(context, s, Toast.LENGTH_LONG).show()

/** A folder picker whose grant survives restarts (read + write). */
private class PersistentFolderPicker : ActivityResultContracts.OpenDocumentTree() {
    override fun createIntent(context: Context, input: android.net.Uri?) = super.createIntent(context, input).apply {
        addFlags(
            android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION or android.content.Intent.FLAG_GRANT_WRITE_URI_PERMISSION or
                android.content.Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION or android.content.Intent.FLAG_GRANT_PREFIX_URI_PERMISSION,
        )
    }
}

/**
 * Download location: where songs are saved, for everything in the app:
 * song downloads, Google Drive sync and videos converted to audio.
 */
@Composable
private fun DownloadLocationCard(bg: (suspend CoroutineScope.() -> Unit) -> Unit) {
    val context = LocalContext.current
    var refresh by remember { mutableStateOf(0) }
    val label by produceState("…", refresh) { value = withContext(Dispatchers.IO) { SonoraLibrary.downloadLocationLabel(context) } }
    var custom by remember { mutableStateOf(false) }
    LaunchedEffect(refresh) { custom = withContext(Dispatchers.IO) { SonoraLibrary.downloadTree(context) != null } }
    var picked by remember { mutableStateOf<android.net.Uri?>(null) }
    val pick = rememberLauncherForActivityResult(PersistentFolderPicker()) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        if (!com.lastwave.app.data.download.SafTreeFiles.takePersistedAccess(context, uri)) {
            toast(context, "Android didn't allow saving in that folder. Choose another one.")
            return@rememberLauncherForActivityResult
        }
        bg {
            SonoraLibrary.setDownloadTree(context, uri)
            withContext(Dispatchers.Main) { picked = uri; refresh++ ; toast(context, "Songs will be saved there from now on.") }
        }
    }
    Card("Download Location") {
        Note("Where downloaded songs are saved: song downloads, Google Drive sync and videos converted to audio. Any folder works, an SD card too.")
        Text(label, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.primary)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { pick.launch(null) }) { Text("Change") }
            if (custom) TextButton(onClick = {
                bg {
                    SonoraLibrary.setDownloadTree(context, null)
                    withContext(Dispatchers.Main) { picked = null; refresh++; toast(context, "Back to Music/${SonoraFlavor.NAME}.") }
                }
            }) { Text("Reset") }
        }
        picked?.let { uri ->
            Note("To see these songs in Local songs too, add the folder to your library.")
            TextButton(onClick = {
                SonoraLibrary.library(context).addFolderAndImport(uri)
                picked = null
                toast(context, "Added to Local songs.")
            }) { Text("Add to Local songs") }
        }
        Note("Songs saved before stay where they are.")
    }
}

/** LastWave only scans the folders you picked: Sonora Wave's own folder has to be one of them. */
@Composable
private fun SonoraFolderCard() {
    val context = LocalContext.current
    val pick = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocumentTree()) { uri ->
        if (uri != null) SonoraLibrary.library(context).addFolderAndImport(uri)
    }
    Card("Add the ${SonoraFlavor.NAME} folder") {
        Note("Your library only reads the folders you chose. Songs from Google Drive and converted videos are saved in Music/${SonoraFlavor.NAME}, so add that folder (or Music) once.")
        Button(onClick = { pick.launch(SonoraLibrary.sonoraFolderHint()) }) { Text("Add Music/${SonoraFlavor.NAME}") }
    }
}

// --- Duplicate Songs ----------------------------------------------------------

@Composable
private fun DuplicatesCard(bg: (suspend CoroutineScope.() -> Unit) -> Unit) {
    val context = LocalContext.current
    var busy by remember { mutableStateOf(false) }
    var found by remember { mutableStateOf<SonoraLibrary.Duplicates?>(null) }
    // What the next confirmation deletes: all clear copies, or one possible group.
    var deleting by remember { mutableStateOf<List<SonoraLibrary.SongFile>?>(null) }
    var confirm by remember { mutableStateOf(false) }
    val groups = found?.sure
    val copies = deleting.orEmpty()
    var converting by remember { mutableStateOf<String?>(null) }
    fun after() = bg {
        val copies = deleting.orEmpty()
        val n = SonoraLibrary.forget(context, copies)
        val failed = copies.size - n
        found = runCatching { SonoraLibrary.findDuplicates(context) }.getOrNull()
        busy = false
        deleting = null
        toast(context, when {
            failed == 0 -> "Deleted $n duplicate cop${if (n == 1) "y" else "ies"}."
            n == 0 -> "Nothing was deleted. Android didn't allow it, or you tapped Cancel. Copies on an SD card can only be deleted in your file manager."
            else -> "Deleted $n. $failed couldn't be deleted (Android didn't allow it), so they're still listed."
        })
    }
    val ask = rememberLauncherForActivityResult(ActivityResultContracts.StartIntentSenderForResult()) { after() }

    Card("Duplicate Songs") {
        Note("Finds the same song saved more than once (including MP4 videos of songs you have), with Sonora's rules: same title, artist, album and length (case, accents and “feat.” credits don't matter). The best-quality copy is kept. Near matches, like “Song” and “Song (Remastered)”, are listed separately for you to decide.")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
            Button(enabled = !busy, onClick = {
                busy = true
                bg {
                    found = runCatching { SonoraLibrary.findDuplicates(context) }.onFailure { toast(context, it.message ?: "Couldn't check.") }.getOrNull()
                    busy = false
                }
            }) { Text(if (found == null) "Find Duplicates" else "Check Again") }
            if (busy) CircularProgressIndicator(Modifier.size(20.dp), strokeWidth = 2.dp)
        }
        found?.listedTwice?.takeIf { it.isNotEmpty() }?.let { twice ->
            Text("${twice.size} song${if (twice.size == 1) " is" else "s are"} listed twice", fontWeight = FontWeight.SemiBold)
            Note("Same file, shown more than once in your library (for example from two overlapping folders). Only the extra entries are removed; the file stays.")
            Button(enabled = !busy, onClick = {
                busy = true
                bg {
                    val n = SonoraLibrary.removeExtraEntries(context, twice)
                    found = runCatching { SonoraLibrary.findDuplicates(context) }.getOrNull()
                    busy = false
                    toast(context, "Removed $n extra entr${if (n == 1) "y" else "ies"}.")
                }
            }) { Text("Remove Extra Entries") }
        }
        found?.videoCopies?.takeIf { it.isNotEmpty() }?.let { v ->
            val vids = v.flatMap { it.copies }
            Text("Videos of songs you already have (${vids.size})", fontWeight = FontWeight.SemiBold)
            Note("These are video files (MP4, MKV…) of songs you also have as audio. Deleting the videos keeps the audio.")
            GroupList(v)
            Button(enabled = !busy, onClick = { deleting = vids; confirm = true }) { Text("Delete These Videos") }
        }
        found?.videoOnly?.takeIf { it.isNotEmpty() }?.let { v ->
            Text("Songs you only have as video (${v.size})", fontWeight = FontWeight.SemiBold)
            Note("Their sound is saved as a song in Music/${SonoraFlavor.NAME}/Converted (no quality loss when possible), then the videos are deleted.")
            v.take(30).forEach { g -> Note("${g.first().track.name} · ${g.first().track.artist}" + if (g.size > 1) " (${g.size} videos)" else "") }
            if (v.size > 30) Note("…and ${v.size - 30} more")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                Button(enabled = !busy, onClick = {
                    busy = true
                    bg {
                        val done = mutableListOf<SonoraLibrary.SongFile>()
                        v.forEachIndexed { i, g ->
                            converting = "Converting ${i + 1} of ${v.size}…"
                            val t = g.first().track
                            val base = listOf(t.artist, t.name).filter { it.isNotBlank() }.joinToString(" - ")
                            runCatching { VideoToAudio.convert(context, SonoraLibrary.uriOf(g.first()), "Converted", base) }
                                .onSuccess { done += g }
                                .onFailure { toast(context, "${t.name}: ${it.message}") }
                        }
                        converting = null
                        if (done.isNotEmpty()) SonoraLibrary.library(context).rescanAll()
                        if (done.isEmpty()) { busy = false; return@bg }
                        toast(context, "Saved ${done.size} song${if (done.size == 1) "" else "s"}. Now deleting the videos…")
                        deleting = done
                        SonoraLibrary.deleteNow(context, done)
                        val request = SonoraLibrary.deleteRequest(context, done)
                        if (request != null) ask.launch(IntentSenderRequest.Builder(request).build()) else after()
                    }
                }) { Text("Convert to Audio & Delete Videos") }
                converting?.let { Note(it) }
            }
        }
        groups?.let { g ->
            val sureCopies = g.flatMap { it.copies }
            if (g.isEmpty()) Note(if (found?.possible.isNullOrEmpty()) "No duplicates found." else "No clear duplicates. See Possible Duplicates below.")
            else {
                Text("${g.size} song${if (g.size == 1) "" else "s"} with ${sureCopies.size} extra cop${if (sureCopies.size == 1) "y" else "ies"}", fontWeight = FontWeight.SemiBold)
                GroupList(g)
                Button(enabled = !busy, onClick = { deleting = sureCopies; confirm = true }) { Text("Delete Duplicate Copies") }
            }
        }
        found?.possible?.takeIf { it.isNotEmpty() }?.let { p ->
            Text("Possible Duplicates (${p.size})", fontWeight = FontWeight.SemiBold)
            Note("Sonora isn't sure these are the same recording (different album tag or a slightly different length). Delete the extra copies of the ones you know are the same, or all of them at once.")
            TextButton(enabled = !busy, onClick = { deleting = p.flatMap { it.copies }; confirm = true }) { Text("Delete All Possible Copies (${p.sumOf { it.copies.size }})") }
            Column(Modifier.heightIn(max = 320.dp)) {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(p, key = { "p:" + it.keep.track.url }) { d ->
                        Column {
                            GroupRow(d)
                            TextButton(enabled = !busy, onClick = { deleting = d.copies; confirm = true }) { Text("Same song: delete extra copies") }
                        }
                    }
                }
            }
        }
    }
    if (confirm) {
        AlertDialog(
            onDismissRequest = { confirm = false; deleting = null },
            title = { Text("Delete ${copies.size} duplicate cop${if (copies.size == 1) "y" else "ies"}?") },
            text = { Text("The files are deleted from your phone. The best copy of each song stays.") },
            confirmButton = {
                TextButton(onClick = {
                    confirm = false
                    busy = true
                    bg {
                        SonoraLibrary.deleteNow(context, copies)
                        val request = SonoraLibrary.deleteRequest(context, copies)
                        if (request != null) ask.launch(IntentSenderRequest.Builder(request).build()) else after()
                    }
                }) { Text("Delete") }
            },
            dismissButton = { TextButton(onClick = { confirm = false; deleting = null }) { Text("Cancel") } },
        )
    }
}

@Composable
private fun GroupList(g: List<SonoraLibrary.DuplicateGroup>) {
    Column(Modifier.heightIn(max = 320.dp)) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(g, key = { it.keep.track.url }) { GroupRow(it) }
        }
    }
}

@Composable
private fun GroupRow(d: SonoraLibrary.DuplicateGroup) {
    Column {
        Text("${d.keep.track.name} · ${d.keep.track.artist}", style = MaterialTheme.typography.bodyMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
        Note("Keep: ${d.keep.label} (${mb(d.keep.sizeBytes)})")
        d.copies.forEach { Note("Delete: ${it.label} (${mb(it.sizeBytes)})") }
    }
}

// --- Album Art ------------------------------------------------------------------

@Composable
private fun CoversCard(bg: (suspend CoroutineScope.() -> Unit) -> Unit) {
    val context = LocalContext.current
    var albums by remember { mutableStateOf<List<SonoraLibrary.Album>?>(null) }
    var progress by remember { mutableStateOf<String?>(null) }
    var open by remember { mutableStateOf<SonoraLibrary.Album?>(null) }
    fun reload() = bg { albums = SonoraLibrary.albums(context) }

    Card("Album Art") {
        Note("Finds covers online for your songs. Only the album and artist names are sent (iTunes, Deezer, MusicBrainz / Cover Art Archive).")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
            Button(enabled = progress == null, onClick = {
                progress = "Starting…"
                bg {
                    val n = SonoraLibrary.fillMissingCovers(context) { i, total -> progress = "Album $i of $total" }
                    progress = null
                    albums = SonoraLibrary.albums(context)
                    toast(context, if (n == 0) "No new covers found." else "Added $n cover${if (n == 1) "" else "s"}.")
                }
            }) { Text("Find Missing Covers") }
            OutlinedButton(onClick = { reload() }) { Text(if (albums == null) "Choose…" else "Refresh") }
        }
        progress?.let { Note(it) }
        albums?.let { list ->
            val missing = list.count { !it.hasCover }
            Note("${list.size} albums, $missing without a cover. Tap one to choose its cover.")
            Column(Modifier.heightIn(max = 300.dp)) {
                LazyColumn {
                    items(list, key = { it.title + "|" + it.artist }) { a ->
                        Row(Modifier.fillMaxWidth().clickable { open = a }.padding(vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                            AsyncImage(
                                model = a.tracks.firstNotNullOfOrNull { it.artworkUrl }, contentDescription = null, contentScale = ContentScale.Crop,
                                modifier = Modifier.size(44.dp).clip(RoundedCornerShape(6.dp)),
                            )
                            Column(Modifier.padding(start = 12.dp).weight(1f)) {
                                Text(a.title, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                Note("${a.artist} · ${a.tracks.size} song${if (a.tracks.size == 1) "" else "s"}${if (a.hasCover) "" else " · no cover"}")
                            }
                        }
                    }
                }
            }
        }
    }
    open?.let { a -> CoverPicker(a, onDone = { open = null; reload() }, bg) }
}

/**
 * In Now Playing, for a local song with no cover: a "Find album art" button
 * above the artwork that opens Sonora's Edit Tags (Choose from Photos, Find
 * Cover Online, Auto-fill from Internet…). A tap on the artwork itself is
 * LastWave's double-tap like / seek, so it can't open anything. Songs with a
 * cover reach Edit Tags from the ⋮ menu.
 */
@Composable
fun SonoraCoverPrompt(player: MusicPlayer, track: PlayableTrack, hasArtwork: Boolean) {
    val url = track.playbackUrl
    if (hasArtwork || !isLocalAudioPath(url)) return
    TextButton(onClick = { SonoraTagEditing.open(url!!) }) {
        Icon(Icons.Outlined.Image, contentDescription = null, modifier = Modifier.size(18.dp))
        Text("  Find album art")
    }
}

@Composable
private fun CoverPicker(
    album: SonoraLibrary.Album,
    onDone: () -> Unit,
    bg: (suspend CoroutineScope.() -> Unit) -> Unit,
    onApplied: (String) -> Unit = {},
) {
    val context = LocalContext.current
    var found by remember { mutableStateOf<List<SonoraLibrary.CoverCandidate>?>(null) }
    var applying by remember { mutableStateOf(false) }
    androidx.compose.runtime.LaunchedEffect(album) { found = SonoraLibrary.searchCovers(album.title, album.artist) }
    AlertDialog(
        onDismissRequest = onDone,
        title = { Text("Choose a Cover") },
        text = {
            Column {
                Note("${album.title} · ${album.artist}")
                when {
                    found == null -> CircularProgressIndicator()
                    found!!.isEmpty() -> Note("No covers found for this album.")
                    else -> LazyVerticalGrid(GridCells.Fixed(3), Modifier.heightIn(max = 360.dp), horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(found!!, key = { it.fullUrl }) { c ->
                            Column(Modifier.clickable(enabled = !applying) {
                                applying = true
                                bg {
                                    runCatching { SonoraLibrary.applyCover(context, album.tracks, c) }
                                        .onSuccess { art ->
                                            onApplied(art)
                                            toast(context, "Cover set for ${album.tracks.size} song${if (album.tracks.size == 1) "" else "s"}.")
                                        }
                                        .onFailure { toast(context, it.message ?: "Couldn't set that cover.") }
                                    withContext(kotlinx.coroutines.Dispatchers.Main) { onDone() }
                                }
                            }) {
                                AsyncImage(model = c.thumbUrl, contentDescription = c.title, contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxWidth().aspectRatio(1f).clip(RoundedCornerShape(6.dp)))
                                Text(c.source, style = MaterialTheme.typography.labelSmall, maxLines = 1)
                            }
                        }
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = onDone) { Text("Close") } },
    )
}

// --- Video to Audio ---------------------------------------------------------------

@Composable
private fun VideoCard(bg: (suspend CoroutineScope.() -> Unit) -> Unit) {
    val context = LocalContext.current
    var progress by remember { mutableStateOf<String?>(null) }
    val pick = rememberLauncherForActivityResult(ActivityResultContracts.OpenMultipleDocuments()) { uris ->
        if (uris.isEmpty()) return@rememberLauncherForActivityResult
        bg {
            var ok = 0
            var deleted = 0
            uris.forEachIndexed { i, u ->
                progress = "Converting ${i + 1} of ${uris.size}…"
                runCatching { VideoToAudio.convert(context, u, "Converted") }
                    .onSuccess { ok++; if (VideoToAudio.deleteVideo(context, u)) deleted++ }
                    .onFailure { toast(context, "${VideoToAudio.displayName(context, u)}: ${it.message}") }
            }
            progress = null
            if (ok > 0) SonoraLibrary.library(context).rescanAll()
            toast(context, "Saved $ok song${if (ok == 1) "" else "s"} in Music/${SonoraFlavor.NAME}/Converted" +
                (if (deleted < ok) ". ${ok - deleted} video${if (ok - deleted == 1) "" else "s"} couldn't be deleted." else ", videos deleted."))
        }
    }
    Card("Video to Audio") {
        Note("Pick videos (YouTube downloads, for example). Their sound is saved as songs, with no quality loss when possible, and the videos are deleted.")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
            Button(enabled = progress == null, onClick = { pick.launch(arrayOf("video/*")) }) { Text("Choose Videos") }
            progress?.let { Note(it) }
        }
    }
}

// --- Google Drive ------------------------------------------------------------------

@Composable
private fun DriveCard(bg: (suspend CoroutineScope.() -> Unit) -> Unit) {
    val context = LocalContext.current
    androidx.compose.runtime.LaunchedEffect(Unit) { SonoraDrive.init(context) }
    val s by SonoraDrive.state.collectAsState()
    var message by remember { mutableStateOf<String?>(null) }
    var browsing by remember { mutableStateOf(false) }
    var confirmRemove by remember { mutableStateOf(false) }
    val consent = rememberLauncherForActivityResult(ActivityResultContracts.StartIntentSenderForResult()) { r ->
        val res = SonoraDrive.onConsent(context, r.data)
        message = (res as? SonoraDrive.Connect.Failed)?.message
    }
    fun connect() = bg {
        when (val r = SonoraDrive.connect(context)) {
            is SonoraDrive.Connect.NeedsUser -> withContext(kotlinx.coroutines.Dispatchers.Main) {
                consent.launch(IntentSenderRequest.Builder(r.intent.intentSender).build())
            }
            is SonoraDrive.Connect.Failed -> message = r.message
            SonoraDrive.Connect.Connected -> message = null
        }
    }

    Card("Google Drive") {
        if (!s.connected || s.needsReconnect) {
            Note("Connect Google Drive to download songs from it. They are saved on your phone, show up in your library and play without internet. ${SonoraFlavor.NAME} only reads your Drive.")
            Button(onClick = { connect() }) { Text(if (s.needsReconnect) "Reconnect Google Drive" else "Connect Google Drive") }
        } else {
            Note(
                when {
                    s.syncing -> s.progress ?: "Syncing…"
                    s.lastSyncAt > 0 -> "${s.lastResult ?: ""} Last sync ${DateUtils.getRelativeTimeSpanString(s.lastSyncAt)}. ${s.downloaded} songs from Drive."
                    else -> "Connected. Add a folder to start."
                },
            )
            s.folders.forEach { f ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(f.name, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        Note(if (f.sync) "Kept synced" else "Not synced")
                    }
                    androidx.compose.material3.Switch(checked = f.sync, onCheckedChange = { SonoraDrive.setSynced(context, f.id, it) })
                    TextButton(onClick = { SonoraDrive.removeFolder(context, f.id) }) { Text("Remove") }
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { browsing = true }) { Text("Add Folder") }
                OutlinedButton(enabled = !s.syncing && s.folders.any { it.sync }, onClick = { bg { message = SonoraDrive.syncNow(context) } }) { Text("Sync Now") }
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("Only on Wi-Fi")
                    Note("Auto sync runs every few hours and when the app starts.")
                }
                androidx.compose.material3.Switch(checked = s.wifiOnly, onCheckedChange = { SonoraDrive.setWifiOnly(context, it) })
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                TextButton(onClick = { confirmRemove = true }) { Text("Remove Downloaded Drive Music") }
                TextButton(onClick = { SonoraDrive.disconnect(context) }) { Text("Disconnect") }
            }
        }
        message?.let { Text(it, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall) }
        if (s.setupProblem) DriveSetup()
    }
    if (browsing) DriveBrowser(onDismiss = { browsing = false })
    if (confirmRemove) {
        AlertDialog(
            onDismissRequest = { confirmRemove = false },
            title = { Text("Remove downloaded Drive music?") },
            text = { Text("This deletes the songs ${SonoraFlavor.NAME} downloaded from Google Drive and frees the space. Nothing in your Drive is touched.") },
            confirmButton = { TextButton(onClick = { confirmRemove = false; bg { SonoraDrive.removeDownloads(context); toast(context, "Removed the music downloaded from Google Drive.") } }) { Text("Remove") } },
            dismissButton = { TextButton(onClick = { confirmRemove = false }) { Text("Cancel") } },
        )
    }
}

/** Sonora's own setup steps, with this build's package name and signing SHA-1. */
@Composable
private fun DriveSetup() {
    val context = LocalContext.current
    val (pkg, sha1) = remember { SonoraDrive.setupInfo(context) }
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text("One-time setup in Google Cloud", fontWeight = FontWeight.SemiBold)
        Note("1. Open console.cloud.google.com and open the project you made for Sonora (or create one). In APIs & Services → Library, enable “Google Drive API”.")
        Note("2. APIs & Services → Credentials → Create credentials → OAuth client ID → Android, with:")
        Text("Package: $pkg", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
        Text("SHA-1: $sha1", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
        Note("3. If the consent screen is in Testing, add your Google account as a test user. Wait a few minutes, then tap Connect Google Drive.")
        TextButton(onClick = {
            context.getSystemService(ClipboardManager::class.java)?.setPrimaryClip(ClipData.newPlainText("${SonoraFlavor.NAME} OAuth", "Package: $pkg\nSHA-1: $sha1"))
            toast(context, "Copied")
        }) { Text("Copy package and SHA-1") }
    }
}

@Composable
private fun DriveBrowser(onDismiss: () -> Unit) {
    val context = LocalContext.current
    // Stack of (id, name); id null = Shared with me.
    var path by remember { mutableStateOf(listOf<Pair<String?, String>>("root" to "My Drive")) }
    var items by remember { mutableStateOf<List<SonoraDrive.Item>?>(null) }
    var error by remember { mutableStateOf<String?>(null) }
    val here = path.last()
    androidx.compose.runtime.LaunchedEffect(path) {
        items = null
        error = null
        runCatching { SonoraDrive.listFolders(context, here.first) }.onSuccess { items = it }.onFailure { error = it.message }
    }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(here.second, maxLines = 1, overflow = TextOverflow.Ellipsis) },
        text = {
            Column {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (path.size > 1) TextButton(onClick = { path = path.dropLast(1) }) { Text("Back") }
                    if (path.size == 1) {
                        TextButton(onClick = { path = listOf("root" to "My Drive") }) { Text("My Drive") }
                        TextButton(onClick = { path = listOf(null to "Shared with me") }) { Text("Shared with me") }
                    }
                }
                when {
                    error != null -> Text(error!!, color = MaterialTheme.colorScheme.error)
                    items == null -> CircularProgressIndicator()
                    items!!.isEmpty() -> Note("No folders here.")
                    else -> LazyColumn(Modifier.heightIn(max = 360.dp)) {
                        items(items!!, key = { it.id }) { f ->
                            Text(f.name, Modifier.fillMaxWidth().clickable { path = path + (f.id to f.name) }.padding(vertical = 10.dp))
                        }
                    }
                }
            }
        },
        confirmButton = {
            if (here.first != null) TextButton(onClick = { SonoraDrive.addFolder(context, here.first!!, here.second); onDismiss() }) { Text("Use This Folder") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } },
    )
}

// --- Parts --------------------------------------------------------------------------

@Composable
private fun Card(title: String, content: @Composable () -> Unit) {
    androidx.compose.material3.Surface(shape = RoundedCornerShape(20.dp), color = MaterialTheme.colorScheme.surfaceContainerLow, modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            content()
        }
    }
}

@Composable
private fun Note(text: String) {
    Text(text, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
}

private fun mb(bytes: Long) = if (bytes <= 0) "?" else "%.1f MB".format(java.util.Locale.ROOT, bytes / 1_048_576.0)

