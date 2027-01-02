package com.sonora.player.ui.dsp;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowRowScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.App;
import com.sonora.player.audio.EQRouteMemory$$ExternalSyntheticLambda0;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.settings.ReplayGainMode;
import com.sonora.player.ui.common.ComponentsKt;
import com.sonora.player.ui.common.ListsKt;
import com.sonora.player.ui.player.QueueViewKt$$ExternalSyntheticLambda11;
import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedDoubleRange;
import kotlinx.coroutines.JobKt__JobKt$invokeOnCompletion$1;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class DSPHomeViewKt$GainCard$1 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ AppSettings $settings;

    public /* synthetic */ DSPHomeViewKt$GainCard$1(AppSettings appSettings, int i) {
        this.$r8$classId = i;
        this.$settings = appSettings;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String fixed;
        int i = 6;
        int i2 = 26;
        NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
        Unit unit = Unit.INSTANCE;
        AppSettings appSettings = this.$settings;
        int i3 = 17;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ColumnScopeInstance DspCard = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl = (ComposerImpl) obj2;
                int intValue = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(DspCard, "$this$DspCard");
                if ((intValue & 17) != 16 || !composerImpl.getSkipping()) {
                    DspEntryKt.CardTitle("Master", "speaker.wave.3", null, composerImpl, 54, 4);
                    double masterPreampDB = appSettings.getMasterPreampDB();
                    composerImpl.startReplaceGroup(546802365);
                    boolean changedInstance = composerImpl.changedInstance(appSettings);
                    Object rememberedValue = composerImpl.rememberedValue();
                    if (changedInstance || rememberedValue == neverEqualPolicy) {
                        rememberedValue = new EQRouteMemory$$ExternalSyntheticLambda0(appSettings, i3);
                        composerImpl.updateRememberedValue(rememberedValue);
                    }
                    Function1 function1 = (Function1) rememberedValue;
                    composerImpl.end(false);
                    ClosedDoubleRange closedDoubleRange = new ClosedDoubleRange(-24.0d, 12.0d);
                    DspFormat dspFormat = DspFormat.INSTANCE;
                    composerImpl.startReplaceGroup(546804848);
                    Object rememberedValue2 = composerImpl.rememberedValue();
                    if (rememberedValue2 == neverEqualPolicy) {
                        rememberedValue2 = new DSPHomeViewKt$GainCard$1$2$1(1, dspFormat, DspFormat.class, "signedDB", "signedDB(D)Ljava/lang/String;", 0, 0);
                        composerImpl.updateRememberedValue(rememberedValue2);
                    }
                    composerImpl.end(false);
                    Function1 function12 = (Function1) ((FunctionReferenceImpl) rememberedValue2);
                    composerImpl.startReplaceGroup(546806558);
                    boolean changedInstance2 = composerImpl.changedInstance(appSettings);
                    Object rememberedValue3 = composerImpl.rememberedValue();
                    if (changedInstance2 || rememberedValue3 == neverEqualPolicy) {
                        rememberedValue3 = new DSPHomeViewKt$$ExternalSyntheticLambda21(appSettings, 7);
                        composerImpl.updateRememberedValue(rememberedValue3);
                    }
                    composerImpl.end(false);
                    ComponentsKt.LabeledSlider("Pre-amp", masterPreampDB, function1, closedDoubleRange, null, 0.0d, false, function12, (Function0) rememberedValue3, composerImpl, 6, 112);
                    break;
                } else {
                    composerImpl.skipToGroupEnd();
                    break;
                }
                break;
            case 1:
                ColumnScopeInstance ThemedScrollColumn = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                int intValue2 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedScrollColumn, "$this$ThemedScrollColumn");
                if ((intValue2 & 17) != 16 || !composerImpl2.getSkipping()) {
                    int i4 = AppSettings.$stable;
                    DSPHomeViewKt.ToneCard(appSettings, composerImpl2, i4);
                    DSPHomeViewKt.ReverbCard(appSettings, composerImpl2, i4);
                    composerImpl2.startReplaceGroup(1072180386);
                    App.getPlayer().dsp.getClass();
                    DSPHomeViewKt.SpatialCard(appSettings, composerImpl2, i4);
                    composerImpl2.end(false);
                    DSPHomeViewKt.TempoCard(appSettings, composerImpl2, i4);
                    DSPHomeViewKt.StereoCard(appSettings, composerImpl2, i4);
                    break;
                } else {
                    composerImpl2.skipToGroupEnd();
                    break;
                }
            case 2:
                ColumnScopeInstance ThemedScrollColumn2 = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl3 = (ComposerImpl) obj2;
                int intValue3 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedScrollColumn2, "$this$ThemedScrollColumn");
                if ((intValue3 & 17) != 16 || !composerImpl3.getSkipping()) {
                    DSPHomeViewKt.RouteCard(0, composerImpl3);
                    int i5 = AppSettings.$stable;
                    DSPHomeViewKt.GainCard(appSettings, composerImpl3, i5);
                    DSPHomeViewKt.LimiterCard(appSettings, composerImpl3, i5);
                    DSPHomeViewKt.ReplayGainCard(appSettings, composerImpl3, i5);
                    break;
                } else {
                    composerImpl3.skipToGroupEnd();
                    break;
                }
            case 3:
                ColumnScopeInstance DspCard2 = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl4 = (ComposerImpl) obj2;
                int intValue4 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(DspCard2, "$this$DspCard");
                if ((intValue4 & 17) != 16 || !composerImpl4.getSkipping()) {
                    DspEntryKt.CardTitle("Replay Gain", "speaker.wave.2.circle", null, composerImpl4, 54, 4);
                    String str = appSettings.getReplayGainMode().label;
                    composerImpl4.startReplaceGroup(1039937599);
                    boolean changedInstance3 = composerImpl4.changedInstance(appSettings);
                    Object rememberedValue4 = composerImpl4.rememberedValue();
                    if (changedInstance3 || rememberedValue4 == neverEqualPolicy) {
                        rememberedValue4 = new EQRouteMemory$$ExternalSyntheticLambda0(appSettings, 20);
                        composerImpl4.updateRememberedValue(rememberedValue4);
                    }
                    composerImpl4.end(false);
                    DspEntryKt.MenuPickerLabel(str, null, (Function1) rememberedValue4, composerImpl4, 0);
                    if (appSettings.getReplayGainMode() != ReplayGainMode.off) {
                        double replayGainPreampDB = appSettings.getReplayGainPreampDB();
                        composerImpl4.startReplaceGroup(1039947560);
                        boolean changedInstance4 = composerImpl4.changedInstance(appSettings);
                        Object rememberedValue5 = composerImpl4.rememberedValue();
                        if (changedInstance4 || rememberedValue5 == neverEqualPolicy) {
                            rememberedValue5 = new EQRouteMemory$$ExternalSyntheticLambda0(appSettings, 21);
                            composerImpl4.updateRememberedValue(rememberedValue5);
                        }
                        Function1 function13 = (Function1) rememberedValue5;
                        composerImpl4.end(false);
                        ClosedDoubleRange closedDoubleRange2 = new ClosedDoubleRange(-12.0d, 12.0d);
                        DspFormat dspFormat2 = DspFormat.INSTANCE;
                        composerImpl4.startReplaceGroup(1039950295);
                        Object rememberedValue6 = composerImpl4.rememberedValue();
                        if (rememberedValue6 == neverEqualPolicy) {
                            rememberedValue6 = new DSPHomeViewKt$GainCard$1$2$1(1, dspFormat2, DspFormat.class, "signedDB", "signedDB(D)Ljava/lang/String;", 0, 15);
                            composerImpl4.updateRememberedValue(rememberedValue6);
                        }
                        composerImpl4.end(false);
                        Function1 function14 = (Function1) ((FunctionReferenceImpl) rememberedValue6);
                        composerImpl4.startReplaceGroup(1039952137);
                        boolean changedInstance5 = composerImpl4.changedInstance(appSettings);
                        Object rememberedValue7 = composerImpl4.rememberedValue();
                        if (changedInstance5 || rememberedValue7 == neverEqualPolicy) {
                            rememberedValue7 = new DSPHomeViewKt$$ExternalSyntheticLambda21(appSettings, 8);
                            composerImpl4.updateRememberedValue(rememberedValue7);
                        }
                        composerImpl4.end(false);
                        ComponentsKt.LabeledSlider("Pre-amp", replayGainPreampDB, function13, closedDoubleRange2, null, 0.0d, false, function14, (Function0) rememberedValue7, composerImpl4, 6, 112);
                        double replayGainFallbackDB = appSettings.getReplayGainFallbackDB();
                        composerImpl4.startReplaceGroup(1039957066);
                        boolean changedInstance6 = composerImpl4.changedInstance(appSettings);
                        Object rememberedValue8 = composerImpl4.rememberedValue();
                        if (changedInstance6 || rememberedValue8 == neverEqualPolicy) {
                            rememberedValue8 = new EQRouteMemory$$ExternalSyntheticLambda0(appSettings, 22);
                            composerImpl4.updateRememberedValue(rememberedValue8);
                        }
                        Function1 function15 = (Function1) rememberedValue8;
                        composerImpl4.end(false);
                        ClosedDoubleRange closedDoubleRange3 = new ClosedDoubleRange(-12.0d, 6.0d);
                        composerImpl4.startReplaceGroup(1039959831);
                        Object rememberedValue9 = composerImpl4.rememberedValue();
                        if (rememberedValue9 == neverEqualPolicy) {
                            rememberedValue9 = new DSPHomeViewKt$GainCard$1$2$1(1, dspFormat2, DspFormat.class, "signedDB", "signedDB(D)Ljava/lang/String;", 0, 16);
                            composerImpl4.updateRememberedValue(rememberedValue9);
                        }
                        composerImpl4.end(false);
                        Function1 function16 = (Function1) ((FunctionReferenceImpl) rememberedValue9);
                        composerImpl4.startReplaceGroup(1039961676);
                        boolean changedInstance7 = composerImpl4.changedInstance(appSettings);
                        Object rememberedValue10 = composerImpl4.rememberedValue();
                        if (changedInstance7 || rememberedValue10 == neverEqualPolicy) {
                            rememberedValue10 = new DSPHomeViewKt$$ExternalSyntheticLambda21(appSettings, 9);
                            composerImpl4.updateRememberedValue(rememberedValue10);
                        }
                        composerImpl4.end(false);
                        ComponentsKt.LabeledSlider("Fallback for untagged tracks", replayGainFallbackDB, function15, closedDoubleRange3, null, 0.0d, false, function16, (Function0) rememberedValue10, composerImpl4, 6, 112);
                        boolean preventClipping = appSettings.getPreventClipping();
                        composerImpl4.startReplaceGroup(1039965669);
                        boolean changedInstance8 = composerImpl4.changedInstance(appSettings);
                        Object rememberedValue11 = composerImpl4.rememberedValue();
                        if (changedInstance8 || rememberedValue11 == neverEqualPolicy) {
                            rememberedValue11 = new EQRouteMemory$$ExternalSyntheticLambda0(appSettings, 23);
                            composerImpl4.updateRememberedValue(rememberedValue11);
                        }
                        composerImpl4.end(false);
                        DspEntryKt.DspToggle("Prevent clipping using peak tag", preventClipping, (Function1) rememberedValue11, null, composerImpl4, 6);
                        boolean booleanValue = ((Boolean) appSettings.autoAnalyzeGain$delegate.getValue(AppSettings.$$delegatedProperties[21])).booleanValue();
                        composerImpl4.startReplaceGroup(1039969605);
                        boolean changedInstance9 = composerImpl4.changedInstance(appSettings);
                        Object rememberedValue12 = composerImpl4.rememberedValue();
                        if (changedInstance9 || rememberedValue12 == neverEqualPolicy) {
                            rememberedValue12 = new EQRouteMemory$$ExternalSyntheticLambda0(appSettings, 24);
                            composerImpl4.updateRememberedValue(rememberedValue12);
                        }
                        composerImpl4.end(false);
                        DspEntryKt.DspToggle("Measure loudness for untagged tracks", booleanValue, (Function1) rememberedValue12, null, composerImpl4, 6);
                        break;
                    }
                } else {
                    composerImpl4.skipToGroupEnd();
                    break;
                }
                break;
            case 4:
                ColumnScopeInstance DspCard3 = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl5 = (ComposerImpl) obj2;
                int intValue5 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(DspCard3, "$this$DspCard");
                if ((intValue5 & 17) != 16 || !composerImpl5.getSkipping()) {
                    boolean sleepFadeOut = appSettings.getSleepFadeOut();
                    composerImpl5.startReplaceGroup(-809018397);
                    boolean changedInstance10 = composerImpl5.changedInstance(appSettings);
                    Object rememberedValue13 = composerImpl5.rememberedValue();
                    if (changedInstance10 || rememberedValue13 == neverEqualPolicy) {
                        rememberedValue13 = new EQRouteMemory$$ExternalSyntheticLambda0(appSettings, i2);
                        composerImpl5.updateRememberedValue(rememberedValue13);
                    }
                    composerImpl5.end(false);
                    DspEntryKt.DspToggle("Fade out before stopping", sleepFadeOut, (Function1) rememberedValue13, null, composerImpl5, 6);
                    composerImpl5.startReplaceGroup(-809016921);
                    if (appSettings.getSleepFadeOut()) {
                        double doubleValue = ((Number) appSettings.sleepFadeSeconds$delegate.getValue(AppSettings.$$delegatedProperties[102])).doubleValue();
                        composerImpl5.startReplaceGroup(-809014009);
                        boolean changedInstance11 = composerImpl5.changedInstance(appSettings);
                        Object rememberedValue14 = composerImpl5.rememberedValue();
                        if (changedInstance11 || rememberedValue14 == neverEqualPolicy) {
                            rememberedValue14 = new EQRouteMemory$$ExternalSyntheticLambda0(appSettings, 27);
                            composerImpl5.updateRememberedValue(rememberedValue14);
                        }
                        Function1 function17 = (Function1) rememberedValue14;
                        composerImpl5.end(false);
                        ClosedDoubleRange closedDoubleRange4 = new ClosedDoubleRange(3.0d, 120.0d);
                        DspFormat dspFormat3 = DspFormat.INSTANCE;
                        composerImpl5.startReplaceGroup(-809010980);
                        Object rememberedValue15 = composerImpl5.rememberedValue();
                        if (rememberedValue15 == neverEqualPolicy) {
                            rememberedValue15 = new DSPHomeViewKt$GainCard$1$2$1(1, dspFormat3, DspFormat.class, "wholeSeconds", "wholeSeconds(D)Ljava/lang/String;", 0, 18);
                            composerImpl5.updateRememberedValue(rememberedValue15);
                        }
                        composerImpl5.end(false);
                        ComponentsKt.LabeledSlider("Fade length", doubleValue, function17, closedDoubleRange4, null, 1.0d, false, (Function1) ((FunctionReferenceImpl) rememberedValue15), null, composerImpl5, 196614, 336);
                    }
                    composerImpl5.end(false);
                    boolean booleanValue2 = ((Boolean) appSettings.sleepFinishTrack$delegate.getValue(AppSettings.$$delegatedProperties[103])).booleanValue();
                    composerImpl5.startReplaceGroup(-809007321);
                    boolean changedInstance12 = composerImpl5.changedInstance(appSettings);
                    Object rememberedValue16 = composerImpl5.rememberedValue();
                    if (changedInstance12 || rememberedValue16 == neverEqualPolicy) {
                        rememberedValue16 = new EQRouteMemory$$ExternalSyntheticLambda0(appSettings, 28);
                        composerImpl5.updateRememberedValue(rememberedValue16);
                    }
                    composerImpl5.end(false);
                    DspEntryKt.DspToggle("Finish the current track first", booleanValue2, (Function1) rememberedValue16, null, composerImpl5, 6);
                    break;
                } else {
                    composerImpl5.skipToGroupEnd();
                    break;
                }
            case OffsetKt.Right /* 5 */:
                ColumnScopeInstance DspCard4 = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl6 = (ComposerImpl) obj2;
                int intValue6 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(DspCard4, "$this$DspCard");
                if ((intValue6 & 17) != 16 || !composerImpl6.getSkipping()) {
                    DspEntryKt.CardTitle("Stereo Field", "airpodsmax", null, composerImpl6, 54, 4);
                    double stereoWidth = appSettings.getStereoWidth();
                    composerImpl6.startReplaceGroup(-69241901);
                    boolean changedInstance13 = composerImpl6.changedInstance(appSettings);
                    Object rememberedValue17 = composerImpl6.rememberedValue();
                    if (changedInstance13 || rememberedValue17 == neverEqualPolicy) {
                        rememberedValue17 = new EqualizerViewKt$$ExternalSyntheticLambda10(appSettings, 5);
                        composerImpl6.updateRememberedValue(rememberedValue17);
                    }
                    Function1 function18 = (Function1) rememberedValue17;
                    composerImpl6.end(false);
                    ClosedDoubleRange closedDoubleRange5 = new ClosedDoubleRange(0.0d, 2.0d);
                    DspFormat dspFormat4 = DspFormat.INSTANCE;
                    composerImpl6.startReplaceGroup(-69239604);
                    Object rememberedValue18 = composerImpl6.rememberedValue();
                    if (rememberedValue18 == neverEqualPolicy) {
                        rememberedValue18 = new DSPHomeViewKt$GainCard$1$2$1(1, dspFormat4, DspFormat.class, "stereoWidth", "stereoWidth(D)Ljava/lang/String;", 0, 24);
                        composerImpl6.updateRememberedValue(rememberedValue18);
                    }
                    composerImpl6.end(false);
                    Function1 function19 = (Function1) ((FunctionReferenceImpl) rememberedValue18);
                    composerImpl6.startReplaceGroup(-69237804);
                    boolean changedInstance14 = composerImpl6.changedInstance(appSettings);
                    Object rememberedValue19 = composerImpl6.rememberedValue();
                    if (changedInstance14 || rememberedValue19 == neverEqualPolicy) {
                        rememberedValue19 = new DSPHomeViewKt$$ExternalSyntheticLambda21(appSettings, 10);
                        composerImpl6.updateRememberedValue(rememberedValue19);
                    }
                    composerImpl6.end(false);
                    ComponentsKt.LabeledSlider("Width", stereoWidth, function18, closedDoubleRange5, null, 0.0d, false, function19, (Function0) rememberedValue19, composerImpl6, 6, 112);
                    double balance = appSettings.getBalance();
                    composerImpl6.startReplaceGroup(-69235121);
                    boolean changedInstance15 = composerImpl6.changedInstance(appSettings);
                    Object rememberedValue20 = composerImpl6.rememberedValue();
                    if (changedInstance15 || rememberedValue20 == neverEqualPolicy) {
                        rememberedValue20 = new EqualizerViewKt$$ExternalSyntheticLambda10(appSettings, i);
                        composerImpl6.updateRememberedValue(rememberedValue20);
                    }
                    Function1 function110 = (Function1) rememberedValue20;
                    composerImpl6.end(false);
                    ClosedDoubleRange closedDoubleRange6 = new ClosedDoubleRange(-1.0d, 1.0d);
                    composerImpl6.startReplaceGroup(-69232920);
                    Object rememberedValue21 = composerImpl6.rememberedValue();
                    if (rememberedValue21 == neverEqualPolicy) {
                        rememberedValue21 = new DSPHomeViewKt$GainCard$1$2$1(1, dspFormat4, DspFormat.class, "balance", "balance(D)Ljava/lang/String;", 0, 25);
                        composerImpl6.updateRememberedValue(rememberedValue21);
                    }
                    composerImpl6.end(false);
                    Function1 function111 = (Function1) ((FunctionReferenceImpl) rememberedValue21);
                    composerImpl6.startReplaceGroup(-69231248);
                    boolean changedInstance16 = composerImpl6.changedInstance(appSettings);
                    Object rememberedValue22 = composerImpl6.rememberedValue();
                    if (changedInstance16 || rememberedValue22 == neverEqualPolicy) {
                        rememberedValue22 = new DSPHomeViewKt$$ExternalSyntheticLambda21(appSettings, 11);
                        composerImpl6.updateRememberedValue(rememberedValue22);
                    }
                    composerImpl6.end(false);
                    ComponentsKt.LabeledSlider("Balance", balance, function110, closedDoubleRange6, null, 0.0d, false, function111, (Function0) rememberedValue22, composerImpl6, 6, 112);
                    boolean monoDownmix = appSettings.getMonoDownmix();
                    composerImpl6.startReplaceGroup(-69228525);
                    boolean changedInstance17 = composerImpl6.changedInstance(appSettings);
                    Object rememberedValue23 = composerImpl6.rememberedValue();
                    if (changedInstance17 || rememberedValue23 == neverEqualPolicy) {
                        rememberedValue23 = new EqualizerViewKt$$ExternalSyntheticLambda10(appSettings, 7);
                        composerImpl6.updateRememberedValue(rememberedValue23);
                    }
                    composerImpl6.end(false);
                    DspEntryKt.DspToggle("Mono downmix", monoDownmix, (Function1) rememberedValue23, null, composerImpl6, 6);
                    break;
                } else {
                    composerImpl6.skipToGroupEnd();
                    break;
                }
                break;
            case OffsetKt.End /* 6 */:
                FlowRowScopeInstance FlowRow = (FlowRowScopeInstance) obj;
                ComposerImpl composerImpl7 = (ComposerImpl) obj2;
                int intValue7 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
                if ((intValue7 & 17) != 16 || !composerImpl7.getSkipping()) {
                    Iterator it = DSPHomeViewKt.speedChips.iterator();
                    while (it.hasNext()) {
                        double doubleValue2 = ((Number) it.next()).doubleValue();
                        if (Double.isInfinite(doubleValue2) || Double.isNaN(doubleValue2)) {
                            fixed = DspFormat.fixed(doubleValue2, 0, false);
                        } else if (doubleValue2 == 0.0d) {
                            fixed = "0";
                        } else {
                            fixed = new BigDecimal(doubleValue2).round(new MathContext(2, RoundingMode.HALF_EVEN)).stripTrailingZeros().toPlainString();
                            Intrinsics.checkNotNullExpressionValue(fixed, "toPlainString(...)");
                        }
                        String m$1 = ErrorCode$EnumUnboxingLocalUtility.m$1(fixed, "×");
                        boolean z = Math.abs(appSettings.getPlaybackRate() - doubleValue2) < 0.005d;
                        composerImpl7.startReplaceGroup(344677443);
                        boolean changedInstance18 = composerImpl7.changedInstance(appSettings) | composerImpl7.changed(doubleValue2);
                        Object rememberedValue24 = composerImpl7.rememberedValue();
                        if (changedInstance18 || rememberedValue24 == neverEqualPolicy) {
                            rememberedValue24 = new DSPHomeViewKt$TempoCard$1$5$$ExternalSyntheticLambda0(appSettings, doubleValue2, 0);
                            composerImpl7.updateRememberedValue(rememberedValue24);
                        }
                        composerImpl7.end(false);
                        ComponentsKt.Chip(m$1, z, null, (Function0) rememberedValue24, composerImpl7, 0);
                    }
                    break;
                } else {
                    composerImpl7.skipToGroupEnd();
                    break;
                }
                break;
            case 7:
                ColumnScopeInstance DspCard5 = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl8 = (ComposerImpl) obj2;
                int intValue8 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(DspCard5, "$this$DspCard");
                if ((intValue8 & 17) != 16 || !composerImpl8.getSkipping()) {
                    double eqPreampDB = appSettings.getEqPreampDB();
                    composerImpl8.startReplaceGroup(947097637);
                    boolean changedInstance19 = composerImpl8.changedInstance(appSettings);
                    Object rememberedValue25 = composerImpl8.rememberedValue();
                    if (changedInstance19 || rememberedValue25 == neverEqualPolicy) {
                        rememberedValue25 = new EqualizerViewKt$$ExternalSyntheticLambda10(appSettings, i3);
                        composerImpl8.updateRememberedValue(rememberedValue25);
                    }
                    Function1 function112 = (Function1) rememberedValue25;
                    composerImpl8.end(false);
                    ClosedDoubleRange closedDoubleRange7 = new ClosedDoubleRange(-12.0d, 12.0d);
                    DspFormat dspFormat5 = DspFormat.INSTANCE;
                    composerImpl8.startReplaceGroup(947099996);
                    Object rememberedValue26 = composerImpl8.rememberedValue();
                    if (rememberedValue26 == neverEqualPolicy) {
                        rememberedValue26 = new JobKt__JobKt$invokeOnCompletion$1(1, dspFormat5, DspFormat.class, "signedDB", "signedDB(D)Ljava/lang/String;", 0, 4);
                        composerImpl8.updateRememberedValue(rememberedValue26);
                    }
                    composerImpl8.end(false);
                    Function1 function113 = (Function1) ((FunctionReferenceImpl) rememberedValue26);
                    composerImpl8.startReplaceGroup(947101702);
                    boolean changedInstance20 = composerImpl8.changedInstance(appSettings);
                    Object rememberedValue27 = composerImpl8.rememberedValue();
                    if (changedInstance20 || rememberedValue27 == neverEqualPolicy) {
                        rememberedValue27 = new DSPHomeViewKt$$ExternalSyntheticLambda21(appSettings, i3);
                        composerImpl8.updateRememberedValue(rememberedValue27);
                    }
                    composerImpl8.end(false);
                    ComponentsKt.LabeledSlider("Pre-amp", eqPreampDB, function112, closedDoubleRange7, null, 0.0d, false, function113, (Function0) rememberedValue27, composerImpl8, 6, 112);
                    Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
                    Arrangement.SpacedAligned spacedAligned = new Arrangement.SpacedAligned(3);
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(spacedAligned, Alignment.Companion.Start, composerImpl8, 6);
                    int i6 = composerImpl8.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl8.currentCompositionLocalScope();
                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl8, companion);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl8.startReusableNode();
                    if (composerImpl8.inserting) {
                        composerImpl8.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl8.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl8, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl8, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl8.inserting || !Intrinsics.areEqual(composerImpl8.rememberedValue(), Integer.valueOf(i6))) {
                        Scale$$ExternalSyntheticOutline0.m(i6, composerImpl8, i6, composeUiNode$Companion$SetModifier$1);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl8, materializeModifier, ComposeUiNode.Companion.SetModifier);
                    boolean eqAutoPreamp = appSettings.getEqAutoPreamp();
                    composerImpl8.startReplaceGroup(-1583533338);
                    boolean changedInstance21 = composerImpl8.changedInstance(appSettings);
                    Object rememberedValue28 = composerImpl8.rememberedValue();
                    if (changedInstance21 || rememberedValue28 == neverEqualPolicy) {
                        rememberedValue28 = new EqualizerViewKt$$ExternalSyntheticLambda10(appSettings, 18);
                        composerImpl8.updateRememberedValue(rememberedValue28);
                    }
                    composerImpl8.end(false);
                    DspEntryKt.DspToggle("Auto pre-amp (prevent clipping)", eqAutoPreamp, (Function1) rememberedValue28, null, composerImpl8, 6);
                    composerImpl8.startReplaceGroup(-1583531906);
                    if (appSettings.getEqAutoPreamp()) {
                        DspEntryKt.AutoPreampCaption(appSettings, composerImpl8, 0);
                    }
                    composerImpl8.end(false);
                    composerImpl8.end(true);
                    break;
                } else {
                    composerImpl8.skipToGroupEnd();
                    break;
                }
                break;
            default:
                BoxScope ThemedScaffold = (BoxScope) obj;
                ComposerImpl composerImpl9 = (ComposerImpl) obj2;
                int intValue9 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedScaffold, "$this$ThemedScaffold");
                if ((intValue9 & 17) != 16 || !composerImpl9.getSkipping()) {
                    composerImpl9.startReplaceGroup(-1599153886);
                    boolean changedInstance22 = composerImpl9.changedInstance(appSettings);
                    Object rememberedValue29 = composerImpl9.rememberedValue();
                    if (changedInstance22 || rememberedValue29 == neverEqualPolicy) {
                        rememberedValue29 = new QueueViewKt$$ExternalSyntheticLambda11(appSettings, i2);
                        composerImpl9.updateRememberedValue(rememberedValue29);
                    }
                    composerImpl9.end(false);
                    ListsKt.ThemedList(null, null, null, false, null, (Function1) rememberedValue29, composerImpl9, 0, 31);
                    break;
                } else {
                    composerImpl9.skipToGroupEnd();
                    break;
                }
                break;
        }
        return unit;
    }
}
