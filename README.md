# Sonora Wave (recipe)

Sonora Wave = the latest official [LastWave](https://github.com/Clash-Projects/LastWave-Native) release (GPL-3.0)
+ Sonora 1.9's sound: Equalizer, Effects (tone, reverb with Studio / Classic / Lite engines, spatial, stereo field)
and Output (gain, limiter). Package `com.sonora.wave`.

This branch holds only the recipe; CI (`.github/workflows/build.yml`) does the rest, on every push and daily:

1. Takes LastWave's latest release.
2. `wave/apply.py` copies `wave/overlay/` over it and makes small anchored edits
   (audio hook after LastWave's DSP, settings/player entry points, app id/name/version, updater).
3. Builds, signs with the Sonora key, and publishes release `v<LastWave version>.<wave/REVISION>`.
   The app's **Update** button installs that release, so updates keep Sonora's sound.

Outputs: GitHub Releases (`SonoraWave-*.apk`), `sonora-wave-builds` (latest APK or `build-log.txt`),
`sonora-wave-src` (full merged source of the latest build).

Sonora's sound runs from `wave/overlay/app/src/main/assets/sonora19/sonora19.dex`: Sonora 1.9's
`classes.dex`, byte for byte, loaded unchanged in its own class loader (`com.lastwave.app.sonora.SonoraDsp`).

To ship a change to the Sonora side only, bump `wave/REVISION`.
