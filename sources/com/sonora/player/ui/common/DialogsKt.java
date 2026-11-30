package com.sonora.player.ui.common;

import androidx.collection.internal.Lock;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransitionImpl;
import androidx.compose.animation.ExitTransitionImpl;
import androidx.compose.animation.Scale;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.Slide;
import androidx.compose.animation.TransitionData;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.VisibilityThresholdsKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.FlowMeasurePolicy$maxMainAxisIntrinsicItemSize$1;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.CacheDrawScope$onDrawBehind$1;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.window.DialogProperties;
import androidx.media3.extractor.ts.TsUtil;
import coil.ImageLoaders;
import coil.disk.DiskLruCache$$ExternalSyntheticLambda0;
import coil.size.Dimension;
import coil.util.Collections;
import coil.util.Contexts;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.tags.ID3TagWriter$$ExternalSyntheticLambda3;
import com.sonora.player.ui.common.MenusKt$ThemedMenu$1;
import com.sonora.player.ui.dsp.EqualizerViewKt$BandDetail$2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlin.time.DurationKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public abstract class DialogsKt {
    public static final ArrayList HueStops;

    static {
        IntRange intRange = new IntRange(0, 6, 1);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRange, 10));
        IntProgressionIterator it = intRange.iterator();
        while (it.hasNext) {
            int nextInt = it.nextInt();
            int i = Color.$r8$clinit;
            arrayList.add(new Color(Contexts.hsb$default(nextInt / 6.0f, 1.0f, 1.0f)));
        }
        HueStops = arrayList;
    }

    public static final void AlertTextButton(AlertButton alertButton, boolean z, Function1 function1, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(2130427484);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(alertButton) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changedInstance(function1) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            String str = alertButton.label;
            composerImpl.startReplaceGroup(-557197523);
            boolean z2 = false;
            boolean z3 = ((i2 & 14) == 4) | ((i2 & 896) == 256);
            Object rememberedValue = composerImpl.rememberedValue();
            if (z3 || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new DialogsKt$$ExternalSyntheticLambda1(function1, alertButton, 2);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            composerImpl.end(false);
            ButtonRole buttonRole = ButtonRole.destructive;
            ButtonRole buttonRole2 = alertButton.role;
            if (z && buttonRole2 != buttonRole) {
                z2 = true;
            }
            DurationKt.m738ToolbarTextButtonV9fs2A(str, function0, null, z2, alertButton.enabled, buttonRole2 == buttonRole ? Contexts.getDestructive(theme) : theme.accent, composerImpl, 0, 4);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DialogsKt$$ExternalSyntheticLambda4(alertButton, z, function1, i, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* renamed from: ColorPickerDialog-yWKOrZg, reason: not valid java name */
    public static final void m688ColorPickerDialogyWKOrZg(final long j, final Function1 onColorChange, final Function0 onDismissRequest, final String str, String str2, ComposerImpl composerImpl, final int i) {
        int i2;
        ?? r8;
        Theme theme;
        String str3;
        Intrinsics.checkNotNullParameter(onColorChange, "onColorChange");
        Intrinsics.checkNotNullParameter(onDismissRequest, "onDismissRequest");
        composerImpl.startRestartGroup(1277529273);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(onColorChange) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changedInstance(onDismissRequest) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changed(str) ? 2048 : 1024;
        }
        int i3 = i2 | 24576;
        if ((i3 & 9363) == 9362 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            str3 = str2;
        } else {
            Theme theme2 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            composerImpl.startReplaceGroup(844994836);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (rememberedValue == obj) {
                rememberedValue = Contexts.m668toHsb8_81llA(j);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            float[] fArr = (float[]) rememberedValue;
            Object m = ErrorCode$EnumUnboxingLocalUtility.m(844996258, composerImpl, false);
            if (m == obj) {
                m = AnchoredGroupPath.mutableFloatStateOf(fArr[0]);
                composerImpl.updateRememberedValue(m);
            }
            final ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = (ParcelableSnapshotMutableFloatState) m;
            Object m2 = ErrorCode$EnumUnboxingLocalUtility.m(844998338, composerImpl, false);
            if (m2 == obj) {
                m2 = AnchoredGroupPath.mutableFloatStateOf(fArr[1]);
                composerImpl.updateRememberedValue(m2);
            }
            final ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState2 = (ParcelableSnapshotMutableFloatState) m2;
            Object m3 = ErrorCode$EnumUnboxingLocalUtility.m(845000418, composerImpl, false);
            if (m3 == obj) {
                m3 = AnchoredGroupPath.mutableFloatStateOf(fArr[2]);
                composerImpl.updateRememberedValue(m3);
            }
            final ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState3 = (ParcelableSnapshotMutableFloatState) m3;
            composerImpl.end(false);
            int i4 = Color.$r8$clinit;
            final long hsb$default = Contexts.hsb$default(parcelableSnapshotMutableFloatState.getFloatValue(), parcelableSnapshotMutableFloatState2.getFloatValue(), parcelableSnapshotMutableFloatState3.getFloatValue());
            composerImpl.startReplaceGroup(845004145);
            boolean z = (i3 & 112) == 32;
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (z || rememberedValue2 == obj) {
                r8 = 0;
                theme = theme2;
                SheetsKt$$ExternalSyntheticLambda1 sheetsKt$$ExternalSyntheticLambda1 = new SheetsKt$$ExternalSyntheticLambda1(onColorChange, parcelableSnapshotMutableFloatState, parcelableSnapshotMutableFloatState2, parcelableSnapshotMutableFloatState3, 4);
                composerImpl.updateRememberedValue(sheetsKt$$ExternalSyntheticLambda1);
                rememberedValue2 = sheetsKt$$ExternalSyntheticLambda1;
            } else {
                theme = theme2;
                r8 = 0;
            }
            final Function0 function0 = (Function0) rememberedValue2;
            composerImpl.end(r8);
            final Theme theme3 = theme;
            Theme theme4 = theme;
            int i5 = ((i3 >> 6) & 14) | 1769520;
            long j2 = theme4.textPrimary;
            DividerKt.m206AlertDialogOix01E0(onDismissRequest, ThreadMap_jvmKt.rememberComposableLambda(-1963600127, new DialogsKt$TextPromptDialog$2("Done", onDismissRequest, 1), composerImpl), null, null, null, ThreadMap_jvmKt.rememberComposableLambda(-1236667131, new ListsKt$ChoiceDialog$3(str, 2), composerImpl), ThreadMap_jvmKt.rememberComposableLambda(-1054933882, new Function2() { // from class: com.sonora.player.ui.common.DialogsKt$ColorPickerDialog$3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    final int i6 = 0;
                    final int i7 = 1;
                    final int i8 = 2;
                    ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                    if ((((Number) obj3).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    } else {
                        Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
                        Arrangement.SpacedAligned spacedAligned = new Arrangement.SpacedAligned(14);
                        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                        ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(spacedAligned, Alignment.Companion.Start, composerImpl2, 6);
                        int i9 = composerImpl2.compoundKeyHash;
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
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
                        AnchoredGroupPath.m237setimpl(composerImpl2, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                        AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$12);
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetCompositeKeyHash;
                        if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i9))) {
                            Scale$$ExternalSyntheticOutline0.m(i9, composerImpl2, i9, composeUiNode$Companion$SetModifier$13);
                        }
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetModifier;
                        AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier, composeUiNode$Companion$SetModifier$14);
                        RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl2, 48);
                        int i10 = composerImpl2.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl2.currentCompositionLocalScope();
                        Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl2, companion);
                        composerImpl2.startReusableNode();
                        if (composerImpl2.inserting) {
                            composerImpl2.createNode(layoutNode$Companion$Constructor$1);
                        } else {
                            composerImpl2.useNode();
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl2, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                        AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$12);
                        if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i10))) {
                            Scale$$ExternalSyntheticOutline0.m(i10, composerImpl2, i10, composeUiNode$Companion$SetModifier$13);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier2, composeUiNode$Companion$SetModifier$14);
                        Modifier m103size3ABfNKs = SizeKt.m103size3ABfNKs(companion, 44);
                        RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.CircleShape;
                        Modifier clip = ClipKt.clip(m103size3ABfNKs, roundedCornerShape);
                        Lock lock = ColorKt.RectangleShape;
                        long j3 = hsb$default;
                        Theme theme5 = theme3;
                        BoxKt.Box(ImageKt.m35borderxT4_qwU(ImageKt.m34backgroundbw27NRU(clip, j3, lock), 1, theme5.separator, roundedCornerShape), composerImpl2, 0);
                        OffsetKt.Spacer(composerImpl2, SizeKt.m107width3ABfNKs(12));
                        TextKt.m227Text4IGK_g(Contexts.m666getHexString8_81llA(j3), null, theme5.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(15, null, true, composerImpl2, 2), composerImpl2, 0, 0, 65530);
                        composerImpl2.end(true);
                        final ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState4 = parcelableSnapshotMutableFloatState;
                        float floatValue = parcelableSnapshotMutableFloatState4.getFloatValue();
                        ArrayList arrayList = DialogsKt.HueStops;
                        composerImpl2.startReplaceGroup(2137811201);
                        final Function0 function02 = Function0.this;
                        boolean changed = composerImpl2.changed(function02);
                        Object rememberedValue3 = composerImpl2.rememberedValue();
                        NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
                        if (changed || rememberedValue3 == neverEqualPolicy) {
                            rememberedValue3 = new Function1() { // from class: com.sonora.player.ui.common.DialogsKt$ColorPickerDialog$3$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj4) {
                                    Unit unit = Unit.INSTANCE;
                                    Function0 function03 = function02;
                                    ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState5 = parcelableSnapshotMutableFloatState4;
                                    Float f = (Float) obj4;
                                    switch (i6) {
                                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                            float coerceAtMost = Collections.coerceAtMost(f.floatValue(), 0.999f);
                                            ArrayList arrayList2 = DialogsKt.HueStops;
                                            parcelableSnapshotMutableFloatState5.setFloatValue(coerceAtMost);
                                            function03.invoke();
                                            break;
                                        case 1:
                                            float floatValue2 = f.floatValue();
                                            ArrayList arrayList3 = DialogsKt.HueStops;
                                            parcelableSnapshotMutableFloatState5.setFloatValue(floatValue2);
                                            function03.invoke();
                                            break;
                                        default:
                                            float floatValue3 = f.floatValue();
                                            ArrayList arrayList4 = DialogsKt.HueStops;
                                            parcelableSnapshotMutableFloatState5.setFloatValue(floatValue3);
                                            function03.invoke();
                                            break;
                                    }
                                    return unit;
                                }
                            };
                            composerImpl2.updateRememberedValue(rememberedValue3);
                        }
                        composerImpl2.end(false);
                        DialogsKt.GradientBar(floatValue, arrayList, (Function1) rememberedValue3, composerImpl2, 0);
                        final ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState5 = parcelableSnapshotMutableFloatState2;
                        float floatValue2 = parcelableSnapshotMutableFloatState5.getFloatValue();
                        int i11 = Color.$r8$clinit;
                        float floatValue3 = parcelableSnapshotMutableFloatState4.getFloatValue();
                        final ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState6 = parcelableSnapshotMutableFloatState3;
                        List listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Color[]{new Color(Contexts.hsb$default(floatValue3, 0.0f, Collections.coerceAtLeast(parcelableSnapshotMutableFloatState6.getFloatValue(), 0.2f))), new Color(Contexts.hsb$default(parcelableSnapshotMutableFloatState4.getFloatValue(), 1.0f, Collections.coerceAtLeast(parcelableSnapshotMutableFloatState6.getFloatValue(), 0.2f)))});
                        composerImpl2.startReplaceGroup(2137820723);
                        boolean changed2 = composerImpl2.changed(function02);
                        Object rememberedValue4 = composerImpl2.rememberedValue();
                        if (changed2 || rememberedValue4 == neverEqualPolicy) {
                            rememberedValue4 = new Function1() { // from class: com.sonora.player.ui.common.DialogsKt$ColorPickerDialog$3$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj4) {
                                    Unit unit = Unit.INSTANCE;
                                    Function0 function03 = function02;
                                    ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState52 = parcelableSnapshotMutableFloatState5;
                                    Float f = (Float) obj4;
                                    switch (i7) {
                                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                            float coerceAtMost = Collections.coerceAtMost(f.floatValue(), 0.999f);
                                            ArrayList arrayList2 = DialogsKt.HueStops;
                                            parcelableSnapshotMutableFloatState52.setFloatValue(coerceAtMost);
                                            function03.invoke();
                                            break;
                                        case 1:
                                            float floatValue22 = f.floatValue();
                                            ArrayList arrayList3 = DialogsKt.HueStops;
                                            parcelableSnapshotMutableFloatState52.setFloatValue(floatValue22);
                                            function03.invoke();
                                            break;
                                        default:
                                            float floatValue32 = f.floatValue();
                                            ArrayList arrayList4 = DialogsKt.HueStops;
                                            parcelableSnapshotMutableFloatState52.setFloatValue(floatValue32);
                                            function03.invoke();
                                            break;
                                    }
                                    return unit;
                                }
                            };
                            composerImpl2.updateRememberedValue(rememberedValue4);
                        }
                        composerImpl2.end(false);
                        DialogsKt.GradientBar(floatValue2, listOf, (Function1) rememberedValue4, composerImpl2, 0);
                        float floatValue4 = parcelableSnapshotMutableFloatState6.getFloatValue();
                        List listOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new Color[]{new Color(Color.Black), new Color(Contexts.hsb$default(parcelableSnapshotMutableFloatState4.getFloatValue(), parcelableSnapshotMutableFloatState5.getFloatValue(), 1.0f))});
                        composerImpl2.startReplaceGroup(2137827923);
                        boolean changed3 = composerImpl2.changed(function02);
                        Object rememberedValue5 = composerImpl2.rememberedValue();
                        if (changed3 || rememberedValue5 == neverEqualPolicy) {
                            rememberedValue5 = new Function1() { // from class: com.sonora.player.ui.common.DialogsKt$ColorPickerDialog$3$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj4) {
                                    Unit unit = Unit.INSTANCE;
                                    Function0 function03 = function02;
                                    ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState52 = parcelableSnapshotMutableFloatState6;
                                    Float f = (Float) obj4;
                                    switch (i8) {
                                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                            float coerceAtMost = Collections.coerceAtMost(f.floatValue(), 0.999f);
                                            ArrayList arrayList2 = DialogsKt.HueStops;
                                            parcelableSnapshotMutableFloatState52.setFloatValue(coerceAtMost);
                                            function03.invoke();
                                            break;
                                        case 1:
                                            float floatValue22 = f.floatValue();
                                            ArrayList arrayList3 = DialogsKt.HueStops;
                                            parcelableSnapshotMutableFloatState52.setFloatValue(floatValue22);
                                            function03.invoke();
                                            break;
                                        default:
                                            float floatValue32 = f.floatValue();
                                            ArrayList arrayList4 = DialogsKt.HueStops;
                                            parcelableSnapshotMutableFloatState52.setFloatValue(floatValue32);
                                            function03.invoke();
                                            break;
                                    }
                                    return unit;
                                }
                            };
                            composerImpl2.updateRememberedValue(rememberedValue5);
                        }
                        composerImpl2.end(false);
                        DialogsKt.GradientBar(floatValue4, listOf2, (Function1) rememberedValue5, composerImpl2, 0);
                        composerImpl2.end(true);
                    }
                    return Unit.INSTANCE;
                }
            }, composerImpl), RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(20), theme4.surfaceElevated, 0L, j2, j2, (float) r8, null, composerImpl, i5, 384, 8732);
            str3 = "Done";
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            final String str4 = str3;
            endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.common.DialogsKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    String str5 = str;
                    String str6 = str4;
                    DialogsKt.m688ColorPickerDialogyWKOrZg(j, onColorChange, onDismissRequest, str5, str6, (ComposerImpl) obj2, updateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void GradientBar(final float f, final List list, final Function1 function1, ComposerImpl composerImpl, final int i) {
        int i2;
        composerImpl.startRestartGroup(1111273802);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(f) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changedInstance(function1) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            MutableState rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(function1, composerImpl);
            Modifier m97height3ABfNKs = SizeKt.m97height3ABfNKs(SizeKt.FillWholeMaxWidth, 30);
            Unit unit = Unit.INSTANCE;
            composerImpl.startReplaceGroup(1578141060);
            boolean changed = composerImpl.changed(rememberUpdatedState);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (changed || rememberedValue == obj) {
                rememberedValue = new DialogsKt$GradientBar$1$1(rememberUpdatedState, null);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(m97height3ABfNKs, unit, (Function2) rememberedValue);
            composerImpl.startReplaceGroup(1578163810);
            boolean changedInstance = ((i2 & 14) == 4) | composerImpl.changedInstance(list);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue2 == obj) {
                rememberedValue2 = new DialogsKt$$ExternalSyntheticLambda18(list, f, 0);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            ImageKt.Canvas(pointerInput, (Function1) rememberedValue2, composerImpl, 0);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.common.DialogsKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).intValue();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    DialogsKt.GradientBar(f, list, function1, (ComposerImpl) obj2, updateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void SheetChoice(AlertButton alertButton, boolean z, Function1 function1, ComposerImpl composerImpl, int i) {
        int i2;
        long Color;
        composerImpl.startRestartGroup(-700704105);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(alertButton) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changedInstance(function1) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            long destructive = alertButton.role == ButtonRole.destructive ? Contexts.getDestructive(theme) : theme.accent;
            Modifier m99heightInVpY3zN4$default = SizeKt.m99heightInVpY3zN4$default(SizeKt.FillWholeMaxWidth, 52, 0.0f, 2);
            Role role = new Role(0);
            composerImpl.startReplaceGroup(-698420014);
            boolean z2 = ((i2 & 14) == 4) | ((i2 & 896) == 256);
            Object rememberedValue = composerImpl.rememberedValue();
            if (z2 || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new DialogsKt$$ExternalSyntheticLambda1(function1, alertButton, 1);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(ImageKt.m38clickableXHw0xAI$default(m99heightInVpY3zN4$default, alertButton.enabled, null, role, (Function0) rememberedValue, 2), 16, 12);
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
            int i3 = composerImpl.compoundKeyHash;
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
            AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i3))) {
                Scale$$ExternalSyntheticOutline0.m(i3, composerImpl, i3, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            TextStyle system = ImageLoaders.system(17, z ? FontWeight.SemiBold : FontWeight.Normal, false, composerImpl, 4);
            Color = ColorKt.Color(Color.m319getRedimpl(destructive), Color.m318getGreenimpl(destructive), Color.m316getBlueimpl(destructive), alertButton.enabled ? 1.0f : 0.4f, Color.m317getColorSpaceimpl(destructive));
            TextKt.m227Text4IGK_g(alertButton.label, null, Color, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 2, false, 2, 0, null, system, composerImpl, 0, 3120, 54778);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DialogsKt$$ExternalSyntheticLambda4(alertButton, z, function1, i, 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x005d  */
    /* renamed from: TextPromptDialog-P0npkNc, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m689TextPromptDialogP0npkNc(final String str, String str2, String str3, final String str4, final String str5, String str6, boolean z, int i, int i2, final Function1 onConfirm, final Function0 onDismissRequest, ComposerImpl composerImpl, final int i3, final int i4, final int i5) {
        int i6;
        String str7;
        int i7;
        int i8;
        Object rememberedValue;
        NeverEqualPolicy neverEqualPolicy;
        Object m;
        boolean changed;
        Object rememberedValue2;
        final int i9;
        final int i10;
        final boolean z2;
        final String str8;
        final String str9;
        final String str10;
        RecomposeScopeImpl endRestartGroup;
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        Intrinsics.checkNotNullParameter(onDismissRequest, "onDismissRequest");
        composerImpl.startRestartGroup(1524321590);
        if ((i3 & 6) == 0) {
            i6 = (composerImpl.changed(str) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        int i11 = i6 | 48;
        int i12 = i5 & 4;
        if (i12 != 0) {
            i11 = i6 | 432;
        } else if ((i3 & 384) == 0) {
            str7 = str3;
            i11 |= composerImpl.changed(str7) ? 256 : 128;
            if ((i3 & 3072) == 0) {
                i11 |= composerImpl.changed(str4) ? 2048 : 1024;
            }
            if ((i3 & 24576) == 0) {
                i11 |= composerImpl.changed(str5) ? 16384 : 8192;
            }
            i7 = i11 | 115015680;
            if ((805306368 & i3) == 0) {
                i7 |= composerImpl.changedInstance(onConfirm) ? 536870912 : 268435456;
            }
            if ((i4 & 6) != 0) {
                i8 = i4 | (composerImpl.changedInstance(onDismissRequest) ? 4 : 2);
            } else {
                i8 = i4;
            }
            if ((306783379 & i7) != 306783378 && (i8 & 3) == 2 && composerImpl.getSkipping()) {
                composerImpl.skipToGroupEnd();
                str8 = str6;
                z2 = z;
                i9 = i;
                i10 = i2;
                str9 = str7;
                str10 = str2;
            } else {
                if (i12 != 0) {
                    str7 = "";
                }
                final Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                composerImpl.startReplaceGroup(-1062085630);
                rememberedValue = composerImpl.rememberedValue();
                neverEqualPolicy = Composer$Companion.Empty;
                if (rememberedValue == neverEqualPolicy) {
                    rememberedValue = AnchoredGroupPath.mutableStateOf(str7, NeverEqualPolicy.INSTANCE$3);
                    composerImpl.updateRememberedValue(rememberedValue);
                }
                final MutableState mutableState = (MutableState) rememberedValue;
                m = ErrorCode$EnumUnboxingLocalUtility.m(-1062083817, composerImpl, false);
                if (m == neverEqualPolicy) {
                    m = new FocusRequester();
                    composerImpl.updateRememberedValue(m);
                }
                final FocusRequester focusRequester = (FocusRequester) m;
                composerImpl.end(false);
                boolean z3 = !StringsKt.isBlank((String) mutableState.getValue());
                composerImpl.startReplaceGroup(-1062080555);
                int i13 = i8 & 14;
                changed = ((i7 & 1879048192) != 536870912) | composerImpl.changed(z3) | (i13 == 4);
                rememberedValue2 = composerImpl.rememberedValue();
                if (!changed || rememberedValue2 == neverEqualPolicy) {
                    rememberedValue2 = new DialogsKt$$ExternalSyntheticLambda14(z3, onConfirm, onDismissRequest, mutableState);
                    composerImpl.updateRememberedValue(rememberedValue2);
                }
                final Function0 function0 = (Function0) rememberedValue2;
                composerImpl.end(false);
                final String str11 = null;
                i9 = 1;
                i10 = 3;
                long j = theme.textPrimary;
                DividerKt.m206AlertDialogOix01E0(onDismissRequest, ThreadMap_jvmKt.rememberComposableLambda(281185262, new DialogsKt$TextPromptDialog$1(str5, function0, z3), composerImpl), null, ThreadMap_jvmKt.rememberComposableLambda(-1649316564, new DialogsKt$TextPromptDialog$2("Cancel", onDismissRequest, 0), composerImpl), null, ThreadMap_jvmKt.rememberComposableLambda(715148906, new ListsKt$ChoiceDialog$3(str, 3), composerImpl), ThreadMap_jvmKt.rememberComposableLambda(1897381641, new Function2() { // from class: com.sonora.player.ui.common.DialogsKt$TextPromptDialog$4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit unit;
                        Theme theme2;
                        int i14;
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1;
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12;
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13;
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14;
                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1;
                        ComposerImpl composerImpl2 = (ComposerImpl) obj;
                        int intValue = ((Number) obj2).intValue() & 3;
                        Unit unit2 = Unit.INSTANCE;
                        if (intValue == 2 && composerImpl2.getSkipping()) {
                            composerImpl2.skipToGroupEnd();
                            return unit2;
                        }
                        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                        ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl2, 0);
                        int i15 = composerImpl2.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl2.currentCompositionLocalScope();
                        Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl2, companion);
                        ComposeUiNode.Companion.getClass();
                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
                        composerImpl2.startReusableNode();
                        if (composerImpl2.inserting) {
                            composerImpl2.createNode(layoutNode$Companion$Constructor$12);
                        } else {
                            composerImpl2.useNode();
                        }
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15 = ComposeUiNode.Companion.SetMeasurePolicy;
                        AnchoredGroupPath.m237setimpl(composerImpl2, columnMeasurePolicy, composeUiNode$Companion$SetModifier$15);
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$16 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                        AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$16);
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$17 = ComposeUiNode.Companion.SetCompositeKeyHash;
                        if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i15))) {
                            Scale$$ExternalSyntheticOutline0.m(i15, composerImpl2, i15, composeUiNode$Companion$SetModifier$17);
                        }
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$18 = ComposeUiNode.Companion.SetModifier;
                        AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier, composeUiNode$Companion$SetModifier$18);
                        composerImpl2.startReplaceGroup(-1979876969);
                        String str12 = str11;
                        Theme theme3 = theme;
                        if (str12 == null || str12.length() == 0) {
                            unit = unit2;
                            theme2 = theme3;
                            i14 = 12;
                            composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$17;
                            composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$18;
                            composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$16;
                            composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$15;
                            layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$12;
                        } else {
                            theme2 = theme3;
                            composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$17;
                            composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$18;
                            composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$16;
                            composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$15;
                            layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$12;
                            unit = unit2;
                            TextKt.m227Text4IGK_g(str12, null, theme3.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(14, null, false, composerImpl2, 6), composerImpl2, 0, 0, 65530);
                            i14 = 12;
                            composerImpl2 = composerImpl2;
                            OffsetKt.Spacer(composerImpl2, SizeKt.m97height3ABfNKs(companion, 12));
                        }
                        composerImpl2.end(false);
                        FillElement fillElement = SizeKt.FillWholeMaxWidth;
                        float f = 10;
                        Theme theme4 = theme2;
                        Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(ImageKt.m35borderxT4_qwU(ImageKt.m34backgroundbw27NRU(ClipKt.clip(fillElement, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(f)), theme4.background, ColorKt.RectangleShape), (float) 0.5d, theme4.separator, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(f)), i14, 11);
                        MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                        int i16 = composerImpl2.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl2.currentCompositionLocalScope();
                        Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl2, m91paddingVpY3zN4);
                        composerImpl2.startReusableNode();
                        if (composerImpl2.inserting) {
                            composerImpl2.createNode(layoutNode$Companion$Constructor$1);
                        } else {
                            composerImpl2.useNode();
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl2, maybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$14);
                        AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$13);
                        if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i16))) {
                            Scale$$ExternalSyntheticOutline0.m(i16, composerImpl2, i16, composeUiNode$Companion$SetModifier$1);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier2, composeUiNode$Companion$SetModifier$12);
                        MutableState mutableState2 = mutableState;
                        String str13 = (String) mutableState2.getValue();
                        composerImpl2.startReplaceGroup(1263000708);
                        Object rememberedValue3 = composerImpl2.rememberedValue();
                        NeverEqualPolicy neverEqualPolicy2 = Composer$Companion.Empty;
                        if (rememberedValue3 == neverEqualPolicy2) {
                            rememberedValue3 = new DialogsKt$$ExternalSyntheticLambda11(mutableState2, 9);
                            composerImpl2.updateRememberedValue(rememberedValue3);
                        }
                        composerImpl2.end(false);
                        ComposerImpl composerImpl3 = composerImpl2;
                        DurationKt.m736ThemedTextFieldO6l1KIo(str13, (Function1) rememberedValue3, fillElement, str4, false, 0, 0, false, 0, null, i9, i10, false, 7, function0, focusRequester, composerImpl3, 432, 199680, 5104);
                        composerImpl3.end(true);
                        composerImpl3.end(true);
                        composerImpl3.startReplaceGroup(1191056248);
                        Object rememberedValue4 = composerImpl3.rememberedValue();
                        if (rememberedValue4 == neverEqualPolicy2) {
                            rememberedValue4 = new DialogsKt$TextPromptDialog$4$2$1(focusRequester, null);
                            composerImpl3.updateRememberedValue(rememberedValue4);
                        }
                        composerImpl3.end(false);
                        Unit unit3 = unit;
                        AnchoredGroupPath.LaunchedEffect(composerImpl3, unit3, (Function2) rememberedValue4);
                        return unit3;
                    }
                }, composerImpl), RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(20), theme.surfaceElevated, 0L, j, j, 0, null, composerImpl, i13 | 1772592, 384, 8724);
                z2 = false;
                str8 = "Cancel";
                str9 = str7;
                str10 = null;
            }
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
                final int i14 = i9;
                final int i15 = i10;
                endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.common.DialogsKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i3 | 1);
                        int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(i4);
                        String str12 = str;
                        Function0 function02 = onDismissRequest;
                        int i16 = i5;
                        DialogsKt.m689TextPromptDialogP0npkNc(str12, str10, str9, str4, str5, str8, z2, i14, i15, onConfirm, function02, (ComposerImpl) obj, updateChangedFlags, updateChangedFlags2, i16);
                        return Unit.INSTANCE;
                    }
                };
                return;
            }
            return;
        }
        str7 = str3;
        if ((i3 & 3072) == 0) {
        }
        if ((i3 & 24576) == 0) {
        }
        i7 = i11 | 115015680;
        if ((805306368 & i3) == 0) {
        }
        if ((i4 & 6) != 0) {
        }
        if ((306783379 & i7) != 306783378) {
        }
        if (i12 != 0) {
        }
        final Theme theme2 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
        composerImpl.startReplaceGroup(-1062085630);
        rememberedValue = composerImpl.rememberedValue();
        neverEqualPolicy = Composer$Companion.Empty;
        if (rememberedValue == neverEqualPolicy) {
        }
        final MutableState mutableState2 = (MutableState) rememberedValue;
        m = ErrorCode$EnumUnboxingLocalUtility.m(-1062083817, composerImpl, false);
        if (m == neverEqualPolicy) {
        }
        final FocusRequester focusRequester2 = (FocusRequester) m;
        composerImpl.end(false);
        boolean z32 = !StringsKt.isBlank((String) mutableState2.getValue());
        composerImpl.startReplaceGroup(-1062080555);
        int i132 = i8 & 14;
        changed = ((i7 & 1879048192) != 536870912) | composerImpl.changed(z32) | (i132 == 4);
        rememberedValue2 = composerImpl.rememberedValue();
        if (!changed) {
        }
        rememberedValue2 = new DialogsKt$$ExternalSyntheticLambda14(z32, onConfirm, onDismissRequest, mutableState2);
        composerImpl.updateRememberedValue(rememberedValue2);
        final Function0 function02 = (Function0) rememberedValue2;
        composerImpl.end(false);
        final String str112 = null;
        i9 = 1;
        i10 = 3;
        long j2 = theme2.textPrimary;
        DividerKt.m206AlertDialogOix01E0(onDismissRequest, ThreadMap_jvmKt.rememberComposableLambda(281185262, new DialogsKt$TextPromptDialog$1(str5, function02, z32), composerImpl), null, ThreadMap_jvmKt.rememberComposableLambda(-1649316564, new DialogsKt$TextPromptDialog$2("Cancel", onDismissRequest, 0), composerImpl), null, ThreadMap_jvmKt.rememberComposableLambda(715148906, new ListsKt$ChoiceDialog$3(str, 3), composerImpl), ThreadMap_jvmKt.rememberComposableLambda(1897381641, new Function2() { // from class: com.sonora.player.ui.common.DialogsKt$TextPromptDialog$4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit unit;
                Theme theme22;
                int i142;
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1;
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12;
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13;
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14;
                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1;
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                int intValue = ((Number) obj2).intValue() & 3;
                Unit unit2 = Unit.INSTANCE;
                if (intValue == 2 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                    return unit2;
                }
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl2, 0);
                int i152 = composerImpl2.compoundKeyHash;
                PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl2.currentCompositionLocalScope();
                Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl2, companion);
                ComposeUiNode.Companion.getClass();
                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
                composerImpl2.startReusableNode();
                if (composerImpl2.inserting) {
                    composerImpl2.createNode(layoutNode$Companion$Constructor$12);
                } else {
                    composerImpl2.useNode();
                }
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15 = ComposeUiNode.Companion.SetMeasurePolicy;
                AnchoredGroupPath.m237setimpl(composerImpl2, columnMeasurePolicy, composeUiNode$Companion$SetModifier$15);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$16 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$16);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$17 = ComposeUiNode.Companion.SetCompositeKeyHash;
                if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i152))) {
                    Scale$$ExternalSyntheticOutline0.m(i152, composerImpl2, i152, composeUiNode$Companion$SetModifier$17);
                }
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$18 = ComposeUiNode.Companion.SetModifier;
                AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier, composeUiNode$Companion$SetModifier$18);
                composerImpl2.startReplaceGroup(-1979876969);
                String str12 = str112;
                Theme theme3 = theme2;
                if (str12 == null || str12.length() == 0) {
                    unit = unit2;
                    theme22 = theme3;
                    i142 = 12;
                    composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$17;
                    composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$18;
                    composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$16;
                    composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$15;
                    layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$12;
                } else {
                    theme22 = theme3;
                    composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$17;
                    composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$18;
                    composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$16;
                    composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$15;
                    layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$12;
                    unit = unit2;
                    TextKt.m227Text4IGK_g(str12, null, theme3.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(14, null, false, composerImpl2, 6), composerImpl2, 0, 0, 65530);
                    i142 = 12;
                    composerImpl2 = composerImpl2;
                    OffsetKt.Spacer(composerImpl2, SizeKt.m97height3ABfNKs(companion, 12));
                }
                composerImpl2.end(false);
                FillElement fillElement = SizeKt.FillWholeMaxWidth;
                float f = 10;
                Theme theme4 = theme22;
                Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(ImageKt.m35borderxT4_qwU(ImageKt.m34backgroundbw27NRU(ClipKt.clip(fillElement, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(f)), theme4.background, ColorKt.RectangleShape), (float) 0.5d, theme4.separator, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(f)), i142, 11);
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                int i16 = composerImpl2.compoundKeyHash;
                PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl2.currentCompositionLocalScope();
                Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl2, m91paddingVpY3zN4);
                composerImpl2.startReusableNode();
                if (composerImpl2.inserting) {
                    composerImpl2.createNode(layoutNode$Companion$Constructor$1);
                } else {
                    composerImpl2.useNode();
                }
                AnchoredGroupPath.m237setimpl(composerImpl2, maybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$14);
                AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$13);
                if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i16))) {
                    Scale$$ExternalSyntheticOutline0.m(i16, composerImpl2, i16, composeUiNode$Companion$SetModifier$1);
                }
                AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier2, composeUiNode$Companion$SetModifier$12);
                MutableState mutableState22 = mutableState2;
                String str13 = (String) mutableState22.getValue();
                composerImpl2.startReplaceGroup(1263000708);
                Object rememberedValue3 = composerImpl2.rememberedValue();
                NeverEqualPolicy neverEqualPolicy2 = Composer$Companion.Empty;
                if (rememberedValue3 == neverEqualPolicy2) {
                    rememberedValue3 = new DialogsKt$$ExternalSyntheticLambda11(mutableState22, 9);
                    composerImpl2.updateRememberedValue(rememberedValue3);
                }
                composerImpl2.end(false);
                ComposerImpl composerImpl3 = composerImpl2;
                DurationKt.m736ThemedTextFieldO6l1KIo(str13, (Function1) rememberedValue3, fillElement, str4, false, 0, 0, false, 0, null, i9, i10, false, 7, function02, focusRequester2, composerImpl3, 432, 199680, 5104);
                composerImpl3.end(true);
                composerImpl3.end(true);
                composerImpl3.startReplaceGroup(1191056248);
                Object rememberedValue4 = composerImpl3.rememberedValue();
                if (rememberedValue4 == neverEqualPolicy2) {
                    rememberedValue4 = new DialogsKt$TextPromptDialog$4$2$1(focusRequester2, null);
                    composerImpl3.updateRememberedValue(rememberedValue4);
                }
                composerImpl3.end(false);
                Unit unit3 = unit;
                AnchoredGroupPath.LaunchedEffect(composerImpl3, unit3, (Function2) rememberedValue4);
                return unit3;
            }
        }, composerImpl), RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(20), theme2.surfaceElevated, 0L, j2, j2, 0, null, composerImpl, i132 | 1772592, 384, 8724);
        z2 = false;
        str8 = "Cancel";
        str9 = str7;
        str10 = null;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0092, code lost:
    
        if ((r39 & 4) != 0) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ThemedAlert(final String title, final String str, List list, final Function0 onDismissRequest, ComposerImpl composerImpl, final int i, final int i2) {
        List list2;
        List list3;
        Object obj;
        int i3;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onDismissRequest, "onDismissRequest");
        composerImpl.startRestartGroup(-860046951);
        int i4 = (i & 6) == 0 ? (composerImpl.changed(title) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i4 |= composerImpl.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                list2 = list;
                if (composerImpl.changedInstance(list2)) {
                    i3 = 256;
                    i4 |= i3;
                }
            } else {
                list2 = list;
            }
            i3 = 128;
            i4 |= i3;
        } else {
            list2 = list;
        }
        if ((i & 3072) == 0) {
            i4 |= composerImpl.changedInstance(onDismissRequest) ? 2048 : 1024;
        }
        if ((i4 & 1171) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            list3 = list2;
        } else {
            composerImpl.startDefaults();
            int i5 = i & 1;
            ButtonRole buttonRole = ButtonRole.cancel;
            if (i5 == 0 || composerImpl.getDefaultsInvalid()) {
                if ((i2 & 4) != 0) {
                    list2 = Dimension.listOf(new AlertButton("OK", buttonRole, null, 12));
                    i4 &= -897;
                }
                list3 = list2;
                composerImpl.endDefaults();
                Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                Iterator it = list3.iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj = it.next();
                        if (((AlertButton) obj).role == buttonRole) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                AlertButton alertButton = (AlertButton) obj;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list3) {
                    if (((AlertButton) obj2) != alertButton) {
                        arrayList.add(obj2);
                    }
                }
                composerImpl.startReplaceGroup(114040946);
                boolean z = (i4 & 7168) == 2048;
                Object rememberedValue = composerImpl.rememberedValue();
                Object obj3 = Composer$Companion.Empty;
                if (z || rememberedValue == obj3) {
                    rememberedValue = new DiskLruCache$$ExternalSyntheticLambda0(13, onDismissRequest);
                    composerImpl.updateRememberedValue(rememberedValue);
                }
                Function1 function1 = (Function1) rememberedValue;
                composerImpl.end(false);
                boolean z2 = list3.size() == 1 || (list3.size() == 2 && alertButton != null);
                composerImpl.startReplaceGroup(114050789);
                boolean changed = composerImpl.changed(alertButton) | composerImpl.changed(function1);
                Object rememberedValue2 = composerImpl.rememberedValue();
                if (changed || rememberedValue2 == obj3) {
                    rememberedValue2 = new DialogsKt$$ExternalSyntheticLambda1(alertButton, function1);
                    composerImpl.updateRememberedValue(rememberedValue2);
                }
                Function0 function0 = (Function0) rememberedValue2;
                composerImpl.end(false);
                ComposableLambdaImpl rememberComposableLambda = ThreadMap_jvmKt.rememberComposableLambda(-235506095, new DialogsKt$ThemedAlert$2(z2, arrayList, alertButton, function1, 0), composerImpl);
                composerImpl.startReplaceGroup(114070293);
                ComposableLambdaImpl rememberComposableLambda2 = (!z2 || alertButton == null || arrayList.isEmpty()) ? null : ThreadMap_jvmKt.rememberComposableLambda(-1178629996, new MenusKt$ThemedMenu$1.AnonymousClass1(alertButton, 1, function1), composerImpl);
                composerImpl.end(false);
                composerImpl.startReplaceGroup(114075590);
                ComposableLambdaImpl rememberComposableLambda3 = title.length() > 0 ? ThreadMap_jvmKt.rememberComposableLambda(-1511273134, new ListsKt$ChoiceDialog$3(title, 4), composerImpl) : null;
                composerImpl.end(false);
                composerImpl.startReplaceGroup(114079536);
                ComposableLambdaImpl rememberComposableLambda4 = (str == null || str.length() == 0) ? null : ThreadMap_jvmKt.rememberComposableLambda(469888945, new ListsKt$ChoiceDialog$3(str, 5), composerImpl);
                composerImpl.end(false);
                DividerKt.m206AlertDialogOix01E0(function0, rememberComposableLambda, null, rememberComposableLambda2, null, rememberComposableLambda3, rememberComposableLambda4, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(20), theme.surfaceElevated, 0L, theme.textPrimary, theme.textSecondary, 0, new DialogProperties(4, alertButton != null, alertButton != null), composerImpl, 48, 384, 532);
            } else {
                composerImpl.skipToGroupEnd();
            }
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            final List list4 = list3;
            endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.common.DialogsKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    Function0 function02 = onDismissRequest;
                    DialogsKt.ThemedAlert(title, str, list4, function02, (ComposerImpl) obj4, updateChangedFlags, i2);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void ThemedConfirmationDialog(String str, String str2, List buttons, Function0 onDismissRequest, ComposerImpl composerImpl, int i) {
        Object obj;
        Intrinsics.checkNotNullParameter(buttons, "buttons");
        Intrinsics.checkNotNullParameter(onDismissRequest, "onDismissRequest");
        composerImpl.startRestartGroup(-731290228);
        int i2 = (i & 6) == 0 ? (composerImpl.changed(str) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changedInstance(buttons) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changedInstance(onDismissRequest) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj2 = Composer$Companion.Empty;
            if (rememberedValue == obj2) {
                rememberedValue = Transition$$ExternalSyntheticOutline0.m(AnchoredGroupPath.createCompositionCoroutineScope(composerImpl), composerImpl);
            }
            Object obj3 = ((CompositionScopedCoroutineScopeCanceller) rememberedValue).coroutineScope;
            SheetState rememberModalBottomSheetState = ModalBottomSheetKt.rememberModalBottomSheetState(6, 2, composerImpl, null, true);
            Iterator it = buttons.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                Object next = it.next();
                if (((AlertButton) next).role == ButtonRole.cancel) {
                    obj = next;
                    break;
                }
            }
            AlertButton alertButton = (AlertButton) obj;
            ArrayList arrayList = new ArrayList();
            for (Object obj4 : buttons) {
                if (((AlertButton) obj4) != alertButton) {
                    arrayList.add(obj4);
                }
            }
            Object rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(onDismissRequest, composerImpl);
            composerImpl.startReplaceGroup(884266636);
            boolean changedInstance = composerImpl.changedInstance(obj3) | composerImpl.changed(rememberModalBottomSheetState) | composerImpl.changed(rememberUpdatedState);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue2 == obj2) {
                rememberedValue2 = new DialogsKt$$ExternalSyntheticLambda8(obj3, rememberModalBottomSheetState, rememberUpdatedState, 0);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            Function1 function1 = (Function1) rememberedValue2;
            composerImpl.end(false);
            composerImpl.startReplaceGroup(884271882);
            boolean changed = composerImpl.changed(alertButton) | ((i2 & 7168) == 2048);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changed || rememberedValue3 == obj2) {
                rememberedValue3 = new MenusKt$$ExternalSyntheticLambda0(alertButton, onDismissRequest);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            composerImpl.end(false);
            float f = 18;
            ModalBottomSheetKt.m213ModalBottomSheetdYc4hso((Function0) rememberedValue3, Actual_jvmKt.composed(Modifier.Companion.$$INSTANCE, new FlowMeasurePolicy$maxMainAxisIntrinsicItemSize$1(3, 5)), rememberModalBottomSheetState, 0.0f, RoundedCornerShapeKt.m130RoundedCornerShapea9UjIt4$default(f, f, 0.0f, 0.0f, 12), theme.background, theme.textPrimary, 0, 0L, null, null, null, ThreadMap_jvmKt.rememberComposableLambda(657795407, new EqualizerViewKt$BandDetail$2(str, str2, arrayList, theme, alertButton, function1), composerImpl), composerImpl, 817889280, 384, 3336);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new SheetsKt$$ExternalSyntheticLambda3(str, str2, buttons, onDismissRequest, i, 3);
        }
    }

    public static final void ToastHost(Modifier modifier, ComposerImpl composerImpl, int i) {
        int i2;
        int i3 = 0;
        composerImpl.startRestartGroup(-2013615686);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = Toasts.current$delegate;
            ToastMessage toastMessage = (ToastMessage) Toasts.current$delegate.getValue();
            composerImpl.startReplaceGroup(1160509112);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (rememberedValue == obj) {
                rememberedValue = new ToastMessage[1];
                composerImpl.updateRememberedValue(rememberedValue);
            }
            ToastMessage[] toastMessageArr = (ToastMessage[]) rememberedValue;
            composerImpl.end(false);
            if (toastMessage != null) {
                toastMessageArr[0] = toastMessage;
            }
            Long valueOf = toastMessage != null ? Long.valueOf(toastMessage.id) : null;
            composerImpl.startReplaceGroup(1160513006);
            boolean changed = composerImpl.changed(toastMessage);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changed || rememberedValue2 == obj) {
                rememberedValue2 = new DialogsKt$ToastHost$1$1(toastMessage, null);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            AnchoredGroupPath.LaunchedEffect(composerImpl, valueOf, (Function2) rememberedValue2);
            Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(SonoraThemeKt.miniPlayerClearance(composerImpl, modifier.then(SizeKt.FillWholeMaxWidth)), 24, 14);
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.BottomCenter, false);
            int i4 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m91paddingVpY3zN4);
            ComposeUiNode.Companion.getClass();
            Function0 function0 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(function0);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i4))) {
                Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            boolean z = toastMessage != null;
            EnterTransitionImpl fadeIn$default = EnterExitTransitionKt.fadeIn$default(null, 3);
            composerImpl.startReplaceGroup(-1504324169);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (rememberedValue3 == obj) {
                rememberedValue3 = new ID3TagWriter$$ExternalSyntheticLambda3(25);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            composerImpl.end(false);
            Object obj2 = VisibilityThresholdsKt.visibilityThresholdMap;
            EnterTransitionImpl plus = fadeIn$default.plus(new EnterTransitionImpl(new TransitionData(null, new Slide(new CacheDrawScope$onDrawBehind$1(4, (Function1) rememberedValue3), AnimatableKt.spring$default(0.0f, 400.0f, new IntOffset(TsUtil.IntOffset(1, 1)), 1)), null, null, false, null, 61)));
            ExitTransitionImpl fadeOut$default = EnterExitTransitionKt.fadeOut$default(null, 3);
            composerImpl.startReplaceGroup(-1504322185);
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (rememberedValue4 == obj) {
                rememberedValue4 = new ID3TagWriter$$ExternalSyntheticLambda3(26);
                composerImpl.updateRememberedValue(rememberedValue4);
            }
            composerImpl.end(false);
            Scale.AnimatedVisibility(z, null, plus, fadeOut$default.plus(new ExitTransitionImpl(new TransitionData(null, new Slide(new CacheDrawScope$onDrawBehind$1(6, (Function1) rememberedValue4), AnimatableKt.spring$default(0.0f, 400.0f, new IntOffset(TsUtil.IntOffset(1, 1)), 1)), null, null, false, null, 61))), null, ThreadMap_jvmKt.rememberComposableLambda(-673364456, new ListsKt$ThemedRow$1(toastMessageArr, 6, theme), composerImpl), composerImpl, 200064, 18);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DialogsKt$$ExternalSyntheticLambda7(modifier, i, i3);
        }
    }
}
