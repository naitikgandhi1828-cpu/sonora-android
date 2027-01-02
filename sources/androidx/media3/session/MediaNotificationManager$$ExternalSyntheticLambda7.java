package androidx.media3.session;

import android.util.SparseBooleanArray;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.base.Splitter;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaNotificationManager$$ExternalSyntheticLambda7 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ int f$1;
    public final /* synthetic */ Object f$2;
    public final /* synthetic */ Object f$3;

    public /* synthetic */ MediaNotificationManager$$ExternalSyntheticLambda7(int i, int i2, Object obj, Object obj2, Object obj3) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = i;
        this.f$2 = obj2;
        this.f$3 = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                MediaNotificationManager mediaNotificationManager = (MediaNotificationManager) this.f$0;
                if (this.f$1 == mediaNotificationManager.totalNotificationCount) {
                    MediaLibraryService$MediaLibrarySession mediaLibraryService$MediaLibrarySession = (MediaLibraryService$MediaLibrarySession) this.f$2;
                    mediaNotificationManager.updateNotificationInternal(mediaLibraryService$MediaLibrarySession, (ViewModelProvider) this.f$3, mediaNotificationManager.shouldRunInForeground(mediaLibraryService$MediaLibrarySession, false));
                    break;
                }
                break;
            default:
                MediaSessionLegacyStub mediaSessionLegacyStub = (MediaSessionLegacyStub) ((Splitter) this.f$0).strategy;
                int i = this.f$1;
                List list = (List) this.f$2;
                if (i == -1) {
                    mediaSessionLegacyStub.sessionImpl.playerWrapper.addMediaItems(list);
                } else {
                    mediaSessionLegacyStub.sessionImpl.playerWrapper.addMediaItems(i, list);
                }
                MediaLibrarySessionImpl mediaLibrarySessionImpl = mediaSessionLegacyStub.sessionImpl;
                new SparseBooleanArray().append(20, true);
                mediaLibrarySessionImpl.onPlayerInteractionFinishedOnHandler((MediaSession$ControllerInfo) this.f$3);
                break;
        }
    }
}
