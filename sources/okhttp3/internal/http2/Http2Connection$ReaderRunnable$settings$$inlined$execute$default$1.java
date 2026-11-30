package okhttp3.internal.http2;

import com.google.android.gms.common.GooglePlayServicesUtil;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.platform.Platform;

/* loaded from: classes.dex */
public final class Http2Connection$ReaderRunnable$settings$$inlined$execute$default$1 extends Task {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $settings$inlined;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Http2Connection$ReaderRunnable$settings$$inlined$execute$default$1(String str, Object obj, Object obj2, int i) {
        super(str, true);
        this.$r8$classId = i;
        this.this$0 = obj;
        this.$settings$inlined = obj2;
    }

    @Override // okhttp3.internal.concurrent.Task
    public final long runOnce() {
        long initialWindowSize;
        Http2Stream[] http2StreamArr;
        int i = 1;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Http2Connection.ReaderRunnable readerRunnable = (Http2Connection.ReaderRunnable) this.this$0;
                Settings settings = (Settings) this.$settings$inlined;
                readerRunnable.getClass();
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                Http2Connection http2Connection = (Http2Connection) readerRunnable.this$0;
                synchronized (http2Connection.writer) {
                    synchronized (http2Connection) {
                        try {
                            Settings settings2 = http2Connection.peerSettings;
                            Settings settings3 = new Settings();
                            settings3.merge(settings2);
                            settings3.merge(settings);
                            ref$ObjectRef.element = settings3;
                            initialWindowSize = settings3.getInitialWindowSize() - settings2.getInitialWindowSize();
                            if (initialWindowSize != 0 && !http2Connection.streams.isEmpty()) {
                                http2StreamArr = (Http2Stream[]) http2Connection.streams.values().toArray(new Http2Stream[0]);
                                Settings settings4 = (Settings) ref$ObjectRef.element;
                                Intrinsics.checkNotNullParameter(settings4, "<set-?>");
                                http2Connection.peerSettings = settings4;
                                http2Connection.settingsListenerQueue.schedule(new Http2Connection$ReaderRunnable$settings$$inlined$execute$default$1(http2Connection.connectionName + " onSettings", http2Connection, ref$ObjectRef, i), 0L);
                            }
                            http2StreamArr = null;
                            Settings settings42 = (Settings) ref$ObjectRef.element;
                            Intrinsics.checkNotNullParameter(settings42, "<set-?>");
                            http2Connection.peerSettings = settings42;
                            http2Connection.settingsListenerQueue.schedule(new Http2Connection$ReaderRunnable$settings$$inlined$execute$default$1(http2Connection.connectionName + " onSettings", http2Connection, ref$ObjectRef, i), 0L);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    try {
                        http2Connection.writer.applyAndAckSettings((Settings) ref$ObjectRef.element);
                    } catch (IOException e) {
                        http2Connection.close$okhttp(2, 2, e);
                    }
                }
                if (http2StreamArr != null) {
                    for (Http2Stream http2Stream : http2StreamArr) {
                        synchronized (http2Stream) {
                            http2Stream.writeBytesMaximum += initialWindowSize;
                            if (initialWindowSize > 0) {
                                http2Stream.notifyAll();
                            }
                        }
                    }
                }
                return -1L;
            case 1:
                Http2Connection http2Connection2 = (Http2Connection) this.this$0;
                http2Connection2.listener.onSettings(http2Connection2, (Settings) ((Ref$ObjectRef) this.$settings$inlined).element);
                return -1L;
            default:
                try {
                    ((Http2Connection) this.this$0).listener.onStream((Http2Stream) this.$settings$inlined);
                } catch (IOException e2) {
                    Platform platform = Platform.platform;
                    Platform platform2 = Platform.platform;
                    String str = "Http2Connection.Listener failure for " + ((Http2Connection) this.this$0).connectionName;
                    platform2.getClass();
                    Platform.log(str, 4, e2);
                    try {
                        ((Http2Stream) this.$settings$inlined).close(2, e2);
                    } catch (IOException unused) {
                    }
                }
                return -1L;
        }
    }
}
