package androidx.media3.exoplayer.text;

import androidx.media3.common.util.Log;
import androidx.media3.decoder.Decoder;
import androidx.media3.decoder.DecoderException;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.decoder.DecoderOutputBuffer;
import androidx.media3.decoder.SimpleDecoder$1;
import androidx.media3.exoplayer.drm.FrameworkMediaDrm$$ExternalSyntheticLambda0;
import androidx.media3.exoplayer.image.BitmapFactoryImageDecoder$1;
import androidx.media3.exoplayer.image.ImageDecoderException;
import androidx.media3.exoplayer.text.DelegatingSubtitleDecoder;
import androidx.media3.extractor.text.SimpleSubtitleDecoder$1;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleDecoder;
import androidx.media3.extractor.text.SubtitleDecoderException;
import androidx.media3.extractor.text.SubtitleInputBuffer;
import androidx.media3.extractor.text.SubtitleParser;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* loaded from: classes.dex */
public final class DelegatingSubtitleDecoder implements SubtitleDecoder, Decoder {
    public final /* synthetic */ int $r8$classId;
    public int availableInputBufferCount;
    public final DecoderInputBuffer[] availableInputBuffers;
    public int availableOutputBufferCount;
    public final DecoderOutputBuffer[] availableOutputBuffers;
    public final SimpleDecoder$1 decodeThread;
    public DecoderInputBuffer dequeuedInputBuffer;
    public DecoderException exception;
    public boolean flushed;
    public final Object lock;
    public long outputStartTimeUs;
    public final ArrayDeque queuedInputBuffers;
    public final ArrayDeque queuedOutputBuffers;
    public boolean released;
    public final Object subtitleParser;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DelegatingSubtitleDecoder(SubtitleParser subtitleParser) {
        this(new SubtitleInputBuffer[2], new SimpleSubtitleDecoder$1[2]);
        this.$r8$classId = 0;
        int i = this.availableInputBufferCount;
        DecoderInputBuffer[] decoderInputBufferArr = this.availableInputBuffers;
        Log.checkState(i == decoderInputBufferArr.length);
        for (DecoderInputBuffer decoderInputBuffer : decoderInputBufferArr) {
            decoderInputBuffer.ensureSpaceForWrite(1024);
        }
        this.subtitleParser = subtitleParser;
    }

    public final DecoderException createUnexpectedDecodeException(Throwable th) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return new SubtitleDecoderException("Unexpected decode error", th);
            default:
                return new ImageDecoderException("Unexpected decode error", th);
        }
    }

    public final DecoderException decode(DecoderInputBuffer decoderInputBuffer, DecoderOutputBuffer decoderOutputBuffer, boolean z) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                SubtitleInputBuffer subtitleInputBuffer = (SubtitleInputBuffer) decoderInputBuffer;
                SimpleSubtitleDecoder$1 simpleSubtitleDecoder$1 = (SimpleSubtitleDecoder$1) decoderOutputBuffer;
                try {
                    ByteBuffer byteBuffer = subtitleInputBuffer.data;
                    byteBuffer.getClass();
                    byte[] array = byteBuffer.array();
                    int limit = byteBuffer.limit();
                    SubtitleParser subtitleParser = (SubtitleParser) this.subtitleParser;
                    if (z) {
                        subtitleParser.reset();
                    }
                    Subtitle parseToLegacySubtitle = subtitleParser.parseToLegacySubtitle(array, 0, limit);
                    long j = subtitleInputBuffer.timeUs;
                    long j2 = subtitleInputBuffer.subsampleOffsetUs;
                    simpleSubtitleDecoder$1.timeUs = j;
                    simpleSubtitleDecoder$1.subtitle = parseToLegacySubtitle;
                    if (j2 != Long.MAX_VALUE) {
                        j = j2;
                    }
                    simpleSubtitleDecoder$1.subsampleOffsetUs = j;
                    simpleSubtitleDecoder$1.shouldBeSkipped = false;
                    return null;
                } catch (SubtitleDecoderException e) {
                    return e;
                }
            default:
                BitmapFactoryImageDecoder$1 bitmapFactoryImageDecoder$1 = (BitmapFactoryImageDecoder$1) decoderOutputBuffer;
                try {
                    ByteBuffer byteBuffer2 = decoderInputBuffer.data;
                    byteBuffer2.getClass();
                    Log.checkState(byteBuffer2.hasArray());
                    Log.checkArgument(byteBuffer2.arrayOffset() == 0);
                    FrameworkMediaDrm$$ExternalSyntheticLambda0 frameworkMediaDrm$$ExternalSyntheticLambda0 = (FrameworkMediaDrm$$ExternalSyntheticLambda0) this.subtitleParser;
                    byte[] array2 = byteBuffer2.array();
                    int remaining = byteBuffer2.remaining();
                    frameworkMediaDrm$$ExternalSyntheticLambda0.getClass();
                    bitmapFactoryImageDecoder$1.bitmap = FrameworkMediaDrm$$ExternalSyntheticLambda0.decode(remaining, array2);
                    bitmapFactoryImageDecoder$1.timeUs = decoderInputBuffer.timeUs;
                    return null;
                } catch (ImageDecoderException e2) {
                    return e2;
                }
        }
    }

    @Override // androidx.media3.decoder.Decoder
    public final Object dequeueInputBuffer() {
        DecoderInputBuffer decoderInputBuffer;
        synchronized (this.lock) {
            try {
                DecoderException decoderException = this.exception;
                if (decoderException != null) {
                    throw decoderException;
                }
                Log.checkState(this.dequeuedInputBuffer == null);
                int i = this.availableInputBufferCount;
                if (i == 0) {
                    decoderInputBuffer = null;
                } else {
                    DecoderInputBuffer[] decoderInputBufferArr = this.availableInputBuffers;
                    int i2 = i - 1;
                    this.availableInputBufferCount = i2;
                    decoderInputBuffer = decoderInputBufferArr[i2];
                }
                this.dequeuedInputBuffer = decoderInputBuffer;
            } catch (Throwable th) {
                throw th;
            }
        }
        return decoderInputBuffer;
    }

    @Override // androidx.media3.decoder.Decoder
    public final void flush() {
        synchronized (this.lock) {
            try {
                this.flushed = true;
                DecoderInputBuffer decoderInputBuffer = this.dequeuedInputBuffer;
                if (decoderInputBuffer != null) {
                    decoderInputBuffer.clear();
                    int i = this.availableInputBufferCount;
                    this.availableInputBufferCount = i + 1;
                    this.availableInputBuffers[i] = decoderInputBuffer;
                    this.dequeuedInputBuffer = null;
                }
                while (!this.queuedInputBuffers.isEmpty()) {
                    DecoderInputBuffer decoderInputBuffer2 = (DecoderInputBuffer) this.queuedInputBuffers.removeFirst();
                    decoderInputBuffer2.clear();
                    int i2 = this.availableInputBufferCount;
                    this.availableInputBufferCount = i2 + 1;
                    this.availableInputBuffers[i2] = decoderInputBuffer2;
                }
                while (!this.queuedOutputBuffers.isEmpty()) {
                    ((DecoderOutputBuffer) this.queuedOutputBuffers.removeFirst()).release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.media3.decoder.Decoder
    public final /* bridge */ /* synthetic */ void queueInputBuffer(SubtitleInputBuffer subtitleInputBuffer) {
        queueInputBuffer((DecoderInputBuffer) subtitleInputBuffer);
    }

    @Override // androidx.media3.decoder.Decoder
    public final void release() {
        synchronized (this.lock) {
            this.released = true;
            this.lock.notify();
        }
        try {
            join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    public final void releaseOutputBuffer(DecoderOutputBuffer decoderOutputBuffer) {
        synchronized (this.lock) {
            decoderOutputBuffer.clear();
            int i = this.availableOutputBufferCount;
            this.availableOutputBufferCount = i + 1;
            this.availableOutputBuffers[i] = decoderOutputBuffer;
            if (!this.queuedInputBuffers.isEmpty() && this.availableOutputBufferCount > 0) {
                this.lock.notify();
            }
        }
    }

    @Override // androidx.media3.decoder.Decoder
    public final void setOutputStartTimeUs(long j) {
        boolean z;
        synchronized (this.lock) {
            try {
                if (this.availableInputBufferCount != this.availableInputBuffers.length && !this.flushed) {
                    z = false;
                    Log.checkState(z);
                    this.outputStartTimeUs = j;
                }
                z = true;
                Log.checkState(z);
                this.outputStartTimeUs = j;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.media3.extractor.text.SubtitleDecoder
    public void setPositionUs(long j) {
    }

    @Override // androidx.media3.decoder.Decoder
    public final DecoderOutputBuffer dequeueOutputBuffer() {
        synchronized (this.lock) {
            try {
                DecoderException decoderException = this.exception;
                if (decoderException != null) {
                    throw decoderException;
                }
                if (this.queuedOutputBuffers.isEmpty()) {
                    return null;
                }
                return (DecoderOutputBuffer) this.queuedOutputBuffers.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void queueInputBuffer(DecoderInputBuffer decoderInputBuffer) {
        synchronized (this.lock) {
            try {
                DecoderException decoderException = this.exception;
                if (decoderException != null) {
                    throw decoderException;
                }
                Log.checkArgument(decoderInputBuffer == this.dequeuedInputBuffer);
                this.queuedInputBuffers.addLast(decoderInputBuffer);
                if (!this.queuedInputBuffers.isEmpty() && this.availableOutputBufferCount > 0) {
                    this.lock.notify();
                }
                this.dequeuedInputBuffer = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [androidx.media3.decoder.SimpleDecoder$1, java.lang.Thread] */
    public DelegatingSubtitleDecoder(DecoderInputBuffer[] decoderInputBufferArr, DecoderOutputBuffer[] decoderOutputBufferArr) {
        DecoderOutputBuffer simpleSubtitleDecoder$1;
        DecoderInputBuffer subtitleInputBuffer;
        this.lock = new Object();
        this.outputStartTimeUs = -9223372036854775807L;
        this.queuedInputBuffers = new ArrayDeque();
        this.queuedOutputBuffers = new ArrayDeque();
        this.availableInputBuffers = decoderInputBufferArr;
        this.availableInputBufferCount = decoderInputBufferArr.length;
        for (int i = 0; i < this.availableInputBufferCount; i++) {
            DecoderInputBuffer[] decoderInputBufferArr2 = this.availableInputBuffers;
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    subtitleInputBuffer = new SubtitleInputBuffer(1);
                    break;
                default:
                    subtitleInputBuffer = new DecoderInputBuffer(1);
                    break;
            }
            decoderInputBufferArr2[i] = subtitleInputBuffer;
        }
        this.availableOutputBuffers = decoderOutputBufferArr;
        this.availableOutputBufferCount = decoderOutputBufferArr.length;
        for (int i2 = 0; i2 < this.availableOutputBufferCount; i2++) {
            DecoderOutputBuffer[] decoderOutputBufferArr2 = this.availableOutputBuffers;
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    simpleSubtitleDecoder$1 = new SimpleSubtitleDecoder$1(this);
                    break;
                default:
                    simpleSubtitleDecoder$1 = new BitmapFactoryImageDecoder$1(this);
                    break;
            }
            decoderOutputBufferArr2[i2] = simpleSubtitleDecoder$1;
        }
        ?? r5 = new Thread() { // from class: androidx.media3.decoder.SimpleDecoder$1
            {
                super("ExoPlayer:SimpleDecoder");
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public final void run() {
                do {
                    try {
                    } catch (InterruptedException e) {
                        throw new IllegalStateException(e);
                    }
                } while (DelegatingSubtitleDecoder.this.decode());
            }
        };
        this.decodeThread = r5;
        r5.start();
    }

    public final boolean decode() {
        boolean z;
        DecoderException createUnexpectedDecodeException;
        synchronized (this.lock) {
            while (!this.released) {
                try {
                    if (!this.queuedInputBuffers.isEmpty() && this.availableOutputBufferCount > 0) {
                        break;
                    }
                    this.lock.wait();
                } finally {
                }
            }
            if (this.released) {
                return false;
            }
            DecoderInputBuffer decoderInputBuffer = (DecoderInputBuffer) this.queuedInputBuffers.removeFirst();
            DecoderOutputBuffer[] decoderOutputBufferArr = this.availableOutputBuffers;
            int i = this.availableOutputBufferCount - 1;
            this.availableOutputBufferCount = i;
            DecoderOutputBuffer decoderOutputBuffer = decoderOutputBufferArr[i];
            boolean z2 = this.flushed;
            this.flushed = false;
            if (decoderInputBuffer.getFlag(4)) {
                decoderOutputBuffer.addFlag(4);
            } else {
                decoderOutputBuffer.timeUs = decoderInputBuffer.timeUs;
                if (decoderInputBuffer.getFlag(134217728)) {
                    decoderOutputBuffer.addFlag(134217728);
                }
                long j = decoderInputBuffer.timeUs;
                synchronized (this.lock) {
                    long j2 = this.outputStartTimeUs;
                    if (j2 != -9223372036854775807L && j < j2) {
                        z = false;
                    }
                    z = true;
                }
                if (!z) {
                    decoderOutputBuffer.shouldBeSkipped = true;
                }
                try {
                    createUnexpectedDecodeException = decode(decoderInputBuffer, decoderOutputBuffer, z2);
                } catch (OutOfMemoryError e) {
                    createUnexpectedDecodeException = createUnexpectedDecodeException(e);
                } catch (RuntimeException e2) {
                    createUnexpectedDecodeException = createUnexpectedDecodeException(e2);
                }
                if (createUnexpectedDecodeException != null) {
                    synchronized (this.lock) {
                        this.exception = createUnexpectedDecodeException;
                    }
                    return false;
                }
            }
            synchronized (this.lock) {
                try {
                    if (this.flushed) {
                        decoderOutputBuffer.release();
                    } else if (decoderOutputBuffer.shouldBeSkipped) {
                        decoderOutputBuffer.release();
                    } else {
                        this.queuedOutputBuffers.addLast(decoderOutputBuffer);
                    }
                    decoderInputBuffer.clear();
                    int i2 = this.availableInputBufferCount;
                    this.availableInputBufferCount = i2 + 1;
                    this.availableInputBuffers[i2] = decoderInputBuffer;
                } finally {
                }
            }
            return true;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DelegatingSubtitleDecoder(FrameworkMediaDrm$$ExternalSyntheticLambda0 frameworkMediaDrm$$ExternalSyntheticLambda0) {
        this(new DecoderInputBuffer[1], new BitmapFactoryImageDecoder$1[1]);
        this.$r8$classId = 1;
        this.subtitleParser = frameworkMediaDrm$$ExternalSyntheticLambda0;
    }
}
