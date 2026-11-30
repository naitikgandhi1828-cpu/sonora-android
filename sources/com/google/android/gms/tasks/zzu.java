package com.google.android.gms.tasks;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.internal.base.zau;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class zzu implements Executor {
    public final /* synthetic */ int $r8$classId = 0;
    public final Handler zza;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((zau) this.zza).post(runnable);
                break;
            default:
                ((zau) this.zza).post(runnable);
                break;
        }
    }

    public zzu() {
        zau zauVar = new zau(Looper.getMainLooper());
        Looper.getMainLooper();
        this.zza = zauVar;
    }
}
