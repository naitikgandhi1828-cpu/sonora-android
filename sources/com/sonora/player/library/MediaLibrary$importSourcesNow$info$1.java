package com.sonora.player.library;

import coil.util.Contexts;
import com.sonora.player.App$$ExternalSyntheticLambda0;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class MediaLibrary$importSourcesNow$info$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ File $target;
    public final /* synthetic */ MediaLibrary this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibrary$importSourcesNow$info$1(MediaLibrary mediaLibrary, File file, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaLibrary;
        this.$target = file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaLibrary$importSourcesNow$info$1(this.this$0, this.$target, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaLibrary$importSourcesNow$info$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        LibraryEnvironment$Companion$android$6 libraryEnvironment$Companion$android$6 = this.this$0.env.reader;
        File file = this.$target;
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return Contexts.readKeeping(libraryEnvironment$Companion$android$6, file, null, name, new App$$ExternalSyntheticLambda0(13));
    }
}
