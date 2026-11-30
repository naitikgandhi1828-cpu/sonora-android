package com.sonora.player.drive;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.StringSerializer;

/* loaded from: classes.dex */
public final class DriveSyncedFolder {
    public final String displayPath;
    public final String id;
    public final Long lastSynced;
    public final String name;
    public final List pathComponents;
    public static final Companion Companion = new Companion();
    public static final KSerializer[] $childSerializers = {null, null, new ArrayListSerializer(StringSerializer.INSTANCE), null, null};

    public final class Companion {
        public final KSerializer serializer() {
            return DriveSyncedFolder$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ DriveSyncedFolder(int i, String str, String str2, List list, String str3, Long l) {
        if (15 != (i & 15)) {
            EnumsKt.throwMissingFieldException(i, 15, DriveSyncedFolder$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.id = str;
        this.name = str2;
        this.pathComponents = list;
        this.displayPath = str3;
        if ((i & 16) == 0) {
            this.lastSynced = null;
        } else {
            this.lastSynced = l;
        }
    }

    public static DriveSyncedFolder copy$default(DriveSyncedFolder driveSyncedFolder, Long l) {
        String id = driveSyncedFolder.id;
        String name = driveSyncedFolder.name;
        List pathComponents = driveSyncedFolder.pathComponents;
        String displayPath = driveSyncedFolder.displayPath;
        driveSyncedFolder.getClass();
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(pathComponents, "pathComponents");
        Intrinsics.checkNotNullParameter(displayPath, "displayPath");
        return new DriveSyncedFolder(id, name, pathComponents, displayPath, l);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DriveSyncedFolder)) {
            return false;
        }
        DriveSyncedFolder driveSyncedFolder = (DriveSyncedFolder) obj;
        return Intrinsics.areEqual(this.id, driveSyncedFolder.id) && Intrinsics.areEqual(this.name, driveSyncedFolder.name) && Intrinsics.areEqual(this.pathComponents, driveSyncedFolder.pathComponents) && Intrinsics.areEqual(this.displayPath, driveSyncedFolder.displayPath) && Intrinsics.areEqual(this.lastSynced, driveSyncedFolder.lastSynced);
    }

    public final int hashCode() {
        int m = Scale$$ExternalSyntheticOutline0.m((this.pathComponents.hashCode() + Scale$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.name)) * 31, 31, this.displayPath);
        Long l = this.lastSynced;
        return m + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "DriveSyncedFolder(id=" + this.id + ", name=" + this.name + ", pathComponents=" + this.pathComponents + ", displayPath=" + this.displayPath + ", lastSynced=" + this.lastSynced + ")";
    }

    public DriveSyncedFolder(String id, String name, List pathComponents, String displayPath, Long l) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(pathComponents, "pathComponents");
        Intrinsics.checkNotNullParameter(displayPath, "displayPath");
        this.id = id;
        this.name = name;
        this.pathComponents = pathComponents;
        this.displayPath = displayPath;
        this.lastSynced = l;
    }
}
