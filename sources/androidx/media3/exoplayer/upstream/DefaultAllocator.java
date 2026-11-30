package androidx.media3.exoplayer.upstream;

import androidx.media3.common.util.Util;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class DefaultAllocator {
    public int allocatedCount;
    public int targetBufferSize;
    public final boolean trimOnReset = true;
    public final int individualAllocationSize = 65536;
    public int availableCount = 0;
    public Allocation[] availableAllocations = new Allocation[100];

    public final synchronized void setTargetBufferSize(int i) {
        boolean z = i < this.targetBufferSize;
        this.targetBufferSize = i;
        if (z) {
            trim();
        }
    }

    public final synchronized void trim() {
        int max = Math.max(0, Util.ceilDivide(this.targetBufferSize, this.individualAllocationSize) - this.allocatedCount);
        int i = this.availableCount;
        if (max >= i) {
            return;
        }
        Arrays.fill(this.availableAllocations, max, i, (Object) null);
        this.availableCount = max;
    }
}
