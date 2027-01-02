package com.sonora.player.tags.online;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import coil.util.Lifecycles;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class CoverCandidate {
    public final String album;
    public final String artist;
    public final String fallbackURL;
    public final String fullURL;
    public final String id;
    public final double score;
    public final String sizeNote;
    public final LookupSource source;
    public final String thumbnailURL;
    public final Integer year;

    public CoverCandidate(LookupSource source, String album, String artist, Integer num, String str, String fullURL, String str2, String sizeNote, double d, String id) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(album, "album");
        Intrinsics.checkNotNullParameter(artist, "artist");
        Intrinsics.checkNotNullParameter(fullURL, "fullURL");
        Intrinsics.checkNotNullParameter(sizeNote, "sizeNote");
        Intrinsics.checkNotNullParameter(id, "id");
        this.source = source;
        this.album = album;
        this.artist = artist;
        this.year = num;
        this.thumbnailURL = str;
        this.fullURL = fullURL;
        this.fallbackURL = str2;
        this.sizeNote = sizeNote;
        this.score = d;
        this.id = id;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoverCandidate)) {
            return false;
        }
        CoverCandidate coverCandidate = (CoverCandidate) obj;
        return this.source == coverCandidate.source && Intrinsics.areEqual(this.album, coverCandidate.album) && Intrinsics.areEqual(this.artist, coverCandidate.artist) && Intrinsics.areEqual(this.year, coverCandidate.year) && Intrinsics.areEqual(this.thumbnailURL, coverCandidate.thumbnailURL) && Intrinsics.areEqual(this.fullURL, coverCandidate.fullURL) && Intrinsics.areEqual(this.fallbackURL, coverCandidate.fallbackURL) && Intrinsics.areEqual(this.sizeNote, coverCandidate.sizeNote) && Double.compare(this.score, coverCandidate.score) == 0 && Intrinsics.areEqual(this.id, coverCandidate.id);
    }

    public final int hashCode() {
        int m = Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(this.source.hashCode() * 31, 31, this.album), 31, this.artist);
        Integer num = this.year;
        int hashCode = (m + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.thumbnailURL;
        int m2 = Scale$$ExternalSyntheticOutline0.m((hashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.fullURL);
        String str2 = this.fallbackURL;
        return this.id.hashCode() + ErrorCode$EnumUnboxingLocalUtility.m(this.score, Scale$$ExternalSyntheticOutline0.m((m2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.sizeNote), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CoverCandidate(source=");
        sb.append(this.source);
        sb.append(", album=");
        sb.append(this.album);
        sb.append(", artist=");
        sb.append(this.artist);
        sb.append(", year=");
        sb.append(this.year);
        sb.append(", thumbnailURL=");
        sb.append(this.thumbnailURL);
        sb.append(", fullURL=");
        sb.append(this.fullURL);
        sb.append(", fallbackURL=");
        sb.append(this.fallbackURL);
        sb.append(", sizeNote=");
        sb.append(this.sizeNote);
        sb.append(", score=");
        sb.append(this.score);
        sb.append(", id=");
        return Scale$$ExternalSyntheticOutline0.m(sb, this.id, ")");
    }

    public /* synthetic */ CoverCandidate(LookupSource lookupSource, String str, String str2, Integer num, String str3, String str4, String str5, String str6) {
        this(lookupSource, str, str2, num, str3, str4, str5, str6, 0.0d, Lifecycles.newId());
    }
}
