package com.sonora.player.ui.dsp;

import androidx.compose.foundation.layout.OffsetKt;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.settings.EQPreset;
import com.sonora.player.ui.common.Haptics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes.dex */
public final /* synthetic */ class EqualizerViewKt$$ExternalSyntheticLambda10 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ AppSettings f$0;

    public /* synthetic */ EqualizerViewKt$$ExternalSyntheticLambda10(AppSettings appSettings, int i) {
        this.$r8$classId = i;
        this.f$0 = appSettings;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ArrayList plus;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                String text = (String) obj;
                Intrinsics.checkNotNullParameter(text, "text");
                String obj2 = StringsKt.trim(text).toString();
                if (obj2.length() > 0) {
                    AppSettings appSettings = this.f$0;
                    int i = 0;
                    EQPreset eQPreset = new EQPreset(obj2, false, (float) appSettings.getEqPreampDB(), appSettings.getEqBands());
                    Iterator it = appSettings.getUserPresets().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i = -1;
                        } else if (!Intrinsics.areEqual(((EQPreset) it.next()).name, obj2)) {
                            i++;
                        }
                    }
                    List userPresets = appSettings.getUserPresets();
                    if (i >= 0) {
                        plus = CollectionsKt.toMutableList((Collection) userPresets);
                        plus.set(i, eQPreset);
                    } else {
                        plus = CollectionsKt.plus(eQPreset, userPresets);
                    }
                    appSettings.userPresets$delegate.setValue(AppSettings.$$delegatedProperties[28], plus);
                    appSettings.setSelectedPresetName(obj2);
                    Haptics.success();
                }
                break;
            case 1:
                Double d = (Double) obj;
                d.doubleValue();
                AppSettings appSettings2 = this.f$0;
                appSettings2.spatialWidth$delegate.setValue(AppSettings.$$delegatedProperties[64], d);
                break;
            case 2:
                Double d2 = (Double) obj;
                d2.doubleValue();
                AppSettings appSettings3 = this.f$0;
                appSettings3.spatialCrossfeed$delegate.setValue(AppSettings.$$delegatedProperties[65], d2);
                break;
            case 3:
                Double d3 = (Double) obj;
                d3.doubleValue();
                AppSettings appSettings4 = this.f$0;
                appSettings4.spatialDepth$delegate.setValue(AppSettings.$$delegatedProperties[66], d3);
                break;
            case 4:
                Double d4 = (Double) obj;
                d4.doubleValue();
                AppSettings appSettings5 = this.f$0;
                appSettings5.spatialElevation$delegate.setValue(AppSettings.$$delegatedProperties[67], d4);
                break;
            case OffsetKt.Right /* 5 */:
                Double d5 = (Double) obj;
                d5.doubleValue();
                AppSettings appSettings6 = this.f$0;
                appSettings6.stereoWidth$delegate.setValue(AppSettings.$$delegatedProperties[68], d5);
                break;
            case OffsetKt.End /* 6 */:
                Double d6 = (Double) obj;
                d6.doubleValue();
                AppSettings appSettings7 = this.f$0;
                appSettings7.balance$delegate.setValue(AppSettings.$$delegatedProperties[69], d6);
                break;
            case 7:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                AppSettings appSettings8 = this.f$0;
                appSettings8.monoDownmix$delegate.setValue(AppSettings.$$delegatedProperties[70], bool);
                break;
            case 8:
                this.f$0.setPlaybackRate(((Double) obj).doubleValue());
                break;
            case OffsetKt.Start /* 9 */:
                Boolean bool2 = (Boolean) obj;
                bool2.getClass();
                AppSettings appSettings9 = this.f$0;
                appSettings9.tempoPitchLinked$delegate.setValue(AppSettings.$$delegatedProperties[16], bool2);
                break;
            case OffsetKt.Left /* 10 */:
                this.f$0.setPitchCents(((Double) obj).doubleValue());
                break;
            case 11:
                Double d7 = (Double) obj;
                d7.doubleValue();
                AppSettings appSettings10 = this.f$0;
                appSettings10.bassDB$delegate.setValue(AppSettings.$$delegatedProperties[30], d7);
                break;
            case 12:
                Double d8 = (Double) obj;
                d8.doubleValue();
                AppSettings appSettings11 = this.f$0;
                appSettings11.bassFrequency$delegate.setValue(AppSettings.$$delegatedProperties[32], d8);
                break;
            case 13:
                Double d9 = (Double) obj;
                d9.doubleValue();
                AppSettings appSettings12 = this.f$0;
                appSettings12.trebleDB$delegate.setValue(AppSettings.$$delegatedProperties[31], d9);
                break;
            case 14:
                Double d10 = (Double) obj;
                d10.doubleValue();
                AppSettings appSettings13 = this.f$0;
                appSettings13.trebleFrequency$delegate.setValue(AppSettings.$$delegatedProperties[33], d10);
                break;
            case OffsetKt.Horizontal /* 15 */:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                AppSettings appSettings14 = this.f$0;
                appSettings14.eqEnabled$delegate.setValue(AppSettings.$$delegatedProperties[22], bool3);
                break;
            case 16:
                Boolean bool4 = (Boolean) obj;
                bool4.getClass();
                AppSettings appSettings15 = this.f$0;
                appSettings15.eqPerDevice$delegate.setValue(AppSettings.$$delegatedProperties[26], bool4);
                break;
            case 17:
                this.f$0.setEqPreampDB(((Double) obj).doubleValue());
                break;
            case 18:
                Boolean bool5 = (Boolean) obj;
                bool5.getClass();
                AppSettings appSettings16 = this.f$0;
                appSettings16.eqAutoPreamp$delegate.setValue(AppSettings.$$delegatedProperties[27], bool5);
                break;
            case 19:
                Double d11 = (Double) obj;
                d11.doubleValue();
                AppSettings appSettings17 = this.f$0;
                appSettings17.studioDiffusion$delegate.setValue(AppSettings.$$delegatedProperties[55], d11);
                StudioReverbViewKt.access$markCustom(appSettings17);
                break;
            case 20:
                Double d12 = (Double) obj;
                d12.doubleValue();
                AppSettings appSettings18 = this.f$0;
                appSettings18.studioModulation$delegate.setValue(AppSettings.$$delegatedProperties[56], d12);
                StudioReverbViewKt.access$markCustom(appSettings18);
                break;
            case 21:
                Double d13 = (Double) obj;
                d13.doubleValue();
                AppSettings appSettings19 = this.f$0;
                appSettings19.studioEarly$delegate.setValue(AppSettings.$$delegatedProperties[57], d13);
                StudioReverbViewKt.access$markCustom(appSettings19);
                break;
            case 22:
                Double d14 = (Double) obj;
                d14.doubleValue();
                AppSettings appSettings20 = this.f$0;
                appSettings20.studioWidth$delegate.setValue(AppSettings.$$delegatedProperties[58], d14);
                StudioReverbViewKt.access$markCustom(appSettings20);
                break;
            case 23:
                this.f$0.setReverbClarity(((Double) obj).doubleValue());
                break;
            case 24:
                Double d15 = (Double) obj;
                d15.doubleValue();
                AppSettings appSettings21 = this.f$0;
                appSettings21.studioMix$delegate.setValue(AppSettings.$$delegatedProperties[47], d15);
                StudioReverbViewKt.access$markCustom(appSettings21);
                break;
            case 25:
                Double d16 = (Double) obj;
                d16.doubleValue();
                AppSettings appSettings22 = this.f$0;
                appSettings22.studioDecay$delegate.setValue(AppSettings.$$delegatedProperties[48], d16);
                StudioReverbViewKt.access$markCustom(appSettings22);
                break;
            case 26:
                Double d17 = (Double) obj;
                d17.doubleValue();
                AppSettings appSettings23 = this.f$0;
                appSettings23.studioSize$delegate.setValue(AppSettings.$$delegatedProperties[49], d17);
                StudioReverbViewKt.access$markCustom(appSettings23);
                break;
            case 27:
                Double d18 = (Double) obj;
                d18.doubleValue();
                AppSettings appSettings24 = this.f$0;
                appSettings24.studioPreDelayMS$delegate.setValue(AppSettings.$$delegatedProperties[50], d18);
                StudioReverbViewKt.access$markCustom(appSettings24);
                break;
            case 28:
                this.f$0.setReverbBassDistance(((Double) obj).doubleValue());
                break;
            default:
                Double d19 = (Double) obj;
                d19.doubleValue();
                AppSettings appSettings25 = this.f$0;
                appSettings25.studioPresence$delegate.setValue(AppSettings.$$delegatedProperties[61], d19);
                StudioReverbViewKt.access$markCustom(appSettings25);
                break;
        }
        return Unit.INSTANCE;
    }
}
