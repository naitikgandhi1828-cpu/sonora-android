package androidx.media3.session;

import androidx.media3.common.util.Util;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaSessionImpl$$ExternalSyntheticLambda18 implements Executor {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MediaLibrarySessionImpl f$0;

    public /* synthetic */ MediaSessionImpl$$ExternalSyntheticLambda18(MediaLibrarySessionImpl mediaLibrarySessionImpl, int i) {
        this.$r8$classId = i;
        this.f$0 = mediaLibrarySessionImpl;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Util.postOrRun(this.f$0.applicationHandler, runnable);
                break;
            default:
                Util.postOrRun(this.f$0.applicationHandler, runnable);
                break;
        }
    }
}
