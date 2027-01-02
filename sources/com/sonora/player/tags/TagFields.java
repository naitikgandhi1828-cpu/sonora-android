package com.sonora.player.tags;

import java.io.IOException;
import kotlin.Pair;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class TagFields {
    public String album;
    public String albumArtist;
    public String artist;
    public byte[] artwork;
    public int artworkRank = -1;
    public String comment;
    public String composer;
    public Integer discNumber;
    public String genre;
    public boolean hasArtwork;
    public String lyrics;
    public Double peakTrack;
    public Double r128Album;
    public Double r128Track;
    public Double replayGainAlbum;
    public Double replayGainTrack;
    public String title;
    public Integer trackNumber;
    public Integer trackTotal;
    public final boolean wantArtwork;
    public Integer year;

    public TagFields(boolean z) {
        this.wantArtwork = z;
    }

    public static String joined(String str, String str2) {
        return str2.length() == 0 ? str : str == null ? str2 : ErrorCode$EnumUnboxingLocalUtility.m(str, "; ", str2);
    }

    public static String text(String str, String str2) {
        if (str != null) {
            return str;
        }
        if (str2 == null || str2.length() <= 0) {
            return null;
        }
        return str2;
    }

    public final void fillBlanks(TagFields tagFields) {
        byte[] bArr;
        String str = this.title;
        if (str == null) {
            str = tagFields.title;
        }
        this.title = str;
        String str2 = this.artist;
        if (str2 == null) {
            str2 = tagFields.artist;
        }
        this.artist = str2;
        String str3 = this.albumArtist;
        if (str3 == null) {
            str3 = tagFields.albumArtist;
        }
        this.albumArtist = str3;
        String str4 = this.album;
        if (str4 == null) {
            str4 = tagFields.album;
        }
        this.album = str4;
        String str5 = this.genre;
        if (str5 == null) {
            str5 = tagFields.genre;
        }
        this.genre = str5;
        String str6 = this.composer;
        if (str6 == null) {
            str6 = tagFields.composer;
        }
        this.composer = str6;
        Integer num = this.year;
        if (num == null) {
            num = tagFields.year;
        }
        this.year = num;
        Integer num2 = this.trackNumber;
        if (num2 == null) {
            num2 = tagFields.trackNumber;
        }
        this.trackNumber = num2;
        Integer num3 = this.trackTotal;
        if (num3 == null) {
            num3 = tagFields.trackTotal;
        }
        this.trackTotal = num3;
        Integer num4 = this.discNumber;
        if (num4 == null) {
            num4 = tagFields.discNumber;
        }
        this.discNumber = num4;
        String str7 = this.comment;
        if (str7 == null) {
            str7 = tagFields.comment;
        }
        this.comment = str7;
        String str8 = this.lyrics;
        if (str8 == null) {
            str8 = tagFields.lyrics;
        }
        this.lyrics = str8;
        Double d = this.replayGainTrack;
        if (d == null) {
            d = tagFields.replayGainTrack;
        }
        this.replayGainTrack = d;
        Double d2 = this.replayGainAlbum;
        if (d2 == null) {
            d2 = tagFields.replayGainAlbum;
        }
        this.replayGainAlbum = d2;
        Double d3 = this.peakTrack;
        if (d3 == null) {
            d3 = tagFields.peakTrack;
        }
        this.peakTrack = d3;
        Double d4 = this.r128Track;
        if (d4 == null) {
            d4 = tagFields.r128Track;
        }
        this.r128Track = d4;
        Double d5 = this.r128Album;
        if (d5 == null) {
            d5 = tagFields.r128Album;
        }
        this.r128Album = d5;
        this.hasArtwork = this.hasArtwork || tagFields.hasArtwork;
        if (this.artwork != null || (bArr = tagFields.artwork) == null) {
            return;
        }
        this.artwork = bArr;
        this.artworkRank = tagFields.artworkRank;
    }

    public final void offerArtwork(int i, byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return;
        }
        this.hasArtwork = true;
        if (this.wantArtwork) {
            int i2 = i != 0 ? i != 3 ? 0 : 2 : 1;
            if (i2 > this.artworkRank) {
                this.artwork = bArr;
                this.artworkRank = i2;
            }
        }
    }

    public final void offerFlacPicture(byte[] bArr) {
        try {
            MemSrc memSrc = new MemSrc(bArr);
            int u32be = (int) BytesKt.u32be(memSrc);
            memSrc.skip(BytesKt.u32be(memSrc));
            memSrc.skip(BytesKt.u32be(memSrc));
            memSrc.skip(16L);
            long u32be2 = BytesKt.u32be(memSrc);
            if (u32be2 > memSrc.getRemaining()) {
                return;
            }
            offerArtwork(u32be, memSrc.read((int) u32be2));
        } catch (IOException unused) {
        }
    }

    public final void takeLyrics(String str) {
        if (this.lyrics != null || str == null || StringsKt.isBlank(str)) {
            return;
        }
        this.lyrics = str;
    }

    public final void takePeakTrack(String str) {
        if (this.peakTrack == null) {
            Regex regex = TagParsing.plainNumber;
            this.peakTrack = TagParsing.number(TagParsingKt.trimSpaces(str));
        }
    }

    public final void takeTrack(String str) {
        if (str == null) {
            return;
        }
        Pair parsePair = TagParsing.parsePair(str);
        Integer num = (Integer) parsePair.first;
        Integer num2 = (Integer) parsePair.second;
        if (this.trackNumber == null) {
            if (num == null || num.intValue() <= 0) {
                num = null;
            }
            this.trackNumber = num;
        }
        if (this.trackTotal == null) {
            if (num2 == null || num2.intValue() <= 0) {
                num2 = null;
            }
            this.trackTotal = num2;
        }
    }

    public final void takeYear(String str) {
        int intValue;
        if (this.year != null || str == null) {
            return;
        }
        Integer parseYear = TagParsing.parseYear(str);
        if (parseYear == null || 1 > (intValue = parseYear.intValue()) || intValue >= 10000) {
            parseYear = null;
        }
        this.year = parseYear;
    }
}
