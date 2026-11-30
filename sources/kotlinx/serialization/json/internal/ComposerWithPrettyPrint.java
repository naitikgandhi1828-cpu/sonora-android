package kotlinx.serialization.json.internal;

import androidx.media3.common.FlagSet;
import coil.memory.RealWeakMemoryCache;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;

/* loaded from: classes.dex */
public final class ComposerWithPrettyPrint extends FlagSet.Builder {
    public final Json json;
    public int level;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposerWithPrettyPrint(RealWeakMemoryCache realWeakMemoryCache, Json json) {
        super(realWeakMemoryCache);
        Intrinsics.checkNotNullParameter(json, "json");
        this.json = json;
    }

    @Override // androidx.media3.common.FlagSet.Builder
    public final void indent() {
        this.buildCalled = true;
        this.level++;
    }

    @Override // androidx.media3.common.FlagSet.Builder
    public final void nextItem() {
        this.buildCalled = false;
        print("\n");
        int i = this.level;
        for (int i2 = 0; i2 < i; i2++) {
            print(this.json.configuration.prettyPrintIndent);
        }
    }

    @Override // androidx.media3.common.FlagSet.Builder
    public final void nextItemIfNotFirst() {
        if (this.buildCalled) {
            this.buildCalled = false;
        } else {
            nextItem();
        }
    }

    @Override // androidx.media3.common.FlagSet.Builder
    public final void space() {
        print(' ');
    }

    @Override // androidx.media3.common.FlagSet.Builder
    public final void unIndent() {
        this.level--;
    }
}
