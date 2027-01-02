package com.sonora.player.audio;

import androidx.media3.common.util.Util$$ExternalSyntheticLambda5;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.ExecutorCoroutineDispatcherImpl;

/* loaded from: classes.dex */
public abstract class AnalysisThread {
    public static final ExecutorCoroutineDispatcherImpl dispatcher = new ExecutorCoroutineDispatcherImpl(new ThreadPoolExecutor(0, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new Util$$ExternalSyntheticLambda5(1)));
}
