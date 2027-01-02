package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;

/* loaded from: classes.dex */
public abstract class ScrollableKt {
    public static final ScrollableKt$NoOpScrollScope$1 NoOpScrollScope = new ScrollableKt$NoOpScrollScope$1();
    public static final ScrollableKt$DefaultScrollMotionDurationScale$1 DefaultScrollMotionDurationScale = new ScrollableKt$DefaultScrollMotionDurationScale$1();
    public static final ScrollableKt$UnityDensity$1 UnityDensity = new ScrollableKt$UnityDensity$1();

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: access$semanticsScrollBy-d-4ec7I, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m63access$semanticsScrollByd4ec7I(ScrollingLogic scrollingLogic, long j, ContinuationImpl continuationImpl) {
        ScrollableKt$semanticsScrollBy$1 scrollableKt$semanticsScrollBy$1;
        int i;
        Ref$FloatRef ref$FloatRef;
        if (continuationImpl instanceof ScrollableKt$semanticsScrollBy$1) {
            scrollableKt$semanticsScrollBy$1 = (ScrollableKt$semanticsScrollBy$1) continuationImpl;
            int i2 = scrollableKt$semanticsScrollBy$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                scrollableKt$semanticsScrollBy$1.label = i2 - Integer.MIN_VALUE;
                Object obj = scrollableKt$semanticsScrollBy$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = scrollableKt$semanticsScrollBy$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ref$FloatRef = new Ref$FloatRef();
                    MutatePriority mutatePriority = MutatePriority.Default;
                    ScrollableKt$semanticsScrollBy$2 scrollableKt$semanticsScrollBy$2 = new ScrollableKt$semanticsScrollBy$2(scrollingLogic, j, ref$FloatRef, null);
                    scrollableKt$semanticsScrollBy$1.L$0 = scrollingLogic;
                    scrollableKt$semanticsScrollBy$1.L$1 = ref$FloatRef;
                    scrollableKt$semanticsScrollBy$1.label = 1;
                    if (scrollingLogic.scroll(mutatePriority, scrollableKt$semanticsScrollBy$2, scrollableKt$semanticsScrollBy$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Ref$FloatRef ref$FloatRef2 = scrollableKt$semanticsScrollBy$1.L$1;
                    ScrollingLogic scrollingLogic2 = scrollableKt$semanticsScrollBy$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    ref$FloatRef = ref$FloatRef2;
                    scrollingLogic = scrollingLogic2;
                }
                return new Offset(scrollingLogic.m70toOffsettuRUvjQ(ref$FloatRef.element));
            }
        }
        scrollableKt$semanticsScrollBy$1 = new ScrollableKt$semanticsScrollBy$1(continuationImpl);
        Object obj2 = scrollableKt$semanticsScrollBy$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = scrollableKt$semanticsScrollBy$1.label;
        if (i != 0) {
        }
        return new Offset(scrollingLogic.m70toOffsettuRUvjQ(ref$FloatRef.element));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object animateScrollBy(ScrollableState scrollableState, float f, FiniteAnimationSpec finiteAnimationSpec, ContinuationImpl continuationImpl) {
        ScrollExtensionsKt$animateScrollBy$1 scrollExtensionsKt$animateScrollBy$1;
        int i;
        Ref$FloatRef ref$FloatRef;
        if (continuationImpl instanceof ScrollExtensionsKt$animateScrollBy$1) {
            scrollExtensionsKt$animateScrollBy$1 = (ScrollExtensionsKt$animateScrollBy$1) continuationImpl;
            int i2 = scrollExtensionsKt$animateScrollBy$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                scrollExtensionsKt$animateScrollBy$1.label = i2 - Integer.MIN_VALUE;
                Object obj = scrollExtensionsKt$animateScrollBy$1.result;
                Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = scrollExtensionsKt$animateScrollBy$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
                    Function2 scrollExtensionsKt$animateScrollBy$2 = new ScrollExtensionsKt$animateScrollBy$2(f, finiteAnimationSpec, ref$FloatRef2, null);
                    scrollExtensionsKt$animateScrollBy$1.L$0 = ref$FloatRef2;
                    scrollExtensionsKt$animateScrollBy$1.label = 1;
                    if (scrollableState.scroll(MutatePriority.Default, scrollExtensionsKt$animateScrollBy$2, scrollExtensionsKt$animateScrollBy$1) == obj2) {
                        return obj2;
                    }
                    ref$FloatRef = ref$FloatRef2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ref$FloatRef = scrollExtensionsKt$animateScrollBy$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                return new Float(ref$FloatRef.element);
            }
        }
        scrollExtensionsKt$animateScrollBy$1 = new ScrollExtensionsKt$animateScrollBy$1(continuationImpl);
        Object obj3 = scrollExtensionsKt$animateScrollBy$1.result;
        Object obj22 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = scrollExtensionsKt$animateScrollBy$1.label;
        if (i != 0) {
        }
        return new Float(ref$FloatRef.element);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0058 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0056 -> B:10:0x0059). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object awaitAllPointersUp(SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine, BaseContinuationImpl baseContinuationImpl) {
        ForEachGestureKt$awaitAllPointersUp$3 forEachGestureKt$awaitAllPointersUp$3;
        int i;
        int size;
        int i2;
        if (baseContinuationImpl instanceof ForEachGestureKt$awaitAllPointersUp$3) {
            forEachGestureKt$awaitAllPointersUp$3 = (ForEachGestureKt$awaitAllPointersUp$3) baseContinuationImpl;
            int i3 = forEachGestureKt$awaitAllPointersUp$3.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                forEachGestureKt$awaitAllPointersUp$3.label = i3 - Integer.MIN_VALUE;
                Object obj = forEachGestureKt$awaitAllPointersUp$3.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = forEachGestureKt$awaitAllPointersUp$3.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ?? r8 = SuspendingPointerInputModifierNodeImpl.this.currentEvent.changes;
                    int size2 = r8.size();
                    for (int i4 = 0; i4 < size2; i4++) {
                        if (((PointerInputChange) r8.get(i4)).pressed) {
                            PointerEventPass pointerEventPass = PointerEventPass.Final;
                            forEachGestureKt$awaitAllPointersUp$3.L$0 = pointerEventHandlerCoroutine;
                            forEachGestureKt$awaitAllPointersUp$3.label = 1;
                            obj = pointerEventHandlerCoroutine.awaitPointerEvent(pointerEventPass, forEachGestureKt$awaitAllPointersUp$3);
                            if (obj == coroutineSingletons) {
                            }
                            ?? r82 = ((PointerEvent) obj).changes;
                            size = r82.size();
                            i2 = 0;
                            while (i2 < size) {
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pointerEventHandlerCoroutine = forEachGestureKt$awaitAllPointersUp$3.L$0;
                ResultKt.throwOnFailure(obj);
                ?? r822 = ((PointerEvent) obj).changes;
                size = r822.size();
                i2 = 0;
                while (i2 < size) {
                    if (((PointerInputChange) r822.get(i2)).pressed) {
                        PointerEventPass pointerEventPass2 = PointerEventPass.Final;
                        forEachGestureKt$awaitAllPointersUp$3.L$0 = pointerEventHandlerCoroutine;
                        forEachGestureKt$awaitAllPointersUp$3.label = 1;
                        obj = pointerEventHandlerCoroutine.awaitPointerEvent(pointerEventPass2, forEachGestureKt$awaitAllPointersUp$3);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        ?? r8222 = ((PointerEvent) obj).changes;
                        size = r8222.size();
                        i2 = 0;
                        while (i2 < size) {
                        }
                    } else {
                        i2++;
                    }
                }
                return Unit.INSTANCE;
            }
        }
        forEachGestureKt$awaitAllPointersUp$3 = new ForEachGestureKt$awaitAllPointersUp$3(baseContinuationImpl);
        Object obj2 = forEachGestureKt$awaitAllPointersUp$3.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = forEachGestureKt$awaitAllPointersUp$3.label;
        if (i != 0) {
        }
    }

    public static final Object awaitEachGesture(SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl, Function2 function2, Continuation continuation) {
        Object awaitPointerEventScope = suspendingPointerInputModifierNodeImpl.awaitPointerEventScope(new ForEachGestureKt$awaitEachGesture$2(continuation.getContext(), function2, null), continuation);
        return awaitPointerEventScope == CoroutineSingletons.COROUTINE_SUSPENDED ? awaitPointerEventScope : Unit.INSTANCE;
    }

    public static final Modifier scrollable(Modifier modifier, ScrollableState scrollableState, Orientation orientation, OverscrollEffect overscrollEffect, boolean z, boolean z2, DefaultFlingBehavior defaultFlingBehavior, MutableInteractionSourceImpl mutableInteractionSourceImpl, BringIntoViewSpec bringIntoViewSpec) {
        return modifier.then(new ScrollableElement(overscrollEffect, bringIntoViewSpec, defaultFlingBehavior, orientation, scrollableState, mutableInteractionSourceImpl, z, z2));
    }
}
