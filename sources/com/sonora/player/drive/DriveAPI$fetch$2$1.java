package com.sonora.player.drive;

import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import okhttp3.internal.connection.RealCall;

/* loaded from: classes.dex */
public final class DriveAPI$fetch$2$1 implements Function1 {
    public final /* synthetic */ RealCall $call;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ DriveAPI$fetch$2$1(RealCall realCall, int i) {
        this.$r8$classId = i;
        this.$call = realCall;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.$call.cancel();
                break;
            case 1:
                this.$call.cancel();
                break;
            case 2:
                this.$call.cancel();
                break;
            default:
                this.$call.cancel();
                break;
        }
        return Unit.INSTANCE;
    }
}
