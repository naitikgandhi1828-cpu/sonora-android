#!/usr/bin/env python3
"""Builds Sonora's 14 themes into overlay/.../assets/sonora_skins/.

    python3 wave/themes/make.py <folder with the Google Fonts below>

Each theme is a LastWave skin (docs: Clash-Projects/LastWaveNative-Plugins,
docs/skins.md) plus a `sonora` part with the surface looks that skins lack, read
by ui/sonora/SonoraLooks.kt. Colours stay solid, because the app lays its own
transparency over them; only looks are see-through. A look's shadows are [x, y, blur, spread,
colour] in dp. Pictures are drawn by art.py; fonts are OFL, from Google Fonts.
"""
import json
import shutil
import sys
from pathlib import Path

from fontTools import subset
from fontTools.ttLib import TTFont
from fontTools.varLib.instancer import instantiateVariableFont

import art

HERE = Path(__file__).resolve().parent
OUT = HERE.parent / "overlay/app/src/main/assets/sonora_skins"
FONTS = Path(sys.argv[1]) if len(sys.argv) > 1 else HERE / "fonts"
THEMES = []


def font(theme, source, name, **axes):
    """A font at one weight, with its licence beside it; returns its path in the theme."""
    folder = OUT / theme / "fonts"
    folder.mkdir(parents=True, exist_ok=True)
    f = TTFont(FONTS / f"{source}.ttf")
    if "fvar" in f:
        f = instantiateVariableFont(f, {a.axisTag: axes.get(a.axisTag, a.defaultValue) for a in f["fvar"].axes})
    options = subset.Options(layout_features=["*"], name_IDs=["*"], notdef_outline=True, glyph_names=False, hinting=False)
    s = subset.Subsetter(options)
    s.populate(unicodes=[*range(0x20, 0x250), *range(0x2B0, 0x300), *range(0x300, 0x370), *range(0x2000, 0x2070), *range(0x20A0, 0x20C0), 0x2122, 0x2190, 0x2191, 0x2192, 0x2193, 0x2212])
    s.subset(f)
    f.save(folder / name)
    shutil.copy(FONTS / f"OFL-{source}.txt", folder / f"OFL-{source}.txt")
    return f"fonts/{name}"


# --- Parts of a player ----------------------------------------------------------------

def text(t, size, color=None, font=None, bold=False, align="start", fill=True, **k):
    e = dict(type="text", text=t, textSize=size, align=align, **k)
    if fill: e["width"] = 1
    if color: e["color"] = color
    if font: e["font"] = font
    if bold: e["bold"] = True
    return e


def button(action, size=48, look="plain", color=None, corner=None, **k):
    """`plain` is no look at all: it only makes the button give under the finger."""
    e = dict(type="button", action=action, size=size, look=look, **k)
    if color: e["color"] = color
    if corner is not None: e["corner"] = corner
    return e


def box(kind, children, **k):
    return dict(type=kind, children=children, **k)


def row(*children, **k): return box("row", list(children), **{"width": 1, "arrange": "between", **k})
def column(*children, **k): return box("column", list(children), **k)
def stack(*children, **k): return box("stack", list(children), **k)
def spacer(weight=1): return dict(type="spacer", weight=weight)


def seek(style="line", thickness=6, color=None, track=None, **k):
    e = dict(type="progress", style=style, seek=True, thickness=thickness, width=1, **k)
    if color: e["color"] = color
    if track: e["track"] = track
    return e


def times(color, size=12, font=None):
    return row(text("{time}", size, color, font, fill=False), text("-{left}", size, color, font, fill=False))


def quality(color, size=11, font=None, look=None, fill=None, line=None, corner=8, pad=6, token="{quality}"):
    """The quality badge, which opens the signal path."""
    inner = dict(padding=pad, corner=corner)
    if look: inner["look"] = look
    if fill: inner["color"] = fill
    if line: inner.update(borderWidth=1, borderColor=line)
    return stack(stack(text(token, size, color, font, fill=False, align="center"), **inner), minHeight=40, action="quality", when="quality", look="plain")


def best(size=44, **k): return button("best_part", size, when="bestpart", **k)


def extras(size=44, color=None, look="plain", names=("lyrics", "speed", "queue"), **k):
    return row(*[button(n, size, look, color) for n in names], **{"arrange": "evenly", **k})


def theme(id, name, about, colors, sonora, player, font=None, corner=1.0, square=False, nav=None, mini=None, panel=None, background=None, pages=None, **more):
    """Puts a theme together. [panel] is what sheets, menus and dialogs are made of."""
    skin = {
        "format": 1, "id": f"sonora-{id}", "name": name, "author": "Sonora", "version": "1.0", "description": about, "preview": "preview.webp",
        "theme": {"colors": colors, "cornerScale": corner, "glass": False, "coverTint": False, **({"corners": "square"} if square else {}), **({"font": font} if font else {}), **more.pop("extra", {})},
        "sonora": sonora,
        "player": player,
        "navBar": nav or {}, "miniPlayer": mini or {},
        "sheet": {"dim": 0.45, "corner": 28 * corner if not square else 0, **(panel or {})},
        "menu": {"corner": 16 * corner if not square else 0, **(panel or {})},
        "dialog": {"corner": 26 * corner if not square else 0, **(panel or {})},
        **more,
    }
    for part in ("sheet", "menu", "dialog"):
        skin[part]["corner"] = min(48, skin[part]["corner"])
    if background: skin["appBackground"] = background
    if pages: skin["pages"] = pages
    folder = OUT / skin["id"]
    folder.mkdir(parents=True, exist_ok=True)
    (folder / "skin.json").write_text(json.dumps(skin, indent=1, ensure_ascii=False) + "\n")
    THEMES.append(dict(id=skin["id"], name=name, about=about))


def at(id): return OUT / f"sonora-{id}"


# --- 01 Flat: solid colour and simple shapes, no shadow anywhere ------------------------
def flat():
    navy, cream, coral, sky = "#22305F", "#FFF4E8", "#E4573D", "#FFB9A6"
    art.flat(at("flat") / "img/scene.webp")
    f = font("sonora-flat", "outfit", "outfit.ttf", wght=500)
    b = font("sonora-flat", "outfit", "outfit-bold.ttf", wght=700)
    theme(
        "flat", "Flat", "Solid colours, simple shapes",
        dict(background=cream, surface=cream, container="#FFE4CF", ink=navy, muted="#5E6489", accent=coral, onAccent="#FFFFFF", line="#F0C4A6", error="#B3261E"),
        dict(
            gap=6, separate=True,
            header=dict(fill=navy, ink=cream), icon=dict(fill="#FFC9B3", ink=navy), badge=dict(fill="#FFC9B3", corner=23),
            button=dict(fill=coral, sink=0), tonal=dict(fill="#2F7F86", ink="#FFFFFF"), chip=dict(fill="#FFE4CF", corner=18), **{"chip-on": dict(fill=navy, ink=cream, corner=18)},
            go=dict(fill=coral),
        ),
        dict(
            background=dict(type="image", image="img/scene.webp", color=navy), foreground=cream, accent=sky, artwork=dict(shape="circle", size=0.56),
            elements=[
                row(button("collapse"), button("menu"), x=0.5, y=0.035, width=0.94),
                dict(type="artwork", x=0.5, y=0.283, width=0.545, maxWidth=420),
                column(
                    row(column(text("{title}", 25, font=b), text("{artist}", 16, "#C5CCE8"), gap=2, weight=1, align="start"), button("like"), gap=8),
                    column(seek("knob", 6, sky, "#46548A"), times("#C5CCE8"), width=1),
                    row(button("shuffle"), button("previous", 60), button("play", 80, "go", "#FFFFFF"), button("next", 60), button("repeat")),
                    row(button("lyrics"), button("speed"), best(), quality("#22305F", fill=sky, corner=12, pad=7), button("queue"), arrange="between"),
                    x=0.5, y=0.775, width=0.88, gap=8,
                ),
            ],
        ),
        font=f, corner=0.9,
        nav=dict(margin=0, height=64, corner=0, background=navy, ink="#A9B3D9", active=navy, indicator="pill", indicatorColor=sky, labels="never", iconSize=26),
        mini=dict(background="#2F7F86", foreground="#FFFFFF", corner=18, height=64, artworkShape="circle"),
        panel=dict(surface="#FFEBDA", ink=navy, accent=coral),
    )


# --- 02 Material: paper on paper, lifted by real shadows --------------------------------
def material():
    teal, white, ink, orange = "#00796B", "#FFFFFF", "#1D2329", "#FF6D3F"
    lift = [[0, 1, 3, 0, "#33000000"], [0, 3, 8, 0, "#1F000000"]]
    high = [[0, 2, 4, 0, "#40000000"], [0, 8, 18, 0, "#33000000"]]
    theme(
        "material", "Material", "White paper, lifted by shadow",
        dict(background="#F3F6F7", surface=white, container=white, ink=ink, muted="#5A646C", accent=teal, onAccent=white, line="#DCE3E6", error="#C62828"),
        dict(
            gap=8, separate=True,
            card=dict(shadows=lift), cover=dict(shadows=lift), chips=dict(shadows=lift),
            header=dict(fill=teal, ink=white, shadows=[[0, 2, 6, 0, "#40000000"], [0, 4, 12, 0, "#26000000"]]),
            icon=dict(fill=white, ink=teal, shadows=lift), badge=dict(fill="#D6EDEA", corner=23),
            button=dict(fill=teal, shadows=lift, corner=10), tonal=dict(fill=white, ink=teal, shadows=lift, corner=10),
            chip=dict(fill=white, shadows=lift, corner=18), **{"chip-on": dict(fill=teal, ink=white, shadows=lift, corner=18)},
            nav=dict(fill=white, shadows=[[0, -1, 8, 0, "#33000000"]]), mini=dict(fill=white, shadows=high),
            paper=dict(fill=white, shadows=high), fab=dict(fill=orange, shadows=high, icon=0.5), lift=dict(fill=white, shadows=lift, icon=0.5),
        ),
        dict(
            background=dict(type="color", color="#F3F6F7"), foreground=ink, accent=teal, artwork=dict(shape="rounded", corner=10, size=0.72),
            elements=[
                dict(type="box", x=0.5, y=0.14, width=1.4, height=0.56, color=teal),
                column(
                    row(button("collapse", color=white), text("Now playing", 18, white, fill=False, bold=True), spacer(), button("like", color=white), button("menu", color=white), gap=4, arrange="start"),
                    spacer(0.5),
                    stack(dict(type="artwork", width=0.76, maxWidth=440), look="paper", corner=14, padding=10, shrink=True),
                    spacer(0.5),
                    column(text("{title}", 24, ink, bold=True, align="center"), text("{artist}", 16, "#5A646C", align="center"), width=1, gap=3),
                    column(seek("knob", 4, teal, "#C5D8D6"), times("#5A646C"), width=1),
                    row(button("shuffle"), button("previous", 56, "lift", teal), button("play", 76, "fab", white), button("next", 56, "lift", teal), button("repeat")),
                    stack(row(button("lyrics", 44), button("speed", 44), best(), quality(teal, line="#9CCBC6"), button("queue", 44), arrange="between"), look="lifted", corner=14, padding=4, width=1, color=white),
                    x=0.5, y=0.5, width=0.9, height=0.97, gap=10,
                ),
            ],
        ),
        corner=0.6,
        nav=dict(margin=0, height=72, corner=0, background=white, ink="#6A747B", active=teal, indicator="line", labels="always"),
        mini=dict(background=white, foreground=ink, corner=12, height=64, margin=10),
        panel=dict(surface=white, ink=ink, accent=teal),
    )


# --- 03 Neumorphism: everything pressed out of, or into, one soft surface ----------------
def neu():
    base, ink, blue, mute = "#E6EBF3", "#39435C", "#4D6BFE", "#616D88"
    fill = ["#EDF1F8", "#DFE5EE"]
    out = [[-5, -5, 11, 0, "#FFFFFFFF"], [6, 6, 13, 0, "#8C97A6C4"]]
    near = [[-3, -3, 7, 0, "#FFFFFFFF"], [4, 4, 9, 0, "#8C97A6C4"]]
    dent = [[3, 3, 6, 0, "#8097A6C4"], [-3, -3, 6, 0, "#FFFFFFFF"]]
    raised, pressed = dict(fill=fill, angle=45, shadows=near), dict(fill="#E0E6EF", inner=dent)
    theme(
        "neu", "Neumorphism", "Soft shapes pressed from one sheet",
        dict(background=base, surface=base, container=base, ink=ink, muted=mute, accent=blue, onAccent="#FFFFFF", line="#CFD7E4", error="#C4314B"),
        dict(
            gap=16, separate=True,
            card=dict(fill=fill, angle=45, shadows=out), cover=dict(shadows=near), chips=pressed, header=dict(fill=base),
            icon={**raised, "ink": ink}, badge={**pressed, "corner": 23}, button={**raised, "ink": blue}, tonal={**raised, "ink": ink}, chip={**raised, "corner": 18},
            **{"button-down": pressed, "tonal-down": pressed, "icon-down": pressed, "chip-on": {**pressed, "ink": blue, "corner": 18}},
            nav=dict(fill=fill, angle=45, shadows=out), mini=dict(fill=fill, angle=45, shadows=out),
            raised=dict(fill=fill, angle=45, shadows=near, icon=0.5), disc=dict(fill=["#F2F5FA", "#DAE1EC"], angle=45, shadows=[[-9, -9, 20, 0, "#FFFFFFFF"], [10, 10, 22, 0, "#8C97A6C4"]]),
            well=pressed, accent=dict(fill=["#7B93FF", "#3F5CF2"], angle=45, shadows=[[-5, -5, 11, 0, "#FFFFFFFF"], [6, 6, 14, 0, "#994D6BFE"]], inner=[[1, 1, 2, 0, "#66FFFFFF"]], icon=0.48),
        ),
        dict(
            background=dict(type="color", color=base), foreground=ink, accent=blue, artwork=dict(shape="circle", size=0.6),
            elements=[column(
                row(button("collapse", 48, "raised"), text("Now playing", 14, mute, fill=False), button("menu", 48, "raised")),
                spacer(),
                stack(
                    stack(dict(type="artwork", width=0.60, maxWidth=330), look="disc", corner=200, padding=26),
                    dict(type="progress", style="ring", seek=True, thickness=7, color=blue, track="#CBD4E3", width=0.68, maxWidth=362),
                    shrink=True,
                ),
                spacer(),
                column(text("{title}", 24, ink, align="center", bold=True), text("{artist}", 16, mute, align="center"), text("{time}  /  {duration}", 13, mute, align="center"), width=1, gap=4),
                spacer(0.6),
                row(button("shuffle", 48, "raised"), button("previous", 58, "raised"), button("play", 80, "accent", "#FFFFFF"), button("next", 58, "raised"), button("repeat", 48, "raised")),
                spacer(0.6),
                stack(row(button("like", 44), button("lyrics", 44), button("speed", 44), best(), button("queue", 44), arrange="evenly"), look="well", corner=26, padding=4, width=1),
                quality(mute, line="#C3CCDB", corner=10),
                x=0.5, y=0.5, width=0.86, height=0.97, gap=10,
            )],
        ),
        corner=1.1,
        nav=dict(margin=22, height=62, corner=31, background=base, ink=mute, active=blue, indicator="dot", labels="never"),
        mini=dict(background=base, foreground=ink, corner=28, height=64, margin=16, artworkShape="circle"),
        panel=dict(surface=base, ink=ink, accent=blue),
    )


# --- 04 Glassmorphism: clear panes with lit edges over coloured light --------------------
def glass():
    art.glass(at("glass") / "img/light.webp")
    line, pane = ["#B3FFFFFF", "#1FFFFFFF"], ["#4DFFFFFF", "#1FFFFFFF"]
    under = [[0, 10, 24, 0, "#40180828"]]
    card = dict(fill=pane, angle=45, border=1, line=line, lineAngle=45)
    bar = dict(fill=["#EB8A4C96", "#EB5B3A8C"], angle=45, border=1, line=line, lineAngle=45, shadows=under)
    white, soft = "#FFFFFF", "#D9FFFFFF"
    theme(
        "glass", "Glassmorphism", "Clear panes over coloured light",
        dict(background="#4B2C72", surface="#55347E", container="#6F4692", ink=white, muted="#DCD0EA", accent="#FFE3F1", onAccent="#5A1E5E", line="#66FFFFFF", error="#FFC2CB"),
        dict(
            gap=10, separate=True,
            card={**card, "shadows": under, "hollow": True}, chips=card, header={**bar, "fill": ["#EB7C4590", "#EB94508F"], "angle": 90}, nav=bar, mini=bar,
            icon={**card, "ink": white}, badge={**card, "corner": 15}, button=dict(fill=["#FFFFFFFF", "#D9FFE3F1"], ink="#5A1E5E", shadows=under), tonal={**card, "ink": white},
            chip={**card, "corner": 18}, **{"chip-on": dict(fill="#F2FFFFFF", ink="#5A1E5E", corner=18)},
            pane={**card, "shadows": [[0, 18, 40, 0, "#4D180828"]], "hollow": True}, round={**card, "icon": 0.5}, go=dict(fill=["#FFFFFFFF", "#E6FFE3F1"], shadows=under, icon=0.5),
        ),
        dict(
            background=dict(type="image", image="img/light.webp", color="#4B2C72"), foreground=white, accent="#FFC4E1", artwork=dict(shape="rounded", corner=22, size=0.76),
            elements=[column(
                row(button("collapse", 48, "round"), button("menu", 48, "round")),
                column(
                    dict(type="artwork", width=0.78, maxWidth=460, shrink=True),
                    row(column(text("{title}", 23, white, bold=True), text("{artist}", 16, soft), weight=1, gap=2, align="start"), button("like"), gap=8),
                    column(seek("knob", 5, white, "#59FFFFFF"), times(soft), width=1),
                    row(button("shuffle"), button("previous", 56, "round"), button("play", 76, "go", "#5A1E5E"), button("next", 56, "round"), button("repeat")),
                    look="pane", corner=34, padding=20, gap=10, width=1, weight=1, arrange="center",
                ),
                stack(row(button("lyrics", 44), button("speed", 44), best(), quality(white, line="#80FFFFFF", corner=12), button("queue", 44)), look="pane", corner=28, padding=6, width=1),
                x=0.5, y=0.5, width=0.91, height=0.97, gap=14,
            )],
        ),
        nav=dict(margin=18, height=62, corner=31, background="#EB6B3C8A", ink="#D9FFFFFF", active=white, indicator="pill", indicatorColor="#40FFFFFF", labels="never"),
        mini=dict(background="#EB6B3C8A", foreground=white, corner=22, height=64, margin=12),
        panel=dict(surface="#5E3A88", ink=white, accent="#FFE3F1", borderWidth=1, borderColor="#4DFFFFFF"),
        background=dict(type="image", image="img/light.webp", color="#4B2C72"),
    )


# --- 05 Claymorphism: puffy, rounded, as if moulded by hand ------------------------------
def clay():
    ink, mute, orange, blue = "#39335F", "#6A6490", "#EC6437", "#6C88F5"
    f = font("sonora-clay", "fredoka", "fredoka.ttf", wght=500, wdth=100)
    puff = [[0, -5, 9, 0, "#4DA89FD8"], [0, 4, 7, 0, "#FFFFFFFF"]]
    drop = [[0, 9, 18, -2, "#59A096D2"]]
    white = dict(fill=["#FFFFFF", "#F8F5FF"], shadows=drop, inner=puff)
    def ball(top, low, shade): return dict(fill=[top, low], shadows=[[0, 8, 16, -3, shade]], inner=[[0, -5, 8, 0, "#40201050"], [0, 4, 7, 0, "#8CFFFFFF"]])
    hot, cool = ball("#FF9A70", orange, "#80EC6437"), ball("#9FB3FF", blue, "#806C88F5")
    theme(
        "clay", "Claymorphism", "Puffy, soft and playful",
        dict(background="#F1EDFB", surface="#F7F4FF", container="#FFFFFF", ink=ink, muted=mute, accent=orange, onAccent="#FFFFFF", line="#DCD5F2", error="#C93A5B"),
        dict(
            gap=14, separate=True,
            card=white, cover=dict(shadows=drop), chips=white, header=dict(fill="#F1EDFB"), icon={**white, "ink": ink}, badge=dict(fill=["#E6ECFF", "#CCD7FF"], inner=[[0, -3, 5, 0, "#4D6C88F5"], [0, 2, 4, 0, "#FFFFFFFF"]], corner=18),
            button={**hot, "ink": "#FFFFFF", "sink": 2}, tonal={**cool, "ink": "#FFFFFF", "sink": 2}, chip={**white, "corner": 18}, **{"chip-on": {**hot, "ink": "#FFFFFF", "corner": 18}},
            nav=white, mini=cool, frame=white, go={**hot, "icon": 0.5}, side={**cool, "icon": 0.5}, small={**white, "icon": 0.52}, pill=white,
        ),
        dict(
            background=dict(type="gradient", colors=["#E4DCFF", "#FBE9EA", "#FFE6DA"], angle=20), foreground=ink, accent=orange, artwork=dict(shape="rounded", corner=34, size=0.7),
            elements=[column(
                row(button("collapse", 48, "small"), button("like", 48, "small"), button("menu", 48, "small")),
                spacer(0.6),
                stack(dict(type="artwork", width=0.70, maxWidth=420), look="frame", corner=46, padding=14, shrink=True),
                spacer(0.6),
                column(text("{title}", 27, ink, align="center"), text("{artist}", 17, mute, align="center"), width=1, gap=2),
                column(seek("knob", 14, orange, "#FFFFFF"), times(mute, 13), width=1),
                row(button("shuffle", 48, "small"), button("previous", 62, "side", "#FFFFFF"), button("play", 86, "go", "#FFFFFF"), button("next", 62, "side", "#FFFFFF"), button("repeat", 48, "small"), width=1),
                spacer(0.4),
                stack(row(button("lyrics", 44), button("speed", 44), best(), quality(mute, line="#CFC7EA", corner=12), button("queue", 44)), look="pill", corner=30, padding=7, width=1),
                x=0.5, y=0.5, width=0.88, height=0.97, gap=10,
            )],
        ),
        font=f, corner=1.35,
        nav=dict(margin=18, height=66, corner=33, background="#FFFFFF", ink="#8C86B0", active=orange, indicator="pill", indicatorColor="#FFE0D3", labels="never", iconSize=27),
        mini=dict(background=blue, foreground="#FFFFFF", corner=28, height=66, margin=14, artworkShape="circle"),
        panel=dict(surface="#FBF9FF", ink=ink, accent=orange),
    )


# --- 06 Skeuomorphism: a hi-fi you could touch --------------------------------------------
def skeuo():
    folder = at("skeuo") / "img"
    folder.mkdir(parents=True, exist_ok=True)
    art.metal(folder / "metal.webp"); art.disc(folder / "disc.webp"); art.knob(folder / "knob.webp")
    lcd = font("sonora-skeuo", "sharetech", "lcd.ttf")
    ink, mute, glow, lit = "#EFEDE8", "#B2B5B8", "#FF7A45", "#8CF5DC"
    plate = dict(fill=["#5A5E63", "#3C4044", "#303336"], border=1, line="#0E0F10", inner=[[0, 1.5, 1, 0, "#80FFFFFF"]], shadows=[[0, 3, 6, 0, "#99000000"]])
    hole = dict(fill=["#17191B", "#232629"], border=1, line="#0B0C0D", inner=[[0, 3, 5, 0, "#CC000000"]], shadows=[[0, 1, 0, 0, "#40FFFFFF"]])
    lamp = dict(fill=["#FF9C6E", "#E0531D", "#B93F0C"], border=1, line="#3A1405", gloss="#66FFFFFF", inner=[[0, 1, 1, 0, "#99FFFFFF"]], shadows=[[0, 3, 6, 0, "#99000000"]])
    key = dict(fill=["#8A8E93", "#5C6065", "#43474B"], border=1.5, line="#0E0F10", inner=[[0, 1.5, 1, 0, "#B3FFFFFF"], [0, -2, 2, 0, "#66000000"]], shadows=[[0, 4, 7, 0, "#B3000000"]], sink=1)
    down = {**key, "fill": ["#3E4145", "#55595E"], "inner": [[0, 3, 5, 0, "#B3000000"]], "shadows": []}
    screen = dict(fill=["#0C2622", "#123A33"], border=2, line="#08090A", inner=[[0, 4, 9, 0, "#CC000000"]], gloss="#1FFFFFFF", shadows=[[0, 1.5, 0, 0, "#59FFFFFF"]])
    bolt = lambda x, y: dict(type="vector", path="M12 2 A10 10 0 1 0 12 22 A10 10 0 1 0 12 2 Z M5 10.6 L19 10.6 L19 13.4 L5 13.4 Z", x=x, y=y, width=0.036, color="#99121314", rotation=int((x * 7 + y * 13) * 40) % 180)
    theme(
        "skeuo", "Skeuomorphism", "Metal, lamps and a turning record",
        dict(background="#33373A", surface="#35393C", container="#3F4347", ink=ink, muted=mute, accent=glow, onAccent="#1C0B04", line="#0E0F10", error="#FF8A80"),
        dict(
            gap=8, separate=True,
            card=plate, cover=dict(shadows=[[0, 2, 5, 0, "#99000000"]]), chips=hole, header={**plate, "shadows": [[0, 4, 10, 0, "#99000000"]]}, icon={**key, "ink": "#FFFFFF"}, badge={**hole, "corner": 12},
            button={**lamp, "ink": "#FFFFFF", "corner": 12, "sink": 1}, tonal={**key, "ink": "#FFFFFF", "corner": 12}, chip={**key, "ink": "#FFFFFF", "corner": 12},
            **{"tonal-down": down, "icon-down": down, "chip-on": {**lamp, "ink": "#FFFFFF", "corner": 12}},
            nav={**plate, "shadows": [[0, -3, 10, 0, "#99000000"]]}, mini={**screen, "fill": ["#15191B", "#0B0E0F"]},
            key=key, lamp={**lamp, "icon": 0.52}, screen=screen, well=hole, deck=dict(fill=["#1B1D1F", "#2C2F32"], border=2, line="#0B0C0D", inner=[[0, 5, 10, 0, "#CC000000"]], shadows=[[0, 1.5, 0, 0, "#59FFFFFF"]]),
        ),
        dict(
            background=dict(type="image", image="img/metal.webp", color="#33373A"), foreground=ink, accent=glow,
            artwork=dict(shape="circle", size=0.5, spin=True, spinSeconds=12),
            visualizer=dict(style="bars", height=34, color="#B38CF5DC", thickness=0.6),
            animations=dict(turn=dict(clock="progress", keyframes=[dict(rotate=-140), dict(rotate=140)], easing="linear")),
            elements=[
                bolt(0.035, 0.018), bolt(0.965, 0.018), bolt(0.035, 0.985), bolt(0.965, 0.985),
                column(
                    row(button("collapse", 48, "key"), text("S O N O R A", 13, "#CFD2D4", fill=False, spacing=0.1), button("menu", 48, "key")),
                    column(
                        text("{title}", 21, lit, lcd), text("{artist}", 15, "#B38CF5DC", lcd),
                        dict(type="visualizer", width=1),
                        row(text("{time}", 15, lit, lcd, fill=False), text("-{left}", 15, lit, lcd, fill=False)),
                        look="screen", corner=10, padding=14, gap=3, width=1,
                    ),
                    stack(
                        stack(
                            dict(type="artwork", width=0.60, maxWidth=330),
                            look="deck", corner=200, padding=8,
                        ),
                        shrink=True, width=1,
                    ),
                    seek("knob", 7, glow, "#141617"),
                    row(button("previous", 60, "key", "#FFFFFF", 12), button("play", 78, "lamp", "#FFFFFF", 14), button("next", 60, "key", "#FFFFFF", 12),
                        stack(dict(type="image", image="img/knob.webp", width=0.20, animate="turn"), look="well", corner=60, padding=4), gap=8),
                    row(button("shuffle", 46), button("like", 46), button("lyrics", 46), button("speed", 46), best(46), button("queue", 46), button("repeat", 46), arrange="between", look="well", corner=12, padding=2),
                    quality(lit, 12, lcd, look="screen", corner=6, pad=7),
                    x=0.5, y=0.5, width=0.90, height=0.97, gap=12, arrange="between",
                ),
            ],
        ),
        corner=0.6,
        nav=dict(margin=0, height=66, corner=0, background="#3C4044", ink=mute, active=glow, indicator="glow", labels="selected"),
        mini=dict(background="#101314", foreground=lit, corner=10, height=64, margin=10, artworkShape="square"),
        panel=dict(surface="#3A3E42", ink=ink, accent=glow, borderWidth=1, borderColor="#0E0F10"),
        background=dict(type="image", image="img/metal.webp", color="#33373A"),
    )


# --- 07 Brutalist: raw blocks, hard edges, loud type -----------------------------------------
def brutal():
    black, bone, grey, orange, olive, brown = "#0B0B0A", "#F1EFEA", "#BDB9AF", "#FF5A1F", "#7C8548", "#8A5A3C"
    f = font("sonora-brutal", "archivo", "archivo.ttf", wght=600, wdth=100)
    big = font("sonora-brutal", "archivoblack", "black.ttf")
    def cell(*c, fill=grey, **k): return stack(*c, color=fill, **k)
    def tile(action, fill, ink=black, size=48, weight=1, **k): return cell(button(action, size, color=ink), fill=fill, weight=weight, height=k.pop("height", 0.075), **k)
    theme(
        "brutal", "Brutalist", "Raw blocks and loud type",
        dict(background=black, surface="#151412", container="#211F1C", ink=bone, muted="#B5B0A6", accent=orange, onAccent=black, line="#55504A", error="#FF8A7A"),
        dict(
            gap=3, separate=True,
            header=dict(fill=orange, ink=black), icon=dict(fill=bone, ink=black, corner=0), badge=dict(fill=olive, corner=0),
            button=dict(fill=orange, ink=black, corner=0), tonal=dict(fill=bone, ink=black, corner=0), chip=dict(fill="#211F1C", corner=0), **{"chip-on": dict(fill=orange, ink=black, corner=0), "button-down": dict(fill=bone), "tonal-down": dict(fill=orange)},
            chips=dict(fill=brown),
        ),
        dict(
            background=dict(type="color", color=black), foreground=bone, accent="#E8400E", artwork=dict(shape="square", size=1),
            elements=[column(
                row(tile("collapse", orange, height=0.085), cell(text("{index}", 46, black, big, fill=False), fill=grey, weight=2, height=0.085), cell(text("OF {count}", 15, bone, fill=False), fill=brown, weight=1.3, height=0.085), tile("menu", bone, height=0.085), gap=4),
                dict(type="artwork", width=1, maxWidth=560, shrink=True),
                column(text("{title}", 31, black, big), text("{artist}", 17, black), color=olive, padding=14, width=1, align="start"),
                stack(dict(type="progress", style="fill", seek=True, thickness=44, color=orange, track="#3A3732", width=1),
                      row(text("  {time}", 17, black, big, fill=False), text("-{left}  ", 17, bone, big, fill=False), width=1), width=1),
                row(tile("previous", grey, size=64, height=0.115), tile("play", orange, size=84, weight=1.7, height=0.115), tile("next", brown, bone, size=64, height=0.115), gap=4),
                row(tile("shuffle", bone), tile("like", "#211F1C", bone), tile("lyrics", grey), tile("speed", olive), tile("queue", bone), tile("repeat", grey), gap=4),
                row(quality(bone, 12, line=bone, corner=0), best(40, color=bone), arrange="between"),
                x=0.5, y=0.5, width=0.96, height=0.98, gap=4, arrange="center",
            )],
        ),
        font=f, square=True,
        nav=dict(margin=0, height=60, corner=0, background=grey, ink="#4A463F", active=black, indicator="line", indicatorColor=orange, labels="always"),
        mini=dict(background=brown, foreground=bone, corner=0, height=64, margin=0, artworkShape="square"),
        panel=dict(surface="#1B1917", ink=bone, accent=orange, borderWidth=2, borderColor=bone),
    )


# --- 08 Bento: a tray of tiles -------------------------------------------------------------
def bento():
    bg, tile, ink, mute, teal, orange, white = "#0D0F12", "#1B1E24", "#F3F4F6", "#9CA3AE", "#2EC4B6", "#FF8552", "#F3F5F7"
    b = font("sonora-bento", "jakarta", "jakarta-bold.ttf", wght=700)
    f = font("sonora-bento", "jakarta", "jakarta.ttf", wght=500)
    flat = dict(border=1, line="#1AFFFFFF")
    def cell(*c, fill=tile, pad=0, **k): return stack(*c, color=fill, corner=24, padding=pad, **k)
    def key(action, fill=tile, ink=ink, size=48, weight=1, h=0.085, **k): return cell(button(action, size, color=ink), fill=fill, weight=weight, **({"height": h} if h else {}), **k)
    def card(title, note, fill, ink, go, room, size=22): return dict(type="card", background=fill, color=ink, go=go, corner=26, padding=18, gap=2, blocks=[
        dict(type="space", height=room), dict(type="heading", text=title, size=size, color=ink), dict(type="text", text=note, size=13, color=ink)])
    home = dict(id="home", replace="home", title="Sonora", blocks=[
        dict(type="row", gap=10, blocks=[
            {**card("Liked songs", "Your favourites", teal, "#06201D", "liked", 96, 26), "weight": 1.25},
            dict(type="column", gap=10, weight=1, blocks=[card("Downloads", "Offline", orange, "#2A0F03", "downloads", 1, 18), card("On this phone", "Local files", tile, ink, "local", 1, 18)]),
        ]),
        dict(type="space", height=2),
        dict(type="row", gap=10, blocks=[card("Search", "Songs, albums", white, "#15181D", "search", 26, 18), card("Stats", "Your listening", tile, ink, "stats", 26, 18), card("Discover", "Something new", tile, ink, "discover", 26, 18)]),
        dict(type="card", background=tile, corner=26, padding=14, gap=6, blocks=[dict(type="songs", text="Played lately", source="recent", layout="row", limit=12, height=104, corner=16)]),
        dict(type="card", background=tile, corner=26, padding=14, gap=6, blocks=[dict(type="songs", text="On repeat", source="top", layout="list", limit=4, corner=12)]),
        dict(type="speeddial"), dict(type="feed"),
    ])
    theme(
        "bento", "Bento Grid", "Tiles of every size",
        dict(background=bg, surface="#14171B", container=tile, ink=ink, muted=mute, accent=teal, onAccent="#06201D", line="#2B3038", error="#FF8A80"),
        dict(
            gap=10, separate=True, card=flat, chips=flat, header=dict(fill=bg), icon=dict(fill=tile, ink=ink), badge=dict(fill="#2A2F37", corner=16),
            button=dict(fill=teal, ink="#06201D", corner=16), tonal=dict(fill="#2A2F37", ink=ink, corner=16), chip=dict(fill=tile, corner=14), **{"chip-on": dict(fill=white, ink="#15181D", corner=14)},
            nav=flat, mini=flat,
        ),
        dict(
            background=dict(type="color", color=bg), foreground=ink, accent=teal, artwork=dict(shape="rounded", corner=24, size=1),
            elements=[column(
                row(
                    dict(type="artwork", width=1, shrink=True),
                    column(key("collapse", h=None), key("like", orange, "#2A0F03", weight=1.5, h=None), key("menu", h=None), key("best_part", h=None, when="bestpart"), weight=1, gap=8, height=0.35),
                    gap=8, height=0.35, shrink=True,
                ),
                cell(column(text("{title}", 24, "#15181D", b), text("{artist}", 15, "#525A65"), width=1, gap=2, align="start"), fill=white, pad=15, width=1),
                cell(column(
                    seek("line", 10, "#06201D", "#5906201D"),
                    row(text("{time}", 14, "#06201D", b, fill=False), quality("#06201D", 11, line="#8006201D", corner=10), text("-{left}", 14, "#06201D", b, fill=False)), width=1), fill=teal, pad=8, width=1),
                row(key("previous", size=60, h=0.13), key("play", orange, "#2A0F03", 84, 1.5, 0.13), key("next", size=60, h=0.13), gap=8),
                row(
                    column(row(key("shuffle", h=0.07), key("repeat", h=0.07), gap=8), row(key("lyrics", h=0.07), key("speed", h=0.07), gap=8), weight=1, gap=8),
                    cell(column(text("Up next", 12, mute), text("{nexttitle}", 16, ink, b), text("{nextartist}", 13, mute), width=1, gap=2, align="start"), pad=15, weight=1, height=0.15, action="queue", look="plain"),
                    gap=8,
                ),
                x=0.5, y=0.5, width=0.94, height=0.98, gap=8, arrange="center",
            )],
        ),
        font=f, corner=1.15,
        nav=dict(margin=14, height=64, corner=26, background=tile, ink=mute, active="#06201D", indicator="pill", indicatorColor=teal, labels="never"),
        mini=dict(background=tile, foreground=ink, corner=24, height=64, margin=14),
        panel=dict(surface="#191C21", ink=ink, accent=teal), pages=[home],
    )


# --- 09 Dark mode: a quiet dashboard, near black -----------------------------------------------
def dark():
    bg, card, ink, mute, blue = "#090B0E", "#13161B", "#E8EAED", "#8F97A1", "#7AA2FF"
    edge = dict(border=1, line="#1FFFFFFF")
    def fact(label, value): return column(text(label, 11, mute), text(value, 14, ink, bold=True), look="card", color=card, corner=14, padding=12, gap=3, weight=1, align="start")
    theme(
        "dark", "Dark Mode", "Near black, calm and clear",
        dict(background=bg, surface="#0E1115", container=card, ink=ink, muted=mute, accent=blue, onAccent="#081230", line="#262B33", error="#FF8A80"),
        dict(
            gap=8, separate=True, card=edge, chips=edge, header=dict(fill=bg), icon=dict(fill=card, ink=ink, **edge), badge=dict(fill="#1B2130", corner=12),
            button=dict(fill=blue, ink="#081230", corner=12), tonal=dict(fill="#1B1F26", ink=ink, corner=12, **edge), chip=dict(fill=card, corner=10, **edge), **{"chip-on": dict(fill="#22304F", ink="#C6D6FF", corner=10)},
            nav=dict(fill="#0D1014", **edge), mini=dict(fill="#171B21", **edge), go=dict(fill=ink, icon=0.5),
        ),
        dict(
            background=dict(type="color", color=bg), foreground=ink, accent=blue, artwork=dict(shape="rounded", corner=14, size=1),
            elements=[column(
                row(button("collapse"), text("{source}", 13, mute, fill=False), button("menu")),
                spacer(0.4),
                dict(type="artwork", width=0.88, maxWidth=480, shrink=True),
                spacer(0.4),
                row(column(text("{title}", 23, ink, bold=True), text("{artist}", 16, mute), weight=1, gap=3, align="start"), button("like"), gap=8),
                column(seek("line", 4, blue, "#262B33"), times(mute), width=1),
                row(button("shuffle"), button("previous", 60), button("play", 72, "go", bg), button("next", 60), button("repeat")),
                spacer(0.3),
                row(fact("Bit rate", "{bitrate} kbps"), fact("Sample rate", "{samplerate} kHz"), fact("Left in queue", "{queueleft}"), gap=8),
                row(button("lyrics", 44), button("speed", 44), best(), quality(mute, line="#2F353E"), button("queue", 44)),
                x=0.5, y=0.5, width=0.9, height=0.97, gap=8,
            )],
        ),
        corner=0.75,
        nav=dict(margin=0, height=62, corner=0, background="#0D1014", ink=mute, active=blue, indicator="pill", indicatorColor="#1F7AA2FF", labels="selected"),
        mini=dict(background="#171B21", foreground=ink, corner=14, height=62, margin=10),
        panel=dict(surface="#14181D", ink=ink, accent=blue, borderWidth=1, borderColor="#262B33"),
    )


# --- 10 Minimal mono: one colour, much room -------------------------------------------------------
def mono():
    bg, paper, ink, mute = "#E8E8E6", "#F5F5F3", "#141414", "#666663"
    f = font("sonora-mono", "manrope", "manrope.ttf", wght=500)
    thin = font("sonora-mono", "manrope", "manrope-thin.ttf", wght=200)
    (at("mono") / "fx").mkdir(parents=True, exist_ok=True)
    (at("mono") / "fx/grey.agsl").write_text(
        "// Covers in black and white.\nuniform shader content;\nuniform float2 resolution;\n\nhalf4 main(float2 p) {\n"
        "    if (p.x < 0.0 || p.y < 0.0 || p.x > resolution.x || p.y > resolution.y) return half4(0.0);\n"
        "    half4 c = content.eval(p);\n    half g = dot(c.rgb, half3(0.299, 0.587, 0.114));\n    return half4(half3(g), c.a);\n}\n")
    soft = [[0, 8, 20, -3, "#24000000"], [0, 1, 3, 0, "#14000000"]]
    sheet = dict(fill=["#FAFAF8", "#F0F0EE"], shadows=soft)
    theme(
        "mono", "Minimal Mono", "One colour and a lot of room",
        dict(background=bg, surface=paper, container=paper, ink=ink, muted=mute, accent=ink, onAccent="#FFFFFF", line="#CFCFCC", error="#8A1C1C"),
        dict(
            gap=12, separate=True, card=sheet, chips=dict(fill="#DEDEDB"), header=dict(fill=bg), icon={**sheet, "ink": ink}, badge=dict(fill="#E4E4E1", corner=23),
            button=dict(fill=ink, ink="#FFFFFF"), tonal={**sheet, "ink": ink}, chip=dict(fill="#DEDEDB", corner=18), **{"chip-on": dict(fill=ink, ink="#FFFFFF", corner=18)},
            nav=dict(fill=ink, shadows=soft), mini=sheet, widget=dict(fill=["#FBFBF9", "#EEEEEC"], shadows=[[0, 20, 44, -6, "#33000000"], [0, 2, 5, 0, "#14000000"]]), go=dict(fill=ink, icon=0.46),
        ),
        dict(
            background=dict(type="color", color=bg), foreground=ink, accent=ink, artwork=dict(shape="rounded", corner=16, size=0.5),
            elements=[column(
                row(button("collapse"), button("menu")),
                spacer(),
                text("{time}", 84, ink, thin, align="center"),
                text("of {duration}", 15, mute, align="center"),
                spacer(),
                column(
                    row(dict(type="artwork", width=0.24, maxWidth=120), column(text("{title}", 20, ink, bold=True), text("{artist}", 15, mute), weight=1, gap=3, align="start"), button("like"), gap=14),
                    seek("line", 3, ink, "#D2D2CF"),
                    row(button("shuffle"), button("previous", 56), button("play", 68, "go", "#FFFFFF"), button("next", 56), button("repeat")),
                    look="widget", corner=32, padding=20, gap=8, width=1,
                ),
                spacer(0.7),
                row(button("lyrics"), button("speed"), best(), quality(mute, line="#C4C4C1"), button("queue")),
                x=0.5, y=0.5, width=0.88, height=0.97, gap=6,
            )],
        ),
        font=f, corner=1.0, extra=dict(coverShader=dict(file="fx/grey.agsl")),
        nav=dict(margin=64, height=56, corner=28, background=ink, ink="#8F8F8C", active="#FFFFFF", indicator="none", labels="never"),
        mini=dict(background=paper, foreground=ink, corner=24, height=62, margin=14),
        panel=dict(surface=paper, ink=ink, accent=ink),
    )


# --- 11 Retro OS: windows, bevels and a taskbar -----------------------------------------------------
def retro():
    (at("retro") / "img").mkdir(parents=True, exist_ok=True)
    art.pixels(at("retro") / "img/desk.webp")
    f = font("sonora-retro", "pixelify", "pixel.ttf", wght=500)
    lcd = font("sonora-retro", "vt323", "terminal.ttf")
    face, ink, blue, mute = "#DDE1EA", "#10162A", "#2456D6", "#434B62"
    title = ["#5A9BFA", "#2A62DD", "#1F4FC4"]
    up = dict(fill=face, bevel=2, bevelLight="#FFFFFF", bevelDark="#7D869C", border=1, line="#2A3146")
    sunk = dict(fill="#FFFFFF", bevel=2, bevelLight="#7D869C", bevelDark="#FFFFFF")
    down = dict(fill="#CDD3DF", bevel=2, bevelLight="#7D869C", bevelDark="#FFFFFF", border=1, line="#2A3146")
    def key(action, size=48, **k): return button(action, size, "key", ink, **k)
    theme(
        "retro", "Retro OS", "Windows, bevels and a taskbar",
        dict(background="#BBD6F7", surface=face, container=face, ink=ink, muted=mute, accent=blue, onAccent="#FFFFFF", line="#7D869C", error="#B01030"),
        dict(
            gap=6, separate=True, card=up, chips=up, cover=dict(shadows=[[0, 0, 0, 1, "#2A3146"]]), header=dict(fill=title, ink="#FFFFFF", bevel=2, bevelLight="#8FBCFF", bevelDark="#163A96"),
            icon={**up, "ink": ink, "corner": 0}, badge={**sunk, "corner": 0}, button={**up, "ink": ink, "corner": 0}, tonal={**up, "ink": ink, "corner": 0}, chip={**up, "corner": 0},
            **{"button-down": down, "tonal-down": down, "icon-down": down, "chip-on": {**down, "ink": blue, "corner": 0}},
            nav=dict(fill=title, bevel=2, bevelLight="#8FBCFF", bevelDark="#163A96"), mini=up, window={**up, "shadows": [[5, 5, 0, 0, "#40000000"]]}, key={**up, "icon": 0.56}, bar=dict(fill=title, angle=90), sunk=sunk,
            glass=dict(fill="#07130E", bevel=2, bevelLight="#7D869C", bevelDark="#FFFFFF"), close=dict(fill=["#F27A5E", "#D23B22"], bevel=1.5, bevelLight="#FFC2B3", bevelDark="#7E1D0E", icon=0.6, corner=0),
        ),
        dict(
            background=dict(type="image", image="img/desk.webp", color="#67A9F5"), foreground=ink, accent=blue, artwork=dict(shape="square", size=0.7),
            visualizer=dict(style="bars", height=44, color="#4BE38A", thickness=0.7),
            elements=[column(
                column(
                    row(dict(type="vector", shape="square", color="#FFFFFF", width=0.035), text("{title} - Sonora", 17, "#FFFFFF", weight=1), button("collapse", 48, "close", "#FFFFFF", 0), look="bar", padding=3, gap=8, width=1, arrange="start"),
                    row(text("File", 15, ink, fill=False, action="menu", look="plain"), text("Lyrics", 15, ink, fill=False, action="lyrics", look="plain"), text("Sound", 15, ink, fill=False, action="speed", look="plain"), text("Queue", 15, ink, fill=False, action="queue", look="plain"), arrange="start", gap=20, padding=10, width=1),
                    stack(dict(type="artwork", width=0.70, maxWidth=400), look="sunk", padding=5, shrink=True),
                    row(
                        column(text("{time}", 38, "#4BE38A", lcd), text("{artist}", 18, "#4BE38A", lcd), weight=1, align="start"),
                        dict(type="visualizer", width=0.36), look="glass", padding=12, width=0.84, gap=8,
                    ),
                    stack(seek("segments", 16, "#2FA84F", "#FFFFFF", steps=22), width=0.84),
                    row(key("previous"), button("play", 64, "key", blue), key("next"), key("shuffle"), key("repeat"), key("like"), arrange="center", gap=4, width=0.96),
                    row(quality(ink, 13, look="sunk", corner=0, pad=7), best(40, color=ink), text("{index} of {count}", 14, mute, fill=False), width=0.84),
                    look="window", padding=3, gap=8, width=1, color=face,
                ),
                x=0.5, y=0.49, width=0.92, height=0.96, arrange="center",
            )],
        ),
        font=f, square=True,
        nav=dict(margin=0, height=58, corner=0, background=blue, ink="#CFE0FF", active="#FFFFFF", indicator="pill", indicatorColor="#3FA34D", labels="always"),
        mini=dict(background=face, foreground=ink, corner=0, height=62, margin=6, artworkShape="square"),
        panel=dict(surface=face, ink=ink, accent=blue, borderWidth=2, borderColor="#2A3146"),
        background=dict(type="image", image="img/desk.webp", color="#67A9F5"),
    )


# --- 12 Neubrutalism: thick lines, hard shadows, big serif -----------------------------------------------
def neubrutal():
    cream, ink, cobalt, pink, mint = "#FFF4E1", "#111111", "#2440FF", "#FF8FB8", "#9FE8CB"
    f = font("sonora-neubrutal", "spacegrotesk", "grotesk.ttf", wght=600)
    serif = font("sonora-neubrutal", "abril", "serif.ttf")
    line = dict(border=2.5, line=ink)
    def hard(n): return [[n, n, 0, 0, ink]]
    theme(
        "neubrutal", "Neubrutalism", "Thick lines and hard shadows",
        dict(background=cream, surface=cream, container="#FFFFFF", ink=ink, muted="#4D493F", accent=cobalt, onAccent="#FFFFFF", line=ink, error="#C4142F"),
        dict(
            gap=14, separate=True, card=dict(shadows=hard(5), **line), cover=dict(shadows=[[4, 4, 0, 0, ink], [0, 0, 0, 2, ink]]), chips=dict(**line), header=dict(fill=pink, ink=ink, **line),
            icon=dict(fill=cream, ink=ink, **line), badge=dict(fill=mint, corner=12, **line), button=dict(fill=cobalt, ink="#FFFFFF", corner=10, shadows=hard(4), sink=4, **line),
            tonal=dict(fill=mint, ink=ink, corner=10, shadows=hard(4), sink=4, **line), chip=dict(fill="#FFFFFF", corner=10, shadows=hard(2), **line),
            **{"button-down": dict(fill=cobalt, **line), "tonal-down": dict(fill=mint, **line), "chip-on": dict(fill=pink, ink=ink, corner=10, shadows=hard(2), **line)},
            nav=dict(shadows=hard(5), **line), mini=dict(shadows=hard(5), **line), frame=dict(shadows=hard(8), border=3, line=ink, all=True), go=dict(fill=cobalt, shadows=hard(5), border=3, line=ink, icon=0.5),
            side=dict(fill="#FFFFFF", shadows=hard(4), icon=0.52, **line), strip=dict(shadows=hard(5), **line),
        ),
        dict(
            background=dict(type="color", color=cream), foreground=ink, accent=cobalt, artwork=dict(shape="square", size=0.78),
            elements=[
                dict(type="box", x=0.5, y=0.13, width=1.4, height=0.50, color=cobalt), dict(type="box", x=0.5, y=0.3805, width=1.4, height=0.004, color=ink),
                column(
                    row(button("collapse", 48, "side", ink, 12), button("like", 48, "side", "#E0265F", 12), button("menu", 48, "side", ink, 12)),
                    spacer(0.5),
                    stack(dict(type="artwork", width=0.74, maxWidth=440), look="frame", padding=3, shrink=True, rotation=-2),
                    spacer(0.7),
                    column(text("{title}", 36, ink, serif), text("{artist}", 18, ink), width=1, gap=2, align="start"),
                    column(seek("knob", 12, cobalt, "#FFFFFF"), times(ink, 14), width=1),
                    row(button("shuffle", 48), button("previous", 60, "side", ink, 14), button("play", 80, "go", "#FFFFFF", 18), button("next", 60, "side", ink, 14), button("repeat", 48)),
                    spacer(0.3),
                    stack(row(button("lyrics", 44, color=ink), button("speed", 44, color=ink), best(color=ink), quality(ink, 12, line=ink, corner=8), button("queue", 44, color=ink)), look="strip", color=pink, corner=14, padding=5, width=1),
                    x=0.5, y=0.495, width=0.88, height=0.96, gap=10,
                ),
            ],
        ),
        font=f, corner=0.55,
        nav=dict(margin=18, height=62, corner=14, background="#FFFFFF", ink=ink, active="#FFFFFF", indicator="pill", indicatorColor=cobalt, labels="never"),
        mini=dict(background=mint, foreground=ink, corner=12, height=64, margin=14, artworkShape="square"),
        panel=dict(surface="#FFFFFF", ink=ink, accent=cobalt, borderWidth=3, borderColor=ink),
    )


# --- 13 Aurora: northern light behind dark glass ----------------------------------------------------------
def aurora():
    (at("aurora") / "img").mkdir(parents=True, exist_ok=True)
    art.aurora(at("aurora") / "img")
    f = font("sonora-aurora", "sora", "sora.ttf", wght=400)
    b = font("sonora-aurora", "sora", "sora-bold.ttf", wght=600)
    white, mute = "#F5F7FB", "#B4BCCB"
    rim = ["#99FF9A62", "#665A8CFF", "#9945DCD4"]
    pane = dict(fill=["#2EFFFFFF", "#14FFFFFF"], border=1, line=["#40FFFFFF", "#0DFFFFFF"])
    bar = dict(fill=["#F0161C2B", "#F00F131C"], border=1, line=rim, lineAngle=90)
    theme(
        "aurora", "Aurora", "Northern light on a dark sky",
        dict(background="#0B0E16", surface="#121722", container="#1D2636", ink=white, muted=mute, accent="#7FD6FF", onAccent="#04202E", line="#40FFFFFF", error="#FF9C9C"),
        dict(
            gap=10, separate=True, card=pane, chips=pane, header=dict(fill=["#F01A3E86", "#F0155E74", "#F06A3A55"], angle=90), nav=bar, mini=bar, icon={**pane, "ink": white}, badge={**pane, "corner": 15},
            button=dict(fill=["#5FA8FF", "#48DCD0"], angle=90, ink="#04202E"), tonal={**pane, "ink": white}, chip={**pane, "corner": 18}, **{"chip-on": dict(fill=white, ink="#0B0E16", corner=18)},
            pane={**pane, "line": rim, "lineAngle": 90}, go=dict(fill=white, icon=0.48, shadows=[[0, 0, 26, 2, "#807FD6FF"]]), round={**pane, "icon": 0.5},
        ),
        dict(
            background=dict(color="#0B0E16", layers=[
                dict(type="image", image="img/aurora.webp"),
                dict(type="image", image="img/drift1.webp", opacity=0.55, animation=dict(type="drift", seconds=38, amount=0.9)),
                dict(type="image", image="img/drift2.webp", opacity=0.50, animation=dict(type="drift", seconds=53, amount=0.9)),
            ]),
            foreground=white, accent="#7FD6FF", artwork=dict(shape="rounded", corner=28, size=0.8),
            elements=[column(
                row(button("collapse"), text("{clock}", 14, mute, fill=False), button("menu")),
                spacer(0.5),
                dict(type="artwork", width=0.80, maxWidth=460, shrink=True),
                spacer(0.5),
                column(
                    row(column(text("{title}", 24, white, b), text("{artist}", 15, mute), weight=1, gap=4, align="start"), button("like"), gap=8),
                    column(seek("line", 5, "#7FD6FF", "#33FFFFFF"), times(mute), width=1),
                    row(button("shuffle"), button("previous", 58, "round"), button("play", 78, "go", "#0B0E16"), button("next", 58, "round"), button("repeat")),
                    look="pane", corner=32, padding=20, gap=8, width=1,
                ),
                row(button("lyrics"), button("speed"), best(), quality(mute, line="#40FFFFFF", corner=12), button("queue"), width=0.94),
                x=0.5, y=0.5, width=0.91, height=0.97, gap=12,
            )],
        ),
        font=f, corner=1.1,
        nav=dict(margin=18, height=62, corner=31, background="#F0121722", ink=mute, active=white, indicator="glow", indicatorColor="#7FD6FF", labels="never"),
        mini=dict(background="#F0121722", foreground=white, corner=24, height=64, margin=14),
        panel=dict(surface="#151B28", ink=white, accent="#7FD6FF", borderWidth=1, borderColor="#33FFFFFF"),
        background=dict(type="image", image="img/aurora.webp", color="#0B0E16"),
    )


# --- 14 Spatial: panels that float in front of a place -------------------------------------------------------
def spatial():
    art.lake(at("spatial") / "img/lake.webp")
    white, mute = "#FFFFFF", "#DDE2E6"
    f = font("sonora-spatial", "manrope", "manrope.ttf", wght=600)
    edge = ["#8CFFFFFF", "#1AFFFFFF", "#40FFFFFF"]
    pane = dict(fill=["#B33A444E", "#A62A333C"], border=1, line=edge, lineAngle=30, shadows=[[0, 14, 30, -4, "#73000000"]], hollow=True)
    bar = dict(fill=["#F04A545E", "#F0353F49"], border=1, line=edge, lineAngle=30, shadows=[[0, 12, 26, -2, "#80000000"]])
    well = dict(fill="#33000000", inner=[[0, 1, 3, 0, "#66000000"]])
    theme(
        "spatial", "Spatial UI", "Panels floating in a landscape",
        dict(background="#3A444D", surface="#414B55", container="#4A5560", ink=white, muted=mute, accent=white, onAccent="#1B232B", line="#59FFFFFF", error="#FFC0B8"),
        dict(
            gap=12, separate=True, card=pane, chips=well, header={**bar, "fill": ["#F0454F5A", "#F03A444E"]}, nav=bar, mini=bar, icon=dict(fill="#33FFFFFF", ink=white, border=1, line=edge, lineAngle=30), badge=dict(fill="#2EFFFFFF", corner=23),
            button=dict(fill=white, ink="#1B232B", shadows=[[0, 6, 14, 0, "#59000000"]]), tonal=dict(fill="#33FFFFFF", ink=white), chip=dict(fill="#33FFFFFF", corner=18), **{"chip-on": dict(fill=white, ink="#1B232B", corner=18)},
            window={**pane, "fill": ["#99434D57", "#992B343D"], "shadows": [[0, 34, 60, -8, "#8C000000"], [0, 4, 10, 0, "#40000000"]]}, ornament={**pane, "fill": ["#CC4A545E", "#CC3A444D"]}, go=dict(fill=white, icon=0.48, shadows=[[0, 8, 18, 0, "#59000000"]]), round=dict(fill="#29FFFFFF", icon=0.5), grab=dict(fill="#E6FFFFFF"),
        ),
        dict(
            background=dict(type="image", image="img/lake.webp", color="#3A444D"), foreground=white, accent="#FFD2BD", artwork=dict(shape="rounded", corner=24, size=0.74),
            elements=[column(
                row(button("menu", 48, "ornament"), button("like", 48, "ornament")),
                spacer(0.5),
                column(
                    dict(type="artwork", width=0.74, maxWidth=420, shrink=True),
                    column(text("{title}", 23, white, align="center"), text("{artist}", 15, mute, align="center"), width=1, gap=2),
                    column(seek("line", 7, white, "#4D000000"), times(mute), width=1),
                    row(button("shuffle"), button("previous", 54, "round"), button("play", 72, "go", "#1B232B"), button("next", 54, "round"), button("repeat")),
                    look="window", corner=42, padding=18, gap=6, width=1,
                ),
                stack(stack(look="grab", corner=3, minWidth=120, maxWidth=120, minHeight=5, maxHeight=5, color="#E6FFFFFF"), minHeight=40, minWidth=180, action="collapse", look="plain"),
                spacer(0.5),
                row(button("lyrics"), button("speed"), best(), button("queue"), look="ornament", corner=30, padding=6, width=0.66, arrange="evenly"),
                quality(white, fill="#8C2A333C", corner=14, pad=8),
                x=0.5, y=0.5, width=0.90, height=0.97, gap=10,
            )],
        ),
        font=f, corner=1.25,
        nav=dict(margin=56, height=60, corner=30, background="#F03F4953", ink=mute, active="#1B232B", indicator="pill", indicatorColor=white, labels="never"),
        mini=dict(background="#F03F4953", foreground=white, corner=30, height=62, margin=18, artworkShape="circle"),
        panel=dict(surface="#434D57", ink=white, accent=white, borderWidth=1, borderColor="#59FFFFFF"),
        background=dict(type="image", image="img/lake.webp", color="#3A444D"),
    )


if __name__ == "__main__":
    previews = {p.parent.name: p.read_bytes() for p in OUT.glob("*/preview.webp")}  # made from screenshots; kept
    shutil.rmtree(OUT, ignore_errors=True)
    for make in (flat, material, neu, glass, clay, skeuo, brutal, bento, dark, mono, retro, neubrutal, aurora, spatial):
        make()
    for name, data in previews.items():
        if (OUT / name).is_dir(): (OUT / name / "preview.webp").write_bytes(data)
    (OUT / "index.json").write_text(json.dumps(THEMES, indent=1, ensure_ascii=False) + "\n")
    print(len(THEMES), "themes,", sum(f.stat().st_size for f in OUT.rglob("*") if f.is_file()) // 1024, "KB")
