package com.sonora.player.tags.online;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class OnlineTagLookup$searchSongs$outcomes$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ String $cleaned;
    public final /* synthetic */ LookupHint $hint;
    public final /* synthetic */ ArrayList $sources;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnlineTagLookup$searchSongs$outcomes$1(LookupHint lookupHint, String str, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.$sources = arrayList;
        this.$cleaned = str;
        this.$hint = lookupHint;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ArrayList arrayList = this.$sources;
        OnlineTagLookup$searchSongs$outcomes$1 onlineTagLookup$searchSongs$outcomes$1 = new OnlineTagLookup$searchSongs$outcomes$1(this.$hint, this.$cleaned, arrayList, continuation);
        onlineTagLookup$searchSongs$outcomes$1.L$0 = obj;
        return onlineTagLookup$searchSongs$outcomes$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OnlineTagLookup$searchSongs$outcomes$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            ArrayList arrayList = this.$sources;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(JobKt.async$default(coroutineScope, null, new OnlineTagLookup$searchSongs$outcomes$1$1$1((LookupSource) it.next(), this.$cleaned, this.$hint, null), 3));
            }
            this.label = 1;
            obj = JobKt.awaitAll(arrayList2, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
