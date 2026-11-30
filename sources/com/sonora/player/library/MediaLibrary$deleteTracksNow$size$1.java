package com.sonora.player.library;

import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class MediaLibrary$deleteTracksNow$size$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ File $target;
    public /* synthetic */ Object L$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibrary$deleteTracksNow$size$1(File file, Continuation continuation) {
        super(2, continuation);
        this.$target = file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MediaLibrary$deleteTracksNow$size$1 mediaLibrary$deleteTracksNow$size$1 = new MediaLibrary$deleteTracksNow$size$1(this.$target, continuation);
        mediaLibrary$deleteTracksNow$size$1.L$0 = obj;
        return mediaLibrary$deleteTracksNow$size$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaLibrary$deleteTracksNow$size$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object createFailure;
        ResultKt.throwOnFailure(obj);
        File file = this.$target;
        try {
            createFailure = new Long(file.isFile() ? file.length() : 0L);
        } catch (Throwable th) {
            createFailure = ResultKt.createFailure(th);
        }
        return createFailure instanceof Result.Failure ? new Long(0L) : createFailure;
    }
}
