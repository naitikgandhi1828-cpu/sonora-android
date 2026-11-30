package com.sonora.player.tags.online;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class ITunesTagLookup$normalizedJPEG$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ byte[] $data;
    public final /* synthetic */ int $maxPixel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ITunesTagLookup$normalizedJPEG$2(byte[] bArr, int i, Continuation continuation) {
        super(2, continuation);
        this.$data = bArr;
        this.$maxPixel = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ITunesTagLookup$normalizedJPEG$2(this.$data, this.$maxPixel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ITunesTagLookup$normalizedJPEG$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        try {
            return (byte[]) LookupImages.normalizer.invoke(this.$data, new Integer(this.$maxPixel));
        } catch (Exception | OutOfMemoryError unused) {
            return null;
        }
    }
}
