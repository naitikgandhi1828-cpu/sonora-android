package androidx.media3.exoplayer.drm;

import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public final /* synthetic */ class DrmSessionEventListener$EventDispatcher$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ DrmSessionEventListener.EventDispatcher f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ DrmSessionEventListener$EventDispatcher$$ExternalSyntheticLambda2(DrmSessionEventListener.EventDispatcher eventDispatcher, DrmSessionEventListener drmSessionEventListener, int i) {
        this.$r8$classId = i;
        this.f$0 = eventDispatcher;
        this.f$1 = drmSessionEventListener;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.media3.exoplayer.drm.DrmSessionEventListener, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.media3.exoplayer.drm.DrmSessionEventListener, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [androidx.media3.exoplayer.drm.DrmSessionEventListener, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                DrmSessionEventListener.EventDispatcher eventDispatcher = this.f$0;
                this.f$1.onDrmSessionReleased(eventDispatcher.windowIndex, eventDispatcher.mediaPeriodId);
                break;
            case 1:
                DrmSessionEventListener.EventDispatcher eventDispatcher2 = this.f$0;
                this.f$1.onDrmKeysRestored(eventDispatcher2.windowIndex, eventDispatcher2.mediaPeriodId);
                break;
            default:
                DrmSessionEventListener.EventDispatcher eventDispatcher3 = this.f$0;
                this.f$1.onDrmKeysLoaded(eventDispatcher3.windowIndex, eventDispatcher3.mediaPeriodId);
                break;
        }
    }
}
