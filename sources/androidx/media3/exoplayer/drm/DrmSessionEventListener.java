package androidx.media3.exoplayer.drm;

import android.os.Handler;
import androidx.media3.common.util.ListenerSet$$ExternalSyntheticLambda1;
import androidx.media3.common.util.Util;
import androidx.media3.common.util.Util$$ExternalSyntheticLambda3;
import androidx.media3.exoplayer.source.MediaSource$MediaPeriodId;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public interface DrmSessionEventListener {

    public final class EventDispatcher {
        public final CopyOnWriteArrayList listenerAndHandlers;
        public final MediaSource$MediaPeriodId mediaPeriodId;
        public final int windowIndex;

        public final class ListenerAndHandler {
            public Handler handler;
            public Object listener;
        }

        public EventDispatcher(CopyOnWriteArrayList copyOnWriteArrayList, int i, MediaSource$MediaPeriodId mediaSource$MediaPeriodId) {
            this.listenerAndHandlers = copyOnWriteArrayList;
            this.windowIndex = i;
            this.mediaPeriodId = mediaSource$MediaPeriodId;
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [androidx.media3.exoplayer.drm.DrmSessionEventListener, java.lang.Object] */
        public final void drmKeysLoaded() {
            Iterator it = this.listenerAndHandlers.iterator();
            while (it.hasNext()) {
                ListenerAndHandler listenerAndHandler = (ListenerAndHandler) it.next();
                Util.postOrRun(listenerAndHandler.handler, new DrmSessionEventListener$EventDispatcher$$ExternalSyntheticLambda2(this, listenerAndHandler.listener, 2));
            }
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [androidx.media3.exoplayer.drm.DrmSessionEventListener, java.lang.Object] */
        public final void drmKeysRestored() {
            Iterator it = this.listenerAndHandlers.iterator();
            while (it.hasNext()) {
                ListenerAndHandler listenerAndHandler = (ListenerAndHandler) it.next();
                Util.postOrRun(listenerAndHandler.handler, new DrmSessionEventListener$EventDispatcher$$ExternalSyntheticLambda2(this, listenerAndHandler.listener, 1));
            }
        }

        public final void drmSessionAcquired(int i) {
            Iterator it = this.listenerAndHandlers.iterator();
            while (it.hasNext()) {
                ListenerAndHandler listenerAndHandler = (ListenerAndHandler) it.next();
                Util.postOrRun(listenerAndHandler.handler, new ListenerSet$$ExternalSyntheticLambda1(this, listenerAndHandler.listener, i, 4));
            }
        }

        public final void drmSessionManagerError(Exception exc) {
            Iterator it = this.listenerAndHandlers.iterator();
            while (it.hasNext()) {
                ListenerAndHandler listenerAndHandler = (ListenerAndHandler) it.next();
                Util.postOrRun(listenerAndHandler.handler, new Util$$ExternalSyntheticLambda3(this, listenerAndHandler.listener, exc, 6));
            }
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [androidx.media3.exoplayer.drm.DrmSessionEventListener, java.lang.Object] */
        public final void drmSessionReleased() {
            Iterator it = this.listenerAndHandlers.iterator();
            while (it.hasNext()) {
                ListenerAndHandler listenerAndHandler = (ListenerAndHandler) it.next();
                Util.postOrRun(listenerAndHandler.handler, new DrmSessionEventListener$EventDispatcher$$ExternalSyntheticLambda2(this, listenerAndHandler.listener, 0));
            }
        }
    }

    void onDrmKeysLoaded(int i, MediaSource$MediaPeriodId mediaSource$MediaPeriodId);

    void onDrmKeysRestored(int i, MediaSource$MediaPeriodId mediaSource$MediaPeriodId);

    void onDrmSessionAcquired(int i, MediaSource$MediaPeriodId mediaSource$MediaPeriodId, int i2);

    void onDrmSessionManagerError(int i, MediaSource$MediaPeriodId mediaSource$MediaPeriodId, Exception exc);

    void onDrmSessionReleased(int i, MediaSource$MediaPeriodId mediaSource$MediaPeriodId);
}
