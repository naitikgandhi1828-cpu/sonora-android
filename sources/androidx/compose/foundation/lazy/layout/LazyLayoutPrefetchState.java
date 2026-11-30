package androidx.compose.foundation.lazy.layout;

import androidx.collection.MutableObjectLongMap;
import androidx.collection.ObjectLongMapKt;
import androidx.media3.extractor.mp4.BoxParser;
import coil.ImageLoader$Builder;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class LazyLayoutPrefetchState {
    public final Lambda onNestedPrefetch;
    public ImageLoader$Builder prefetchHandleProvider;
    public final BoxParser.EsdsData prefetchMetrics;

    public final class NestedPrefetchScopeImpl {
        public final ArrayList _requests = new ArrayList();

        public NestedPrefetchScopeImpl() {
        }
    }

    public interface PrefetchHandle {
        void cancel();

        void markAsUrgent();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LazyLayoutPrefetchState(Function1 function1) {
        this.onNestedPrefetch = (Lambda) function1;
        BoxParser.EsdsData esdsData = new BoxParser.EsdsData();
        int i = ObjectLongMapKt.$r8$clinit;
        esdsData.mimeType = new MutableObjectLongMap(6);
        esdsData.initializationData = new MutableObjectLongMap(6);
        this.prefetchMetrics = esdsData;
    }
}
