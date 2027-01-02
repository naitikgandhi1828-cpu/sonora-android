package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.DragEvent;
import androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1;
import androidx.compose.foundation.interaction.DragInteraction$Cancel;
import androidx.compose.foundation.interaction.DragInteraction$Start;
import androidx.compose.foundation.interaction.DragInteraction$Stop;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.PointerInputModifierNode;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.channels.BufferedChannel;

/* loaded from: classes.dex */
public abstract class DragGestureNode extends DelegatingNode implements PointerInputModifierNode, CompositionLocalConsumerModifierNode {
    public Lambda canDrag;
    public BufferedChannel channel;
    public DragInteraction$Start dragInteraction;
    public boolean enabled;
    public MutableInteractionSourceImpl interactionSource;
    public boolean isListeningForEvents;
    public Orientation orientationLock;
    public SuspendingPointerInputModifierNodeImpl pointerInputNode;

    /* JADX WARN: Multi-variable type inference failed */
    public DragGestureNode(Function1 function1, boolean z, MutableInteractionSourceImpl mutableInteractionSourceImpl, Orientation orientation) {
        this.orientationLock = orientation;
        this.canDrag = (Lambda) function1;
        this.enabled = z;
        this.interactionSource = mutableInteractionSourceImpl;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$processDragCancel(DragGestureNode dragGestureNode, ContinuationImpl continuationImpl) {
        DragGestureNode$processDragCancel$1 dragGestureNode$processDragCancel$1;
        int i;
        dragGestureNode.getClass();
        if (continuationImpl instanceof DragGestureNode$processDragCancel$1) {
            dragGestureNode$processDragCancel$1 = (DragGestureNode$processDragCancel$1) continuationImpl;
            int i2 = dragGestureNode$processDragCancel$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dragGestureNode$processDragCancel$1.label = i2 - Integer.MIN_VALUE;
                Object obj = dragGestureNode$processDragCancel$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = dragGestureNode$processDragCancel$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    DragInteraction$Start dragInteraction$Start = dragGestureNode.dragInteraction;
                    if (dragInteraction$Start != null) {
                        MutableInteractionSourceImpl mutableInteractionSourceImpl = dragGestureNode.interactionSource;
                        if (mutableInteractionSourceImpl != null) {
                            DragInteraction$Cancel dragInteraction$Cancel = new DragInteraction$Cancel(dragInteraction$Start);
                            dragGestureNode$processDragCancel$1.L$0 = dragGestureNode;
                            dragGestureNode$processDragCancel$1.label = 1;
                            if (mutableInteractionSourceImpl.emit(dragInteraction$Cancel, dragGestureNode$processDragCancel$1) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        }
                    }
                    dragGestureNode.mo52onDragStoppedTH1AsA0(0L);
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dragGestureNode = dragGestureNode$processDragCancel$1.L$0;
                ResultKt.throwOnFailure(obj);
                dragGestureNode.dragInteraction = null;
                dragGestureNode.mo52onDragStoppedTH1AsA0(0L);
                return Unit.INSTANCE;
            }
        }
        dragGestureNode$processDragCancel$1 = new DragGestureNode$processDragCancel$1(dragGestureNode, continuationImpl);
        Object obj2 = dragGestureNode$processDragCancel$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = dragGestureNode$processDragCancel$1.label;
        if (i != 0) {
        }
        dragGestureNode.dragInteraction = null;
        dragGestureNode.mo52onDragStoppedTH1AsA0(0L);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$processDragStart(DragGestureNode dragGestureNode, DragEvent.DragStarted dragStarted, ContinuationImpl continuationImpl) {
        DragGestureNode$processDragStart$1 dragGestureNode$processDragStart$1;
        int i;
        MutableInteractionSourceImpl mutableInteractionSourceImpl;
        DragInteraction$Start dragInteraction$Start;
        MutableInteractionSourceImpl mutableInteractionSourceImpl2;
        DragGestureNode dragGestureNode2;
        DragInteraction$Start dragInteraction$Start2;
        dragGestureNode.getClass();
        if (continuationImpl instanceof DragGestureNode$processDragStart$1) {
            dragGestureNode$processDragStart$1 = (DragGestureNode$processDragStart$1) continuationImpl;
            int i2 = dragGestureNode$processDragStart$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dragGestureNode$processDragStart$1.label = i2 - Integer.MIN_VALUE;
                Object obj = dragGestureNode$processDragStart$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = dragGestureNode$processDragStart$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    DragInteraction$Start dragInteraction$Start3 = dragGestureNode.dragInteraction;
                    if (dragInteraction$Start3 != null && (mutableInteractionSourceImpl = dragGestureNode.interactionSource) != null) {
                        DragInteraction$Cancel dragInteraction$Cancel = new DragInteraction$Cancel(dragInteraction$Start3);
                        dragGestureNode$processDragStart$1.L$0 = dragGestureNode;
                        dragGestureNode$processDragStart$1.L$1 = dragStarted;
                        dragGestureNode$processDragStart$1.label = 1;
                        if (mutableInteractionSourceImpl.emit(dragInteraction$Cancel, dragGestureNode$processDragStart$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        dragInteraction$Start2 = dragGestureNode$processDragStart$1.L$2;
                        dragStarted = dragGestureNode$processDragStart$1.L$1;
                        dragGestureNode2 = dragGestureNode$processDragStart$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        dragInteraction$Start = dragInteraction$Start2;
                        dragGestureNode = dragGestureNode2;
                        dragGestureNode.dragInteraction = dragInteraction$Start;
                        dragGestureNode.mo51onDragStartedk4lQ0M(dragStarted.startPoint);
                        return Unit.INSTANCE;
                    }
                    dragStarted = dragGestureNode$processDragStart$1.L$1;
                    dragGestureNode = dragGestureNode$processDragStart$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                dragInteraction$Start = new DragInteraction$Start();
                mutableInteractionSourceImpl2 = dragGestureNode.interactionSource;
                if (mutableInteractionSourceImpl2 != null) {
                    dragGestureNode$processDragStart$1.L$0 = dragGestureNode;
                    dragGestureNode$processDragStart$1.L$1 = dragStarted;
                    dragGestureNode$processDragStart$1.L$2 = dragInteraction$Start;
                    dragGestureNode$processDragStart$1.label = 2;
                    if (mutableInteractionSourceImpl2.emit(dragInteraction$Start, dragGestureNode$processDragStart$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    dragGestureNode2 = dragGestureNode;
                    dragInteraction$Start2 = dragInteraction$Start;
                    dragInteraction$Start = dragInteraction$Start2;
                    dragGestureNode = dragGestureNode2;
                }
                dragGestureNode.dragInteraction = dragInteraction$Start;
                dragGestureNode.mo51onDragStartedk4lQ0M(dragStarted.startPoint);
                return Unit.INSTANCE;
            }
        }
        dragGestureNode$processDragStart$1 = new DragGestureNode$processDragStart$1(dragGestureNode, continuationImpl);
        Object obj2 = dragGestureNode$processDragStart$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = dragGestureNode$processDragStart$1.label;
        if (i != 0) {
        }
        dragInteraction$Start = new DragInteraction$Start();
        mutableInteractionSourceImpl2 = dragGestureNode.interactionSource;
        if (mutableInteractionSourceImpl2 != null) {
        }
        dragGestureNode.dragInteraction = dragInteraction$Start;
        dragGestureNode.mo51onDragStartedk4lQ0M(dragStarted.startPoint);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$processDragStop(DragGestureNode dragGestureNode, DragEvent.DragStopped dragStopped, ContinuationImpl continuationImpl) {
        DragGestureNode$processDragStop$1 dragGestureNode$processDragStop$1;
        int i;
        dragGestureNode.getClass();
        if (continuationImpl instanceof DragGestureNode$processDragStop$1) {
            dragGestureNode$processDragStop$1 = (DragGestureNode$processDragStop$1) continuationImpl;
            int i2 = dragGestureNode$processDragStop$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dragGestureNode$processDragStop$1.label = i2 - Integer.MIN_VALUE;
                Object obj = dragGestureNode$processDragStop$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = dragGestureNode$processDragStop$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    DragInteraction$Start dragInteraction$Start = dragGestureNode.dragInteraction;
                    if (dragInteraction$Start != null) {
                        MutableInteractionSourceImpl mutableInteractionSourceImpl = dragGestureNode.interactionSource;
                        if (mutableInteractionSourceImpl != null) {
                            DragInteraction$Stop dragInteraction$Stop = new DragInteraction$Stop(dragInteraction$Start);
                            dragGestureNode$processDragStop$1.L$0 = dragGestureNode;
                            dragGestureNode$processDragStop$1.L$1 = dragStopped;
                            dragGestureNode$processDragStop$1.label = 1;
                            if (mutableInteractionSourceImpl.emit(dragInteraction$Stop, dragGestureNode$processDragStop$1) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        }
                    }
                    dragGestureNode.mo52onDragStoppedTH1AsA0(dragStopped.velocity);
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dragStopped = dragGestureNode$processDragStop$1.L$1;
                dragGestureNode = dragGestureNode$processDragStop$1.L$0;
                ResultKt.throwOnFailure(obj);
                dragGestureNode.dragInteraction = null;
                dragGestureNode.mo52onDragStoppedTH1AsA0(dragStopped.velocity);
                return Unit.INSTANCE;
            }
        }
        dragGestureNode$processDragStop$1 = new DragGestureNode$processDragStop$1(dragGestureNode, continuationImpl);
        Object obj2 = dragGestureNode$processDragStop$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = dragGestureNode$processDragStop$1.label;
        if (i != 0) {
        }
        dragGestureNode.dragInteraction = null;
        dragGestureNode.mo52onDragStoppedTH1AsA0(dragStopped.velocity);
        return Unit.INSTANCE;
    }

    public final void disposeInteractionSource$1() {
        DragInteraction$Start dragInteraction$Start = this.dragInteraction;
        if (dragInteraction$Start != null) {
            MutableInteractionSourceImpl mutableInteractionSourceImpl = this.interactionSource;
            if (mutableInteractionSourceImpl != null) {
                mutableInteractionSourceImpl.tryEmit(new DragInteraction$Cancel(dragInteraction$Start));
            }
            this.dragInteraction = null;
        }
    }

    public abstract Object drag(DragGestureNode$startListeningForEvents$1.AnonymousClass1 anonymousClass1, DragGestureNode$startListeningForEvents$1 dragGestureNode$startListeningForEvents$1);

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void onCancelPointerInput() {
        SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = this.pointerInputNode;
        if (suspendingPointerInputModifierNodeImpl != null) {
            suspendingPointerInputModifierNodeImpl.onCancelPointerInput();
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        this.isListeningForEvents = false;
        disposeInteractionSource$1();
    }

    /* renamed from: onDragStarted-k-4lQ0M, reason: not valid java name */
    public abstract void mo51onDragStartedk4lQ0M(long j);

    /* renamed from: onDragStopped-TH1AsA0, reason: not valid java name */
    public abstract void mo52onDragStoppedTH1AsA0(long j);

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    /* renamed from: onPointerEvent-H0pRuoY */
    public void mo21onPointerEventH0pRuoY(PointerEvent pointerEvent, PointerEventPass pointerEventPass, long j) {
        if (this.enabled && this.pointerInputNode == null) {
            DragGestureNode$initializePointerInputNode$1 dragGestureNode$initializePointerInputNode$1 = new DragGestureNode$initializePointerInputNode$1(this, null);
            PointerEvent pointerEvent2 = SuspendingPointerInputFilterKt.EmptyPointerEvent;
            SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = new SuspendingPointerInputModifierNodeImpl(null, null, null, dragGestureNode$initializePointerInputNode$1);
            delegate(suspendingPointerInputModifierNodeImpl);
            this.pointerInputNode = suspendingPointerInputModifierNodeImpl;
        }
        SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl2 = this.pointerInputNode;
        if (suspendingPointerInputModifierNodeImpl2 != null) {
            suspendingPointerInputModifierNodeImpl2.mo21onPointerEventH0pRuoY(pointerEvent, pointerEventPass, j);
        }
    }

    public abstract boolean startDragImmediately();

    /* JADX WARN: Multi-variable type inference failed */
    public final void update(Function1 function1, boolean z, MutableInteractionSourceImpl mutableInteractionSourceImpl, Orientation orientation, boolean z2) {
        SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl;
        this.canDrag = (Lambda) function1;
        boolean z3 = true;
        if (this.enabled != z) {
            this.enabled = z;
            if (!z) {
                disposeInteractionSource$1();
                SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl2 = this.pointerInputNode;
                if (suspendingPointerInputModifierNodeImpl2 != null) {
                    undelegate(suspendingPointerInputModifierNodeImpl2);
                }
                this.pointerInputNode = null;
            }
            z2 = true;
        }
        if (!Intrinsics.areEqual(this.interactionSource, mutableInteractionSourceImpl)) {
            disposeInteractionSource$1();
            this.interactionSource = mutableInteractionSourceImpl;
        }
        if (this.orientationLock != orientation) {
            this.orientationLock = orientation;
        } else {
            z3 = z2;
        }
        if (!z3 || (suspendingPointerInputModifierNodeImpl = this.pointerInputNode) == null) {
            return;
        }
        suspendingPointerInputModifierNodeImpl.resetPointerInputHandler();
    }
}
