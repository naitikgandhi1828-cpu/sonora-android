package sh.calvin.reorderable;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.VisibilityThresholdsKt;
import androidx.compose.ui.geometry.Offset;
import androidx.media3.extractor.ts.TsUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class ReorderableLazyCollectionState$onDragStop$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ long $startOffset;
    public int label;
    public final /* synthetic */ ReorderableLazyListState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReorderableLazyCollectionState$onDragStop$1(ReorderableLazyListState reorderableLazyListState, long j, Continuation continuation) {
        super(2, continuation);
        this.this$0 = reorderableLazyListState;
        this.$startOffset = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ReorderableLazyCollectionState$onDragStop$1(this.this$0, this.$startOffset, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ReorderableLazyCollectionState$onDragStop$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        ReorderableLazyListState reorderableLazyListState = this.this$0;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Animatable animatable = reorderableLazyListState.previousDraggingItemOffset;
            Offset offset = new Offset(this.$startOffset);
            this.label = 1;
            if (animatable.snapTo(offset, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                reorderableLazyListState.previousDraggingItemKey$delegate.setValue(null);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        Animatable animatable2 = reorderableLazyListState.previousDraggingItemOffset;
        Offset offset2 = new Offset(0L);
        Object obj2 = VisibilityThresholdsKt.visibilityThresholdMap;
        SpringSpec spring$default = AnimatableKt.spring$default(0.0f, 400.0f, new Offset(TsUtil.Offset(0.5f, 0.5f)), 1);
        this.label = 2;
        if (Animatable.animateTo$default(animatable2, offset2, spring$default, null, this, 12) == coroutineSingletons) {
            return coroutineSingletons;
        }
        reorderableLazyListState.previousDraggingItemKey$delegate.setValue(null);
        return Unit.INSTANCE;
    }
}
