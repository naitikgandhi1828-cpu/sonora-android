package androidx.media3.extractor.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Util;
import kotlin.io.CloseableKt;
import kotlin.time.DurationKt;

/* loaded from: classes.dex */
public class VorbisComment implements Metadata.Entry {
    public static final Parcelable.Creator<VorbisComment> CREATOR = new Metadata.AnonymousClass1(22);
    public final String key;
    public final String value;

    public VorbisComment(String str, String str2) {
        this.key = CloseableKt.toUpperCase(str);
        this.value = str2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        VorbisComment vorbisComment = (VorbisComment) obj;
        return this.key.equals(vorbisComment.key) && this.value.equals(vorbisComment.value);
    }

    public final int hashCode() {
        return this.value.hashCode() + Scale$$ExternalSyntheticOutline0.m(527, 31, this.key);
    }

    @Override // androidx.media3.common.Metadata.Entry
    public final void populateMediaMetadata(MediaMetadata.Builder builder) {
        String str;
        String str2 = this.key;
        str2.getClass();
        str = this.value;
        switch (str2) {
            case "TOTALTRACKS":
                Integer tryParse = DurationKt.tryParse(str);
                if (tryParse != null) {
                    builder.totalTrackCount = tryParse;
                    break;
                }
                break;
            case "TOTALDISCS":
                Integer tryParse2 = DurationKt.tryParse(str);
                if (tryParse2 != null) {
                    builder.totalDiscCount = tryParse2;
                    break;
                }
                break;
            case "TRACKNUMBER":
                Integer tryParse3 = DurationKt.tryParse(str);
                if (tryParse3 != null) {
                    builder.trackNumber = tryParse3;
                    break;
                }
                break;
            case "ALBUM":
                builder.albumTitle = str;
                break;
            case "GENRE":
                builder.genre = str;
                break;
            case "TITLE":
                builder.title = str;
                break;
            case "DESCRIPTION":
                builder.description = str;
                break;
            case "DISCNUMBER":
                Integer tryParse4 = DurationKt.tryParse(str);
                if (tryParse4 != null) {
                    builder.discNumber = tryParse4;
                    break;
                }
                break;
            case "ALBUMARTIST":
                builder.albumArtist = str;
                break;
            case "ARTIST":
                builder.artist = str;
                break;
        }
    }

    public final String toString() {
        return "VC: " + this.key + "=" + this.value;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.key);
        parcel.writeString(this.value);
    }

    public VorbisComment(Parcel parcel) {
        String readString = parcel.readString();
        int i = Util.SDK_INT;
        this.key = readString;
        this.value = parcel.readString();
    }
}
