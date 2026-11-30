package com.sonora.player.audio;

import android.app.Application;
import com.sonora.player.App;
import com.sonora.player.core.JsonStore;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.JsonImpl;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class WaveformAnalyzer$waveform$cacheFile$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ String $trackID;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WaveformAnalyzer$waveform$cacheFile$1(String str, Continuation continuation) {
        super(2, continuation);
        this.$trackID = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WaveformAnalyzer$waveform$cacheFile$1(this.$trackID, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WaveformAnalyzer$waveform$cacheFile$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        WaveformAnalyzer waveformAnalyzer = WaveformAnalyzer.INSTANCE;
        Application application = App.context;
        if (application == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            throw null;
        }
        File file = new File(application.getCacheDir(), "Waveforms");
        file.mkdirs();
        File file2 = new File(file, ErrorCode$EnumUnboxingLocalUtility.m$1(this.$trackID, ".json"));
        JsonImpl jsonImpl = JsonStore.json;
        WaveformData waveformData = (WaveformData) JsonStore.load(file2, WaveformData.Companion.serializer());
        if (waveformData != null && !waveformData.peaks.isEmpty() && waveformData.peaks.size() == waveformData.rms.size()) {
            Object obj2 = WaveformAnalyzer.lock;
            String str = this.$trackID;
            synchronized (obj2) {
                WaveformAnalyzer.cache.put(str, waveformData);
            }
        }
        return file2;
    }
}
