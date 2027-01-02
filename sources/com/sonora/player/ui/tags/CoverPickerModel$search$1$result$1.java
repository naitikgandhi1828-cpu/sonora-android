package com.sonora.player.ui.tags;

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
public final class CoverPickerModel$search$1$result$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ ArrayList $sources;
    public int label;
    public final /* synthetic */ CoverPickerModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverPickerModel$search$1$result$1(CoverPickerModel coverPickerModel, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.this$0 = coverPickerModel;
        this.$sources = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CoverPickerModel$search$1$result$1(this.this$0, this.$sources, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CoverPickerModel$search$1$result$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            OnlineTagLookup onlineTagLookup = OnlineTagLookup.INSTANCE;
            CoverPickerModel coverPickerModel = this.this$0;
            String str = coverPickerModel.artist;
            this.label = 1;
            obj = onlineTagLookup.searchCovers(str, coverPickerModel.album, coverPickerModel.fallbackTerm, this.$sources, this);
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
