package com.sonora.player.library;

import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class MediaLibrary$importSourcesNow$file$2$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ File $it;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibrary$importSourcesNow$file$2$1(File file, Continuation continuation) {
        super(2, continuation);
        this.$it = file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaLibrary$importSourcesNow$file$2$1(this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaLibrary$importSourcesNow$file$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        File file = this.$it;
        return Boolean.valueOf(file.isFile() && file.canRead());
    }
}
