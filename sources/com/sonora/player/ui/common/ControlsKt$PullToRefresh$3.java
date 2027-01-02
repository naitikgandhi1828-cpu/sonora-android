package com.sonora.player.ui.common;

import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.pulltorefresh.PullToRefreshDefaults;
import androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.font.FontWeight;
import coil.ImageLoaders;
import coil.util.Contexts;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.settings.EQPreset;
import com.sonora.player.ui.browse.RootViewKt;
import com.sonora.player.ui.browse.RootViewKt$RootView$6$1$2$1$1$1$1;
import com.sonora.player.ui.nav.Navigator;
import com.sonora.player.ui.nav.NavigatorKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationKt;

/* loaded from: classes.dex */
public final class ControlsKt$PullToRefresh$3 implements Function3 {
    public final /* synthetic */ boolean $isRefreshing;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $state;
    public final /* synthetic */ Object $theme;

    public /* synthetic */ ControlsKt$PullToRefresh$3(int i, Object obj, Object obj2, boolean z) {
        this.$r8$classId = i;
        this.$state = obj;
        this.$isRefreshing = z;
        this.$theme = obj2;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        boolean z = this.$isRefreshing;
        Unit unit = Unit.INSTANCE;
        Object obj4 = this.$theme;
        int i = 0;
        Object obj5 = this.$state;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                BoxScope PullToRefreshBox = (BoxScope) obj;
                ComposerImpl composerImpl = (ComposerImpl) obj2;
                int intValue = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(PullToRefreshBox, "$this$PullToRefreshBox");
                if ((intValue & 6) == 0) {
                    intValue |= composerImpl.changed(PullToRefreshBox) ? 4 : 2;
                }
                if ((intValue & 19) != 18 || !composerImpl.getSkipping()) {
                    Theme theme = (Theme) obj4;
                    PullToRefreshDefaults.INSTANCE.m233Indicator2poqoh4((PullToRefreshStateImpl) obj5, this.$isRefreshing, PullToRefreshBox.align(companion, Alignment.Companion.TopCenter), theme.surfaceElevated, theme.accent, 0.0f, composerImpl, 0, 32);
                    break;
                } else {
                    composerImpl.skipToGroupEnd();
                    break;
                }
            case 1:
                int intValue2 = ((Number) obj).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                int intValue3 = ((Number) obj3).intValue();
                if ((intValue3 & 6) == 0) {
                    intValue3 |= composerImpl2.changed(intValue2) ? 4 : 2;
                }
                if ((intValue3 & 19) != 18 || !composerImpl2.getSkipping()) {
                    Navigator navigator = (Navigator) ((List) obj5).get(intValue2);
                    List list = RootViewKt.tabs;
                    NavigatorKt.NavigatorHost(navigator, null, intValue2 == ((ParcelableSnapshotMutableIntState) obj4).getIntValue() && !z, ThreadMap_jvmKt.rememberComposableLambda(-979984785, new RootViewKt$RootView$6$1$2$1$1$1$1(intValue2, i), composerImpl2), composerImpl2, 3072, 2);
                    break;
                } else {
                    composerImpl2.skipToGroupEnd();
                    break;
                }
                break;
            case 2:
                RowScope ThemedScaffold = (RowScope) obj;
                ComposerImpl composerImpl3 = (ComposerImpl) obj2;
                int intValue4 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedScaffold, "$this$ThemedScaffold");
                if ((intValue4 & 17) != 16 || !composerImpl3.getSkipping()) {
                    if (!z) {
                        composerImpl3.startReplaceGroup(702683783);
                        DurationKt.m738ToolbarTextButtonV9fs2A("Reset", (Function0) obj4, null, false, false, 0L, composerImpl3, 6, 60);
                        composerImpl3.end(false);
                        break;
                    } else {
                        composerImpl3.startReplaceGroup(702681397);
                        DurationKt.m738ToolbarTextButtonV9fs2A("Done", (Function0) obj5, null, true, false, 0L, composerImpl3, 3078, 52);
                        composerImpl3.end(false);
                        break;
                    }
                } else {
                    composerImpl3.skipToGroupEnd();
                    break;
                }
                break;
            default:
                BoxScope PressableBox = (BoxScope) obj;
                ComposerImpl composerImpl4 = (ComposerImpl) obj2;
                int intValue5 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(PressableBox, "$this$PressableBox");
                if ((intValue5 & 17) != 16 || !composerImpl4.getSkipping()) {
                    Theme theme2 = (Theme) obj4;
                    TextKt.m227Text4IGK_g(((EQPreset) obj5).name, OffsetKt.m91paddingVpY3zN4(companion, 4, 9), z ? Contexts.m665getContentOnTop8_81llA(theme2.accent) : theme2.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(Double.valueOf(12.5d), z ? FontWeight.SemiBold : FontWeight.Normal, false, composerImpl4, 4), composerImpl4, 48, 3120, 55288);
                    break;
                } else {
                    composerImpl4.skipToGroupEnd();
                    break;
                }
                break;
        }
        return unit;
    }

    public ControlsKt$PullToRefresh$3(Function0 function0, Function0 function02, boolean z) {
        this.$r8$classId = 2;
        this.$isRefreshing = z;
        this.$state = function0;
        this.$theme = function02;
    }
}
