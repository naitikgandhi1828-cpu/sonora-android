package com.sonora.player.ui.dsp;

import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.EQRouteMemory$$ExternalSyntheticLambda0;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.ui.common.ComponentsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedDoubleRange;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.JobKt__JobKt$invokeOnCompletion$1;

/* loaded from: classes.dex */
public final class DSPHomeViewKt$ToneCard$2 implements Function4 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ AppSettings $settings;

    public /* synthetic */ DSPHomeViewKt$ToneCard$2(AppSettings appSettings, int i) {
        this.$r8$classId = i;
        this.$settings = appSettings;
    }

    /* JADX WARN: Code restructure failed: missing block: B:124:0x052f, code lost:
    
        if (r3 == r1) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x085c, code lost:
    
        if (r3 == r1) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0384, code lost:
    
        if (r6 == r3) goto L83;
     */
    @Override // kotlin.jvm.functions.Function4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Object obj5;
        Object obj6;
        Object obj7;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ColumnScopeInstance ToggleCard = (ColumnScopeInstance) obj;
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                ComposerImpl composerImpl = (ComposerImpl) obj3;
                int intValue = ((Number) obj4).intValue();
                Intrinsics.checkNotNullParameter(ToggleCard, "$this$ToggleCard");
                if ((intValue & 48) == 0) {
                    intValue |= composerImpl.changed(booleanValue) ? 32 : 16;
                }
                if ((intValue & 145) == 144 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    AppSettings appSettings = this.$settings;
                    KProperty[] kPropertyArr = AppSettings.$$delegatedProperties;
                    double doubleValue = ((Number) appSettings.bassDB$delegate.getValue(kPropertyArr[30])).doubleValue();
                    composerImpl.startReplaceGroup(-253474616);
                    boolean changedInstance = composerImpl.changedInstance(appSettings);
                    Object rememberedValue = composerImpl.rememberedValue();
                    Object obj8 = Composer$Companion.Empty;
                    if (changedInstance || rememberedValue == obj8) {
                        rememberedValue = new EqualizerViewKt$$ExternalSyntheticLambda10(appSettings, 11);
                        composerImpl.updateRememberedValue(rememberedValue);
                    }
                    Function1 function1 = (Function1) rememberedValue;
                    composerImpl.end(false);
                    ClosedDoubleRange closedDoubleRange = new ClosedDoubleRange(-18.0d, 18.0d);
                    DspFormat dspFormat = DspFormat.INSTANCE;
                    composerImpl.startReplaceGroup(-253471773);
                    Object rememberedValue2 = composerImpl.rememberedValue();
                    if (rememberedValue2 == obj8) {
                        rememberedValue2 = new DSPHomeViewKt$GainCard$1$2$1(1, dspFormat, DspFormat.class, "signedDB", "signedDB(D)Ljava/lang/String;", 0, 29);
                        composerImpl.updateRememberedValue(rememberedValue2);
                    }
                    composerImpl.end(false);
                    Function1 function12 = (Function1) ((FunctionReferenceImpl) rememberedValue2);
                    composerImpl.startReplaceGroup(-253470058);
                    int i = intValue & 112;
                    boolean changedInstance2 = (i == 32) | composerImpl.changedInstance(appSettings);
                    Object rememberedValue3 = composerImpl.rememberedValue();
                    if (changedInstance2 || rememberedValue3 == obj8) {
                        rememberedValue3 = new DSPHomeViewKt$$ExternalSyntheticLambda2(16, appSettings, booleanValue);
                        composerImpl.updateRememberedValue(rememberedValue3);
                    }
                    composerImpl.end(false);
                    int i2 = ((intValue << 15) & 3670016) | 6;
                    ComponentsKt.LabeledSlider("Bass", doubleValue, function1, closedDoubleRange, null, 0.0d, booleanValue, function12, (Function0) rememberedValue3, composerImpl, i2, 48);
                    double doubleValue2 = ((Number) appSettings.bassFrequency$delegate.getValue(kPropertyArr[32])).doubleValue();
                    composerImpl.startReplaceGroup(-253466833);
                    boolean changedInstance3 = composerImpl.changedInstance(appSettings);
                    Object rememberedValue4 = composerImpl.rememberedValue();
                    if (changedInstance3 || rememberedValue4 == obj8) {
                        rememberedValue4 = new EqualizerViewKt$$ExternalSyntheticLambda10(appSettings, 12);
                        composerImpl.updateRememberedValue(rememberedValue4);
                    }
                    Function1 function13 = (Function1) rememberedValue4;
                    composerImpl.end(false);
                    ClosedDoubleRange closedDoubleRange2 = new ClosedDoubleRange(40.0d, 400.0d);
                    composerImpl.startReplaceGroup(-253463776);
                    Object rememberedValue5 = composerImpl.rememberedValue();
                    if (rememberedValue5 == obj8) {
                        rememberedValue5 = new JobKt__JobKt$invokeOnCompletion$1(1, dspFormat, DspFormat.class, "hertz", "hertz(D)Ljava/lang/String;", 0, 1);
                        composerImpl.updateRememberedValue(rememberedValue5);
                    }
                    composerImpl.end(false);
                    Function1 function14 = (Function1) ((FunctionReferenceImpl) rememberedValue5);
                    composerImpl.startReplaceGroup(-253462145);
                    boolean changedInstance4 = (i == 32) | composerImpl.changedInstance(appSettings);
                    Object rememberedValue6 = composerImpl.rememberedValue();
                    if (changedInstance4 || rememberedValue6 == obj8) {
                        rememberedValue6 = new DSPHomeViewKt$$ExternalSyntheticLambda2(17, appSettings, booleanValue);
                        composerImpl.updateRememberedValue(rememberedValue6);
                    }
                    composerImpl.end(false);
                    ComponentsKt.LabeledSlider("Bass Corner", doubleValue2, function13, closedDoubleRange2, null, 0.0d, booleanValue, function14, (Function0) rememberedValue6, composerImpl, i2, 48);
                    double doubleValue3 = ((Number) appSettings.trebleDB$delegate.getValue(kPropertyArr[31])).doubleValue();
                    composerImpl.startReplaceGroup(-253458966);
                    boolean changedInstance5 = composerImpl.changedInstance(appSettings);
                    Object rememberedValue7 = composerImpl.rememberedValue();
                    if (changedInstance5 || rememberedValue7 == obj8) {
                        rememberedValue7 = new EqualizerViewKt$$ExternalSyntheticLambda10(appSettings, 13);
                        composerImpl.updateRememberedValue(rememberedValue7);
                    }
                    Function1 function15 = (Function1) rememberedValue7;
                    composerImpl.end(false);
                    ClosedDoubleRange closedDoubleRange3 = new ClosedDoubleRange(-18.0d, 18.0d);
                    composerImpl.startReplaceGroup(-253456061);
                    Object rememberedValue8 = composerImpl.rememberedValue();
                    if (rememberedValue8 == obj8) {
                        rememberedValue8 = new JobKt__JobKt$invokeOnCompletion$1(1, dspFormat, DspFormat.class, "signedDB", "signedDB(D)Ljava/lang/String;", 0, 2);
                        composerImpl.updateRememberedValue(rememberedValue8);
                    }
                    composerImpl.end(false);
                    Function1 function16 = (Function1) ((FunctionReferenceImpl) rememberedValue8);
                    composerImpl.startReplaceGroup(-253454344);
                    boolean changedInstance6 = (i == 32) | composerImpl.changedInstance(appSettings);
                    Object rememberedValue9 = composerImpl.rememberedValue();
                    if (changedInstance6 || rememberedValue9 == obj8) {
                        rememberedValue9 = new DSPHomeViewKt$$ExternalSyntheticLambda2(18, appSettings, booleanValue);
                        composerImpl.updateRememberedValue(rememberedValue9);
                    }
                    composerImpl.end(false);
                    ComponentsKt.LabeledSlider("Treble", doubleValue3, function15, closedDoubleRange3, null, 0.0d, booleanValue, function16, (Function0) rememberedValue9, composerImpl, i2, 48);
                    double doubleValue4 = ((Number) appSettings.trebleFrequency$delegate.getValue(kPropertyArr[33])).doubleValue();
                    composerImpl.startReplaceGroup(-253450927);
                    boolean changedInstance7 = composerImpl.changedInstance(appSettings);
                    Object rememberedValue10 = composerImpl.rememberedValue();
                    if (!changedInstance7) {
                        obj5 = obj8;
                        break;
                    } else {
                        obj5 = obj8;
                    }
                    rememberedValue10 = new EqualizerViewKt$$ExternalSyntheticLambda10(appSettings, 14);
                    composerImpl.updateRememberedValue(rememberedValue10);
                    Function1 function17 = (Function1) rememberedValue10;
                    composerImpl.end(false);
                    ClosedDoubleRange closedDoubleRange4 = new ClosedDoubleRange(2000.0d, 14000.0d);
                    composerImpl.startReplaceGroup(-253447676);
                    Object rememberedValue11 = composerImpl.rememberedValue();
                    if (rememberedValue11 == obj5) {
                        rememberedValue11 = new DSPHomeViewKt$GainCard$1$2$1(1, dspFormat, DspFormat.class, "kilohertz", "kilohertz(D)Ljava/lang/String;", 0, 28);
                        composerImpl.updateRememberedValue(rememberedValue11);
                    }
                    composerImpl.end(false);
                    Function1 function18 = (Function1) ((FunctionReferenceImpl) rememberedValue11);
                    composerImpl.startReplaceGroup(-253445918);
                    boolean changedInstance8 = (i == 32) | composerImpl.changedInstance(appSettings);
                    Object rememberedValue12 = composerImpl.rememberedValue();
                    if (changedInstance8 || rememberedValue12 == obj5) {
                        rememberedValue12 = new DSPHomeViewKt$$ExternalSyntheticLambda2(19, appSettings, booleanValue);
                        composerImpl.updateRememberedValue(rememberedValue12);
                    }
                    composerImpl.end(false);
                    ComponentsKt.LabeledSlider("Treble Corner", doubleValue4, function17, closedDoubleRange4, null, 0.0d, booleanValue, function18, (Function0) rememberedValue12, composerImpl, i2, 48);
                }
                break;
            case 1:
                ColumnScopeInstance ToggleCard2 = (ColumnScopeInstance) obj;
                boolean booleanValue2 = ((Boolean) obj2).booleanValue();
                ComposerImpl composerImpl2 = (ComposerImpl) obj3;
                int intValue2 = ((Number) obj4).intValue();
                Intrinsics.checkNotNullParameter(ToggleCard2, "$this$ToggleCard");
                if ((intValue2 & 48) == 0) {
                    intValue2 |= composerImpl2.changed(booleanValue2) ? 32 : 16;
                }
                if ((intValue2 & 145) == 144 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    AppSettings appSettings2 = this.$settings;
                    KProperty[] kPropertyArr2 = AppSettings.$$delegatedProperties;
                    double doubleValue5 = ((Number) appSettings2.limiterThresholdDB$delegate.getValue(kPropertyArr2[72])).doubleValue();
                    composerImpl2.startReplaceGroup(830218284);
                    boolean changedInstance9 = composerImpl2.changedInstance(appSettings2);
                    Object rememberedValue13 = composerImpl2.rememberedValue();
                    Object obj9 = Composer$Companion.Empty;
                    if (changedInstance9 || rememberedValue13 == obj9) {
                        rememberedValue13 = new EQRouteMemory$$ExternalSyntheticLambda0(appSettings2, 18);
                        composerImpl2.updateRememberedValue(rememberedValue13);
                    }
                    Function1 function19 = (Function1) rememberedValue13;
                    composerImpl2.end(false);
                    ClosedDoubleRange closedDoubleRange5 = new ClosedDoubleRange(-12.0d, 0.0d);
                    DspFormat dspFormat2 = DspFormat.INSTANCE;
                    composerImpl2.startReplaceGroup(830221463);
                    Object rememberedValue14 = composerImpl2.rememberedValue();
                    if (rememberedValue14 == obj9) {
                        rememberedValue14 = new DSPHomeViewKt$GainCard$1$2$1(1, dspFormat2, DspFormat.class, "dbfs", "dbfs(D)Ljava/lang/String;", 0, 13);
                        composerImpl2.updateRememberedValue(rememberedValue14);
                    }
                    composerImpl2.end(false);
                    Function1 function110 = (Function1) ((FunctionReferenceImpl) rememberedValue14);
                    composerImpl2.startReplaceGroup(830223067);
                    int i3 = intValue2 & 112;
                    boolean changedInstance10 = (i3 == 32) | composerImpl2.changedInstance(appSettings2);
                    Object rememberedValue15 = composerImpl2.rememberedValue();
                    if (changedInstance10 || rememberedValue15 == obj9) {
                        rememberedValue15 = new DSPHomeViewKt$$ExternalSyntheticLambda2(9, appSettings2, booleanValue2);
                        composerImpl2.updateRememberedValue(rememberedValue15);
                    }
                    composerImpl2.end(false);
                    int i4 = ((intValue2 << 15) & 3670016) | 6;
                    ComponentsKt.LabeledSlider("Ceiling", doubleValue5, function19, closedDoubleRange5, null, 0.0d, booleanValue2, function110, (Function0) rememberedValue15, composerImpl2, i4, 48);
                    double doubleValue6 = ((Number) appSettings2.limiterReleaseMS$delegate.getValue(kPropertyArr2[73])).doubleValue();
                    composerImpl2.startReplaceGroup(830226666);
                    boolean changedInstance11 = composerImpl2.changedInstance(appSettings2);
                    Object rememberedValue16 = composerImpl2.rememberedValue();
                    if (!changedInstance11) {
                        obj6 = obj9;
                        break;
                    } else {
                        obj6 = obj9;
                    }
                    rememberedValue16 = new EQRouteMemory$$ExternalSyntheticLambda0(appSettings2, 19);
                    composerImpl2.updateRememberedValue(rememberedValue16);
                    Function1 function111 = (Function1) rememberedValue16;
                    composerImpl2.end(false);
                    ClosedDoubleRange closedDoubleRange6 = new ClosedDoubleRange(10.0d, 600.0d);
                    composerImpl2.startReplaceGroup(830229823);
                    Object rememberedValue17 = composerImpl2.rememberedValue();
                    if (rememberedValue17 == obj6) {
                        rememberedValue17 = new DSPHomeViewKt$GainCard$1$2$1(1, dspFormat2, DspFormat.class, "milliseconds", "milliseconds(D)Ljava/lang/String;", 0, 14);
                        composerImpl2.updateRememberedValue(rememberedValue17);
                    }
                    composerImpl2.end(false);
                    Function1 function112 = (Function1) ((FunctionReferenceImpl) rememberedValue17);
                    composerImpl2.startReplaceGroup(830231674);
                    boolean changedInstance12 = (i3 == 32) | composerImpl2.changedInstance(appSettings2);
                    Object rememberedValue18 = composerImpl2.rememberedValue();
                    if (changedInstance12 || rememberedValue18 == obj6) {
                        rememberedValue18 = new DSPHomeViewKt$$ExternalSyntheticLambda2(10, appSettings2, booleanValue2);
                        composerImpl2.updateRememberedValue(rememberedValue18);
                    }
                    composerImpl2.end(false);
                    ComponentsKt.LabeledSlider("Release", doubleValue6, function111, closedDoubleRange6, null, 0.0d, booleanValue2, function112, (Function0) rememberedValue18, composerImpl2, i4, 48);
                    DspEntryKt.DspNote("Catches the peaks that heavy EQ or a positive pre-amp would otherwise clip. Leave this on.", null, null, composerImpl2, 6, 6);
                }
                break;
            default:
                ColumnScopeInstance ToggleCard3 = (ColumnScopeInstance) obj;
                boolean booleanValue3 = ((Boolean) obj2).booleanValue();
                ComposerImpl composerImpl3 = (ComposerImpl) obj3;
                int intValue3 = ((Number) obj4).intValue();
                Intrinsics.checkNotNullParameter(ToggleCard3, "$this$ToggleCard");
                if ((intValue3 & 48) == 0) {
                    intValue3 |= composerImpl3.changed(booleanValue3) ? 32 : 16;
                }
                int i5 = intValue3;
                if ((i5 & 145) == 144 && composerImpl3.getSkipping()) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    DspEntryKt.DspNote("Models listening to speakers in a room: each channel reaches the far ear late and dulled, with early reflections around it. Built for headphones — on the phone's own speaker there is nothing to place.", null, null, composerImpl3, 6, 6);
                    AppSettings appSettings3 = this.$settings;
                    DspEntryKt.m701AdaptiveGridW1UzQ48(104, null, 8, ThreadMap_jvmKt.rememberComposableLambda(2109828767, new DSPHomeViewKt$SpatialCard$2$1(0, appSettings3, booleanValue3), composerImpl3), composerImpl3, 3462);
                    KProperty[] kPropertyArr3 = AppSettings.$$delegatedProperties;
                    double doubleValue7 = ((Number) appSettings3.spatialAmount$delegate.getValue(kPropertyArr3[63])).doubleValue();
                    composerImpl3.startReplaceGroup(86615587);
                    boolean changedInstance13 = composerImpl3.changedInstance(appSettings3);
                    Object rememberedValue19 = composerImpl3.rememberedValue();
                    Object obj10 = Composer$Companion.Empty;
                    if (changedInstance13 || rememberedValue19 == obj10) {
                        rememberedValue19 = new EQRouteMemory$$ExternalSyntheticLambda0(appSettings3, 29);
                        composerImpl3.updateRememberedValue(rememberedValue19);
                    }
                    Function1 function113 = (Function1) rememberedValue19;
                    composerImpl3.end(false);
                    ClosedDoubleRange closedDoubleRange7 = new ClosedDoubleRange(0.0d, 100.0d);
                    DspFormat dspFormat3 = DspFormat.INSTANCE;
                    composerImpl3.startReplaceGroup(86618614);
                    Object rememberedValue20 = composerImpl3.rememberedValue();
                    if (rememberedValue20 == obj10) {
                        rememberedValue20 = new DSPHomeViewKt$GainCard$1$2$1(1, dspFormat3, DspFormat.class, "percent", "percent(D)Ljava/lang/String;", 0, 21);
                        composerImpl3.updateRememberedValue(rememberedValue20);
                    }
                    composerImpl3.end(false);
                    Function1 function114 = (Function1) ((FunctionReferenceImpl) rememberedValue20);
                    composerImpl3.startReplaceGroup(86620306);
                    int i6 = i5 & 112;
                    boolean changedInstance14 = (i6 == 32) | composerImpl3.changedInstance(appSettings3);
                    Object rememberedValue21 = composerImpl3.rememberedValue();
                    if (changedInstance14 || rememberedValue21 == obj10) {
                        rememberedValue21 = new DSPHomeViewKt$$ExternalSyntheticLambda2(11, appSettings3, booleanValue3);
                        composerImpl3.updateRememberedValue(rememberedValue21);
                    }
                    composerImpl3.end(false);
                    int i7 = ((i5 << 15) & 3670016) | 6;
                    ComponentsKt.LabeledSlider("Amount", doubleValue7, function113, closedDoubleRange7, null, 0.0d, booleanValue3, function114, (Function0) rememberedValue21, composerImpl3, i7, 48);
                    double doubleValue8 = ((Number) appSettings3.spatialWidth$delegate.getValue(kPropertyArr3[64])).doubleValue();
                    composerImpl3.startReplaceGroup(86623554);
                    boolean changedInstance15 = composerImpl3.changedInstance(appSettings3);
                    Object rememberedValue22 = composerImpl3.rememberedValue();
                    if (changedInstance15 || rememberedValue22 == obj10) {
                        rememberedValue22 = new EqualizerViewKt$$ExternalSyntheticLambda10(appSettings3, 1);
                        composerImpl3.updateRememberedValue(rememberedValue22);
                    }
                    Function1 function115 = (Function1) rememberedValue22;
                    composerImpl3.end(false);
                    ClosedDoubleRange closedDoubleRange8 = new ClosedDoubleRange(0.0d, 2.0d);
                    composerImpl3.startReplaceGroup(86626491);
                    Object rememberedValue23 = composerImpl3.rememberedValue();
                    if (rememberedValue23 == obj10) {
                        rememberedValue23 = new DSPHomeViewKt$GainCard$1$2$1(1, dspFormat3, DspFormat.class, "percentOfOne", "percentOfOne(D)Ljava/lang/String;", 0, 22);
                        composerImpl3.updateRememberedValue(rememberedValue23);
                    }
                    composerImpl3.end(false);
                    Function1 function116 = (Function1) ((FunctionReferenceImpl) rememberedValue23);
                    composerImpl3.startReplaceGroup(86628337);
                    boolean changedInstance16 = (i6 == 32) | composerImpl3.changedInstance(appSettings3);
                    Object rememberedValue24 = composerImpl3.rememberedValue();
                    if (changedInstance16 || rememberedValue24 == obj10) {
                        rememberedValue24 = new DSPHomeViewKt$$ExternalSyntheticLambda2(12, appSettings3, booleanValue3);
                        composerImpl3.updateRememberedValue(rememberedValue24);
                    }
                    composerImpl3.end(false);
                    ComponentsKt.LabeledSlider("Width", doubleValue8, function115, closedDoubleRange8, null, 0.0d, booleanValue3, function116, (Function0) rememberedValue24, composerImpl3, i7, 48);
                    double doubleValue9 = ((Number) appSettings3.spatialCrossfeed$delegate.getValue(kPropertyArr3[65])).doubleValue();
                    composerImpl3.startReplaceGroup(86631814);
                    boolean changedInstance17 = composerImpl3.changedInstance(appSettings3);
                    Object rememberedValue25 = composerImpl3.rememberedValue();
                    if (changedInstance17 || rememberedValue25 == obj10) {
                        rememberedValue25 = new EqualizerViewKt$$ExternalSyntheticLambda10(appSettings3, 2);
                        composerImpl3.updateRememberedValue(rememberedValue25);
                    }
                    Function1 function117 = (Function1) rememberedValue25;
                    composerImpl3.end(false);
                    ClosedDoubleRange closedDoubleRange9 = new ClosedDoubleRange(0.0d, 100.0d);
                    composerImpl3.startReplaceGroup(86634934);
                    Object rememberedValue26 = composerImpl3.rememberedValue();
                    if (rememberedValue26 == obj10) {
                        rememberedValue26 = new DSPHomeViewKt$GainCard$1$2$1(1, dspFormat3, DspFormat.class, "percent", "percent(D)Ljava/lang/String;", 0, 23);
                        composerImpl3.updateRememberedValue(rememberedValue26);
                    }
                    composerImpl3.end(false);
                    Function1 function118 = (Function1) ((FunctionReferenceImpl) rememberedValue26);
                    composerImpl3.startReplaceGroup(86636629);
                    boolean changedInstance18 = (i6 == 32) | composerImpl3.changedInstance(appSettings3);
                    Object rememberedValue27 = composerImpl3.rememberedValue();
                    if (changedInstance18 || rememberedValue27 == obj10) {
                        rememberedValue27 = new DSPHomeViewKt$$ExternalSyntheticLambda2(13, appSettings3, booleanValue3);
                        composerImpl3.updateRememberedValue(rememberedValue27);
                    }
                    composerImpl3.end(false);
                    ComponentsKt.LabeledSlider("Crossfeed", doubleValue9, function117, closedDoubleRange9, null, 0.0d, booleanValue3, function118, (Function0) rememberedValue27, composerImpl3, i7, 48);
                    double doubleValue10 = ((Number) appSettings3.spatialDepth$delegate.getValue(kPropertyArr3[66])).doubleValue();
                    composerImpl3.startReplaceGroup(86640130);
                    boolean changedInstance19 = composerImpl3.changedInstance(appSettings3);
                    Object rememberedValue28 = composerImpl3.rememberedValue();
                    if (changedInstance19 || rememberedValue28 == obj10) {
                        rememberedValue28 = new EqualizerViewKt$$ExternalSyntheticLambda10(appSettings3, 3);
                        composerImpl3.updateRememberedValue(rememberedValue28);
                    }
                    Function1 function119 = (Function1) rememberedValue28;
                    composerImpl3.end(false);
                    ClosedDoubleRange closedDoubleRange10 = new ClosedDoubleRange(0.0d, 100.0d);
                    composerImpl3.startReplaceGroup(86643126);
                    Object rememberedValue29 = composerImpl3.rememberedValue();
                    if (rememberedValue29 == obj10) {
                        rememberedValue29 = new DSPHomeViewKt$GainCard$1$2$1(1, dspFormat3, DspFormat.class, "percent", "percent(D)Ljava/lang/String;", 0, 19);
                        composerImpl3.updateRememberedValue(rememberedValue29);
                    }
                    composerImpl3.end(false);
                    Function1 function120 = (Function1) ((FunctionReferenceImpl) rememberedValue29);
                    composerImpl3.startReplaceGroup(86644817);
                    boolean changedInstance20 = (i6 == 32) | composerImpl3.changedInstance(appSettings3);
                    Object rememberedValue30 = composerImpl3.rememberedValue();
                    if (changedInstance20 || rememberedValue30 == obj10) {
                        rememberedValue30 = new DSPHomeViewKt$$ExternalSyntheticLambda2(14, appSettings3, booleanValue3);
                        composerImpl3.updateRememberedValue(rememberedValue30);
                    }
                    composerImpl3.end(false);
                    ComponentsKt.LabeledSlider("Room Depth", doubleValue10, function119, closedDoubleRange10, null, 0.0d, booleanValue3, function120, (Function0) rememberedValue30, composerImpl3, i7, 48);
                    double doubleValue11 = ((Number) appSettings3.spatialElevation$delegate.getValue(kPropertyArr3[67])).doubleValue();
                    composerImpl3.startReplaceGroup(86648198);
                    boolean changedInstance21 = composerImpl3.changedInstance(appSettings3);
                    Object rememberedValue31 = composerImpl3.rememberedValue();
                    if (!changedInstance21) {
                        obj7 = obj10;
                        break;
                    } else {
                        obj7 = obj10;
                    }
                    rememberedValue31 = new EqualizerViewKt$$ExternalSyntheticLambda10(appSettings3, 4);
                    composerImpl3.updateRememberedValue(rememberedValue31);
                    Function1 function121 = (Function1) rememberedValue31;
                    composerImpl3.end(false);
                    ClosedDoubleRange closedDoubleRange11 = new ClosedDoubleRange(0.0d, 100.0d);
                    composerImpl3.startReplaceGroup(86651318);
                    Object rememberedValue32 = composerImpl3.rememberedValue();
                    if (rememberedValue32 == obj7) {
                        rememberedValue32 = new DSPHomeViewKt$GainCard$1$2$1(1, dspFormat3, DspFormat.class, "percent", "percent(D)Ljava/lang/String;", 0, 20);
                        composerImpl3.updateRememberedValue(rememberedValue32);
                    }
                    composerImpl3.end(false);
                    Function1 function122 = (Function1) ((FunctionReferenceImpl) rememberedValue32);
                    composerImpl3.startReplaceGroup(86653013);
                    boolean changedInstance22 = (i6 == 32) | composerImpl3.changedInstance(appSettings3);
                    Object rememberedValue33 = composerImpl3.rememberedValue();
                    if (changedInstance22 || rememberedValue33 == obj7) {
                        rememberedValue33 = new DSPHomeViewKt$$ExternalSyntheticLambda2(15, appSettings3, booleanValue3);
                        composerImpl3.updateRememberedValue(rememberedValue33);
                    }
                    composerImpl3.end(false);
                    ComponentsKt.LabeledSlider("Height", doubleValue11, function121, closedDoubleRange11, null, 0.0d, booleanValue3, function122, (Function0) rememberedValue33, composerImpl3, i7, 48);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
