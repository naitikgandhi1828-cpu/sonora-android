package com.sonora.player.drive;

import com.sonora.player.drive.DriveError;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Charsets;
import kotlinx.serialization.KSerializer;
import okhttp3.HttpUrl;
import okhttp3.Request;

/* loaded from: classes.dex */
public final class DriveAPI$getJSON$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ KSerializer $type;
    public final /* synthetic */ HttpUrl $url;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ DriveAPI this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DriveAPI$getJSON$2(HttpUrl httpUrl, DriveAPI driveAPI, KSerializer kSerializer, Continuation continuation) {
        super(2, continuation);
        this.$url = httpUrl;
        this.this$0 = driveAPI;
        this.$type = kSerializer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DriveAPI$getJSON$2 driveAPI$getJSON$2 = new DriveAPI$getJSON$2(this.$url, this.this$0, this.$type, continuation);
        driveAPI$getJSON$2.L$0 = obj;
        return driveAPI$getJSON$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DriveAPI$getJSON$2) create((String) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            Request.Builder builder = new Request.Builder();
            builder.url = this.$url;
            builder.method("GET", null);
            builder.header("Authorization", "Bearer " + str);
            builder.header("Accept", "application/json");
            DriveAPI driveAPI = this.this$0;
            builder.header("User-Agent", driveAPI.userAgent);
            Request build = builder.build();
            this.label = 1;
            obj = DriveAPI.access$fetchPatiently(driveAPI, build, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        try {
            return DriveAPI.json.decodeFromString(new String((byte[]) obj, Charsets.UTF_8), this.$type);
        } catch (Exception unused) {
            throw DriveError.BadResponse.INSTANCE;
        }
    }
}
