package com.sonora.player.ui.dsp;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableDoubleState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.util.MathHelpersKt;
import coil.ImageLoaders;
import coil.disk.DiskLruCache$$ExternalSyntheticLambda0;
import coil.util.Bitmaps;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.App;
import com.sonora.player.MainActivityKt$$ExternalSyntheticLambda0;
import com.sonora.player.audio.AudioSessionManager;
import com.sonora.player.audio.EQRouteMemory$$ExternalSyntheticLambda0;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.audio.SleepTimer;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.settings.ReverbEngine;
import com.sonora.player.ui.browse.BrowseViewsKt$AlbumsView$3;
import com.sonora.player.ui.common.ComponentsKt;
import com.sonora.player.ui.common.ControlsKt$PullToRefresh$3;
import com.sonora.player.ui.common.DialogsKt$$ExternalSyntheticLambda7;
import com.sonora.player.ui.common.Haptics;
import com.sonora.player.ui.common.ListsKt;
import com.sonora.player.ui.common.ListsKt$ChoiceDialog$2;
import com.sonora.player.ui.common.ListsKt$ThemedRow$1;
import com.sonora.player.ui.common.SonoraThemeKt;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.common.Toasts$$ExternalSyntheticLambda0;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedDoubleRange;
import kotlin.reflect.KProperty;
import kotlin.time.DurationKt;

/* loaded from: classes.dex */
public abstract class DSPHomeViewKt {
    public static final List soundTabs = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"Equalizer", "Effects", "Output"});
    public static final List speedChips = CollectionsKt__CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(0.75d), Double.valueOf(0.9d), Double.valueOf(1.0d), Double.valueOf(1.1d), Double.valueOf(1.25d), Double.valueOf(1.5d)});
    public static final List extendChoices = CollectionsKt__CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(5.0d), Double.valueOf(15.0d), Double.valueOf(30.0d)});

    /* JADX WARN: Code restructure failed: missing block: B:290:0x09ef, code lost:
    
        if (r7 == r6) goto L370;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ClassicReverbControls(AppSettings appSettings, boolean z, ComposerImpl composerImpl, int i) {
        int i2;
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12;
        NeverEqualPolicy neverEqualPolicy;
        ComposerImpl composerImpl2;
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14;
        ComposerImpl composerImpl3;
        ComposerImpl composerImpl4;
        NeverEqualPolicy neverEqualPolicy2;
        ComposerImpl composerImpl5;
        AppSettings appSettings2 = appSettings;
        boolean z2 = z;
        composerImpl.startRestartGroup(-1400812870);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerImpl.changed(appSettings2) : composerImpl.changedInstance(appSettings2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(z2) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
            Arrangement.SpacedAligned spacedAligned = new Arrangement.SpacedAligned(12);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(spacedAligned, horizontal, composerImpl, 6);
            int i4 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, companion);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$13 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$13);
            } else {
                composerImpl.useNode();
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15 = ComposeUiNode.Companion.SetMeasurePolicy;
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, composeUiNode$Companion$SetModifier$15);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$16 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$16);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$17 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i4))) {
                Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$17);
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$18 = ComposeUiNode.Companion.SetModifier;
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, composeUiNode$Companion$SetModifier$18);
            float f = 6;
            ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(f), horizontal, composerImpl, 6);
            int i5 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, companion);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$13);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$15);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$16);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i5))) {
                Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$17);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, composeUiNode$Companion$SetModifier$18);
            double reverbClarity = appSettings.getReverbClarity();
            composerImpl.startReplaceGroup(1300428424);
            int i6 = i3 & 14;
            boolean z3 = i6 == 4 || ((i3 & 8) != 0 && composerImpl.changedInstance(appSettings2));
            Object rememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy3 = Composer$Companion.Empty;
            if (z3 || rememberedValue == neverEqualPolicy3) {
                rememberedValue = new EQRouteMemory$$ExternalSyntheticLambda0(appSettings2, 4);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            composerImpl.end(false);
            ClosedDoubleRange rangeTo = Collections.rangeTo();
            composerImpl.startReplaceGroup(1300431520);
            Object rememberedValue2 = composerImpl.rememberedValue();
            DspFormat dspFormat = DspFormat.INSTANCE;
            if (rememberedValue2 == neverEqualPolicy3) {
                rememberedValue2 = new DSPHomeViewKt$GainCard$1$2$1(1, dspFormat, DspFormat.class, "percentOfOne", "percentOfOne(D)Ljava/lang/String;", 0, 4);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            Function1 function12 = (Function1) ((FunctionReferenceImpl) rememberedValue2);
            composerImpl.startReplaceGroup(1300433494);
            int i7 = i3 & 112;
            boolean z4 = (i7 == 32) | (i6 == 4 || ((i3 & 8) != 0 && composerImpl.changedInstance(appSettings2)));
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (z4 || rememberedValue3 == neverEqualPolicy3) {
                rememberedValue3 = new DSPHomeViewKt$$ExternalSyntheticLambda2(1, appSettings2, z2);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            composerImpl.end(false);
            int i8 = ((i3 << 15) & 3670016) | 6;
            ComponentsKt.LabeledSlider("Clarity", reverbClarity, function1, rangeTo, null, 0.0d, z, function12, (Function0) rememberedValue3, composerImpl, i8, 48);
            DspEntryKt.DspNote("Keeps instruments and voices clear while the room stays big.", null, null, composerImpl, 6, 6);
            composerImpl.end(true);
            ColumnMeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(f), horizontal, composerImpl, 6);
            int i9 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl, companion);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$13;
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$13;
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy3, composeUiNode$Companion$SetModifier$15);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope3, composeUiNode$Companion$SetModifier$16);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i9))) {
                composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$17;
                Scale$$ExternalSyntheticOutline0.m(i9, composerImpl, i9, composeUiNode$Companion$SetModifier$1);
            } else {
                composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$17;
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier3, composeUiNode$Companion$SetModifier$18);
            double reverbBassDistance = appSettings.getReverbBassDistance();
            composerImpl.startReplaceGroup(1300441005);
            boolean z5 = i6 == 4 || ((i3 & 8) != 0 && composerImpl.changedInstance(appSettings2));
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (z5 || rememberedValue4 == neverEqualPolicy3) {
                composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$16;
                rememberedValue4 = new EQRouteMemory$$ExternalSyntheticLambda0(appSettings2, 5);
                composerImpl.updateRememberedValue(rememberedValue4);
            } else {
                composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$16;
            }
            Function1 function13 = (Function1) rememberedValue4;
            composerImpl.end(false);
            ClosedDoubleRange rangeTo2 = Collections.rangeTo();
            composerImpl.startReplaceGroup(1300444256);
            Object rememberedValue5 = composerImpl.rememberedValue();
            if (rememberedValue5 == neverEqualPolicy3) {
                rememberedValue5 = new DSPHomeViewKt$GainCard$1$2$1(1, dspFormat, DspFormat.class, "percentOfOne", "percentOfOne(D)Ljava/lang/String;", 0, 8);
                composerImpl.updateRememberedValue(rememberedValue5);
            }
            composerImpl.end(false);
            Function1 function14 = (Function1) ((FunctionReferenceImpl) rememberedValue5);
            composerImpl.startReplaceGroup(1300446235);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$19 = composeUiNode$Companion$SetModifier$1;
            boolean z6 = (i7 == 32) | (i6 == 4 || ((i3 & 8) != 0 && composerImpl.changedInstance(appSettings2)));
            Object rememberedValue6 = composerImpl.rememberedValue();
            if (z6 || rememberedValue6 == neverEqualPolicy3) {
                neverEqualPolicy = neverEqualPolicy3;
                composerImpl2 = composerImpl;
                rememberedValue6 = new DSPHomeViewKt$$ExternalSyntheticLambda2(2, appSettings2, z);
                composerImpl2.updateRememberedValue(rememberedValue6);
            } else {
                neverEqualPolicy = neverEqualPolicy3;
                composerImpl2 = composerImpl;
            }
            composerImpl2.end(false);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$110 = composeUiNode$Companion$SetModifier$12;
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$14 = layoutNode$Companion$Constructor$1;
            ComposerImpl composerImpl6 = composerImpl2;
            NeverEqualPolicy neverEqualPolicy4 = neverEqualPolicy;
            int i10 = 1;
            ComponentsKt.LabeledSlider("Bass Distance", reverbBassDistance, function13, rangeTo2, null, 0.0d, z, function14, (Function0) rememberedValue6, composerImpl, i8, 48);
            DspEntryKt.DspNote("How far away the bass feels in big rooms.", null, null, composerImpl, 6, 6);
            composerImpl6.end(true);
            int i11 = 6;
            ColumnMeasurePolicy columnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(10), horizontal, composerImpl6, 6);
            int i12 = composerImpl6.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope4 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier4 = Actual_jvmKt.materializeModifier(composerImpl6, companion);
            composerImpl.startReusableNode();
            if (composerImpl6.inserting) {
                layoutNode$Companion$Constructor$12 = layoutNode$Companion$Constructor$14;
                composerImpl6.createNode(layoutNode$Companion$Constructor$12);
            } else {
                layoutNode$Companion$Constructor$12 = layoutNode$Companion$Constructor$14;
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl6, columnMeasurePolicy4, composeUiNode$Companion$SetModifier$15);
            AnchoredGroupPath.m237setimpl(composerImpl6, currentCompositionLocalScope4, composeUiNode$Companion$SetModifier$110);
            if (composerImpl6.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i12))) {
                composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$19;
                Scale$$ExternalSyntheticOutline0.m(i12, composerImpl6, i12, composeUiNode$Companion$SetModifier$13);
                composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$18;
            } else {
                composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$18;
                composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$19;
            }
            AnchoredGroupPath.m237setimpl(composerImpl6, materializeModifier4, composeUiNode$Companion$SetModifier$14);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl6, 48);
            int i13 = composerImpl6.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope5 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier5 = Actual_jvmKt.materializeModifier(composerImpl6, companion);
            composerImpl.startReusableNode();
            if (composerImpl6.inserting) {
                composerImpl6.createNode(layoutNode$Companion$Constructor$12);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl6, rowMeasurePolicy, composeUiNode$Companion$SetModifier$15);
            AnchoredGroupPath.m237setimpl(composerImpl6, currentCompositionLocalScope5, composeUiNode$Companion$SetModifier$110);
            if (composerImpl6.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i13))) {
                Scale$$ExternalSyntheticOutline0.m(i13, composerImpl6, i13, composeUiNode$Companion$SetModifier$13);
            }
            AnchoredGroupPath.m237setimpl(composerImpl6, materializeModifier5, composeUiNode$Companion$SetModifier$14);
            TextKt.m227Text4IGK_g("Room", RowScopeInstance.INSTANCE.weight(companion, 1.0f, true), theme.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(13, FontWeight.Medium, false, composerImpl6, 4), composerImpl, 6, 0, 65528);
            TextKt.m227Text4IGK_g(appSettings.getReverbPresetName(), null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(12, null, false, composerImpl6, 6), composerImpl, 0, 3120, 55290);
            composerImpl6.end(true);
            appSettings2 = appSettings;
            DspEntryKt.m701AdaptiveGridW1UzQ48(104, null, 8, ThreadMap_jvmKt.rememberComposableLambda(1864976970, new DSPHomeViewKt$SpatialCard$2$1(i10, appSettings2, z), composerImpl6), composerImpl, 3462);
            composerImpl6.end(true);
            composerImpl6.startReplaceGroup(-492214604);
            if (appSettings.getReverbEngine() == ReverbEngine.apple) {
                DspEntryKt.DspNote("The Lite reverb takes its dimensions from a fixed list of rooms — Filter and Pre-Delay Mix do nothing here, and Size snaps to the nearest room it has.", null, null, composerImpl, 6, 6);
            }
            composerImpl6.end(false);
            KProperty[] kPropertyArr = AppSettings.$$delegatedProperties;
            double doubleValue = ((Number) appSettings2.reverbDamp$delegate.getValue(kPropertyArr[36])).doubleValue();
            composerImpl6.startReplaceGroup(-492205598);
            boolean z7 = i6 == 4 || ((i3 & 8) != 0 && composerImpl6.changedInstance(appSettings2));
            Object rememberedValue7 = composerImpl.rememberedValue();
            if (z7 || rememberedValue7 == neverEqualPolicy4) {
                rememberedValue7 = new EQRouteMemory$$ExternalSyntheticLambda0(appSettings2, i11);
                composerImpl6.updateRememberedValue(rememberedValue7);
            }
            Function1 function15 = (Function1) rememberedValue7;
            composerImpl6.end(false);
            ClosedDoubleRange rangeTo3 = Collections.rangeTo();
            composerImpl6.startReplaceGroup(-492201856);
            Object rememberedValue8 = composerImpl.rememberedValue();
            if (rememberedValue8 == neverEqualPolicy4) {
                rememberedValue8 = new DSPHomeViewKt$GainCard$1$2$1(1, dspFormat, DspFormat.class, "twoDecimals", "twoDecimals(D)Ljava/lang/String;", 0, 11);
                composerImpl6.updateRememberedValue(rememberedValue8);
            }
            composerImpl6.end(false);
            Function1 function16 = (Function1) ((FunctionReferenceImpl) rememberedValue8);
            composerImpl6.startReplaceGroup(-492200044);
            boolean z8 = (i7 == 32) | (i6 == 4 || ((i3 & 8) != 0 && composerImpl6.changedInstance(appSettings2)));
            Object rememberedValue9 = composerImpl.rememberedValue();
            if (z8 || rememberedValue9 == neverEqualPolicy4) {
                rememberedValue9 = new DSPHomeViewKt$$ExternalSyntheticLambda2(3, appSettings2, z);
                composerImpl6.updateRememberedValue(rememberedValue9);
            }
            composerImpl6.end(false);
            ComponentsKt.LabeledSlider("Damp", doubleValue, function15, rangeTo3, null, 0.0d, z, function16, (Function0) rememberedValue9, composerImpl, i8, 48);
            double doubleValue2 = ((Number) appSettings2.reverbFilter$delegate.getValue(kPropertyArr[37])).doubleValue();
            composerImpl.startReplaceGroup(-492196860);
            int i14 = 4;
            boolean z9 = i6 == 4 || ((i3 & 8) != 0 && composerImpl.changedInstance(appSettings2));
            Object rememberedValue10 = composerImpl.rememberedValue();
            if (z9 || rememberedValue10 == neverEqualPolicy4) {
                rememberedValue10 = new EQRouteMemory$$ExternalSyntheticLambda0(appSettings2, 7);
                composerImpl.updateRememberedValue(rememberedValue10);
            }
            Function1 function17 = (Function1) rememberedValue10;
            composerImpl.end(false);
            ClosedDoubleRange rangeTo4 = Collections.rangeTo();
            composerImpl.startReplaceGroup(-492193056);
            Object rememberedValue11 = composerImpl.rememberedValue();
            if (rememberedValue11 == neverEqualPolicy4) {
                rememberedValue11 = new DSPHomeViewKt$GainCard$1$2$1(1, dspFormat, DspFormat.class, "twoDecimals", "twoDecimals(D)Ljava/lang/String;", 0, 12);
                composerImpl.updateRememberedValue(rememberedValue11);
            }
            composerImpl.end(false);
            Function1 function18 = (Function1) ((FunctionReferenceImpl) rememberedValue11);
            composerImpl.startReplaceGroup(-492191242);
            boolean z10 = (i7 == 32) | (i6 == 4 || ((i3 & 8) != 0 && composerImpl.changedInstance(appSettings2)));
            Object rememberedValue12 = composerImpl.rememberedValue();
            if (z10 || rememberedValue12 == neverEqualPolicy4) {
                rememberedValue12 = new DSPHomeViewKt$$ExternalSyntheticLambda2(i14, appSettings2, z);
                composerImpl.updateRememberedValue(rememberedValue12);
            }
            composerImpl.end(false);
            ComponentsKt.LabeledSlider("Filter", doubleValue2, function17, rangeTo4, null, 0.0d, z, function18, (Function0) rememberedValue12, composerImpl, i8, 48);
            double doubleValue3 = ((Number) appSettings2.reverbFade$delegate.getValue(kPropertyArr[38])).doubleValue();
            composerImpl.startReplaceGroup(-492188126);
            int i15 = 8;
            boolean z11 = i6 == 4 || ((i3 & 8) != 0 && composerImpl.changedInstance(appSettings2));
            Object rememberedValue13 = composerImpl.rememberedValue();
            if (z11 || rememberedValue13 == neverEqualPolicy4) {
                rememberedValue13 = new EQRouteMemory$$ExternalSyntheticLambda0(appSettings2, i15);
                composerImpl.updateRememberedValue(rememberedValue13);
            }
            Function1 function19 = (Function1) rememberedValue13;
            composerImpl.end(false);
            ClosedDoubleRange rangeTo5 = Collections.rangeTo();
            composerImpl.startReplaceGroup(-492184384);
            Object rememberedValue14 = composerImpl.rememberedValue();
            if (rememberedValue14 == neverEqualPolicy4) {
                rememberedValue14 = new DSPHomeViewKt$GainCard$1$2$1(1, dspFormat, DspFormat.class, "twoDecimals", "twoDecimals(D)Ljava/lang/String;", 0, 5);
                composerImpl.updateRememberedValue(rememberedValue14);
            }
            composerImpl.end(false);
            Function1 function110 = (Function1) ((FunctionReferenceImpl) rememberedValue14);
            composerImpl.startReplaceGroup(-492182572);
            boolean z12 = (i7 == 32) | (i6 == 4 || ((i3 & 8) != 0 && composerImpl.changedInstance(appSettings2)));
            Object rememberedValue15 = composerImpl.rememberedValue();
            if (z12 || rememberedValue15 == neverEqualPolicy4) {
                composerImpl3 = composerImpl;
                rememberedValue15 = new DSPHomeViewKt$$ExternalSyntheticLambda2(5, appSettings2, z);
                composerImpl3.updateRememberedValue(rememberedValue15);
            } else {
                composerImpl3 = composerImpl;
            }
            composerImpl3.end(false);
            ComponentsKt.LabeledSlider("Fade", doubleValue3, function19, rangeTo5, null, 0.0d, z, function110, (Function0) rememberedValue15, composerImpl, i8, 48);
            double doubleValue4 = ((Number) appSettings2.reverbPreDelay$delegate.getValue(kPropertyArr[39])).doubleValue();
            composerImpl.startReplaceGroup(-492179226);
            boolean z13 = i6 == 4 || ((i3 & 8) != 0 && composerImpl.changedInstance(appSettings2));
            Object rememberedValue16 = composerImpl.rememberedValue();
            if (z13 || rememberedValue16 == neverEqualPolicy4) {
                rememberedValue16 = new EQRouteMemory$$ExternalSyntheticLambda0(appSettings2, 9);
                composerImpl.updateRememberedValue(rememberedValue16);
            }
            Function1 function111 = (Function1) rememberedValue16;
            int i16 = 0;
            composerImpl.end(false);
            ClosedDoubleRange rangeTo6 = Collections.rangeTo();
            composerImpl.startReplaceGroup(-492175360);
            Object rememberedValue17 = composerImpl.rememberedValue();
            if (rememberedValue17 == neverEqualPolicy4) {
                rememberedValue17 = new DSPHomeViewKt$GainCard$1$2$1(1, dspFormat, DspFormat.class, "twoDecimals", "twoDecimals(D)Ljava/lang/String;", 0, 6);
                composerImpl.updateRememberedValue(rememberedValue17);
            }
            composerImpl.end(false);
            Function1 function112 = (Function1) ((FunctionReferenceImpl) rememberedValue17);
            composerImpl.startReplaceGroup(-492173544);
            boolean z14 = (i7 == 32) | (i6 == 4 || ((i3 & 8) != 0 && composerImpl.changedInstance(appSettings2)));
            Object rememberedValue18 = composerImpl.rememberedValue();
            if (z14 || rememberedValue18 == neverEqualPolicy4) {
                rememberedValue18 = new DSPHomeViewKt$$ExternalSyntheticLambda2(i16, appSettings2, z);
                composerImpl.updateRememberedValue(rememberedValue18);
            }
            composerImpl.end(false);
            ComponentsKt.LabeledSlider("Pre-Delay", doubleValue4, function111, rangeTo6, null, 0.0d, z, function112, (Function0) rememberedValue18, composerImpl, i8, 48);
            double doubleValue5 = ((Number) appSettings2.reverbPreDelayMix$delegate.getValue(kPropertyArr[40])).doubleValue();
            composerImpl.startReplaceGroup(-492169847);
            boolean z15 = i6 == 4 || ((i3 & 8) != 0 && composerImpl.changedInstance(appSettings2));
            Object rememberedValue19 = composerImpl.rememberedValue();
            if (z15 || rememberedValue19 == neverEqualPolicy4) {
                rememberedValue19 = new EQRouteMemory$$ExternalSyntheticLambda0(appSettings2, 14);
                composerImpl.updateRememberedValue(rememberedValue19);
            }
            Function1 function113 = (Function1) rememberedValue19;
            composerImpl.end(false);
            ClosedDoubleRange rangeTo7 = Collections.rangeTo();
            composerImpl.startReplaceGroup(-492165888);
            Object rememberedValue20 = composerImpl.rememberedValue();
            if (rememberedValue20 == neverEqualPolicy4) {
                rememberedValue20 = new DSPHomeViewKt$GainCard$1$2$1(1, dspFormat, DspFormat.class, "twoDecimals", "twoDecimals(D)Ljava/lang/String;", 0, 7);
                composerImpl.updateRememberedValue(rememberedValue20);
            }
            composerImpl.end(false);
            Function1 function114 = (Function1) ((FunctionReferenceImpl) rememberedValue20);
            composerImpl.startReplaceGroup(-492164069);
            boolean z16 = (i7 == 32) | (i6 == 4 || ((i3 & 8) != 0 && composerImpl.changedInstance(appSettings2)));
            Object rememberedValue21 = composerImpl.rememberedValue();
            if (z16 || rememberedValue21 == neverEqualPolicy4) {
                composerImpl4 = composerImpl;
                rememberedValue21 = new DSPHomeViewKt$$ExternalSyntheticLambda2(6, appSettings2, z);
                composerImpl4.updateRememberedValue(rememberedValue21);
            } else {
                composerImpl4 = composerImpl;
            }
            composerImpl4.end(false);
            ComponentsKt.LabeledSlider("Pre-Delay Mix", doubleValue5, function113, rangeTo7, null, 0.0d, z, function114, (Function0) rememberedValue21, composerImpl, i8, 48);
            double doubleValue6 = ((Number) appSettings2.reverbSize$delegate.getValue(kPropertyArr[41])).doubleValue();
            composerImpl.startReplaceGroup(-492160798);
            boolean z17 = i6 == 4 || ((i3 & 8) != 0 && composerImpl.changedInstance(appSettings2));
            Object rememberedValue22 = composerImpl.rememberedValue();
            if (z17 || rememberedValue22 == neverEqualPolicy4) {
                rememberedValue22 = new EQRouteMemory$$ExternalSyntheticLambda0(appSettings2, 15);
                composerImpl.updateRememberedValue(rememberedValue22);
            }
            Function1 function115 = (Function1) rememberedValue22;
            composerImpl.end(false);
            ClosedDoubleRange rangeTo8 = Collections.rangeTo();
            composerImpl.startReplaceGroup(-492157056);
            Object rememberedValue23 = composerImpl.rememberedValue();
            if (rememberedValue23 == neverEqualPolicy4) {
                rememberedValue23 = new DSPHomeViewKt$GainCard$1$2$1(1, dspFormat, DspFormat.class, "twoDecimals", "twoDecimals(D)Ljava/lang/String;", 0, 9);
                composerImpl.updateRememberedValue(rememberedValue23);
            }
            composerImpl.end(false);
            Function1 function116 = (Function1) ((FunctionReferenceImpl) rememberedValue23);
            composerImpl.startReplaceGroup(-492155244);
            boolean z18 = (i7 == 32) | (i6 == 4 || ((i3 & 8) != 0 && composerImpl.changedInstance(appSettings2)));
            Object rememberedValue24 = composerImpl.rememberedValue();
            if (z18 || rememberedValue24 == neverEqualPolicy4) {
                rememberedValue24 = new DSPHomeViewKt$$ExternalSyntheticLambda2(7, appSettings2, z);
                composerImpl.updateRememberedValue(rememberedValue24);
            }
            composerImpl.end(false);
            ComponentsKt.LabeledSlider("Size", doubleValue6, function115, rangeTo8, null, 0.0d, z, function116, (Function0) rememberedValue24, composerImpl, i8, 48);
            double doubleValue7 = ((Number) appSettings2.reverbMix$delegate.getValue(kPropertyArr[42])).doubleValue();
            composerImpl.startReplaceGroup(-492152255);
            int i17 = 8;
            boolean z19 = i6 == 4 || ((i3 & 8) != 0 && composerImpl.changedInstance(appSettings2));
            Object rememberedValue25 = composerImpl.rememberedValue();
            if (z19) {
                neverEqualPolicy2 = neverEqualPolicy4;
            } else {
                neverEqualPolicy2 = neverEqualPolicy4;
            }
            rememberedValue25 = new EQRouteMemory$$ExternalSyntheticLambda0(appSettings2, 16);
            composerImpl.updateRememberedValue(rememberedValue25);
            Function1 function117 = (Function1) rememberedValue25;
            composerImpl.end(false);
            ClosedDoubleRange rangeTo9 = Collections.rangeTo();
            composerImpl.startReplaceGroup(-492148544);
            Object rememberedValue26 = composerImpl.rememberedValue();
            if (rememberedValue26 == neverEqualPolicy2) {
                rememberedValue26 = new DSPHomeViewKt$GainCard$1$2$1(1, dspFormat, DspFormat.class, "twoDecimals", "twoDecimals(D)Ljava/lang/String;", 0, 10);
                composerImpl.updateRememberedValue(rememberedValue26);
            }
            composerImpl.end(false);
            Function1 function118 = (Function1) ((FunctionReferenceImpl) rememberedValue26);
            composerImpl.startReplaceGroup(-492146732);
            boolean z20 = (i6 == 4 || ((i3 & 8) != 0 && composerImpl.changedInstance(appSettings2))) | (i7 == 32);
            Object rememberedValue27 = composerImpl.rememberedValue();
            if (z20 || rememberedValue27 == neverEqualPolicy2) {
                composerImpl5 = composerImpl;
                z2 = z;
                rememberedValue27 = new DSPHomeViewKt$$ExternalSyntheticLambda2(i17, appSettings2, z2);
                composerImpl5.updateRememberedValue(rememberedValue27);
            } else {
                composerImpl5 = composerImpl;
                z2 = z;
            }
            composerImpl5.end(false);
            ComponentsKt.LabeledSlider("Mix", doubleValue7, function117, rangeTo9, null, 0.0d, z, function118, (Function0) rememberedValue27, composerImpl, i8, 48);
            DspEntryKt.DspNote("Size is the room's dimensions; Fade is how long the tail takes to die away. They are separate, which is why a small room can still ring and a large one can be short.", null, null, composerImpl, 6, 6);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DSPHomeViewKt$$ExternalSyntheticLambda9(appSettings2, z2, i, 0);
        }
    }

    public static final void DSPHomeScreen(int i, ComposerImpl composerImpl, boolean z) {
        int i2;
        boolean z2;
        composerImpl.startRestartGroup(-1644313452);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            z2 = z;
        } else {
            AppSettings settings = App.getSettings();
            Function0 function0 = (Function0) composerImpl.consume(SonoraThemeKt.LocalDismiss);
            Object[] objArr = new Object[0];
            composerImpl.startReplaceGroup(-1589518123);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (rememberedValue == obj) {
                rememberedValue = new Toasts$$ExternalSyntheticLambda0(18);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            final ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = (ParcelableSnapshotMutableIntState) MathHelpersKt.rememberSaveable(objArr, null, (Function0) rememberedValue, composerImpl, 3072, 6);
            composerImpl.startReplaceGroup(-1589516797);
            boolean changedInstance = composerImpl.changedInstance(settings);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue2 == obj) {
                rememberedValue2 = new DSPHomeViewKt$$ExternalSyntheticLambda21(settings, 0);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            Function0 function02 = (Function0) rememberedValue2;
            composerImpl.end(false);
            composerImpl.startReplaceGroup(-1589513243);
            ComposableLambdaImpl rememberComposableLambda = z ? ThreadMap_jvmKt.rememberComposableLambda(739156753, new ListsKt$ChoiceDialog$2(function02, 4), composerImpl) : null;
            composerImpl.end(false);
            ComposableLambdaImpl rememberComposableLambda2 = ThreadMap_jvmKt.rememberComposableLambda(1341196448, new ControlsKt$PullToRefresh$3(function0, function02, z), composerImpl);
            final int i3 = 0;
            ComposableLambdaImpl rememberComposableLambda3 = ThreadMap_jvmKt.rememberComposableLambda(1666147337, new Function3() { // from class: com.sonora.player.ui.dsp.DSPHomeViewKt$DSPHomeScreen$3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    switch (i3) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            ColumnScopeInstance ThemedScaffold = (ColumnScopeInstance) obj2;
                            ComposerImpl composerImpl2 = (ComposerImpl) obj3;
                            int intValue = ((Number) obj4).intValue();
                            Intrinsics.checkNotNullParameter(ThemedScaffold, "$this$ThemedScaffold");
                            if ((intValue & 17) == 16 && composerImpl2.getSkipping()) {
                                composerImpl2.skipToGroupEnd();
                            } else {
                                List list = DSPHomeViewKt.soundTabs;
                                ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState2 = parcelableSnapshotMutableIntState;
                                Object obj5 = list.get(Collections.coerceIn(parcelableSnapshotMutableIntState2.getIntValue(), 0, CollectionsKt__CollectionsKt.getLastIndex(list)));
                                composerImpl2.startReplaceGroup(702689115);
                                boolean changed = composerImpl2.changed(parcelableSnapshotMutableIntState2);
                                Object rememberedValue3 = composerImpl2.rememberedValue();
                                if (changed || rememberedValue3 == Composer$Companion.Empty) {
                                    rememberedValue3 = new DiskLruCache$$ExternalSyntheticLambda0(16, parcelableSnapshotMutableIntState2);
                                    composerImpl2.updateRememberedValue(rememberedValue3);
                                }
                                composerImpl2.end(false);
                                float f = 16;
                                DurationKt.SegmentedPicker(list, obj5, (Function1) rememberedValue3, OffsetKt.m93paddingqDBjuR0(Modifier.Companion.$$INSTANCE, f, 8, f, 4), false, null, composerImpl2, 0, 48);
                            }
                            break;
                        default:
                            BoxScope ThemedScaffold2 = (BoxScope) obj2;
                            ComposerImpl composerImpl3 = (ComposerImpl) obj3;
                            int intValue2 = ((Number) obj4).intValue();
                            Intrinsics.checkNotNullParameter(ThemedScaffold2, "$this$ThemedScaffold");
                            if ((intValue2 & 17) == 16 && composerImpl3.getSkipping()) {
                                composerImpl3.skipToGroupEnd();
                            } else {
                                int intValue3 = parcelableSnapshotMutableIntState.getIntValue();
                                if (intValue3 == 0) {
                                    composerImpl3.startReplaceGroup(702695211);
                                    DspEntryKt.EqualizerView(null, composerImpl3, 0);
                                    composerImpl3.end(false);
                                } else if (intValue3 != 1) {
                                    composerImpl3.startReplaceGroup(702697480);
                                    DSPHomeViewKt.OutputView(null, composerImpl3, 0);
                                    composerImpl3.end(false);
                                } else {
                                    composerImpl3.startReplaceGroup(702696269);
                                    DSPHomeViewKt.EffectsRackView(null, composerImpl3, 0);
                                    composerImpl3.end(false);
                                }
                            }
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }, composerImpl);
            final int i4 = 1;
            z2 = z;
            Bitmaps.m661ThemedScaffoldFItCLgY("Sound", null, false, null, rememberComposableLambda, null, rememberComposableLambda2, rememberComposableLambda3, 0L, ThreadMap_jvmKt.rememberComposableLambda(1702475090, new Function3() { // from class: com.sonora.player.ui.dsp.DSPHomeViewKt$DSPHomeScreen$3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    switch (i4) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            ColumnScopeInstance ThemedScaffold = (ColumnScopeInstance) obj2;
                            ComposerImpl composerImpl2 = (ComposerImpl) obj3;
                            int intValue = ((Number) obj4).intValue();
                            Intrinsics.checkNotNullParameter(ThemedScaffold, "$this$ThemedScaffold");
                            if ((intValue & 17) == 16 && composerImpl2.getSkipping()) {
                                composerImpl2.skipToGroupEnd();
                            } else {
                                List list = DSPHomeViewKt.soundTabs;
                                ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState2 = parcelableSnapshotMutableIntState;
                                Object obj5 = list.get(Collections.coerceIn(parcelableSnapshotMutableIntState2.getIntValue(), 0, CollectionsKt__CollectionsKt.getLastIndex(list)));
                                composerImpl2.startReplaceGroup(702689115);
                                boolean changed = composerImpl2.changed(parcelableSnapshotMutableIntState2);
                                Object rememberedValue3 = composerImpl2.rememberedValue();
                                if (changed || rememberedValue3 == Composer$Companion.Empty) {
                                    rememberedValue3 = new DiskLruCache$$ExternalSyntheticLambda0(16, parcelableSnapshotMutableIntState2);
                                    composerImpl2.updateRememberedValue(rememberedValue3);
                                }
                                composerImpl2.end(false);
                                float f = 16;
                                DurationKt.SegmentedPicker(list, obj5, (Function1) rememberedValue3, OffsetKt.m93paddingqDBjuR0(Modifier.Companion.$$INSTANCE, f, 8, f, 4), false, null, composerImpl2, 0, 48);
                            }
                            break;
                        default:
                            BoxScope ThemedScaffold2 = (BoxScope) obj2;
                            ComposerImpl composerImpl3 = (ComposerImpl) obj3;
                            int intValue2 = ((Number) obj4).intValue();
                            Intrinsics.checkNotNullParameter(ThemedScaffold2, "$this$ThemedScaffold");
                            if ((intValue2 & 17) == 16 && composerImpl3.getSkipping()) {
                                composerImpl3.skipToGroupEnd();
                            } else {
                                int intValue3 = parcelableSnapshotMutableIntState.getIntValue();
                                if (intValue3 == 0) {
                                    composerImpl3.startReplaceGroup(702695211);
                                    DspEntryKt.EqualizerView(null, composerImpl3, 0);
                                    composerImpl3.end(false);
                                } else if (intValue3 != 1) {
                                    composerImpl3.startReplaceGroup(702697480);
                                    DSPHomeViewKt.OutputView(null, composerImpl3, 0);
                                    composerImpl3.end(false);
                                } else {
                                    composerImpl3.startReplaceGroup(702696269);
                                    DSPHomeViewKt.EffectsRackView(null, composerImpl3, 0);
                                    composerImpl3.end(false);
                                }
                            }
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }, composerImpl), composerImpl, 819462150, 302);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DSPHomeViewKt$$ExternalSyntheticLambda22(i, 0, z2);
        }
    }

    public static final void EffectsRackView(Modifier modifier, ComposerImpl composerImpl, int i) {
        int i2 = 3;
        composerImpl.startRestartGroup(239882853);
        int i3 = i | 6;
        if ((i3 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            modifier = Modifier.Companion.$$INSTANCE;
            AppSettings settings = App.getSettings();
            Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
            ListsKt.ThemedScrollColumn(modifier, null, false, new Arrangement.SpacedAligned(16), null, ThreadMap_jvmKt.rememberComposableLambda(-338138779, new DSPHomeViewKt$GainCard$1(settings, 1), composerImpl), composerImpl, (i3 & 14) | 199680, 22);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DialogsKt$$ExternalSyntheticLambda7(modifier, i, i2);
        }
    }

    public static final void GainCard(AppSettings appSettings, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(396197647);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerImpl.changed(appSettings) : composerImpl.changedInstance(appSettings) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            DspEntryKt.m702DspCardo3XDK20(null, 0.0f, 0.0f, null, ThreadMap_jvmKt.rememberComposableLambda(632392349, new DSPHomeViewKt$GainCard$1(appSettings, 0), composerImpl), composerImpl, 24576, 15);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DSPHomeViewKt$$ExternalSyntheticLambda26(appSettings, i, 4);
        }
    }

    public static final void InfoRow(String str, String str2, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(-1123948520);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(str2) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, vertical, composerImpl, 48);
            int i4 = composerImpl.compoundKeyHash;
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
            AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i4))) {
                Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            TextKt.m227Text4IGK_g(str, null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(13, null, false, composerImpl, 6), composerImpl, i3 & 14, 3072, 57338);
            OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(12));
            TextKt.m227Text4IGK_g(str2, rowScopeInstance.weight(companion, 1.0f, true), theme.textPrimary, 0L, null, null, null, 0L, null, new TextAlign(6), 0L, 2, false, 1, 0, null, ImageLoaders.system(13, null, true, composerImpl, 2), composerImpl, (i3 >> 3) & 14, 3120, 54776);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DSPHomeViewKt$$ExternalSyntheticLambda42(i, 0, str, str2);
        }
    }

    public static final void LimiterCard(AppSettings appSettings, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(-958063268);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerImpl.changed(appSettings) : composerImpl.changedInstance(appSettings) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            boolean booleanValue = ((Boolean) appSettings.limiterEnabled$delegate.getValue(AppSettings.$$delegatedProperties[71])).booleanValue();
            composerImpl.startReplaceGroup(2095617545);
            boolean z = (i2 & 14) == 4 || ((i2 & 8) != 0 && composerImpl.changedInstance(appSettings));
            Object rememberedValue = composerImpl.rememberedValue();
            if (z || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new EQRouteMemory$$ExternalSyntheticLambda0(appSettings, 13);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            DspEntryKt.ToggleCard("Limiter", "waveform.badge.exclamationmark", booleanValue, (Function1) rememberedValue, ThreadMap_jvmKt.rememberComposableLambda(976964719, new DSPHomeViewKt$ToneCard$2(appSettings, 1), composerImpl), composerImpl, 24630);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DSPHomeViewKt$$ExternalSyntheticLambda26(appSettings, i, 9);
        }
    }

    public static final void OutputView(Modifier modifier, ComposerImpl composerImpl, int i) {
        int i2 = 2;
        composerImpl.startRestartGroup(-753384895);
        int i3 = i | 6;
        if ((i3 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            modifier = Modifier.Companion.$$INSTANCE;
            AppSettings settings = App.getSettings();
            Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
            ListsKt.ThemedScrollColumn(modifier, null, false, new Arrangement.SpacedAligned(16), null, ThreadMap_jvmKt.rememberComposableLambda(1981401921, new DSPHomeViewKt$GainCard$1(settings, i2), composerImpl), composerImpl, (i3 & 14) | 199680, 22);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DialogsKt$$ExternalSyntheticLambda7(modifier, i, i2);
        }
    }

    public static final void ReplayGainCard(AppSettings appSettings, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(-1292805162);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerImpl.changed(appSettings) : composerImpl.changedInstance(appSettings) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            DspEntryKt.m702DspCardo3XDK20(null, 0.0f, 0.0f, null, ThreadMap_jvmKt.rememberComposableLambda(507905252, new DSPHomeViewKt$GainCard$1(appSettings, 3), composerImpl), composerImpl, 24576, 15);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DSPHomeViewKt$$ExternalSyntheticLambda26(appSettings, i, 10);
        }
    }

    public static final void ReverbCard(AppSettings appSettings, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(1397761954);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerImpl.changed(appSettings) : composerImpl.changedInstance(appSettings) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            PlayerController player = App.getPlayer();
            boolean reverbEnabled = appSettings.getReverbEnabled();
            composerImpl.startReplaceGroup(-1871428784);
            boolean z = (i2 & 14) == 4 || ((i2 & 8) != 0 && composerImpl.changedInstance(appSettings));
            Object rememberedValue = composerImpl.rememberedValue();
            if (z || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new EQRouteMemory$$ExternalSyntheticLambda0(appSettings, 10);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            DspEntryKt.ToggleCard("Reverb", "square.stack.3d.down.right", reverbEnabled, (Function1) rememberedValue, ThreadMap_jvmKt.rememberComposableLambda(767445551, new DSPHomeViewKt$ReverbCard$2(appSettings, theme, player.dsp, 0), composerImpl), composerImpl, 24630);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DSPHomeViewKt$$ExternalSyntheticLambda26(appSettings, i, 5);
        }
    }

    public static final void RouteCard(int i, ComposerImpl composerImpl) {
        composerImpl.startRestartGroup(-1144552685);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            final double doubleValue = AudioSessionManager.fileSampleRate$delegate.getDoubleValue();
            final double doubleValue2 = AudioSessionManager.hardwareSampleRate$delegate.getDoubleValue();
            final boolean z = doubleValue > 0.0d && Math.abs(doubleValue - doubleValue2) > 1.0d;
            DspEntryKt.m702DspCardo3XDK20(null, 10, 0.0f, null, ThreadMap_jvmKt.rememberComposableLambda(1702627361, new Function3() { // from class: com.sonora.player.ui.dsp.DSPHomeViewKt$RouteCard$1
                {
                    ParcelableSnapshotMutableState parcelableSnapshotMutableState = AudioSessionManager.currentRouteName$delegate;
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    ColumnScopeInstance DspCard = (ColumnScopeInstance) obj;
                    ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                    int intValue = ((Number) obj3).intValue();
                    Intrinsics.checkNotNullParameter(DspCard, "$this$DspCard");
                    if ((intValue & 17) == 16 && composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    } else {
                        ParcelableSnapshotMutableState parcelableSnapshotMutableState = AudioSessionManager.currentRouteName$delegate;
                        DspEntryKt.CardTitle("Output", AudioSessionManager.getRouteSymbol(), null, composerImpl2, 6, 4);
                        DSPHomeViewKt.InfoRow("Device", (String) AudioSessionManager.currentRouteName$delegate.getValue(), composerImpl2, 6);
                        DSPHomeViewKt.InfoRow("Hardware rate", DspFormat.sampleRate(doubleValue2), composerImpl2, 6);
                        composerImpl2.startReplaceGroup(-331092996);
                        double d = doubleValue;
                        boolean z2 = z;
                        if (d > 0.0d) {
                            DSPHomeViewKt.InfoRow("File rate", DspFormat.sampleRate(d), composerImpl2, 6);
                            DSPHomeViewKt.InfoRow("Conversion", z2 ? "Resampling" : "None — direct", composerImpl2, 6);
                        }
                        composerImpl2.end(false);
                        DSPHomeViewKt.InfoRow("Output latency", DspFormat.fixed(AudioSessionManager.outputLatency$delegate.getDoubleValue() * 1000, 1, false) + " ms", composerImpl2, 6);
                        DspEntryKt.DspNote(z2 ? "The hardware is not running at the file's rate, so Android is converting. Android keeps each output at its own rate — Bluetooth in particular stays fixed at the rate the headphones agreed to." : d > 0.0d ? "The hardware is running at this file's native sample rate, so nothing is being resampled on the way out." : "Android runs each output at its own sample rate. A file at that rate goes out untouched; any other is converted on the way.", null, null, composerImpl2, 0, 6);
                    }
                    return Unit.INSTANCE;
                }
            }, composerImpl), composerImpl, 24624, 13);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MainActivityKt$$ExternalSyntheticLambda0(i, 26);
        }
    }

    public static final void SleepActiveCard(SleepTimer sleepTimer, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(-13825363);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerImpl.changed(sleepTimer) : composerImpl.changedInstance(sleepTimer) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            DspEntryKt.m702DspCardo3XDK20(null, 16, 18, Alignment.Companion.CenterHorizontally, ThreadMap_jvmKt.rememberComposableLambda(1786885051, new ListsKt$ThemedRow$1(sleepTimer, 8, (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)), composerImpl), composerImpl, 28080, 1);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DSPHomeViewKt$$ExternalSyntheticLambda24(sleepTimer, i, 0);
        }
    }

    public static final void SleepCountdown(SleepTimer sleepTimer, ComposerImpl composerImpl, int i) {
        int i2;
        int i3;
        composerImpl.startRestartGroup(-1261354620);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerImpl.changed(sleepTimer) : composerImpl.changedInstance(sleepTimer) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            i3 = 1;
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            BiasAlignment.Horizontal horizontal = Alignment.Companion.CenterHorizontally;
            Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
            Arrangement.SpacedAligned spacedAligned = new Arrangement.SpacedAligned(16);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(spacedAligned, horizontal, composerImpl, 54);
            int i4 = composerImpl.compoundKeyHash;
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
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i4))) {
                Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            TextKt.m227Text4IGK_g(sleepTimer.getFormattedRemaining(), null, theme.accent, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, TextStyle.m530copyp1EtxEg$default(ImageLoaders.system(52, FontWeight.Thin, false, composerImpl, 4), 0L, 0L, null, null, "tnum", 0L, 0, 0L, null, null, 16777151), composerImpl, 0, 3072, 57338);
            ParcelableSnapshotMutableDoubleState parcelableSnapshotMutableDoubleState = sleepTimer.totalDuration$delegate;
            i3 = 1;
            DurationKt.m733ThemedProgressBarEfRbmQ0(parcelableSnapshotMutableDoubleState.getDoubleValue() > 0.0d ? 1 - (sleepTimer.remaining$delegate.getDoubleValue() / parcelableSnapshotMutableDoubleState.getDoubleValue()) : 0.0d, null, 0.0f, 0L, composerImpl, 0);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DSPHomeViewKt$$ExternalSyntheticLambda24(sleepTimer, i, i3);
        }
    }

    public static final void SleepCustomCard(AppSettings appSettings, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(2131015644);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerImpl.changed(appSettings) : composerImpl.changedInstance(appSettings) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            Function0 function0 = (Function0) composerImpl.consume(SonoraThemeKt.LocalDismiss);
            composerImpl.startReplaceGroup(-1724835600);
            Object rememberedValue = composerImpl.rememberedValue();
            if (rememberedValue == Composer$Companion.Empty) {
                rememberedValue = AnchoredGroupPath.mutableDoubleStateOf(45.0d);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            DspEntryKt.m702DspCardo3XDK20(null, 0.0f, 0.0f, null, ThreadMap_jvmKt.rememberComposableLambda(2118463630, new BrowseViewsKt$AlbumsView$3(theme, appSettings, function0, (ParcelableSnapshotMutableDoubleState) rememberedValue), composerImpl), composerImpl, 24576, 15);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DSPHomeViewKt$$ExternalSyntheticLambda26(appSettings, i, 2);
        }
    }

    public static final void SleepOptionsCard(AppSettings appSettings, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(-1775997097);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerImpl.changed(appSettings) : composerImpl.changedInstance(appSettings) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            DspEntryKt.m702DspCardo3XDK20(null, 10, 0.0f, null, ThreadMap_jvmKt.rememberComposableLambda(2129857765, new DSPHomeViewKt$GainCard$1(appSettings, 4), composerImpl), composerImpl, 24624, 13);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DSPHomeViewKt$$ExternalSyntheticLambda26(appSettings, i, 0);
        }
    }

    public static final void SleepPresetGrid(AppSettings appSettings, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(-1891434624);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerImpl.changed(appSettings) : composerImpl.changedInstance(appSettings) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            DspEntryKt.m701AdaptiveGridW1UzQ48(82, null, 10, ThreadMap_jvmKt.rememberComposableLambda(-931826644, new DSPHomeViewKt$SleepPresetGrid$1((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme), appSettings, (Function0) composerImpl.consume(SonoraThemeKt.LocalDismiss), 0), composerImpl), composerImpl, 3462);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DSPHomeViewKt$$ExternalSyntheticLambda26(appSettings, i, 1);
        }
    }

    public static final void SleepTimerView(Modifier modifier, ComposerImpl composerImpl, int i) {
        composerImpl.startRestartGroup(-480356236);
        int i2 = i | 6;
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            modifier = Modifier.Companion.$$INSTANCE;
            AppSettings settings = App.getSettings();
            PlayerController player = App.getPlayer();
            float f = 18;
            PaddingValuesImpl paddingValuesImpl = new PaddingValuesImpl(f, f, f, f);
            Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
            ListsKt.ThemedScrollColumn(modifier, paddingValuesImpl, false, new Arrangement.SpacedAligned(f), null, ThreadMap_jvmKt.rememberComposableLambda(-1468833420, new ListsKt$ThemedRow$1(player.sleepTimer, 9, settings), composerImpl), composerImpl, (i2 & 14) | 200112, 16);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DialogsKt$$ExternalSyntheticLambda7(modifier, i, 1);
        }
    }

    public static final void SpatialCard(AppSettings appSettings, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(1747554232);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerImpl.changed(appSettings) : composerImpl.changedInstance(appSettings) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            boolean spatialEnabled = appSettings.getSpatialEnabled();
            composerImpl.startReplaceGroup(-2132116859);
            boolean z = (i2 & 14) == 4 || ((i2 & 8) != 0 && composerImpl.changedInstance(appSettings));
            Object rememberedValue = composerImpl.rememberedValue();
            if (z || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new EQRouteMemory$$ExternalSyntheticLambda0(appSettings, 11);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            DspEntryKt.ToggleCard("Spatial", "airpodspro", spatialEnabled, (Function1) rememberedValue, ThreadMap_jvmKt.rememberComposableLambda(-612385077, new DSPHomeViewKt$ToneCard$2(appSettings, 2), composerImpl), composerImpl, 24630);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DSPHomeViewKt$$ExternalSyntheticLambda26(appSettings, i, 6);
        }
    }

    public static final void StereoCard(AppSettings appSettings, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(-501026488);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerImpl.changed(appSettings) : composerImpl.changedInstance(appSettings) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            DspEntryKt.m702DspCardo3XDK20(null, 0.0f, 0.0f, null, ThreadMap_jvmKt.rememberComposableLambda(-1151184554, new DSPHomeViewKt$GainCard$1(appSettings, 5), composerImpl), composerImpl, 24576, 15);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DSPHomeViewKt$$ExternalSyntheticLambda26(appSettings, i, 3);
        }
    }

    public static final void TempoCard(AppSettings appSettings, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(1543414031);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerImpl.changed(appSettings) : composerImpl.changedInstance(appSettings) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            DspEntryKt.m702DspCardo3XDK20(null, 0.0f, 0.0f, null, ThreadMap_jvmKt.rememberComposableLambda(275515201, new DSPHomeViewKt$TempoCard$1(appSettings, (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme), 0), composerImpl), composerImpl, 24576, 15);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DSPHomeViewKt$$ExternalSyntheticLambda26(appSettings, i, 8);
        }
    }

    public static final void ToneCard(AppSettings appSettings, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(-521338174);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerImpl.changed(appSettings) : composerImpl.changedInstance(appSettings) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            boolean toneEnabled = appSettings.getToneEnabled();
            composerImpl.startReplaceGroup(1603914990);
            boolean z = (i2 & 14) == 4 || ((i2 & 8) != 0 && composerImpl.changedInstance(appSettings));
            Object rememberedValue = composerImpl.rememberedValue();
            if (z || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new EQRouteMemory$$ExternalSyntheticLambda0(appSettings, 12);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            DspEntryKt.ToggleCard("Tone", "dial.medium", toneEnabled, (Function1) rememberedValue, ThreadMap_jvmKt.rememberComposableLambda(-307469169, new DSPHomeViewKt$ToneCard$2(appSettings, 0), composerImpl), composerImpl, 24630);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DSPHomeViewKt$$ExternalSyntheticLambda26(appSettings, i, 7);
        }
    }

    public static final void access$startSleepTimer(double d, AppSettings appSettings, Function0 function0) {
        double d2;
        PlayerController player = App.getPlayer();
        if (appSettings.getSleepFadeOut()) {
            d2 = ((Number) appSettings.sleepFadeSeconds$delegate.getValue(AppSettings.$$delegatedProperties[102])).doubleValue();
        } else {
            d2 = 0.0d;
        }
        Boolean bool = (Boolean) appSettings.sleepFinishTrack$delegate.getValue(AppSettings.$$delegatedProperties[103]);
        bool.booleanValue();
        SleepTimer sleepTimer = player.sleepTimer;
        sleepTimer.cancel();
        double max = Math.max(10.0d, d * 60);
        sleepTimer.totalDuration$delegate.setDoubleValue(max);
        sleepTimer.remaining$delegate.setDoubleValue(max);
        sleepTimer.fadeSeconds = Math.max(0.0d, d2);
        sleepTimer.finishTrackFirst$delegate.setValue(bool);
        sleepTimer.endAt = Long.valueOf(((Number) sleepTimer.now.invoke()).longValue() + ((long) (max * 1000)));
        sleepTimer.isActive$delegate.setValue(Boolean.TRUE);
        sleepTimer.schedule(1.0d);
        Haptics.success();
        function0.invoke();
    }

    public static final void markReverbCustom(AppSettings appSettings) {
        if (Intrinsics.areEqual(appSettings.getReverbPresetName(), "Custom")) {
            return;
        }
        appSettings.reverbPresetName$delegate.setValue(AppSettings.$$delegatedProperties[35], "Custom");
    }
}
