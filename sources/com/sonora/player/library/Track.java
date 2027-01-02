package com.sonora.player.library;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import coil.util.Lifecycles;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class Track {
    public static final Companion Companion = new Companion();
    public final String album;
    public final String albumArtist;
    public final String artist;
    public final String artworkKey;
    public final Integer bitDepth;
    public final Integer bitrate;
    public final int channelCount;
    public final String codec;
    public final String comment;
    public final String composer;
    public final Double cueEnd;
    public final Double cueStart;
    public final long dateAdded;
    public final long dateModified;
    public final Integer discNumber;
    public final double duration;
    public final String fileExtension;
    public final long fileSize;
    public final String genre;
    public final boolean hasEmbeddedArtwork;
    public final String id;
    public final Long lastPlayed;
    public final String lyrics;
    public final String path;
    public final Float peakTrack;
    public final int playCount;
    public final int rating;
    public final String relativePath;
    public final Float replayGainAlbum;
    public final Float replayGainTrack;
    public final String rootId;
    public final double sampleRate;
    public final String title;
    public final Integer trackNumber;
    public final Integer trackTotal;
    public final Integer year;

    public final class Companion {
        public final KSerializer serializer() {
            return Track$$serializer.INSTANCE;
        }
    }

    public Track(int i, int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Integer num, Integer num2, Integer num3, Integer num4, String str11, String str12, double d, double d2, int i3, Integer num5, Integer num6, long j, String str13, String str14, Float f, Float f2, Float f3, Double d3, Double d4, long j2, long j3, int i4, Long l, int i5, String str15, boolean z) {
        this.id = (i & 1) == 0 ? Lifecycles.newId() : str;
        if ((i & 2) == 0) {
            this.rootId = null;
        } else {
            this.rootId = str2;
        }
        if ((i & 4) == 0) {
            this.relativePath = "";
        } else {
            this.relativePath = str3;
        }
        if ((i & 8) == 0) {
            this.path = "";
        } else {
            this.path = str4;
        }
        if ((i & 16) == 0) {
            this.title = "";
        } else {
            this.title = str5;
        }
        if ((i & 32) == 0) {
            this.artist = "";
        } else {
            this.artist = str6;
        }
        if ((i & 64) == 0) {
            this.albumArtist = "";
        } else {
            this.albumArtist = str7;
        }
        if ((i & 128) == 0) {
            this.album = "";
        } else {
            this.album = str8;
        }
        if ((i & 256) == 0) {
            this.genre = "";
        } else {
            this.genre = str9;
        }
        if ((i & 512) == 0) {
            this.composer = "";
        } else {
            this.composer = str10;
        }
        if ((i & 1024) == 0) {
            this.year = null;
        } else {
            this.year = num;
        }
        if ((i & 2048) == 0) {
            this.trackNumber = null;
        } else {
            this.trackNumber = num2;
        }
        if ((i & 4096) == 0) {
            this.trackTotal = null;
        } else {
            this.trackTotal = num3;
        }
        if ((i & 8192) == 0) {
            this.discNumber = null;
        } else {
            this.discNumber = num4;
        }
        if ((i & 16384) == 0) {
            this.comment = "";
        } else {
            this.comment = str11;
        }
        if ((32768 & i) == 0) {
            this.lyrics = null;
        } else {
            this.lyrics = str12;
        }
        if ((65536 & i) == 0) {
            this.duration = 0.0d;
        } else {
            this.duration = d;
        }
        this.sampleRate = (131072 & i) != 0 ? d2 : 0.0d;
        this.channelCount = (262144 & i) == 0 ? 2 : i3;
        if ((524288 & i) == 0) {
            this.bitDepth = null;
        } else {
            this.bitDepth = num5;
        }
        if ((1048576 & i) == 0) {
            this.bitrate = null;
        } else {
            this.bitrate = num6;
        }
        this.fileSize = (2097152 & i) == 0 ? 0L : j;
        if ((4194304 & i) == 0) {
            this.fileExtension = "";
        } else {
            this.fileExtension = str13;
        }
        if ((8388608 & i) == 0) {
            this.codec = "";
        } else {
            this.codec = str14;
        }
        if ((16777216 & i) == 0) {
            this.replayGainTrack = null;
        } else {
            this.replayGainTrack = f;
        }
        if ((33554432 & i) == 0) {
            this.replayGainAlbum = null;
        } else {
            this.replayGainAlbum = f2;
        }
        if ((67108864 & i) == 0) {
            this.peakTrack = null;
        } else {
            this.peakTrack = f3;
        }
        if ((134217728 & i) == 0) {
            this.cueStart = null;
        } else {
            this.cueStart = d3;
        }
        if ((268435456 & i) == 0) {
            this.cueEnd = null;
        } else {
            this.cueEnd = d4;
        }
        this.dateAdded = (536870912 & i) == 0 ? System.currentTimeMillis() : j2;
        this.dateModified = (1073741824 & i) == 0 ? System.currentTimeMillis() : j3;
        if ((i & Integer.MIN_VALUE) == 0) {
            this.playCount = 0;
        } else {
            this.playCount = i4;
        }
        if ((i2 & 1) == 0) {
            this.lastPlayed = null;
        } else {
            this.lastPlayed = l;
        }
        if ((i2 & 2) == 0) {
            this.rating = 0;
        } else {
            this.rating = i5;
        }
        if ((i2 & 4) == 0) {
            this.artworkKey = null;
        } else {
            this.artworkKey = str15;
        }
        if ((i2 & 8) == 0) {
            this.hasEmbeddedArtwork = false;
        } else {
            this.hasEmbeddedArtwork = z;
        }
    }

    public static Track copy$default(Track track, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Integer num, Integer num2, Integer num3, Integer num4, String str10, String str11, double d, double d2, int i, Integer num5, Integer num6, String str12, Float f, Float f2, Float f3, Double d3, Double d4, long j, long j2, int i2, Long l, int i3, String str13, boolean z, int i4, int i5) {
        String id = (i4 & 1) != 0 ? track.id : str;
        String str14 = (i4 & 2) != 0 ? track.rootId : str2;
        String relativePath = (i4 & 4) != 0 ? track.relativePath : str3;
        String path = track.path;
        String title = (i4 & 16) != 0 ? track.title : str4;
        String artist = (i4 & 32) != 0 ? track.artist : str5;
        String albumArtist = (i4 & 64) != 0 ? track.albumArtist : str6;
        String album = (i4 & 128) != 0 ? track.album : str7;
        String genre = (i4 & 256) != 0 ? track.genre : str8;
        String composer = (i4 & 512) != 0 ? track.composer : str9;
        Integer num7 = (i4 & 1024) != 0 ? track.year : num;
        Integer num8 = (i4 & 2048) != 0 ? track.trackNumber : num2;
        Integer num9 = (i4 & 4096) != 0 ? track.trackTotal : num3;
        Integer num10 = (i4 & 8192) != 0 ? track.discNumber : num4;
        String comment = (i4 & 16384) != 0 ? track.comment : str10;
        String str15 = (32768 & i4) != 0 ? track.lyrics : str11;
        Integer num11 = num7;
        Integer num12 = num8;
        double d5 = (65536 & i4) != 0 ? track.duration : d;
        double d6 = (131072 & i4) != 0 ? track.sampleRate : d2;
        int i6 = (262144 & i4) != 0 ? track.channelCount : i;
        Integer num13 = (524288 & i4) != 0 ? track.bitDepth : num5;
        Integer num14 = (1048576 & i4) != 0 ? track.bitrate : num6;
        long j3 = track.fileSize;
        String fileExtension = track.fileExtension;
        String str16 = (i4 & 8388608) != 0 ? track.codec : str12;
        Float f4 = (16777216 & i4) != 0 ? track.replayGainTrack : f;
        Float f5 = (33554432 & i4) != 0 ? track.replayGainAlbum : f2;
        Float f6 = (67108864 & i4) != 0 ? track.peakTrack : f3;
        Double d7 = (134217728 & i4) != 0 ? track.cueStart : d3;
        Double d8 = (268435456 & i4) != 0 ? track.cueEnd : d4;
        String codec = str16;
        long j4 = (536870912 & i4) != 0 ? track.dateAdded : j;
        long j5 = (1073741824 & i4) != 0 ? track.dateModified : j2;
        int i7 = (i4 & Integer.MIN_VALUE) != 0 ? track.playCount : i2;
        Long l2 = (i5 & 1) != 0 ? track.lastPlayed : l;
        int i8 = (i5 & 2) != 0 ? track.rating : i3;
        String str17 = (i5 & 4) != 0 ? track.artworkKey : str13;
        boolean z2 = (i5 & 8) != 0 ? track.hasEmbeddedArtwork : z;
        track.getClass();
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(artist, "artist");
        Intrinsics.checkNotNullParameter(albumArtist, "albumArtist");
        Intrinsics.checkNotNullParameter(album, "album");
        Intrinsics.checkNotNullParameter(genre, "genre");
        Intrinsics.checkNotNullParameter(composer, "composer");
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(fileExtension, "fileExtension");
        Intrinsics.checkNotNullParameter(codec, "codec");
        return new Track(id, str14, relativePath, path, title, artist, albumArtist, album, genre, composer, num11, num12, num9, num10, comment, str15, d5, d6, i6, num13, num14, j3, fileExtension, codec, f4, f5, f6, d7, d8, j4, j5, i7, l2, i8, str17, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Track)) {
            return false;
        }
        Track track = (Track) obj;
        return Intrinsics.areEqual(this.id, track.id) && Intrinsics.areEqual(this.rootId, track.rootId) && Intrinsics.areEqual(this.relativePath, track.relativePath) && Intrinsics.areEqual(this.path, track.path) && Intrinsics.areEqual(this.title, track.title) && Intrinsics.areEqual(this.artist, track.artist) && Intrinsics.areEqual(this.albumArtist, track.albumArtist) && Intrinsics.areEqual(this.album, track.album) && Intrinsics.areEqual(this.genre, track.genre) && Intrinsics.areEqual(this.composer, track.composer) && Intrinsics.areEqual(this.year, track.year) && Intrinsics.areEqual(this.trackNumber, track.trackNumber) && Intrinsics.areEqual(this.trackTotal, track.trackTotal) && Intrinsics.areEqual(this.discNumber, track.discNumber) && Intrinsics.areEqual(this.comment, track.comment) && Intrinsics.areEqual(this.lyrics, track.lyrics) && Double.compare(this.duration, track.duration) == 0 && Double.compare(this.sampleRate, track.sampleRate) == 0 && this.channelCount == track.channelCount && Intrinsics.areEqual(this.bitDepth, track.bitDepth) && Intrinsics.areEqual(this.bitrate, track.bitrate) && this.fileSize == track.fileSize && Intrinsics.areEqual(this.fileExtension, track.fileExtension) && Intrinsics.areEqual(this.codec, track.codec) && Intrinsics.areEqual(this.replayGainTrack, track.replayGainTrack) && Intrinsics.areEqual(this.replayGainAlbum, track.replayGainAlbum) && Intrinsics.areEqual(this.peakTrack, track.peakTrack) && Intrinsics.areEqual(this.cueStart, track.cueStart) && Intrinsics.areEqual(this.cueEnd, track.cueEnd) && this.dateAdded == track.dateAdded && this.dateModified == track.dateModified && this.playCount == track.playCount && Intrinsics.areEqual(this.lastPlayed, track.lastPlayed) && this.rating == track.rating && Intrinsics.areEqual(this.artworkKey, track.artworkKey) && this.hasEmbeddedArtwork == track.hasEmbeddedArtwork;
    }

    public final String getAlbumKey() {
        String effectiveAlbumArtist = getEffectiveAlbumArtist();
        Locale locale = Locale.ROOT;
        String lowerCase = effectiveAlbumArtist.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String lowerCase2 = getDisplayAlbum().toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        return ErrorCode$EnumUnboxingLocalUtility.m(lowerCase, "|", lowerCase2);
    }

    public final String getDisplayAlbum() {
        String str = this.album;
        return str.length() == 0 ? "Unknown Album" : str;
    }

    public final String getDisplayArtist() {
        String str = this.artist;
        if (str.length() > 0) {
            return str;
        }
        String str2 = this.albumArtist;
        return str2.length() > 0 ? str2 : "Unknown Artist";
    }

    public final String getDisplayTitle() {
        String str = this.title;
        return str.length() == 0 ? StringsKt.substringBeforeLast(getFileName(), '.', getFileName()) : str;
    }

    public final String getEffectiveAlbumArtist() {
        String str = this.albumArtist;
        if (str.length() > 0) {
            return str;
        }
        String str2 = this.artist;
        return str2.length() > 0 ? str2 : "Unknown Artist";
    }

    public final String getFileName() {
        String str = this.relativePath;
        return StringsKt.substringAfterLast(str, '/', str);
    }

    public final String getQualityBadge() {
        String upperCase = this.fileExtension.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        ArrayList mutableListOf = CollectionsKt__CollectionsKt.mutableListOf(upperCase);
        double d = this.sampleRate;
        String format = (Double.isInfinite(d) || Double.isNaN(d)) ? "0" : String.format("%.0f", Arrays.copyOf(new Object[]{Double.valueOf(d / 1000)}, 1));
        Integer num = this.bitDepth;
        if (num != null && d > 0.0d) {
            mutableListOf.add(num + "/" + format + "k");
        } else if (d > 0.0d) {
            mutableListOf.add(format.concat("k"));
        }
        Integer num2 = this.bitrate;
        if (num2 != null && num2.intValue() > 0 && num == null) {
            mutableListOf.add(num2 + "kbps");
        }
        return CollectionsKt.joinToString$default(mutableListOf, " · ", null, null, null, 62);
    }

    public final int hashCode() {
        int hashCode = this.id.hashCode() * 31;
        String str = this.rootId;
        int m = Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m((hashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.relativePath), 31, this.path), 31, this.title), 31, this.artist), 31, this.albumArtist), 31, this.album), 31, this.genre), 31, this.composer);
        Integer num = this.year;
        int hashCode2 = (m + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.trackNumber;
        int hashCode3 = (hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.trackTotal;
        int hashCode4 = (hashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.discNumber;
        int m2 = Scale$$ExternalSyntheticOutline0.m((hashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31, 31, this.comment);
        String str2 = this.lyrics;
        int m3 = Transition$$ExternalSyntheticOutline0.m(this.channelCount, ErrorCode$EnumUnboxingLocalUtility.m(this.sampleRate, ErrorCode$EnumUnboxingLocalUtility.m(this.duration, (m2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31), 31);
        Integer num5 = this.bitDepth;
        int hashCode5 = (m3 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.bitrate;
        int m4 = Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m((hashCode5 + (num6 == null ? 0 : num6.hashCode())) * 31, 31, this.fileSize), 31, this.fileExtension), 31, this.codec);
        Float f = this.replayGainTrack;
        int hashCode6 = (m4 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.replayGainAlbum;
        int hashCode7 = (hashCode6 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.peakTrack;
        int hashCode8 = (hashCode7 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Double d = this.cueStart;
        int hashCode9 = (hashCode8 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.cueEnd;
        int m5 = Transition$$ExternalSyntheticOutline0.m(this.playCount, Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m((hashCode9 + (d2 == null ? 0 : d2.hashCode())) * 31, 31, this.dateAdded), 31, this.dateModified), 31);
        Long l = this.lastPlayed;
        int m6 = Transition$$ExternalSyntheticOutline0.m(this.rating, (m5 + (l == null ? 0 : l.hashCode())) * 31, 31);
        String str3 = this.artworkKey;
        return Boolean.hashCode(this.hasEmbeddedArtwork) + ((m6 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final boolean isCueTrack() {
        return this.cueStart != null;
    }

    public final String toString() {
        return "Track(id=" + this.id + ", rootId=" + this.rootId + ", relativePath=" + this.relativePath + ", path=" + this.path + ", title=" + this.title + ", artist=" + this.artist + ", albumArtist=" + this.albumArtist + ", album=" + this.album + ", genre=" + this.genre + ", composer=" + this.composer + ", year=" + this.year + ", trackNumber=" + this.trackNumber + ", trackTotal=" + this.trackTotal + ", discNumber=" + this.discNumber + ", comment=" + this.comment + ", lyrics=" + this.lyrics + ", duration=" + this.duration + ", sampleRate=" + this.sampleRate + ", channelCount=" + this.channelCount + ", bitDepth=" + this.bitDepth + ", bitrate=" + this.bitrate + ", fileSize=" + this.fileSize + ", fileExtension=" + this.fileExtension + ", codec=" + this.codec + ", replayGainTrack=" + this.replayGainTrack + ", replayGainAlbum=" + this.replayGainAlbum + ", peakTrack=" + this.peakTrack + ", cueStart=" + this.cueStart + ", cueEnd=" + this.cueEnd + ", dateAdded=" + this.dateAdded + ", dateModified=" + this.dateModified + ", playCount=" + this.playCount + ", lastPlayed=" + this.lastPlayed + ", rating=" + this.rating + ", artworkKey=" + this.artworkKey + ", hasEmbeddedArtwork=" + this.hasEmbeddedArtwork + ")";
    }

    public Track(String id, String str, String relativePath, String path, String title, String artist, String albumArtist, String album, String genre, String composer, Integer num, Integer num2, Integer num3, Integer num4, String comment, String str2, double d, double d2, int i, Integer num5, Integer num6, long j, String fileExtension, String codec, Float f, Float f2, Float f3, Double d3, Double d4, long j2, long j3, int i2, Long l, int i3, String str3, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(artist, "artist");
        Intrinsics.checkNotNullParameter(albumArtist, "albumArtist");
        Intrinsics.checkNotNullParameter(album, "album");
        Intrinsics.checkNotNullParameter(genre, "genre");
        Intrinsics.checkNotNullParameter(composer, "composer");
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(fileExtension, "fileExtension");
        Intrinsics.checkNotNullParameter(codec, "codec");
        this.id = id;
        this.rootId = str;
        this.relativePath = relativePath;
        this.path = path;
        this.title = title;
        this.artist = artist;
        this.albumArtist = albumArtist;
        this.album = album;
        this.genre = genre;
        this.composer = composer;
        this.year = num;
        this.trackNumber = num2;
        this.trackTotal = num3;
        this.discNumber = num4;
        this.comment = comment;
        this.lyrics = str2;
        this.duration = d;
        this.sampleRate = d2;
        this.channelCount = i;
        this.bitDepth = num5;
        this.bitrate = num6;
        this.fileSize = j;
        this.fileExtension = fileExtension;
        this.codec = codec;
        this.replayGainTrack = f;
        this.replayGainAlbum = f2;
        this.peakTrack = f3;
        this.cueStart = d3;
        this.cueEnd = d4;
        this.dateAdded = j2;
        this.dateModified = j3;
        this.playCount = i2;
        this.lastPlayed = l;
        this.rating = i3;
        this.artworkKey = str3;
        this.hasEmbeddedArtwork = z;
    }

    public /* synthetic */ Track(String str, String str2, String str3, long j, String str4, long j2, long j3, int i) {
        this(Lifecycles.newId(), str, str2, str3, "", "", "", "", "", "", null, null, null, null, "", null, 0.0d, 0.0d, 2, null, null, j, str4, "", null, null, null, null, null, (i & 536870912) != 0 ? System.currentTimeMillis() : j2, (i & 1073741824) != 0 ? System.currentTimeMillis() : j3, 0, null, 0, null, false);
    }
}
