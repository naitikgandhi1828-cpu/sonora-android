package com.sonora.player.library;

import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;

/* loaded from: classes.dex */
public final class SongsDeleteInfo {
    public final int cueOnlyCount;
    public final int driveCount;
    public final int fileCount;
    public final int songCount;

    public SongsDeleteInfo(int i, int i2, int i3, int i4) {
        this.songCount = i;
        this.fileCount = i2;
        this.driveCount = i3;
        this.cueOnlyCount = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SongsDeleteInfo)) {
            return false;
        }
        SongsDeleteInfo songsDeleteInfo = (SongsDeleteInfo) obj;
        return this.songCount == songsDeleteInfo.songCount && this.fileCount == songsDeleteInfo.fileCount && this.driveCount == songsDeleteInfo.driveCount && this.cueOnlyCount == songsDeleteInfo.cueOnlyCount;
    }

    public final int hashCode() {
        return Integer.hashCode(this.cueOnlyCount) + Transition$$ExternalSyntheticOutline0.m(this.driveCount, Transition$$ExternalSyntheticOutline0.m(this.fileCount, Integer.hashCode(this.songCount) * 31, 31), 31);
    }

    public final String toString() {
        return "SongsDeleteInfo(songCount=" + this.songCount + ", fileCount=" + this.fileCount + ", driveCount=" + this.driveCount + ", cueOnlyCount=" + this.cueOnlyCount + ")";
    }
}
