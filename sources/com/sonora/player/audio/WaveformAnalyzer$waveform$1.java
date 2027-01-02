package com.sonora.player.audio;

import java.io.File;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes.dex */
public final class WaveformAnalyzer$waveform$1 extends ContinuationImpl {
    public double D$0;
    public double D$1;
    public int I$0;
    public String L$0;
    public File L$1;
    public Double L$2;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ WaveformAnalyzer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WaveformAnalyzer$waveform$1(WaveformAnalyzer waveformAnalyzer, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = waveformAnalyzer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.waveform(null, null, 0.0d, null, 0, false, 0.0d, this);
    }
}
