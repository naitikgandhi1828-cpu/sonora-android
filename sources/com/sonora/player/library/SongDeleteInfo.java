package com.sonora.player.library;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SongDeleteInfo {
    public final int driveCount;
    public final int fileCount;
    public final String fileName;
    public final String folderName;
    public final boolean isCueOnly;
    public final String title;

    public SongDeleteInfo(int i, int i2, String str, String str2, String str3, boolean z) {
        this.title = str;
        this.fileName = str2;
        this.folderName = str3;
        this.fileCount = i;
        this.driveCount = i2;
        this.isCueOnly = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SongDeleteInfo)) {
            return false;
        }
        SongDeleteInfo songDeleteInfo = (SongDeleteInfo) obj;
        return Intrinsics.areEqual(this.title, songDeleteInfo.title) && Intrinsics.areEqual(this.fileName, songDeleteInfo.fileName) && Intrinsics.areEqual(this.folderName, songDeleteInfo.folderName) && this.fileCount == songDeleteInfo.fileCount && this.driveCount == songDeleteInfo.driveCount && this.isCueOnly == songDeleteInfo.isCueOnly;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isCueOnly) + Transition$$ExternalSyntheticOutline0.m(this.driveCount, Transition$$ExternalSyntheticOutline0.m(this.fileCount, Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.fileName), 31, this.folderName), 31), 31);
    }

    public final String toString() {
        return "SongDeleteInfo(title=" + this.title + ", fileName=" + this.fileName + ", folderName=" + this.folderName + ", fileCount=" + this.fileCount + ", driveCount=" + this.driveCount + ", isCueOnly=" + this.isCueOnly + ")";
    }
}
