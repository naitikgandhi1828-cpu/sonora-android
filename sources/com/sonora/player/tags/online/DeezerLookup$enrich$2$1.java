package com.sonora.player.tags.online;

import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.tags.online.DeezerLookup;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.KSerializer;

/* loaded from: classes.dex */
public final class DeezerLookup$enrich$2$1 extends SuspendLambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ long $trackID;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DeezerLookup$enrich$2$1(long j, Continuation continuation, int i) {
        super(1, continuation);
        this.$r8$classId = i;
        this.$trackID = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return new DeezerLookup$enrich$2$1(this.$trackID, continuation, 0).invokeSuspend(Unit.INSTANCE);
            default:
                return new DeezerLookup$enrich$2$1(this.$trackID, continuation, 1).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DeezerLookup deezerLookup = DeezerLookup.INSTANCE;
                    KSerializer serializer = DeezerLookup.TrackDetail.Companion.serializer();
                    String str = "https://api.deezer.com/track/" + this.$trackID;
                    EmptyList emptyList = EmptyList.INSTANCE;
                    this.label = 1;
                    obj = deezerLookup.fetch(serializer, str, emptyList, this);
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
            default:
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.label;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    DeezerLookup deezerLookup2 = DeezerLookup.INSTANCE;
                    KSerializer serializer2 = DeezerLookup.AlbumDetail.Companion.serializer();
                    String str2 = "https://api.deezer.com/album/" + this.$trackID;
                    EmptyList emptyList2 = EmptyList.INSTANCE;
                    this.label = 1;
                    obj = deezerLookup2.fetch(serializer2, str2, emptyList2, this);
                    if (obj == coroutineSingletons2) {
                        return coroutineSingletons2;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return obj;
        }
    }
}
