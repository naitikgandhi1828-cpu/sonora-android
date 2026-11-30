package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.runtime.Recomposer$effectJob$1$1;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollNode;
import androidx.compose.ui.node.Snake;
import androidx.compose.ui.unit.Velocity;
import androidx.media3.extractor.ts.TsUtil;
import coil.ImageLoader$Builder;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$LongRef;

/* loaded from: classes.dex */
public final class ScrollingLogic {
    public DefaultFlingBehavior flingBehavior;
    public ImageLoader$Builder nestedScrollDispatcher;
    public Orientation orientation;
    public OverscrollEffect overscrollEffect;
    public boolean reverseDirection;
    public ScrollableState scrollableState;
    public int latestScrollSource = 1;
    public ScrollScope outerStateScope = ScrollableKt.NoOpScrollScope;
    public final ScrollingLogic$nestedScrollScope$1 nestedScrollScope = new ScrollingLogic$nestedScrollScope$1(this);
    public final Recomposer$effectJob$1$1 performScrollForOverscroll = new Recomposer$effectJob$1$1(10, this);

    public ScrollingLogic(ScrollableState scrollableState, OverscrollEffect overscrollEffect, DefaultFlingBehavior defaultFlingBehavior, Orientation orientation, boolean z, ImageLoader$Builder imageLoader$Builder) {
        this.scrollableState = scrollableState;
        this.overscrollEffect = overscrollEffect;
        this.flingBehavior = defaultFlingBehavior;
        this.orientation = orientation;
        this.reverseDirection = z;
        this.nestedScrollDispatcher = imageLoader$Builder;
    }

    /* renamed from: access$performScroll-3eAAhYA, reason: not valid java name */
    public static final long m66access$performScroll3eAAhYA(ScrollingLogic scrollingLogic, ScrollScope scrollScope, long j, int i) {
        long j2;
        NestedScrollNode nestedScrollNode = (NestedScrollNode) scrollingLogic.nestedScrollDispatcher.applicationContext;
        NestedScrollNode nestedScrollNode2 = null;
        NestedScrollNode nestedScrollNode3 = (nestedScrollNode == null || !nestedScrollNode.isAttached) ? null : (NestedScrollNode) Snake.findNearestAncestor(nestedScrollNode);
        long j3 = 0;
        long mo208onPreScrollOzD1aCk = nestedScrollNode3 != null ? nestedScrollNode3.mo208onPreScrollOzD1aCk(j, i) : 0L;
        long m284minusMKHz9U = Offset.m284minusMKHz9U(j, mo208onPreScrollOzD1aCk);
        long m68reverseIfNeededMKHz9U = scrollingLogic.m68reverseIfNeededMKHz9U(scrollingLogic.m70toOffsettuRUvjQ(scrollScope.scrollBy(scrollingLogic.m69toFloatk4lQ0M(scrollingLogic.m68reverseIfNeededMKHz9U(Offset.m278copydBAh8RU$default(m284minusMKHz9U, 0.0f, scrollingLogic.orientation == Orientation.Horizontal ? 1 : 2))))));
        long m284minusMKHz9U2 = Offset.m284minusMKHz9U(m284minusMKHz9U, m68reverseIfNeededMKHz9U);
        NestedScrollNode nestedScrollNode4 = (NestedScrollNode) scrollingLogic.nestedScrollDispatcher.applicationContext;
        if (nestedScrollNode4 != null && nestedScrollNode4.isAttached) {
            nestedScrollNode2 = (NestedScrollNode) Snake.findNearestAncestor(nestedScrollNode4);
        }
        NestedScrollNode nestedScrollNode5 = nestedScrollNode2;
        if (nestedScrollNode5 != null) {
            j2 = m68reverseIfNeededMKHz9U;
            j3 = nestedScrollNode5.mo65onPostScrollDzOQY0M(i, m68reverseIfNeededMKHz9U, m284minusMKHz9U2);
        } else {
            j2 = m68reverseIfNeededMKHz9U;
        }
        return Offset.m285plusMKHz9U(Offset.m285plusMKHz9U(mo208onPreScrollOzD1aCk, j2), j3);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: doFlingAnimation-QWom1Mo, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m67doFlingAnimationQWom1Mo(long j, ContinuationImpl continuationImpl) {
        ScrollingLogic$doFlingAnimation$1 scrollingLogic$doFlingAnimation$1;
        int i;
        Ref$LongRef ref$LongRef;
        if (continuationImpl instanceof ScrollingLogic$doFlingAnimation$1) {
            scrollingLogic$doFlingAnimation$1 = (ScrollingLogic$doFlingAnimation$1) continuationImpl;
            int i2 = scrollingLogic$doFlingAnimation$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                scrollingLogic$doFlingAnimation$1.label = i2 - Integer.MIN_VALUE;
                Object obj = scrollingLogic$doFlingAnimation$1.result;
                Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = scrollingLogic$doFlingAnimation$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Ref$LongRef ref$LongRef2 = new Ref$LongRef();
                    ref$LongRef2.element = j;
                    MutatePriority mutatePriority = MutatePriority.Default;
                    Function2 scrollingLogic$doFlingAnimation$2 = new ScrollingLogic$doFlingAnimation$2(this, ref$LongRef2, j, null);
                    scrollingLogic$doFlingAnimation$1.L$0 = ref$LongRef2;
                    scrollingLogic$doFlingAnimation$1.label = 1;
                    if (scroll(mutatePriority, scrollingLogic$doFlingAnimation$2, scrollingLogic$doFlingAnimation$1) == obj2) {
                        return obj2;
                    }
                    ref$LongRef = ref$LongRef2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ref$LongRef = scrollingLogic$doFlingAnimation$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                return new Velocity(ref$LongRef.element);
            }
        }
        scrollingLogic$doFlingAnimation$1 = new ScrollingLogic$doFlingAnimation$1(this, continuationImpl);
        Object obj3 = scrollingLogic$doFlingAnimation$1.result;
        Object obj22 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = scrollingLogic$doFlingAnimation$1.label;
        if (i != 0) {
        }
        return new Velocity(ref$LongRef.element);
    }

    public final float reverseIfNeeded(float f) {
        return this.reverseDirection ? f * (-1) : f;
    }

    /* renamed from: reverseIfNeeded-MK-Hz9U, reason: not valid java name */
    public final long m68reverseIfNeededMKHz9U(long j) {
        return this.reverseDirection ? Offset.m286timestuRUvjQ(-1.0f, j) : j;
    }

    public final Object scroll(MutatePriority mutatePriority, Function2 function2, ContinuationImpl continuationImpl) {
        Object scroll = this.scrollableState.scroll(mutatePriority, new ScrollingLogic$scroll$2(this, function2, null), continuationImpl);
        return scroll == CoroutineSingletons.COROUTINE_SUSPENDED ? scroll : Unit.INSTANCE;
    }

    /* renamed from: toFloat-k-4lQ0M, reason: not valid java name */
    public final float m69toFloatk4lQ0M(long j) {
        return this.orientation == Orientation.Horizontal ? Offset.m281getXimpl(j) : Offset.m282getYimpl(j);
    }

    /* renamed from: toOffset-tuRUvjQ, reason: not valid java name */
    public final long m70toOffsettuRUvjQ(float f) {
        if (f == 0.0f) {
            return 0L;
        }
        return this.orientation == Orientation.Horizontal ? TsUtil.Offset(f, 0.0f) : TsUtil.Offset(0.0f, f);
    }
}
