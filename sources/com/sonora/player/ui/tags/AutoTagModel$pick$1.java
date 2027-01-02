package com.sonora.player.ui.tags;

import coil.network.HttpException;
import com.sonora.player.tags.online.DeezerLookup;
import com.sonora.player.tags.online.OnlineTagLookup;
import com.sonora.player.tags.online.TagLookupCandidate;
import java.io.Serializable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class AutoTagModel$pick$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Function0 $dismiss;
    public final /* synthetic */ TagLookupCandidate $item;
    public final /* synthetic */ Function2 $onPick;
    public TagLookupCandidate L$0;
    public int label;
    public final /* synthetic */ AutoTagModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoTagModel$pick$1(TagLookupCandidate tagLookupCandidate, AutoTagModel autoTagModel, Function2 function2, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.$item = tagLookupCandidate;
        this.this$0 = autoTagModel;
        this.$onPick = function2;
        this.$dismiss = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AutoTagModel$pick$1(this.$item, this.this$0, this.$onPick, this.$dismiss, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AutoTagModel$pick$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TagLookupCandidate tagLookupCandidate;
        Object obj2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            OnlineTagLookup onlineTagLookup = OnlineTagLookup.INSTANCE;
            this.label = 1;
            TagLookupCandidate tagLookupCandidate2 = this.$item;
            int ordinal = tagLookupCandidate2.source.ordinal();
            obj = tagLookupCandidate2;
            obj = tagLookupCandidate2;
            if (ordinal != 0) {
                if (ordinal == 1) {
                    obj = DeezerLookup.INSTANCE.enrich(tagLookupCandidate2, this);
                } else if (ordinal != 2) {
                    throw new HttpException();
                }
            }
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                tagLookupCandidate = this.L$0;
                ResultKt.throwOnFailure(obj);
                obj2 = obj;
                this.this$0.applyingID$delegate.setValue(null);
                this.$onPick.invoke(tagLookupCandidate, (byte[]) obj2);
                this.$dismiss.invoke();
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        TagLookupCandidate tagLookupCandidate3 = (TagLookupCandidate) obj;
        OnlineTagLookup onlineTagLookup2 = OnlineTagLookup.INSTANCE;
        this.L$0 = tagLookupCandidate3;
        this.label = 2;
        Serializable downloadCover = onlineTagLookup2.downloadCover(tagLookupCandidate3, this);
        if (downloadCover == coroutineSingletons) {
            return coroutineSingletons;
        }
        tagLookupCandidate = tagLookupCandidate3;
        obj2 = downloadCover;
        this.this$0.applyingID$delegate.setValue(null);
        this.$onPick.invoke(tagLookupCandidate, (byte[]) obj2);
        this.$dismiss.invoke();
        return Unit.INSTANCE;
    }
}
