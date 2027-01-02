package androidx.core.app;

import android.app.Notification;

/* loaded from: classes.dex */
public abstract class NotificationCompatBuilder$Api31Impl {
    public static void setAuthenticationRequired(Notification.Action.Builder builder) {
        builder.setAuthenticationRequired(false);
    }

    public static void setForegroundServiceBehavior(Notification.Builder builder, int i) {
        builder.setForegroundServiceBehavior(i);
    }
}
