package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2$1;
import androidx.compose.material3.MaterialThemeKt$MaterialTheme$1;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.saveable.SaveableStateHolder;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LazyLayoutItemContentFactory {
    public final CoreTextFieldKt$CoreTextField$2$1.AnonymousClass1 itemProvider;
    public final LinkedHashMap lambdasCache = new LinkedHashMap();
    public final SaveableStateHolder saveableStateHolder;

    public final class CachedItemContent {
        public ComposableLambdaImpl _content;
        public final Object contentType;
        public int index;
        public final Object key;

        public CachedItemContent(int i, Object obj, Object obj2) {
            this.key = obj;
            this.contentType = obj2;
            this.index = i;
        }
    }

    public LazyLayoutItemContentFactory(SaveableStateHolder saveableStateHolder, CoreTextFieldKt$CoreTextField$2$1.AnonymousClass1 anonymousClass1) {
        this.saveableStateHolder = saveableStateHolder;
        this.itemProvider = anonymousClass1;
    }

    public final Function2 getContent(Object obj, int i, Object obj2) {
        ComposableLambdaImpl composableLambdaImpl;
        LinkedHashMap linkedHashMap = this.lambdasCache;
        CachedItemContent cachedItemContent = (CachedItemContent) linkedHashMap.get(obj);
        if (cachedItemContent != null && cachedItemContent.index == i && Intrinsics.areEqual(cachedItemContent.contentType, obj2)) {
            ComposableLambdaImpl composableLambdaImpl2 = cachedItemContent._content;
            if (composableLambdaImpl2 != null) {
                return composableLambdaImpl2;
            }
            composableLambdaImpl = new ComposableLambdaImpl(1403994769, new MaterialThemeKt$MaterialTheme$1(LazyLayoutItemContentFactory.this, 5, cachedItemContent), true);
            cachedItemContent._content = composableLambdaImpl;
        } else {
            CachedItemContent cachedItemContent2 = new CachedItemContent(i, obj, obj2);
            linkedHashMap.put(obj, cachedItemContent2);
            composableLambdaImpl = cachedItemContent2._content;
            if (composableLambdaImpl == null) {
                ComposableLambdaImpl composableLambdaImpl3 = new ComposableLambdaImpl(1403994769, new MaterialThemeKt$MaterialTheme$1(this, 5, cachedItemContent2), true);
                cachedItemContent2._content = composableLambdaImpl3;
                return composableLambdaImpl3;
            }
        }
        return composableLambdaImpl;
    }

    public final Object getContentType(Object obj) {
        if (obj == null) {
            return null;
        }
        CachedItemContent cachedItemContent = (CachedItemContent) this.lambdasCache.get(obj);
        if (cachedItemContent != null) {
            return cachedItemContent.contentType;
        }
        LazyLayoutItemProvider lazyLayoutItemProvider = (LazyLayoutItemProvider) this.itemProvider.invoke();
        int index = lazyLayoutItemProvider.getIndex(obj);
        if (index != -1) {
            return lazyLayoutItemProvider.getContentType(index);
        }
        return null;
    }
}
