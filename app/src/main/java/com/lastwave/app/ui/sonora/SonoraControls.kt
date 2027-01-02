/* Material's buttons and chips in the looks of Sonora's themes. SPDX-License-Identifier: GPL-3.0-only */

@file:OptIn(ExperimentalMaterial3ExpressiveApi::class)

package com.lastwave.app.ui.sonora

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonElevation
import androidx.compose.material3.ButtonShapes
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.IconButtonShapes
import androidx.compose.material3.LocalMinimumInteractiveComponentSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SelectableChipColors
import androidx.compose.material3.SelectableChipElevation
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.lastwave.app.ui.skin.LocalSkin
import androidx.compose.material3.Button as MaterialButton
import androidx.compose.material3.FilledTonalButton as MaterialTonalButton
import androidx.compose.material3.FilledTonalIconButton as MaterialTonalIconButton
import androidx.compose.material3.FilterChip as MaterialFilterChip
import androidx.compose.material3.OutlinedButton as MaterialOutlinedButton

// The same names and parameters as Material's, so apply.py only swaps the
// imports. Without a theme of Sonora's, or in a colour of its own (delete, a
// brand), each one is Material's, untouched.

/** [look] under a control of [color]: pressed, it sinks, or takes the theme's `<name>-down` look. */
@Composable
private fun Modifier.control(name: String, look: SonoraLook, shape: Shape, color: Color, source: MutableInteractionSource, minHeight: Dp = 44.dp): Modifier {
    val pressed by source.collectIsPressedAsState()
    val shown = if (pressed) sonoraLooksOf(LocalSkin.current)["$name-down"] ?: look else look
    return graphicsLayer {
        if (pressed) {
            translationX = look.sink.dp.toPx()
            translationY = look.sink.dp.toPx()
        }
    }.sonoraLook(shown, shape, color, neutral = true).defaultMinSize(minHeight = minHeight)
}

@Composable
private fun Exact(content: @Composable () -> Unit) =
    CompositionLocalProvider(LocalMinimumInteractiveComponentSize provides Dp.Unspecified, content = content)

@Composable
private fun LookedButton(
    name: String,
    look: SonoraLook,
    onClick: () -> Unit,
    modifier: Modifier,
    enabled: Boolean,
    shape: Shape,
    colors: ButtonColors,
    contentPadding: PaddingValues,
    interactionSource: MutableInteractionSource?,
    content: @Composable RowScope.() -> Unit,
) {
    val source = interactionSource ?: remember { MutableInteractionSource() }
    val corners = look.corner?.let { RoundedCornerShape(it) } ?: shape
    // A switched-off button goes flat.
    Exact {
        MaterialButton(
            onClick = onClick,
            modifier = if (!enabled) modifier.defaultMinSize(minHeight = 44.dp)
            else modifier.control(name, look, corners, colors.containerColor, source),
            enabled = enabled,
            shape = corners,
            colors = colors.copy(containerColor = Color.Transparent, contentColor = look.ink ?: colors.contentColor),
            elevation = null,
            border = null,
            contentPadding = contentPadding,
            interactionSource = source,
            content = content,
        )
    }
}

@Composable
fun Button(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: Shape = ButtonDefaults.shape,
    colors: ButtonColors = ButtonDefaults.buttonColors(),
    elevation: ButtonElevation? = ButtonDefaults.buttonElevation(),
    border: BorderStroke? = null,
    contentPadding: PaddingValues = ButtonDefaults.ContentPadding,
    interactionSource: MutableInteractionSource? = null,
    content: @Composable RowScope.() -> Unit,
) {
    val look = sonoraLook("button")
    if (look == null || colors.containerColor != MaterialTheme.colorScheme.primary) {
        MaterialButton(
            onClick = onClick, modifier = modifier, enabled = enabled, shape = shape, colors = colors, elevation = elevation,
            border = border, contentPadding = contentPadding, interactionSource = interactionSource, content = content,
        )
    } else LookedButton("button", look, onClick, modifier, enabled, shape, colors, contentPadding, interactionSource, content)
}

@Composable
fun Button(
    onClick: () -> Unit,
    shapes: ButtonShapes,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: ButtonColors = ButtonDefaults.buttonColors(),
    elevation: ButtonElevation? = ButtonDefaults.buttonElevation(),
    border: BorderStroke? = null,
    contentPadding: PaddingValues = ButtonDefaults.ContentPadding,
    interactionSource: MutableInteractionSource? = null,
    content: @Composable RowScope.() -> Unit,
) {
    val look = sonoraLook("button")
    if (look == null || colors.containerColor != MaterialTheme.colorScheme.primary) {
        MaterialButton(
            onClick = onClick, shapes = shapes, modifier = modifier, enabled = enabled, colors = colors, elevation = elevation,
            border = border, contentPadding = contentPadding, interactionSource = interactionSource, content = content,
        )
    } else LookedButton("button", look, onClick, modifier, enabled, shapes.shape, colors, contentPadding, interactionSource, content)
}

@Composable
fun FilledTonalButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: Shape = ButtonDefaults.filledTonalShape,
    colors: ButtonColors = ButtonDefaults.filledTonalButtonColors(),
    elevation: ButtonElevation? = ButtonDefaults.filledTonalButtonElevation(),
    border: BorderStroke? = null,
    contentPadding: PaddingValues = ButtonDefaults.ContentPadding,
    interactionSource: MutableInteractionSource? = null,
    content: @Composable RowScope.() -> Unit,
) {
    val look = sonoraLook("tonal")
    if (look == null || colors.containerColor != MaterialTheme.colorScheme.secondaryContainer) {
        MaterialTonalButton(
            onClick = onClick, modifier = modifier, enabled = enabled, shape = shape, colors = colors, elevation = elevation,
            border = border, contentPadding = contentPadding, interactionSource = interactionSource, content = content,
        )
    } else LookedButton("tonal", look, onClick, modifier, enabled, shape, colors, contentPadding, interactionSource, content)
}

@Composable
fun FilledTonalButton(
    onClick: () -> Unit,
    shapes: ButtonShapes,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: ButtonColors = ButtonDefaults.filledTonalButtonColors(),
    elevation: ButtonElevation? = ButtonDefaults.filledTonalButtonElevation(),
    border: BorderStroke? = null,
    contentPadding: PaddingValues = ButtonDefaults.ContentPadding,
    interactionSource: MutableInteractionSource? = null,
    content: @Composable RowScope.() -> Unit,
) = FilledTonalButton(
    onClick = onClick, modifier = modifier, enabled = enabled, shape = shapes.shape, colors = colors, elevation = elevation,
    border = border, contentPadding = contentPadding, interactionSource = interactionSource, content = content,
)

@Composable
fun OutlinedButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: Shape = ButtonDefaults.outlinedShape,
    colors: ButtonColors = ButtonDefaults.outlinedButtonColors(),
    elevation: ButtonElevation? = null,
    border: BorderStroke? = ButtonDefaults.outlinedButtonBorder(enabled),
    contentPadding: PaddingValues = ButtonDefaults.ContentPadding,
    interactionSource: MutableInteractionSource? = null,
    content: @Composable RowScope.() -> Unit,
) {
    val look = sonoraLook("tonal")
    if (look == null || colors.containerColor.alpha != 0f) {
        MaterialOutlinedButton(
            onClick = onClick, modifier = modifier, enabled = enabled, shape = shape, colors = colors, elevation = elevation,
            border = border, contentPadding = contentPadding, interactionSource = interactionSource, content = content,
        )
    } else LookedButton("tonal", look, onClick, modifier, enabled, shape, colors, contentPadding, interactionSource, content)
}

@Composable
fun OutlinedButton(
    onClick: () -> Unit,
    shapes: ButtonShapes,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: ButtonColors = ButtonDefaults.outlinedButtonColors(),
    elevation: ButtonElevation? = null,
    border: BorderStroke? = ButtonDefaults.outlinedButtonBorder(enabled),
    contentPadding: PaddingValues = ButtonDefaults.ContentPadding,
    interactionSource: MutableInteractionSource? = null,
    content: @Composable RowScope.() -> Unit,
) = OutlinedButton(
    onClick = onClick, modifier = modifier, enabled = enabled, shape = shapes.shape, colors = colors, elevation = elevation,
    border = border, contentPadding = contentPadding, interactionSource = interactionSource, content = content,
)

@Composable
fun FilledTonalIconButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: Shape = IconButtonDefaults.filledShape,
    colors: IconButtonColors = IconButtonDefaults.filledTonalIconButtonColors(),
    interactionSource: MutableInteractionSource? = null,
    content: @Composable () -> Unit,
) {
    val look = sonoraLook("icon")
    if (look == null || !enabled) {
        MaterialTonalIconButton(
            onClick = onClick, modifier = modifier, enabled = enabled, shape = shape, colors = colors, interactionSource = interactionSource, content = content,
        )
        return
    }
    val source = interactionSource ?: remember { MutableInteractionSource() }
    val corners = look.corner?.let { RoundedCornerShape(it) } ?: shape
    Exact {
        MaterialTonalIconButton(
            onClick = onClick,
            modifier = modifier.control("icon", look, corners, colors.containerColor, source, minHeight = 0.dp),
            shape = corners,
            colors = colors.copy(containerColor = Color.Transparent, contentColor = look.ink ?: colors.contentColor),
            interactionSource = source,
            content = content,
        )
    }
}

@Composable
fun FilledTonalIconButton(
    onClick: () -> Unit,
    shapes: IconButtonShapes,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: IconButtonColors = IconButtonDefaults.filledTonalIconButtonColors(),
    interactionSource: MutableInteractionSource? = null,
    content: @Composable () -> Unit,
) {
    if (sonoraLook("icon") == null) {
        MaterialTonalIconButton(
            onClick = onClick, shapes = shapes, modifier = modifier, enabled = enabled, colors = colors, interactionSource = interactionSource, content = content,
        )
    } else FilledTonalIconButton(
        onClick = onClick, modifier = modifier, enabled = enabled, shape = shapes.shape, colors = colors, interactionSource = interactionSource, content = content,
    )
}

@Composable
fun FilterChip(
    selected: Boolean,
    onClick: () -> Unit,
    label: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    shape: Shape = FilterChipDefaults.shape,
    colors: SelectableChipColors = FilterChipDefaults.filterChipColors(),
    elevation: SelectableChipElevation? = FilterChipDefaults.filterChipElevation(),
    border: BorderStroke? = FilterChipDefaults.filterChipBorder(enabled, selected),
    interactionSource: MutableInteractionSource? = null,
) {
    val look = if (selected) sonoraLook("chip-on") ?: sonoraLook("chip") else sonoraLook("chip")
    if (look == null) {
        MaterialFilterChip(
            selected = selected, onClick = onClick, label = label, modifier = modifier, enabled = enabled, leadingIcon = leadingIcon,
            trailingIcon = trailingIcon, shape = shape, colors = colors, elevation = elevation, border = border, interactionSource = interactionSource,
        )
        return
    }
    val source = interactionSource ?: remember { MutableInteractionSource() }
    val corners = look.corner?.let { RoundedCornerShape(it) } ?: shape
    val ink = look.ink ?: MaterialTheme.colorScheme.onSurface
    Exact {
        MaterialFilterChip(
            selected = selected, onClick = onClick, label = label,
            modifier = modifier.control("chip", look, corners, MaterialTheme.colorScheme.surfaceContainer, source, minHeight = 36.dp),
            enabled = enabled, leadingIcon = leadingIcon, trailingIcon = trailingIcon, shape = corners,
            colors = colors.copy(
                containerColor = Color.Transparent, selectedContainerColor = Color.Transparent,
                labelColor = ink, selectedLabelColor = ink, leadingIconColor = ink, selectedLeadingIconColor = ink,
            ),
            elevation = null, border = null, interactionSource = source,
        )
    }
}
