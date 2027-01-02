package kotlin.io;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class NoSuchFileException extends FileSystemException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoSuchFileException(File file) {
        super(file, null, "Cannot list files in a directory");
        Intrinsics.checkNotNullParameter(file, "file");
    }
}
