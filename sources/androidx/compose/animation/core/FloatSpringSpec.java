package androidx.compose.animation.core;

/* loaded from: classes.dex */
public final class FloatSpringSpec implements FloatAnimationSpec {
    public final SpringSimulation spring;
    public final float visibilityThreshold;

    public FloatSpringSpec(float f, float f2, float f3) {
        this.visibilityThreshold = f3;
        SpringSimulation springSimulation = new SpringSimulation();
        springSimulation.finalPosition = 1.0f;
        double sqrt = Math.sqrt(50.0d);
        springSimulation.naturalFreq = sqrt;
        springSimulation.dampingRatio = 1.0f;
        if (f < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        springSimulation.dampingRatio = f;
        springSimulation.initialized = false;
        if (((float) (sqrt * sqrt)) <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        springSimulation.naturalFreq = Math.sqrt(f2);
        springSimulation.initialized = false;
        this.spring = springSimulation;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0174  */
    @Override // androidx.compose.animation.core.FloatAnimationSpec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long getDurationNanos(float f, float f2, float f3) {
        double d;
        double d2;
        long j;
        double d3;
        double d4;
        double d5;
        double d6;
        SpringSimulation springSimulation = this.spring;
        double d7 = springSimulation.naturalFreq;
        float f4 = (float) (d7 * d7);
        float f5 = springSimulation.dampingRatio;
        float f6 = this.visibilityThreshold;
        float f7 = (f - f2) / f6;
        float f8 = f3 / f6;
        if (f5 == 0.0f) {
            j = 9223372036854L;
        } else {
            double d8 = f4;
            double d9 = f5;
            double d10 = f8;
            double d11 = f7;
            double d12 = 1.0f;
            double sqrt = d9 * 2.0d * Math.sqrt(d8);
            double d13 = (sqrt * sqrt) - (d8 * 4.0d);
            double d14 = -sqrt;
            ComplexDouble complexDouble = d13 < 0.0d ? new ComplexDouble(0.0d, Math.sqrt(Math.abs(d13))) : new ComplexDouble(Math.sqrt(d13), 0.0d);
            complexDouble._real = (complexDouble._real + d14) * 0.5d;
            complexDouble._imaginary *= 0.5d;
            ComplexDouble complexDouble2 = d13 < 0.0d ? new ComplexDouble(0.0d, Math.sqrt(Math.abs(d13))) : new ComplexDouble(Math.sqrt(d13), 0.0d);
            double d15 = -1;
            double d16 = complexDouble2._real * d15;
            double d17 = complexDouble2._imaginary * d15;
            complexDouble2._real = (d16 + d14) * 0.5d;
            complexDouble2._imaginary = d17 * 0.5d;
            if (d11 == 0.0d && d10 == 0.0d) {
                j = 0;
            } else {
                if (d11 < 0.0d) {
                    d10 = -d10;
                }
                double abs = Math.abs(d11);
                if (d9 > 1.0d) {
                    double d18 = complexDouble._real;
                    double d19 = complexDouble2._real;
                    double d20 = d18 - d19;
                    double d21 = ((d18 * abs) - d10) / d20;
                    double d22 = abs - d21;
                    double log = Math.log(Math.abs(d12 / d22)) / d18;
                    double log2 = Math.log(Math.abs(d12 / d21)) / d19;
                    if (Double.isInfinite(log) || Double.isNaN(log)) {
                        d3 = d18;
                        log = log2;
                    } else {
                        if (!Double.isInfinite(log2) && !Double.isNaN(log2)) {
                            log = Math.max(log, log2);
                        }
                        d3 = d18;
                    }
                    double d23 = d22 * d3;
                    double log3 = Math.log(d23 / ((-d21) * d19)) / (d19 - d3);
                    if (!Double.isNaN(log3) && log3 > 0.0d) {
                        if (log3 > 0.0d) {
                            if ((-((Math.exp(log3 * d19) * d21) + (Math.exp(d3 * log3) * d22))) < d12) {
                                if (d21 > 0.0d && d22 < 0.0d) {
                                    d4 = d12;
                                    log = 0.0d;
                                    d5 = -d4;
                                    double d24 = d5;
                                    d2 = log;
                                    d6 = d21 * d19;
                                    if (Math.abs((Math.exp(d19 * d2) * d6) + (Math.exp(d3 * d2) * d23)) >= 1.0E-4d) {
                                        double d25 = d2;
                                        int i = 0;
                                        double d26 = Double.MAX_VALUE;
                                        for (double d27 = 0.001d; d26 > d27 && i < 100; d27 = 0.001d) {
                                            i++;
                                            double d28 = d3 * d25;
                                            double d29 = d19 * d25;
                                            double exp = d25 - ((((Math.exp(d29) * d21) + (Math.exp(d28) * d22)) + d24) / ((Math.exp(d29) * d6) + (Math.exp(d28) * d23)));
                                            d26 = Math.abs(d25 - exp);
                                            d25 = exp;
                                        }
                                        d2 = d25;
                                    }
                                }
                            }
                        }
                        d5 = d12;
                        log = Math.log((-((d21 * d19) * d19)) / (d23 * d3)) / d20;
                        double d242 = d5;
                        d2 = log;
                        d6 = d21 * d19;
                        if (Math.abs((Math.exp(d19 * d2) * d6) + (Math.exp(d3 * d2) * d23)) >= 1.0E-4d) {
                        }
                    }
                    d4 = d12;
                    d5 = -d4;
                    double d2422 = d5;
                    d2 = log;
                    d6 = d21 * d19;
                    if (Math.abs((Math.exp(d19 * d2) * d6) + (Math.exp(d3 * d2) * d23)) >= 1.0E-4d) {
                    }
                } else {
                    double d30 = d12;
                    if (d9 < 1.0d) {
                        double d31 = complexDouble._real;
                        double d32 = (d10 - (d31 * abs)) / complexDouble._imaginary;
                        d2 = Math.log(d30 / Math.sqrt((d32 * d32) + (abs * abs))) / d31;
                    } else {
                        double d33 = complexDouble._real;
                        double d34 = d33 * abs;
                        double d35 = d10 - d34;
                        double log4 = Math.log(Math.abs(d30 / abs)) / d33;
                        double log5 = Math.log(Math.abs(d30 / d35));
                        double d36 = log5;
                        for (int i2 = 0; i2 < 6; i2++) {
                            d36 = log5 - Math.log(Math.abs(d36 / d33));
                        }
                        double d37 = d36 / d33;
                        if (Double.isInfinite(log4) || Double.isNaN(log4)) {
                            log4 = d37;
                        } else if (!Double.isInfinite(d37) && !Double.isNaN(d37)) {
                            log4 = Math.max(log4, d37);
                        }
                        double d38 = (-(d34 + d35)) / (d33 * d35);
                        double d39 = d33 * d38;
                        double d40 = log4;
                        double exp2 = (Math.exp(d39) * d35 * d38) + (Math.exp(d39) * abs);
                        if (Double.isNaN(d38) || d38 <= 0.0d) {
                            d30 = -d30;
                            d = d40;
                        } else if (d38 <= 0.0d || (-exp2) >= d30) {
                            d = (-(2.0d / d33)) - (abs / d35);
                        } else {
                            d30 = -d30;
                            d = (d35 >= 0.0d || abs <= 0.0d) ? d40 : 0.0d;
                        }
                        int i3 = 0;
                        double d41 = Double.MAX_VALUE;
                        while (d41 > 0.001d && i3 < 100) {
                            i3++;
                            double d42 = d33 * d;
                            double exp3 = d - (((Math.exp(d42) * ((d35 * d) + abs)) + d30) / (Math.exp(d42) * (((d42 + 1) * d35) + d34)));
                            double abs2 = Math.abs(d - exp3);
                            d = exp3;
                            d41 = abs2;
                        }
                        d2 = d;
                    }
                }
                j = (long) (d2 * 1000.0d);
            }
        }
        return j * 1000000;
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    public final float getEndVelocity(float f, float f2, float f3) {
        return 0.0f;
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    public final float getValueFromNanos(long j, float f, float f2, float f3) {
        SpringSimulation springSimulation = this.spring;
        springSimulation.finalPosition = f2;
        return Float.intBitsToFloat((int) (springSimulation.m19updateValuesIJZedt4$animation_core_release(f, f3, j / 1000000) >> 32));
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    public final float getVelocityFromNanos(long j, float f, float f2, float f3) {
        SpringSimulation springSimulation = this.spring;
        springSimulation.finalPosition = f2;
        return Float.intBitsToFloat((int) (springSimulation.m19updateValuesIJZedt4$animation_core_release(f, f3, j / 1000000) & 4294967295L));
    }
}
