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


def main(root, rev):
    root = Path(root)
    app = root / "app"
    src = app / "src/main/java/com/lastwave/app"

    # 1. Overlay.
    shutil.copytree(HERE / "overlay", root, dirs_exist_ok=True)

    # 2a. Identity: own package, own name, versions that track LastWave's.
    def gradle(t):
        t = sub1(r'(applicationId\s*=\s*if \(vivoOrigin\) "com\.tencent\.qqmusic" else )"com\.lastwave\.app"',
                 r'\1"com.sonora.wave"', t, "applicationId")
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
        edit(strings, lambda t: re.sub(r'(<string name="app_name">)[^<]*(</string>)', r"\1Sonora Wave\2", t), required=False)

    # 2b. Audio: Sonora's chain after LastWave's DSP + loudness, reset on flush.
    def sink(t):
        t = sub1(r"(\n([ \t]*)private val loudness: LoudnessStage\? = null,\n)",
                 rf"\1\2/** Sonora 1.9's sound (EQ, effects, output), after LastWave's DSP and loudness. */\n"
                 rf"\2private val sonoraSound: {PKG}.SonoraSoundStage? = null,\n", t, "sink constructor (loudness param)")
        t = sub1(r"(\n([ \t]*)loudness\?\.process\(([^\n]*)\)\n)", r"\1\2sonoraSound?.process(\3)\n", t, "loudness?.process(...)")
        t = sub1(r"(override fun flush\(\) \{\n)", r"\1        sonoraSound?.reset()\n", t, "flush()")
        return t
    edit(src / "playback/NativeProcessingAudioSink.kt", sink)
    edit(src / "playback/MusicPlayer.kt", lambda t: sub1(
        r"(\n([ \t]*)loudness = LoudnessStage\([^\n]*\),\n)",
        rf"\1\2sonoraSound = {PKG}.SonoraSoundStage({PKG}.SonoraSound.get(appContext)),\n", t, "loudness = LoudnessStage(...)"))
    edit(src / "LastWaveApplication.kt", lambda t: sub1(
        r"(override fun onCreate\(\) \{\n([ \t]*)super\.onCreate\(\)\n)",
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
            t = sub1(rf"({var} = p\.readSafely\(Keys\.{key}\) \?: )true", r"\1false", t, f"{var} default")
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

    # 2e1. Sonora's EQ hears the original audio, as in Sonora: LastWave's
    # Studio Master Clarity (on by default, shapes the sound before Sonora's
    # stage) is paused while Sonora sound is on.
    def clarity(t):
        t = sub1(r"(\n([ \t]*)fun setStudioMasterClarity\(enabled: Boolean\) \{\n[ \t]*if \(systemFlattened\) return\n[ \t]*withHandle\(Unit\) \{ nativeSetStudioMasterClarity\(it, enabled\) \}\n)",
                 "\n\\2fun setStudioMasterClarity(enabled: Boolean) {\n\\2    sonoraClarityWanted = enabled\n\\2    if (systemFlattened) return\n"
                 "\\2    withHandle(Unit) { nativeSetStudioMasterClarity(it, enabled && !com.lastwave.app.sonora.SonoraSound.soundOn.value) }\n", t, "clarity setter")
        t = sub1(r"(\n([ \t]*)init \{\n[ \t]*if \(isAvailable\) \{\n)",
                 "\n\\2/** LastWave's Studio Master Clarity choice (paused while Sonora sound is on). */\n"
                 "\\2@Volatile private var sonoraClarityWanted: Boolean? = null\n\\1"
                 "\\2        applicationScope.launch(Dispatchers.Default) {\n"
                 "\\2            com.lastwave.app.sonora.SonoraSound.soundOn.collect { sonoraClarityWanted?.let { w -> setStudioMasterClarity(w) } }\n"
                 "\\2        }\n", t, "clarity follows Sonora")
        return t
    edit(src / "playback/NativeAudioEngine.kt", clarity)

    # 2e2. Sonora's Edit Tags: host at the app root, "Edit Tags" in the track menus.
    edit(src / "MainActivity.kt", lambda t: sub1(
        r"(\n([ \t]*)com\.lastwave\.app\.ui\.update\.AppUpdateDialogHost\(\)\n)",
        r"\1\2com.lastwave.app.ui.sonora.SonoraTagEditing.Host()\n", t, "app root"))
    E = "com.lastwave.app.ui.sonora.SonoraTagEditing"
    def menus(t):
        n = 0
        try:
            t = sub1(r"(\n([ \t]*)if \(onRefreshArtwork != null\) add \{\n[ \t]*MenuActionRow\(Icons\.Outlined\.Refresh)",
                     "\n\\2" + E + ".editUrl(target, playableTrack)?.let { sonoraUrl -> add {\n\\2    MenuActionRow(" + E +
                     ".EditIcon, \"Edit Tags\", quiet = true, enabled = !dismissing) { " + E + ".open(sonoraUrl); dismissMenu() }\n\\2} }\\1",
                     t, "menu (new)")
            n += 1
        except LookupError as e:
            warnings.append(str(e))
        try:
            t = sub1(r"(\n([ \t]*)if \(onRefreshArtwork != null\) \{\n[ \t]*add \{ pos -> ClassicMenuActionRow\(Icons\.Outlined\.Refresh)",
                     "\n\\2" + E + ".editUrl(target, playableTrack)?.let { sonoraUrl ->\n\\2    add { pos -> ClassicMenuActionRow(" + E +
                     ".EditIcon, \"Edit Tags\", position = pos, enabled = !dismissing) { " + E + ".open(sonoraUrl); dismissMenu() } }\n\\2}\\1",
                     t, "menu (classic)")
            n += 1
        except LookupError as e:
            warnings.append(str(e))
        if n == 0:
            raise LookupError("no track menu for Edit Tags")
        return t
    edit(src / "ui/common/TrackContextMenuSheet.kt", menus)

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
               f"{ind}    icon = Icons.Filled.GraphicEq,\n"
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
    a = edit(src / "ui/settings/SettingsScreen.kt", settings, required=False)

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
                    "\\2    Icon(imageVector = Icons.Filled.GraphicEq, contentDescription = null, modifier = Modifier.size(18.dp))\n"
                    "\\2    Spacer(Modifier.width(8.dp))\n"
                    "\\2    Text(text = \"Sonora\", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)\n"
                    "\\2}\n"
                    f"\\2if (showSonoraSound) {{\n\\2    {dialog}(onDismiss = {{ showSonoraSound = false }})\n\\2}}\n"
                    "\\1", t, "haptics card")
    b = edit(src / "ui/player/AudioControlsSheet.kt", sheet, required=False)
    if not (a or b):
        sys.exit("apply.py: no entry point for Sonora Sound could be added")

    # 3. Upstream's CI needs LastWave's secrets and would also block pushing this tree.
    shutil.rmtree(root / ".github/workflows", ignore_errors=True)
    readme = root / "README.md"
    if readme.exists():
        readme.write_bytes((HERE / "README-header.md").read_bytes() + readme.read_bytes())

    for w in warnings:
        print("warning:", w)
    print(f"Sonora Wave applied (revision {rev}).")


if __name__ == "__main__":
    main(sys.argv[1], int(sys.argv[2]))
