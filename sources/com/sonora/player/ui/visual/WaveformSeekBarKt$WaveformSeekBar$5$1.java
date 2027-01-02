package com.sonora.player.ui.visual;

import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableDoubleState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import com.sonora.player.ui.common.Haptics;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class WaveformSeekBarKt$WaveformSeekBar$5$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ MutableState $began$delegate;
    public final /* synthetic */ MutableState $changed$delegate;
    public final /* synthetic */ MutableState $currentRange$delegate;
    public final /* synthetic */ MutableState $ended$delegate;
    public final /* synthetic */ MutableState $isScrubbing$delegate;
    public final /* synthetic */ ParcelableSnapshotMutableDoubleState $scrubFraction$delegate;
    public /* synthetic */ Object L$0;
    public int label;

    /* renamed from: com.sonora.player.ui.visual.WaveformSeekBarKt$WaveformSeekBar$5$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2 {
        public final /* synthetic */ MutableState $began$delegate;
        public final /* synthetic */ MutableState $changed$delegate;
        public final /* synthetic */ MutableState $currentRange$delegate;
        public final /* synthetic */ MutableState $ended$delegate;
        public final /* synthetic */ MutableState $isScrubbing$delegate;
        public final /* synthetic */ ParcelableSnapshotMutableDoubleState $scrubFraction$delegate;
        public float F$0;
        public float F$1;
        public /* synthetic */ Object L$0;
        public PointerInputChange L$1;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MutableState mutableState, MutableState mutableState2, ParcelableSnapshotMutableDoubleState parcelableSnapshotMutableDoubleState, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, Continuation continuation) {
            super(2, continuation);
            this.$isScrubbing$delegate = mutableState;
            this.$began$delegate = mutableState2;
            this.$scrubFraction$delegate = parcelableSnapshotMutableDoubleState;
            this.$changed$delegate = mutableState3;
            this.$currentRange$delegate = mutableState4;
            this.$ended$delegate = mutableState5;
        }

        public static final double invokeSuspend$fractionAt(float f, float f2) {
            return Math.min(1.0f, Math.max(0.0f, f2 / f));
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            MutableState mutableState = this.$currentRange$delegate;
            MutableState mutableState2 = this.$ended$delegate;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$isScrubbing$delegate, this.$began$delegate, this.$scrubFraction$delegate, this.$changed$delegate, mutableState, mutableState2, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x00cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:27:0x00f7  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00be A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:56:0x00ee A[SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Iterable, java.lang.Object] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00bc -> B:9:0x00bf). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine;
            Object awaitFirstDown;
            float f;
            PointerInputChange pointerInputChange;
            SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine2;
            float f2;
            ParcelableSnapshotMutableDoubleState parcelableSnapshotMutableDoubleState;
            Object awaitPointerEvent;
            Iterator it;
            CoroutineSingletons coroutineSingletons;
            ParcelableSnapshotMutableDoubleState parcelableSnapshotMutableDoubleState2;
            Object obj2;
            PointerInputChange pointerInputChange2;
            AnonymousClass1 anonymousClass1 = this;
            CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = anonymousClass1.label;
            MutableState mutableState = anonymousClass1.$ended$delegate;
            MutableState mutableState2 = anonymousClass1.$changed$delegate;
            MutableState mutableState3 = anonymousClass1.$isScrubbing$delegate;
            MutableState mutableState4 = anonymousClass1.$currentRange$delegate;
            int i2 = 2;
            ParcelableSnapshotMutableDoubleState parcelableSnapshotMutableDoubleState3 = anonymousClass1.$scrubFraction$delegate;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                pointerEventHandlerCoroutine = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) anonymousClass1.L$0;
                anonymousClass1.L$0 = pointerEventHandlerCoroutine;
                anonymousClass1.label = 1;
                awaitFirstDown = TapGestureDetectorKt.awaitFirstDown(pointerEventHandlerCoroutine, (r3 & 1) != 0, PointerEventPass.Main, anonymousClass1);
                if (awaitFirstDown == coroutineSingletons2) {
                    return coroutineSingletons2;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    f2 = anonymousClass1.F$1;
                    f = anonymousClass1.F$0;
                    pointerInputChange = anonymousClass1.L$1;
                    pointerEventHandlerCoroutine2 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) anonymousClass1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        awaitPointerEvent = obj;
                        it = ((PointerEvent) awaitPointerEvent).changes.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                coroutineSingletons = coroutineSingletons2;
                                parcelableSnapshotMutableDoubleState2 = parcelableSnapshotMutableDoubleState3;
                                obj2 = null;
                                break;
                            }
                            try {
                                try {
                                    obj2 = it.next();
                                    coroutineSingletons = coroutineSingletons2;
                                    if (PointerId.m405equalsimpl0(((PointerInputChange) obj2).id, pointerInputChange.id)) {
                                        break;
                                    }
                                    coroutineSingletons2 = coroutineSingletons;
                                    parcelableSnapshotMutableDoubleState3 = parcelableSnapshotMutableDoubleState2;
                                } catch (Throwable th) {
                                    th = th;
                                    parcelableSnapshotMutableDoubleState = parcelableSnapshotMutableDoubleState2;
                                    double invokeSuspend$fractionAt = invokeSuspend$fractionAt(f, f2);
                                    parcelableSnapshotMutableDoubleState.setDoubleValue(invokeSuspend$fractionAt);
                                    mutableState3.setValue(Boolean.FALSE);
                                    ((Function1) mutableState.getValue()).invoke(new Double(((SeekBarRange) mutableState4.getValue()).time(invokeSuspend$fractionAt)));
                                    throw th;
                                }
                                parcelableSnapshotMutableDoubleState2 = parcelableSnapshotMutableDoubleState3;
                            } catch (Throwable th2) {
                                th = th2;
                                parcelableSnapshotMutableDoubleState2 = parcelableSnapshotMutableDoubleState3;
                            }
                        }
                        pointerInputChange2 = (PointerInputChange) obj2;
                        if (pointerInputChange2 != null) {
                            long j = pointerInputChange2.position;
                            boolean z = Offset.m281getXimpl(j) != f2;
                            f2 = Offset.m281getXimpl(j);
                            if (pointerInputChange2.pressed) {
                                if (z) {
                                    try {
                                        parcelableSnapshotMutableDoubleState.setDoubleValue(invokeSuspend$fractionAt(f, f2));
                                        ((Function1) mutableState2.getValue()).invoke(new Double(((SeekBarRange) mutableState4.getValue()).time(parcelableSnapshotMutableDoubleState.getDoubleValue())));
                                    } catch (Throwable th3) {
                                        th = th3;
                                        double invokeSuspend$fractionAt2 = invokeSuspend$fractionAt(f, f2);
                                        parcelableSnapshotMutableDoubleState.setDoubleValue(invokeSuspend$fractionAt2);
                                        mutableState3.setValue(Boolean.FALSE);
                                        ((Function1) mutableState.getValue()).invoke(new Double(((SeekBarRange) mutableState4.getValue()).time(invokeSuspend$fractionAt2)));
                                        throw th;
                                    }
                                    parcelableSnapshotMutableDoubleState = parcelableSnapshotMutableDoubleState2;
                                } else {
                                    parcelableSnapshotMutableDoubleState = parcelableSnapshotMutableDoubleState2;
                                }
                                pointerInputChange2.consume();
                                anonymousClass1 = this;
                                parcelableSnapshotMutableDoubleState3 = parcelableSnapshotMutableDoubleState;
                                coroutineSingletons2 = coroutineSingletons;
                                i2 = 2;
                                anonymousClass1.L$0 = pointerEventHandlerCoroutine2;
                                anonymousClass1.L$1 = pointerInputChange;
                                anonymousClass1.F$0 = f;
                                anonymousClass1.F$1 = f2;
                                anonymousClass1.label = i2;
                                awaitPointerEvent = pointerEventHandlerCoroutine2.awaitPointerEvent(PointerEventPass.Main, anonymousClass1);
                                if (awaitPointerEvent == coroutineSingletons2) {
                                    return coroutineSingletons2;
                                }
                                it = ((PointerEvent) awaitPointerEvent).changes.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                    }
                                    coroutineSingletons2 = coroutineSingletons;
                                    parcelableSnapshotMutableDoubleState3 = parcelableSnapshotMutableDoubleState2;
                                }
                                pointerInputChange2 = (PointerInputChange) obj2;
                                if (pointerInputChange2 != null) {
                                }
                            }
                        }
                        ParcelableSnapshotMutableDoubleState parcelableSnapshotMutableDoubleState4 = parcelableSnapshotMutableDoubleState2;
                        double invokeSuspend$fractionAt3 = invokeSuspend$fractionAt(f, f2);
                        parcelableSnapshotMutableDoubleState4.setDoubleValue(invokeSuspend$fractionAt3);
                        mutableState3.setValue(Boolean.FALSE);
                        ((Function1) mutableState.getValue()).invoke(new Double(((SeekBarRange) mutableState4.getValue()).time(invokeSuspend$fractionAt3)));
                        return Unit.INSTANCE;
                    } catch (Throwable th4) {
                        th = th4;
                        parcelableSnapshotMutableDoubleState = parcelableSnapshotMutableDoubleState3;
                        double invokeSuspend$fractionAt22 = invokeSuspend$fractionAt(f, f2);
                        parcelableSnapshotMutableDoubleState.setDoubleValue(invokeSuspend$fractionAt22);
                        mutableState3.setValue(Boolean.FALSE);
                        ((Function1) mutableState.getValue()).invoke(new Double(((SeekBarRange) mutableState4.getValue()).time(invokeSuspend$fractionAt22)));
                        throw th;
                    }
                }
                pointerEventHandlerCoroutine = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                awaitFirstDown = obj;
            }
            PointerInputChange pointerInputChange3 = (PointerInputChange) awaitFirstDown;
            float max = Math.max(1.0f, (int) (SuspendingPointerInputModifierNodeImpl.this.boundsSize >> 32));
            float m281getXimpl = Offset.m281getXimpl(pointerInputChange3.position);
            mutableState3.setValue(Boolean.TRUE);
            ((Function0) anonymousClass1.$began$delegate.getValue()).invoke();
            Haptics.perform(1);
            parcelableSnapshotMutableDoubleState3.setDoubleValue(invokeSuspend$fractionAt(max, m281getXimpl));
            ((Function1) mutableState2.getValue()).invoke(new Double(((SeekBarRange) mutableState4.getValue()).time(parcelableSnapshotMutableDoubleState3.getDoubleValue())));
            pointerInputChange3.consume();
            f = max;
            pointerInputChange = pointerInputChange3;
            pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine;
            f2 = m281getXimpl;
            anonymousClass1.L$0 = pointerEventHandlerCoroutine2;
            anonymousClass1.L$1 = pointerInputChange;
            anonymousClass1.F$0 = f;
            anonymousClass1.F$1 = f2;
            anonymousClass1.label = i2;
            awaitPointerEvent = pointerEventHandlerCoroutine2.awaitPointerEvent(PointerEventPass.Main, anonymousClass1);
            if (awaitPointerEvent == coroutineSingletons2) {
            }
            it = ((PointerEvent) awaitPointerEvent).changes.iterator();
            while (true) {
                if (!it.hasNext()) {
                }
                coroutineSingletons2 = coroutineSingletons;
                parcelableSnapshotMutableDoubleState3 = parcelableSnapshotMutableDoubleState2;
            }
            pointerInputChange2 = (PointerInputChange) obj2;
            if (pointerInputChange2 != null) {
            }
            ParcelableSnapshotMutableDoubleState parcelableSnapshotMutableDoubleState42 = parcelableSnapshotMutableDoubleState2;
            double invokeSuspend$fractionAt32 = invokeSuspend$fractionAt(f, f2);
            parcelableSnapshotMutableDoubleState42.setDoubleValue(invokeSuspend$fractionAt32);
            mutableState3.setValue(Boolean.FALSE);
            ((Function1) mutableState.getValue()).invoke(new Double(((SeekBarRange) mutableState4.getValue()).time(invokeSuspend$fractionAt32)));
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WaveformSeekBarKt$WaveformSeekBar$5$1(MutableState mutableState, MutableState mutableState2, ParcelableSnapshotMutableDoubleState parcelableSnapshotMutableDoubleState, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, Continuation continuation) {
        super(2, continuation);
        this.$isScrubbing$delegate = mutableState;
        this.$began$delegate = mutableState2;
        this.$scrubFraction$delegate = parcelableSnapshotMutableDoubleState;
        this.$changed$delegate = mutableState3;
        this.$currentRange$delegate = mutableState4;
        this.$ended$delegate = mutableState5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MutableState mutableState = this.$currentRange$delegate;
        MutableState mutableState2 = this.$ended$delegate;
        WaveformSeekBarKt$WaveformSeekBar$5$1 waveformSeekBarKt$WaveformSeekBar$5$1 = new WaveformSeekBarKt$WaveformSeekBar$5$1(this.$isScrubbing$delegate, this.$began$delegate, this.$scrubFraction$delegate, this.$changed$delegate, mutableState, mutableState2, continuation);
        waveformSeekBarKt$WaveformSeekBar$5$1.L$0 = obj;
        return waveformSeekBarKt$WaveformSeekBar$5$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WaveformSeekBarKt$WaveformSeekBar$5$1) create((SuspendingPointerInputModifierNodeImpl) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = (SuspendingPointerInputModifierNodeImpl) this.L$0;
            MutableState mutableState = this.$ended$delegate;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$isScrubbing$delegate, this.$began$delegate, this.$scrubFraction$delegate, this.$changed$delegate, this.$currentRange$delegate, mutableState, null);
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
