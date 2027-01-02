package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;

/* loaded from: classes.dex */
public final class IntervalList$Interval {
    public final int size;
    public final int startIndex;
    public final LazyLayoutIntervalContent$Interval value;

    public IntervalList$Interval(int i, int i2, LazyLayoutIntervalContent$Interval lazyLayoutIntervalContent$Interval) {
        this.startIndex = i;
        this.size = i2;
        this.value = lazyLayoutIntervalContent$Interval;
        if (i < 0) {
            throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m("startIndex should be >= 0, but was ", i).toString());
        }
        if (i2 <= 0) {
            throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m("size should be >0, but was ", i2).toString());
        }
    }
}
