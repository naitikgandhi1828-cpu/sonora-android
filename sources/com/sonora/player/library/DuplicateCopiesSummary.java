package com.sonora.player.library;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;

/* loaded from: classes.dex */
public final class DuplicateCopiesSummary {
    public final long bytes;
    public final int count;
    public final int driveCount;

    public DuplicateCopiesSummary(int i, int i2, long j) {
        this.count = i;
        this.bytes = j;
        this.driveCount = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DuplicateCopiesSummary)) {
            return false;
        }
        DuplicateCopiesSummary duplicateCopiesSummary = (DuplicateCopiesSummary) obj;
        return this.count == duplicateCopiesSummary.count && this.bytes == duplicateCopiesSummary.bytes && this.driveCount == duplicateCopiesSummary.driveCount;
    }

    public final int hashCode() {
        return Integer.hashCode(this.driveCount) + Scale$$ExternalSyntheticOutline0.m(Integer.hashCode(this.count) * 31, 31, this.bytes);
    }

    public final String toString() {
        return "DuplicateCopiesSummary(count=" + this.count + ", bytes=" + this.bytes + ", driveCount=" + this.driveCount + ")";
    }
}
