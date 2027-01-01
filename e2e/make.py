"""Test songs, and the same Sonora settings written for both apps (into argv[1])."""
import json
import struct
import sys
import wave
from xml.sax.saxutils import escape, quoteattr

import numpy as np

out = sys.argv[1]
fs = 44100
rng = np.random.default_rng(3)


def pink(n):
    X = np.fft.rfft(rng.standard_normal(n))
    f = np.fft.rfftfreq(n, 1 / fs)
    X[1:] /= np.sqrt(np.maximum(f[1:], 20))
    X[0] = 0
    x = np.fft.irfft(X, n)
    return x / np.std(x)


def save(name, x):
    x = np.round(np.clip(x, -1, 1) * 32767).astype('<i2')
    with wave.open(f'{out}/{name}', 'wb') as w:
        w.setnchannels(x.shape[1])
        w.setsampwidth(2)
        w.setframerate(fs)
        w.writeframes(x.tobytes())


n = fs * 60
m = pink(n)
g = 10 ** (-24 / 20)
save('stereo.wav', np.stack([.8 * m + .6 * pink(n), .8 * m + .6 * pink(n)], 1) * g)
save('mono.wav', m[:, None] * g)

HZ = [31, 62, 125, 250, 500, 1000, 2000, 4000, 8000, 16000]
CURVES = {
    'bassboost': ([7, 6, 5, 3, 1, 0, 0, 0, 0, 0], -4.0),
    'custom': ([6.37, 5.12, 3.4, -1.83, -2.9, .77, 2.21, 3.68, 4.93, 5.55], -2.7),
}


def bands(gains, sonora):
    b = []
    for i, (h, v) in enumerate(zip(HZ, gains)):
        t = 3 if i == 0 else 4 if i == 9 else 0
        name = {0: 'parametric', 3: 'lowShelf', 4: 'highShelf'}[t]
        b.append(dict(id=f'b{i}', frequency=float(h), gain=float(v), bandwidth=1.0, type=name if sonora else t, bypass=False))
    return json.dumps(b)


def xml(path, d):
    with open(path, 'w') as f:
        f.write("<?xml version='1.0' encoding='utf-8' standalone='yes' ?>\n<map>\n")
        for k, v in d.items():
            if isinstance(v, bool):
                f.write(f'    <boolean name={quoteattr(k)} value="{str(v).lower()}" />\n')
            elif isinstance(v, float):  # both apps keep doubles as raw bits
                f.write(f'    <long name={quoteattr(k)} value="{struct.unpack("<q", struct.pack("<d", v))[0]}" />\n')
            else:
                f.write(f'    <string name={quoteattr(k)}>{escape(v)}</string>\n')
        f.write('</map>\n')


def scene(name, curve, effects):
    gains, pre = CURVES[curve]
    for app in ('sonora', 'plus'):
        d = {'eqOn': True, 'eqPreamp': pre, 'eqAutoPre': True, 'eqPresetName': 'Custom', 'eqBands': bands(gains, app == 'sonora'),
             'revOn': effects, 'toneOn': effects, 'bass': 4.3, 'treble': 2.7, 'spOn': effects}
        if app == 'plus':
            d['wave.on'] = True
        else:
            # Sonora 1.9 can't read "eqBands" at start (its JSON reader is created after the
            # settings that need it), so its bands only come back from "Separate EQ per device".
            d['eqRouteSnapshots'] = json.dumps({'Speaker|Phone Speaker': dict(
                enabled=True, preampDB=pre, bands=json.loads(bands(gains, True)), presetName='Custom')})
        xml(f'{out}/{name}.{app}.xml', d)


scene('bassboost', 'bassboost', False)
scene('custom', 'custom', False)
scene('full', 'custom', True)
xml(f'{out}/first_wave.xml', {'step': 'legacy'})
