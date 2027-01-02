package androidx.media3.session;

import androidx.media3.common.PlaybackException;
import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime;
import androidx.media3.exoplayer.analytics.MediaMetricsListener;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaControllerImplBase$$ExternalSyntheticLambda80 implements ListenerSet.Event {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ PlaybackException f$0;

    public /* synthetic */ MediaControllerImplBase$$ExternalSyntheticLambda80(int i, PlaybackException playbackException) {
        this.$r8$classId = i;
        this.f$0 = playbackException;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Player.Listener) obj).onPlayerErrorChanged(this.f$0);
                break;
            case 1:
                ((MediaMetricsListener) obj).pendingPlayerError = this.f$0;
                break;
            default:
                ((Player.Listener) obj).onPlayerError(this.f$0);
                break;
        }
    }

    public /* synthetic */ MediaControllerImplBase$$ExternalSyntheticLambda80(AnalyticsListener$EventTime analyticsListener$EventTime, PlaybackException playbackException) {
        this.$r8$classId = 1;
        this.f$0 = playbackException;
    }
}
