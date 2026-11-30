package androidx.media3.common.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.telephony.TelephonyManager;
import android.view.KeyEvent;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.MutableState;
import androidx.media3.exoplayer.audio.AudioCapabilities;
import androidx.media3.exoplayer.audio.AudioCapabilitiesReceiver;
import androidx.media3.exoplayer.upstream.DefaultBandwidthMeter$$ExternalSyntheticLambda0;
import androidx.media3.session.MediaSessionLegacyStub;
import androidx.media3.session.legacy.MediaControllerCompat$MediaControllerImplApi29;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ConnectionPool;

/* loaded from: classes.dex */
public final class NetworkTypeObserver {
    public static NetworkTypeObserver staticInstance;
    public Object listeners;
    public Object mainHandler;
    public int networkType;
    public final Object networkTypeLock;

    public final class Receiver extends BroadcastReceiver {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object this$0;

        public /* synthetic */ Receiver(int i, Object obj) {
            this.$r8$classId = i;
            this.this$0 = obj;
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            KeyEvent keyEvent;
            Object obj = this.this$0;
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                    int i = 0;
                    if (connectivityManager != null) {
                        try {
                            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                                int type = activeNetworkInfo.getType();
                                if (type != 0) {
                                    if (type != 1) {
                                        if (type != 4 && type != 5) {
                                            if (type != 6) {
                                                i = type != 9 ? 8 : 7;
                                            }
                                            i = 5;
                                        }
                                    }
                                    i = 2;
                                }
                                switch (activeNetworkInfo.getSubtype()) {
                                    case 1:
                                    case 2:
                                        i = 3;
                                        break;
                                    case 3:
                                    case 4:
                                    case OffsetKt.Right /* 5 */:
                                    case OffsetKt.End /* 6 */:
                                    case 7:
                                    case 8:
                                    case OffsetKt.Start /* 9 */:
                                    case OffsetKt.Left /* 10 */:
                                    case 11:
                                    case 12:
                                    case 14:
                                    case OffsetKt.Horizontal /* 15 */:
                                    case 17:
                                        i = 4;
                                        break;
                                    case 13:
                                        i = 5;
                                        break;
                                    case 16:
                                    case 19:
                                    default:
                                        i = 6;
                                        break;
                                    case 18:
                                        i = 2;
                                        break;
                                    case 20:
                                        if (Util.SDK_INT >= 29) {
                                            i = 9;
                                            break;
                                        }
                                        break;
                                }
                            } else {
                                i = 1;
                            }
                        } catch (SecurityException unused) {
                        }
                    }
                    NetworkTypeObserver networkTypeObserver = (NetworkTypeObserver) obj;
                    if (Util.SDK_INT < 31 || i != 5) {
                        NetworkTypeObserver.access$200(networkTypeObserver, i);
                        break;
                    } else {
                        try {
                            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                            telephonyManager.getClass();
                            NetworkTypeObserver$Api31$DisplayInfoCallback networkTypeObserver$Api31$DisplayInfoCallback = new NetworkTypeObserver$Api31$DisplayInfoCallback(networkTypeObserver);
                            telephonyManager.registerTelephonyCallback(context.getMainExecutor(), networkTypeObserver$Api31$DisplayInfoCallback);
                            telephonyManager.unregisterTelephonyCallback(networkTypeObserver$Api31$DisplayInfoCallback);
                            break;
                        } catch (RuntimeException unused2) {
                            NetworkTypeObserver.access$200(networkTypeObserver, 5);
                            return;
                        }
                    }
                case 1:
                    if (!isInitialStickyBroadcast()) {
                        AudioCapabilitiesReceiver audioCapabilitiesReceiver = (AudioCapabilitiesReceiver) obj;
                        audioCapabilitiesReceiver.onNewAudioCapabilities(AudioCapabilities.getCapabilitiesInternal(context, intent, audioCapabilitiesReceiver.audioAttributes, audioCapabilitiesReceiver.routedDevice));
                        break;
                    }
                    break;
                case 2:
                    String action = intent.getAction();
                    int i2 = Util.SDK_INT;
                    if (Objects.equals(action, "android.intent.action.MEDIA_BUTTON")) {
                        Uri data = intent.getData();
                        if (Objects.equals(data, data) && (keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) != null) {
                            ((MediaControllerCompat$MediaControllerImplApi29) ((ConnectionPool) ((MediaSessionLegacyStub) obj).sessionCompat.defaults).delegate).mControllerFwk.dispatchMediaButtonEvent(keyEvent);
                            break;
                        }
                    }
                    break;
                default:
                    ((MutableState) obj).setValue(Boolean.valueOf(Intrinsics.areEqual(intent != null ? intent.getAction() : null, "android.intent.action.ACTION_POWER_CONNECTED")));
                    break;
            }
        }
    }

    public NetworkTypeObserver() {
        this.networkTypeLock = new Object();
        this.mainHandler = null;
        this.listeners = null;
        this.networkType = 0;
    }

    public static void access$200(NetworkTypeObserver networkTypeObserver, int i) {
        synchronized (networkTypeObserver.networkTypeLock) {
            try {
                if (networkTypeObserver.networkType == i) {
                    return;
                }
                networkTypeObserver.networkType = i;
                Iterator it = ((CopyOnWriteArrayList) networkTypeObserver.listeners).iterator();
                while (it.hasNext()) {
                    WeakReference weakReference = (WeakReference) it.next();
                    DefaultBandwidthMeter$$ExternalSyntheticLambda0 defaultBandwidthMeter$$ExternalSyntheticLambda0 = (DefaultBandwidthMeter$$ExternalSyntheticLambda0) weakReference.get();
                    if (defaultBandwidthMeter$$ExternalSyntheticLambda0 != null) {
                        defaultBandwidthMeter$$ExternalSyntheticLambda0.onNetworkTypeChanged(i);
                    } else {
                        ((CopyOnWriteArrayList) networkTypeObserver.listeners).remove(weakReference);
                    }
                }
            } finally {
            }
        }
    }

    public static synchronized NetworkTypeObserver getInstance(Context context) {
        NetworkTypeObserver networkTypeObserver;
        synchronized (NetworkTypeObserver.class) {
            try {
                if (staticInstance == null) {
                    staticInstance = new NetworkTypeObserver(context);
                }
                networkTypeObserver = staticInstance;
            } catch (Throwable th) {
                throw th;
            }
        }
        return networkTypeObserver;
    }

    public int getNetworkType() {
        int i;
        synchronized (this.networkTypeLock) {
            i = this.networkType;
        }
        return i;
    }

    public void releaseLooper() {
        HandlerThread handlerThread;
        synchronized (this.networkTypeLock) {
            try {
                Log.checkState(this.networkType > 0);
                int i = this.networkType - 1;
                this.networkType = i;
                if (i == 0 && (handlerThread = (HandlerThread) this.listeners) != null) {
                    handlerThread.quit();
                    this.listeners = null;
                    this.mainHandler = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public NetworkTypeObserver(Context context) {
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.listeners = new CopyOnWriteArrayList();
        this.networkTypeLock = new Object();
        this.networkType = 0;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new Receiver(0, this), intentFilter);
    }
}
