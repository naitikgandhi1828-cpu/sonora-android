package androidx.compose.material3.internal;

import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.material3.MaterialThemeKt$MaterialTheme$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Ref$FloatRef;

/* loaded from: classes.dex */
public final class AnchoredDraggableKt$animateTo$2 extends SuspendLambda implements Function4 {
    public final /* synthetic */ AnchoredDraggableState $this_animateTo;
    public final /* synthetic */ float $velocity;
    public /* synthetic */ AnchoredDraggableState$anchoredDragScope$1 L$0;
    public /* synthetic */ MapDraggableAnchors L$1;
    public /* synthetic */ Object L$2;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchoredDraggableKt$animateTo$2(AnchoredDraggableState anchoredDraggableState, float f, Continuation continuation) {
        super(4, continuation);
        this.$this_animateTo = anchoredDraggableState;
        this.$velocity = f;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        AnchoredDraggableKt$animateTo$2 anchoredDraggableKt$animateTo$2 = new AnchoredDraggableKt$animateTo$2(this.$this_animateTo, this.$velocity, (Continuation) obj4);
        anchoredDraggableKt$animateTo$2.L$0 = (AnchoredDraggableState$anchoredDragScope$1) obj;
        anchoredDraggableKt$animateTo$2.L$1 = (MapDraggableAnchors) obj2;
        anchoredDraggableKt$animateTo$2.L$2 = obj3;
        return anchoredDraggableKt$animateTo$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$1 = this.L$0;
            float positionOf = this.L$1.positionOf(this.L$2);
            if (!Float.isNaN(positionOf)) {
                Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
                AnchoredDraggableState anchoredDraggableState = this.$this_animateTo;
                float floatValue = Float.isNaN(anchoredDraggableState.offset$delegate.getFloatValue()) ? 0.0f : anchoredDraggableState.offset$delegate.getFloatValue();
                ref$FloatRef.element = floatValue;
                MaterialThemeKt$MaterialTheme$1 materialThemeKt$MaterialTheme$1 = new MaterialThemeKt$MaterialTheme$1(anchoredDraggableState$anchoredDragScope$1, 13, ref$FloatRef);
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (AnimatableKt.animate(floatValue, positionOf, this.$velocity, anchoredDraggableState.animationSpec, materialThemeKt$MaterialTheme$1, this) == coroutineSingletons) {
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
