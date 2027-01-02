package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.grid.LazyGridItemProviderImpl;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider;
import androidx.compose.foundation.text.selection.SimpleLayoutKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutIdKt;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class LazyListItemProviderImpl$Item$2 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $index;
    public final /* synthetic */ Object $key;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $tmp0_rcvr;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LazyListItemProviderImpl$Item$2(LazyLayoutItemProvider lazyLayoutItemProvider, int i, Object obj, int i2, int i3) {
        super(2);
        this.$r8$classId = i3;
        this.$tmp0_rcvr = lazyLayoutItemProvider;
        this.$index = i;
        this.$key = obj;
        this.$$changed = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        ComposerImpl composerImpl = (ComposerImpl) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                ((LazyListItemProviderImpl) this.$tmp0_rcvr).Item(this.$index, this.$key, composerImpl, updateChangedFlags);
                break;
            case 1:
                int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                ((LazyGridItemProviderImpl) this.$tmp0_rcvr).Item(this.$index, this.$key, composerImpl, updateChangedFlags2);
                break;
            case 2:
                int updateChangedFlags3 = AnchoredGroupPath.updateChangedFlags(this.$index | 1);
                SimpleLayoutKt.SelectionContainer((Modifier) this.$tmp0_rcvr, (ComposableLambdaImpl) this.$key, composerImpl, updateChangedFlags3, this.$$changed);
                break;
            default:
                int updateChangedFlags4 = AnchoredGroupPath.updateChangedFlags(this.$index | 1);
                LayoutIdKt.SubcomposeLayout((Modifier) this.$tmp0_rcvr, (Function2) this.$key, composerImpl, updateChangedFlags4, this.$$changed);
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LazyListItemProviderImpl$Item$2(Modifier modifier, Function2 function2, int i, int i2, int i3) {
        super(2);
        this.$r8$classId = i3;
        this.$tmp0_rcvr = modifier;
        this.$key = function2;
        this.$index = i;
        this.$$changed = i2;
    }
}
