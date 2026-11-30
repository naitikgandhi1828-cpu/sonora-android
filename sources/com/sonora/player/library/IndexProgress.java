package com.sonora.player.library;

import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class IndexProgress {
    public final String currentPath;
    public final int processed;
    public final int total;

    public IndexProgress(int i, int i2, String str) {
        this.currentPath = str;
        this.processed = i;
        this.total = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IndexProgress)) {
            return false;
        }
        IndexProgress indexProgress = (IndexProgress) obj;
        return Intrinsics.areEqual(this.currentPath, indexProgress.currentPath) && this.processed == indexProgress.processed && this.total == indexProgress.total;
    }

    public final int hashCode() {
        return Integer.hashCode(this.total) + Transition$$ExternalSyntheticOutline0.m(this.processed, this.currentPath.hashCode() * 31, 31);
    }

    public final String toString() {
        return "IndexProgress(currentPath=" + this.currentPath + ", processed=" + this.processed + ", total=" + this.total + ")";
    }
}
