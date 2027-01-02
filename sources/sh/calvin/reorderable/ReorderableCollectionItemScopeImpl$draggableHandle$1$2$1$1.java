package sh.calvin.reorderable;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.IntSize;
import androidx.media3.extractor.ts.TsUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class ReorderableCollectionItemScopeImpl$draggableHandle$1$2$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ MutableState $handleOffset$delegate;
    public final /* synthetic */ MutableState $handleSize$delegate;
    public int label;
    public final /* synthetic */ ReorderableCollectionItemScopeImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReorderableCollectionItemScopeImpl$draggableHandle$1$2$1$1(ReorderableCollectionItemScopeImpl reorderableCollectionItemScopeImpl, MutableState mutableState, MutableState mutableState2, Continuation continuation) {
        super(2, continuation);
        this.this$0 = reorderableCollectionItemScopeImpl;
        this.$handleOffset$delegate = mutableState;
        this.$handleSize$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ReorderableCollectionItemScopeImpl$draggableHandle$1$2$1$1(this.this$0, this.$handleOffset$delegate, this.$handleSize$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ReorderableCollectionItemScopeImpl$draggableHandle$1$2$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long j = ((Offset) this.$handleOffset$delegate.getValue()).packedValue;
            ReorderableCollectionItemScopeImpl reorderableCollectionItemScopeImpl = this.this$0;
            long m284minusMKHz9U = Offset.m284minusMKHz9U(j, ((Offset) reorderableCollectionItemScopeImpl.itemPositionProvider.invoke()).packedValue);
            float m281getXimpl = Offset.m281getXimpl(m284minusMKHz9U);
            MutableState mutableState = this.$handleSize$delegate;
            long Offset = TsUtil.Offset((((int) (((IntSize) mutableState.getValue()).packedValue >> 32)) / 2.0f) + m281getXimpl, (((int) (((IntSize) mutableState.getValue()).packedValue & 4294967295L)) / 2.0f) + Offset.m282getYimpl(m284minusMKHz9U));
            Long l = reorderableCollectionItemScopeImpl.key;
            this.label = 1;
            if (reorderableCollectionItemScopeImpl.reorderableLazyCollectionState.m764onDragStartd4ec7I$reorderable_release(l, Offset, this) == coroutineSingletons) {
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
