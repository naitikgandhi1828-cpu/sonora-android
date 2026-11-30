package com.sonora.player;

import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.browse.RootViewKt;
import com.sonora.player.ui.common.SonoraThemeKt;
import com.sonora.player.ui.common.ThemeManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MainActivity$onCreate$1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MainActivity this$0;

    public /* synthetic */ MainActivity$onCreate$1(MainActivity mainActivity, int i) {
        this.$r8$classId = i;
        this.this$0 = mainActivity;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Unit unit = Unit.INSTANCE;
        MainActivity mainActivity = this.this$0;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ComposerImpl composerImpl = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    ThemeManager themeManager = App.themes;
                    if (themeManager == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("themes");
                        throw null;
                    }
                    SonoraThemeKt.SonoraTheme(themeManager, false, ThreadMap_jvmKt.rememberComposableLambda(-164613934, new MainActivity$onCreate$1(mainActivity, 1), composerImpl), composerImpl, 384);
                }
                return unit;
            default:
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    int i = MainActivity.$r8$clinit;
                    mainActivity.KeepScreenAwake(0, composerImpl2);
                    Collections.AskForNotificationsOnce(0, composerImpl2);
                    RootViewKt.RootView(0, composerImpl2);
                }
                return unit;
        }
    }
}
