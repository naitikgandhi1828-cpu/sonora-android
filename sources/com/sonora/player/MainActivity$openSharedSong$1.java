package com.sonora.player;

import android.net.Uri;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import coil.size.Dimension;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.ui.browse.BrowseLogic;
import com.sonora.player.ui.common.Toasts;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class MainActivity$openSharedSong$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Uri $uri;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainActivity$openSharedSong$1(Uri uri, Continuation continuation) {
        super(2, continuation);
        this.$uri = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MainActivity$openSharedSong$1(this.$uri, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MainActivity$openSharedSong$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MediaLibrary library = App.getLibrary();
            List listOf = Dimension.listOf(this.$uri);
            this.label = 1;
            obj = library.importFiles(listOf, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        MediaLibrary.ImportFilesResult importFilesResult = (MediaLibrary.ImportFilesResult) obj;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = Toasts.current$delegate;
        Toasts.show(2500L, (importFilesResult.added != 0 || importFilesResult.failed <= 0) ? BrowseLogic.importFilesSummary(importFilesResult) : "That file could not be added to your library.", importFilesResult.added > 0 ? "checkmark.circle" : null);
        return Unit.INSTANCE;
    }
}
