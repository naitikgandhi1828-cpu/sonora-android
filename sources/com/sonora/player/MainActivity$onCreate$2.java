package com.sonora.player;

import com.sonora.player.drive.GoogleDriveManager;
import com.sonora.player.drive.GoogleDriveManager$connect$2;
import com.sonora.player.ui.browse.StorageGate;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class MainActivity$onCreate$2 extends SuspendLambda implements Function2 {
    public int label;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MainActivity$onCreate$2(2, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MainActivity$onCreate$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StorageGate storageGate = StorageGate.INSTANCE;
            this.label = 1;
            if (storageGate.syncSonoraFolder(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        GoogleDriveManager drive = App.getDrive();
        this.label = 2;
        Object onMain = drive.onMain(new GoogleDriveManager$connect$2(drive, null, 3), this);
        if (onMain != coroutineSingletons) {
            onMain = unit;
        }
        return onMain == coroutineSingletons ? coroutineSingletons : unit;
    }
}
