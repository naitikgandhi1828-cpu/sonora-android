package androidx.compose.foundation.gestures;

/* loaded from: classes.dex */
public abstract class DragEvent {

    public final class DragCancelled extends DragEvent {
        public static final DragCancelled INSTANCE = new DragCancelled();
    }

    public final class DragDelta extends DragEvent {
        public final long delta;

        public DragDelta(long j) {
            this.delta = j;
        }
    }

    public final class DragStarted extends DragEvent {
        public final long startPoint;

        public DragStarted(long j) {
            this.startPoint = j;
        }
    }

    public final class DragStopped extends DragEvent {
        public final long velocity;

        public DragStopped(long j) {
            this.velocity = j;
        }
    }
}
