package com.sonora.player.ui.drive;

import com.sonora.player.App;
import com.sonora.player.drive.GoogleDriveAuth$setDeleteAllowed$2;
import com.sonora.player.drive.GoogleDriveManager;
import com.sonora.player.drive.GoogleDriveManager$connect$2;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class GoogleDriveViewKt$GoogleDriveScreen$2$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ GoogleDriveManager $drive;
    public int label;

    /* renamed from: com.sonora.player.ui.drive.GoogleDriveViewKt$GoogleDriveScreen$2$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ GoogleDriveManager $drive;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(GoogleDriveManager googleDriveManager, Continuation continuation) {
            super(2, continuation);
            this.$drive = googleDriveManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$drive, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                GoogleDriveManager googleDriveManager = this.$drive;
                Object onMain = googleDriveManager.onMain(new GoogleDriveManager$connect$2(googleDriveManager, null, 4), this);
                if (onMain != coroutineSingletons) {
                    onMain = unit;
                }
                if (onMain == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleDriveViewKt$GoogleDriveScreen$2$1(GoogleDriveManager googleDriveManager, Continuation continuation) {
        super(2, continuation);
        this.$drive = googleDriveManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GoogleDriveViewKt$GoogleDriveScreen$2$1(this.$drive, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GoogleDriveViewKt$GoogleDriveScreen$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        GoogleDriveManager googleDriveManager = this.$drive;
        Unit unit = Unit.INSTANCE;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (googleDriveManager.refreshStorage(this) == coroutineSingletons) {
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
        JobKt.launch$default(App.scope, null, null, new AnonymousClass1(googleDriveManager, null), 3);
        this.label = 2;
        Object onMain = googleDriveManager.onMain(new GoogleDriveAuth$setDeleteAllowed$2(googleDriveManager, false, null), this);
        if (onMain != coroutineSingletons) {
            onMain = unit;
        }
        return onMain == coroutineSingletons ? coroutineSingletons : unit;
    }
}
