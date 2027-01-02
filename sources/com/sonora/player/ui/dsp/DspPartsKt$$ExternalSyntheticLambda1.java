package com.sonora.player.ui.dsp;

import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.common.Haptics;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final /* synthetic */ class DspPartsKt$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Function1 f$0;

    public /* synthetic */ DspPartsKt$$ExternalSyntheticLambda1(int i, Function1 function1) {
        this.$r8$classId = i;
        this.f$0 = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                Haptics.perform(4);
                this.f$0.invoke(bool);
                return Unit.INSTANCE;
            case 1:
                Boolean bool2 = (Boolean) obj;
                bool2.getClass();
                Haptics.perform(4);
                this.f$0.invoke(bool2);
                return Unit.INSTANCE;
            case 2:
                Boolean bool3 = (Boolean) obj;
                bool3.getClass();
                Haptics.perform(4);
                this.f$0.invoke(bool3);
                return Unit.INSTANCE;
            default:
                Float f = (Float) obj;
                f.floatValue();
                this.f$0.invoke(f);
                return Boolean.TRUE;
        }
    }
}
