package com.sonora.player.ui.player;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.MutableState;
import com.sonora.player.audio.EQRouteMemory$start$4;
import com.sonora.player.audio.PlayerController;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okhttp3.ConnectionPool;
import okio.Okio;
import sh.calvin.reorderable.ReorderableLazyListKt$$ExternalSyntheticLambda0;

/* loaded from: classes.dex */
public final class QueueViewKt$QueueList$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ int $fallbackRowHeight;
    public final /* synthetic */ MutableState $isEditing$delegate;
    public final /* synthetic */ LazyListState $listState;
    public final /* synthetic */ PlayerController $player;
    public int label;

    /* renamed from: com.sonora.player.ui.player.QueueViewKt$QueueList$1$1$2, reason: invalid class name */
    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
        public /* synthetic */ int I$0;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, continuation);
            anonymousClass2.I$0 = ((Number) obj).intValue();
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ResultKt.throwOnFailure(obj);
            return Boolean.valueOf(this.I$0 > 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QueueViewKt$QueueList$1$1(LazyListState lazyListState, int i, PlayerController playerController, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$listState = lazyListState;
        this.$fallbackRowHeight = i;
        this.$player = playerController;
        this.$isEditing$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new QueueViewKt$QueueList$1$1(this.$listState, this.$fallbackRowHeight, this.$player, this.$isEditing$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QueueViewKt$QueueList$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0079 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x007a A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object collect;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        final LazyListState lazyListState = this.$listState;
        Unit unit = Unit.INSTANCE;
        final int i2 = this.$fallbackRowHeight;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ConnectionPool snapshotFlow = AnchoredGroupPath.snapshotFlow(new ReorderableLazyListKt$$ExternalSyntheticLambda0(lazyListState, 1));
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, null);
            this.label = 1;
            if (FlowKt.first(snapshotFlow, anonymousClass2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ResultKt.throwOnFailure(obj);
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ConnectionPool snapshotFlow2 = AnchoredGroupPath.snapshotFlow(new SeekSectionKt$$ExternalSyntheticLambda8(this.$player, 3));
                final MutableState mutableState = this.$isEditing$delegate;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.sonora.player.ui.player.QueueViewKt$QueueList$1$1.4
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        Object access$scrollToCurrent;
                        ((Number) obj2).intValue();
                        boolean booleanValue = ((Boolean) mutableState.getValue()).booleanValue();
                        Unit unit2 = Unit.INSTANCE;
                        return (booleanValue || (access$scrollToCurrent = Okio.access$scrollToCurrent(LazyListState.this, i2, true, continuation)) != CoroutineSingletons.COROUTINE_SUSPENDED) ? unit2 : access$scrollToCurrent;
                    }
                };
                this.label = 3;
                collect = snapshotFlow2.collect(new EQRouteMemory$start$4.AnonymousClass2(new Ref$IntRef(), 7, flowCollector), this);
                if (collect != coroutineSingletons) {
                    collect = unit;
                }
                return collect != coroutineSingletons ? coroutineSingletons : unit;
            }
            ResultKt.throwOnFailure(obj);
        }
        this.label = 2;
        if (Okio.access$scrollToCurrent(lazyListState, i2, false, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        ConnectionPool snapshotFlow22 = AnchoredGroupPath.snapshotFlow(new SeekSectionKt$$ExternalSyntheticLambda8(this.$player, 3));
        final MutableState mutableState2 = this.$isEditing$delegate;
        FlowCollector flowCollector2 = new FlowCollector() { // from class: com.sonora.player.ui.player.QueueViewKt$QueueList$1$1.4
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj2, Continuation continuation) {
                Object access$scrollToCurrent;
                ((Number) obj2).intValue();
                boolean booleanValue = ((Boolean) mutableState2.getValue()).booleanValue();
                Unit unit2 = Unit.INSTANCE;
                return (booleanValue || (access$scrollToCurrent = Okio.access$scrollToCurrent(LazyListState.this, i2, true, continuation)) != CoroutineSingletons.COROUTINE_SUSPENDED) ? unit2 : access$scrollToCurrent;
            }
        };
        this.label = 3;
        collect = snapshotFlow22.collect(new EQRouteMemory$start$4.AnonymousClass2(new Ref$IntRef(), 7, flowCollector2), this);
        if (collect != coroutineSingletons) {
        }
        if (collect != coroutineSingletons) {
        }
    }
}
