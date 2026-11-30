package androidx.compose.animation;

import coil.util.Collections;

/* loaded from: classes.dex */
public abstract class AndroidFlingSpline {
    public static final float[] SplinePositions;

    public final class FlingResult {
        public final float distanceCoefficient;
        public final float velocityCoefficient;

        public FlingResult(float f, float f2) {
            this.distanceCoefficient = f;
            this.velocityCoefficient = f2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FlingResult)) {
                return false;
            }
            FlingResult flingResult = (FlingResult) obj;
            return Float.compare(this.distanceCoefficient, flingResult.distanceCoefficient) == 0 && Float.compare(this.velocityCoefficient, flingResult.velocityCoefficient) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.velocityCoefficient) + (Float.hashCode(this.distanceCoefficient) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("FlingResult(distanceCoefficient=");
            sb.append(this.distanceCoefficient);
            sb.append(", velocityCoefficient=");
            return Scale$$ExternalSyntheticOutline0.m(sb, this.velocityCoefficient, ')');
        }
    }

    static {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float[] fArr = new float[101];
        SplinePositions = fArr;
        float[] fArr2 = new float[101];
        float f9 = 0.0f;
        float f10 = 0.0f;
        for (int i = 0; i < 100; i++) {
            float f11 = i / 100;
            float f12 = 1.0f;
            while (true) {
                f = ((f12 - f9) / 2.0f) + f9;
                f2 = 1.0f - f;
                f3 = f * 3.0f * f2;
                f4 = f * f * f;
                float m$1 = Scale$$ExternalSyntheticOutline0.m$1(f, 0.35000002f, f2 * 0.175f, f3) + f4;
                if (Math.abs(m$1 - f11) < 1.0E-5d) {
                    break;
                } else if (m$1 > f11) {
                    f12 = f;
                } else {
                    f9 = f;
                }
            }
            float f13 = 0.5f;
            fArr[i] = (((f2 * 0.5f) + f) * f3) + f4;
            float f14 = 1.0f;
            while (true) {
                f5 = ((f14 - f10) / 2.0f) + f10;
                f6 = 1.0f - f5;
                f7 = f5 * 3.0f * f6;
                f8 = f5 * f5 * f5;
                float m$12 = Scale$$ExternalSyntheticOutline0.m$1(f6, f13, f5, f7) + f8;
                if (Math.abs(m$12 - f11) >= 1.0E-5d) {
                    if (m$12 > f11) {
                        f14 = f5;
                    } else {
                        f10 = f5;
                    }
                    f13 = 0.5f;
                }
            }
            fArr2[i] = (((f5 * 0.35000002f) + (f6 * 0.175f)) * f7) + f8;
        }
        fArr2[100] = 1.0f;
        fArr[100] = 1.0f;
    }

    public static FlingResult flingPosition(float f) {
        float f2 = 0.0f;
        float f3 = 1.0f;
        float coerceIn = Collections.coerceIn(f, 0.0f, 1.0f);
        float f4 = 100;
        int i = (int) (f4 * coerceIn);
        if (i < 100) {
            float f5 = i / f4;
            int i2 = i + 1;
            float f6 = i2 / f4;
            float[] fArr = SplinePositions;
            float f7 = fArr[i];
            float f8 = (fArr[i2] - f7) / (f6 - f5);
            float m = Scale$$ExternalSyntheticOutline0.m(coerceIn, f5, f8, f7);
            f2 = f8;
            f3 = m;
        }
        return new FlingResult(f3, f2);
    }
}
