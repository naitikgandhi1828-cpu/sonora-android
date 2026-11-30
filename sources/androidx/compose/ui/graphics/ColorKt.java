package androidx.compose.ui.graphics;

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.util.DisplayMetrics;
import androidx.collection.internal.Lock;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.colorspace.ColorModel;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.graphics.colorspace.Rgb;
import androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda0;
import androidx.compose.ui.unit.IntRect;
import coil.network.HttpException;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import okhttp3.Dispatcher;

/* loaded from: classes.dex */
public abstract class ColorKt {
    public static final Lock RectangleShape = new Lock(6, false);

    public static final AndroidCanvas Canvas(AndroidImageBitmap androidImageBitmap) {
        android.graphics.Canvas canvas = AndroidCanvas_androidKt.EmptyCanvas;
        AndroidCanvas androidCanvas = new AndroidCanvas();
        androidCanvas.internalCanvas = new android.graphics.Canvas(androidImageBitmap.bitmap);
        return androidCanvas;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long Color(float f, float f2, float f3, float f4, ColorSpace colorSpace) {
        int i;
        int i2;
        int i3;
        float minValue;
        float maxValue;
        int i4;
        int i5;
        int i6;
        int i7;
        float minValue2;
        float maxValue2;
        int i8;
        int i9;
        int i10;
        int i11 = 31;
        if (colorSpace.isSrgb()) {
            float f5 = f4 < 0.0f ? 0.0f : f4;
            if (f5 > 1.0f) {
                f5 = 1.0f;
            }
            int i12 = ((int) ((f5 * 255.0f) + 0.5f)) << 24;
            float f6 = f < 0.0f ? 0.0f : f;
            if (f6 > 1.0f) {
                f6 = 1.0f;
            }
            int i13 = i12 | (((int) ((f6 * 255.0f) + 0.5f)) << 16);
            float f7 = f2 < 0.0f ? 0.0f : f2;
            if (f7 > 1.0f) {
                f7 = 1.0f;
            }
            int i14 = i13 | (((int) ((f7 * 255.0f) + 0.5f)) << 8);
            long j = (i14 | ((int) ((((f3 >= 0.0f ? f3 : 0.0f) <= 1.0f ? r8 : 1.0f) * 255.0f) + 0.5f))) << 32;
            int i15 = Color.$r8$clinit;
            return j;
        }
        int i16 = ColorModel.$r8$clinit;
        if (((int) (colorSpace.model >> 32)) != 3) {
            throw new IllegalArgumentException("Color only works with ColorSpaces with 3 components");
        }
        int i17 = colorSpace.id;
        if (i17 == -1) {
            throw new IllegalArgumentException("Unknown color space, please use a color space in ColorSpaces");
        }
        float minValue3 = colorSpace.getMinValue(0);
        float maxValue3 = colorSpace.getMaxValue(0);
        if (f >= minValue3) {
            minValue3 = f;
        }
        if (minValue3 <= maxValue3) {
            maxValue3 = minValue3;
        }
        int floatToRawIntBits = Float.floatToRawIntBits(maxValue3);
        int i18 = floatToRawIntBits >>> 31;
        int i19 = (floatToRawIntBits >>> 23) & 255;
        int i20 = floatToRawIntBits & 8388607;
        if (i19 == 255) {
            i2 = i20 != 0 ? 512 : 0;
            i = 31;
        } else {
            i = i19 - 112;
            if (i >= 31) {
                i = 49;
                i2 = 0;
            } else if (i <= 0) {
                if (i >= -10) {
                    int i21 = (i20 | 8388608) >> (1 - i);
                    if ((i21 & 4096) != 0) {
                        i21 += 8192;
                    }
                    i2 = i21 >> 13;
                } else {
                    i2 = 0;
                }
                i = 0;
            } else {
                int i22 = i20 >> 13;
                if ((floatToRawIntBits & 4096) != 0) {
                    i3 = (((i << 10) | i22) + 1) | (i18 << 15);
                    short s = (short) i3;
                    minValue = colorSpace.getMinValue(1);
                    maxValue = colorSpace.getMaxValue(1);
                    if (f2 >= minValue) {
                        minValue = f2;
                    }
                    if (minValue <= maxValue) {
                        maxValue = minValue;
                    }
                    int floatToRawIntBits2 = Float.floatToRawIntBits(maxValue);
                    int i23 = floatToRawIntBits2 >>> 31;
                    i4 = (floatToRawIntBits2 >>> 23) & 255;
                    int i24 = floatToRawIntBits2 & 8388607;
                    if (i4 != 255) {
                        i6 = i24 != 0 ? 512 : 0;
                        i5 = 31;
                    } else {
                        i5 = i4 - 112;
                        if (i5 >= 31) {
                            i5 = 49;
                            i6 = 0;
                        } else if (i5 <= 0) {
                            if (i5 >= -10) {
                                int i25 = (i24 | 8388608) >> (1 - i5);
                                if ((i25 & 4096) != 0) {
                                    i25 += 8192;
                                }
                                i6 = i25 >> 13;
                            } else {
                                i6 = 0;
                            }
                            i5 = 0;
                        } else {
                            int i26 = i24 >> 13;
                            if ((floatToRawIntBits2 & 4096) != 0) {
                                i7 = (((i5 << 10) | i26) + 1) | (i23 << 15);
                                short s2 = (short) i7;
                                minValue2 = colorSpace.getMinValue(2);
                                maxValue2 = colorSpace.getMaxValue(2);
                                if (f3 >= minValue2) {
                                    minValue2 = f3;
                                }
                                if (minValue2 <= maxValue2) {
                                    maxValue2 = minValue2;
                                }
                                int floatToRawIntBits3 = Float.floatToRawIntBits(maxValue2);
                                int i27 = floatToRawIntBits3 >>> 31;
                                i8 = (floatToRawIntBits3 >>> 23) & 255;
                                int i28 = 8388607 & floatToRawIntBits3;
                                if (i8 == 255) {
                                    if (i28 != 0) {
                                        i9 = 512;
                                        i10 = (i27 << 15) | (i11 << 10) | i9;
                                        short s3 = (short) i10;
                                        long j2 = ((((int) ((((f4 >= 0.0f ? f4 : 0.0f) <= 1.0f ? r8 : 1.0f) * 1023.0f) + 0.5f)) & 1023) << 6) | ((s & 65535) << 48) | ((s2 & 65535) << 32) | ((s3 & 65535) << 16) | (i17 & 63);
                                        int i29 = Color.$r8$clinit;
                                        return j2;
                                    }
                                    i9 = 0;
                                    i10 = (i27 << 15) | (i11 << 10) | i9;
                                    short s32 = (short) i10;
                                    if (f4 >= 0.0f) {
                                    }
                                    long j22 = ((((int) ((((f4 >= 0.0f ? f4 : 0.0f) <= 1.0f ? r8 : 1.0f) * 1023.0f) + 0.5f)) & 1023) << 6) | ((s & 65535) << 48) | ((s2 & 65535) << 32) | ((s32 & 65535) << 16) | (i17 & 63);
                                    int i292 = Color.$r8$clinit;
                                    return j22;
                                }
                                int i30 = i8 - 112;
                                if (i30 < 31) {
                                    if (i30 > 0) {
                                        i9 = i28 >> 13;
                                        if ((floatToRawIntBits3 & 4096) != 0) {
                                            i10 = (((i30 << 10) | i9) + 1) | (i27 << 15);
                                            short s322 = (short) i10;
                                            if (f4 >= 0.0f) {
                                            }
                                            long j222 = ((((int) ((((f4 >= 0.0f ? f4 : 0.0f) <= 1.0f ? r8 : 1.0f) * 1023.0f) + 0.5f)) & 1023) << 6) | ((s & 65535) << 48) | ((s2 & 65535) << 32) | ((s322 & 65535) << 16) | (i17 & 63);
                                            int i2922 = Color.$r8$clinit;
                                            return j222;
                                        }
                                        i11 = i30;
                                    } else if (i30 >= -10) {
                                        int i31 = (i28 | 8388608) >> (1 - i30);
                                        if ((i31 & 4096) != 0) {
                                            i31 += 8192;
                                        }
                                        i9 = i31 >> 13;
                                        i11 = 0;
                                    } else {
                                        i11 = 0;
                                    }
                                    i10 = (i27 << 15) | (i11 << 10) | i9;
                                    short s3222 = (short) i10;
                                    if (f4 >= 0.0f) {
                                    }
                                    long j2222 = ((((int) ((((f4 >= 0.0f ? f4 : 0.0f) <= 1.0f ? r8 : 1.0f) * 1023.0f) + 0.5f)) & 1023) << 6) | ((s & 65535) << 48) | ((s2 & 65535) << 32) | ((s3222 & 65535) << 16) | (i17 & 63);
                                    int i29222 = Color.$r8$clinit;
                                    return j2222;
                                }
                                i11 = 49;
                                i9 = 0;
                                i10 = (i27 << 15) | (i11 << 10) | i9;
                                short s32222 = (short) i10;
                                if (f4 >= 0.0f) {
                                }
                                long j22222 = ((((int) ((((f4 >= 0.0f ? f4 : 0.0f) <= 1.0f ? r8 : 1.0f) * 1023.0f) + 0.5f)) & 1023) << 6) | ((s & 65535) << 48) | ((s2 & 65535) << 32) | ((s32222 & 65535) << 16) | (i17 & 63);
                                int i292222 = Color.$r8$clinit;
                                return j22222;
                            }
                            i6 = i26;
                        }
                    }
                    i7 = i6 | (i23 << 15) | (i5 << 10);
                    short s22 = (short) i7;
                    minValue2 = colorSpace.getMinValue(2);
                    maxValue2 = colorSpace.getMaxValue(2);
                    if (f3 >= minValue2) {
                    }
                    if (minValue2 <= maxValue2) {
                    }
                    int floatToRawIntBits32 = Float.floatToRawIntBits(maxValue2);
                    int i272 = floatToRawIntBits32 >>> 31;
                    i8 = (floatToRawIntBits32 >>> 23) & 255;
                    int i282 = 8388607 & floatToRawIntBits32;
                    if (i8 == 255) {
                    }
                } else {
                    i2 = i22;
                }
            }
        }
        i3 = i2 | (i18 << 15) | (i << 10);
        short s4 = (short) i3;
        minValue = colorSpace.getMinValue(1);
        maxValue = colorSpace.getMaxValue(1);
        if (f2 >= minValue) {
        }
        if (minValue <= maxValue) {
        }
        int floatToRawIntBits22 = Float.floatToRawIntBits(maxValue);
        int i232 = floatToRawIntBits22 >>> 31;
        i4 = (floatToRawIntBits22 >>> 23) & 255;
        int i242 = floatToRawIntBits22 & 8388607;
        if (i4 != 255) {
        }
        i7 = i6 | (i232 << 15) | (i5 << 10);
        short s222 = (short) i7;
        minValue2 = colorSpace.getMinValue(2);
        maxValue2 = colorSpace.getMaxValue(2);
        if (f3 >= minValue2) {
        }
        if (minValue2 <= maxValue2) {
        }
        int floatToRawIntBits322 = Float.floatToRawIntBits(maxValue2);
        int i2722 = floatToRawIntBits322 >>> 31;
        i8 = (floatToRawIntBits322 >>> 23) & 255;
        int i2822 = 8388607 & floatToRawIntBits322;
        if (i8 == 255) {
        }
    }

    public static long Color$default(float f, float f2, float f3, float f4, int i) {
        if ((i & 8) != 0) {
            f4 = 1.0f;
        }
        return Color(f, f2, f3, f4, ColorSpaces.Srgb);
    }

    /* renamed from: ImageBitmap-x__-hDU$default, reason: not valid java name */
    public static AndroidImageBitmap m321ImageBitmapx__hDU$default(int i, int i2, int i3) {
        Bitmap createBitmap;
        Rgb rgb = ColorSpaces.Srgb;
        m337toBitmapConfig1JJdX4A(i3);
        createBitmap = Bitmap.createBitmap((DisplayMetrics) null, i, i2, m337toBitmapConfig1JJdX4A(i3), true, ColorSpaceVerificationHelper.androidColorSpace(rgb));
        return new AndroidImageBitmap(createBitmap);
    }

    public static final Dispatcher Paint() {
        return new Dispatcher(new Paint(7));
    }

    public static final AndroidPath Path() {
        return new AndroidPath(new android.graphics.Path());
    }

    public static final long TransformOrigin(float f, float f2) {
        long floatToRawIntBits = (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        int i = TransformOrigin.$r8$clinit;
        return floatToRawIntBits;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long UncheckedColor(float f, float f2, float f3, float f4, ColorSpace colorSpace) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10 = 31;
        if (colorSpace.isSrgb()) {
            long j = ((((((int) ((f4 * 255.0f) + 0.5f)) << 24) | (((int) ((f * 255.0f) + 0.5f)) << 16)) | (((int) ((f2 * 255.0f) + 0.5f)) << 8)) | ((int) ((255.0f * f3) + 0.5f))) << 32;
            int i11 = Color.$r8$clinit;
            return j;
        }
        int floatToRawIntBits = Float.floatToRawIntBits(f);
        int i12 = floatToRawIntBits >>> 31;
        int i13 = (floatToRawIntBits >>> 23) & 255;
        int i14 = floatToRawIntBits & 8388607;
        int i15 = 0;
        if (i13 == 255) {
            i2 = i14 != 0 ? 512 : 0;
            i = 31;
        } else {
            i = i13 - 112;
            if (i >= 31) {
                i2 = 0;
                i = 49;
            } else if (i > 0) {
                int i16 = i14 >> 13;
                if ((floatToRawIntBits & 4096) != 0) {
                    i3 = (((i << 10) | i16) + 1) | (i12 << 15);
                    short s = (short) i3;
                    int floatToRawIntBits2 = Float.floatToRawIntBits(f2);
                    int i17 = floatToRawIntBits2 >>> 31;
                    i4 = (floatToRawIntBits2 >>> 23) & 255;
                    int i18 = floatToRawIntBits2 & 8388607;
                    if (i4 != 255) {
                        i6 = i18 != 0 ? 512 : 0;
                        i5 = 31;
                    } else {
                        i5 = i4 - 112;
                        if (i5 >= 31) {
                            i6 = 0;
                            i5 = 49;
                        } else if (i5 > 0) {
                            int i19 = i18 >> 13;
                            if ((floatToRawIntBits2 & 4096) != 0) {
                                i7 = (((i5 << 10) | i19) + 1) | (i17 << 15);
                                short s2 = (short) i7;
                                int floatToRawIntBits3 = Float.floatToRawIntBits(f3);
                                int i20 = floatToRawIntBits3 >>> 31;
                                i8 = (floatToRawIntBits3 >>> 23) & 255;
                                int i21 = 8388607 & floatToRawIntBits3;
                                if (i8 == 255) {
                                    i15 = i21 == 0 ? 0 : 512;
                                } else {
                                    int i22 = i8 - 112;
                                    if (i22 >= 31) {
                                        i10 = 49;
                                    } else if (i22 > 0) {
                                        i15 = i21 >> 13;
                                        if ((floatToRawIntBits3 & 4096) != 0) {
                                            i9 = (((i22 << 10) | i15) + 1) | (i20 << 15);
                                            long max = ((s2 & 65535) << 32) | ((s & 65535) << 48) | ((((short) i9) & 65535) << 16) | ((((int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f)) & 1023) << 6) | (colorSpace.id & 63);
                                            int i23 = Color.$r8$clinit;
                                            return max;
                                        }
                                        i10 = i22;
                                    } else if (i22 >= -10) {
                                        int i24 = (i21 | 8388608) >> (1 - i22);
                                        if ((i24 & 4096) != 0) {
                                            i24 += 8192;
                                        }
                                        i15 = i24 >> 13;
                                        i10 = 0;
                                    } else {
                                        i10 = 0;
                                    }
                                }
                                i9 = (i10 << 10) | (i20 << 15) | i15;
                                long max2 = ((s2 & 65535) << 32) | ((s & 65535) << 48) | ((((short) i9) & 65535) << 16) | ((((int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f)) & 1023) << 6) | (colorSpace.id & 63);
                                int i232 = Color.$r8$clinit;
                                return max2;
                            }
                            i6 = i19;
                        } else if (i5 >= -10) {
                            int i25 = (i18 | 8388608) >> (1 - i5);
                            if ((i25 & 4096) != 0) {
                                i25 += 8192;
                            }
                            i6 = i25 >> 13;
                            i5 = 0;
                        } else {
                            i6 = 0;
                            i5 = 0;
                        }
                    }
                    i7 = i6 | (i17 << 15) | (i5 << 10);
                    short s22 = (short) i7;
                    int floatToRawIntBits32 = Float.floatToRawIntBits(f3);
                    int i202 = floatToRawIntBits32 >>> 31;
                    i8 = (floatToRawIntBits32 >>> 23) & 255;
                    int i212 = 8388607 & floatToRawIntBits32;
                    if (i8 == 255) {
                    }
                    i9 = (i10 << 10) | (i202 << 15) | i15;
                    long max22 = ((s22 & 65535) << 32) | ((s & 65535) << 48) | ((((short) i9) & 65535) << 16) | ((((int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f)) & 1023) << 6) | (colorSpace.id & 63);
                    int i2322 = Color.$r8$clinit;
                    return max22;
                }
                i2 = i16;
            } else if (i >= -10) {
                int i26 = (i14 | 8388608) >> (1 - i);
                if ((i26 & 4096) != 0) {
                    i26 += 8192;
                }
                i2 = i26 >> 13;
                i = 0;
            } else {
                i2 = 0;
                i = 0;
            }
        }
        i3 = i2 | (i12 << 15) | (i << 10);
        short s3 = (short) i3;
        int floatToRawIntBits22 = Float.floatToRawIntBits(f2);
        int i172 = floatToRawIntBits22 >>> 31;
        i4 = (floatToRawIntBits22 >>> 23) & 255;
        int i182 = floatToRawIntBits22 & 8388607;
        if (i4 != 255) {
        }
        i7 = i6 | (i172 << 15) | (i5 << 10);
        short s222 = (short) i7;
        int floatToRawIntBits322 = Float.floatToRawIntBits(f3);
        int i2022 = floatToRawIntBits322 >>> 31;
        i8 = (floatToRawIntBits322 >>> 23) & 255;
        int i2122 = 8388607 & floatToRawIntBits322;
        if (i8 == 255) {
        }
        i9 = (i10 << 10) | (i2022 << 15) | i15;
        long max222 = ((s222 & 65535) << 32) | ((s3 & 65535) << 48) | ((((short) i9) & 65535) << 16) | ((((int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f)) & 1023) << 6) | (colorSpace.id & 63);
        int i23222 = Color.$r8$clinit;
        return max222;
    }

    /* renamed from: access$dot-p89u6pk, reason: not valid java name */
    public static final float m322access$dotp89u6pk(int i, int i2, float[] fArr, float[] fArr2) {
        int i3 = i * 4;
        return (fArr[i3 + 3] * fArr2[12 + i2]) + (fArr[i3 + 2] * fArr2[8 + i2]) + (fArr[i3 + 1] * fArr2[4 + i2]) + (fArr[i3] * fArr2[i2]);
    }

    public static final Path.Direction access$toPlatformPathDirection(int i) {
        int ordinal = Transition$$ExternalSyntheticOutline0.ordinal(i);
        if (ordinal == 0) {
            return Path.Direction.CCW;
        }
        if (ordinal == 1) {
            return Path.Direction.CW;
        }
        throw new HttpException();
    }

    /* renamed from: compositeOver--OWjLjI, reason: not valid java name */
    public static final long m323compositeOverOWjLjI(long j, long j2) {
        float f;
        float f2;
        long m312convertvNxB06k = Color.m312convertvNxB06k(j, Color.m317getColorSpaceimpl(j2));
        float m315getAlphaimpl = Color.m315getAlphaimpl(j2);
        float m315getAlphaimpl2 = Color.m315getAlphaimpl(m312convertvNxB06k);
        float f3 = 1.0f - m315getAlphaimpl2;
        float f4 = (m315getAlphaimpl * f3) + m315getAlphaimpl2;
        float m319getRedimpl = Color.m319getRedimpl(m312convertvNxB06k);
        float m319getRedimpl2 = Color.m319getRedimpl(j2);
        float f5 = 0.0f;
        if (f4 == 0.0f) {
            f = 0.0f;
        } else {
            f = (((m319getRedimpl2 * m315getAlphaimpl) * f3) + (m319getRedimpl * m315getAlphaimpl2)) / f4;
        }
        float m318getGreenimpl = Color.m318getGreenimpl(m312convertvNxB06k);
        float m318getGreenimpl2 = Color.m318getGreenimpl(j2);
        if (f4 == 0.0f) {
            f2 = 0.0f;
        } else {
            f2 = (((m318getGreenimpl2 * m315getAlphaimpl) * f3) + (m318getGreenimpl * m315getAlphaimpl2)) / f4;
        }
        float m316getBlueimpl = Color.m316getBlueimpl(m312convertvNxB06k);
        float m316getBlueimpl2 = Color.m316getBlueimpl(j2);
        if (f4 != 0.0f) {
            f5 = (((m316getBlueimpl2 * m315getAlphaimpl) * f3) + (m316getBlueimpl * m315getAlphaimpl2)) / f4;
        }
        return UncheckedColor(f, f2, f5, f4, Color.m317getColorSpaceimpl(j2));
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m324equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* renamed from: equals-impl0$1, reason: not valid java name */
    public static final boolean m325equalsimpl0$1(int i, int i2) {
        return i == i2;
    }

    /* renamed from: equals-impl0$2, reason: not valid java name */
    public static final boolean m326equalsimpl0$2(int i, int i2) {
        return i == i2;
    }

    /* renamed from: equals-impl0$3, reason: not valid java name */
    public static final boolean m327equalsimpl0$3(int i, int i2) {
        return i == i2;
    }

    /* renamed from: equals-impl0$4, reason: not valid java name */
    public static final boolean m328equalsimpl0$4(int i, int i2) {
        return i == i2;
    }

    /* renamed from: equals-impl0$5, reason: not valid java name */
    public static final boolean m329equalsimpl0$5(int i, int i2) {
        return i == i2;
    }

    public static final Modifier graphicsLayer(Modifier modifier, Function1 function1) {
        return modifier.then(new BlockGraphicsLayerElement(function1));
    }

    /* renamed from: graphicsLayer-Ap8cVGQ$default, reason: not valid java name */
    public static Modifier m330graphicsLayerAp8cVGQ$default(Modifier modifier, float f, float f2, float f3, Shape shape, boolean z, int i) {
        float f4 = (i & 4) != 0 ? 1.0f : f;
        float f5 = (i & 32) != 0 ? 0.0f : f2;
        float f6 = (i & 256) != 0 ? 0.0f : f3;
        long j = TransformOrigin.Center;
        Shape shape2 = (i & 2048) != 0 ? RectangleShape : shape;
        boolean z2 = (i & 4096) != 0 ? false : z;
        long j2 = GraphicsLayerScopeKt.DefaultShadowColor;
        return modifier.then(new GraphicsLayerElement(1.0f, 1.0f, f4, 0.0f, 0.0f, f5, 0.0f, 0.0f, f6, 8.0f, j, shape2, z2, j2, j2, 0));
    }

    /* renamed from: luminance-8_81llA, reason: not valid java name */
    public static final float m331luminance8_81llA(long j) {
        ColorSpace m317getColorSpaceimpl = Color.m317getColorSpaceimpl(j);
        if (!ColorModel.m359equalsimpl0(m317getColorSpaceimpl.model, ColorModel.Rgb)) {
            throw new IllegalArgumentException("The specified color must be encoded in an RGB color space. The supplied color space is " + ((Object) ColorModel.m360toStringimpl(m317getColorSpaceimpl.model)));
        }
        double m319getRedimpl = Color.m319getRedimpl(j);
        Rgb$$ExternalSyntheticLambda0 rgb$$ExternalSyntheticLambda0 = ((Rgb) m317getColorSpaceimpl).eotfFunc;
        double invoke = rgb$$ExternalSyntheticLambda0.invoke(m319getRedimpl);
        float invoke2 = (float) ((rgb$$ExternalSyntheticLambda0.invoke(Color.m316getBlueimpl(j)) * 0.0722d) + (rgb$$ExternalSyntheticLambda0.invoke(Color.m318getGreenimpl(j)) * 0.7152d) + (invoke * 0.2126d));
        if (invoke2 < 0.0f) {
            invoke2 = 0.0f;
        }
        if (invoke2 > 1.0f) {
            return 1.0f;
        }
        return invoke2;
    }

    public static final int[] makeTransparentColors(List list) {
        int size = list.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = m336toArgb8_81llA(((Color) list.get(i)).value);
        }
        return iArr;
    }

    public static final float[] makeTransparentStops(ArrayList arrayList, List list) {
        if (arrayList != null) {
            return CollectionsKt.toFloatArray(arrayList);
        }
        return null;
    }

    /* renamed from: setFrom-EL8BTi8, reason: not valid java name */
    public static final void m332setFromEL8BTi8(android.graphics.Matrix matrix, float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = fArr[6];
        float f8 = fArr[7];
        float f9 = fArr[8];
        float f10 = fArr[12];
        float f11 = fArr[13];
        float f12 = fArr[15];
        fArr[0] = f;
        fArr[1] = f5;
        fArr[2] = f10;
        fArr[3] = f2;
        fArr[4] = f6;
        fArr[5] = f11;
        fArr[6] = f4;
        fArr[7] = f8;
        fArr[8] = f12;
        matrix.setValues(fArr);
        fArr[0] = f;
        fArr[1] = f2;
        fArr[2] = f3;
        fArr[3] = f4;
        fArr[4] = f5;
        fArr[5] = f6;
        fArr[6] = f7;
        fArr[7] = f8;
        fArr[8] = f9;
    }

    /* renamed from: setFrom-tU-YjHk, reason: not valid java name */
    public static final void m333setFromtUYjHk(android.graphics.Matrix matrix, float[] fArr) {
        matrix.getValues(fArr);
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = fArr[6];
        float f8 = fArr[7];
        float f9 = fArr[8];
        fArr[0] = f;
        fArr[1] = f4;
        fArr[2] = 0.0f;
        fArr[3] = f7;
        fArr[4] = f2;
        fArr[5] = f5;
        fArr[6] = 0.0f;
        fArr[7] = f8;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = f3;
        fArr[13] = f6;
        fArr[14] = 0.0f;
        fArr[15] = f9;
    }

    /* renamed from: toAndroidBlendMode-s9anfk8, reason: not valid java name */
    public static final BlendMode m334toAndroidBlendModes9anfk8(int i) {
        return m324equalsimpl0(i, 0) ? BlendMode.CLEAR : m324equalsimpl0(i, 1) ? BlendMode.SRC : m324equalsimpl0(i, 2) ? BlendMode.DST : m324equalsimpl0(i, 3) ? BlendMode.SRC_OVER : m324equalsimpl0(i, 4) ? BlendMode.DST_OVER : m324equalsimpl0(i, 5) ? BlendMode.SRC_IN : m324equalsimpl0(i, 6) ? BlendMode.DST_IN : m324equalsimpl0(i, 7) ? BlendMode.SRC_OUT : m324equalsimpl0(i, 8) ? BlendMode.DST_OUT : m324equalsimpl0(i, 9) ? BlendMode.SRC_ATOP : m324equalsimpl0(i, 10) ? BlendMode.DST_ATOP : m324equalsimpl0(i, 11) ? BlendMode.XOR : m324equalsimpl0(i, 12) ? BlendMode.PLUS : m324equalsimpl0(i, 13) ? BlendMode.MODULATE : m324equalsimpl0(i, 14) ? BlendMode.SCREEN : m324equalsimpl0(i, 15) ? BlendMode.OVERLAY : m324equalsimpl0(i, 16) ? BlendMode.DARKEN : m324equalsimpl0(i, 17) ? BlendMode.LIGHTEN : m324equalsimpl0(i, 18) ? BlendMode.COLOR_DODGE : m324equalsimpl0(i, 19) ? BlendMode.COLOR_BURN : m324equalsimpl0(i, 20) ? BlendMode.HARD_LIGHT : m324equalsimpl0(i, 21) ? BlendMode.SOFT_LIGHT : m324equalsimpl0(i, 22) ? BlendMode.DIFFERENCE : m324equalsimpl0(i, 23) ? BlendMode.EXCLUSION : m324equalsimpl0(i, 24) ? BlendMode.MULTIPLY : m324equalsimpl0(i, 25) ? BlendMode.HUE : m324equalsimpl0(i, 26) ? BlendMode.SATURATION : m324equalsimpl0(i, 27) ? BlendMode.COLOR : m324equalsimpl0(i, 28) ? BlendMode.LUMINOSITY : BlendMode.SRC_OVER;
    }

    public static final Rect toAndroidRect(androidx.compose.ui.geometry.Rect rect) {
        return new Rect((int) rect.left, (int) rect.top, (int) rect.right, (int) rect.bottom);
    }

    public static final RectF toAndroidRectF(androidx.compose.ui.geometry.Rect rect) {
        return new RectF(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: toAndroidTileMode-0vamqd0, reason: not valid java name */
    public static final Shader.TileMode m335toAndroidTileMode0vamqd0(int i) {
        if (m329equalsimpl0$5(i, 0)) {
            return Shader.TileMode.CLAMP;
        }
        if (m329equalsimpl0$5(i, 1)) {
            return Shader.TileMode.REPEAT;
        }
        if (m329equalsimpl0$5(i, 2)) {
            return Shader.TileMode.MIRROR;
        }
        if (m329equalsimpl0$5(i, 3) && Build.VERSION.SDK_INT >= 31) {
            return TileModeVerificationHelper.INSTANCE.getFrameworkTileModeDecal();
        }
        return Shader.TileMode.CLAMP;
    }

    /* renamed from: toArgb-8_81llA, reason: not valid java name */
    public static final int m336toArgb8_81llA(long j) {
        float[] fArr = ColorSpaces.SrgbPrimaries;
        return (int) (Color.m312convertvNxB06k(j, ColorSpaces.Srgb) >>> 32);
    }

    /* renamed from: toBitmapConfig-1JJdX4A, reason: not valid java name */
    public static final Bitmap.Config m337toBitmapConfig1JJdX4A(int i) {
        return ImageBitmapConfig.m339equalsimpl0(i, 0) ? Bitmap.Config.ARGB_8888 : ImageBitmapConfig.m339equalsimpl0(i, 1) ? Bitmap.Config.ALPHA_8 : ImageBitmapConfig.m339equalsimpl0(i, 2) ? Bitmap.Config.RGB_565 : ImageBitmapConfig.m339equalsimpl0(i, 3) ? Bitmap.Config.RGBA_F16 : ImageBitmapConfig.m339equalsimpl0(i, 4) ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
    }

    public static final androidx.compose.ui.geometry.Rect toComposeRect(RectF rectF) {
        return new androidx.compose.ui.geometry.Rect(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m338toStringimpl(int i) {
        return m329equalsimpl0$5(i, 0) ? "Clamp" : m329equalsimpl0$5(i, 1) ? "Repeated" : m329equalsimpl0$5(i, 2) ? "Mirror" : m329equalsimpl0$5(i, 3) ? "Decal" : "Unknown";
    }

    public static final void validateColorStops(ArrayList arrayList, List list) {
        if (arrayList == null) {
            if (list.size() < 2) {
                throw new IllegalArgumentException("colors must have length of at least 2 if colorStops is omitted.");
            }
        } else if (list.size() != arrayList.size()) {
            throw new IllegalArgumentException("colors and colorStops arguments must have equal length.");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001c, code lost:
    
        if (r3 <= 1.0000008f) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x000b, code lost:
    
        if (r3 >= (-8.34465E-7f)) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x000d, code lost:
    
        r3 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x000f, code lost:
    
        r3 = Float.NaN;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int writeValidRootInUnitRange(float f, float[] fArr, int i) {
        float f2 = 0.0f;
        if (f >= 0.0f) {
            f2 = 1.0f;
            if (f > 1.0f) {
            }
        }
        fArr[i] = f;
        return !Float.isNaN(f) ? 1 : 0;
    }

    public static final Rect toAndroidRect(IntRect intRect) {
        return new Rect(intRect.left, intRect.top, intRect.right, intRect.bottom);
    }

    public static final long Color(int i) {
        long j = i << 32;
        int i2 = Color.$r8$clinit;
        return j;
    }

    public static final long Color(long j) {
        long j2 = j << 32;
        int i = Color.$r8$clinit;
        return j2;
    }

    public static final long Color(int i, int i2, int i3, int i4) {
        return Color(((i & 255) << 16) | ((i4 & 255) << 24) | ((i2 & 255) << 8) | (i3 & 255));
    }
}
