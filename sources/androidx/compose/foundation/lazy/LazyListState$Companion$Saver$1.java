package androidx.compose.foundation.lazy;

import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class LazyListState$Companion$Saver$1 extends Lambda implements Function2 {
    public static final LazyListState$Companion$Saver$1 INSTANCE = new LazyListState$Companion$Saver$1(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LazyListState lazyListState = (LazyListState) obj2;
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(lazyListState.scrollPosition.index$delegate.getIntValue()), Integer.valueOf(lazyListState.scrollPosition.scrollOffset$delegate.getIntValue())});
    }
}
