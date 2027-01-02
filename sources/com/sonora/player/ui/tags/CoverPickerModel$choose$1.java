package com.sonora.player.ui.tags;

import com.sonora.player.tags.online.CoverCandidate;
import com.sonora.player.tags.online.DeezerLookup;
import com.sonora.player.tags.online.LookupSource;
import com.sonora.player.tags.online.OnlineTagLookup;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class CoverPickerModel$choose$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ CoverCandidate $cover;
    public final /* synthetic */ Function0 $dismiss;
    public final /* synthetic */ Function1 $onPick;
    public int label;
    public final /* synthetic */ CoverPickerModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverPickerModel$choose$1(CoverCandidate coverCandidate, CoverPickerModel coverPickerModel, Function1 function1, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.$cover = coverCandidate;
        this.this$0 = coverPickerModel;
        this.$onPick = function1;
        this.$dismiss = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CoverPickerModel$choose$1(this.$cover, this.this$0, this.$onPick, this.$dismiss, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CoverPickerModel$choose$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String obj2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        CoverCandidate coverCandidate = this.$cover;
        CoverPickerModel coverPickerModel = this.this$0;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OnlineTagLookup onlineTagLookup = OnlineTagLookup.INSTANCE;
                this.label = 1;
                obj = DeezerLookup.INSTANCE$1.downloadArtwork(coverCandidate.fullURL, coverCandidate.fallbackURL, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            coverPickerModel.downloadingID$delegate.setValue(null);
            this.$onPick.invoke((byte[]) obj);
            this.$dismiss.invoke();
        } catch (CancellationException e) {
            coverPickerModel.downloadingID$delegate.setValue(null);
            throw e;
        } catch (Exception e2) {
            coverPickerModel.downloadingID$delegate.setValue(null);
            if (coverCandidate.source == LookupSource.musicbrainz) {
                obj2 = "The Cover Art Archive has no cover for that release. Try another.";
            } else {
                String message = e2.getMessage();
                obj2 = message == null ? e2.toString() : message;
            }
            coverPickerModel.downloadError$delegate.setValue(obj2);
        }
        return Unit.INSTANCE;
    }
}
