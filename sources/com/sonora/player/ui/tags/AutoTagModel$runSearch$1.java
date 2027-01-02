package com.sonora.player.ui.tags;

import com.sonora.player.tags.online.LookupHint;
import com.sonora.player.tags.online.OnlineTagLookup;
import com.sonora.player.ui.tags.LookupPhase;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* loaded from: classes.dex */
public final class AutoTagModel$runSearch$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ ArrayList $sources;
    public final /* synthetic */ LookupHint $structured;
    public final /* synthetic */ String $term;
    public int label;
    public final /* synthetic */ AutoTagModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoTagModel$runSearch$1(AutoTagModel autoTagModel, String str, LookupHint lookupHint, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.this$0 = autoTagModel;
        this.$term = str;
        this.$structured = lookupHint;
        this.$sources = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AutoTagModel$runSearch$1(this.this$0, this.$term, this.$structured, this.$sources, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AutoTagModel$runSearch$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        AutoTagModel autoTagModel = this.this$0;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DefaultScheduler defaultScheduler = Dispatchers.Default;
                AutoTagModel$runSearch$1$found$1 autoTagModel$runSearch$1$found$1 = new AutoTagModel$runSearch$1$found$1(this.$structured, this.$term, this.$sources, null);
                this.label = 1;
                obj = JobKt.withContext(defaultScheduler, autoTagModel$runSearch$1$found$1, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            autoTagModel.outcome$delegate.setValue((OnlineTagLookup.SongResults) obj);
            autoTagModel.setPhase(LookupPhase.Loaded.INSTANCE);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            autoTagModel.outcome$delegate.setValue(null);
            String message = e2.getMessage();
            if (message == null) {
                message = e2.toString();
            }
            autoTagModel.setPhase(new LookupPhase.Failed(message));
        }
        return Unit.INSTANCE;
    }
}
