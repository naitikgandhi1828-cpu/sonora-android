package androidx.media3.session;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.media3.common.util.Consumer;
import androidx.media3.session.MediaSessionStub;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaSessionStub$$ExternalSyntheticLambda8 implements Consumer, MediaSessionStub.MediaItemPlayerTask, MediaSessionStub.SessionTask {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ MediaSessionStub$$ExternalSyntheticLambda8(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        PlayerWrapper playerWrapper = (PlayerWrapper) obj;
        switch (this.$r8$classId) {
            case 1:
                playerWrapper.pause();
                break;
            case 2:
                playerWrapper.seekToNextMediaItem();
                break;
            case 3:
                playerWrapper.increaseDeviceVolume();
                break;
            case 4:
                playerWrapper.seekBack();
                break;
            case OffsetKt.Right /* 5 */:
                playerWrapper.seekToPrevious();
                break;
            case OffsetKt.End /* 6 */:
                playerWrapper.seekToPreviousMediaItem();
                break;
            case 7:
                playerWrapper.seekForward();
                break;
            case 8:
                playerWrapper.seekToNext();
                break;
            case OffsetKt.Start /* 9 */:
            case 11:
            default:
                playerWrapper.clearMediaItems();
                break;
            case OffsetKt.Left /* 10 */:
                playerWrapper.decreaseDeviceVolume();
                break;
            case 12:
                playerWrapper.stop();
                break;
            case 13:
                playerWrapper.prepare();
                break;
            case 14:
                playerWrapper.seekToDefaultPosition();
                break;
        }
    }

    @Override // androidx.media3.session.MediaSessionStub.MediaItemPlayerTask
    public void run(PlayerWrapper playerWrapper, MediaSession$ControllerInfo mediaSession$ControllerInfo, List list) {
        switch (this.$r8$classId) {
            case OffsetKt.Start /* 9 */:
                playerWrapper.addMediaItems(list);
                break;
            default:
                playerWrapper.addMediaItems(list);
                break;
        }
    }

    public /* synthetic */ MediaSessionStub$$ExternalSyntheticLambda8(String str, MediaLibraryService$LibraryParams mediaLibraryService$LibraryParams) {
        this.$r8$classId = 16;
    }

    @Override // androidx.media3.session.MediaSessionStub.SessionTask
    public Object run(MediaLibrarySessionImpl mediaLibrarySessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        return mediaLibrarySessionImpl.onSearchOnHandler(mediaSession$ControllerInfo);
    }
}
