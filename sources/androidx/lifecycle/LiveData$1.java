package androidx.lifecycle;

import android.os.Messenger;
import android.view.MotionEvent;
import androidx.collection.ArrayMap;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManagerImpl;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.source.ProgressiveMediaPeriod;
import androidx.media3.exoplayer.source.SampleQueue;
import androidx.media3.extractor.Extractor;
import androidx.media3.session.legacy.MediaBrowserServiceCompat;
import coil.ImageLoader$Builder;
import coil.memory.RealWeakMemoryCache;
import coil.request.RequestService;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.api.Api$Client;
import com.google.android.gms.common.api.internal.zaae;
import com.google.android.gms.common.api.internal.zabq;
import com.google.android.gms.common.api.internal.zact;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Level;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ConnectionPool;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;

/* loaded from: classes.dex */
public final class LiveData$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final Object this$0;

    public /* synthetic */ LiveData$1(int i, Object obj) {
        this.$r8$classId = i;
        this.this$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Task awaitTaskToRun;
        long j;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                synchronized (((MutableLiveData) this.this$0).mDataLock) {
                    obj = ((MutableLiveData) this.this$0).mPendingData;
                    ((MutableLiveData) this.this$0).mPendingData = MutableLiveData.NOT_SET;
                }
                ((MutableLiveData) this.this$0).setValue(obj);
                return;
            case 1:
                AndroidComposeView androidComposeView = (AndroidComposeView) this.this$0;
                androidComposeView.removeCallbacks(this);
                MotionEvent motionEvent = androidComposeView.previousMotionEvent;
                if (motionEvent != null) {
                    boolean z = motionEvent.getToolType(0) == 3;
                    int actionMasked = motionEvent.getActionMasked();
                    if (z) {
                        if (actionMasked == 10 || actionMasked == 1) {
                            return;
                        }
                    } else if (actionMasked == 1) {
                        return;
                    }
                    int i = 7;
                    if (actionMasked != 7 && actionMasked != 9) {
                        i = 2;
                    }
                    AndroidComposeView androidComposeView2 = (AndroidComposeView) this.this$0;
                    androidComposeView2.sendSimulatedEvent(motionEvent, i, androidComposeView2.relayoutTime, false);
                    return;
                }
                return;
            case 2:
                DialogFragment dialogFragment = (DialogFragment) this.this$0;
                dialogFragment.mOnDismissListener.onDismiss(dialogFragment.mDialog);
                return;
            case 3:
                Fragment fragment = (Fragment) this.this$0;
                if (fragment.mAnimationInfo != null) {
                    fragment.ensureAnimationInfo().getClass();
                    return;
                }
                return;
            case 4:
                ((FragmentManagerImpl) this.this$0).execPendingActions(true);
                return;
            case OffsetKt.Right /* 5 */:
                ProgressiveMediaPeriod progressiveMediaPeriod = (ProgressiveMediaPeriod) this.this$0;
                for (SampleQueue sampleQueue : progressiveMediaPeriod.sampleQueues) {
                    sampleQueue.reset(true);
                    DrmSession drmSession = sampleQueue.currentDrmSession;
                    if (drmSession != null) {
                        drmSession.release(sampleQueue.drmEventDispatcher);
                        sampleQueue.currentDrmSession = null;
                        sampleQueue.downstreamFormat = null;
                    }
                }
                ImageLoader$Builder imageLoader$Builder = progressiveMediaPeriod.progressiveMediaExtractor;
                Extractor extractor = (Extractor) imageLoader$Builder.defaults;
                if (extractor != null) {
                    extractor.release();
                    imageLoader$Builder.defaults = null;
                }
                imageLoader$Builder.options = null;
                return;
            case OffsetKt.End /* 6 */:
                MediaBrowserServiceCompat.ConnectionRecord connectionRecord = (MediaBrowserServiceCompat.ConnectionRecord) this.this$0;
                ArrayMap arrayMap = MediaBrowserServiceCompat.this.mConnections;
                DrawResult drawResult = connectionRecord.callbacks;
                drawResult.getClass();
                arrayMap.remove(((Messenger) drawResult.block).getBinder());
                return;
            case 7:
                ((zabq) this.this$0).zaH();
                return;
            case 8:
                Api$Client api$Client = ((zabq) ((RequestService) this.this$0).systemCallbacks).zac;
                api$Client.disconnect(api$Client.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case OffsetKt.Start /* 9 */:
                ((zact) this.this$0).zah.zae(new ConnectionResult(4));
                return;
            case OffsetKt.Left /* 10 */:
                throw null;
        }
        while (true) {
            TaskRunner taskRunner = (TaskRunner) this.this$0;
            synchronized (taskRunner) {
                awaitTaskToRun = taskRunner.awaitTaskToRun();
            }
            if (awaitTaskToRun == null) {
                return;
            }
            TaskQueue taskQueue = awaitTaskToRun.queue;
            Intrinsics.checkNotNull(taskQueue);
            TaskRunner taskRunner2 = (TaskRunner) this.this$0;
            boolean isLoggable = TaskRunner.logger.isLoggable(Level.FINE);
            if (isLoggable) {
                ConnectionPool connectionPool = taskQueue.taskRunner.backend;
                j = System.nanoTime();
                CloseableKt.access$log(awaitTaskToRun, taskQueue, "starting");
            } else {
                j = -1;
            }
            try {
                TaskRunner.access$runTask(taskRunner2, awaitTaskToRun);
                if (isLoggable) {
                    ConnectionPool connectionPool2 = taskQueue.taskRunner.backend;
                    CloseableKt.access$log(awaitTaskToRun, taskQueue, "finished run in ".concat(CloseableKt.formatDuration(System.nanoTime() - j)));
                }
            } catch (Throwable th) {
                try {
                    ((ThreadPoolExecutor) taskRunner2.backend.delegate).execute(this);
                    throw th;
                } catch (Throwable th2) {
                    if (isLoggable) {
                        ConnectionPool connectionPool3 = taskQueue.taskRunner.backend;
                        CloseableKt.access$log(awaitTaskToRun, taskQueue, "failed a run in ".concat(CloseableKt.formatDuration(System.nanoTime() - j)));
                    }
                    throw th2;
                }
            }
        }
    }

    public LiveData$1(zaae zaaeVar, RealWeakMemoryCache realWeakMemoryCache) {
        this.$r8$classId = 10;
        this.this$0 = realWeakMemoryCache;
    }
}
