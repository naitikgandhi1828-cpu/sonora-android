package com.sonora.player.ui.common;

import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.AspectRatioElement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxWithConstraintsScopeImpl;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScopeImpl;
import androidx.compose.foundation.lazy.grid.LazyGridItemScopeImpl;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import coil.ImageLoaders;
import coil.size.Dimension;
import coil.util.Collections;
import coil.util.Contexts;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.audio.QueueModel$$ExternalSyntheticLambda2;
import com.sonora.player.audio.SleepTimer;
import com.sonora.player.audio.SleepTimer$$ExternalSyntheticLambda1;
import com.sonora.player.library.AlbumGroup;
import com.sonora.player.library.FolderNode;
import com.sonora.player.library.Track;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.tags.online.DeezerLookup;
import com.sonora.player.tags.online.LookupSource;
import com.sonora.player.ui.browse.DuplicatesViewKt$Ask$6$3;
import com.sonora.player.ui.browse.PlayerTransition;
import com.sonora.player.ui.browse.PlayerTransitionKt$$ExternalSyntheticLambda1;
import com.sonora.player.ui.dsp.DSPHomeViewKt;
import com.sonora.player.ui.dsp.DSPHomeViewKt$SleepPresetGrid$1;
import com.sonora.player.ui.dsp.DSPHomeViewKt$TempoCard$1$5$$ExternalSyntheticLambda0;
import com.sonora.player.ui.settings.ThemePickerViewKt;
import com.sonora.player.ui.tags.CoverPickerModel;
import com.sonora.player.ui.tags.TagEditorModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.UIntArray;
import kotlin.Unit;
import kotlin.enums.EnumEntriesList;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class ListsKt$ThemedRow$1 implements Function3 {
    public final /* synthetic */ Object $content;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $verticalAlignment;

    public /* synthetic */ ListsKt$ThemedRow$1(Object obj, int i, Object obj2) {
        this.$r8$classId = i;
        this.$verticalAlignment = obj;
        this.$content = obj2;
    }

    private final Object invoke$com$sonora$player$ui$tags$AutoTagViewKt$AutoTagView$4$1$1$4$1(Object obj, Object obj2, Object obj3) {
        RowScope ThemedRow = (RowScope) obj;
        ComposerImpl composerImpl = (ComposerImpl) obj2;
        int intValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(ThemedRow, "$this$ThemedRow");
        if ((intValue & 17) == 16 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            DurationKt.m735ThemedSpinnerFNF3uiM(null, true, 0L, composerImpl, 48, 5);
            OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(10));
            ArrayList arrayList = (ArrayList) this.$verticalAlignment;
            TextKt.m227Text4IGK_g(Scale$$ExternalSyntheticOutline0.m("Searching ", arrayList.size() == 1 ? ((LookupSource) arrayList.get(0)).getDisplayName() : ErrorCode$EnumUnboxingLocalUtility.m(" catalogues", arrayList.size()), "…"), null, ((Theme) this.$content).textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(15, null, false, composerImpl, 6), composerImpl, 0, 0, 65530);
        }
        return Unit.INSTANCE;
    }

    private final Object invoke$com$sonora$player$ui$tags$CoverPickerViewKt$CoverPickerView$3$1$1$2(Object obj, Object obj2, Object obj3) {
        LazyGridItemScopeImpl item = (LazyGridItemScopeImpl) obj;
        ComposerImpl composerImpl = (ComposerImpl) obj2;
        int intValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((intValue & 17) == 16 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Modifier m92paddingVpY3zN4$default = OffsetKt.m92paddingVpY3zN4$default(SizeKt.FillWholeMaxWidth, 0.0f, 20, 1);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Center, Alignment.Companion.CenterVertically, composerImpl, 54);
            int i = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m92paddingVpY3zN4$default);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i))) {
                Scale$$ExternalSyntheticOutline0.m(i, composerImpl, i, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            DurationKt.m735ThemedSpinnerFNF3uiM(null, true, 0L, composerImpl, 48, 5);
            OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(10));
            ((CoverPickerModel) this.$verticalAlignment).getClass();
            LookupSource.Companion.getClass();
            int size = DeezerLookup.getEnabledSources().size();
            TextKt.m227Text4IGK_g("Searching " + size + " catalogue" + (size == 1 ? "" : "s") + "…", null, ((Theme) this.$content).textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.getBody(composerImpl), composerImpl, 0, 0, 65530);
            composerImpl.end(true);
        }
        return Unit.INSTANCE;
    }

    private final Object invoke$com$sonora$player$ui$tags$CoverPickerViewKt$CoverPickerView$3$1$1$8(Object obj, Object obj2, Object obj3) {
        LazyGridItemScopeImpl item = (LazyGridItemScopeImpl) obj;
        ComposerImpl composerImpl = (ComposerImpl) obj2;
        int intValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((intValue & 17) == 16 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
            Arrangement.SpacedAligned spacedAligned = new Arrangement.SpacedAligned(4);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(spacedAligned, Alignment.Companion.Start, composerImpl, 6);
            int i = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, companion);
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
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i))) {
                Scale$$ExternalSyntheticOutline0.m(i, composerImpl, i, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            composerImpl.startReplaceGroup(-885800005);
            EnumEntriesList enumEntriesList = LookupSource.$ENTRIES;
            enumEntriesList.getClass();
            UIntArray.Iterator iterator = new UIntArray.Iterator(4, enumEntriesList);
            while (iterator.hasNext()) {
                LookupSource lookupSource = (LookupSource) iterator.next();
                composerImpl.startReplaceGroup(-1689960820);
                String str = (String) ((Map) this.$verticalAlignment).get(lookupSource);
                if (str == null) {
                    composerImpl.end(false);
                } else {
                    ComposerImpl composerImpl2 = composerImpl;
                    TextKt.m227Text4IGK_g(ErrorCode$EnumUnboxingLocalUtility.m(lookupSource.getDisplayName(), " didn't answer: ", str), null, ((Theme) this.$content).textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.getFootnote(composerImpl), composerImpl2, 0, 0, 65530);
                    composerImpl2.end(false);
                    composerImpl = composerImpl2;
                    iterator = iterator;
                }
            }
            ComposerImpl composerImpl3 = composerImpl;
            composerImpl3.end(false);
            composerImpl3.end(true);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Modifier then;
        long Color;
        int i;
        int i2;
        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
        Object obj4 = Composer$Companion.Empty;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        int i3 = 6;
        Unit unit = Unit.INSTANCE;
        Object obj5 = this.$content;
        Object obj6 = this.$verticalAlignment;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                BoxScope PressableBox = (BoxScope) obj;
                ComposerImpl composerImpl = (ComposerImpl) obj2;
                int intValue = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(PressableBox, "$this$PressableBox");
                if ((intValue & 17) == 16 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(SizeKt.m99heightInVpY3zN4$default(SizeKt.FillWholeMaxWidth, 44, 0.0f, 2), 16, 10);
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, (BiasAlignment.Vertical) obj6, composerImpl, 0);
                    int i4 = composerImpl.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m91paddingVpY3zN4);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i4))) {
                        Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$1);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
                    ((ComposableLambdaImpl) obj5).invoke((Object) rowScopeInstance, (Object) composerImpl, (Object) 6);
                    composerImpl.end(true);
                }
                return unit;
            case 1:
                RowScope SelectableScaffold = (RowScope) obj;
                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                int intValue2 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(SelectableScaffold, "$this$SelectableScaffold");
                if ((intValue2 & 17) == 16 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    composerImpl2.startReplaceGroup(-1938505665);
                    State state = (State) obj6;
                    boolean changed = composerImpl2.changed(state);
                    Object rememberedValue = composerImpl2.rememberedValue();
                    if (changed || rememberedValue == obj4) {
                        rememberedValue = new QueueModel$$ExternalSyntheticLambda2(state, 4, (MutableState) obj5);
                        composerImpl2.updateRememberedValue(rememberedValue);
                    }
                    composerImpl2.end(false);
                    CloseableKt.m710MenuButtonT042LqI(null, null, 0L, false, (Function1) rememberedValue, composerImpl2, 0, 15);
                }
                return unit;
            case 2:
                BoxScope PlainButton = (BoxScope) obj;
                ComposerImpl composerImpl3 = (ComposerImpl) obj2;
                int intValue3 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(PlainButton, "$this$PlainButton");
                if ((intValue3 & 17) == 16 && composerImpl3.getSkipping()) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    FillElement fillElement = SizeKt.FillWholeMaxWidth;
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl3, 0);
                    int i5 = composerImpl3.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl3.currentCompositionLocalScope();
                    Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl3, fillElement);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
                    composerImpl3.startReusableNode();
                    if (composerImpl3.inserting) {
                        composerImpl3.createNode(layoutNode$Companion$Constructor$12);
                    } else {
                        composerImpl3.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl3, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl3.inserting || !Intrinsics.areEqual(composerImpl3.rememberedValue(), Integer.valueOf(i5))) {
                        Scale$$ExternalSyntheticOutline0.m(i5, composerImpl3, i5, composeUiNode$Companion$SetModifier$12);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier2, ComposeUiNode.Companion.SetModifier);
                    AlbumGroup albumGroup = (AlbumGroup) obj6;
                    String str = albumGroup.artworkKey;
                    then = fillElement.then(new AspectRatioElement(false));
                    ComponentsKt.m686ArtworkView1yyLQnY(Float.NaN, 10, 3504, 48, composerImpl3, then, str, null, false);
                    OffsetKt.Spacer(composerImpl3, SizeKt.m97height3ABfNKs(companion, 6));
                    Theme theme = (Theme) obj5;
                    TextKt.m227Text4IGK_g(albumGroup.title, null, theme.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(13, FontWeight.Medium, false, composerImpl3, 4), composerImpl3, 0, 3120, 55290);
                    OffsetKt.Spacer(composerImpl3, SizeKt.m97height3ABfNKs(companion, 2));
                    TextKt.m227Text4IGK_g(albumGroup.artist, null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(11, null, false, composerImpl3, 6), composerImpl3, 0, 3120, 55290);
                    composerImpl3.end(true);
                }
                return unit;
            case 3:
                RowScope SelectableScaffold2 = (RowScope) obj;
                ComposerImpl composerImpl4 = (ComposerImpl) obj2;
                int intValue4 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(SelectableScaffold2, "$this$SelectableScaffold");
                if ((intValue4 & 17) == 16 && composerImpl4.getSkipping()) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    composerImpl4.startReplaceGroup(438461785);
                    PlayerController playerController = (PlayerController) obj6;
                    FolderNode folderNode = (FolderNode) obj5;
                    boolean changedInstance = composerImpl4.changedInstance(playerController) | composerImpl4.changedInstance(folderNode);
                    Object rememberedValue2 = composerImpl4.rememberedValue();
                    if (changedInstance || rememberedValue2 == obj4) {
                        rememberedValue2 = new QueueModel$$ExternalSyntheticLambda2(playerController, 5, folderNode);
                        composerImpl4.updateRememberedValue(rememberedValue2);
                    }
                    composerImpl4.end(false);
                    CloseableKt.m710MenuButtonT042LqI(null, null, 0L, false, (Function1) rememberedValue2, composerImpl4, 0, 15);
                }
                return unit;
            case 4:
                BoxScope PlainButton2 = (BoxScope) obj;
                ComposerImpl composerImpl5 = (ComposerImpl) obj2;
                int intValue5 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(PlainButton2, "$this$PlainButton");
                if ((intValue5 & 17) == 16 && composerImpl5.getSkipping()) {
                    composerImpl5.skipToGroupEnd();
                } else {
                    float f = 108;
                    Modifier m107width3ABfNKs = SizeKt.m107width3ABfNKs(f);
                    ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl5, 0);
                    int i6 = composerImpl5.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl5.currentCompositionLocalScope();
                    Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl5, m107width3ABfNKs);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$13 = ComposeUiNode.Companion.Constructor;
                    composerImpl5.startReusableNode();
                    if (composerImpl5.inserting) {
                        composerImpl5.createNode(layoutNode$Companion$Constructor$13);
                    } else {
                        composerImpl5.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl5, columnMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl5, currentCompositionLocalScope3, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl5.inserting || !Intrinsics.areEqual(composerImpl5.rememberedValue(), Integer.valueOf(i6))) {
                        Scale$$ExternalSyntheticOutline0.m(i6, composerImpl5, i6, composeUiNode$Companion$SetModifier$13);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl5, materializeModifier3, ComposeUiNode.Companion.SetModifier);
                    Track track = (Track) obj6;
                    ComponentsKt.m686ArtworkView1yyLQnY(f, 10, 3456, 50, composerImpl5, null, track.artworkKey, null, false);
                    OffsetKt.Spacer(composerImpl5, SizeKt.m97height3ABfNKs(companion, 6));
                    Theme theme2 = (Theme) obj5;
                    TextKt.m227Text4IGK_g(track.getDisplayTitle(), null, theme2.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(12, FontWeight.Medium, false, composerImpl5, 4), composerImpl5, 0, 3120, 55290);
                    OffsetKt.Spacer(composerImpl5, SizeKt.m97height3ABfNKs(companion, 2));
                    TextKt.m227Text4IGK_g(track.getDisplayArtist(), null, theme2.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(11, null, false, composerImpl5, 6), composerImpl5, 0, 3120, 55290);
                    composerImpl5.end(true);
                }
                return unit;
            case OffsetKt.Right /* 5 */:
                AnimatedVisibilityScope AnimatedVisibility = (AnimatedVisibilityScope) obj;
                ComposerImpl composerImpl6 = (ComposerImpl) obj2;
                ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                FillElement fillElement2 = SizeKt.FillWholeMaxWidth;
                composerImpl6.startReplaceGroup(-799915196);
                PlayerTransition playerTransition = (PlayerTransition) obj6;
                boolean changedInstance2 = composerImpl6.changedInstance(playerTransition);
                Object rememberedValue3 = composerImpl6.rememberedValue();
                if (changedInstance2 || rememberedValue3 == obj4) {
                    rememberedValue3 = new PlayerTransitionKt$$ExternalSyntheticLambda1(playerTransition, 5);
                    composerImpl6.updateRememberedValue(rememberedValue3);
                }
                composerImpl6.end(false);
                Modifier onPlaced = LayoutIdKt.onPlaced(fillElement2, (Function1) rememberedValue3);
                composerImpl6.startReplaceGroup(-799909113);
                boolean changedInstance3 = composerImpl6.changedInstance(playerTransition);
                Object rememberedValue4 = composerImpl6.rememberedValue();
                if (changedInstance3 || rememberedValue4 == obj4) {
                    rememberedValue4 = new PlayerTransitionKt$$ExternalSyntheticLambda1(playerTransition, i3);
                    composerImpl6.updateRememberedValue(rememberedValue4);
                }
                composerImpl6.end(false);
                Collections.MiniPlayerView(ColorKt.graphicsLayer(onPlaced, (Function1) rememberedValue4), (Function0) obj5, composerImpl6, 0);
                return unit;
            case OffsetKt.End /* 6 */:
                AnimatedVisibilityScope AnimatedVisibility2 = (AnimatedVisibilityScope) obj;
                ComposerImpl composerImpl7 = (ComposerImpl) obj2;
                ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(AnimatedVisibility2, "$this$AnimatedVisibility");
                ToastMessage toastMessage = ((ToastMessage[]) obj6)[0];
                if (toastMessage != null) {
                    RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.CircleShape;
                    Theme theme3 = (Theme) obj5;
                    Modifier m35borderxT4_qwU = ImageKt.m35borderxT4_qwU(ImageKt.m34backgroundbw27NRU(ClipKt.clip(companion, roundedCornerShape), theme3.surfaceElevated, ColorKt.RectangleShape), (float) 0.5d, theme3.separator, roundedCornerShape);
                    composerImpl7.startReplaceGroup(-25617664);
                    Object rememberedValue5 = composerImpl7.rememberedValue();
                    if (rememberedValue5 == obj4) {
                        rememberedValue5 = new SFSymbols$$ExternalSyntheticLambda10(4);
                        composerImpl7.updateRememberedValue(rememberedValue5);
                    }
                    composerImpl7.end(false);
                    Modifier m91paddingVpY3zN42 = OffsetKt.m91paddingVpY3zN4(ImageKt.m38clickableXHw0xAI$default(m35borderxT4_qwU, false, null, null, (Function0) rememberedValue5, 7), 16, 10);
                    RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl7, 48);
                    int i7 = composerImpl7.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope4 = composerImpl7.currentCompositionLocalScope();
                    Modifier materializeModifier4 = Actual_jvmKt.materializeModifier(composerImpl7, m91paddingVpY3zN42);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$14 = ComposeUiNode.Companion.Constructor;
                    composerImpl7.startReusableNode();
                    if (composerImpl7.inserting) {
                        composerImpl7.createNode(layoutNode$Companion$Constructor$14);
                    } else {
                        composerImpl7.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl7, rowMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl7, currentCompositionLocalScope4, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl7.inserting || !Intrinsics.areEqual(composerImpl7.rememberedValue(), Integer.valueOf(i7))) {
                        Scale$$ExternalSyntheticOutline0.m(i7, composerImpl7, i7, composeUiNode$Companion$SetModifier$14);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl7, materializeModifier4, ComposeUiNode.Companion.SetModifier);
                    composerImpl7.startReplaceGroup(-810843523);
                    String str2 = toastMessage.icon;
                    if (str2 != null) {
                        Dimension.m657SFIcon_UE9MAk(str2, null, 18, theme3.accent, null, composerImpl7, 384, 18);
                        OffsetKt.Spacer(composerImpl7, SizeKt.m107width3ABfNKs(8));
                    }
                    composerImpl7.end(false);
                    TextKt.m227Text4IGK_g(toastMessage.text, null, theme3.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, ImageLoaders.system(Double.valueOf(13.5d), FontWeight.Medium, false, composerImpl7, 4), composerImpl7, 0, 3120, 55290);
                    composerImpl7.end(true);
                }
                return unit;
            case 7:
                LazyItemScopeImpl stickyHeader = (LazyItemScopeImpl) obj;
                ComposerImpl composerImpl8 = (ComposerImpl) obj2;
                int intValue6 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(stickyHeader, "$this$stickyHeader");
                if ((intValue6 & 17) == 16 && composerImpl8.getSkipping()) {
                    composerImpl8.skipToGroupEnd();
                } else {
                    Theme theme4 = (Theme) composerImpl8.consume(SonoraThemeKt.LocalTheme);
                    Modifier m91paddingVpY3zN43 = OffsetKt.m91paddingVpY3zN4(ImageKt.m34backgroundbw27NRU(SizeKt.FillWholeMaxWidth, theme4.background, ColorKt.RectangleShape), ListsKt.ListHorizontalInset, 7);
                    RowMeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl8, 48);
                    int i8 = composerImpl8.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope5 = composerImpl8.currentCompositionLocalScope();
                    Modifier materializeModifier5 = Actual_jvmKt.materializeModifier(composerImpl8, m91paddingVpY3zN43);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$15 = ComposeUiNode.Companion.Constructor;
                    composerImpl8.startReusableNode();
                    if (composerImpl8.inserting) {
                        composerImpl8.createNode(layoutNode$Companion$Constructor$15);
                    } else {
                        composerImpl8.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl8, rowMeasurePolicy3, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl8, currentCompositionLocalScope5, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl8.inserting || !Intrinsics.areEqual(composerImpl8.rememberedValue(), Integer.valueOf(i8))) {
                        Scale$$ExternalSyntheticOutline0.m(i8, composerImpl8, i8, composeUiNode$Companion$SetModifier$15);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl8, materializeModifier5, ComposeUiNode.Companion.SetModifier);
                    TextKt.m227Text4IGK_g((String) obj6, rowScopeInstance.weight(companion, 1.0f, true), theme4.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(13, FontWeight.SemiBold, false, composerImpl8, 4), composerImpl8, 0, 3120, 55288);
                    composerImpl8.startReplaceGroup(-1813927841);
                    String str3 = (String) obj5;
                    if (str3 != null) {
                        TextKt.m227Text4IGK_g(str3, null, theme4.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(13, null, false, composerImpl8, 6), composerImpl8, 0, 3072, 57338);
                    }
                    composerImpl8.end(false);
                    composerImpl8.end(true);
                }
                return unit;
            case 8:
                ColumnScopeInstance DspCard = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl9 = (ComposerImpl) obj2;
                int intValue7 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(DspCard, "$this$DspCard");
                if ((intValue7 & 17) == 16 && composerImpl9.getSkipping()) {
                    composerImpl9.skipToGroupEnd();
                } else {
                    List list = SleepTimer.presets;
                    SleepTimer sleepTimer = (SleepTimer) obj6;
                    DSPHomeViewKt.SleepCountdown(sleepTimer, composerImpl9, 8);
                    FillElement fillElement3 = SizeKt.FillWholeMaxWidth;
                    Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
                    float f2 = 10;
                    RowMeasurePolicy rowMeasurePolicy4 = RowKt.rowMeasurePolicy(new Arrangement.SpacedAligned(f2), Alignment.Companion.Top, composerImpl9, 6);
                    int i9 = composerImpl9.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope6 = composerImpl9.currentCompositionLocalScope();
                    Modifier materializeModifier6 = Actual_jvmKt.materializeModifier(composerImpl9, fillElement3);
                    ComposeUiNode.Companion.getClass();
                    Function0 function0 = ComposeUiNode.Companion.Constructor;
                    composerImpl9.startReusableNode();
                    if (composerImpl9.inserting) {
                        composerImpl9.createNode(function0);
                    } else {
                        composerImpl9.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl9, rowMeasurePolicy4, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl9, currentCompositionLocalScope6, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$16 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl9.inserting || !Intrinsics.areEqual(composerImpl9.rememberedValue(), Integer.valueOf(i9))) {
                        Scale$$ExternalSyntheticOutline0.m(i9, composerImpl9, i9, composeUiNode$Companion$SetModifier$16);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl9, materializeModifier6, ComposeUiNode.Companion.SetModifier);
                    composerImpl9.startReplaceGroup(-1740758825);
                    Iterator it = DSPHomeViewKt.extendChoices.iterator();
                    while (true) {
                        Theme theme5 = (Theme) obj5;
                        if (it.hasNext()) {
                            double doubleValue = ((Number) it.next()).doubleValue();
                            RoundedCornerShape m129RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(f2);
                            Object obj7 = obj5;
                            Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(rowScopeInstance.weight(companion, 1.0f, true), theme5.surfaceElevated, m129RoundedCornerShape0680j_4);
                            composerImpl9.startReplaceGroup(-1740755380);
                            boolean changedInstance4 = composerImpl9.changedInstance(sleepTimer) | composerImpl9.changed(doubleValue);
                            Object rememberedValue6 = composerImpl9.rememberedValue();
                            if (changedInstance4 || rememberedValue6 == obj4) {
                                i = 1;
                                rememberedValue6 = new DSPHomeViewKt$TempoCard$1$5$$ExternalSyntheticLambda0(sleepTimer, doubleValue, 1);
                                composerImpl9.updateRememberedValue(rememberedValue6);
                            } else {
                                i = 1;
                            }
                            composerImpl9.end(false);
                            DurationKt.PlainButton((Function0) rememberedValue6, m34backgroundbw27NRU, false, m129RoundedCornerShape0680j_4, ThreadMap_jvmKt.rememberComposableLambda(1372160503, new DSPHomeViewKt$SleepPresetGrid$1.AnonymousClass2(doubleValue, theme5, i), composerImpl9), composerImpl9, 24576, 4);
                            obj5 = obj7;
                        } else {
                            composerImpl9.end(false);
                            composerImpl9.end(true);
                            RoundedCornerShape m129RoundedCornerShape0680j_42 = RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(f2);
                            FillElement fillElement4 = SizeKt.FillWholeMaxWidth;
                            Color = ColorKt.Color(Color.m319getRedimpl(r7), Color.m318getGreenimpl(r7), Color.m316getBlueimpl(r7), 0.15f, Color.m317getColorSpaceimpl(Contexts.getDestructive(theme5)));
                            Modifier m34backgroundbw27NRU2 = ImageKt.m34backgroundbw27NRU(fillElement4, Color, m129RoundedCornerShape0680j_42);
                            composerImpl9.startReplaceGroup(461115252);
                            boolean changedInstance5 = composerImpl9.changedInstance(sleepTimer);
                            Object rememberedValue7 = composerImpl9.rememberedValue();
                            if (changedInstance5 || rememberedValue7 == obj4) {
                                rememberedValue7 = new SleepTimer$$ExternalSyntheticLambda1(sleepTimer, 1);
                                composerImpl9.updateRememberedValue(rememberedValue7);
                            }
                            composerImpl9.end(false);
                            DurationKt.PlainButton((Function0) rememberedValue7, m34backgroundbw27NRU2, false, m129RoundedCornerShape0680j_42, ThreadMap_jvmKt.rememberComposableLambda(1966835889, new DuplicatesViewKt$Ask$6$3(theme5, 5), composerImpl9), composerImpl9, 24576, 4);
                        }
                    }
                }
                return unit;
            case OffsetKt.Start /* 9 */:
                ColumnScopeInstance ThemedScrollColumn = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl10 = (ComposerImpl) obj2;
                int intValue8 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedScrollColumn, "$this$ThemedScrollColumn");
                if ((intValue8 & 17) == 16 && composerImpl10.getSkipping()) {
                    composerImpl10.skipToGroupEnd();
                } else {
                    SleepTimer sleepTimer2 = (SleepTimer) obj6;
                    if (((Boolean) sleepTimer2.isActive$delegate.getValue()).booleanValue()) {
                        composerImpl10.startReplaceGroup(-1303801933);
                        List list2 = SleepTimer.presets;
                        DSPHomeViewKt.SleepActiveCard(sleepTimer2, composerImpl10, 8);
                        composerImpl10.end(false);
                    } else {
                        composerImpl10.startReplaceGroup(-1303747869);
                        int i10 = AppSettings.$stable;
                        AppSettings appSettings = (AppSettings) obj5;
                        DSPHomeViewKt.SleepPresetGrid(appSettings, composerImpl10, i10);
                        DSPHomeViewKt.SleepCustomCard(appSettings, composerImpl10, i10);
                        DSPHomeViewKt.SleepOptionsCard(appSettings, composerImpl10, i10);
                        composerImpl10.end(false);
                    }
                }
                return unit;
            case OffsetKt.Left /* 10 */:
                BoxWithConstraintsScopeImpl BoxWithConstraints = (BoxWithConstraintsScopeImpl) obj;
                ComposerImpl composerImpl11 = (ComposerImpl) obj2;
                int intValue9 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                if ((intValue9 & 6) == 0) {
                    intValue9 |= composerImpl11.changed(BoxWithConstraints) ? 4 : 2;
                }
                if ((intValue9 & 19) == 18 && composerImpl11.getSkipping()) {
                    composerImpl11.skipToGroupEnd();
                } else {
                    float m76getMaxWidthD9Ej5fM = BoxWithConstraints.m76getMaxWidthD9Ej5fM();
                    if (Float.isInfinite(m76getMaxWidthD9Ej5fM) || Float.isNaN(m76getMaxWidthD9Ej5fM) || (i2 = (int) ((m76getMaxWidthD9Ej5fM + 12.0f) / 162.0f)) < 1) {
                        i2 = 1;
                    }
                    Arrangement$End$1 arrangement$End$12 = Arrangement.Start;
                    ColumnMeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(12.0f), Alignment.Companion.Start, composerImpl11, 6);
                    int i11 = composerImpl11.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope7 = composerImpl11.currentCompositionLocalScope();
                    Modifier materializeModifier7 = Actual_jvmKt.materializeModifier(composerImpl11, companion);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$16 = ComposeUiNode.Companion.Constructor;
                    composerImpl11.startReusableNode();
                    if (composerImpl11.inserting) {
                        composerImpl11.createNode(layoutNode$Companion$Constructor$16);
                    } else {
                        composerImpl11.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl11, columnMeasurePolicy3, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl11, currentCompositionLocalScope7, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$17 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl11.inserting || !Intrinsics.areEqual(composerImpl11.rememberedValue(), Integer.valueOf(i11))) {
                        Scale$$ExternalSyntheticOutline0.m(i11, composerImpl11, i11, composeUiNode$Companion$SetModifier$17);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl11, materializeModifier7, ComposeUiNode.Companion.SetModifier);
                    composerImpl11.startReplaceGroup(-2085983523);
                    ArrayList arrayList = (ArrayList) obj6;
                    if (i2 <= 0 || i2 <= 0) {
                        throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m(i2, "size ", " must be greater than zero.").toString());
                    }
                    int size = arrayList.size();
                    ArrayList<List> arrayList2 = new ArrayList((size / i2) + (size % i2 == 0 ? 0 : 1));
                    for (int i12 = 0; i12 >= 0 && i12 < size; i12 += i2) {
                        int i13 = size - i12;
                        if (i2 <= i13) {
                            i13 = i2;
                        }
                        ArrayList arrayList3 = new ArrayList(i13);
                        for (int i14 = 0; i14 < i13; i14++) {
                            arrayList3.add(arrayList.get(i14 + i12));
                        }
                        arrayList2.add(arrayList3);
                    }
                    for (List list3 : arrayList2) {
                        Arrangement$End$1 arrangement$End$13 = Arrangement.Start;
                        RowMeasurePolicy rowMeasurePolicy5 = RowKt.rowMeasurePolicy(new Arrangement.SpacedAligned(12.0f), Alignment.Companion.Top, composerImpl11, 6);
                        int i15 = composerImpl11.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope8 = composerImpl11.currentCompositionLocalScope();
                        Modifier materializeModifier8 = Actual_jvmKt.materializeModifier(composerImpl11, companion);
                        ComposeUiNode.Companion.getClass();
                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$17 = ComposeUiNode.Companion.Constructor;
                        composerImpl11.startReusableNode();
                        if (composerImpl11.inserting) {
                            composerImpl11.createNode(layoutNode$Companion$Constructor$17);
                        } else {
                            composerImpl11.useNode();
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl11, rowMeasurePolicy5, ComposeUiNode.Companion.SetMeasurePolicy);
                        AnchoredGroupPath.m237setimpl(composerImpl11, currentCompositionLocalScope8, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$18 = ComposeUiNode.Companion.SetCompositeKeyHash;
                        if (composerImpl11.inserting || !Intrinsics.areEqual(composerImpl11.rememberedValue(), Integer.valueOf(i15))) {
                            Scale$$ExternalSyntheticOutline0.m(i15, composerImpl11, i15, composeUiNode$Companion$SetModifier$18);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl11, materializeModifier8, ComposeUiNode.Companion.SetModifier);
                        composerImpl11.startReplaceGroup(1036989207);
                        Iterator it2 = list3.iterator();
                        while (it2.hasNext()) {
                            ((ComposableLambdaImpl) obj5).invoke(it2.next(), (Object) rowScopeInstance.weight(companion, 1.0f, true), (Object) composerImpl11, (Object) 0);
                        }
                        composerImpl11.end(false);
                        composerImpl11.startReplaceGroup(1036994080);
                        int size2 = i2 - list3.size();
                        for (int i16 = 0; i16 < size2; i16++) {
                            OffsetKt.Spacer(composerImpl11, rowScopeInstance.weight(companion, 1.0f, true));
                        }
                        composerImpl11.end(false);
                        composerImpl11.end(true);
                    }
                    composerImpl11.end(false);
                    composerImpl11.end(true);
                }
                return unit;
            case 11:
                BoxWithConstraintsScopeImpl BoxWithConstraints2 = (BoxWithConstraintsScopeImpl) obj;
                ComposerImpl composerImpl12 = (ComposerImpl) obj2;
                int intValue10 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(BoxWithConstraints2, "$this$BoxWithConstraints");
                if ((intValue10 & 6) == 0) {
                    intValue10 |= composerImpl12.changed(BoxWithConstraints2) ? 4 : 2;
                }
                if ((intValue10 & 19) == 18 && composerImpl12.getSkipping()) {
                    composerImpl12.skipToGroupEnd();
                } else {
                    float f3 = 28;
                    float m76getMaxWidthD9Ej5fM2 = BoxWithConstraints2.m76getMaxWidthD9Ej5fM();
                    List list4 = ThemePickerViewKt.accentPicks;
                    Dp dp = new Dp((m76getMaxWidthD9Ej5fM2 - (list4.size() * f3)) / (list4.size() - 1));
                    Dp dp2 = new Dp(2);
                    Dp dp3 = new Dp(10);
                    if (dp2.compareTo(dp3) > 0) {
                        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + dp3 + " is less than minimum " + dp2 + '.');
                    }
                    if (dp.compareTo(dp2) < 0) {
                        dp = dp2;
                    } else if (dp.compareTo(dp3) > 0) {
                        dp = dp3;
                    }
                    Arrangement$End$1 arrangement$End$14 = Arrangement.Start;
                    RowMeasurePolicy rowMeasurePolicy6 = RowKt.rowMeasurePolicy(new Arrangement.SpacedAligned(dp.value), Alignment.Companion.Top, composerImpl12, 0);
                    int i17 = composerImpl12.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope9 = composerImpl12.currentCompositionLocalScope();
                    Modifier materializeModifier9 = Actual_jvmKt.materializeModifier(composerImpl12, companion);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$18 = ComposeUiNode.Companion.Constructor;
                    composerImpl12.startReusableNode();
                    if (composerImpl12.inserting) {
                        composerImpl12.createNode(layoutNode$Companion$Constructor$18);
                    } else {
                        composerImpl12.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl12, rowMeasurePolicy6, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl12, currentCompositionLocalScope9, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$19 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl12.inserting || !Intrinsics.areEqual(composerImpl12.rememberedValue(), Integer.valueOf(i17))) {
                        Scale$$ExternalSyntheticOutline0.m(i17, composerImpl12, i17, composeUiNode$Companion$SetModifier$19);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl12, materializeModifier9, ComposeUiNode.Companion.SetModifier);
                    composerImpl12.startReplaceGroup(-992631469);
                    Iterator it3 = list4.iterator();
                    while (it3.hasNext()) {
                        final long j = ((Color) it3.next()).value;
                        boolean equals = Contexts.m666getHexString8_81llA(j).equals((String) obj6);
                        composerImpl12.startReplaceGroup(-992626524);
                        final Function1 function1 = (Function1) obj5;
                        boolean changed2 = composerImpl12.changed(function1) | composerImpl12.changed(j);
                        Object rememberedValue8 = composerImpl12.rememberedValue();
                        if (changed2 || rememberedValue8 == obj4) {
                            rememberedValue8 = new Function0() { // from class: com.sonora.player.ui.settings.ThemePickerViewKt$SwatchRow$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Function1.this.invoke(new Color(j));
                                    return Unit.INSTANCE;
                                }
                            };
                            composerImpl12.updateRememberedValue(rememberedValue8);
                        }
                        composerImpl12.end(false);
                        ListsKt.m690ColorSwatcheYu_1M(j, null, f3, equals, (Function0) rememberedValue8, composerImpl12, 384, 2);
                    }
                    composerImpl12.end(false);
                    composerImpl12.end(true);
                }
                return unit;
            case 12:
                return invoke$com$sonora$player$ui$tags$AutoTagViewKt$AutoTagView$4$1$1$4$1(obj, obj2, obj3);
            case 13:
                return invoke$com$sonora$player$ui$tags$CoverPickerViewKt$CoverPickerView$3$1$1$2(obj, obj2, obj3);
            case 14:
                return invoke$com$sonora$player$ui$tags$CoverPickerViewKt$CoverPickerView$3$1$1$8(obj, obj2, obj3);
            default:
                LazyItemScopeImpl item = (LazyItemScopeImpl) obj;
                ComposerImpl composerImpl13 = (ComposerImpl) obj2;
                int intValue11 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(item, "$this$item");
                if ((intValue11 & 17) == 16 && composerImpl13.getSkipping()) {
                    composerImpl13.skipToGroupEnd();
                } else {
                    FillElement fillElement5 = SizeKt.FillWholeMaxWidth;
                    Modifier m92paddingVpY3zN4$default = OffsetKt.m92paddingVpY3zN4$default(fillElement5, ListsKt.ListHorizontalInset, 0.0f, 2);
                    ColumnMeasurePolicy columnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl13, 0);
                    int i18 = composerImpl13.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope10 = composerImpl13.currentCompositionLocalScope();
                    Modifier materializeModifier10 = Actual_jvmKt.materializeModifier(composerImpl13, m92paddingVpY3zN4$default);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$19 = ComposeUiNode.Companion.Constructor;
                    composerImpl13.startReusableNode();
                    if (composerImpl13.inserting) {
                        composerImpl13.createNode(layoutNode$Companion$Constructor$19);
                    } else {
                        composerImpl13.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$110 = ComposeUiNode.Companion.SetMeasurePolicy;
                    AnchoredGroupPath.m237setimpl(composerImpl13, columnMeasurePolicy4, composeUiNode$Companion$SetModifier$110);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$111 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    AnchoredGroupPath.m237setimpl(composerImpl13, currentCompositionLocalScope10, composeUiNode$Companion$SetModifier$111);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$112 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl13.inserting || !Intrinsics.areEqual(composerImpl13.rememberedValue(), Integer.valueOf(i18))) {
                        Scale$$ExternalSyntheticOutline0.m(i18, composerImpl13, i18, composeUiNode$Companion$SetModifier$112);
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$113 = ComposeUiNode.Companion.SetModifier;
                    AnchoredGroupPath.m237setimpl(composerImpl13, materializeModifier10, composeUiNode$Companion$SetModifier$113);
                    ListsKt.SectionHeaderText("Artwork", null, composerImpl13, 6, 2);
                    Modifier m94paddingqDBjuR0$default = OffsetKt.m94paddingqDBjuR0$default(fillElement5, 0.0f, 6, 0.0f, 14, 5);
                    MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                    int i19 = composerImpl13.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope11 = composerImpl13.currentCompositionLocalScope();
                    Modifier materializeModifier11 = Actual_jvmKt.materializeModifier(composerImpl13, m94paddingqDBjuR0$default);
                    composerImpl13.startReusableNode();
                    if (composerImpl13.inserting) {
                        composerImpl13.createNode(layoutNode$Companion$Constructor$19);
                    } else {
                        composerImpl13.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl13, maybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$110);
                    AnchoredGroupPath.m237setimpl(composerImpl13, currentCompositionLocalScope11, composeUiNode$Companion$SetModifier$111);
                    if (composerImpl13.inserting || !Intrinsics.areEqual(composerImpl13.rememberedValue(), Integer.valueOf(i19))) {
                        Scale$$ExternalSyntheticOutline0.m(i19, composerImpl13, i19, composeUiNode$Companion$SetModifier$112);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl13, materializeModifier11, composeUiNode$Companion$SetModifier$113);
                    Collections.CoverPreview((TagEditorModel) obj6, (List) obj5, composerImpl13, 0);
                    composerImpl13.end(true);
                    composerImpl13.end(true);
                }
                return unit;
        }
    }
}
