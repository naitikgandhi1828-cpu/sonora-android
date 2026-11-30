package com.sonora.player.audio;

import android.content.Context;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.sonora.player.ui.browse.RootViewKt$$ExternalSyntheticLambda4;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* loaded from: classes.dex */
public final class AudioSessionManager$refreshCarConnection$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Context $app;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioSessionManager$refreshCarConnection$1(Context context, Continuation continuation) {
        super(2, continuation);
        this.$app = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AudioSessionManager$refreshCarConnection$1(this.$app, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AudioSessionManager$refreshCarConnection$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RootViewKt$$ExternalSyntheticLambda4 rootViewKt$$ExternalSyntheticLambda4;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DefaultScheduler defaultScheduler = Dispatchers.Default;
            DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
            AudioSessionManager$refreshCarConnection$1$connected$1 audioSessionManager$refreshCarConnection$1$connected$1 = new AudioSessionManager$refreshCarConnection$1$connected$1(this.$app, null);
            this.label = 1;
            obj = JobKt.withContext(defaultIoScheduler, audioSessionManager$refreshCarConnection$1$connected$1, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        AudioSessionManager.carQueryRunning.set(false);
        if (booleanValue != AudioSessionManager.carConnected) {
            AudioSessionManager.carConnected = booleanValue;
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = AudioSessionManager.currentRouteName$delegate;
            AudioSessionManager.refreshRoute();
            if (booleanValue && (rootViewKt$$ExternalSyntheticLambda4 = AudioSessionManager.onNewDeviceAvailable) != null) {
                rootViewKt$$ExternalSyntheticLambda4.invoke();
            }
        }
        return Unit.INSTANCE;
    }
}
