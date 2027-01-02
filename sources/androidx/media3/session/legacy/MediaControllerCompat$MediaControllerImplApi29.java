package androidx.media3.session.legacy;

import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.os.RemoteException;
import android.util.Log;
import androidx.media3.session.MediaControllerImplLegacy$ControllerCompatCallback;
import com.sonora.player.audio.PlaybackService;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class MediaControllerCompat$MediaControllerImplApi29 {
    public final MediaController mControllerFwk;
    public final MediaSessionCompat$Token mSessionToken;
    public final Object mLock = new Object();
    public final ArrayList mPendingCallbacks = new ArrayList();
    public final HashMap mCallbackMap = new HashMap();

    public MediaControllerCompat$MediaControllerImplApi29(PlaybackService playbackService, MediaSessionCompat$Token mediaSessionCompat$Token) {
        this.mSessionToken = mediaSessionCompat$Token;
        Object obj = mediaSessionCompat$Token.mInner;
        obj.getClass();
        MediaController mediaController = new MediaController(playbackService, (MediaSession.Token) obj);
        this.mControllerFwk = mediaController;
        if (mediaSessionCompat$Token.getExtraBinder() == null) {
            MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver mediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver = new MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver(null);
            mediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver.mMediaControllerImpl = new WeakReference(this);
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, mediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver);
        }
    }

    public final void processPendingCallbacksLocked() {
        IMediaSession extraBinder = this.mSessionToken.getExtraBinder();
        if (extraBinder == null) {
            return;
        }
        ArrayList arrayList = this.mPendingCallbacks;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            MediaControllerImplLegacy$ControllerCompatCallback mediaControllerImplLegacy$ControllerCompatCallback = (MediaControllerImplLegacy$ControllerCompatCallback) it.next();
            MediaControllerCompat$MediaControllerImplApi21$ExtraCallback mediaControllerCompat$MediaControllerImplApi21$ExtraCallback = new MediaControllerCompat$MediaControllerImplApi21$ExtraCallback(mediaControllerImplLegacy$ControllerCompatCallback);
            this.mCallbackMap.put(mediaControllerImplLegacy$ControllerCompatCallback, mediaControllerCompat$MediaControllerImplApi21$ExtraCallback);
            mediaControllerImplLegacy$ControllerCompatCallback.getClass();
            try {
                extraBinder.registerCallbackListener(mediaControllerCompat$MediaControllerImplApi21$ExtraCallback);
                mediaControllerImplLegacy$ControllerCompatCallback.postToHandler(13, null, null);
            } catch (RemoteException e) {
                Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
            }
        }
        arrayList.clear();
    }
}
