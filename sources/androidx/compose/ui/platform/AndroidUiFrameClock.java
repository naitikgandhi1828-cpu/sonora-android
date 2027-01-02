package androidx.compose.ui.platform;

import android.view.Choreographer;
import androidx.compose.runtime.Latch$await$2$2;
import androidx.compose.runtime.MonotonicFrameClock;
import androidx.compose.runtime.PausableMonotonicFrameClock$withFrameNanos$1;
import coil.ImageLoaders;
import coil.disk.DiskLruCache;
import coil.util.Lifecycles;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;

/* loaded from: classes.dex */
public final class AndroidUiFrameClock implements MonotonicFrameClock {
    public final /* synthetic */ int $r8$classId;
    public final Object choreographer;
    public final Object dispatcher;

    public AndroidUiFrameClock(Choreographer choreographer, AndroidUiDispatcher androidUiDispatcher) {
        this.$r8$classId = 0;
        this.choreographer = choreographer;
        this.dispatcher = androidUiDispatcher;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final Object fold(Object obj, Function2 function2) {
        switch (this.$r8$classId) {
        }
        return function2.invoke(obj, this);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext.Element get(CoroutineContext.Key key) {
        switch (this.$r8$classId) {
        }
        return Lifecycles.get(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(CoroutineContext.Key key) {
        switch (this.$r8$classId) {
        }
        return Lifecycles.minusKey(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext plus(CoroutineContext coroutineContext) {
        switch (this.$r8$classId) {
        }
        return Lifecycles.plus(this, coroutineContext);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003f  */
    @Override // androidx.compose.runtime.MonotonicFrameClock
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object withFrameNanos(Function1 function1, Continuation continuation) {
        PausableMonotonicFrameClock$withFrameNanos$1 pausableMonotonicFrameClock$withFrameNanos$1;
        Object obj;
        CoroutineSingletons coroutineSingletons;
        int i;
        boolean z;
        Object result;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                AndroidUiDispatcher androidUiDispatcher = (AndroidUiDispatcher) this.dispatcher;
                if (androidUiDispatcher == null) {
                    CoroutineContext.Element element = continuation.getContext().get(ContinuationInterceptor.Key.$$INSTANCE);
                    androidUiDispatcher = element instanceof AndroidUiDispatcher ? (AndroidUiDispatcher) element : null;
                }
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, ImageLoaders.intercepted(continuation));
                cancellableContinuationImpl.initCancellability();
                AndroidUiFrameClock$withFrameNanos$2$callback$1 androidUiFrameClock$withFrameNanos$2$callback$1 = new AndroidUiFrameClock$withFrameNanos$2$callback$1(cancellableContinuationImpl, this, function1);
                if (androidUiDispatcher == null || !Intrinsics.areEqual(androidUiDispatcher.choreographer, (Choreographer) this.choreographer)) {
                    ((Choreographer) this.choreographer).postFrameCallback(androidUiFrameClock$withFrameNanos$2$callback$1);
                    cancellableContinuationImpl.invokeOnCancellation(new Latch$await$2$2(this, 11, androidUiFrameClock$withFrameNanos$2$callback$1));
                } else {
                    synchronized (androidUiDispatcher.lock) {
                        androidUiDispatcher.toRunOnFrame.add(androidUiFrameClock$withFrameNanos$2$callback$1);
                        if (!androidUiDispatcher.scheduledFrameDispatch) {
                            androidUiDispatcher.scheduledFrameDispatch = true;
                            androidUiDispatcher.choreographer.postFrameCallback(androidUiDispatcher.dispatchCallback);
                        }
                    }
                    cancellableContinuationImpl.invokeOnCancellation(new Latch$await$2$2(androidUiDispatcher, 10, androidUiFrameClock$withFrameNanos$2$callback$1));
                }
                return cancellableContinuationImpl.getResult();
            default:
                if (continuation instanceof PausableMonotonicFrameClock$withFrameNanos$1) {
                    pausableMonotonicFrameClock$withFrameNanos$1 = (PausableMonotonicFrameClock$withFrameNanos$1) continuation;
                    int i2 = pausableMonotonicFrameClock$withFrameNanos$1.label;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        pausableMonotonicFrameClock$withFrameNanos$1.label = i2 - Integer.MIN_VALUE;
                        obj = pausableMonotonicFrameClock$withFrameNanos$1.result;
                        coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        i = pausableMonotonicFrameClock$withFrameNanos$1.label;
                        if (i != 0) {
                            ResultKt.throwOnFailure(obj);
                            DiskLruCache.Editor editor = (DiskLruCache.Editor) this.dispatcher;
                            pausableMonotonicFrameClock$withFrameNanos$1.L$0 = this;
                            pausableMonotonicFrameClock$withFrameNanos$1.L$1 = function1;
                            pausableMonotonicFrameClock$withFrameNanos$1.label = 1;
                            synchronized (editor.entry) {
                                z = editor.closed;
                            }
                            if (z) {
                                result = Unit.INSTANCE;
                            } else {
                                CancellableContinuationImpl cancellableContinuationImpl2 = new CancellableContinuationImpl(1, ImageLoaders.intercepted(pausableMonotonicFrameClock$withFrameNanos$1));
                                cancellableContinuationImpl2.initCancellability();
                                synchronized (editor.entry) {
                                    ((ArrayList) editor.written).add(cancellableContinuationImpl2);
                                }
                                cancellableContinuationImpl2.invokeOnCancellation(new Latch$await$2$2(editor, 0, cancellableContinuationImpl2));
                                result = cancellableContinuationImpl2.getResult();
                                if (result != coroutineSingletons) {
                                    result = Unit.INSTANCE;
                                }
                            }
                            if (result == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } else {
                            if (i != 1) {
                                if (i != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj);
                                return obj;
                            }
                            function1 = pausableMonotonicFrameClock$withFrameNanos$1.L$1;
                            this = pausableMonotonicFrameClock$withFrameNanos$1.L$0;
                            ResultKt.throwOnFailure(obj);
                        }
                        MonotonicFrameClock monotonicFrameClock = (MonotonicFrameClock) this.choreographer;
                        pausableMonotonicFrameClock$withFrameNanos$1.L$0 = null;
                        pausableMonotonicFrameClock$withFrameNanos$1.L$1 = null;
                        pausableMonotonicFrameClock$withFrameNanos$1.label = 2;
                        obj = monotonicFrameClock.withFrameNanos(function1, pausableMonotonicFrameClock$withFrameNanos$1);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        return obj;
                    }
                }
                pausableMonotonicFrameClock$withFrameNanos$1 = new PausableMonotonicFrameClock$withFrameNanos$1(this, continuation);
                obj = pausableMonotonicFrameClock$withFrameNanos$1.result;
                coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = pausableMonotonicFrameClock$withFrameNanos$1.label;
                if (i != 0) {
                }
                MonotonicFrameClock monotonicFrameClock2 = (MonotonicFrameClock) this.choreographer;
                pausableMonotonicFrameClock$withFrameNanos$1.L$0 = null;
                pausableMonotonicFrameClock$withFrameNanos$1.L$1 = null;
                pausableMonotonicFrameClock$withFrameNanos$1.label = 2;
                obj = monotonicFrameClock2.withFrameNanos(function1, pausableMonotonicFrameClock$withFrameNanos$1);
                if (obj == coroutineSingletons) {
                }
                return obj;
        }
    }

    public AndroidUiFrameClock(MonotonicFrameClock monotonicFrameClock) {
        this.$r8$classId = 1;
        this.choreographer = monotonicFrameClock;
        this.dispatcher = new DiskLruCache.Editor();
    }
}
