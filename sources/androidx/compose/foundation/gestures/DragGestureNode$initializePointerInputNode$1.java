package androidx.compose.foundation.gestures;

import androidx.compose.foundation.IndicationKt$indication$2;
import androidx.compose.foundation.gestures.DragEvent;
import androidx.compose.material3.MaterialThemeKt$MaterialTheme$1;
import androidx.compose.material3.ScaffoldKt$Scaffold$1$1;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$LongRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.BufferedChannel;

/* loaded from: classes.dex */
public final class DragGestureNode$initializePointerInputNode$1 extends SuspendLambda implements Function2 {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ DragGestureNode this$0;

    /* renamed from: androidx.compose.foundation.gestures.DragGestureNode$initializePointerInputNode$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ SuspendingPointerInputModifierNodeImpl $$this$SuspendingPointerInputModifierNode;
        public final /* synthetic */ MaterialThemeKt$MaterialTheme$1 $onDrag;
        public final /* synthetic */ DragGestureNode$initializePointerInputNode$1$onDragCancel$1 $onDragCancel;
        public final /* synthetic */ ScaffoldKt$Scaffold$1$1 $onDragEnd;
        public final /* synthetic */ IndicationKt$indication$2 $onDragStart;
        public final /* synthetic */ DragGestureNode$initializePointerInputNode$1$onDragCancel$1 $shouldAwaitTouchSlop;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ DragGestureNode this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DragGestureNode dragGestureNode, SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl, IndicationKt$indication$2 indicationKt$indication$2, ScaffoldKt$Scaffold$1$1 scaffoldKt$Scaffold$1$1, DragGestureNode$initializePointerInputNode$1$onDragCancel$1 dragGestureNode$initializePointerInputNode$1$onDragCancel$1, DragGestureNode$initializePointerInputNode$1$onDragCancel$1 dragGestureNode$initializePointerInputNode$1$onDragCancel$12, MaterialThemeKt$MaterialTheme$1 materialThemeKt$MaterialTheme$1, Continuation continuation) {
            super(2, continuation);
            this.this$0 = dragGestureNode;
            this.$$this$SuspendingPointerInputModifierNode = suspendingPointerInputModifierNodeImpl;
            this.$onDragStart = indicationKt$indication$2;
            this.$onDragEnd = scaffoldKt$Scaffold$1$1;
            this.$onDragCancel = dragGestureNode$initializePointerInputNode$1$onDragCancel$1;
            this.$shouldAwaitTouchSlop = dragGestureNode$initializePointerInputNode$1$onDragCancel$12;
            this.$onDrag = materialThemeKt$MaterialTheme$1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            DragGestureNode$initializePointerInputNode$1$onDragCancel$1 dragGestureNode$initializePointerInputNode$1$onDragCancel$1 = this.$shouldAwaitTouchSlop;
            MaterialThemeKt$MaterialTheme$1 materialThemeKt$MaterialTheme$1 = this.$onDrag;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$$this$SuspendingPointerInputModifierNode, this.$onDragStart, this.$onDragEnd, this.$onDragCancel, dragGestureNode$initializePointerInputNode$1$onDragCancel$1, materialThemeKt$MaterialTheme$1, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0068  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope;
            BufferedChannel bufferedChannel;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            DragGestureNode dragGestureNode = this.this$0;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                try {
                    Orientation orientation = dragGestureNode.orientationLock;
                    SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = this.$$this$SuspendingPointerInputModifierNode;
                    IndicationKt$indication$2 indicationKt$indication$2 = this.$onDragStart;
                    ScaffoldKt$Scaffold$1$1 scaffoldKt$Scaffold$1$1 = this.$onDragEnd;
                    DragGestureNode$initializePointerInputNode$1$onDragCancel$1 dragGestureNode$initializePointerInputNode$1$onDragCancel$1 = this.$onDragCancel;
                    DragGestureNode$initializePointerInputNode$1$onDragCancel$1 dragGestureNode$initializePointerInputNode$1$onDragCancel$12 = this.$shouldAwaitTouchSlop;
                    MaterialThemeKt$MaterialTheme$1 materialThemeKt$MaterialTheme$1 = this.$onDrag;
                    this.L$0 = coroutineScope2;
                    this.label = 1;
                    float f = DragGestureDetectorKt.mouseToTouchSlopRatio;
                    Object awaitEachGesture = ScrollableKt.awaitEachGesture(suspendingPointerInputModifierNodeImpl, new DragGestureDetectorKt$detectDragGestures$9(dragGestureNode$initializePointerInputNode$1$onDragCancel$12, new Ref$LongRef(), orientation, indicationKt$indication$2, materialThemeKt$MaterialTheme$1, dragGestureNode$initializePointerInputNode$1$onDragCancel$1, scaffoldKt$Scaffold$1$1, null), this);
                    if (awaitEachGesture != coroutineSingletons) {
                        awaitEachGesture = unit;
                    }
                    if (awaitEachGesture == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } catch (CancellationException e) {
                    e = e;
                    coroutineScope = coroutineScope2;
                    bufferedChannel = dragGestureNode.channel;
                    if (bufferedChannel != null) {
                    }
                    if (!JobKt.isActive(coroutineScope)) {
                    }
                    return unit;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                coroutineScope = (CoroutineScope) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (CancellationException e2) {
                    e = e2;
                    bufferedChannel = dragGestureNode.channel;
                    if (bufferedChannel != null) {
                        bufferedChannel.mo743trySendJP2dKIU(DragEvent.DragCancelled.INSTANCE);
                    }
                    if (!JobKt.isActive(coroutineScope)) {
                        throw e;
                    }
                    return unit;
                }
            }
            return unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragGestureNode$initializePointerInputNode$1(DragGestureNode dragGestureNode, Continuation continuation) {
        super(2, continuation);
        this.this$0 = dragGestureNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DragGestureNode$initializePointerInputNode$1 dragGestureNode$initializePointerInputNode$1 = new DragGestureNode$initializePointerInputNode$1(this.this$0, continuation);
        dragGestureNode$initializePointerInputNode$1.L$0 = obj;
        return dragGestureNode$initializePointerInputNode$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DragGestureNode$initializePointerInputNode$1) create((SuspendingPointerInputModifierNodeImpl) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [androidx.compose.foundation.gestures.DragGestureNode$initializePointerInputNode$1$onDragCancel$1] */
    /* JADX WARN: Type inference failed for: r9v0, types: [androidx.compose.foundation.gestures.DragGestureNode$initializePointerInputNode$1$onDragCancel$1] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = (SuspendingPointerInputModifierNodeImpl) this.L$0;
            VelocityTracker velocityTracker = new VelocityTracker();
            final DragGestureNode dragGestureNode = this.this$0;
            IndicationKt$indication$2 indicationKt$indication$2 = new IndicationKt$indication$2(dragGestureNode, 3, velocityTracker);
            ScaffoldKt$Scaffold$1$1 scaffoldKt$Scaffold$1$1 = new ScaffoldKt$Scaffold$1$1(velocityTracker, 12, dragGestureNode);
            final int i2 = 0;
            ?? r8 = new Function0() { // from class: androidx.compose.foundation.gestures.DragGestureNode$initializePointerInputNode$1$onDragCancel$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i2) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            BufferedChannel bufferedChannel = dragGestureNode.channel;
                            if (bufferedChannel != null) {
                                bufferedChannel.mo743trySendJP2dKIU(DragEvent.DragCancelled.INSTANCE);
                            }
                            return Unit.INSTANCE;
                        default:
                            return Boolean.valueOf(!dragGestureNode.startDragImmediately());
                    }
                }
            };
            final int i3 = 1;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(dragGestureNode, suspendingPointerInputModifierNodeImpl, indicationKt$indication$2, scaffoldKt$Scaffold$1$1, r8, new Function0() { // from class: androidx.compose.foundation.gestures.DragGestureNode$initializePointerInputNode$1$onDragCancel$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i3) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            BufferedChannel bufferedChannel = dragGestureNode.channel;
                            if (bufferedChannel != null) {
                                bufferedChannel.mo743trySendJP2dKIU(DragEvent.DragCancelled.INSTANCE);
                            }
                            return Unit.INSTANCE;
                        default:
                            return Boolean.valueOf(!dragGestureNode.startDragImmediately());
                    }
                }
            }, new MaterialThemeKt$MaterialTheme$1(velocityTracker, i3, dragGestureNode), null);
            this.label = 1;
            if (JobKt.coroutineScope(anonymousClass1, this) == coroutineSingletons) {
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
