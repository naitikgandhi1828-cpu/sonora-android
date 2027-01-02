package com.sonora.player.drive;

import android.app.PendingIntent;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableDeferredImpl;

/* loaded from: classes.dex */
public final class DriveConsentRequest {
    public final CompletableDeferredImpl answer;
    public boolean claimed;
    public final PendingIntent intent;
    public boolean leftScreen;

    public DriveConsentRequest(PendingIntent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        this.intent = intent;
        CompletableDeferredImpl completableDeferredImpl = new CompletableDeferredImpl(true);
        completableDeferredImpl.initParentJob(null);
        this.answer = completableDeferredImpl;
    }
}
