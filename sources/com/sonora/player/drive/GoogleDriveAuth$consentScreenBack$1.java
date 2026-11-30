package com.sonora.player.drive;

import coil.decode.BitmapFactoryDecoder$$ExternalSyntheticLambda0;
import com.sonora.player.drive.DriveError;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class GoogleDriveAuth$consentScreenBack$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ DriveConsentRequest $request;
    public final /* synthetic */ BitmapFactoryDecoder$$ExternalSyntheticLambda0 $stillInFront;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleDriveAuth$consentScreenBack$1(DriveConsentRequest driveConsentRequest, BitmapFactoryDecoder$$ExternalSyntheticLambda0 bitmapFactoryDecoder$$ExternalSyntheticLambda0, Continuation continuation) {
        super(2, continuation);
        this.$request = driveConsentRequest;
        this.$stillInFront = bitmapFactoryDecoder$$ExternalSyntheticLambda0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GoogleDriveAuth$consentScreenBack$1(this.$request, this.$stillInFront, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GoogleDriveAuth$consentScreenBack$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (JobKt.delay(1500L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        CompletableDeferredImpl completableDeferredImpl = this.$request.answer;
        if (!completableDeferredImpl.isCompleted() && ((Boolean) this.$stillInFront.invoke()).booleanValue()) {
            completableDeferredImpl.completeExceptionally(DriveError.Cancelled.INSTANCE);
        }
        return Unit.INSTANCE;
    }
}
