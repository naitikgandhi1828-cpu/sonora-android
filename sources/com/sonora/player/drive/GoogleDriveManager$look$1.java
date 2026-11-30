package com.sonora.player.drive;

import coil.util.Bitmaps;
import java.util.LinkedHashMap;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class GoogleDriveManager$look$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ JobImpl $handle;
    public final /* synthetic */ String $taskID;
    public final /* synthetic */ SuspendLambda $work;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ GoogleDriveManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GoogleDriveManager$look$1(Function2 function2, GoogleDriveManager googleDriveManager, String str, JobImpl jobImpl, Continuation continuation) {
        super(2, continuation);
        this.$work = (SuspendLambda) function2;
        this.this$0 = googleDriveManager;
        this.$taskID = str;
        this.$handle = jobImpl;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function2] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        GoogleDriveManager$look$1 googleDriveManager$look$1 = new GoogleDriveManager$look$1(this.$work, this.this$0, this.$taskID, this.$handle, continuation);
        googleDriveManager$look$1.L$0 = obj;
        return googleDriveManager$look$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GoogleDriveManager$look$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function2] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LinkedHashMap linkedHashMap;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        JobImpl jobImpl = this.$handle;
        String str = this.$taskID;
        GoogleDriveManager googleDriveManager = this.this$0;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    JobKt.ensureActive(coroutineScope.getCoroutineContext());
                    ?? r1 = this.$work;
                    this.label = 1;
                    if (r1.invoke(coroutineScope, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                linkedHashMap = googleDriveManager.lookTasks;
            } catch (CancellationException unused) {
                linkedHashMap = googleDriveManager.lookTasks;
            } catch (Exception e) {
                int i2 = DriveError.$r8$clinit;
                googleDriveManager.noteFailure("Google Drive", Bitmaps.message(e));
                linkedHashMap = googleDriveManager.lookTasks;
            }
            linkedHashMap.remove(str);
            jobImpl.complete$1();
            googleDriveManager.settleIfDone();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            googleDriveManager.lookTasks.remove(str);
            jobImpl.complete$1();
            googleDriveManager.settleIfDone();
            throw th;
        }
    }
}
