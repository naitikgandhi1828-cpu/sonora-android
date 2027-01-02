package com.sonora.player.drive;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.EnumsKt;

/* loaded from: classes.dex */
public final class DriveIndexEntry {
    public static final Companion Companion = new Companion();
    public final String md5;
    public final String modifiedTime;
    public final String relativePath;
    public final long size;

    public final class Companion {
        public final KSerializer serializer() {
            return DriveIndexEntry$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ DriveIndexEntry(int i, String str, long j, String str2, String str3) {
        if (3 != (i & 3)) {
            EnumsKt.throwMissingFieldException(i, 3, DriveIndexEntry$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.relativePath = str;
        this.size = j;
        if ((i & 4) == 0) {
            this.md5 = null;
        } else {
            this.md5 = str2;
        }
        if ((i & 8) == 0) {
            this.modifiedTime = null;
        } else {
            this.modifiedTime = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DriveIndexEntry)) {
            return false;
        }
        DriveIndexEntry driveIndexEntry = (DriveIndexEntry) obj;
        return Intrinsics.areEqual(this.relativePath, driveIndexEntry.relativePath) && this.size == driveIndexEntry.size && Intrinsics.areEqual(this.md5, driveIndexEntry.md5) && Intrinsics.areEqual(this.modifiedTime, driveIndexEntry.modifiedTime);
    }

    public final int hashCode() {
        int m = Scale$$ExternalSyntheticOutline0.m(this.relativePath.hashCode() * 31, 31, this.size);
        String str = this.md5;
        int hashCode = (m + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.modifiedTime;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DriveIndexEntry(relativePath=");
        sb.append(this.relativePath);
        sb.append(", size=");
        sb.append(this.size);
        sb.append(", md5=");
        sb.append(this.md5);
        sb.append(", modifiedTime=");
        return Scale$$ExternalSyntheticOutline0.m(sb, this.modifiedTime, ")");
    }

    public DriveIndexEntry(String relativePath, long j, String str, String str2) {
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        this.relativePath = relativePath;
        this.size = j;
        this.md5 = str;
        this.modifiedTime = str2;
    }
}
