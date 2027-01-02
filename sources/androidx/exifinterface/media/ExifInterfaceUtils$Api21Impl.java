package androidx.exifinterface.media;

import android.system.Os;
import java.io.FileDescriptor;

/* loaded from: classes.dex */
public abstract class ExifInterfaceUtils$Api21Impl {
    public static void close(FileDescriptor fileDescriptor) {
        Os.close(fileDescriptor);
    }

    public static FileDescriptor dup(FileDescriptor fileDescriptor) {
        return Os.dup(fileDescriptor);
    }

    public static long lseek(FileDescriptor fileDescriptor, long j, int i) {
        return Os.lseek(fileDescriptor, j, i);
    }
}
