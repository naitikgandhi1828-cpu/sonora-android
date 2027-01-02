package com.sonora.player.library;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SongKey {
    public final String album;
    public final String artist;
    public final boolean hasArtist;
    public final String looseTitle;
    public final String primaryArtist;
    public final String title;

    public SongKey(String str, String str2, String str3, String str4, String str5, boolean z) {
        this.title = str;
        this.looseTitle = str2;
        this.artist = str3;
        this.primaryArtist = str4;
        this.album = str5;
        this.hasArtist = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SongKey)) {
            return false;
        }
        SongKey songKey = (SongKey) obj;
        return Intrinsics.areEqual(this.title, songKey.title) && Intrinsics.areEqual(this.looseTitle, songKey.looseTitle) && Intrinsics.areEqual(this.artist, songKey.artist) && Intrinsics.areEqual(this.primaryArtist, songKey.primaryArtist) && Intrinsics.areEqual(this.album, songKey.album) && this.hasArtist == songKey.hasArtist;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.hasArtist) + Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.looseTitle), 31, this.artist), 31, this.primaryArtist), 31, this.album);
    }

    public final String toString() {
        return "SongKey(title=" + this.title + ", looseTitle=" + this.looseTitle + ", artist=" + this.artist + ", primaryArtist=" + this.primaryArtist + ", album=" + this.album + ", hasArtist=" + this.hasArtist + ")";
    }
}
