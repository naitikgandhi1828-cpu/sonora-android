package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class LazyLayoutItemContentFactoryKt$SkippableItem$2 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $index;
    public final /* synthetic */ Object $itemProvider;
    public final /* synthetic */ Object $key;
    public final /* synthetic */ int $r8$classId = 0;
    public final /* synthetic */ Object $saveableStateHolder;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyLayoutItemContentFactoryKt$SkippableItem$2(LazyLayoutItemProvider lazyLayoutItemProvider, Object obj, int i, Object obj2, int i2) {
        super(2);
        this.$itemProvider = lazyLayoutItemProvider;
        this.$saveableStateHolder = obj;
        this.$index = i;
        this.$key = obj2;
        this.$$changed = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Number) obj2).intValue();
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                int i = this.$index;
                Object obj3 = this.$key;
                LazyLayoutKt.m121access$SkippableItemJVlU9Rs((LazyLayoutItemProvider) this.$itemProvider, this.$saveableStateHolder, i, obj3, (ComposerImpl) obj, updateChangedFlags);
                break;
            default:
                ((Number) obj2).intValue();
                int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) this.$key;
                LazyLayoutKt.LazyLayoutPinnableItem(this.$saveableStateHolder, this.$index, (LazyLayoutPinnedItemList) this.$itemProvider, composableLambdaImpl, (ComposerImpl) obj, updateChangedFlags2);
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyLayoutItemContentFactoryKt$SkippableItem$2(Object obj, int i, LazyLayoutPinnedItemList lazyLayoutPinnedItemList, ComposableLambdaImpl composableLambdaImpl, int i2) {
        super(2);
        this.$saveableStateHolder = obj;
        this.$index = i;
        this.$itemProvider = lazyLayoutPinnedItemList;
        this.$key = composableLambdaImpl;
        this.$$changed = i2;
    }
}
