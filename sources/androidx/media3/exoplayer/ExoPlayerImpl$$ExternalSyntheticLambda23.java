package androidx.media3.exoplayer;

import androidx.media3.common.Player;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.util.ListenerSet;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public final /* synthetic */ class ExoPlayerImpl$$ExternalSyntheticLambda23 implements ListenerSet.Event {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ TrackSelectionParameters f$0;

    public /* synthetic */ ExoPlayerImpl$$ExternalSyntheticLambda23(TrackSelectionParameters trackSelectionParameters, int i) {
        this.$r8$classId = i;
        this.f$0 = trackSelectionParameters;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        Player.Listener listener = (Player.Listener) obj;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                listener.onTrackSelectionParametersChanged(this.f$0);
                break;
            default:
                listener.onTrackSelectionParametersChanged(this.f$0);
                break;
        }
    }
}
