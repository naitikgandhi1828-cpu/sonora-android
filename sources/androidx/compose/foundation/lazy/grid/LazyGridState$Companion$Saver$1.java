package androidx.compose.foundation.lazy.grid;

import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class LazyGridState$Companion$Saver$1 extends Lambda implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public static final LazyGridState$Companion$Saver$1 INSTANCE$1 = new LazyGridState$Companion$Saver$1(2, 1);
    public static final LazyGridState$Companion$Saver$1 INSTANCE = new LazyGridState$Companion$Saver$1(2, 0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LazyGridState$Companion$Saver$1(int i, int i2) {
        super(i);
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                LazyGridState lazyGridState = (LazyGridState) obj2;
                return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(lazyGridState.scrollPosition.index$delegate.getIntValue()), Integer.valueOf(lazyGridState.scrollPosition.scrollOffset$delegate.getIntValue())});
            default:
                ((Number) obj2).intValue();
                return new GridItemSpan(1);
        }
    }
}
