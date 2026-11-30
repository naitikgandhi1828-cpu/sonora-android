package com.sonora.player.ui.visual;

/* loaded from: classes.dex */
public final class SeekBarRange {
    public final double lowerBound;
    public final double upperBound;

    public SeekBarRange(double d, Double d2, double d3) {
        double d4 = 0.0d;
        double max = (Double.isInfinite(d) || Double.isNaN(d)) ? 0.0d : Math.max(0.0d, d);
        this.lowerBound = max;
        d3 = d2 != null ? d2.doubleValue() : d3;
        double d5 = max + 0.01d;
        if (!Double.isInfinite(d3) && !Double.isNaN(d3)) {
            d4 = d3;
        }
        this.upperBound = Math.max(d5, d4);
    }

    public final double time(double d) {
        double d2 = 0.0d;
        if (!Double.isInfinite(d) && !Double.isNaN(d)) {
            d2 = Math.min(1.0d, Math.max(0.0d, d));
        }
        double d3 = this.upperBound;
        double d4 = this.lowerBound;
        return ((d3 - d4) * d2) + d4;
    }
}
