package androidx.media3.session.legacy;

import android.content.Intent;
import android.media.Rating;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.ResultReceiver;
import android.util.Log;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.core.util.Pair;
import androidx.media3.exoplayer.drm.DefaultDrmSession;
import androidx.media3.session.legacy.MediaBrowserServiceCompat;
import androidx.versionedparcelable.ParcelImpl;
import androidx.versionedparcelable.VersionedParcelable;
import coil.ImageLoader$Builder;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public abstract class MediaSessionCompat$Callback {
    public Object mCallbackFwk;
    public Object mCallbackHandler;
    public final Object mLock;
    public Object mSessionImpl;

    public final class MediaSessionCallbackApi21 extends MediaSession.Callback {
        public MediaSessionCallbackApi21() {
        }

        public final MediaSessionCompat$MediaSessionImplApi21 getSessionImplIfCallbackIsSet() {
            MediaSessionCompat$MediaSessionImplApi21 mediaSessionCompat$MediaSessionImplApi21;
            synchronized (MediaSessionCompat$Callback.this.mLock) {
                mediaSessionCompat$MediaSessionImplApi21 = (MediaSessionCompat$MediaSessionImplApi21) ((WeakReference) MediaSessionCompat$Callback.this.mSessionImpl).get();
            }
            if (mediaSessionCompat$MediaSessionImplApi21 == null || MediaSessionCompat$Callback.this != mediaSessionCompat$MediaSessionImplApi21.getCallback()) {
                return null;
            }
            return mediaSessionCompat$MediaSessionImplApi21;
        }

        @Override // android.media.session.MediaSession.Callback
        public final void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
            VersionedParcelable versionedParcelable;
            MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
            if (sessionImplIfCallbackIsSet == null) {
                return;
            }
            ImageLoader$Builder.ensureClassLoader(bundle);
            MediaSessionCompat$QueueItem mediaSessionCompat$QueueItem = null;
            IBinder asBinder = null;
            mediaSessionCompat$QueueItem = null;
            try {
                if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                    if (resultReceiver != null) {
                        Bundle bundle2 = new Bundle();
                        MediaSessionCompat$Token mediaSessionCompat$Token = sessionImplIfCallbackIsSet.mToken;
                        IMediaSession extraBinder = mediaSessionCompat$Token.getExtraBinder();
                        if (extraBinder != null) {
                            asBinder = extraBinder.asBinder();
                        }
                        bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", asBinder);
                        synchronized (mediaSessionCompat$Token.mLock) {
                            versionedParcelable = mediaSessionCompat$Token.mSession2Token;
                        }
                        if (versionedParcelable != null) {
                            Bundle bundle3 = new Bundle();
                            bundle3.putParcelable("a", new ParcelImpl(versionedParcelable));
                            bundle2.putParcelable("android.support.v4.media.session.SESSION_TOKEN2", bundle3);
                        }
                        resultReceiver.send(0, bundle2);
                    }
                } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                    if (bundle != null) {
                        MediaSessionCompat$Callback.this.onAddQueueItem((MediaDescriptionCompat) MathKt.convert(bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), MediaDescriptionCompat.CREATOR));
                    }
                } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                    if (bundle != null) {
                        MediaSessionCompat$Callback.this.onAddQueueItem((MediaDescriptionCompat) MathKt.convert(bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), MediaDescriptionCompat.CREATOR), bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX"));
                    }
                } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                    if (bundle != null) {
                        MediaSessionCompat$Callback.this.onRemoveQueueItem((MediaDescriptionCompat) MathKt.convert(bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), MediaDescriptionCompat.CREATOR));
                    }
                } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                    ArrayList arrayList = sessionImplIfCallbackIsSet.mQueue;
                    if (arrayList != null && bundle != null) {
                        int i = bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1);
                        if (i >= 0 && i < arrayList.size()) {
                            mediaSessionCompat$QueueItem = (MediaSessionCompat$QueueItem) arrayList.get(i);
                        }
                        if (mediaSessionCompat$QueueItem != null) {
                            MediaSessionCompat$Callback.this.onRemoveQueueItem(mediaSessionCompat$QueueItem.mDescription);
                        }
                    }
                } else {
                    MediaSessionCompat$Callback.this.onCommand(str, bundle, resultReceiver);
                }
            } catch (BadParcelableException unused) {
                Log.e("MediaSessionCompat", "Could not unparcel the extra data.");
            }
            sessionImplIfCallbackIsSet.getClass();
        }

        @Override // android.media.session.MediaSession.Callback
        public final void onCustomAction(String str, Bundle bundle) {
            MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
            if (sessionImplIfCallbackIsSet == null) {
                return;
            }
            ImageLoader$Builder.ensureClassLoader(bundle);
            try {
                boolean equals = str.equals("android.support.v4.media.session.action.PLAY_FROM_URI");
                MediaSessionCompat$Callback mediaSessionCompat$Callback = MediaSessionCompat$Callback.this;
                if (equals) {
                    if (bundle != null) {
                        Uri uri = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                        Bundle bundle2 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                        ImageLoader$Builder.ensureClassLoader(bundle2);
                        mediaSessionCompat$Callback.onPlayFromUri(uri, bundle2);
                    }
                } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                    mediaSessionCompat$Callback.onPrepare();
                } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                    if (bundle != null) {
                        String string = bundle.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID");
                        Bundle bundle3 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                        ImageLoader$Builder.ensureClassLoader(bundle3);
                        mediaSessionCompat$Callback.onPrepareFromMediaId(string, bundle3);
                    }
                } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                    if (bundle != null) {
                        String string2 = bundle.getString("android.support.v4.media.session.action.ARGUMENT_QUERY");
                        Bundle bundle4 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                        ImageLoader$Builder.ensureClassLoader(bundle4);
                        mediaSessionCompat$Callback.onPrepareFromSearch(string2, bundle4);
                    }
                } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                    if (bundle != null) {
                        Uri uri2 = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                        Bundle bundle5 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                        ImageLoader$Builder.ensureClassLoader(bundle5);
                        mediaSessionCompat$Callback.onPrepareFromUri(uri2, bundle5);
                    }
                } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                    if (bundle != null) {
                        bundle.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                        mediaSessionCompat$Callback.getClass();
                    }
                } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                    if (bundle != null) {
                        mediaSessionCompat$Callback.onSetRepeatMode(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                    }
                } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                    if (bundle != null) {
                        mediaSessionCompat$Callback.onSetShuffleMode(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                    }
                } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                    if (bundle != null) {
                        RatingCompat ratingCompat = (RatingCompat) MathKt.convert(bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING"), RatingCompat.CREATOR);
                        ImageLoader$Builder.ensureClassLoader(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                        mediaSessionCompat$Callback.onSetRating$1(ratingCompat);
                    }
                } else if (!str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                    mediaSessionCompat$Callback.onCustomAction(str, bundle);
                } else if (bundle != null) {
                    mediaSessionCompat$Callback.onSetPlaybackSpeed(bundle.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f));
                }
            } catch (BadParcelableException unused) {
                Log.e("MediaSessionCompat", "Could not unparcel the data.");
            }
            sessionImplIfCallbackIsSet.setCurrentControllerInfo(null);
        }

        @Override // android.media.session.MediaSession.Callback
        public final void onFastForward() {
            MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
            if (sessionImplIfCallbackIsSet == null) {
                return;
            }
            MediaSessionCompat$Callback.this.onFastForward();
            sessionImplIfCallbackIsSet.setCurrentControllerInfo(null);
        }

        @Override // android.media.session.MediaSession.Callback
        public final boolean onMediaButtonEvent(Intent intent) {
            MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
            if (sessionImplIfCallbackIsSet == null) {
                return false;
            }
            boolean onMediaButtonEvent = MediaSessionCompat$Callback.this.onMediaButtonEvent(intent);
            sessionImplIfCallbackIsSet.setCurrentControllerInfo(null);
            return onMediaButtonEvent || super.onMediaButtonEvent(intent);
        }

        @Override // android.media.session.MediaSession.Callback
        public final void onPause() {
            MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
            if (sessionImplIfCallbackIsSet == null) {
                return;
            }
            MediaSessionCompat$Callback.this.onPause();
            sessionImplIfCallbackIsSet.setCurrentControllerInfo(null);
        }

        @Override // android.media.session.MediaSession.Callback
        public final void onPlay() {
            MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
            if (sessionImplIfCallbackIsSet == null) {
                return;
            }
            MediaSessionCompat$Callback.this.onPlay();
            sessionImplIfCallbackIsSet.setCurrentControllerInfo(null);
        }

        @Override // android.media.session.MediaSession.Callback
        public final void onPlayFromMediaId(String str, Bundle bundle) {
            MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
            if (sessionImplIfCallbackIsSet == null) {
                return;
            }
            ImageLoader$Builder.ensureClassLoader(bundle);
            MediaSessionCompat$Callback.this.onPlayFromMediaId(str, bundle);
            sessionImplIfCallbackIsSet.setCurrentControllerInfo(null);
        }

        @Override // android.media.session.MediaSession.Callback
        public final void onPlayFromSearch(String str, Bundle bundle) {
            MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
            if (sessionImplIfCallbackIsSet == null) {
                return;
            }
            ImageLoader$Builder.ensureClassLoader(bundle);
            MediaSessionCompat$Callback.this.onPlayFromSearch(str, bundle);
            sessionImplIfCallbackIsSet.setCurrentControllerInfo(null);
        }

        @Override // android.media.session.MediaSession.Callback
        public final void onPlayFromUri(Uri uri, Bundle bundle) {
            MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
            if (sessionImplIfCallbackIsSet == null) {
                return;
            }
            ImageLoader$Builder.ensureClassLoader(bundle);
            MediaSessionCompat$Callback.this.onPlayFromUri(uri, bundle);
            sessionImplIfCallbackIsSet.setCurrentControllerInfo(null);
        }

        @Override // android.media.session.MediaSession.Callback
        public final void onPrepare() {
            MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
            if (sessionImplIfCallbackIsSet == null) {
                return;
            }
            MediaSessionCompat$Callback.this.onPrepare();
            sessionImplIfCallbackIsSet.setCurrentControllerInfo(null);
        }

        @Override // android.media.session.MediaSession.Callback
        public final void onPrepareFromMediaId(String str, Bundle bundle) {
            MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
            if (sessionImplIfCallbackIsSet == null) {
                return;
            }
            ImageLoader$Builder.ensureClassLoader(bundle);
            MediaSessionCompat$Callback.this.onPrepareFromMediaId(str, bundle);
            sessionImplIfCallbackIsSet.setCurrentControllerInfo(null);
        }

        @Override // android.media.session.MediaSession.Callback
        public final void onPrepareFromSearch(String str, Bundle bundle) {
            MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
            if (sessionImplIfCallbackIsSet == null) {
                return;
            }
            ImageLoader$Builder.ensureClassLoader(bundle);
            MediaSessionCompat$Callback.this.onPrepareFromSearch(str, bundle);
            sessionImplIfCallbackIsSet.setCurrentControllerInfo(null);
        }

        @Override // android.media.session.MediaSession.Callback
        public final void onPrepareFromUri(Uri uri, Bundle bundle) {
            MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
            if (sessionImplIfCallbackIsSet == null) {
                return;
            }
            ImageLoader$Builder.ensureClassLoader(bundle);
            MediaSessionCompat$Callback.this.onPrepareFromUri(uri, bundle);
            sessionImplIfCallbackIsSet.setCurrentControllerInfo(null);
        }

        @Override // android.media.session.MediaSession.Callback
        public final void onRewind() {
            MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
            if (sessionImplIfCallbackIsSet == null) {
                return;
            }
            MediaSessionCompat$Callback.this.onRewind();
            sessionImplIfCallbackIsSet.setCurrentControllerInfo(null);
        }

        @Override // android.media.session.MediaSession.Callback
        public final void onSeekTo(long j) {
            MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
            if (sessionImplIfCallbackIsSet == null) {
                return;
            }
            MediaSessionCompat$Callback.this.onSeekTo(j);
            sessionImplIfCallbackIsSet.setCurrentControllerInfo(null);
        }

        @Override // android.media.session.MediaSession.Callback
        public final void onSetPlaybackSpeed(float f) {
            MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
            if (sessionImplIfCallbackIsSet == null) {
                return;
            }
            MediaSessionCompat$Callback.this.onSetPlaybackSpeed(f);
            sessionImplIfCallbackIsSet.setCurrentControllerInfo(null);
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:10:0x0019. Please report as an issue. */
        @Override // android.media.session.MediaSession.Callback
        public final void onSetRating(Rating rating) {
            RatingCompat ratingCompat;
            MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
            if (sessionImplIfCallbackIsSet == null) {
                return;
            }
            MediaSessionCompat$Callback mediaSessionCompat$Callback = MediaSessionCompat$Callback.this;
            RatingCompat ratingCompat2 = null;
            if (rating != null) {
                int ratingStyle = rating.getRatingStyle();
                if (!rating.isRated()) {
                    switch (ratingStyle) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case OffsetKt.Right /* 5 */:
                        case OffsetKt.End /* 6 */:
                            ratingCompat2 = new RatingCompat(-1.0f, ratingStyle);
                            break;
                    }
                } else {
                    switch (ratingStyle) {
                        case 1:
                            ratingCompat = new RatingCompat(rating.hasHeart() ? 1.0f : 0.0f, 1);
                            ratingCompat2 = ratingCompat;
                            break;
                        case 2:
                            ratingCompat = new RatingCompat(rating.isThumbUp() ? 1.0f : 0.0f, 2);
                            ratingCompat2 = ratingCompat;
                            break;
                        case 3:
                        case 4:
                        case OffsetKt.Right /* 5 */:
                            ratingCompat2 = RatingCompat.newStarRating(rating.getStarRating(), ratingStyle);
                            break;
                        case OffsetKt.End /* 6 */:
                            ratingCompat2 = RatingCompat.newPercentageRating(rating.getPercentRating());
                            break;
                    }
                }
                ratingCompat2.getClass();
                ratingCompat2.mRatingObj = rating;
            }
            mediaSessionCompat$Callback.onSetRating(ratingCompat2);
            sessionImplIfCallbackIsSet.getClass();
        }

        @Override // android.media.session.MediaSession.Callback
        public final void onSkipToNext() {
            MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
            if (sessionImplIfCallbackIsSet == null) {
                return;
            }
            MediaSessionCompat$Callback.this.onSkipToNext();
            sessionImplIfCallbackIsSet.setCurrentControllerInfo(null);
        }

        @Override // android.media.session.MediaSession.Callback
        public final void onSkipToPrevious() {
            MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
            if (sessionImplIfCallbackIsSet == null) {
                return;
            }
            MediaSessionCompat$Callback.this.onSkipToPrevious();
            sessionImplIfCallbackIsSet.setCurrentControllerInfo(null);
        }

        @Override // android.media.session.MediaSession.Callback
        public final void onSkipToQueueItem(long j) {
            MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
            if (sessionImplIfCallbackIsSet == null) {
                return;
            }
            MediaSessionCompat$Callback.this.onSkipToQueueItem(j);
            sessionImplIfCallbackIsSet.setCurrentControllerInfo(null);
        }

        @Override // android.media.session.MediaSession.Callback
        public final void onStop() {
            MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
            if (sessionImplIfCallbackIsSet == null) {
                return;
            }
            MediaSessionCompat$Callback.this.onStop();
            sessionImplIfCallbackIsSet.setCurrentControllerInfo(null);
        }
    }

    public MediaSessionCompat$Callback(MediaBrowserServiceCompat mediaBrowserServiceCompat) {
        this.mCallbackHandler = mediaBrowserServiceCompat;
        this.mLock = new ArrayList();
    }

    public void notifyChildrenChangedForCompatOnHandler(MediaBrowserServiceCompat.ConnectionRecord connectionRecord, String str, Bundle bundle) {
        int i;
        int i2;
        List<Pair> list = (List) connectionRecord.subscriptions.get(str);
        if (list != null) {
            for (Pair pair : list) {
                Bundle bundle2 = (Bundle) pair.second;
                int i3 = bundle == null ? -1 : bundle.getInt("android.media.browse.extra.PAGE", -1);
                int i4 = bundle2 == null ? -1 : bundle2.getInt("android.media.browse.extra.PAGE", -1);
                int i5 = bundle == null ? -1 : bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1);
                int i6 = bundle2 == null ? -1 : bundle2.getInt("android.media.browse.extra.PAGE_SIZE", -1);
                int i7 = Integer.MAX_VALUE;
                int i8 = 0;
                if (i3 == -1 || i5 == -1) {
                    i = Integer.MAX_VALUE;
                    i2 = 0;
                } else {
                    i2 = i3 * i5;
                    i = (i5 + i2) - 1;
                }
                if (i4 != -1 && i6 != -1) {
                    i8 = i6 * i4;
                    i7 = (i6 + i8) - 1;
                }
                if (i >= i8 && i7 >= i2) {
                    ((MediaBrowserServiceCompat) this.mCallbackHandler).performLoadChildren(str, connectionRecord, (Bundle) pair.second, bundle);
                }
            }
        }
    }

    public void notifyChildrenChangedForFramework(String str, Bundle bundle) {
        MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26 mediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26 = (MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26) this.mCallbackFwk;
        mediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26.getClass();
        mediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26.notifyChildrenChanged(str);
    }

    public void onAddQueueItem(MediaDescriptionCompat mediaDescriptionCompat) {
    }

    public void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
    }

    public void onCustomAction(String str, Bundle bundle) {
    }

    public void onFastForward() {
    }

    public boolean onMediaButtonEvent(Intent intent) {
        return false;
    }

    public void onPause() {
    }

    public void onPlay() {
    }

    public void onPlayFromMediaId(String str, Bundle bundle) {
    }

    public void onPlayFromSearch(String str, Bundle bundle) {
    }

    public void onPlayFromUri(Uri uri, Bundle bundle) {
    }

    public void onPrepare() {
    }

    public void onPrepareFromMediaId(String str, Bundle bundle) {
    }

    public void onPrepareFromSearch(String str, Bundle bundle) {
    }

    public void onPrepareFromUri(Uri uri, Bundle bundle) {
    }

    public void onRemoveQueueItem(MediaDescriptionCompat mediaDescriptionCompat) {
    }

    public void onRewind() {
    }

    public void onSeekTo(long j) {
    }

    public void onSetPlaybackSpeed(float f) {
    }

    public void onSetRating(RatingCompat ratingCompat) {
    }

    public void onSetRating$1(RatingCompat ratingCompat) {
    }

    public void onSetRepeatMode(int i) {
    }

    public void onSetShuffleMode(int i) {
    }

    public void onSkipToNext() {
    }

    public void onSkipToPrevious() {
    }

    public void onSkipToQueueItem(long j) {
    }

    public void onStop() {
    }

    public void setSessionImpl(MediaSessionCompat$MediaSessionImpl mediaSessionCompat$MediaSessionImpl, Handler handler) {
        synchronized (this.mLock) {
            try {
                this.mSessionImpl = new WeakReference(mediaSessionCompat$MediaSessionImpl);
                DefaultDrmSession.ResponseHandler responseHandler = (DefaultDrmSession.ResponseHandler) this.mCallbackHandler;
                DefaultDrmSession.ResponseHandler responseHandler2 = null;
                if (responseHandler != null) {
                    responseHandler.removeCallbacksAndMessages(null);
                }
                if (mediaSessionCompat$MediaSessionImpl != null && handler != null) {
                    responseHandler2 = new DefaultDrmSession.ResponseHandler(this, handler.getLooper(), 5);
                }
                this.mCallbackHandler = responseHandler2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onAddQueueItem(MediaDescriptionCompat mediaDescriptionCompat, int i) {
    }

    public MediaSessionCompat$Callback() {
        this.mLock = new Object();
        this.mCallbackFwk = new MediaSessionCallbackApi21();
        this.mSessionImpl = new WeakReference(null);
    }
}
