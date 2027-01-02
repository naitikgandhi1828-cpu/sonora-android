package androidx.media3.session;

import androidx.media3.session.MediaSessionLegacyStub;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaSessionLegacyStub$$ExternalSyntheticLambda4 implements MediaSessionLegacyStub.SessionTask {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MediaSessionLegacyStub f$0;
    public final /* synthetic */ long f$1;

    public /* synthetic */ MediaSessionLegacyStub$$ExternalSyntheticLambda4(MediaSessionLegacyStub mediaSessionLegacyStub, long j, int i) {
        this.$r8$classId = i;
        this.f$0 = mediaSessionLegacyStub;
        this.f$1 = j;
    }

    @Override // androidx.media3.session.MediaSessionLegacyStub.SessionTask
    public final void run(MediaSession$ControllerInfo mediaSession$ControllerInfo) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.f$0.sessionImpl.playerWrapper.seekTo(this.f$1);
                break;
            default:
                this.f$0.sessionImpl.playerWrapper.seekToDefaultPosition((int) this.f$1);
                break;
        }
    }
}
