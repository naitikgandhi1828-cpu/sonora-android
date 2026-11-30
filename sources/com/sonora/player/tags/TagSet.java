package com.sonora.player.tags;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;

/* loaded from: classes.dex */
public final class TagSet {
    public static final Companion Companion = new Companion();
    public final String album;
    public final String albumArtist;
    public final String artist;
    public final String comment;
    public final String composer;
    public final Integer discNumber;
    public final String genre;
    public final String lyrics;
    public final String title;
    public final Integer trackNumber;
    public final Integer trackTotal;
    public final Integer year;

    public final class Companion {
        public final KSerializer serializer() {
            return TagSet$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TagSet(int i, String str, String str2, String str3, String str4, String str5, String str6, Integer num, Integer num2, Integer num3, Integer num4, String str7, String str8) {
        if ((i & 1) == 0) {
            this.title = null;
        } else {
            this.title = str;
        }
        if ((i & 2) == 0) {
            this.artist = null;
        } else {
            this.artist = str2;
        }
        if ((i & 4) == 0) {
            this.albumArtist = null;
        } else {
            this.albumArtist = str3;
        }
        if ((i & 8) == 0) {
            this.album = null;
        } else {
            this.album = str4;
        }
        if ((i & 16) == 0) {
            this.genre = null;
        } else {
            this.genre = str5;
        }
        if ((i & 32) == 0) {
            this.composer = null;
        } else {
            this.composer = str6;
        }
        if ((i & 64) == 0) {
            this.year = null;
        } else {
            this.year = num;
        }
        if ((i & 128) == 0) {
            this.trackNumber = null;
        } else {
            this.trackNumber = num2;
        }
        if ((i & 256) == 0) {
            this.trackTotal = null;
        } else {
            this.trackTotal = num3;
        }
        if ((i & 512) == 0) {
            this.discNumber = null;
        } else {
            this.discNumber = num4;
        }
        if ((i & 1024) == 0) {
            this.comment = null;
        } else {
            this.comment = str7;
        }
        if ((i & 2048) == 0) {
            this.lyrics = null;
        } else {
            this.lyrics = str8;
        }
    }

    public static TagSet copy$default(TagSet tagSet, String str, String str2, String str3, String str4, String str5, String str6, Integer num, Integer num2, Integer num3, Integer num4, String str7, String str8, int i) {
        return new TagSet((i & 1) != 0 ? tagSet.title : str, (i & 2) != 0 ? tagSet.artist : str2, (i & 4) != 0 ? tagSet.albumArtist : str3, (i & 8) != 0 ? tagSet.album : str4, (i & 16) != 0 ? tagSet.genre : str5, (i & 32) != 0 ? tagSet.composer : str6, (i & 64) != 0 ? tagSet.year : num, (i & 128) != 0 ? tagSet.trackNumber : num2, (i & 256) != 0 ? tagSet.trackTotal : num3, (i & 512) != 0 ? tagSet.discNumber : num4, (i & 1024) != 0 ? tagSet.comment : str7, (i & 2048) != 0 ? tagSet.lyrics : str8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TagSet)) {
            return false;
        }
        TagSet tagSet = (TagSet) obj;
        return Intrinsics.areEqual(this.title, tagSet.title) && Intrinsics.areEqual(this.artist, tagSet.artist) && Intrinsics.areEqual(this.albumArtist, tagSet.albumArtist) && Intrinsics.areEqual(this.album, tagSet.album) && Intrinsics.areEqual(this.genre, tagSet.genre) && Intrinsics.areEqual(this.composer, tagSet.composer) && Intrinsics.areEqual(this.year, tagSet.year) && Intrinsics.areEqual(this.trackNumber, tagSet.trackNumber) && Intrinsics.areEqual(this.trackTotal, tagSet.trackTotal) && Intrinsics.areEqual(this.discNumber, tagSet.discNumber) && Intrinsics.areEqual(this.comment, tagSet.comment) && Intrinsics.areEqual(this.lyrics, tagSet.lyrics);
    }

    public final int hashCode() {
        String str = this.title;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.artist;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.albumArtist;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.album;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.genre;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.composer;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.year;
        int hashCode7 = (hashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.trackNumber;
        int hashCode8 = (hashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.trackTotal;
        int hashCode9 = (hashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.discNumber;
        int hashCode10 = (hashCode9 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str7 = this.comment;
        int hashCode11 = (hashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.lyrics;
        return hashCode11 + (str8 != null ? str8.hashCode() : 0);
    }

    public final boolean isEmpty() {
        return this.title == null && this.artist == null && this.albumArtist == null && this.album == null && this.genre == null && this.composer == null && this.year == null && this.trackNumber == null && this.trackTotal == null && this.discNumber == null && this.comment == null && this.lyrics == null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TagSet(title=");
        sb.append(this.title);
        sb.append(", artist=");
        sb.append(this.artist);
        sb.append(", albumArtist=");
        sb.append(this.albumArtist);
        sb.append(", album=");
        sb.append(this.album);
        sb.append(", genre=");
        sb.append(this.genre);
        sb.append(", composer=");
        sb.append(this.composer);
        sb.append(", year=");
        sb.append(this.year);
        sb.append(", trackNumber=");
        sb.append(this.trackNumber);
        sb.append(", trackTotal=");
        sb.append(this.trackTotal);
        sb.append(", discNumber=");
        sb.append(this.discNumber);
        sb.append(", comment=");
        sb.append(this.comment);
        sb.append(", lyrics=");
        return Scale$$ExternalSyntheticOutline0.m(sb, this.lyrics, ")");
    }

    public TagSet(String str, String str2, String str3, String str4, String str5, String str6, Integer num, Integer num2, Integer num3, Integer num4, String str7, String str8) {
        this.title = str;
        this.artist = str2;
        this.albumArtist = str3;
        this.album = str4;
        this.genre = str5;
        this.composer = str6;
        this.year = num;
        this.trackNumber = num2;
        this.trackTotal = num3;
        this.discNumber = num4;
        this.comment = str7;
        this.lyrics = str8;
    }

    public /* synthetic */ TagSet(String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : num, null, null, null, null, (i & 2048) != 0 ? null : str7);
    }
}
