"""A made-up song and covers for the screenshots, all generated here."""
import json, sys, wave
from pathlib import Path
import numpy as np
from PIL import Image, ImageFilter

out = Path(sys.argv[1]); out.mkdir(parents=True, exist_ok=True)
sr, sec = 32000, 214
t = np.arange(sr * sec) / sr
chords = [(220.0, 261.63, 329.63), (174.61, 220.0, 261.63), (196.0, 246.94, 293.66), (164.81, 207.65, 246.94)]
x = np.zeros_like(t)
for i in range(int(sec / 2) + 1):
    a, b = int(i * 2 * sr), min(int((i * 2 + 2) * sr), len(t))
    if a >= len(t): break
    u = np.arange(b - a) / sr
    for f in chords[i % 4]:
        x[a:b] += 0.11 * np.sin(2 * np.pi * f * u) * np.exp(-u * 0.7) + 0.05 * np.sin(2 * np.pi * f * 2 * u) * np.exp(-u * 1.5)
    for k in range(4):
        s = a + int(k * 0.5 * sr); n = min(int(0.2 * sr), len(t) - s)
        if n > 0: x[s:s + n] += 0.3 * np.sin(2 * np.pi * (52 + 90 * np.exp(-np.arange(n) / sr * 40)) * np.arange(n) / sr) * np.exp(-np.arange(n) / sr * 18)
        s2 = s + int(0.25 * sr); n = min(int(0.05 * sr), max(0, len(t) - s2))
        if n > 0: x[s2:s2 + n] += 0.05 * np.random.default_rng(k).normal(0, 1, n) * np.exp(-np.arange(n) / sr * 90)
pcm = (np.clip(x, -1, 1) * 32000).astype('<i2')
with wave.open(str(out / 'song.wav'), 'wb') as w:
    w.setnchannels(1); w.setsampwidth(2); w.setframerate(sr); w.writeframes(pcm.tobytes())

N = 800
yy, xx = np.mgrid[0:N, 0:N] / N
def hexa(h): return np.array([int(h[i:i + 2], 16) for i in (1, 3, 5)], float)
def cover(name, top, low, sun, hills, seed):
    a = hexa(top) + (hexa(low) - hexa(top)) * yy[..., None]
    d = np.hypot(xx - 0.62, yy - 0.40)
    a[d < 0.19] = hexa(sun)
    a += (hexa(sun) - a) * (0.35 * np.exp(-((d - 0.19).clip(0) / 0.12) ** 2))[..., None]
    rng = np.random.default_rng(seed)
    for k, c in enumerate(hills):
        base = 0.58 + k * 0.13
        line = base + 0.05 * np.sin(xx[0] * (5 + k) + rng.uniform(0, 6)) + 0.022 * np.sin(xx[0] * 13 + rng.uniform(0, 6))
        a[yy > line[None, :]] = hexa(c)
    a += rng.normal(0, 5, (N, N))[..., None]
    Image.fromarray(a.clip(0, 255).astype(np.uint8)).save(out / f'{name}.jpg', quality=92)
cover('c1', '#27305F', '#F08A6B', '#FFD9C2', ['#B5566A', '#6A3A63', '#2A2147'], 1)
cover('c2', '#0E4B5A', '#8FD3C3', '#F4F1E6', ['#3C9C93', '#1F6F73', '#0C3B46'], 2)
cover('c3', '#5A2A82', '#FF9BB0', '#FFE1E6', ['#C2568F', '#7A3579', '#3A1B4E'], 3)
cover('c4', '#1B1E2B', '#5B7FB8', '#E6EEF9', ['#3F5C8E', '#27395F', '#131A2E'], 4)

songs = [('Evening Light', 'Mira Vale', 'c1'), ('Harbour', 'Northline', 'c2'), ('Slow Bloom', 'Anaya Rao', 'c3'), ('Blue Hour', 'The Lanterns', 'c4'), ('Paper Boats', 'Mira Vale', 'c2')]
pkg = sys.argv[2]
queue = [dict(title=a, artist=b, album='Demo', artworkUrl=f'file:///data/user/0/{pkg}/files/demo/{c}.jpg', internalTrackId=f'demo{i}', playbackUrl=f'file:///data/user/0/{pkg}/files/demo/song.wav', durationMs=sec * 1000) for i, (a, b, c) in enumerate(songs)]
session = dict(version=2, queue=queue, currentIndex=0, positionMs=74000, sourceLabel='Evening mix', durationMs=sec * 1000)
(out / 'session.json').write_text(json.dumps(session))
