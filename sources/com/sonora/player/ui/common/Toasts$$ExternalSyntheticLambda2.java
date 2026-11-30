package com.sonora.player.ui.common;

import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class Toasts$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Function0 f$0;

    public /* synthetic */ Toasts$$ExternalSyntheticLambda2(Function0 function0, int i) {
        this.$r8$classId = i;
        this.f$0 = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.f$0.invoke();
                break;
            case 1:
                this.f$0.invoke();
                break;
            default:
                this.f$0.invoke();
                break;
        }
    }
}
