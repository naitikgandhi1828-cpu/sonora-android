package androidx.media3.session;

import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.util.concurrent.ImmediateFuture;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaLibrarySessionImpl$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MediaLibrarySessionImpl f$0;
    public final /* synthetic */ ImmediateFuture f$1;
    public final /* synthetic */ MediaSession$ControllerInfo f$2;

    public /* synthetic */ MediaLibrarySessionImpl$$ExternalSyntheticLambda3(MediaLibrarySessionImpl mediaLibrarySessionImpl, ImmediateFuture immediateFuture, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        this.$r8$classId = i;
        this.f$0 = mediaLibrarySessionImpl;
        this.f$1 = immediateFuture;
        this.f$2 = mediaSession$ControllerInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                MediaLibrarySessionImpl mediaLibrarySessionImpl = this.f$0;
                mediaLibrarySessionImpl.getClass();
                LibraryResult libraryResult = (LibraryResult) MediaLibrarySessionImpl.tryGetFutureResult(this.f$1);
                if (libraryResult != null) {
                    mediaLibrarySessionImpl.maybeUpdateLegacyErrorState(this.f$2, libraryResult);
                    break;
                }
                break;
            default:
                MediaLibrarySessionImpl mediaLibrarySessionImpl2 = this.f$0;
                mediaLibrarySessionImpl2.getClass();
                LibraryResult libraryResult2 = (LibraryResult) MediaLibrarySessionImpl.tryGetFutureResult(this.f$1);
                if (libraryResult2 != null) {
                    mediaLibrarySessionImpl2.maybeUpdateLegacyErrorState(this.f$2, libraryResult2);
                    break;
                }
                break;
        }
    }
}
