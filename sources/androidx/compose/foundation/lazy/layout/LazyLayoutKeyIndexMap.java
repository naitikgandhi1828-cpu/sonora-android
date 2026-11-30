package androidx.compose.foundation.lazy.layout;

/* loaded from: classes.dex */
public interface LazyLayoutKeyIndexMap {

    public final class Empty implements LazyLayoutKeyIndexMap, PrefetchScheduler {
        public static final /* synthetic */ Empty $$INSTANCE = new Empty();

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap
        public int getIndex(Object obj) {
            return -1;
        }

        @Override // androidx.compose.foundation.lazy.layout.PrefetchScheduler
        public void schedulePrefetch(PrefetchHandleProvider$HandleAndRequestImpl prefetchHandleProvider$HandleAndRequestImpl) {
        }
    }

    int getIndex(Object obj);
}
