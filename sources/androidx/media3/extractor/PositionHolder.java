package androidx.media3.extractor;

/* loaded from: classes.dex */
public final class PositionHolder {
    public long position;

    public long availableTimeNanos() {
        return Math.max(0L, this.position - System.nanoTime());
    }
}
