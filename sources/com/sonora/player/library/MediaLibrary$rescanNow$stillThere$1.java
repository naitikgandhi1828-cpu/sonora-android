package com.sonora.player.library;

import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class MediaLibrary$rescanNow$stillThere$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ File $dir;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibrary$rescanNow$stillThere$1(File file, Continuation continuation) {
        super(2, continuation);
        this.$dir = file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaLibrary$rescanNow$stillThere$1(this.$dir, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaLibrary$rescanNow$stillThere$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object createFailure;
        ResultKt.throwOnFailure(obj);
        File folder = this.$dir;
        Intrinsics.checkNotNullParameter(folder, "folder");
        try {
            createFailure = Boolean.valueOf(folder.isDirectory() && folder.canRead());
        } catch (Throwable th) {
            createFailure = ResultKt.createFailure(th);
        }
        Object obj2 = Boolean.FALSE;
        if (createFailure instanceof Result.Failure) {
            createFailure = obj2;
        }
        return (Boolean) createFailure;
    }
}
