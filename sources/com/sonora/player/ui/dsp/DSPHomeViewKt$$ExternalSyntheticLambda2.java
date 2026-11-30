package com.sonora.player.ui.dsp;

import androidx.compose.foundation.layout.OffsetKt;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.settings.AppSettings;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class DSPHomeViewKt$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ boolean f$0;
    public final /* synthetic */ AppSettings f$1;

    public /* synthetic */ DSPHomeViewKt$$ExternalSyntheticLambda2(int i, AppSettings appSettings, boolean z) {
        this.$r8$classId = i;
        this.f$0 = z;
        this.f$1 = appSettings;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                if (this.f$0) {
                    AppSettings appSettings = this.f$1;
                    appSettings.reverbPreDelay$delegate.setValue(AppSettings.$$delegatedProperties[39], Double.valueOf(0.1d));
                }
                break;
            case 1:
                if (this.f$0) {
                    this.f$1.setReverbClarity(0.6d);
                }
                break;
            case 2:
                if (this.f$0) {
                    this.f$1.setReverbBassDistance(0.6d);
                }
                break;
            case 3:
                if (this.f$0) {
                    AppSettings appSettings2 = this.f$1;
                    appSettings2.reverbDamp$delegate.setValue(AppSettings.$$delegatedProperties[36], Double.valueOf(0.5d));
                }
                break;
            case 4:
                if (this.f$0) {
                    AppSettings appSettings3 = this.f$1;
                    appSettings3.reverbFilter$delegate.setValue(AppSettings.$$delegatedProperties[37], Double.valueOf(0.8d));
                }
                break;
            case OffsetKt.Right /* 5 */:
                if (this.f$0) {
                    AppSettings appSettings4 = this.f$1;
                    appSettings4.reverbFade$delegate.setValue(AppSettings.$$delegatedProperties[38], Double.valueOf(0.5d));
                }
                break;
            case OffsetKt.End /* 6 */:
                if (this.f$0) {
                    AppSettings appSettings5 = this.f$1;
                    appSettings5.reverbPreDelayMix$delegate.setValue(AppSettings.$$delegatedProperties[40], Double.valueOf(0.5d));
                }
                break;
            case 7:
                if (this.f$0) {
                    AppSettings appSettings6 = this.f$1;
                    appSettings6.reverbSize$delegate.setValue(AppSettings.$$delegatedProperties[41], Double.valueOf(0.5d));
                }
                break;
            case 8:
                if (this.f$0) {
                    AppSettings appSettings7 = this.f$1;
                    appSettings7.reverbMix$delegate.setValue(AppSettings.$$delegatedProperties[42], Double.valueOf(0.35d));
                }
                break;
            case OffsetKt.Start /* 9 */:
                if (this.f$0) {
                    AppSettings appSettings8 = this.f$1;
                    appSettings8.limiterThresholdDB$delegate.setValue(AppSettings.$$delegatedProperties[72], Double.valueOf(-0.5d));
                }
                break;
            case OffsetKt.Left /* 10 */:
                if (this.f$0) {
                    AppSettings appSettings9 = this.f$1;
                    appSettings9.limiterReleaseMS$delegate.setValue(AppSettings.$$delegatedProperties[73], Double.valueOf(120.0d));
                }
                break;
            case 11:
                if (this.f$0) {
                    AppSettings appSettings10 = this.f$1;
                    appSettings10.spatialAmount$delegate.setValue(AppSettings.$$delegatedProperties[63], Double.valueOf(60.0d));
                }
                break;
            case 12:
                if (this.f$0) {
                    AppSettings appSettings11 = this.f$1;
                    appSettings11.spatialWidth$delegate.setValue(AppSettings.$$delegatedProperties[64], Double.valueOf(1.25d));
                }
                break;
            case 13:
                if (this.f$0) {
                    AppSettings appSettings12 = this.f$1;
                    appSettings12.spatialCrossfeed$delegate.setValue(AppSettings.$$delegatedProperties[65], Double.valueOf(45.0d));
                }
                break;
            case 14:
                if (this.f$0) {
                    AppSettings appSettings13 = this.f$1;
                    appSettings13.spatialDepth$delegate.setValue(AppSettings.$$delegatedProperties[66], Double.valueOf(40.0d));
                }
                break;
            case OffsetKt.Horizontal /* 15 */:
                if (this.f$0) {
                    AppSettings appSettings14 = this.f$1;
                    appSettings14.spatialElevation$delegate.setValue(AppSettings.$$delegatedProperties[67], Double.valueOf(35.0d));
                }
                break;
            case 16:
                if (this.f$0) {
                    AppSettings appSettings15 = this.f$1;
                    appSettings15.bassDB$delegate.setValue(AppSettings.$$delegatedProperties[30], Double.valueOf(0.0d));
                }
                break;
            case 17:
                if (this.f$0) {
                    AppSettings appSettings16 = this.f$1;
                    appSettings16.bassFrequency$delegate.setValue(AppSettings.$$delegatedProperties[32], Double.valueOf(120.0d));
                }
                break;
            case 18:
                if (this.f$0) {
                    AppSettings appSettings17 = this.f$1;
                    appSettings17.trebleDB$delegate.setValue(AppSettings.$$delegatedProperties[31], Double.valueOf(0.0d));
                }
                break;
            case 19:
                if (this.f$0) {
                    AppSettings appSettings18 = this.f$1;
                    appSettings18.trebleFrequency$delegate.setValue(AppSettings.$$delegatedProperties[33], Double.valueOf(6000.0d));
                }
                break;
            case 20:
                if (this.f$0) {
                    double d = StudioReverbViewKt.defaults.diffusion;
                    AppSettings appSettings19 = this.f$1;
                    appSettings19.studioDiffusion$delegate.setValue(AppSettings.$$delegatedProperties[55], Double.valueOf(d));
                    StudioReverbViewKt.access$markCustom(appSettings19);
                }
                break;
            case 21:
                if (this.f$0) {
                    double d2 = StudioReverbViewKt.defaults.modulation;
                    AppSettings appSettings20 = this.f$1;
                    appSettings20.studioModulation$delegate.setValue(AppSettings.$$delegatedProperties[56], Double.valueOf(d2));
                    StudioReverbViewKt.access$markCustom(appSettings20);
                }
                break;
            case 22:
                if (this.f$0) {
                    double d3 = StudioReverbViewKt.defaults.early;
                    AppSettings appSettings21 = this.f$1;
                    appSettings21.studioEarly$delegate.setValue(AppSettings.$$delegatedProperties[57], Double.valueOf(d3));
                    StudioReverbViewKt.access$markCustom(appSettings21);
                }
                break;
            case 23:
                if (this.f$0) {
                    double d4 = StudioReverbViewKt.defaults.width;
                    AppSettings appSettings22 = this.f$1;
                    appSettings22.studioWidth$delegate.setValue(AppSettings.$$delegatedProperties[58], Double.valueOf(d4));
                    StudioReverbViewKt.access$markCustom(appSettings22);
                }
                break;
            case 24:
                if (this.f$0) {
                    double d5 = StudioReverbViewKt.defaults.mix;
                    AppSettings appSettings23 = this.f$1;
                    appSettings23.studioMix$delegate.setValue(AppSettings.$$delegatedProperties[47], Double.valueOf(d5));
                    StudioReverbViewKt.access$markCustom(appSettings23);
                }
                break;
            case 25:
                if (this.f$0) {
                    double d6 = StudioReverbViewKt.defaults.decay;
                    AppSettings appSettings24 = this.f$1;
                    appSettings24.studioDecay$delegate.setValue(AppSettings.$$delegatedProperties[48], Double.valueOf(d6));
                    StudioReverbViewKt.access$markCustom(appSettings24);
                }
                break;
            case 26:
                if (this.f$0) {
                    double d7 = StudioReverbViewKt.defaults.size;
                    AppSettings appSettings25 = this.f$1;
                    appSettings25.studioSize$delegate.setValue(AppSettings.$$delegatedProperties[49], Double.valueOf(d7));
                    StudioReverbViewKt.access$markCustom(appSettings25);
                }
                break;
            case 27:
                if (this.f$0) {
                    double d8 = StudioReverbViewKt.defaults.preDelayMS;
                    AppSettings appSettings26 = this.f$1;
                    appSettings26.studioPreDelayMS$delegate.setValue(AppSettings.$$delegatedProperties[50], Double.valueOf(d8));
                    StudioReverbViewKt.access$markCustom(appSettings26);
                }
                break;
            case 28:
                if (this.f$0) {
                    this.f$1.setReverbClarity(0.6d);
                }
                break;
            default:
                if (this.f$0) {
                    this.f$1.setReverbBassDistance(0.6d);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
