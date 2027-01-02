/* Picks one of Sonora's themes. SPDX-License-Identifier: GPL-3.0-only */

package com.lastwave.app.ui.sonora

import android.content.Context
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import coil.compose.AsyncImage
import com.lastwave.app.data.skin.SkinStore
import com.lastwave.app.sonora.SonoraThemes
import com.lastwave.app.ui.settings.SectionLabel
import com.lastwave.app.ui.settings.SettingsActionCard
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class SonoraThemesViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    private val store: SkinStore,
) : ViewModel() {
    val active = store.active
    val themes = SonoraThemes.list(context)

    /** Null is the app's own look. */
    fun wear(id: String?) = viewModelScope.launch {
        if (id != null) withContext(Dispatchers.IO) { SonoraThemes.install(context, id) }
        store.wear(id)
        store.refresh()
    }
}

/** The row at the top of Settings. */
@Composable
internal fun SonoraThemesRow() {
    var open by rememberSaveable { mutableStateOf(false) }
    Column(Modifier.padding(bottom = 14.dp), Arrangement.spacedBy(6.dp)) {
        SectionLabel("Look")
        SettingsActionCard(
            icon = Icons.Rounded.Palette,
            iconContainer = MaterialTheme.colorScheme.primaryContainer,
            iconTint = MaterialTheme.colorScheme.onPrimaryContainer,
            title = "Themes",
            subtitle = "14 looks: glass, clay, retro, aurora and more",
            onClick = { open = true },
        )
    }
    if (open) SonoraThemesDialog(onDismiss = { open = false })
}

@Composable
fun SonoraThemesDialog(onDismiss: () -> Unit, viewModel: SonoraThemesViewModel = hiltViewModel()) {
    val active by viewModel.active.collectAsState()
    val worn = active.ui?.id
    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false, decorFitsSystemWindows = false)) {
        Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background.copy(alpha = 1f)) {
            Column(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding()) {
                Row(Modifier.padding(horizontal = 4.dp, vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onDismiss) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back") }
                    Column(Modifier.weight(1f).padding(end = 16.dp)) {
                        Text("Themes", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                        Text("Tap one to change the whole app", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
                LazyVerticalGrid(
                    columns = GridCells.Adaptive(150.dp),
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 24.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                    verticalArrangement = Arrangement.spacedBy(18.dp),
                ) {
                    item(key = "default") { ThemeTile("Default", "The app's own look", null, worn == null) { viewModel.wear(null) } }
                    items(viewModel.themes, key = { it.id }) { theme ->
                        ThemeTile(theme.name, theme.about, SonoraThemes.preview(theme.id), worn == theme.id) { viewModel.wear(theme.id) }
                    }
                }
            }
        }
    }
}

@Composable
private fun ThemeTile(name: String, about: String, preview: String?, selected: Boolean, onClick: () -> Unit) {
    val scheme = MaterialTheme.colorScheme
    val shape = remember { RoundedCornerShape(18.dp) }
    Column(
        Modifier.fillMaxWidth().clip(shape).clickable(role = Role.RadioButton, onClick = onClick).semantics { this.selected = selected },
        verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        Box(
            Modifier.fillMaxWidth().aspectRatio(0.8f).clip(shape).background(Color(0xFF8A8F98).copy(alpha = 0.25f))
                .border(if (selected) BorderStroke(3.dp, scheme.primary) else BorderStroke(1.dp, scheme.outlineVariant), shape),
            contentAlignment = Alignment.Center,
        ) {
            if (preview == null) Icon(Icons.Rounded.Palette, contentDescription = null, tint = scheme.onSurfaceVariant, modifier = Modifier.size(40.dp))
            else AsyncImage(
                model = preview, contentDescription = null, contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize().padding(if (selected) 5.dp else 1.dp).clip(RoundedCornerShape(if (selected) 13.dp else 17.dp)),
            )
            if (selected) Box(
                Modifier.align(Alignment.TopEnd).padding(10.dp).size(26.dp).clip(CircleShape).background(scheme.primary),
                contentAlignment = Alignment.Center,
            ) { Icon(Icons.Rounded.Check, contentDescription = "In use", tint = scheme.onPrimary, modifier = Modifier.size(18.dp)) }
        }
        Text(name, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.padding(start = 4.dp, end = 4.dp, top = 6.dp))
        Text(about, style = MaterialTheme.typography.bodySmall, color = scheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.padding(horizontal = 4.dp))
    }
}
