package coil.util;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import androidx.tracing.Trace;
import coil.ImageLoader$Builder;
import coil.RealImageLoader;
import coil.memory.RealMemoryCache;
import coil.memory.RealWeakMemoryCache;
import coil.network.NetworkObserver;
import java.lang.ref.WeakReference;
import okio.Path;

/* loaded from: classes.dex */
public final class SystemCallbacks implements ComponentCallbacks2 {
    public boolean _isOnline = true;
    public Context application;
    public final WeakReference imageLoader;
    public NetworkObserver networkObserver;
    public boolean shutdown;

    public SystemCallbacks(RealImageLoader realImageLoader) {
        this.imageLoader = new WeakReference(realImageLoader);
    }

    @Override // android.content.ComponentCallbacks
    public final synchronized void onConfigurationChanged(Configuration configuration) {
        if (((RealImageLoader) this.imageLoader.get()) == null) {
            shutdown();
        }
    }

    @Override // android.content.ComponentCallbacks
    public final synchronized void onLowMemory() {
        onTrimMemory(80);
    }

    @Override // android.content.ComponentCallbacks2
    public final synchronized void onTrimMemory(int i) {
        RealImageLoader realImageLoader = (RealImageLoader) this.imageLoader.get();
        if (realImageLoader != null) {
            RealMemoryCache realMemoryCache = (RealMemoryCache) realImageLoader.memoryCacheLazy.getValue();
            if (realMemoryCache != null) {
                realMemoryCache.strongMemoryCache.trimMemory(i);
                RealWeakMemoryCache realWeakMemoryCache = realMemoryCache.weakMemoryCache;
                synchronized (realWeakMemoryCache) {
                    if (i >= 10 && i != 20) {
                        realWeakMemoryCache.cleanUp$coil_base_release();
                    }
                }
            }
        } else {
            shutdown();
        }
    }

    public final synchronized void registerNetworkObserver() {
        NetworkObserver companion;
        try {
            RealImageLoader realImageLoader = (RealImageLoader) this.imageLoader.get();
            if (realImageLoader == null) {
                shutdown();
            } else if (this.networkObserver == null) {
                if (realImageLoader.options.networkObserverEnabled) {
                    Context context = realImageLoader.context;
                    ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
                    if (connectivityManager == null || Trace.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE") != 0) {
                        companion = new Path.Companion(17);
                    } else {
                        try {
                            companion = new ImageLoader$Builder(connectivityManager, this);
                        } catch (Exception unused) {
                            companion = new Path.Companion(17);
                        }
                    }
                } else {
                    companion = new Path.Companion(17);
                }
                this.networkObserver = companion;
                this._isOnline = companion.isOnline();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void shutdown() {
        try {
            if (this.shutdown) {
                return;
            }
            this.shutdown = true;
            Context context = this.application;
            if (context != null) {
                context.unregisterComponentCallbacks(this);
            }
            NetworkObserver networkObserver = this.networkObserver;
            if (networkObserver != null) {
                networkObserver.shutdown();
            }
            this.imageLoader.clear();
        } catch (Throwable th) {
            throw th;
        }
    }
}
