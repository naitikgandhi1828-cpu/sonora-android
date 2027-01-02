package com.sonora.player.ui.player;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.node.Snake;
import androidx.compose.ui.unit.Velocity;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import coil.util.Contexts;
import com.sonora.player.ui.common.Haptics;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class ArtworkPagerKt$ArtworkPager$3$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ MutableState $canGoNext$delegate;
    public final /* synthetic */ MutableState $canGoPrevious$delegate;
    public final /* synthetic */ MutableState $currentSide$delegate;
    public final /* synthetic */ MutableState $currentStep$delegate;
    public final /* synthetic */ float $density;
    public final /* synthetic */ ParcelableSnapshotMutableFloatState $dragX$delegate;
    public final /* synthetic */ ParcelableSnapshotMutableFloatState $dragY$delegate;
    public final /* synthetic */ PagerGestureState $gesture;
    public final /* synthetic */ MutableState $next$delegate;
    public final /* synthetic */ MutableState $previous$delegate;
    public final /* synthetic */ ContextScope $scope;
    public final /* synthetic */ MutableState $swipeDown$delegate;
    public /* synthetic */ Object L$0;
    public int label;

    /* renamed from: com.sonora.player.ui.player.ArtworkPagerKt$ArtworkPager$3$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2 {
        public final /* synthetic */ MutableState $canGoNext$delegate;
        public final /* synthetic */ MutableState $canGoPrevious$delegate;
        public final /* synthetic */ MutableState $currentSide$delegate;
        public final /* synthetic */ MutableState $currentStep$delegate;
        public final /* synthetic */ float $density;
        public final /* synthetic */ ParcelableSnapshotMutableFloatState $dragX$delegate;
        public final /* synthetic */ ParcelableSnapshotMutableFloatState $dragY$delegate;
        public final /* synthetic */ PagerGestureState $gesture;
        public final /* synthetic */ MutableState $next$delegate;
        public final /* synthetic */ MutableState $previous$delegate;
        public final /* synthetic */ ContextScope $scope;
        public final /* synthetic */ float $slop;
        public final /* synthetic */ MutableState $swipeDown$delegate;
        public int I$0;
        public long J$0;
        public /* synthetic */ Object L$0;
        public PointerInputChange L$1;
        public VelocityTracker L$2;
        public DragAxis L$3;
        public int label;

        /* renamed from: com.sonora.player.ui.player.ArtworkPagerKt$ArtworkPager$3$1$1$1, reason: invalid class name and collision with other inner class name */
        public final class C00081 extends SuspendLambda implements Function2 {
            public final /* synthetic */ ParcelableSnapshotMutableFloatState $dragY$delegate;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00081(ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState, Continuation continuation) {
                super(2, continuation);
                this.$dragY$delegate = parcelableSnapshotMutableFloatState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C00081(this.$dragY$delegate, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00081) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = this.$dragY$delegate;
                    float floatValue = parcelableSnapshotMutableFloatState.getFloatValue();
                    SpringSpec swiftSpring = Contexts.swiftSpring(0.38d, 0.82d, new Float(0.1f));
                    ArtworkPagerKt$ArtworkPager$3$1$1$1$$ExternalSyntheticLambda0 artworkPagerKt$ArtworkPager$3$1$1$1$$ExternalSyntheticLambda0 = new ArtworkPagerKt$ArtworkPager$3$1$1$1$$ExternalSyntheticLambda0(parcelableSnapshotMutableFloatState, 0);
                    this.label = 1;
                    if (AnimatableKt.animate$default(floatValue, 0.0f, swiftSpring, artworkPagerKt$ArtworkPager$3$1$1$1$$ExternalSyntheticLambda0, this, 4) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* renamed from: com.sonora.player.ui.player.ArtworkPagerKt$ArtworkPager$3$1$1$2, reason: invalid class name */
        public final class AnonymousClass2 extends SuspendLambda implements Function2 {
            public final /* synthetic */ ParcelableSnapshotMutableFloatState $dragX$delegate;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState, Continuation continuation) {
                super(2, continuation);
                this.$dragX$delegate = parcelableSnapshotMutableFloatState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.$dragX$delegate, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = this.$dragX$delegate;
                    float floatValue = parcelableSnapshotMutableFloatState.getFloatValue();
                    SpringSpec swiftSpring = Contexts.swiftSpring(0.3d, 0.82d, new Float(0.1f));
                    ArtworkPagerKt$ArtworkPager$3$1$1$1$$ExternalSyntheticLambda0 artworkPagerKt$ArtworkPager$3$1$1$1$$ExternalSyntheticLambda0 = new ArtworkPagerKt$ArtworkPager$3$1$1$1$$ExternalSyntheticLambda0(parcelableSnapshotMutableFloatState, 1);
                    this.label = 1;
                    if (AnimatableKt.animate$default(floatValue, 0.0f, swiftSpring, artworkPagerKt$ArtworkPager$3$1$1$1$$ExternalSyntheticLambda0, this, 4) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* renamed from: com.sonora.player.ui.player.ArtworkPagerKt$ArtworkPager$3$1$1$3, reason: invalid class name */
        public final class AnonymousClass3 extends SuspendLambda implements Function2 {
            public final /* synthetic */ MutableState $currentStep$delegate;
            public final /* synthetic */ ParcelableSnapshotMutableFloatState $dragX$delegate;
            public final /* synthetic */ PagerGestureState $gesture;
            public final /* synthetic */ boolean $goNext;
            public final /* synthetic */ MutableState $next$delegate;
            public final /* synthetic */ MutableState $previous$delegate;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(boolean z, PagerGestureState pagerGestureState, MutableState mutableState, ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState, MutableState mutableState2, MutableState mutableState3, Continuation continuation) {
                super(2, continuation);
                this.$goNext = z;
                this.$gesture = pagerGestureState;
                this.$currentStep$delegate = mutableState;
                this.$dragX$delegate = parcelableSnapshotMutableFloatState;
                this.$next$delegate = mutableState2;
                this.$previous$delegate = mutableState3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                MutableState mutableState = this.$next$delegate;
                MutableState mutableState2 = this.$previous$delegate;
                return new AnonymousClass3(this.$goNext, this.$gesture, this.$currentStep$delegate, this.$dragX$delegate, mutableState, mutableState2, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                PagerGestureState pagerGestureState = this.$gesture;
                boolean z = this.$goNext;
                ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = this.$dragX$delegate;
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        MutableState mutableState = this.$currentStep$delegate;
                        float floatValue = z ? -((Number) mutableState.getValue()).floatValue() : ((Number) mutableState.getValue()).floatValue();
                        float floatValue2 = parcelableSnapshotMutableFloatState.getFloatValue();
                        SpringSpec swiftSpring = Contexts.swiftSpring(0.32d, 0.86d, new Float(0.5f));
                        ArtworkPagerKt$ArtworkPager$3$1$1$1$$ExternalSyntheticLambda0 artworkPagerKt$ArtworkPager$3$1$1$1$$ExternalSyntheticLambda0 = new ArtworkPagerKt$ArtworkPager$3$1$1$1$$ExternalSyntheticLambda0(parcelableSnapshotMutableFloatState, 2);
                        this.label = 1;
                        if (AnimatableKt.animate$default(floatValue2, floatValue, swiftSpring, artworkPagerKt$ArtworkPager$3$1$1$1$$ExternalSyntheticLambda0, this, 4) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    (z ? (Function0) this.$next$delegate.getValue() : (Function0) this.$previous$delegate.getValue()).invoke();
                    return Unit.INSTANCE;
                } finally {
                    parcelableSnapshotMutableFloatState.setFloatValue(0.0f);
                    pagerGestureState.isSettling = false;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PagerGestureState pagerGestureState, float f, float f2, ContextScope contextScope, ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState, MutableState mutableState, MutableState mutableState2, ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, MutableState mutableState7, Continuation continuation) {
            super(2, continuation);
            this.$gesture = pagerGestureState;
            this.$slop = f;
            this.$density = f2;
            this.$scope = contextScope;
            this.$dragY$delegate = parcelableSnapshotMutableFloatState;
            this.$canGoNext$delegate = mutableState;
            this.$canGoPrevious$delegate = mutableState2;
            this.$dragX$delegate = parcelableSnapshotMutableFloatState2;
            this.$swipeDown$delegate = mutableState3;
            this.$currentSide$delegate = mutableState4;
            this.$currentStep$delegate = mutableState5;
            this.$next$delegate = mutableState6;
            this.$previous$delegate = mutableState7;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            MutableState mutableState = this.$next$delegate;
            MutableState mutableState2 = this.$previous$delegate;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$gesture, this.$slop, this.$density, this.$scope, this.$dragY$delegate, this.$canGoNext$delegate, this.$canGoPrevious$delegate, this.$dragX$delegate, this.$swipeDown$delegate, this.$currentSide$delegate, this.$currentStep$delegate, mutableState, mutableState2, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x011b A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0162  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x0106 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:68:0x0107  */
        /* JADX WARN: Removed duplicated region for block: B:75:0x042d  */
        /* JADX WARN: Removed duplicated region for block: B:90:0x0472  */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v14, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r1v17 */
        /* JADX WARN: Type inference failed for: r3v15, types: [java.lang.Iterable, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v14 */
        /* JADX WARN: Type inference failed for: r6v15, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r6v16 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x0107 -> B:10:0x010d). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            MutableState mutableState;
            MutableState mutableState2;
            SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine;
            Object awaitFirstDown;
            PointerInputChange pointerInputChange;
            VelocityTracker velocityTracker;
            MutableState mutableState3;
            PagerGestureState pagerGestureState;
            DragAxis dragAxis;
            ContextScope contextScope;
            MutableState mutableState4;
            int i;
            long j;
            DragAxis dragAxis2;
            SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine2;
            ArtworkPagerMath$Outcome artworkPagerMath$Outcome;
            int i2;
            MutableState mutableState5;
            ArtworkPagerMath$Outcome artworkPagerMath$Outcome2;
            long j2;
            float f;
            AnonymousClass1 anonymousClass1;
            DragAxis dragAxis3;
            DragAxis dragAxis4;
            ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState;
            PagerGestureState pagerGestureState2;
            VelocityTracker velocityTracker2;
            Throwable th;
            ArtworkPagerMath$Outcome artworkPagerMath$Outcome3;
            ArtworkPagerMath$Outcome artworkPagerMath$Outcome4;
            boolean z;
            ?? r1;
            DragAxis dragAxis5;
            Object awaitPointerEvent;
            long j3;
            CoroutineSingletons coroutineSingletons;
            SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine3;
            Object obj2;
            ArtworkPagerMath$Outcome artworkPagerMath$Outcome5;
            ArtworkPagerMath$Outcome artworkPagerMath$Outcome6;
            boolean z2;
            ?? r6;
            Unit unit;
            ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState2;
            long m284minusMKHz9U;
            DragAxis dragAxis6;
            DragAxis dragAxis7;
            float m;
            float m281getXimpl;
            AnonymousClass1 anonymousClass12 = this;
            CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = anonymousClass12.label;
            MutableState mutableState6 = anonymousClass12.$currentSide$delegate;
            MutableState mutableState7 = anonymousClass12.$swipeDown$delegate;
            Unit unit2 = Unit.INSTANCE;
            MutableState mutableState8 = anonymousClass12.$canGoPrevious$delegate;
            MutableState mutableState9 = anonymousClass12.$canGoNext$delegate;
            MutableState mutableState10 = anonymousClass12.$next$delegate;
            MutableState mutableState11 = anonymousClass12.$currentStep$delegate;
            MutableState mutableState12 = anonymousClass12.$previous$delegate;
            ArtworkPagerMath$Outcome artworkPagerMath$Outcome7 = ArtworkPagerMath$Outcome.next;
            DragAxis dragAxis8 = DragAxis.undecided;
            ArtworkPagerMath$Outcome artworkPagerMath$Outcome8 = ArtworkPagerMath$Outcome.stay;
            DragAxis dragAxis9 = DragAxis.horizontal;
            DragAxis dragAxis10 = DragAxis.vertical;
            ContextScope contextScope2 = anonymousClass12.$scope;
            ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState3 = anonymousClass12.$dragX$delegate;
            ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState4 = anonymousClass12.$dragY$delegate;
            ArtworkPagerMath$Outcome artworkPagerMath$Outcome9 = artworkPagerMath$Outcome7;
            PagerGestureState pagerGestureState3 = anonymousClass12.$gesture;
            ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState5 = parcelableSnapshotMutableFloatState3;
            float f2 = anonymousClass12.$density;
            ArtworkPagerMath$Outcome artworkPagerMath$Outcome10 = artworkPagerMath$Outcome8;
            if (i3 == 0) {
                mutableState = mutableState8;
                mutableState2 = mutableState9;
                ResultKt.throwOnFailure(obj);
                pointerEventHandlerCoroutine = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) anonymousClass12.L$0;
                anonymousClass12.L$0 = pointerEventHandlerCoroutine;
                anonymousClass12.label = 1;
                awaitFirstDown = TapGestureDetectorKt.awaitFirstDown(pointerEventHandlerCoroutine, (r3 & 1) != 0, PointerEventPass.Main, anonymousClass12);
                if (awaitFirstDown == coroutineSingletons2) {
                    return coroutineSingletons2;
                }
            } else if (i3 == 1) {
                mutableState = mutableState8;
                mutableState2 = mutableState9;
                pointerEventHandlerCoroutine = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) anonymousClass12.L$0;
                ResultKt.throwOnFailure(obj);
                awaitFirstDown = obj;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i4 = anonymousClass12.I$0;
                mutableState2 = mutableState9;
                long j4 = anonymousClass12.J$0;
                DragAxis dragAxis11 = anonymousClass12.L$3;
                VelocityTracker velocityTracker3 = anonymousClass12.L$2;
                PointerInputChange pointerInputChange2 = anonymousClass12.L$1;
                pointerEventHandlerCoroutine2 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) anonymousClass12.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    i2 = i4;
                    mutableState3 = mutableState6;
                    awaitPointerEvent = obj;
                    pagerGestureState = pagerGestureState3;
                    PointerInputChange pointerInputChange3 = pointerInputChange2;
                    contextScope = contextScope2;
                    dragAxis = dragAxis9;
                    mutableState4 = mutableState8;
                    j = j4;
                    dragAxis4 = dragAxis11;
                    VelocityTracker velocityTracker4 = velocityTracker3;
                    try {
                        try {
                            try {
                                Iterator it = ((PointerEvent) awaitPointerEvent).changes.iterator();
                                while (it.hasNext()) {
                                    try {
                                        obj2 = it.next();
                                        coroutineSingletons = coroutineSingletons2;
                                        pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine2;
                                        Iterator it2 = it;
                                        if (!PointerId.m405equalsimpl0(((PointerInputChange) obj2).id, pointerInputChange3.id)) {
                                            pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine3;
                                            coroutineSingletons2 = coroutineSingletons;
                                            it = it2;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        velocityTracker2 = velocityTracker4;
                                        artworkPagerMath$Outcome = artworkPagerMath$Outcome10;
                                        pagerGestureState2 = pagerGestureState;
                                        f = 0.0f;
                                        mutableState5 = mutableState7;
                                        parcelableSnapshotMutableFloatState = parcelableSnapshotMutableFloatState5;
                                        long j5 = j;
                                        anonymousClass1 = this;
                                        dragAxis3 = dragAxis;
                                        artworkPagerMath$Outcome2 = artworkPagerMath$Outcome9;
                                        j2 = j5;
                                        velocityTracker2.getClass();
                                        long m413calculateVelocityAH228Gc = velocityTracker2.m413calculateVelocityAH228Gc(FragmentManager$FragmentIntentSenderContract.Velocity(Float.MAX_VALUE, Float.MAX_VALUE));
                                        if (dragAxis4 == dragAxis10) {
                                        }
                                        throw th;
                                    }
                                }
                                PointerInputChange pointerInputChange4 = (PointerInputChange) obj2;
                                if (pointerInputChange4 != null) {
                                    long j6 = pointerInputChange4.position;
                                    try {
                                        if (pointerInputChange4.pressed) {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    if (dragAxis4 == dragAxis8) {
                                                                        try {
                                                                            if (!pointerInputChange4.isConsumed()) {
                                                                                unit = unit2;
                                                                                parcelableSnapshotMutableFloatState2 = parcelableSnapshotMutableFloatState5;
                                                                                artworkPagerMath$Outcome = artworkPagerMath$Outcome10;
                                                                                pagerGestureState2 = pagerGestureState;
                                                                                mutableState5 = mutableState7;
                                                                                long j7 = j;
                                                                                anonymousClass1 = this;
                                                                                dragAxis3 = dragAxis;
                                                                                artworkPagerMath$Outcome2 = artworkPagerMath$Outcome9;
                                                                                j2 = j7;
                                                                            }
                                                                        } catch (Throwable th3) {
                                                                            th = th3;
                                                                            ArtworkPagerMath$Outcome artworkPagerMath$Outcome11 = artworkPagerMath$Outcome9;
                                                                            DragAxis dragAxis12 = dragAxis;
                                                                            pagerGestureState2 = pagerGestureState;
                                                                            j2 = j;
                                                                            anonymousClass1 = this;
                                                                            artworkPagerMath$Outcome = artworkPagerMath$Outcome10;
                                                                            mutableState5 = mutableState7;
                                                                            artworkPagerMath$Outcome2 = artworkPagerMath$Outcome11;
                                                                            velocityTracker2 = velocityTracker4;
                                                                            dragAxis3 = dragAxis12;
                                                                            parcelableSnapshotMutableFloatState = parcelableSnapshotMutableFloatState5;
                                                                            f = 0.0f;
                                                                            velocityTracker2.getClass();
                                                                            long m413calculateVelocityAH228Gc2 = velocityTracker2.m413calculateVelocityAH228Gc(FragmentManager$FragmentIntentSenderContract.Velocity(Float.MAX_VALUE, Float.MAX_VALUE));
                                                                            if (dragAxis4 == dragAxis10) {
                                                                            }
                                                                            throw th;
                                                                        }
                                                                    } else {
                                                                        unit = unit2;
                                                                        artworkPagerMath$Outcome = artworkPagerMath$Outcome10;
                                                                        pagerGestureState2 = pagerGestureState;
                                                                        long j8 = j;
                                                                        anonymousClass1 = this;
                                                                        dragAxis3 = dragAxis;
                                                                        artworkPagerMath$Outcome2 = artworkPagerMath$Outcome9;
                                                                        j2 = j8;
                                                                        mutableState5 = mutableState7;
                                                                        parcelableSnapshotMutableFloatState2 = parcelableSnapshotMutableFloatState5;
                                                                    }
                                                                    velocityTracker4.m412addPositionUv8p0NA(pointerInputChange4.uptimeMillis, j6);
                                                                    m284minusMKHz9U = Offset.m284minusMKHz9U(j6, pointerInputChange3.position);
                                                                    if (dragAxis4 == dragAxis8) {
                                                                        try {
                                                                            if (Offset.m280getDistanceimpl(m284minusMKHz9U) < anonymousClass1.$slop) {
                                                                                unit2 = unit;
                                                                                artworkPagerMath$Outcome9 = artworkPagerMath$Outcome2;
                                                                                mutableState7 = mutableState5;
                                                                                parcelableSnapshotMutableFloatState5 = parcelableSnapshotMutableFloatState2;
                                                                                coroutineSingletons2 = coroutineSingletons;
                                                                                artworkPagerMath$Outcome10 = artworkPagerMath$Outcome;
                                                                                pagerGestureState = pagerGestureState2;
                                                                                dragAxis2 = dragAxis4;
                                                                                velocityTracker = velocityTracker4;
                                                                                pointerInputChange = pointerInputChange3;
                                                                                dragAxis = dragAxis3;
                                                                                i = i2;
                                                                                pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine3;
                                                                                anonymousClass12 = anonymousClass1;
                                                                                j = m284minusMKHz9U;
                                                                                anonymousClass12.L$0 = pointerEventHandlerCoroutine2;
                                                                                anonymousClass12.L$1 = pointerInputChange;
                                                                                anonymousClass12.L$2 = velocityTracker;
                                                                                anonymousClass12.L$3 = dragAxis2;
                                                                                anonymousClass12.J$0 = j;
                                                                                anonymousClass12.I$0 = i;
                                                                                dragAxis5 = dragAxis2;
                                                                                anonymousClass12.label = 2;
                                                                                awaitPointerEvent = pointerEventHandlerCoroutine2.awaitPointerEvent(PointerEventPass.Main, anonymousClass12);
                                                                                if (awaitPointerEvent == coroutineSingletons2) {
                                                                                    return coroutineSingletons2;
                                                                                }
                                                                                i2 = i;
                                                                                pointerInputChange3 = pointerInputChange;
                                                                                velocityTracker4 = velocityTracker;
                                                                                dragAxis4 = dragAxis5;
                                                                                Iterator it3 = ((PointerEvent) awaitPointerEvent).changes.iterator();
                                                                                while (it3.hasNext()) {
                                                                                }
                                                                                coroutineSingletons = coroutineSingletons2;
                                                                                pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine2;
                                                                                obj2 = null;
                                                                                PointerInputChange pointerInputChange42 = (PointerInputChange) obj2;
                                                                                if (pointerInputChange42 != null) {
                                                                                }
                                                                            } else {
                                                                                dragAxis6 = Math.abs(Offset.m281getXimpl(m284minusMKHz9U)) > Math.abs(Offset.m282getYimpl(m284minusMKHz9U)) ? dragAxis3 : dragAxis10;
                                                                                if (dragAxis6 != dragAxis3) {
                                                                                    StandaloneCoroutine standaloneCoroutine = pagerGestureState2.settleY;
                                                                                    if (standaloneCoroutine != null) {
                                                                                        standaloneCoroutine.cancel(null);
                                                                                    }
                                                                                } else {
                                                                                    try {
                                                                                        StandaloneCoroutine standaloneCoroutine2 = pagerGestureState2.settleX;
                                                                                        if (standaloneCoroutine2 != null) {
                                                                                            standaloneCoroutine2.cancel(null);
                                                                                        }
                                                                                    } catch (Throwable th4) {
                                                                                        th = th4;
                                                                                        j2 = m284minusMKHz9U;
                                                                                        dragAxis4 = dragAxis6;
                                                                                        velocityTracker2 = velocityTracker4;
                                                                                        parcelableSnapshotMutableFloatState = parcelableSnapshotMutableFloatState2;
                                                                                        f = 0.0f;
                                                                                        velocityTracker2.getClass();
                                                                                        long m413calculateVelocityAH228Gc22 = velocityTracker2.m413calculateVelocityAH228Gc(FragmentManager$FragmentIntentSenderContract.Velocity(Float.MAX_VALUE, Float.MAX_VALUE));
                                                                                        if (dragAxis4 == dragAxis10) {
                                                                                        }
                                                                                        throw th;
                                                                                    }
                                                                                }
                                                                            }
                                                                        } catch (Throwable th5) {
                                                                            th = th5;
                                                                            j2 = m284minusMKHz9U;
                                                                        }
                                                                    } else {
                                                                        dragAxis6 = dragAxis4;
                                                                    }
                                                                    pointerInputChange42.consume();
                                                                    if (dragAxis6 == dragAxis10) {
                                                                        try {
                                                                            try {
                                                                                float max = Math.max(0.0f, Offset.m282getYimpl(m284minusMKHz9U) / f2);
                                                                                if (max < 120.0f) {
                                                                                    m = max * 0.75f;
                                                                                    dragAxis7 = dragAxis6;
                                                                                } else {
                                                                                    dragAxis7 = dragAxis6;
                                                                                    m = Scale$$ExternalSyntheticOutline0.m(max, 120.0f, 0.3f, 90.0f);
                                                                                }
                                                                                parcelableSnapshotMutableFloatState4.setFloatValue(m);
                                                                                parcelableSnapshotMutableFloatState = parcelableSnapshotMutableFloatState2;
                                                                            } catch (Throwable th6) {
                                                                                th = th6;
                                                                                dragAxis4 = dragAxis7;
                                                                                parcelableSnapshotMutableFloatState = parcelableSnapshotMutableFloatState2;
                                                                                f = 0.0f;
                                                                                j2 = m284minusMKHz9U;
                                                                                velocityTracker2 = velocityTracker4;
                                                                                velocityTracker2.getClass();
                                                                                long m413calculateVelocityAH228Gc222 = velocityTracker2.m413calculateVelocityAH228Gc(FragmentManager$FragmentIntentSenderContract.Velocity(Float.MAX_VALUE, Float.MAX_VALUE));
                                                                                if (dragAxis4 == dragAxis10) {
                                                                                    float m282getYimpl = Offset.m282getYimpl(j2) / f2;
                                                                                    float m597getYimpl = Velocity.m597getYimpl(m413calculateVelocityAH228Gc222) / f2;
                                                                                    float f3 = (((Float.isInfinite(m597getYimpl) || Float.isNaN(m597getYimpl)) ? f : m597getYimpl) * 0.25f) + m282getYimpl;
                                                                                    if (i2 != 0 && (m282getYimpl > 80.0f || f3 > 220.0f)) {
                                                                                        Haptics.perform(1);
                                                                                        ((Function0) mutableState5.getValue()).invoke();
                                                                                    }
                                                                                    pagerGestureState2.settleY = JobKt.launch$default(contextScope, null, null, new C00081(parcelableSnapshotMutableFloatState4, null), 3);
                                                                                } else {
                                                                                    ContextScope contextScope3 = contextScope;
                                                                                    if (dragAxis4 == dragAxis3) {
                                                                                        float m281getXimpl2 = Offset.m281getXimpl(j2) / f2;
                                                                                        float m596getXimpl = Velocity.m596getXimpl(m413calculateVelocityAH228Gc222) / f2;
                                                                                        if (Float.isInfinite(m596getXimpl) || Float.isNaN(m596getXimpl)) {
                                                                                            m596getXimpl = f;
                                                                                        }
                                                                                        float f4 = (m596getXimpl * 0.25f) + m281getXimpl2;
                                                                                        if (i2 != 0) {
                                                                                            artworkPagerMath$Outcome3 = DurationKt.outcome(m281getXimpl2, f4, ((Number) mutableState3.getValue()).floatValue(), ((Boolean) mutableState2.getValue()).booleanValue(), ((Boolean) mutableState4.getValue()).booleanValue());
                                                                                            artworkPagerMath$Outcome4 = artworkPagerMath$Outcome;
                                                                                        } else {
                                                                                            artworkPagerMath$Outcome3 = artworkPagerMath$Outcome;
                                                                                            artworkPagerMath$Outcome4 = artworkPagerMath$Outcome3;
                                                                                        }
                                                                                        if (artworkPagerMath$Outcome3 != artworkPagerMath$Outcome4) {
                                                                                            if (artworkPagerMath$Outcome3 == artworkPagerMath$Outcome2) {
                                                                                                r1 = 1;
                                                                                                z = true;
                                                                                            } else {
                                                                                                z = false;
                                                                                                r1 = 1;
                                                                                            }
                                                                                            pagerGestureState2.isSettling = r1;
                                                                                            Haptics.perform(r1);
                                                                                            ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState6 = anonymousClass1.$dragX$delegate;
                                                                                            PagerGestureState pagerGestureState4 = anonymousClass1.$gesture;
                                                                                            pagerGestureState4.settleX = JobKt.launch$default(contextScope3, null, null, new AnonymousClass3(z, pagerGestureState4, mutableState11, parcelableSnapshotMutableFloatState6, mutableState10, mutableState12, null), 3);
                                                                                        } else {
                                                                                            pagerGestureState2.settleX = JobKt.launch$default(contextScope3, null, null, new AnonymousClass2(parcelableSnapshotMutableFloatState, null), 3);
                                                                                        }
                                                                                    }
                                                                                }
                                                                                throw th;
                                                                            }
                                                                        } catch (Throwable th7) {
                                                                            th = th7;
                                                                            dragAxis7 = dragAxis6;
                                                                        }
                                                                    } else {
                                                                        try {
                                                                            try {
                                                                                dragAxis7 = dragAxis6;
                                                                                try {
                                                                                    boolean booleanValue = ((Boolean) mutableState2.getValue()).booleanValue();
                                                                                    boolean booleanValue2 = ((Boolean) mutableState4.getValue()).booleanValue();
                                                                                    f = 0.0f;
                                                                                    if ((m281getXimpl < 0.0f && !booleanValue) || (m281getXimpl > 0.0f && !booleanValue2)) {
                                                                                        m281getXimpl *= 0.2f;
                                                                                    }
                                                                                    parcelableSnapshotMutableFloatState.setFloatValue(m281getXimpl);
                                                                                } catch (Throwable th8) {
                                                                                    th = th8;
                                                                                }
                                                                            } catch (Throwable th9) {
                                                                                th = th9;
                                                                                dragAxis4 = dragAxis7;
                                                                                j2 = m284minusMKHz9U;
                                                                                velocityTracker2 = velocityTracker4;
                                                                                velocityTracker2.getClass();
                                                                                long m413calculateVelocityAH228Gc2222 = velocityTracker2.m413calculateVelocityAH228Gc(FragmentManager$FragmentIntentSenderContract.Velocity(Float.MAX_VALUE, Float.MAX_VALUE));
                                                                                if (dragAxis4 == dragAxis10) {
                                                                                }
                                                                                throw th;
                                                                            }
                                                                            parcelableSnapshotMutableFloatState = parcelableSnapshotMutableFloatState2;
                                                                        } catch (Throwable th10) {
                                                                            th = th10;
                                                                            parcelableSnapshotMutableFloatState = parcelableSnapshotMutableFloatState2;
                                                                            f = 0.0f;
                                                                            dragAxis4 = dragAxis7;
                                                                            j2 = m284minusMKHz9U;
                                                                            velocityTracker2 = velocityTracker4;
                                                                            velocityTracker2.getClass();
                                                                            long m413calculateVelocityAH228Gc22222 = velocityTracker2.m413calculateVelocityAH228Gc(FragmentManager$FragmentIntentSenderContract.Velocity(Float.MAX_VALUE, Float.MAX_VALUE));
                                                                            if (dragAxis4 == dragAxis10) {
                                                                            }
                                                                            throw th;
                                                                        }
                                                                        m281getXimpl = Offset.m281getXimpl(m284minusMKHz9U) / f2;
                                                                    }
                                                                    parcelableSnapshotMutableFloatState5 = parcelableSnapshotMutableFloatState;
                                                                    velocityTracker = velocityTracker4;
                                                                    pointerInputChange = pointerInputChange3;
                                                                    unit2 = unit;
                                                                    mutableState7 = mutableState5;
                                                                    i = i2;
                                                                    coroutineSingletons2 = coroutineSingletons;
                                                                    artworkPagerMath$Outcome10 = artworkPagerMath$Outcome;
                                                                    pagerGestureState = pagerGestureState2;
                                                                    dragAxis2 = dragAxis7;
                                                                    artworkPagerMath$Outcome9 = artworkPagerMath$Outcome2;
                                                                    dragAxis = dragAxis3;
                                                                    anonymousClass12.L$1 = pointerInputChange;
                                                                    anonymousClass12.L$2 = velocityTracker;
                                                                    anonymousClass12.L$3 = dragAxis2;
                                                                    anonymousClass12.J$0 = j;
                                                                    anonymousClass12.I$0 = i;
                                                                    awaitPointerEvent = pointerEventHandlerCoroutine2.awaitPointerEvent(PointerEventPass.Main, anonymousClass12);
                                                                    if (awaitPointerEvent == coroutineSingletons2) {
                                                                    }
                                                                } catch (Throwable th11) {
                                                                    th = th11;
                                                                }
                                                                dragAxis5 = dragAxis2;
                                                            } catch (Throwable th12) {
                                                                th = th12;
                                                                dragAxis7 = dragAxis6;
                                                            }
                                                        } catch (Throwable th13) {
                                                            th = th13;
                                                            parcelableSnapshotMutableFloatState = parcelableSnapshotMutableFloatState2;
                                                            f = 0.0f;
                                                        }
                                                    } catch (Throwable th14) {
                                                        th = th14;
                                                        dragAxis5 = dragAxis2;
                                                    }
                                                    pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine3;
                                                    anonymousClass12 = anonymousClass1;
                                                    j = m284minusMKHz9U;
                                                } catch (Throwable th15) {
                                                    th = th15;
                                                    artworkPagerMath$Outcome = artworkPagerMath$Outcome10;
                                                    pagerGestureState2 = pagerGestureState;
                                                    f = 0.0f;
                                                    mutableState5 = mutableState7;
                                                    parcelableSnapshotMutableFloatState = parcelableSnapshotMutableFloatState5;
                                                    long j9 = j;
                                                    anonymousClass1 = anonymousClass12;
                                                    dragAxis3 = dragAxis;
                                                    artworkPagerMath$Outcome2 = artworkPagerMath$Outcome9;
                                                    j2 = j9;
                                                    velocityTracker2 = velocityTracker;
                                                    i2 = i;
                                                    dragAxis4 = dragAxis5;
                                                    velocityTracker2.getClass();
                                                    long m413calculateVelocityAH228Gc222222 = velocityTracker2.m413calculateVelocityAH228Gc(FragmentManager$FragmentIntentSenderContract.Velocity(Float.MAX_VALUE, Float.MAX_VALUE));
                                                    if (dragAxis4 == dragAxis10) {
                                                    }
                                                    throw th;
                                                }
                                                anonymousClass12.label = 2;
                                            } catch (Throwable th16) {
                                                th = th16;
                                                dragAxis5 = dragAxis2;
                                            }
                                            anonymousClass12.L$0 = pointerEventHandlerCoroutine2;
                                        } else {
                                            i2 = 1;
                                        }
                                    } catch (Throwable th17) {
                                        th = th17;
                                        artworkPagerMath$Outcome = artworkPagerMath$Outcome10;
                                        pagerGestureState2 = pagerGestureState;
                                        f = 0.0f;
                                        mutableState5 = mutableState7;
                                        parcelableSnapshotMutableFloatState = parcelableSnapshotMutableFloatState5;
                                        j3 = j;
                                        anonymousClass1 = this;
                                        dragAxis3 = dragAxis;
                                        artworkPagerMath$Outcome2 = artworkPagerMath$Outcome9;
                                        j2 = j3;
                                        velocityTracker2 = velocityTracker4;
                                        velocityTracker2.getClass();
                                        long m413calculateVelocityAH228Gc2222222 = velocityTracker2.m413calculateVelocityAH228Gc(FragmentManager$FragmentIntentSenderContract.Velocity(Float.MAX_VALUE, Float.MAX_VALUE));
                                        if (dragAxis4 == dragAxis10) {
                                        }
                                        throw th;
                                    }
                                }
                                velocityTracker4.getClass();
                                long m413calculateVelocityAH228Gc3 = velocityTracker4.m413calculateVelocityAH228Gc(FragmentManager$FragmentIntentSenderContract.Velocity(Float.MAX_VALUE, Float.MAX_VALUE));
                                if (dragAxis4 == dragAxis10) {
                                    float m282getYimpl2 = Offset.m282getYimpl(j) / f2;
                                    float m597getYimpl2 = Velocity.m597getYimpl(m413calculateVelocityAH228Gc3) / f2;
                                    float f5 = (((Float.isInfinite(m597getYimpl2) || Float.isNaN(m597getYimpl2)) ? 0.0f : m597getYimpl2) * 0.25f) + m282getYimpl2;
                                    if (i2 != 0 && (m282getYimpl2 > 80.0f || f5 > 220.0f)) {
                                        Haptics.perform(1);
                                        ((Function0) mutableState7.getValue()).invoke();
                                    }
                                    pagerGestureState.settleY = JobKt.launch$default(contextScope, null, null, new C00081(parcelableSnapshotMutableFloatState4, null), 3);
                                } else {
                                    PagerGestureState pagerGestureState5 = pagerGestureState;
                                    ContextScope contextScope4 = contextScope;
                                    if (dragAxis4 == dragAxis) {
                                        float m281getXimpl3 = Offset.m281getXimpl(j) / f2;
                                        float m596getXimpl2 = Velocity.m596getXimpl(m413calculateVelocityAH228Gc3) / f2;
                                        float f6 = (((Float.isInfinite(m596getXimpl2) || Float.isNaN(m596getXimpl2)) ? 0.0f : m596getXimpl2) * 0.25f) + m281getXimpl3;
                                        if (i2 != 0) {
                                            artworkPagerMath$Outcome5 = DurationKt.outcome(m281getXimpl3, f6, ((Number) mutableState3.getValue()).floatValue(), ((Boolean) mutableState2.getValue()).booleanValue(), ((Boolean) mutableState4.getValue()).booleanValue());
                                            artworkPagerMath$Outcome6 = artworkPagerMath$Outcome10;
                                        } else {
                                            artworkPagerMath$Outcome5 = artworkPagerMath$Outcome10;
                                            artworkPagerMath$Outcome6 = artworkPagerMath$Outcome5;
                                        }
                                        if (artworkPagerMath$Outcome5 == artworkPagerMath$Outcome6) {
                                            pagerGestureState5.settleX = JobKt.launch$default(contextScope4, null, null, new AnonymousClass2(parcelableSnapshotMutableFloatState5, null), 3);
                                        } else {
                                            if (artworkPagerMath$Outcome5 == artworkPagerMath$Outcome9) {
                                                r6 = 1;
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                                r6 = 1;
                                            }
                                            pagerGestureState5.isSettling = r6;
                                            Haptics.perform(r6);
                                            ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState7 = this.$dragX$delegate;
                                            PagerGestureState pagerGestureState6 = this.$gesture;
                                            pagerGestureState6.settleX = JobKt.launch$default(contextScope4, null, null, new AnonymousClass3(z2, pagerGestureState6, mutableState11, parcelableSnapshotMutableFloatState7, mutableState10, mutableState12, null), 3);
                                        }
                                    }
                                }
                                return unit2;
                            } catch (Throwable th18) {
                                th = th18;
                                artworkPagerMath$Outcome = artworkPagerMath$Outcome10;
                                pagerGestureState2 = pagerGestureState;
                                f = 0.0f;
                                mutableState5 = mutableState7;
                                parcelableSnapshotMutableFloatState = parcelableSnapshotMutableFloatState5;
                                j3 = j;
                                anonymousClass1 = this;
                            }
                            coroutineSingletons = coroutineSingletons2;
                            pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine2;
                            obj2 = null;
                        } catch (Throwable th19) {
                            th = th19;
                            artworkPagerMath$Outcome = artworkPagerMath$Outcome10;
                            pagerGestureState2 = pagerGestureState;
                            f = 0.0f;
                            mutableState5 = mutableState7;
                            parcelableSnapshotMutableFloatState = parcelableSnapshotMutableFloatState5;
                            j3 = j;
                            anonymousClass1 = anonymousClass12;
                        }
                    } catch (Throwable th20) {
                        th = th20;
                        artworkPagerMath$Outcome = artworkPagerMath$Outcome10;
                        pagerGestureState2 = pagerGestureState;
                        f = 0.0f;
                        mutableState5 = mutableState7;
                        parcelableSnapshotMutableFloatState = parcelableSnapshotMutableFloatState5;
                        j3 = j;
                        anonymousClass1 = anonymousClass12;
                    }
                } catch (Throwable th21) {
                    th = th21;
                    contextScope = contextScope2;
                    artworkPagerMath$Outcome = artworkPagerMath$Outcome10;
                    i2 = i4;
                    velocityTracker2 = velocityTracker3;
                    f = 0.0f;
                    mutableState3 = mutableState6;
                    mutableState5 = mutableState7;
                    pagerGestureState2 = pagerGestureState3;
                    dragAxis3 = dragAxis9;
                    mutableState4 = mutableState8;
                    parcelableSnapshotMutableFloatState = parcelableSnapshotMutableFloatState5;
                    anonymousClass1 = anonymousClass12;
                    artworkPagerMath$Outcome2 = artworkPagerMath$Outcome9;
                    j2 = j4;
                    dragAxis4 = dragAxis11;
                    velocityTracker2.getClass();
                    long m413calculateVelocityAH228Gc22222222 = velocityTracker2.m413calculateVelocityAH228Gc(FragmentManager$FragmentIntentSenderContract.Velocity(Float.MAX_VALUE, Float.MAX_VALUE));
                    if (dragAxis4 == dragAxis10) {
                    }
                    throw th;
                }
            }
            pointerInputChange = (PointerInputChange) awaitFirstDown;
            if (pagerGestureState3.isSettling) {
                return unit2;
            }
            velocityTracker = new VelocityTracker();
            mutableState3 = mutableState6;
            pagerGestureState = pagerGestureState3;
            dragAxis = dragAxis9;
            velocityTracker.m412addPositionUv8p0NA(pointerInputChange.uptimeMillis, pointerInputChange.position);
            contextScope = contextScope2;
            mutableState4 = mutableState;
            i = 0;
            j = 0;
            dragAxis2 = dragAxis8;
            pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine;
            anonymousClass12.L$0 = pointerEventHandlerCoroutine2;
            anonymousClass12.L$1 = pointerInputChange;
            anonymousClass12.L$2 = velocityTracker;
            anonymousClass12.L$3 = dragAxis2;
            anonymousClass12.J$0 = j;
            anonymousClass12.I$0 = i;
            dragAxis5 = dragAxis2;
            anonymousClass12.label = 2;
            awaitPointerEvent = pointerEventHandlerCoroutine2.awaitPointerEvent(PointerEventPass.Main, anonymousClass12);
            if (awaitPointerEvent == coroutineSingletons2) {
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArtworkPagerKt$ArtworkPager$3$1(PagerGestureState pagerGestureState, float f, ContextScope contextScope, ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState, MutableState mutableState, MutableState mutableState2, ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, MutableState mutableState7, Continuation continuation) {
        super(2, continuation);
        this.$gesture = pagerGestureState;
        this.$density = f;
        this.$scope = contextScope;
        this.$dragY$delegate = parcelableSnapshotMutableFloatState;
        this.$canGoNext$delegate = mutableState;
        this.$canGoPrevious$delegate = mutableState2;
        this.$dragX$delegate = parcelableSnapshotMutableFloatState2;
        this.$swipeDown$delegate = mutableState3;
        this.$currentSide$delegate = mutableState4;
        this.$currentStep$delegate = mutableState5;
        this.$next$delegate = mutableState6;
        this.$previous$delegate = mutableState7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MutableState mutableState = this.$next$delegate;
        MutableState mutableState2 = this.$previous$delegate;
        ArtworkPagerKt$ArtworkPager$3$1 artworkPagerKt$ArtworkPager$3$1 = new ArtworkPagerKt$ArtworkPager$3$1(this.$gesture, this.$density, this.$scope, this.$dragY$delegate, this.$canGoNext$delegate, this.$canGoPrevious$delegate, this.$dragX$delegate, this.$swipeDown$delegate, this.$currentSide$delegate, this.$currentStep$delegate, mutableState, mutableState2, continuation);
        artworkPagerKt$ArtworkPager$3$1.L$0 = obj;
        return artworkPagerKt$ArtworkPager$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ArtworkPagerKt$ArtworkPager$3$1) create((SuspendingPointerInputModifierNodeImpl) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = (SuspendingPointerInputModifierNodeImpl) this.L$0;
            suspendingPointerInputModifierNodeImpl.getClass();
            float touchSlop = Snake.requireLayoutNode(suspendingPointerInputModifierNodeImpl).viewConfiguration.getTouchSlop();
            MutableState mutableState = this.$previous$delegate;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$gesture, touchSlop, this.$density, this.$scope, this.$dragY$delegate, this.$canGoNext$delegate, this.$canGoPrevious$delegate, this.$dragX$delegate, this.$swipeDown$delegate, this.$currentSide$delegate, this.$currentStep$delegate, this.$next$delegate, mutableState, null);
            this.label = 1;
            if (ScrollableKt.awaitEachGesture(suspendingPointerInputModifierNodeImpl, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
