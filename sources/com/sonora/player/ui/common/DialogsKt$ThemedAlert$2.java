package com.sonora.player.ui.common;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt$scroll$2;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.selection.ToggleableKt$toggleable$2;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.CheckboxColors;
import androidx.compose.material3.CheckboxKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import coil.ImageLoaders;
import coil.util.Bitmaps;
import coil.util.Contexts;
import coil.util.Lifecycles;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.library.DuplicateCopiesSummary;
import com.sonora.player.library.Track;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.settings.StudioReverbPreset;
import com.sonora.player.ui.browse.SongSelectionKt$BarButton$1;
import com.sonora.player.ui.player.NowPlayingMenuActions;
import com.sonora.player.ui.tags.TagEditorLogic;
import com.sonora.player.ui.tags.TagEditorModel;
import com.sonora.player.ui.tags.TagEditorViewKt$TagEditorView$3$$ExternalSyntheticLambda2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.time.DurationKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class DialogsKt$ThemedAlert$2 implements Function2 {
    public final /* synthetic */ Object $cancel;
    public final /* synthetic */ Object $others;
    public final /* synthetic */ Object $press;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ boolean $sideBySide;

    public /* synthetic */ DialogsKt$ThemedAlert$2(Object obj, boolean z, Object obj2, Object obj3, int i) {
        this.$r8$classId = i;
        this.$others = obj;
        this.$sideBySide = z;
        this.$cancel = obj2;
        this.$press = obj3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str;
        Modifier composed;
        boolean z;
        Modifier composed2;
        long j;
        long j2;
        long j3;
        long j4;
        int i;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        str = "";
        boolean z2 = this.$sideBySide;
        Object obj3 = Composer$Companion.Empty;
        Unit unit = Unit.INSTANCE;
        Object obj4 = this.$others;
        Object obj5 = this.$press;
        Object obj6 = this.$cancel;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ComposerImpl composerImpl = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    ArrayList arrayList = (ArrayList) obj4;
                    Function1 function1 = (Function1) obj5;
                    AlertButton alertButton = (AlertButton) obj6;
                    if (z2) {
                        composerImpl.startReplaceGroup(802794180);
                        AlertButton alertButton2 = (AlertButton) CollectionsKt.firstOrNull(arrayList);
                        if (alertButton2 != null) {
                            alertButton = alertButton2;
                        }
                        if (alertButton != null) {
                            DialogsKt.AlertTextButton(alertButton, true, function1, composerImpl, 48);
                        }
                        composerImpl.end(false);
                    } else {
                        composerImpl.startReplaceGroup(802962603);
                        FillElement fillElement = SizeKt.FillWholeMaxWidth;
                        ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.End, composerImpl, 48);
                        int i2 = composerImpl.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                        Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, fillElement);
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
                        if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i2))) {
                            Scale$$ExternalSyntheticOutline0.m(i2, composerImpl, i2, composeUiNode$Companion$SetModifier$1);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
                        composerImpl.startReplaceGroup(-1839746453);
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            DialogsKt.AlertTextButton((AlertButton) it.next(), false, function1, composerImpl, 48);
                        }
                        composerImpl.end(false);
                        composerImpl.startReplaceGroup(-1839743321);
                        if (alertButton != null) {
                            DialogsKt.AlertTextButton(alertButton, true, function1, composerImpl, 48);
                        }
                        composerImpl.end(false);
                        composerImpl.end(true);
                        composerImpl.end(false);
                    }
                }
                return unit;
            case 1:
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    DuplicateCopiesSummary summary = (DuplicateCopiesSummary) ((State) obj4).getValue();
                    Intrinsics.checkNotNullParameter(summary, "summary");
                    int i3 = summary.count;
                    String str2 = i3 == 1 ? "y" : "ies";
                    State state = (State) obj6;
                    ListsKt.m695ThemedRowRioW2k(i3 + " cop" + str2 + " · " + Lifecycles.getByteSize(summary.bytes), null, "Hidden behind " + ((List) state.getValue()).size() + " merged song" + (((List) state.getValue()).size() != 1 ? "s" : ""), "square.on.square", 0L, 0L, null, 0L, false, false, null, null, null, null, null, composerImpl2, 3072, 0, 32754);
                    ButtonRole buttonRole = ButtonRole.destructive;
                    boolean z3 = this.$sideBySide;
                    boolean z4 = true ^ z3;
                    composerImpl2.startReplaceGroup(-2140985336);
                    Object rememberedValue = composerImpl2.rememberedValue();
                    if (rememberedValue == obj3) {
                        rememberedValue = new ListsKt$$ExternalSyntheticLambda14((MutableState) obj5, 15);
                        composerImpl2.updateRememberedValue(rememberedValue);
                    }
                    composerImpl2.end(false);
                    ListsKt.ButtonRow("Delete All Duplicate Copies", null, "trash", buttonRole, z4, z3, null, (Function0) rememberedValue, composerImpl2, 12586374, 66);
                }
                return unit;
            case 2:
                ComposerImpl composerImpl3 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    composed = Actual_jvmKt.composed(SizeKt.m99heightInVpY3zN4$default(companion, 0.0f, 420, 1), new ScrollKt$scroll$2(ImageKt.rememberScrollState(composerImpl3), false, null, true, true));
                    ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl3, 0);
                    int i4 = composerImpl3.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl3.currentCompositionLocalScope();
                    Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl3, composed);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
                    composerImpl3.startReusableNode();
                    if (composerImpl3.inserting) {
                        composerImpl3.createNode(layoutNode$Companion$Constructor$12);
                    } else {
                        composerImpl3.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetMeasurePolicy;
                    AnchoredGroupPath.m237setimpl(composerImpl3, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$12);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$13);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl3.inserting || !Intrinsics.areEqual(composerImpl3.rememberedValue(), Integer.valueOf(i4))) {
                        Scale$$ExternalSyntheticOutline0.m(i4, composerImpl3, i4, composeUiNode$Companion$SetModifier$14);
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15 = ComposeUiNode.Companion.SetModifier;
                    AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier2, composeUiNode$Companion$SetModifier$15);
                    TextKt.m227Text4IGK_g((String) obj4, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(14, null, false, composerImpl3, 6), composerImpl3, 0, 0, 65534);
                    composerImpl3.startReplaceGroup(-1122918154);
                    if (z2) {
                        Modifier m94paddingqDBjuR0$default = OffsetKt.m94paddingqDBjuR0$default(SizeKt.FillWholeMaxWidth, 0.0f, 12, 0.0f, 0.0f, 13);
                        MutableState mutableState = (MutableState) obj6;
                        boolean booleanValue = ((Boolean) mutableState.getValue()).booleanValue();
                        Role role = new Role(1);
                        composerImpl3.startReplaceGroup(-1122910764);
                        Object rememberedValue2 = composerImpl3.rememberedValue();
                        if (rememberedValue2 == obj3) {
                            rememberedValue2 = new DialogsKt$$ExternalSyntheticLambda11(mutableState, 6);
                            composerImpl3.updateRememberedValue(rememberedValue2);
                        }
                        composerImpl3.end(false);
                        composed2 = Actual_jvmKt.composed(m94paddingqDBjuR0$default, new ToggleableKt$toggleable$2(booleanValue, true, role, (Function1) rememberedValue2));
                        RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl3, 48);
                        int i5 = composerImpl3.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl3.currentCompositionLocalScope();
                        Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl3, composed2);
                        composerImpl3.startReusableNode();
                        if (composerImpl3.inserting) {
                            composerImpl3.createNode(layoutNode$Companion$Constructor$12);
                        } else {
                            composerImpl3.useNode();
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl3, rowMeasurePolicy, composeUiNode$Companion$SetModifier$12);
                        AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope3, composeUiNode$Companion$SetModifier$13);
                        if (composerImpl3.inserting || !Intrinsics.areEqual(composerImpl3.rememberedValue(), Integer.valueOf(i5))) {
                            Scale$$ExternalSyntheticOutline0.m(i5, composerImpl3, i5, composeUiNode$Companion$SetModifier$14);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier3, composeUiNode$Companion$SetModifier$15);
                        boolean booleanValue2 = ((Boolean) mutableState.getValue()).booleanValue();
                        Theme theme = (Theme) obj5;
                        long destructive = Contexts.getDestructive(theme);
                        long j5 = Color.Unspecified;
                        CheckboxColors defaultCheckboxColors$material3_release = DividerKt.getDefaultCheckboxColors$material3_release((ColorScheme) composerImpl3.consume(ColorSchemeKt.LocalColorScheme));
                        long j6 = Color.Transparent;
                        if (j5 != 16) {
                            j = j5;
                            j2 = j;
                        } else {
                            j = j5;
                            j2 = defaultCheckboxColors$material3_release.checkedCheckmarkColor;
                        }
                        if (j6 != 16) {
                            j3 = j6;
                            j4 = j3;
                        } else {
                            j3 = j6;
                            j4 = defaultCheckboxColors$material3_release.uncheckedCheckmarkColor;
                        }
                        long j7 = destructive != 16 ? destructive : defaultCheckboxColors$material3_release.checkedBoxColor;
                        long j8 = j6 != 16 ? j3 : defaultCheckboxColors$material3_release.uncheckedBoxColor;
                        long j9 = j5 != 16 ? j : defaultCheckboxColors$material3_release.disabledCheckedBoxColor;
                        long j10 = j6 != 16 ? j3 : defaultCheckboxColors$material3_release.disabledUncheckedBoxColor;
                        long j11 = j5 != 16 ? j : defaultCheckboxColors$material3_release.disabledIndeterminateBoxColor;
                        if (destructive == 16) {
                            destructive = defaultCheckboxColors$material3_release.checkedBorderColor;
                        }
                        long j12 = destructive;
                        long j13 = theme.textSecondary;
                        if (j13 == 16) {
                            j13 = defaultCheckboxColors$material3_release.uncheckedBorderColor;
                        }
                        CheckboxKt.Checkbox(booleanValue2, null, false, new CheckboxColors(j2, j4, j7, j8, j9, j10, j11, j12, j13, j5 != 16 ? j : defaultCheckboxColors$material3_release.disabledBorderColor, j5 != 16 ? j : defaultCheckboxColors$material3_release.disabledUncheckedBorderColor, j5 != 16 ? j : defaultCheckboxColors$material3_release.disabledIndeterminateBorderColor), null, composerImpl3, 48);
                        OffsetKt.Spacer(composerImpl3, SizeKt.m107width3ABfNKs(10));
                        TextKt.m227Text4IGK_g("Also move to the Bin in Google Drive", null, theme.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(15, null, false, composerImpl3, 6), composerImpl3, 6, 0, 65530);
                        z = true;
                        composerImpl3.end(true);
                    } else {
                        z = true;
                    }
                    composerImpl3.end(false);
                    composerImpl3.end(z);
                }
                return unit;
            case 3:
                ComposerImpl composerImpl4 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl4.getSkipping()) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    for (StudioReverbPreset studioReverbPreset : StudioReverbPreset.all) {
                        boolean areEqual = Intrinsics.areEqual((String) obj4, studioReverbPreset.name);
                        Theme theme2 = (Theme) obj6;
                        long m665getContentOnTop8_81llA = areEqual ? Contexts.m665getContentOnTop8_81llA(theme2.accent) : theme2.textPrimary;
                        RoundedCornerShape m129RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(10);
                        Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(companion, areEqual ? theme2.accent : theme2.surfaceElevated, m129RoundedCornerShape0680j_4);
                        composerImpl4.startReplaceGroup(-1825274850);
                        Object obj7 = (AppSettings) obj5;
                        boolean changedInstance = composerImpl4.changedInstance(obj7) | composerImpl4.changed(studioReverbPreset);
                        Object rememberedValue3 = composerImpl4.rememberedValue();
                        if (changedInstance || rememberedValue3 == obj3) {
                            rememberedValue3 = new MenusKt$$ExternalSyntheticLambda0(obj7, 28, studioReverbPreset);
                            composerImpl4.updateRememberedValue(rememberedValue3);
                        }
                        composerImpl4.end(false);
                        DurationKt.PlainButton((Function0) rememberedValue3, m34backgroundbw27NRU, this.$sideBySide, m129RoundedCornerShape0680j_4, ThreadMap_jvmKt.rememberComposableLambda(1281790473, new SongSelectionKt$BarButton$1(studioReverbPreset, m665getContentOnTop8_81llA, areEqual, (Theme) obj6), composerImpl4), composerImpl4, 24576, 0);
                    }
                }
                return unit;
            case 4:
                ComposerImpl composerImpl5 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl5.getSkipping()) {
                    composerImpl5.skipToGroupEnd();
                } else {
                    Bitmaps.Header((Track) obj4, this.$sideBySide, (NowPlayingMenuActions) obj6, (Function0) obj5, composerImpl5, 384);
                }
                return unit;
            default:
                ComposerImpl composerImpl6 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl6.getSkipping()) {
                    composerImpl6.skipToGroupEnd();
                } else {
                    Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(SizeKt.FillWholeMaxWidth, 16, 10);
                    Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
                    ColumnMeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(3), Alignment.Companion.Start, composerImpl6, 6);
                    int i6 = composerImpl6.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope4 = composerImpl6.currentCompositionLocalScope();
                    Modifier materializeModifier4 = Actual_jvmKt.materializeModifier(composerImpl6, m91paddingVpY3zN4);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$13 = ComposeUiNode.Companion.Constructor;
                    composerImpl6.startReusableNode();
                    if (composerImpl6.inserting) {
                        composerImpl6.createNode(layoutNode$Companion$Constructor$13);
                    } else {
                        composerImpl6.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl6, columnMeasurePolicy3, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl6, currentCompositionLocalScope4, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$16 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl6.inserting || !Intrinsics.areEqual(composerImpl6.rememberedValue(), Integer.valueOf(i6))) {
                        Scale$$ExternalSyntheticOutline0.m(i6, composerImpl6, i6, composeUiNode$Companion$SetModifier$16);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl6, materializeModifier4, ComposeUiNode.Companion.SetModifier);
                    List tracks = (List) obj6;
                    if (z2) {
                        str = ErrorCode$EnumUnboxingLocalUtility.m(" songs", tracks.size());
                    } else {
                        Track track = (Track) CollectionsKt.firstOrNull(tracks);
                        if (track != null) {
                            str = track.getFileName();
                        }
                    }
                    Theme theme3 = (Theme) obj5;
                    TextKt.m227Text4IGK_g(str, null, theme3.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, TextStyle.m530copyp1EtxEg$default(ImageLoaders.getSubheadline(composerImpl6), 0L, 0L, FontWeight.SemiBold, null, null, 0L, 0, 0L, null, null, 16777211), composerImpl6, 0, 3120, 55290);
                    composerImpl6.startReplaceGroup(-1649017299);
                    boolean changed = composerImpl6.changed(tracks);
                    Object rememberedValue4 = composerImpl6.rememberedValue();
                    if (changed || rememberedValue4 == obj3) {
                        Regex regex = TagEditorLogic.plainInteger;
                        Intrinsics.checkNotNullParameter(tracks, "tracks");
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(tracks, 10));
                        Iterator it2 = tracks.iterator();
                        while (it2.hasNext()) {
                            String upperCase = ((Track) it2.next()).fileExtension.toUpperCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                            arrayList2.add(upperCase);
                        }
                        List sorted = CollectionsKt.sorted(CollectionsKt.toSet(arrayList2));
                        ArrayList arrayList3 = new ArrayList();
                        if (!sorted.isEmpty()) {
                            arrayList3.add(CollectionsKt.joinToString$default(sorted, ", ", null, null, null, 62));
                        }
                        if (tracks.isEmpty()) {
                            i = 0;
                        } else {
                            Iterator it3 = tracks.iterator();
                            i = 0;
                            while (it3.hasNext()) {
                                if (((Track) it3.next()).isCueTrack() && (i = i + 1) < 0) {
                                    CollectionsKt__CollectionsKt.throwCountOverflow();
                                    throw null;
                                }
                            }
                        }
                        if (i > 0) {
                            arrayList3.add(i == tracks.size() ? "cue sheet" : ErrorCode$EnumUnboxingLocalUtility.m(" from cue sheets", i));
                        }
                        rememberedValue4 = CollectionsKt.joinToString$default(arrayList3, " · ", null, null, null, 62);
                        composerImpl6.updateRememberedValue(rememberedValue4);
                    }
                    composerImpl6.end(false);
                    TextKt.m227Text4IGK_g((String) rememberedValue4, null, theme3.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.getCaption(composerImpl6), composerImpl6, 0, 0, 65530);
                    composerImpl6.end(true);
                    composerImpl6.startReplaceGroup(784281681);
                    TagEditorModel tagEditorModel = (TagEditorModel) obj4;
                    boolean changedInstance2 = composerImpl6.changedInstance(tagEditorModel);
                    Object rememberedValue5 = composerImpl6.rememberedValue();
                    if (changedInstance2 || rememberedValue5 == obj3) {
                        rememberedValue5 = new TagEditorViewKt$TagEditorView$3$$ExternalSyntheticLambda2(tagEditorModel, 1);
                        composerImpl6.updateRememberedValue(rememberedValue5);
                    }
                    composerImpl6.end(false);
                    ListsKt.ButtonRow("Auto-fill from Internet", null, "wand.and.stars", null, false, false, null, (Function0) rememberedValue5, composerImpl6, 390, 122);
                }
                return unit;
        }
    }

    public DialogsKt$ThemedAlert$2(String str, Theme theme, AppSettings appSettings, boolean z) {
        this.$r8$classId = 3;
        this.$others = str;
        this.$cancel = theme;
        this.$press = appSettings;
        this.$sideBySide = z;
    }

    public /* synthetic */ DialogsKt$ThemedAlert$2(boolean z, Object obj, Object obj2, Object obj3, int i) {
        this.$r8$classId = i;
        this.$sideBySide = z;
        this.$others = obj;
        this.$cancel = obj2;
        this.$press = obj3;
    }
}
