package androidx.media3.session;

import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.util.concurrent.AbstractFuture;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaControllerHolder$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MediaControllerHolder f$0;
    public final /* synthetic */ MediaController f$1;

    public /* synthetic */ MediaControllerHolder$$ExternalSyntheticLambda0(MediaControllerHolder mediaControllerHolder, MediaController mediaController, int i) {
        this.$r8$classId = i;
        this.f$0 = mediaControllerHolder;
        this.f$1 = mediaController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                MediaControllerHolder mediaControllerHolder = this.f$0;
                MediaController mediaController = this.f$1;
                if (mediaControllerHolder.value instanceof AbstractFuture.Cancellation) {
                    mediaController.release();
                    break;
                }
                break;
            default:
                MediaControllerHolder mediaControllerHolder2 = this.f$0;
                MediaController mediaController2 = this.f$1;
                mediaControllerHolder2.controller = mediaController2;
                if (mediaControllerHolder2.accepted) {
                    mediaControllerHolder2.set(mediaController2);
                }
                mediaControllerHolder2.addListener(new MediaControllerHolder$$ExternalSyntheticLambda0(mediaControllerHolder2, mediaController2, 0), new MediaControllerHolder$$ExternalSyntheticLambda1(0, mediaControllerHolder2));
                break;
        }
    }
}
