package com.google.android.gms.common.api.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.PowerManager;
import androidx.lifecycle.LiveData$1;
import coil.memory.RealStrongMemoryCache;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.settings.AppSettings;

/* loaded from: classes.dex */
public final class zabx extends BroadcastReceiver {
    public final /* synthetic */ int $r8$classId = 0;
    public Object zaa;
    public final Object zab;

    public zabx(RealStrongMemoryCache realStrongMemoryCache) {
        this.zab = realStrongMemoryCache;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Uri data = intent.getData();
                if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
                    ((LiveData$1) ((RealStrongMemoryCache) this.zab).cache).getClass();
                    throw null;
                }
                return;
            default:
                boolean z = false;
                PowerManager powerManager = (PowerManager) this.zab;
                if (powerManager != null && powerManager.isPowerSaveMode()) {
                    z = true;
                }
                ((AppSettings) this.zaa).systemLowPowerMode$delegate.setValue(Boolean.valueOf(z));
                return;
        }
    }

    public zabx(AppSettings appSettings, PowerManager powerManager) {
        this.zaa = appSettings;
        this.zab = powerManager;
    }
}
