package com.sonora.player;

import androidx.compose.animation.core.Transition$animateTo$1$1$invoke$$inlined$onDispose$1;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.core.AppIcon;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final /* synthetic */ class MainActivity$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ boolean f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ MainActivity$$ExternalSyntheticLambda0(int i, Object obj, boolean z) {
        this.$r8$classId = i;
        this.f$0 = z;
        this.f$1 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object obj2 = this.f$1;
        boolean z = this.f$0;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                DisposableEffectScope DisposableEffect = (DisposableEffectScope) obj;
                int i = MainActivity.$r8$clinit;
                Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
                MainActivity mainActivity = (MainActivity) obj2;
                if (z) {
                    mainActivity.getWindow().addFlags(128);
                } else {
                    mainActivity.getWindow().clearFlags(128);
                }
                return new Transition$animateTo$1$1$invoke$$inlined$onDispose$1(1);
            default:
                SemanticsConfiguration clearAndSetSemantics = (SemanticsConfiguration) obj;
                Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
                SemanticsPropertiesKt.m506setRolekuIjeqM(clearAndSetSemantics, 0);
                AppIcon appIcon = (AppIcon) obj2;
                SemanticsPropertiesKt.setContentDescription(clearAndSetSemantics, z ? ErrorCode$EnumUnboxingLocalUtility.m$1(appIcon.name, ", selected") : appIcon.name);
                return Unit.INSTANCE;
        }
    }
}
