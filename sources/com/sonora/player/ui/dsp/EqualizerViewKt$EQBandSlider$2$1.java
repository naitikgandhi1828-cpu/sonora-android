package com.sonora.player.ui.dsp;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.node.Snake;
import coil.util.Collections;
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
import kotlin.jvm.internal.Ref$ObjectRef;

/* loaded from: classes.dex */
public final class EqualizerViewKt$EQBandSlider$2$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ MutableState $latestOnSelect$delegate;
    public final /* synthetic */ float $lower;
    public final /* synthetic */ Function1 $setGain;
    public final /* synthetic */ TapMemory $taps;
    public final /* synthetic */ TrackBounds $track;
    public final /* synthetic */ float $upper;
    public /* synthetic */ Object L$0;
    public int label;

    /* renamed from: com.sonora.player.ui.dsp.EqualizerViewKt$EQBandSlider$2$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2 {
        public final /* synthetic */ MutableState $latestOnSelect$delegate;
        public final /* synthetic */ float $lower;
        public final /* synthetic */ float $nearby;
        public final /* synthetic */ Function1 $setGain;
        public final /* synthetic */ float $slop;
        public final /* synthetic */ TapMemory $taps;
        public final /* synthetic */ TrackBounds $track;
        public final /* synthetic */ float $upper;
        public int I$0;
        public int I$1;
        public /* synthetic */ Object L$0;
        public PointerInputChange L$1;
        public Ref$ObjectRef L$2;
        public Ref$ObjectRef L$3;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TrackBounds trackBounds, float f, TapMemory tapMemory, float f2, Function1 function1, float f3, float f4, MutableState mutableState, Continuation continuation) {
            super(2, continuation);
            this.$track = trackBounds;
            this.$slop = f;
            this.$taps = tapMemory;
            this.$nearby = f2;
            this.$setGain = function1;
            this.$lower = f3;
            this.$upper = f4;
            this.$latestOnSelect$delegate = mutableState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            MutableState mutableState = this.$latestOnSelect$delegate;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$track, this.$slop, this.$taps, this.$nearby, this.$setGain, this.$lower, this.$upper, mutableState, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:11:0x0237  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0254  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0228 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:35:0x024d A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:43:0x014b A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:44:0x014c  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x00e7  */
        /* JADX WARN: Removed duplicated region for block: B:80:0x0137  */
        /* JADX WARN: Type inference failed for: r4v17, types: [java.lang.Iterable, java.lang.Object] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0226 -> B:8:0x0229). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine;
            Object awaitFirstDown;
            Ref$ObjectRef ref$ObjectRef;
            Object withTimeoutOrNull;
            SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine2;
            int i;
            int i2;
            PointerInputChange pointerInputChange;
            Function1 function1;
            float f;
            int i3;
            float f2;
            Ref$ObjectRef ref$ObjectRef2;
            SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine3;
            Object m704access$awaitLiftOrMoveyWg3dCc;
            Ref$ObjectRef ref$ObjectRef3;
            Ref$ObjectRef ref$ObjectRef4;
            int i4;
            PointerInputChange pointerInputChange2;
            float f3;
            float max;
            SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine4;
            float max2;
            Object awaitPointerEvent;
            Iterator it;
            Object obj2;
            PointerInputChange pointerInputChange3;
            float max3;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i5 = this.label;
            Unit unit = Unit.INSTANCE;
            float f4 = this.$upper;
            float f5 = this.$lower;
            Function1 function12 = this.$setGain;
            TrackBounds trackBounds = this.$track;
            if (i5 == 0) {
                ResultKt.throwOnFailure(obj);
                pointerEventHandlerCoroutine = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                this.L$0 = pointerEventHandlerCoroutine;
                this.label = 1;
                awaitFirstDown = TapGestureDetectorKt.awaitFirstDown(pointerEventHandlerCoroutine, (r3 & 1) != 0, PointerEventPass.Main, this);
                if (awaitFirstDown == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (i5 == 1) {
                pointerEventHandlerCoroutine = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                ResultKt.throwOnFailure(obj);
                awaitFirstDown = obj;
            } else {
                if (i5 != 2) {
                    if (i5 != 3) {
                        if (i5 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        PointerInputChange pointerInputChange4 = this.L$1;
                        pointerEventHandlerCoroutine4 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        awaitPointerEvent = obj;
                        pointerInputChange = pointerInputChange4;
                        function1 = function12;
                        f3 = f5;
                        f2 = f4;
                        it = ((PointerEvent) awaitPointerEvent).changes.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj2 = null;
                                break;
                            }
                            Object next = it.next();
                            if (PointerId.m405equalsimpl0(((PointerInputChange) next).id, pointerInputChange.id)) {
                                obj2 = next;
                                break;
                            }
                        }
                        pointerInputChange3 = (PointerInputChange) obj2;
                        if (pointerInputChange3 != null) {
                            pointerInputChange3.consume();
                            if (pointerInputChange3.pressed) {
                                float m282getYimpl = Offset.m282getYimpl(pointerInputChange3.position) - trackBounds.top;
                                float f6 = trackBounds.height;
                                if (f6 <= 0.0f) {
                                    max3 = Collections.coerceIn(0.0f, f3, f2);
                                } else {
                                    float m = Scale$$ExternalSyntheticOutline0.m(f2, f3, 1.0f - (m282getYimpl / f6), f3);
                                    if (Math.abs(m) < 0.6f) {
                                        m = 0.0f;
                                    }
                                    max3 = Math.max(f3, Math.min(f2, m));
                                }
                                function1.invoke(new Float(max3));
                                this.L$0 = pointerEventHandlerCoroutine4;
                                this.L$1 = pointerInputChange;
                                this.L$2 = null;
                                this.L$3 = null;
                                this.label = 4;
                                awaitPointerEvent = pointerEventHandlerCoroutine4.awaitPointerEvent(PointerEventPass.Main, this);
                                if (awaitPointerEvent == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                it = ((PointerEvent) awaitPointerEvent).changes.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                    }
                                }
                                pointerInputChange3 = (PointerInputChange) obj2;
                                if (pointerInputChange3 != null) {
                                }
                            }
                        }
                        Haptics.perform(1);
                        return unit;
                    }
                    int i6 = this.I$1;
                    int i7 = this.I$0;
                    ref$ObjectRef3 = this.L$3;
                    ref$ObjectRef4 = this.L$2;
                    pointerInputChange = this.L$1;
                    SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine5 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    i3 = i7;
                    function1 = function12;
                    f2 = f4;
                    pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine5;
                    i4 = i6;
                    f = f5;
                    m704access$awaitLiftOrMoveyWg3dCc = obj;
                    ref$ObjectRef3.element = m704access$awaitLiftOrMoveyWg3dCc;
                    i = i4;
                    ref$ObjectRef2 = ref$ObjectRef4;
                    pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine3;
                    pointerInputChange2 = (PointerInputChange) ref$ObjectRef2.element;
                    if (pointerInputChange2 == null) {
                        return unit;
                    }
                    boolean z = pointerInputChange2.pressed;
                    TapMemory tapMemory = this.$taps;
                    float f7 = f;
                    long j = pointerInputChange2.position;
                    if (z) {
                        f3 = f7;
                        if (i3 != 0) {
                            tapMemory.time = Long.MIN_VALUE;
                            float m282getYimpl2 = Offset.m282getYimpl(j) - trackBounds.top;
                            float f8 = trackBounds.height;
                            if (f8 <= 0.0f) {
                                max = Collections.coerceIn(0.0f, f3, f2);
                            } else {
                                float m2 = Scale$$ExternalSyntheticOutline0.m(f2, f3, 1.0f - (m282getYimpl2 / f8), f3);
                                if (Math.abs(m2) < 0.6f) {
                                    m2 = 0.0f;
                                }
                                max = Math.max(f3, Math.min(f2, m2));
                            }
                            function1.invoke(new Float(max));
                            pointerEventHandlerCoroutine4 = pointerEventHandlerCoroutine2;
                            this.L$0 = pointerEventHandlerCoroutine4;
                            this.L$1 = pointerInputChange;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.label = 4;
                            awaitPointerEvent = pointerEventHandlerCoroutine4.awaitPointerEvent(PointerEventPass.Main, this);
                            if (awaitPointerEvent == coroutineSingletons) {
                            }
                            it = ((PointerEvent) awaitPointerEvent).changes.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                }
                            }
                            pointerInputChange3 = (PointerInputChange) obj2;
                            if (pointerInputChange3 != null) {
                            }
                            Haptics.perform(1);
                        }
                    } else {
                        if (i != 0) {
                            return unit;
                        }
                        long j2 = tapMemory.time;
                        long j3 = pointerInputChange2.uptimeMillis;
                        if (j3 - j2 > 300 || Math.abs(Offset.m282getYimpl(j) - tapMemory.y) > this.$nearby) {
                            tapMemory.time = j3;
                            tapMemory.y = Offset.m282getYimpl(j);
                            if (i3 != 0) {
                                float m282getYimpl3 = Offset.m282getYimpl(j) - trackBounds.top;
                                float f9 = trackBounds.height;
                                if (f9 <= 0.0f) {
                                    max2 = Collections.coerceIn(0.0f, f7, f2);
                                } else {
                                    float m3 = Scale$$ExternalSyntheticOutline0.m(f2, f7, 1.0f - (m282getYimpl3 / f9), f7);
                                    if (Math.abs(m3) < 0.6f) {
                                        m3 = 0.0f;
                                    }
                                    max2 = Math.max(f7, Math.min(f2, m3));
                                }
                                function1.invoke(new Float(max2));
                                Haptics.perform(1);
                            }
                        } else {
                            tapMemory.time = Long.MIN_VALUE;
                            function1.invoke(new Float(0.0f));
                            Haptics.perform(1);
                        }
                    }
                    return unit;
                }
                i = this.I$1;
                int i8 = this.I$0;
                Ref$ObjectRef ref$ObjectRef5 = this.L$2;
                pointerInputChange = this.L$1;
                SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine6 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                ResultKt.throwOnFailure(obj);
                i2 = i8;
                ref$ObjectRef = ref$ObjectRef5;
                pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine6;
                withTimeoutOrNull = obj;
                if (((Boolean) withTimeoutOrNull) != null) {
                    ((Function0) this.$latestOnSelect$delegate.getValue()).invoke();
                    long j4 = pointerInputChange.id;
                    this.L$0 = pointerEventHandlerCoroutine2;
                    this.L$1 = pointerInputChange;
                    this.L$2 = ref$ObjectRef;
                    this.L$3 = ref$ObjectRef;
                    this.I$0 = i2;
                    this.I$1 = 1;
                    this.label = 3;
                    function1 = function12;
                    pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine2;
                    PointerInputChange pointerInputChange5 = pointerInputChange;
                    f = f5;
                    i3 = i2;
                    f2 = f4;
                    Ref$ObjectRef ref$ObjectRef6 = ref$ObjectRef;
                    m704access$awaitLiftOrMoveyWg3dCc = DspEntryKt.m704access$awaitLiftOrMoveyWg3dCc(pointerEventHandlerCoroutine2, j4, pointerInputChange.position, this.$slop, true, this);
                    if (m704access$awaitLiftOrMoveyWg3dCc == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    pointerInputChange = pointerInputChange5;
                    ref$ObjectRef3 = ref$ObjectRef6;
                    ref$ObjectRef4 = ref$ObjectRef3;
                    i4 = 1;
                    ref$ObjectRef3.element = m704access$awaitLiftOrMoveyWg3dCc;
                    i = i4;
                    ref$ObjectRef2 = ref$ObjectRef4;
                    pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine3;
                    pointerInputChange2 = (PointerInputChange) ref$ObjectRef2.element;
                    if (pointerInputChange2 == null) {
                    }
                } else {
                    function1 = function12;
                    f = f5;
                    i3 = i2;
                    f2 = f4;
                    ref$ObjectRef2 = ref$ObjectRef;
                    pointerInputChange2 = (PointerInputChange) ref$ObjectRef2.element;
                    if (pointerInputChange2 == null) {
                    }
                }
            }
            PointerInputChange pointerInputChange6 = (PointerInputChange) awaitFirstDown;
            int i9 = (Offset.m282getYimpl(pointerInputChange6.position) < trackBounds.top || Offset.m282getYimpl(pointerInputChange6.position) > trackBounds.top + trackBounds.height) ? 0 : 1;
            if (i9 != 0) {
                pointerInputChange6.consume();
            }
            ref$ObjectRef = new Ref$ObjectRef();
            EqualizerViewKt$EQBandSlider$2$1$1$decided$1 equalizerViewKt$EQBandSlider$2$1$1$decided$1 = new EqualizerViewKt$EQBandSlider$2$1$1$decided$1(ref$ObjectRef, pointerInputChange6, this.$slop, i9, null);
            this.L$0 = pointerEventHandlerCoroutine;
            this.L$1 = pointerInputChange6;
            this.L$2 = ref$ObjectRef;
            this.I$0 = i9;
            this.I$1 = 0;
            this.label = 2;
            withTimeoutOrNull = pointerEventHandlerCoroutine.withTimeoutOrNull(300L, equalizerViewKt$EQBandSlider$2$1$1$decided$1, this);
            if (withTimeoutOrNull == coroutineSingletons) {
                return coroutineSingletons;
            }
            pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine;
            i = 0;
            i2 = i9;
            pointerInputChange = pointerInputChange6;
            if (((Boolean) withTimeoutOrNull) != null) {
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EqualizerViewKt$EQBandSlider$2$1(TrackBounds trackBounds, TapMemory tapMemory, Function1 function1, float f, float f2, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$track = trackBounds;
        this.$taps = tapMemory;
        this.$setGain = function1;
        this.$lower = f;
        this.$upper = f2;
        this.$latestOnSelect$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MutableState mutableState = this.$latestOnSelect$delegate;
        EqualizerViewKt$EQBandSlider$2$1 equalizerViewKt$EQBandSlider$2$1 = new EqualizerViewKt$EQBandSlider$2$1(this.$track, this.$taps, this.$setGain, this.$lower, this.$upper, mutableState, continuation);
        equalizerViewKt$EQBandSlider$2$1.L$0 = obj;
        return equalizerViewKt$EQBandSlider$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EqualizerViewKt$EQBandSlider$2$1) create((SuspendingPointerInputModifierNodeImpl) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            float density = suspendingPointerInputModifierNodeImpl.getDensity();
            MutableState mutableState = this.$latestOnSelect$delegate;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$track, touchSlop, this.$taps, density * 24, this.$setGain, this.$lower, this.$upper, mutableState, null);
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
