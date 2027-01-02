package androidx.media3.session;

import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaSessionStub$$ExternalSyntheticLambda29 implements ListenerSet.Event, Consumer {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ PlaybackParameters f$0;

    public /* synthetic */ MediaSessionStub$$ExternalSyntheticLambda29(PlaybackParameters playbackParameters, int i) {
        this.$r8$classId = i;
        this.f$0 = playbackParameters;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        ((PlayerWrapper) obj).setPlaybackParameters(this.f$0);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        Player.Listener listener = (Player.Listener) obj;
        switch (this.$r8$classId) {
            case 1:
                listener.onPlaybackParametersChanged(this.f$0);
                break;
            default:
                listener.onPlaybackParametersChanged(this.f$0);
                break;
        }
    }
}
