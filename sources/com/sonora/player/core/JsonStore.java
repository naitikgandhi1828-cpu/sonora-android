package com.sonora.player.core;

import com.sonora.player.App$$ExternalSyntheticLambda0;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.time.DurationKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.JsonImpl;

/* loaded from: classes.dex */
public abstract class JsonStore {
    public static final JsonImpl json = DurationKt.Json$default(new App$$ExternalSyntheticLambda0(7));

    public static Object load(File file, KSerializer serializer) {
        Object createFailure;
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        try {
            createFailure = file.isFile() ? json.decodeFromString(FilesKt.readText$default(file), serializer) : null;
        } catch (Throwable th) {
            createFailure = ResultKt.createFailure(th);
        }
        if (createFailure instanceof Result.Failure) {
            return null;
        }
        return createFailure;
    }

    public static void save(File file, KSerializer serializer, Object obj) {
        Object createFailure;
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        try {
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            File file2 = new File(file.getParentFile(), file.getName() + ".tmp");
            String encodeToString = json.encodeToString(serializer, obj);
            Charset charset = Charsets.UTF_8;
            Intrinsics.checkNotNullParameter(charset, "charset");
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                FilesKt.writeTextImpl(fileOutputStream, encodeToString, charset);
                CloseableKt.closeFinally(fileOutputStream, null);
                if (!file2.renameTo(file)) {
                    file.delete();
                    if (!file2.renameTo(file)) {
                        throw new IllegalStateException("Check failed.");
                    }
                }
                createFailure = Boolean.TRUE;
            } finally {
            }
        } catch (Throwable th) {
            createFailure = ResultKt.createFailure(th);
        }
        Object obj2 = Boolean.FALSE;
        if (createFailure instanceof Result.Failure) {
            createFailure = obj2;
        }
    }
}
