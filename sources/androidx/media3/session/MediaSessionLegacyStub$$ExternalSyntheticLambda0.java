package androidx.media3.session;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.media3.common.util.Util;
import androidx.media3.session.MediaSessionLegacyStub;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaSessionLegacyStub$$ExternalSyntheticLambda0 implements MediaSessionLegacyStub.SessionTask {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MediaSessionLegacyStub f$0;

    public /* synthetic */ MediaSessionLegacyStub$$ExternalSyntheticLambda0(MediaSessionLegacyStub mediaSessionLegacyStub, int i) {
        this.$r8$classId = i;
        this.f$0 = mediaSessionLegacyStub;
    }

    @Override // androidx.media3.session.MediaSessionLegacyStub.SessionTask
    public final void run(MediaSession$ControllerInfo mediaSession$ControllerInfo) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.f$0.sessionImpl.playerWrapper.seekForward();
                break;
            case 1:
                this.f$0.sessionImpl.playerWrapper.seekToPrevious();
                break;
            case 2:
                this.f$0.sessionImpl.playerWrapper.seekToPreviousMediaItem();
                break;
            case 3:
                this.f$0.sessionImpl.playerWrapper.seekBack();
                break;
            case 4:
                this.f$0.sessionImpl.playerWrapper.prepare();
                break;
            case OffsetKt.Right /* 5 */:
                this.f$0.sessionImpl.playerWrapper.stop();
                break;
            case OffsetKt.End /* 6 */:
                MediaLibrarySessionImpl mediaLibrarySessionImpl = this.f$0.sessionImpl;
                PlayerWrapper playerWrapper = mediaLibrarySessionImpl.playerWrapper;
                if (!Util.shouldShowPlayButton(playerWrapper, mediaLibrarySessionImpl.playIfSuppressed)) {
                    if (playerWrapper != null && playerWrapper.isCommandAvailable(1)) {
                        playerWrapper.pause();
                        break;
                    }
                } else {
                    Util.handlePlayButtonAction(playerWrapper);
                    break;
                }
                break;
            case 7:
                this.f$0.sessionImpl.playerWrapper.seekToNext();
                break;
            case 8:
                this.f$0.sessionImpl.playerWrapper.seekToNextMediaItem();
                break;
            case OffsetKt.Start /* 9 */:
                this.f$0.sessionImpl.handleMediaControllerPlayRequest(mediaSession$ControllerInfo, true);
                break;
            default:
                PlayerWrapper playerWrapper2 = this.f$0.sessionImpl.playerWrapper;
                if (playerWrapper2 != null && playerWrapper2.isCommandAvailable(1)) {
                    playerWrapper2.pause();
                    break;
                }
                break;
        }
    }
}
