package com.sonora.player.ui.common;

import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderDefaults;
import androidx.compose.material3.SliderState;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Modifier;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.ui.dsp.DSPHomeViewKt$$ExternalSyntheticLambda2;
import com.sonora.player.ui.dsp.DspEntryKt;
import com.sonora.player.ui.dsp.DspFormat;
import com.sonora.player.ui.dsp.EqualizerViewKt$$ExternalSyntheticLambda10;
import com.sonora.player.ui.dsp.StudioReverbViewKt;
import com.sonora.player.ui.player.QueueViewKt$$ExternalSyntheticLambda11;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedDoubleRange;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.JobKt__JobKt$invokeOnCompletion$1;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class ControlsKt$ThemedSlider$1$4 implements Function3 {
    public final /* synthetic */ Object $colors;
    public final /* synthetic */ boolean $enabled;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ControlsKt$ThemedSlider$1$4(int i, AppSettings appSettings, boolean z) {
        this.$r8$classId = i;
        this.$colors = appSettings;
        this.$enabled = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:180:0x0a17, code lost:
    
        if (r5 == r2) goto L191;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0241, code lost:
    
        if (r5 == r2) goto L49;
     */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object obj4;
        Object obj5;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                SliderState state = (SliderState) obj;
                ComposerImpl composerImpl = (ComposerImpl) obj2;
                int intValue = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(state, "state");
                if ((intValue & 6) == 0) {
                    intValue |= (intValue & 8) == 0 ? composerImpl.changed(state) : composerImpl.changedInstance(state) ? 4 : 2;
                }
                if ((intValue & 19) == 18 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    float f = 0;
                    SliderDefaults.INSTANCE.m225Track4EFweAY(state, SizeKt.m97height3ABfNKs(Modifier.Companion.$$INSTANCE, 4), this.$enabled, (SliderColors) this.$colors, null, null, f, f, composerImpl, 114843704 | (intValue & 14), 32);
                }
                break;
            case 1:
                ColumnScopeInstance StudioSection = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                int intValue2 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(StudioSection, "$this$StudioSection");
                if ((intValue2 & 17) == 16 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    AppSettings appSettings = (AppSettings) this.$colors;
                    KProperty[] kPropertyArr = AppSettings.$$delegatedProperties;
                    double doubleValue = ((Number) appSettings.studioDiffusion$delegate.getValue(kPropertyArr[55])).doubleValue();
                    composerImpl2.startReplaceGroup(1920054849);
                    boolean changedInstance = composerImpl2.changedInstance(appSettings);
                    Object rememberedValue = composerImpl2.rememberedValue();
                    Object obj6 = Composer$Companion.Empty;
                    if (changedInstance || rememberedValue == obj6) {
                        rememberedValue = new EqualizerViewKt$$ExternalSyntheticLambda10(appSettings, 19);
                        composerImpl2.updateRememberedValue(rememberedValue);
                    }
                    Function1 function1 = (Function1) rememberedValue;
                    composerImpl2.end(false);
                    ClosedDoubleRange closedDoubleRange = new ClosedDoubleRange(0.0d, 1.0d);
                    DspFormat dspFormat = DspFormat.INSTANCE;
                    composerImpl2.startReplaceGroup(1920058561);
                    Object rememberedValue2 = composerImpl2.rememberedValue();
                    if (rememberedValue2 == obj6) {
                        rememberedValue2 = new JobKt__JobKt$invokeOnCompletion$1(1, dspFormat, DspFormat.class, "percentOfOne", "percentOfOne(D)Ljava/lang/String;", 0, 6);
                        composerImpl2.updateRememberedValue(rememberedValue2);
                    }
                    composerImpl2.end(false);
                    Function1 function12 = (Function1) ((FunctionReferenceImpl) rememberedValue2);
                    composerImpl2.startReplaceGroup(1920060450);
                    boolean z = this.$enabled;
                    boolean changed = composerImpl2.changed(z) | composerImpl2.changedInstance(appSettings);
                    Object rememberedValue3 = composerImpl2.rememberedValue();
                    if (changed || rememberedValue3 == obj6) {
                        rememberedValue3 = new DSPHomeViewKt$$ExternalSyntheticLambda2(20, appSettings, z);
                        composerImpl2.updateRememberedValue(rememberedValue3);
                    }
                    composerImpl2.end(false);
                    ComponentsKt.LabeledSlider("Diffusion", doubleValue, function1, closedDoubleRange, null, 0.0d, this.$enabled, function12, (Function0) rememberedValue3, composerImpl2, 6, 48);
                    double doubleValue2 = ((Number) appSettings.studioModulation$delegate.getValue(kPropertyArr[56])).doubleValue();
                    composerImpl2.startReplaceGroup(1920065314);
                    boolean changedInstance2 = composerImpl2.changedInstance(appSettings);
                    Object rememberedValue4 = composerImpl2.rememberedValue();
                    if (changedInstance2 || rememberedValue4 == obj6) {
                        rememberedValue4 = new EqualizerViewKt$$ExternalSyntheticLambda10(appSettings, 20);
                        composerImpl2.updateRememberedValue(rememberedValue4);
                    }
                    Function1 function13 = (Function1) rememberedValue4;
                    composerImpl2.end(false);
                    ClosedDoubleRange closedDoubleRange2 = new ClosedDoubleRange(0.0d, 1.0d);
                    composerImpl2.startReplaceGroup(1920069057);
                    Object rememberedValue5 = composerImpl2.rememberedValue();
                    if (rememberedValue5 == obj6) {
                        rememberedValue5 = new JobKt__JobKt$invokeOnCompletion$1(1, dspFormat, DspFormat.class, "percentOfOne", "percentOfOne(D)Ljava/lang/String;", 0, 7);
                        composerImpl2.updateRememberedValue(rememberedValue5);
                    }
                    composerImpl2.end(false);
                    Function1 function14 = (Function1) ((FunctionReferenceImpl) rememberedValue5);
                    composerImpl2.startReplaceGroup(1920070948);
                    boolean changed2 = composerImpl2.changed(z) | composerImpl2.changedInstance(appSettings);
                    Object rememberedValue6 = composerImpl2.rememberedValue();
                    if (changed2 || rememberedValue6 == obj6) {
                        rememberedValue6 = new DSPHomeViewKt$$ExternalSyntheticLambda2(21, appSettings, z);
                        composerImpl2.updateRememberedValue(rememberedValue6);
                    }
                    composerImpl2.end(false);
                    ComponentsKt.LabeledSlider("Modulation", doubleValue2, function13, closedDoubleRange2, null, 0.0d, this.$enabled, function14, (Function0) rememberedValue6, composerImpl2, 6, 48);
                    double studioEarly = appSettings.getStudioEarly();
                    composerImpl2.startReplaceGroup(1920075933);
                    boolean changedInstance3 = composerImpl2.changedInstance(appSettings);
                    Object rememberedValue7 = composerImpl2.rememberedValue();
                    if (changedInstance3 || rememberedValue7 == obj6) {
                        rememberedValue7 = new EqualizerViewKt$$ExternalSyntheticLambda10(appSettings, 21);
                        composerImpl2.updateRememberedValue(rememberedValue7);
                    }
                    Function1 function15 = (Function1) rememberedValue7;
                    composerImpl2.end(false);
                    ClosedDoubleRange closedDoubleRange3 = new ClosedDoubleRange(0.0d, 1.0d);
                    composerImpl2.startReplaceGroup(1920079521);
                    Object rememberedValue8 = composerImpl2.rememberedValue();
                    if (rememberedValue8 == obj6) {
                        rememberedValue8 = new JobKt__JobKt$invokeOnCompletion$1(1, dspFormat, DspFormat.class, "percentOfOne", "percentOfOne(D)Ljava/lang/String;", 0, 8);
                        composerImpl2.updateRememberedValue(rememberedValue8);
                    }
                    composerImpl2.end(false);
                    Function1 function16 = (Function1) ((FunctionReferenceImpl) rememberedValue8);
                    composerImpl2.startReplaceGroup(1920081402);
                    boolean changed3 = composerImpl2.changed(z) | composerImpl2.changedInstance(appSettings);
                    Object rememberedValue9 = composerImpl2.rememberedValue();
                    if (changed3 || rememberedValue9 == obj6) {
                        rememberedValue9 = new DSPHomeViewKt$$ExternalSyntheticLambda2(22, appSettings, z);
                        composerImpl2.updateRememberedValue(rememberedValue9);
                    }
                    composerImpl2.end(false);
                    ComponentsKt.LabeledSlider("Early reflections", studioEarly, function15, closedDoubleRange3, null, 0.0d, this.$enabled, function16, (Function0) rememberedValue9, composerImpl2, 6, 48);
                    double doubleValue3 = ((Number) appSettings.studioWidth$delegate.getValue(kPropertyArr[58])).doubleValue();
                    composerImpl2.startReplaceGroup(1920085693);
                    boolean changedInstance4 = composerImpl2.changedInstance(appSettings);
                    Object rememberedValue10 = composerImpl2.rememberedValue();
                    if (!changedInstance4) {
                        obj4 = obj6;
                        break;
                    } else {
                        obj4 = obj6;
                    }
                    rememberedValue10 = new EqualizerViewKt$$ExternalSyntheticLambda10(appSettings, 22);
                    composerImpl2.updateRememberedValue(rememberedValue10);
                    Function1 function17 = (Function1) rememberedValue10;
                    composerImpl2.end(false);
                    ClosedDoubleRange closedDoubleRange4 = new ClosedDoubleRange(0.0d, 1.0d);
                    composerImpl2.startReplaceGroup(1920089281);
                    Object rememberedValue11 = composerImpl2.rememberedValue();
                    if (rememberedValue11 == obj4) {
                        rememberedValue11 = new JobKt__JobKt$invokeOnCompletion$1(1, dspFormat, DspFormat.class, "percentOfOne", "percentOfOne(D)Ljava/lang/String;", 0, 5);
                        composerImpl2.updateRememberedValue(rememberedValue11);
                    }
                    composerImpl2.end(false);
                    Function1 function18 = (Function1) ((FunctionReferenceImpl) rememberedValue11);
                    composerImpl2.startReplaceGroup(1920091162);
                    boolean changed4 = composerImpl2.changed(z) | composerImpl2.changedInstance(appSettings);
                    Object rememberedValue12 = composerImpl2.rememberedValue();
                    if (changed4 || rememberedValue12 == obj4) {
                        rememberedValue12 = new DSPHomeViewKt$$ExternalSyntheticLambda2(23, appSettings, z);
                        composerImpl2.updateRememberedValue(rememberedValue12);
                    }
                    composerImpl2.end(false);
                    ComponentsKt.LabeledSlider("Width", doubleValue3, function17, closedDoubleRange4, null, 0.0d, this.$enabled, function18, (Function0) rememberedValue12, composerImpl2, 6, 48);
                }
                break;
            case 2:
                ColumnScopeInstance StudioSection2 = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl3 = (ComposerImpl) obj2;
                int intValue3 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(StudioSection2, "$this$StudioSection");
                if ((intValue3 & 17) == 16 && composerImpl3.getSkipping()) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    final AppSettings appSettings2 = (AppSettings) this.$colors;
                    double reverbClarity = appSettings2.getReverbClarity();
                    composerImpl3.startReplaceGroup(1685696332);
                    boolean changedInstance5 = composerImpl3.changedInstance(appSettings2);
                    Object rememberedValue13 = composerImpl3.rememberedValue();
                    Object obj7 = Composer$Companion.Empty;
                    if (changedInstance5 || rememberedValue13 == obj7) {
                        rememberedValue13 = new EqualizerViewKt$$ExternalSyntheticLambda10(appSettings2, 23);
                        composerImpl3.updateRememberedValue(rememberedValue13);
                    }
                    Function1 function19 = (Function1) rememberedValue13;
                    composerImpl3.end(false);
                    ClosedDoubleRange closedDoubleRange5 = new ClosedDoubleRange(0.0d, 1.0d);
                    DspFormat dspFormat2 = DspFormat.INSTANCE;
                    composerImpl3.startReplaceGroup(1685699300);
                    Object rememberedValue14 = composerImpl3.rememberedValue();
                    if (rememberedValue14 == obj7) {
                        rememberedValue14 = new JobKt__JobKt$invokeOnCompletion$1(1, dspFormat2, DspFormat.class, "percentOfOne", "percentOfOne(D)Ljava/lang/String;", 0, 12);
                        composerImpl3.updateRememberedValue(rememberedValue14);
                    }
                    composerImpl3.end(false);
                    Function1 function110 = (Function1) ((FunctionReferenceImpl) rememberedValue14);
                    composerImpl3.startReplaceGroup(1685701146);
                    final boolean z2 = this.$enabled;
                    boolean changed5 = composerImpl3.changed(z2) | composerImpl3.changedInstance(appSettings2);
                    Object rememberedValue15 = composerImpl3.rememberedValue();
                    if (changed5 || rememberedValue15 == obj7) {
                        rememberedValue15 = new DSPHomeViewKt$$ExternalSyntheticLambda2(28, appSettings2, z2);
                        composerImpl3.updateRememberedValue(rememberedValue15);
                    }
                    composerImpl3.end(false);
                    ComponentsKt.LabeledSlider("Clarity", reverbClarity, function19, closedDoubleRange5, null, 0.0d, this.$enabled, function110, (Function0) rememberedValue15, composerImpl3, 6, 48);
                    DspEntryKt.DspNote("Keeps instruments and voices clear while the room stays big.", null, null, composerImpl3, 6, 6);
                    double reverbBassDistance = appSettings2.getReverbBassDistance();
                    composerImpl3.startReplaceGroup(1685705937);
                    boolean changedInstance6 = composerImpl3.changedInstance(appSettings2);
                    Object rememberedValue16 = composerImpl3.rememberedValue();
                    if (changedInstance6 || rememberedValue16 == obj7) {
                        rememberedValue16 = new EqualizerViewKt$$ExternalSyntheticLambda10(appSettings2, 28);
                        composerImpl3.updateRememberedValue(rememberedValue16);
                    }
                    Function1 function111 = (Function1) rememberedValue16;
                    composerImpl3.end(false);
                    ClosedDoubleRange closedDoubleRange6 = new ClosedDoubleRange(0.0d, 1.0d);
                    composerImpl3.startReplaceGroup(1685709060);
                    Object rememberedValue17 = composerImpl3.rememberedValue();
                    if (rememberedValue17 == obj7) {
                        rememberedValue17 = new JobKt__JobKt$invokeOnCompletion$1(1, dspFormat2, DspFormat.class, "percentOfOne", "percentOfOne(D)Ljava/lang/String;", 0, 14);
                        composerImpl3.updateRememberedValue(rememberedValue17);
                    }
                    composerImpl3.end(false);
                    Function1 function112 = (Function1) ((FunctionReferenceImpl) rememberedValue17);
                    composerImpl3.startReplaceGroup(1685710911);
                    boolean changed6 = composerImpl3.changed(z2) | composerImpl3.changedInstance(appSettings2);
                    Object rememberedValue18 = composerImpl3.rememberedValue();
                    if (changed6 || rememberedValue18 == obj7) {
                        rememberedValue18 = new DSPHomeViewKt$$ExternalSyntheticLambda2(29, appSettings2, z2);
                        composerImpl3.updateRememberedValue(rememberedValue18);
                    }
                    composerImpl3.end(false);
                    ComponentsKt.LabeledSlider("Bass Distance", reverbBassDistance, function111, closedDoubleRange6, null, 0.0d, this.$enabled, function112, (Function0) rememberedValue18, composerImpl3, 6, 48);
                    DspEntryKt.DspNote("How far away the bass feels in big rooms.", null, null, composerImpl3, 6, 6);
                    KProperty[] kPropertyArr2 = AppSettings.$$delegatedProperties;
                    double doubleValue4 = ((Number) appSettings2.studioPresence$delegate.getValue(kPropertyArr2[61])).doubleValue();
                    composerImpl3.startReplaceGroup(1685716771);
                    boolean changedInstance7 = composerImpl3.changedInstance(appSettings2);
                    Object rememberedValue19 = composerImpl3.rememberedValue();
                    if (changedInstance7 || rememberedValue19 == obj7) {
                        rememberedValue19 = new EqualizerViewKt$$ExternalSyntheticLambda10(appSettings2, 29);
                        composerImpl3.updateRememberedValue(rememberedValue19);
                    }
                    Function1 function113 = (Function1) rememberedValue19;
                    composerImpl3.end(false);
                    ClosedDoubleRange closedDoubleRange7 = new ClosedDoubleRange(0.0d, 1.0d);
                    composerImpl3.startReplaceGroup(1685720448);
                    Object rememberedValue20 = composerImpl3.rememberedValue();
                    if (rememberedValue20 == obj7) {
                        rememberedValue20 = new JobKt__JobKt$invokeOnCompletion$1(1, dspFormat2, DspFormat.class, "presence", "presence(D)Ljava/lang/String;", 0, 15);
                        composerImpl3.updateRememberedValue(rememberedValue20);
                    }
                    composerImpl3.end(false);
                    Function1 function114 = (Function1) ((FunctionReferenceImpl) rememberedValue20);
                    composerImpl3.startReplaceGroup(1685722211);
                    boolean changed7 = composerImpl3.changed(z2) | composerImpl3.changedInstance(appSettings2);
                    Object rememberedValue21 = composerImpl3.rememberedValue();
                    if (changed7 || rememberedValue21 == obj7) {
                        final int i = 1;
                        rememberedValue21 = new Function0() { // from class: com.sonora.player.ui.dsp.StudioReverbViewKt$ToneSection$1$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                switch (i) {
                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                        if (z2) {
                                            double d = StudioReverbViewKt.defaults.bassDecay;
                                            AppSettings appSettings3 = appSettings2;
                                            appSettings3.studioBassDecay$delegate.setValue(AppSettings.$$delegatedProperties[51], Double.valueOf(d));
                                            StudioReverbViewKt.access$markCustom(appSettings3);
                                        }
                                        break;
                                    case 1:
                                        if (z2) {
                                            double presence = StudioReverbViewKt.defaults.getPresence();
                                            AppSettings appSettings4 = appSettings2;
                                            appSettings4.studioPresence$delegate.setValue(AppSettings.$$delegatedProperties[61], Double.valueOf(presence));
                                            StudioReverbViewKt.access$markCustom(appSettings4);
                                        }
                                        break;
                                    case 2:
                                        if (z2) {
                                            double d2 = StudioReverbViewKt.defaults.trebleDecay;
                                            AppSettings appSettings5 = appSettings2;
                                            appSettings5.studioTrebleDecay$delegate.setValue(AppSettings.$$delegatedProperties[52], Double.valueOf(d2));
                                            StudioReverbViewKt.access$markCustom(appSettings5);
                                        }
                                        break;
                                    case 3:
                                        if (z2) {
                                            double d3 = StudioReverbViewKt.defaults.lowCut;
                                            AppSettings appSettings6 = appSettings2;
                                            appSettings6.studioLowCut$delegate.setValue(AppSettings.$$delegatedProperties[53], Double.valueOf(d3));
                                            StudioReverbViewKt.access$markCustom(appSettings6);
                                        }
                                        break;
                                    default:
                                        if (z2) {
                                            double d4 = StudioReverbViewKt.defaults.highCut;
                                            AppSettings appSettings7 = appSettings2;
                                            appSettings7.studioHighCut$delegate.setValue(AppSettings.$$delegatedProperties[54], Double.valueOf(d4));
                                            StudioReverbViewKt.access$markCustom(appSettings7);
                                        }
                                        break;
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        composerImpl3.updateRememberedValue(rememberedValue21);
                    }
                    composerImpl3.end(false);
                    ComponentsKt.LabeledSlider("Singer in the room", doubleValue4, function113, closedDoubleRange7, null, 0.0d, this.$enabled, function114, (Function0) rememberedValue21, composerImpl3, 6, 48);
                    DspEntryKt.DspNote("Wraps the voice in the room's first reflections, so it sounds like it's being sung inside the space — without blurring the words.", null, null, composerImpl3, 6, 6);
                    double doubleValue5 = ((Number) appSettings2.studioMix$delegate.getValue(kPropertyArr2[47])).doubleValue();
                    composerImpl3.startReplaceGroup(1685731326);
                    boolean changedInstance8 = composerImpl3.changedInstance(appSettings2);
                    Object rememberedValue22 = composerImpl3.rememberedValue();
                    if (changedInstance8 || rememberedValue22 == obj7) {
                        rememberedValue22 = new EqualizerViewKt$$ExternalSyntheticLambda10(appSettings2, 24);
                        composerImpl3.updateRememberedValue(rememberedValue22);
                    }
                    Function1 function115 = (Function1) rememberedValue22;
                    composerImpl3.end(false);
                    ClosedDoubleRange closedDoubleRange8 = new ClosedDoubleRange(0.0d, 1.0d);
                    composerImpl3.startReplaceGroup(1685734852);
                    Object rememberedValue23 = composerImpl3.rememberedValue();
                    if (rememberedValue23 == obj7) {
                        rememberedValue23 = new JobKt__JobKt$invokeOnCompletion$1(1, dspFormat2, DspFormat.class, "percentOfOne", "percentOfOne(D)Ljava/lang/String;", 0, 9);
                        composerImpl3.updateRememberedValue(rememberedValue23);
                    }
                    composerImpl3.end(false);
                    Function1 function116 = (Function1) ((FunctionReferenceImpl) rememberedValue23);
                    composerImpl3.startReplaceGroup(1685736729);
                    boolean changed8 = composerImpl3.changed(z2) | composerImpl3.changedInstance(appSettings2);
                    Object rememberedValue24 = composerImpl3.rememberedValue();
                    if (changed8 || rememberedValue24 == obj7) {
                        rememberedValue24 = new DSPHomeViewKt$$ExternalSyntheticLambda2(24, appSettings2, z2);
                        composerImpl3.updateRememberedValue(rememberedValue24);
                    }
                    composerImpl3.end(false);
                    ComponentsKt.LabeledSlider("Mix", doubleValue5, function115, closedDoubleRange8, null, 0.0d, this.$enabled, function116, (Function0) rememberedValue24, composerImpl3, 6, 48);
                    double studioDecay = appSettings2.getStudioDecay();
                    composerImpl3.startReplaceGroup(1685740768);
                    boolean changedInstance9 = composerImpl3.changedInstance(appSettings2);
                    Object rememberedValue25 = composerImpl3.rememberedValue();
                    if (changedInstance9 || rememberedValue25 == obj7) {
                        rememberedValue25 = new EqualizerViewKt$$ExternalSyntheticLambda10(appSettings2, 25);
                        composerImpl3.updateRememberedValue(rememberedValue25);
                    }
                    Function1 function117 = (Function1) rememberedValue25;
                    Object m = ErrorCode$EnumUnboxingLocalUtility.m(1685744255, composerImpl3, false);
                    if (m == obj7) {
                        m = new JobKt__JobKt$invokeOnCompletion$1(1, dspFormat2, DspFormat.class, "seconds", "seconds(D)Ljava/lang/String;", 0, 10);
                        composerImpl3.updateRememberedValue(m);
                    }
                    composerImpl3.end(false);
                    Function1 function118 = (Function1) ((FunctionReferenceImpl) m);
                    composerImpl3.startReplaceGroup(1685745853);
                    boolean changed9 = composerImpl3.changed(z2) | composerImpl3.changedInstance(appSettings2);
                    Object rememberedValue26 = composerImpl3.rememberedValue();
                    if (changed9 || rememberedValue26 == obj7) {
                        rememberedValue26 = new DSPHomeViewKt$$ExternalSyntheticLambda2(25, appSettings2, z2);
                        composerImpl3.updateRememberedValue(rememberedValue26);
                    }
                    composerImpl3.end(false);
                    StudioReverbViewKt.LogSlider("Decay", studioDecay, function117, 0.2d, 20.0d, this.$enabled, function118, (Function0) rememberedValue26, composerImpl3, 27654);
                    double doubleValue6 = ((Number) appSettings2.studioSize$delegate.getValue(kPropertyArr2[49])).doubleValue();
                    composerImpl3.startReplaceGroup(1685750079);
                    boolean changedInstance10 = composerImpl3.changedInstance(appSettings2);
                    Object rememberedValue27 = composerImpl3.rememberedValue();
                    if (changedInstance10 || rememberedValue27 == obj7) {
                        rememberedValue27 = new EqualizerViewKt$$ExternalSyntheticLambda10(appSettings2, 26);
                        composerImpl3.updateRememberedValue(rememberedValue27);
                    }
                    Function1 function119 = (Function1) rememberedValue27;
                    composerImpl3.end(false);
                    ClosedDoubleRange closedDoubleRange9 = new ClosedDoubleRange(0.0d, 1.0d);
                    composerImpl3.startReplaceGroup(1685753636);
                    Object rememberedValue28 = composerImpl3.rememberedValue();
                    if (rememberedValue28 == obj7) {
                        rememberedValue28 = new JobKt__JobKt$invokeOnCompletion$1(1, dspFormat2, DspFormat.class, "percentOfOne", "percentOfOne(D)Ljava/lang/String;", 0, 11);
                        composerImpl3.updateRememberedValue(rememberedValue28);
                    }
                    composerImpl3.end(false);
                    Function1 function120 = (Function1) ((FunctionReferenceImpl) rememberedValue28);
                    composerImpl3.startReplaceGroup(1685755515);
                    boolean changed10 = composerImpl3.changed(z2) | composerImpl3.changedInstance(appSettings2);
                    Object rememberedValue29 = composerImpl3.rememberedValue();
                    if (changed10 || rememberedValue29 == obj7) {
                        rememberedValue29 = new DSPHomeViewKt$$ExternalSyntheticLambda2(26, appSettings2, z2);
                        composerImpl3.updateRememberedValue(rememberedValue29);
                    }
                    composerImpl3.end(false);
                    ComponentsKt.LabeledSlider("Size", doubleValue6, function119, closedDoubleRange9, null, 0.0d, this.$enabled, function120, (Function0) rememberedValue29, composerImpl3, 6, 48);
                    double studioPreDelayMS = appSettings2.getStudioPreDelayMS();
                    composerImpl3.startReplaceGroup(1685760037);
                    boolean changedInstance11 = composerImpl3.changedInstance(appSettings2);
                    Object rememberedValue30 = composerImpl3.rememberedValue();
                    if (changedInstance11 || rememberedValue30 == obj7) {
                        rememberedValue30 = new EqualizerViewKt$$ExternalSyntheticLambda10(appSettings2, 27);
                        composerImpl3.updateRememberedValue(rememberedValue30);
                    }
                    Function1 function121 = (Function1) rememberedValue30;
                    composerImpl3.end(false);
                    ClosedDoubleRange closedDoubleRange10 = new ClosedDoubleRange(0.0d, 250.0d);
                    composerImpl3.startReplaceGroup(1685763844);
                    Object rememberedValue31 = composerImpl3.rememberedValue();
                    if (rememberedValue31 == obj7) {
                        rememberedValue31 = new JobKt__JobKt$invokeOnCompletion$1(1, dspFormat2, DspFormat.class, "milliseconds", "milliseconds(D)Ljava/lang/String;", 0, 13);
                        composerImpl3.updateRememberedValue(rememberedValue31);
                    }
                    composerImpl3.end(false);
                    Function1 function122 = (Function1) ((FunctionReferenceImpl) rememberedValue31);
                    composerImpl3.startReplaceGroup(1685765735);
                    boolean changed11 = composerImpl3.changed(z2) | composerImpl3.changedInstance(appSettings2);
                    Object rememberedValue32 = composerImpl3.rememberedValue();
                    if (changed11 || rememberedValue32 == obj7) {
                        rememberedValue32 = new DSPHomeViewKt$$ExternalSyntheticLambda2(27, appSettings2, z2);
                        composerImpl3.updateRememberedValue(rememberedValue32);
                    }
                    composerImpl3.end(false);
                    ComponentsKt.LabeledSlider("Pre-delay", studioPreDelayMS, function121, closedDoubleRange10, null, 0.0d, this.$enabled, function122, (Function0) rememberedValue32, composerImpl3, 6, 48);
                }
                break;
            default:
                ColumnScopeInstance StudioSection3 = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl4 = (ComposerImpl) obj2;
                int intValue4 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(StudioSection3, "$this$StudioSection");
                if ((intValue4 & 17) == 16 && composerImpl4.getSkipping()) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    final AppSettings appSettings3 = (AppSettings) this.$colors;
                    double studioBassDecay = appSettings3.getStudioBassDecay();
                    composerImpl4.startReplaceGroup(-1048387494);
                    boolean changedInstance12 = composerImpl4.changedInstance(appSettings3);
                    Object rememberedValue33 = composerImpl4.rememberedValue();
                    Object obj8 = Composer$Companion.Empty;
                    if (changedInstance12 || rememberedValue33 == obj8) {
                        rememberedValue33 = new QueueViewKt$$ExternalSyntheticLambda11(appSettings3, 1);
                        composerImpl4.updateRememberedValue(rememberedValue33);
                    }
                    Function1 function123 = (Function1) rememberedValue33;
                    composerImpl4.end(false);
                    ClosedDoubleRange closedDoubleRange11 = new ClosedDoubleRange(0.5d, 2.0d);
                    DspFormat dspFormat3 = DspFormat.INSTANCE;
                    composerImpl4.startReplaceGroup(-1048383789);
                    Object rememberedValue34 = composerImpl4.rememberedValue();
                    if (rememberedValue34 == obj8) {
                        rememberedValue34 = new JobKt__JobKt$invokeOnCompletion$1(1, dspFormat3, DspFormat.class, "times", "times(D)Ljava/lang/String;", 0, 17);
                        composerImpl4.updateRememberedValue(rememberedValue34);
                    }
                    composerImpl4.end(false);
                    Function1 function124 = (Function1) ((FunctionReferenceImpl) rememberedValue34);
                    composerImpl4.startReplaceGroup(-1048382117);
                    final boolean z3 = this.$enabled;
                    boolean changed12 = composerImpl4.changed(z3) | composerImpl4.changedInstance(appSettings3);
                    Object rememberedValue35 = composerImpl4.rememberedValue();
                    if (changed12 || rememberedValue35 == obj8) {
                        final int i2 = 0;
                        rememberedValue35 = new Function0() { // from class: com.sonora.player.ui.dsp.StudioReverbViewKt$ToneSection$1$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                switch (i2) {
                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                        if (z3) {
                                            double d = StudioReverbViewKt.defaults.bassDecay;
                                            AppSettings appSettings32 = appSettings3;
                                            appSettings32.studioBassDecay$delegate.setValue(AppSettings.$$delegatedProperties[51], Double.valueOf(d));
                                            StudioReverbViewKt.access$markCustom(appSettings32);
                                        }
                                        break;
                                    case 1:
                                        if (z3) {
                                            double presence = StudioReverbViewKt.defaults.getPresence();
                                            AppSettings appSettings4 = appSettings3;
                                            appSettings4.studioPresence$delegate.setValue(AppSettings.$$delegatedProperties[61], Double.valueOf(presence));
                                            StudioReverbViewKt.access$markCustom(appSettings4);
                                        }
                                        break;
                                    case 2:
                                        if (z3) {
                                            double d2 = StudioReverbViewKt.defaults.trebleDecay;
                                            AppSettings appSettings5 = appSettings3;
                                            appSettings5.studioTrebleDecay$delegate.setValue(AppSettings.$$delegatedProperties[52], Double.valueOf(d2));
                                            StudioReverbViewKt.access$markCustom(appSettings5);
                                        }
                                        break;
                                    case 3:
                                        if (z3) {
                                            double d3 = StudioReverbViewKt.defaults.lowCut;
                                            AppSettings appSettings6 = appSettings3;
                                            appSettings6.studioLowCut$delegate.setValue(AppSettings.$$delegatedProperties[53], Double.valueOf(d3));
                                            StudioReverbViewKt.access$markCustom(appSettings6);
                                        }
                                        break;
                                    default:
                                        if (z3) {
                                            double d4 = StudioReverbViewKt.defaults.highCut;
                                            AppSettings appSettings7 = appSettings3;
                                            appSettings7.studioHighCut$delegate.setValue(AppSettings.$$delegatedProperties[54], Double.valueOf(d4));
                                            StudioReverbViewKt.access$markCustom(appSettings7);
                                        }
                                        break;
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        composerImpl4.updateRememberedValue(rememberedValue35);
                    }
                    composerImpl4.end(false);
                    ComponentsKt.LabeledSlider("Bass decay", studioBassDecay, function123, closedDoubleRange11, null, 0.0d, this.$enabled, function124, (Function0) rememberedValue35, composerImpl4, 6, 48);
                    double studioTrebleDecay = appSettings3.getStudioTrebleDecay();
                    composerImpl4.startReplaceGroup(-1048377156);
                    boolean changedInstance13 = composerImpl4.changedInstance(appSettings3);
                    Object rememberedValue36 = composerImpl4.rememberedValue();
                    if (changedInstance13 || rememberedValue36 == obj8) {
                        rememberedValue36 = new QueueViewKt$$ExternalSyntheticLambda11(appSettings3, 2);
                        composerImpl4.updateRememberedValue(rememberedValue36);
                    }
                    Function1 function125 = (Function1) rememberedValue36;
                    composerImpl4.end(false);
                    ClosedDoubleRange closedDoubleRange12 = new ClosedDoubleRange(0.1d, 1.0d);
                    composerImpl4.startReplaceGroup(-1048373389);
                    Object rememberedValue37 = composerImpl4.rememberedValue();
                    if (rememberedValue37 == obj8) {
                        rememberedValue37 = new JobKt__JobKt$invokeOnCompletion$1(1, dspFormat3, DspFormat.class, "times", "times(D)Ljava/lang/String;", 0, 18);
                        composerImpl4.updateRememberedValue(rememberedValue37);
                    }
                    composerImpl4.end(false);
                    Function1 function126 = (Function1) ((FunctionReferenceImpl) rememberedValue37);
                    composerImpl4.startReplaceGroup(-1048371713);
                    boolean changed13 = composerImpl4.changed(z3) | composerImpl4.changedInstance(appSettings3);
                    Object rememberedValue38 = composerImpl4.rememberedValue();
                    if (changed13 || rememberedValue38 == obj8) {
                        final int i3 = 2;
                        rememberedValue38 = new Function0() { // from class: com.sonora.player.ui.dsp.StudioReverbViewKt$ToneSection$1$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                switch (i3) {
                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                        if (z3) {
                                            double d = StudioReverbViewKt.defaults.bassDecay;
                                            AppSettings appSettings32 = appSettings3;
                                            appSettings32.studioBassDecay$delegate.setValue(AppSettings.$$delegatedProperties[51], Double.valueOf(d));
                                            StudioReverbViewKt.access$markCustom(appSettings32);
                                        }
                                        break;
                                    case 1:
                                        if (z3) {
                                            double presence = StudioReverbViewKt.defaults.getPresence();
                                            AppSettings appSettings4 = appSettings3;
                                            appSettings4.studioPresence$delegate.setValue(AppSettings.$$delegatedProperties[61], Double.valueOf(presence));
                                            StudioReverbViewKt.access$markCustom(appSettings4);
                                        }
                                        break;
                                    case 2:
                                        if (z3) {
                                            double d2 = StudioReverbViewKt.defaults.trebleDecay;
                                            AppSettings appSettings5 = appSettings3;
                                            appSettings5.studioTrebleDecay$delegate.setValue(AppSettings.$$delegatedProperties[52], Double.valueOf(d2));
                                            StudioReverbViewKt.access$markCustom(appSettings5);
                                        }
                                        break;
                                    case 3:
                                        if (z3) {
                                            double d3 = StudioReverbViewKt.defaults.lowCut;
                                            AppSettings appSettings6 = appSettings3;
                                            appSettings6.studioLowCut$delegate.setValue(AppSettings.$$delegatedProperties[53], Double.valueOf(d3));
                                            StudioReverbViewKt.access$markCustom(appSettings6);
                                        }
                                        break;
                                    default:
                                        if (z3) {
                                            double d4 = StudioReverbViewKt.defaults.highCut;
                                            AppSettings appSettings7 = appSettings3;
                                            appSettings7.studioHighCut$delegate.setValue(AppSettings.$$delegatedProperties[54], Double.valueOf(d4));
                                            StudioReverbViewKt.access$markCustom(appSettings7);
                                        }
                                        break;
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        composerImpl4.updateRememberedValue(rememberedValue38);
                    }
                    composerImpl4.end(false);
                    ComponentsKt.LabeledSlider("Treble decay", studioTrebleDecay, function125, closedDoubleRange12, null, 0.0d, this.$enabled, function126, (Function0) rememberedValue38, composerImpl4, 6, 48);
                    KProperty[] kPropertyArr3 = AppSettings.$$delegatedProperties;
                    double doubleValue7 = ((Number) appSettings3.studioLowCut$delegate.getValue(kPropertyArr3[53])).doubleValue();
                    composerImpl4.startReplaceGroup(-1048367081);
                    boolean changedInstance14 = composerImpl4.changedInstance(appSettings3);
                    Object rememberedValue39 = composerImpl4.rememberedValue();
                    if (changedInstance14 || rememberedValue39 == obj8) {
                        rememberedValue39 = new QueueViewKt$$ExternalSyntheticLambda11(appSettings3, 3);
                        composerImpl4.updateRememberedValue(rememberedValue39);
                    }
                    Function1 function127 = (Function1) rememberedValue39;
                    Object m2 = ErrorCode$EnumUnboxingLocalUtility.m(-1048363501, composerImpl4, false);
                    if (m2 == obj8) {
                        m2 = new JobKt__JobKt$invokeOnCompletion$1(1, dspFormat3, DspFormat.class, "hertz", "hertz(D)Ljava/lang/String;", 0, 19);
                        composerImpl4.updateRememberedValue(m2);
                    }
                    composerImpl4.end(false);
                    Function1 function128 = (Function1) ((FunctionReferenceImpl) m2);
                    composerImpl4.startReplaceGroup(-1048361963);
                    boolean changed14 = composerImpl4.changed(z3) | composerImpl4.changedInstance(appSettings3);
                    Object rememberedValue40 = composerImpl4.rememberedValue();
                    if (changed14 || rememberedValue40 == obj8) {
                        final int i4 = 3;
                        rememberedValue40 = new Function0() { // from class: com.sonora.player.ui.dsp.StudioReverbViewKt$ToneSection$1$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                switch (i4) {
                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                        if (z3) {
                                            double d = StudioReverbViewKt.defaults.bassDecay;
                                            AppSettings appSettings32 = appSettings3;
                                            appSettings32.studioBassDecay$delegate.setValue(AppSettings.$$delegatedProperties[51], Double.valueOf(d));
                                            StudioReverbViewKt.access$markCustom(appSettings32);
                                        }
                                        break;
                                    case 1:
                                        if (z3) {
                                            double presence = StudioReverbViewKt.defaults.getPresence();
                                            AppSettings appSettings4 = appSettings3;
                                            appSettings4.studioPresence$delegate.setValue(AppSettings.$$delegatedProperties[61], Double.valueOf(presence));
                                            StudioReverbViewKt.access$markCustom(appSettings4);
                                        }
                                        break;
                                    case 2:
                                        if (z3) {
                                            double d2 = StudioReverbViewKt.defaults.trebleDecay;
                                            AppSettings appSettings5 = appSettings3;
                                            appSettings5.studioTrebleDecay$delegate.setValue(AppSettings.$$delegatedProperties[52], Double.valueOf(d2));
                                            StudioReverbViewKt.access$markCustom(appSettings5);
                                        }
                                        break;
                                    case 3:
                                        if (z3) {
                                            double d3 = StudioReverbViewKt.defaults.lowCut;
                                            AppSettings appSettings6 = appSettings3;
                                            appSettings6.studioLowCut$delegate.setValue(AppSettings.$$delegatedProperties[53], Double.valueOf(d3));
                                            StudioReverbViewKt.access$markCustom(appSettings6);
                                        }
                                        break;
                                    default:
                                        if (z3) {
                                            double d4 = StudioReverbViewKt.defaults.highCut;
                                            AppSettings appSettings7 = appSettings3;
                                            appSettings7.studioHighCut$delegate.setValue(AppSettings.$$delegatedProperties[54], Double.valueOf(d4));
                                            StudioReverbViewKt.access$markCustom(appSettings7);
                                        }
                                        break;
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        composerImpl4.updateRememberedValue(rememberedValue40);
                    }
                    composerImpl4.end(false);
                    StudioReverbViewKt.LogSlider("Low cut", doubleValue7, function127, 20.0d, 600.0d, this.$enabled, function128, (Function0) rememberedValue40, composerImpl4, 27654);
                    double doubleValue8 = ((Number) appSettings3.studioHighCut$delegate.getValue(kPropertyArr3[54])).doubleValue();
                    composerImpl4.startReplaceGroup(-1048357576);
                    boolean changedInstance15 = composerImpl4.changedInstance(appSettings3);
                    Object rememberedValue41 = composerImpl4.rememberedValue();
                    if (!changedInstance15) {
                        obj5 = obj8;
                        break;
                    } else {
                        obj5 = obj8;
                    }
                    rememberedValue41 = new QueueViewKt$$ExternalSyntheticLambda11(appSettings3, 4);
                    composerImpl4.updateRememberedValue(rememberedValue41);
                    Function1 function129 = (Function1) rememberedValue41;
                    Object m3 = ErrorCode$EnumUnboxingLocalUtility.m(-1048353833, composerImpl4, false);
                    if (m3 == obj5) {
                        m3 = new JobKt__JobKt$invokeOnCompletion$1(1, dspFormat3, DspFormat.class, "kilohertz", "kilohertz(D)Ljava/lang/String;", 0, 16);
                        composerImpl4.updateRememberedValue(m3);
                    }
                    composerImpl4.end(false);
                    Function1 function130 = (Function1) ((FunctionReferenceImpl) m3);
                    composerImpl4.startReplaceGroup(-1048352169);
                    boolean changed15 = composerImpl4.changed(z3) | composerImpl4.changedInstance(appSettings3);
                    Object rememberedValue42 = composerImpl4.rememberedValue();
                    if (changed15 || rememberedValue42 == obj5) {
                        final int i5 = 4;
                        rememberedValue42 = new Function0() { // from class: com.sonora.player.ui.dsp.StudioReverbViewKt$ToneSection$1$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                switch (i5) {
                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                        if (z3) {
                                            double d = StudioReverbViewKt.defaults.bassDecay;
                                            AppSettings appSettings32 = appSettings3;
                                            appSettings32.studioBassDecay$delegate.setValue(AppSettings.$$delegatedProperties[51], Double.valueOf(d));
                                            StudioReverbViewKt.access$markCustom(appSettings32);
                                        }
                                        break;
                                    case 1:
                                        if (z3) {
                                            double presence = StudioReverbViewKt.defaults.getPresence();
                                            AppSettings appSettings4 = appSettings3;
                                            appSettings4.studioPresence$delegate.setValue(AppSettings.$$delegatedProperties[61], Double.valueOf(presence));
                                            StudioReverbViewKt.access$markCustom(appSettings4);
                                        }
                                        break;
                                    case 2:
                                        if (z3) {
                                            double d2 = StudioReverbViewKt.defaults.trebleDecay;
                                            AppSettings appSettings5 = appSettings3;
                                            appSettings5.studioTrebleDecay$delegate.setValue(AppSettings.$$delegatedProperties[52], Double.valueOf(d2));
                                            StudioReverbViewKt.access$markCustom(appSettings5);
                                        }
                                        break;
                                    case 3:
                                        if (z3) {
                                            double d3 = StudioReverbViewKt.defaults.lowCut;
                                            AppSettings appSettings6 = appSettings3;
                                            appSettings6.studioLowCut$delegate.setValue(AppSettings.$$delegatedProperties[53], Double.valueOf(d3));
                                            StudioReverbViewKt.access$markCustom(appSettings6);
                                        }
                                        break;
                                    default:
                                        if (z3) {
                                            double d4 = StudioReverbViewKt.defaults.highCut;
                                            AppSettings appSettings7 = appSettings3;
                                            appSettings7.studioHighCut$delegate.setValue(AppSettings.$$delegatedProperties[54], Double.valueOf(d4));
                                            StudioReverbViewKt.access$markCustom(appSettings7);
                                        }
                                        break;
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        composerImpl4.updateRememberedValue(rememberedValue42);
                    }
                    composerImpl4.end(false);
                    StudioReverbViewKt.LogSlider("High cut", doubleValue8, function129, 1000.0d, 20000.0d, this.$enabled, function130, (Function0) rememberedValue42, composerImpl4, 27654);
                }
                break;
        }
        return Unit.INSTANCE;
    }

    public ControlsKt$ThemedSlider$1$4(boolean z, SliderColors sliderColors) {
        this.$r8$classId = 0;
        this.$enabled = z;
        this.$colors = sliderColors;
    }
}
