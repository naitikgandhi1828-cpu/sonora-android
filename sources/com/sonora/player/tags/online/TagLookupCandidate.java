package com.sonora.player.tags.online;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import coil.util.Lifecycles;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class TagLookupCandidate {
    public final String album;
    public final String albumArtist;
    public final List alsoFoundIn;
    public final String artist;
    public final String artworkFallbackURL;
    public final String artworkURL100;
    public final String artworkURL600;
    public final Long deezerAlbumID;
    public final Long deezerTrackID;
    public final Integer discNumber;
    public final Double duration;
    public final String genre;
    public final String id;
    public final String label;
    public final String musicBrainzReleaseID;
    public final double score;
    public final LookupSource source;
    public final String title;
    public final Integer trackCount;
    public final Integer trackNumber;
    public final Integer year;

    public TagLookupCandidate(String title, String artist, String album, String albumArtist, String str, Integer num, Integer num2, Integer num3, Integer num4, String str2, String str3, LookupSource source, List alsoFoundIn, Double d, String str4, Long l, Long l2, String str5, String str6, double d2, String id) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(artist, "artist");
        Intrinsics.checkNotNullParameter(album, "album");
        Intrinsics.checkNotNullParameter(albumArtist, "albumArtist");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(alsoFoundIn, "alsoFoundIn");
        Intrinsics.checkNotNullParameter(id, "id");
        this.title = title;
        this.artist = artist;
        this.album = album;
        this.albumArtist = albumArtist;
        this.genre = str;
        this.year = num;
        this.trackNumber = num2;
        this.trackCount = num3;
        this.discNumber = num4;
        this.artworkURL100 = str2;
        this.artworkURL600 = str3;
        this.source = source;
        this.alsoFoundIn = alsoFoundIn;
        this.duration = d;
        this.artworkFallbackURL = str4;
        this.deezerTrackID = l;
        this.deezerAlbumID = l2;
        this.musicBrainzReleaseID = str5;
        this.label = str6;
        this.score = d2;
        this.id = id;
    }

    public static TagLookupCandidate copy$default(TagLookupCandidate tagLookupCandidate, String str, String str2, Integer num, Integer num2, Integer num3, Integer num4, String str3, String str4, ArrayList arrayList, String str5, Long l, Long l2, String str6, double d, int i) {
        String str7;
        String str8;
        String title = tagLookupCandidate.title;
        String artist = tagLookupCandidate.artist;
        String album = tagLookupCandidate.album;
        String albumArtist = (i & 8) != 0 ? tagLookupCandidate.albumArtist : str;
        String genre = (i & 16) != 0 ? tagLookupCandidate.genre : str2;
        Integer num5 = (i & 32) != 0 ? tagLookupCandidate.year : num;
        Integer num6 = (i & 64) != 0 ? tagLookupCandidate.trackNumber : num2;
        Integer num7 = (i & 128) != 0 ? tagLookupCandidate.trackCount : num3;
        Integer num8 = (i & 256) != 0 ? tagLookupCandidate.discNumber : num4;
        String str9 = (i & 512) != 0 ? tagLookupCandidate.artworkURL100 : str3;
        String str10 = (i & 1024) != 0 ? tagLookupCandidate.artworkURL600 : str4;
        LookupSource source = tagLookupCandidate.source;
        List alsoFoundIn = (i & 4096) != 0 ? tagLookupCandidate.alsoFoundIn : arrayList;
        Double d2 = tagLookupCandidate.duration;
        String str11 = (i & 16384) != 0 ? tagLookupCandidate.artworkFallbackURL : str5;
        Long l3 = (i & 32768) != 0 ? tagLookupCandidate.deezerTrackID : l;
        Long l4 = (65536 & i) != 0 ? tagLookupCandidate.deezerAlbumID : l2;
        String str12 = tagLookupCandidate.musicBrainzReleaseID;
        if ((i & 262144) != 0) {
            str7 = str12;
            str8 = tagLookupCandidate.label;
        } else {
            str7 = str12;
            str8 = str6;
        }
        String str13 = str9;
        String str14 = str10;
        double d3 = (i & 524288) != 0 ? tagLookupCandidate.score : d;
        String id = tagLookupCandidate.id;
        tagLookupCandidate.getClass();
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(artist, "artist");
        Intrinsics.checkNotNullParameter(album, "album");
        Intrinsics.checkNotNullParameter(albumArtist, "albumArtist");
        Intrinsics.checkNotNullParameter(genre, "genre");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(alsoFoundIn, "alsoFoundIn");
        Intrinsics.checkNotNullParameter(id, "id");
        return new TagLookupCandidate(title, artist, album, albumArtist, genre, num5, num6, num7, num8, str13, str14, source, alsoFoundIn, d2, str11, l3, l4, str7, str8, d3, id);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TagLookupCandidate)) {
            return false;
        }
        TagLookupCandidate tagLookupCandidate = (TagLookupCandidate) obj;
        return Intrinsics.areEqual(this.title, tagLookupCandidate.title) && Intrinsics.areEqual(this.artist, tagLookupCandidate.artist) && Intrinsics.areEqual(this.album, tagLookupCandidate.album) && Intrinsics.areEqual(this.albumArtist, tagLookupCandidate.albumArtist) && Intrinsics.areEqual(this.genre, tagLookupCandidate.genre) && Intrinsics.areEqual(this.year, tagLookupCandidate.year) && Intrinsics.areEqual(this.trackNumber, tagLookupCandidate.trackNumber) && Intrinsics.areEqual(this.trackCount, tagLookupCandidate.trackCount) && Intrinsics.areEqual(this.discNumber, tagLookupCandidate.discNumber) && Intrinsics.areEqual(this.artworkURL100, tagLookupCandidate.artworkURL100) && Intrinsics.areEqual(this.artworkURL600, tagLookupCandidate.artworkURL600) && this.source == tagLookupCandidate.source && Intrinsics.areEqual(this.alsoFoundIn, tagLookupCandidate.alsoFoundIn) && Intrinsics.areEqual(this.duration, tagLookupCandidate.duration) && Intrinsics.areEqual(this.artworkFallbackURL, tagLookupCandidate.artworkFallbackURL) && Intrinsics.areEqual(this.deezerTrackID, tagLookupCandidate.deezerTrackID) && Intrinsics.areEqual(this.deezerAlbumID, tagLookupCandidate.deezerAlbumID) && Intrinsics.areEqual(this.musicBrainzReleaseID, tagLookupCandidate.musicBrainzReleaseID) && Intrinsics.areEqual(this.label, tagLookupCandidate.label) && Double.compare(this.score, tagLookupCandidate.score) == 0 && Intrinsics.areEqual(this.id, tagLookupCandidate.id);
    }

    public final int hashCode() {
        int m = Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.artist), 31, this.album), 31, this.albumArtist), 31, this.genre);
        Integer num = this.year;
        int hashCode = (m + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.trackNumber;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.trackCount;
        int hashCode3 = (hashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.discNumber;
        int hashCode4 = (hashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str = this.artworkURL100;
        int hashCode5 = (hashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.artworkURL600;
        int hashCode6 = (this.alsoFoundIn.hashCode() + ((this.source.hashCode() + ((hashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31)) * 31;
        Double d = this.duration;
        int hashCode7 = (hashCode6 + (d == null ? 0 : d.hashCode())) * 31;
        String str3 = this.artworkFallbackURL;
        int hashCode8 = (hashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.deezerTrackID;
        int hashCode9 = (hashCode8 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.deezerAlbumID;
        int hashCode10 = (hashCode9 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str4 = this.musicBrainzReleaseID;
        int hashCode11 = (hashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.label;
        return this.id.hashCode() + ErrorCode$EnumUnboxingLocalUtility.m(this.score, (hashCode11 + (str5 != null ? str5.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TagLookupCandidate(title=");
        sb.append(this.title);
        sb.append(", artist=");
        sb.append(this.artist);
        sb.append(", album=");
        sb.append(this.album);
        sb.append(", albumArtist=");
        sb.append(this.albumArtist);
        sb.append(", genre=");
        sb.append(this.genre);
        sb.append(", year=");
        sb.append(this.year);
        sb.append(", trackNumber=");
        sb.append(this.trackNumber);
        sb.append(", trackCount=");
        sb.append(this.trackCount);
        sb.append(", discNumber=");
        sb.append(this.discNumber);
        sb.append(", artworkURL100=");
        sb.append(this.artworkURL100);
        sb.append(", artworkURL600=");
        sb.append(this.artworkURL600);
        sb.append(", source=");
        sb.append(this.source);
        sb.append(", alsoFoundIn=");
        sb.append(this.alsoFoundIn);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", artworkFallbackURL=");
        sb.append(this.artworkFallbackURL);
        sb.append(", deezerTrackID=");
        sb.append(this.deezerTrackID);
        sb.append(", deezerAlbumID=");
        sb.append(this.deezerAlbumID);
        sb.append(", musicBrainzReleaseID=");
        sb.append(this.musicBrainzReleaseID);
        sb.append(", label=");
        sb.append(this.label);
        sb.append(", score=");
        sb.append(this.score);
        sb.append(", id=");
        return Scale$$ExternalSyntheticOutline0.m(sb, this.id, ")");
    }

    public /* synthetic */ TagLookupCandidate(String str, String str2, String str3, String str4, String str5, Integer num, Integer num2, Integer num3, Integer num4, String str6, String str7, LookupSource lookupSource, Double d, String str8, Long l, Long l2, String str9, int i) {
        this(str, str2, str3, str4, str5, num, num2, num3, num4, str6, str7, (i & 2048) != 0 ? LookupSource.itunes : lookupSource, EmptyList.INSTANCE, (i & 8192) != 0 ? null : d, (i & 16384) != 0 ? null : str8, (32768 & i) != 0 ? null : l, (65536 & i) != 0 ? null : l2, (i & 131072) != 0 ? null : str9, null, 0.0d, Lifecycles.newId());
    }
}
