package kotlinx.serialization.json.internal;

import androidx.media3.common.FlagSet;
import coil.memory.RealWeakMemoryCache;

/* loaded from: classes.dex */
public final class ComposerForUnsignedNumbers extends FlagSet.Builder {
    public final boolean forceQuoting;

    public ComposerForUnsignedNumbers(RealWeakMemoryCache realWeakMemoryCache, boolean z) {
        super(realWeakMemoryCache);
        this.forceQuoting = z;
    }

    @Override // androidx.media3.common.FlagSet.Builder
    public final void print(int i) {
        boolean z = this.forceQuoting;
        String unsignedString = Integer.toUnsignedString(i);
        if (z) {
            printQuoted(unsignedString);
        } else {
            print(unsignedString);
        }
    }

    @Override // androidx.media3.common.FlagSet.Builder
    public final void print(long j) {
        boolean z = this.forceQuoting;
        String unsignedString = Long.toUnsignedString(j);
        if (z) {
            printQuoted(unsignedString);
        } else {
            print(unsignedString);
        }
    }

    @Override // androidx.media3.common.FlagSet.Builder
    public final void print(byte b) {
        if (this.forceQuoting) {
            printQuoted(String.valueOf(b & 255));
        } else {
            print(String.valueOf(b & 255));
        }
    }

    @Override // androidx.media3.common.FlagSet.Builder
    public final void print(short s) {
        if (this.forceQuoting) {
            printQuoted(String.valueOf(s & 65535));
        } else {
            print(String.valueOf(s & 65535));
        }
    }
}
