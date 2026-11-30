package androidx.loader.content;

import android.os.Binder;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.auth.api.signin.internal.zbc;
import com.google.android.gms.tasks.zzi;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class AsyncTaskLoader$LoadTask implements Runnable {
    public static Handler sHandler;
    public final ModernAsyncTask$2 mFuture;
    public final /* synthetic */ zbc this$0;
    public volatile int mStatus = 1;
    public final AtomicBoolean mCancelled = new AtomicBoolean();
    public final AtomicBoolean mTaskInvoked = new AtomicBoolean();

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.loader.content.ModernAsyncTask$2] */
    /* JADX WARN: Type inference failed for: r2v4, types: [androidx.loader.content.ModernAsyncTask$1] */
    public AsyncTaskLoader$LoadTask(zbc zbcVar) {
        this.this$0 = zbcVar;
        final ?? r2 = new Callable() { // from class: androidx.loader.content.ModernAsyncTask$1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                AsyncTaskLoader$LoadTask asyncTaskLoader$LoadTask = AsyncTaskLoader$LoadTask.this;
                asyncTaskLoader$LoadTask.mTaskInvoked.set(true);
                try {
                    Process.setThreadPriority(10);
                    asyncTaskLoader$LoadTask.this$0.onLoadInBackground();
                    Binder.flushPendingCommands();
                    return null;
                } finally {
                }
            }
        };
        this.mFuture = new FutureTask(r2) { // from class: androidx.loader.content.ModernAsyncTask$2
            @Override // java.util.concurrent.FutureTask
            public final void done() {
                AsyncTaskLoader$LoadTask asyncTaskLoader$LoadTask = AsyncTaskLoader$LoadTask.this;
                try {
                    Object obj = get();
                    if (asyncTaskLoader$LoadTask.mTaskInvoked.get()) {
                        return;
                    }
                    asyncTaskLoader$LoadTask.postResult(obj);
                } catch (InterruptedException e) {
                    Log.w("AsyncTask", e);
                } catch (CancellationException unused) {
                    if (asyncTaskLoader$LoadTask.mTaskInvoked.get()) {
                        return;
                    }
                    asyncTaskLoader$LoadTask.postResult(null);
                } catch (ExecutionException e2) {
                    throw new RuntimeException("An error occurred while executing doInBackground()", e2.getCause());
                } catch (Throwable th) {
                    throw new RuntimeException("An error occurred while executing doInBackground()", th);
                }
            }
        };
    }

    public final void postResult(Object obj) {
        Handler handler;
        synchronized (AsyncTaskLoader$LoadTask.class) {
            try {
                if (sHandler == null) {
                    sHandler = new Handler(Looper.getMainLooper());
                }
                handler = sHandler;
            } catch (Throwable th) {
                throw th;
            }
        }
        handler.post(new zzi(3, (Object) this, obj, false));
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.executePendingTask();
    }
}
