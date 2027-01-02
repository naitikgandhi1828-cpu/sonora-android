package androidx.media3.session.legacy;

import android.app.PendingIntent;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteCallbackList;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.media3.session.legacy.MediaSessionCompat$Callback;
import androidx.media3.session.legacy.MediaSessionManager;
import com.sonora.player.audio.PlaybackService;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public abstract class MediaSessionCompat$MediaSessionImplApi21 implements MediaSessionCompat$MediaSessionImpl {
    public MediaSessionCompat$Callback mCallback;
    public final ExtraSession mExtraSession;
    public MediaMetadataCompat mMetadata;
    public PlaybackStateCompat mPlaybackState;
    public ArrayList mQueue;
    public int mRepeatMode;
    public final MediaSession mSessionFwk;
    public final Bundle mSessionInfo;
    public int mShuffleMode;
    public final MediaSessionCompat$Token mToken;
    public final Object mLock = new Object();
    public final RemoteCallbackList mExtraControllerCallbacks = new RemoteCallbackList();

    public final class ExtraSession extends Binder implements IMediaSession {
        public static final /* synthetic */ int $r8$clinit = 0;
        public final AtomicReference mMediaSessionImplRef;

        public ExtraSession(MediaSessionCompat$MediaSessionImplApi29 mediaSessionCompat$MediaSessionImplApi29) {
            attachInterface(this, "android.support.v4.media.session.IMediaSession");
            this.mMediaSessionImplRef = new AtomicReference(mediaSessionCompat$MediaSessionImplApi29);
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final void addQueueItem(MediaDescriptionCompat mediaDescriptionCompat) {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final void addQueueItemAt(MediaDescriptionCompat mediaDescriptionCompat, int i) {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final void adjustVolume(int i, int i2) {
            throw new AssertionError();
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final void fastForward() {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final Bundle getExtras() {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final long getFlags() {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final PendingIntent getLaunchPendingIntent() {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final MediaMetadataCompat getMetadata() {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final String getPackageName() {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final PlaybackStateCompat getPlaybackState() {
            MediaSessionCompat$MediaSessionImplApi21 mediaSessionCompat$MediaSessionImplApi21 = (MediaSessionCompat$MediaSessionImplApi21) this.mMediaSessionImplRef.get();
            if (mediaSessionCompat$MediaSessionImplApi21 == null) {
                return null;
            }
            PlaybackStateCompat playbackStateCompat = mediaSessionCompat$MediaSessionImplApi21.mPlaybackState;
            MediaMetadataCompat mediaMetadataCompat = mediaSessionCompat$MediaSessionImplApi21.mMetadata;
            if (playbackStateCompat == null) {
                return playbackStateCompat;
            }
            long j = playbackStateCompat.mPosition;
            long j2 = -1;
            if (j == -1) {
                return playbackStateCompat;
            }
            int i = playbackStateCompat.mState;
            if (i != 3 && i != 4 && i != 5) {
                return playbackStateCompat;
            }
            if (playbackStateCompat.mUpdateTime <= 0) {
                return playbackStateCompat;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j3 = ((long) (playbackStateCompat.mSpeed * (elapsedRealtime - r6))) + j;
            if (mediaMetadataCompat != null && mediaMetadataCompat.mBundle.containsKey("android.media.metadata.DURATION")) {
                j2 = mediaMetadataCompat.mBundle.getLong("android.media.metadata.DURATION", 0L);
            }
            long j4 = (j2 < 0 || j3 <= j2) ? j3 < 0 ? 0L : j3 : j2;
            ArrayList arrayList = new ArrayList();
            AbstractCollection abstractCollection = playbackStateCompat.mCustomActions;
            if (abstractCollection != null) {
                arrayList.addAll(abstractCollection);
            }
            return new PlaybackStateCompat(playbackStateCompat.mState, j4, playbackStateCompat.mBufferedPosition, playbackStateCompat.mSpeed, playbackStateCompat.mActions, playbackStateCompat.mErrorCode, playbackStateCompat.mErrorMessage, elapsedRealtime, arrayList, playbackStateCompat.mActiveItemId, playbackStateCompat.mExtras);
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final List getQueue() {
            return null;
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final CharSequence getQueueTitle() {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final int getRatingType() {
            return 0;
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final int getRepeatMode() {
            MediaSessionCompat$MediaSessionImplApi21 mediaSessionCompat$MediaSessionImplApi21 = (MediaSessionCompat$MediaSessionImplApi21) this.mMediaSessionImplRef.get();
            if (mediaSessionCompat$MediaSessionImplApi21 != null) {
                return mediaSessionCompat$MediaSessionImplApi21.mRepeatMode;
            }
            return -1;
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final Bundle getSessionInfo() {
            Bundle bundle;
            MediaSessionCompat$MediaSessionImplApi21 mediaSessionCompat$MediaSessionImplApi21 = (MediaSessionCompat$MediaSessionImplApi21) this.mMediaSessionImplRef.get();
            if (mediaSessionCompat$MediaSessionImplApi21 == null || (bundle = mediaSessionCompat$MediaSessionImplApi21.mSessionInfo) == null) {
                return null;
            }
            return new Bundle(bundle);
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final int getShuffleMode() {
            MediaSessionCompat$MediaSessionImplApi21 mediaSessionCompat$MediaSessionImplApi21 = (MediaSessionCompat$MediaSessionImplApi21) this.mMediaSessionImplRef.get();
            if (mediaSessionCompat$MediaSessionImplApi21 != null) {
                return mediaSessionCompat$MediaSessionImplApi21.mShuffleMode;
            }
            return -1;
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final String getTag() {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final ParcelableVolumeInfo getVolumeAttributes() {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final boolean isCaptioningEnabled() {
            return false;
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final boolean isTransportControlEnabled() {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final void next() {
            throw new AssertionError();
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1598968902) {
                parcel2.getClass();
                parcel2.writeString("android.support.v4.media.session.IMediaSession");
                return true;
            }
            IMediaControllerCallback iMediaControllerCallback = null;
            IMediaControllerCallback iMediaControllerCallback2 = null;
            switch (i) {
                case 1:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    sendCommand(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? MediaSessionCompat$ResultReceiverWrapper.CREATOR.createFromParcel(parcel) : null);
                    parcel2.getClass();
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    boolean sendMediaButton = sendMediaButton(parcel.readInt() != 0 ? (KeyEvent) KeyEvent.CREATOR.createFromParcel(parcel) : null);
                    parcel2.getClass();
                    parcel2.writeNoException();
                    parcel2.writeInt(sendMediaButton ? 1 : 0);
                    return true;
                case 3:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    IBinder readStrongBinder = parcel.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                        if (queryLocalInterface == null || !(queryLocalInterface instanceof IMediaControllerCallback)) {
                            IMediaControllerCallback$Stub$Proxy iMediaControllerCallback$Stub$Proxy = new IMediaControllerCallback$Stub$Proxy();
                            iMediaControllerCallback$Stub$Proxy.mRemote = readStrongBinder;
                            iMediaControllerCallback2 = iMediaControllerCallback$Stub$Proxy;
                        } else {
                            iMediaControllerCallback2 = (IMediaControllerCallback) queryLocalInterface;
                        }
                    }
                    registerCallbackListener(iMediaControllerCallback2);
                    parcel2.getClass();
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    IBinder readStrongBinder2 = parcel.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                        if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof IMediaControllerCallback)) {
                            IMediaControllerCallback$Stub$Proxy iMediaControllerCallback$Stub$Proxy2 = new IMediaControllerCallback$Stub$Proxy();
                            iMediaControllerCallback$Stub$Proxy2.mRemote = readStrongBinder2;
                            iMediaControllerCallback = iMediaControllerCallback$Stub$Proxy2;
                        } else {
                            iMediaControllerCallback = (IMediaControllerCallback) queryLocalInterface2;
                        }
                    }
                    unregisterCallbackListener(iMediaControllerCallback);
                    parcel2.getClass();
                    parcel2.writeNoException();
                    return true;
                case OffsetKt.Right /* 5 */:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    boolean isTransportControlEnabled = isTransportControlEnabled();
                    parcel2.getClass();
                    parcel2.writeNoException();
                    parcel2.writeInt(isTransportControlEnabled ? 1 : 0);
                    return true;
                case OffsetKt.End /* 6 */:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    String packageName = getPackageName();
                    parcel2.getClass();
                    parcel2.writeNoException();
                    parcel2.writeString(packageName);
                    return true;
                case 7:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    String tag = getTag();
                    parcel2.getClass();
                    parcel2.writeNoException();
                    parcel2.writeString(tag);
                    return true;
                case 8:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    PendingIntent launchPendingIntent = getLaunchPendingIntent();
                    parcel2.getClass();
                    parcel2.writeNoException();
                    if (launchPendingIntent != null) {
                        parcel2.writeInt(1);
                        launchPendingIntent.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case OffsetKt.Start /* 9 */:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    long flags = getFlags();
                    parcel2.getClass();
                    parcel2.writeNoException();
                    parcel2.writeLong(flags);
                    return true;
                case OffsetKt.Left /* 10 */:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    ParcelableVolumeInfo volumeAttributes = getVolumeAttributes();
                    parcel2.getClass();
                    parcel2.writeNoException();
                    if (volumeAttributes != null) {
                        parcel2.writeInt(1);
                        volumeAttributes.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 11:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    int readInt = parcel.readInt();
                    int readInt2 = parcel.readInt();
                    parcel.readString();
                    adjustVolume(readInt, readInt2);
                    parcel2.getClass();
                    parcel2.writeNoException();
                    return true;
                case 12:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    int readInt3 = parcel.readInt();
                    int readInt4 = parcel.readInt();
                    parcel.readString();
                    setVolumeTo(readInt3, readInt4);
                    parcel2.getClass();
                    parcel2.writeNoException();
                    return true;
                case 13:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    play();
                    parcel2.getClass();
                    parcel2.writeNoException();
                    return true;
                case 14:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    playFromMediaId(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.getClass();
                    parcel2.writeNoException();
                    return true;
                case OffsetKt.Horizontal /* 15 */:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    playFromSearch(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.getClass();
                    parcel2.writeNoException();
                    return true;
                case 16:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    playFromUri(parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.getClass();
                    parcel2.writeNoException();
                    return true;
                case 17:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    skipToQueueItem(parcel.readLong());
                    parcel2.getClass();
                    parcel2.writeNoException();
                    return true;
                case 18:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    pause();
                    parcel2.getClass();
                    parcel2.writeNoException();
                    return true;
                case 19:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    stop();
                    parcel2.getClass();
                    parcel2.writeNoException();
                    return true;
                case 20:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    next();
                    parcel2.getClass();
                    parcel2.writeNoException();
                    return true;
                case 21:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    previous();
                    parcel2.getClass();
                    parcel2.writeNoException();
                    return true;
                case 22:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    fastForward();
                    parcel2.getClass();
                    parcel2.writeNoException();
                    return true;
                case 23:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    rewind();
                    parcel2.getClass();
                    parcel2.writeNoException();
                    return true;
                case 24:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    seekTo(parcel.readLong());
                    parcel2.getClass();
                    parcel2.writeNoException();
                    return true;
                case 25:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    rate(parcel.readInt() != 0 ? RatingCompat.CREATOR.createFromParcel(parcel) : null);
                    parcel2.getClass();
                    parcel2.writeNoException();
                    return true;
                case 26:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    sendCustomAction(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.getClass();
                    parcel2.writeNoException();
                    return true;
                case 27:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    MediaMetadataCompat metadata = getMetadata();
                    parcel2.getClass();
                    parcel2.writeNoException();
                    if (metadata != null) {
                        parcel2.writeInt(1);
                        parcel2.writeBundle(metadata.mBundle);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 28:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    PlaybackStateCompat playbackState = getPlaybackState();
                    parcel2.getClass();
                    parcel2.writeNoException();
                    if (playbackState != null) {
                        parcel2.writeInt(1);
                        playbackState.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 29:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    List queue = getQueue();
                    parcel2.getClass();
                    parcel2.writeNoException();
                    parcel2.writeTypedList(queue);
                    return true;
                case 30:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    CharSequence queueTitle = getQueueTitle();
                    parcel2.getClass();
                    parcel2.writeNoException();
                    if (queueTitle != null) {
                        parcel2.writeInt(1);
                        TextUtils.writeToParcel(queueTitle, parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 31:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    Bundle extras = getExtras();
                    parcel2.getClass();
                    parcel2.writeNoException();
                    if (extras != null) {
                        parcel2.writeInt(1);
                        extras.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 32:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    int ratingType = getRatingType();
                    parcel2.getClass();
                    parcel2.writeNoException();
                    parcel2.writeInt(ratingType);
                    return true;
                case 33:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    prepare();
                    parcel2.getClass();
                    parcel2.writeNoException();
                    return true;
                case 34:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    prepareFromMediaId(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.getClass();
                    parcel2.writeNoException();
                    return true;
                case 35:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    prepareFromSearch(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.getClass();
                    parcel2.writeNoException();
                    return true;
                case 36:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    prepareFromUri(parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.getClass();
                    parcel2.writeNoException();
                    return true;
                case 37:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    int repeatMode = getRepeatMode();
                    parcel2.getClass();
                    parcel2.writeNoException();
                    parcel2.writeInt(repeatMode);
                    return true;
                case 38:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    parcel2.getClass();
                    parcel2.writeNoException();
                    parcel2.writeInt(0);
                    return true;
                case 39:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    setRepeatMode(parcel.readInt());
                    parcel2.getClass();
                    parcel2.writeNoException();
                    return true;
                case 40:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    parcel.readInt();
                    parcel2.getClass();
                    parcel2.writeNoException();
                    return true;
                case 41:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    addQueueItem(parcel.readInt() != 0 ? MediaDescriptionCompat.CREATOR.createFromParcel(parcel) : null);
                    parcel2.getClass();
                    parcel2.writeNoException();
                    return true;
                case 42:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    addQueueItemAt(parcel.readInt() != 0 ? MediaDescriptionCompat.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
                    parcel2.getClass();
                    parcel2.writeNoException();
                    return true;
                case 43:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    removeQueueItem(parcel.readInt() != 0 ? MediaDescriptionCompat.CREATOR.createFromParcel(parcel) : null);
                    parcel2.getClass();
                    parcel2.writeNoException();
                    return true;
                case 44:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    removeQueueItemAt(parcel.readInt());
                    parcel2.getClass();
                    parcel2.writeNoException();
                    return true;
                case 45:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    boolean isCaptioningEnabled = isCaptioningEnabled();
                    parcel2.getClass();
                    parcel2.writeNoException();
                    parcel2.writeInt(isCaptioningEnabled ? 1 : 0);
                    return true;
                case 46:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    setCaptioningEnabled(parcel.readInt() != 0);
                    parcel2.getClass();
                    parcel2.writeNoException();
                    return true;
                case 47:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    int shuffleMode = getShuffleMode();
                    parcel2.getClass();
                    parcel2.writeNoException();
                    parcel2.writeInt(shuffleMode);
                    return true;
                case 48:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    setShuffleMode(parcel.readInt());
                    parcel2.getClass();
                    parcel2.writeNoException();
                    return true;
                case 49:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    setPlaybackSpeed(parcel.readFloat());
                    parcel2.getClass();
                    parcel2.writeNoException();
                    return true;
                case 50:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    Bundle sessionInfo = getSessionInfo();
                    parcel2.getClass();
                    parcel2.writeNoException();
                    if (sessionInfo != null) {
                        parcel2.writeInt(1);
                        sessionInfo.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 51:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    rateWithExtras(parcel.readInt() != 0 ? RatingCompat.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.getClass();
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final void pause() {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final void play() {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final void playFromMediaId(String str, Bundle bundle) {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final void playFromSearch(String str, Bundle bundle) {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final void playFromUri(Uri uri, Bundle bundle) {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final void prepare() {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final void prepareFromMediaId(String str, Bundle bundle) {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final void prepareFromSearch(String str, Bundle bundle) {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final void prepareFromUri(Uri uri, Bundle bundle) {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final void previous() {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final void rate(RatingCompat ratingCompat) {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final void rateWithExtras(RatingCompat ratingCompat, Bundle bundle) {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final void registerCallbackListener(IMediaControllerCallback iMediaControllerCallback) {
            MediaSessionCompat$MediaSessionImplApi21 mediaSessionCompat$MediaSessionImplApi21 = (MediaSessionCompat$MediaSessionImplApi21) this.mMediaSessionImplRef.get();
            if (mediaSessionCompat$MediaSessionImplApi21 == null || iMediaControllerCallback == null) {
                return;
            }
            mediaSessionCompat$MediaSessionImplApi21.mExtraControllerCallbacks.register(iMediaControllerCallback, new MediaSessionManager.RemoteUserInfo(Binder.getCallingPid(), Binder.getCallingUid(), "android.media.session.MediaController"));
            synchronized (mediaSessionCompat$MediaSessionImplApi21.mLock) {
            }
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final void removeQueueItem(MediaDescriptionCompat mediaDescriptionCompat) {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final void removeQueueItemAt(int i) {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final void rewind() {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final void seekTo(long j) {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final void sendCommand(String str, Bundle bundle, MediaSessionCompat$ResultReceiverWrapper mediaSessionCompat$ResultReceiverWrapper) {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final void sendCustomAction(String str, Bundle bundle) {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final boolean sendMediaButton(KeyEvent keyEvent) {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final void setCaptioningEnabled(boolean z) {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final void setPlaybackSpeed(float f) {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final void setRepeatMode(int i) {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final void setShuffleMode(int i) {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final void setVolumeTo(int i, int i2) {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final void skipToQueueItem(long j) {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final void stop() {
            throw new AssertionError();
        }

        @Override // androidx.media3.session.legacy.IMediaSession
        public final void unregisterCallbackListener(IMediaControllerCallback iMediaControllerCallback) {
            MediaSessionCompat$MediaSessionImplApi21 mediaSessionCompat$MediaSessionImplApi21 = (MediaSessionCompat$MediaSessionImplApi21) this.mMediaSessionImplRef.get();
            if (mediaSessionCompat$MediaSessionImplApi21 == null || iMediaControllerCallback == null) {
                return;
            }
            mediaSessionCompat$MediaSessionImplApi21.mExtraControllerCallbacks.unregister(iMediaControllerCallback);
            Binder.getCallingPid();
            Binder.getCallingUid();
            synchronized (mediaSessionCompat$MediaSessionImplApi21.mLock) {
            }
        }
    }

    public MediaSessionCompat$MediaSessionImplApi21(PlaybackService playbackService, String str, Bundle bundle) {
        MediaSession createFwkMediaSession = createFwkMediaSession(playbackService, str, bundle);
        this.mSessionFwk = createFwkMediaSession;
        ExtraSession extraSession = new ExtraSession((MediaSessionCompat$MediaSessionImplApi29) this);
        this.mExtraSession = extraSession;
        this.mToken = new MediaSessionCompat$Token(createFwkMediaSession.getSessionToken(), extraSession);
        this.mSessionInfo = bundle;
        createFwkMediaSession.setFlags(3);
    }

    public abstract MediaSession createFwkMediaSession(PlaybackService playbackService, String str, Bundle bundle);

    @Override // androidx.media3.session.legacy.MediaSessionCompat$MediaSessionImpl
    public final MediaSessionCompat$Callback getCallback() {
        MediaSessionCompat$Callback mediaSessionCompat$Callback;
        synchronized (this.mLock) {
            mediaSessionCompat$Callback = this.mCallback;
        }
        return mediaSessionCompat$Callback;
    }

    public final void setCallback(MediaSessionCompat$Callback mediaSessionCompat$Callback, Handler handler) {
        synchronized (this.mLock) {
            try {
                this.mCallback = mediaSessionCompat$Callback;
                this.mSessionFwk.setCallback(mediaSessionCompat$Callback == null ? null : (MediaSessionCompat$Callback.MediaSessionCallbackApi21) mediaSessionCompat$Callback.mCallbackFwk, handler);
                if (mediaSessionCompat$Callback != null) {
                    mediaSessionCompat$Callback.setSessionImpl(this, handler);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
