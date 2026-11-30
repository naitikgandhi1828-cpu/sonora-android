package com.sonora.player.ui.browse;

import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import coil.ImageLoaders;
import coil.size.Dimension;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.common.Theme;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LibraryHomeViewKt$NavRow$2$1$2 implements Function3 {
    public final /* synthetic */ String $link;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Theme $theme;

    public /* synthetic */ LibraryHomeViewKt$NavRow$2$1$2(int i, Theme theme, String str) {
        this.$r8$classId = i;
        this.$theme = theme;
        this.$link = str;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                BoxScope PlainButton = (BoxScope) obj;
                ComposerImpl composerImpl = (ComposerImpl) obj2;
                int intValue = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(PlainButton, "$this$PlainButton");
                if ((intValue & 17) == 16 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    TextStyle system = ImageLoaders.system(13, FontWeight.Medium, false, composerImpl, 4);
                    float f = 2;
                    TextKt.m227Text4IGK_g(this.$link, OffsetKt.m91paddingVpY3zN4(Modifier.Companion.$$INSTANCE, f, f), this.$theme.accent, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, system, composerImpl, 48, 3072, 57336);
                }
                break;
            default:
                BoxScope PlainButton2 = (BoxScope) obj;
                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                int intValue2 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(PlainButton2, "$this$PlainButton");
                if ((intValue2 & 17) == 16 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    Dimension.m657SFIcon_UE9MAk("square.on.square", null, 22, this.$theme.accent, "Copy " + this.$link, composerImpl2, 390, 2);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
