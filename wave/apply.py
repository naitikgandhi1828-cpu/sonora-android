#!/usr/bin/env python3
"""Turn a LastWave checkout into Sonora Wave.

    python3 wave/apply.py <lastwave-checkout> <sonora-revision>

1. Copies wave/overlay/ (Sonora's original dex + the Sonora Wave code) over it.
2. Makes small anchored edits to LastWave's files. Each edit finds its anchor
   by pattern, so it survives LastWave's own changes between releases.
   Audio hooks and the updater are REQUIRED: if their anchor is gone the
   script fails, rather than ship a build that silently lost Sonora's sound
   or offers LastWave's APK as an update. UI entry points are best effort,
   but at least one must land.

Line endings of every edited file are kept as they were (the repo mixes CRLF/LF).
"""
import re
import shutil
import sys
from pathlib import Path

HERE = Path(__file__).resolve().parent
PKG = "com.lastwave.app.sonora"
warnings = []


def edit(path, change, required=True):
    p = Path(path)
    raw = p.read_bytes().decode("utf-8")
    crlf = "\r\n" in raw
    text = raw.replace("\r\n", "\n")
    try:
        new = change(text)
    except LookupError as e:
        if required:
            sys.exit(f"apply.py: {p.name}: {e}")
        warnings.append(f"{p.name}: {e} (skipped)")
        return False
    if crlf:
        new = new.replace("\n", "\r\n")
    p.write_bytes(new.encode("utf-8"))
    return True


def sub1(pattern, repl, text, what, flags=0):
    new, n = re.subn(pattern, repl, text, count=1, flags=flags)
    if n != 1:
        raise LookupError(f"anchor not found: {what}")
    return new


FLAVORS = {
    # Sonora Wave: LastWave's app with Sonora's sound and tools.
    "wave": dict(app_id="com.sonora.wave", name="Sonora Wave", asset="SonoraWave", sound_on=False, only=False),
    # Sonora+: the same app as Sonora, with Sonora's name, icon and colours,
    # Sonora sound on from the start; installs beside Sonora and Sonora Wave.
    "plus": dict(app_id="com.sonora.plus", name="Sonora+", asset="SonoraPlus", sound_on=True, only=True),
}

SONORA_ICON = """<?xml version="1.0" encoding="utf-8"?>
<!-- Sonora's app icon (arch + three bars), from Sonora 1.9. -->
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="108dp" android:height="108dp" android:viewportWidth="108" android:viewportHeight="108">
    <path android:pathData="M37.375,74.75L37.375,51A16.5,16.5 0,0 1,70.375 51L70.375,74.75"
        android:strokeColor="%(navy)s" android:strokeWidth="4.5" android:strokeLineCap="round" android:fillColor="#00000000" />
    <path android:pathData="M45.625,61.5L45.625,68.75M53.875,51L53.875,68.75M62.125,57.75L62.125,68.75"
        android:strokeColor="%(orange)s" android:strokeWidth="4" android:strokeLineCap="round" android:fillColor="#00000000" />
</vector>
"""


def themes(app, src):
    """Sonora's 14 themes: LastWave skins (assets/sonora_skins) plus looks its skins lack (ui/sonora/SonoraLooks.kt).

    All best effort: without an anchor a theme only looks plainer there.
    """
    U = "com.lastwave.app.ui.sonora."
    ui = src / "ui"
    soft = lambda path, change: edit(path, change, required=False) if path.is_file() else warnings.append(f"{path.name}: gone")

    # The app's start: themes in use follow the app's version, before LastWave reads them.
    edit(src / "LastWaveApplication.kt", lambda t: sub1(
        r"(\n([ \t]*)super\.onCreate\(\)\n)", rf"\n\2{PKG}.SonoraThemes.onAppStart(this)\1", t, "themes at start"))
    # Settings: "Themes" on top, inside the first item (search scrolls by position).
    edit(ui / "settings/SettingsScreen.kt", lambda t: sub1(
        r'(\n([ \t]*)SduiSlot\("settings"[^\n]*\n)', rf"\1\2{U}SonoraThemesRow()\n", t, "Themes row"))

    # Cards, and the rows that clip themselves.
    def cards(t):
        t, n = re.subn(r"(\n[ \t]*modifier = )(if \(wash == null\) modifier else modifier\.background\(wash, shape\)),",
                       r"\1(\2).sonoraCard(shape, colors.containerColor),", t)
        t, m = re.subn(r"(\n[ \t]*colors = )(if \(wash == null\) colors else colors\.copy\(containerColor = Color\.Transparent\)),",
                       r"\1sonoraCardColors(\2),", t)
        if n != 2 or m != 2:
            raise LookupError("anchor not found: SkinCard")
        return t.replace("\nimport ", f"\nimport {U}sonoraCard\nimport {U}sonoraCardColors\nimport ", 1)
    soft(ui / "skin/SkinCard.kt", cards)

    def rows(t):
        t, n = re.subn(r"(\n[ \t]*)(\.settingHighlightGlow\([^\n]*shape = shape\)\n[ \t]*\.clip\(shape\))", rf"\1.then({U}sonoraRowShadow(shape))\1\2", t)
        t = re.sub(r"\.clip\(IconBadgeShape\)\s*\.background\(container\)", ".sonoraBadge(IconBadgeShape, container)", t)
        t = sub1(r"gap = if \(LocalIosTheme\.current\) 5\.dp else 2\.dp", f"gap = {U}sonoraGap() ?: if (LocalIosTheme.current) 5.dp else 2.dp", t, "settings gap")
        if n == 0:
            raise LookupError("anchor not found: settings rows")
        return t.replace("\nimport ", f"\nimport {U}sonoraBadge\nimport ", 1)
    soft(ui / "settings/SettingsCommonComponents.kt", rows)

    def groups(t):
        t = sub1(r"(val GroupGap @Composable @ReadOnlyComposable get\(\) = )", rf"\1{U}sonoraGap() ?: ", t, "group gap")
        t = sub1(r"(\n\): Shape = )(if \(LocalIosTheme\.current)", rf"\1if ({U}sonoraSeparate()) SkinCornerShape(outerRadius) else \2", t, "group shape")
        t = re.sub(r"\.clip\(GroupIconBadgeShape\)\s*\.background\(container\)", ".sonoraBadge(GroupIconBadgeShape, container)", t)
        return t.replace("\nimport ", f"\nimport {U}sonoraBadge\nimport ", 1)
    soft(ui / "common/ExpressiveGroup.kt", groups)

    # Home's sections, its chips and covers, the Skins page's rows.
    def section(t):
        m = re.search(r"\ninternal fun HomeContainerSection\(.*?\n\}\n", t, re.S)
        if not m:
            raise LookupError("anchor not found: Home sections")
        body = sub1(r"\n    Surface\(", f"\n    {U}SonoraSurface(", m.group(0), "Home section surface")
        body = sub1(r"\.padding\(bottom = 3\.dp\)", f".padding(bottom = {U}sonoraGap() ?: 3.dp)", body, "Home section gap")
        body = sub1(r"\n        shape = shape,", f"\n        shape = if ({U}sonoraSeparate()) SkinCornerShape(24.dp) else shape,", body, "Home section shape")
        return t[:m.start()] + body + t[m.end():]
    soft(ui / "feed/FeedShelves.kt", section)
    soft(ui / "feed/FeedTiles.kt", lambda t: sub1(
        r"(internal fun PinnedChipsBar\((?:[^\n]*\n)+?    )Surface\(", rf'\1{U}SonoraSurface(look = "chips", ', t, "Home chips"))
    soft(ui / "feed/cards/CardPrimitives.kt", lambda t: sub1(
        r"(internal fun CardArtwork\((?:[^\n]*\n)+?    )Surface\(", rf'\1{U}SonoraSurface(look = "cover", ', t, "covers"))
    soft(ui / "skin/MarketplaceScreen.kt", lambda t: sub1(
        r"(internal fun MarketSegment\((?:[^\n]*\n)+?    )Surface\(", rf"\1{U}SonoraSurface(", t, "Skins page rows"))

    # The page header: its own look and ink.
    def header(t):
        m = re.search(r"\nfun ExpressiveHeader\(\n(.*?)\n\) \{\n", t, re.S)
        if not m:
            raise LookupError("anchor not found: page header")
        names = re.findall(r"^    (\w+): ", m.group(1), re.M)
        wrap = ("\nfun ExpressiveHeader(\n" + m.group(1) + "\n) = " + U + "SonoraHeaderInk {\n    ExpressiveHeaderBar(" +
                ", ".join(f"{n} = {n}" for n in names) + ")\n}\n\n@Composable\nprivate fun ExpressiveHeaderBar(\n" + m.group(1) + "\n) {\n")
        t = t[:m.start()] + wrap + t[m.end():]
        t = sub1(r"(\n([ \t]*)Surface\(\n[ \t]*shape = if \(isTransparent\) RectangleShape else HeaderShape,\n[ \t]*color = )resolvedContainerColor,",
                 rf'\n\2val sonoraHeader = {U}sonoraLook("header").takeUnless {{ isCustomColor }}\1if (sonoraHeader != null) Color.Transparent else resolvedContainerColor,', t, "header surface")
        t = sub1(r"shadowElevation = if \(useGlass \|\|", "shadowElevation = if (sonoraHeader != null || useGlass ||", t, "header shadow")
        t = sub1(r"(\n([ \t]*)\.clip\(if \(isTransparent\) RectangleShape else HeaderShape\))",
                 rf"\n\2.then(if (sonoraHeader != null) {U}sonoraHeaderBar(sonoraHeader, HeaderShape, resolvedContainerColor) else Modifier)\1", t, "header look")
        return t
    soft(ui / "common/ExpressiveHeader.kt", header)

    # Bars: tabs and mini player.
    soft(ui / "shell/SkinNavBar.kt", lambda t: sub1(
        r"(private fun Modifier\.navSurface\([^\n]*\{\n([ \t]*)val scheme = MaterialTheme\.colorScheme\n)",
        rf'\1\2{U}sonoraBar(skin, "nav", shape, spec.background?.toColor() ?: scheme.surfaceContainer)?.let {{ return this.then(it).clip(shape) }}\n', t, "tab bar"))
    soft(ui / "skin/SkinMiniPlayer.kt", lambda t: sub1(
        r"(\n[ \t]*)Modifier\.clip\(shape\)\.background\(fill\)(\n)",
        rf'\1{U}sonoraBar(skin, "mini", shape, fill)?.clip(shape) ?: Modifier.clip(shape).background(fill)\2', t, "mini player"))

    # Sonora's own pictures and gradients are made to be read on; only a stranger's are dimmed.
    soft(ui / "skin/SkinAppBackground.kt", lambda t: sub1(
        r"(\n[ \t]*)(maxOf\(bg\.dim, readableDim\()", r'\1if (skin.id.startsWith("sonora-")) bg.dim else \2', t, "background dim"))

    # Now Playing: `look` on any part, and taps that give instead of flashing a square.
    ok = (soft(src / "data/skin/Skin.kt", lambda t: sub1(
              r"(\n([ \t]*)val toggle: String\? = null,\n)", r"\1\2/** One of a Sonora theme's looks. */\n\2val look: String? = null,\n", t, "element look"))
          and soft(src / "data/skin/SkinParser.kt", lambda t: sub1(
              r'(\n([ \t]*)toggle = toggle\(o\.string\("action"\)\),\n)', r'\1\2look = o.string("look")?.take(32),\n', t, "element look read")))
    if ok:
        soft(ui / "skin/SkinFreePage.kt", lambda t: sub1(
            r"\.then\(if \(onTap != null\) (Modifier\.clickable\(role = Role\.Button, onClickLabel = label, onClick = onTap\)) else Modifier\)",
            rf".then(if (onTap == null) Modifier else if (element.look != null) {U}sonoraTap(label, onTap) else \1)", t, "player taps"))

        def blocks(t):
            t = sub1(r"(\n([ \t]*))if \(fill != null\) surface = surface\.background\(fill, shape\)",
                     rf"\1val sonora = {U}sonoraPart(page.skin, element.look, shape, element.color?.toColor())\1if (sonora != null) surface = surface.then(sonora)"
                     rf"\1else if (fill != null) surface = surface.background(fill, shape)", t, "player surfaces")
            t = sub1(r"Box\(Modifier\.size\(maxOf\(size, 48\.dp\)\), contentAlignment",
                     f"Box(Modifier.size(maxOf(size, 48.dp)).then({U}sonoraButton(page.skin, element.look, element.corner)), contentAlignment", t, "player buttons")
            return sub1(r"(tint = [^\n]*\n[ \t]*modifier = Modifier\.size\(size \* )0\.6f\)", rf"\1{U}sonoraIconShare(page.skin, element.look))", t, "player icons")
        soft(ui / "skin/SkinBlockViews.kt", blocks)

    # Material's buttons and chips, everywhere.
    names = ("Button", "FilledTonalButton", "OutlinedButton", "FilledTonalIconButton", "FilterChip")
    for f in src.rglob("*.kt"):
        if f.name == "SonoraControls.kt":
            continue
        text = f.read_bytes().decode("utf-8")
        star = re.search(r"\nimport androidx\.compose\.material3\.\*\r?\n", text)
        new = text
        for n in names:
            new = re.sub(rf"(\nimport )androidx\.compose\.material3\.{n}(\r?\n)", rf"\1{U}{n}\2", new)
            new = re.sub(rf"(?<![\w.])androidx\.compose\.material3\.{n}\(", f"{U}{n}(", new)
            if star and re.search(rf"(?<![\w.]){n}\(", new) and not re.search(rf"\nimport [^\n]*\b{n}\r?\n", new):
                new = new.replace(star.group(0), star.group(0).replace("androidx.compose.material3.*", U + n) + star.group(0)[1:], 1)
        if new != text:
            f.write_bytes(new.encode("utf-8"))


def main(root, rev, flavor="wave"):
    root = Path(root)
    app = root / "app"
    src = app / "src/main/java/com/lastwave/app"
    F = FLAVORS[flavor]

    # 1. Overlay.
    shutil.copytree(HERE / "overlay", root, dirs_exist_ok=True)
    (src / "sonora/SonoraFlavor.kt").write_text(
        "/* Generated by wave/apply.py. SPDX-License-Identifier: GPL-3.0-only */\n\n"
        "package com.lastwave.app.sonora\n\n"
        "/** Which app this build is: Sonora Wave or Sonora+. */\n"
        "object SonoraFlavor {\n"
        f'    const val ID = "{flavor}"\n'
        f'    const val NAME = "{F["name"]}"\n'
        f'    const val UPDATE_ASSET_PREFIX = "{F["asset"]}"\n'
        f'    const val SOUND_ON_DEFAULT = {str(F["sound_on"]).lower()}\n'
        "    /** Sonora+ is meant to sound exactly like Sonora: nothing of LastWave's touches the sound. */\n"
        f'    const val ONLY_SONORA_DEFAULT = {str(F["only"]).lower()}\n'
        "}\n")

    # 2a. Identity: own package, own name, versions that track LastWave's.
    def gradle(t):
        # LastWave 6.0 wraps it in a `when`; earlier versions had an `if`.
        t = sub1(r'(applicationId\s*=\s*(?:if \(vivoOrigin\) "com\.tencent\.qqmusic" else |when \{[^}]*?\n\s*else -> ))"com\.lastwave\.app"',
                 r'\1"' + F["app_id"] + '"', t, "applicationId")
        code = int(re.search(r"\n\s*versionCode = (\d+)", t).group(1))
        t = sub1(r"(\n\s*versionCode = )\d+", rf"\g<1>{code * 100 + rev}", t, "versionCode")
        t = sub1(r'(\n\s*versionName = ")([^"]+)"', rf'\g<1>\g<2>.{rev}"', t, "versionName")
        # Google Drive (Google's own authorization) and its background sync.
        t = sub1(r"(\n([ \t]*)dependencies \{\n)",
                 r'\1\2    implementation("com.google.android.gms:play-services-auth:21.3.0")\n'
                 r'\2    implementation("androidx.work:work-runtime-ktx:2.10.1")\n', t, "dependencies block")
        return t
    edit(app / "build.gradle.kts", gradle)
    for strings in (app / "src/main/res").glob("values*/strings.xml"):
        edit(strings, lambda t: re.sub(r'(<string name="(?:app_name|set_about_title)"[^>]*>)[^<]*(</string>)',
                                       lambda m: m.group(1) + F["name"] + m.group(2), t), required=False)
    # First-run setup (LastWave 6.0) greets with the app's own name.
    for strings in (app / "src/main/res").glob("values*/setup.xml"):
        edit(strings, lambda t: t.replace("LastWave", F["name"]), required=False)
    if flavor == "plus":
        # Sonora's icon (adaptive + themed) and Sonora's colours.
        res = app / "src/main/res"
        icon = SONORA_ICON % dict(navy="#FF1F2B44", orange="#FFC7523A")
        for name in ("ic_launcher_foreground.xml", "ic_launcher_logo.xml"):
            (res / "drawable" / name).write_text(icon)
        # LastWave 6.0 draws its own mark in the app's header and launch screen:
        # Sonora's there too, as large as LastWave's (header) or in its circle (splash).
        mark = icon[icon.index("    <path"):icon.index("</vector>")]
        head = icon[:icon.index("    <path")]
        sized = lambda s: (f'    <group android:pivotX="53.875" android:pivotY="54.6" android:scaleX="{s}" android:scaleY="{s}">\n{mark}    </group>\n')
        if (res / "drawable/ic_header_logo.xml").is_file():
            (res / "drawable/ic_header_logo.xml").write_text(head + sized(2.0) + "</vector>\n")
        if (res / "drawable/ic_splash_logo.xml").is_file():
            (res / "drawable/ic_splash_logo.xml").write_text(
                head + '    <path android:fillColor="@color/ic_launcher_background" android:pathData="M54,23 A31,31 0 1 1 54,85 A31,31 0 1 1 54,23 Z" />\n'
                + sized(1.0) + "</vector>\n")
        edit(res / "values/colors.xml", lambda t: sub1(r'(<color name="ic_launcher_background">)[^<]*(</color>)',
                                                      r"\1#FFF3EEE5\2", t, "icon background"))
        edit(src / "data/local/ThemePreferences.kt", lambda t: sub1(
            r'(accentLight = p\.readSafely\(Keys\.ACCENT_LIGHT\) \?: )"#[0-9A-Fa-f]+"', r'\1"#E07A5F"', sub1(
            r'(accentColor = p\.readSafely\(Keys\.ACCENT_COLOR\) \?: )"#[0-9A-Fa-f]+"', r'\1"#C7523A"', t, "accent"), "accent light"),
            required=False)

    # 2b. Audio: Sonora's chain after LastWave's DSP + loudness, reset on flush.
    def sink(t):
        t = sub1(r"(\n([ \t]*)private val loudness: LoudnessStage\? = null,\n)",
                 rf"\1\2/** Sonora 1.9's sound (EQ, effects, output), after LastWave's DSP and loudness. */\n"
                 rf"\2private val sonoraSound: {PKG}.SonoraSoundStage? = null,\n", t, "sink constructor (loudness param)")
        t = sub1(r"(\n([ \t]*)loudness\?\.process\(([^\n]*)\)\n)", r"\1\2sonoraSound?.process(\3)\n", t, "loudness?.process(...)")
        t = sub1(r"(override fun flush\(\) \{\n)", r"\1        sonoraSound?.reset()\n", t, "flush()")
        # Only Sonora's sound: hand Android the same 16-bit PCM Sonora does, so
        # the phone routes and treats it the same way. Takes effect on the next
        # song (configure), hence the check that blocks gapless reuse.
        t = sub1(r"(\n([ \t]*)private fun tryConfigureNativePath\([^\n]*\): Boolean \{\n)",
                 rf"\n\2private var sonoraOnlyConfigured = false\n\1\2    sonoraOnlyConfigured = {PKG}.SonoraSound.only.value\n", t, "tryConfigureNativePath")
        t = sub1(r"(\n[ \t]*if \(!floatOutputDisabled &&)(\n[ \t]*enhancedDelegate\.getFormatSupport\(floatFormat\))",
                 r"\1 !sonoraOnlyConfigured &&\2", t, "float output")
        t = sub1(r"(private fun canReuseNativeProcessing\([^\n]*\): Boolean \{\n)",
                 rf"\1        if (sonoraOnlyConfigured != {PKG}.SonoraSound.only.value) return false\n", t, "gapless reuse")
        return t
    edit(src / "playback/NativeProcessingAudioSink.kt", sink)
    edit(src / "playback/MusicPlayer.kt", lambda t: sub1(
        r"(\n([ \t]*)loudness = LoudnessStage\([^\n]*\),\n)",
        rf"\1\2sonoraSound = {PKG}.SonoraSoundStage({PKG}.SonoraSound.get(appContext)),\n", t, "loudness = LoudnessStage(...)"))
    # Mono songs become stereo before Sonora's chain, as in Sonora (its reverb,
    # spatial and stereo stages need two channels).
    def mono(t):
        t = sub1(r"(\n([ \t]*)private var nativeEncoding = )",
                 r"\n\2/** Mono input leaves as stereo while Sonora sound is on, as in Sonora. */\n\2private var sonoraUpmix = false\1", t, "processor field")
        t = sub1(r"(\n([ \t]*)return AudioProcessor\.AudioFormat\(\n[ \t]*nativeOutputSampleRate,\n[ \t]*)inputAudioFormat\.channelCount,",
                 rf"\n\2sonoraUpmix = inputAudioFormat.channelCount == 1 && {PKG}.SonoraSound.soundOn.value\1if (sonoraUpmix) 2 else inputAudioFormat.channelCount,", t, "processor output format")
        t = sub1(r"(\n([ \t]*)output\.position\(processedFrames \* outputAudioFormat\.bytesPerFrame\))",
                 rf"\n\2if (sonoraUpmix) {PKG}.SonoraSoundStage.monoToStereo(output, processedFrames)\1", t, "processor output")
        t = sub1(r"engine\.flushMediaProcessor\(output, outputAudioFormat\.channelCount\)",
                 "engine.flushMediaProcessor(output, inputAudioFormat.channelCount)", t, "processor flush")
        return sub1(r"(\n([ \t]*)output\.position\(outputFrames \* outputAudioFormat\.bytesPerFrame\))",
                    rf"\n\2if (sonoraUpmix) {PKG}.SonoraSoundStage.monoToStereo(output, outputFrames)\1", t, "processor flush output")
    edit(src / "playback/NativePcmAudioProcessor.kt", mono)
    edit(src / "LastWaveApplication.kt", lambda t: sub1(
        r"(override fun onCreate\(\) \{\n(?:[^\n]*\n){0,4}?([ \t]*)super\.onCreate\(\)\n)",
        rf"\1\2// Starts loading Sonora 1.9's audio code in the background, and Drive sync.\n\2{PKG}.SonoraSound.get(this)\n"
        rf"\2{PKG}.drive.SonoraDrive.onAppStart(this)\n", t, "Application.onCreate"))

    # 2c. Updates come from Sonora Wave's releases, never LastWave's APK.
    def updater(t):
        t = sub1(r'\.url\("https://api\.github\.com/repos/Clash-Projects/LastWave-native/releases/latest"\)',
                 f".url({PKG}.SonoraWaveUpdates.RELEASES_API)", t, "release check URL", flags=re.I)
        t = sub1(r"val json = JSONObject\(body\)", f"val json = {PKG}.SonoraWaveUpdates.pickRelease(body)", t, "release JSON")
        return re.sub(r'"https://github\.com/Clash-Projects/LastWave-native/releases"',
                      f"{PKG}.SonoraWaveUpdates.RELEASES_PAGE", t, flags=re.I)
    edit(src / "data/update/AppUpdateManager.kt", updater)

    # 2d. Lighter player by default. LastWave's animated blurred background
    # (its own note: it "used most of a CPU core"), Canvas videos and music
    # videos lagged the player on mid-range phones. All stay in Settings.
    def light(t):
        for key, var in (("ROTATING_BACKGROUND_ENABLED", "rotatingBackgroundEnabled"),
                         ("CANVAS_ENABLED", "canvasEnabled"), ("MUSIC_VIDEO_ENABLED", "musicVideoEnabled"),
                         ("USE_MENU_BLUR", "useMenuBlur")):
            try:
                t = sub1(rf"({var} = p\.readSafely\(Keys\.{key}\) \?: )true", r"\1false", t, f"{var} default")
            except LookupError as e:
                warnings.append(str(e))
        # LastWave 5.5: the Now Playing background is a style; default to the
        # static blur instead of the fluid (animated shader) one.
        if "NowPlayingBackgroundStyle" in t:
            t = sub1(r"(\n[ \t]*return )if \(legacyRotatingEnabled == false\) STATIC_BLUR else FLUID(\n)",
                     r"\1if (legacyRotatingEnabled == true) FLUID else STATIC_BLUR\2", t, "background style default")
        return t
    edit(src / "data/local/SettingsPreferences.kt", light, required=False)
    # Liquid Glass (live refraction shaders behind bars and buttons) off by default.
    edit(src / "data/local/ThemePreferences.kt", lambda t: sub1(
        r"(liquidGlass = p\.readSafely\(Keys\.LIQUID_GLASS\) \?: )true", r"\1false", t, "liquidGlass default"), required=False)
    # Every sheet and dialog blurred the whole app behind it (a 120 px window
    # blur plus a RenderEffect blur of the screen): smooth on flagships, a
    # stutter on every menu open elsewhere. Sonora Wave dims instead.
    edit(src / "ui/common/EdgeToEdge.kt", lambda t: sub1(
        r"(fun EdgeToEdgeDialogWindow\(blurBehind: Boolean = true\) \{\n)",
        "\\1    @Suppress(\"NAME_SHADOWING\") val blurBehind = blurBehind && com.lastwave.app.sonora.SonoraWavePerf.DIALOG_BLUR\n",
        t, "dialog blur"), required=False)

    # 2e. Now Playing: "Find album art" above a local song's blank cover.
    edit(src / "ui/player/FullPlayer.kt", lambda t: sub1(
        r"(\n([ \t]*)val hasArtwork = !track\.artworkUrl\.isNullOrBlank\(\)[^\n]*\n)",
        r"\1\2com.lastwave.app.ui.sonora.SonoraCoverPrompt(player, track, hasArtwork)\n", t, "Now Playing artwork"), required=False)

    # 2e1. Sonora's EQ hears the original audio, as in Sonora. LastWave's
    # Studio Master Clarity (on by default) is paused while Sonora sound is on;
    # its equalizer, reverb, sound modules, AutoEQ and spatial effect are
    # paused too with "Only Sonora's sound" (on in Sonora+). Every setter keeps
    # its last call, so LastWave's own choice comes back when the pause ends.
    S = PKG + ".SonoraSound"

    def engine(t):
        def setter(t, name, arg, gate, what, required=True):
            """`fun name(...)`: remember the call, and send [arg] gated by [gate]."""
            m = re.search(r"\n([ \t]*)fun " + name + r"\(([^)]*)\) \{\n(.*?)\n\1\}\n", t, re.S)
            if not m or m.group(3).count(arg[0]) != 1:
                if not required and not m:
                    return t  # not in this LastWave version
                raise LookupError("anchor not found: " + what)
            params = [x.split(":")[0].strip() for x in m.group(2).split(",")]
            ind = m.group(1)
            body = m.group(3).replace(arg[0], arg[1].replace("GATE", gate))
            return (t[:m.start(3)] + f'{ind}    sonoraReplay["{name}"] = {{ {name}({", ".join(params)}) }}\n' + body + t[m.end(3):])
        t = setter(t, "setStudioMasterClarity", ("nativeSetStudioMasterClarity(it, enabled)", "nativeSetStudioMasterClarity(it, enabled && !GATE)"), S + ".soundOn.value", "clarity setter")
        t = setter(t, "setEqualizer", ("nativeSetEqualizer(it, enabled, safeGains)", "nativeSetEqualizer(it, enabled && !GATE, safeGains)"), S + ".only.value", "equalizer setter")
        t = setter(t, "setReverb", ("if (reverb.enabled) reverb.amount else 0f", "if (reverb.enabled && !GATE) reverb.amount else 0f"), S + ".only.value", "reverb setter", False)
        t = setter(t, "setSound", ("val program = sound?.program", "val program = sound?.program?.takeUnless { GATE }"), S + ".only.value", "sound module setter", False)
        return sub1(r"(\n([ \t]*)init \{\n[ \t]*if \(isAvailable\) \{\n)",
                    "\n\\2/** LastWave's last choice for each effect that Sonora can pause; sent again when a pause starts or ends. */\n"
                    "\\2private val sonoraReplay = java.util.concurrent.ConcurrentHashMap<String, () -> Unit>()\n\\1"
                    "\\2        applicationScope.launch(Dispatchers.Default) {\n"
                    "\\2            " + S + ".soundOn.collect { sonoraReplay.values.forEach { it() } }\n"
                    "\\2        }\n"
                    "\\2        applicationScope.launch(Dispatchers.Default) {\n"
                    "\\2            " + S + ".only.collect { sonoraReplay.values.forEach { it() } }\n"
                    "\\2        }\n", t, "effects follow Sonora")
    edit(src / "playback/NativeAudioEngine.kt", engine)
    edit(src / "data/autoeq/AutoEqController.kt", lambda t: sub1(
        r"combine\(enabled, state\) \{ on, current -> on to current\.settings \}",
        "combine(enabled, state, " + S + ".only) { on, current, only -> (on && !only) to current.settings }", t, "AutoEQ"))
    edit(src / "playback/MusicPlayer.kt", lambda t: re.sub(
        r"(spatialisation = \{ spatialisationPref)( \})", r"\1 && !" + S + r".only.value\2", t))
    # The phone's own equalizers (Mi Sound, Dolby, Wavelet...) attach to apps
    # that announce their audio session. Sonora never does; LastWave always
    # does. Not announced with "Only Sonora's sound".
    def bridge(t):
        t = sub1(r"if \(!modeActive \|\|", "if (!modeActive || " + S + ".only.value ||", t, "session announcement")
        return sub1(r"(\n([ \t]*)/\*\* Follows ExoPlayer whenever Android creates or replaces its session\. \*/\n)",
                    "\n\\2init {\n\\2    kotlinx.coroutines.CoroutineScope(kotlinx.coroutines.Dispatchers.Default).launch {\n"
                    "\\2        " + S + ".only.collect { synchronized(this@SystemEffectsBridge) { publishIfNeededLocked() } }\n"
                    "\\2    }\n\\2}\n\\1", t, "session follows Sonora").replace(
                        "\nimport ", "\nimport kotlinx.coroutines.launch\nimport ", 1)
    edit(src / "playback/SystemEffectsBridge.kt", bridge)
    # Bit-Perfect bypasses every equalizer: the Sonora screen says so.
    edit(src / "playback/MusicPlayer.kt", lambda t: sub1(
        r"(\n([ \t]*)bitPerfectEnabled = [^\n]*settings\.isBitPerfectEnabled[^\n]*\n)",
        r"\1\2" + S + ".bitPerfect.value = bitPerfectEnabled\n", t, "bit-perfect note"), required=False)

    # 2e1b. Hidden files never belong in the library: ".trashed-…" copies that
    # Android keeps for 30 days after a file is moved to the bin, ".Trash"
    # and similar folders made old deleted songs show up as duplicates.
    def hidden(t):
        t = sub1(r"(val files = children\.filter \{ it\.mime != DocumentsContract\.Document\.MIME_TYPE_DIR)( \})",
                 r'\1 && !it.name.startsWith(".")\2', t, "hidden files")
        t = sub1(r"(children\.filter \{ it\.mime == DocumentsContract\.Document\.MIME_TYPE_DIR)( \})",
                 r'\1 && !it.name.startsWith(".")\2', t, "hidden folders")
        return t
    edit(src / "data/localmusic/LocalMusicLibrary.kt", hidden, required=False)

    # 2e1c. Downloads go to Music/<app name> on the phone (old Music/LastWave
    # downloads are still found there).
    edit(src / "data/local/SettingsPreferences.kt", lambda t: sub1(
        r'(const val DEFAULT_DOWNLOAD_FOLDER = )"LastWave"', '\\1"' + F["name"] + '"', t, "download folder"), required=False)

    # 2e2. Sonora's Edit Tags: host at the app root, "Edit Tags" in the track menus.
    edit(src / "MainActivity.kt", lambda t: sub1(
        r"(\n([ \t]*)(?:if \(interactive\) )?com\.lastwave\.app\.ui\.update\.AppUpdateDialogHost\(\)\n)",
        r"\1\2com.lastwave.app.ui.sonora.SonoraTagEditing.Host()\n\2com.lastwave.app.ui.sonora.SonoraDeleteSong.Host()\n", t, "app root"))
    E = "com.lastwave.app.ui.sonora.SonoraTagEditing"
    D = "com.lastwave.app.ui.sonora.SonoraDeleteSong"
    landed = [0]

    def menus(t):
        n = 0
        try:
            t = sub1(r"(\n([ \t]*)if \(onRefreshArtwork != null\) add \{\n[ \t]*MenuActionRow\(Icons\.\w+\.Refresh)",
                     "\n\\2" + E + ".editUrl(target, playableTrack)?.let { sonoraUrl -> add {\n\\2    MenuActionRow(" + E +
                     ".EditIcon, \"Edit Tags\", quiet = true, enabled = !dismissing) { " + E + ".open(sonoraUrl); dismissMenu() }\n\\2} }\n"
                     "\\2" + E + ".editUrl(target, playableTrack)?.let { sonoraUrl -> add {\n\\2    MenuActionRow(" + D +
                     ".Icon, \"Delete from Phone\", danger = true, enabled = !dismissing) { " + D + ".open(sonoraUrl, " + E + ".titleOf(target, playableTrack)); dismissMenu() }\n\\2} }\\1",
                     t, "menu (new)")
            n += 1
        except LookupError as e:
            warnings.append(str(e))
        try:
            t = sub1(r"(\n([ \t]*)if \(onRefreshArtwork != null\) \{\n[ \t]*add \{ pos -> ClassicMenuActionRow\(Icons\.\w+\.Refresh)",
                     "\n\\2" + E + ".editUrl(target, playableTrack)?.let { sonoraUrl ->\n\\2    add { pos -> ClassicMenuActionRow(" + E +
                     ".EditIcon, \"Edit Tags\", position = pos, enabled = !dismissing) { " + E + ".open(sonoraUrl); dismissMenu() } }\n"
                     "\\2    add { pos -> ClassicMenuActionRow(" + D + ".Icon, \"Delete from Phone\", danger = true, position = pos, enabled = !dismissing) { " + D +
                     ".open(sonoraUrl, " + E + ".titleOf(target, playableTrack)); dismissMenu() } }\n\\2}\\1",
                     t, "menu (classic)")
            n += 1
        except LookupError as e:
            warnings.append(str(e))
        if n == 0:
            raise LookupError("no track menu here")
        landed[0] += n
        return t
    # LastWave 5.5 moved the two menu layouts into their own files.
    for name in ("TrackContextMenuSheet.kt", "TrackMenuRedesignedContent.kt", "TrackMenuClassicContent.kt"):
        if (src / "ui/common" / name).is_file():
            edit(src / "ui/common" / name, menus, required=False)
    if landed[0] == 0:
        sys.exit("apply.py: no track menu for Edit Tags")

    # 2f. Entry points (best effort; one must land).
    dialog = "com.lastwave.app.ui.sonora.SonoraSoundDialog"

    def settings(t):
        eq = t.find("onClick = { showEqSheet = true },")
        head = t.rfind("SettingsGroup(rowCount = ", 0, eq) if eq >= 0 else -1
        m = re.compile(r"SettingsGroup\(rowCount = (\d+)\)").match(t, head) if head >= 0 else None
        cases = list(re.finditer(r"\n([ \t]*)(\d+) -> ", t[head:eq])) if m else []
        if not cases:
            raise LookupError("anchor not found: LastWave Equalizer row")
        n, k0, ind = int(m.group(1)), int(cases[-1].group(2)), cases[-1].group(1)
        close = t.find("\n" + ind + ")\n", eq)  # end of the Equalizer card
        group_end = t.find("\n" + ind[:-4] + "}\n", close) if close >= 0 else -1
        if group_end < 0:
            raise LookupError("anchor not found: end of the Equalizer row")
        end = close + len(ind) + 3
        body = "\n" + t[end:group_end]
        for k in range(n - 1, k0, -1):  # renumber the rows under it
            body = body.replace(f"\n{ind}{k} -> ", f"\n{ind}{k + 1} -> ", 1)
        row = (f"{ind}{k0 + 1} -> SettingsActionCard(\n"
               f"{ind}    icon = com.lastwave.app.ui.sonora.SonoraIcons.Eq,\n"
               f"{ind}    iconContainer = MaterialTheme.colorScheme.primaryContainer,\n"
               f"{ind}    iconTint = MaterialTheme.colorScheme.onPrimaryContainer,\n"
               f"{ind}    title = \"Sonora\",\n"
               f"{ind}    subtitle = (if (sonoraSoundState.soundOn) \"Sound on \\u2022 \" else \"\") + \"Equalizer, reverb, duplicates, album art, Google Drive\",\n"
               f"{ind}    onClick = {{ showSonoraSound = true }},\n"
               f"{ind}    position = position,\n"
               f"{ind})\n")
        t = t[:head] + f"SettingsGroup(rowCount = {n + 1})" + t[head + len(m.group(0)):end] + row + body[1:] + t[group_end:]
        t = sub1(r"(\n([ \t]*)var showEqSheet by remember \{ mutableStateOf\(false\) \}\n)",
                 rf"\1\2var showSonoraSound by remember {{ mutableStateOf(false) }}\n"
                 rf"\2val sonoraSoundState by {PKG}.SonoraSound.get(LocalContext.current).state.collectAsState()\n", t, "showEqSheet state")
        t = sub1(r"(\n([ \t]*)if \(showEqSheet\) \{\n)",
                 rf"\n\2if (showSonoraSound) {{\n\2    {dialog}(onDismiss = {{ showSonoraSound = false }})\n\2}}\n\1", t, "EqualizerSheet call")
        if "import androidx.compose.runtime.collectAsState\n" not in t:
            t = sub1(r"(\nimport androidx\.compose\.runtime\.getValue\n)", r"\1import androidx.compose.runtime.collectAsState\n", t, "imports")
        return t
    def settings55(t):
        # LastWave 5.5: Settings has no Equalizer row any more (the EQ is in
        # Now Playing); the Sonora row goes first in the Audio rows.
        try:
            return settings(t)
        except LookupError:
            pass
        t = sub1(r"(\n([ \t]*)val audioRows = buildList<@Composable \(GroupPosition\) -> Unit> \{\n)",
                 "\n\\2var showSonoraSound by remember { mutableStateOf(false) }\n"
                 "\\2val sonoraSoundState by " + PKG + ".SonoraSound.get(LocalContext.current).state.collectAsState()\n"
                 "\\2if (showSonoraSound) " + dialog + "(onDismiss = { showSonoraSound = false })\\1"
                 "\\2    add { position ->\n"
                 "\\2        SettingsActionCard(\n"
                 "\\2            icon = com.lastwave.app.ui.sonora.SonoraIcons.Eq,\n"
                 "\\2            iconContainer = MaterialTheme.colorScheme.primaryContainer,\n"
                 "\\2            iconTint = MaterialTheme.colorScheme.onPrimaryContainer,\n"
                 "\\2            title = \"Sonora\",\n"
                 "\\2            subtitle = (if (sonoraSoundState.soundOn) \"Sound on • \" else \"\") + \"Equalizer, reverb, duplicates, album art, Google Drive\",\n"
                 "\\2            onClick = { showSonoraSound = true },\n"
                 "\\2            position = position,\n"
                 "\\2        )\n"
                 "\\2    }\n", t, "Audio rows")
        if "import androidx.compose.runtime.collectAsState\n" not in t:
            t = sub1(r"(\nimport androidx\.compose\.runtime\.getValue\n)", r"\1import androidx.compose.runtime.collectAsState\n", t, "imports")
        return t
    a = edit(src / "ui/settings/SettingsScreen.kt", settings55, required=False)

    def sheet(t):
        t = sub1(r"(\n([ \t]*)var isLocked by remember \{ mutableStateOf\(true\) \}\n)",
                 r"\1\2var showSonoraSound by remember { mutableStateOf(false) }\n", t, "sheet state")
        return sub1(r"(\n([ \t]*)val hapticsConfig by player\.hapticsController\.config\.collectAsStateWithLifecycle\(\)\n)",
                    "\n\\2// Sonora 1.9's sound, next to LastWave's own EQ.\n"
                    "\\2Button(\n"
                    "\\2    onClick = { showSonoraSound = true },\n"
                    "\\2    modifier = Modifier.fillMaxWidth(),\n"
                    "\\2    shape = RoundedCornerShape(14.dp),\n"
                    "\\2    colors = ButtonDefaults.buttonColors(\n"
                    "\\2        containerColor = MaterialTheme.colorScheme.secondaryContainer,\n"
                    "\\2        contentColor = MaterialTheme.colorScheme.onSecondaryContainer,\n"
                    "\\2    ),\n"
                    "\\2) {\n"
                    "\\2    Icon(imageVector = com.lastwave.app.ui.sonora.SonoraIcons.Eq, contentDescription = null, modifier = Modifier.size(18.dp))\n"
                    "\\2    Spacer(Modifier.width(8.dp))\n"
                    "\\2    Text(text = \"Sonora\", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)\n"
                    "\\2}\n"
                    "\\2val sonoraOnly by " + PKG + ".SonoraSound.only.collectAsStateWithLifecycle()\n"
                    "\\2if (sonoraOnly) Text(\n"
                    "\\2    text = \"Only Sonora's sound is playing: this equalizer and LastWave's effects are paused. Change it in Sonora \u2192 Output.\",\n"
                    "\\2    style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant,\n"
                    "\\2)\n"
                    f"\\2if (showSonoraSound) {{\n\\2    {dialog}(onDismiss = {{ showSonoraSound = false }})\n\\2}}\n"
                    "\\1", t, "haptics card")
    b = edit(src / "ui/player/AudioControlsSheet.kt", sheet, required=False)
    if not (a or b):
        sys.exit("apply.py: no entry point for Sonora Sound could be added")

    themes(app, src)

    # 3. Upstream's CI needs LastWave's secrets and would also block pushing this tree.
    shutil.rmtree(root / ".github/workflows", ignore_errors=True)
    readme = root / "README.md"
    if readme.exists():
        readme.write_bytes((HERE / "README-header.md").read_bytes() + readme.read_bytes())

    for w in warnings:
        print("warning:", w)
    print(f"{F['name']} applied (revision {rev}).")


if __name__ == "__main__":
    main(sys.argv[1], int(sys.argv[2]), sys.argv[3] if len(sys.argv) > 3 else "wave")
