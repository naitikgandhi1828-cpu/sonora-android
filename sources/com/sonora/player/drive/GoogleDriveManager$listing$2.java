package com.sonora.player.drive;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class GoogleDriveManager$listing$2 extends SuspendLambda implements Function1 {
    public final /* synthetic */ DriveFolderRef $folder;
    public final /* synthetic */ boolean $forceRefresh;
    public int label;
    public final /* synthetic */ GoogleDriveManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleDriveManager$listing$2(boolean z, GoogleDriveManager googleDriveManager, DriveFolderRef driveFolderRef, Continuation continuation) {
        super(1, continuation);
        this.$forceRefresh = z;
        this.this$0 = googleDriveManager;
        this.$folder = driveFolderRef;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        GoogleDriveManager googleDriveManager = this.this$0;
        DriveFolderRef driveFolderRef = this.$folder;
        return new GoogleDriveManager$listing$2(this.$forceRefresh, googleDriveManager, driveFolderRef, (Continuation) obj).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        DriveFolderRef driveFolderRef = this.$folder;
        GoogleDriveManager googleDriveManager = this.this$0;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Continuation continuation = null;
            List list = this.$forceRefresh ? null : (List) googleDriveManager.listingCache.get(driveFolderRef.id);
            if (list != null) {
                return list;
            }
            GoogleDriveManager$moveToBin$2$1 googleDriveManager$moveToBin$2$1 = new GoogleDriveManager$moveToBin$2$1(googleDriveManager, driveFolderRef, continuation, 2);
            this.label = 1;
            obj = googleDriveManager.withDrive(googleDriveManager$moveToBin$2$1, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        List list2 = (List) obj;
        googleDriveManager.listingCache.put(driveFolderRef.id, list2);
        return list2;
    }
}
