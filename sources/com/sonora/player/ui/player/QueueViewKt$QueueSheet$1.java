package com.sonora.player.ui.player;

import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import coil.ImageLoaders;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.common.ButtonRole;
import com.sonora.player.ui.common.ListsKt;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda4;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationKt;

/* loaded from: classes.dex */
public final class QueueViewKt$QueueSheet$1 implements Function2 {
    public final /* synthetic */ MutableState $editing$delegate;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ QueueViewKt$QueueSheet$1(MutableState mutableState, int i) {
        this.$r8$classId = i;
        this.$editing$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ComposerImpl composerImpl = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    MutableState mutableState = this.$editing$delegate;
                    String str = ((Boolean) mutableState.getValue()).booleanValue() ? "Done" : "Edit";
                    composerImpl.startReplaceGroup(1522648302);
                    Object rememberedValue = composerImpl.rememberedValue();
                    if (rememberedValue == Composer$Companion.Empty) {
                        rememberedValue = new TrackInfoViewKt$$ExternalSyntheticLambda2(mutableState, 4);
                        composerImpl.updateRememberedValue(rememberedValue);
                    }
                    composerImpl.end(false);
                    DurationKt.m738ToolbarTextButtonV9fs2A(str, (Function0) rememberedValue, null, false, false, 0L, composerImpl, 48, 60);
                }
                break;
            case 1:
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    ButtonRole buttonRole = ButtonRole.destructive;
                    composerImpl2.startReplaceGroup(1552898011);
                    Object rememberedValue2 = composerImpl2.rememberedValue();
                    if (rememberedValue2 == Composer$Companion.Empty) {
                        rememberedValue2 = new MenusKt$$ExternalSyntheticLambda4(this.$editing$delegate, 8);
                        composerImpl2.updateRememberedValue(rememberedValue2);
                    }
                    composerImpl2.end(false);
                    ListsKt.ButtonRow("Disconnect Google Drive", null, null, buttonRole, false, false, null, (Function0) rememberedValue2, composerImpl2, 12585990, 118);
                }
                break;
            default:
                ComposerImpl composerImpl3 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    composerImpl3.startReplaceGroup(-45427773);
                    Object rememberedValue3 = composerImpl3.rememberedValue();
                    if (rememberedValue3 == Composer$Companion.Empty) {
                        rememberedValue3 = new TrackInfoViewKt$$ExternalSyntheticLambda2(this.$editing$delegate, 11);
                        composerImpl3.updateRememberedValue(rememberedValue3);
                    }
                    composerImpl3.end(false);
                    ImageLoaders.StorageSection((Function0) rememberedValue3, composerImpl3, 6);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
