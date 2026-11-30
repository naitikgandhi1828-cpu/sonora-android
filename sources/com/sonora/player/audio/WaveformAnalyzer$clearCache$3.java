package com.sonora.player.audio;

import android.app.Application;
import com.sonora.player.App;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class WaveformAnalyzer$clearCache$3 extends SuspendLambda implements Function2 {
    public /* synthetic */ Object L$0;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        WaveformAnalyzer$clearCache$3 waveformAnalyzer$clearCache$3 = new WaveformAnalyzer$clearCache$3(2, continuation);
        waveformAnalyzer$clearCache$3.L$0 = obj;
        return waveformAnalyzer$clearCache$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WaveformAnalyzer$clearCache$3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object createFailure;
        Application application;
        ResultKt.throwOnFailure(obj);
        try {
            WaveformAnalyzer waveformAnalyzer = WaveformAnalyzer.INSTANCE;
            application = App.context;
        } catch (Throwable th) {
            createFailure = ResultKt.createFailure(th);
        }
        if (application == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            throw null;
        }
        File file = new File(application.getCacheDir(), "Waveforms");
        file.mkdirs();
        createFailure = Boolean.valueOf(FilesKt.deleteRecursively(file));
        return new Result(createFailure);
    }
}
