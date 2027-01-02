package com.sonora.player.audio;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;

/* loaded from: classes.dex */
public final class LoudnessAnalyzer$Result {
    public final float gainDB;
    public final float peak;
    public final float rmsDB;

    public LoudnessAnalyzer$Result(float f, float f2, float f3) {
        this.gainDB = f;
        this.peak = f2;
        this.rmsDB = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoudnessAnalyzer$Result)) {
            return false;
        }
        LoudnessAnalyzer$Result loudnessAnalyzer$Result = (LoudnessAnalyzer$Result) obj;
        return Float.compare(this.gainDB, loudnessAnalyzer$Result.gainDB) == 0 && Float.compare(this.peak, loudnessAnalyzer$Result.peak) == 0 && Float.compare(this.rmsDB, loudnessAnalyzer$Result.rmsDB) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.rmsDB) + Scale$$ExternalSyntheticOutline0.m(this.peak, Float.hashCode(this.gainDB) * 31, 31);
    }

    public final String toString() {
        return "Result(gainDB=" + this.gainDB + ", peak=" + this.peak + ", rmsDB=" + this.rmsDB + ")";
    }
}
