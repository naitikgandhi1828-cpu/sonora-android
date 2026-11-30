package androidx.compose.foundation.text.input.internal;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.StandaloneCoroutine;

/* loaded from: classes.dex */
public final class CursorAnimationState$snapToVisibleAndAnimate$2 extends SuspendLambda implements Function2 {
    public /* synthetic */ Object L$0;
    public final /* synthetic */ CursorAnimationState this$0;

    /* renamed from: androidx.compose.foundation.text.input.internal.CursorAnimationState$snapToVisibleAndAnimate$2$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ Job $oldJob;
        public int label;
        public final /* synthetic */ CursorAnimationState this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Job job, CursorAnimationState cursorAnimationState, Continuation continuation) {
            super(2, continuation);
            this.$oldJob = job;
            this.this$0 = cursorAnimationState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$oldJob, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        /* JADX WARN: Removed duplicated region for block: B:10:0x0049 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0057 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0055 -> B:8:0x003a). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r9.label
                r2 = 0
                r3 = 500(0x1f4, double:2.47E-321)
                r5 = 3
                r6 = 2
                r7 = 1
                androidx.compose.foundation.text.input.internal.CursorAnimationState r8 = r9.this$0
                if (r1 == 0) goto L2a
                if (r1 == r7) goto L26
                if (r1 == r6) goto L22
                if (r1 != r5) goto L1a
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L18
                goto L3a
            L18:
                r9 = move-exception
                goto L58
            L1a:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L22:
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L18
                goto L4a
            L26:
                kotlin.ResultKt.throwOnFailure(r10)
                goto L3a
            L2a:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlinx.coroutines.Job r10 = r9.$oldJob
                if (r10 == 0) goto L3a
                r9.label = r7
                java.lang.Object r10 = kotlinx.coroutines.JobKt.cancelAndJoin(r10, r9)
                if (r10 != r0) goto L3a
                return r0
            L3a:
                androidx.compose.runtime.ParcelableSnapshotMutableFloatState r10 = r8.cursorAlpha$delegate     // Catch: java.lang.Throwable -> L18
                r1 = 1065353216(0x3f800000, float:1.0)
                r10.setFloatValue(r1)     // Catch: java.lang.Throwable -> L18
                r9.label = r6     // Catch: java.lang.Throwable -> L18
                java.lang.Object r10 = kotlinx.coroutines.JobKt.delay(r3, r9)     // Catch: java.lang.Throwable -> L18
                if (r10 != r0) goto L4a
                return r0
            L4a:
                androidx.compose.runtime.ParcelableSnapshotMutableFloatState r10 = r8.cursorAlpha$delegate     // Catch: java.lang.Throwable -> L18
                r10.setFloatValue(r2)     // Catch: java.lang.Throwable -> L18
                r9.label = r5     // Catch: java.lang.Throwable -> L18
                java.lang.Object r10 = kotlinx.coroutines.JobKt.delay(r3, r9)     // Catch: java.lang.Throwable -> L18
                if (r10 != r0) goto L3a
                return r0
            L58:
                androidx.compose.runtime.ParcelableSnapshotMutableFloatState r10 = r8.cursorAlpha$delegate
                r10.setFloatValue(r2)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.CursorAnimationState$snapToVisibleAndAnimate$2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CursorAnimationState$snapToVisibleAndAnimate$2(CursorAnimationState cursorAnimationState, Continuation continuation) {
        super(2, continuation);
        this.this$0 = cursorAnimationState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CursorAnimationState$snapToVisibleAndAnimate$2 cursorAnimationState$snapToVisibleAndAnimate$2 = new CursorAnimationState$snapToVisibleAndAnimate$2(this.this$0, continuation);
        cursorAnimationState$snapToVisibleAndAnimate$2.L$0 = obj;
        return cursorAnimationState$snapToVisibleAndAnimate$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CursorAnimationState$snapToVisibleAndAnimate$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        ResultKt.throwOnFailure(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CursorAnimationState cursorAnimationState = this.this$0;
        Job job = (Job) cursorAnimationState.animationJob.getAndSet(null);
        AtomicReference atomicReference = cursorAnimationState.animationJob;
        StandaloneCoroutine launch$default = JobKt.launch$default(coroutineScope, null, null, new AnonymousClass1(job, cursorAnimationState, null), 3);
        while (true) {
            if (atomicReference.compareAndSet(null, launch$default)) {
                z = true;
                break;
            }
            if (atomicReference.get() != null) {
                z = false;
                break;
            }
        }
        return Boolean.valueOf(z);
    }
}
