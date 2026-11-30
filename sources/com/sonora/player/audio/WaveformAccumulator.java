package com.sonora.player.audio;

import coil.util.Collections;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class WaveformAccumulator {
    public int accCount;
    public float accPeak;
    public float accSquare;
    public final int buckets;
    public final int framesPerBucket;
    public final ArrayList peaks;
    public final ArrayList rmsValues;

    public WaveformAccumulator(long j, int i) {
        this.buckets = i;
        this.framesPerBucket = (int) Collections.coerceAtMost(Math.max(1L, i > 0 ? j / i : 1L), 2147483647L);
        this.peaks = new ArrayList(Math.max(0, i));
        this.rmsValues = new ArrayList(Math.max(0, i));
    }

    public final void flush() {
        this.peaks.add(Float.valueOf(Math.min(1.0f, this.accPeak)));
        this.rmsValues.add(Float.valueOf(Math.min(1.0f, (float) Math.sqrt(this.accSquare / this.accCount))));
        this.accPeak = 0.0f;
        this.accSquare = 0.0f;
        this.accCount = 0;
    }
}
