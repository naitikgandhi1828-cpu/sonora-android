package com.sonora.player.library;

import java.util.Locale;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes.dex */
public abstract class AudioFormats {
    public static final Set supported = SetsKt.setOf((Object[]) new String[]{"mp3", "m4a", "m4b", "aac", "flac", "wav", "wave", "ogg", "oga", "opus", "mp4", "mka", "webm", "amr", "3gp", "aif", "aiff"});
    public static final Set unsupportedButKnown = SetsKt.setOf((Object[]) new String[]{"wma", "ape", "wv", "dsf", "dff", "mpc", "tta", "tak", "alac", "caf"});
    public static final Set playlistExtensions = SetsKt.setOf((Object[]) new String[]{"m3u", "m3u8"});

    public static String extensionOf(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        String lowerCase = StringsKt.substringAfterLast(name, '.', "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public static boolean isPlayable(String ext) {
        Intrinsics.checkNotNullParameter(ext, "ext");
        String lowerCase = ext.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return supported.contains(lowerCase);
    }
}
