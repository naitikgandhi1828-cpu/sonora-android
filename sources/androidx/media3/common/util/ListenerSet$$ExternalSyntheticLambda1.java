package androidx.media3.common.util;

import android.content.Intent;
import android.content.IntentSender;
import android.os.RemoteException;
import android.util.Pair;
import androidx.activity.ComponentActivity$activityResultRegistry$1;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultRegistry$CallbackAndContract;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.MediaSourceList;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.source.MediaSource$MediaPeriodId;
import androidx.media3.session.IMediaSession;
import androidx.media3.session.MediaControllerImplBase;
import androidx.media3.session.SessionResult;
import androidx.profileinstaller.DeviceProfileWriter;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.util.concurrent.ImmediateFuture;
import java.io.Serializable;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class ListenerSet$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ int f$1;
    public final /* synthetic */ Object f$2;

    public /* synthetic */ ListenerSet$$ExternalSyntheticLambda1(Object obj, int i, Object obj2, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = i;
        this.f$2 = obj2;
    }

    /* JADX WARN: Type inference failed for: r2v18, types: [androidx.media3.exoplayer.drm.DrmSessionEventListener, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        SessionResult sessionResult;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Iterator it = ((CopyOnWriteArraySet) this.f$0).iterator();
                while (it.hasNext()) {
                    ListenerSet.ListenerHolder listenerHolder = (ListenerSet.ListenerHolder) it.next();
                    if (!listenerHolder.released) {
                        int i = this.f$1;
                        if (i != -1) {
                            listenerHolder.flagsBuilder.add(i);
                        }
                        listenerHolder.needsIterationFinishedEvent = true;
                        ((ListenerSet.Event) this.f$2).invoke(listenerHolder.listener);
                    }
                }
                break;
            case 1:
                ComponentActivity$activityResultRegistry$1 this$0 = (ComponentActivity$activityResultRegistry$1) this.f$0;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Serializable serializable = (Serializable) ((DrawResult) this.f$2).block;
                String str = (String) this$0.rcToKey.get(Integer.valueOf(this.f$1));
                if (str != null) {
                    ActivityResultRegistry$CallbackAndContract activityResultRegistry$CallbackAndContract = (ActivityResultRegistry$CallbackAndContract) this$0.keyToCallback.get(str);
                    if ((activityResultRegistry$CallbackAndContract != null ? activityResultRegistry$CallbackAndContract.callback : null) != null) {
                        ActivityResultCallback activityResultCallback = activityResultRegistry$CallbackAndContract.callback;
                        if (this$0.launchedKeys.remove(str)) {
                            activityResultCallback.onActivityResult(serializable);
                            break;
                        }
                    } else {
                        this$0.pendingResults.remove(str);
                        this$0.parsedPendingResults.put(str, serializable);
                        break;
                    }
                }
                break;
            case 2:
                ComponentActivity$activityResultRegistry$1 this$02 = (ComponentActivity$activityResultRegistry$1) this.f$0;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                IntentSender.SendIntentException e = (IntentSender.SendIntentException) this.f$2;
                Intrinsics.checkNotNullParameter(e, "$e");
                this$02.dispatchResult(this.f$1, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", e));
                break;
            case 3:
                DefaultAnalyticsCollector defaultAnalyticsCollector = MediaSourceList.this.eventListener;
                Pair pair = (Pair) this.f$2;
                defaultAnalyticsCollector.onDrmSessionAcquired(((Integer) pair.first).intValue(), (MediaSource$MediaPeriodId) pair.second, this.f$1);
                break;
            case 4:
                DrmSessionEventListener.EventDispatcher eventDispatcher = (DrmSessionEventListener.EventDispatcher) this.f$0;
                this.f$2.onDrmSessionAcquired(eventDispatcher.windowIndex, eventDispatcher.mediaPeriodId, this.f$1);
                break;
            case OffsetKt.Right /* 5 */:
                ImmediateFuture immediateFuture = (ImmediateFuture) this.f$2;
                int i2 = this.f$1;
                MediaControllerImplBase mediaControllerImplBase = (MediaControllerImplBase) this.f$0;
                mediaControllerImplBase.getClass();
                try {
                    sessionResult = (SessionResult) immediateFuture.value;
                    Log.checkNotNull(sessionResult, "SessionResult must not be null");
                } catch (InterruptedException | ExecutionException e2) {
                    Log.w("MCImplBase", "Session operation failed", e2);
                    sessionResult = new SessionResult(-1);
                } catch (CancellationException e3) {
                    Log.w("MCImplBase", "Session operation cancelled", e3);
                    sessionResult = new SessionResult(1);
                }
                IMediaSession iMediaSession = mediaControllerImplBase.iSession;
                if (iMediaSession != null) {
                    try {
                        iMediaSession.onControllerResult(mediaControllerImplBase.controllerStub, i2, sessionResult.toBundle());
                        break;
                    } catch (RemoteException unused) {
                        Log.w("MCImplBase", "Error in sending");
                        return;
                    }
                }
                break;
            default:
                ((DeviceProfileWriter) this.f$0).mDiagnostics.onResultReceived(this.f$1, (Serializable) this.f$2);
                break;
        }
    }

    public /* synthetic */ ListenerSet$$ExternalSyntheticLambda1(Object obj, Object obj2, int i, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$2 = obj2;
        this.f$1 = i;
    }
}
