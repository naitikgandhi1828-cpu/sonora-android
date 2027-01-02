package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.grid.LazyGridItemScopeImpl;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class LazyListIntervalContent$item$3 extends Lambda implements Function4 {
    public final /* synthetic */ ComposableLambdaImpl $content;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LazyListIntervalContent$item$3(ComposableLambdaImpl composableLambdaImpl, int i) {
        super(4);
        this.$r8$classId = i;
        this.$content = composableLambdaImpl;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj;
                ((Number) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) obj3;
                int intValue = ((Number) obj4).intValue();
                if ((intValue & 6) == 0) {
                    intValue |= composerImpl.changed(lazyItemScopeImpl) ? 4 : 2;
                }
                if ((intValue & 131) == 130 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    this.$content.invoke(lazyItemScopeImpl, composerImpl, Integer.valueOf(intValue & 14));
                }
                break;
            default:
                LazyGridItemScopeImpl lazyGridItemScopeImpl = (LazyGridItemScopeImpl) obj;
                ((Number) obj2).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) obj3;
                int intValue2 = ((Number) obj4).intValue();
                if ((intValue2 & 6) == 0) {
                    intValue2 |= composerImpl2.changed(lazyGridItemScopeImpl) ? 4 : 2;
                }
                if ((intValue2 & 131) == 130 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    this.$content.invoke(lazyGridItemScopeImpl, composerImpl2, Integer.valueOf(intValue2 & 14));
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
