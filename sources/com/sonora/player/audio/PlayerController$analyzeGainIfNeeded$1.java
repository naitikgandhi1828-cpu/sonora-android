package com.sonora.player.audio;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.Track;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class PlayerController$analyzeGainIfNeeded$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ File $file;
    public final /* synthetic */ Track $track;
    public final /* synthetic */ String $trackID;
    public int label;
    public final /* synthetic */ PlayerController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerController$analyzeGainIfNeeded$1(File file, Track track, PlayerController playerController, String str, Continuation continuation) {
        super(2, continuation);
        this.$file = file;
        this.$track = track;
        this.this$0 = playerController;
        this.$trackID = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PlayerController$analyzeGainIfNeeded$1(this.$file, this.$track, this.this$0, this.$trackID, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PlayerController$analyzeGainIfNeeded$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object, java.util.Map] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object withContext;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            File file = this.$file;
            Double d = this.$track.cueStart;
            double doubleValue = d != null ? d.doubleValue() : 0.0d;
            Track track = this.$track;
            Double d2 = track.cueEnd;
            double d3 = track.duration;
            this.label = 1;
            CoroutineContext coroutineContext = this._context;
            Intrinsics.checkNotNull(coroutineContext);
            withContext = JobKt.withContext(AnalysisThread.dispatcher, new LoudnessAnalyzer$measure$2(file, doubleValue, d2, d3, (Job) coroutineContext.get(Job.Key.$$INSTANCE), null), this);
            if (withContext == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            withContext = obj;
        }
        LoudnessAnalyzer$Result loudnessAnalyzer$Result = (LoudnessAnalyzer$Result) withContext;
        this.this$0.analyzing.remove(this.$trackID);
        if (loudnessAnalyzer$Result != null) {
            MediaLibrary mediaLibrary = this.this$0.library;
            double d4 = loudnessAnalyzer$Result.gainDB;
            double d5 = loudnessAnalyzer$Result.peak;
            String str = this.$trackID;
            mediaLibrary.getClass();
            Integer liveIndex = mediaLibrary.liveIndex(str);
            if (liveIndex == null) {
                Integer num = (Integer) mediaLibrary.hiddenIndex.get(str);
                if (num != null) {
                    int intValue = num.intValue();
                    Track track2 = (Track) CollectionsKt.getOrNull(intValue, mediaLibrary.hiddenTracks);
                    if (track2 != null) {
                        if (!Intrinsics.areEqual(track2.id, str)) {
                            track2 = null;
                        }
                        Track track3 = track2;
                        if (track3 != null) {
                            Float f = track3.replayGainTrack;
                            Float valueOf = Float.valueOf(f != null ? f.floatValue() : (float) d4);
                            Float f2 = track3.peakTrack;
                            Track copy$default = Track.copy$default(track3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, valueOf, null, Float.valueOf(f2 != null ? f2.floatValue() : (float) d5), null, null, 0L, 0L, 0, null, 0, null, false, -83886081, 15);
                            ArrayList mutableList = CollectionsKt.toMutableList((Collection) mediaLibrary.hiddenTracks);
                            mutableList.set(intValue, copy$default);
                            mediaLibrary.hiddenTracks = mutableList;
                        }
                    }
                }
            } else {
                Track track4 = (Track) mediaLibrary._tracks.get(liveIndex.intValue());
                SnapshotStateList snapshotStateList = mediaLibrary._tracks;
                int intValue2 = liveIndex.intValue();
                Float f3 = track4.replayGainTrack;
                Float valueOf2 = Float.valueOf(f3 != null ? f3.floatValue() : (float) d4);
                Float f4 = track4.peakTrack;
                snapshotStateList.set(intValue2, Track.copy$default(track4, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, valueOf2, null, Float.valueOf(f4 != null ? f4.floatValue() : (float) d5), null, null, 0L, 0L, 0, null, 0, null, false, -83886081, 15));
                mediaLibrary.scheduleSave();
            }
        }
        return Unit.INSTANCE;
    }
}
