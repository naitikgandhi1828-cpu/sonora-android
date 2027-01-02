package androidx.media3.common.util;

import androidx.activity.ComponentDialog$$ExternalSyntheticLambda1;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes.dex */
public final /* synthetic */ class Util$$ExternalSyntheticLambda5 implements ThreadFactory {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ Util$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return new Thread(runnable, "ExoPlayer:AudioTrackReleaseThread");
            case 1:
                return new Thread(new ComponentDialog$$ExternalSyntheticLambda1(19, runnable), "sonora-analysis");
            case 2:
                Thread thread = new Thread(runnable, "sonora.drive.index");
                thread.setDaemon(true);
                return thread;
            default:
                Thread thread2 = new Thread(runnable, "sonora.library.save");
                thread2.setDaemon(true);
                thread2.setPriority(4);
                return thread2;
        }
    }
}
