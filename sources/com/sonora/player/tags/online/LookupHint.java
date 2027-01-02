package com.sonora.player.tags.online;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LookupHint {
    public final String album;
    public final String artist;
    public final String title;

    public LookupHint(String str, String title, String str2) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.artist = str;
        this.title = title;
        this.album = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LookupHint)) {
            return false;
        }
        LookupHint lookupHint = (LookupHint) obj;
        return Intrinsics.areEqual(this.artist, lookupHint.artist) && Intrinsics.areEqual(this.title, lookupHint.title) && Intrinsics.areEqual(this.album, lookupHint.album);
    }

    public final int hashCode() {
        return this.album.hashCode() + Scale$$ExternalSyntheticOutline0.m(this.artist.hashCode() * 31, 31, this.title);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LookupHint(artist=");
        sb.append(this.artist);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", album=");
        return Scale$$ExternalSyntheticOutline0.m(sb, this.album, ")");
    }
}
