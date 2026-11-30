package com.sonora.player.ui.browse;

import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.MediaLibrary$deleteSongs$4;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class SongSelectionKt$SelectionDialogsHost$2$1$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ boolean $fromDrive;
    public final /* synthetic */ List $ids;
    public final /* synthetic */ MediaLibrary $library;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SongSelectionKt$SelectionDialogsHost$2$1$1$1(MediaLibrary mediaLibrary, List list, boolean z, Continuation continuation) {
        super(2, continuation);
        this.$library = mediaLibrary;
        this.$ids = list;
        this.$fromDrive = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SongSelectionKt$SelectionDialogsHost$2$1$1$1 songSelectionKt$SelectionDialogsHost$2$1$1$1 = new SongSelectionKt$SelectionDialogsHost$2$1$1$1(this.$library, this.$ids, this.$fromDrive, continuation);
        songSelectionKt$SelectionDialogsHost$2$1$1$1.L$0 = obj;
        return songSelectionKt$SelectionDialogsHost$2$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SongSelectionKt$SelectionDialogsHost$2$1$1$1) create((Function2) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Function2 function2 = (Function2) this.L$0;
            this.label = 1;
            MediaLibrary mediaLibrary = this.$library;
            obj = JobKt.withContext(mediaLibrary.env.main, new MediaLibrary$deleteSongs$4(mediaLibrary, this.$ids, null, function2, this.$fromDrive), this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
