package com.sonora.player.ui.player;

import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final /* synthetic */ class PullToDismiss$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ PullToDismiss f$0;

    public /* synthetic */ PullToDismiss$$ExternalSyntheticLambda0(PullToDismiss pullToDismiss, int i) {
        this.$r8$classId = i;
        this.f$0 = pullToDismiss;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        float floatValue = ((Float) obj).floatValue();
        ((Float) obj2).getClass();
        switch (i) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.f$0.offset$delegate.setFloatValue(floatValue);
                break;
            case 1:
                this.f$0.offset$delegate.setFloatValue(floatValue);
                break;
            default:
                this.f$0.offset$delegate.setFloatValue(floatValue);
                break;
        }
        return Unit.INSTANCE;
    }
}
