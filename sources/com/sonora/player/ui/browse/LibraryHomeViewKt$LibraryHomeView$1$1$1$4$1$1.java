package com.sonora.player.ui.browse;

import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.MediaLibrary$rescanAll$2;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class LibraryHomeViewKt$LibraryHomeView$1$1$1$4$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ MediaLibrary $library;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LibraryHomeViewKt$LibraryHomeView$1$1$1$4$1$1(MediaLibrary mediaLibrary, Continuation continuation) {
        super(2, continuation);
        this.$library = mediaLibrary;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LibraryHomeViewKt$LibraryHomeView$1$1$1$4$1$1(this.$library, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LibraryHomeViewKt$LibraryHomeView$1$1$1$4$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            MediaLibrary mediaLibrary = this.$library;
            Object withContext = JobKt.withContext(mediaLibrary.env.main, new MediaLibrary$rescanAll$2(mediaLibrary, null), this);
            if (withContext != coroutineSingletons) {
                withContext = unit;
            }
            if (withContext == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return unit;
    }
}
