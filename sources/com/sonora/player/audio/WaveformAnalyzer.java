package com.sonora.player.audio;

import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcherImpl;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* loaded from: classes.dex */
public final class WaveformAnalyzer {
    public static final WaveformAnalyzer INSTANCE = new WaveformAnalyzer();
    public static final Object lock = new Object();
    public static final HashMap cache = new HashMap();
    public static final HashSet inFlight = new HashSet();

    public static Object clearCache(SuspendLambda suspendLambda) {
        synchronized (lock) {
            cache.clear();
        }
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        Object withContext = JobKt.withContext(DefaultIoScheduler.INSTANCE, new WaveformAnalyzer$clearCache$3(2, null), suspendLambda);
        return withContext == CoroutineSingletons.COROUTINE_SUSPENDED ? withContext : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0100 A[Catch: all -> 0x0034, TRY_ENTER, TryCatch #3 {all -> 0x0034, blocks: (B:12:0x002f, B:13:0x00ef, B:25:0x0100, B:26:0x0102, B:29:0x0108, B:40:0x0115, B:41:0x0116, B:28:0x0103), top: B:11:0x002f, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object waveform(String str, File file, double d, Double d2, int i, boolean z, double d3, ContinuationImpl continuationImpl) {
        WaveformAnalyzer$waveform$1 waveformAnalyzer$waveform$1;
        int i2;
        WaveformData waveformData;
        File file2;
        double d4;
        int i3;
        double d5;
        Double d6;
        String str2;
        boolean z2;
        Object obj;
        WaveformData waveformData2;
        boolean add;
        String str3;
        WaveformData waveformData3;
        if (continuationImpl instanceof WaveformAnalyzer$waveform$1) {
            waveformAnalyzer$waveform$1 = (WaveformAnalyzer$waveform$1) continuationImpl;
            int i4 = waveformAnalyzer$waveform$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                waveformAnalyzer$waveform$1.label = i4 - Integer.MIN_VALUE;
                Object obj2 = waveformAnalyzer$waveform$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i2 = waveformAnalyzer$waveform$1.label;
                if (i2 != 0) {
                    ResultKt.throwOnFailure(obj2);
                    synchronized (lock) {
                        waveformData = (WaveformData) cache.get(str);
                    }
                    if (waveformData != null) {
                        return waveformData;
                    }
                    DefaultScheduler defaultScheduler = Dispatchers.Default;
                    DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
                    WaveformAnalyzer$waveform$cacheFile$1 waveformAnalyzer$waveform$cacheFile$1 = new WaveformAnalyzer$waveform$cacheFile$1(str, null);
                    waveformAnalyzer$waveform$1.L$0 = str;
                    file2 = file;
                    waveformAnalyzer$waveform$1.L$1 = file2;
                    waveformAnalyzer$waveform$1.L$2 = d2;
                    d4 = d;
                    waveformAnalyzer$waveform$1.D$0 = d4;
                    i3 = i;
                    waveformAnalyzer$waveform$1.I$0 = i3;
                    waveformAnalyzer$waveform$1.Z$0 = z;
                    d5 = d3;
                    waveformAnalyzer$waveform$1.D$1 = d5;
                    waveformAnalyzer$waveform$1.label = 1;
                    obj2 = JobKt.withContext(defaultIoScheduler, waveformAnalyzer$waveform$cacheFile$1, waveformAnalyzer$waveform$1);
                    if (obj2 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    d6 = d2;
                    str2 = str;
                    z2 = z;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str3 = waveformAnalyzer$waveform$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj2);
                            waveformData3 = (WaveformData) obj2;
                            if (waveformData3 != null) {
                                synchronized (lock) {
                                    inFlight.remove(str3);
                                }
                                return null;
                            }
                            Object obj3 = lock;
                            synchronized (obj3) {
                                cache.put(str3, waveformData3);
                            }
                            synchronized (obj3) {
                                inFlight.remove(str3);
                            }
                            return waveformData3;
                        } catch (Throwable th) {
                            th = th;
                            synchronized (lock) {
                                inFlight.remove(str3);
                            }
                            throw th;
                        }
                    }
                    double d7 = waveformAnalyzer$waveform$1.D$1;
                    z2 = waveformAnalyzer$waveform$1.Z$0;
                    int i5 = waveformAnalyzer$waveform$1.I$0;
                    d4 = waveformAnalyzer$waveform$1.D$0;
                    d6 = waveformAnalyzer$waveform$1.L$2;
                    File file3 = waveformAnalyzer$waveform$1.L$1;
                    str2 = waveformAnalyzer$waveform$1.L$0;
                    ResultKt.throwOnFailure(obj2);
                    d5 = d7;
                    file2 = file3;
                    i3 = i5;
                }
                File file4 = (File) obj2;
                obj = lock;
                synchronized (obj) {
                    waveformData2 = (WaveformData) cache.get(str2);
                }
                if (waveformData2 != null) {
                    return waveformData2;
                }
                if (!z2) {
                    return null;
                }
                synchronized (obj) {
                    add = inFlight.add(str2);
                }
                if (!add) {
                    return null;
                }
                try {
                    CoroutineContext coroutineContext = waveformAnalyzer$waveform$1._context;
                    Intrinsics.checkNotNull(coroutineContext);
                    Job job = (Job) coroutineContext.get(Job.Key.$$INSTANCE);
                    ExecutorCoroutineDispatcherImpl executorCoroutineDispatcherImpl = AnalysisThread.dispatcher;
                    WaveformAnalyzer$waveform$result$1 waveformAnalyzer$waveform$result$1 = new WaveformAnalyzer$waveform$result$1(file2, d4, d6, i3, d5, job, file4, null);
                    waveformAnalyzer$waveform$1.L$0 = str2;
                    waveformAnalyzer$waveform$1.L$1 = null;
                    waveformAnalyzer$waveform$1.L$2 = null;
                    waveformAnalyzer$waveform$1.label = 2;
                    obj2 = JobKt.withContext(executorCoroutineDispatcherImpl, waveformAnalyzer$waveform$result$1, waveformAnalyzer$waveform$1);
                    if (obj2 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    str3 = str2;
                    waveformData3 = (WaveformData) obj2;
                    if (waveformData3 != null) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    str3 = str2;
                    synchronized (lock) {
                    }
                }
            }
        }
        waveformAnalyzer$waveform$1 = new WaveformAnalyzer$waveform$1(this, continuationImpl);
        Object obj22 = waveformAnalyzer$waveform$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i2 = waveformAnalyzer$waveform$1.label;
        if (i2 != 0) {
        }
        File file42 = (File) obj22;
        obj = lock;
        synchronized (obj) {
        }
    }
}
