package androidx.media3.session.legacy;

import android.os.IBinder;
import android.os.Parcel;
import java.util.List;

/* loaded from: classes.dex */
public final class IMediaControllerCallback$Stub$Proxy implements IMediaControllerCallback {
    public IBinder mRemote;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.mRemote;
    }

    @Override // androidx.media3.session.legacy.IMediaControllerCallback
    public final void onMetadataChanged(MediaMetadataCompat mediaMetadataCompat) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            if (mediaMetadataCompat != null) {
                obtain.writeInt(1);
                obtain.writeBundle(mediaMetadataCompat.mBundle);
            } else {
                obtain.writeInt(0);
            }
            if (!this.mRemote.transact(4, obtain, null, 1)) {
                int i = MediaControllerCompat$MediaControllerImplApi21$ExtraCallback.$r8$clinit;
            }
            obtain.recycle();
        } catch (Throwable th) {
            obtain.recycle();
            throw th;
        }
    }

    @Override // androidx.media3.session.legacy.IMediaControllerCallback
    public final void onPlaybackStateChanged(PlaybackStateCompat playbackStateCompat) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            if (playbackStateCompat != null) {
                obtain.writeInt(1);
                playbackStateCompat.writeToParcel(obtain, 0);
            } else {
                obtain.writeInt(0);
            }
            if (!this.mRemote.transact(3, obtain, null, 1)) {
                int i = MediaControllerCompat$MediaControllerImplApi21$ExtraCallback.$r8$clinit;
            }
            obtain.recycle();
        } catch (Throwable th) {
            obtain.recycle();
            throw th;
        }
    }

    @Override // androidx.media3.session.legacy.IMediaControllerCallback
    public final void onQueueChanged(List list) {
        throw null;
    }

    @Override // androidx.media3.session.legacy.IMediaControllerCallback
    public final void onQueueTitleChanged(CharSequence charSequence) {
        throw null;
    }

    @Override // androidx.media3.session.legacy.IMediaControllerCallback
    public final void onRepeatModeChanged(int i) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            obtain.writeInt(i);
            if (!this.mRemote.transact(9, obtain, null, 1)) {
                int i2 = MediaControllerCompat$MediaControllerImplApi21$ExtraCallback.$r8$clinit;
            }
        } finally {
            obtain.recycle();
        }
    }

    @Override // androidx.media3.session.legacy.IMediaControllerCallback
    public final void onSessionDestroyed() {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            if (!this.mRemote.transact(2, obtain, null, 1)) {
                int i = MediaControllerCompat$MediaControllerImplApi21$ExtraCallback.$r8$clinit;
            }
        } finally {
            obtain.recycle();
        }
    }

    @Override // androidx.media3.session.legacy.IMediaControllerCallback
    public final void onShuffleModeChanged(int i) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            obtain.writeInt(i);
            if (!this.mRemote.transact(12, obtain, null, 1)) {
                int i2 = MediaControllerCompat$MediaControllerImplApi21$ExtraCallback.$r8$clinit;
            }
        } finally {
            obtain.recycle();
        }
    }

    @Override // androidx.media3.session.legacy.IMediaControllerCallback
    public final void onVolumeInfoChanged(ParcelableVolumeInfo parcelableVolumeInfo) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
            obtain.writeInt(1);
            parcelableVolumeInfo.writeToParcel(obtain, 0);
            if (!this.mRemote.transact(8, obtain, null, 1)) {
                int i = MediaControllerCompat$MediaControllerImplApi21$ExtraCallback.$r8$clinit;
            }
        } finally {
            obtain.recycle();
        }
    }
}
