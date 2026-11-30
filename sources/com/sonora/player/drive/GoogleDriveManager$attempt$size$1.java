package com.sonora.player.drive;

import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.App$$ExternalSyntheticLambda0;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class GoogleDriveManager$attempt$size$1 extends SuspendLambda implements Function1 {
    public final /* synthetic */ File $destination;
    public final /* synthetic */ String $fileID;
    public final /* synthetic */ DriveJob $job;
    public final /* synthetic */ int $r8$classId;
    public int label;
    public final /* synthetic */ GoogleDriveManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ GoogleDriveManager$attempt$size$1(GoogleDriveManager googleDriveManager, String str, File file, DriveJob driveJob, Continuation continuation, int i) {
        super(1, continuation);
        this.$r8$classId = i;
        this.this$0 = googleDriveManager;
        this.$fileID = str;
        this.$destination = file;
        this.$job = driveJob;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                File file = this.$destination;
                DriveJob driveJob = this.$job;
                return new GoogleDriveManager$attempt$size$1(this.this$0, this.$fileID, file, driveJob, (Continuation) obj, 0).invokeSuspend(Unit.INSTANCE);
            default:
                File file2 = this.$destination;
                DriveJob driveJob2 = this.$job;
                return new GoogleDriveManager$attempt$size$1(this.this$0, this.$fileID, file2, driveJob2, (Continuation) obj, 1).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    final GoogleDriveManager googleDriveManager = this.this$0;
                    DriveAPI driveAPI = googleDriveManager.api;
                    boolean z = this.$job.wifiOnly;
                    final String str = this.$fileID;
                    final int i2 = 0;
                    Function1 function1 = new Function1() { // from class: com.sonora.player.drive.GoogleDriveManager$attempt$size$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            int i3 = i2;
                            long longValue = ((Long) obj2).longValue();
                            switch (i3) {
                                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                    GoogleDriveManager googleDriveManager2 = googleDriveManager;
                                    JobKt.launch$default(googleDriveManager2.scope, null, null, new GoogleDriveManager$reportProgress$1(googleDriveManager2, str, longValue, null), 3);
                                    break;
                                default:
                                    GoogleDriveManager googleDriveManager3 = googleDriveManager;
                                    JobKt.launch$default(googleDriveManager3.scope, null, null, new GoogleDriveManager$reportProgress$1(googleDriveManager3, str, longValue, null), 3);
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    driveAPI.getClass();
                    obj = driveAPI.withToken(new DriveAPI$download$2(z, driveAPI, driveAPI.url("/files/".concat(Collections.encode(str)), new App$$ExternalSyntheticLambda0(9)), function1, this.$destination, null), this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return obj;
            default:
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i3 = this.label;
                if (i3 == 0) {
                    ResultKt.throwOnFailure(obj);
                    final GoogleDriveManager googleDriveManager2 = this.this$0;
                    DriveAPI driveAPI2 = googleDriveManager2.api;
                    boolean z2 = this.$job.wifiOnly;
                    final String str2 = this.$fileID;
                    final int i4 = 1;
                    Function1 function12 = new Function1() { // from class: com.sonora.player.drive.GoogleDriveManager$attempt$size$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            int i32 = i4;
                            long longValue = ((Long) obj2).longValue();
                            switch (i32) {
                                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                    GoogleDriveManager googleDriveManager22 = googleDriveManager2;
                                    JobKt.launch$default(googleDriveManager22.scope, null, null, new GoogleDriveManager$reportProgress$1(googleDriveManager22, str2, longValue, null), 3);
                                    break;
                                default:
                                    GoogleDriveManager googleDriveManager3 = googleDriveManager2;
                                    JobKt.launch$default(googleDriveManager3.scope, null, null, new GoogleDriveManager$reportProgress$1(googleDriveManager3, str2, longValue, null), 3);
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    File file = this.$destination;
                    driveAPI2.getClass();
                    obj = driveAPI2.withToken(new DriveAPI$download$2(z2, driveAPI2, driveAPI2.url("/files/".concat(Collections.encode(str2)), new App$$ExternalSyntheticLambda0(9)), function12, file, null), this);
                    if (obj == coroutineSingletons2) {
                        return coroutineSingletons2;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return obj;
        }
    }
}
