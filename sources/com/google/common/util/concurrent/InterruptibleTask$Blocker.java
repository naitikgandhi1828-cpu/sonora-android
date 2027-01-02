package com.google.common.util.concurrent;

import com.google.common.util.concurrent.TrustedListenableFutureTask;
import java.util.concurrent.locks.AbstractOwnableSynchronizer;

/* loaded from: classes.dex */
public final class InterruptibleTask$Blocker extends AbstractOwnableSynchronizer implements Runnable {
    public final TrustedListenableFutureTask.TrustedFutureInterruptibleTask task;

    public InterruptibleTask$Blocker(TrustedListenableFutureTask.TrustedFutureInterruptibleTask trustedFutureInterruptibleTask) {
        this.task = trustedFutureInterruptibleTask;
    }

    @Override // java.lang.Runnable
    public final void run() {
    }

    public final String toString() {
        return this.task.toString();
    }
}
