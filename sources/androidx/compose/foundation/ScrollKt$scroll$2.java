package androidx.compose.foundation;

import androidx.compose.foundation.gestures.DefaultFlingBehavior;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class ScrollKt$scroll$2 extends Lambda implements Function3 {
    public final /* synthetic */ DefaultFlingBehavior $flingBehavior;
    public final /* synthetic */ boolean $isScrollable;
    public final /* synthetic */ boolean $isVertical;
    public final /* synthetic */ boolean $reverseScrolling;
    public final /* synthetic */ ScrollState $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollKt$scroll$2(ScrollState scrollState, boolean z, DefaultFlingBehavior defaultFlingBehavior, boolean z2, boolean z3) {
        super(3);
        this.$state = scrollState;
        this.$reverseScrolling = z;
        this.$flingBehavior = defaultFlingBehavior;
        this.$isScrollable = z2;
        this.$isVertical = z3;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ComposerImpl composerImpl = (ComposerImpl) obj2;
        ((Number) obj3).intValue();
        composerImpl.startReplaceGroup(1478351300);
        ScrollState scrollState = this.$state;
        boolean z = this.$reverseScrolling;
        DefaultFlingBehavior defaultFlingBehavior = this.$flingBehavior;
        boolean z2 = this.$isScrollable;
        boolean z3 = this.$isVertical;
        Modifier then = ImageKt.scrollingContainer(new ScrollSemanticsElement(scrollState, z, defaultFlingBehavior, z2, z3), scrollState, z3 ? Orientation.Vertical : Orientation.Horizontal, z2, z, defaultFlingBehavior, scrollState.internalInteractionSource, composerImpl).then(new ScrollingLayoutElement(this.$state, this.$reverseScrolling, this.$isVertical));
        composerImpl.end(false);
        return then;
    }
}
