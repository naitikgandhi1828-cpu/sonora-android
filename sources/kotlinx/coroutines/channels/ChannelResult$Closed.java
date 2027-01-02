package kotlinx.coroutines.channels;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ChannelResult$Closed extends ChannelResult$Failed {
    public final Throwable cause;

    public ChannelResult$Closed(Throwable th) {
        this.cause = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ChannelResult$Closed) {
            if (Intrinsics.areEqual(this.cause, ((ChannelResult$Closed) obj).cause)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.cause;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // kotlinx.coroutines.channels.ChannelResult$Failed
    public final String toString() {
        return "Closed(" + this.cause + ')';
    }
}
