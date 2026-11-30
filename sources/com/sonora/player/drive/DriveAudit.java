package com.sonora.player.drive;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DriveAudit {
    public final long bytes;
    public final List missing;

    public DriveAudit(long j, List list) {
        this.bytes = j;
        this.missing = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DriveAudit)) {
            return false;
        }
        DriveAudit driveAudit = (DriveAudit) obj;
        return this.bytes == driveAudit.bytes && Intrinsics.areEqual(this.missing, driveAudit.missing);
    }

    public final int hashCode() {
        return this.missing.hashCode() + (Long.hashCode(this.bytes) * 31);
    }

    public final String toString() {
        return "DriveAudit(bytes=" + this.bytes + ", missing=" + this.missing + ")";
    }
}
