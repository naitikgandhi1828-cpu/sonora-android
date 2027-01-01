/*
 * Sonora Wave: LastWave + Sonora 1.9's sound (equalizer, effects, output).
 *
 * SPDX-License-Identifier: GPL-3.0-only
 */

package com.lastwave.app.sonora

import org.json.JSONArray
import org.json.JSONObject

/**
 * Sonora Wave updates come from its own releases, not LastWave's: a LastWave
 * APK is a different app (package and signing key) and can't install over
 * Sonora Wave. Each new LastWave release is rebuilt with Sonora's sound by
 * the repo's CI and published here as `v<LastWave version>.<Sonora revision>`.
 */
object SonoraWaveUpdates {
    const val RELEASES_API = "https://api.github.com/repos/naitikgandhi1828-cpu/sonora-android/releases?per_page=30"
    const val RELEASES_PAGE = "https://github.com/naitikgandhi1828-cpu/sonora-android/releases"

    /**
     * The newest published Sonora Wave release from the releases list, in the
     * same shape as GitHub's single-release JSON. The repo also holds other
     * releases (Sonora's build toolkit), so pick by tag and asset name.
     */
    fun pickRelease(body: String): JSONObject {
        val list = runCatching { JSONArray(body) }.getOrNull() ?: return JSONObject()
        for (i in 0 until list.length()) {
            val r = list.optJSONObject(i) ?: continue
            if (r.optBoolean("draft") || r.optBoolean("prerelease")) continue
            if (!r.optString("tag_name").matches(Regex("v\\d+(\\.\\d+)+"))) continue
            val assets = r.optJSONArray("assets") ?: continue
            val hasApk = (0 until assets.length()).any {
                assets.optJSONObject(it)?.optString("name").orEmpty().startsWith(SonoraFlavor.UPDATE_ASSET_PREFIX, ignoreCase = true)
            }
            if (hasApk) return r
        }
        return JSONObject()
    }
}
