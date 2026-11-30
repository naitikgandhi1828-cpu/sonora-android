package androidx.media3.session.legacy;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
import androidx.versionedparcelable.VersionedParcelable;

/* loaded from: classes.dex */
public final class MediaSessionCompat$Token implements Parcelable {
    public static final Parcelable.Creator<MediaSessionCompat$Token> CREATOR = new ParcelImpl.AnonymousClass1(22);
    public IMediaSession mExtraBinder;
    public final Object mInner;
    public final Object mLock = new Object();
    public VersionedParcelable mSession2Token = null;

    public MediaSessionCompat$Token(Object obj, IMediaSession iMediaSession) {
        this.mInner = obj;
        this.mExtraBinder = iMediaSession;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaSessionCompat$Token)) {
            return false;
        }
        MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) obj;
        Object obj2 = this.mInner;
        if (obj2 == null) {
            return mediaSessionCompat$Token.mInner == null;
        }
        Object obj3 = mediaSessionCompat$Token.mInner;
        if (obj3 == null) {
            return false;
        }
        return obj2.equals(obj3);
    }

    public final IMediaSession getExtraBinder() {
        IMediaSession iMediaSession;
        synchronized (this.mLock) {
            iMediaSession = this.mExtraBinder;
        }
        return iMediaSession;
    }

    public final int hashCode() {
        Object obj = this.mInner;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable((Parcelable) this.mInner, i);
    }
}
