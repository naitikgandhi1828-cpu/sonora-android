package com.sonora.player.ui.dsp;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.text.font.FontWeight;
import coil.ImageLoaders;
import coil.size.Dimension;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.EQRouteMemory;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.ui.browse.DuplicatesViewKt$Ask$6$3;
import com.sonora.player.ui.common.ComponentsKt;
import com.sonora.player.ui.common.Theme;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedDoubleRange;
import kotlin.time.DurationKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class DSPHomeViewKt$TempoCard$1 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ AppSettings $settings;
    public final /* synthetic */ Theme $theme;

    public /* synthetic */ DSPHomeViewKt$TempoCard$1(AppSettings appSettings, Theme theme, int i) {
        this.$r8$classId = i;
        this.$settings = appSettings;
        this.$theme = theme;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = 8;
        Unit unit = Unit.INSTANCE;
        NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
        AppSettings appSettings = this.$settings;
        Theme theme = this.$theme;
        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        int i2 = 10;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ColumnScopeInstance DspCard = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl = (ComposerImpl) obj2;
                int intValue = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(DspCard, "$this$DspCard");
                if ((intValue & 17) != 16 || !composerImpl.getSkipping()) {
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
                    int i3 = composerImpl.compoundKeyHash;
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
                    if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i3))) {
                        Scale$$ExternalSyntheticOutline0.m(i3, composerImpl, i3, composeUiNode$Companion$SetModifier$1);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
                    DspEntryKt.CardTitle("Tempo & Pitch", "speedometer", rowScopeInstance.weight(companion, 1.0f, true), composerImpl, 54, 0);
                    composerImpl.startReplaceGroup(344648959);
                    boolean changedInstance = composerImpl.changedInstance(appSettings);
                    Object rememberedValue = composerImpl.rememberedValue();
                    if (changedInstance || rememberedValue == neverEqualPolicy) {
                        rememberedValue = new DSPHomeViewKt$$ExternalSyntheticLambda21(appSettings, 12);
                        composerImpl.updateRememberedValue(rememberedValue);
                    }
                    composerImpl.end(false);
                    DurationKt.PlainButton((Function0) rememberedValue, null, false, null, ThreadMap_jvmKt.rememberComposableLambda(1226563623, new DuplicatesViewKt$Ask$6$3(theme, 7), composerImpl), composerImpl, 24576, 14);
                    composerImpl.end(true);
                    double playbackRate = appSettings.getPlaybackRate();
                    composerImpl.startReplaceGroup(1153775961);
                    boolean changedInstance2 = composerImpl.changedInstance(appSettings);
                    Object rememberedValue2 = composerImpl.rememberedValue();
                    if (changedInstance2 || rememberedValue2 == neverEqualPolicy) {
                        rememberedValue2 = new EqualizerViewKt$$ExternalSyntheticLambda10(appSettings, i);
                        composerImpl.updateRememberedValue(rememberedValue2);
                    }
                    Function1 function1 = (Function1) rememberedValue2;
                    composerImpl.end(false);
                    ClosedDoubleRange closedDoubleRange = new ClosedDoubleRange(0.5d, 2.0d);
                    DspFormat dspFormat = DspFormat.INSTANCE;
                    composerImpl.startReplaceGroup(1153778699);
                    Object rememberedValue3 = composerImpl.rememberedValue();
                    if (rememberedValue3 == neverEqualPolicy) {
                        rememberedValue3 = new DSPHomeViewKt$GainCard$1$2$1(1, dspFormat, DspFormat.class, "times", "times(D)Ljava/lang/String;", 0, 26);
                        composerImpl.updateRememberedValue(rememberedValue3);
                    }
                    composerImpl.end(false);
                    Function1 function12 = (Function1) ((FunctionReferenceImpl) rememberedValue3);
                    composerImpl.startReplaceGroup(1153780314);
                    boolean changedInstance3 = composerImpl.changedInstance(appSettings);
                    Object rememberedValue4 = composerImpl.rememberedValue();
                    if (changedInstance3 || rememberedValue4 == neverEqualPolicy) {
                        rememberedValue4 = new DSPHomeViewKt$$ExternalSyntheticLambda21(appSettings, 13);
                        composerImpl.updateRememberedValue(rememberedValue4);
                    }
                    composerImpl.end(false);
                    ComponentsKt.LabeledSlider("Speed", playbackRate, function1, closedDoubleRange, null, 0.01d, false, function12, (Function0) rememberedValue4, composerImpl, 196614, 80);
                    float f = 8;
                    FlowLayoutKt.FlowRow(null, new Arrangement.SpacedAligned(f), new Arrangement.SpacedAligned(f), 0, 0, null, ThreadMap_jvmKt.rememberComposableLambda(787507260, new DSPHomeViewKt$GainCard$1(appSettings, 6), composerImpl), composerImpl, 1573296);
                    boolean tempoPitchLinked = appSettings.getTempoPitchLinked();
                    composerImpl.startReplaceGroup(1153799389);
                    boolean changedInstance4 = composerImpl.changedInstance(appSettings);
                    Object rememberedValue5 = composerImpl.rememberedValue();
                    if (changedInstance4 || rememberedValue5 == neverEqualPolicy) {
                        rememberedValue5 = new EqualizerViewKt$$ExternalSyntheticLambda10(appSettings, 9);
                        composerImpl.updateRememberedValue(rememberedValue5);
                    }
                    composerImpl.end(false);
                    DspEntryKt.DspToggle("Link pitch to speed (varispeed)", tempoPitchLinked, (Function1) rememberedValue5, null, composerImpl, 6);
                    if (!appSettings.getTempoPitchLinked()) {
                        double pitchCents = appSettings.getPitchCents();
                        composerImpl.startReplaceGroup(1153803703);
                        boolean changedInstance5 = composerImpl.changedInstance(appSettings);
                        Object rememberedValue6 = composerImpl.rememberedValue();
                        if (changedInstance5 || rememberedValue6 == neverEqualPolicy) {
                            rememberedValue6 = new EqualizerViewKt$$ExternalSyntheticLambda10(appSettings, i2);
                            composerImpl.updateRememberedValue(rememberedValue6);
                        }
                        Function1 function13 = (Function1) rememberedValue6;
                        composerImpl.end(false);
                        ClosedDoubleRange closedDoubleRange2 = new ClosedDoubleRange(-1200.0d, 1200.0d);
                        composerImpl.startReplaceGroup(1153806731);
                        Object rememberedValue7 = composerImpl.rememberedValue();
                        if (rememberedValue7 == neverEqualPolicy) {
                            rememberedValue7 = new DSPHomeViewKt$GainCard$1$2$1(1, dspFormat, DspFormat.class, "pitch", "pitch(D)Ljava/lang/String;", 0, 27);
                            composerImpl.updateRememberedValue(rememberedValue7);
                        }
                        composerImpl.end(false);
                        Function1 function14 = (Function1) ((FunctionReferenceImpl) rememberedValue7);
                        composerImpl.startReplaceGroup(1153808472);
                        boolean changedInstance6 = composerImpl.changedInstance(appSettings);
                        Object rememberedValue8 = composerImpl.rememberedValue();
                        if (changedInstance6 || rememberedValue8 == neverEqualPolicy) {
                            rememberedValue8 = new DSPHomeViewKt$$ExternalSyntheticLambda21(appSettings, 14);
                            composerImpl.updateRememberedValue(rememberedValue8);
                        }
                        composerImpl.end(false);
                        ComponentsKt.LabeledSlider("Pitch", pitchCents, function13, closedDoubleRange2, null, 10.0d, false, function14, (Function0) rememberedValue8, composerImpl, 196614, 80);
                        break;
                    }
                } else {
                    composerImpl.skipToGroupEnd();
                    break;
                }
                break;
            default:
                ColumnScopeInstance DspCard2 = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                int intValue2 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(DspCard2, "$this$DspCard");
                if ((intValue2 & 17) != 16 || !composerImpl2.getSkipping()) {
                    BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
                    Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
                    RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(new Arrangement.SpacedAligned(10), vertical, composerImpl2, 54);
                    int i4 = composerImpl2.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl2.currentCompositionLocalScope();
                    Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl2, companion);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(layoutNode$Companion$Constructor$12);
                    } else {
                        composerImpl2.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetMeasurePolicy;
                    AnchoredGroupPath.m237setimpl(composerImpl2, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$12);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$13);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i4))) {
                        Scale$$ExternalSyntheticOutline0.m(i4, composerImpl2, i4, composeUiNode$Companion$SetModifier$14);
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15 = ComposeUiNode.Companion.SetModifier;
                    AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier2, composeUiNode$Companion$SetModifier$15);
                    Dimension.m657SFIcon_UE9MAk("hifispeaker.and.homepod", null, 18, theme.accent, null, composerImpl2, 390, 18);
                    Modifier weight = rowScopeInstance.weight(companion, 1.0f, true);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(1), Alignment.Companion.Start, composerImpl2, 6);
                    int i5 = composerImpl2.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl2.currentCompositionLocalScope();
                    Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl2, weight);
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(layoutNode$Companion$Constructor$12);
                    } else {
                        composerImpl2.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl2, columnMeasurePolicy, composeUiNode$Companion$SetModifier$12);
                    AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope3, composeUiNode$Companion$SetModifier$13);
                    if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i5))) {
                        Scale$$ExternalSyntheticOutline0.m(i5, composerImpl2, i5, composeUiNode$Companion$SetModifier$14);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier3, composeUiNode$Companion$SetModifier$15);
                    TextKt.m227Text4IGK_g("Output", null, theme.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(15, FontWeight.SemiBold, false, composerImpl2, 4), composerImpl2, 6, 0, 65530);
                    TextKt.m227Text4IGK_g(ErrorCode$EnumUnboxingLocalUtility.m("EQ for: ", (String) EQRouteMemory.currentRouteLabel$delegate.getValue()), null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(12, null, false, composerImpl2, 6), composerImpl2, 0, 3120, 55290);
                    composerImpl2.end(true);
                    composerImpl2.end(true);
                    boolean eqPerDevice = appSettings.getEqPerDevice();
                    composerImpl2.startReplaceGroup(1356697766);
                    boolean changedInstance7 = composerImpl2.changedInstance(appSettings);
                    Object rememberedValue9 = composerImpl2.rememberedValue();
                    if (changedInstance7 || rememberedValue9 == neverEqualPolicy) {
                        rememberedValue9 = new EqualizerViewKt$$ExternalSyntheticLambda10(appSettings, 16);
                        composerImpl2.updateRememberedValue(rememberedValue9);
                    }
                    composerImpl2.end(false);
                    DspEntryKt.DspToggle("Separate EQ per device", eqPerDevice, (Function1) rememberedValue9, null, composerImpl2, 6);
                    break;
                } else {
                    composerImpl2.skipToGroupEnd();
                    break;
                }
                break;
        }
        return unit;
    }
}
