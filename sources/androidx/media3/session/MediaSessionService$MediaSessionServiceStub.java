package androidx.media3.session;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.media3.common.util.Log;
import androidx.media3.session.legacy.MediaSessionManager;
import com.sonora.player.audio.PlaybackService;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class MediaSessionService$MediaSessionServiceStub extends Binder implements IInterface {
    public final Handler handler;
    public final MediaSessionManager mediaSessionManager;
    public final Set pendingControllers;
    public final WeakReference serviceReference;

    public MediaSessionService$MediaSessionServiceStub(PlaybackService playbackService) {
        attachInterface(this, "androidx.media3.session.IMediaSessionService");
        this.serviceReference = new WeakReference(playbackService);
        Context applicationContext = playbackService.getApplicationContext();
        this.handler = new Handler(applicationContext.getMainLooper());
        this.mediaSessionManager = MediaSessionManager.getSessionManager(applicationContext);
        this.pendingControllers = Collections.synchronizedSet(new HashSet());
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("androidx.media3.session.IMediaSessionService");
        }
        if (i == 1598968902) {
            parcel2.writeString("androidx.media3.session.IMediaSessionService");
            return true;
        }
        if (i != 3001) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        IMediaController asInterface = MediaControllerStub.asInterface(parcel.readStrongBinder());
        Bundle bundle = (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null);
        if (asInterface != null && bundle != null) {
            try {
                ConnectionRequest fromBundle = ConnectionRequest.fromBundle(bundle);
                if (this.serviceReference.get() == null) {
                    try {
                        asInterface.onDisconnected();
                    } catch (RemoteException unused) {
                    }
                } else {
                    int callingPid = Binder.getCallingPid();
                    int callingUid = Binder.getCallingUid();
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    if (callingPid == 0) {
                        callingPid = fromBundle.pid;
                    }
                    MediaSessionManager.RemoteUserInfo remoteUserInfo = new MediaSessionManager.RemoteUserInfo(callingPid, callingUid, fromBundle.packageName);
                    boolean isTrustedForMediaControl = this.mediaSessionManager.isTrustedForMediaControl(remoteUserInfo);
                    this.pendingControllers.add(asInterface);
                    try {
                        this.handler.post(new MediaNotificationManager$$ExternalSyntheticLambda2(this, asInterface, remoteUserInfo, fromBundle, isTrustedForMediaControl, 1));
                    } finally {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    }
                }
            } catch (RuntimeException e) {
                Log.w("MSessionService", "Ignoring malformed Bundle for ConnectionRequest", e);
            }
        }
        return true;
    }
}
