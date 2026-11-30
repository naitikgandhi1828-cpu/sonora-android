package com.sonora.player.ui.common;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScopeImpl;
import androidx.compose.foundation.lazy.grid.LazyGridItemScopeImpl;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.library.AlbumGroup;
import com.sonora.player.library.Track;
import com.sonora.player.ui.nav.Navigator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.time.DurationKt;
import okhttp3.internal.http2.Http2Connection;

/* loaded from: classes.dex */
public final class ListsKt$sectionItems$$inlined$itemsIndexed$3 extends Lambda implements Function4 {
    public final /* synthetic */ Object $itemContent$inlined;
    public final /* synthetic */ List $items;
    public final /* synthetic */ Object $items$inlined;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ListsKt$sectionItems$$inlined$itemsIndexed$3(List list, Object obj, Object obj2, int i) {
        super(4);
        this.$r8$classId = i;
        this.$items = list;
        this.$items$inlined = obj;
        this.$itemContent$inlined = obj2;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        RoundedCornerShape m129RoundedCornerShape0680j_4;
        int i2;
        int i3;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj;
                int intValue = ((Number) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) obj3;
                int intValue2 = ((Number) obj4).intValue();
                if ((intValue2 & 6) == 0) {
                    i = (composerImpl.changed(lazyItemScopeImpl) ? 4 : 2) | intValue2;
                } else {
                    i = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i |= composerImpl.changed(intValue) ? 32 : 16;
                }
                if ((i & 147) == 146 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    Object obj5 = this.$items.get(intValue);
                    int i4 = i & 126;
                    composerImpl.startReplaceGroup(-43973260);
                    Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                    boolean z = intValue == 0;
                    boolean z2 = intValue == CollectionsKt__CollectionsKt.getLastIndex((List) this.$items$inlined);
                    if (z && z2) {
                        m129RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(12);
                    } else if (z) {
                        float f = 12;
                        m129RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m130RoundedCornerShapea9UjIt4$default(f, f, 0.0f, 0.0f, 12);
                    } else if (z2) {
                        float f2 = 12;
                        m129RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m130RoundedCornerShapea9UjIt4$default(0.0f, 0.0f, f2, f2, 3);
                    } else {
                        m129RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(0);
                    }
                    Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(ClipKt.clip(OffsetKt.m92paddingVpY3zN4$default(Modifier.Companion.$$INSTANCE, ListsKt.ListHorizontalInset, 0.0f, 2).then(SizeKt.FillWholeMaxWidth), m129RoundedCornerShape0680j_4), theme.surface, ColorKt.RectangleShape);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl, 0);
                    int i5 = composerImpl.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m34backgroundbw27NRU);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i5))) {
                        Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$1);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
                    ((ComposableLambdaImpl) this.$itemContent$inlined).invoke(Integer.valueOf(intValue), obj5, composerImpl, Integer.valueOf((i4 >> 3) & 14));
                    composerImpl.startReplaceGroup(-379678874);
                    if (!z2) {
                        DurationKt.m732ThemedDividerrAjV9yQ(null, 16, composerImpl, 48, 1);
                    }
                    composerImpl.end(false);
                    composerImpl.end(true);
                    composerImpl.end(false);
                }
                break;
            case 1:
                LazyGridItemScopeImpl lazyGridItemScopeImpl = (LazyGridItemScopeImpl) obj;
                int intValue3 = ((Number) obj2).intValue();
                ComposerImpl composerImpl2 = (ComposerImpl) obj3;
                int intValue4 = ((Number) obj4).intValue();
                if ((intValue4 & 6) == 0) {
                    i2 = (composerImpl2.changed(lazyGridItemScopeImpl) ? 4 : 2) | intValue4;
                } else {
                    i2 = intValue4;
                }
                if ((intValue4 & 48) == 0) {
                    i2 |= composerImpl2.changed(intValue3) ? 32 : 16;
                }
                if ((i2 & 147) == 146 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    AlbumGroup albumGroup = (AlbumGroup) this.$items.get(intValue3);
                    composerImpl2.startReplaceGroup(-1116061703);
                    composerImpl2.startReplaceGroup(518187054);
                    Navigator navigator = (Navigator) this.$items$inlined;
                    boolean changedInstance = composerImpl2.changedInstance(navigator) | composerImpl2.changedInstance(albumGroup);
                    Object rememberedValue = composerImpl2.rememberedValue();
                    if (changedInstance || rememberedValue == Composer$Companion.Empty) {
                        rememberedValue = new Http2Connection.ReaderRunnable(navigator, 1, albumGroup);
                        composerImpl2.updateRememberedValue(rememberedValue);
                    }
                    composerImpl2.end(false);
                    DurationKt.PlainButton((Function0) rememberedValue, SizeKt.FillWholeMaxWidth, false, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(10), ThreadMap_jvmKt.rememberComposableLambda(-825787634, new ListsKt$ThemedRow$1(albumGroup, 2, (Theme) this.$itemContent$inlined), composerImpl2), composerImpl2, 24624, 4);
                    composerImpl2.end(false);
                }
                break;
            default:
                LazyItemScopeImpl lazyItemScopeImpl2 = (LazyItemScopeImpl) obj;
                int intValue5 = ((Number) obj2).intValue();
                ComposerImpl composerImpl3 = (ComposerImpl) obj3;
                int intValue6 = ((Number) obj4).intValue();
                if ((intValue6 & 6) == 0) {
                    i3 = (composerImpl3.changed(lazyItemScopeImpl2) ? 4 : 2) | intValue6;
                } else {
                    i3 = intValue6;
                }
                if ((intValue6 & 48) == 0) {
                    i3 |= composerImpl3.changed(intValue5) ? 32 : 16;
                }
                if ((i3 & 147) == 146 && composerImpl3.getSkipping()) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    Track track = (Track) this.$items.get(intValue5);
                    composerImpl3.startReplaceGroup(-1271172943);
                    composerImpl3.startReplaceGroup(928825669);
                    PlayerController playerController = (PlayerController) this.$items$inlined;
                    boolean changedInstance2 = composerImpl3.changedInstance(playerController) | composerImpl3.changed(track);
                    Object rememberedValue2 = composerImpl3.rememberedValue();
                    if (changedInstance2 || rememberedValue2 == Composer$Companion.Empty) {
                        rememberedValue2 = new Http2Connection.ReaderRunnable(playerController, 2, track);
                        composerImpl3.updateRememberedValue(rememberedValue2);
                    }
                    composerImpl3.end(false);
                    DurationKt.PlainButton((Function0) rememberedValue2, null, false, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(10), ThreadMap_jvmKt.rememberComposableLambda(-675015152, new ListsKt$ThemedRow$1(track, 4, (Theme) this.$itemContent$inlined), composerImpl3), composerImpl3, 24576, 6);
                    composerImpl3.end(false);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
