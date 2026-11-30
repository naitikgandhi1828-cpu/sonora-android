package com.sonora.player.ui.common;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScopeImpl;
import androidx.compose.foundation.lazy.grid.LazyGridItemScopeImpl;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Modifier;
import coil.ImageLoaders;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ListsKt$sectionItems$1 implements Function3 {
    public final /* synthetic */ String $header;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ListsKt$sectionItems$1(String str, int i) {
        this.$r8$classId = i;
        this.$header = str;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                LazyItemScopeImpl item = (LazyItemScopeImpl) obj;
                ComposerImpl composerImpl = (ComposerImpl) obj2;
                int intValue = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(item, "$this$item");
                if ((intValue & 17) == 16 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    ListsKt.SectionHeaderText(this.$header, OffsetKt.m92paddingVpY3zN4$default(Modifier.Companion.$$INSTANCE, ListsKt.ListHorizontalInset, 0.0f, 2), composerImpl, 48, 0);
                }
                break;
            case 1:
                LazyItemScopeImpl item2 = (LazyItemScopeImpl) obj;
                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                int intValue2 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(item2, "$this$item");
                if ((intValue2 & 17) == 16 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    composerImpl2.startReplaceGroup(-694133764);
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    String str = this.$header;
                    if (str != null) {
                        ListsKt.SectionFooterText(str, OffsetKt.m92paddingVpY3zN4$default(companion, ListsKt.ListHorizontalInset, 0.0f, 2), composerImpl2, 48, 0);
                    }
                    composerImpl2.end(false);
                    OffsetKt.Spacer(composerImpl2, SizeKt.m97height3ABfNKs(companion, 22));
                }
                break;
            case 2:
                RowScope ThemedRow = (RowScope) obj;
                ComposerImpl composerImpl3 = (ComposerImpl) obj2;
                int intValue3 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedRow, "$this$ThemedRow");
                if ((intValue3 & 17) == 16 && composerImpl3.getSkipping()) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    TextKt.m227Text4IGK_g(this.$header, null, ((Theme) composerImpl3.consume(SonoraThemeKt.LocalTheme)).textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(15, null, false, composerImpl3, 6), composerImpl3, 0, 0, 65530);
                }
                break;
            default:
                LazyGridItemScopeImpl item3 = (LazyGridItemScopeImpl) obj;
                ComposerImpl composerImpl4 = (ComposerImpl) obj2;
                int intValue4 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(item3, "$this$item");
                if ((intValue4 & 17) == 16 && composerImpl4.getSkipping()) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    CloseableKt.WarningLine(13, 48, composerImpl4, this.$header);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
