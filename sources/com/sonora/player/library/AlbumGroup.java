package com.sonora.player.library;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class AlbumGroup {
    public final String artist;
    public final String artworkKey;
    public final String id;
    public final boolean isCompilation;
    public final String title;
    public final double totalDuration;
    public final ArrayList trackIds;
    public final Integer year;

    public AlbumGroup(String id, String str, String artist, Integer num, String str2, ArrayList trackIds, double d, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(artist, "artist");
        Intrinsics.checkNotNullParameter(trackIds, "trackIds");
        this.id = id;
        this.title = str;
        this.artist = artist;
        this.year = num;
        this.artworkKey = str2;
        this.trackIds = trackIds;
        this.totalDuration = d;
        this.isCompilation = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AlbumGroup)) {
            return false;
        }
        AlbumGroup albumGroup = (AlbumGroup) obj;
        return Intrinsics.areEqual(this.id, albumGroup.id) && this.title.equals(albumGroup.title) && Intrinsics.areEqual(this.artist, albumGroup.artist) && Intrinsics.areEqual(this.year, albumGroup.year) && Intrinsics.areEqual(this.artworkKey, albumGroup.artworkKey) && Intrinsics.areEqual(this.trackIds, albumGroup.trackIds) && Double.compare(this.totalDuration, albumGroup.totalDuration) == 0 && this.isCompilation == albumGroup.isCompilation;
    }

    public final int hashCode() {
        int m = Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.title), 31, this.artist);
        Integer num = this.year;
        int hashCode = (m + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.artworkKey;
        return Boolean.hashCode(this.isCompilation) + ErrorCode$EnumUnboxingLocalUtility.m(this.totalDuration, (this.trackIds.hashCode() + ((hashCode + (str != null ? str.hashCode() : 0)) * 31)) * 31, 31);
    }

    public final String toString() {
        return "AlbumGroup(id=" + this.id + ", title=" + this.title + ", artist=" + this.artist + ", year=" + this.year + ", artworkKey=" + this.artworkKey + ", trackIds=" + this.trackIds + ", totalDuration=" + this.totalDuration + ", isCompilation=" + this.isCompilation + ")";
    }
}
