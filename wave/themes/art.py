"""The themes' pictures, all drawn here from scratch. SPDX-License-Identifier: GPL-3.0-only"""
import numpy as np
from PIL import Image, ImageDraw, ImageFilter
from scipy.ndimage import gaussian_filter, gaussian_filter1d

W, H = 1080, 2400


def rgb(h):
    h = h.lstrip("#")
    return np.array([int(h[i:i + 2], 16) for i in (0, 2, 4)], float)


def save(a, path, quality=88):
    """Saves an array (or picture) as WebP; a little noise keeps gradients from banding."""
    if not isinstance(a, Image.Image):
        rng = np.random.default_rng(3)
        a = a + rng.normal(0, 1.1, a.shape[:2])[..., None] * (np.arange(a.shape[2]) < 3)
        a = Image.fromarray(np.clip(a, 0, 255).astype(np.uint8), "RGBA" if a.shape[2] == 4 else "RGB")
    path.parent.mkdir(parents=True, exist_ok=True)
    a.save(path, "WEBP", quality=quality, method=6)


def grid():
    y, x = np.mgrid[0:H, 0:W].astype(float)
    return x / W, y / H


def mix(a, b, t):
    return a + (b - a) * np.clip(t, 0, 1)[..., None]


def vertical(stops):
    """Colours down the page at the given heights."""
    _, y = grid()
    at = [s[0] for s in stops]
    cols = np.array([rgb(s[1]) for s in stops])
    return np.stack([np.interp(y, at, cols[:, c]) for c in range(3)], -1)


def ridge(seed, rough, smooth):
    """A mountain line across the page, 0 to 1."""
    rng = np.random.default_rng(seed)
    line = np.zeros(W * 2)
    for octave in range(1, 7):
        n = rng.normal(0, 1, 2 ** octave * 3)
        line += np.interp(np.linspace(0, len(n) - 1, W * 2), np.arange(len(n)), n) * rough ** octave
    line = gaussian_filter1d(line, smooth)[W // 2:W // 2 + W]
    return (line - line.min()) / (line.max() - line.min())


# --- Flat: a setting sun (the cover sits in it) over hills and a lake ---------------
def flat(path):
    s = 2
    im = Image.new("RGB", (W * s, H * s), "#FFD9BD")
    d = ImageDraw.Draw(im)
    for y, c in ((0, "#F7A38C"), (250, "#FAB89B"), (560, "#FCCBAC"), (900, "#FFD9BD")):
        d.rectangle([0, y * s, W * s, H * s], fill=c)
    cx, cy = 540, 740
    for r, c in ((455, "#FFE0C8"), (385, "#FFEBDA"), (325, "#F26B5B")):
        d.ellipse([(cx - r) * s, (cy - r) * s, (cx + r) * s, (cy + r) * s], fill=c)

    def cloud(x, y, k, c):
        for dx, dy, w in ((0, 0, 260), (60, -34, 150), (-40, 30, 170)):
            d.rounded_rectangle([(x + dx * k) * s, (y + dy * k) * s, (x + (dx + w) * k) * s, (y + (dy + 40) * k) * s], 20 * k * s, fill=c)
    cloud(60, 330, 1.0, "#FFF1E4"); cloud(760, 250, 1.15, "#FFE7D6"); cloud(820, 1010, 0.8, "#FFF1E4"); cloud(30, 960, 0.75, "#FFE7D6")
    for x, y, k in ((300, 250, 1.0), (380, 215, 0.7), (680, 200, 0.8)):  # birds
        d.line([((x - 26 * k) * s, (y - 12 * k) * s), (x * s, y * s), ((x + 26 * k) * s, (y - 12 * k) * s)], fill="#22305F", width=int(6 * k * s), joint="curve")

    def hill(points, c):
        d.polygon([(x * s, y * s) for x, y in points] + [(W * s, H * s), (0, H * s)], fill=c)
    hill([(0, 1230), (170, 1090), (330, 1215), (520, 1060), (700, 1210), (880, 1050), (1080, 1190)], "#D98A86")
    hill([(0, 1290), (230, 1160), (420, 1270), (640, 1150), (840, 1275), (1080, 1140)], "#8E6A86")
    d.polygon([(x * s, y * s) for x, y in ((230, 1160), (186, 1185), (222, 1196), (252, 1186), (290, 1194))], fill="#FFE7D6")
    d.polygon([(x * s, y * s) for x, y in ((640, 1150), (588, 1178), (630, 1192), (664, 1180), (704, 1190))], fill="#FFE7D6")
    d.ellipse([-420 * s, 1215 * s, 760 * s, 1900 * s], fill="#2F7F86")
    d.ellipse([420 * s, 1245 * s, 1600 * s, 1900 * s], fill="#27687A")
    for x, y, k in ((120, 1310, 1.0), (205, 1285, 1.3), (300, 1275, 0.9), (800, 1330, 1.2), (890, 1310, 0.95), (965, 1320, 1.25)):  # trees
        d.rectangle([(x - 5 * k) * s, (y - 10 * k) * s, (x + 5 * k) * s, (y + 26 * k) * s], fill="#1B274F")
        for i in range(3):
            w, t = (34 - i * 7) * k, y - (i * 26) * k
            d.polygon([((x - w) * s, t * s), ((x + w) * s, t * s), (x * s, (t - 52 * k) * s)], fill="#22305F")
    d.rectangle([0, 1385 * s, W * s, H * s], fill="#22305F")
    d.ellipse([-300 * s, 1320 * s, W * 1.28 * s, 1640 * s], fill="#22305F")
    save(im.resize((W, H), Image.LANCZOS), path, 90)


# --- Glass: soft coloured light for clear panels to sit on ---------------------------
def glass(path):
    x, y = grid()
    a = vertical([(0, "#5B2A86"), (0.45, "#8C3B80"), (1, "#24205E")])
    u = x + 0.10 * np.sin(y * 7 + 1) + 0.05 * np.sin(y * 15)  # bends the round lights into flowing ones
    v = y + 0.035 * np.sin(x * 6 + 2)
    for cx, cy, r, c, k in ((0.05, 0.06, 0.62, "#FF7EB6", 0.95), (1.05, 0.20, 0.60, "#6E7BFF", 0.95), (0.45, 0.40, 0.58, "#FF8E7A", 0.85),
                            (-0.05, 0.62, 0.55, "#3FA7FF", 0.9), (1.05, 0.74, 0.62, "#E64AA0", 0.9), (0.25, 1.0, 0.60, "#7C4DFF", 0.95)):
        dist = np.hypot(u - cx, (v - cy) * H / W)
        a = mix(a, rgb(c), k * np.exp(-(dist / r) ** 2 * 1.5))
    save(a * 0.86, path, 90)


# --- Aurora: curtains of light on near black, and two clouds that drift over it ------
def aurora(folder):
    x, y = grid()
    base = vertical([(0, "#0B0E16"), (0.5, "#0C0F15"), (1, "#0A0B10")])

    def band(a, centre, tilt, width, c, k, wave, phase):
        line = centre + tilt * (x - 0.5) + wave * np.sin(x * 5.2 + phase)
        d = (y - line) / width
        return mix(a, rgb(c), k * np.exp(-np.abs(d) ** 1.7) * (0.75 + 0.25 * np.sin(x * 9 + phase * 2)))
    a = base
    a = band(a, 0.10, -0.10, 0.105, "#2C6BFF", 0.85, 0.022, 0.4)
    a = band(a, 0.17, 0.12, 0.070, "#35D6D0", 0.62, 0.018, 2.1)
    a = band(a, 0.24, -0.16, 0.080, "#FF7A3D", 0.72, 0.024, 3.9)
    a = band(a, 0.31, 0.08, 0.085, "#7A4DFF", 0.45, 0.02, 1.2)
    a = band(a, 0.97, -0.10, 0.10, "#1F5BD8", 0.40, 0.02, 5.0)
    save(gaussian_filter(a, (26, 26, 0)), folder / "aurora.webp", 90)
    rng = np.random.default_rng(8)
    for name, spots in (("drift1", ((0.2, 0.18, 0.5, "#FF7A3D"), (0.85, 0.42, 0.42, "#2C6BFF"))), ("drift2", ((0.8, 0.12, 0.46, "#35D6D0"), (0.15, 0.48, 0.44, "#7A4DFF")))):
        sx, sy = 270, 600
        yy, xx = np.mgrid[0:sy, 0:sx].astype(float)
        out = np.zeros((sy, sx, 4))
        for cx, cy, r, c in spots:
            k = np.exp(-(np.hypot(xx / sx - cx, (yy / sy - cy) * sy / sx) / r) ** 2 * 2.2)
            alpha = k * 0.8
            total = out[..., 3] + alpha * (1 - out[..., 3])
            out[..., :3] = (out[..., :3] * out[..., 3:] + rgb(c) * (alpha * (1 - out[..., 3]))[..., None]) / np.maximum(total, 1e-4)[..., None]
            out[..., 3] = total
        out[..., 3] = np.clip(out[..., 3] * 255 + rng.normal(0, 0.8, (sy, sx)), 0, 255)
        Image.fromarray(np.clip(out, 0, 255).astype(np.uint8), "RGBA").save(folder / f"{name}.webp", "WEBP", quality=90, alpha_quality=90, method=6)


# --- Spatial: a lake between misty ridges at dusk ------------------------------------
def lake(path):
    x, y = grid()
    a = vertical([(0, "#3C4656"), (0.16, "#6C7282"), (0.30, "#B59C96"), (0.40, "#D9B7A0"), (0.48, "#B9A39B"), (1, "#3A4450")])
    sun = np.hypot(x - 0.68, (y - 0.395) * H / W)
    a = mix(a, rgb("#FFE3CC"), 0.75 * np.exp(-(sun / 0.30) ** 2))
    shore = 0.545
    layers = ((11, 0.60, 10, 0.395, 0.120, "#A79A9C", 0.030), (23, 0.58, 8, 0.440, 0.120, "#7F828B", 0.034), (5, 0.56, 6, 0.480, 0.105, "#5A636E", 0.036), (41, 0.54, 4, 0.515, 0.080, "#38424C", 0.02))
    for seed, rough, smooth, low, tall, c, fog in layers:
        top = low - ridge(seed, rough, smooth) * tall + 0.03
        edge = np.clip((y - top[None, :]) * H / 2.2, 0, 1)
        body = mix(np.broadcast_to(rgb(c), a.shape), rgb("#C9B3A8"), np.clip((y - (low - tall * 0.55)) / (tall * 1.1), 0, 1) ** 1.4 * 0.66)
        a = a * (1 - edge[..., None]) + body * edge[..., None]
        a = mix(a, rgb("#D8C1B3"), fog * 9 * np.exp(-((y - (low + 0.035)) / 0.022) ** 2))
    # The far shore's trees.
    rng = np.random.default_rng(4)
    trees = np.zeros(W)
    for cx in range(-10, W + 10, 7):
        h, w = rng.uniform(16, 64) * (0.55 + 0.45 * np.sin(cx / 170 + 1)), rng.uniform(5, 10)
        trees = np.maximum(trees, h * np.clip(1 - np.abs(np.arange(W) - cx) / w, 0, 1))
    top = shore - (trees + 9) / H
    edge = np.clip((y - top[None, :]) * H / 1.4, 0, 1)
    a = a * (1 - edge[..., None]) + rgb("#232C34") * edge[..., None]
    # The water mirrors all of it, stretched and rippled.
    s = int(shore * H)
    depth = np.arange(H - s)
    src = np.clip(s - 1 - (depth * 0.80).astype(int), 0, s - 1)
    water = a[src]
    for i in range(0, H - s):
        shift = int(round(np.sin(i / 6.5 + np.sin(i / 23.0) * 2) * min(7, i / 55)))
        if shift:
            water[i] = np.roll(water[i], shift, 0)
    water = gaussian_filter(water, (5, 2.2, 0))
    water = water * np.linspace(0.86, 0.42, H - s)[:, None, None] + rgb("#1C252E") * np.linspace(0.06, 0.52, H - s)[:, None, None]
    a[s:] = water
    a = mix(a, rgb("#DCC8BB"), 0.55 * np.exp(-((y - shore) / 0.012) ** 2))
    save(a * 0.90, path, 88)


# --- Skeuomorphism: brushed metal, a record's rim, a knob ----------------------------
def brushed(h, w, seed, base, strength):
    rng = np.random.default_rng(seed)
    n = gaussian_filter1d(rng.normal(0, 1, (h, w + 400)), 60, axis=1)[:, 200:200 + w]
    return base + (n / n.std())[..., None] * strength


def metal(path):
    x, y = grid()
    light = 0.80 + 0.26 * np.exp(-((x + y * 0.55 - 0.45) / 0.30) ** 2) + 0.14 * np.exp(-((x + y * 0.55 - 1.15) / 0.22) ** 2)
    a = brushed(H, W, 1, rgb("#4A4E53"), 3.2) * light[..., None]
    a *= (1 - 0.34 * np.clip(np.hypot(x - 0.5, (y - 0.5) * 1.1) * 1.35 - 0.35, 0, 1))[..., None]
    save(a, path, 80)


def polar(n, over=2):
    m = n * over
    yy, xx = np.mgrid[0:m, 0:m].astype(float)
    xx, yy = (xx + 0.5) / m * 2 - 1, (yy + 0.5) / m * 2 - 1
    return np.hypot(xx, yy), np.arctan2(yy, xx), m


def shrink(a, n):
    return Image.fromarray(np.clip(a, 0, 255).astype(np.uint8), "RGBA").resize((n, n), Image.LANCZOS)


def disc(path):
    """Laid over the round cover: grooves, a pressed rim and the spindle, all see-through."""
    r, t, m = polar(900)
    a = np.zeros((m, m, 4))
    groove = (r > 0.62) & (r < 0.985)
    shade = 18 + 10 * np.sin(r * 620) + 46 * np.exp(-(np.sin(t - 0.7) / 0.20) ** 2)
    a[groove, :3] = shade[groove, None]
    a[groove, 3] = 255
    rim = (r >= 0.60) & (r <= 0.62)
    a[rim] = (12, 12, 13, 255)
    edge = (r >= 0.985) & (r < 1.0)
    a[edge] = (70, 72, 75, 255)
    hole = r < 0.085
    a[hole, :3] = (150 + 70 * np.cos(t - 2.2))[hole, None]
    a[hole, 3] = 255
    a[(r < 0.085) & (r > 0.072)] = (40, 42, 45, 255)
    shine = (r < 0.60) & (r > 0.085)
    a[shine, :3] = 255
    a[shine, 3] = (34 * np.exp(-(np.sin(t - 0.7) / 0.16) ** 2))[shine]
    shrink(a, 900).save(path, "WEBP", quality=90, method=6)


def knob(path):
    """A turned metal knob; its mark points up, the player turns it."""
    r, t, m = polar(420)
    a = np.zeros((m, m, 4))
    cone = 150 + 62 * np.cos(2 * (t - 0.8)) + 20 * np.cos(4 * t + 1)
    rng = np.random.default_rng(2)
    rings = gaussian_filter1d(rng.normal(0, 1, 2000), 1.5)
    cone = cone + rings[np.clip((r * 1400).astype(int), 0, 1999)] * 6
    body = r < 0.97
    a[body, :3] = cone[body, None]
    a[body, 3] = 255
    side = (r >= 0.80) & (r < 0.97)
    knurl = 78 + 44 * np.cos(t - (-2.2)) + 26 * np.sign(np.sin(t * 60))
    a[side, :3] = knurl[side, None]
    lip = (r >= 0.775) & (r < 0.80)
    a[lip, :3] = (46 - 20 * np.cos(t + 2.2))[lip, None]
    yy, xx = np.mgrid[0:m, 0:m].astype(float)
    mark = (np.abs(xx - m / 2) < m * 0.014) & (yy > m * 0.135) & (yy < m * 0.27)
    a[mark] = (255, 122, 69, 255)
    shrink(a, 420).save(path, "WEBP", quality=92, method=6)


# --- Retro OS: a pixel sky, blocky clouds and meadows --------------------------------
def pixels(path):
    w, h = 180, 400
    rng = np.random.default_rng(12)
    sky = [rgb(c) for c in ("#2F7BE8", "#4A93F0", "#67A9F5", "#86BEF8", "#A6D2FB", "#C4E3FD")]
    a = np.zeros((h, w, 3))
    for yy in range(h):
        f = min(yy / 268 * 5, 4.999)
        i, part = int(f), f - int(f)
        for xx in range(w):
            bayer = ((xx & 1) * 2 + (yy & 1) * 3) % 4 / 4 + 0.125  # dithered bands, as on a 256-colour screen
            a[yy, xx] = sky[i + (1 if part > bayer else 0)]
    for cx, cy, k in ((36, 64, 1.0), (128, 104, 1.35), (64, 168, 0.9), (150, 212, 0.75), (20, 232, 0.6)):
        for part, c in ((3, "#DCEBFB"), (0, "#FFFFFF")):
            for dx, dy, rw, rh in ((0, 0, 30, 7), (-9, 3, 16, 6), (8, -5, 14, 7), (-3, -8, 11, 7), (16, 3, 14, 6)):
                x0, y0 = int(cx + dx * k), int(cy + dy * k) + part
                a[max(0, y0 - int(rh * k)):y0 + int(rh * k), max(0, x0 - int(rw * k / 2)):x0 + int(rw * k / 2)] = rgb(c)
    xs = np.arange(w)
    for base, amp, ph, c1, c2 in ((272, 11, 0.6, "#6FBF5B", "#64B251"), (296, 13, 2.6, "#4FA548", "#47983F"), (330, 9, 4.4, "#3A8A3C", "#327D36")):
        top = (base + amp * np.sin(xs / 34 + ph) + amp * 0.4 * np.sin(xs / 13 + ph)).astype(int)
        for xx in range(w):
            a[top[xx]:, xx] = rgb(c1)
            a[top[xx]:top[xx] + 2, xx] = rgb(c1) * 1.12
        speck = rng.random((h, w)) < 0.07
        ys, xx2 = np.nonzero(speck)
        keep = ys > top[xx2] + 3
        a[ys[keep], xx2[keep]] = rgb(c2)
    for _ in range(26):  # flowers
        fx, fy = rng.integers(4, w - 4), rng.integers(342, 396)
        a[fy, fx] = rgb("#FFFFFF"); a[fy - 1, fx] = a[fy + 1, fx] = a[fy, fx - 1] = a[fy, fx + 1] = rgb(rng.choice(["#FF8FB8", "#FFFFFF", "#9EC8FF"]))
    Image.fromarray(np.clip(a, 0, 255).astype(np.uint8)).resize((W, H), Image.NEAREST).save(path, "WEBP", lossless=True, method=6)
