package com.sonora.player.drive;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DriveCandidate {
    public final List folders;
    public final DriveItem item;

    public DriveCandidate(DriveItem item, List folders) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(folders, "folders");
        this.item = item;
        this.folders = folders;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DriveCandidate)) {
            return false;
        }
        DriveCandidate driveCandidate = (DriveCandidate) obj;
        return Intrinsics.areEqual(this.item, driveCandidate.item) && Intrinsics.areEqual(this.folders, driveCandidate.folders);
    }

    public final int hashCode() {
        return this.folders.hashCode() + (this.item.hashCode() * 31);
    }

    public final String toString() {
        return "DriveCandidate(item=" + this.item + ", folders=" + this.folders + ")";
    }
}
