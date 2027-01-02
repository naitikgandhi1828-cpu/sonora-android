package com.sonora.player.ui.browse;

import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScopeImpl;
import androidx.compose.foundation.lazy.grid.GridCells$Adaptive;
import androidx.compose.foundation.lazy.grid.LazyGridItemScopeImpl;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableDoubleState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.State;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import coil.ImageLoaders;
import coil.decode.BitmapFactoryDecoder$$ExternalSyntheticLambda0;
import coil.disk.DiskLruCache$$ExternalSyntheticLambda0;
import coil.size.Dimension;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.LoudnessAnalyzer$$ExternalSyntheticLambda1;
import com.sonora.player.audio.QueueModel$$ExternalSyntheticLambda2;
import com.sonora.player.library.DuplicateAnswer;
import com.sonora.player.library.DuplicateDoubt;
import com.sonora.player.library.FolderRoot;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.Playlist;
import com.sonora.player.library.Track;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.tags.MP4TagWriter$$ExternalSyntheticLambda0;
import com.sonora.player.tags.online.LookupHint;
import com.sonora.player.tags.online.LookupSource;
import com.sonora.player.tags.online.LookupText;
import com.sonora.player.ui.common.AlertButton;
import com.sonora.player.ui.common.ComponentsKt;
import com.sonora.player.ui.common.ComponentsKt$$ExternalSyntheticLambda9;
import com.sonora.player.ui.common.DialogsKt;
import com.sonora.player.ui.common.DialogsKt$$ExternalSyntheticLambda8;
import com.sonora.player.ui.common.ListsKt;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda8;
import com.sonora.player.ui.common.MenusKt$ThemedMenu$1;
import com.sonora.player.ui.common.SonoraThemeKt;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.common.ThemeManager;
import com.sonora.player.ui.dsp.DSPHomeViewKt$$ExternalSyntheticLambda21;
import com.sonora.player.ui.dsp.DSPHomeViewKt$GainCard$1$2$1;
import com.sonora.player.ui.dsp.DspEntryKt;
import com.sonora.player.ui.dsp.DspFormat;
import com.sonora.player.ui.nav.Navigator;
import com.sonora.player.ui.tags.AutoTagModel;
import com.sonora.player.ui.tags.AutoTagViewKt$AutoTagView$4$1$1$2$$ExternalSyntheticLambda0;
import com.sonora.player.ui.tags.LyricsViewKt$$ExternalSyntheticLambda1;
import com.sonora.player.ui.tags.TagEditorField;
import com.sonora.player.ui.tags.TagEditorLogic;
import com.sonora.player.ui.tags.TagEditorModel;
import com.sonora.player.ui.tags.TagEditorViewKt$TagEditorView$3$$ExternalSyntheticLambda2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedDoubleRange;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.time.DurationKt;
import kotlinx.coroutines.internal.ContextScope;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class BrowseViewsKt$AlbumsView$3 implements Function3 {
    public final /* synthetic */ Object $albums$delegate;
    public final /* synthetic */ Object $gridMode$delegate;
    public final /* synthetic */ Object $nav;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $theme;

    public BrowseViewsKt$AlbumsView$3(MediaLibrary mediaLibrary, DuplicateDoubt duplicateDoubt, DuplicateAnswer duplicateAnswer, Theme theme) {
        this.$r8$classId = 2;
        this.$nav = mediaLibrary;
        this.$gridMode$delegate = duplicateDoubt;
        this.$albums$delegate = duplicateAnswer;
        this.$theme = theme;
    }

    private final Object invoke$com$sonora$player$ui$tags$CoverPickerViewKt$CoverPickerView$3$1$1$1(Object obj, Object obj2, Object obj3) {
        ComposerImpl composerImpl;
        LazyGridItemScopeImpl item = (LazyGridItemScopeImpl) obj;
        ComposerImpl composerImpl2 = (ComposerImpl) obj2;
        int intValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((intValue & 17) == 16 && composerImpl2.getSkipping()) {
            composerImpl2.skipToGroupEnd();
        } else {
            Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
            Arrangement.SpacedAligned spacedAligned = new Arrangement.SpacedAligned(2);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(spacedAligned, Alignment.Companion.Start, composerImpl2, 6);
            int i = composerImpl2.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl2.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl2, companion);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl2.startReusableNode();
            if (composerImpl2.inserting) {
                composerImpl2.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl2.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl2, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i))) {
                Scale$$ExternalSyntheticOutline0.m(i, composerImpl2, i, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier, ComposeUiNode.Companion.SetModifier);
            List list = LookupText.trailingBrackets;
            String str = (String) this.$nav;
            if (LookupText.isPlaceholder(str)) {
                str = (String) this.$gridMode$delegate;
            }
            TextStyle system = ImageLoaders.system(17, FontWeight.SemiBold, false, composerImpl2, 4);
            Theme theme = (Theme) this.$theme;
            TextKt.m227Text4IGK_g(str, null, theme.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, system, composerImpl2, 0, 3120, 55290);
            composerImpl2.startReplaceGroup(-885883844);
            String str2 = (String) this.$albums$delegate;
            if (LookupText.isPlaceholder(str2)) {
                composerImpl = composerImpl2;
            } else {
                composerImpl = composerImpl2;
                TextKt.m227Text4IGK_g(str2, null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.getSubheadline(composerImpl2), composerImpl, 0, 3120, 55290);
            }
            composerImpl.end(false);
            composerImpl.end(true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long Color;
        Modifier weight;
        int i;
        Object lookupHint;
        int i2 = 14;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        Object obj4 = Composer$Companion.Empty;
        Unit unit = Unit.INSTANCE;
        Object obj5 = this.$nav;
        Object obj6 = this.$theme;
        Object obj7 = this.$gridMode$delegate;
        Object obj8 = this.$albums$delegate;
        int i3 = 0;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                BoxScope ThemedScaffold = (BoxScope) obj;
                ComposerImpl composerImpl = (ComposerImpl) obj2;
                int intValue = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedScaffold, "$this$ThemedScaffold");
                if ((intValue & 17) == 16 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    State state = (State) obj8;
                    Navigator navigator = (Navigator) obj5;
                    if (((Boolean) ((MutableState) obj7).getValue()).booleanValue()) {
                        composerImpl.startReplaceGroup(-1639182244);
                        GridCells$Adaptive gridCells$Adaptive = new GridCells$Adaptive(150);
                        FillElement fillElement = SizeKt.FillWholeMaxSize;
                        float f = 16;
                        PaddingValuesImpl paddingValuesImpl = new PaddingValuesImpl(f, f, f, 24 + ((Dp) composerImpl.consume(SonoraThemeKt.LocalMiniPlayerClearance)).value);
                        Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
                        Arrangement.SpacedAligned spacedAligned = new Arrangement.SpacedAligned(14);
                        Arrangement.SpacedAligned spacedAligned2 = new Arrangement.SpacedAligned(18);
                        composerImpl.startReplaceGroup(639874808);
                        Object obj9 = (Theme) obj6;
                        boolean changedInstance = composerImpl.changedInstance(navigator) | composerImpl.changed(obj9);
                        Object rememberedValue = composerImpl.rememberedValue();
                        if (changedInstance || rememberedValue == obj4) {
                            rememberedValue = new DialogsKt$$ExternalSyntheticLambda8(state, navigator, obj9, 4);
                            composerImpl.updateRememberedValue(rememberedValue);
                        }
                        composerImpl.end(false);
                        FragmentManager$FragmentIntentSenderContract.LazyVerticalGrid(gridCells$Adaptive, fillElement, null, paddingValuesImpl, false, spacedAligned2, spacedAligned, null, false, (Function1) rememberedValue, composerImpl, 1769520);
                        composerImpl.end(false);
                    } else {
                        composerImpl.startReplaceGroup(-1637566121);
                        composerImpl.startReplaceGroup(639912712);
                        boolean changedInstance2 = composerImpl.changedInstance(navigator);
                        Object rememberedValue2 = composerImpl.rememberedValue();
                        if (changedInstance2 || rememberedValue2 == obj4) {
                            rememberedValue2 = new BrowseViewsKt$AlbumsView$3$$ExternalSyntheticLambda1(i3, state, navigator);
                            composerImpl.updateRememberedValue(rememberedValue2);
                        }
                        composerImpl.end(false);
                        ListsKt.ThemedList(null, null, null, false, null, (Function1) rememberedValue2, composerImpl, 0, 31);
                        composerImpl.end(false);
                    }
                }
                return unit;
            case 1:
                RowScope SwipeToDeleteRow = (RowScope) obj;
                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                int intValue2 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(SwipeToDeleteRow, "$this$SwipeToDeleteRow");
                if ((6 & intValue2) == 0) {
                    intValue2 |= composerImpl2.changed(SwipeToDeleteRow) ? 4 : 2;
                }
                if ((intValue2 & 19) == 18 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    Playlist playlist = (Playlist) obj6;
                    String str = playlist.name;
                    String m = ErrorCode$EnumUnboxingLocalUtility.m(" tracks", playlist.trackIds.size());
                    Modifier weight2 = SwipeToDeleteRow.weight(companion, 1.0f, true);
                    composerImpl2.startReplaceGroup(-891171874);
                    Navigator navigator2 = (Navigator) obj5;
                    boolean changedInstance3 = composerImpl2.changedInstance(navigator2) | composerImpl2.changedInstance(playlist);
                    Object rememberedValue3 = composerImpl2.rememberedValue();
                    if (changedInstance3 || rememberedValue3 == obj4) {
                        rememberedValue3 = new MenusKt$$ExternalSyntheticLambda0(navigator2, 9, playlist);
                        composerImpl2.updateRememberedValue(rememberedValue3);
                    }
                    Function0 function0 = (Function0) rememberedValue3;
                    composerImpl2.end(false);
                    composerImpl2.startReplaceGroup(-891155993);
                    MediaLibrary mediaLibrary = (MediaLibrary) obj8;
                    boolean changedInstance4 = composerImpl2.changedInstance(playlist) | composerImpl2.changedInstance(mediaLibrary);
                    Object rememberedValue4 = composerImpl2.rememberedValue();
                    if (changedInstance4 || rememberedValue4 == obj4) {
                        rememberedValue4 = new DialogsKt$$ExternalSyntheticLambda8(playlist, (MutableState) obj7, mediaLibrary);
                        composerImpl2.updateRememberedValue(rememberedValue4);
                    }
                    composerImpl2.end(false);
                    ImageLoaders.LinkRow(str, m, function0, weight2, null, (Function1) rememberedValue4, ThreadMap_jvmKt.rememberComposableLambda(1524137324, new BrowseViewsKt$PlaylistsView$2$2$1$2$2$3(playlist, i3), composerImpl2), composerImpl2, 1572864, 16);
                }
                return unit;
            case 2:
                RowScope ThemedRow = (RowScope) obj;
                ComposerImpl composerImpl3 = (ComposerImpl) obj2;
                int intValue3 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedRow, "$this$ThemedRow");
                if ((intValue3 & 6) == 0) {
                    intValue3 |= composerImpl3.changed(ThemedRow) ? 4 : 2;
                }
                if ((intValue3 & 19) == 18 && composerImpl3.getSkipping()) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    Modifier weight3 = ThemedRow.weight(companion, 1.0f, true);
                    Arrangement$End$1 arrangement$End$12 = Arrangement.Start;
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(2), Alignment.Companion.Start, composerImpl3, 6);
                    int i4 = composerImpl3.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl3.currentCompositionLocalScope();
                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl3, weight3);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl3.startReusableNode();
                    if (composerImpl3.inserting) {
                        composerImpl3.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl3.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl3, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl3.inserting || !Intrinsics.areEqual(composerImpl3.rememberedValue(), Integer.valueOf(i4))) {
                        Scale$$ExternalSyntheticOutline0.m(i4, composerImpl3, i4, composeUiNode$Companion$SetModifier$1);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier, ComposeUiNode.Companion.SetModifier);
                    Theme theme = (Theme) obj6;
                    TextKt.m227Text4IGK_g(((DuplicateAnswer) obj8) == DuplicateAnswer.merge ? "Always merge" : "Always keep both", null, theme.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(15, null, false, composerImpl3, 6), composerImpl3, 0, 0, 65530);
                    DuplicateDoubt duplicateDoubt = (DuplicateDoubt) obj7;
                    TextKt.m227Text4IGK_g(duplicateDoubt.getSimilarCases(), null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(12, null, false, composerImpl3, 6), composerImpl3, 0, 0, 65530);
                    composerImpl3.end(true);
                    OffsetKt.Spacer(composerImpl3, SizeKt.m107width3ABfNKs(10));
                    composerImpl3.startReplaceGroup(447238002);
                    MediaLibrary mediaLibrary2 = (MediaLibrary) obj5;
                    boolean changedInstance5 = composerImpl3.changedInstance(mediaLibrary2) | composerImpl3.changed(duplicateDoubt);
                    Object rememberedValue5 = composerImpl3.rememberedValue();
                    if (changedInstance5 || rememberedValue5 == obj4) {
                        rememberedValue5 = new MenusKt$$ExternalSyntheticLambda0(mediaLibrary2, 13, duplicateDoubt);
                        composerImpl3.updateRememberedValue(rememberedValue5);
                    }
                    composerImpl3.end(false);
                    DurationKt.m730SmallTextButton3IgeMak("Forget", 0L, (Function0) rememberedValue5, composerImpl3, 6, 2);
                }
                return unit;
            case 3:
                RowScope ThemedRow2 = (RowScope) obj;
                ComposerImpl composerImpl4 = (ComposerImpl) obj2;
                int intValue4 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedRow2, "$this$ThemedRow");
                if ((intValue4 & 6) == 0) {
                    intValue4 |= composerImpl4.changed(ThemedRow2) ? 4 : 2;
                }
                if ((intValue4 & 19) == 18 && composerImpl4.getSkipping()) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    Track track = (Track) obj5;
                    float f2 = 6;
                    ComponentsKt.m686ArtworkView1yyLQnY(40, f2, 3456, 50, composerImpl4, null, track.artworkKey, null, false);
                    OffsetKt.Spacer(composerImpl4, SizeKt.m107width3ABfNKs(12));
                    Modifier weight4 = ThemedRow2.weight(companion, 1.0f, true);
                    Arrangement$End$1 arrangement$End$13 = Arrangement.Start;
                    ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(2), Alignment.Companion.Start, composerImpl4, 6);
                    int i5 = composerImpl4.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl4.currentCompositionLocalScope();
                    Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl4, weight4);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
                    composerImpl4.startReusableNode();
                    if (composerImpl4.inserting) {
                        composerImpl4.createNode(layoutNode$Companion$Constructor$12);
                    } else {
                        composerImpl4.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl4, columnMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl4.rememberedValue(), Integer.valueOf(i5))) {
                        Scale$$ExternalSyntheticOutline0.m(i5, composerImpl4, i5, composeUiNode$Companion$SetModifier$12);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier2, ComposeUiNode.Companion.SetModifier);
                    Theme theme2 = (Theme) obj6;
                    TextKt.m227Text4IGK_g(track.getDisplayTitle(), null, theme2.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(15, null, false, composerImpl4, 6), composerImpl4, 0, 3120, 55290);
                    ArrayList arrayList = (ArrayList) obj8;
                    TextKt.m227Text4IGK_g(track.getDisplayArtist() + " · +" + arrayList.size() + " cop" + (arrayList.size() == 1 ? "y" : "ies"), null, theme2.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(12, null, false, composerImpl4, 6), composerImpl4, 0, 3120, 55290);
                    composerImpl4.end(true);
                    OffsetKt.Spacer(composerImpl4, SizeKt.m107width3ABfNKs(f2));
                    String str2 = ((Boolean) ((MutableState) obj7).getValue()).booleanValue() ? "chevron.down" : "chevron.right";
                    Color = ColorKt.Color(Color.m319getRedimpl(r2), Color.m318getGreenimpl(r2), Color.m316getBlueimpl(r2), 0.7f, Color.m317getColorSpaceimpl(theme2.textSecondary));
                    Dimension.m657SFIcon_UE9MAk(str2, null, 20, Color, null, composerImpl4, 384, 18);
                }
                return unit;
            case 4:
                ColumnScopeInstance DspCard = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl5 = (ComposerImpl) obj2;
                int intValue5 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(DspCard, "$this$DspCard");
                if ((intValue5 & 17) == 16 && composerImpl5.getSkipping()) {
                    composerImpl5.skipToGroupEnd();
                } else {
                    ParcelableSnapshotMutableDoubleState parcelableSnapshotMutableDoubleState = (ParcelableSnapshotMutableDoubleState) obj8;
                    double doubleValue = parcelableSnapshotMutableDoubleState.getDoubleValue();
                    composerImpl5.startReplaceGroup(1727013374);
                    Object rememberedValue6 = composerImpl5.rememberedValue();
                    if (rememberedValue6 == obj4) {
                        rememberedValue6 = new ComponentsKt$$ExternalSyntheticLambda9(parcelableSnapshotMutableDoubleState, 1);
                        composerImpl5.updateRememberedValue(rememberedValue6);
                    }
                    Function1 function1 = (Function1) rememberedValue6;
                    composerImpl5.end(false);
                    ClosedDoubleRange closedDoubleRange = new ClosedDoubleRange(1.0d, 240.0d);
                    DspFormat dspFormat = DspFormat.INSTANCE;
                    composerImpl5.startReplaceGroup(1727015898);
                    Object rememberedValue7 = composerImpl5.rememberedValue();
                    if (rememberedValue7 == obj4) {
                        rememberedValue7 = new DSPHomeViewKt$GainCard$1$2$1(1, dspFormat, DspFormat.class, "minutes", "minutes(D)Ljava/lang/String;", 0, 17);
                        composerImpl5.updateRememberedValue(rememberedValue7);
                    }
                    composerImpl5.end(false);
                    ComponentsKt.LabeledSlider("Custom", doubleValue, function1, closedDoubleRange, null, 1.0d, false, (Function1) ((FunctionReferenceImpl) rememberedValue7), null, composerImpl5, 196998, 336);
                    RoundedCornerShape m129RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(10);
                    Theme theme3 = (Theme) obj6;
                    Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(SizeKt.FillWholeMaxWidth, theme3.accent, m129RoundedCornerShape0680j_4);
                    composerImpl5.startReplaceGroup(1727019005);
                    AppSettings appSettings = (AppSettings) obj5;
                    Function0 function02 = (Function0) obj7;
                    boolean changedInstance6 = composerImpl5.changedInstance(appSettings) | composerImpl5.changed(function02);
                    Object rememberedValue8 = composerImpl5.rememberedValue();
                    if (changedInstance6 || rememberedValue8 == obj4) {
                        rememberedValue8 = new LyricsViewKt$$ExternalSyntheticLambda1(appSettings, function02, parcelableSnapshotMutableDoubleState, 10);
                        composerImpl5.updateRememberedValue(rememberedValue8);
                    }
                    composerImpl5.end(false);
                    DurationKt.PlainButton((Function0) rememberedValue8, m34backgroundbw27NRU, false, m129RoundedCornerShape0680j_4, ThreadMap_jvmKt.rememberComposableLambda(-892994984, new DuplicatesViewKt$Ask$6$3(theme3, 6), composerImpl5), composerImpl5, 24576, 4);
                }
                return unit;
            case OffsetKt.Right /* 5 */:
                ColumnScopeInstance DspCard2 = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl6 = (ComposerImpl) obj2;
                int intValue6 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(DspCard2, "$this$DspCard");
                if ((intValue6 & 17) == 16 && composerImpl6.getSkipping()) {
                    composerImpl6.skipToGroupEnd();
                } else {
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl6, 48);
                    int i6 = composerImpl6.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl6.currentCompositionLocalScope();
                    Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl6, companion);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$13 = ComposeUiNode.Companion.Constructor;
                    composerImpl6.startReusableNode();
                    if (composerImpl6.inserting) {
                        composerImpl6.createNode(layoutNode$Companion$Constructor$13);
                    } else {
                        composerImpl6.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl6, rowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl6, currentCompositionLocalScope3, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl6.inserting || !Intrinsics.areEqual(composerImpl6.rememberedValue(), Integer.valueOf(i6))) {
                        Scale$$ExternalSyntheticOutline0.m(i6, composerImpl6, i6, composeUiNode$Companion$SetModifier$13);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl6, materializeModifier3, ComposeUiNode.Companion.SetModifier);
                    Theme theme4 = (Theme) obj6;
                    TextKt.m227Text4IGK_g("Presets", RowScopeInstance.INSTANCE.weight(companion, 1.0f, true), theme4.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(15, FontWeight.SemiBold, false, composerImpl6, 4), composerImpl6, 6, 0, 65528);
                    DurationKt.PlainButton((Function0) obj7, null, false, null, ThreadMap_jvmKt.rememberComposableLambda(892298728, new DuplicatesViewKt$Ask$6$3(theme4, 9), composerImpl6), composerImpl6, 24576, 14);
                    composerImpl6.startReplaceGroup(146061914);
                    AppSettings appSettings2 = (AppSettings) obj5;
                    boolean changedInstance7 = composerImpl6.changedInstance(appSettings2);
                    Object rememberedValue9 = composerImpl6.rememberedValue();
                    if (changedInstance7 || rememberedValue9 == obj4) {
                        rememberedValue9 = new DSPHomeViewKt$$ExternalSyntheticLambda21(appSettings2, 18);
                        composerImpl6.updateRememberedValue(rememberedValue9);
                    }
                    composerImpl6.end(false);
                    DurationKt.PlainButton((Function0) rememberedValue9, null, false, null, ThreadMap_jvmKt.rememberComposableLambda(889503057, new DuplicatesViewKt$Ask$6$3(theme4, 10), composerImpl6), composerImpl6, 24576, 14);
                    composerImpl6.end(true);
                    DspEntryKt.m701AdaptiveGridW1UzQ48(108, null, 8, ThreadMap_jvmKt.rememberComposableLambda(673181014, new RootViewKt$RootView$6$1$1(appSettings2, appSettings2.getSelectedPresetName(), theme4, (Function0) obj8, 3), composerImpl6), composerImpl6, 3462);
                }
                return unit;
            case OffsetKt.End /* 6 */:
                RowScope SwipeToDeleteRow2 = (RowScope) obj;
                ComposerImpl composerImpl7 = (ComposerImpl) obj2;
                int intValue7 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(SwipeToDeleteRow2, "$this$SwipeToDeleteRow");
                if ((6 & intValue7) == 0) {
                    intValue7 |= composerImpl7.changed(SwipeToDeleteRow2) ? 4 : 2;
                }
                if ((intValue7 & 19) == 18 && composerImpl7.getSkipping()) {
                    composerImpl7.skipToGroupEnd();
                } else {
                    FolderRoot folderRoot = (FolderRoot) obj5;
                    Modifier weight5 = SwipeToDeleteRow2.weight(companion, 1.0f, true);
                    composerImpl7.startReplaceGroup(1847244329);
                    Function1 function12 = (Function1) obj7;
                    boolean changed = composerImpl7.changed(function12) | composerImpl7.changed(folderRoot);
                    Object rememberedValue10 = composerImpl7.rememberedValue();
                    if (changed || rememberedValue10 == obj4) {
                        rememberedValue10 = new QueueModel$$ExternalSyntheticLambda2(function12, 16, folderRoot);
                        composerImpl7.updateRememberedValue(rememberedValue10);
                    }
                    composerImpl7.end(false);
                    ListsKt.m695ThemedRowRioW2k(folderRoot.displayName, weight5, (String) obj6, null, 0L, 0L, null, 0L, false, false, null, null, (Function1) rememberedValue10, null, ThreadMap_jvmKt.rememberComposableLambda(1160118490, new MenusKt$ThemedMenu$1((MediaLibrary) obj8, folderRoot, function12), composerImpl7), composerImpl7, 0, 24576, 12280);
                }
                return unit;
            case 7:
                BoxScope ThemedScaffold2 = (BoxScope) obj;
                ComposerImpl composerImpl8 = (ComposerImpl) obj2;
                int intValue8 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedScaffold2, "$this$ThemedScaffold");
                if ((intValue8 & 17) == 16 && composerImpl8.getSkipping()) {
                    composerImpl8.skipToGroupEnd();
                } else {
                    composerImpl8.startReplaceGroup(1333473753);
                    Color color = (Color) obj5;
                    ThemeManager themeManager = (ThemeManager) obj6;
                    boolean changed2 = composerImpl8.changed(color) | composerImpl8.changedInstance(themeManager);
                    Object rememberedValue11 = composerImpl8.rememberedValue();
                    if (changed2 || rememberedValue11 == obj4) {
                        rememberedValue11 = new MP4TagWriter$$ExternalSyntheticLambda0(color, themeManager, (MutableState) obj7, (MutableState) obj8, 8);
                        composerImpl8.updateRememberedValue(rememberedValue11);
                    }
                    composerImpl8.end(false);
                    ListsKt.ThemedList(null, null, null, false, null, (Function1) rememberedValue11, composerImpl8, 0, 31);
                }
                return unit;
            case 8:
                LazyItemScopeImpl item = (LazyItemScopeImpl) obj;
                ComposerImpl composerImpl9 = (ComposerImpl) obj2;
                int intValue9 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(item, "$this$item");
                if ((intValue9 & 17) == 16 && composerImpl9.getSkipping()) {
                    composerImpl9.skipToGroupEnd();
                } else {
                    ArrayList plus = CollectionsKt.plus((Collection) Dimension.listOf(null), (Iterable) obj5);
                    composerImpl9.startReplaceGroup(-1683036592);
                    AutoTagModel autoTagModel = (AutoTagModel) obj7;
                    boolean changedInstance8 = composerImpl9.changedInstance(autoTagModel);
                    Object rememberedValue12 = composerImpl9.rememberedValue();
                    if (changedInstance8 || rememberedValue12 == obj4) {
                        rememberedValue12 = new AutoTagViewKt$AutoTagView$4$1$1$2$$ExternalSyntheticLambda0(autoTagModel, 1);
                        composerImpl9.updateRememberedValue(rememberedValue12);
                    }
                    Function1 function13 = (Function1) rememberedValue12;
                    composerImpl9.end(false);
                    Modifier m94paddingqDBjuR0$default = OffsetKt.m94paddingqDBjuR0$default(OffsetKt.m92paddingVpY3zN4$default(companion, ListsKt.ListHorizontalInset, 0.0f, 2), 0.0f, 2, 0.0f, 22, 5);
                    composerImpl9.startReplaceGroup(-1683031203);
                    Map map = (Map) obj8;
                    boolean changedInstance9 = composerImpl9.changedInstance(map);
                    Object rememberedValue13 = composerImpl9.rememberedValue();
                    if (changedInstance9 || rememberedValue13 == obj4) {
                        rememberedValue13 = new DiskLruCache$$ExternalSyntheticLambda0(21, map);
                        composerImpl9.updateRememberedValue(rememberedValue13);
                    }
                    composerImpl9.end(false);
                    DurationKt.SegmentedPicker(plus, (LookupSource) obj6, function13, m94paddingqDBjuR0$default, false, (Function1) rememberedValue13, composerImpl9, 3072, 16);
                }
                return unit;
            case OffsetKt.Start /* 9 */:
                return invoke$com$sonora$player$ui$tags$CoverPickerViewKt$CoverPickerView$3$1$1$1(obj, obj2, obj3);
            default:
                ColumnScopeInstance ThemedSheet = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl10 = (ComposerImpl) obj2;
                int intValue10 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedSheet, "$this$ThemedSheet");
                if ((intValue10 & 6) == 0) {
                    intValue10 |= composerImpl10.changed(ThemedSheet) ? 4 : 2;
                }
                if ((intValue10 & 19) == 18 && composerImpl10.getSkipping()) {
                    composerImpl10.skipToGroupEnd();
                } else {
                    Function0 function03 = (Function0) composerImpl10.consume(SonoraThemeKt.LocalDismiss);
                    weight = ThemedSheet.weight(companion, true);
                    Modifier imePadding = OffsetKt.imePadding(weight.then(SizeKt.FillWholeMaxWidth));
                    MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                    int i7 = composerImpl10.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope4 = composerImpl10.currentCompositionLocalScope();
                    Modifier materializeModifier4 = Actual_jvmKt.materializeModifier(composerImpl10, imePadding);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$14 = ComposeUiNode.Companion.Constructor;
                    composerImpl10.startReusableNode();
                    if (composerImpl10.inserting) {
                        composerImpl10.createNode(layoutNode$Companion$Constructor$14);
                    } else {
                        composerImpl10.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl10, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl10, currentCompositionLocalScope4, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl10.inserting || !Intrinsics.areEqual(composerImpl10.rememberedValue(), Integer.valueOf(i7))) {
                        Scale$$ExternalSyntheticOutline0.m(i7, composerImpl10, i7, composeUiNode$Companion$SetModifier$14);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl10, materializeModifier4, ComposeUiNode.Companion.SetModifier);
                    State state2 = (State) obj8;
                    List list = (List) state2.getValue();
                    composerImpl10.startReplaceGroup(1813682254);
                    ManagedActivityResultLauncher managedActivityResultLauncher = (ManagedActivityResultLauncher) obj7;
                    boolean changedInstance10 = composerImpl10.changedInstance(managedActivityResultLauncher);
                    Object rememberedValue14 = composerImpl10.rememberedValue();
                    if (changedInstance10 || rememberedValue14 == obj4) {
                        rememberedValue14 = new BitmapFactoryDecoder$$ExternalSyntheticLambda0(i2, managedActivityResultLauncher);
                        composerImpl10.updateRememberedValue(rememberedValue14);
                    }
                    composerImpl10.end(false);
                    ContextScope contextScope = (ContextScope) obj6;
                    TagEditorModel tagEditorModel = (TagEditorModel) obj5;
                    Collections.TagEditorForm(tagEditorModel, list, contextScope, (Function0) rememberedValue14, composerImpl10, 0);
                    composerImpl10.startReplaceGroup(1813687431);
                    if (tagEditorModel.isSaving()) {
                        Collections.SavingOverlay(tagEditorModel, (List) state2.getValue(), composerImpl10, 0);
                    }
                    composerImpl10.end(false);
                    composerImpl10.end(true);
                    composerImpl10.startReplaceGroup(653863170);
                    boolean booleanValue = ((Boolean) tagEditorModel.showAutoTag$delegate.getValue()).booleanValue();
                    boolean z = tagEditorModel.isBatch;
                    SnapshotStateMap snapshotStateMap = tagEditorModel.values;
                    if (booleanValue) {
                        composerImpl10.startReplaceGroup(653864327);
                        Object rememberedValue15 = composerImpl10.rememberedValue();
                        if (rememberedValue15 == obj4) {
                            Regex regex = TagEditorLogic.plainInteger;
                            PersistentMap persistentMap = snapshotStateMap.getReadable$runtime_release().map;
                            Track track2 = (Track) CollectionsKt.firstOrNull((List) state2.getValue());
                            rememberedValue15 = TagEditorLogic.autoTagQuery(persistentMap, z, track2 != null ? track2.getFileName() : "");
                            composerImpl10.updateRememberedValue(rememberedValue15);
                        }
                        String str3 = (String) rememberedValue15;
                        Object m2 = ErrorCode$EnumUnboxingLocalUtility.m(653869604, composerImpl10, false);
                        if (m2 == obj4) {
                            Regex regex2 = TagEditorLogic.plainInteger;
                            PersistentMap values = snapshotStateMap.getReadable$runtime_release().map;
                            Intrinsics.checkNotNullParameter(values, "values");
                            if (z) {
                                String firstNonEmpty = TagEditorLogic.firstNonEmpty(values.get(TagEditorField.albumArtist), values.get(TagEditorField.artist));
                                String str4 = (String) values.get(TagEditorField.album);
                                if (str4 == null) {
                                    str4 = "";
                                }
                                lookupHint = new LookupHint(firstNonEmpty, "", str4);
                            } else {
                                String str5 = (String) values.get(TagEditorField.title);
                                if (str5 == null) {
                                    str5 = "";
                                }
                                String obj10 = StringsKt.trim(str5).toString();
                                if (obj10.length() == 0) {
                                    lookupHint = null;
                                } else {
                                    String str6 = (String) values.get(TagEditorField.artist);
                                    if (str6 == null) {
                                        str6 = "";
                                    }
                                    String str7 = (String) values.get(TagEditorField.album);
                                    if (str7 == null) {
                                        str7 = "";
                                    }
                                    lookupHint = new LookupHint(str6, obj10, str7);
                                }
                            }
                            composerImpl10.updateRememberedValue(lookupHint);
                            m2 = lookupHint;
                        }
                        LookupHint lookupHint2 = (LookupHint) m2;
                        composerImpl10.end(false);
                        composerImpl10.startReplaceGroup(653875802);
                        boolean changedInstance11 = composerImpl10.changedInstance(tagEditorModel) | composerImpl10.changedInstance(contextScope);
                        Object rememberedValue16 = composerImpl10.rememberedValue();
                        if (changedInstance11 || rememberedValue16 == obj4) {
                            rememberedValue16 = new LoudnessAnalyzer$$ExternalSyntheticLambda1(tagEditorModel, 1, contextScope);
                            composerImpl10.updateRememberedValue(rememberedValue16);
                        }
                        Function2 function2 = (Function2) rememberedValue16;
                        composerImpl10.end(false);
                        composerImpl10.startReplaceGroup(653879093);
                        boolean changedInstance12 = composerImpl10.changedInstance(tagEditorModel);
                        Object rememberedValue17 = composerImpl10.rememberedValue();
                        if (changedInstance12 || rememberedValue17 == obj4) {
                            rememberedValue17 = new TagEditorViewKt$TagEditorView$3$$ExternalSyntheticLambda2(tagEditorModel, 0);
                            composerImpl10.updateRememberedValue(rememberedValue17);
                        }
                        composerImpl10.end(false);
                        DurationKt.AutoTagView(str3, tagEditorModel.isBatch, lookupHint2, function2, (Function0) rememberedValue17, composerImpl10, 390);
                    }
                    composerImpl10.end(false);
                    composerImpl10.startReplaceGroup(653881476);
                    if (((Boolean) tagEditorModel.showCoverPicker$delegate.getValue()).booleanValue()) {
                        Track track3 = (Track) CollectionsKt.firstOrNull((List) state2.getValue());
                        composerImpl10.startReplaceGroup(653884022);
                        Object rememberedValue18 = composerImpl10.rememberedValue();
                        if (rememberedValue18 == obj4) {
                            Regex regex3 = TagEditorLogic.plainInteger;
                            String[] strArr = new String[3];
                            strArr[0] = snapshotStateMap.get(TagEditorField.albumArtist);
                            strArr[1] = snapshotStateMap.get(TagEditorField.artist);
                            i = 2;
                            strArr[2] = track3 != null ? track3.getEffectiveAlbumArtist() : null;
                            rememberedValue18 = TagEditorLogic.firstNonEmpty(strArr);
                            composerImpl10.updateRememberedValue(rememberedValue18);
                        } else {
                            i = 2;
                        }
                        String str8 = (String) rememberedValue18;
                        Object m3 = ErrorCode$EnumUnboxingLocalUtility.m(653891795, composerImpl10, false);
                        if (m3 == obj4) {
                            Regex regex4 = TagEditorLogic.plainInteger;
                            String[] strArr2 = new String[i];
                            strArr2[0] = snapshotStateMap.get(TagEditorField.album);
                            strArr2[1] = track3 != null ? track3.album : null;
                            m3 = TagEditorLogic.firstNonEmpty(strArr2);
                            composerImpl10.updateRememberedValue(m3);
                        }
                        String str9 = (String) m3;
                        Object m4 = ErrorCode$EnumUnboxingLocalUtility.m(653895640, composerImpl10, false);
                        if (m4 == obj4) {
                            Regex regex5 = TagEditorLogic.plainInteger;
                            m4 = TagEditorLogic.autoTagQuery(snapshotStateMap.getReadable$runtime_release().map, z, track3 != null ? track3.getFileName() : "");
                            composerImpl10.updateRememberedValue(m4);
                        }
                        String str10 = (String) m4;
                        composerImpl10.end(false);
                        composerImpl10.startReplaceGroup(653903586);
                        boolean changedInstance13 = composerImpl10.changedInstance(tagEditorModel) | composerImpl10.changedInstance(contextScope);
                        Object rememberedValue19 = composerImpl10.rememberedValue();
                        if (changedInstance13 || rememberedValue19 == obj4) {
                            rememberedValue19 = new QueueModel$$ExternalSyntheticLambda2(tagEditorModel, 18, contextScope);
                            composerImpl10.updateRememberedValue(rememberedValue19);
                        }
                        Function1 function14 = (Function1) rememberedValue19;
                        composerImpl10.end(false);
                        composerImpl10.startReplaceGroup(653906265);
                        boolean changedInstance14 = composerImpl10.changedInstance(tagEditorModel);
                        Object rememberedValue20 = composerImpl10.rememberedValue();
                        if (changedInstance14 || rememberedValue20 == obj4) {
                            rememberedValue20 = new TagEditorViewKt$TagEditorView$3$$ExternalSyntheticLambda2(tagEditorModel, 6);
                            composerImpl10.updateRememberedValue(rememberedValue20);
                        }
                        composerImpl10.end(false);
                        CloseableKt.CoverPickerView(str8, str9, str10, function14, (Function0) rememberedValue20, composerImpl10, 438);
                    }
                    composerImpl10.end(false);
                    String str11 = (String) tagEditorModel.validationMessage$delegate.getValue();
                    composerImpl10.startReplaceGroup(653908905);
                    if (str11 != null) {
                        composerImpl10.startReplaceGroup(1813739929);
                        boolean changedInstance15 = composerImpl10.changedInstance(tagEditorModel);
                        Object rememberedValue21 = composerImpl10.rememberedValue();
                        if (changedInstance15 || rememberedValue21 == obj4) {
                            rememberedValue21 = new TagEditorViewKt$TagEditorView$3$$ExternalSyntheticLambda2(tagEditorModel, 7);
                            composerImpl10.updateRememberedValue(rememberedValue21);
                        }
                        composerImpl10.end(false);
                        DialogsKt.ThemedAlert("Check the numbers", str11, null, (Function0) rememberedValue21, composerImpl10, 6, 4);
                    }
                    composerImpl10.end(false);
                    String str12 = (String) tagEditorModel.summaryMessage$delegate.getValue();
                    if (str12 != null) {
                        String str13 = (String) tagEditorModel.summaryTitle$delegate.getValue();
                        composerImpl10.startReplaceGroup(1813747044);
                        boolean changed3 = composerImpl10.changed(function03);
                        Object rememberedValue22 = composerImpl10.rememberedValue();
                        if (changed3 || rememberedValue22 == obj4) {
                            rememberedValue22 = new MenusKt$$ExternalSyntheticLambda8(function03, 5);
                            composerImpl10.updateRememberedValue(rememberedValue22);
                        }
                        composerImpl10.end(false);
                        List listOf = Dimension.listOf(new AlertButton("OK", null, (Function0) rememberedValue22, 6));
                        composerImpl10.startReplaceGroup(1813748950);
                        boolean changedInstance16 = composerImpl10.changedInstance(tagEditorModel);
                        Object rememberedValue23 = composerImpl10.rememberedValue();
                        if (changedInstance16 || rememberedValue23 == obj4) {
                            rememberedValue23 = new TagEditorViewKt$TagEditorView$3$$ExternalSyntheticLambda2(tagEditorModel, 8);
                            composerImpl10.updateRememberedValue(rememberedValue23);
                        }
                        composerImpl10.end(false);
                        DialogsKt.ThemedAlert(str13, str12, listOf, (Function0) rememberedValue23, composerImpl10, 0, 0);
                    }
                }
                return unit;
        }
    }

    public BrowseViewsKt$AlbumsView$3(Playlist playlist, Navigator navigator, MediaLibrary mediaLibrary, MutableState mutableState) {
        this.$r8$classId = 1;
        this.$theme = playlist;
        this.$nav = navigator;
        this.$albums$delegate = mediaLibrary;
        this.$gridMode$delegate = mutableState;
    }

    public BrowseViewsKt$AlbumsView$3(Track track, Theme theme, ArrayList arrayList, MutableState mutableState) {
        this.$r8$classId = 3;
        this.$nav = track;
        this.$theme = theme;
        this.$albums$delegate = arrayList;
        this.$gridMode$delegate = mutableState;
    }

    public BrowseViewsKt$AlbumsView$3(Theme theme, AppSettings appSettings, Function0 function0, ParcelableSnapshotMutableDoubleState parcelableSnapshotMutableDoubleState) {
        this.$r8$classId = 4;
        this.$theme = theme;
        this.$nav = appSettings;
        this.$gridMode$delegate = function0;
        this.$albums$delegate = parcelableSnapshotMutableDoubleState;
    }

    public /* synthetic */ BrowseViewsKt$AlbumsView$3(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$r8$classId = i;
        this.$nav = obj;
        this.$theme = obj2;
        this.$gridMode$delegate = obj3;
        this.$albums$delegate = obj4;
    }

    public BrowseViewsKt$AlbumsView$3(String str, String str2, Theme theme, String str3) {
        this.$r8$classId = 9;
        this.$nav = str;
        this.$gridMode$delegate = str2;
        this.$theme = theme;
        this.$albums$delegate = str3;
    }
}
