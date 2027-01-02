package androidx.media3.session;

import androidx.media3.common.AudioAttributes;
import androidx.media3.session.MediaControllerImplBase;
import androidx.media3.session.MediaSessionLegacyStub;
import com.google.android.gms.tasks.zzi;
import com.google.android.gms.tasks.zzr;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.DirectExecutor;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaSessionLegacyStub$$ExternalSyntheticLambda20 implements MediaControllerImplBase.RemoteSessionTask, MediaSessionLegacyStub.SessionTask {
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ boolean f$2;

    public /* synthetic */ MediaSessionLegacyStub$$ExternalSyntheticLambda20(Object obj, Object obj2, boolean z) {
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = z;
    }

    @Override // androidx.media3.session.MediaSessionLegacyStub.SessionTask
    public void run(MediaSession$ControllerInfo mediaSession$ControllerInfo) {
        MediaSessionLegacyStub mediaSessionLegacyStub = (MediaSessionLegacyStub) this.f$0;
        mediaSessionLegacyStub.getClass();
        ListenableFuture onSetMediaItemsOnHandler = mediaSessionLegacyStub.sessionImpl.onSetMediaItemsOnHandler(mediaSession$ControllerInfo, ImmutableList.of(this.f$1), -1, -9223372036854775807L);
        onSetMediaItemsOnHandler.addListener(new zzi(onSetMediaItemsOnHandler, 1, new zzr(mediaSessionLegacyStub, mediaSession$ControllerInfo, this.f$2)), DirectExecutor.INSTANCE);
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public void run(IMediaSession iMediaSession, int i) {
        MediaControllerImplBase mediaControllerImplBase = (MediaControllerImplBase) this.f$0;
        mediaControllerImplBase.getClass();
        iMediaSession.setAudioAttributes(mediaControllerImplBase.controllerStub, i, ((AudioAttributes) this.f$1).toBundle(), this.f$2);
    }
}
