package androidx.media3.session;

import android.util.SparseBooleanArray;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.common.util.Log;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.tasks.zzr;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaNotificationManager$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ int $r8$classId = 0;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;
    public final /* synthetic */ boolean f$3;

    public /* synthetic */ MediaNotificationManager$$ExternalSyntheticLambda4(MediaNotificationManager mediaNotificationManager, MediaLibraryService$MediaLibrarySession mediaLibraryService$MediaLibrarySession, ViewModelProvider viewModelProvider, boolean z) {
        this.f$0 = mediaNotificationManager;
        this.f$1 = mediaLibraryService$MediaLibrarySession;
        this.f$2 = viewModelProvider;
        this.f$3 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((MediaNotificationManager) this.f$0).updateNotificationInternal((MediaLibraryService$MediaLibrarySession) this.f$1, (ViewModelProvider) this.f$2, this.f$3);
                break;
            default:
                MediaSessionLegacyStub mediaSessionLegacyStub = (MediaSessionLegacyStub) ((zzr) this.f$0).zzb;
                PlayerWrapper playerWrapper = mediaSessionLegacyStub.sessionImpl.playerWrapper;
                MediaUtils.setMediaItemsWithStartIndexAndPosition(playerWrapper, (MediaSession$MediaItemsWithStartPosition) this.f$1);
                int playbackState = playerWrapper.getPlaybackState();
                if (playbackState == 1) {
                    if (playerWrapper.isCommandAvailable(2)) {
                        playerWrapper.prepare();
                    }
                } else if (playbackState == 4 && playerWrapper.isCommandAvailable(4)) {
                    playerWrapper.seekToDefaultPosition();
                }
                boolean z = this.f$3;
                if (z && playerWrapper.isCommandAvailable(1)) {
                    playerWrapper.play();
                }
                SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
                for (int i : new int[]{31, 2}) {
                    Log.checkState(!false);
                    sparseBooleanArray.append(i, true);
                }
                if (z) {
                    Log.checkState(!false);
                    sparseBooleanArray.append(1, true);
                }
                Log.checkState(!false);
                mediaSessionLegacyStub.sessionImpl.onPlayerInteractionFinishedOnHandler((MediaSession$ControllerInfo) this.f$2);
                break;
        }
    }

    public /* synthetic */ MediaNotificationManager$$ExternalSyntheticLambda4(zzr zzrVar, MediaSession$MediaItemsWithStartPosition mediaSession$MediaItemsWithStartPosition, boolean z, MediaSession$ControllerInfo mediaSession$ControllerInfo) {
        this.f$0 = zzrVar;
        this.f$1 = mediaSession$MediaItemsWithStartPosition;
        this.f$3 = z;
        this.f$2 = mediaSession$ControllerInfo;
    }
}
