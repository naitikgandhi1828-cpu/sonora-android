package androidx.media3.session;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.media3.common.Player;
import coil.memory.RealStrongMemoryCache;
import coil.request.RequestService;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import com.sonora.player.audio.PlaybackService;
import com.sonora.player.audio.SessionPlayer;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class MediaLibraryService$MediaLibrarySession {
    public final MediaLibrarySessionImpl impl;
    public static final Object STATIC_LOCK = new Object();
    public static final HashMap SESSION_ID_TO_SESSION_MAP = new HashMap();

    public MediaLibraryService$MediaLibrarySession(PlaybackService playbackService, SessionPlayer sessionPlayer, PendingIntent pendingIntent, ImmutableList immutableList, RegularImmutableList regularImmutableList, RegularImmutableList regularImmutableList2, RequestService requestService, Bundle bundle, Bundle bundle2, RealStrongMemoryCache realStrongMemoryCache) {
        synchronized (STATIC_LOCK) {
            HashMap hashMap = SESSION_ID_TO_SESSION_MAP;
            if (hashMap.containsKey("")) {
                throw new IllegalStateException("Session ID must be unique. ID=");
            }
            hashMap.put("", this);
        }
        this.impl = new MediaLibrarySessionImpl(this, playbackService, sessionPlayer, pendingIntent, immutableList, regularImmutableList, regularImmutableList2, requestService, bundle, bundle2, realStrongMemoryCache);
    }

    public final Player getPlayer() {
        return (Player) this.impl.playerWrapper.window;
    }
}
