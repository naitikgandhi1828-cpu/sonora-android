package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatorMutex;
import androidx.compose.material3.SliderState$dragScope$1;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class DefaultDraggableState implements DraggableState {
    public final DraggableKt$rememberDraggableState$1$1 onDelta;
    public final SliderState$dragScope$1 dragScope = new SliderState$dragScope$1(1, this);
    public final MutatorMutex scrollMutex = new MutatorMutex();

    public DefaultDraggableState(DraggableKt$rememberDraggableState$1$1 draggableKt$rememberDraggableState$1$1) {
        this.onDelta = draggableKt$rememberDraggableState$1$1;
    }

    @Override // androidx.compose.foundation.gestures.DraggableState
    public final Object drag(DraggableNode$drag$2 draggableNode$drag$2, DragGestureNode$startListeningForEvents$1 dragGestureNode$startListeningForEvents$1) {
        Object coroutineScope = JobKt.coroutineScope(new DefaultDraggableState$drag$2(this, draggableNode$drag$2, null), dragGestureNode$startListeningForEvents$1);
        return coroutineScope == CoroutineSingletons.COROUTINE_SUSPENDED ? coroutineScope : Unit.INSTANCE;
    }
}
