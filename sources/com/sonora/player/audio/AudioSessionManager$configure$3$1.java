package com.sonora.player.audio;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.ParcelableSnapshotMutableState;

/* loaded from: classes.dex */
public final class AudioSessionManager$configure$3$1 extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = AudioSessionManager.currentRouteName$delegate;
        AudioSessionManager.refreshCarConnection();
    }
}
