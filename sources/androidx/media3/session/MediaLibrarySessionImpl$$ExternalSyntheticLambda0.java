package androidx.media3.session;

import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.util.concurrent.ImmediateFuture;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaLibrarySessionImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MediaLibrarySessionImpl f$0;
    public final /* synthetic */ ImmediateFuture f$1;
    public final /* synthetic */ MediaSession$ControllerInfo f$2;
    public final /* synthetic */ int f$3;

    public /* synthetic */ MediaLibrarySessionImpl$$ExternalSyntheticLambda0(MediaLibrarySessionImpl mediaLibrarySessionImpl, ImmediateFuture immediateFuture, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i, int i2) {
        this.$r8$classId = i2;
        this.f$0 = mediaLibrarySessionImpl;
        this.f$1 = immediateFuture;
        this.f$2 = mediaSession$ControllerInfo;
        this.f$3 = i;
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
                    MediaLibrarySessionImpl.verifyResultItems(this.f$3, libraryResult);
                    break;
                }
                break;
            default:
                MediaLibrarySessionImpl mediaLibrarySessionImpl2 = this.f$0;
                mediaLibrarySessionImpl2.getClass();
                LibraryResult libraryResult2 = (LibraryResult) MediaLibrarySessionImpl.tryGetFutureResult(this.f$1);
                if (libraryResult2 != null) {
                    mediaLibrarySessionImpl2.maybeUpdateLegacyErrorState(this.f$2, libraryResult2);
                    MediaLibrarySessionImpl.verifyResultItems(this.f$3, libraryResult2);
                    break;
                }
                break;
        }
    }
}
