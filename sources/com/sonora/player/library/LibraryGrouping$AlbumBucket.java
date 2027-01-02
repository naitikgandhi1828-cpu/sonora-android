package com.sonora.player.library;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LibraryGrouping$AlbumBucket {
    public final String artist;
    public String artworkKey;
    public boolean isCompilation;
    public final String key;
    public final String title;
    public double totalDuration;
    public final ArrayList trackIds;
    public Integer year;

    public LibraryGrouping$AlbumBucket(String key, String str, String artist, Integer num, String str2, double d) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(artist, "artist");
        this.key = key;
        this.title = str;
        this.artist = artist;
        this.year = num;
        this.artworkKey = str2;
        this.totalDuration = d;
        this.trackIds = new ArrayList();
    }
}
