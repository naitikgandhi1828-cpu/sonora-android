package com.sonora.player.ui.common;

import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.library.DuplicateAnswer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final /* synthetic */ class ControlsKt$$ExternalSyntheticLambda7 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Function1 f$0;

    public /* synthetic */ ControlsKt$$ExternalSyntheticLambda7(int i, Function1 function1) {
        this.$r8$classId = i;
        this.f$0 = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.f$0.invoke("");
                break;
            case 1:
                this.f$0.invoke(0);
                break;
            case 2:
                this.f$0.invoke(1);
                break;
            case 3:
                this.f$0.invoke(DuplicateAnswer.merge);
                break;
            default:
                this.f$0.invoke(DuplicateAnswer.separate);
                break;
        }
        return Unit.INSTANCE;
    }
}
