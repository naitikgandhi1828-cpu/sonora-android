package sh.calvin.reorderable;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class ReorderableLazyCollectionKt$ReorderableCollectionItem$3$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ boolean $enabled;
    public final /* synthetic */ Long $key;
    public final /* synthetic */ ReorderableLazyListState $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReorderableLazyCollectionKt$ReorderableCollectionItem$3$1(boolean z, ReorderableLazyListState reorderableLazyListState, Long l, Continuation continuation) {
        super(2, continuation);
        this.$enabled = z;
        this.$state = reorderableLazyListState;
        this.$key = l;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ReorderableLazyCollectionKt$ReorderableCollectionItem$3$1(this.$enabled, this.$state, this.$key, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ReorderableLazyCollectionKt$ReorderableCollectionItem$3$1 reorderableLazyCollectionKt$ReorderableCollectionItem$3$1 = (ReorderableLazyCollectionKt$ReorderableCollectionItem$3$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        reorderableLazyCollectionKt$ReorderableCollectionItem$3$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        Long l = this.$key;
        boolean z = this.$enabled;
        ReorderableLazyListState reorderableLazyListState = this.$state;
        if (z) {
            reorderableLazyListState.reorderableKeys.add(l);
        } else {
            reorderableLazyListState.reorderableKeys.remove(l);
        }
        return Unit.INSTANCE;
    }
}
