package androidx.media3.exoplayer;

import androidx.media3.common.Player;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.session.PlayerWrapper;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public final /* synthetic */ class ExoPlayerImpl$$ExternalSyntheticLambda19 implements ListenerSet.Event, Consumer {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ boolean f$0;

    public /* synthetic */ ExoPlayerImpl$$ExternalSyntheticLambda19(int i, boolean z) {
        this.$r8$classId = i;
        this.f$0 = z;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        PlayerWrapper playerWrapper = (PlayerWrapper) obj;
        switch (this.$r8$classId) {
            case 3:
                playerWrapper.setPlayWhenReady(this.f$0);
                break;
            case 4:
                playerWrapper.setDeviceMuted(this.f$0);
                break;
            default:
                playerWrapper.setShuffleModeEnabled(this.f$0);
                break;
        }
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        Player.Listener listener = (Player.Listener) obj;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                listener.onShuffleModeEnabledChanged(this.f$0);
                break;
            case 1:
                listener.onSkipSilenceEnabledChanged(this.f$0);
                break;
            default:
                listener.onShuffleModeEnabledChanged(this.f$0);
                break;
        }
    }
}
