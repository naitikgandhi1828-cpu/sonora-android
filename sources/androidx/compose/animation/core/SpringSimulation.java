package androidx.compose.animation.core;

/* loaded from: classes.dex */
public final class SpringSimulation {
    public double dampedFreq;
    public float dampingRatio;
    public float finalPosition;
    public double gammaMinus;
    public double gammaPlus;
    public boolean initialized;
    public double naturalFreq;

    /* renamed from: updateValues-IJZedt4$animation_core_release, reason: not valid java name */
    public final long m19updateValuesIJZedt4$animation_core_release(float f, float f2, long j) {
        double cos;
        double d;
        if (!this.initialized) {
            if (this.finalPosition == Float.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            float f3 = this.dampingRatio;
            double d2 = f3;
            double d3 = d2 * d2;
            if (f3 > 1.0f) {
                double d4 = this.naturalFreq;
                double d5 = d3 - 1;
                this.gammaPlus = (Math.sqrt(d5) * d4) + ((-f3) * d4);
                double d6 = -this.dampingRatio;
                double d7 = this.naturalFreq;
                this.gammaMinus = (d6 * d7) - (Math.sqrt(d5) * d7);
            } else if (f3 >= 0.0f && f3 < 1.0f) {
                this.dampedFreq = Math.sqrt(1 - d3) * this.naturalFreq;
            }
            this.initialized = true;
        }
        float f4 = f - this.finalPosition;
        double d8 = j / 1000.0d;
        float f5 = this.dampingRatio;
        if (f5 > 1.0f) {
            double d9 = f4;
            double d10 = this.gammaMinus;
            double d11 = ((d10 * d9) - f2) / (d10 - this.gammaPlus);
            double d12 = d9 - d11;
            d = (Math.exp(this.gammaPlus * d8) * d11) + (Math.exp(d10 * d8) * d12);
            double d13 = this.gammaMinus;
            double exp = Math.exp(d13 * d8) * d12 * d13;
            double d14 = this.gammaPlus;
            cos = (Math.exp(d14 * d8) * d11 * d14) + exp;
        } else if (f5 == 1.0f) {
            double d15 = this.naturalFreq;
            double d16 = f4;
            double d17 = (d15 * d16) + f2;
            double d18 = (d17 * d8) + d16;
            d = Math.exp((-d15) * d8) * d18;
            double exp2 = Math.exp((-this.naturalFreq) * d8) * d18;
            double d19 = -this.naturalFreq;
            cos = (exp2 * d19) + (Math.exp(d19 * d8) * d17);
        } else {
            double d20 = 1 / this.dampedFreq;
            double d21 = this.naturalFreq;
            double d22 = f4;
            double d23 = ((f5 * d21 * d22) + f2) * d20;
            double exp3 = Math.exp((-f5) * d21 * d8) * ((Math.sin(this.dampedFreq * d8) * d23) + (Math.cos(this.dampedFreq * d8) * d22));
            double d24 = this.naturalFreq;
            double d25 = (-d24) * exp3 * this.dampingRatio;
            double exp4 = Math.exp((-r7) * d24 * d8);
            double d26 = this.dampedFreq;
            double sin = Math.sin(d26 * d8) * (-d26) * d22;
            double d27 = this.dampedFreq;
            cos = (((Math.cos(d27 * d8) * d23 * d27) + sin) * exp4) + d25;
            d = exp3;
        }
        return (Float.floatToRawIntBits((float) cos) & 4294967295L) | (Float.floatToRawIntBits((float) (d + this.finalPosition)) << 32);
    }
}
