package com.sonora.player.drive;

import coil.util.Bitmaps;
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
public final class GoogleDriveManager$startRunnerIfNeeded$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ JobImpl $handle;
    public int label;
    public final /* synthetic */ GoogleDriveManager this$0;

    /* renamed from: com.sonora.player.drive.GoogleDriveManager$startRunnerIfNeeded$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public /* synthetic */ Object L$0;
        public final /* synthetic */ GoogleDriveManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(GoogleDriveManager googleDriveManager, Continuation continuation) {
            super(2, continuation);
            this.this$0 = googleDriveManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            GoogleDriveManager googleDriveManager = this.this$0;
            googleDriveManager.lanesScope = coroutineScope;
            googleDriveManager.addLanes();
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleDriveManager$startRunnerIfNeeded$1(GoogleDriveManager googleDriveManager, JobImpl jobImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = googleDriveManager;
        this.$handle = jobImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GoogleDriveManager$startRunnerIfNeeded$1(this.this$0, this.$handle, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GoogleDriveManager$startRunnerIfNeeded$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        JobImpl jobImpl = this.$handle;
        GoogleDriveManager googleDriveManager = this.this$0;
        try {
            try {
            } catch (CancellationException unused) {
                googleDriveManager.lanesScope = null;
            } catch (Exception e) {
                int i2 = DriveError.$r8$clinit;
                googleDriveManager.noteFailure("Google Drive", Bitmaps.message(e));
                googleDriveManager.lanesScope = null;
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (googleDriveManager.ensureRecovered(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    googleDriveManager.lanesScope = null;
                    googleDriveManager.lanes = 0;
                    jobImpl.complete$1();
                    GoogleDriveManager.access$runnerFinished(googleDriveManager);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(googleDriveManager, null);
            this.label = 2;
            if (JobKt.coroutineScope(anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            googleDriveManager.lanesScope = null;
            googleDriveManager.lanes = 0;
            jobImpl.complete$1();
            GoogleDriveManager.access$runnerFinished(googleDriveManager);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            googleDriveManager.lanesScope = null;
            googleDriveManager.lanes = 0;
            jobImpl.complete$1();
            GoogleDriveManager.access$runnerFinished(googleDriveManager);
            throw th;
        }
    }
}
