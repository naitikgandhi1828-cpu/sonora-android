package androidx.compose.material3.internal;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1;
import androidx.compose.foundation.gestures.DraggableNode$drag$2;
import androidx.compose.foundation.gestures.DraggableState;
import androidx.compose.material3.SliderState$dragScope$1;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* loaded from: classes.dex */
public final class AnchoredDraggableState$draggableState$1 implements DraggableState {
    public final SliderState$dragScope$1 dragScope;
    public final /* synthetic */ AnchoredDraggableState this$0;

    public AnchoredDraggableState$draggableState$1(AnchoredDraggableState anchoredDraggableState) {
        this.this$0 = anchoredDraggableState;
        this.dragScope = new SliderState$dragScope$1(2, anchoredDraggableState);
    }

    @Override // androidx.compose.foundation.gestures.DraggableState
    public final Object drag(DraggableNode$drag$2 draggableNode$drag$2, DragGestureNode$startListeningForEvents$1 dragGestureNode$startListeningForEvents$1) {
        Object anchoredDrag = this.this$0.anchoredDrag(MutatePriority.UserInput, new AnchoredDraggableState$draggableState$1$drag$2(this, draggableNode$drag$2, null), dragGestureNode$startListeningForEvents$1);
        return anchoredDrag == CoroutineSingletons.COROUTINE_SUSPENDED ? anchoredDrag : Unit.INSTANCE;
    }
}
