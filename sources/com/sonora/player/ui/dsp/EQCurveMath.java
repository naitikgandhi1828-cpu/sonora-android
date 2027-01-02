package com.sonora.player.ui.dsp;

/* loaded from: classes.dex */
public abstract class EQCurveMath {
    public static final double[] curveHz;
    public static final double[] gridHz = {50.0d, 100.0d, 200.0d, 500.0d, 1000.0d, 2000.0d, 5000.0d, 10000.0d};
    public static final double logMin = Math.log10(20.0d);
    public static final double logMax = Math.log10(20000.0d);

    static {
        double[] dArr = new double[221];
        for (int i = 0; i < 221; i++) {
            double d = logMin;
            dArr[i] = Math.pow(10.0d, ((logMax - d) * (i / 220)) + d);
        }
        curveHz = dArr;
    }

    public static float y(double d, float f, float f2) {
        return (float) ((f / 2) - ((d / 15.0d) * (r6 - f2)));
    }
}
