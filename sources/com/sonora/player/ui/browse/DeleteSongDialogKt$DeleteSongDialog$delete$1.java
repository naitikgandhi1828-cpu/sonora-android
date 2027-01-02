package com.sonora.player.ui.browse;

import androidx.compose.runtime.MutableState;
import coil.size.Dimension;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.MediaLibrary$deleteSongs$2;
import com.sonora.player.library.SongDeleteReport;
import com.sonora.player.ui.common.Haptics;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class DeleteSongDialogKt$DeleteSongDialog$delete$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ MutableState $deleted$delegate;
    public final /* synthetic */ boolean $fromDrive;
    public final /* synthetic */ MediaLibrary $library;
    public final /* synthetic */ MutableState $problemText$delegate;
    public final /* synthetic */ String $trackId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeleteSongDialogKt$DeleteSongDialog$delete$1(MediaLibrary mediaLibrary, String str, boolean z, MutableState mutableState, MutableState mutableState2, Continuation continuation) {
        super(2, continuation);
        this.$library = mediaLibrary;
        this.$trackId = str;
        this.$fromDrive = z;
        this.$problemText$delegate = mutableState;
        this.$deleted$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DeleteSongDialogKt$DeleteSongDialog$delete$1(this.$library, this.$trackId, this.$fromDrive, this.$problemText$delegate, this.$deleted$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeleteSongDialogKt$DeleteSongDialog$delete$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        MediaLibrary mediaLibrary = this.$library;
        String str = this.$trackId;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List listOf = Dimension.listOf(str);
            this.label = 1;
            obj = JobKt.withContext(mediaLibrary.env.main, new MediaLibrary$deleteSongs$2(mediaLibrary, listOf, this.$fromDrive, null), this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        SongDeleteReport songDeleteReport = (SongDeleteReport) obj;
        if (songDeleteReport.problems.isEmpty()) {
            Haptics.success();
        } else {
            this.$problemText$delegate.setValue(CollectionsKt.joinToString$default(songDeleteReport.problems, "\n\n", null, null, null, 62));
        }
        if (mediaLibrary.track(str) == null) {
            ((Function0) this.$deleted$delegate.getValue()).invoke();
        }
        return Unit.INSTANCE;
    }
}
