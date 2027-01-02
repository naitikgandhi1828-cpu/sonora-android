package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import coil.ImageLoaders;
import com.sonora.player.ui.common.ComponentsKt$TickWhileVisible$2$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes.dex */
public final class RepeatOnLifecycleKt$repeatOnLifecycle$3 extends SuspendLambda implements Function2 {
    public final /* synthetic */ ComponentsKt$TickWhileVisible$2$1.AnonymousClass1 $block;
    public final /* synthetic */ Lifecycle $this_repeatOnLifecycle;
    public /* synthetic */ Object L$0;
    public int label;

    /* renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ CoroutineScope $$this$coroutineScope;
        public final /* synthetic */ ComponentsKt$TickWhileVisible$2$1.AnonymousClass1 $block;
        public final /* synthetic */ Lifecycle $this_repeatOnLifecycle;
        public Ref$ObjectRef L$0;
        public Ref$ObjectRef L$1;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Lifecycle lifecycle, CoroutineScope coroutineScope, ComponentsKt$TickWhileVisible$2$1.AnonymousClass1 anonymousClass1, Continuation continuation) {
            super(2, continuation);
            this.$this_repeatOnLifecycle = lifecycle;
            this.$$this$coroutineScope = coroutineScope;
            this.$block = anonymousClass1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$this_repeatOnLifecycle, this.$$this$coroutineScope, this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0093  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x009c  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            final Ref$ObjectRef ref$ObjectRef;
            Ref$ObjectRef ref$ObjectRef2;
            Job job;
            LifecycleEventObserver lifecycleEventObserver;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            Lifecycle lifecycle = this.$this_repeatOnLifecycle;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                    return unit;
                }
                ref$ObjectRef = new Ref$ObjectRef();
                Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
                try {
                    Lifecycle.State state = Lifecycle.State.STARTED;
                    final CoroutineScope coroutineScope = this.$$this$coroutineScope;
                    final ComponentsKt$TickWhileVisible$2$1.AnonymousClass1 anonymousClass1 = this.$block;
                    this.L$0 = ref$ObjectRef;
                    this.L$1 = ref$ObjectRef3;
                    this.label = 1;
                    final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, ImageLoaders.intercepted(this));
                    cancellableContinuationImpl.initCancellability();
                    Lifecycle.Event.Companion.getClass();
                    final Lifecycle.Event event = Lifecycle.Event.ON_START;
                    final Lifecycle.Event downFrom = Lifecycle.Event.Companion.downFrom(state);
                    final MutexImpl Mutex$default = MutexKt.Mutex$default();
                    LifecycleEventObserver lifecycleEventObserver2 = new LifecycleEventObserver() { // from class: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1

                        /* renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1, reason: invalid class name */
                        public final class AnonymousClass1 extends SuspendLambda implements Function2 {
                            public final /* synthetic */ ComponentsKt$TickWhileVisible$2$1.AnonymousClass1 $block;
                            public final /* synthetic */ MutexImpl $mutex;
                            public Mutex L$0;
                            public ComponentsKt$TickWhileVisible$2$1.AnonymousClass1 L$1;
                            public int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass1(MutexImpl mutexImpl, ComponentsKt$TickWhileVisible$2$1.AnonymousClass1 anonymousClass1, Continuation continuation) {
                                super(2, continuation);
                                this.$mutex = mutexImpl;
                                this.$block = anonymousClass1;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation create(Object obj, Continuation continuation) {
                                return new AnonymousClass1(this.$mutex, this.$block, continuation);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r3v3, types: [kotlinx.coroutines.sync.Mutex] */
                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                MutexImpl mutexImpl;
                                ComponentsKt$TickWhileVisible$2$1.AnonymousClass1 anonymousClass1;
                                Throwable th;
                                Mutex mutex;
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                int i = this.label;
                                try {
                                    if (i == 0) {
                                        ResultKt.throwOnFailure(obj);
                                        mutexImpl = this.$mutex;
                                        this.L$0 = mutexImpl;
                                        anonymousClass1 = this.$block;
                                        this.L$1 = anonymousClass1;
                                        this.label = 1;
                                        if (mutexImpl.lock(null, this) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    } else {
                                        if (i != 1) {
                                            if (i != 2) {
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                            mutex = this.L$0;
                                            try {
                                                ResultKt.throwOnFailure(obj);
                                                ((MutexImpl) mutex).unlock(null);
                                                return Unit.INSTANCE;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                ((MutexImpl) mutex).unlock(null);
                                                throw th;
                                            }
                                        }
                                        anonymousClass1 = this.L$1;
                                        ?? r3 = this.L$0;
                                        ResultKt.throwOnFailure(obj);
                                        mutexImpl = r3;
                                    }
                                    RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1 repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1 = new RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1(anonymousClass1, null);
                                    this.L$0 = mutexImpl;
                                    this.L$1 = null;
                                    this.label = 2;
                                    if (JobKt.coroutineScope(repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1, this) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                    mutex = mutexImpl;
                                    ((MutexImpl) mutex).unlock(null);
                                    return Unit.INSTANCE;
                                } catch (Throwable th3) {
                                    MutexImpl mutexImpl2 = mutexImpl;
                                    th = th3;
                                    mutex = mutexImpl2;
                                    ((MutexImpl) mutex).unlock(null);
                                    throw th;
                                }
                            }
                        }

                        @Override // androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event2) {
                            Ref$ObjectRef ref$ObjectRef4 = ref$ObjectRef;
                            if (event2 == Lifecycle.Event.this) {
                                ref$ObjectRef4.element = JobKt.launch$default(coroutineScope, null, null, new AnonymousClass1(Mutex$default, anonymousClass1, null), 3);
                                return;
                            }
                            if (event2 == downFrom) {
                                Job job2 = (Job) ref$ObjectRef4.element;
                                if (job2 != null) {
                                    job2.cancel(null);
                                }
                                ref$ObjectRef4.element = null;
                            }
                            if (event2 == Lifecycle.Event.ON_DESTROY) {
                                cancellableContinuationImpl.resumeWith(Unit.INSTANCE);
                            }
                        }
                    };
                    ref$ObjectRef3.element = lifecycleEventObserver2;
                    lifecycle.addObserver(lifecycleEventObserver2);
                    if (cancellableContinuationImpl.getResult() == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    ref$ObjectRef2 = ref$ObjectRef3;
                } catch (Throwable th) {
                    th = th;
                    ref$ObjectRef2 = ref$ObjectRef3;
                    job = (Job) ref$ObjectRef.element;
                    if (job != null) {
                    }
                    lifecycleEventObserver = (LifecycleEventObserver) ref$ObjectRef2.element;
                    if (lifecycleEventObserver != null) {
                    }
                    throw th;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ref$ObjectRef2 = this.L$1;
                ref$ObjectRef = this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Throwable th2) {
                    th = th2;
                    job = (Job) ref$ObjectRef.element;
                    if (job != null) {
                        job.cancel(null);
                    }
                    lifecycleEventObserver = (LifecycleEventObserver) ref$ObjectRef2.element;
                    if (lifecycleEventObserver != null) {
                        lifecycle.removeObserver(lifecycleEventObserver);
                    }
                    throw th;
                }
            }
            Job job2 = (Job) ref$ObjectRef.element;
            if (job2 != null) {
                job2.cancel(null);
            }
            LifecycleEventObserver lifecycleEventObserver3 = (LifecycleEventObserver) ref$ObjectRef2.element;
            if (lifecycleEventObserver3 != null) {
                lifecycle.removeObserver(lifecycleEventObserver3);
            }
            return unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RepeatOnLifecycleKt$repeatOnLifecycle$3(Lifecycle lifecycle, ComponentsKt$TickWhileVisible$2$1.AnonymousClass1 anonymousClass1, Continuation continuation) {
        super(2, continuation);
        this.$this_repeatOnLifecycle = lifecycle;
        this.$block = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        RepeatOnLifecycleKt$repeatOnLifecycle$3 repeatOnLifecycleKt$repeatOnLifecycle$3 = new RepeatOnLifecycleKt$repeatOnLifecycle$3(this.$this_repeatOnLifecycle, this.$block, continuation);
        repeatOnLifecycleKt$repeatOnLifecycle$3.L$0 = obj;
        return repeatOnLifecycleKt$repeatOnLifecycle$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RepeatOnLifecycleKt$repeatOnLifecycle$3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            DefaultScheduler defaultScheduler = Dispatchers.Default;
            HandlerContext handlerContext = MainDispatcherLoader.dispatcher.immediate;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_repeatOnLifecycle, coroutineScope, this.$block, null);
            this.label = 1;
            if (JobKt.withContext(handlerContext, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
