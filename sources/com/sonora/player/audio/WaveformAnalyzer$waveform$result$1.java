package com.sonora.player.audio;

import com.sonora.player.core.JsonStore;
import com.sonora.player.ui.common.ControlsKt$$ExternalSyntheticLambda15;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.serialization.json.JsonImpl;

/* loaded from: classes.dex */
public final class WaveformAnalyzer$waveform$result$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ int $buckets;
    public final /* synthetic */ File $cacheFile;
    public final /* synthetic */ double $duration;
    public final /* synthetic */ Double $endTime;
    public final /* synthetic */ File $file;
    public final /* synthetic */ Job $job;
    public final /* synthetic */ double $startTime;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WaveformAnalyzer$waveform$result$1(File file, double d, Double d2, int i, double d3, Job job, File file2, Continuation continuation) {
        super(2, continuation);
        this.$file = file;
        this.$startTime = d;
        this.$endTime = d2;
        this.$buckets = i;
        this.$duration = d3;
        this.$job = job;
        this.$cacheFile = file2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WaveformAnalyzer$waveform$result$1(this.$file, this.$startTime, this.$endTime, this.$buckets, this.$duration, this.$job, this.$cacheFile, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WaveformAnalyzer$waveform$result$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:8:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        WaveformAccumulator waveformAccumulator;
        int i;
        WaveformData waveformData;
        ResultKt.throwOnFailure(obj);
        WaveformAnalyzer waveformAnalyzer = WaveformAnalyzer.INSTANCE;
        LoudnessAnalyzer$measure$2$$ExternalSyntheticLambda0 loudnessAnalyzer$measure$2$$ExternalSyntheticLambda0 = new LoudnessAnalyzer$measure$2$$ExternalSyntheticLambda0(1, this.$job);
        File file = this.$file;
        Intrinsics.checkNotNullParameter(file, "file");
        int i2 = this.$buckets;
        if (i2 > 0) {
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            final Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            ref$ObjectRef2.element = new float[0];
            final Ref$IntRef ref$IntRef = new Ref$IntRef();
            ref$IntRef.element = 1;
            if (PcmDecoder.decode(file, this.$startTime, this.$endTime, this.$duration, loudnessAnalyzer$measure$2$$ExternalSyntheticLambda0, new ControlsKt$$ExternalSyntheticLambda15(ref$IntRef, ref$ObjectRef, i2), new Function2() { // from class: com.sonora.player.audio.WaveformAnalyzer$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    int i3;
                    ArrayList arrayList;
                    float[] samples = (float[]) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    Intrinsics.checkNotNullParameter(samples, "samples");
                    WaveformAccumulator waveformAccumulator2 = (WaveformAccumulator) Ref$ObjectRef.this.element;
                    boolean z = false;
                    if (waveformAccumulator2 != null) {
                        Ref$ObjectRef ref$ObjectRef3 = ref$ObjectRef2;
                        if (((float[]) ref$ObjectRef3.element).length < intValue) {
                            ref$ObjectRef3.element = new float[intValue];
                        }
                        Ref$IntRef ref$IntRef2 = ref$IntRef;
                        int i4 = ref$IntRef2.element;
                        if (i4 == 1) {
                            System.arraycopy(samples, 0, ref$ObjectRef3.element, 0, intValue);
                        } else {
                            float f = 1.0f / i4;
                            int i5 = 0;
                            for (int i6 = 0; i6 < intValue; i6++) {
                                int i7 = ref$IntRef2.element;
                                float f2 = 0.0f;
                                int i8 = 0;
                                while (i8 < i7) {
                                    f2 += samples[i5];
                                    i8++;
                                    i5++;
                                }
                                ((float[]) ref$ObjectRef3.element)[i6] = f2 * f;
                            }
                        }
                        float[] mono = (float[]) ref$ObjectRef3.element;
                        Intrinsics.checkNotNullParameter(mono, "mono");
                        int i9 = 0;
                        while (true) {
                            i3 = waveformAccumulator2.buckets;
                            arrayList = waveformAccumulator2.peaks;
                            if (i9 >= intValue || arrayList.size() >= i3) {
                                break;
                            }
                            int i10 = waveformAccumulator2.accCount;
                            int i11 = waveformAccumulator2.framesPerBucket;
                            int min = Math.min(i11 - i10, intValue - i9);
                            int i12 = i9 + min;
                            while (i9 < i12) {
                                float f3 = mono[i9];
                                float abs = Math.abs(f3);
                                if (abs > waveformAccumulator2.accPeak) {
                                    waveformAccumulator2.accPeak = abs;
                                }
                                waveformAccumulator2.accSquare = (f3 * f3) + waveformAccumulator2.accSquare;
                                i9++;
                            }
                            int i13 = waveformAccumulator2.accCount + min;
                            waveformAccumulator2.accCount = i13;
                            if (i13 >= i11) {
                                waveformAccumulator2.flush();
                            }
                            i9 = i12;
                        }
                        if (arrayList.size() < i3) {
                            z = true;
                        }
                    }
                    return Boolean.valueOf(z);
                }
            }) && ((Boolean) loudnessAnalyzer$measure$2$$ExternalSyntheticLambda0.invoke()).booleanValue() && (waveformAccumulator = (WaveformAccumulator) ref$ObjectRef.element) != null && (i = waveformAccumulator.buckets) > 0) {
                int i3 = waveformAccumulator.accCount;
                ArrayList arrayList = waveformAccumulator.peaks;
                if (i3 > 0 && arrayList.size() < i) {
                    waveformAccumulator.flush();
                }
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    if (!it.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    float floatValue = ((Number) it.next()).floatValue();
                    while (it.hasNext()) {
                        floatValue = Math.max(floatValue, ((Number) it.next()).floatValue());
                    }
                    ArrayList arrayList2 = waveformAccumulator.rmsValues;
                    if (floatValue > 1.0E-4f) {
                        float f = 1 / floatValue;
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            arrayList3.add(Float.valueOf(Math.min(1.0f, ((Number) it2.next()).floatValue() * f)));
                        }
                        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                        Iterator it3 = arrayList2.iterator();
                        while (it3.hasNext()) {
                            arrayList4.add(Float.valueOf(Math.min(1.0f, ((Number) it3.next()).floatValue() * f)));
                        }
                        arrayList2 = arrayList4;
                        arrayList = arrayList3;
                    }
                    if (arrayList.size() < i) {
                        int size = i - arrayList.size();
                        ArrayList arrayList5 = new ArrayList(size);
                        for (int i4 = 0; i4 < size; i4++) {
                            arrayList5.add(Float.valueOf(0.0f));
                        }
                        arrayList = CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList5);
                        arrayList2 = CollectionsKt.plus((Collection) arrayList2, (Iterable) arrayList5);
                    }
                    waveformData = new WaveformData(arrayList, arrayList2, arrayList.size());
                    if (waveformData != null) {
                        return null;
                    }
                    JsonImpl jsonImpl = JsonStore.json;
                    JsonStore.save(this.$cacheFile, WaveformData.Companion.serializer(), waveformData);
                    return waveformData;
                }
            }
        }
        waveformData = null;
        if (waveformData != null) {
        }
    }
}
