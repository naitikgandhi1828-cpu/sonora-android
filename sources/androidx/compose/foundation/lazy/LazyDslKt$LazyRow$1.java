package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.DefaultFlingBehavior;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.IntSizeKt;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class LazyDslKt$LazyRow$1 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ Function1 $content;
    public final /* synthetic */ PaddingValues $contentPadding;
    public final /* synthetic */ DefaultFlingBehavior $flingBehavior;
    public final /* synthetic */ Object $horizontalArrangement;
    public final /* synthetic */ Modifier $modifier;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ boolean $reverseLayout;
    public final /* synthetic */ LazyListState $state;
    public final /* synthetic */ boolean $userScrollEnabled;
    public final /* synthetic */ Object $verticalAlignment;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LazyDslKt$LazyRow$1(Modifier modifier, LazyListState lazyListState, PaddingValues paddingValues, boolean z, Object obj, Object obj2, DefaultFlingBehavior defaultFlingBehavior, boolean z2, Function1 function1, int i, int i2) {
        super(2);
        this.$r8$classId = i2;
        this.$modifier = modifier;
        this.$state = lazyListState;
        this.$contentPadding = paddingValues;
        this.$reverseLayout = z;
        this.$horizontalArrangement = obj;
        this.$verticalAlignment = obj2;
        this.$flingBehavior = defaultFlingBehavior;
        this.$userScrollEnabled = z2;
        this.$content = function1;
        this.$$changed = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Number) obj2).intValue();
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                BiasAlignment.Vertical vertical = (BiasAlignment.Vertical) this.$verticalAlignment;
                DefaultFlingBehavior defaultFlingBehavior = this.$flingBehavior;
                IntSizeKt.LazyRow(this.$modifier, this.$state, this.$contentPadding, this.$reverseLayout, (Arrangement.Horizontal) this.$horizontalArrangement, vertical, defaultFlingBehavior, this.$userScrollEnabled, this.$content, (ComposerImpl) obj, updateChangedFlags);
                break;
            default:
                ((Number) obj2).intValue();
                int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                Alignment.Horizontal horizontal = (Alignment.Horizontal) this.$verticalAlignment;
                DefaultFlingBehavior defaultFlingBehavior2 = this.$flingBehavior;
                IntSizeKt.LazyColumn(this.$modifier, this.$state, this.$contentPadding, this.$reverseLayout, (Arrangement.Vertical) this.$horizontalArrangement, horizontal, defaultFlingBehavior2, this.$userScrollEnabled, this.$content, (ComposerImpl) obj, updateChangedFlags2);
                break;
        }
        return Unit.INSTANCE;
    }
}
