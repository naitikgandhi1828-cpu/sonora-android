package com.sonora.player.drive;

import com.google.android.gms.signin.zaa;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class GoogleDriveManager$ensureRecovered$2$landed$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Object $interrupted;
    public final /* synthetic */ GoogleDriveManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleDriveManager$ensureRecovered$2$landed$1(GoogleDriveManager googleDriveManager, List list, Continuation continuation) {
        super(2, continuation);
        this.this$0 = googleDriveManager;
        this.$interrupted = list;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GoogleDriveManager$ensureRecovered$2$landed$1(this.this$0, this.$interrupted, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GoogleDriveManager$ensureRecovered$2$landed$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object, java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        GoogleDriveManager googleDriveManager = this.this$0;
        DriveAPI driveAPI = googleDriveManager.api;
        driveAPI.getClass();
        try {
            File[] listFiles = driveAPI.stagingFolder.listFiles();
            if (listFiles != null) {
                for (File file : listFiles) {
                    Intrinsics.checkNotNull(file);
                    FilesKt.deleteRecursively(file);
                }
            }
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
        googleDriveManager.platform.getClass();
        File driveDir = zaa.getDriveDir();
        ?? interrupted = this.$interrupted;
        Intrinsics.checkNotNullParameter(interrupted, "interrupted");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (DriveInterrupted driveInterrupted : interrupted) {
            if (driveInterrupted.fresh) {
                DriveIndexEntry driveIndexEntry = driveInterrupted.entry;
                File file2 = new File(driveDir, driveIndexEntry.relativePath);
                if (file2.isFile()) {
                    long length = file2.length();
                    boolean z = driveInterrupted.isVideo;
                    Long l = driveInterrupted.expectedSize;
                    boolean z2 = (z || l == null || l.longValue() <= 0 || length == l.longValue()) ? false : true;
                    if (length <= 0 || z2) {
                        try {
                            file2.delete();
                        } catch (Throwable th2) {
                            ResultKt.createFailure(th2);
                        }
                    } else {
                        if (z && l != null) {
                            length = l.longValue();
                        }
                        String relativePath = driveIndexEntry.relativePath;
                        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
                        linkedHashMap.put(driveInterrupted.id, new DriveIndexEntry(relativePath, length, driveIndexEntry.md5, driveIndexEntry.modifiedTime));
                    }
                }
            }
        }
        return linkedHashMap;
    }
}
