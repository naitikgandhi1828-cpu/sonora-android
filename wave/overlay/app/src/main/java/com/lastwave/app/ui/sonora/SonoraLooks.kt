/* Surfaces for Sonora's themes. SPDX-License-Identifier: GPL-3.0-only */

package com.lastwave.app.ui.sonora

import android.graphics.BlurMaskFilter
import android.graphics.Paint
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardColors
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.draw.innerShadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.isSimple
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.ClipOp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.asAndroidPath
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import com.lastwave.app.data.skin.Skin
import com.lastwave.app.ui.skin.LocalSkin
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import kotlin.math.cos
import kotlin.math.sin

/**
 * How one kind of surface is drawn: what LastWave's skins can't say (soft
 * double shadows, clay, hard shadows, bevels, gloss, glass edges). A theme
 * lists its looks by name under `sonora` in skin.json; see wave/themes/make.py.
 */
@Immutable
class SonoraLook(o: JSONObject) {
    class Cast(val x: Float, val y: Float, val blur: Float, val spread: Float, val color: Color)

    val casts: List<Cast> = o.casts("shadows")
    /** Shadows that fall inside the surface. */
    val inner: List<Cast> = o.casts("inner")
    /** Painted in place of a neutral surface's own colour; [all] paints every surface. */
    val fill: List<Color> = o.colors("fill")
    val all = o.optBoolean("all")
    val angle = o.num("angle", 0f)
    val border = o.num("border", 0f)
    val line: List<Color> = o.colors("line")
    val lineAngle = o.num("lineAngle", 0f)
    /** A shine over the upper half. */
    val gloss: Color? = o.colors("gloss").firstOrNull()
    /** Raised edges, as on an old window: light above and left, dark below and right. */
    val bevel = o.num("bevel", 0f)
    val bevelLight = o.colors("bevelLight").firstOrNull() ?: Color.White
    val bevelDark = o.colors("bevelDark").firstOrNull() ?: Color.Black.copy(alpha = 0.5f)
    val corner: Dp? = if (o.has("corner")) o.num("corner", 0f).dp else null
    /** dp a pressed surface moves toward its shadow. */
    val sink = o.num("sink", 0f)
    /** The icon's share of a player button. */
    val icon = o.num("icon", 0.6f)
    /** Keeps the shadow from showing through a see-through surface. */
    val hollow = o.optBoolean("hollow")
    /** Text and icons on it, where the surface owns them (the page header, buttons). */
    val ink: Color? = o.colors("ink").firstOrNull()
}

@Immutable
class SonoraLooks(private val looks: Map<String, SonoraLook>, val gap: Dp?, val separate: Boolean) {
    operator fun get(name: String?): SonoraLook? = looks[name]
}

private val NoLooks = SonoraLooks(emptyMap(), null, false)

// Every card asks on every recomposition, nearly always for the same skin.
private class Read(val skin: Skin, val looks: SonoraLooks)
@Volatile private var last: Read? = null

/** The looks [skin] brings; empty for any skin that is not one of Sonora's. */
fun sonoraLooksOf(skin: Skin?): SonoraLooks {
    if (skin == null || !skin.id.startsWith("sonora-")) return NoLooks
    last?.takeIf { it.skin === skin }?.let { return it.looks }
    val looks = runCatching {
        val o = JSONObject(File(skin.dir, "skin.json").readText()).getJSONObject("sonora")
        SonoraLooks(
            o.keys().asSequence().mapNotNull { key -> (o.opt(key) as? JSONObject)?.let { key to SonoraLook(it) } }.toMap(),
            if (o.has("gap")) o.num("gap", 0f).dp else null,
            o.optBoolean("separate"),
        )
    }.getOrDefault(NoLooks)
    last = Read(skin, looks)
    return looks
}

@Composable
@ReadOnlyComposable
internal fun sonoraLook(name: String): SonoraLook? = sonoraLooksOf(LocalSkin.current)[name]

/** Room between the rows of a group, when the theme draws each as its own card. */
@Composable
@ReadOnlyComposable
internal fun sonoraGap(): Dp? = sonoraLooksOf(LocalSkin.current).gap

@Composable
@ReadOnlyComposable
internal fun sonoraSeparate(): Boolean = sonoraLooksOf(LocalSkin.current).separate

private fun ColorScheme.isNeutral(color: Color): Boolean = color.copy(alpha = 1f).let {
    it == surfaceContainer.copy(alpha = 1f) || it == surfaceContainerHigh.copy(alpha = 1f) || it == surfaceContainerLow.copy(alpha = 1f) ||
        it == surfaceContainerHighest.copy(alpha = 1f) || it == surface.copy(alpha = 1f) || it == surfaceVariant.copy(alpha = 1f) ||
        it == surfaceContainerLowest.copy(alpha = 1f)
}

// --- Cards -------------------------------------------------------------------

/** The card look behind a card of [color]; a clear card (a plain row) stays as it is. */
@Composable
internal fun Modifier.sonoraCard(shape: Shape, color: Color): Modifier {
    val look = sonoraLook("card") ?: return this
    if (color.alpha == 0f) return this
    return sonoraLook(look, shape, color, MaterialTheme.colorScheme.isNeutral(color))
}

/** Only what falls outside the card, for rows that clip themselves. */
@Composable
internal fun sonoraRowShadow(shape: Shape): Modifier =
    sonoraLook("card")?.let { Modifier.sonoraLook(it, shape, Color.Transparent, neutral = false, shadowOnly = true) } ?: Modifier

/** The card's own fill steps aside for the look's. */
@Composable
@ReadOnlyComposable
internal fun sonoraCardColors(colors: CardColors): CardColors =
    if (colors.containerColor.alpha == 0f || sonoraLook("card") == null) colors else colors.copy(containerColor = Color.Transparent)

/** Material's Surface, drawn as the theme's card. */
@Composable
internal fun SonoraSurface(
    modifier: Modifier = Modifier,
    shape: Shape,
    color: Color,
    tonalElevation: Dp = 0.dp,
    look: String = "card",
    content: @Composable () -> Unit,
) {
    val own = sonoraLook(look)
    if (own == null) return Surface(modifier = modifier, shape = shape, color = color, tonalElevation = tonalElevation, content = content)
    val corners = own.corner?.let { RoundedCornerShape(it) } ?: shape
    Surface(
        modifier = modifier.sonoraLook(own, corners, color, MaterialTheme.colorScheme.isNeutral(color)),
        shape = corners, color = Color.Transparent, contentColor = contentColorFor(color), content = content,
    )
}

internal fun sonoraHeaderBar(look: SonoraLook, shape: Shape, color: Color): Modifier = Modifier.sonoraLook(look, shape, color, neutral = true)

/** The page header in its own ink, when the theme's header is a coloured bar. */
@Composable
internal fun SonoraHeaderInk(content: @Composable () -> Unit) {
    val ink = sonoraLook("header")?.ink ?: return content()
    val scheme = MaterialTheme.colorScheme
    MaterialTheme(
        colorScheme = remember(scheme, ink) {
            scheme.copy(onSurface = ink, onSurfaceVariant = ink.copy(alpha = 0.8f), onBackground = ink, primary = ink)
        },
    ) { CompositionLocalProvider(LocalContentColor provides ink, content = content) }
}

/** An icon's tile in Settings and lists. */
@Composable
internal fun Modifier.sonoraBadge(shape: Shape, color: Color): Modifier {
    val look = sonoraLook("badge") ?: return clip(shape).background(color)
    return sonoraLook(look, look.corner?.let { RoundedCornerShape(it) } ?: shape, color, neutral = true)
}

/** A bar around the app: the tabs (`nav`) or the mini player (`mini`). Null when the theme has no look for it. */
internal fun sonoraBar(skin: Skin, name: String, shape: Shape, fill: Color): Modifier? =
    sonoraLooksOf(skin)[name]?.let { Modifier.sonoraLook(it, shape, fill, neutral = true) }

// --- Now Playing -------------------------------------------------------------

/** The `look` of a part of a theme's player, over its own [fill]; null for parts without one. */
internal fun sonoraPart(skin: Skin, look: String?, shape: Shape, fill: Color?): Modifier? =
    sonoraLooksOf(skin)[look]?.let { own -> Modifier.sonoraLook(own, own.corner?.let { RoundedCornerShape(it) } ?: shape, fill ?: Color.Transparent, neutral = fill == null) }

/** Round unless its look or the theme says otherwise. */
internal fun sonoraButton(skin: Skin, look: String?, corner: Float): Modifier =
    sonoraPart(skin, look, if (corner > 0f) RoundedCornerShape(corner.dp) else CircleShape, null) ?: Modifier

internal fun sonoraIconShare(skin: Skin, look: String?): Float = sonoraLooksOf(skin)[look]?.icon ?: 0.6f

/** A tap that gives under the finger instead of flashing a square. */
@Composable
internal fun sonoraTap(label: String?, onTap: () -> Unit): Modifier {
    val source = remember { MutableInteractionSource() }
    val pressed by source.collectIsPressedAsState()
    val scale = animateFloatAsState(if (pressed) 0.93f else 1f, spring(stiffness = Spring.StiffnessMediumLow, dampingRatio = 0.6f), label = "sonoraPress")
    return Modifier.graphicsLayer { scaleX = scale.value; scaleY = scale.value }
        .clickable(interactionSource = source, indication = null, role = Role.Button, onClickLabel = label, onClick = onTap)
}

// --- Drawing -----------------------------------------------------------------

/**
 * Draws [look] behind the content: its shadows, then the fill ([own], or the
 * look's when the surface is [neutral]), its shine, edges and line.
 */
internal fun Modifier.sonoraLook(look: SonoraLook, shape: Shape, own: Color, neutral: Boolean, shadowOnly: Boolean = false): Modifier {
    val drawn = drawWithCache {
        val outline = shape.createOutline(size, layoutDirection, this)
        val path = Path().apply { addOutlineOf(outline) }
        val casts = look.casts.map { it to Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = it.color.toArgb()
            if (it.blur > 0f) maskFilter = BlurMaskFilter(it.blur.dp.toPx(), BlurMaskFilter.Blur.NORMAL)
        } }
        val fill = if (look.fill.isNotEmpty() && (neutral || look.all)) brush(look.fill, look.angle, size) else null
        val line = if (look.border > 0f) brush(look.line.ifEmpty { listOf(Color.Black) }, look.lineAngle, size) else null
        val lineWidth = look.border.dp.toPx()
        // Half of a line on the edge would be clipped or spill out; it runs just inside.
        val lineAt = if (line != null) Path().apply { addOutlineOf(outline, lineWidth / 2) } else null
        val gloss = look.gloss?.let { Brush.verticalGradient(listOf(it, it.copy(alpha = it.alpha * 0.25f)), 0f, size.height / 2) }
        onDrawBehind {
            if (look.hollow) clipPath(path, ClipOp.Difference) { casts.forEach { cast(outline, path, it.first, it.second) } }
            else casts.forEach { cast(outline, path, it.first, it.second) }
            if (shadowOnly) return@onDrawBehind
            if (fill != null) drawPath(path, fill) else if (own.alpha > 0f) drawPath(path, own)
            if (gloss != null) clipPath(path) { drawRect(gloss, size = Size(size.width, size.height / 2)) }
            if (look.bevel > 0f) bevel(look, look.bevel.dp.toPx(), lineWidth)
            if (line != null && lineAt != null) drawPath(lineAt, line, style = Stroke(lineWidth))
        }
    }
    if (shadowOnly) return drawn
    return look.inner.fold(drawn) { modifier, s ->
        modifier.innerShadow(shape, Shadow(radius = s.blur.dp, spread = s.spread.dp, color = s.color, offset = DpOffset(s.x.dp, s.y.dp)))
    }
}

private fun Path.addOutlineOf(outline: Outline, inset: Float = 0f) {
    when (outline) {
        is Outline.Rectangle -> addRect(outline.rect.deflate(inset))
        is Outline.Rounded -> addRoundRect(outline.roundRect.inset(inset))
        is Outline.Generic -> addPath(outline.path)
    }
}

private fun RoundRect.inset(by: Float): RoundRect = if (by == 0f) this else RoundRect(
    left + by, top + by, right - by, bottom - by,
    topLeftCornerRadius.less(by), topRightCornerRadius.less(by), bottomRightCornerRadius.less(by), bottomLeftCornerRadius.less(by),
)

private fun CornerRadius.less(by: Float) =
    CornerRadius((x - by).coerceAtLeast(0f), (y - by).coerceAtLeast(0f))

// A blurred rounded rectangle is drawn by the GPU itself; other shapes take the slower road.
private fun DrawScope.cast(outline: Outline, path: Path, cast: SonoraLook.Cast, paint: Paint) {
    val canvas = drawContext.canvas.nativeCanvas
    val dx = cast.x.dp.toPx()
    val dy = cast.y.dp.toPx()
    val grow = cast.spread.dp.toPx()
    val box = outline.bounds
    val rounded = (outline as? Outline.Rounded)?.roundRect
    when {
        outline is Outline.Rectangle -> canvas.drawRect(box.left + dx - grow, box.top + dy - grow, box.right + dx + grow, box.bottom + dy + grow, paint)
        rounded != null && rounded.isSimple -> canvas.drawRoundRect(
            box.left + dx - grow, box.top + dy - grow, box.right + dx + grow, box.bottom + dy + grow,
            (rounded.topLeftCornerRadius.x + grow).coerceAtLeast(0f), (rounded.topLeftCornerRadius.y + grow).coerceAtLeast(0f), paint,
        )
        else -> {
            canvas.save()
            canvas.translate(dx, dy)
            canvas.drawPath(path.asAndroidPath(), paint)
            canvas.restore()
        }
    }
}

private fun DrawScope.bevel(look: SonoraLook, width: Float, inset: Float) {
    val l = inset
    val t = inset
    val r = size.width - inset
    val b = size.height - inset
    drawPath(Path().apply {
        moveTo(l, b); lineTo(l, t); lineTo(r, t); lineTo(r - width, t + width); lineTo(l + width, t + width); lineTo(l + width, b - width); close()
    }, look.bevelLight)
    drawPath(Path().apply {
        moveTo(r, t); lineTo(r, b); lineTo(l, b); lineTo(l + width, b - width); lineTo(r - width, b - width); lineTo(r - width, t + width); close()
    }, look.bevelDark)
}

/** [angle] 0 runs top to bottom, turning clockwise, as everywhere in skins. */
private fun brush(colors: List<Color>, angle: Float, size: Size): Brush {
    if (colors.size == 1) return SolidColor(colors[0])
    val rad = Math.toRadians(angle.toDouble())
    val reach = Offset((sin(rad) * size.width / 2).toFloat(), (cos(rad) * size.height / 2).toFloat())
    val middle = Offset(size.width / 2, size.height / 2)
    return Brush.linearGradient(colors, middle - reach, middle + reach)
}

// --- Reading -----------------------------------------------------------------

private fun JSONObject.num(key: String, default: Float): Float = optDouble(key, default.toDouble()).toFloat()

private fun color(text: String?): Color? = text?.let { runCatching { Color(android.graphics.Color.parseColor(it)) }.getOrNull() }

/** One colour, or a list of them. */
private fun JSONObject.colors(key: String): List<Color> = when (val value = opt(key)) {
    is String -> listOfNotNull(color(value))
    is JSONArray -> (0 until value.length()).mapNotNull { color(value.optString(it)) }
    else -> emptyList()
}

/** Each as `[x, y, blur, spread, "#AARRGGBB"]`, in dp. */
private fun JSONObject.casts(key: String): List<SonoraLook.Cast> {
    val list = optJSONArray(key) ?: return emptyList()
    return (0 until list.length()).mapNotNull { i ->
        val s = list.optJSONArray(i) ?: return@mapNotNull null
        fun at(n: Int) = s.optDouble(n, 0.0).toFloat()
        SonoraLook.Cast(at(0), at(1), at(2), at(3), color(s.optString(4)) ?: return@mapNotNull null)
    }
}
