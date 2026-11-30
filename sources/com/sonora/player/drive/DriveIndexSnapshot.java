package com.sonora.player.drive;

import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.StringSerializer;

/* loaded from: classes.dex */
public final class DriveIndexSnapshot {
    public final Map files;
    public final List ignored;
    public final List syncedFolders;
    public final int version;
    public static final Companion Companion = new Companion();
    public static final KSerializer[] $childSerializers = {null, new LinkedHashMapSerializer(DriveIndexEntry$$serializer.INSTANCE), new ArrayListSerializer(DriveSyncedFolder$$serializer.INSTANCE), new ArrayListSerializer(StringSerializer.INSTANCE)};

    public final class Companion {
        public final KSerializer serializer() {
            return DriveIndexSnapshot$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ DriveIndexSnapshot(int i, int i2, Map map, List list, List list2) {
        this.version = (i & 1) == 0 ? 1 : i2;
        if ((i & 2) == 0) {
            this.files = EmptyMap.INSTANCE;
        } else {
            this.files = map;
        }
        if ((i & 4) == 0) {
            this.syncedFolders = EmptyList.INSTANCE;
        } else {
            this.syncedFolders = list;
        }
        if ((i & 8) == 0) {
            this.ignored = null;
        } else {
            this.ignored = list2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DriveIndexSnapshot)) {
            return false;
        }
        DriveIndexSnapshot driveIndexSnapshot = (DriveIndexSnapshot) obj;
        return this.version == driveIndexSnapshot.version && Intrinsics.areEqual(this.files, driveIndexSnapshot.files) && Intrinsics.areEqual(this.syncedFolders, driveIndexSnapshot.syncedFolders) && Intrinsics.areEqual(this.ignored, driveIndexSnapshot.ignored);
    }

    public final int hashCode() {
        int hashCode = (this.syncedFolders.hashCode() + ((this.files.hashCode() + (Integer.hashCode(this.version) * 31)) * 31)) * 31;
        List list = this.ignored;
        return hashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        return "DriveIndexSnapshot(version=" + this.version + ", files=" + this.files + ", syncedFolders=" + this.syncedFolders + ", ignored=" + this.ignored + ")";
    }

    public DriveIndexSnapshot(Map files, List syncedFolders, List list, int i) {
        files = (i & 2) != 0 ? EmptyMap.INSTANCE : files;
        syncedFolders = (i & 4) != 0 ? EmptyList.INSTANCE : syncedFolders;
        list = (i & 8) != 0 ? null : list;
        Intrinsics.checkNotNullParameter(files, "files");
        Intrinsics.checkNotNullParameter(syncedFolders, "syncedFolders");
        this.version = 1;
        this.files = files;
        this.syncedFolders = syncedFolders;
        this.ignored = list;
    }
}
