"""Compares the recordings in argv[1]: each Sonora+ against Sonora, per 1/3 octave."""
import glob
import os
import sys

import numpy as np

fs = 48000
d = sys.argv[1]
C = [31.5 * 2 ** (i / 3) for i in range(28)]


def load(p):
    raw = open(p, 'rb').read()
    at = raw.find(b'data')  # scrcpy leaves the sizes in a WAV header open-ended
    x = np.frombuffer(raw[at + 8:len(raw) - (len(raw) - at) % 2], '<i2')
    x = x[:len(x) // 2 * 2].reshape(-1, 2) / 32768.0
    w = fs // 4
    n = len(x) // w
    lv = np.array([np.sqrt(np.mean(x[i * w:(i + 1) * w] ** 2)) for i in range(n)])
    on = lv > 10 ** (-60 / 20)
    i = next((i for i in range(n - 8) if on[i:i + 8].all()), None)  # 2 s of steady sound
    if i is None:
        return None
    s = x[(i + 40) * w:(i + 40 + 64) * w]  # 16 s, starting 10 s in (volume is set by then)
    return s if len(s) > fs * 8 else None


def spec(x):
    N = 16384
    win = np.hanning(N)[:, None]
    P = np.array([np.abs(np.fft.rfft(x[k:k + N] * win, axis=0)) ** 2 for k in range(0, len(x) - N, N // 2)])
    P = np.median(P, 0)  # a dropout of the emulator's sound card doesn't count
    f = np.fft.rfftfreq(N, 1 / fs)
    return np.array([[10 * np.log10(P[(f >= k / 2 ** (1 / 6)) & (f < k * 2 ** (1 / 6)), ch].mean() + 1e-20) for k in C] for ch in (0, 1)])


for sc in ('bassboost', 'custom', 'full', 'mono'):
    ref = None
    for app in ('sonora', 'old', 'new'):
        for p in sorted(glob.glob(f'{d}/{sc}.{app}.wav')):
            x = load(p)
            name = f'{os.path.basename(p):24s}'
            if x is None:
                print(name, 'no steady sound')
                continue
            s = spec(x)
            line = f'level {10 * np.log10(np.mean(x ** 2)):6.2f} dBFS, left/right correlation {np.corrcoef(x[:, 0], x[:, 1])[0, 1]:.3f}'
            if app == 'sonora':
                ref = s
                print(name, line, '(reference)')
            elif ref is None:
                print(name, line, '(no reference)')
            else:
                use = np.array(C) < 15000
                df = s - ref
                print(name, line + f', biggest difference {np.abs(df[:, use]).max():.2f} dB, average {np.abs(df[:, use]).mean():.2f} dB')
                print('    ' + ' '.join(f'{k:.0f}Hz:{v:+.1f}' for k, v in list(zip(C, df.mean(0)))[::2]))
