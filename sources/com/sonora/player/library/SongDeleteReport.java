package com.sonora.player.library;

import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SongDeleteReport {
    public final int deleted;
    public final long freedBytes;
    public final int movedToDriveBin;
    public final List problems;

    public SongDeleteReport(int i, int i2, List list, long j) {
        this.deleted = i;
        this.movedToDriveBin = i2;
        this.problems = list;
        this.freedBytes = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SongDeleteReport)) {
            return false;
        }
        SongDeleteReport songDeleteReport = (SongDeleteReport) obj;
        return this.deleted == songDeleteReport.deleted && this.movedToDriveBin == songDeleteReport.movedToDriveBin && Intrinsics.areEqual(this.problems, songDeleteReport.problems) && this.freedBytes == songDeleteReport.freedBytes;
    }

    public final int hashCode() {
        return Long.hashCode(this.freedBytes) + ((this.problems.hashCode() + Transition$$ExternalSyntheticOutline0.m(this.movedToDriveBin, Integer.hashCode(this.deleted) * 31, 31)) * 31);
    }

    public final String toString() {
        return "SongDeleteReport(deleted=" + this.deleted + ", movedToDriveBin=" + this.movedToDriveBin + ", problems=" + this.problems + ", freedBytes=" + this.freedBytes + ")";
    }
}
