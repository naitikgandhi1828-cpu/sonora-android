package com.sonora.player.ui.common;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt$scroll$2;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.TextUnitKt;
import coil.ImageLoaders;
import coil.size.Dimension;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class ListsKt$ChoiceDialog$3 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ String $title;

    public /* synthetic */ ListsKt$ChoiceDialog$3(String str, int i) {
        this.$r8$classId = i;
        this.$title = str;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier composed;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ComposerImpl composerImpl = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    TextKt.m227Text4IGK_g(this.$title, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(18, FontWeight.SemiBold, false, composerImpl, 4), composerImpl, 0, 0, 65534);
                }
                break;
            case 1:
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    TextKt.m227Text4IGK_g(this.$title, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(18, FontWeight.SemiBold, false, composerImpl2, 4), composerImpl2, 0, 0, 65534);
                }
                break;
            case 2:
                ComposerImpl composerImpl3 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    TextKt.m227Text4IGK_g(this.$title, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(18, FontWeight.SemiBold, false, composerImpl3, 4), composerImpl3, 0, 0, 65534);
                }
                break;
            case 3:
                ComposerImpl composerImpl4 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl4.getSkipping()) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    TextKt.m227Text4IGK_g(this.$title, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(18, FontWeight.SemiBold, false, composerImpl4, 4), composerImpl4, 0, 0, 65534);
                }
                break;
            case 4:
                ComposerImpl composerImpl5 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl5.getSkipping()) {
                    composerImpl5.skipToGroupEnd();
                } else {
                    TextKt.m227Text4IGK_g(this.$title, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(18, FontWeight.SemiBold, false, composerImpl5, 4), composerImpl5, 0, 0, 65534);
                }
                break;
            case OffsetKt.Right /* 5 */:
                ComposerImpl composerImpl6 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl6.getSkipping()) {
                    composerImpl6.skipToGroupEnd();
                } else {
                    TextStyle system = ImageLoaders.system(14, null, false, composerImpl6, 6);
                    composed = Actual_jvmKt.composed(SizeKt.m99heightInVpY3zN4$default(Modifier.Companion.$$INSTANCE, 0.0f, 360, 1), new ScrollKt$scroll$2(ImageKt.rememberScrollState(composerImpl6), false, null, true, true));
                    TextKt.m227Text4IGK_g(this.$title, composed, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, system, composerImpl6, 0, 0, 65532);
                }
                break;
            case OffsetKt.End /* 6 */:
                ComposerImpl composerImpl7 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl7.getSkipping()) {
                    composerImpl7.skipToGroupEnd();
                } else {
                    Dimension.m657SFIcon_UE9MAk(this.$title, null, 20, 0L, null, composerImpl7, 384, 26);
                }
                break;
            case 7:
                ComposerImpl composerImpl8 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl8.getSkipping()) {
                    composerImpl8.skipToGroupEnd();
                } else {
                    Dimension.m657SFIcon_UE9MAk(this.$title, null, 20, 0L, null, composerImpl8, 384, 26);
                }
                break;
            default:
                ComposerImpl composerImpl9 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl9.getSkipping()) {
                    composerImpl9.skipToGroupEnd();
                } else {
                    TextKt.m227Text4IGK_g(this.$title, null, ((Theme) composerImpl9.consume(SonoraThemeKt.LocalTheme)).textPrimary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m530copyp1EtxEg$default(ImageLoaders.system(18, null, false, composerImpl9, 6), 0L, 0L, null, FontFamily.Serif, null, 0L, 0, TextUnitKt.getSp(28.5d), null, null, 16646111), composerImpl9, 0, 0, 65530);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
