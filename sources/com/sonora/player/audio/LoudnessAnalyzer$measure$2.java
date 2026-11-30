package com.sonora.player.audio;

import coil.disk.DiskLruCache$$ExternalSyntheticLambda0;
import coil.util.Collections;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* loaded from: classes.dex */
public final class LoudnessAnalyzer$measure$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ double $duration;
    public final /* synthetic */ Double $endTime;
    public final /* synthetic */ File $file;
    public final /* synthetic */ Job $job;
    public final /* synthetic */ double $startTime;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoudnessAnalyzer$measure$2(File file, double d, Double d2, double d3, Job job, Continuation continuation) {
        super(2, continuation);
        this.$file = file;
        this.$startTime = d;
        this.$endTime = d2;
        this.$duration = d3;
        this.$job = job;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LoudnessAnalyzer$measure$2(this.$file, this.$startTime, this.$endTime, this.$duration, this.$job, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LoudnessAnalyzer$measure$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        LoudnessAnalyzer$measure$2$$ExternalSyntheticLambda0 loudnessAnalyzer$measure$2$$ExternalSyntheticLambda0 = new LoudnessAnalyzer$measure$2$$ExternalSyntheticLambda0(0, this.$job);
        File file = this.$file;
        LoudnessAccumulator loudnessAccumulator = new LoudnessAccumulator();
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = 1;
        if (!PcmDecoder.decode(file, this.$startTime, this.$endTime, this.$duration, loudnessAnalyzer$measure$2$$ExternalSyntheticLambda0, new DiskLruCache$$ExternalSyntheticLambda0(1, ref$IntRef), new LoudnessAnalyzer$$ExternalSyntheticLambda1(loudnessAccumulator, 0, ref$IntRef)) || !((Boolean) loudnessAnalyzer$measure$2$$ExternalSyntheticLambda0.invoke()).booleanValue()) {
            return null;
        }
        double d = loudnessAccumulator.count;
        if (d <= 0.0d) {
            return null;
        }
        float log10 = (float) (Math.log10(Math.max(Math.sqrt(loudnessAccumulator.sumSquares / d), 1.0E-7d)) * 20);
        return new LoudnessAnalyzer$Result(Collections.coerceIn((-18.0f) - log10, -24.0f, 24.0f), loudnessAccumulator.peak, log10);
    }
}
