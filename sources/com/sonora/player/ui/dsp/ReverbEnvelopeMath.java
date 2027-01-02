package com.sonora.player.ui.dsp;

/* loaded from: classes.dex */
public final class ReverbEnvelopeMath {
    public static final double[] earlyPattern = {1.0d, 0.62d, 0.84d, 0.5d, 0.7d, 0.42d};
    public final double bassRT;
    public final double early;
    public final double earlySpan;
    public final double pre;
    public final double rise;
    public final double rt60;
    public final double tMax;
    public final double trebleRT;

    public ReverbEnvelopeMath(double d, double d2, double d3, double d4, double d5) {
        this.early = d3;
        double max = Math.max(0.05d, d2);
        this.rt60 = max;
        double max2 = Math.max(0.0d, d) / 1000;
        this.pre = max2;
        double max3 = Math.max(Math.min(1.2d * max, 10.0d), max2 + 0.05d);
        this.tMax = max3;
        this.rise = Math.max(0.003d, Math.min(0.03d, max * 0.03d));
        this.bassRT = d4 * max;
        this.trebleRT = d5 * max;
        this.earlySpan = Math.max(Math.min(0.08d, max * 0.25d), max3 * 0.05d);
    }

    public final double envelope(double d, double d2) {
        double d3 = this.pre;
        if (d < d3) {
            return 0.0d;
        }
        double d4 = d - d3;
        return Math.pow(10.0d, ((-3) * d4) / Math.max(0.05d, d2)) * (1 - Math.exp((-d4) / this.rise)) * 0.8d;
    }

    public final double markTime(double d) {
        return Math.min(this.pre + (Math.max(0.05d, d) * ((-Math.log10(0.37499999999999994d)) / 3)), this.tMax * 0.85d);
    }
}
