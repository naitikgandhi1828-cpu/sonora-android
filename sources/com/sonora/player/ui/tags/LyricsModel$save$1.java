package com.sonora.player.ui.tags;

import coil.size.Dimension;
import com.sonora.player.App;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.MediaLibrary$applyTagEdit$2;
import com.sonora.player.library.TagEditResult;
import com.sonora.player.library.Track;
import com.sonora.player.tags.ArtworkChange;
import com.sonora.player.tags.TagSet;
import com.sonora.player.ui.common.Haptics;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class LyricsModel$save$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ TagSet $tags;
    public final /* synthetic */ Track $track;
    public final /* synthetic */ boolean $write;
    public int label;
    public final /* synthetic */ LyricsModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LyricsModel$save$1(Track track, TagSet tagSet, boolean z, LyricsModel lyricsModel, Continuation continuation) {
        super(2, continuation);
        this.$track = track;
        this.$tags = tagSet;
        this.$write = z;
        this.this$0 = lyricsModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LyricsModel$save$1(this.$track, this.$tags, this.$write, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LyricsModel$save$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String message;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MediaLibrary library = App.getLibrary();
                List listOf = Dimension.listOf(this.$track.id);
                TagSet tagSet = this.$tags;
                ArtworkChange.Keep keep = ArtworkChange.Keep.INSTANCE;
                boolean z = this.$write;
                this.label = 1;
                obj = JobKt.withContext(library.env.main, new MediaLibrary$applyTagEdit$2(library, listOf, tagSet, keep, z, null), this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Pair pair = (Pair) CollectionsKt.firstOrNull(((TagEditResult) obj).failures);
            message = pair != null ? (String) pair.second : null;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            message = e2.getMessage();
            if (message == null) {
                message = "The save didn't finish.";
            }
        }
        Boolean bool = Boolean.FALSE;
        LyricsModel lyricsModel = this.this$0;
        lyricsModel.isSaving$delegate.setValue(bool);
        if (message != null) {
            lyricsModel.setMessage("Saved in Sonora, but the file couldn't be updated: ".concat(message));
        } else {
            lyricsModel.found$delegate.setValue(null);
            lyricsModel.foundForTrackID$delegate.setValue(null);
            Haptics.success();
        }
        return Unit.INSTANCE;
    }
}
