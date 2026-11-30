package com.sonora.player.ui.tags;

import com.sonora.player.tags.online.OnlineTagLookup;
import com.sonora.player.ui.tags.LookupPhase;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* loaded from: classes.dex */
public final class CoverPickerModel$search$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ ArrayList $sources;
    public int label;
    public final /* synthetic */ CoverPickerModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverPickerModel$search$1(CoverPickerModel coverPickerModel, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.this$0 = coverPickerModel;
        this.$sources = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CoverPickerModel$search$1(this.this$0, this.$sources, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CoverPickerModel$search$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        CoverPickerModel coverPickerModel = this.this$0;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DefaultScheduler defaultScheduler = Dispatchers.Default;
                CoverPickerModel$search$1$result$1 coverPickerModel$search$1$result$1 = new CoverPickerModel$search$1$result$1(coverPickerModel, this.$sources, null);
                this.label = 1;
                obj = JobKt.withContext(defaultScheduler, coverPickerModel$search$1$result$1, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            OnlineTagLookup.CoverResults coverResults = (OnlineTagLookup.CoverResults) obj;
            coverPickerModel.covers$delegate.setValue(coverResults.covers);
            coverPickerModel.failures$delegate.setValue(coverResults.failures);
            coverPickerModel.phase$delegate.setValue(LookupPhase.Loaded.INSTANCE);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            coverPickerModel.covers$delegate.setValue(EmptyList.INSTANCE);
            String message = e2.getMessage();
            if (message == null) {
                message = e2.toString();
            }
            coverPickerModel.phase$delegate.setValue(new LookupPhase.Failed(message));
        }
        return Unit.INSTANCE;
    }
}
