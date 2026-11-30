package com.sonora.player.ui.common;

import androidx.compose.runtime.ComposerImpl;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationKt;

/* loaded from: classes.dex */
public final class ListsKt$ChoiceDialog$2 implements Function2 {
    public final /* synthetic */ Function0 $onDismissRequest;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ListsKt$ChoiceDialog$2(Function0 function0, int i) {
        this.$r8$classId = i;
        this.$onDismissRequest = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ComposerImpl composerImpl = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    DurationKt.m738ToolbarTextButtonV9fs2A("Cancel", this.$onDismissRequest, null, false, false, 0L, composerImpl, 6, 60);
                }
                break;
            case 1:
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    DurationKt.m738ToolbarTextButtonV9fs2A("Close", this.$onDismissRequest, null, false, false, 0L, composerImpl2, 6, 60);
                }
                break;
            case 2:
                ComposerImpl composerImpl3 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    DurationKt.m738ToolbarTextButtonV9fs2A("Cancel", this.$onDismissRequest, null, true, false, 0L, composerImpl3, 3078, 52);
                }
                break;
            case 3:
                ComposerImpl composerImpl4 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl4.getSkipping()) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    Collections.NowPlayingView(this.$onDismissRequest, composerImpl4, 0);
                }
                break;
            case 4:
                ComposerImpl composerImpl5 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl5.getSkipping()) {
                    composerImpl5.skipToGroupEnd();
                } else {
                    DurationKt.m738ToolbarTextButtonV9fs2A("Reset", this.$onDismissRequest, null, false, false, 0L, composerImpl5, 6, 60);
                }
                break;
            default:
                ComposerImpl composerImpl6 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl6.getSkipping()) {
                    composerImpl6.skipToGroupEnd();
                } else {
                    DurationKt.m738ToolbarTextButtonV9fs2A("Done", this.$onDismissRequest, null, true, false, 0L, composerImpl6, 3078, 52);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
