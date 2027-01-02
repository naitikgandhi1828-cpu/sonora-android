package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationScope;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.lazy.LazyListAnimateScrollScope;
import androidx.compose.foundation.lazy.LazyListMeasuredItem;
import androidx.compose.material3.ThumbNode$measure$3;
import androidx.compose.ui.unit.Density;
import coil.util.Collections;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public final class LazyAnimateScrollKt$animateScrollToItem$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Density $density;
    public final /* synthetic */ int $index;
    public final /* synthetic */ int $scrollOffset;
    public final /* synthetic */ LazyListAnimateScrollScope $this_animateScrollToItem;
    public float F$0;
    public float F$1;
    public float F$2;
    public int I$0;
    public /* synthetic */ Object L$0;
    public Ref$BooleanRef L$1;
    public Ref$ObjectRef L$2;
    public Ref$IntRef L$3;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyAnimateScrollKt$animateScrollToItem$2(int i, Density density, LazyListAnimateScrollScope lazyListAnimateScrollScope, int i2, Continuation continuation) {
        super(2, continuation);
        this.$index = i;
        this.$density = density;
        this.$this_animateScrollToItem = lazyListAnimateScrollScope;
        this.$scrollOffset = i2;
    }

    public static final boolean access$invokeSuspend$isOvershot(boolean z, LazyListAnimateScrollScope lazyListAnimateScrollScope, int i, int i2) {
        if (z) {
            if (lazyListAnimateScrollScope.getFirstVisibleItemIndex() <= i && (lazyListAnimateScrollScope.getFirstVisibleItemIndex() != i || lazyListAnimateScrollScope.state.scrollPosition.scrollOffset$delegate.getIntValue() <= i2)) {
                return false;
            }
        } else if (lazyListAnimateScrollScope.getFirstVisibleItemIndex() >= i && (lazyListAnimateScrollScope.getFirstVisibleItemIndex() != i || lazyListAnimateScrollScope.state.scrollPosition.scrollOffset$delegate.getIntValue() >= i2)) {
            return false;
        }
        return true;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LazyAnimateScrollKt$animateScrollToItem$2 lazyAnimateScrollKt$animateScrollToItem$2 = new LazyAnimateScrollKt$animateScrollToItem$2(this.$index, this.$density, this.$this_animateScrollToItem, this.$scrollOffset, continuation);
        lazyAnimateScrollKt$animateScrollToItem$2.L$0 = obj;
        return lazyAnimateScrollKt$animateScrollToItem$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LazyAnimateScrollKt$animateScrollToItem$2) create((ScrollScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b9 A[Catch: ItemFoundInScroll -> 0x01ba, TryCatch #4 {ItemFoundInScroll -> 0x01ba, blocks: (B:20:0x00b5, B:22:0x00b9, B:24:0x00c3, B:29:0x00e7), top: B:19:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0178 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0234 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x0179 -> B:16:0x0181). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i;
        int i2;
        LazyListAnimateScrollScope lazyListAnimateScrollScope;
        ScrollScope scrollScope;
        AnimationState copy$default;
        Float f;
        boolean z;
        ThumbNode$measure$3 thumbNode$measure$3;
        LazyListAnimateScrollScope lazyListAnimateScrollScope2;
        float f2;
        int i3;
        float f3;
        ScrollScope scrollScope2;
        float f4;
        Ref$BooleanRef ref$BooleanRef;
        Ref$ObjectRef ref$ObjectRef;
        Ref$IntRef ref$IntRef;
        ScrollScope scrollScope3;
        float max;
        int i4;
        CoroutineSingletons coroutineSingletons;
        Ref$BooleanRef ref$BooleanRef2;
        Ref$ObjectRef ref$ObjectRef2;
        Ref$IntRef ref$IntRef2;
        float f5;
        float f6;
        Density density = this.$density;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i5 = this.label;
        float f7 = 0.0f;
        int i6 = this.$scrollOffset;
        LazyListAnimateScrollScope lazyListAnimateScrollScope3 = this.$this_animateScrollToItem;
        int i7 = this.$index;
        try {
        } catch (ItemFoundInScroll e) {
            e = e;
        }
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            scrollScope = (ScrollScope) this.L$0;
            if (i7 < 0.0f) {
                throw new IllegalArgumentException(("Index should be non-negative (" + i7 + ')').toString());
            }
            float mo59toPx0680j_4 = density.mo59toPx0680j_4(LazyAnimateScrollKt.TargetDistance);
            float mo59toPx0680j_42 = density.mo59toPx0680j_4(LazyAnimateScrollKt.BoundDistance);
            float mo59toPx0680j_43 = density.mo59toPx0680j_4(LazyAnimateScrollKt.MinimumDistance);
            Ref$BooleanRef ref$BooleanRef3 = new Ref$BooleanRef();
            ref$BooleanRef3.element = true;
            Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
            ref$ObjectRef3.element = AnimatableKt.AnimationState$default(0.0f, 0.0f, 30);
            if (LazyAnimateScrollKt.isItemVisible(lazyListAnimateScrollScope3, i7)) {
                i = i7;
                i2 = i6;
                lazyListAnimateScrollScope = lazyListAnimateScrollScope3;
                try {
                    throw new ItemFoundInScroll(MathKt.roundToInt(lazyListAnimateScrollScope.calculateDistanceTo(i)), (AnimationState) ref$ObjectRef3.element);
                } catch (ItemFoundInScroll e2) {
                    e = e2;
                    copy$default = AnimatableKt.copy$default(e.previousAnimation, 0.0f);
                    float f8 = e.itemOffset + i2;
                    Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
                    f = new Float(f8);
                    if (((Number) copy$default.typeConverter.convertFromVector.invoke(copy$default.velocityVector)).floatValue() == 0.0f) {
                    }
                    thumbNode$measure$3 = new ThumbNode$measure$3(f8, ref$FloatRef, scrollScope, 2);
                    this.L$0 = scrollScope;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 2;
                    if (AnimatableKt.animateTo$default(copy$default, f, null, !z, thumbNode$measure$3, this, 2) == coroutineSingletons2) {
                    }
                    lazyListAnimateScrollScope.state.snapToItemIndexInternal$foundation_release(i, i2, true);
                    return Unit.INSTANCE;
                }
            }
            try {
                int i8 = i7 > lazyListAnimateScrollScope3.getFirstVisibleItemIndex() ? 1 : 0;
                Ref$IntRef ref$IntRef3 = new Ref$IntRef();
                ref$IntRef3.element = 1;
                f2 = mo59toPx0680j_43;
                i3 = i8;
                f3 = mo59toPx0680j_4;
                scrollScope2 = scrollScope;
                f4 = mo59toPx0680j_42;
                ref$BooleanRef = ref$BooleanRef3;
                ref$ObjectRef = ref$ObjectRef3;
                ref$IntRef = ref$IntRef3;
                if (ref$BooleanRef.element) {
                }
            } catch (ItemFoundInScroll e3) {
                e = e3;
                i = i7;
                i2 = i6;
                lazyListAnimateScrollScope2 = lazyListAnimateScrollScope3;
                lazyListAnimateScrollScope = lazyListAnimateScrollScope2;
                copy$default = AnimatableKt.copy$default(e.previousAnimation, 0.0f);
                float f82 = e.itemOffset + i2;
                Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
                f = new Float(f82);
                if (((Number) copy$default.typeConverter.convertFromVector.invoke(copy$default.velocityVector)).floatValue() == 0.0f) {
                }
                thumbNode$measure$3 = new ThumbNode$measure$3(f82, ref$FloatRef2, scrollScope, 2);
                this.L$0 = scrollScope;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.label = 2;
                if (AnimatableKt.animateTo$default(copy$default, f, null, !z, thumbNode$measure$3, this, 2) == coroutineSingletons2) {
                }
                lazyListAnimateScrollScope.state.snapToItemIndexInternal$foundation_release(i, i2, true);
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
        if (i5 != 1) {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            i = i7;
            i2 = i6;
            lazyListAnimateScrollScope = lazyListAnimateScrollScope3;
            lazyListAnimateScrollScope.state.snapToItemIndexInternal$foundation_release(i, i2, true);
            return Unit.INSTANCE;
        }
        i3 = this.I$0;
        float f9 = this.F$2;
        float f10 = this.F$1;
        float f11 = this.F$0;
        ref$IntRef = this.L$3;
        Ref$ObjectRef ref$ObjectRef4 = this.L$2;
        Ref$BooleanRef ref$BooleanRef4 = this.L$1;
        ScrollScope scrollScope4 = (ScrollScope) this.L$0;
        ResultKt.throwOnFailure(obj);
        i = i7;
        i2 = i6;
        lazyListAnimateScrollScope2 = lazyListAnimateScrollScope3;
        f2 = f9;
        scrollScope2 = scrollScope4;
        f4 = f10;
        ref$BooleanRef = ref$BooleanRef4;
        f3 = f11;
        ref$ObjectRef = ref$ObjectRef4;
        try {
            try {
                ref$IntRef.element++;
                if (ref$BooleanRef.element && lazyListAnimateScrollScope3.state.getLayoutInfo().totalItemsCount > 0) {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            float calculateDistanceTo = lazyListAnimateScrollScope3.calculateDistanceTo(i7) + i6;
                                            if (Math.abs(calculateDistanceTo) >= f3) {
                                                max = i3 != 0 ? f3 : -f3;
                                            } else {
                                                try {
                                                    max = Math.max(Math.abs(calculateDistanceTo), f2);
                                                    if (i3 == 0) {
                                                        max = -max;
                                                    }
                                                } catch (ItemFoundInScroll e4) {
                                                    e = e4;
                                                    scrollScope = scrollScope2;
                                                    i = i7;
                                                    i2 = i6;
                                                    lazyListAnimateScrollScope = lazyListAnimateScrollScope3;
                                                    copy$default = AnimatableKt.copy$default(e.previousAnimation, 0.0f);
                                                    float f822 = e.itemOffset + i2;
                                                    Ref$FloatRef ref$FloatRef22 = new Ref$FloatRef();
                                                    f = new Float(f822);
                                                    if (((Number) copy$default.typeConverter.convertFromVector.invoke(copy$default.velocityVector)).floatValue() == 0.0f) {
                                                    }
                                                    thumbNode$measure$3 = new ThumbNode$measure$3(f822, ref$FloatRef22, scrollScope, 2);
                                                    this.L$0 = scrollScope;
                                                    this.L$1 = null;
                                                    this.L$2 = null;
                                                    this.L$3 = null;
                                                    this.label = 2;
                                                    if (AnimatableKt.animateTo$default(copy$default, f, null, !z, thumbNode$measure$3, this, 2) == coroutineSingletons2) {
                                                    }
                                                    lazyListAnimateScrollScope.state.snapToItemIndexInternal$foundation_release(i, i2, true);
                                                    return Unit.INSTANCE;
                                                }
                                            }
                                            AnimationState copy$default2 = AnimatableKt.copy$default((AnimationState) ref$ObjectRef.element, f7);
                                            ref$ObjectRef.element = copy$default2;
                                            final Ref$FloatRef ref$FloatRef3 = new Ref$FloatRef();
                                            Float f12 = new Float(max);
                                            AnimationState animationState = (AnimationState) ref$ObjectRef.element;
                                            boolean z2 = ((Number) animationState.typeConverter.convertFromVector.invoke(animationState.velocityVector)).floatValue() == 0.0f;
                                            final LazyListAnimateScrollScope lazyListAnimateScrollScope4 = this.$this_animateScrollToItem;
                                            final int i9 = this.$index;
                                            boolean z3 = z2;
                                            final boolean z4 = i3 == 0;
                                            final int i10 = this.$scrollOffset;
                                            final float f13 = max;
                                            final ScrollScope scrollScope5 = scrollScope2;
                                            final Ref$BooleanRef ref$BooleanRef5 = ref$BooleanRef;
                                            final float f14 = f4;
                                            final Ref$IntRef ref$IntRef4 = ref$IntRef;
                                            final Ref$ObjectRef ref$ObjectRef5 = ref$ObjectRef;
                                            Function1 function1 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt$animateScrollToItem$2.3
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(1);
                                                }

                                                /* JADX WARN: Type inference failed for: r2v22, types: [java.lang.Object, java.util.List] */
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj2) {
                                                    AnimationScope animationScope = (AnimationScope) obj2;
                                                    LazyListAnimateScrollScope lazyListAnimateScrollScope5 = LazyListAnimateScrollScope.this;
                                                    int i11 = i9;
                                                    boolean isItemVisible = LazyAnimateScrollKt.isItemVisible(lazyListAnimateScrollScope5, i11);
                                                    Ref$BooleanRef ref$BooleanRef6 = ref$BooleanRef5;
                                                    int i12 = i10;
                                                    boolean z5 = z4;
                                                    if (!isItemVisible) {
                                                        float f15 = f13;
                                                        float coerceAtMost = f15 > 0.0f ? Collections.coerceAtMost(((Number) animationScope.value$delegate.getValue()).floatValue(), f15) : Collections.coerceAtLeast(((Number) animationScope.value$delegate.getValue()).floatValue(), f15);
                                                        Ref$FloatRef ref$FloatRef4 = ref$FloatRef3;
                                                        float f16 = coerceAtMost - ref$FloatRef4.element;
                                                        float scrollBy = scrollScope5.scrollBy(f16);
                                                        if (!LazyAnimateScrollKt.isItemVisible(lazyListAnimateScrollScope5, i11) && !LazyAnimateScrollKt$animateScrollToItem$2.access$invokeSuspend$isOvershot(z5, lazyListAnimateScrollScope5, i11, i12)) {
                                                            if (f16 != scrollBy) {
                                                                animationScope.cancelAnimation();
                                                                ref$BooleanRef6.element = false;
                                                                return Unit.INSTANCE;
                                                            }
                                                            ref$FloatRef4.element += f16;
                                                            float f17 = f14;
                                                            if (z5) {
                                                                if (((Number) animationScope.value$delegate.getValue()).floatValue() > f17) {
                                                                    animationScope.cancelAnimation();
                                                                }
                                                            } else if (((Number) animationScope.value$delegate.getValue()).floatValue() < (-f17)) {
                                                                animationScope.cancelAnimation();
                                                            }
                                                            Ref$IntRef ref$IntRef5 = ref$IntRef4;
                                                            if (z5) {
                                                                if (ref$IntRef5.element >= 2) {
                                                                    LazyListMeasuredItem lazyListMeasuredItem = (LazyListMeasuredItem) CollectionsKt.lastOrNull(lazyListAnimateScrollScope5.state.getLayoutInfo().visibleItemsInfo);
                                                                    if (i11 - (lazyListMeasuredItem != null ? lazyListMeasuredItem.index : 0) > 100) {
                                                                        lazyListAnimateScrollScope5.state.snapToItemIndexInternal$foundation_release(i11 - 100, 0, true);
                                                                    }
                                                                }
                                                            } else if (ref$IntRef5.element >= 2 && lazyListAnimateScrollScope5.getFirstVisibleItemIndex() - i11 > 100) {
                                                                lazyListAnimateScrollScope5.state.snapToItemIndexInternal$foundation_release(i11 + 100, 0, true);
                                                            }
                                                        }
                                                    }
                                                    if (LazyAnimateScrollKt$animateScrollToItem$2.access$invokeSuspend$isOvershot(z5, lazyListAnimateScrollScope5, i11, i12)) {
                                                        lazyListAnimateScrollScope5.state.snapToItemIndexInternal$foundation_release(i11, i12, true);
                                                        ref$BooleanRef6.element = false;
                                                        animationScope.cancelAnimation();
                                                    } else if (LazyAnimateScrollKt.isItemVisible(lazyListAnimateScrollScope5, i11)) {
                                                        throw new ItemFoundInScroll(MathKt.roundToInt(lazyListAnimateScrollScope5.calculateDistanceTo(i11)), (AnimationState) ref$ObjectRef5.element);
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                            };
                                            this.L$0 = scrollScope2;
                                            this.L$1 = ref$BooleanRef;
                                            this.L$2 = ref$ObjectRef;
                                            this.L$3 = ref$IntRef;
                                            this.F$0 = f3;
                                            this.F$1 = f4;
                                            this.F$2 = f2;
                                            this.I$0 = i3;
                                            this.label = 1;
                                            coroutineSingletons2 = coroutineSingletons;
                                            if (AnimatableKt.animateTo$default(copy$default2, f12, null, z3, function1, this, 2) != coroutineSingletons2) {
                                                return coroutineSingletons2;
                                            }
                                            scrollScope2 = scrollScope3;
                                            ref$ObjectRef = ref$ObjectRef2;
                                            ref$BooleanRef = ref$BooleanRef2;
                                            f4 = f6;
                                            ref$IntRef = ref$IntRef2;
                                            f3 = f5;
                                            ref$IntRef.element++;
                                            i7 = i;
                                            i6 = i2;
                                            lazyListAnimateScrollScope3 = lazyListAnimateScrollScope2;
                                            f7 = 0.0f;
                                            if (ref$BooleanRef.element) {
                                                float calculateDistanceTo2 = lazyListAnimateScrollScope3.calculateDistanceTo(i7) + i6;
                                                if (Math.abs(calculateDistanceTo2) >= f3) {
                                                }
                                                AnimationState copy$default22 = AnimatableKt.copy$default((AnimationState) ref$ObjectRef.element, f7);
                                                ref$ObjectRef.element = copy$default22;
                                                final Ref$FloatRef ref$FloatRef32 = new Ref$FloatRef();
                                                Float f122 = new Float(max);
                                                i4 = i7;
                                                AnimationState animationState2 = (AnimationState) ref$ObjectRef.element;
                                                i2 = i6;
                                                if (((Number) animationState2.typeConverter.convertFromVector.invoke(animationState2.velocityVector)).floatValue() == 0.0f) {
                                                }
                                                lazyListAnimateScrollScope2 = lazyListAnimateScrollScope3;
                                                final LazyListAnimateScrollScope lazyListAnimateScrollScope42 = this.$this_animateScrollToItem;
                                                coroutineSingletons = coroutineSingletons2;
                                                final int i92 = this.$index;
                                                boolean z32 = z2;
                                                if (i3 == 0) {
                                                }
                                                final int i102 = this.$scrollOffset;
                                                final float f132 = max;
                                                final ScrollScope scrollScope52 = scrollScope2;
                                                final Ref$BooleanRef ref$BooleanRef52 = ref$BooleanRef;
                                                final float f142 = f4;
                                                final Ref$IntRef ref$IntRef42 = ref$IntRef;
                                                final Ref$ObjectRef ref$ObjectRef52 = ref$ObjectRef;
                                                Function1 function12 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt$animateScrollToItem$2.3
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(1);
                                                    }

                                                    /* JADX WARN: Type inference failed for: r2v22, types: [java.lang.Object, java.util.List] */
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj2) {
                                                        AnimationScope animationScope = (AnimationScope) obj2;
                                                        LazyListAnimateScrollScope lazyListAnimateScrollScope5 = LazyListAnimateScrollScope.this;
                                                        int i11 = i92;
                                                        boolean isItemVisible = LazyAnimateScrollKt.isItemVisible(lazyListAnimateScrollScope5, i11);
                                                        Ref$BooleanRef ref$BooleanRef6 = ref$BooleanRef52;
                                                        int i12 = i102;
                                                        boolean z5 = z4;
                                                        if (!isItemVisible) {
                                                            float f15 = f132;
                                                            float coerceAtMost = f15 > 0.0f ? Collections.coerceAtMost(((Number) animationScope.value$delegate.getValue()).floatValue(), f15) : Collections.coerceAtLeast(((Number) animationScope.value$delegate.getValue()).floatValue(), f15);
                                                            Ref$FloatRef ref$FloatRef4 = ref$FloatRef32;
                                                            float f16 = coerceAtMost - ref$FloatRef4.element;
                                                            float scrollBy = scrollScope52.scrollBy(f16);
                                                            if (!LazyAnimateScrollKt.isItemVisible(lazyListAnimateScrollScope5, i11) && !LazyAnimateScrollKt$animateScrollToItem$2.access$invokeSuspend$isOvershot(z5, lazyListAnimateScrollScope5, i11, i12)) {
                                                                if (f16 != scrollBy) {
                                                                    animationScope.cancelAnimation();
                                                                    ref$BooleanRef6.element = false;
                                                                    return Unit.INSTANCE;
                                                                }
                                                                ref$FloatRef4.element += f16;
                                                                float f17 = f142;
                                                                if (z5) {
                                                                    if (((Number) animationScope.value$delegate.getValue()).floatValue() > f17) {
                                                                        animationScope.cancelAnimation();
                                                                    }
                                                                } else if (((Number) animationScope.value$delegate.getValue()).floatValue() < (-f17)) {
                                                                    animationScope.cancelAnimation();
                                                                }
                                                                Ref$IntRef ref$IntRef5 = ref$IntRef42;
                                                                if (z5) {
                                                                    if (ref$IntRef5.element >= 2) {
                                                                        LazyListMeasuredItem lazyListMeasuredItem = (LazyListMeasuredItem) CollectionsKt.lastOrNull(lazyListAnimateScrollScope5.state.getLayoutInfo().visibleItemsInfo);
                                                                        if (i11 - (lazyListMeasuredItem != null ? lazyListMeasuredItem.index : 0) > 100) {
                                                                            lazyListAnimateScrollScope5.state.snapToItemIndexInternal$foundation_release(i11 - 100, 0, true);
                                                                        }
                                                                    }
                                                                } else if (ref$IntRef5.element >= 2 && lazyListAnimateScrollScope5.getFirstVisibleItemIndex() - i11 > 100) {
                                                                    lazyListAnimateScrollScope5.state.snapToItemIndexInternal$foundation_release(i11 + 100, 0, true);
                                                                }
                                                            }
                                                        }
                                                        if (LazyAnimateScrollKt$animateScrollToItem$2.access$invokeSuspend$isOvershot(z5, lazyListAnimateScrollScope5, i11, i12)) {
                                                            lazyListAnimateScrollScope5.state.snapToItemIndexInternal$foundation_release(i11, i12, true);
                                                            ref$BooleanRef6.element = false;
                                                            animationScope.cancelAnimation();
                                                        } else if (LazyAnimateScrollKt.isItemVisible(lazyListAnimateScrollScope5, i11)) {
                                                            throw new ItemFoundInScroll(MathKt.roundToInt(lazyListAnimateScrollScope5.calculateDistanceTo(i11)), (AnimationState) ref$ObjectRef52.element);
                                                        }
                                                        return Unit.INSTANCE;
                                                    }
                                                };
                                                this.L$0 = scrollScope2;
                                                this.L$1 = ref$BooleanRef;
                                                this.L$2 = ref$ObjectRef;
                                                this.L$3 = ref$IntRef;
                                                this.F$0 = f3;
                                                this.F$1 = f4;
                                                this.F$2 = f2;
                                                this.I$0 = i3;
                                                this.label = 1;
                                                ref$BooleanRef2 = ref$BooleanRef;
                                                ref$ObjectRef2 = ref$ObjectRef;
                                                ref$IntRef2 = ref$IntRef;
                                                f5 = f3;
                                                f6 = f4;
                                                scrollScope3 = scrollScope2;
                                                i = i4;
                                                coroutineSingletons2 = coroutineSingletons;
                                                if (AnimatableKt.animateTo$default(copy$default22, f122, null, z32, function12, this, 2) != coroutineSingletons2) {
                                                }
                                            }
                                        } catch (ItemFoundInScroll e5) {
                                            e = e5;
                                            coroutineSingletons2 = coroutineSingletons;
                                            scrollScope = scrollScope3;
                                            lazyListAnimateScrollScope = lazyListAnimateScrollScope2;
                                            copy$default = AnimatableKt.copy$default(e.previousAnimation, 0.0f);
                                            float f8222 = e.itemOffset + i2;
                                            Ref$FloatRef ref$FloatRef222 = new Ref$FloatRef();
                                            f = new Float(f8222);
                                            z = ((Number) copy$default.typeConverter.convertFromVector.invoke(copy$default.velocityVector)).floatValue() == 0.0f;
                                            thumbNode$measure$3 = new ThumbNode$measure$3(f8222, ref$FloatRef222, scrollScope, 2);
                                            this.L$0 = scrollScope;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.L$3 = null;
                                            this.label = 2;
                                            if (AnimatableKt.animateTo$default(copy$default, f, null, !z, thumbNode$measure$3, this, 2) == coroutineSingletons2) {
                                                return coroutineSingletons2;
                                            }
                                            lazyListAnimateScrollScope.state.snapToItemIndexInternal$foundation_release(i, i2, true);
                                            return Unit.INSTANCE;
                                        }
                                        ref$BooleanRef2 = ref$BooleanRef;
                                        ref$ObjectRef2 = ref$ObjectRef;
                                        ref$IntRef2 = ref$IntRef;
                                        f5 = f3;
                                        f6 = f4;
                                        scrollScope3 = scrollScope2;
                                        i = i4;
                                    } catch (ItemFoundInScroll e6) {
                                        e = e6;
                                        scrollScope3 = scrollScope2;
                                        i2 = i6;
                                    }
                                    i4 = i7;
                                } catch (ItemFoundInScroll e7) {
                                    e = e7;
                                    scrollScope3 = scrollScope2;
                                    i = i4;
                                }
                                coroutineSingletons = coroutineSingletons2;
                            } catch (ItemFoundInScroll e8) {
                                e = e8;
                                scrollScope3 = scrollScope2;
                                lazyListAnimateScrollScope2 = lazyListAnimateScrollScope3;
                                i = i4;
                                scrollScope = scrollScope3;
                                lazyListAnimateScrollScope = lazyListAnimateScrollScope2;
                                copy$default = AnimatableKt.copy$default(e.previousAnimation, 0.0f);
                                float f82222 = e.itemOffset + i2;
                                Ref$FloatRef ref$FloatRef2222 = new Ref$FloatRef();
                                f = new Float(f82222);
                                if (((Number) copy$default.typeConverter.convertFromVector.invoke(copy$default.velocityVector)).floatValue() == 0.0f) {
                                }
                                thumbNode$measure$3 = new ThumbNode$measure$3(f82222, ref$FloatRef2222, scrollScope, 2);
                                this.L$0 = scrollScope;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.L$3 = null;
                                this.label = 2;
                                if (AnimatableKt.animateTo$default(copy$default, f, null, !z, thumbNode$measure$3, this, 2) == coroutineSingletons2) {
                                }
                                lazyListAnimateScrollScope.state.snapToItemIndexInternal$foundation_release(i, i2, true);
                                return Unit.INSTANCE;
                            }
                        } catch (ItemFoundInScroll e9) {
                            e = e9;
                            scrollScope3 = scrollScope2;
                            lazyListAnimateScrollScope2 = lazyListAnimateScrollScope3;
                        }
                        i2 = i6;
                    } catch (ItemFoundInScroll e10) {
                        e = e10;
                        scrollScope3 = scrollScope2;
                        i = i4;
                        scrollScope = scrollScope3;
                        lazyListAnimateScrollScope = lazyListAnimateScrollScope2;
                        copy$default = AnimatableKt.copy$default(e.previousAnimation, 0.0f);
                        float f822222 = e.itemOffset + i2;
                        Ref$FloatRef ref$FloatRef22222 = new Ref$FloatRef();
                        f = new Float(f822222);
                        if (((Number) copy$default.typeConverter.convertFromVector.invoke(copy$default.velocityVector)).floatValue() == 0.0f) {
                        }
                        thumbNode$measure$3 = new ThumbNode$measure$3(f822222, ref$FloatRef22222, scrollScope, 2);
                        this.L$0 = scrollScope;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 2;
                        if (AnimatableKt.animateTo$default(copy$default, f, null, !z, thumbNode$measure$3, this, 2) == coroutineSingletons2) {
                        }
                        lazyListAnimateScrollScope.state.snapToItemIndexInternal$foundation_release(i, i2, true);
                        return Unit.INSTANCE;
                    }
                    lazyListAnimateScrollScope2 = lazyListAnimateScrollScope3;
                }
            } catch (ItemFoundInScroll e11) {
                e = e11;
                scrollScope3 = scrollScope2;
                i = i7;
                i2 = i6;
                lazyListAnimateScrollScope2 = lazyListAnimateScrollScope3;
            }
            i7 = i;
            i6 = i2;
            lazyListAnimateScrollScope3 = lazyListAnimateScrollScope2;
            f7 = 0.0f;
        } catch (ItemFoundInScroll e12) {
            e = e12;
            scrollScope = scrollScope2;
            lazyListAnimateScrollScope = lazyListAnimateScrollScope2;
            copy$default = AnimatableKt.copy$default(e.previousAnimation, 0.0f);
            float f8222222 = e.itemOffset + i2;
            Ref$FloatRef ref$FloatRef222222 = new Ref$FloatRef();
            f = new Float(f8222222);
            if (((Number) copy$default.typeConverter.convertFromVector.invoke(copy$default.velocityVector)).floatValue() == 0.0f) {
            }
            thumbNode$measure$3 = new ThumbNode$measure$3(f8222222, ref$FloatRef222222, scrollScope, 2);
            this.L$0 = scrollScope;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.label = 2;
            if (AnimatableKt.animateTo$default(copy$default, f, null, !z, thumbNode$measure$3, this, 2) == coroutineSingletons2) {
            }
            lazyListAnimateScrollScope.state.snapToItemIndexInternal$foundation_release(i, i2, true);
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
