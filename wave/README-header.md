# Sonora Wave

**LastWave + Sonora 1.9's sound** (equalizer, reverb and effects, output), package `com.sonora.wave`.

- Built from the official LastWave release with `wave/apply.py` (branch `sonora-wave` of this repo).
- Sonora's sound runs from Sonora 1.9's original `classes.dex`, byte for byte (`app/src/main/assets/sonora19/`).
- **Only Sonora's sound** (Sonora → Output; on in Sonora+, off in Sonora Wave): LastWave's equalizer, AutoEQ, reverb, sound modules and spatial effect are paused and the phone's own equalizers are kept out, so the same settings sound the same as in Sonora 1.9. Checked by recording both apps (`e2e/` on branch `sonora-wave-decompile`).
- Open it from **Settings → Audio → Sonora** or the player's **Audio** sheet.
- **Edit Tags** (Sonora's tag editor and writer, MP3 / FLAC / M4A): ⋮ menu of any local song, or **Find album art** on a blank cover in Now Playing.

---

