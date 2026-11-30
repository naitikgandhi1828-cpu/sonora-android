package com.sonora.player.ui.player;

import android.graphics.Bitmap;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* loaded from: classes.dex */
public final class BackdropKt$ArtBackdrop$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Bitmap $art;
    public final /* synthetic */ String $artKey;
    public final /* synthetic */ MutableState $blurred$delegate;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackdropKt$ArtBackdrop$1$1(Bitmap bitmap, String str, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$art = bitmap;
        this.$artKey = str;
        this.$blurred$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BackdropKt$ArtBackdrop$1$1(this.$art, this.$artKey, this.$blurred$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BackdropKt$ArtBackdrop$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x004f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        MutableState mutableState = this.$blurred$delegate;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                mutableState.setValue(null);
                return unit;
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Bitmap bitmap = (Bitmap) obj;
            mutableState.setValue(bitmap != null ? new AndroidImageBitmap(bitmap) : null);
            return unit;
        }
        ResultKt.throwOnFailure(obj);
        String str = this.$artKey;
        Bitmap bitmap2 = this.$art;
        if (bitmap2 == null) {
            if (str != null) {
                this.label = 1;
                if (JobKt.delay(1000L, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            mutableState.setValue(null);
            return unit;
        }
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        BackdropKt$ArtBackdrop$1$1$image$1 backdropKt$ArtBackdrop$1$1$image$1 = new BackdropKt$ArtBackdrop$1$1$image$1(bitmap2, str, null);
        this.label = 2;
        obj = JobKt.withContext(defaultScheduler, backdropKt$ArtBackdrop$1$1$image$1, this);
        if (obj == coroutineSingletons) {
            return coroutineSingletons;
        }
        Bitmap bitmap3 = (Bitmap) obj;
        mutableState.setValue(bitmap3 != null ? new AndroidImageBitmap(bitmap3) : null);
        return unit;
    }
}
