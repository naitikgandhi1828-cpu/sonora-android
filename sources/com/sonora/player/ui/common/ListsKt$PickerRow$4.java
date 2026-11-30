package com.sonora.player.ui.common;

import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt$scroll$2;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import coil.ImageLoaders;
import coil.size.Dimension;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.ui.browse.StorageGate;
import com.sonora.player.ui.player.TrackInfoViewKt$$ExternalSyntheticLambda1;
import kotlin.Function;
import kotlin.Unit;
import kotlin.enums.EnumEntriesList;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import okio.Okio;

/* loaded from: classes.dex */
public final class ListsKt$PickerRow$4 implements Function3 {
    public final /* synthetic */ boolean $asDialog;
    public final /* synthetic */ Function $onSelect;
    public final /* synthetic */ MutableState $open$delegate;
    public final /* synthetic */ Object $optionIcon;
    public final /* synthetic */ Object $optionLabel;
    public final /* synthetic */ Object $options;
    public final /* synthetic */ int $r8$classId = 1;
    public final /* synthetic */ Object $selected;
    public final /* synthetic */ Object $theme;

    public ListsKt$PickerRow$4(boolean z, State state, ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState, MutableState mutableState2, Function0 function0, MediaLibrary mediaLibrary, MutableState mutableState3) {
        this.$asDialog = z;
        this.$options = state;
        this.$optionLabel = managedActivityResultLauncher;
        this.$open$delegate = mutableState;
        this.$optionIcon = mutableState2;
        this.$onSelect = function0;
        this.$selected = mediaLibrary;
        this.$theme = mutableState3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x01cd, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r9.rememberedValue(), java.lang.Integer.valueOf(r14)) == false) goto L45;
     */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object obj4;
        long Color;
        Modifier composed;
        Unit unit = Unit.INSTANCE;
        Object obj5 = this.$theme;
        Object obj6 = this.$selected;
        Object obj7 = this.$optionIcon;
        MutableState mutableState = this.$open$delegate;
        Object obj8 = this.$optionLabel;
        boolean z = this.$asDialog;
        Object obj9 = this.$onSelect;
        Object obj10 = this.$options;
        int i = 1;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                RowScope ThemedRow = (RowScope) obj;
                ComposerImpl composerImpl = (ComposerImpl) obj2;
                int intValue = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedRow, "$this$ThemedRow");
                if ((intValue & 17) != 16 || !composerImpl.getSkipping()) {
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                    int i2 = composerImpl.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, companion);
                    ComposeUiNode.Companion.getClass();
                    Function0 function0 = ComposeUiNode.Companion.Constructor;
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(function0);
                    } else {
                        composerImpl.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
                    AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$12);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (!composerImpl.inserting) {
                        obj4 = obj7;
                        break;
                    } else {
                        obj4 = obj7;
                    }
                    Scale$$ExternalSyntheticOutline0.m(i2, composerImpl, i2, composeUiNode$Companion$SetModifier$13);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetModifier;
                    AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, composeUiNode$Companion$SetModifier$14);
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
                    int i3 = composerImpl.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
                    Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, companion);
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(function0);
                    } else {
                        composerImpl.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$12);
                    if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i3))) {
                        Scale$$ExternalSyntheticOutline0.m(i3, composerImpl, i3, composeUiNode$Companion$SetModifier$13);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, composeUiNode$Companion$SetModifier$14);
                    Function1 function1 = (Function1) obj8;
                    Object obj11 = (Enum) obj6;
                    Theme theme = (Theme) obj5;
                    TextKt.m227Text4IGK_g((String) function1.invoke(obj11), SizeKt.m108widthInVpY3zN4(companion, Float.NaN, 190), theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(14, null, false, composerImpl, 6), composerImpl, 48, 3120, 55288);
                    OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(2));
                    Color = ColorKt.Color(Color.m319getRedimpl(r4), Color.m318getGreenimpl(r4), Color.m316getBlueimpl(r4), 0.7f, Color.m317getColorSpaceimpl(theme.textSecondary));
                    Dimension.m657SFIcon_UE9MAk("chevron.up.chevron.down", null, 18, Color, null, composerImpl, 390, 18);
                    composerImpl.end(true);
                    composerImpl.startReplaceGroup(-874984412);
                    if (!z) {
                        boolean booleanValue = ((Boolean) mutableState.getValue()).booleanValue();
                        composerImpl.startReplaceGroup(-874982215);
                        Object rememberedValue = composerImpl.rememberedValue();
                        Object obj12 = Composer$Companion.Empty;
                        if (rememberedValue == obj12) {
                            rememberedValue = new ListsKt$$ExternalSyntheticLambda14(mutableState, 28);
                            composerImpl.updateRememberedValue(rememberedValue);
                        }
                        Function0 function02 = (Function0) rememberedValue;
                        composerImpl.end(false);
                        composerImpl.startReplaceGroup(-874981388);
                        Object obj13 = (EnumEntriesList) obj10;
                        Object obj14 = (Function1) obj4;
                        Object obj15 = (Function1) obj9;
                        boolean changedInstance = composerImpl.changedInstance(obj13) | composerImpl.changed(function1) | composerImpl.changed(obj14) | composerImpl.changedInstance(obj11) | composerImpl.changed(obj15);
                        Object rememberedValue2 = composerImpl.rememberedValue();
                        if (changedInstance || rememberedValue2 == obj12) {
                            rememberedValue2 = new TrackInfoViewKt$$ExternalSyntheticLambda1(obj13, function1, obj14, obj11, obj15, 1);
                            composerImpl.updateRememberedValue(rememberedValue2);
                        }
                        composerImpl.end(false);
                        CloseableKt.m711ThemedMenuIBZrmw(booleanValue, function02, null, 0L, (Function1) rememberedValue2, composerImpl, 48, 12);
                    }
                    composerImpl.end(false);
                    composerImpl.end(true);
                    break;
                } else {
                    composerImpl.skipToGroupEnd();
                    break;
                }
                break;
            default:
                BoxScope ThemedScaffold = (BoxScope) obj;
                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                int intValue2 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedScaffold, "$this$ThemedScaffold");
                if ((intValue2 & 17) != 16 || !composerImpl2.getSkipping()) {
                    Function0 function03 = (Function0) obj9;
                    if (((Boolean) ((State) obj10).getValue()).booleanValue() && !z) {
                        composerImpl2.startReplaceGroup(683540982);
                        ComposableLambdaImpl rememberComposableLambda = ThreadMap_jvmKt.rememberComposableLambda(1921392794, new MenusKt$ThemedMenu$1((ManagedActivityResultLauncher) obj8, mutableState, (MutableState) obj7, i), composerImpl2);
                        StorageGate storageGate = StorageGate.INSTANCE;
                        boolean granted = StorageGate.getGranted();
                        Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                        if (granted) {
                            composerImpl2.startReplaceGroup(684074492);
                            rememberComposableLambda.invoke((Object) SonoraThemeKt.miniPlayerClearance(composerImpl2, companion2), (Object) composerImpl2, (Object) 48);
                            composerImpl2.end(false);
                        } else {
                            composerImpl2.startReplaceGroup(684167244);
                            composed = Actual_jvmKt.composed(SizeKt.FillWholeMaxSize, new ScrollKt$scroll$2(ImageKt.rememberScrollState(composerImpl2), false, null, true, true));
                            Modifier miniPlayerClearance = SonoraThemeKt.miniPlayerClearance(composerImpl2, composed);
                            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl2, 0);
                            int i4 = composerImpl2.compoundKeyHash;
                            PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl2.currentCompositionLocalScope();
                            Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl2, miniPlayerClearance);
                            ComposeUiNode.Companion.getClass();
                            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                            composerImpl2.startReusableNode();
                            if (composerImpl2.inserting) {
                                composerImpl2.createNode(layoutNode$Companion$Constructor$1);
                            } else {
                                composerImpl2.useNode();
                            }
                            AnchoredGroupPath.m237setimpl(composerImpl2, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                            AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope3, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15 = ComposeUiNode.Companion.SetCompositeKeyHash;
                            if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i4))) {
                                Scale$$ExternalSyntheticOutline0.m(i4, composerImpl2, i4, composeUiNode$Companion$SetModifier$15);
                            }
                            AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier3, ComposeUiNode.Companion.SetModifier);
                            float f = 18;
                            Okio.StorageAccessCard(function03, OffsetKt.m94paddingqDBjuR0$default(companion2, f, 6, f, 0.0f, 8), composerImpl2, 0, 0);
                            rememberComposableLambda.invoke((Object) companion2, (Object) composerImpl2, (Object) 54);
                            composerImpl2.end(true);
                            composerImpl2.end(false);
                        }
                        composerImpl2.end(false);
                        break;
                    } else {
                        composerImpl2.startReplaceGroup(684695577);
                        float f2 = 18;
                        PaddingValuesImpl paddingValuesImpl = new PaddingValuesImpl(f2, 6, f2, 24);
                        Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
                        ListsKt.ThemedScrollColumn(null, paddingValuesImpl, false, new Arrangement.SpacedAligned(22), null, ThreadMap_jvmKt.rememberComposableLambda(-731842618, new ListsKt$section$1(function03, z, (MediaLibrary) obj6, (MutableState) obj5), composerImpl2), composerImpl2, 199680, 21);
                        composerImpl2.end(false);
                        break;
                    }
                } else {
                    composerImpl2.skipToGroupEnd();
                    break;
                }
                break;
        }
        return unit;
    }

    public ListsKt$PickerRow$4(boolean z, EnumEntriesList enumEntriesList, Function1 function1, Function1 function12, Enum r6, Function1 function13, Theme theme, MutableState mutableState) {
        this.$asDialog = z;
        this.$options = enumEntriesList;
        this.$optionLabel = function1;
        this.$optionIcon = function12;
        this.$selected = r6;
        this.$onSelect = function13;
        this.$theme = theme;
        this.$open$delegate = mutableState;
    }
}
