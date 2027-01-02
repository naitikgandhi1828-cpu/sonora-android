package com.sonora.player.ui.tags;

import androidx.emoji2.text.MetadataRepo;
import com.sonora.player.App;
import com.sonora.player.library.Track;
import com.sonora.player.tags.online.LookupImages;
import com.sonora.player.tags.online.OnlineLyrics;
import com.sonora.player.tags.online.TagLookupError;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* loaded from: classes.dex */
public final class LyricsModel$search$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ String $id;
    public final /* synthetic */ MetadataRepo $query;
    public int label;
    public final /* synthetic */ LyricsModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LyricsModel$search$1(String str, LyricsModel lyricsModel, MetadataRepo metadataRepo, Continuation continuation) {
        super(2, continuation);
        this.$id = str;
        this.this$0 = lyricsModel;
        this.$query = metadataRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LyricsModel$search$1(this.$id, this.this$0, this.$query, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LyricsModel$search$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String obj2;
        OnlineLyrics onlineLyrics;
        Track currentTrack;
        String str = this.$id;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        LyricsModel lyricsModel = this.this$0;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DefaultScheduler defaultScheduler = Dispatchers.Default;
                LyricsModel$search$1$result$1 lyricsModel$search$1$result$1 = new LyricsModel$search$1$result$1(this.$query, null);
                this.label = 1;
                obj = JobKt.withContext(defaultScheduler, lyricsModel$search$1$result$1, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            onlineLyrics = (OnlineLyrics) obj;
            currentTrack = App.getPlayer().getCurrentTrack();
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            if (e2 instanceof TagLookupError) {
                int i2 = TagLookupError.$r8$clinit;
                if (e2.equals(LookupImages.getNoResults())) {
                    obj2 = "No lyrics found for this song.";
                    lyricsModel.setMessage(obj2);
                }
            }
            String message = e2.getMessage();
            obj2 = message == null ? e2.toString() : message;
            lyricsModel.setMessage(obj2);
        }
        if (!Intrinsics.areEqual(currentTrack != null ? currentTrack.id : null, str)) {
            return unit;
        }
        if (onlineLyrics.isInstrumental) {
            lyricsModel.setMessage("LRCLIB lists this song as an instrumental.");
        } else {
            lyricsModel.found$delegate.setValue(onlineLyrics);
            lyricsModel.foundForTrackID$delegate.setValue(str);
        }
        lyricsModel.isSearching$delegate.setValue(Boolean.FALSE);
        return unit;
    }
}
