package com.sonora.player.drive;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;

/* loaded from: classes.dex */
public final class DriveShortcut {
    public static final Companion Companion = new Companion();
    public final String targetId;
    public final String targetMimeType;

    public final class Companion {
        public final KSerializer serializer() {
            return DriveShortcut$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ DriveShortcut(int i, String str, String str2) {
        if ((i & 1) == 0) {
            this.targetId = null;
        } else {
            this.targetId = str;
        }
        if ((i & 2) == 0) {
            this.targetMimeType = null;
        } else {
            this.targetMimeType = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DriveShortcut)) {
            return false;
        }
        DriveShortcut driveShortcut = (DriveShortcut) obj;
        return Intrinsics.areEqual(this.targetId, driveShortcut.targetId) && Intrinsics.areEqual(this.targetMimeType, driveShortcut.targetMimeType);
    }

    public final int hashCode() {
        String str = this.targetId;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.targetMimeType;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "DriveShortcut(targetId=" + this.targetId + ", targetMimeType=" + this.targetMimeType + ")";
    }
}
