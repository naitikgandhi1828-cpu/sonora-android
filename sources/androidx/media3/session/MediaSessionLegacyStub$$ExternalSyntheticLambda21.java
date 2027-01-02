package androidx.media3.session;

import androidx.media3.common.Timeline;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaSessionLegacyStub$$ExternalSyntheticLambda21 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MediaSessionLegacyStub f$0;
    public final /* synthetic */ PlayerWrapper f$1;

    public /* synthetic */ MediaSessionLegacyStub$$ExternalSyntheticLambda21(MediaSessionLegacyStub mediaSessionLegacyStub, PlayerWrapper playerWrapper, int i) {
        this.$r8$classId = i;
        this.f$0 = mediaSessionLegacyStub;
        this.f$1 = playerWrapper;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                MediaSessionLegacyStub mediaSessionLegacyStub = this.f$0;
                mediaSessionLegacyStub.getClass();
                mediaSessionLegacyStub.sessionCompat.setPlaybackState(this.f$1.createPlaybackStateCompat());
                break;
            default:
                MediaSessionLegacyStub mediaSessionLegacyStub2 = this.f$0;
                mediaSessionLegacyStub2.getClass();
                PlayerWrapper playerWrapper = this.f$1;
                mediaSessionLegacyStub2.sessionCompat.setPlaybackState(playerWrapper.createPlaybackStateCompat());
                mediaSessionLegacyStub2.controllerLegacyCbForBroadcast.updateQueue(playerWrapper.getAvailableCommands().contains(17) ? playerWrapper.getCurrentTimeline() : Timeline.EMPTY);
                break;
        }
    }
}
