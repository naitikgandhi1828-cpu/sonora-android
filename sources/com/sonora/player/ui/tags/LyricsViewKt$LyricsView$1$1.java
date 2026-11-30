package com.sonora.player.ui.tags;

import androidx.compose.runtime.MutableState;
import com.sonora.player.library.Track;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.StandaloneCoroutine;

/* loaded from: classes.dex */
public final class LyricsViewKt$LyricsView$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ LyricsModel $model;
    public final /* synthetic */ MutableState $shownTrackId$delegate;
    public final /* synthetic */ Track $track;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LyricsViewKt$LyricsView$1$1(Track track, LyricsModel lyricsModel, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$track = track;
        this.$model = lyricsModel;
        this.$shownTrackId$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LyricsViewKt$LyricsView$1$1(this.$track, this.$model, this.$shownTrackId$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LyricsViewKt$LyricsView$1$1 lyricsViewKt$LyricsView$1$1 = (LyricsViewKt$LyricsView$1$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        lyricsViewKt$LyricsView$1$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        MutableState mutableState = this.$shownTrackId$delegate;
        String str = (String) mutableState.getValue();
        Track track = this.$track;
        if (!Intrinsics.areEqual(str, track != null ? track.id : null)) {
            mutableState.setValue(track != null ? track.id : null);
            LyricsModel lyricsModel = this.$model;
            StandaloneCoroutine standaloneCoroutine = lyricsModel.job;
            if (standaloneCoroutine != null) {
                standaloneCoroutine.cancel(null);
            }
            lyricsModel.found$delegate.setValue(null);
            lyricsModel.foundForTrackID$delegate.setValue(null);
            lyricsModel.isSearching$delegate.setValue(Boolean.FALSE);
            lyricsModel.setMessage(null);
        }
        return Unit.INSTANCE;
    }
}
