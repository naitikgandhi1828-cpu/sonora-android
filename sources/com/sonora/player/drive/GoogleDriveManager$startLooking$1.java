package com.sonora.player.drive;

import coil.util.Bitmaps;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class GoogleDriveManager$startLooking$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ List $folders;
    public final /* synthetic */ boolean $markSynced;
    public final /* synthetic */ boolean $wifiOnly;
    public /* synthetic */ Object L$0;
    public Iterator L$1;
    public DriveFolderRef L$2;
    public int label;
    public final /* synthetic */ GoogleDriveManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleDriveManager$startLooking$1(List list, GoogleDriveManager googleDriveManager, boolean z, boolean z2, Continuation continuation) {
        super(2, continuation);
        this.$folders = list;
        this.this$0 = googleDriveManager;
        this.$wifiOnly = z;
        this.$markSynced = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        GoogleDriveManager$startLooking$1 googleDriveManager$startLooking$1 = new GoogleDriveManager$startLooking$1(this.$folders, this.this$0, this.$wifiOnly, this.$markSynced, continuation);
        googleDriveManager$startLooking$1.L$0 = obj;
        return googleDriveManager$startLooking$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GoogleDriveManager$startLooking$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a9, code lost:
    
        if (r12.equals(com.sonora.player.drive.DriveError.SignInExpired.INSTANCE) != false) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006b A[Catch: Exception -> 0x001c, TryCatch #0 {Exception -> 0x001c, blocks: (B:7:0x0018, B:13:0x0054, B:17:0x0063, B:19:0x006b, B:25:0x007e, B:29:0x002e), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007e A[Catch: Exception -> 0x001c, TRY_LEAVE, TryCatch #0 {Exception -> 0x001c, blocks: (B:7:0x0018, B:13:0x0054, B:17:0x0063, B:19:0x006b, B:25:0x007e, B:29:0x002e), top: B:2:0x000a }] */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.sonora.player.drive.DriveFolderRef] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0079 -> B:8:0x007c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00a9 -> B:9:0x0041). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Iterator it;
        DriveFolderRef driveFolderRef;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        DriveFolderRef driveFolderRef2 = this.label;
        boolean z = this.$markSynced;
        GoogleDriveManager googleDriveManager = this.this$0;
        try {
        } catch (Exception e) {
            int i = DriveError.$r8$clinit;
            if (!Bitmaps.isCancellation(e)) {
                googleDriveManager.noteFailure(driveFolderRef2.name, "Couldn't open this folder. " + Bitmaps.message(e));
            }
        }
        if (driveFolderRef2 == 0) {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            it = this.$folders.iterator();
            if (it.hasNext()) {
            }
            return Unit.INSTANCE;
        }
        if (driveFolderRef2 == 1) {
            DriveFolderRef driveFolderRef3 = this.L$2;
            it = this.L$1;
            coroutineScope = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            driveFolderRef = driveFolderRef3;
            List list = (List) obj;
            if (JobKt.isActive(coroutineScope)) {
            }
            return Unit.INSTANCE;
        }
        if (driveFolderRef2 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        DriveFolderRef driveFolderRef4 = this.L$2;
        it = this.L$1;
        coroutineScope = (CoroutineScope) this.L$0;
        ResultKt.throwOnFailure(obj);
        DriveFolderRef driveFolderRef5 = driveFolderRef4;
        if (z) {
            GoogleDriveManager.access$noteSynced(googleDriveManager, driveFolderRef5.id);
        }
        if (it.hasNext()) {
            driveFolderRef2 = (DriveFolderRef) it.next();
            if (JobKt.isActive(coroutineScope)) {
                this.L$0 = coroutineScope;
                this.L$1 = it;
                this.L$2 = driveFolderRef2;
                this.label = 1;
                obj = GoogleDriveManager.access$collect(googleDriveManager, driveFolderRef2, this);
                driveFolderRef = driveFolderRef2;
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
                List list2 = (List) obj;
                if (JobKt.isActive(coroutineScope)) {
                    boolean z2 = this.$wifiOnly;
                    this.L$0 = coroutineScope;
                    this.L$1 = it;
                    this.L$2 = driveFolderRef;
                    this.label = 2;
                    driveFolderRef5 = driveFolderRef;
                    if (GoogleDriveManager.access$enqueue(googleDriveManager, list2, z2, z, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    if (z) {
                    }
                    if (it.hasNext()) {
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
