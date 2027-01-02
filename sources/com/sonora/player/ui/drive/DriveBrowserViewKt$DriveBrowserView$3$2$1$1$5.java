package com.sonora.player.ui.drive;

import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.drive.DriveFolderRef;
import com.sonora.player.drive.DriveItem;
import com.sonora.player.ui.browse.MergedGroup;
import com.sonora.player.ui.common.DialogsKt$$ExternalSyntheticLambda11;
import com.sonora.player.ui.common.ListsKt;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.nav.Navigator;
import com.sonora.player.ui.tags.LyricsViewKt$$ExternalSyntheticLambda1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationKt;

/* loaded from: classes.dex */
public final class DriveBrowserViewKt$DriveBrowserView$3$2$1$1$5 implements Function4 {
    public final /* synthetic */ Object $folder;
    public final /* synthetic */ Object $nav;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ DriveBrowserViewKt$DriveBrowserView$3$2$1$1$5(Object obj, int i, Object obj2) {
        this.$r8$classId = i;
        this.$nav = obj;
        this.$folder = obj2;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Number) obj).intValue();
                DriveItem item = (DriveItem) obj2;
                ComposerImpl composerImpl = (ComposerImpl) obj3;
                int intValue = ((Number) obj4).intValue();
                Intrinsics.checkNotNullParameter(item, "item");
                if ((intValue & 48) == 0) {
                    intValue |= composerImpl.changed(item) ? 32 : 16;
                }
                if ((intValue & 145) == 144 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    composerImpl.startReplaceGroup(1988079397);
                    Navigator navigator = (Navigator) this.$nav;
                    boolean changedInstance = composerImpl.changedInstance(navigator);
                    DriveFolderRef driveFolderRef = (DriveFolderRef) this.$folder;
                    boolean changedInstance2 = ((intValue & 112) == 32) | changedInstance | composerImpl.changedInstance(driveFolderRef);
                    Object rememberedValue = composerImpl.rememberedValue();
                    if (changedInstance2 || rememberedValue == Composer$Companion.Empty) {
                        rememberedValue = new LyricsViewKt$$ExternalSyntheticLambda1(navigator, driveFolderRef, item, 9);
                        composerImpl.updateRememberedValue(rememberedValue);
                    }
                    composerImpl.end(false);
                    ListsKt.m691NavigationRowCcamzx0(item.name, null, null, "folder.fill", null, 0L, false, null, (Function0) rememberedValue, composerImpl, 3072, 246);
                }
                break;
            default:
                ((Number) obj).intValue();
                MergedGroup group = (MergedGroup) obj2;
                ComposerImpl composerImpl2 = (ComposerImpl) obj3;
                ((Number) obj4).intValue();
                Intrinsics.checkNotNullParameter(group, "group");
                composerImpl2.startReplaceGroup(-2140919870);
                Object rememberedValue2 = composerImpl2.rememberedValue();
                NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
                if (rememberedValue2 == neverEqualPolicy) {
                    rememberedValue2 = new DialogsKt$$ExternalSyntheticLambda11((MutableState) this.$nav, 5);
                    composerImpl2.updateRememberedValue(rememberedValue2);
                }
                Function1 function1 = (Function1) rememberedValue2;
                composerImpl2.end(false);
                composerImpl2.startReplaceGroup(-2140917681);
                boolean changedInstance3 = composerImpl2.changedInstance(group);
                Object rememberedValue3 = composerImpl2.rememberedValue();
                if (changedInstance3 || rememberedValue3 == neverEqualPolicy) {
                    rememberedValue3 = new MenusKt$$ExternalSyntheticLambda0(group, 12, (MutableState) this.$folder);
                    composerImpl2.updateRememberedValue(rememberedValue3);
                }
                composerImpl2.end(false);
                DurationKt.MergedGroupRow(group.keeper, group.copyIds, function1, (Function0) rememberedValue3, composerImpl2, 384);
                break;
        }
        return Unit.INSTANCE;
    }
}
