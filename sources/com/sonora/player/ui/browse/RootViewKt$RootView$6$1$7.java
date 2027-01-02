package com.sonora.player.ui.browse;

import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.FlowMeasurePolicy$maxMainAxisIntrinsicItemSize$1;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import coil.ImageLoaders;
import coil.util.Lifecycles;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.common.DialogsKt;
import com.sonora.player.ui.common.SonoraThemeKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationKt;

/* loaded from: classes.dex */
public final class RootViewKt$RootView$6$1$7 implements Function2 {
    public static final RootViewKt$RootView$6$1$7 INSTANCE = new RootViewKt$RootView$6$1$7(1);
    public static final RootViewKt$RootView$6$1$7 INSTANCE$1 = new RootViewKt$RootView$6$1$7(2);
    public static final RootViewKt$RootView$6$1$7 INSTANCE$2 = new RootViewKt$RootView$6$1$7(3);
    public static final RootViewKt$RootView$6$1$7 INSTANCE$3 = new RootViewKt$RootView$6$1$7(4);
    public static final RootViewKt$RootView$6$1$7 INSTANCE$4 = new RootViewKt$RootView$6$1$7(5);
    public static final RootViewKt$RootView$6$1$7 INSTANCE$5 = new RootViewKt$RootView$6$1$7(6);
    public static final RootViewKt$RootView$6$1$7 INSTANCE$6 = new RootViewKt$RootView$6$1$7(7);
    public static final RootViewKt$RootView$6$1$7 INSTANCE$7 = new RootViewKt$RootView$6$1$7(8);
    public static final RootViewKt$RootView$6$1$7 INSTANCE$8 = new RootViewKt$RootView$6$1$7(9);
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ RootViewKt$RootView$6$1$7(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ComposerImpl composerImpl = (ComposerImpl) obj;
                int intValue = ((Number) obj2).intValue();
                int i = 3;
                if ((intValue & 3) == 2 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    DialogsKt.ToastHost(OffsetKt.imePadding(Actual_jvmKt.composed(BoxScopeInstance.INSTANCE.align(Modifier.Companion.$$INSTANCE, Alignment.Companion.BottomCenter), new FlowMeasurePolicy$maxMainAxisIntrinsicItemSize$1(i, 4))), composerImpl, 0);
                }
                break;
            case 1:
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    ImageLoaders.RowSymbol("folder.fill", composerImpl2, 6);
                }
                break;
            case 2:
                ComposerImpl composerImpl3 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    DurationKt.m738ToolbarTextButtonV9fs2A("Close", (Function0) composerImpl3.consume(SonoraThemeKt.LocalDismiss), null, false, false, 0L, composerImpl3, 6, 60);
                }
                break;
            case 3:
                ComposerImpl composerImpl4 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl4.getSkipping()) {
                    composerImpl4.skipToGroupEnd();
                }
                break;
            case 4:
                ComposerImpl composerImpl5 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl5.getSkipping()) {
                    composerImpl5.skipToGroupEnd();
                } else {
                    Lifecycles.GoogleDriveView(0, composerImpl5);
                }
                break;
            case OffsetKt.Right /* 5 */:
                ComposerImpl composerImpl6 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl6.getSkipping()) {
                    composerImpl6.skipToGroupEnd();
                } else {
                    ImageLoaders.AlbumsView(0, composerImpl6);
                }
                break;
            case OffsetKt.End /* 6 */:
                ComposerImpl composerImpl7 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl7.getSkipping()) {
                    composerImpl7.skipToGroupEnd();
                } else {
                    ImageLoaders.ArtistsView(0, composerImpl7);
                }
                break;
            case 7:
                ComposerImpl composerImpl8 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl8.getSkipping()) {
                    composerImpl8.skipToGroupEnd();
                } else {
                    ImageLoaders.GenresView(0, composerImpl8);
                }
                break;
            case 8:
                ComposerImpl composerImpl9 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl9.getSkipping()) {
                    composerImpl9.skipToGroupEnd();
                } else {
                    DurationKt.DuplicateSettingsView(0, composerImpl9);
                }
                break;
            default:
                ComposerImpl composerImpl10 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl10.getSkipping()) {
                    composerImpl10.skipToGroupEnd();
                } else {
                    ImageLoaders.PlaylistsView(0, composerImpl10);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
