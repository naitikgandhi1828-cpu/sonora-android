package com.sonora.player.library;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import coil.util.Lifecycles;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.EnumsKt;

/* loaded from: classes.dex */
public final class FolderRoot {
    public static final Companion Companion = new Companion();
    public final String appRelativePath;
    public final long dateAdded;
    public final String displayName;
    public final String id;
    public final String path;
    public final int trackCount;

    public final class Companion {
        public final KSerializer serializer() {
            return FolderRoot$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ FolderRoot(int i, String str, String str2, String str3, long j, int i2, String str4) {
        if (6 != (i & 6)) {
            EnumsKt.throwMissingFieldException(i, 6, FolderRoot$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.id = (i & 1) == 0 ? Lifecycles.newId() : str;
        this.displayName = str2;
        this.path = str3;
        if ((i & 8) == 0) {
            this.dateAdded = System.currentTimeMillis();
        } else {
            this.dateAdded = j;
        }
        if ((i & 16) == 0) {
            this.trackCount = 0;
        } else {
            this.trackCount = i2;
        }
        if ((i & 32) == 0) {
            this.appRelativePath = null;
        } else {
            this.appRelativePath = str4;
        }
    }

    public static FolderRoot copy$default(FolderRoot folderRoot, int i, String str, int i2) {
        String id = folderRoot.id;
        String displayName = folderRoot.displayName;
        String path = folderRoot.path;
        long j = folderRoot.dateAdded;
        if ((i2 & 16) != 0) {
            i = folderRoot.trackCount;
        }
        int i3 = i;
        if ((i2 & 32) != 0) {
            str = folderRoot.appRelativePath;
        }
        folderRoot.getClass();
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(path, "path");
        return new FolderRoot(id, displayName, path, j, i3, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FolderRoot)) {
            return false;
        }
        FolderRoot folderRoot = (FolderRoot) obj;
        return Intrinsics.areEqual(this.id, folderRoot.id) && Intrinsics.areEqual(this.displayName, folderRoot.displayName) && Intrinsics.areEqual(this.path, folderRoot.path) && this.dateAdded == folderRoot.dateAdded && this.trackCount == folderRoot.trackCount && Intrinsics.areEqual(this.appRelativePath, folderRoot.appRelativePath);
    }

    public final int hashCode() {
        int m = Transition$$ExternalSyntheticOutline0.m(this.trackCount, Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.displayName), 31, this.path), 31, this.dateAdded), 31);
        String str = this.appRelativePath;
        return m + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FolderRoot(id=");
        sb.append(this.id);
        sb.append(", displayName=");
        sb.append(this.displayName);
        sb.append(", path=");
        sb.append(this.path);
        sb.append(", dateAdded=");
        sb.append(this.dateAdded);
        sb.append(", trackCount=");
        sb.append(this.trackCount);
        sb.append(", appRelativePath=");
        return Scale$$ExternalSyntheticOutline0.m(sb, this.appRelativePath, ")");
    }

    public FolderRoot(String id, String str, String str2, long j, int i, String str3) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.displayName = str;
        this.path = str2;
        this.dateAdded = j;
        this.trackCount = i;
        this.appRelativePath = str3;
    }

    public /* synthetic */ FolderRoot(String str, String str2, String str3) {
        this(Lifecycles.newId(), str, str2, System.currentTimeMillis(), 0, str3);
    }
}
