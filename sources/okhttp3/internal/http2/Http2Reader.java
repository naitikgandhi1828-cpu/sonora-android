package okhttp3.internal.http2;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.OffsetKt;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.http2.Hpack;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Http2Stream;
import okio.Buffer;
import okio.ByteString;
import okio.RealBufferedSource;
import okio.Source;
import okio.Timeout;

/* loaded from: classes.dex */
public final class Http2Reader implements Closeable {
    public static final Logger logger;
    public final ContinuationSource continuation;
    public final Hpack.Reader hpackReader;
    public final RealBufferedSource source;

    public abstract class Companion {
        public static int lengthWithoutPadding(int i, int i2, int i3) {
            if ((i2 & 8) != 0) {
                i--;
            }
            if (i3 <= i) {
                return i - i3;
            }
            throw new IOException(Scale$$ExternalSyntheticOutline0.m(i3, i, "PROTOCOL_ERROR padding ", " > remaining length "));
        }
    }

    public final class ContinuationSource implements Source {
        public int flags;
        public int left;
        public int length;
        public int padding;
        public final RealBufferedSource source;
        public int streamId;

        public ContinuationSource(RealBufferedSource source) {
            Intrinsics.checkNotNullParameter(source, "source");
            this.source = source;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }

        @Override // okio.Source
        public final long read(Buffer sink, long j) {
            int i;
            int readInt;
            Intrinsics.checkNotNullParameter(sink, "sink");
            do {
                int i2 = this.left;
                RealBufferedSource realBufferedSource = this.source;
                if (i2 != 0) {
                    long read = realBufferedSource.read(sink, Math.min(j, i2));
                    if (read == -1) {
                        return -1L;
                    }
                    this.left -= (int) read;
                    return read;
                }
                realBufferedSource.skip(this.padding);
                this.padding = 0;
                if ((this.flags & 4) != 0) {
                    return -1L;
                }
                i = this.streamId;
                int readMedium = Util.readMedium(realBufferedSource);
                this.left = readMedium;
                this.length = readMedium;
                int readByte = realBufferedSource.readByte() & 255;
                this.flags = realBufferedSource.readByte() & 255;
                Logger logger = Http2Reader.logger;
                if (logger.isLoggable(Level.FINE)) {
                    ByteString byteString = Http2.CONNECTION_PREFACE;
                    logger.fine(Http2.frameLog(true, this.streamId, this.length, readByte, this.flags));
                }
                readInt = realBufferedSource.readInt() & Integer.MAX_VALUE;
                this.streamId = readInt;
                if (readByte != 9) {
                    throw new IOException(ErrorCode$EnumUnboxingLocalUtility.m(" != TYPE_CONTINUATION", readByte));
                }
            } while (readInt == i);
            throw new IOException("TYPE_CONTINUATION streamId changed");
        }

        @Override // okio.Source
        public final Timeout timeout() {
            return this.source.source.timeout();
        }
    }

    static {
        Logger logger2 = Logger.getLogger(Http2.class.getName());
        Intrinsics.checkNotNullExpressionValue(logger2, "getLogger(Http2::class.java.name)");
        logger = logger2;
    }

    public Http2Reader(RealBufferedSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.source = source;
        ContinuationSource continuationSource = new ContinuationSource(source);
        this.continuation = continuationSource;
        this.hpackReader = new Hpack.Reader(continuationSource);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.source.close();
    }

    /* JADX WARN: Code restructure failed: missing block: B:146:0x0255, code lost:
    
        throw new java.io.IOException(androidx.compose.animation.Scale$$ExternalSyntheticOutline0.m("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: ", r10));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean nextFrame(boolean z, Http2Connection.ReaderRunnable handler) {
        int i;
        int i2;
        Object[] array;
        Intrinsics.checkNotNullParameter(handler, "handler");
        try {
            this.source.require(9L);
            int readMedium = Util.readMedium(this.source);
            if (readMedium > 16384) {
                throw new IOException(Scale$$ExternalSyntheticOutline0.m("FRAME_SIZE_ERROR: ", readMedium));
            }
            int readByte = this.source.readByte() & 255;
            byte readByte2 = this.source.readByte();
            int i3 = readByte2 & 255;
            int readInt = this.source.readInt();
            int i4 = readInt & Integer.MAX_VALUE;
            Logger logger2 = logger;
            if (logger2.isLoggable(Level.FINE)) {
                logger2.fine(Http2.frameLog(true, i4, readMedium, readByte, i3));
            }
            if (z && readByte != 4) {
                StringBuilder sb = new StringBuilder("Expected a SETTINGS frame but was ");
                String[] strArr = Http2.FRAME_NAMES;
                sb.append(readByte < strArr.length ? strArr[readByte] : Util.format("0x%02x", Integer.valueOf(readByte)));
                throw new IOException(sb.toString());
            }
            switch (readByte) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    readData(handler, readMedium, i3, i4);
                    return true;
                case 1:
                    readHeaders(handler, readMedium, i3, i4);
                    return true;
                case 2:
                    if (readMedium != 5) {
                        throw new IOException(Scale$$ExternalSyntheticOutline0.m(readMedium, "TYPE_PRIORITY length: ", " != 5"));
                    }
                    if (i4 == 0) {
                        throw new IOException("TYPE_PRIORITY streamId == 0");
                    }
                    RealBufferedSource realBufferedSource = this.source;
                    realBufferedSource.readInt();
                    realBufferedSource.readByte();
                    return true;
                case 3:
                    if (readMedium != 4) {
                        throw new IOException(Scale$$ExternalSyntheticOutline0.m(readMedium, "TYPE_RST_STREAM length: ", " != 4"));
                    }
                    if (i4 == 0) {
                        throw new IOException("TYPE_RST_STREAM streamId == 0");
                    }
                    int readInt2 = this.source.readInt();
                    int[] values = Transition$$ExternalSyntheticOutline0.values(14);
                    int length = values.length;
                    int i5 = 0;
                    while (true) {
                        if (i5 < length) {
                            i = values[i5];
                            if (Transition$$ExternalSyntheticOutline0.ordinal(i) != readInt2) {
                                i5++;
                            }
                        } else {
                            i = 0;
                        }
                    }
                    if (i == 0) {
                        throw new IOException(Scale$$ExternalSyntheticOutline0.m("TYPE_RST_STREAM unexpected error code: ", readInt2));
                    }
                    Http2Connection http2Connection = (Http2Connection) handler.this$0;
                    http2Connection.getClass();
                    if (i4 != 0 && (readInt & 1) == 0) {
                        http2Connection.pushQueue.schedule(new Http2Connection$pushResetLater$$inlined$execute$default$1(http2Connection.connectionName + '[' + i4 + "] onReset", http2Connection, i4, i, 0), 0L);
                    } else {
                        Http2Stream removeStream$okhttp = http2Connection.removeStream$okhttp(i4);
                        if (removeStream$okhttp != null) {
                            removeStream$okhttp.receiveRstStream(i);
                        }
                    }
                    return true;
                case 4:
                    if (i4 != 0) {
                        throw new IOException("TYPE_SETTINGS streamId != 0");
                    }
                    if ((readByte2 & 1) == 0) {
                        if (readMedium % 6 != 0) {
                            throw new IOException(Scale$$ExternalSyntheticOutline0.m("TYPE_SETTINGS length % 6 != 0: ", readMedium));
                        }
                        Settings settings = new Settings();
                        IntProgression step = Collections.step(Collections.until(0, readMedium), 6);
                        int i6 = step.first;
                        int i7 = step.last;
                        int i8 = step.step;
                        if ((i8 > 0 && i6 <= i7) || (i8 < 0 && i7 <= i6)) {
                            while (true) {
                                RealBufferedSource realBufferedSource2 = this.source;
                                short readShort = realBufferedSource2.readShort();
                                byte[] bArr = Util.EMPTY_BYTE_ARRAY;
                                int i9 = readShort & 65535;
                                int readInt3 = realBufferedSource2.readInt();
                                if (i9 != 2) {
                                    if (i9 == 3) {
                                        i9 = 4;
                                    } else if (i9 == 4) {
                                        if (readInt3 < 0) {
                                            throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                        }
                                        i9 = 7;
                                    } else if (i9 == 5 && (readInt3 < 16384 || readInt3 > 16777215)) {
                                    }
                                } else if (readInt3 != 0 && readInt3 != 1) {
                                    throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                                }
                                settings.set(i9, readInt3);
                                if (i6 != i7) {
                                    i6 += i8;
                                }
                            }
                        }
                        Http2Connection http2Connection2 = (Http2Connection) handler.this$0;
                        http2Connection2.writerQueue.schedule(new Http2Connection$ReaderRunnable$settings$$inlined$execute$default$1(Scale$$ExternalSyntheticOutline0.m(new StringBuilder(), http2Connection2.connectionName, " applyAndAckSettings"), handler, settings, 0), 0L);
                    } else if (readMedium != 0) {
                        throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
                    }
                    return true;
                case OffsetKt.Right /* 5 */:
                    readPushPromise(handler, readMedium, i3, i4);
                    return true;
                case OffsetKt.End /* 6 */:
                    if (readMedium != 8) {
                        throw new IOException(Scale$$ExternalSyntheticOutline0.m("TYPE_PING length != 8: ", readMedium));
                    }
                    if (i4 != 0) {
                        throw new IOException("TYPE_PING streamId != 0");
                    }
                    int readInt4 = this.source.readInt();
                    int readInt5 = this.source.readInt();
                    if ((readByte2 & 1) != 0) {
                        Http2Connection http2Connection3 = (Http2Connection) handler.this$0;
                        synchronized (http2Connection3) {
                            try {
                                if (readInt4 == 1) {
                                    http2Connection3.intervalPongsReceived++;
                                } else if (readInt4 == 2) {
                                    http2Connection3.degradedPongsReceived++;
                                } else if (readInt4 == 3) {
                                    http2Connection3.notifyAll();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } else {
                        ((Http2Connection) handler.this$0).writerQueue.schedule(new Http2Connection$pushResetLater$$inlined$execute$default$1(Scale$$ExternalSyntheticOutline0.m(new StringBuilder(), ((Http2Connection) handler.this$0).connectionName, " ping"), (Http2Connection) handler.this$0, readInt4, readInt5, 1), 0L);
                    }
                    return true;
                case 7:
                    if (readMedium < 8) {
                        throw new IOException(Scale$$ExternalSyntheticOutline0.m("TYPE_GOAWAY length < 8: ", readMedium));
                    }
                    if (i4 != 0) {
                        throw new IOException("TYPE_GOAWAY streamId != 0");
                    }
                    int readInt6 = this.source.readInt();
                    int readInt7 = this.source.readInt();
                    int i10 = readMedium - 8;
                    int[] values2 = Transition$$ExternalSyntheticOutline0.values(14);
                    int length2 = values2.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 < length2) {
                            i2 = values2[i11];
                            if (Transition$$ExternalSyntheticOutline0.ordinal(i2) != readInt7) {
                                i11++;
                            }
                        } else {
                            i2 = 0;
                        }
                    }
                    if (i2 == 0) {
                        throw new IOException(Scale$$ExternalSyntheticOutline0.m("TYPE_GOAWAY unexpected error code: ", readInt7));
                    }
                    ByteString debugData = ByteString.EMPTY;
                    if (i10 > 0) {
                        debugData = this.source.readByteString(i10);
                    }
                    Intrinsics.checkNotNullParameter(debugData, "debugData");
                    debugData.getSize$okio();
                    Http2Connection http2Connection4 = (Http2Connection) handler.this$0;
                    synchronized (http2Connection4) {
                        array = http2Connection4.streams.values().toArray(new Http2Stream[0]);
                        http2Connection4.isShutdown = true;
                    }
                    for (Http2Stream http2Stream : (Http2Stream[]) array) {
                        if (http2Stream.id > readInt6 && http2Stream.isLocallyInitiated()) {
                            http2Stream.receiveRstStream(8);
                            ((Http2Connection) handler.this$0).removeStream$okhttp(http2Stream.id);
                        }
                    }
                    return true;
                case 8:
                    if (readMedium != 4) {
                        throw new IOException(Scale$$ExternalSyntheticOutline0.m("TYPE_WINDOW_UPDATE length !=4: ", readMedium));
                    }
                    long readInt8 = this.source.readInt() & 2147483647L;
                    if (readInt8 == 0) {
                        throw new IOException("windowSizeIncrement was 0");
                    }
                    if (i4 == 0) {
                        Http2Connection http2Connection5 = (Http2Connection) handler.this$0;
                        synchronized (http2Connection5) {
                            http2Connection5.writeBytesMaximum += readInt8;
                            http2Connection5.notifyAll();
                        }
                    } else {
                        Http2Stream stream = ((Http2Connection) handler.this$0).getStream(i4);
                        if (stream != null) {
                            synchronized (stream) {
                                stream.writeBytesMaximum += readInt8;
                                if (readInt8 > 0) {
                                    stream.notifyAll();
                                }
                            }
                        }
                    }
                    return true;
                default:
                    this.source.skip(readMedium);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    public final void readData(Http2Connection.ReaderRunnable readerRunnable, int i, int i2, final int i3) {
        int i4;
        int i5;
        Http2Stream http2Stream;
        long j;
        if (i3 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        final boolean z = (i2 & 1) != 0;
        if ((i2 & 32) != 0) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        if ((i2 & 8) != 0) {
            byte readByte = this.source.readByte();
            byte[] bArr = Util.EMPTY_BYTE_ARRAY;
            i5 = readByte & 255;
            i4 = i;
        } else {
            i4 = i;
            i5 = 0;
        }
        final int lengthWithoutPadding = Companion.lengthWithoutPadding(i4, i2, i5);
        RealBufferedSource source = this.source;
        readerRunnable.getClass();
        Intrinsics.checkNotNullParameter(source, "source");
        ((Http2Connection) readerRunnable.this$0).getClass();
        long j2 = 0;
        if (i3 != 0 && (i3 & 1) == 0) {
            final Http2Connection http2Connection = (Http2Connection) readerRunnable.this$0;
            http2Connection.getClass();
            final Buffer buffer = new Buffer();
            long j3 = lengthWithoutPadding;
            source.require(j3);
            source.read(buffer, j3);
            final String str = http2Connection.connectionName + '[' + i3 + "] onData";
            http2Connection.pushQueue.schedule(new Task(str, http2Connection, i3, buffer, lengthWithoutPadding, z) { // from class: okhttp3.internal.http2.Http2Connection$pushDataLater$$inlined$execute$default$1
                public final /* synthetic */ Buffer $buffer$inlined;
                public final /* synthetic */ int $byteCount$inlined;
                public final /* synthetic */ int $streamId$inlined;
                public final /* synthetic */ Http2Connection this$0;

                @Override // okhttp3.internal.concurrent.Task
                public final long runOnce() {
                    try {
                        PushObserver$Companion$PushObserverCancel pushObserver$Companion$PushObserverCancel = this.this$0.pushObserver;
                        Buffer buffer2 = this.$buffer$inlined;
                        int i6 = this.$byteCount$inlined;
                        pushObserver$Companion$PushObserverCancel.getClass();
                        buffer2.skip(i6);
                        this.this$0.writer.rstStream(this.$streamId$inlined, 9);
                        synchronized (this.this$0) {
                            this.this$0.currentPushRequests.remove(Integer.valueOf(this.$streamId$inlined));
                        }
                        return -1L;
                    } catch (IOException unused) {
                        return -1L;
                    }
                }
            }, 0L);
        } else {
            Http2Stream stream = ((Http2Connection) readerRunnable.this$0).getStream(i3);
            if (stream == null) {
                ((Http2Connection) readerRunnable.this$0).writeSynResetLater$okhttp(i3, 2);
                long j4 = lengthWithoutPadding;
                ((Http2Connection) readerRunnable.this$0).updateConnectionFlowControl$okhttp(j4);
                source.skip(j4);
            } else {
                byte[] bArr2 = Util.EMPTY_BYTE_ARRAY;
                Http2Stream.FramingSource framingSource = stream.source;
                long j5 = lengthWithoutPadding;
                framingSource.getClass();
                long j6 = j5;
                while (true) {
                    if (j6 <= j2) {
                        byte[] bArr3 = Util.EMPTY_BYTE_ARRAY;
                        Http2Stream.this.connection.updateConnectionFlowControl$okhttp(j5);
                        break;
                    }
                    Http2Stream http2Stream2 = Http2Stream.this;
                    synchronized (http2Stream2) {
                        try {
                            boolean z2 = framingSource.finished;
                            http2Stream = http2Stream2;
                            try {
                                boolean z3 = framingSource.readBuffer.size + j6 > framingSource.maxByteCount;
                                if (z3) {
                                    source.skip(j6);
                                    Http2Stream.this.closeLater(4);
                                    break;
                                }
                                if (z2) {
                                    source.skip(j6);
                                    break;
                                }
                                long read = source.read(framingSource.receiveBuffer, j6);
                                if (read == -1) {
                                    throw new EOFException();
                                }
                                j6 -= read;
                                Http2Stream http2Stream3 = Http2Stream.this;
                                synchronized (http2Stream3) {
                                    try {
                                        if (framingSource.closed) {
                                            framingSource.receiveBuffer.clear();
                                            j = 0;
                                        } else {
                                            Buffer buffer2 = framingSource.readBuffer;
                                            j = 0;
                                            boolean z4 = buffer2.size == 0;
                                            buffer2.writeAll(framingSource.receiveBuffer);
                                            if (z4) {
                                                http2Stream3.notifyAll();
                                            }
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                j2 = j;
                            } catch (Throwable th2) {
                                th = th2;
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            http2Stream = http2Stream2;
                        }
                    }
                }
                if (z) {
                    stream.receiveHeaders(Util.EMPTY_HEADERS, true);
                }
            }
        }
        this.source.skip(i5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ed, code lost:
    
        throw new java.io.IOException("Invalid dynamic table size update " + r6.maxDynamicTableByteCount);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List readHeaderBlock(int i, int i2, int i3, int i4) {
        int readInt;
        ContinuationSource continuationSource = this.continuation;
        continuationSource.left = i;
        continuationSource.length = i;
        continuationSource.padding = i2;
        continuationSource.flags = i3;
        continuationSource.streamId = i4;
        while (true) {
            Hpack.Reader reader = this.hpackReader;
            RealBufferedSource realBufferedSource = (RealBufferedSource) reader.source;
            boolean exhausted = realBufferedSource.exhausted();
            ArrayList arrayList = (ArrayList) reader.headerList;
            if (exhausted) {
                List list = CollectionsKt.toList(arrayList);
                arrayList.clear();
                return list;
            }
            byte readByte = realBufferedSource.readByte();
            byte[] bArr = Util.EMPTY_BYTE_ARRAY;
            int i5 = readByte & 255;
            if (i5 == 128) {
                throw new IOException("index == 0");
            }
            if ((readByte & 128) == 128) {
                readInt = reader.readInt(i5, 127);
                int i6 = readInt - 1;
                if (i6 >= 0) {
                    Header[] headerArr = Hpack.STATIC_HEADER_TABLE;
                    if (i6 <= headerArr.length - 1) {
                        arrayList.add(headerArr[i6]);
                    }
                }
                int length = reader.nextHeaderIndex + 1 + (i6 - Hpack.STATIC_HEADER_TABLE.length);
                if (length < 0) {
                    break;
                }
                Header[] headerArr2 = (Header[]) reader.dynamicTable;
                if (length >= headerArr2.length) {
                    break;
                }
                Header header = headerArr2[length];
                Intrinsics.checkNotNull(header);
                arrayList.add(header);
            } else if (i5 == 64) {
                Header[] headerArr3 = Hpack.STATIC_HEADER_TABLE;
                ByteString readByteString = reader.readByteString();
                Hpack.checkLowercase(readByteString);
                reader.insertIntoDynamicTable(new Header(readByteString, reader.readByteString()));
            } else if ((readByte & 64) == 64) {
                reader.insertIntoDynamicTable(new Header(reader.getName(reader.readInt(i5, 63) - 1), reader.readByteString()));
            } else if ((readByte & 32) == 32) {
                int readInt2 = reader.readInt(i5, 31);
                reader.maxDynamicTableByteCount = readInt2;
                if (readInt2 < 0 || readInt2 > 4096) {
                    break;
                }
                int i7 = reader.dynamicTableByteCount;
                if (readInt2 < i7) {
                    if (readInt2 == 0) {
                        ArraysKt.fill(r7, 0, ((Header[]) reader.dynamicTable).length);
                        reader.nextHeaderIndex = ((Header[]) reader.dynamicTable).length - 1;
                        reader.headerCount = 0;
                        reader.dynamicTableByteCount = 0;
                    } else {
                        reader.evictToRecoverBytes(i7 - readInt2);
                    }
                }
            } else if (i5 == 16 || i5 == 0) {
                Header[] headerArr4 = Hpack.STATIC_HEADER_TABLE;
                ByteString readByteString2 = reader.readByteString();
                Hpack.checkLowercase(readByteString2);
                arrayList.add(new Header(readByteString2, reader.readByteString()));
            } else {
                arrayList.add(new Header(reader.getName(reader.readInt(i5, 15) - 1), reader.readByteString()));
            }
        }
        throw new IOException(Scale$$ExternalSyntheticOutline0.m("Header index too large ", readInt));
    }

    public final void readHeaders(Http2Connection.ReaderRunnable readerRunnable, int i, int i2, int i3) {
        int i4;
        int i5 = 2;
        if (i3 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        boolean z = (i2 & 1) != 0;
        if ((i2 & 8) != 0) {
            byte readByte = this.source.readByte();
            byte[] bArr = Util.EMPTY_BYTE_ARRAY;
            i4 = readByte & 255;
        } else {
            i4 = 0;
        }
        if ((i2 & 32) != 0) {
            RealBufferedSource realBufferedSource = this.source;
            realBufferedSource.readInt();
            realBufferedSource.readByte();
            byte[] bArr2 = Util.EMPTY_BYTE_ARRAY;
            readerRunnable.getClass();
            i -= 5;
        }
        List readHeaderBlock = readHeaderBlock(Companion.lengthWithoutPadding(i, i2, i4), i4, i2, i3);
        readerRunnable.getClass();
        ((Http2Connection) readerRunnable.this$0).getClass();
        if (i3 != 0 && (i3 & 1) == 0) {
            Http2Connection http2Connection = (Http2Connection) readerRunnable.this$0;
            http2Connection.getClass();
            http2Connection.pushQueue.schedule(new Http2Connection$pushHeadersLater$$inlined$execute$default$1(http2Connection.connectionName + '[' + i3 + "] onHeaders", http2Connection, i3, readHeaderBlock, z), 0L);
            return;
        }
        Http2Connection http2Connection2 = (Http2Connection) readerRunnable.this$0;
        synchronized (http2Connection2) {
            Http2Stream stream = http2Connection2.getStream(i3);
            if (stream != null) {
                stream.receiveHeaders(Util.toHeaders(readHeaderBlock), z);
                return;
            }
            if (http2Connection2.isShutdown) {
                return;
            }
            if (i3 <= http2Connection2.lastGoodStreamId) {
                return;
            }
            if (i3 % 2 == http2Connection2.nextStreamId % 2) {
                return;
            }
            Http2Stream http2Stream = new Http2Stream(i3, http2Connection2, false, z, Util.toHeaders(readHeaderBlock));
            http2Connection2.lastGoodStreamId = i3;
            http2Connection2.streams.put(Integer.valueOf(i3), http2Stream);
            http2Connection2.taskRunner.newQueue().schedule(new Http2Connection$ReaderRunnable$settings$$inlined$execute$default$1(http2Connection2.connectionName + '[' + i3 + "] onStream", http2Connection2, http2Stream, i5), 0L);
        }
    }

    public final void readPushPromise(Http2Connection.ReaderRunnable readerRunnable, int i, int i2, int i3) {
        int i4;
        if (i3 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        if ((i2 & 8) != 0) {
            byte readByte = this.source.readByte();
            byte[] bArr = Util.EMPTY_BYTE_ARRAY;
            i4 = readByte & 255;
        } else {
            i4 = 0;
        }
        int readInt = this.source.readInt() & Integer.MAX_VALUE;
        List readHeaderBlock = readHeaderBlock(Companion.lengthWithoutPadding(i - 4, i2, i4), i4, i2, i3);
        readerRunnable.getClass();
        Http2Connection http2Connection = (Http2Connection) readerRunnable.this$0;
        http2Connection.getClass();
        synchronized (http2Connection) {
            if (http2Connection.currentPushRequests.contains(Integer.valueOf(readInt))) {
                http2Connection.writeSynResetLater$okhttp(readInt, 2);
                return;
            }
            http2Connection.currentPushRequests.add(Integer.valueOf(readInt));
            http2Connection.pushQueue.schedule(new Http2Connection$pushHeadersLater$$inlined$execute$default$1(http2Connection.connectionName + '[' + readInt + "] onRequest", http2Connection, readInt, readHeaderBlock), 0L);
        }
    }
}
