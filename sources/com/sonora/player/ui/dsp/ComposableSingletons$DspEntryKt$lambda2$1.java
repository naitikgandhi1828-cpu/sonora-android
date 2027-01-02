package com.sonora.player.ui.dsp;

import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.nav.Navigator;
import com.sonora.player.ui.nav.NavigatorKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.sonora.player.ui.dsp.ComposableSingletons$DspEntryKt$lambda-2$1, reason: invalid class name */
/* loaded from: classes.dex */
public final class ComposableSingletons$DspEntryKt$lambda2$1 implements Function3 {
    public static final ComposableSingletons$DspEntryKt$lambda2$1 INSTANCE = new ComposableSingletons$DspEntryKt$lambda2$1(0);
    public static final ComposableSingletons$DspEntryKt$lambda2$1 INSTANCE$1 = new ComposableSingletons$DspEntryKt$lambda2$1(1);
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ComposableSingletons$DspEntryKt$lambda2$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ColumnScopeInstance ThemedSheet = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl = (ComposerImpl) obj2;
                int intValue = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedSheet, "$this$ThemedSheet");
                if ((intValue & 17) == 16 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    composerImpl.startReplaceGroup(-882466249);
                    Object rememberedValue = composerImpl.rememberedValue();
                    if (rememberedValue == Composer$Companion.Empty) {
                        rememberedValue = new Navigator();
                        composerImpl.updateRememberedValue(rememberedValue);
                    }
                    composerImpl.end(false);
                    NavigatorKt.NavigatorHost((Navigator) rememberedValue, null, false, ComposableSingletons$DspEntryKt.f38lambda1, composerImpl, 3072, 6);
                }
                break;
            default:
                ColumnScopeInstance ThemedSheet2 = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                int intValue2 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedSheet2, "$this$ThemedSheet");
                if ((intValue2 & 17) == 16 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    DSPHomeViewKt.SleepTimerView(null, composerImpl2, 0);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
