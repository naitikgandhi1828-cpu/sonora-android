package androidx.compose.foundation.gestures;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public abstract class DraggableKt {
    public static final DraggableKt$NoOpOnDragStarted$1 NoOpOnDragStarted;
    public static final DraggableKt$NoOpOnDragStarted$1 NoOpOnDragStopped;

    static {
        int i = 3;
        Continuation continuation = null;
        NoOpOnDragStarted = new DraggableKt$NoOpOnDragStarted$1(i, continuation, 0);
        NoOpOnDragStopped = new DraggableKt$NoOpOnDragStarted$1(i, continuation, 1);
    }

    public static final DraggableState rememberDraggableState(Function1 function1, ComposerImpl composerImpl) {
        MutableState rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(function1, composerImpl);
        Object rememberedValue = composerImpl.rememberedValue();
        if (rememberedValue == Composer$Companion.Empty) {
            DefaultDraggableState defaultDraggableState = new DefaultDraggableState(new DraggableKt$rememberDraggableState$1$1(rememberUpdatedState, 0));
            composerImpl.updateRememberedValue(defaultDraggableState);
            rememberedValue = defaultDraggableState;
        }
        return (DraggableState) rememberedValue;
    }
}
