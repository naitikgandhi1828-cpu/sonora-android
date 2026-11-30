package com.sonora.player.audio.dsp;

import androidx.compose.foundation.layout.OffsetKt;
import coil.network.HttpException;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.settings.EQBand;
import com.sonora.player.settings.EQBandType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.SynchronizedLazyImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class EqResponse {

    public final class Biquad {
        public final double a1;
        public final double a2;
        public final double b0;
        public final double b1;
        public final double b2;

        public Biquad(double d, double d2, double d3, double d4, double d5) {
            this.b0 = d;
            this.b1 = d2;
            this.b2 = d3;
            this.a1 = d4;
            this.a2 = d5;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Biquad)) {
                return false;
            }
            Biquad biquad = (Biquad) obj;
            return Double.compare(this.b0, biquad.b0) == 0 && Double.compare(this.b1, biquad.b1) == 0 && Double.compare(this.b2, biquad.b2) == 0 && Double.compare(this.a1, biquad.a1) == 0 && Double.compare(this.a2, biquad.a2) == 0;
        }

        public final int hashCode() {
            return Double.hashCode(this.a2) + ErrorCode$EnumUnboxingLocalUtility.m(this.a1, ErrorCode$EnumUnboxingLocalUtility.m(this.b2, ErrorCode$EnumUnboxingLocalUtility.m(this.b1, Double.hashCode(this.b0) * 31, 31), 31), 31);
        }

        public final String toString() {
            return "Biquad(b0=" + this.b0 + ", b1=" + this.b1 + ", b2=" + this.b2 + ", a1=" + this.a1 + ", a2=" + this.a2 + ")";
        }
    }

    public static final double access$limit(double d, double d2, double d3, double d4) {
        SynchronizedLazyImpl synchronizedLazyImpl = DspParams.flatBands$delegate;
        return d >= d2 ? d <= d3 ? d : d3 : d < d2 ? d2 : d4;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0158  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean design$app_release(EQBandType type, float f, float f2, float f3, double d, double[] out, int i) {
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        double d7;
        double d8;
        double d9;
        double d10;
        double d11;
        double d12;
        double d13;
        double d14;
        double d15;
        double d16;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(out, "out");
        double min = Math.min(Math.max(20.0f, Math.min(20000.0f, f)), 0.49d * d);
        double max = Math.max(0.05f, Math.min(5.0f, f2));
        double max2 = Math.max(-24.0f, Math.min(24.0f, f3));
        double d17 = (min * 6.283185307179586d) / d;
        double cos = Math.cos(d17);
        double sin = Math.sin(d17);
        double d18 = 2;
        double sinh = Math.sinh((((Math.log(2.0d) / d18) * max) * d17) / sin) * sin;
        double pow = Math.pow(10.0d, max2 / 40);
        switch (type.ordinal()) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                double d19 = 1;
                double d20 = sinh * pow;
                double d21 = d19 + d20;
                d2 = (-2) * cos;
                double d22 = d19 - d20;
                double d23 = sinh / pow;
                double d24 = d19 + d23;
                double d25 = d19 - d23;
                d3 = d2;
                sinh = d21;
                d4 = d24;
                d5 = d22;
                d6 = d25;
                if (!Double.isNaN(d4) && !Double.isInfinite(d4) && d4 != 0.0d) {
                    d12 = sinh / d4;
                    d13 = d3 / d4;
                    d14 = d5 / d4;
                    d15 = d2 / d4;
                    d16 = d6 / d4;
                    if (d12 == d12 && d13 == d13 && d14 == d14 && d15 == d15 && d16 == d16) {
                        out[i] = d12;
                        out[i + 1] = d13;
                        out[i + 2] = d14;
                        out[i + 3] = d15;
                        out[i + 4] = d16;
                        return true;
                    }
                }
                return false;
            case 1:
            case OffsetKt.Right /* 5 */:
                if (type == EQBandType.lowPass) {
                    sinh = sin / Math.sqrt(2.0d);
                }
                d7 = 1;
                d3 = d7 - cos;
                d8 = d3 / d18;
                d4 = d7 + sinh;
                d2 = (-2) * cos;
                d6 = d7 - sinh;
                sinh = d8;
                d5 = sinh;
                if (!Double.isNaN(d4)) {
                    d12 = sinh / d4;
                    d13 = d3 / d4;
                    d14 = d5 / d4;
                    d15 = d2 / d4;
                    d16 = d6 / d4;
                    if (d12 == d12) {
                        out[i] = d12;
                        out[i + 1] = d13;
                        out[i + 2] = d14;
                        out[i + 3] = d15;
                        out[i + 4] = d16;
                        return true;
                    }
                    break;
                }
                return false;
            case 2:
            case OffsetKt.End /* 6 */:
                if (type == EQBandType.highPass) {
                    sinh = sin / Math.sqrt(2.0d);
                }
                d7 = 1;
                double d26 = d7 + cos;
                d8 = d26 / d18;
                d3 = -d26;
                d4 = d7 + sinh;
                d2 = (-2) * cos;
                d6 = d7 - sinh;
                sinh = d8;
                d5 = sinh;
                if (!Double.isNaN(d4)) {
                }
                return false;
            case 3:
            case OffsetKt.Start /* 9 */:
                if (type == EQBandType.lowShelf) {
                    sinh = Math.sqrt(2.0d) * (sin / d18);
                }
                double sqrt = Math.sqrt(pow) * d18 * sinh;
                double d27 = 1;
                double d28 = pow + d27;
                double d29 = pow - d27;
                double d30 = d29 * cos;
                double d31 = d28 - d30;
                d9 = (d31 + sqrt) * pow;
                double d32 = cos * d28;
                double d33 = d18 * pow * (d29 - d32);
                d5 = pow * (d31 - sqrt);
                double d34 = d28 + d30;
                d10 = d34 + sqrt;
                d11 = (d29 + d32) * (-2);
                d6 = d34 - sqrt;
                d3 = d33;
                d4 = d10;
                d2 = d11;
                sinh = d9;
                if (!Double.isNaN(d4)) {
                }
                return false;
            case 4:
            case OffsetKt.Left /* 10 */:
                if (type == EQBandType.highShelf) {
                    sinh = Math.sqrt(2.0d) * (sin / d18);
                }
                double sqrt2 = Math.sqrt(pow) * d18 * sinh;
                double d35 = 1;
                double d36 = pow + d35;
                double d37 = pow - d35;
                double d38 = d37 * cos;
                double d39 = d36 + d38;
                d9 = (d39 + sqrt2) * pow;
                double d40 = cos * d36;
                double d41 = (-2) * pow * (d37 + d40);
                d5 = pow * (d39 - sqrt2);
                double d42 = d36 - d38;
                d10 = d42 + sqrt2;
                d11 = (d37 - d40) * d18;
                d6 = d42 - sqrt2;
                d3 = d41;
                d4 = d10;
                d2 = d11;
                sinh = d9;
                if (!Double.isNaN(d4)) {
                }
                return false;
            case 7:
                d5 = -sinh;
                double d43 = 1;
                d2 = (-2) * cos;
                d6 = d43 - sinh;
                d4 = d43 + sinh;
                d3 = 0.0d;
                if (!Double.isNaN(d4)) {
                }
                return false;
            case 8:
                double d44 = (-2) * cos;
                double d45 = 1;
                double d46 = d45 + sinh;
                double d47 = d45 - sinh;
                sinh = 1.0d;
                d3 = d44;
                d4 = d46;
                d5 = 1.0d;
                d6 = d47;
                d2 = d3;
                if (!Double.isNaN(d4)) {
                }
                return false;
            default:
                throw new HttpException();
        }
    }

    public static ArrayList filters(List bands, double d) {
        Intrinsics.checkNotNullParameter(bands, "bands");
        double d2 = d > 0.0d ? d : 48000.0d;
        ArrayList arrayList = new ArrayList();
        Iterator it = bands.iterator();
        while (it.hasNext()) {
            EQBand band = (EQBand) it.next();
            Intrinsics.checkNotNullParameter(band, "band");
            Biquad biquad = null;
            if (!band.bypass) {
                double[] dArr = new double[5];
                if (design$app_release(band.type, band.frequency, band.bandwidth, band.gain, d2, dArr, 0)) {
                    biquad = new Biquad(dArr[0], dArr[1], dArr[2], dArr[3], dArr[4]);
                }
            }
            if (biquad != null) {
                arrayList.add(biquad);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000a, code lost:
    
        if (r3 <= 1.0d) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ReverbRoom forSize(double d) {
        double d2 = d >= 0.0d ? 1.0d : 0.0d;
        d = d2;
        return d < 0.12d ? ReverbRoom.smallRoom : d < 0.25d ? ReverbRoom.mediumRoom : d < 0.38d ? ReverbRoom.largeRoom : d < 0.5d ? ReverbRoom.mediumChamber : d < 0.62d ? ReverbRoom.largeChamber : d < 0.74d ? ReverbRoom.mediumHall : d < 0.86d ? ReverbRoom.largeHall : ReverbRoom.cathedral;
    }

    public static DspParams from(AppSettings settings, double d) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        boolean eqEnabled = settings.getEqEnabled();
        List eqBands = settings.getEqBands();
        double eqPreampDB = settings.getEqPreampDB();
        boolean eqAutoPreamp = settings.getEqAutoPreamp();
        boolean toneEnabled = settings.getToneEnabled();
        KProperty[] kPropertyArr = AppSettings.$$delegatedProperties;
        return new DspParams(d, eqEnabled, eqBands, eqPreampDB, eqAutoPreamp, toneEnabled, ((Number) settings.bassDB$delegate.getValue(kPropertyArr[30])).doubleValue(), ((Number) settings.trebleDB$delegate.getValue(kPropertyArr[31])).doubleValue(), ((Number) settings.bassFrequency$delegate.getValue(kPropertyArr[32])).doubleValue(), ((Number) settings.trebleFrequency$delegate.getValue(kPropertyArr[33])).doubleValue(), settings.getReverbEnabled(), settings.getReverbEngine(), ((Number) settings.reverbMix$delegate.getValue(kPropertyArr[42])).doubleValue(), ((Number) settings.reverbDamp$delegate.getValue(kPropertyArr[36])).doubleValue(), ((Number) settings.reverbFilter$delegate.getValue(kPropertyArr[37])).doubleValue(), ((Number) settings.reverbFade$delegate.getValue(kPropertyArr[38])).doubleValue(), ((Number) settings.reverbPreDelay$delegate.getValue(kPropertyArr[39])).doubleValue(), ((Number) settings.reverbPreDelayMix$delegate.getValue(kPropertyArr[40])).doubleValue(), ((Number) settings.reverbSize$delegate.getValue(kPropertyArr[41])).doubleValue(), settings.getReverbClarity(), settings.getReverbBassDistance(), ((Number) settings.studioMix$delegate.getValue(kPropertyArr[47])).doubleValue(), settings.getStudioDecay(), ((Number) settings.studioSize$delegate.getValue(kPropertyArr[49])).doubleValue(), settings.getStudioPreDelayMS(), settings.getStudioBassDecay(), settings.getStudioTrebleDecay(), ((Number) settings.studioLowCut$delegate.getValue(kPropertyArr[53])).doubleValue(), ((Number) settings.studioHighCut$delegate.getValue(kPropertyArr[54])).doubleValue(), ((Number) settings.studioDiffusion$delegate.getValue(kPropertyArr[55])).doubleValue(), ((Number) settings.studioModulation$delegate.getValue(kPropertyArr[56])).doubleValue(), settings.getStudioEarly(), ((Number) settings.studioWidth$delegate.getValue(kPropertyArr[58])).doubleValue(), ((Number) settings.studioPresence$delegate.getValue(kPropertyArr[61])).doubleValue(), ((Boolean) settings.studioFreeze$delegate.getValue()).booleanValue(), settings.getSpatialEnabled(), ((Number) settings.spatialAmount$delegate.getValue(kPropertyArr[63])).doubleValue(), ((Number) settings.spatialWidth$delegate.getValue(kPropertyArr[64])).doubleValue(), ((Number) settings.spatialCrossfeed$delegate.getValue(kPropertyArr[65])).doubleValue(), ((Number) settings.spatialDepth$delegate.getValue(kPropertyArr[66])).doubleValue(), ((Number) settings.spatialElevation$delegate.getValue(kPropertyArr[67])).doubleValue(), settings.getStereoWidth(), settings.getBalance(), settings.getMonoDownmix(), ((Boolean) settings.limiterEnabled$delegate.getValue(kPropertyArr[71])).booleanValue(), ((Number) settings.limiterThresholdDB$delegate.getValue(kPropertyArr[72])).doubleValue(), ((Number) settings.limiterReleaseMS$delegate.getValue(kPropertyArr[73])).doubleValue(), settings.getMasterPreampDB());
    }

    public static double maxBoostDB(List bands, double d) {
        Intrinsics.checkNotNullParameter(bands, "bands");
        double d2 = d > 0.0d ? d : 48000.0d;
        ArrayList filters = filters(bands, d2);
        if (filters.isEmpty()) {
            return 0.0d;
        }
        double log10 = Math.log10(20.0d);
        double log102 = Math.log10(20000.0d);
        double d3 = 0.0d;
        for (int i = 0; i < 200; i++) {
            d3 = Math.max(d3, responseDB(Math.pow(10.0d, ((log102 - log10) * (i / 199)) + log10), filters, d2));
        }
        Iterator it = bands.iterator();
        while (it.hasNext()) {
            if (!((EQBand) it.next()).bypass) {
                d3 = Math.max(d3, responseDB(Math.max(20.0f, Math.min(20000.0f, r1.frequency)), filters, d2));
            }
        }
        return Math.max(0.0d, d3);
    }

    public static double responseDB(double d, ArrayList arrayList, double d2) {
        double d3 = 0.0d;
        if (arrayList.isEmpty()) {
            return 0.0d;
        }
        double d4 = d2 > 0.0d ? d2 : 48000.0d;
        double d5 = 2;
        double max = (Math.max(1.0d, Math.min(d, (d4 / d5) * 0.999d)) * 6.283185307179586d) / d4;
        double cos = Math.cos(max);
        double sin = Math.sin(max);
        double d6 = d5 * max;
        double cos2 = Math.cos(d6);
        double sin2 = Math.sin(d6);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Biquad biquad = (Biquad) arrayList.get(i);
            double d7 = biquad.b0;
            int i2 = size;
            double d8 = d3;
            double d9 = biquad.b1;
            double d10 = (d9 * cos) + d7;
            double d11 = biquad.b2;
            double d12 = (d11 * cos2) + d10;
            double d13 = -((d11 * sin2) + (d9 * sin));
            double d14 = biquad.a1;
            double d15 = biquad.a2;
            double d16 = (d15 * cos2) + (d14 * cos) + 1;
            double d17 = -((d15 * sin2) + (d14 * sin));
            double d18 = (d17 * d17) + (d16 * d16);
            double d19 = d18 <= 1.0E-30d ? 1.0d : ((d13 * d13) + (d12 * d12)) / d18;
            d3 = d8 + (d19 > 1.0E-12d ? Math.log10(d19) * 10 : -120.0d);
            i++;
            size = i2;
        }
        return Math.max(-120.0d, d3);
    }
}
