/*
 * Sonora Wave: LastWave + Sonora 1.9's sound and library tools.
 *
 * SPDX-License-Identifier: GPL-3.0-only
 */

package com.lastwave.app.ui.sonora

import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DeleteForever
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import com.lastwave.app.data.generate.GeneratedTrack
import com.lastwave.app.sonora.library.SonoraLibrary
import com.lastwave.app.sonora.library.SonoraWaveEntryPoint
import dagger.hilt.android.EntryPointAccessors
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/** "Delete from Phone" for a local song, from any track menu (Local songs, Now Playing…). */
object SonoraDeleteSong {
    val Icon: ImageVector get() = Icons.Outlined.DeleteForever

    private data class Request(val url: String, val title: String)
    private val request = MutableStateFlow<Request?>(null)

    fun open(url: String, title: String) { request.value = Request(url, title) }

    /** Placed once at the app's root. */
    @Composable
    fun Host() {
        val r by request.collectAsState()
        r?.let { Confirm(it) { request.value = null } }
    }

    @Composable
    private fun Confirm(r: Request, onDone: () -> Unit) {
        val context = LocalContext.current
        val scope = rememberCoroutineScope()
        var busy by remember { mutableStateOf(false) }
        var file by remember { mutableStateOf<SonoraLibrary.SongFile?>(null) }

        fun toast(s: String) = Toast.makeText(context, s, Toast.LENGTH_LONG).show()

        fun finish(f: SonoraLibrary.SongFile) = scope.launch {
            withContext(NonCancellable) {
                val gone = SonoraLibrary.forget(context, listOf(f)) > 0
                if (gone) {
                    // Take it out of the queue too, so the player doesn't stop on a missing file.
                    val player = EntryPointAccessors.fromApplication(context.applicationContext, SonoraWaveEntryPoint::class.java).musicPlayer()
                    withContext(Dispatchers.Main) {
                        if (player.state.value.current?.playbackUrl == f.track.url) player.next()
                    }
                }
                withContext(Dispatchers.Main) {
                    toast(if (gone) "Deleted “${r.title}” from your phone." else "Not deleted. Android didn't allow it (on an SD card, delete it in your file manager).")
                    onDone()
                }
            }
        }

        val consent = rememberLauncherForActivityResult(ActivityResultContracts.StartIntentSenderForResult()) {
            file?.let { finish(it) } ?: onDone()
        }

        AlertDialog(
            onDismissRequest = { if (!busy) onDone() },
            icon = { androidx.compose.material3.Icon(Icon, null, tint = MaterialTheme.colorScheme.error) },
            title = { Text("Delete from phone?") },
            text = { Text("“${r.title}” will be deleted from your phone's storage, not just from the app. This can't be undone.") },
            confirmButton = {
                TextButton(enabled = !busy, onClick = {
                    busy = true
                    scope.launch {
                        withContext(NonCancellable + Dispatchers.IO) {
                            val track = SonoraLibrary.localSongs(context).firstOrNull { it.url == r.url }
                                ?: GeneratedTrack(name = r.title, artist = "", url = r.url)
                            val f = SonoraLibrary.describe(context, track)
                            file = f
                            SonoraLibrary.deleteNow(context, listOf(f))
                            val ask = if (SonoraLibrary.isGone(context, f)) null else SonoraLibrary.deleteRequest(context, listOf(f))
                            withContext(Dispatchers.Main) {
                                if (ask != null) consent.launch(IntentSenderRequest.Builder(ask).build()) else finish(f)
                            }
                        }
                    }
                }) { Text("Delete", color = MaterialTheme.colorScheme.error) }
            },
            dismissButton = { TextButton(enabled = !busy, onClick = onDone) { Text("Cancel") } },
        )
    }
}
