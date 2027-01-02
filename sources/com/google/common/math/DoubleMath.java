package com.google.common.math;

import androidx.compose.foundation.layout.OffsetKt;
import coil.util.Bitmaps;
import java.math.RoundingMode;
import okio.Okio;

/* loaded from: classes.dex */
public abstract class DoubleMath {
    public static final /* synthetic */ int $r8$clinit = 0;

    /* renamed from: com.google.common.math.DoubleMath$1, reason: invalid class name */
    public abstract /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$java$math$RoundingMode;

        static {
            int[] iArr = new int[RoundingMode.values().length];
            $SwitchMap$java$math$RoundingMode = iArr;
            try {
                iArr[RoundingMode.UNNECESSARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[RoundingMode.FLOOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[RoundingMode.CEILING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[RoundingMode.DOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[RoundingMode.UP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[RoundingMode.HALF_EVEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[RoundingMode.HALF_DOWN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    static {
        Math.log(2.0d);
    }

    public static boolean isMathematicalInteger(double d) {
        return Okio.isFinite(d) && (d == 0.0d || 52 - Long.numberOfTrailingZeros(Okio.getSignificand(d)) <= Math.getExponent(d));
    }

    public static boolean isPowerOfTwo(double d) {
        if (d <= 0.0d || !Okio.isFinite(d)) {
            return false;
        }
        long significand = Okio.getSignificand(d);
        return (significand & (significand - 1)) == 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int log2(double d, RoundingMode roundingMode) {
        boolean isPowerOfTwo;
        Bitmaps.checkArgument("x must be positive and finite", d > 0.0d && Okio.isFinite(d));
        int exponent = Math.getExponent(d);
        if (Math.getExponent(d) < -1022) {
            return log2(d * 4.503599627370496E15d, roundingMode) - 52;
        }
        switch (AnonymousClass1.$SwitchMap$java$math$RoundingMode[roundingMode.ordinal()]) {
            case 1:
                if (!isPowerOfTwo(d)) {
                    throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                }
                return !r1 ? exponent + 1 : exponent;
            case 2:
                if (!r1) {
                }
                break;
            case 3:
                r1 = !isPowerOfTwo(d);
                if (!r1) {
                }
                break;
            case 4:
                r1 = exponent < 0;
                isPowerOfTwo = isPowerOfTwo(d);
                r1 &= !isPowerOfTwo;
                if (!r1) {
                }
                break;
            case OffsetKt.Right /* 5 */:
                r1 = exponent >= 0;
                isPowerOfTwo = isPowerOfTwo(d);
                r1 &= !isPowerOfTwo;
                if (!r1) {
                }
                break;
            case OffsetKt.End /* 6 */:
            case 7:
            case 8:
                double longBitsToDouble = Double.longBitsToDouble((Double.doubleToRawLongBits(d) & 4503599627370495L) | 4607182418800017408L);
                if (longBitsToDouble * longBitsToDouble > 2.0d) {
                    r1 = true;
                }
                if (!r1) {
                }
                break;
            default:
                throw new AssertionError();
        }
    }
}
