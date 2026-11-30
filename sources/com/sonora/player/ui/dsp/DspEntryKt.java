package com.sonora.player.ui.dsp;

import androidx.collection.internal.Lock;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.selection.ToggleableKt$toggleable$2;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.CacheDrawScope$onDrawBehind$1;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.ProgressBarRangeInfo;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.media3.extractor.ts.TsUtil;
import androidx.tracing.Trace;
import coil.ImageLoader$Builder;
import coil.ImageLoaders;
import coil.disk.DiskLruCache$$ExternalSyntheticLambda0;
import coil.util.Collections;
import coil.util.Contexts;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.App;
import com.sonora.player.MainActivityKt$$ExternalSyntheticLambda0;
import com.sonora.player.audio.dsp.EqResponse;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.settings.EQBand;
import com.sonora.player.ui.browse.BrowseViewsKt$AlbumsView$3;
import com.sonora.player.ui.common.DialogsKt;
import com.sonora.player.ui.common.DialogsKt$$ExternalSyntheticLambda7;
import com.sonora.player.ui.common.ListsKt;
import com.sonora.player.ui.common.ListsKt$$ExternalSyntheticLambda19;
import com.sonora.player.ui.common.ListsKt$$ExternalSyntheticLambda2;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda2;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda4;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda6;
import com.sonora.player.ui.common.MenusKt$ThemedMenu$1;
import com.sonora.player.ui.common.SheetDetents;
import com.sonora.player.ui.common.SonoraThemeKt;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.tags.TagsEntryKt$$ExternalSyntheticLambda0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyMap;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedFloatRange;
import kotlin.reflect.KProperty;
import kotlin.time.DurationKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public abstract class DspEntryKt {
    public static final ClosedFloatRange gainRange = new ClosedFloatRange(-12.0f, 12.0f);

    /* renamed from: AdaptiveGrid-W1UzQ48, reason: not valid java name */
    public static final void m701AdaptiveGridW1UzQ48(final float f, Modifier modifier, final float f2, final ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, final int i) {
        int i2;
        final Modifier modifier2;
        composerImpl.startRestartGroup(-795308266);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(f) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i & 384) == 0) {
            i3 |= composerImpl.changed(f2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerImpl.changedInstance(composableLambdaImpl) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            FillElement fillElement = SizeKt.FillWholeMaxWidth;
            composerImpl.startReplaceGroup(1118634832);
            boolean z = ((i3 & 14) == 4) | ((i3 & 896) == 256);
            Object rememberedValue = composerImpl.rememberedValue();
            if (z || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new MeasurePolicy() { // from class: com.sonora.player.ui.dsp.DspPartsKt$AdaptiveGrid$1$1
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* renamed from: measure-3p2s80s */
                    public final MeasureResult mo12measure3p2s80s(MeasureScope Layout, List measurables, long j) {
                        int i4;
                        Intrinsics.checkNotNullParameter(Layout, "$this$Layout");
                        Intrinsics.checkNotNullParameter(measurables, "measurables");
                        final int mo53roundToPx0680j_4 = Layout.mo53roundToPx0680j_4(f2);
                        int mo53roundToPx0680j_42 = Layout.mo53roundToPx0680j_4(f);
                        if (Constraints.m561getHasBoundedWidthimpl(j)) {
                            i4 = Constraints.m565getMaxWidthimpl(j);
                        } else {
                            int size = measurables.size() * mo53roundToPx0680j_42;
                            int size2 = measurables.size() - 1;
                            if (size2 < 0) {
                                size2 = 0;
                            }
                            i4 = size + (size2 * mo53roundToPx0680j_4);
                        }
                        int i5 = mo53roundToPx0680j_42 + mo53roundToPx0680j_4;
                        final int max = i5 <= 0 ? 1 : Math.max(1, (i4 + mo53roundToPx0680j_4) / i5);
                        int i6 = (i4 - ((max - 1) * mo53roundToPx0680j_4)) / max;
                        final int i7 = i6 < 0 ? 0 : i6;
                        if (!(i7 >= 0)) {
                            TextRangeKt.throwIllegalArgumentException("width(" + i7 + ") must be >= 0");
                            throw null;
                        }
                        long createConstraints = MathKt.createConstraints(i7, i7, 0, Integer.MAX_VALUE);
                        final ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(measurables, 10));
                        Iterator it = measurables.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((Measurable) it.next()).mo415measureBRTryo0(createConstraints));
                        }
                        final int size3 = ((arrayList.size() + max) - 1) / max;
                        final int[] iArr = new int[size3];
                        Iterator it2 = arrayList.iterator();
                        int i8 = 0;
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            int i9 = i8 + 1;
                            if (i8 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                                throw null;
                            }
                            int i10 = i8 / max;
                            iArr[i10] = Math.max(iArr[i10], ((Placeable) next).height);
                            i8 = i9;
                        }
                        int i11 = 0;
                        for (int i12 = 0; i12 < size3; i12++) {
                            i11 += iArr[i12];
                        }
                        int i13 = size3 - 1;
                        return Layout.layout$1(i4, Collections.coerceIn(((i13 >= 0 ? i13 : 0) * mo53roundToPx0680j_4) + i11, Constraints.m566getMinHeightimpl(j), Constraints.m564getMaxHeightimpl(j)), EmptyMap.INSTANCE, new Function1() { // from class: com.sonora.player.ui.dsp.DspPartsKt$AdaptiveGrid$1$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                int[] iArr2;
                                int i14;
                                Placeable placeable;
                                Placeable.PlacementScope layout = (Placeable.PlacementScope) obj;
                                Intrinsics.checkNotNullParameter(layout, "$this$layout");
                                int i15 = 0;
                                for (int i16 = 0; i16 < size3; i16++) {
                                    int i17 = 0;
                                    while (true) {
                                        iArr2 = iArr;
                                        int i18 = max;
                                        i14 = mo53roundToPx0680j_4;
                                        if (i17 < i18 && (placeable = (Placeable) CollectionsKt.getOrNull((i18 * i16) + i17, arrayList)) != null) {
                                            Placeable.PlacementScope.placeRelative$default(layout, placeable, (i7 + i14) * i17, ((iArr2[i16] - placeable.height) / 2) + i15);
                                            i17++;
                                        }
                                    }
                                    i15 += iArr2[i16] + i14;
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    }
                };
                composerImpl.updateRememberedValue(rememberedValue);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) rememberedValue;
            composerImpl.end(false);
            int i4 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, fillElement);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            int i5 = ((((i3 >> 9) & 14) << 6) & 896) | 6;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, measurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i4))) {
                Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            composableLambdaImpl.invoke(composerImpl, Integer.valueOf((i5 >> 6) & 14));
            composerImpl.end(true);
            modifier2 = companion;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.dsp.DspPartsKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    ComposableLambdaImpl composableLambdaImpl2 = composableLambdaImpl;
                    DspEntryKt.m701AdaptiveGridW1UzQ48(f, modifier2, f2, composableLambdaImpl2, (ComposerImpl) obj, updateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void AutoPreampCaption(AppSettings appSettings, ComposerImpl composerImpl, int i) {
        int i2;
        String m;
        composerImpl.startRestartGroup(614567336);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(appSettings) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            boolean eqEnabled = appSettings.getEqEnabled();
            List bands = appSettings.getEqBands();
            double eqPreampDB = appSettings.getEqPreampDB();
            composerImpl.startReplaceGroup(2135465669);
            boolean changed = composerImpl.changed(eqEnabled) | composerImpl.changed(bands) | composerImpl.changed(eqPreampDB);
            Object rememberedValue = composerImpl.rememberedValue();
            if (changed || rememberedValue == Composer$Companion.Empty) {
                if (eqEnabled) {
                    Intrinsics.checkNotNullParameter(bands, "bands");
                    double maxBoostDB = EqResponse.maxBoostDB(bands, 48000.0d);
                    m = maxBoostDB < 0.05d ? "No boost to compensate" : eqPreampDB <= (-maxBoostDB) ? Scale$$ExternalSyntheticOutline0.m("Pre-amp already covers the +", DspFormat.fixed(maxBoostDB, 1, false), " dB peak") : Scale$$ExternalSyntheticOutline0.m("−", DspFormat.fixed(maxBoostDB, 1, false), " dB applied");
                } else {
                    m = "Applies while the equalizer is on";
                }
                rememberedValue = m;
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            DspNote((String) rememberedValue, null, Double.valueOf(11.5d), composerImpl, 384, 2);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DSPHomeViewKt$$ExternalSyntheticLambda26(appSettings, i, 14);
        }
    }

    public static final void BandDetail(final AppSettings appSettings, final Integer num, final Function0 function0, ComposerImpl composerImpl, final int i) {
        int i2;
        composerImpl.startRestartGroup(-1488670813);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(appSettings) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(num) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changedInstance(function0) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            List eqBands = appSettings.getEqBands();
            if (num == null || !CollectionsKt__CollectionsKt.getIndices(eqBands).contains(num.intValue())) {
                RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup != null) {
                    final int i3 = 0;
                    endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.dsp.EqualizerViewKt$$ExternalSyntheticLambda20
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i4 = i3;
                            ComposerImpl composerImpl2 = (ComposerImpl) obj;
                            ((Integer) obj2).intValue();
                            switch (i4) {
                                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                    DspEntryKt.BandDetail(appSettings, num, function0, composerImpl2, AnchoredGroupPath.updateChangedFlags(i | 1));
                                    break;
                                default:
                                    DspEntryKt.BandDetail(appSettings, num, function0, composerImpl2, AnchoredGroupPath.updateChangedFlags(i | 1));
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            EQBand eQBand = (EQBand) eqBands.get(num.intValue());
            composerImpl.startReplaceGroup(-754006049);
            boolean changedInstance = composerImpl.changedInstance(appSettings);
            Object rememberedValue = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new DSPHomeViewKt$$ExternalSyntheticLambda21(appSettings, 16);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            m702DspCardo3XDK20(null, 10, 0.0f, Alignment.Companion.CenterHorizontally, ThreadMap_jvmKt.rememberComposableLambda(1057895345, new EqualizerViewKt$BandDetail$2(eQBand, appSettings, num, (Function0) rememberedValue, theme, function0), composerImpl), composerImpl, 27696, 5);
        }
        RecomposeScopeImpl endRestartGroup2 = composerImpl.endRestartGroup();
        if (endRestartGroup2 != null) {
            final int i4 = 1;
            endRestartGroup2.block = new Function2() { // from class: com.sonora.player.ui.dsp.EqualizerViewKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i42 = i4;
                    ComposerImpl composerImpl2 = (ComposerImpl) obj;
                    ((Integer) obj2).intValue();
                    switch (i42) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            DspEntryKt.BandDetail(appSettings, num, function0, composerImpl2, AnchoredGroupPath.updateChangedFlags(i | 1));
                            break;
                        default:
                            DspEntryKt.BandDetail(appSettings, num, function0, composerImpl2, AnchoredGroupPath.updateChangedFlags(i | 1));
                            break;
                    }
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void BandSliders(AppSettings appSettings, Integer num, Function1 function1, ComposerImpl composerImpl, int i) {
        int i2;
        boolean z;
        final AppSettings appSettings2 = appSettings;
        boolean z2 = false;
        composerImpl.startRestartGroup(-66964449);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(appSettings2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(num) ? 32 : 16;
        }
        int i3 = 256;
        if ((i & 384) == 0) {
            i2 |= composerImpl.changedInstance(function1) ? 256 : 128;
        }
        int i4 = i2;
        if ((i4 & 147) == 146 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            List eqBands = appSettings.getEqBands();
            boolean eqEnabled = appSettings.getEqEnabled();
            Modifier m97height3ABfNKs = SizeKt.m97height3ABfNKs(SizeKt.FillWholeMaxWidth, 210);
            Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(new Arrangement.SpacedAligned(4), Alignment.Companion.Bottom, composerImpl, 54);
            int i5 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m97height3ABfNKs);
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
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i5))) {
                Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            composerImpl.startReplaceGroup(690266730);
            int size = eqBands.size();
            final int i6 = 0;
            while (i6 < size) {
                composerImpl.startMovableGroup(690267929, Integer.valueOf(i6));
                EQBand eQBand = (EQBand) eqBands.get(i6);
                composerImpl.startReplaceGroup(690276255);
                boolean changedInstance = composerImpl.changedInstance(appSettings2) | composerImpl.changed(i6);
                Object rememberedValue = composerImpl.rememberedValue();
                NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
                if (changedInstance || rememberedValue == neverEqualPolicy) {
                    rememberedValue = new Function1() { // from class: com.sonora.player.ui.dsp.EqualizerViewKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            EQBand changed = (EQBand) obj;
                            Intrinsics.checkNotNullParameter(changed, "changed");
                            AppSettings appSettings3 = AppSettings.this;
                            List eqBands2 = appSettings3.getEqBands();
                            int i7 = i6;
                            if (i7 >= 0 && i7 < eqBands2.size()) {
                                EQBand it = (EQBand) eqBands2.get(i7);
                                Intrinsics.checkNotNullParameter(it, "it");
                                if (!changed.equals(eqBands2.get(i7))) {
                                    ArrayList mutableList = CollectionsKt.toMutableList((Collection) eqBands2);
                                    mutableList.set(i7, changed);
                                    appSettings3.setEqBands(mutableList);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    composerImpl.updateRememberedValue(rememberedValue);
                }
                Function1 function12 = (Function1) rememberedValue;
                composerImpl.end(z2);
                boolean z3 = (num != null && num.intValue() == i6) ? true : z2;
                composerImpl.startReplaceGroup(690283036);
                boolean changed = ((i4 & 896) == i3) | composerImpl.changed(i6);
                Object rememberedValue2 = composerImpl.rememberedValue();
                if (changed || rememberedValue2 == neverEqualPolicy) {
                    z = false;
                    rememberedValue2 = new EqualizerViewKt$$ExternalSyntheticLambda17(i6, 0, function1);
                    composerImpl.updateRememberedValue(rememberedValue2);
                } else {
                    z = false;
                }
                Function0 function0 = (Function0) rememberedValue2;
                composerImpl.end(z);
                composerImpl.startReplaceGroup(690284599);
                boolean changedInstance2 = composerImpl.changedInstance(appSettings2);
                Object rememberedValue3 = composerImpl.rememberedValue();
                if (changedInstance2 || rememberedValue3 == neverEqualPolicy) {
                    rememberedValue3 = new DSPHomeViewKt$$ExternalSyntheticLambda21(appSettings2, 15);
                    composerImpl.updateRememberedValue(rememberedValue3);
                }
                composerImpl.end(false);
                int i7 = i6;
                EQBandSlider(eQBand, function12, z3, eqEnabled, function0, (Function0) rememberedValue3, SizeKt.fillMaxHeight(rowScopeInstance.weight(Modifier.Companion.$$INSTANCE, 1.0f, true), 1.0f), i7, composerImpl, 384);
                composerImpl.end(false);
                i6 = i7 + 1;
                appSettings2 = appSettings;
                z2 = false;
                i4 = i4;
                i3 = 256;
                size = size;
                rowScopeInstance = rowScopeInstance;
                eqBands = eqBands;
            }
            composerImpl.end(z2);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MenusKt$$ExternalSyntheticLambda2(i, 4, appSettings, num, function1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void CardTitle(String str, String str2, Modifier modifier, ComposerImpl composerImpl, int i, int i2) {
        int i3;
        Modifier modifier2;
        Modifier modifier3;
        RecomposeScopeImpl endRestartGroup;
        composerImpl.startRestartGroup(-1210709809);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImpl.changed(str2) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= composerImpl.changed(modifier2) ? 256 : 128;
            if ((i3 & 147) == 146 || !composerImpl.getSkipping()) {
                Modifier modifier4 = i4 == 0 ? Modifier.Companion.$$INSTANCE : modifier2;
                DurationKt.m729IconLabelWMdw5o4(str, str2, modifier4, 15, FontWeight.SemiBold, ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).textPrimary, 0L, composerImpl, (i3 & 14) | 27648 | (i3 & 112) | (i3 & 896), 64);
                modifier3 = modifier4;
            } else {
                composerImpl.skipToGroupEnd();
                modifier3 = modifier2;
            }
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.block = new DspPartsKt$$ExternalSyntheticLambda7(str, str2, modifier3, i, i2, 0);
                return;
            }
            return;
        }
        modifier2 = modifier;
        if ((i3 & 147) == 146) {
        }
        if (i4 == 0) {
        }
        DurationKt.m729IconLabelWMdw5o4(str, str2, modifier4, 15, FontWeight.SemiBold, ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).textPrimary, 0L, composerImpl, (i3 & 14) | 27648 | (i3 & 112) | (i3 & 896), 64);
        modifier3 = modifier4;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final void DSPHomeView(int i, ComposerImpl composerImpl) {
        composerImpl.startRestartGroup(674469457);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            DSPHomeViewKt.DSPHomeScreen(6, composerImpl, false);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MainActivityKt$$ExternalSyntheticLambda0(i, 27);
        }
    }

    public static final void DSPSheet(Function0 onDismiss, ComposerImpl composerImpl, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        composerImpl.startRestartGroup(-524459002);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(onDismiss) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Collections.ThemedSheet(onDismiss, null, SheetDetents.large, false, null, null, null, null, false, false, null, null, null, false, false, ComposableSingletons$DspEntryKt.f39lambda2, composerImpl, (i2 & 14) | 384, 196608, 32762);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DspEntryKt$$ExternalSyntheticLambda0(onDismiss, i, 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002b  */
    /* renamed from: DspCard-o3XDK20, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m702DspCardo3XDK20(Modifier modifier, float f, float f2, Alignment.Horizontal horizontal, ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i, int i2) {
        float f3;
        int i3;
        float f4;
        int i4;
        Alignment.Horizontal horizontal2;
        float f5;
        float f6;
        int i5;
        Alignment.Horizontal horizontal3;
        Modifier modifier2;
        RecomposeScopeImpl endRestartGroup;
        composerImpl.startRestartGroup(287350592);
        int i6 = i | 6;
        int i7 = i2 & 2;
        if (i7 != 0) {
            i6 = i | 54;
        } else if ((i & 48) == 0) {
            f3 = f;
            i6 |= composerImpl.changed(f) ? 32 : 16;
            i3 = i2 & 4;
            if (i3 == 0) {
                i6 |= 384;
            } else if ((i & 384) == 0) {
                f4 = f2;
                i6 |= composerImpl.changed(f4) ? 256 : 128;
                i4 = i2 & 8;
                if (i4 != 0) {
                    i6 |= 3072;
                } else if ((i & 3072) == 0) {
                    horizontal2 = horizontal;
                    i6 |= composerImpl.changed(horizontal2) ? 2048 : 1024;
                    if ((i & 24576) == 0) {
                        i6 |= composerImpl.changedInstance(composableLambdaImpl) ? 16384 : 8192;
                    }
                    if ((i6 & 9363) == 9362 || !composerImpl.getSkipping()) {
                        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                        f5 = i7 == 0 ? 12 : f3;
                        f6 = i3 == 0 ? 14 : f4;
                        if (i4 != 0) {
                            horizontal2 = Alignment.Companion.Start;
                        }
                        Modifier m90padding3ABfNKs = OffsetKt.m90padding3ABfNKs(DurationKt.m740cardBackgroundwH6b6FI$default(SizeKt.FillWholeMaxWidth, (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)), f6);
                        Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
                        int i8 = (i6 >> 3) & 8064;
                        ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(f5), horizontal2, composerImpl, (i8 >> 3) & 112);
                        i5 = composerImpl.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                        Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m90padding3ABfNKs);
                        ComposeUiNode.Companion.getClass();
                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                        composerImpl.startReusableNode();
                        if (composerImpl.inserting) {
                            composerImpl.useNode();
                        } else {
                            composerImpl.createNode(layoutNode$Companion$Constructor$1);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                        AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                        if (!composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i5))) {
                            Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$1);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
                        composableLambdaImpl.invoke(ColumnScopeInstance.INSTANCE, composerImpl, Integer.valueOf(((i8 >> 6) & 112) | 6));
                        composerImpl.end(true);
                        horizontal3 = horizontal2;
                        modifier2 = companion;
                    } else {
                        composerImpl.skipToGroupEnd();
                        modifier2 = modifier;
                        f5 = f3;
                        f6 = f4;
                        horizontal3 = horizontal2;
                    }
                    endRestartGroup = composerImpl.endRestartGroup();
                    if (endRestartGroup == null) {
                        endRestartGroup.block = new DspPartsKt$$ExternalSyntheticLambda5(modifier2, f5, f6, horizontal3, composableLambdaImpl, i, i2);
                        return;
                    }
                    return;
                }
                horizontal2 = horizontal;
                if ((i & 24576) == 0) {
                }
                if ((i6 & 9363) == 9362) {
                }
                Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                if (i7 == 0) {
                }
                if (i3 == 0) {
                }
                if (i4 != 0) {
                }
                Modifier m90padding3ABfNKs2 = OffsetKt.m90padding3ABfNKs(DurationKt.m740cardBackgroundwH6b6FI$default(SizeKt.FillWholeMaxWidth, (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)), f6);
                Arrangement$End$1 arrangement$End$12 = Arrangement.Start;
                int i82 = (i6 >> 3) & 8064;
                ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(f5), horizontal2, composerImpl, (i82 >> 3) & 112);
                i5 = composerImpl.compoundKeyHash;
                PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
                Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, m90padding3ABfNKs2);
                ComposeUiNode.Companion.getClass();
                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
                composerImpl.startReusableNode();
                if (composerImpl.inserting) {
                }
                AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetCompositeKeyHash;
                if (!composerImpl.inserting) {
                }
                Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$12);
                AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, ComposeUiNode.Companion.SetModifier);
                composableLambdaImpl.invoke(ColumnScopeInstance.INSTANCE, composerImpl, Integer.valueOf(((i82 >> 6) & 112) | 6));
                composerImpl.end(true);
                horizontal3 = horizontal2;
                modifier2 = companion2;
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            f4 = f2;
            i4 = i2 & 8;
            if (i4 != 0) {
            }
            horizontal2 = horizontal;
            if ((i & 24576) == 0) {
            }
            if ((i6 & 9363) == 9362) {
            }
            Modifier.Companion companion22 = Modifier.Companion.$$INSTANCE;
            if (i7 == 0) {
            }
            if (i3 == 0) {
            }
            if (i4 != 0) {
            }
            Modifier m90padding3ABfNKs22 = OffsetKt.m90padding3ABfNKs(DurationKt.m740cardBackgroundwH6b6FI$default(SizeKt.FillWholeMaxWidth, (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)), f6);
            Arrangement$End$1 arrangement$End$122 = Arrangement.Start;
            int i822 = (i6 >> 3) & 8064;
            ColumnMeasurePolicy columnMeasurePolicy22 = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(f5), horizontal2, composerImpl, (i822 >> 3) & 112);
            i5 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope22 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier22 = Actual_jvmKt.materializeModifier(composerImpl, m90padding3ABfNKs22);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$122 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
            }
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy22, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope22, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$122 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (!composerImpl.inserting) {
            }
            Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$122);
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier22, ComposeUiNode.Companion.SetModifier);
            composableLambdaImpl.invoke(ColumnScopeInstance.INSTANCE, composerImpl, Integer.valueOf(((i822 >> 6) & 112) | 6));
            composerImpl.end(true);
            horizontal3 = horizontal2;
            modifier2 = companion22;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        f3 = f;
        i3 = i2 & 4;
        if (i3 == 0) {
        }
        f4 = f2;
        i4 = i2 & 8;
        if (i4 != 0) {
        }
        horizontal2 = horizontal;
        if ((i & 24576) == 0) {
        }
        if ((i6 & 9363) == 9362) {
        }
        Modifier.Companion companion222 = Modifier.Companion.$$INSTANCE;
        if (i7 == 0) {
        }
        if (i3 == 0) {
        }
        if (i4 != 0) {
        }
        Modifier m90padding3ABfNKs222 = OffsetKt.m90padding3ABfNKs(DurationKt.m740cardBackgroundwH6b6FI$default(SizeKt.FillWholeMaxWidth, (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)), f6);
        Arrangement$End$1 arrangement$End$1222 = Arrangement.Start;
        int i8222 = (i6 >> 3) & 8064;
        ColumnMeasurePolicy columnMeasurePolicy222 = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(f5), horizontal2, composerImpl, (i8222 >> 3) & 112);
        i5 = composerImpl.compoundKeyHash;
        PersistentCompositionLocalMap currentCompositionLocalScope222 = composerImpl.currentCompositionLocalScope();
        Modifier materializeModifier222 = Actual_jvmKt.materializeModifier(composerImpl, m90padding3ABfNKs222);
        ComposeUiNode.Companion.getClass();
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1222 = ComposeUiNode.Companion.Constructor;
        composerImpl.startReusableNode();
        if (composerImpl.inserting) {
        }
        AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy222, ComposeUiNode.Companion.SetMeasurePolicy);
        AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope222, ComposeUiNode.Companion.SetResolvedCompositionLocals);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1222 = ComposeUiNode.Companion.SetCompositeKeyHash;
        if (!composerImpl.inserting) {
        }
        Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$1222);
        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier222, ComposeUiNode.Companion.SetModifier);
        composableLambdaImpl.invoke(ColumnScopeInstance.INSTANCE, composerImpl, Integer.valueOf(((i8222 >> 6) & 112) | 6));
        composerImpl.end(true);
        horizontal3 = horizontal2;
        modifier2 = companion222;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void DspNote(String text, Modifier modifier, Number number, ComposerImpl composerImpl, int i, int i2) {
        int i3;
        Number number2;
        Modifier modifier2;
        Number number3;
        RecomposeScopeImpl endRestartGroup;
        Intrinsics.checkNotNullParameter(text, "text");
        composerImpl.startRestartGroup(-465418610);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(text) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i3 | 48;
        int i5 = i2 & 4;
        if (i5 != 0) {
            i4 = i3 | 432;
        } else if ((i & 384) == 0) {
            number2 = number;
            i4 |= composerImpl.changedInstance(number2) ? 256 : 128;
            if ((i4 & 147) == 146 || !composerImpl.getSkipping()) {
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                if (i5 != 0) {
                    number2 = 11;
                }
                TextKt.m227Text4IGK_g(text, SizeKt.FillWholeMaxWidth, ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(number2, null, false, composerImpl, 6), composerImpl, i4 & 14, 0, 65528);
                modifier2 = companion;
                number3 = number2;
            } else {
                composerImpl.skipToGroupEnd();
                modifier2 = modifier;
                number3 = number2;
            }
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.block = new DspPartsKt$$ExternalSyntheticLambda7(text, modifier2, number3, i, i2);
                return;
            }
            return;
        }
        number2 = number;
        if ((i4 & 147) == 146) {
        }
        Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
        if (i5 != 0) {
        }
        TextKt.m227Text4IGK_g(text, SizeKt.FillWholeMaxWidth, ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(number2, null, false, composerImpl, 6), composerImpl, i4 & 14, 0, 65528);
        modifier2 = companion2;
        number3 = number2;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final void DspToggle(String str, boolean z, Function1 onCheckedChange, Modifier modifier, ComposerImpl composerImpl, int i) {
        int i2;
        Modifier modifier2;
        Intrinsics.checkNotNullParameter(onCheckedChange, "onCheckedChange");
        composerImpl.startRestartGroup(562858508);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changedInstance(onCheckedChange) ? 256 : 128;
        }
        int i3 = i2 | 3072;
        if ((i3 & 1171) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            int i4 = i3 >> 3;
            SwitchRow((i4 & 896) | (i4 & 14) | 3072 | (i4 & 112), 0, composerImpl, ThreadMap_jvmKt.rememberComposableLambda(350763924, new DspPartsKt$DspToggle$1(0, (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme), str), composerImpl), companion, onCheckedChange, z);
            modifier2 = companion;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DspPartsKt$$ExternalSyntheticLambda8(str, z, onCheckedChange, modifier2, i, 0);
        }
    }

    public static final void EQBandSlider(EQBand band, Function1 onBandChange, final boolean z, boolean z2, Function0 onSelect, Function0 onChange, Modifier modifier, final int i, ComposerImpl composerImpl, int i2) {
        int i3;
        Theme theme;
        long Color;
        long j;
        long j2;
        String fixed;
        String str;
        ComposerImpl composerImpl2;
        Modifier modifier2;
        Theme theme2;
        boolean z3;
        Object obj = gainRange;
        Intrinsics.checkNotNullParameter(band, "band");
        Intrinsics.checkNotNullParameter(onBandChange, "onBandChange");
        Intrinsics.checkNotNullParameter(onSelect, "onSelect");
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        composerImpl.startRestartGroup(-1844930059);
        if ((i2 & 6) == 0) {
            i3 = (composerImpl.changed(band) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerImpl.changedInstance(onBandChange) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerImpl.changed(obj) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= composerImpl.changed(z) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= composerImpl.changed(z2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= composerImpl.changedInstance(onSelect) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= composerImpl.changedInstance(onChange) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= composerImpl.changed(modifier) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i3 |= composerImpl.changed(i) ? 67108864 : 33554432;
        }
        if ((i3 & 38347923) == 38347922 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme3 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            final float floatValue = Float.valueOf(-12.0f).floatValue();
            final float floatValue2 = Float.valueOf(12.0f).floatValue();
            final MutableState rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(band, composerImpl);
            final MutableState rememberUpdatedState2 = AnchoredGroupPath.rememberUpdatedState(onBandChange, composerImpl);
            MutableState rememberUpdatedState3 = AnchoredGroupPath.rememberUpdatedState(onSelect, composerImpl);
            final MutableState rememberUpdatedState4 = AnchoredGroupPath.rememberUpdatedState(onChange, composerImpl);
            composerImpl.startReplaceGroup(1194878155);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj2 = Composer$Companion.Empty;
            if (rememberedValue == obj2) {
                rememberedValue = new TrackBounds();
                composerImpl.updateRememberedValue(rememberedValue);
            }
            TrackBounds trackBounds = (TrackBounds) rememberedValue;
            Object m = ErrorCode$EnumUnboxingLocalUtility.m(1194879497, composerImpl, false);
            Object obj3 = m;
            if (m == obj2) {
                TapMemory tapMemory = new TapMemory();
                tapMemory.time = Long.MIN_VALUE;
                composerImpl.updateRememberedValue(tapMemory);
                obj3 = tapMemory;
            }
            TapMemory tapMemory2 = (TapMemory) obj3;
            composerImpl.end(false);
            Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
            composerImpl.startReplaceGroup(1194882196);
            boolean changed = composerImpl.changed(density);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changed || rememberedValue2 == obj2) {
                rememberedValue2 = new Stroke(density.mo59toPx0680j_4(2), 0.0f, 0, 0, null, 30);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            final Stroke stroke = (Stroke) rememberedValue2;
            composerImpl.end(false);
            composerImpl.startReplaceGroup(1194885726);
            boolean changed2 = composerImpl.changed(floatValue) | composerImpl.changed(floatValue2);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changed2 || rememberedValue3 == obj2) {
                rememberedValue3 = new Function1() { // from class: com.sonora.player.ui.dsp.EqualizerViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        float floatValue3 = ((Float) obj4).floatValue();
                        EQBand eQBand = (EQBand) rememberUpdatedState.getValue();
                        float max = Math.max(floatValue, Math.min(floatValue2, floatValue3));
                        if (eQBand.gain != max) {
                            ((Function1) rememberUpdatedState2.getValue()).invoke(EQBand.copy$default(eQBand, 0.0f, max, 0.0f, null, false, 59));
                        }
                        ((Function0) rememberUpdatedState4.getValue()).invoke();
                        return Unit.INSTANCE;
                    }
                };
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            final Function1 function1 = (Function1) rememberedValue3;
            composerImpl.end(false);
            final long j3 = theme3.surfaceElevated;
            long j4 = theme3.textSecondary;
            long j5 = theme3.accent;
            if (z2) {
                theme = theme3;
                Color = ColorKt.Color(Color.m319getRedimpl(j5), Color.m318getGreenimpl(j5), Color.m316getBlueimpl(j5), band.bypass ? 0.3f : 0.85f, Color.m317getColorSpaceimpl(j5));
            } else {
                theme = theme3;
                Color = ColorKt.Color(Color.m319getRedimpl(j4), Color.m318getGreenimpl(j4), Color.m316getBlueimpl(j4), 0.35f, Color.m317getColorSpaceimpl(j4));
            }
            long j6 = Color;
            long j7 = z2 ? j5 : j4;
            long j8 = z ? j5 : j4;
            float f = band.frequency;
            if (f >= 1000.0f) {
                float f2 = f / 1000;
                j = j7;
                double d = f2;
                j2 = j6;
                fixed = ErrorCode$EnumUnboxingLocalUtility.m$1(f2 == ((float) Math.rint(d)) ? DspFormat.fixed(d, 0, false) : DspFormat.fixed(d, 1, false), "k");
            } else {
                j = j7;
                j2 = j6;
                fixed = DspFormat.fixed(f, 0, false);
            }
            final String str2 = fixed;
            Modifier alpha = ClipKt.alpha(modifier, z2 ? 1.0f : 0.5f);
            composerImpl.startReplaceGroup(1194912807);
            boolean changed3 = ((234881024 & i3) == 67108864) | composerImpl.changed(str2);
            final float f3 = band.gain;
            boolean changed4 = changed3 | composerImpl.changed(f3) | composerImpl.changed(floatValue) | composerImpl.changed(floatValue2) | composerImpl.changed(function1);
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (changed4 || rememberedValue4 == obj2) {
                rememberedValue4 = new Function1() { // from class: com.sonora.player.ui.dsp.EqualizerViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        SemanticsConfiguration semantics = (SemanticsConfiguration) obj4;
                        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                        int i4 = i;
                        SemanticsPropertiesKt.setContentDescription(semantics, (i4 >= 0 ? Scale$$ExternalSyntheticOutline0.m(i4 + 1, "Band ", ", ") : "") + str2 + " hertz");
                        float f4 = f3;
                        String m$1 = ErrorCode$EnumUnboxingLocalUtility.m$1(DspFormat.fixed((double) f4, 0, true), " decibels");
                        SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.StateDescription;
                        KProperty kProperty = SemanticsPropertiesKt.$$delegatedProperties[0];
                        semanticsPropertyKey.setValue(semantics, m$1);
                        boolean isNaN = Float.isNaN(f4);
                        float f5 = floatValue;
                        if (isNaN) {
                            f4 = f5;
                        }
                        SemanticsPropertiesKt.setProgressBarRangeInfo(semantics, new ProgressBarRangeInfo(f4, new ClosedFloatRange(f5, floatValue2), 0));
                        semantics.set(SemanticsActions.SetProgress, new AccessibilityAction(null, new DspPartsKt$$ExternalSyntheticLambda1(3, function1)));
                        return Unit.INSTANCE;
                    }
                };
                composerImpl.updateRememberedValue(rememberedValue4);
            }
            composerImpl.end(false);
            Modifier semantics = SemanticsModifierKt.semantics(alpha, true, (Function1) rememberedValue4);
            Float valueOf = Float.valueOf(floatValue);
            Float valueOf2 = Float.valueOf(floatValue2);
            composerImpl.startReplaceGroup(1194928900);
            boolean changedInstance = composerImpl.changedInstance(trackBounds) | composerImpl.changed(rememberUpdatedState3) | composerImpl.changedInstance(tapMemory2) | composerImpl.changed(function1) | composerImpl.changed(floatValue) | composerImpl.changed(floatValue2);
            Object rememberedValue5 = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue5 == obj2) {
                rememberedValue5 = new EqualizerViewKt$EQBandSlider$2$1(trackBounds, tapMemory2, function1, floatValue, floatValue2, rememberUpdatedState3, null);
                composerImpl.updateRememberedValue(rememberedValue5);
            }
            composerImpl.end(false);
            PointerEvent pointerEvent = SuspendingPointerInputFilterKt.EmptyPointerEvent;
            Modifier then = semantics.then(new SuspendPointerInputElement(valueOf, valueOf2, (Function2) rememberedValue5, 4));
            BiasAlignment.Horizontal horizontal = Alignment.Companion.CenterHorizontally;
            Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(6), horizontal, composerImpl, 54);
            int i4 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, then);
            ComposeUiNode.Companion.getClass();
            Function0 function0 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(function0);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i4))) {
                Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            TextKt.m227Text4IGK_g(DspFormat.fixed(f3, 0, true), null, j8, 0L, null, null, null, 0L, null, null, 0L, 1, false, 1, 0, null, ImageLoaders.system(9, FontWeight.SemiBold, true, composerImpl, 0), composerImpl, 0, 3504, 51194);
            Modifier then2 = columnScopeInstance.weight(Modifier.Companion.$$INSTANCE, true).then(SizeKt.FillWholeMaxWidth);
            composerImpl.startReplaceGroup(1154372216);
            boolean changedInstance2 = composerImpl.changedInstance(trackBounds);
            Object rememberedValue6 = composerImpl.rememberedValue();
            if (changedInstance2 || rememberedValue6 == obj2) {
                rememberedValue6 = new DiskLruCache$$ExternalSyntheticLambda0(17, trackBounds);
                composerImpl.updateRememberedValue(rememberedValue6);
            }
            composerImpl.end(false);
            Modifier onPlaced = LayoutIdKt.onPlaced(then2, (Function1) rememberedValue6);
            composerImpl.startReplaceGroup(1154379912);
            final long j9 = j2;
            boolean changed5 = composerImpl.changed(f3) | composerImpl.changed(floatValue) | composerImpl.changed(floatValue2) | composerImpl.changed(j3) | composerImpl.changed(j9) | ((i3 & 7168) == 2048);
            final long j10 = j;
            boolean changed6 = changed5 | composerImpl.changed(j10) | composerImpl.changedInstance(stroke);
            Object rememberedValue7 = composerImpl.rememberedValue();
            if (changed6 || rememberedValue7 == obj2) {
                str = str2;
                composerImpl2 = composerImpl;
                modifier2 = onPlaced;
                theme2 = theme;
                z3 = false;
                Object obj4 = new Function1() { // from class: com.sonora.player.ui.dsp.EqualizerViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj5) {
                        long Color2;
                        long Color3;
                        long Color4;
                        DrawScope drawBehind = (DrawScope) obj5;
                        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
                        float m292getHeightimpl = Size.m292getHeightimpl(drawBehind.mo391getSizeNHjbRc());
                        float f4 = 2;
                        float m294getWidthimpl = Size.m294getWidthimpl(drawBehind.mo391getSizeNHjbRc()) / f4;
                        float f5 = 1;
                        float f6 = floatValue2;
                        float f7 = floatValue;
                        float f8 = f6 - f7;
                        float f9 = (f5 - (f8 <= 0.0f ? 0.5f : (f3 - f7) / f8)) * m292getHeightimpl;
                        float mo59toPx0680j_4 = drawBehind.mo59toPx0680j_4(5);
                        float f10 = mo59toPx0680j_4 / f4;
                        float f11 = m294getWidthimpl - f10;
                        drawBehind.mo376drawRoundRectuAw5IA(j3, (r26 & 2) != 0 ? 0L : TsUtil.Offset(f11, 0.0f), FragmentManager$FragmentIntentSenderContract.Size(mo59toPx0680j_4, m292getHeightimpl), Trace.CornerRadius(f10, f10), (r26 & 16) != 0 ? Fill.INSTANCE : null, (r26 & 32) != 0 ? 1.0f : 0.0f, null, 3);
                        float f12 = m292getHeightimpl / f4;
                        float min = Math.min(f12, f9);
                        float max = Math.max(drawBehind.mo59toPx0680j_4(f5), Math.abs(f12 - f9));
                        float min2 = Math.min(mo59toPx0680j_4, max) / f4;
                        drawBehind.mo376drawRoundRectuAw5IA(j9, (r26 & 2) != 0 ? 0L : TsUtil.Offset(f11, min), FragmentManager$FragmentIntentSenderContract.Size(mo59toPx0680j_4, max), Trace.CornerRadius(min2, min2), (r26 & 16) != 0 ? Fill.INSTANCE : null, (r26 & 32) != 0 ? 1.0f : 0.0f, null, 3);
                        boolean z4 = z;
                        float mo59toPx0680j_42 = drawBehind.mo59toPx0680j_4(z4 ? 8 : 6);
                        float mo59toPx0680j_43 = drawBehind.mo59toPx0680j_4(f5) + f9;
                        long j11 = Color.Black;
                        Color2 = ColorKt.Color(Color.m319getRedimpl(j11), Color.m318getGreenimpl(j11), Color.m316getBlueimpl(j11), 0.1f, Color.m317getColorSpaceimpl(j11));
                        drawBehind.mo368drawCircleVaOC9Bg(Color2, drawBehind.mo59toPx0680j_4((float) 2.5d) + mo59toPx0680j_42, (r20 & 4) != 0 ? drawBehind.mo390getCenterF1C5BW0() : TsUtil.Offset(m294getWidthimpl, mo59toPx0680j_43), (r20 & 8) != 0 ? 1.0f : 0.0f, (r20 & 16) != 0 ? Fill.INSTANCE : null, null, 3);
                        Color3 = ColorKt.Color(Color.m319getRedimpl(j11), Color.m318getGreenimpl(j11), Color.m316getBlueimpl(j11), 0.14f, Color.m317getColorSpaceimpl(j11));
                        drawBehind.mo368drawCircleVaOC9Bg(Color3, drawBehind.mo59toPx0680j_4(f5) + mo59toPx0680j_42, (r20 & 4) != 0 ? drawBehind.mo390getCenterF1C5BW0() : TsUtil.Offset(m294getWidthimpl, mo59toPx0680j_43), (r20 & 8) != 0 ? 1.0f : 0.0f, (r20 & 16) != 0 ? Fill.INSTANCE : null, null, 3);
                        drawBehind.mo368drawCircleVaOC9Bg(j10, mo59toPx0680j_42, (r20 & 4) != 0 ? drawBehind.mo390getCenterF1C5BW0() : TsUtil.Offset(m294getWidthimpl, f9), (r20 & 8) != 0 ? 1.0f : 0.0f, (r20 & 16) != 0 ? Fill.INSTANCE : null, null, 3);
                        if (z4) {
                            Color4 = ColorKt.Color(Color.m319getRedimpl(r1), Color.m318getGreenimpl(r1), Color.m316getBlueimpl(r1), 0.8f, Color.m317getColorSpaceimpl(Color.White));
                            drawBehind.mo368drawCircleVaOC9Bg(Color4, mo59toPx0680j_42, (r20 & 4) != 0 ? drawBehind.mo390getCenterF1C5BW0() : TsUtil.Offset(m294getWidthimpl, f9), (r20 & 8) != 0 ? 1.0f : 0.0f, (r20 & 16) != 0 ? Fill.INSTANCE : stroke, null, 3);
                        }
                        return Unit.INSTANCE;
                    }
                };
                composerImpl2.updateRememberedValue(obj4);
                rememberedValue7 = obj4;
            } else {
                modifier2 = onPlaced;
                str = str2;
                theme2 = theme;
                z3 = false;
                composerImpl2 = composerImpl;
            }
            composerImpl2.end(z3);
            OffsetKt.Spacer(composerImpl2, ClipKt.drawBehind(modifier2, (Function1) rememberedValue7));
            TextKt.m227Text4IGK_g(str, null, theme2.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 1, false, 1, 0, null, ImageLoaders.system(Double.valueOf(8.5d), FontWeight.Medium, z3, composerImpl2, 4), composerImpl, 0, 3504, 51194);
            composerImpl2.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new ListsKt$$ExternalSyntheticLambda19(band, onBandChange, z, z2, onSelect, onChange, modifier, i, i2);
        }
    }

    public static final void EQCurveView(final List bands, final float f, final boolean z, final Integer num, final Modifier modifier, ComposerImpl composerImpl, final int i) {
        int i2;
        Object m9verticalGradient8A3gB4$default;
        Modifier modifier2;
        ComposerImpl composerImpl2;
        Intrinsics.checkNotNullParameter(bands, "bands");
        composerImpl.startRestartGroup(-1169604500);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(bands) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changed(num) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImpl.changed(modifier) ? 16384 : 8192;
        }
        if ((i2 & 9363) == 9362 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            final long j = z ? theme.accent : theme.textSecondary;
            long j2 = theme.separator;
            final long m = Scale$$ExternalSyntheticOutline0.m(0.5f, j2, j2);
            composerImpl.startReplaceGroup(1932279820);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (rememberedValue == obj) {
                rememberedValue = ColorKt.Path();
                composerImpl.updateRememberedValue(rememberedValue);
            }
            final Path path = (Path) rememberedValue;
            Object m2 = ErrorCode$EnumUnboxingLocalUtility.m(1932280940, composerImpl, false);
            if (m2 == obj) {
                m2 = ColorKt.Path();
                composerImpl.updateRememberedValue(m2);
            }
            final Path path2 = (Path) m2;
            Object m3 = ErrorCode$EnumUnboxingLocalUtility.m(1932282215, composerImpl, false);
            if (m3 == obj) {
                m3 = new float[221];
                composerImpl.updateRememberedValue(m3);
            }
            final float[] fArr = (float[]) m3;
            composerImpl.end(false);
            composerImpl.startReplaceGroup(1932284457);
            boolean changed = composerImpl.changed(j);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changed || rememberedValue2 == obj) {
                m9verticalGradient8A3gB4$default = Lock.m9verticalGradient8A3gB4$default(CollectionsKt__CollectionsKt.listOf((Object[]) new Color[]{new Color(Scale$$ExternalSyntheticOutline0.m(0.28f, j, j)), new Color(Scale$$ExternalSyntheticOutline0.m(0.02f, j, j))}), 0.0f, 0.0f, 14);
                composerImpl.updateRememberedValue(m9verticalGradient8A3gB4$default);
            } else {
                m9verticalGradient8A3gB4$default = rememberedValue2;
            }
            final Brush brush = (Brush) m9verticalGradient8A3gB4$default;
            composerImpl.end(false);
            Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
            composerImpl.startReplaceGroup(1932290972);
            boolean changed2 = composerImpl.changed(density);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changed2 || rememberedValue3 == obj) {
                rememberedValue3 = new Stroke(density.mo59toPx0680j_4(2), 0.0f, 0, 0, null, 30);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            final Stroke stroke = (Stroke) rememberedValue3;
            composerImpl.end(false);
            Modifier m92paddingVpY3zN4$default = OffsetKt.m92paddingVpY3zN4$default(modifier, 0.0f, 8, 1);
            composerImpl.startReplaceGroup(1932297037);
            boolean changedInstance = composerImpl.changedInstance(bands) | ((i2 & 112) == 32) | composerImpl.changedInstance(fArr) | composerImpl.changedInstance(path) | composerImpl.changedInstance(path2) | composerImpl.changed(m);
            final long j3 = theme.separator;
            boolean changed3 = changedInstance | composerImpl.changed(j3) | composerImpl.changed(j) | composerImpl.changedInstance(stroke) | composerImpl.changed(brush) | ((i2 & 7168) == 2048);
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (changed3 || rememberedValue4 == obj) {
                modifier2 = m92paddingVpY3zN4$default;
                composerImpl2 = composerImpl;
                rememberedValue4 = new Function1() { // from class: com.sonora.player.ui.dsp.EqualizerViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        float f2;
                        CacheDrawScope drawWithCache = (CacheDrawScope) obj2;
                        Intrinsics.checkNotNullParameter(drawWithCache, "$this$drawWithCache");
                        final float m294getWidthimpl = Size.m294getWidthimpl(drawWithCache.cacheParams.mo244getSizeNHjbRc());
                        final float m292getHeightimpl = Size.m292getHeightimpl(drawWithCache.cacheParams.mo244getSizeNHjbRc());
                        float density2 = 6 * drawWithCache.getDensity();
                        final float y = EQCurveMath.y(0.0d, m292getHeightimpl, density2);
                        final List bands2 = bands;
                        Intrinsics.checkNotNullParameter(bands2, "bands");
                        float[] out = fArr;
                        Intrinsics.checkNotNullParameter(out, "out");
                        ArrayList filters = EqResponse.filters(bands2, 48000.0d);
                        int i3 = 0;
                        int i4 = 0;
                        while (true) {
                            f2 = f;
                            if (i4 >= 221) {
                                break;
                            }
                            out[i4] = (float) Math.max(-15.0d, Math.min(15.0d, EqResponse.responseDB(EQCurveMath.curveHz[i4], filters, 48000.0d) + f2));
                            i4++;
                            drawWithCache = drawWithCache;
                            density2 = density2;
                        }
                        CacheDrawScope cacheDrawScope = drawWithCache;
                        float f3 = density2;
                        final AndroidPath androidPath = (AndroidPath) path;
                        androidPath.rewind();
                        final AndroidPath androidPath2 = (AndroidPath) path2;
                        androidPath2.rewind();
                        while (true) {
                            float f4 = (i3 * m294getWidthimpl) / 220;
                            final float f5 = f2;
                            final float f6 = f3;
                            float y2 = EQCurveMath.y(out[i3], m292getHeightimpl, f6);
                            if (i3 == 0) {
                                androidPath.moveTo(f4, y2);
                                androidPath2.moveTo(f4, y2);
                            } else {
                                androidPath.lineTo(f4, y2);
                                androidPath2.lineTo(f4, y2);
                            }
                            if (i3 == 220) {
                                androidPath2.lineTo(m294getWidthimpl, y);
                                androidPath2.lineTo(0.0f, y);
                                androidPath2.internalPath.close();
                                final float density3 = cacheDrawScope.getDensity() * ((float) 0.5d);
                                final float density4 = cacheDrawScope.getDensity() * 1;
                                final float density5 = cacheDrawScope.getDensity() * 3;
                                final float density6 = cacheDrawScope.getDensity() * 5;
                                final Brush brush2 = brush;
                                final Integer num2 = num;
                                final long j4 = m;
                                final long j5 = j3;
                                final long j6 = j;
                                final Stroke stroke2 = stroke;
                                return cacheDrawScope.onDrawWithContent(new CacheDrawScope$onDrawBehind$1(0, new Function1() { // from class: com.sonora.player.ui.dsp.EqualizerViewKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj3) {
                                        ImageLoader$Builder imageLoader$Builder;
                                        long j7;
                                        double[] dArr;
                                        int i5;
                                        float f7;
                                        float f8;
                                        ImageLoader$Builder imageLoader$Builder2;
                                        List list;
                                        float f9;
                                        long j8 = j4;
                                        float f10 = density3;
                                        long j9 = j5;
                                        float f11 = y;
                                        float f12 = density4;
                                        Path path3 = androidPath;
                                        long j10 = j6;
                                        Stroke stroke3 = stroke2;
                                        Path path4 = androidPath2;
                                        Brush brush3 = brush2;
                                        List list2 = bands2;
                                        float f13 = f5;
                                        float f14 = f6;
                                        DrawScope onDrawBehind = (DrawScope) obj3;
                                        float f15 = f13;
                                        Intrinsics.checkNotNullParameter(onDrawBehind, "$this$onDrawBehind");
                                        float m294getWidthimpl2 = Size.m294getWidthimpl(onDrawBehind.mo391getSizeNHjbRc());
                                        float m292getHeightimpl2 = Size.m292getHeightimpl(onDrawBehind.mo391getSizeNHjbRc());
                                        ImageLoader$Builder drawContext = onDrawBehind.getDrawContext();
                                        long m649getSizeNHjbRc = drawContext.m649getSizeNHjbRc();
                                        drawContext.getCanvas().save();
                                        try {
                                            ((DrawResult) drawContext.applicationContext).m246clipRectN_I0leg(0.0f, 0.0f, m294getWidthimpl2, m292getHeightimpl2, 1);
                                            dArr = EQCurveMath.gridHz;
                                            i5 = 0;
                                        } catch (Throwable th) {
                                            th = th;
                                            imageLoader$Builder = drawContext;
                                            j7 = m649getSizeNHjbRc;
                                        }
                                        while (true) {
                                            f7 = m294getWidthimpl;
                                            f8 = m292getHeightimpl;
                                            imageLoader$Builder2 = drawContext;
                                            list = list2;
                                            if (i5 >= 8) {
                                                break;
                                            }
                                            try {
                                                double[] dArr2 = EQCurveMath.gridHz;
                                                double log10 = Math.log10(dArr[i5]);
                                                double d = EQCurveMath.logMin;
                                                Stroke stroke4 = stroke3;
                                                float f16 = (float) (f7 * ((log10 - d) / (EQCurveMath.logMax - d)));
                                                float f17 = f15;
                                                int i6 = i5;
                                                long j11 = j8;
                                                long j12 = j8;
                                                imageLoader$Builder = imageLoader$Builder2;
                                                Path path5 = path4;
                                                long j13 = j10;
                                                Path path6 = path3;
                                                try {
                                                    onDrawBehind.mo370drawLineNGM6Ib0(j11, TsUtil.Offset(f16, 0.0f), TsUtil.Offset(f16, f8), f10, 0, null, 1.0f, null, 3);
                                                    i5 = i6 + 1;
                                                    list2 = list;
                                                    drawContext = imageLoader$Builder;
                                                    path3 = path6;
                                                    stroke3 = stroke4;
                                                    path4 = path5;
                                                    j10 = j13;
                                                    f15 = f17;
                                                    j8 = j12;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                imageLoader$Builder = imageLoader$Builder2;
                                            }
                                            th = th2;
                                            j7 = m649getSizeNHjbRc;
                                            Scale$$ExternalSyntheticOutline0.m(imageLoader$Builder, j7);
                                            throw th;
                                        }
                                        imageLoader$Builder = imageLoader$Builder2;
                                        long j14 = j10;
                                        float f18 = f15;
                                        List list3 = list;
                                        onDrawBehind.mo370drawLineNGM6Ib0(j9, TsUtil.Offset(0.0f, f11), TsUtil.Offset(f7, f11), f12, 0, null, 1.0f, null, 3);
                                        DrawScope.m384drawPathLG529CI$default(onDrawBehind, path3, j14, 0.0f, stroke3, 52);
                                        DrawScope.m383drawPathGBMwjPU$default(onDrawBehind, path4, brush3, 0.0f, null, 60);
                                        int size = list3.size();
                                        int i7 = 0;
                                        while (i7 < size) {
                                            List list4 = list3;
                                            EQBand eQBand = (EQBand) list4.get(i7);
                                            if (eQBand.bypass) {
                                                f9 = f14;
                                            } else {
                                                double[] dArr3 = EQCurveMath.gridHz;
                                                double log102 = Math.log10(eQBand.frequency);
                                                double d2 = EQCurveMath.logMin;
                                                float f19 = (float) (((log102 - d2) / (EQCurveMath.logMax - d2)) * f7);
                                                double d3 = eQBand.gain + f18;
                                                f9 = f14;
                                                float y3 = EQCurveMath.y(d3, f8, f9);
                                                if (!Float.isInfinite(f19) && !Float.isNaN(f19) && !Float.isInfinite(y3) && !Float.isNaN(y3)) {
                                                    Integer num3 = num2;
                                                    onDrawBehind.mo368drawCircleVaOC9Bg(j14, (num3 != null && num3.intValue() == i7) ? density6 : density5, (r20 & 4) != 0 ? onDrawBehind.mo390getCenterF1C5BW0() : TsUtil.Offset(f19, y3), (r20 & 8) != 0 ? 1.0f : 0.0f, (r20 & 16) != 0 ? Fill.INSTANCE : null, null, 3);
                                                }
                                            }
                                            i7++;
                                            list3 = list4;
                                            f14 = f9;
                                        }
                                        Scale$$ExternalSyntheticOutline0.m(imageLoader$Builder, m649getSizeNHjbRc);
                                        return Unit.INSTANCE;
                                    }
                                }));
                            }
                            i3++;
                            f3 = f6;
                            f2 = f5;
                        }
                    }
                };
                composerImpl2.updateRememberedValue(rememberedValue4);
            } else {
                modifier2 = m92paddingVpY3zN4$default;
                composerImpl2 = composerImpl;
            }
            composerImpl2.end(false);
            OffsetKt.Spacer(composerImpl2, ClipKt.drawWithCache(modifier2, (Function1) rememberedValue4));
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.dsp.EqualizerViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    Integer num2 = num;
                    Modifier modifier3 = modifier;
                    DspEntryKt.EQCurveView(bands, f, z, num2, modifier3, (ComposerImpl) obj2, updateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void EnableRow(AppSettings appSettings, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(-940086391);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(appSettings) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            boolean eqEnabled = appSettings.getEqEnabled();
            composerImpl.startReplaceGroup(-1534964413);
            boolean changedInstance = composerImpl.changedInstance(appSettings);
            Object rememberedValue = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new EqualizerViewKt$$ExternalSyntheticLambda10(appSettings, 15);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            SwitchRow(3072, 4, composerImpl, ThreadMap_jvmKt.rememberComposableLambda(-2131404543, new MenusKt$ThemedMenu$1.AnonymousClass1(theme, 6, appSettings), composerImpl), null, (Function1) rememberedValue, eqEnabled);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DSPHomeViewKt$$ExternalSyntheticLambda26(appSettings, i, 13);
        }
    }

    public static final void EqualizerView(Modifier modifier, ComposerImpl composerImpl, int i) {
        int i2;
        Modifier modifier2;
        int i3 = 0;
        int i4 = 3;
        composerImpl.startRestartGroup(162267162);
        int i5 = i | 6;
        if ((i5 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            modifier2 = modifier;
            i2 = i;
        } else {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            AppSettings settings = App.getSettings();
            composerImpl.startReplaceGroup(2112948719);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
            if (rememberedValue == obj) {
                rememberedValue = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            MutableState mutableState = (MutableState) rememberedValue;
            Object m = ErrorCode$EnumUnboxingLocalUtility.m(2112950826, composerImpl, false);
            if (m == obj) {
                m = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, neverEqualPolicy);
                composerImpl.updateRememberedValue(m);
            }
            MutableState mutableState2 = (MutableState) m;
            composerImpl.end(false);
            Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
            ListsKt.ThemedScrollColumn(companion, null, false, new Arrangement.SpacedAligned(18), null, ThreadMap_jvmKt.rememberComposableLambda(-415754470, new MenusKt$ThemedMenu$1(settings, mutableState, mutableState2, i4), composerImpl), composerImpl, (i5 & 14) | 199680, 22);
            if (((Boolean) mutableState2.getValue()).booleanValue()) {
                composerImpl.startReplaceGroup(2112981726);
                boolean changedInstance = composerImpl.changedInstance(settings);
                Object rememberedValue2 = composerImpl.rememberedValue();
                if (changedInstance || rememberedValue2 == obj) {
                    rememberedValue2 = new EqualizerViewKt$$ExternalSyntheticLambda10(settings, i3);
                    composerImpl.updateRememberedValue(rememberedValue2);
                }
                Function1 function1 = (Function1) rememberedValue2;
                Object m2 = ErrorCode$EnumUnboxingLocalUtility.m(2112989442, composerImpl, false);
                if (m2 == obj) {
                    m2 = new MenusKt$$ExternalSyntheticLambda4(mutableState2, 9);
                    composerImpl.updateRememberedValue(m2);
                }
                composerImpl.end(false);
                i2 = i;
                DialogsKt.m689TextPromptDialogP0npkNc("Save Preset", null, null, "Preset name", "Save", null, false, 0, 0, function1, (Function0) m2, composerImpl, 27654, 6, 486);
            } else {
                i2 = i;
            }
            modifier2 = companion;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DialogsKt$$ExternalSyntheticLambda7(modifier2, i2, 4);
        }
    }

    public static final void MenuPickerLabel(String str, Modifier modifier, Function1 content, ComposerImpl composerImpl, int i) {
        int i2;
        Modifier modifier2;
        Intrinsics.checkNotNullParameter(content, "content");
        composerImpl.startRestartGroup(-30855996);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i & 384) == 0) {
            i3 |= composerImpl.changedInstance(content) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            CloseableKt.MenuButton(((i3 << 3) & 7168) | 6, 4, composerImpl, ThreadMap_jvmKt.rememberComposableLambda(-1056937338, new DspPartsKt$DspToggle$1(2, (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme), str), composerImpl), ClipKt.clip(companion, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(8)), content, false);
            modifier2 = companion;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MenusKt$$ExternalSyntheticLambda2(i, 3, str, modifier2, content);
        }
    }

    public static final void OutputRow(AppSettings appSettings, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(-2003755445);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(appSettings) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            m702DspCardo3XDK20(null, 8, 0.0f, null, ThreadMap_jvmKt.rememberComposableLambda(-683819011, new DSPHomeViewKt$TempoCard$1(appSettings, (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme), 1), composerImpl), composerImpl, 24624, 13);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DSPHomeViewKt$$ExternalSyntheticLambda26(appSettings, i, 12);
        }
    }

    public static final void PreampRow(AppSettings appSettings, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(-306385141);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(appSettings) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            m702DspCardo3XDK20(null, 8, 0.0f, null, ThreadMap_jvmKt.rememberComposableLambda(1013551293, new DSPHomeViewKt$GainCard$1(appSettings, 7), composerImpl), composerImpl, 24624, 13);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DSPHomeViewKt$$ExternalSyntheticLambda26(appSettings, i, 11);
        }
    }

    /* renamed from: PresetButton-4EFweAY, reason: not valid java name */
    public static final void m703PresetButton4EFweAY(final String str, final boolean z, final Function0 onClick, Modifier modifier, final boolean z2, Number number, float f, float f2, ComposerImpl composerImpl, final int i) {
        int i2;
        final float f3;
        final float f4;
        final Modifier modifier2;
        final Number number2;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        composerImpl.startRestartGroup(-367148868);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changedInstance(onClick) ? 256 : 128;
        }
        int i3 = i2 | 3072;
        if ((i & 24576) == 0) {
            i3 |= composerImpl.changed(z2) ? 16384 : 8192;
        }
        int i4 = i3 | 14352384;
        if ((4793491 & i4) == 4793490 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            modifier2 = modifier;
            number2 = number;
            f4 = f;
            f3 = f2;
        } else {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            final int i5 = 12;
            final float f5 = 8;
            float f6 = 8;
            final Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            RoundedCornerShape m129RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(f6);
            int i6 = i4 >> 6;
            DurationKt.PlainButton(onClick, ImageKt.m34backgroundbw27NRU(companion, z ? theme.accent : theme.surfaceElevated, m129RoundedCornerShape0680j_4), z2, m129RoundedCornerShape0680j_4, ThreadMap_jvmKt.rememberComposableLambda(628055686, new Function3() { // from class: com.sonora.player.ui.dsp.DspPartsKt$PresetButton$1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    BoxScope PlainButton = (BoxScope) obj;
                    ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                    int intValue = ((Number) obj3).intValue();
                    Intrinsics.checkNotNullParameter(PlainButton, "$this$PlainButton");
                    if ((intValue & 17) == 16 && composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    } else {
                        boolean z3 = z;
                        TextStyle system = ImageLoaders.system(i5, z3 ? FontWeight.SemiBold : FontWeight.Normal, false, composerImpl2, 4);
                        Theme theme2 = theme;
                        TextKt.m227Text4IGK_g(str, OffsetKt.m91paddingVpY3zN4(Modifier.Companion.$$INSTANCE, 4, f5), z3 ? Contexts.m665getContentOnTop8_81llA(theme2.accent) : theme2.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, system, composerImpl2, 0, 3120, 55288);
                    }
                    return Unit.INSTANCE;
                }
            }, composerImpl), composerImpl, (i6 & 896) | (i6 & 14) | 24576, 0);
            f3 = f6;
            f4 = f5;
            modifier2 = companion;
            number2 = 12;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.dsp.DspPartsKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    String str2 = str;
                    float f7 = f4;
                    float f8 = f3;
                    DspEntryKt.m703PresetButton4EFweAY(str2, z, onClick, modifier2, z2, number2, f7, f8, (ComposerImpl) obj, updateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void PresetSection(AppSettings appSettings, Function0 function0, Function0 function02, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(1335448784);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(appSettings) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changedInstance(function02) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            m702DspCardo3XDK20(null, 10, 0.0f, null, ThreadMap_jvmKt.rememberComposableLambda(-1538752382, new BrowseViewsKt$AlbumsView$3(appSettings, (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme), function0, function02, 5), composerImpl), composerImpl, 24624, 13);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MenusKt$$ExternalSyntheticLambda2(i, 5, appSettings, function0, function02);
        }
    }

    public static final void ResponseCurve(AppSettings appSettings, Integer num, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(1922521091);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(appSettings) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(num) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            EQCurveView(appSettings.getEqBands(), (float) appSettings.getEqPreampDB(), appSettings.getEqEnabled(), num, DurationKt.m740cardBackgroundwH6b6FI$default(SizeKt.m97height3ABfNKs(SizeKt.FillWholeMaxWidth, 120), (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)), composerImpl, (i2 << 6) & 7168);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new TagsEntryKt$$ExternalSyntheticLambda0(appSettings, num, i, 9);
        }
    }

    public static final void SleepTimerSheet(Function0 onDismiss, ComposerImpl composerImpl, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        composerImpl.startRestartGroup(-419961521);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(onDismiss) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Collections.ThemedSheet(onDismiss, null, SheetDetents.medium, false, "Sleep Timer", null, null, "Done", false, false, null, null, null, false, false, ComposableSingletons$DspEntryKt.f40lambda3, composerImpl, (i2 & 14) | 12607872, 196608, 32618);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DspEntryKt$$ExternalSyntheticLambda0(onDismiss, i, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SwitchRow(int i, int i2, ComposerImpl composerImpl, ComposableLambdaImpl composableLambdaImpl, Modifier modifier, Function1 onCheckedChange, boolean z) {
        int i3;
        Modifier modifier2;
        boolean z2;
        Object rememberedValue;
        Modifier composed;
        int i4;
        int i5;
        Modifier modifier3;
        RecomposeScopeImpl endRestartGroup;
        Intrinsics.checkNotNullParameter(onCheckedChange, "onCheckedChange");
        composerImpl.startRestartGroup(1956193495);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImpl.changedInstance(onCheckedChange) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= composerImpl.changed(modifier2) ? 256 : 128;
            if ((i & 3072) == 0) {
                i3 |= composerImpl.changedInstance(composableLambdaImpl) ? 2048 : 1024;
            }
            if ((i3 & 1171) == 1170 || !composerImpl.getSkipping()) {
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                Modifier modifier4 = i6 == 0 ? companion : modifier2;
                Modifier clip = ClipKt.clip(modifier4.then(SizeKt.FillWholeMaxWidth), RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(8));
                Role role = new Role(2);
                composerImpl.startReplaceGroup(2023187808);
                z2 = (i3 & 112) != 32;
                rememberedValue = composerImpl.rememberedValue();
                if (!z2 || rememberedValue == Composer$Companion.Empty) {
                    rememberedValue = new DspPartsKt$$ExternalSyntheticLambda1(0, onCheckedChange);
                    composerImpl.updateRememberedValue(rememberedValue);
                }
                composerImpl.end(false);
                composed = Actual_jvmKt.composed(clip, new ToggleableKt$toggleable$2(z, true, role, (Function1) rememberedValue));
                BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
                Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
                RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement$End$1, vertical, composerImpl, 48);
                i4 = composerImpl.compoundKeyHash;
                PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, composed);
                ComposeUiNode.Companion.getClass();
                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                composerImpl.startReusableNode();
                if (composerImpl.inserting) {
                    composerImpl.useNode();
                } else {
                    composerImpl.createNode(layoutNode$Companion$Constructor$1);
                }
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
                AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$12);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetCompositeKeyHash;
                if (!composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i4))) {
                    Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$13);
                }
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetModifier;
                AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, composeUiNode$Companion$SetModifier$14);
                Modifier weight = RowScopeInstance.INSTANCE.weight(companion, 1.0f, true);
                RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement$End$1, vertical, composerImpl, 48);
                i5 = composerImpl.compoundKeyHash;
                PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
                Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, weight);
                composerImpl.startReusableNode();
                if (composerImpl.inserting) {
                    composerImpl.useNode();
                } else {
                    composerImpl.createNode(layoutNode$Companion$Constructor$1);
                }
                AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
                AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$12);
                if (!composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i5))) {
                    Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$13);
                }
                AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, composeUiNode$Companion$SetModifier$14);
                composableLambdaImpl.invoke(composerImpl, Integer.valueOf((i3 >> 9) & 14));
                composerImpl.end(true);
                OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(10));
                ListsKt.ThemedSwitch(z, null, false, composerImpl, (i3 & 14) | 48, 12);
                composerImpl.end(true);
                modifier3 = modifier4;
            } else {
                composerImpl.skipToGroupEnd();
                modifier3 = modifier2;
            }
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.block = new MenusKt$$ExternalSyntheticLambda6(z, onCheckedChange, modifier3, composableLambdaImpl, i, i2);
                return;
            }
            return;
        }
        modifier2 = modifier;
        if ((i & 3072) == 0) {
        }
        if ((i3 & 1171) == 1170) {
        }
        Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
        if (i6 == 0) {
        }
        Modifier clip2 = ClipKt.clip(modifier4.then(SizeKt.FillWholeMaxWidth), RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(8));
        Role role2 = new Role(2);
        composerImpl.startReplaceGroup(2023187808);
        if ((i3 & 112) != 32) {
        }
        rememberedValue = composerImpl.rememberedValue();
        if (!z2) {
        }
        rememberedValue = new DspPartsKt$$ExternalSyntheticLambda1(0, onCheckedChange);
        composerImpl.updateRememberedValue(rememberedValue);
        composerImpl.end(false);
        composed = Actual_jvmKt.composed(clip2, new ToggleableKt$toggleable$2(z, true, role2, (Function1) rememberedValue));
        BiasAlignment.Vertical vertical2 = Alignment.Companion.CenterVertically;
        Arrangement$End$1 arrangement$End$12 = Arrangement.Start;
        RowMeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(arrangement$End$12, vertical2, composerImpl, 48);
        i4 = composerImpl.compoundKeyHash;
        PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
        Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl, composed);
        ComposeUiNode.Companion.getClass();
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
        composerImpl.startReusableNode();
        if (composerImpl.inserting) {
        }
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15 = ComposeUiNode.Companion.SetMeasurePolicy;
        AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy3, composeUiNode$Companion$SetModifier$15);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$122 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
        AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope3, composeUiNode$Companion$SetModifier$122);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$132 = ComposeUiNode.Companion.SetCompositeKeyHash;
        if (!composerImpl.inserting) {
        }
        Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$132);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$142 = ComposeUiNode.Companion.SetModifier;
        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier3, composeUiNode$Companion$SetModifier$142);
        Modifier weight2 = RowScopeInstance.INSTANCE.weight(companion2, 1.0f, true);
        RowMeasurePolicy rowMeasurePolicy22 = RowKt.rowMeasurePolicy(arrangement$End$12, vertical2, composerImpl, 48);
        i5 = composerImpl.compoundKeyHash;
        PersistentCompositionLocalMap currentCompositionLocalScope22 = composerImpl.currentCompositionLocalScope();
        Modifier materializeModifier22 = Actual_jvmKt.materializeModifier(composerImpl, weight2);
        composerImpl.startReusableNode();
        if (composerImpl.inserting) {
        }
        AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy22, composeUiNode$Companion$SetModifier$15);
        AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope22, composeUiNode$Companion$SetModifier$122);
        if (!composerImpl.inserting) {
        }
        Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$132);
        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier22, composeUiNode$Companion$SetModifier$142);
        composableLambdaImpl.invoke(composerImpl, Integer.valueOf((i3 >> 9) & 14));
        composerImpl.end(true);
        OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(10));
        ListsKt.ThemedSwitch(z, null, false, composerImpl, (i3 & 14) | 48, 12);
        composerImpl.end(true);
        modifier3 = modifier4;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final void ToggleCard(String str, String str2, boolean z, Function1 onChange, ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        composerImpl.startRestartGroup(-415578316);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changedInstance(onChange) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImpl.changedInstance(composableLambdaImpl) ? 16384 : 8192;
        }
        if ((i2 & 9363) == 9362 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            m702DspCardo3XDK20(null, 0.0f, 0.0f, null, ThreadMap_jvmKt.rememberComposableLambda(-2036598810, new DspPartsKt$ToggleCard$1(z, onChange, str, str2, composableLambdaImpl), composerImpl), composerImpl, 24576, 15);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new ListsKt$$ExternalSyntheticLambda2(str, str2, z, onChange, composableLambdaImpl, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0063 -> B:10:0x0066). Please report as a decompilation issue!!! */
    /* renamed from: access$awaitLiftOrMove-yWg3dCc, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m704access$awaitLiftOrMoveyWg3dCc(SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine, long j, long j2, float f, boolean z, BaseContinuationImpl baseContinuationImpl) {
        EqualizerViewKt$awaitLiftOrMove$1 equalizerViewKt$awaitLiftOrMove$1;
        int i;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine2;
        long j3;
        long j4;
        boolean z2;
        EqualizerViewKt$awaitLiftOrMove$1 equalizerViewKt$awaitLiftOrMove$12;
        float f2;
        Object awaitPointerEvent;
        Object obj;
        if (baseContinuationImpl instanceof EqualizerViewKt$awaitLiftOrMove$1) {
            equalizerViewKt$awaitLiftOrMove$1 = (EqualizerViewKt$awaitLiftOrMove$1) baseContinuationImpl;
            int i2 = equalizerViewKt$awaitLiftOrMove$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                equalizerViewKt$awaitLiftOrMove$1.label = i2 - Integer.MIN_VALUE;
                Object obj2 = equalizerViewKt$awaitLiftOrMove$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = equalizerViewKt$awaitLiftOrMove$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine;
                    j3 = j;
                    j4 = j2;
                    z2 = z;
                    equalizerViewKt$awaitLiftOrMove$12 = equalizerViewKt$awaitLiftOrMove$1;
                    f2 = f;
                    equalizerViewKt$awaitLiftOrMove$12.L$0 = pointerEventHandlerCoroutine2;
                    equalizerViewKt$awaitLiftOrMove$12.J$0 = j3;
                    equalizerViewKt$awaitLiftOrMove$12.J$1 = j4;
                    equalizerViewKt$awaitLiftOrMove$12.F$0 = f2;
                    equalizerViewKt$awaitLiftOrMove$12.Z$0 = z2;
                    equalizerViewKt$awaitLiftOrMove$12.label = 1;
                    awaitPointerEvent = pointerEventHandlerCoroutine2.awaitPointerEvent(PointerEventPass.Main, equalizerViewKt$awaitLiftOrMove$12);
                    if (awaitPointerEvent != coroutineSingletons) {
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z2 = equalizerViewKt$awaitLiftOrMove$1.Z$0;
                    float f3 = equalizerViewKt$awaitLiftOrMove$1.F$0;
                    long j5 = equalizerViewKt$awaitLiftOrMove$1.J$1;
                    long j6 = equalizerViewKt$awaitLiftOrMove$1.J$0;
                    SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine3 = equalizerViewKt$awaitLiftOrMove$1.L$0;
                    ResultKt.throwOnFailure(obj2);
                    equalizerViewKt$awaitLiftOrMove$12 = equalizerViewKt$awaitLiftOrMove$1;
                    f2 = f3;
                    j4 = j5;
                    j3 = j6;
                    Iterator it = ((PointerEvent) obj2).changes.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        if (PointerId.m405equalsimpl0(((PointerInputChange) obj).id, j3)) {
                            break;
                        }
                    }
                    PointerInputChange pointerInputChange = (PointerInputChange) obj;
                    if (pointerInputChange == null) {
                        if (z2) {
                            pointerInputChange.consume();
                        }
                        if (pointerInputChange.pressed) {
                            long j7 = pointerInputChange.position;
                            if (Math.abs(Offset.m281getXimpl(j7) - Offset.m281getXimpl(j4)) <= f2 && Math.abs(Offset.m282getYimpl(j7) - Offset.m282getYimpl(j4)) <= f2) {
                                pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine3;
                                equalizerViewKt$awaitLiftOrMove$12.L$0 = pointerEventHandlerCoroutine2;
                                equalizerViewKt$awaitLiftOrMove$12.J$0 = j3;
                                equalizerViewKt$awaitLiftOrMove$12.J$1 = j4;
                                equalizerViewKt$awaitLiftOrMove$12.F$0 = f2;
                                equalizerViewKt$awaitLiftOrMove$12.Z$0 = z2;
                                equalizerViewKt$awaitLiftOrMove$12.label = 1;
                                awaitPointerEvent = pointerEventHandlerCoroutine2.awaitPointerEvent(PointerEventPass.Main, equalizerViewKt$awaitLiftOrMove$12);
                                if (awaitPointerEvent != coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine2;
                                obj2 = awaitPointerEvent;
                                Iterator it2 = ((PointerEvent) obj2).changes.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                    }
                                }
                                PointerInputChange pointerInputChange2 = (PointerInputChange) obj;
                                if (pointerInputChange2 == null) {
                                    return null;
                                }
                            }
                        }
                        return pointerInputChange2;
                    }
                }
            }
        }
        equalizerViewKt$awaitLiftOrMove$1 = new EqualizerViewKt$awaitLiftOrMove$1(baseContinuationImpl);
        Object obj22 = equalizerViewKt$awaitLiftOrMove$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = equalizerViewKt$awaitLiftOrMove$1.label;
        if (i != 0) {
        }
    }
}
