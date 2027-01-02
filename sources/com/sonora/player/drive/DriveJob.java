package com.sonora.player.drive;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DriveJob {
    public final Long expectedSize;
    public final String id;
    public final boolean isVideo;
    public final String md5;
    public final String modifiedTime;
    public final String name;
    public final String relativePath;
    public final boolean wifiOnly;

    public DriveJob(Long l, String id, String name, String relativePath, String str, String str2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        this.id = id;
        this.name = name;
        this.relativePath = relativePath;
        this.expectedSize = l;
        this.md5 = str;
        this.modifiedTime = str2;
        this.wifiOnly = z;
        this.isVideo = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DriveJob)) {
            return false;
        }
        DriveJob driveJob = (DriveJob) obj;
        return Intrinsics.areEqual(this.id, driveJob.id) && Intrinsics.areEqual(this.name, driveJob.name) && Intrinsics.areEqual(this.relativePath, driveJob.relativePath) && Intrinsics.areEqual(this.expectedSize, driveJob.expectedSize) && Intrinsics.areEqual(this.md5, driveJob.md5) && Intrinsics.areEqual(this.modifiedTime, driveJob.modifiedTime) && this.wifiOnly == driveJob.wifiOnly && this.isVideo == driveJob.isVideo;
    }

    public final int hashCode() {
        int m = Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.name), 31, this.relativePath);
        Long l = this.expectedSize;
        int hashCode = (m + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.md5;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.modifiedTime;
        return Boolean.hashCode(this.isVideo) + Scale$$ExternalSyntheticOutline0.m((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.wifiOnly);
    }

    public final String toString() {
        return "DriveJob(id=" + this.id + ", name=" + this.name + ", relativePath=" + this.relativePath + ", expectedSize=" + this.expectedSize + ", md5=" + this.md5 + ", modifiedTime=" + this.modifiedTime + ", wifiOnly=" + this.wifiOnly + ", isVideo=" + this.isVideo + ")";
    }
}
