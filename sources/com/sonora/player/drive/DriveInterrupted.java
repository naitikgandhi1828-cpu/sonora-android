package com.sonora.player.drive;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DriveInterrupted {
    public final DriveIndexEntry entry;
    public final Long expectedSize;
    public final boolean fresh;
    public final String id;
    public final boolean isVideo;

    public DriveInterrupted(String id, DriveIndexEntry entry, boolean z, boolean z2, Long l) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(entry, "entry");
        this.id = id;
        this.entry = entry;
        this.fresh = z;
        this.isVideo = z2;
        this.expectedSize = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DriveInterrupted)) {
            return false;
        }
        DriveInterrupted driveInterrupted = (DriveInterrupted) obj;
        return Intrinsics.areEqual(this.id, driveInterrupted.id) && Intrinsics.areEqual(this.entry, driveInterrupted.entry) && this.fresh == driveInterrupted.fresh && this.isVideo == driveInterrupted.isVideo && Intrinsics.areEqual(this.expectedSize, driveInterrupted.expectedSize);
    }

    public final int hashCode() {
        int m = Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m((this.entry.hashCode() + (this.id.hashCode() * 31)) * 31, 31, this.fresh), 31, this.isVideo);
        Long l = this.expectedSize;
        return m + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "DriveInterrupted(id=" + this.id + ", entry=" + this.entry + ", fresh=" + this.fresh + ", isVideo=" + this.isVideo + ", expectedSize=" + this.expectedSize + ")";
    }
}
