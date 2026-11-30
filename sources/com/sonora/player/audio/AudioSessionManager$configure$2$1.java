package com.sonora.player.audio;

import android.media.MediaRouter;
import androidx.compose.runtime.ParcelableSnapshotMutableState;

/* loaded from: classes.dex */
public final class AudioSessionManager$configure$2$1 extends MediaRouter.SimpleCallback {
    @Override // android.media.MediaRouter.SimpleCallback, android.media.MediaRouter.Callback
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = AudioSessionManager.currentRouteName$delegate;
        AudioSessionManager.refreshRoute();
    }

    @Override // android.media.MediaRouter.SimpleCallback, android.media.MediaRouter.Callback
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = AudioSessionManager.currentRouteName$delegate;
        AudioSessionManager.refreshRoute();
    }
}
