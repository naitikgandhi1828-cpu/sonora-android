package com.sonora.player.library;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class MediaLibrary$indexFilesNow$base$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ FolderRoot $root;
    public final /* synthetic */ MediaLibrary this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibrary$indexFilesNow$base$1(MediaLibrary mediaLibrary, FolderRoot folderRoot, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaLibrary;
        this.$root = folderRoot;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaLibrary$indexFilesNow$base$1(this.this$0, this.$root, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaLibrary$indexFilesNow$base$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        return MediaLibrary.access$resolve(this.this$0, this.$root);
    }
}
