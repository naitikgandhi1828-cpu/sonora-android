package com.sonora.player.drive;

import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;

/* loaded from: classes.dex */
public final class DriveLibraryStatus {
    public final int downloaded;
    public final int listed;
    public final int merged;
    public final int missing;

    public DriveLibraryStatus(int i, int i2, int i3, int i4) {
        this.downloaded = i;
        this.listed = i2;
        this.merged = i3;
        this.missing = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DriveLibraryStatus)) {
            return false;
        }
        DriveLibraryStatus driveLibraryStatus = (DriveLibraryStatus) obj;
        return this.downloaded == driveLibraryStatus.downloaded && this.listed == driveLibraryStatus.listed && this.merged == driveLibraryStatus.merged && this.missing == driveLibraryStatus.missing;
    }

    public final int hashCode() {
        return Integer.hashCode(this.missing) + Transition$$ExternalSyntheticOutline0.m(this.merged, Transition$$ExternalSyntheticOutline0.m(this.listed, Integer.hashCode(this.downloaded) * 31, 31), 31);
    }

    public final String toString() {
        return "DriveLibraryStatus(downloaded=" + this.downloaded + ", listed=" + this.listed + ", merged=" + this.merged + ", missing=" + this.missing + ")";
    }
}
