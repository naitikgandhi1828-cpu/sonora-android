package com.sonora.player.drive;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DriveItem {
    public final String id;
    public final boolean isFolder;
    public final boolean isVideo;
    public final String localName;
    public final String md5;
    public final String modifiedTime;
    public final String name;
    public final Long size;

    public DriveItem(Long l, String id, String name, String str, String str2, String localName, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(localName, "localName");
        this.id = id;
        this.name = name;
        this.isFolder = z;
        this.size = l;
        this.modifiedTime = str;
        this.md5 = str2;
        this.localName = localName;
        this.isVideo = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DriveItem)) {
            return false;
        }
        DriveItem driveItem = (DriveItem) obj;
        return Intrinsics.areEqual(this.id, driveItem.id) && Intrinsics.areEqual(this.name, driveItem.name) && this.isFolder == driveItem.isFolder && Intrinsics.areEqual(this.size, driveItem.size) && Intrinsics.areEqual(this.modifiedTime, driveItem.modifiedTime) && Intrinsics.areEqual(this.md5, driveItem.md5) && Intrinsics.areEqual(this.localName, driveItem.localName) && this.isVideo == driveItem.isVideo;
    }

    public final int hashCode() {
        int m = Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.name), 31, this.isFolder);
        Long l = this.size;
        int hashCode = (m + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.modifiedTime;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.md5;
        return Boolean.hashCode(this.isVideo) + Scale$$ExternalSyntheticOutline0.m((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.localName);
    }

    public final String toString() {
        return "DriveItem(id=" + this.id + ", name=" + this.name + ", isFolder=" + this.isFolder + ", size=" + this.size + ", modifiedTime=" + this.modifiedTime + ", md5=" + this.md5 + ", localName=" + this.localName + ", isVideo=" + this.isVideo + ")";
    }
}
