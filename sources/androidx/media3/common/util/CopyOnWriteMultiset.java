package androidx.media3.common.util;

import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class CopyOnWriteMultiset implements Iterable {
    public final Object lock = new Object();
    public final HashMap elementCounts = new HashMap();
    public Set elementSet = Collections.emptySet();
    public List elements = Collections.emptyList();

    public final int count(DrmSessionEventListener.EventDispatcher eventDispatcher) {
        int intValue;
        synchronized (this.lock) {
            try {
                intValue = this.elementCounts.containsKey(eventDispatcher) ? ((Integer) this.elementCounts.get(eventDispatcher)).intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return intValue;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Iterator it;
        synchronized (this.lock) {
            it = this.elements.iterator();
        }
        return it;
    }
}
