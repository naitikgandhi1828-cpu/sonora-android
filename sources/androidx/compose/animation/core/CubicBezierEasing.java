package androidx.compose.animation.core;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.util.MathHelpersKt;

/* loaded from: classes.dex */
public final class CubicBezierEasing implements Easing {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float max;
    public final float min;

    public CubicBezierEasing(float f, float f2, float f3, float f4) {
        int writeValidRootInUnitRange;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        if (Float.isNaN(f) || Float.isNaN(f2) || Float.isNaN(f3) || Float.isNaN(f4)) {
            throw new IllegalArgumentException("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: " + f + ", " + f2 + ", " + f3 + ", " + f4 + '.');
        }
        float[] fArr = new float[5];
        float f5 = (f2 - 0.0f) * 3.0f;
        float f6 = (f4 - f2) * 3.0f;
        float f7 = (1.0f - f4) * 3.0f;
        double d = f5;
        double d2 = f6;
        double d3 = f7;
        double d4 = d2 * 2.0d;
        double d5 = (d - d4) + d3;
        if (d5 == 0.0d) {
            writeValidRootInUnitRange = d2 == d3 ? 0 : ColorKt.writeValidRootInUnitRange((float) ((d4 - d3) / (d4 - (d3 * 2.0d))), fArr, 0);
        } else {
            double d6 = -Math.sqrt((d2 * d2) - (d3 * d));
            double d7 = (-d) + d2;
            int writeValidRootInUnitRange2 = ColorKt.writeValidRootInUnitRange((float) ((-(d6 + d7)) / d5), fArr, 0);
            writeValidRootInUnitRange = ColorKt.writeValidRootInUnitRange((float) ((d6 - d7) / d5), fArr, writeValidRootInUnitRange2) + writeValidRootInUnitRange2;
            if (writeValidRootInUnitRange > 1) {
                float f8 = fArr[0];
                float f9 = fArr[1];
                if (f8 > f9) {
                    fArr[0] = f9;
                    fArr[1] = f8;
                } else if (f8 == f9) {
                    writeValidRootInUnitRange--;
                }
            }
        }
        float f10 = (f6 - f5) * 2.0f;
        int writeValidRootInUnitRange3 = ColorKt.writeValidRootInUnitRange((-f10) / (((f7 - f6) * 2.0f) - f10), fArr, writeValidRootInUnitRange) + writeValidRootInUnitRange;
        float min = Math.min(0.0f, 1.0f);
        float max = Math.max(0.0f, 1.0f);
        for (int i = 0; i < writeValidRootInUnitRange3; i++) {
            float f11 = fArr[i];
            float f12 = (((((((((f2 - f4) * 3.0f) + 1.0f) - 0.0f) * f11) + (((f4 - (f2 * 2.0f)) + 0.0f) * 3.0f)) * f11) + f5) * f11) + 0.0f;
            min = Math.min(min, f12);
            max = Math.max(max, f12);
        }
        long floatToRawIntBits = (Float.floatToRawIntBits(min) << 32) | (Float.floatToRawIntBits(max) & 4294967295L);
        this.min = Float.intBitsToFloat((int) (floatToRawIntBits >> 32));
        this.max = Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof CubicBezierEasing) {
            CubicBezierEasing cubicBezierEasing = (CubicBezierEasing) obj;
            if (this.a == cubicBezierEasing.a && this.b == cubicBezierEasing.b && this.c == cubicBezierEasing.c && this.d == cubicBezierEasing.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + Scale$$ExternalSyntheticOutline0.m(this.c, Scale$$ExternalSyntheticOutline0.m(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CubicBezierEasing(a=");
        sb.append(this.a);
        sb.append(", b=");
        sb.append(this.b);
        sb.append(", c=");
        sb.append(this.c);
        sb.append(", d=");
        return Scale$$ExternalSyntheticOutline0.m(sb, this.d, ')');
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x01e7, code lost:
    
        if (r2 >= (-8.34465E-7f)) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01f3, code lost:
    
        if (r2 <= 1.0000008f) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0213, code lost:
    
        if (r2 >= (-8.34465E-7f)) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0215, code lost:
    
        r2 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0220, code lost:
    
        if (r2 <= 1.0000008f) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0071, code lost:
    
        if (r2 >= (-8.34465E-7f)) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0073, code lost:
    
        r2 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0080, code lost:
    
        if (r2 <= 1.0000008f) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0082, code lost:
    
        r2 = 1.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c9, code lost:
    
        if (r2 >= (-8.34465E-7f)) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d4, code lost:
    
        if (r2 <= 1.0000008f) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x019f, code lost:
    
        if (r2 >= (-8.34465E-7f)) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01ab, code lost:
    
        if (r2 <= 1.0000008f) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0188  */
    @Override // androidx.compose.animation.core.Easing
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float transform(float f) {
        float fastCbrt;
        float cos;
        boolean isNaN;
        if (f <= 0.0f || f >= 1.0f) {
            return f;
        }
        float f2 = this.a;
        float f3 = this.c;
        float f4 = f3 - f;
        double d = 0.0f - f;
        double d2 = ((d - ((f2 - f) * 2.0d)) + f4) * 3.0d;
        double d3 = (r6 - r4) * 3.0d;
        double d4 = ((r6 - f4) * 3.0d) + (-r4) + (1.0f - f);
        float f5 = Float.NaN;
        if (Math.abs(d4 - 0.0d) >= 1.0E-7d) {
            double d5 = d2 / d4;
            double d6 = d3 / d4;
            double d7 = ((d6 * 3.0d) - (d5 * d5)) / 9.0d;
            double d8 = (((d / d4) * 27.0d) + ((((2.0d * d5) * d5) * d5) - ((9.0d * d5) * d6))) / 54.0d;
            double d9 = d7 * d7 * d7;
            double d10 = (d8 * d8) + d9;
            double d11 = d5 / 3.0d;
            if (d10 < 0.0d) {
                double sqrt = Math.sqrt(-d9);
                double d12 = (-d8) / sqrt;
                if (d12 < -1.0d) {
                    d12 = -1.0d;
                }
                if (d12 > 1.0d) {
                    d12 = 1.0d;
                }
                double acos = Math.acos(d12);
                double fastCbrt2 = MathHelpersKt.fastCbrt((float) sqrt) * 2.0f;
                cos = (float) ((Math.cos(acos / 3.0d) * fastCbrt2) - d11);
                if (cos < 0.0f) {
                    if (cos >= -8.34465E-7f) {
                        cos = 0.0f;
                        if (Float.isNaN(cos)) {
                            cos = (float) ((Math.cos((6.283185307179586d + acos) / 3.0d) * fastCbrt2) - d11);
                            if (cos < 0.0f) {
                                if (cos >= -8.34465E-7f) {
                                    cos = 0.0f;
                                    if (Float.isNaN(cos)) {
                                        fastCbrt = (float) ((Math.cos((acos + 12.566370614359172d) / 3.0d) * fastCbrt2) - d11);
                                        if (fastCbrt >= 0.0f) {
                                            if (fastCbrt > 1.0f) {
                                            }
                                            f5 = fastCbrt;
                                            isNaN = Float.isNaN(f5);
                                            float f6 = this.d;
                                            float f7 = this.b;
                                            if (!isNaN) {
                                            }
                                        }
                                        fastCbrt = Float.NaN;
                                        f5 = fastCbrt;
                                        isNaN = Float.isNaN(f5);
                                        float f62 = this.d;
                                        float f72 = this.b;
                                        if (!isNaN) {
                                        }
                                    }
                                }
                                cos = Float.NaN;
                                if (Float.isNaN(cos)) {
                                }
                            } else {
                                if (cos > 1.0f) {
                                    if (cos <= 1.0000008f) {
                                        cos = 1.0f;
                                    }
                                    cos = Float.NaN;
                                }
                                if (Float.isNaN(cos)) {
                                }
                            }
                        }
                        f5 = cos;
                        isNaN = Float.isNaN(f5);
                        float f622 = this.d;
                        float f722 = this.b;
                        if (!isNaN) {
                        }
                    }
                    cos = Float.NaN;
                    if (Float.isNaN(cos)) {
                    }
                    f5 = cos;
                    isNaN = Float.isNaN(f5);
                    float f6222 = this.d;
                    float f7222 = this.b;
                    if (!isNaN) {
                    }
                } else {
                    if (cos > 1.0f) {
                        if (cos <= 1.0000008f) {
                            cos = 1.0f;
                        }
                        cos = Float.NaN;
                    }
                    if (Float.isNaN(cos)) {
                    }
                    f5 = cos;
                    isNaN = Float.isNaN(f5);
                    float f62222 = this.d;
                    float f72222 = this.b;
                    if (!isNaN) {
                    }
                }
            } else if (d10 == 0.0d) {
                float f8 = -MathHelpersKt.fastCbrt((float) d8);
                float f9 = (float) d11;
                float f10 = (f8 * 2.0f) - f9;
                if (f10 < 0.0f) {
                    if (f10 >= -8.34465E-7f) {
                        f10 = 0.0f;
                        if (Float.isNaN(f10)) {
                            fastCbrt = (-f8) - f9;
                            if (fastCbrt >= 0.0f) {
                                if (fastCbrt > 1.0f) {
                                }
                            }
                            fastCbrt = Float.NaN;
                        } else {
                            f5 = f10;
                            isNaN = Float.isNaN(f5);
                            float f622222 = this.d;
                            float f722222 = this.b;
                            if (!isNaN) {
                            }
                        }
                    }
                    f10 = Float.NaN;
                    if (Float.isNaN(f10)) {
                    }
                } else {
                    if (f10 > 1.0f) {
                        if (f10 <= 1.0000008f) {
                            f10 = 1.0f;
                        }
                        f10 = Float.NaN;
                    }
                    if (Float.isNaN(f10)) {
                    }
                }
                f5 = fastCbrt;
                isNaN = Float.isNaN(f5);
                float f6222222 = this.d;
                float f7222222 = this.b;
                if (!isNaN) {
                }
            } else {
                double sqrt2 = Math.sqrt(d10);
                fastCbrt = (float) ((MathHelpersKt.fastCbrt((float) ((-d8) + sqrt2)) - MathHelpersKt.fastCbrt((float) (d8 + sqrt2))) - d11);
                float f11 = 0.0f;
                if (fastCbrt >= 0.0f) {
                    f11 = 1.0f;
                    if (fastCbrt > 1.0f) {
                    }
                }
                f5 = fastCbrt;
                isNaN = Float.isNaN(f5);
                float f62222222 = this.d;
                float f72222222 = this.b;
                if (!isNaN) {
                }
            }
        } else {
            if (Math.abs(d2 - 0.0d) < 1.0E-7d) {
                if (Math.abs(d3 - 0.0d) >= 1.0E-7d) {
                    fastCbrt = (float) ((-d) / d3);
                    if (fastCbrt >= 0.0f) {
                        if (fastCbrt > 1.0f) {
                        }
                        f5 = fastCbrt;
                    }
                    fastCbrt = Float.NaN;
                    f5 = fastCbrt;
                }
                isNaN = Float.isNaN(f5);
                float f622222222 = this.d;
                float f722222222 = this.b;
                if (!isNaN) {
                    float f12 = ((((((f722222222 - f622222222) + 0.33333334f) * f5) + (f622222222 - (2.0f * f722222222))) * f5) + f722222222) * 3.0f * f5;
                    float f13 = this.min;
                    if (f12 < f13) {
                        f12 = f13;
                    }
                    float f14 = this.max;
                    return f12 > f14 ? f14 : f12;
                }
                throw new IllegalArgumentException("The cubic curve with parameters (" + f2 + ", " + f722222222 + ", " + f3 + ", " + f622222222 + ") has no solution at " + f);
            }
            double sqrt3 = Math.sqrt((d3 * d3) - ((4.0d * d2) * d));
            double d13 = d2 * 2.0d;
            cos = (float) ((sqrt3 - d3) / d13);
            if (cos < 0.0f) {
                if (cos >= -8.34465E-7f) {
                    cos = 0.0f;
                    if (Float.isNaN(cos)) {
                        fastCbrt = (float) (((-d3) - sqrt3) / d13);
                        if (fastCbrt >= 0.0f) {
                            if (fastCbrt > 1.0f) {
                            }
                        }
                        fastCbrt = Float.NaN;
                    }
                    f5 = cos;
                    isNaN = Float.isNaN(f5);
                    float f6222222222 = this.d;
                    float f7222222222 = this.b;
                    if (!isNaN) {
                    }
                }
                cos = Float.NaN;
                if (Float.isNaN(cos)) {
                }
                f5 = cos;
                isNaN = Float.isNaN(f5);
                float f62222222222 = this.d;
                float f72222222222 = this.b;
                if (!isNaN) {
                }
            } else {
                if (cos > 1.0f) {
                    if (cos <= 1.0000008f) {
                        cos = 1.0f;
                    }
                    cos = Float.NaN;
                }
                if (Float.isNaN(cos)) {
                }
                f5 = cos;
                isNaN = Float.isNaN(f5);
                float f622222222222 = this.d;
                float f722222222222 = this.b;
                if (!isNaN) {
                }
            }
            f5 = fastCbrt;
            isNaN = Float.isNaN(f5);
            float f6222222222222 = this.d;
            float f7222222222222 = this.b;
            if (!isNaN) {
            }
        }
    }
}
