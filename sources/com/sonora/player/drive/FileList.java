package com.sonora.player.drive;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.ArrayListSerializer;

/* loaded from: classes.dex */
public final class FileList {
    public final List files;
    public final String nextPageToken;
    public static final Companion Companion = new Companion();
    public static final KSerializer[] $childSerializers = {null, new ArrayListSerializer(DriveFile$$serializer.INSTANCE)};

    public final class Companion {
        public final KSerializer serializer() {
            return FileList$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ FileList(int i, String str, List list) {
        if ((i & 1) == 0) {
            this.nextPageToken = null;
        } else {
            this.nextPageToken = str;
        }
        if ((i & 2) == 0) {
            this.files = null;
        } else {
            this.files = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FileList)) {
            return false;
        }
        FileList fileList = (FileList) obj;
        return Intrinsics.areEqual(this.nextPageToken, fileList.nextPageToken) && Intrinsics.areEqual(this.files, fileList.files);
    }

    public final int hashCode() {
        String str = this.nextPageToken;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        List list = this.files;
        return hashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "FileList(nextPageToken=" + this.nextPageToken + ", files=" + this.files + ")";
    }
}
