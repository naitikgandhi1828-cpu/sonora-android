package androidx.media3.session;

import android.os.Bundle;
import android.os.Handler;
import androidx.media3.common.util.Util;
import androidx.media3.common.util.Util$$ExternalSyntheticLambda3;
import androidx.media3.session.MediaControllerImplBase;
import androidx.media3.session.MediaSessionLegacyStub;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.util.concurrent.AsyncFunction;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.sonora.player.library.MediaLibrary$$ExternalSyntheticLambda5;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaSessionStub$$ExternalSyntheticLambda76 implements MediaControllerImplBase.RemoteSessionTask, MediaSessionLegacyStub.SessionTask, AsyncFunction {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;

    public /* synthetic */ MediaSessionStub$$ExternalSyntheticLambda76(Object obj, Object obj2, Object obj3, int i) {
        this.$r8$classId = i;
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = obj3;
    }

    @Override // com.google.common.util.concurrent.AsyncFunction
    public ListenableFuture apply(Object obj) {
        Object obj2 = this.f$1;
        Object obj3 = this.f$2;
        Object obj4 = this.f$0;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                MediaLibrarySessionImpl mediaLibrarySessionImpl = (MediaLibrarySessionImpl) obj4;
                Handler handler = mediaLibrarySessionImpl.applicationHandler;
                MediaLibrary$$ExternalSyntheticLambda5 mediaLibrary$$ExternalSyntheticLambda5 = new MediaLibrary$$ExternalSyntheticLambda5(mediaLibrarySessionImpl, (MediaSession$ControllerInfo) obj2, new Util$$ExternalSyntheticLambda3(mediaLibrarySessionImpl, (MediaSessionStub$$ExternalSyntheticLambda8) obj3, (MediaSession$MediaItemsWithStartPosition) obj, 14));
                SessionResult sessionResult = new SessionResult(0);
                int i = Util.SDK_INT;
                SettableFuture settableFuture = new SettableFuture();
                Util.postOrRun(handler, new Util$$ExternalSyntheticLambda3(settableFuture, mediaLibrary$$ExternalSyntheticLambda5, sessionResult));
                return settableFuture;
            default:
                MediaLibrarySessionImpl mediaLibrarySessionImpl2 = (MediaLibrarySessionImpl) obj4;
                Handler handler2 = mediaLibrarySessionImpl2.applicationHandler;
                MediaSession$ControllerInfo mediaSession$ControllerInfo = (MediaSession$ControllerInfo) obj2;
                MediaLibrary$$ExternalSyntheticLambda5 mediaLibrary$$ExternalSyntheticLambda52 = new MediaLibrary$$ExternalSyntheticLambda5(mediaLibrarySessionImpl2, mediaSession$ControllerInfo, new MediaSessionStub$$ExternalSyntheticLambda3(mediaLibrarySessionImpl2, obj3, (Object) mediaSession$ControllerInfo, obj, 12));
                SessionResult sessionResult2 = new SessionResult(0);
                int i2 = Util.SDK_INT;
                SettableFuture settableFuture2 = new SettableFuture();
                Util.postOrRun(handler2, new Util$$ExternalSyntheticLambda3(settableFuture2, mediaLibrary$$ExternalSyntheticLambda52, sessionResult2));
                return settableFuture2;
        }
    }

    @Override // androidx.media3.session.MediaSessionLegacyStub.SessionTask
    public void run(MediaSession$ControllerInfo mediaSession$ControllerInfo) {
        MediaSessionLegacyStub mediaSessionLegacyStub = (MediaSessionLegacyStub) this.f$0;
        Bundle bundle = (Bundle) this.f$2;
        if (bundle == null) {
            mediaSessionLegacyStub.getClass();
            bundle = Bundle.EMPTY;
        }
        mediaSessionLegacyStub.sessionImpl.onCustomCommandOnHandler(mediaSession$ControllerInfo, (SessionCommand) this.f$1, bundle);
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public void run(IMediaSession iMediaSession, int i) {
        MediaControllerImplBase mediaControllerImplBase = (MediaControllerImplBase) this.f$0;
        mediaControllerImplBase.getClass();
        iMediaSession.onCustomCommand(mediaControllerImplBase.controllerStub, i, ((SessionCommand) this.f$1).toBundle(), (Bundle) this.f$2);
    }
}
