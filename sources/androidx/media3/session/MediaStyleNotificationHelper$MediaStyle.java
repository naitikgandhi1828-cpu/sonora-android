package androidx.media3.session;

import android.app.Notification;
import android.media.session.MediaSession;
import android.os.Bundle;
import androidx.media3.common.BasePlayer;
import androidx.media3.common.util.Util;
import androidx.media3.session.legacy.MediaSessionCompat$MediaSessionImplApi29;
import coil.ImageLoader$Builder;

/* loaded from: classes.dex */
public final class MediaStyleNotificationHelper$MediaStyle extends BasePlayer {
    public int[] actionsToShowInCompact;
    public final MediaLibraryService$MediaLibrarySession session;

    public MediaStyleNotificationHelper$MediaStyle(MediaLibraryService$MediaLibrarySession mediaLibraryService$MediaLibrarySession) {
        super(1);
        this.session = mediaLibraryService$MediaLibrarySession;
    }

    @Override // androidx.media3.common.BasePlayer
    public final void apply(ImageLoader$Builder imageLoader$Builder) {
        Notification.MediaStyle mediaStyle = new Notification.MediaStyle();
        MediaLibraryService$MediaLibrarySession mediaLibraryService$MediaLibrarySession = this.session;
        Notification.MediaStyle mediaSession = mediaStyle.setMediaSession((MediaSession.Token) ((MediaSessionCompat$MediaSessionImplApi29) mediaLibraryService$MediaLibrarySession.impl.sessionLegacyStub.sessionCompat.applicationContext).mToken.mInner);
        int[] iArr = this.actionsToShowInCompact;
        if (iArr != null) {
            mediaSession.setShowActionsInCompactView(iArr);
        }
        int i = Util.SDK_INT;
        Notification.Builder builder = (Notification.Builder) imageLoader$Builder.applicationContext;
        builder.setStyle(mediaSession);
        Bundle bundle = new Bundle();
        bundle.putBundle("androidx.media3.session", mediaLibraryService$MediaLibrarySession.impl.sessionToken.toBundle());
        builder.addExtras(bundle);
    }
}
