package sh.calvin.reorderable;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import com.sonora.player.ui.player.TrackInfoViewKt$$ExternalSyntheticLambda1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class DraggableKt$draggable$3$2$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ ContextScope $coroutineScope;
    public final /* synthetic */ MutableState $dragInteractionStart$delegate;
    public final /* synthetic */ MutableState $dragStarted$delegate;
    public final /* synthetic */ boolean $enabled;
    public final /* synthetic */ MutableInteractionSourceImpl $interactionSource;
    public final /* synthetic */ Function2 $onDrag;
    public final /* synthetic */ Function1 $onDragStarted;
    public final /* synthetic */ Function0 $onDragStopped;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraggableKt$draggable$3$2$1(boolean z, Function2 function2, Function1 function1, MutableState mutableState, ContextScope contextScope, MutableInteractionSourceImpl mutableInteractionSourceImpl, MutableState mutableState2, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.$enabled = z;
        this.$onDrag = function2;
        this.$onDragStarted = function1;
        this.$dragStarted$delegate = mutableState;
        this.$coroutineScope = contextScope;
        this.$interactionSource = mutableInteractionSourceImpl;
        this.$dragInteractionStart$delegate = mutableState2;
        this.$onDragStopped = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Function0 function0 = this.$onDragStopped;
        DraggableKt$draggable$3$2$1 draggableKt$draggable$3$2$1 = new DraggableKt$draggable$3$2$1(this.$enabled, this.$onDrag, this.$onDragStarted, this.$dragStarted$delegate, this.$coroutineScope, this.$interactionSource, this.$dragInteractionStart$delegate, function0, continuation);
        draggableKt$draggable$3$2$1.L$0 = obj;
        return draggableKt$draggable$3$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DraggableKt$draggable$3$2$1) create((SuspendingPointerInputModifierNodeImpl) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = (SuspendingPointerInputModifierNodeImpl) this.L$0;
            if (this.$enabled) {
                Function1 function1 = this.$onDragStarted;
                ContextScope contextScope = this.$coroutineScope;
                MutableState mutableState = this.$dragStarted$delegate;
                MutableInteractionSourceImpl mutableInteractionSourceImpl = this.$interactionSource;
                MutableState mutableState2 = this.$dragInteractionStart$delegate;
                TrackInfoViewKt$$ExternalSyntheticLambda1 trackInfoViewKt$$ExternalSyntheticLambda1 = new TrackInfoViewKt$$ExternalSyntheticLambda1(function1, mutableState, contextScope, mutableInteractionSourceImpl, mutableState2, 5);
                Function0 function0 = this.$onDragStopped;
                DraggableKt$draggable$3$2$1$$ExternalSyntheticLambda1 draggableKt$draggable$3$2$1$$ExternalSyntheticLambda1 = new DraggableKt$draggable$3$2$1$$ExternalSyntheticLambda1(function0, mutableState2, contextScope, mutableInteractionSourceImpl, mutableState, 0);
                DraggableKt$draggable$3$2$1$$ExternalSyntheticLambda1 draggableKt$draggable$3$2$1$$ExternalSyntheticLambda12 = new DraggableKt$draggable$3$2$1$$ExternalSyntheticLambda1(function0, mutableState2, contextScope, mutableInteractionSourceImpl, mutableState, 1);
                this.label = 1;
                if (DragGestureDetectorKt.detectDragGestures(suspendingPointerInputModifierNodeImpl, trackInfoViewKt$$ExternalSyntheticLambda1, draggableKt$draggable$3$2$1$$ExternalSyntheticLambda1, draggableKt$draggable$3$2$1$$ExternalSyntheticLambda12, this.$onDrag, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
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
