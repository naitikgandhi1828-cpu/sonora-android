package com.sonora.player.library;

import com.sonora.player.library.FileRemover$Outcome;
import java.io.File;
import java.nio.file.AccessDeniedException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class MediaLibrary$deleteTracksNow$outcome$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ File $target;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibrary$deleteTracksNow$outcome$1(File file, Continuation continuation) {
        super(2, continuation);
        this.$target = file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaLibrary$deleteTracksNow$outcome$1(this.$target, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaLibrary$deleteTracksNow$outcome$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x009b, code lost:
    
        if (r6 == null) goto L44;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object createFailure;
        Object createFailure2;
        ResultKt.throwOnFailure(obj);
        FileRemover$Outcome.AlreadyGone alreadyGone = FileRemover$Outcome.AlreadyGone.INSTANCE;
        FileRemover$Outcome.Removed removed = FileRemover$Outcome.Removed.INSTANCE;
        File file = this.$target;
        Intrinsics.checkNotNullParameter(file, "file");
        try {
            Files.delete(file.toPath());
        } catch (SecurityException unused) {
            return new FileRemover$Outcome.Failed("Android didn't allow Sonora to delete this file. Delete it in the file manager instead.");
        } catch (AccessDeniedException unused2) {
            return new FileRemover$Outcome.Failed("Android didn't allow Sonora to delete this file. Delete it in the file manager instead.");
        } catch (NoSuchFileException unused3) {
            return alreadyGone;
        } catch (Throwable th) {
            try {
                createFailure = Boolean.valueOf(file.exists());
            } catch (Throwable th2) {
                createFailure = ResultKt.createFailure(th2);
            }
            Object obj2 = Boolean.TRUE;
            if (createFailure instanceof Result.Failure) {
                createFailure = obj2;
            }
            if (!((Boolean) createFailure).booleanValue()) {
                return alreadyGone;
            }
            try {
                createFailure2 = Boolean.valueOf(file.delete());
            } catch (Throwable th3) {
                createFailure2 = ResultKt.createFailure(th3);
            }
            Object obj3 = Boolean.FALSE;
            if (createFailure2 instanceof Result.Failure) {
                createFailure2 = obj3;
            }
            if (!((Boolean) createFailure2).booleanValue()) {
                String message = th.getMessage();
                if (message == null) {
                    message = "";
                }
                String lowerCase = message.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (StringsKt.contains(lowerCase, "read-only", false)) {
                    return new FileRemover$Outcome.Failed("This folder is read-only, so the file can't be deleted from here.");
                }
                if (StringsKt.contains(lowerCase, "permission denied", false) || StringsKt.contains(lowerCase, "not permitted", false)) {
                    return new FileRemover$Outcome.Failed("Android didn't allow Sonora to delete this file. Delete it in the file manager instead.");
                }
                String message2 = th.getMessage();
                if (message2 != null) {
                    if (StringsKt.isBlank(message2)) {
                        message2 = null;
                    }
                }
                message2 = th.getClass().getSimpleName();
                return new FileRemover$Outcome.Failed("The file couldn't be deleted. ".concat(message2));
            }
        }
        return removed;
    }
}
