package androidx.compose.animation.core;

import androidx.collection.internal.Lock;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class ArcSpline$Arc {
    public static float[] _ourPercent;
    public final float arcDistance;
    public final float arcVelocity;
    public final float ellipseA;
    public final float ellipseB;
    public final float ellipseCenterX;
    public final float ellipseCenterY;
    public final boolean isLinear;
    public final boolean isVertical;
    public final float[] lut;
    public final float oneOverDeltaTime;
    public final float time1;
    public final float time2;
    public float tmpCosAngle;
    public float tmpSinAngle;
    public final float x1;
    public final float x2;
    public final float y1;
    public final float y2;

    public ArcSpline$Arc(int i, float f, float f2, float f3, float f4, float f5, float f6) {
        boolean z;
        float f7;
        float f8;
        float f9 = f3;
        this.time1 = f;
        this.time2 = f2;
        this.x1 = f9;
        this.y1 = f4;
        this.x2 = f5;
        this.y2 = f6;
        float f10 = f5 - f9;
        float f11 = f6 - f4;
        int i2 = 1;
        boolean z2 = i == 1 || (i == 4 ? f11 > 0.0f : !(i != 5 || f11 >= 0.0f));
        this.isVertical = z2;
        float f12 = f2 - f;
        float f13 = 1 / f12;
        this.oneOverDeltaTime = f13;
        boolean z3 = 3 == i;
        if (z3 || Math.abs(f10) < 0.001f || Math.abs(f11) < 0.001f) {
            float hypot = (float) Math.hypot(f11, f10);
            this.arcDistance = hypot;
            this.arcVelocity = hypot * f13;
            this.ellipseCenterX = f10 / f12;
            this.ellipseCenterY = f11 / f12;
            this.lut = new float[101];
            this.ellipseA = Float.NaN;
            this.ellipseB = Float.NaN;
            z = true;
        } else {
            this.lut = new float[101];
            this.ellipseA = (z2 ? -1 : 1) * f10;
            this.ellipseB = f11 * (z2 ? 1 : -1);
            this.ellipseCenterX = z2 ? f5 : f9;
            this.ellipseCenterY = z2 ? f4 : f6;
            float f14 = f4 - f6;
            int length = Lock.access$getOurPercent().length;
            float f15 = 0.0f;
            float f16 = 0.0f;
            float f17 = 0.0f;
            int i3 = 0;
            while (i3 < length) {
                double radians = (float) Math.toRadians((i3 * 90.0d) / (Lock.access$getOurPercent().length - i2));
                float sin = ((float) Math.sin(radians)) * f10;
                float cos = ((float) Math.cos(radians)) * f14;
                if (i3 > 0) {
                    f7 = f14;
                    f8 = cos;
                    f15 += (float) Math.hypot(sin - f16, cos - f17);
                    Lock.access$getOurPercent()[i3] = f15;
                } else {
                    f7 = f14;
                    f8 = cos;
                }
                i3++;
                f14 = f7;
                f17 = f8;
                f16 = sin;
                i2 = 1;
            }
            this.arcDistance = f15;
            int length2 = Lock.access$getOurPercent().length;
            for (int i4 = 0; i4 < length2; i4++) {
                float[] access$getOurPercent = Lock.access$getOurPercent();
                access$getOurPercent[i4] = access$getOurPercent[i4] / f15;
            }
            float[] fArr = this.lut;
            int length3 = fArr.length;
            for (int i5 = 0; i5 < length3; i5++) {
                float length4 = i5 / (fArr.length - 1);
                float[] access$getOurPercent2 = Lock.access$getOurPercent();
                int binarySearch = Arrays.binarySearch(access$getOurPercent2, 0, access$getOurPercent2.length, length4);
                if (binarySearch >= 0) {
                    fArr[i5] = binarySearch / (Lock.access$getOurPercent().length - 1);
                } else if (binarySearch == -1) {
                    fArr[i5] = 0.0f;
                } else {
                    int i6 = -binarySearch;
                    int i7 = i6 - 2;
                    fArr[i5] = (((length4 - Lock.access$getOurPercent()[i7]) / (Lock.access$getOurPercent()[i6 - 1] - Lock.access$getOurPercent()[i7])) + i7) / (Lock.access$getOurPercent().length - 1);
                }
            }
            this.arcVelocity = this.arcDistance * this.oneOverDeltaTime;
            z = z3;
        }
        this.isLinear = z;
    }

    public final float calcDX() {
        float f = this.ellipseA * this.tmpCosAngle;
        float hypot = this.arcVelocity / ((float) Math.hypot(f, (-this.ellipseB) * this.tmpSinAngle));
        return this.isVertical ? (-f) * hypot : f * hypot;
    }

    public final float calcDY() {
        float f = this.ellipseA * this.tmpCosAngle;
        float f2 = (-this.ellipseB) * this.tmpSinAngle;
        float hypot = this.arcVelocity / ((float) Math.hypot(f, f2));
        return this.isVertical ? (-f2) * hypot : f2 * hypot;
    }

    public final void setPoint(float f) {
        float f2 = (this.isVertical ? this.time2 - f : f - this.time1) * this.oneOverDeltaTime;
        float f3 = 0.0f;
        if (f2 > 0.0f) {
            f3 = 1.0f;
            if (f2 < 1.0f) {
                float[] fArr = this.lut;
                float length = f2 * (fArr.length - 1);
                int i = (int) length;
                float f4 = fArr[i];
                f3 = Scale$$ExternalSyntheticOutline0.m(fArr[i + 1], f4, length - i, f4);
            }
        }
        double d = f3 * 1.5707964f;
        this.tmpSinAngle = (float) Math.sin(d);
        this.tmpCosAngle = (float) Math.cos(d);
    }
}
