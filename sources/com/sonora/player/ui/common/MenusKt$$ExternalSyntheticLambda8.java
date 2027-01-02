package com.sonora.player.ui.common;

import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class MenusKt$$ExternalSyntheticLambda8 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Function0 f$0;

    public /* synthetic */ MenusKt$$ExternalSyntheticLambda8(Function0 function0, int i) {
        this.$r8$classId = i;
        this.f$0 = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Haptics.perform(1);
                this.f$0.invoke();
                break;
            case 1:
                this.f$0.invoke();
                break;
            case 2:
                Function0 function0 = this.f$0;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            case 3:
                Function0 function02 = this.f$0;
                if (function02 != null) {
                    function02.invoke();
                }
                break;
            case 4:
                this.f$0.invoke();
                break;
            default:
                this.f$0.invoke();
                break;
        }
        return Unit.INSTANCE;
    }
}
