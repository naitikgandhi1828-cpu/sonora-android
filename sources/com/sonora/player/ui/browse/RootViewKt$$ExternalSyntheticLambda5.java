package com.sonora.player.ui.browse;

import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class RootViewKt$$ExternalSyntheticLambda5 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ PlayerTransition f$0;

    public /* synthetic */ RootViewKt$$ExternalSyntheticLambda5(PlayerTransition playerTransition, int i) {
        this.$r8$classId = i;
        this.f$0 = playerTransition;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                PlayerTransition playerTransition = this.f$0;
                if (playerTransition.isShown()) {
                    playerTransition.isShown$delegate.setValue(Boolean.FALSE);
                    playerTransition.start(0.0f);
                }
                return Unit.INSTANCE;
            case 1:
                PlayerTransition playerTransition2 = this.f$0;
                if (!playerTransition2.isShown()) {
                    Boolean bool = Boolean.TRUE;
                    playerTransition2.isShown$delegate.setValue(bool);
                    playerTransition2.isPresent$delegate.setValue(bool);
                    playerTransition2.start(1.0f);
                }
                return Unit.INSTANCE;
            default:
                return Boolean.valueOf(this.f$0.isShown());
        }
    }
}
