package com.sonora.player.ui.player;

import android.os.SystemClock;
import androidx.compose.runtime.MutableState;
import com.sonora.player.App;
import com.sonora.player.audio.WaveformAnalyzer;
import com.sonora.player.audio.WaveformData;
import com.sonora.player.library.Track;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class SeekSectionKt$WaveformSeek$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ boolean $allowCompute;
    public final /* synthetic */ Track $track;
    public final /* synthetic */ MutableState $waveform$delegate;
    public long J$0;
    public Track L$0;
    public File L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeekSectionKt$WaveformSeek$1$1(Track track, boolean z, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$track = track;
        this.$allowCompute = z;
        this.$waveform$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SeekSectionKt$WaveformSeek$1$1(this.$track, this.$allowCompute, this.$waveform$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SeekSectionKt$WaveformSeek$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00f4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00fb  */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6, types: [com.sonora.player.library.Track, java.io.File] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        File file;
        long j;
        boolean z;
        int i;
        MutableState mutableState;
        Object waveform;
        Track track;
        File file2;
        WaveformData waveformData;
        Waveform waveform2;
        ?? r14;
        Object waveform3;
        Waveform waveform4;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        Unit unit = Unit.INSTANCE;
        MutableState mutableState2 = this.$waveform$delegate;
        boolean z2 = this.$allowCompute;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            mutableState2.setValue(null);
            Track track2 = this.$track;
            if (track2 == null || (file = App.getLibrary().file(track2)) == null) {
                return unit;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.L$0 = track2;
            this.L$1 = file;
            this.J$0 = elapsedRealtime;
            this.label = 1;
            WaveformAnalyzer waveformAnalyzer = WaveformAnalyzer.INSTANCE;
            Double d = track2.cueStart;
            j = elapsedRealtime;
            z = z2;
            i = 2;
            mutableState = mutableState2;
            waveform = waveformAnalyzer.waveform(track2.id, file, d != null ? d.doubleValue() : 0.0d, track2.cueEnd, 300, z2, track2.duration, this);
            if (waveform == coroutineSingletons) {
                return coroutineSingletons;
            }
            track = track2;
            file2 = file;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    waveform3 = obj;
                    waveform4 = null;
                    mutableState = mutableState2;
                    waveformData = (WaveformData) waveform3;
                    waveform2 = waveform4;
                    mutableState.setValue(waveformData == null ? new Waveform(CollectionsKt.toFloatArray(waveformData.peaks), CollectionsKt.toFloatArray(waveformData.rms)) : waveform2);
                    return unit;
                }
                File file3 = this.L$1;
                track = this.L$0;
                ResultKt.throwOnFailure(obj);
                file2 = file3;
                r14 = 0;
                z = z2;
                mutableState = mutableState2;
                this.L$0 = r14;
                this.L$1 = r14;
                this.label = 3;
                WaveformAnalyzer waveformAnalyzer2 = WaveformAnalyzer.INSTANCE;
                String str = track.id;
                Double d2 = track.cueStart;
                waveform3 = waveformAnalyzer2.waveform(str, file2, d2 == null ? d2.doubleValue() : 0.0d, track.cueEnd, 300, z, track.duration, this);
                waveform4 = r14;
                if (waveform3 == coroutineSingletons) {
                    return coroutineSingletons;
                }
                waveformData = (WaveformData) waveform3;
                waveform2 = waveform4;
                mutableState.setValue(waveformData == null ? new Waveform(CollectionsKt.toFloatArray(waveformData.peaks), CollectionsKt.toFloatArray(waveformData.rms)) : waveform2);
                return unit;
            }
            long j2 = this.J$0;
            file2 = this.L$1;
            Track track3 = this.L$0;
            ResultKt.throwOnFailure(obj);
            j = j2;
            track = track3;
            z = z2;
            i = 2;
            mutableState = mutableState2;
            waveform = obj;
        }
        waveformData = (WaveformData) waveform;
        if (waveformData != null || !z || SystemClock.elapsedRealtime() - j >= 500) {
            waveform2 = null;
            mutableState.setValue(waveformData == null ? new Waveform(CollectionsKt.toFloatArray(waveformData.peaks), CollectionsKt.toFloatArray(waveformData.rms)) : waveform2);
            return unit;
        }
        this.L$0 = track;
        this.L$1 = file2;
        this.label = i;
        if (JobKt.delay(1500L, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        r14 = 0;
        this.L$0 = r14;
        this.L$1 = r14;
        this.label = 3;
        WaveformAnalyzer waveformAnalyzer22 = WaveformAnalyzer.INSTANCE;
        String str2 = track.id;
        Double d22 = track.cueStart;
        waveform3 = waveformAnalyzer22.waveform(str2, file2, d22 == null ? d22.doubleValue() : 0.0d, track.cueEnd, 300, z, track.duration, this);
        waveform4 = r14;
        if (waveform3 == coroutineSingletons) {
        }
        waveformData = (WaveformData) waveform3;
        waveform2 = waveform4;
        mutableState.setValue(waveformData == null ? new Waveform(CollectionsKt.toFloatArray(waveformData.peaks), CollectionsKt.toFloatArray(waveformData.rms)) : waveform2);
        return unit;
    }
}
