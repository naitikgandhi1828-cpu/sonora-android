package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.Arrays;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Rgb extends ColorSpace {
    public static final ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0 DoubleIdentity = new ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0(5);
    public final Rgb$eotf$1 eotf;
    public final Rgb$$ExternalSyntheticLambda0 eotfFunc;
    public final DoubleFunction eotfOrig;
    public final float[] inverseTransform;
    public final boolean isSrgb;
    public final float max;
    public final float min;
    public final Rgb$eotf$1 oetf;
    public final Rgb$$ExternalSyntheticLambda0 oetfFunc;
    public final DoubleFunction oetfOrig;
    public final float[] primaries;
    public final TransferParameters transferParameters;
    public final float[] transform;
    public final WhitePoint whitePoint;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0226, code lost:
    
        if (androidx.compose.ui.graphics.colorspace.Illuminant.cross(r3[4] - r3[0], r3[5] - r3[1], r9[4], r9[5]) >= 0.0f) goto L42;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0235  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Rgb(String str, float[] fArr, WhitePoint whitePoint, float[] fArr2, DoubleFunction doubleFunction, DoubleFunction doubleFunction2, float f, float f2, TransferParameters transferParameters, int i) {
        super(i, ColorModel.Rgb, str);
        int i2;
        boolean z;
        int i3 = 0;
        int i4 = 1;
        this.whitePoint = whitePoint;
        this.min = f;
        this.max = f2;
        this.transferParameters = transferParameters;
        this.oetfOrig = doubleFunction;
        this.oetf = new Rgb$eotf$1(this, i4);
        this.oetfFunc = new Rgb$$ExternalSyntheticLambda0(this, i3);
        this.eotfOrig = doubleFunction2;
        this.eotf = new Rgb$eotf$1(this, i3);
        this.eotfFunc = new Rgb$$ExternalSyntheticLambda0(this, i4);
        if (fArr.length != 6 && fArr.length != 9) {
            throw new IllegalArgumentException("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
        }
        if (f >= f2) {
            throw new IllegalArgumentException("Invalid range: min=" + f + ", max=" + f2 + "; min must be strictly < max");
        }
        float[] fArr3 = new float[6];
        if (fArr.length == 9) {
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = f3 + f4 + fArr[2];
            fArr3[0] = f3 / f5;
            fArr3[1] = f4 / f5;
            float f6 = fArr[3];
            float f7 = fArr[4];
            float f8 = f6 + f7 + fArr[5];
            fArr3[2] = f6 / f8;
            fArr3[3] = f7 / f8;
            float f9 = fArr[6];
            float f10 = fArr[7];
            float f11 = f9 + f10 + fArr[8];
            fArr3[4] = f9 / f11;
            fArr3[5] = f10 / f11;
        } else {
            ArraysKt.copyInto$default(6, 6, fArr, fArr3);
        }
        this.primaries = fArr3;
        if (fArr2 == null) {
            float f12 = fArr3[0];
            float f13 = fArr3[1];
            float f14 = fArr3[2];
            float f15 = fArr3[3];
            float f16 = fArr3[4];
            float f17 = fArr3[5];
            float f18 = 1;
            float f19 = (f18 - f12) / f13;
            float f20 = (f18 - f14) / f15;
            float f21 = (f18 - f16) / f17;
            float f22 = whitePoint.x;
            float f23 = whitePoint.y;
            float f24 = (f18 - f22) / f23;
            float f25 = f12 / f13;
            float f26 = (f14 / f15) - f25;
            float f27 = (f22 / f23) - f25;
            float f28 = f20 - f19;
            float f29 = (f16 / f17) - f25;
            float f30 = (((f24 - f19) * f26) - (f27 * f28)) / (((f21 - f19) * f26) - (f28 * f29));
            float f31 = (f27 - (f29 * f30)) / f26;
            float f32 = (1.0f - f31) - f30;
            float f33 = f32 / f13;
            float f34 = f31 / f15;
            float f35 = f30 / f17;
            this.transform = new float[]{f33 * f12, f32, ((1.0f - f12) - f13) * f33, f34 * f14, f31, ((1.0f - f14) - f15) * f34, f35 * f16, f30, ((1.0f - f16) - f17) * f35};
        } else {
            if (fArr2.length != 9) {
                throw new IllegalArgumentException("Transform must have 9 entries! Has " + fArr2.length);
            }
            this.transform = fArr2;
        }
        this.inverseTransform = Illuminant.inverse3x3(this.transform);
        float area = Illuminant.area(fArr3);
        float[] fArr4 = ColorSpaces.SrgbPrimaries;
        if (area / Illuminant.area(ColorSpaces.Ntsc1953Primaries) > 0.9f) {
            float[] fArr5 = ColorSpaces.SrgbPrimaries;
            float f36 = fArr3[0];
            float f37 = fArr5[0];
            float f38 = fArr3[1];
            float f39 = fArr5[1];
            float f40 = fArr3[2] - fArr5[2];
            float f41 = fArr3[3] - fArr5[3];
            float f42 = fArr3[4];
            float f43 = fArr5[4];
            float f44 = fArr3[5];
            float f45 = fArr5[5];
            float[] fArr6 = {f36 - f37, f38 - f39, f40, f41, f42 - f43, f44 - f45};
            if (Illuminant.cross(fArr6[0], fArr6[1], f37 - f43, f39 - f45) >= 0.0f) {
                if (Illuminant.cross(fArr5[0] - fArr5[2], fArr5[1] - fArr5[3], fArr6[0], fArr6[1]) >= 0.0f && Illuminant.cross(fArr6[2], fArr6[3], fArr5[2] - fArr5[0], fArr5[3] - fArr5[1]) >= 0.0f && Illuminant.cross(fArr5[2] - fArr5[4], fArr5[3] - fArr5[5], fArr6[2], fArr6[3]) >= 0.0f && Illuminant.cross(fArr6[4], fArr6[5], fArr5[4] - fArr5[2], fArr5[5] - fArr5[3]) >= 0.0f) {
                    i2 = 0;
                } else {
                    i2 = 0;
                }
                int i5 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i != 0) {
                    z = 1;
                } else {
                    float[] fArr7 = ColorSpaces.SrgbPrimaries;
                    if (fArr3 != fArr7) {
                        for (int i6 = i2; i6 < 6; i6++) {
                            if (Float.compare(fArr3[i6], fArr7[i6]) != 0 && Math.abs(fArr3[i6] - fArr7[i6]) > 0.001f) {
                                break;
                            }
                        }
                    }
                    if (Illuminant.compare(whitePoint, Illuminant.D65) && f == 0.0f && f2 == 1.0f) {
                        float[] fArr8 = ColorSpaces.SrgbPrimaries;
                        Rgb rgb = ColorSpaces.Srgb;
                        for (double d = 0.0d; d <= 1.0d; d += 0.00392156862745098d) {
                            if (Math.abs(doubleFunction.invoke(d) - rgb.oetfOrig.invoke(d)) <= 0.001d && Math.abs(doubleFunction2.invoke(d) - rgb.eotfOrig.invoke(d)) <= 0.001d) {
                            }
                        }
                        z = 1;
                    }
                    z = i2;
                }
                this.isSrgb = z;
            }
        }
        i2 = 0;
        int i52 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        if (i != 0) {
        }
        this.isSrgb = z;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Rgb.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        Rgb rgb = (Rgb) obj;
        if (Float.compare(rgb.min, this.min) != 0 || Float.compare(rgb.max, this.max) != 0 || !Intrinsics.areEqual(this.whitePoint, rgb.whitePoint) || !Arrays.equals(this.primaries, rgb.primaries)) {
            return false;
        }
        TransferParameters transferParameters = rgb.transferParameters;
        TransferParameters transferParameters2 = this.transferParameters;
        if (transferParameters2 != null) {
            return Intrinsics.areEqual(transferParameters2, transferParameters);
        }
        if (transferParameters == null) {
            return true;
        }
        if (Intrinsics.areEqual(this.oetfOrig, rgb.oetfOrig)) {
            return Intrinsics.areEqual(this.eotfOrig, rgb.eotfOrig);
        }
        return false;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float getMaxValue(int i) {
        return this.max;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float getMinValue(int i) {
        return this.min;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final int hashCode() {
        int hashCode = (Arrays.hashCode(this.primaries) + ((this.whitePoint.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f = this.min;
        int floatToIntBits = (hashCode + (f == 0.0f ? 0 : Float.floatToIntBits(f))) * 31;
        float f2 = this.max;
        int floatToIntBits2 = (floatToIntBits + (f2 == 0.0f ? 0 : Float.floatToIntBits(f2))) * 31;
        TransferParameters transferParameters = this.transferParameters;
        int hashCode2 = floatToIntBits2 + (transferParameters != null ? transferParameters.hashCode() : 0);
        if (transferParameters != null) {
            return hashCode2;
        }
        return this.eotfOrig.hashCode() + ((this.oetfOrig.hashCode() + (hashCode2 * 31)) * 31);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final boolean isSrgb() {
        return this.isSrgb;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final long toXy$ui_graphics_release(float f, float f2, float f3) {
        double d = f;
        Rgb$$ExternalSyntheticLambda0 rgb$$ExternalSyntheticLambda0 = this.eotfFunc;
        float invoke = (float) rgb$$ExternalSyntheticLambda0.invoke(d);
        float invoke2 = (float) rgb$$ExternalSyntheticLambda0.invoke(f2);
        float invoke3 = (float) rgb$$ExternalSyntheticLambda0.invoke(f3);
        float[] fArr = this.transform;
        float f4 = (fArr[6] * invoke3) + (fArr[3] * invoke2) + (fArr[0] * invoke);
        float f5 = (fArr[7] * invoke3) + (fArr[4] * invoke2) + (fArr[1] * invoke);
        return (Float.floatToRawIntBits(f4) << 32) | (4294967295L & Float.floatToRawIntBits(f5));
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float toZ$ui_graphics_release(float f, float f2, float f3) {
        double d = f;
        Rgb$$ExternalSyntheticLambda0 rgb$$ExternalSyntheticLambda0 = this.eotfFunc;
        float invoke = (float) rgb$$ExternalSyntheticLambda0.invoke(d);
        float invoke2 = (float) rgb$$ExternalSyntheticLambda0.invoke(f2);
        float invoke3 = (float) rgb$$ExternalSyntheticLambda0.invoke(f3);
        float[] fArr = this.transform;
        return (fArr[8] * invoke3) + (fArr[5] * invoke2) + (fArr[2] * invoke);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    /* renamed from: xyzaToColor-JlNiLsg$ui_graphics_release */
    public final long mo361xyzaToColorJlNiLsg$ui_graphics_release(float f, float f2, float f3, float f4, ColorSpace colorSpace) {
        float[] fArr = this.inverseTransform;
        float f5 = (fArr[6] * f3) + (fArr[3] * f2) + (fArr[0] * f);
        float f6 = (fArr[7] * f3) + (fArr[4] * f2) + (fArr[1] * f);
        float f7 = (fArr[8] * f3) + (fArr[5] * f2) + (fArr[2] * f);
        Rgb$$ExternalSyntheticLambda0 rgb$$ExternalSyntheticLambda0 = this.oetfFunc;
        return ColorKt.Color((float) rgb$$ExternalSyntheticLambda0.invoke(f5), (float) rgb$$ExternalSyntheticLambda0.invoke(f6), (float) rgb$$ExternalSyntheticLambda0.invoke(f7), f4, colorSpace);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Rgb(String str, float[] fArr, WhitePoint whitePoint, final TransferParameters transferParameters, int i) {
        this(str, fArr, whitePoint, null, r6, r0, 0.0f, 1.0f, transferParameters, i);
        DoubleFunction doubleFunction;
        DoubleFunction doubleFunction2;
        double d = transferParameters.e;
        double d2 = transferParameters.f;
        if (d == 0.0d && d2 == 0.0d) {
            final int i2 = 0;
            doubleFunction = new DoubleFunction() { // from class: androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda5
                @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
                public final double invoke(double d3) {
                    switch (i2) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            TransferParameters transferParameters2 = transferParameters;
                            double d4 = transferParameters2.d;
                            double d5 = transferParameters2.c;
                            return d3 >= d4 * d5 ? (Math.pow(d3, 1.0d / transferParameters2.gamma) - transferParameters2.b) / transferParameters2.a : d3 / d5;
                        case 1:
                            TransferParameters transferParameters3 = transferParameters;
                            double d6 = transferParameters3.a;
                            double d7 = transferParameters3.d;
                            double d8 = transferParameters3.c;
                            return d3 >= d7 * d8 ? (Math.pow(d3 - transferParameters3.e, 1.0d / transferParameters3.gamma) - transferParameters3.b) / d6 : (d3 - transferParameters3.f) / d8;
                        case 2:
                            TransferParameters transferParameters4 = transferParameters;
                            return d3 >= transferParameters4.d ? Math.pow((transferParameters4.a * d3) + transferParameters4.b, transferParameters4.gamma) : transferParameters4.c * d3;
                        default:
                            TransferParameters transferParameters5 = transferParameters;
                            return d3 >= transferParameters5.d ? Math.pow((transferParameters5.a * d3) + transferParameters5.b, transferParameters5.gamma) + transferParameters5.e : (transferParameters5.c * d3) + transferParameters5.f;
                    }
                }
            };
        } else {
            final int i3 = 1;
            doubleFunction = new DoubleFunction() { // from class: androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda5
                @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
                public final double invoke(double d3) {
                    switch (i3) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            TransferParameters transferParameters2 = transferParameters;
                            double d4 = transferParameters2.d;
                            double d5 = transferParameters2.c;
                            return d3 >= d4 * d5 ? (Math.pow(d3, 1.0d / transferParameters2.gamma) - transferParameters2.b) / transferParameters2.a : d3 / d5;
                        case 1:
                            TransferParameters transferParameters3 = transferParameters;
                            double d6 = transferParameters3.a;
                            double d7 = transferParameters3.d;
                            double d8 = transferParameters3.c;
                            return d3 >= d7 * d8 ? (Math.pow(d3 - transferParameters3.e, 1.0d / transferParameters3.gamma) - transferParameters3.b) / d6 : (d3 - transferParameters3.f) / d8;
                        case 2:
                            TransferParameters transferParameters4 = transferParameters;
                            return d3 >= transferParameters4.d ? Math.pow((transferParameters4.a * d3) + transferParameters4.b, transferParameters4.gamma) : transferParameters4.c * d3;
                        default:
                            TransferParameters transferParameters5 = transferParameters;
                            return d3 >= transferParameters5.d ? Math.pow((transferParameters5.a * d3) + transferParameters5.b, transferParameters5.gamma) + transferParameters5.e : (transferParameters5.c * d3) + transferParameters5.f;
                    }
                }
            };
        }
        DoubleFunction doubleFunction3 = doubleFunction;
        if (d == 0.0d && d2 == 0.0d) {
            final int i4 = 2;
            doubleFunction2 = new DoubleFunction() { // from class: androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda5
                @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
                public final double invoke(double d3) {
                    switch (i4) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            TransferParameters transferParameters2 = transferParameters;
                            double d4 = transferParameters2.d;
                            double d5 = transferParameters2.c;
                            return d3 >= d4 * d5 ? (Math.pow(d3, 1.0d / transferParameters2.gamma) - transferParameters2.b) / transferParameters2.a : d3 / d5;
                        case 1:
                            TransferParameters transferParameters3 = transferParameters;
                            double d6 = transferParameters3.a;
                            double d7 = transferParameters3.d;
                            double d8 = transferParameters3.c;
                            return d3 >= d7 * d8 ? (Math.pow(d3 - transferParameters3.e, 1.0d / transferParameters3.gamma) - transferParameters3.b) / d6 : (d3 - transferParameters3.f) / d8;
                        case 2:
                            TransferParameters transferParameters4 = transferParameters;
                            return d3 >= transferParameters4.d ? Math.pow((transferParameters4.a * d3) + transferParameters4.b, transferParameters4.gamma) : transferParameters4.c * d3;
                        default:
                            TransferParameters transferParameters5 = transferParameters;
                            return d3 >= transferParameters5.d ? Math.pow((transferParameters5.a * d3) + transferParameters5.b, transferParameters5.gamma) + transferParameters5.e : (transferParameters5.c * d3) + transferParameters5.f;
                    }
                }
            };
        } else {
            final int i5 = 3;
            doubleFunction2 = new DoubleFunction() { // from class: androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda5
                @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
                public final double invoke(double d3) {
                    switch (i5) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            TransferParameters transferParameters2 = transferParameters;
                            double d4 = transferParameters2.d;
                            double d5 = transferParameters2.c;
                            return d3 >= d4 * d5 ? (Math.pow(d3, 1.0d / transferParameters2.gamma) - transferParameters2.b) / transferParameters2.a : d3 / d5;
                        case 1:
                            TransferParameters transferParameters3 = transferParameters;
                            double d6 = transferParameters3.a;
                            double d7 = transferParameters3.d;
                            double d8 = transferParameters3.c;
                            return d3 >= d7 * d8 ? (Math.pow(d3 - transferParameters3.e, 1.0d / transferParameters3.gamma) - transferParameters3.b) / d6 : (d3 - transferParameters3.f) / d8;
                        case 2:
                            TransferParameters transferParameters4 = transferParameters;
                            return d3 >= transferParameters4.d ? Math.pow((transferParameters4.a * d3) + transferParameters4.b, transferParameters4.gamma) : transferParameters4.c * d3;
                        default:
                            TransferParameters transferParameters5 = transferParameters;
                            return d3 >= transferParameters5.d ? Math.pow((transferParameters5.a * d3) + transferParameters5.b, transferParameters5.gamma) + transferParameters5.e : (transferParameters5.c * d3) + transferParameters5.f;
                    }
                }
            };
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Rgb(String str, float[] fArr, WhitePoint whitePoint, final double d, float f, float f2, int i) {
        this(str, fArr, whitePoint, null, r11, r3, f, f2, new TransferParameters(d, 1.0d, 0.0d, 0.0d, 0.0d), i);
        DoubleFunction doubleFunction;
        DoubleFunction doubleFunction2 = DoubleIdentity;
        if (d == 1.0d) {
            doubleFunction = doubleFunction2;
        } else {
            final int i2 = 0;
            doubleFunction = new DoubleFunction() { // from class: androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda3
                @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
                public final double invoke(double d2) {
                    switch (i2) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, 1.0d / d);
                        default:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, d);
                    }
                }
            };
        }
        if (d != 1.0d) {
            final int i3 = 1;
            doubleFunction2 = new DoubleFunction() { // from class: androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda3
                @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
                public final double invoke(double d2) {
                    switch (i3) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, 1.0d / d);
                        default:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, d);
                    }
                }
            };
        }
    }
}
