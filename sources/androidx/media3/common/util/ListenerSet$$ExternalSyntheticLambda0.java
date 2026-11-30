package androidx.media3.common.util;

import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import androidx.media3.common.FlagSet;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.session.MediaControllerImplBase;
import coil.memory.RealStrongMemoryCache;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.Iterator;

/* loaded from: classes.dex */
public final /* synthetic */ class ListenerSet$$ExternalSyntheticLambda0 implements Handler.Callback {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ListenerSet$$ExternalSyntheticLambda0(int i, Object obj) {
        this.$r8$classId = i;
        this.f$0 = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ListenerSet listenerSet = (ListenerSet) this.f$0;
                Iterator it = listenerSet.listeners.iterator();
                while (it.hasNext()) {
                    ListenerSet.ListenerHolder listenerHolder = (ListenerSet.ListenerHolder) it.next();
                    if (!listenerHolder.released && listenerHolder.needsIterationFinishedEvent) {
                        FlagSet build = listenerHolder.flagsBuilder.build();
                        listenerHolder.flagsBuilder = new FlagSet.Builder();
                        listenerHolder.needsIterationFinishedEvent = false;
                        listenerSet.iterationFinishedEvent.invoke(listenerHolder.listener, build);
                    }
                    if (listenerSet.handler.handler.hasMessages(1)) {
                        break;
                    }
                }
                break;
            default:
                RealStrongMemoryCache realStrongMemoryCache = (RealStrongMemoryCache) this.f$0;
                realStrongMemoryCache.getClass();
                if (message.what == 1) {
                    try {
                        MediaControllerImplBase mediaControllerImplBase = (MediaControllerImplBase) realStrongMemoryCache.cache;
                        mediaControllerImplBase.iSession.flushCommandQueue(mediaControllerImplBase.controllerStub);
                        break;
                    } catch (RemoteException unused) {
                        Log.w("MCImplBase", "Error in sending flushCommandQueue");
                        break;
                    }
                }
                break;
        }
        return true;
    }
}
