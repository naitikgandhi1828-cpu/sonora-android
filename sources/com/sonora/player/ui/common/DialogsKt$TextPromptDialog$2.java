package com.sonora.player.ui.common;

import androidx.compose.runtime.ComposerImpl;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationKt;

/* loaded from: classes.dex */
public final class DialogsKt$TextPromptDialog$2 implements Function2 {
    public final /* synthetic */ String $cancelLabel;
    public final /* synthetic */ Function0 $onDismissRequest;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ DialogsKt$TextPromptDialog$2(String str, Function0 function0, int i) {
        this.$r8$classId = i;
        this.$cancelLabel = str;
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
                    DurationKt.m738ToolbarTextButtonV9fs2A(this.$cancelLabel, this.$onDismissRequest, null, false, false, 0L, composerImpl, 0, 60);
                }
                break;
            default:
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    DurationKt.m738ToolbarTextButtonV9fs2A(this.$cancelLabel, this.$onDismissRequest, null, true, false, 0L, composerImpl2, 3072, 52);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
