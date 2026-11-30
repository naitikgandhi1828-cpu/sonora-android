package androidx.media3.session;

import androidx.media3.session.MediaControllerImplBase;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaControllerImplBase$$ExternalSyntheticLambda14 implements MediaControllerImplBase.RemoteSessionTask {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MediaControllerImplBase f$0;
    public final /* synthetic */ int f$1;
    public final /* synthetic */ int f$2;

    public /* synthetic */ MediaControllerImplBase$$ExternalSyntheticLambda14(MediaControllerImplBase mediaControllerImplBase, int i, int i2, int i3) {
        this.$r8$classId = i3;
        this.f$0 = mediaControllerImplBase;
        this.f$1 = i;
        this.f$2 = i2;
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public final void run(IMediaSession iMediaSession, int i) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                iMediaSession.removeMediaItems(this.f$0.controllerStub, i, this.f$1, this.f$2);
                break;
            case 1:
                iMediaSession.setDeviceVolumeWithFlags(this.f$0.controllerStub, i, this.f$1, this.f$2);
                break;
            default:
                iMediaSession.moveMediaItem(this.f$0.controllerStub, i, this.f$1, this.f$2);
                break;
        }
    }
}
