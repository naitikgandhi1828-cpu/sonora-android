package com.sonora.player.ui.tags;

import com.sonora.player.tags.online.LookupHint;
import com.sonora.player.tags.online.OnlineTagLookup;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class AutoTagModel$runSearch$1$found$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ ArrayList $sources;
    public final /* synthetic */ LookupHint $structured;
    public final /* synthetic */ String $term;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoTagModel$runSearch$1$found$1(LookupHint lookupHint, String str, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.$term = str;
        this.$structured = lookupHint;
        this.$sources = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ArrayList arrayList = this.$sources;
        return new AutoTagModel$runSearch$1$found$1(this.$structured, this.$term, arrayList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AutoTagModel$runSearch$1$found$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            OnlineTagLookup onlineTagLookup = OnlineTagLookup.INSTANCE;
            this.label = 1;
            obj = onlineTagLookup.searchSongs(this.$term, this.$structured, this.$sources, this);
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
