package com.sonora.player.ui.common;

import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final /* synthetic */ class DialogsKt$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ AlertButton f$0;
    public final /* synthetic */ Function1 f$1;

    public /* synthetic */ DialogsKt$$ExternalSyntheticLambda1(AlertButton alertButton, Function1 function1) {
        this.$r8$classId = 0;
        this.f$0 = alertButton;
        this.f$1 = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                AlertButton alertButton = this.f$0;
                if (alertButton != null) {
                    this.f$1.invoke(alertButton);
                }
                break;
            case 1:
                this.f$1.invoke(this.f$0);
                break;
            default:
                this.f$1.invoke(this.f$0);
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ DialogsKt$$ExternalSyntheticLambda1(Function1 function1, AlertButton alertButton, int i) {
        this.$r8$classId = i;
        this.f$1 = function1;
        this.f$0 = alertButton;
    }
}
