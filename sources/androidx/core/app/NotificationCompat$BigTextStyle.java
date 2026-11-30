package androidx.core.app;

import android.app.Notification;
import androidx.media3.common.BasePlayer;
import coil.ImageLoader$Builder;

/* loaded from: classes.dex */
public final class NotificationCompat$BigTextStyle extends BasePlayer {
    public CharSequence mBigText;

    @Override // androidx.media3.common.BasePlayer
    public final void apply(ImageLoader$Builder imageLoader$Builder) {
        new Notification.BigTextStyle((Notification.Builder) imageLoader$Builder.applicationContext).setBigContentTitle(null).bigText(this.mBigText);
    }

    @Override // androidx.media3.common.BasePlayer
    public final String getClassName() {
        return "androidx.core.app.NotificationCompat$BigTextStyle";
    }
}
