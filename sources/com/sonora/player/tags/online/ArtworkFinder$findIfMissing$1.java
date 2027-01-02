package com.sonora.player.tags.online;

import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import com.sonora.player.App;
import com.sonora.player.library.Track;
import com.sonora.player.settings.AppSettings;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class ArtworkFinder$findIfMissing$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Track $track;
    public int label;
    public final /* synthetic */ ArtworkFinder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArtworkFinder$findIfMissing$1(ArtworkFinder artworkFinder, Track track, Continuation continuation) {
        super(2, continuation);
        this.this$0 = artworkFinder;
        this.$track = track;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ArtworkFinder$findIfMissing$1(this.this$0, this.$track, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ArtworkFinder$findIfMissing$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        ArtworkFinder artworkFinder = this.this$0;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AppSettings settings = App.getSettings();
            boolean booleanValue = ((Boolean) settings.downloadMissingArtwork$delegate.getValue(AppSettings.$$delegatedProperties[82])).booleanValue();
            this.label = 1;
            obj = artworkFinder.find(this.$track, booleanValue, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = artworkFinder.lastFoundCount$delegate;
            parcelableSnapshotMutableIntState.setIntValue(parcelableSnapshotMutableIntState.getIntValue() + 1);
        }
        return Unit.INSTANCE;
    }
}
