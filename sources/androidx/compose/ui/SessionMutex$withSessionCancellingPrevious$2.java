package androidx.compose.ui;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class SessionMutex$withSessionCancellingPrevious$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ AtomicReference $arg0;
    public final /* synthetic */ SuspendLambda $session;
    public final /* synthetic */ Lambda $sessionInitializer;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SessionMutex$withSessionCancellingPrevious$2(Function1 function1, AtomicReference atomicReference, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.$sessionInitializer = (Lambda) function1;
        this.$arg0 = atomicReference;
        this.$session = (SuspendLambda) function2;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r3v1, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SessionMutex$withSessionCancellingPrevious$2 sessionMutex$withSessionCancellingPrevious$2 = new SessionMutex$withSessionCancellingPrevious$2(this.$sessionInitializer, this.$arg0, this.$session, continuation);
        sessionMutex$withSessionCancellingPrevious$2.L$0 = obj;
        return sessionMutex$withSessionCancellingPrevious$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SessionMutex$withSessionCancellingPrevious$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r9v9, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function2] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SessionMutex$Session sessionMutex$Session;
        SessionMutex$Session sessionMutex$Session2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        AtomicReference atomicReference = this.$arg0;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                sessionMutex$Session = new SessionMutex$Session(JobKt.getJob(coroutineScope.getCoroutineContext()), this.$sessionInitializer.invoke(coroutineScope));
                SessionMutex$Session sessionMutex$Session3 = (SessionMutex$Session) atomicReference.getAndSet(sessionMutex$Session);
                if (sessionMutex$Session3 != null) {
                    Job job = sessionMutex$Session3.job;
                    this.L$0 = sessionMutex$Session;
                    this.label = 1;
                    if (JobKt.cancelAndJoin(job, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    sessionMutex$Session2 = (SessionMutex$Session) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        while (!atomicReference.compareAndSet(sessionMutex$Session2, null) && atomicReference.get() == sessionMutex$Session2) {
                        }
                        return obj;
                    } catch (Throwable th) {
                        th = th;
                        while (!atomicReference.compareAndSet(sessionMutex$Session2, null)) {
                        }
                        throw th;
                    }
                }
                sessionMutex$Session = (SessionMutex$Session) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            ?? r9 = this.$session;
            Object obj2 = sessionMutex$Session.value;
            this.L$0 = sessionMutex$Session;
            this.label = 2;
            obj = r9.invoke(obj2, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            sessionMutex$Session2 = sessionMutex$Session;
            while (!atomicReference.compareAndSet(sessionMutex$Session2, null)) {
            }
            return obj;
        } catch (Throwable th2) {
            th = th2;
            sessionMutex$Session2 = sessionMutex$Session;
            while (!atomicReference.compareAndSet(sessionMutex$Session2, null) && atomicReference.get() == sessionMutex$Session2) {
            }
            throw th;
        }
    }
}
