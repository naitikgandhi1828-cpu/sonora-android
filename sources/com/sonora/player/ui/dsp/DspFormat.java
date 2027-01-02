package com.sonora.player.ui.dsp;

import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class DspFormat {
    public static final DspFormat INSTANCE = new DspFormat();

    public static String fixed(double d, int i, boolean z) {
        if (Double.isNaN(d)) {
            return "nan";
        }
        String str = (d < 0.0d || (d == 0.0d && 1.0d / d < 0.0d)) ? "-" : z ? "+" : "";
        return Double.isInfinite(d) ? str.concat("inf") : ErrorCode$EnumUnboxingLocalUtility.m$1(str, new BigDecimal(Math.abs(d)).setScale(i, RoundingMode.HALF_EVEN).toPlainString());
    }

    public static String sampleRate(double d) {
        return ((Double.isInfinite(d) || Double.isNaN(d)) ? 0L : (long) d) + " Hz";
    }

    public static String signedDB(double d) {
        return ErrorCode$EnumUnboxingLocalUtility.m$1(fixed(d, 1, true), " dB");
    }

    public final String frequencyLabel(float f) {
        if (f < 1000.0f) {
            return fixed(f, 0, false);
        }
        return StringsKt__StringsJVMKt.replace(fixed(f / 1000, 1, false) + "k", ".0k", "k", false);
    }

    public final String kilohertz(double d) {
        return ErrorCode$EnumUnboxingLocalUtility.m$1(fixed(d / 1000, 1, false), " kHz");
    }

    public final String milliseconds(double d) {
        return ErrorCode$EnumUnboxingLocalUtility.m$1(fixed(d, 0, false), " ms");
    }

    public final String percent(double d) {
        return ErrorCode$EnumUnboxingLocalUtility.m$1(fixed(d, 0, false), "%");
    }

    public final String percentOfOne(double d) {
        return ErrorCode$EnumUnboxingLocalUtility.m$1(fixed(d * 100, 0, false), "%");
    }

    public final String seconds(double d) {
        if (d < 1.0d) {
            return ErrorCode$EnumUnboxingLocalUtility.m$1(fixed(d * 1000, 0, false), " ms");
        }
        return ErrorCode$EnumUnboxingLocalUtility.m$1(fixed(d, d < 10.0d ? 2 : 1, false), " s");
    }

    public final String times(double d) {
        return ErrorCode$EnumUnboxingLocalUtility.m$1(fixed(d, 2, false), "×");
    }
}
