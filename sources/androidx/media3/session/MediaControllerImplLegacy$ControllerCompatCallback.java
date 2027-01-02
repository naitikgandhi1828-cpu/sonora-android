package androidx.media3.session;

import android.os.Bundle;
import android.os.IBinder;

/* loaded from: classes.dex */
public abstract class MediaControllerImplLegacy$ControllerCompatCallback implements IBinder.DeathRecipient {
    public abstract void postToHandler(int i, Object obj, Bundle bundle);
}
