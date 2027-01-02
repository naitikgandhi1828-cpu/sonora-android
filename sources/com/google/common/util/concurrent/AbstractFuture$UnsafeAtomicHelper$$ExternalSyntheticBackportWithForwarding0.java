package com.google.common.util.concurrent;

import com.google.common.util.concurrent.AbstractFuture;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractFuture$UnsafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0 {
    public static /* synthetic */ boolean m(Unsafe unsafe, AbstractFuture abstractFuture, long j, AbstractFuture.Waiter waiter, AbstractFuture.Waiter waiter2) {
        while (!unsafe.compareAndSwapObject(abstractFuture, j, waiter, waiter2)) {
            if (unsafe.getObject(abstractFuture, j) != waiter) {
                return false;
            }
        }
        return true;
    }
}
