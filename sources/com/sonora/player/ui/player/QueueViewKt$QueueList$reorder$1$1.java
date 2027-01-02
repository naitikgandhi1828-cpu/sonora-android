package com.sonora.player.ui.player;

import androidx.compose.foundation.lazy.LazyListMeasuredItem;
import com.sonora.player.audio.PlayerController;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* loaded from: classes.dex */
public final class QueueViewKt$QueueList$reorder$1$1 extends SuspendLambda implements Function4 {
    public final /* synthetic */ QueueSlots $keeper;
    public final /* synthetic */ PlayerController $player;
    public /* synthetic */ LazyListMeasuredItem L$0;
    public /* synthetic */ LazyListMeasuredItem L$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QueueViewKt$QueueList$reorder$1$1(QueueSlots queueSlots, PlayerController playerController, Continuation continuation) {
        super(4, continuation);
        this.$keeper = queueSlots;
        this.$player = playerController;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        PlayerController playerController = this.$player;
        QueueViewKt$QueueList$reorder$1$1 queueViewKt$QueueList$reorder$1$1 = new QueueViewKt$QueueList$reorder$1$1(this.$keeper, playerController, (Continuation) obj4);
        queueViewKt$QueueList$reorder$1$1.L$0 = (LazyListMeasuredItem) obj2;
        queueViewKt$QueueList$reorder$1$1.L$1 = (LazyListMeasuredItem) obj3;
        Unit unit = Unit.INSTANCE;
        queueViewKt$QueueList$reorder$1$1.invokeSuspend(unit);
        return unit;
    }

    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        Pair pair;
        ResultKt.throwOnFailure(obj);
        LazyListMeasuredItem lazyListMeasuredItem = this.L$0;
        LazyListMeasuredItem lazyListMeasuredItem2 = this.L$1;
        Object obj2 = lazyListMeasuredItem.key;
        Object obj3 = lazyListMeasuredItem2.key;
        QueueSlots queueSlots = this.$keeper;
        Iterator it = queueSlots.slots.iterator();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = -1;
            if (!it.hasNext()) {
                i3 = -1;
                break;
            }
            long j = ((QueueSlot) it.next()).key;
            if ((obj2 instanceof Long) && j == ((Number) obj2).longValue()) {
                break;
            }
            i3++;
        }
        Iterator it2 = queueSlots.slots.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            long j2 = ((QueueSlot) it2.next()).key;
            if ((obj3 instanceof Long) && j2 == ((Number) obj3).longValue()) {
                i = i2;
                break;
            }
            i2++;
        }
        if (i3 < 0 || i < 0 || i3 == i) {
            pair = null;
        } else {
            ArrayList mutableList = CollectionsKt.toMutableList((Collection) queueSlots.slots);
            mutableList.add(i, mutableList.remove(i3));
            queueSlots.slots = mutableList;
            pair = new Pair(Integer.valueOf(i3), Integer.valueOf(i));
        }
        if (pair != null) {
            this.$player.moveInQueue(((Number) pair.first).intValue(), ((Number) pair.second).intValue());
        }
        return Unit.INSTANCE;
    }
}
