package com.sonora.player.library;

import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TagEditResult {
    public final List failures;
    public final int libraryOnly;
    public final int written;

    public TagEditResult(int i, int i2, List list) {
        this.written = i;
        this.libraryOnly = i2;
        this.failures = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TagEditResult)) {
            return false;
        }
        TagEditResult tagEditResult = (TagEditResult) obj;
        return this.written == tagEditResult.written && this.libraryOnly == tagEditResult.libraryOnly && Intrinsics.areEqual(this.failures, tagEditResult.failures);
    }

    public final int hashCode() {
        return this.failures.hashCode() + Transition$$ExternalSyntheticOutline0.m(this.libraryOnly, Integer.hashCode(this.written) * 31, 31);
    }

    public final String toString() {
        return "TagEditResult(written=" + this.written + ", libraryOnly=" + this.libraryOnly + ", failures=" + this.failures + ")";
    }
}
