package okhttp3.internal.http2;

import androidx.compose.runtime.internal.ComposableLambdaImpl;
import coil.size.Dimension;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.library.AlbumGroup;
import com.sonora.player.library.Track;
import com.sonora.player.ui.browse.SearchViewKt$SearchView$4$1$1$4$2;
import com.sonora.player.ui.nav.Navigator;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Request;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okio.Buffer;
import okio.RealBufferedSink;
import okio.RealBufferedSource;

/* loaded from: classes.dex */
public final class Http2Connection implements Closeable {
    public static final Settings DEFAULT_SETTINGS;
    public final String connectionName;
    public final LinkedHashSet currentPushRequests;
    public long degradedPingsSent;
    public long degradedPongDeadlineNs;
    public long degradedPongsReceived;
    public long intervalPongsReceived;
    public boolean isShutdown;
    public int lastGoodStreamId;
    public final Listener listener;
    public int nextStreamId;
    public final Settings okHttpSettings;
    public Settings peerSettings;
    public final PushObserver$Companion$PushObserverCancel pushObserver;
    public final TaskQueue pushQueue;
    public long readBytesAcknowledged;
    public long readBytesTotal;
    public final ReaderRunnable readerRunnable;
    public final TaskQueue settingsListenerQueue;
    public final Socket socket;
    public final LinkedHashMap streams = new LinkedHashMap();
    public final TaskRunner taskRunner;
    public long writeBytesMaximum;
    public long writeBytesTotal;
    public final Http2Writer writer;
    public final TaskQueue writerQueue;

    public abstract class Listener {
        public static final Http2Connection$Listener$Companion$REFUSE_INCOMING_STREAMS$1 REFUSE_INCOMING_STREAMS = new Http2Connection$Listener$Companion$REFUSE_INCOMING_STREAMS$1();

        public void onSettings(Http2Connection connection, Settings settings) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            Intrinsics.checkNotNullParameter(settings, "settings");
        }

        public abstract void onStream(Http2Stream http2Stream);
    }

    public final class ReaderRunnable implements Function0 {
        public final /* synthetic */ int $r8$classId;
        public final Object reader;
        public final /* synthetic */ Object this$0;

        public /* synthetic */ ReaderRunnable(Object obj, int i, Object obj2) {
            this.$r8$classId = i;
            this.reader = obj;
            this.this$0 = obj2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    Http2Connection http2Connection = (Http2Connection) this.this$0;
                    Http2Reader http2Reader = (Http2Reader) this.reader;
                    try {
                    } catch (IOException e) {
                        http2Connection.close$okhttp(2, 2, e);
                    } catch (Throwable th) {
                        http2Connection.close$okhttp(3, 3, null);
                        Util.closeQuietly(http2Reader);
                        throw th;
                    }
                    if (!http2Reader.nextFrame(true, this)) {
                        throw new IOException("Required SETTINGS preface not received");
                    }
                    while (http2Reader.nextFrame(false, this)) {
                    }
                    http2Connection.close$okhttp(1, 9, null);
                    Util.closeQuietly(http2Reader);
                    return Unit.INSTANCE;
                case 1:
                    ((Navigator) this.reader).push(new ComposableLambdaImpl(-438614598, new SearchViewKt$SearchView$4$1$1$4$2((AlbumGroup) this.this$0, 1), true));
                    return Unit.INSTANCE;
                default:
                    PlayerController.play$default(2, (PlayerController) this.reader, "Recently Played", Dimension.listOf(((Track) this.this$0).id));
                    return Unit.INSTANCE;
            }
        }

        public ReaderRunnable(Http2Connection http2Connection, Http2Reader http2Reader) {
            this.$r8$classId = 0;
            this.this$0 = http2Connection;
            this.reader = http2Reader;
        }
    }

    static {
        Settings settings = new Settings();
        settings.set(7, 65535);
        settings.set(5, 16384);
        DEFAULT_SETTINGS = settings;
    }

    public Http2Connection(Request request) {
        this.listener = (Listener) request.lazyCacheControl;
        String str = (String) request.method;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectionName");
            throw null;
        }
        this.connectionName = str;
        this.nextStreamId = 3;
        TaskRunner taskRunner = (TaskRunner) request.url;
        this.taskRunner = taskRunner;
        this.writerQueue = taskRunner.newQueue();
        this.pushQueue = taskRunner.newQueue();
        this.settingsListenerQueue = taskRunner.newQueue();
        this.pushObserver = PushObserver$Companion$PushObserverCancel.CANCEL;
        Settings settings = new Settings();
        settings.set(7, 16777216);
        this.okHttpSettings = settings;
        this.peerSettings = DEFAULT_SETTINGS;
        this.writeBytesMaximum = r0.getInitialWindowSize();
        Socket socket = (Socket) request.headers;
        if (socket == null) {
            Intrinsics.throwUninitializedPropertyAccessException("socket");
            throw null;
        }
        this.socket = socket;
        RealBufferedSink realBufferedSink = (RealBufferedSink) request.tags;
        if (realBufferedSink == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sink");
            throw null;
        }
        this.writer = new Http2Writer(realBufferedSink);
        RealBufferedSource realBufferedSource = (RealBufferedSource) request.body;
        if (realBufferedSource == null) {
            Intrinsics.throwUninitializedPropertyAccessException("source");
            throw null;
        }
        this.readerRunnable = new ReaderRunnable(this, new Http2Reader(realBufferedSource));
        this.currentPushRequests = new LinkedHashSet();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        close$okhttp(1, 9, null);
    }

    public final void close$okhttp(int i, int i2, IOException iOException) {
        int i3;
        Object[] objArr;
        ErrorCode$EnumUnboxingLocalUtility.m756m("connectionCode", i);
        ErrorCode$EnumUnboxingLocalUtility.m756m("streamCode", i2);
        byte[] bArr = Util.EMPTY_BYTE_ARRAY;
        try {
            shutdown(i);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (this.streams.isEmpty()) {
                objArr = null;
            } else {
                objArr = this.streams.values().toArray(new Http2Stream[0]);
                this.streams.clear();
            }
        }
        Http2Stream[] http2StreamArr = (Http2Stream[]) objArr;
        if (http2StreamArr != null) {
            for (Http2Stream http2Stream : http2StreamArr) {
                try {
                    http2Stream.close(i2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.writer.close();
        } catch (IOException unused3) {
        }
        try {
            this.socket.close();
        } catch (IOException unused4) {
        }
        this.writerQueue.shutdown();
        this.pushQueue.shutdown();
        this.settingsListenerQueue.shutdown();
    }

    public final void flush() {
        this.writer.flush();
    }

    public final synchronized Http2Stream getStream(int i) {
        return (Http2Stream) this.streams.get(Integer.valueOf(i));
    }

    public final synchronized Http2Stream removeStream$okhttp(int i) {
        Http2Stream http2Stream;
        http2Stream = (Http2Stream) this.streams.remove(Integer.valueOf(i));
        notifyAll();
        return http2Stream;
    }

    public final void shutdown(int i) {
        ErrorCode$EnumUnboxingLocalUtility.m756m("statusCode", i);
        synchronized (this.writer) {
            synchronized (this) {
                if (this.isShutdown) {
                    return;
                }
                this.isShutdown = true;
                this.writer.goAway(Util.EMPTY_BYTE_ARRAY, this.lastGoodStreamId, i);
            }
        }
    }

    public final synchronized void updateConnectionFlowControl$okhttp(long j) {
        long j2 = this.readBytesTotal + j;
        this.readBytesTotal = j2;
        long j3 = j2 - this.readBytesAcknowledged;
        if (j3 >= this.okHttpSettings.getInitialWindowSize() / 2) {
            writeWindowUpdateLater$okhttp(j3, 0);
            this.readBytesAcknowledged += j3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0035, code lost:
    
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r6 - r4), r8.writer.maxFrameSize);
        r6 = r2;
        r8.writeBytesTotal += r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void writeData(int i, boolean z, Buffer buffer, long j) {
        int min;
        long j2;
        if (j == 0) {
            this.writer.data(z, i, buffer, 0);
            return;
        }
        while (j > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            long j3 = this.writeBytesTotal;
                            long j4 = this.writeBytesMaximum;
                            if (j3 < j4) {
                                break;
                            } else {
                                if (!this.streams.containsKey(Integer.valueOf(i))) {
                                    throw new IOException("stream closed");
                                }
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            j -= j2;
            this.writer.data(z && j == 0, i, buffer, min);
        }
    }

    public final void writeSynResetLater$okhttp(int i, int i2) {
        ErrorCode$EnumUnboxingLocalUtility.m756m("errorCode", i2);
        this.writerQueue.schedule(new Http2Connection$pushResetLater$$inlined$execute$default$1(this.connectionName + '[' + i + "] writeSynReset", this, i, i2, 2), 0L);
    }

    public final void writeWindowUpdateLater$okhttp(final long j, final int i) {
        final String str = this.connectionName + '[' + i + "] windowUpdate";
        this.writerQueue.schedule(new Task(str) { // from class: okhttp3.internal.http2.Http2Connection$writeWindowUpdateLater$$inlined$execute$default$1
            @Override // okhttp3.internal.concurrent.Task
            public final long runOnce() {
                Http2Connection http2Connection = this;
                try {
                    http2Connection.writer.windowUpdate(j, i);
                    return -1L;
                } catch (IOException e) {
                    http2Connection.close$okhttp(2, 2, e);
                    return -1L;
                }
            }
        }, 0L);
    }
}
