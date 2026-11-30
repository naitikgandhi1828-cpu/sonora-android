package androidx.compose.foundation.gestures;

import androidx.compose.foundation.OverscrollEffect;

/* loaded from: classes.dex */
public final class ScrollingLogic$doFlingAnimation$2$reverseScope$1 implements ScrollScope {
    public final /* synthetic */ ScrollingLogic$nestedScrollScope$1 $nestedScrollScope;
    public final /* synthetic */ ScrollingLogic this$0;

    public ScrollingLogic$doFlingAnimation$2$reverseScope$1(ScrollingLogic scrollingLogic, ScrollingLogic$nestedScrollScope$1 scrollingLogic$nestedScrollScope$1) {
        this.this$0 = scrollingLogic;
        this.$nestedScrollScope = scrollingLogic$nestedScrollScope$1;
    }

    @Override // androidx.compose.foundation.gestures.ScrollScope
    public final float scrollBy(float f) {
        ScrollingLogic scrollingLogic = this.this$0;
        long m68reverseIfNeededMKHz9U = scrollingLogic.m68reverseIfNeededMKHz9U(scrollingLogic.m70toOffsettuRUvjQ(f));
        ScrollingLogic scrollingLogic2 = this.$nestedScrollScope.this$0;
        scrollingLogic2.latestScrollSource = 2;
        OverscrollEffect overscrollEffect = scrollingLogic2.overscrollEffect;
        return scrollingLogic.reverseIfNeeded(scrollingLogic.m69toFloatk4lQ0M((overscrollEffect == null || !(scrollingLogic2.scrollableState.getCanScrollForward() || scrollingLogic2.scrollableState.getCanScrollBackward())) ? ScrollingLogic.m66access$performScroll3eAAhYA(scrollingLogic2, scrollingLogic2.outerStateScope, m68reverseIfNeededMKHz9U, 2) : overscrollEffect.mo25applyToScrollRhakbz0(m68reverseIfNeededMKHz9U, scrollingLogic2.latestScrollSource, scrollingLogic2.performScrollForOverscroll)));
    }
}
