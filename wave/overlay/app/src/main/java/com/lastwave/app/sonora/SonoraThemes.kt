/* Sonora's own themes. SPDX-License-Identifier: GPL-3.0-only */

package com.lastwave.app.sonora

import android.content.Context
import android.util.Log
import com.lastwave.app.BuildConfig
import org.json.JSONArray
import java.io.File

/**
 * The 14 themes that come with the app, as skins in assets/sonora_skins/<id>/
 * (built by wave/themes/make.py). One is copied into LastWave's skin folder
 * when it is first picked, and brought up to date when the app is.
 */
object SonoraThemes {
    class Theme(val id: String, val name: String, val about: String)

    private const val ASSETS = "sonora_skins"

    fun list(context: Context): List<Theme> = runCatching {
        val list = JSONArray(context.assets.open("$ASSETS/index.json").bufferedReader().use { it.readText() })
        (0 until list.length()).map { i -> list.getJSONObject(i).let { Theme(it.getString("id"), it.getString("name"), it.getString("about")) } }
    }.getOrDefault(emptyList())

    fun preview(id: String): String = "file:///android_asset/$ASSETS/$id/preview.webp"

    private fun folder(context: Context, id: String) = File(File(context.filesDir, "skins"), id)

    /** Runs before LastWave reads its skins: after an app update the themes in use get this version's files. */
    fun onAppStart(context: Context) {
        val prefs = context.getSharedPreferences("sonora_themes", Context.MODE_PRIVATE)
        if (prefs.getString("version", null) == BuildConfig.VERSION_NAME) return
        runCatching {
            list(context).forEach { if (folder(context, it.id).isDirectory) copy(context, it.id) }
            prefs.edit().putString("version", BuildConfig.VERSION_NAME).apply()
        }.onFailure { Log.w("SonoraThemes", "themes not updated", it) }
    }

    /** Makes sure [id] is there to be worn. Off the main thread. */
    fun install(context: Context, id: String) {
        if (!File(folder(context, id), "skin.json").isFile) copy(context, id)
    }

    // Beside the old one first, so a start in between never finds half a theme.
    private fun copy(context: Context, id: String) {
        val target = folder(context, id)
        val fresh = File(target.parentFile, ".sonora-$id")
        fresh.deleteRecursively()
        copyTree(context, "$ASSETS/$id", fresh)
        target.deleteRecursively()
        check(fresh.renameTo(target)) { "could not install $id" }
    }

    private fun copyTree(context: Context, from: String, to: File) {
        val names = context.assets.list(from).orEmpty()
        if (names.isEmpty()) {
            context.assets.open(from).use { input -> to.outputStream().use { input.copyTo(it) } }
            return
        }
        to.mkdirs()
        names.forEach { copyTree(context, "$from/$it", File(to, it)) }
    }
}
