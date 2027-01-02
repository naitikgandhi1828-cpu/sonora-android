package com.sonora.player.library;

import com.sonora.player.library.LibraryEnvironment;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.concurrent.ExecutorService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.time.DurationKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class MediaLibrary$importSourcesNow$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ LibraryEnvironment.ImportSource $source;
    public final /* synthetic */ MediaLibrary this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibrary$importSourcesNow$2(MediaLibrary mediaLibrary, LibraryEnvironment.ImportSource importSource, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaLibrary;
        this.$source = importSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaLibrary$importSourcesNow$2(this.this$0, this.$source, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaLibrary$importSourcesNow$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        File file;
        StringBuilder sb;
        String sb2;
        ResultKt.throwOnFailure(obj);
        LibraryEnvironment.ImportSource importSource = this.$source;
        ExecutorService executorService = MediaLibrary.saveQueue;
        File file2 = new File((File) this.this$0.env.sonoraDir.invoke(), "Imported");
        try {
            file2.mkdirs();
            if (!file2.isDirectory()) {
                return null;
            }
            String trimStart = StringsKt.trimStart(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(importSource.displayName, '/', '_'), (char) 0, '_'), '.');
            if (trimStart.length() == 0) {
                return null;
            }
            file = new File(file2, "." + trimStart + "." + System.nanoTime() + ".part");
            try {
                InputStream inputStream = (InputStream) importSource.open.invoke();
                if (inputStream == null) {
                    return null;
                }
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        DurationKt.copyTo(inputStream, fileOutputStream, 8192);
                        CloseableKt.closeFinally(fileOutputStream, null);
                        CloseableKt.closeFinally(inputStream, null);
                        if (file.length() == 0) {
                            file.delete();
                            return null;
                        }
                        String deletingPathExtension = PathTextKt.deletingPathExtension(trimStart);
                        String pathExtension = PathTextKt.pathExtension(trimStart);
                        for (int i = 0; i < 1000; i++) {
                            if (i == 0) {
                                sb2 = trimStart;
                            } else {
                                if (pathExtension.length() == 0) {
                                    sb = new StringBuilder();
                                    sb.append(deletingPathExtension);
                                    sb.append(" (");
                                    sb.append(i);
                                    sb.append(")");
                                } else {
                                    sb = new StringBuilder();
                                    sb.append(deletingPathExtension);
                                    sb.append(" (");
                                    sb.append(i);
                                    sb.append(").");
                                    sb.append(pathExtension);
                                }
                                sb2 = sb.toString();
                            }
                            File file3 = new File(file2, sb2);
                            if (file3.exists()) {
                                if (MediaLibrary.sameContent(file3, file)) {
                                    file.delete();
                                }
                            } else if (!file.renameTo(file3)) {
                                file.delete();
                                return null;
                            }
                            return file3;
                        }
                        file.delete();
                        return null;
                    } finally {
                    }
                } finally {
                }
            } catch (Throwable unused) {
                if (file == null) {
                    return null;
                }
                try {
                    file.delete();
                    return null;
                } catch (Throwable th) {
                    ResultKt.createFailure(th);
                    return null;
                }
            }
        } catch (Throwable unused2) {
            file = null;
        }
    }
}
