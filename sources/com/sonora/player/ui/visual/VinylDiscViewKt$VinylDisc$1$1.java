package com.sonora.player.ui.visual;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import com.sonora.player.ui.common.ArtworkAnchor;
import com.sonora.player.ui.common.DialogsKt$$ExternalSyntheticLambda8;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.JsonObject$$ExternalSyntheticLambda0;

/* loaded from: classes.dex */
public final class VinylDiscViewKt$VinylDisc$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ ArtworkAnchor $anchor;
    public final /* synthetic */ ParcelableSnapshotMutableFloatState $angle;
    public Ref$LongRef L$0;
    public Ref$LongRef L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VinylDiscViewKt$VinylDisc$1$1(ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState, ArtworkAnchor artworkAnchor, Continuation continuation) {
        super(2, continuation);
        this.$angle = parcelableSnapshotMutableFloatState;
        this.$anchor = artworkAnchor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new VinylDiscViewKt$VinylDisc$1$1(this.$angle, this.$anchor, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((VinylDiscViewKt$VinylDisc$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref$LongRef ref$LongRef;
        Ref$LongRef ref$LongRef2;
        Ref$LongRef ref$LongRef3;
        DialogsKt$$ExternalSyntheticLambda8 dialogsKt$$ExternalSyntheticLambda8;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        CoroutineContext coroutineContext = this._context;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ref$LongRef = new Ref$LongRef();
            JsonObject$$ExternalSyntheticLambda0 jsonObject$$ExternalSyntheticLambda0 = new JsonObject$$ExternalSyntheticLambda0(16);
            this.L$0 = ref$LongRef;
            this.L$1 = ref$LongRef;
            this.label = 1;
            Intrinsics.checkNotNull(coroutineContext);
            obj = AnchoredGroupPath.getMonotonicFrameClock(coroutineContext).withFrameNanos(jsonObject$$ExternalSyntheticLambda0, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            ref$LongRef2 = ref$LongRef;
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ref$LongRef3 = this.L$0;
                ResultKt.throwOnFailure(obj);
                do {
                    dialogsKt$$ExternalSyntheticLambda8 = new DialogsKt$$ExternalSyntheticLambda8(ref$LongRef3, this.$angle, this.$anchor, 14);
                    this.L$0 = ref$LongRef3;
                    this.L$1 = null;
                    this.label = 2;
                    Intrinsics.checkNotNull(coroutineContext);
                } while (AnchoredGroupPath.getMonotonicFrameClock(coroutineContext).withFrameNanos(dialogsKt$$ExternalSyntheticLambda8, this) != coroutineSingletons);
                return coroutineSingletons;
            }
            ref$LongRef = this.L$1;
            ref$LongRef2 = this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        ref$LongRef.element = ((Number) obj).longValue();
        ref$LongRef3 = ref$LongRef2;
        do {
            dialogsKt$$ExternalSyntheticLambda8 = new DialogsKt$$ExternalSyntheticLambda8(ref$LongRef3, this.$angle, this.$anchor, 14);
            this.L$0 = ref$LongRef3;
            this.L$1 = null;
            this.label = 2;
            Intrinsics.checkNotNull(coroutineContext);
        } while (AnchoredGroupPath.getMonotonicFrameClock(coroutineContext).withFrameNanos(dialogsKt$$ExternalSyntheticLambda8, this) != coroutineSingletons);
        return coroutineSingletons;
    }
}
