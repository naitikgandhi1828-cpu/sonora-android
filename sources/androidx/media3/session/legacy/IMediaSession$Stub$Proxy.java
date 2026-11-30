package androidx.media3.session.legacy;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.view.KeyEvent;
import androidx.media3.session.legacy.MediaSessionCompat$MediaSessionImplApi21;
import java.util.List;

/* loaded from: classes.dex */
public final class IMediaSession$Stub$Proxy implements IMediaSession {
    public IBinder mRemote;

    @Override // androidx.media3.session.legacy.IMediaSession
    public final void addQueueItemAt(MediaDescriptionCompat mediaDescriptionCompat, int i) {
        throw null;
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final void adjustVolume(int i, int i2) {
        throw null;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.mRemote;
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final void fastForward() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (!this.mRemote.transact(22, obtain, obtain2, 0)) {
                int i = MediaSessionCompat$MediaSessionImplApi21.ExtraSession.$r8$clinit;
            }
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final Bundle getExtras() {
        throw null;
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final long getFlags() {
        throw null;
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final MediaMetadataCompat getMetadata() {
        throw null;
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final String getPackageName() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (!this.mRemote.transact(6, obtain, obtain2, 0)) {
                int i = MediaSessionCompat$MediaSessionImplApi21.ExtraSession.$r8$clinit;
            }
            obtain2.readException();
            return obtain2.readString();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final PlaybackStateCompat getPlaybackState() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (!this.mRemote.transact(28, obtain, obtain2, 0)) {
                int i = MediaSessionCompat$MediaSessionImplApi21.ExtraSession.$r8$clinit;
            }
            obtain2.readException();
            return obtain2.readInt() != 0 ? PlaybackStateCompat.CREATOR.createFromParcel(obtain2) : null;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final List getQueue() {
        throw null;
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final CharSequence getQueueTitle() {
        throw null;
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final int getRatingType() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (!this.mRemote.transact(32, obtain, obtain2, 0)) {
                int i = MediaSessionCompat$MediaSessionImplApi21.ExtraSession.$r8$clinit;
            }
            obtain2.readException();
            return obtain2.readInt();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final int getRepeatMode() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (!this.mRemote.transact(37, obtain, obtain2, 0)) {
                int i = MediaSessionCompat$MediaSessionImplApi21.ExtraSession.$r8$clinit;
            }
            obtain2.readException();
            return obtain2.readInt();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final int getShuffleMode() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (!this.mRemote.transact(47, obtain, obtain2, 0)) {
                int i = MediaSessionCompat$MediaSessionImplApi21.ExtraSession.$r8$clinit;
            }
            obtain2.readException();
            return obtain2.readInt();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final ParcelableVolumeInfo getVolumeAttributes() {
        throw null;
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final boolean isCaptioningEnabled() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (!this.mRemote.transact(45, obtain, obtain2, 0)) {
                int i = MediaSessionCompat$MediaSessionImplApi21.ExtraSession.$r8$clinit;
            }
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final void next() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (!this.mRemote.transact(20, obtain, obtain2, 0)) {
                int i = MediaSessionCompat$MediaSessionImplApi21.ExtraSession.$r8$clinit;
            }
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final void pause() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (!this.mRemote.transact(18, obtain, obtain2, 0)) {
                int i = MediaSessionCompat$MediaSessionImplApi21.ExtraSession.$r8$clinit;
            }
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final void play() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (!this.mRemote.transact(13, obtain, obtain2, 0)) {
                int i = MediaSessionCompat$MediaSessionImplApi21.ExtraSession.$r8$clinit;
            }
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final void playFromMediaId(String str, Bundle bundle) {
        throw null;
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final void playFromSearch(String str, Bundle bundle) {
        throw null;
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final void playFromUri(Uri uri, Bundle bundle) {
        throw null;
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final void prepare() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (!this.mRemote.transact(33, obtain, obtain2, 0)) {
                int i = MediaSessionCompat$MediaSessionImplApi21.ExtraSession.$r8$clinit;
            }
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final void prepareFromMediaId(String str, Bundle bundle) {
        throw null;
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final void prepareFromSearch(String str, Bundle bundle) {
        throw null;
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final void prepareFromUri(Uri uri, Bundle bundle) {
        throw null;
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final void previous() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (!this.mRemote.transact(21, obtain, obtain2, 0)) {
                int i = MediaSessionCompat$MediaSessionImplApi21.ExtraSession.$r8$clinit;
            }
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final void registerCallbackListener(IMediaControllerCallback iMediaControllerCallback) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            obtain.writeStrongBinder((MediaControllerCompat$MediaControllerImplApi21$ExtraCallback) iMediaControllerCallback);
            if (!this.mRemote.transact(3, obtain, obtain2, 0)) {
                int i = MediaSessionCompat$MediaSessionImplApi21.ExtraSession.$r8$clinit;
            }
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final void removeQueueItem(MediaDescriptionCompat mediaDescriptionCompat) {
        throw null;
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final void rewind() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (!this.mRemote.transact(23, obtain, obtain2, 0)) {
                int i = MediaSessionCompat$MediaSessionImplApi21.ExtraSession.$r8$clinit;
            }
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final void seekTo(long j) {
        throw null;
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final void sendCommand(String str, Bundle bundle, MediaSessionCompat$ResultReceiverWrapper mediaSessionCompat$ResultReceiverWrapper) {
        throw null;
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final void sendCustomAction(String str, Bundle bundle) {
        throw null;
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final boolean sendMediaButton(KeyEvent keyEvent) {
        throw null;
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final void setPlaybackSpeed(float f) {
        throw null;
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final void setRepeatMode(int i) {
        throw null;
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final void setShuffleMode(int i) {
        throw null;
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final void setVolumeTo(int i, int i2) {
        throw null;
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final void skipToQueueItem(long j) {
        throw null;
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final void stop() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (!this.mRemote.transact(19, obtain, obtain2, 0)) {
                int i = MediaSessionCompat$MediaSessionImplApi21.ExtraSession.$r8$clinit;
            }
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // androidx.media3.session.legacy.IMediaSession
    public final void unregisterCallbackListener(IMediaControllerCallback iMediaControllerCallback) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            obtain.writeStrongBinder((MediaControllerCompat$MediaControllerImplApi21$ExtraCallback) iMediaControllerCallback);
            if (!this.mRemote.transact(4, obtain, obtain2, 0)) {
                int i = MediaSessionCompat$MediaSessionImplApi21.ExtraSession.$r8$clinit;
            }
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}
