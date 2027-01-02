package com.sonora.player.ui.browse;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.text.font.FontWeight;
import coil.ImageLoaders;
import coil.size.Dimension;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.common.Theme;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class DuplicatesViewKt$DuplicateBanner$1 implements Function3 {
    public final /* synthetic */ int $count;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Theme $theme;

    public /* synthetic */ DuplicatesViewKt$DuplicateBanner$1(Theme theme, int i, int i2) {
        this.$r8$classId = i2;
        this.$theme = theme;
        this.$count = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long Color;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                BoxScope PlainButton = (BoxScope) obj;
                ComposerImpl composerImpl = (ComposerImpl) obj2;
                int intValue = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(PlainButton, "$this$PlainButton");
                if ((intValue & 17) == 16 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    float f = 12;
                    Modifier m90padding3ABfNKs = OffsetKt.m90padding3ABfNKs(SizeKt.FillWholeMaxWidth, f);
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
                    int i = composerImpl.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m90padding3ABfNKs);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
                    AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$12);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i))) {
                        Scale$$ExternalSyntheticOutline0.m(i, composerImpl, i, composeUiNode$Companion$SetModifier$13);
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetModifier;
                    AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, composeUiNode$Companion$SetModifier$14);
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    Theme theme = this.$theme;
                    Dimension.m657SFIcon_UE9MAk("square.on.square.dashed", null, 24, theme.accent, null, composerImpl, 390, 18);
                    OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(f));
                    Modifier weight = rowScopeInstance.weight(companion, 1.0f, true);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(2), Alignment.Companion.Start, composerImpl, 6);
                    int i2 = composerImpl.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
                    Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, weight);
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$12);
                    if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i2))) {
                        Scale$$ExternalSyntheticOutline0.m(i2, composerImpl, i2, composeUiNode$Companion$SetModifier$13);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, composeUiNode$Companion$SetModifier$14);
                    int i3 = this.$count;
                    TextKt.m227Text4IGK_g(i3 == 1 ? "1 song may be a duplicate" : ErrorCode$EnumUnboxingLocalUtility.m(" songs may be duplicates", i3), null, theme.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(14, FontWeight.SemiBold, false, composerImpl, 4), composerImpl, 0, 0, 65530);
                    TextKt.m227Text4IGK_g("Sonora is not sure. Tap to decide.", null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(12, null, false, composerImpl, 6), composerImpl, 6, 0, 65530);
                    composerImpl.end(true);
                    OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(6));
                    Color = ColorKt.Color(Color.m319getRedimpl(r0), Color.m318getGreenimpl(r0), Color.m316getBlueimpl(r0), 0.6f, Color.m317getColorSpaceimpl(theme.textSecondary));
                    Dimension.m657SFIcon_UE9MAk("chevron.right", null, 18, Color, null, composerImpl, 390, 18);
                    composerImpl.end(true);
                }
                break;
            default:
                RowScope ThemedRow = (RowScope) obj;
                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                int intValue2 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedRow, "$this$ThemedRow");
                if ((intValue2 & 6) == 0) {
                    intValue2 |= composerImpl2.changed(ThemedRow) ? 4 : 2;
                }
                if ((intValue2 & 19) == 18 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    Theme theme2 = this.$theme;
                    Dimension.m657SFIcon_UE9MAk("questionmark.circle", null, 22, theme2.accent, null, composerImpl2, 390, 18);
                    Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                    OffsetKt.Spacer(composerImpl2, SizeKt.m107width3ABfNKs(12));
                    int i4 = this.$count;
                    TextKt.m227Text4IGK_g("Review " + i4 + " possible duplicate" + (i4 == 1 ? "" : "s"), ThemedRow.weight(companion2, 1.0f, true), theme2.accent, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(15, FontWeight.SemiBold, false, composerImpl2, 4), composerImpl2, 0, 0, 65528);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
