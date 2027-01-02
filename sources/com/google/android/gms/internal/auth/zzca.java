package com.google.android.gms.internal.auth;

import android.database.ContentObserver;
import android.os.Handler;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public final class zzca extends ContentObserver {
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zzca(Handler handler, int i) {
        super(handler);
        this.$r8$classId = i;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                zzcb.zzl.set(true);
                break;
            default:
                zzcv.zzi.incrementAndGet();
                break;
        }
    }
}
