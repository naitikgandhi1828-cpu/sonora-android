package androidx.media3.exoplayer;

import android.os.Bundle;
import android.os.Looper;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.media3.common.Player;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.ListenerSet$$ExternalSyntheticLambda1;
import androidx.media3.common.util.Log;
import androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime;
import androidx.media3.exoplayer.analytics.MediaMetricsListener;
import androidx.media3.session.LibraryResult;
import androidx.media3.session.MediaController;
import androidx.media3.session.MediaControllerImplBase;
import androidx.media3.session.MediaControllerStub;
import androidx.media3.session.MediaLibraryService$LibraryParams;
import androidx.media3.session.MediaLibrarySessionImpl;
import androidx.media3.session.MediaLibrarySessionImpl$$ExternalSyntheticLambda0;
import androidx.media3.session.MediaSession$ControllerInfo;
import androidx.media3.session.MediaSessionImpl$$ExternalSyntheticLambda18;
import androidx.media3.session.MediaSessionStub;
import androidx.media3.session.PlayerWrapper;
import androidx.media3.session.SessionCommand;
import androidx.media3.session.SessionResult;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.util.concurrent.DirectExecutor;
import com.google.common.util.concurrent.ImmediateFuture;

/* loaded from: classes.dex */
public final /* synthetic */ class ExoPlayerImpl$$ExternalSyntheticLambda17 implements ListenerSet.Event, MediaControllerStub.ControllerTask, Consumer, MediaSessionStub.SessionTask {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ int f$0;

    public /* synthetic */ ExoPlayerImpl$$ExternalSyntheticLambda17(int i, int i2) {
        this.$r8$classId = i2;
        this.f$0 = i;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        PlayerWrapper playerWrapper = (PlayerWrapper) obj;
        switch (this.$r8$classId) {
            case 4:
                playerWrapper.decreaseDeviceVolume(this.f$0);
                break;
            case OffsetKt.Right /* 5 */:
                playerWrapper.increaseDeviceVolume(this.f$0);
                break;
            case OffsetKt.End /* 6 */:
                playerWrapper.setRepeatMode(this.f$0);
                break;
            default:
                playerWrapper.setDeviceVolume(this.f$0);
                break;
        }
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Player.Listener) obj).onRepeatModeChanged(this.f$0);
                break;
            case 1:
                MediaMetricsListener mediaMetricsListener = (MediaMetricsListener) obj;
                mediaMetricsListener.getClass();
                int i = this.f$0;
                if (i == 1) {
                    mediaMetricsListener.isSeeking = true;
                }
                mediaMetricsListener.discontinuityReason = i;
                break;
            default:
                ((Player.Listener) obj).onRepeatModeChanged(this.f$0);
                break;
        }
    }

    @Override // androidx.media3.session.MediaSessionStub.SessionTask
    public Object run(MediaLibrarySessionImpl mediaLibrarySessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        mediaLibrarySessionImpl.resolveControllerInfoForCallback(mediaSession$ControllerInfo);
        mediaLibrarySessionImpl.callback.getClass();
        ImmediateFuture immediateFuture = new ImmediateFuture(LibraryResult.ofError(-6));
        immediateFuture.addListener(new MediaLibrarySessionImpl$$ExternalSyntheticLambda0(mediaLibrarySessionImpl, immediateFuture, mediaSession$ControllerInfo, this.f$0, 1), new MediaSessionImpl$$ExternalSyntheticLambda18(mediaLibrarySessionImpl, 1));
        return immediateFuture;
    }

    public /* synthetic */ ExoPlayerImpl$$ExternalSyntheticLambda17(int i, int i2, MediaLibraryService$LibraryParams mediaLibraryService$LibraryParams, String str) {
        this.$r8$classId = 7;
        this.f$0 = i2;
    }

    public /* synthetic */ ExoPlayerImpl$$ExternalSyntheticLambda17(int i, SessionCommand sessionCommand, Bundle bundle) {
        this.$r8$classId = 3;
        this.f$0 = i;
    }

    public /* synthetic */ ExoPlayerImpl$$ExternalSyntheticLambda17(AnalyticsListener$EventTime analyticsListener$EventTime, int i, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2) {
        this.$r8$classId = 1;
        this.f$0 = i;
    }

    @Override // androidx.media3.session.MediaControllerStub.ControllerTask
    public void run(MediaControllerImplBase mediaControllerImplBase) {
        if (mediaControllerImplBase.isConnected()) {
            MediaController mediaController = mediaControllerImplBase.instance;
            mediaController.getClass();
            Log.checkState(Looper.myLooper() == mediaController.applicationHandler.getLooper());
            mediaController.listener.getClass();
            ImmediateFuture immediateFuture = new ImmediateFuture(new SessionResult(-6));
            immediateFuture.addListener(new ListenerSet$$ExternalSyntheticLambda1(mediaControllerImplBase, immediateFuture, this.f$0, 5), DirectExecutor.INSTANCE);
        }
    }
}
