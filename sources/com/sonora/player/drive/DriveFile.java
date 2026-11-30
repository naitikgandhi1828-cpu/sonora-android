package com.sonora.player.drive;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.JsonElement;

/* loaded from: classes.dex */
public final class DriveFile {
    public static final Companion Companion = new Companion();
    public final String id;
    public final String md5Checksum;
    public final String mimeType;
    public final String modifiedTime;
    public final String name;
    public final DriveShortcut shortcutDetails;
    public final JsonElement size;
    public final Boolean trashed;

    public final class Companion {
        public final KSerializer serializer() {
            return DriveFile$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ DriveFile(int i, String str, String str2, String str3, JsonElement jsonElement, String str4, String str5, DriveShortcut driveShortcut, Boolean bool) {
        if ((i & 1) == 0) {
            this.id = null;
        } else {
            this.id = str;
        }
        if ((i & 2) == 0) {
            this.name = null;
        } else {
            this.name = str2;
        }
        if ((i & 4) == 0) {
            this.mimeType = null;
        } else {
            this.mimeType = str3;
        }
        if ((i & 8) == 0) {
            this.size = null;
        } else {
            this.size = jsonElement;
        }
        if ((i & 16) == 0) {
            this.modifiedTime = null;
        } else {
            this.modifiedTime = str4;
        }
        if ((i & 32) == 0) {
            this.md5Checksum = null;
        } else {
            this.md5Checksum = str5;
        }
        if ((i & 64) == 0) {
            this.shortcutDetails = null;
        } else {
            this.shortcutDetails = driveShortcut;
        }
        if ((i & 128) == 0) {
            this.trashed = null;
        } else {
            this.trashed = bool;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DriveFile)) {
            return false;
        }
        DriveFile driveFile = (DriveFile) obj;
        return Intrinsics.areEqual(this.id, driveFile.id) && Intrinsics.areEqual(this.name, driveFile.name) && Intrinsics.areEqual(this.mimeType, driveFile.mimeType) && Intrinsics.areEqual(this.size, driveFile.size) && Intrinsics.areEqual(this.modifiedTime, driveFile.modifiedTime) && Intrinsics.areEqual(this.md5Checksum, driveFile.md5Checksum) && Intrinsics.areEqual(this.shortcutDetails, driveFile.shortcutDetails) && Intrinsics.areEqual(this.trashed, driveFile.trashed);
    }

    public final int hashCode() {
        String str = this.id;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mimeType;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        JsonElement jsonElement = this.size;
        int hashCode4 = (hashCode3 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
        String str4 = this.modifiedTime;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.md5Checksum;
        int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        DriveShortcut driveShortcut = this.shortcutDetails;
        int hashCode7 = (hashCode6 + (driveShortcut == null ? 0 : driveShortcut.hashCode())) * 31;
        Boolean bool = this.trashed;
        return hashCode7 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "DriveFile(id=" + this.id + ", name=" + this.name + ", mimeType=" + this.mimeType + ", size=" + this.size + ", modifiedTime=" + this.modifiedTime + ", md5Checksum=" + this.md5Checksum + ", shortcutDetails=" + this.shortcutDetails + ", trashed=" + this.trashed + ")";
    }
}
