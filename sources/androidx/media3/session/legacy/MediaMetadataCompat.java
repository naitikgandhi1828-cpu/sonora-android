package androidx.media3.session.legacy;

import android.media.MediaMetadata;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.collection.ArrayMap;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.versionedparcelable.ParcelImpl;
import coil.ImageLoader$Builder;

/* loaded from: classes.dex */
public final class MediaMetadataCompat implements Parcelable {
    public static final Parcelable.Creator<MediaMetadataCompat> CREATOR;
    public static final ArrayMap METADATA_KEYS_TYPE;
    public static final String[] PREFERRED_DESCRIPTION_ORDER;
    public final Bundle mBundle;
    public MediaMetadata mMetadataFwk;

    static {
        ArrayMap arrayMap = new ArrayMap(0);
        METADATA_KEYS_TYPE = arrayMap;
        Scale$$ExternalSyntheticOutline0.m(1, arrayMap, "android.media.metadata.TITLE", 1, "android.media.metadata.ARTIST");
        Scale$$ExternalSyntheticOutline0.m(0, arrayMap, "android.media.metadata.DURATION", 1, "android.media.metadata.ALBUM");
        Scale$$ExternalSyntheticOutline0.m(1, arrayMap, "android.media.metadata.AUTHOR", 1, "android.media.metadata.WRITER");
        Scale$$ExternalSyntheticOutline0.m(1, arrayMap, "android.media.metadata.COMPOSER", 1, "android.media.metadata.COMPILATION");
        Scale$$ExternalSyntheticOutline0.m(1, arrayMap, "android.media.metadata.DATE", 0, "android.media.metadata.YEAR");
        Scale$$ExternalSyntheticOutline0.m(1, arrayMap, "android.media.metadata.GENRE", 0, "android.media.metadata.TRACK_NUMBER");
        Scale$$ExternalSyntheticOutline0.m(0, arrayMap, "android.media.metadata.NUM_TRACKS", 0, "android.media.metadata.DISC_NUMBER");
        Scale$$ExternalSyntheticOutline0.m(1, arrayMap, "android.media.metadata.ALBUM_ARTIST", 2, "android.media.metadata.ART");
        Scale$$ExternalSyntheticOutline0.m(1, arrayMap, "android.media.metadata.ART_URI", 2, "android.media.metadata.ALBUM_ART");
        Scale$$ExternalSyntheticOutline0.m(1, arrayMap, "android.media.metadata.ALBUM_ART_URI", 3, "android.media.metadata.USER_RATING");
        Scale$$ExternalSyntheticOutline0.m(3, arrayMap, "android.media.metadata.RATING", 1, "android.media.metadata.DISPLAY_TITLE");
        Scale$$ExternalSyntheticOutline0.m(1, arrayMap, "android.media.metadata.DISPLAY_SUBTITLE", 1, "android.media.metadata.DISPLAY_DESCRIPTION");
        Scale$$ExternalSyntheticOutline0.m(2, arrayMap, "android.media.metadata.DISPLAY_ICON", 1, "android.media.metadata.DISPLAY_ICON_URI");
        Scale$$ExternalSyntheticOutline0.m(1, arrayMap, "android.media.metadata.MEDIA_ID", 0, "android.media.metadata.BT_FOLDER_TYPE");
        Scale$$ExternalSyntheticOutline0.m(1, arrayMap, "android.media.metadata.MEDIA_URI", 0, "android.media.metadata.ADVERTISEMENT");
        arrayMap.put("android.media.metadata.DOWNLOAD_STATUS", 0);
        PREFERRED_DESCRIPTION_ORDER = new String[]{"android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.ALBUM", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.WRITER", "android.media.metadata.AUTHOR", "android.media.metadata.COMPOSER"};
        CREATOR = new ParcelImpl.AnonymousClass1(19);
    }

    public MediaMetadataCompat(Bundle bundle) {
        Bundle bundle2 = new Bundle(bundle);
        this.mBundle = bundle2;
        ImageLoader$Builder.ensureClassLoader(bundle2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.mBundle);
    }

    public MediaMetadataCompat(Parcel parcel) {
        Bundle readBundle = parcel.readBundle(ImageLoader$Builder.class.getClassLoader());
        readBundle.getClass();
        this.mBundle = readBundle;
    }
}
