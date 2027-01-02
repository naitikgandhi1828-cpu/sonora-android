package androidx.media3.exoplayer.image;

import android.graphics.Bitmap;
import android.os.Trace;
import androidx.lifecycle.ViewModelProvider;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.common.Format;
import androidx.media3.common.util.Log;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.BaseRenderer;
import androidx.media3.exoplayer.drm.FrameworkMediaDrm$$ExternalSyntheticLambda0;
import androidx.media3.exoplayer.source.MediaSource$MediaPeriodId;
import androidx.media3.exoplayer.text.DelegatingSubtitleDecoder;
import com.google.android.gms.internal.auth.zzdt;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* loaded from: classes.dex */
public final class ImageRenderer extends BaseRenderer {
    public int currentTileIndex;
    public DelegatingSubtitleDecoder decoder;
    public final ViewModelProvider decoderFactory;
    public int decoderReinitializationState;
    public int firstFrameState;
    public final DecoderInputBuffer flagsOnlyBuffer;
    public ImageOutput$1 imageOutput;
    public DecoderInputBuffer inputBuffer;
    public Format inputFormat;
    public boolean inputStreamEnded;
    public long largestQueuedPresentationTimeUs;
    public long lastProcessedOutputBufferTimeUs;
    public zzdt nextTileInfo;
    public Bitmap outputBitmap;
    public boolean outputStreamEnded;
    public OutputStreamInfo outputStreamInfo;
    public final ArrayDeque pendingOutputStreamChanges;
    public boolean readyToOutputTiles;
    public zzdt tileInfo;

    public final class OutputStreamInfo {
        public static final OutputStreamInfo UNSET = new OutputStreamInfo(-9223372036854775807L, -9223372036854775807L);
        public final long previousStreamLastBufferTimeUs;
        public final long streamOffsetUs;

        public OutputStreamInfo(long j, long j2) {
            this.previousStreamLastBufferTimeUs = j;
            this.streamOffsetUs = j2;
        }
    }

    public ImageRenderer(ViewModelProvider viewModelProvider) {
        super(4);
        this.decoderFactory = viewModelProvider;
        this.imageOutput = ImageOutput$1.NO_OP;
        this.flagsOnlyBuffer = new DecoderInputBuffer(0);
        this.outputStreamInfo = OutputStreamInfo.UNSET;
        this.pendingOutputStreamChanges = new ArrayDeque();
        this.largestQueuedPresentationTimeUs = -9223372036854775807L;
        this.lastProcessedOutputBufferTimeUs = -9223372036854775807L;
        this.decoderReinitializationState = 0;
        this.firstFrameState = 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x0141, code lost:
    
        if (r14.zza == ((r0.tileCountVertical * r1.tileCountHorizontal) - 1)) goto L78;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drainOutput(long j) {
        boolean z;
        Bitmap bitmap;
        Bitmap bitmap2 = this.outputBitmap;
        if (bitmap2 != null && this.tileInfo == null) {
            return false;
        }
        if (this.firstFrameState == 0 && this.state != 2) {
            return false;
        }
        ArrayDeque arrayDeque = this.pendingOutputStreamChanges;
        if (bitmap2 == null) {
            Log.checkStateNotNull(this.decoder);
            BitmapFactoryImageDecoder$1 bitmapFactoryImageDecoder$1 = (BitmapFactoryImageDecoder$1) this.decoder.dequeueOutputBuffer();
            if (bitmapFactoryImageDecoder$1 == null) {
                return false;
            }
            if (bitmapFactoryImageDecoder$1.getFlag(4)) {
                if (this.decoderReinitializationState == 3) {
                    releaseDecoderResources();
                    Log.checkStateNotNull(this.inputFormat);
                    initDecoder();
                } else {
                    bitmapFactoryImageDecoder$1.release();
                    if (arrayDeque.isEmpty()) {
                        this.outputStreamEnded = true;
                    }
                }
                return false;
            }
            Log.checkStateNotNull(bitmapFactoryImageDecoder$1.bitmap, "Non-EOS buffer came back from the decoder without bitmap.");
            this.outputBitmap = bitmapFactoryImageDecoder$1.bitmap;
            bitmapFactoryImageDecoder$1.release();
        }
        if (!this.readyToOutputTiles || this.outputBitmap == null || this.tileInfo == null) {
            return false;
        }
        Log.checkStateNotNull(this.inputFormat);
        Format format = this.inputFormat;
        int i = format.tileCountHorizontal;
        int i2 = format.tileCountVertical;
        boolean z2 = ((i == 1 && i2 == 1) || i == -1 || i2 == -1) ? false : true;
        zzdt zzdtVar = this.tileInfo;
        if (((Bitmap) zzdtVar.zzc) == null) {
            if (z2) {
                Log.checkStateNotNull(this.outputBitmap);
                int width = this.outputBitmap.getWidth();
                Format format2 = this.inputFormat;
                Log.checkStateNotNull(format2);
                int i3 = width / format2.tileCountHorizontal;
                int height = this.outputBitmap.getHeight();
                Format format3 = this.inputFormat;
                Log.checkStateNotNull(format3);
                int i4 = height / format3.tileCountVertical;
                int i5 = this.inputFormat.tileCountHorizontal;
                int i6 = zzdtVar.zza;
                bitmap = Bitmap.createBitmap(this.outputBitmap, (i6 % i5) * i3, (i6 / i5) * i4, i3, i4);
            } else {
                bitmap = this.outputBitmap;
                Log.checkStateNotNull(bitmap);
            }
            zzdtVar.zzc = bitmap;
        }
        Log.checkStateNotNull((Bitmap) this.tileInfo.zzc);
        long j2 = this.tileInfo.zzb - j;
        boolean z3 = this.state == 2;
        int i7 = this.firstFrameState;
        if (i7 != 0) {
            if (i7 == 1) {
                z3 = true;
            } else {
                if (i7 != 3) {
                    throw new IllegalStateException();
                }
                z3 = false;
            }
        }
        if (z3 || j2 < 30000) {
            ImageOutput$1 imageOutput$1 = this.imageOutput;
            long j3 = this.outputStreamInfo.streamOffsetUs;
            imageOutput$1.getClass();
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return false;
        }
        zzdt zzdtVar2 = this.tileInfo;
        Log.checkStateNotNull(zzdtVar2);
        long j4 = zzdtVar2.zzb;
        this.lastProcessedOutputBufferTimeUs = j4;
        while (!arrayDeque.isEmpty() && j4 >= ((OutputStreamInfo) arrayDeque.peek()).previousStreamLastBufferTimeUs) {
            this.outputStreamInfo = (OutputStreamInfo) arrayDeque.removeFirst();
        }
        this.firstFrameState = 3;
        if (z2) {
            zzdt zzdtVar3 = this.tileInfo;
            Log.checkStateNotNull(zzdtVar3);
            Format format4 = this.inputFormat;
            Log.checkStateNotNull(format4);
            Format format5 = this.inputFormat;
            Log.checkStateNotNull(format5);
        }
        this.outputBitmap = null;
        this.tileInfo = this.nextTileInfo;
        this.nextTileInfo = null;
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x0102, code lost:
    
        if (r2 == false) goto L81;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean feedInputBuffer(long j) {
        boolean z;
        DecoderInputBuffer decoderInputBuffer;
        Format format;
        int i;
        DecoderInputBuffer decoderInputBuffer2;
        if (this.readyToOutputTiles && this.tileInfo != null) {
            return false;
        }
        LoaderManagerImpl loaderManagerImpl = this.formatHolder;
        loaderManagerImpl.clear();
        DelegatingSubtitleDecoder delegatingSubtitleDecoder = this.decoder;
        if (delegatingSubtitleDecoder == null || this.decoderReinitializationState == 3 || this.inputStreamEnded) {
            return false;
        }
        if (this.inputBuffer == null) {
            DecoderInputBuffer decoderInputBuffer3 = (DecoderInputBuffer) delegatingSubtitleDecoder.dequeueInputBuffer();
            this.inputBuffer = decoderInputBuffer3;
            if (decoderInputBuffer3 == null) {
                return false;
            }
        }
        if (this.decoderReinitializationState == 2) {
            Log.checkStateNotNull(this.inputBuffer);
            this.inputBuffer.flags = 4;
            DelegatingSubtitleDecoder delegatingSubtitleDecoder2 = this.decoder;
            Log.checkStateNotNull(delegatingSubtitleDecoder2);
            delegatingSubtitleDecoder2.queueInputBuffer(this.inputBuffer);
            this.inputBuffer = null;
            this.decoderReinitializationState = 3;
            return false;
        }
        int readSource = readSource(loaderManagerImpl, this.inputBuffer, 0);
        if (readSource == -5) {
            Format format2 = (Format) loaderManagerImpl.mLoaderViewModel;
            Log.checkStateNotNull(format2);
            this.inputFormat = format2;
            this.decoderReinitializationState = 2;
            return true;
        }
        if (readSource != -4) {
            if (readSource == -3) {
                return false;
            }
            throw new IllegalStateException();
        }
        this.inputBuffer.flip();
        ByteBuffer byteBuffer = this.inputBuffer.data;
        if (byteBuffer == null || byteBuffer.remaining() <= 0) {
            DecoderInputBuffer decoderInputBuffer4 = this.inputBuffer;
            Log.checkStateNotNull(decoderInputBuffer4);
            if (!decoderInputBuffer4.getFlag(4)) {
                z = false;
                if (z) {
                    DelegatingSubtitleDecoder delegatingSubtitleDecoder3 = this.decoder;
                    Log.checkStateNotNull(delegatingSubtitleDecoder3);
                    DecoderInputBuffer decoderInputBuffer5 = this.inputBuffer;
                    Log.checkStateNotNull(decoderInputBuffer5);
                    delegatingSubtitleDecoder3.queueInputBuffer(decoderInputBuffer5);
                    this.currentTileIndex = 0;
                }
                decoderInputBuffer = this.inputBuffer;
                Log.checkStateNotNull(decoderInputBuffer);
                if (decoderInputBuffer.getFlag(4)) {
                    int i2 = this.currentTileIndex;
                    long j2 = decoderInputBuffer.timeUs;
                    zzdt zzdtVar = new zzdt();
                    zzdtVar.zza = i2;
                    zzdtVar.zzb = j2;
                    this.nextTileInfo = zzdtVar;
                    this.currentTileIndex = i2 + 1;
                    if (!this.readyToOutputTiles) {
                        boolean z2 = j2 - 30000 <= j && j <= 30000 + j2;
                        zzdt zzdtVar2 = this.tileInfo;
                        boolean z3 = zzdtVar2 != null && zzdtVar2.zzb <= j && j < j2;
                        Format format3 = this.inputFormat;
                        Log.checkStateNotNull(format3);
                        this.readyToOutputTiles = z2 || z3 || (format3.tileCountHorizontal == -1 || (i = (format = this.inputFormat).tileCountVertical) == -1 || i2 == (i * format.tileCountHorizontal) - 1);
                        if (z3) {
                        }
                    }
                    this.tileInfo = this.nextTileInfo;
                    this.nextTileInfo = null;
                } else {
                    this.readyToOutputTiles = true;
                }
                decoderInputBuffer2 = this.inputBuffer;
                Log.checkStateNotNull(decoderInputBuffer2);
                if (!decoderInputBuffer2.getFlag(4)) {
                    this.inputStreamEnded = true;
                    this.inputBuffer = null;
                    return false;
                }
                long j3 = this.largestQueuedPresentationTimeUs;
                DecoderInputBuffer decoderInputBuffer6 = this.inputBuffer;
                Log.checkStateNotNull(decoderInputBuffer6);
                this.largestQueuedPresentationTimeUs = Math.max(j3, decoderInputBuffer6.timeUs);
                if (z) {
                    this.inputBuffer = null;
                } else {
                    DecoderInputBuffer decoderInputBuffer7 = this.inputBuffer;
                    Log.checkStateNotNull(decoderInputBuffer7);
                    decoderInputBuffer7.clear();
                }
                return !this.readyToOutputTiles;
            }
        }
        z = true;
        if (z) {
        }
        decoderInputBuffer = this.inputBuffer;
        Log.checkStateNotNull(decoderInputBuffer);
        if (decoderInputBuffer.getFlag(4)) {
        }
        decoderInputBuffer2 = this.inputBuffer;
        Log.checkStateNotNull(decoderInputBuffer2);
        if (!decoderInputBuffer2.getFlag(4)) {
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final String getName() {
        return "ImageRenderer";
    }

    @Override // androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.PlayerMessage.Target
    public final void handleMessage(int i, Object obj) {
        if (i != 15) {
            return;
        }
        ImageOutput$1 imageOutput$1 = obj instanceof ImageOutput$1 ? (ImageOutput$1) obj : null;
        if (imageOutput$1 == null) {
            imageOutput$1 = ImageOutput$1.NO_OP;
        }
        this.imageOutput = imageOutput$1;
    }

    public final void initDecoder() {
        Format format = this.inputFormat;
        ViewModelProvider viewModelProvider = this.decoderFactory;
        int supportsFormat = viewModelProvider.supportsFormat(format);
        if (supportsFormat != BaseRenderer.create(4, 0, 0, 0) && supportsFormat != BaseRenderer.create(3, 0, 0, 0)) {
            throw createRendererException(new ImageDecoderException("Provided decoder factory can't create decoder for format."), this.inputFormat, false, 4005);
        }
        DelegatingSubtitleDecoder delegatingSubtitleDecoder = this.decoder;
        if (delegatingSubtitleDecoder != null) {
            delegatingSubtitleDecoder.release();
        }
        this.decoder = new DelegatingSubtitleDecoder((FrameworkMediaDrm$$ExternalSyntheticLambda0) viewModelProvider.impl);
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final boolean isEnded() {
        return this.outputStreamEnded;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final boolean isReady() {
        int i = this.firstFrameState;
        return i == 3 || (i == 0 && this.readyToOutputTiles);
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void onDisabled() {
        this.inputFormat = null;
        this.outputStreamInfo = OutputStreamInfo.UNSET;
        this.pendingOutputStreamChanges.clear();
        releaseDecoderResources();
        this.imageOutput.getClass();
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void onEnabled(boolean z, boolean z2) {
        this.firstFrameState = z2 ? 1 : 0;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void onPositionReset(long j, boolean z) {
        this.firstFrameState = Math.min(this.firstFrameState, 1);
        this.outputStreamEnded = false;
        this.inputStreamEnded = false;
        this.outputBitmap = null;
        this.tileInfo = null;
        this.nextTileInfo = null;
        this.readyToOutputTiles = false;
        this.inputBuffer = null;
        DelegatingSubtitleDecoder delegatingSubtitleDecoder = this.decoder;
        if (delegatingSubtitleDecoder != null) {
            delegatingSubtitleDecoder.flush();
        }
        this.pendingOutputStreamChanges.clear();
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void onRelease() {
        releaseDecoderResources();
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void onReset() {
        releaseDecoderResources();
        this.firstFrameState = Math.min(this.firstFrameState, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        if (r2 >= r6) goto L14;
     */
    @Override // androidx.media3.exoplayer.BaseRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onStreamChanged(Format[] formatArr, long j, long j2, MediaSource$MediaPeriodId mediaSource$MediaPeriodId) {
        if (this.outputStreamInfo.streamOffsetUs != -9223372036854775807L) {
            ArrayDeque arrayDeque = this.pendingOutputStreamChanges;
            if (arrayDeque.isEmpty()) {
                long j3 = this.largestQueuedPresentationTimeUs;
                if (j3 != -9223372036854775807L) {
                    long j4 = this.lastProcessedOutputBufferTimeUs;
                    if (j4 != -9223372036854775807L) {
                    }
                }
            }
            arrayDeque.add(new OutputStreamInfo(this.largestQueuedPresentationTimeUs, j2));
            return;
        }
        this.outputStreamInfo = new OutputStreamInfo(-9223372036854775807L, j2);
    }

    public final void releaseDecoderResources() {
        this.inputBuffer = null;
        this.decoderReinitializationState = 0;
        this.largestQueuedPresentationTimeUs = -9223372036854775807L;
        DelegatingSubtitleDecoder delegatingSubtitleDecoder = this.decoder;
        if (delegatingSubtitleDecoder != null) {
            delegatingSubtitleDecoder.release();
            this.decoder = null;
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final void render(long j, long j2) {
        if (this.outputStreamEnded) {
            return;
        }
        if (this.inputFormat == null) {
            LoaderManagerImpl loaderManagerImpl = this.formatHolder;
            loaderManagerImpl.clear();
            DecoderInputBuffer decoderInputBuffer = this.flagsOnlyBuffer;
            decoderInputBuffer.clear();
            int readSource = readSource(loaderManagerImpl, decoderInputBuffer, 2);
            if (readSource != -5) {
                if (readSource == -4) {
                    Log.checkState(decoderInputBuffer.getFlag(4));
                    this.inputStreamEnded = true;
                    this.outputStreamEnded = true;
                    return;
                }
                return;
            }
            Format format = (Format) loaderManagerImpl.mLoaderViewModel;
            Log.checkStateNotNull(format);
            this.inputFormat = format;
            initDecoder();
        }
        try {
            Trace.beginSection("drainAndFeedDecoder");
            while (drainOutput(j)) {
            }
            while (feedInputBuffer(j)) {
            }
            Trace.endSection();
        } catch (ImageDecoderException e) {
            throw createRendererException(e, null, false, 4003);
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    public final int supportsFormat(Format format) {
        return this.decoderFactory.supportsFormat(format);
    }
}
