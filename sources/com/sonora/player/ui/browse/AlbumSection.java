package com.sonora.player.ui.browse;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AlbumSection {
    public final String albumKey;
    public final List entries;
    public final String title;

    public AlbumSection(String albumKey, String str, List list) {
        Intrinsics.checkNotNullParameter(albumKey, "albumKey");
        this.albumKey = albumKey;
        this.title = str;
        this.entries = list;
    }
}
