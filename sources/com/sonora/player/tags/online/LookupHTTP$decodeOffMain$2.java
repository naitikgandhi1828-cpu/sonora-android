package com.sonora.player.tags.online;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.KSerializer;

/* loaded from: classes.dex */
public final class LookupHTTP$decodeOffMain$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ byte[] $data;
    public final /* synthetic */ KSerializer $type;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LookupHTTP$decodeOffMain$2(KSerializer kSerializer, byte[] bArr, Continuation continuation) {
        super(2, continuation);
        this.$type = kSerializer;
        this.$data = bArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LookupHTTP$decodeOffMain$2(this.$type, this.$data, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LookupHTTP$decodeOffMain$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        LookupHTTP lookupHTTP = LookupHTTP.INSTANCE;
        KSerializer type = this.$type;
        Intrinsics.checkNotNullParameter(type, "type");
        byte[] data = this.$data;
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            return LookupHTTP.json.decodeFromString(new String(data, Charsets.UTF_8), type);
        } catch (Exception unused) {
            return null;
        }
    }
}
