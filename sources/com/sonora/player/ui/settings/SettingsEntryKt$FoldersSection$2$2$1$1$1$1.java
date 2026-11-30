package com.sonora.player.ui.settings;

import com.sonora.player.library.FolderRoot;
import com.sonora.player.library.MediaLibrary;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class SettingsEntryKt$FoldersSection$2$2$1$1$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ MediaLibrary $library;
    public final /* synthetic */ FolderRoot $root;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsEntryKt$FoldersSection$2$2$1$1$1$1(MediaLibrary mediaLibrary, FolderRoot folderRoot, Continuation continuation) {
        super(2, continuation);
        this.$library = mediaLibrary;
        this.$root = folderRoot;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SettingsEntryKt$FoldersSection$2$2$1$1$1$1(this.$library, this.$root, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SettingsEntryKt$FoldersSection$2$2$1$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FolderRoot folderRoot = this.$root;
            this.label = 1;
            if (this.$library.rescan(folderRoot.id, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
