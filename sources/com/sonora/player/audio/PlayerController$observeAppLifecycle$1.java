package com.sonora.player.audio;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.sonora.player.library.MediaLibrary$$ExternalSyntheticLambda5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PlayerController$observeAppLifecycle$1 implements Application.ActivityLifecycleCallbacks {
    public final MediaLibrary$$ExternalSyntheticLambda5 leave;
    public int started;
    public final /* synthetic */ PlayerController this$0;

    public PlayerController$observeAppLifecycle$1(PlayerController playerController) {
        this.this$0 = playerController;
        this.leave = new MediaLibrary$$ExternalSyntheticLambda5(this, 26, playerController);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.started++;
        PlayerController playerController = this.this$0;
        playerController.handler.removeCallbacks(this.leave);
        if (playerController.isForeground) {
            return;
        }
        PlayerController.access$setForeground(playerController, true);
        playerController.tryPendingRestore();
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = AudioSessionManager.currentRouteName$delegate;
        AudioSessionManager.refreshRoute();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        int max = Math.max(0, this.started - 1);
        this.started = max;
        if (max == 0) {
            this.this$0.handler.postDelayed(this.leave, 700L);
        }
    }
}
