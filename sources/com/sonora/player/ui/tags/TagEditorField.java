package com.sonora.player.ui.tags;

import androidx.compose.foundation.layout.OffsetKt;
import coil.network.HttpException;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.library.Track;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class TagEditorField {
    public static final /* synthetic */ EnumEntriesList $ENTRIES;
    public static final /* synthetic */ TagEditorField[] $VALUES;
    public static final TagEditorField album;
    public static final TagEditorField albumArtist;
    public static final TagEditorField artist;
    public static final TagEditorField comment;
    public static final TagEditorField composer;
    public static final TagEditorField discNumber;
    public static final TagEditorField genre;
    public static final TagEditorField lyrics;
    public static final TagEditorField title;
    public static final TagEditorField trackNumber;
    public static final TagEditorField trackTotal;
    public static final TagEditorField year;

    static {
        TagEditorField tagEditorField = new TagEditorField("title", 0);
        title = tagEditorField;
        TagEditorField tagEditorField2 = new TagEditorField("artist", 1);
        artist = tagEditorField2;
        TagEditorField tagEditorField3 = new TagEditorField("composer", 2);
        composer = tagEditorField3;
        TagEditorField tagEditorField4 = new TagEditorField("trackNumber", 3);
        trackNumber = tagEditorField4;
        TagEditorField tagEditorField5 = new TagEditorField("trackTotal", 4);
        trackTotal = tagEditorField5;
        TagEditorField tagEditorField6 = new TagEditorField("album", 5);
        album = tagEditorField6;
        TagEditorField tagEditorField7 = new TagEditorField("albumArtist", 6);
        albumArtist = tagEditorField7;
        TagEditorField tagEditorField8 = new TagEditorField("genre", 7);
        genre = tagEditorField8;
        TagEditorField tagEditorField9 = new TagEditorField("year", 8);
        year = tagEditorField9;
        TagEditorField tagEditorField10 = new TagEditorField("discNumber", 9);
        discNumber = tagEditorField10;
        TagEditorField tagEditorField11 = new TagEditorField("comment", 10);
        comment = tagEditorField11;
        TagEditorField tagEditorField12 = new TagEditorField("lyrics", 11);
        lyrics = tagEditorField12;
        TagEditorField[] tagEditorFieldArr = {tagEditorField, tagEditorField2, tagEditorField3, tagEditorField4, tagEditorField5, tagEditorField6, tagEditorField7, tagEditorField8, tagEditorField9, tagEditorField10, tagEditorField11, tagEditorField12};
        $VALUES = tagEditorFieldArr;
        $ENTRIES = new EnumEntriesList(tagEditorFieldArr);
    }

    public static TagEditorField valueOf(String str) {
        return (TagEditorField) Enum.valueOf(TagEditorField.class, str);
    }

    public static TagEditorField[] values() {
        return (TagEditorField[]) $VALUES.clone();
    }

    public final String getLabel() {
        switch (ordinal()) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return "Title";
            case 1:
                return "Artist";
            case 2:
                return "Composer";
            case 3:
                return "Track #";
            case 4:
                return "Track Count";
            case OffsetKt.Right /* 5 */:
                return "Album";
            case OffsetKt.End /* 6 */:
                return "Album Artist";
            case 7:
                return "Genre";
            case 8:
                return "Year";
            case OffsetKt.Start /* 9 */:
                return "Disc #";
            case OffsetKt.Left /* 10 */:
                return "Comment";
            case 11:
                return "Lyrics";
            default:
                throw new HttpException();
        }
    }

    public final boolean isNumeric() {
        return this == year || this == trackNumber || this == trackTotal || this == discNumber;
    }

    public final String value(Track track) {
        String num;
        Intrinsics.checkNotNullParameter(track, "track");
        switch (ordinal()) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return track.title;
            case 1:
                return track.artist;
            case 2:
                return track.composer;
            case 3:
                Integer num2 = track.trackNumber;
                if (num2 == null || (num = num2.toString()) == null) {
                    return "";
                }
                break;
            case 4:
                Integer num3 = track.trackTotal;
                if (num3 == null || (num = num3.toString()) == null) {
                    return "";
                }
                break;
            case OffsetKt.Right /* 5 */:
                return track.album;
            case OffsetKt.End /* 6 */:
                return track.albumArtist;
            case 7:
                return track.genre;
            case 8:
                Integer num4 = track.year;
                if (num4 == null || (num = num4.toString()) == null) {
                    return "";
                }
                break;
            case OffsetKt.Start /* 9 */:
                Integer num5 = track.discNumber;
                if (num5 == null || (num = num5.toString()) == null) {
                    return "";
                }
                break;
            case OffsetKt.Left /* 10 */:
                return track.comment;
            case 11:
                num = track.lyrics;
                if (num == null) {
                    return "";
                }
                break;
            default:
                throw new HttpException();
        }
        return num;
    }
}
