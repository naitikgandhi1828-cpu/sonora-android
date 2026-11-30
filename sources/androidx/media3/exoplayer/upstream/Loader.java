package androidx.media3.exoplayer.upstream;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.common.util.Util$$ExternalSyntheticLambda6;
import androidx.media3.exoplayer.util.ReleasableExecutor$1;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.session.DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0;
import java.io.IOException;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public final class Loader {
    public static final LoadErrorAction DONT_RETRY;
    public static final LoadErrorAction DONT_RETRY_FATAL;
    public LoadTask currentTask;
    public final ReleasableExecutor$1 downloadExecutor;
    public IOException fatalError;

    public interface Callback {
        void onLoadCanceled(Loadable loadable, boolean z);

        void onLoadCompleted(Loadable loadable);

        LoadErrorAction onLoadError(Loadable loadable, IOException iOException, int i);
    }

    public final class LoadErrorAction {
        public final long retryDelayMillis;
        public final int type;

        public /* synthetic */ LoadErrorAction(long j, int i) {
            this.type = i;
            this.retryDelayMillis = j;
        }

        public static LoadErrorAction peek(DefaultExtractorInput defaultExtractorInput, ParsableByteArray parsableByteArray) {
            defaultExtractorInput.peekFully(parsableByteArray.data, 0, 8, false);
            parsableByteArray.setPosition(0);
            return new LoadErrorAction(parsableByteArray.readLittleEndianUnsignedInt(), parsableByteArray.readInt());
        }
    }

    public final class LoadTask extends Handler implements Runnable {
        public Object callback;
        public boolean canceled;
        public IOException currentError;
        public final int defaultMinRetryCount;
        public int errorCount;
        public Thread executorThread;
        public final Loadable loadable;
        public volatile boolean released;

        public LoadTask(Looper looper, Loadable loadable, Callback callback, int i, long j) {
            super(looper);
            this.loadable = loadable;
            this.callback = callback;
            this.defaultMinRetryCount = i;
        }

        /* JADX WARN: Type inference failed for: r4v3, types: [androidx.media3.exoplayer.upstream.Loader$Callback, java.lang.Object] */
        public final void cancel(boolean z) {
            this.released = z;
            this.currentError = null;
            if (hasMessages(1)) {
                this.canceled = true;
                removeMessages(1);
                if (!z) {
                    sendEmptyMessage(2);
                }
            } else {
                synchronized (this) {
                    try {
                        this.canceled = true;
                        this.loadable.cancelLoad();
                        Thread thread = this.executorThread;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (z) {
                Loader.this.currentTask = null;
                SystemClock.elapsedRealtime();
                ?? r4 = this.callback;
                r4.getClass();
                r4.onLoadCanceled(this.loadable, true);
                this.callback = null;
            }
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [androidx.media3.exoplayer.upstream.Loader$Callback, java.lang.Object] */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (this.released) {
                return;
            }
            int i = message.what;
            if (i == 1) {
                SystemClock.elapsedRealtime();
                this.callback.getClass();
                this.currentError = null;
                Loader loader = Loader.this;
                ReleasableExecutor$1 releasableExecutor$1 = loader.downloadExecutor;
                LoadTask loadTask = loader.currentTask;
                loadTask.getClass();
                releasableExecutor$1.execute(loadTask);
                return;
            }
            if (i == 4) {
                throw ((Error) message.obj);
            }
            Loader.this.currentTask = null;
            SystemClock.elapsedRealtime();
            ?? r0 = this.callback;
            r0.getClass();
            if (this.canceled) {
                r0.onLoadCanceled(this.loadable, false);
                return;
            }
            int i2 = message.what;
            if (i2 == 2) {
                try {
                    r0.onLoadCompleted(this.loadable);
                    return;
                } catch (RuntimeException e) {
                    Log.e("LoadTask", "Unexpected exception handling load completed", e);
                    Loader.this.fatalError = new UnexpectedLoaderException(e);
                    return;
                }
            }
            if (i2 != 3) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.currentError = iOException;
            int i3 = this.errorCount + 1;
            this.errorCount = i3;
            LoadErrorAction onLoadError = r0.onLoadError(this.loadable, iOException, i3);
            int i4 = onLoadError.type;
            if (i4 == 3) {
                Loader.this.fatalError = this.currentError;
                return;
            }
            if (i4 != 2) {
                if (i4 == 1) {
                    this.errorCount = 1;
                }
                long j = onLoadError.retryDelayMillis;
                if (j == -9223372036854775807L) {
                    j = Math.min((this.errorCount - 1) * 1000, 5000);
                }
                Loader loader2 = Loader.this;
                Log.checkState(loader2.currentTask == null);
                loader2.currentTask = this;
                if (j > 0) {
                    sendEmptyMessageDelayed(1, j);
                    return;
                }
                SystemClock.elapsedRealtime();
                this.callback.getClass();
                this.currentError = null;
                ReleasableExecutor$1 releasableExecutor$12 = loader2.downloadExecutor;
                LoadTask loadTask2 = loader2.currentTask;
                loadTask2.getClass();
                releasableExecutor$12.execute(loadTask2);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z;
            try {
                synchronized (this) {
                    z = this.canceled;
                    this.executorThread = Thread.currentThread();
                }
                if (!z) {
                    Trace.beginSection("load:".concat(this.loadable.getClass().getSimpleName()));
                    try {
                        this.loadable.load();
                        Trace.endSection();
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                }
                synchronized (this) {
                    this.executorThread = null;
                    Thread.interrupted();
                }
                if (this.released) {
                    return;
                }
                sendEmptyMessage(2);
            } catch (IOException e) {
                if (this.released) {
                    return;
                }
                obtainMessage(3, e).sendToTarget();
            } catch (Exception e2) {
                if (this.released) {
                    return;
                }
                Log.e("LoadTask", "Unexpected exception loading stream", e2);
                obtainMessage(3, new UnexpectedLoaderException(e2)).sendToTarget();
            } catch (OutOfMemoryError e3) {
                if (this.released) {
                    return;
                }
                Log.e("LoadTask", "OutOfMemory error loading stream", e3);
                obtainMessage(3, new UnexpectedLoaderException(e3)).sendToTarget();
            } catch (Error e4) {
                if (!this.released) {
                    Log.e("LoadTask", "Unexpected error loading stream", e4);
                    obtainMessage(4, e4).sendToTarget();
                }
                throw e4;
            }
        }
    }

    public interface Loadable {
        void cancelLoad();

        void load();
    }

    public final class UnexpectedLoaderException extends IOException {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public UnexpectedLoaderException(Throwable th) {
            super(r0.toString(), th);
            String str;
            StringBuilder sb = new StringBuilder("Unexpected ");
            sb.append(th.getClass().getSimpleName());
            if (th.getMessage() != null) {
                str = ": " + th.getMessage();
            } else {
                str = "";
            }
            sb.append(str);
        }
    }

    static {
        long j = -9223372036854775807L;
        DONT_RETRY = new LoadErrorAction(j, 2);
        DONT_RETRY_FATAL = new LoadErrorAction(j, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Loader(String str) {
        this(new ReleasableExecutor$1(Executors.newSingleThreadExecutor(new Util$$ExternalSyntheticLambda6(r3, 0)), new DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0(2)));
        String concat = "ExoPlayer:Loader:".concat(str);
        int i = Util.SDK_INT;
    }

    public final boolean isLoading() {
        return this.currentTask != null;
    }

    public Loader(ReleasableExecutor$1 releasableExecutor$1) {
        this.downloadExecutor = releasableExecutor$1;
    }
}
