package coil.decode;

import coil.ImageLoaders;
import coil.request.Options;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.InterruptibleKt$runInterruptible$2;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.sync.SemaphoreAndMutexImpl;
import kotlinx.coroutines.sync.SemaphoreImpl;
import kotlinx.coroutines.sync.SemaphoreKt;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.ForwardingSource;

/* loaded from: classes.dex */
public final class BitmapFactoryDecoder {
    public final ExifOrientationPolicy exifOrientationPolicy;
    public final Options options;
    public final SemaphoreImpl parallelismLock;
    public final ResponseBody source;

    public final class ExceptionCatchingSource extends ForwardingSource {
        public Exception exception;

        @Override // okio.ForwardingSource, okio.Source
        public final long read(Buffer buffer, long j) {
            try {
                return super.read(buffer, j);
            } catch (Exception e) {
                this.exception = e;
                throw e;
            }
        }
    }

    public final class Factory {
        public final ExifOrientationPolicy exifOrientationPolicy;
        public final SemaphoreImpl parallelismLock;

        public Factory(int i, ExifOrientationPolicy exifOrientationPolicy) {
            this.exifOrientationPolicy = exifOrientationPolicy;
            int i2 = SemaphoreKt.MAX_SPIN_CYCLES;
            this.parallelismLock = new SemaphoreImpl(i, 0);
        }

        public final boolean equals(Object obj) {
            return obj instanceof Factory;
        }

        public final int hashCode() {
            return Factory.class.hashCode();
        }
    }

    public BitmapFactoryDecoder(ResponseBody responseBody, Options options, SemaphoreImpl semaphoreImpl, ExifOrientationPolicy exifOrientationPolicy) {
        this.source = responseBody;
        this.options = options;
        this.parallelismLock = semaphoreImpl;
        this.exifOrientationPolicy = exifOrientationPolicy;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x007b, code lost:
    
        r2.resume(r5, r9.onCancellationRelease);
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object decode(ContinuationImpl continuationImpl) {
        BitmapFactoryDecoder$decode$1 bitmapFactoryDecoder$decode$1;
        CoroutineSingletons coroutineSingletons;
        int i;
        SemaphoreImpl semaphoreImpl;
        int andDecrement;
        int i2;
        Throwable th;
        Object obj;
        Object withContext;
        try {
            if (continuationImpl instanceof BitmapFactoryDecoder$decode$1) {
                bitmapFactoryDecoder$decode$1 = (BitmapFactoryDecoder$decode$1) continuationImpl;
                int i3 = bitmapFactoryDecoder$decode$1.label;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    bitmapFactoryDecoder$decode$1.label = i3 - Integer.MIN_VALUE;
                    Object obj2 = bitmapFactoryDecoder$decode$1.result;
                    coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    i = bitmapFactoryDecoder$decode$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj2);
                        bitmapFactoryDecoder$decode$1.L$0 = this;
                        semaphoreImpl = this.parallelismLock;
                        bitmapFactoryDecoder$decode$1.L$1 = semaphoreImpl;
                        bitmapFactoryDecoder$decode$1.label = 1;
                        semaphoreImpl.getClass();
                        do {
                            andDecrement = SemaphoreAndMutexImpl._availablePermits$volatile$FU.getAndDecrement(semaphoreImpl);
                            i2 = semaphoreImpl.permits;
                        } while (andDecrement > i2);
                        Object obj3 = Unit.INSTANCE;
                        if (andDecrement <= 0) {
                            CancellableContinuationImpl orCreateCancellableContinuation = JobKt.getOrCreateCancellableContinuation(ImageLoaders.intercepted(bitmapFactoryDecoder$decode$1));
                            try {
                                if (!semaphoreImpl.addAcquireToQueue(orCreateCancellableContinuation)) {
                                    while (true) {
                                        int andDecrement2 = SemaphoreAndMutexImpl._availablePermits$volatile$FU.getAndDecrement(semaphoreImpl);
                                        if (andDecrement2 <= i2) {
                                            if (andDecrement2 > 0) {
                                                break;
                                            }
                                            if (semaphoreImpl.addAcquireToQueue(orCreateCancellableContinuation)) {
                                                break;
                                            }
                                        }
                                    }
                                }
                                Object result = orCreateCancellableContinuation.getResult();
                                if (result != coroutineSingletons) {
                                    result = obj3;
                                }
                                if (result == coroutineSingletons) {
                                    obj3 = result;
                                }
                            } catch (Throwable th2) {
                                orCreateCancellableContinuation.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
                                throw th2;
                            }
                        }
                        if (obj3 == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            obj = (Semaphore) bitmapFactoryDecoder$decode$1.L$0;
                            try {
                                ResultKt.throwOnFailure(obj2);
                                DecodeResult decodeResult = (DecodeResult) obj2;
                                ((SemaphoreAndMutexImpl) obj).release();
                                return decodeResult;
                            } catch (Throwable th3) {
                                th = th3;
                                ((SemaphoreAndMutexImpl) obj).release();
                                throw th;
                            }
                        }
                        SemaphoreImpl semaphoreImpl2 = bitmapFactoryDecoder$decode$1.L$1;
                        BitmapFactoryDecoder bitmapFactoryDecoder = (BitmapFactoryDecoder) bitmapFactoryDecoder$decode$1.L$0;
                        ResultKt.throwOnFailure(obj2);
                        semaphoreImpl = semaphoreImpl2;
                        this = bitmapFactoryDecoder;
                    }
                    BitmapFactoryDecoder$$ExternalSyntheticLambda0 bitmapFactoryDecoder$$ExternalSyntheticLambda0 = new BitmapFactoryDecoder$$ExternalSyntheticLambda0(0, this);
                    bitmapFactoryDecoder$decode$1.L$0 = semaphoreImpl;
                    bitmapFactoryDecoder$decode$1.L$1 = null;
                    bitmapFactoryDecoder$decode$1.label = 2;
                    withContext = JobKt.withContext(EmptyCoroutineContext.INSTANCE, new InterruptibleKt$runInterruptible$2(bitmapFactoryDecoder$$ExternalSyntheticLambda0, null), bitmapFactoryDecoder$decode$1);
                    if (withContext != coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    SemaphoreImpl semaphoreImpl3 = semaphoreImpl;
                    obj2 = withContext;
                    obj = semaphoreImpl3;
                    DecodeResult decodeResult2 = (DecodeResult) obj2;
                    ((SemaphoreAndMutexImpl) obj).release();
                    return decodeResult2;
                }
            }
            BitmapFactoryDecoder$$ExternalSyntheticLambda0 bitmapFactoryDecoder$$ExternalSyntheticLambda02 = new BitmapFactoryDecoder$$ExternalSyntheticLambda0(0, this);
            bitmapFactoryDecoder$decode$1.L$0 = semaphoreImpl;
            bitmapFactoryDecoder$decode$1.L$1 = null;
            bitmapFactoryDecoder$decode$1.label = 2;
            withContext = JobKt.withContext(EmptyCoroutineContext.INSTANCE, new InterruptibleKt$runInterruptible$2(bitmapFactoryDecoder$$ExternalSyntheticLambda02, null), bitmapFactoryDecoder$decode$1);
            if (withContext != coroutineSingletons) {
            }
        } catch (Throwable th4) {
            SemaphoreImpl semaphoreImpl4 = semaphoreImpl;
            th = th4;
            obj = semaphoreImpl4;
            ((SemaphoreAndMutexImpl) obj).release();
            throw th;
        }
        bitmapFactoryDecoder$decode$1 = new BitmapFactoryDecoder$decode$1(this, continuationImpl);
        Object obj22 = bitmapFactoryDecoder$decode$1.result;
        coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = bitmapFactoryDecoder$decode$1.label;
        if (i != 0) {
        }
    }
}
