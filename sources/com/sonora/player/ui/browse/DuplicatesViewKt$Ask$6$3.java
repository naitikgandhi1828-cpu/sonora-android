package com.sonora.player.ui.browse;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemScopeImpl;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.text.font.FontWeight;
import coil.ImageLoaders;
import coil.size.Dimension;
import coil.util.Contexts;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.common.Theme;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationKt;

/* loaded from: classes.dex */
public final class DuplicatesViewKt$Ask$6$3 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Theme $theme;

    public /* synthetic */ DuplicatesViewKt$Ask$6$3(Theme theme, int i) {
        this.$r8$classId = i;
        this.$theme = theme;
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
                    TextKt.m227Text4IGK_g("Decide Later", OffsetKt.m91paddingVpY3zN4(Modifier.Companion.$$INSTANCE, 12, 8), this.$theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(15, null, false, composerImpl, 6), composerImpl, 54, 0, 65528);
                }
                break;
            case 1:
                BoxScope PlainButton2 = (BoxScope) obj;
                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                int intValue2 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(PlainButton2, "$this$PlainButton");
                if ((intValue2 & 17) == 16 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    Dimension.m657SFIcon_UE9MAk("play.circle.fill", null, 34, this.$theme.accent, "Listen", composerImpl2, 24966, 2);
                }
                break;
            case 2:
                BoxScope PlainButton3 = (BoxScope) obj;
                ComposerImpl composerImpl3 = (ComposerImpl) obj2;
                int intValue3 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(PlainButton3, "$this$PlainButton");
                if ((intValue3 & 17) == 16 && composerImpl3.getSkipping()) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    TextKt.m227Text4IGK_g("Stop", OffsetKt.m91paddingVpY3zN4(Modifier.Companion.$$INSTANCE, 8, 6), this.$theme.accent, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(12, null, false, composerImpl3, 6), composerImpl3, 54, 0, 65528);
                }
                break;
            case 3:
                BoxScope PlainButton4 = (BoxScope) obj;
                ComposerImpl composerImpl4 = (ComposerImpl) obj2;
                int intValue4 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(PlainButton4, "$this$PlainButton");
                if ((intValue4 & 17) == 16 && composerImpl4.getSkipping()) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    TextKt.m227Text4IGK_g("Stop", OffsetKt.m91paddingVpY3zN4(Modifier.Companion.$$INSTANCE, 8, 4), this.$theme.accent, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(13, FontWeight.Medium, false, composerImpl4, 4), composerImpl4, 54, 0, 65528);
                }
                break;
            case 4:
                BoxScope PlainButton5 = (BoxScope) obj;
                ComposerImpl composerImpl5 = (ComposerImpl) obj2;
                int intValue5 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(PlainButton5, "$this$PlainButton");
                if ((intValue5 & 17) == 16 && composerImpl5.getSkipping()) {
                    composerImpl5.skipToGroupEnd();
                } else {
                    Dimension.m657SFIcon_UE9MAk("xmark", null, 16, this.$theme.textSecondary, "Dismiss", composerImpl5, 24966, 2);
                }
                break;
            case OffsetKt.Right /* 5 */:
                BoxScope PlainButton6 = (BoxScope) obj;
                ComposerImpl composerImpl6 = (ComposerImpl) obj2;
                int intValue6 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(PlainButton6, "$this$PlainButton");
                if ((intValue6 & 17) == 16 && composerImpl6.getSkipping()) {
                    composerImpl6.skipToGroupEnd();
                } else {
                    TextKt.m227Text4IGK_g("Cancel Timer", OffsetKt.m92paddingVpY3zN4$default(Modifier.Companion.$$INSTANCE, 0.0f, 12, 1), Contexts.getDestructive(this.$theme), 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(15, FontWeight.SemiBold, false, composerImpl6, 4), composerImpl6, 54, 3072, 57336);
                }
                break;
            case OffsetKt.End /* 6 */:
                BoxScope PlainButton7 = (BoxScope) obj;
                ComposerImpl composerImpl7 = (ComposerImpl) obj2;
                int intValue7 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(PlainButton7, "$this$PlainButton");
                if ((intValue7 & 17) == 16 && composerImpl7.getSkipping()) {
                    composerImpl7.skipToGroupEnd();
                } else {
                    TextKt.m227Text4IGK_g("Start Timer", OffsetKt.m92paddingVpY3zN4$default(Modifier.Companion.$$INSTANCE, 0.0f, 12, 1), Contexts.m665getContentOnTop8_81llA(this.$theme.accent), 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(15, FontWeight.SemiBold, false, composerImpl7, 4), composerImpl7, 54, 3072, 57336);
                }
                break;
            case 7:
                BoxScope PlainButton8 = (BoxScope) obj;
                ComposerImpl composerImpl8 = (ComposerImpl) obj2;
                int intValue8 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(PlainButton8, "$this$PlainButton");
                if ((intValue8 & 17) == 16 && composerImpl8.getSkipping()) {
                    composerImpl8.skipToGroupEnd();
                } else {
                    TextKt.m227Text4IGK_g("Reset", OffsetKt.m91paddingVpY3zN4(Modifier.Companion.$$INSTANCE, 8, 6), this.$theme.accent, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(12, FontWeight.Medium, false, composerImpl8, 4), composerImpl8, 54, 0, 65528);
                }
                break;
            case 8:
                BoxScope PlainButton9 = (BoxScope) obj;
                ComposerImpl composerImpl9 = (ComposerImpl) obj2;
                int intValue9 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(PlainButton9, "$this$PlainButton");
                if ((intValue9 & 17) == 16 && composerImpl9.getSkipping()) {
                    composerImpl9.skipToGroupEnd();
                } else {
                    Dimension.m657SFIcon_UE9MAk("xmark.circle.fill", null, 22, this.$theme.textSecondary, "Close", composerImpl9, 24966, 2);
                }
                break;
            case OffsetKt.Start /* 9 */:
                BoxScope PlainButton10 = (BoxScope) obj;
                ComposerImpl composerImpl10 = (ComposerImpl) obj2;
                int intValue10 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(PlainButton10, "$this$PlainButton");
                if ((intValue10 & 17) == 16 && composerImpl10.getSkipping()) {
                    composerImpl10.skipToGroupEnd();
                } else {
                    float f = 6;
                    DurationKt.m729IconLabelWMdw5o4("Save", "plus.circle", OffsetKt.m91paddingVpY3zN4(Modifier.Companion.$$INSTANCE, f, f), 13, FontWeight.Medium, this.$theme.accent, 0L, composerImpl10, 28086, 64);
                }
                break;
            case OffsetKt.Left /* 10 */:
                BoxScope PlainButton11 = (BoxScope) obj;
                ComposerImpl composerImpl11 = (ComposerImpl) obj2;
                int intValue11 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(PlainButton11, "$this$PlainButton");
                if ((intValue11 & 17) == 16 && composerImpl11.getSkipping()) {
                    composerImpl11.skipToGroupEnd();
                } else {
                    float f2 = 6;
                    DurationKt.m729IconLabelWMdw5o4("Flat", "arrow.counterclockwise", OffsetKt.m91paddingVpY3zN4(Modifier.Companion.$$INSTANCE, f2, f2), 13, FontWeight.Medium, this.$theme.accent, 0L, composerImpl11, 28086, 64);
                }
                break;
            case 11:
                LazyGridItemScopeImpl item = (LazyGridItemScopeImpl) obj;
                ComposerImpl composerImpl12 = (ComposerImpl) obj2;
                int intValue12 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(item, "$this$item");
                if ((intValue12 & 17) == 16 && composerImpl12.getSkipping()) {
                    composerImpl12.skipToGroupEnd();
                } else {
                    Modifier m92paddingVpY3zN4$default = OffsetKt.m92paddingVpY3zN4$default(SizeKt.FillWholeMaxWidth, 0.0f, 20, 1);
                    MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                    int i = composerImpl12.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl12.currentCompositionLocalScope();
                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl12, m92paddingVpY3zN4$default);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl12.startReusableNode();
                    if (composerImpl12.inserting) {
                        composerImpl12.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl12.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl12, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl12, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl12.inserting || !Intrinsics.areEqual(composerImpl12.rememberedValue(), Integer.valueOf(i))) {
                        Scale$$ExternalSyntheticOutline0.m(i, composerImpl12, i, composeUiNode$Companion$SetModifier$1);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl12, materializeModifier, ComposeUiNode.Companion.SetModifier);
                    TextKt.m227Text4IGK_g("No covers found for this album.", null, this.$theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.getBody(composerImpl12), composerImpl12, 6, 0, 65530);
                    composerImpl12.end(true);
                }
                break;
            case 12:
                LazyGridItemScopeImpl item2 = (LazyGridItemScopeImpl) obj;
                ComposerImpl composerImpl13 = (ComposerImpl) obj2;
                int intValue13 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(item2, "$this$item");
                if ((intValue13 & 17) == 16 && composerImpl13.getSkipping()) {
                    composerImpl13.skipToGroupEnd();
                } else {
                    TextKt.m227Text4IGK_g("Only the album and artist names are sent. Covers from MusicBrainz come from the Cover Art Archive; some releases have none and show a blank tile.", null, this.$theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.getFootnote(composerImpl13), composerImpl13, 6, 0, 65530);
                }
                break;
            default:
                RowScope ThemedRow = (RowScope) obj;
                ComposerImpl composerImpl14 = (ComposerImpl) obj2;
                int intValue14 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedRow, "$this$ThemedRow");
                if ((intValue14 & 17) == 16 && composerImpl14.getSkipping()) {
                    composerImpl14.skipToGroupEnd();
                } else {
                    TextKt.m227Text4IGK_g("These songs are no longer in your library.", null, this.$theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(15, null, false, composerImpl14, 6), composerImpl14, 6, 0, 65530);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
