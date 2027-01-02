package com.sonora.player.drive;

import java.util.Set;

/* loaded from: classes.dex */
public final class DriveLibraryPaths {
    public final Object listed;
    public final Object merged;

    public DriveLibraryPaths(Set set, Set set2) {
        this.listed = set;
        this.merged = set2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DriveLibraryPaths)) {
            return false;
        }
        DriveLibraryPaths driveLibraryPaths = (DriveLibraryPaths) obj;
        return this.listed.equals(driveLibraryPaths.listed) && this.merged.equals(driveLibraryPaths.merged);
    }

    public final int hashCode() {
        return this.merged.hashCode() + (this.listed.hashCode() * 31);
    }

    public final String toString() {
        return "DriveLibraryPaths(listed=" + this.listed + ", merged=" + this.merged + ")";
    }
}
