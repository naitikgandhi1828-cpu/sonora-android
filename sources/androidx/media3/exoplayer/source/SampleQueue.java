package androidx.media3.exoplayer.source;

import android.util.SparseArray;
import androidx.compose.material3.FabPlacement;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.common.DataReader;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.drm.DrmSessionManager;
import androidx.media3.exoplayer.drm.FrameworkMediaDrm$$ExternalSyntheticLambda0;
import androidx.media3.exoplayer.upstream.Allocation;
import androidx.media3.exoplayer.upstream.DefaultAllocator;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.mp4.BoxParser;
import com.google.android.gms.internal.auth.zzdt;
import com.google.common.base.Splitter;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes.dex */
public final class SampleQueue implements TrackOutput {
    public int absoluteFirstIndex;
    public DrmSession currentDrmSession;
    public Format downstreamFormat;
    public final DrmSessionEventListener.EventDispatcher drmEventDispatcher;
    public final DrmSessionManager drmSessionManager;
    public boolean isLastSampleQueued;
    public int length;
    public boolean loggedUnexpectedNonSyncSample;
    public int readPosition;
    public int relativeFirstIndex;
    public final SampleDataQueue sampleDataQueue;
    public Format upstreamFormat;
    public ProgressiveMediaPeriod upstreamFormatChangeListener;
    public final zzdt extrasHolder = new zzdt();
    public int capacity = 1000;
    public long[] sourceIds = new long[1000];
    public long[] offsets = new long[1000];
    public long[] timesUs = new long[1000];
    public int[] flags = new int[1000];
    public int[] sizes = new int[1000];
    public TrackOutput.CryptoData[] cryptoDatas = new TrackOutput.CryptoData[1000];
    public final Splitter sharedSampleMetadata = new Splitter(new FrameworkMediaDrm$$ExternalSyntheticLambda0(26));
    public long startTimeUs = Long.MIN_VALUE;
    public long largestDiscardedTimestampUs = Long.MIN_VALUE;
    public long largestQueuedTimestampUs = Long.MIN_VALUE;
    public boolean upstreamFormatRequired = true;
    public boolean upstreamKeyframeRequired = true;
    public boolean allSamplesAreSyncSamples = true;

    public final class SharedSampleMetadata {
        public final DrmSessionManager.DrmSessionReference drmSessionReference;
        public final Format format;

        public SharedSampleMetadata(Format format, DrmSessionManager.DrmSessionReference drmSessionReference) {
            this.format = format;
            this.drmSessionReference = drmSessionReference;
        }
    }

    public SampleQueue(DefaultAllocator defaultAllocator, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher) {
        this.drmSessionManager = drmSessionManager;
        this.drmEventDispatcher = eventDispatcher;
        this.sampleDataQueue = new SampleDataQueue(defaultAllocator);
    }

    public final long discardSamples(int i) {
        long j = this.largestDiscardedTimestampUs;
        long j2 = Long.MIN_VALUE;
        if (i != 0) {
            int relativeIndex = getRelativeIndex(i - 1);
            for (int i2 = 0; i2 < i; i2++) {
                j2 = Math.max(j2, this.timesUs[relativeIndex]);
                if ((this.flags[relativeIndex] & 1) != 0) {
                    break;
                }
                relativeIndex--;
                if (relativeIndex == -1) {
                    relativeIndex = this.capacity - 1;
                }
            }
        }
        this.largestDiscardedTimestampUs = Math.max(j, j2);
        this.length -= i;
        int i3 = this.absoluteFirstIndex + i;
        this.absoluteFirstIndex = i3;
        int i4 = this.relativeFirstIndex + i;
        this.relativeFirstIndex = i4;
        int i5 = this.capacity;
        if (i4 >= i5) {
            this.relativeFirstIndex = i4 - i5;
        }
        int i6 = this.readPosition - i;
        this.readPosition = i6;
        int i7 = 0;
        if (i6 < 0) {
            this.readPosition = 0;
        }
        while (true) {
            Splitter splitter = this.sharedSampleMetadata;
            SparseArray sparseArray = (SparseArray) splitter.trimmer;
            if (i7 >= sparseArray.size() - 1) {
                break;
            }
            int i8 = i7 + 1;
            if (i3 < sparseArray.keyAt(i8)) {
                break;
            }
            ((FrameworkMediaDrm$$ExternalSyntheticLambda0) splitter.strategy).accept(sparseArray.valueAt(i7));
            sparseArray.removeAt(i7);
            int i9 = splitter.limit;
            if (i9 > 0) {
                splitter.limit = i9 - 1;
            }
            i7 = i8;
        }
        if (this.length != 0) {
            return this.offsets[this.relativeFirstIndex];
        }
        int i10 = this.relativeFirstIndex;
        if (i10 == 0) {
            i10 = this.capacity;
        }
        return this.offsets[i10 - 1] + this.sizes[r9];
    }

    public final void discardToEnd() {
        long discardSamples;
        SampleDataQueue sampleDataQueue = this.sampleDataQueue;
        synchronized (this) {
            int i = this.length;
            discardSamples = i == 0 ? -1L : discardSamples(i);
        }
        sampleDataQueue.discardDownstreamTo(discardSamples);
    }

    public final int findSampleBefore(int i, int i2, long j, boolean z) {
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            long j2 = this.timesUs[i];
            if (j2 > j) {
                break;
            }
            if (!z || (this.flags[i] & 1) != 0) {
                i3 = i4;
                if (j2 == j) {
                    break;
                }
            }
            i++;
            if (i == this.capacity) {
                i = 0;
            }
        }
        return i3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x010b, code lost:
    
        if (r2 == 16) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0067  */
    @Override // androidx.media3.extractor.TrackOutput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void format(Format format) {
        String str;
        boolean z;
        boolean z2 = true;
        synchronized (this) {
            try {
                this.upstreamFormatRequired = false;
                Format format2 = this.upstreamFormat;
                int i = Util.SDK_INT;
                if (Objects.equals(format, format2)) {
                    z2 = false;
                } else {
                    if (!(((SparseArray) this.sharedSampleMetadata.trimmer).size() == 0)) {
                        SparseArray sparseArray = (SparseArray) this.sharedSampleMetadata.trimmer;
                        if (((SharedSampleMetadata) sparseArray.valueAt(sparseArray.size() - 1)).format.equals(format)) {
                            SparseArray sparseArray2 = (SparseArray) this.sharedSampleMetadata.trimmer;
                            this.upstreamFormat = ((SharedSampleMetadata) sparseArray2.valueAt(sparseArray2.size() - 1)).format;
                            boolean z3 = this.allSamplesAreSyncSamples;
                            Format format3 = this.upstreamFormat;
                            str = format3.sampleMimeType;
                            String str2 = format3.codecs;
                            ArrayList arrayList = MimeTypes.customMimeTypes;
                            if (str != null) {
                                switch (str) {
                                    case "audio/eac3-joc":
                                    case "audio/mpeg-L1":
                                    case "audio/mpeg-L2":
                                    case "audio/ac3":
                                    case "audio/raw":
                                    case "audio/eac3":
                                    case "audio/flac":
                                    case "audio/mpeg":
                                    case "audio/g711-alaw":
                                    case "audio/g711-mlaw":
                                        z = true;
                                        break;
                                    case "audio/mp4a-latm":
                                        if (str2 != null) {
                                            FabPlacement objectTypeFromMp4aRFC6381CodecString = MimeTypes.getObjectTypeFromMp4aRFC6381CodecString(str2);
                                            if (objectTypeFromMp4aRFC6381CodecString == null) {
                                                break;
                                            } else {
                                                int encoding = objectTypeFromMp4aRFC6381CodecString.getEncoding();
                                                if (encoding != 0) {
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                }
                                this.allSamplesAreSyncSamples = z3 & z;
                                this.loggedUnexpectedNonSyncSample = false;
                            }
                            z = false;
                            this.allSamplesAreSyncSamples = z3 & z;
                            this.loggedUnexpectedNonSyncSample = false;
                        }
                    }
                    this.upstreamFormat = format;
                    boolean z32 = this.allSamplesAreSyncSamples;
                    Format format32 = this.upstreamFormat;
                    str = format32.sampleMimeType;
                    String str22 = format32.codecs;
                    ArrayList arrayList2 = MimeTypes.customMimeTypes;
                    if (str != null) {
                    }
                    z = false;
                    this.allSamplesAreSyncSamples = z32 & z;
                    this.loggedUnexpectedNonSyncSample = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ProgressiveMediaPeriod progressiveMediaPeriod = this.upstreamFormatChangeListener;
        if (progressiveMediaPeriod == null || !z2) {
            return;
        }
        progressiveMediaPeriod.handler.post(progressiveMediaPeriod.maybeFinishPrepareRunnable);
    }

    public final int getRelativeIndex(int i) {
        int i2 = this.relativeFirstIndex + i;
        int i3 = this.capacity;
        return i2 < i3 ? i2 : i2 - i3;
    }

    public final synchronized boolean isReady(boolean z) {
        Format format;
        int i = this.readPosition;
        boolean z2 = false;
        if (i != this.length) {
            if (((SharedSampleMetadata) this.sharedSampleMetadata.m675get(this.absoluteFirstIndex + i)).format != this.downstreamFormat) {
                return true;
            }
            return mayReadSample(getRelativeIndex(this.readPosition));
        }
        if (z || this.isLastSampleQueued || ((format = this.upstreamFormat) != null && format != this.downstreamFormat)) {
            z2 = true;
        }
        return z2;
    }

    public final boolean mayReadSample(int i) {
        DrmSession drmSession = this.currentDrmSession;
        return drmSession == null || drmSession.getState() == 4 || ((this.flags[i] & 1073741824) == 0 && this.currentDrmSession.playClearSamplesWithoutKeys());
    }

    public final void onFormatResult(Format format, LoaderManagerImpl loaderManagerImpl) {
        Format format2;
        Format format3 = this.downstreamFormat;
        boolean z = format3 == null;
        DrmInitData drmInitData = format3 == null ? null : format3.drmInitData;
        this.downstreamFormat = format;
        DrmInitData drmInitData2 = format.drmInitData;
        DrmSessionManager drmSessionManager = this.drmSessionManager;
        if (drmSessionManager != null) {
            int cryptoType = drmSessionManager.getCryptoType(format);
            Format.Builder buildUpon = format.buildUpon();
            buildUpon.cryptoType = cryptoType;
            format2 = new Format(buildUpon);
        } else {
            format2 = format;
        }
        loaderManagerImpl.mLoaderViewModel = format2;
        loaderManagerImpl.mLifecycleOwner = this.currentDrmSession;
        if (drmSessionManager == null) {
            return;
        }
        if (z || !Objects.equals(drmInitData, drmInitData2)) {
            DrmSession drmSession = this.currentDrmSession;
            DrmSessionEventListener.EventDispatcher eventDispatcher = this.drmEventDispatcher;
            DrmSession acquireSession = drmSessionManager.acquireSession(eventDispatcher, format);
            this.currentDrmSession = acquireSession;
            loaderManagerImpl.mLifecycleOwner = acquireSession;
            if (drmSession != null) {
                drmSession.release(eventDispatcher);
            }
        }
    }

    public final void reset(boolean z) {
        SparseArray sparseArray;
        SampleDataQueue sampleDataQueue = this.sampleDataQueue;
        BoxParser.EsdsData esdsData = sampleDataQueue.firstAllocationNode;
        if (((Allocation) esdsData.mimeType) != null) {
            DefaultAllocator defaultAllocator = sampleDataQueue.allocator;
            synchronized (defaultAllocator) {
                BoxParser.EsdsData esdsData2 = esdsData;
                while (esdsData2 != null) {
                    try {
                        Allocation[] allocationArr = defaultAllocator.availableAllocations;
                        int i = defaultAllocator.availableCount;
                        defaultAllocator.availableCount = i + 1;
                        Allocation allocation = (Allocation) esdsData2.mimeType;
                        allocation.getClass();
                        allocationArr[i] = allocation;
                        defaultAllocator.allocatedCount--;
                        esdsData2 = (BoxParser.EsdsData) esdsData2.initializationData;
                        if (esdsData2 == null || ((Allocation) esdsData2.mimeType) == null) {
                            esdsData2 = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                defaultAllocator.notifyAll();
            }
            esdsData.mimeType = null;
            esdsData.initializationData = null;
        }
        BoxParser.EsdsData esdsData3 = sampleDataQueue.firstAllocationNode;
        int i2 = sampleDataQueue.allocationLength;
        int i3 = 0;
        Log.checkState(((Allocation) esdsData3.mimeType) == null);
        esdsData3.bitrate = 0L;
        esdsData3.peakBitrate = i2;
        BoxParser.EsdsData esdsData4 = sampleDataQueue.firstAllocationNode;
        sampleDataQueue.readAllocationNode = esdsData4;
        sampleDataQueue.writeAllocationNode = esdsData4;
        sampleDataQueue.totalBytesWritten = 0L;
        sampleDataQueue.allocator.trim();
        this.length = 0;
        this.absoluteFirstIndex = 0;
        this.relativeFirstIndex = 0;
        this.readPosition = 0;
        this.upstreamKeyframeRequired = true;
        this.startTimeUs = Long.MIN_VALUE;
        this.largestDiscardedTimestampUs = Long.MIN_VALUE;
        this.largestQueuedTimestampUs = Long.MIN_VALUE;
        this.isLastSampleQueued = false;
        Splitter splitter = this.sharedSampleMetadata;
        while (true) {
            sparseArray = (SparseArray) splitter.trimmer;
            if (i3 >= sparseArray.size()) {
                break;
            }
            ((FrameworkMediaDrm$$ExternalSyntheticLambda0) splitter.strategy).accept(sparseArray.valueAt(i3));
            i3++;
        }
        splitter.limit = -1;
        sparseArray.clear();
        if (z) {
            this.upstreamFormat = null;
            this.upstreamFormatRequired = true;
            this.allSamplesAreSyncSamples = true;
        }
    }

    @Override // androidx.media3.extractor.TrackOutput
    public final int sampleData(DataReader dataReader, int i, boolean z) {
        SampleDataQueue sampleDataQueue = this.sampleDataQueue;
        int preAppend = sampleDataQueue.preAppend(i);
        BoxParser.EsdsData esdsData = sampleDataQueue.writeAllocationNode;
        Allocation allocation = (Allocation) esdsData.mimeType;
        int read = dataReader.read(allocation.data, ((int) (sampleDataQueue.totalBytesWritten - esdsData.bitrate)) + allocation.offset, preAppend);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = sampleDataQueue.totalBytesWritten + read;
        sampleDataQueue.totalBytesWritten = j;
        BoxParser.EsdsData esdsData2 = sampleDataQueue.writeAllocationNode;
        if (j != esdsData2.peakBitrate) {
            return read;
        }
        sampleDataQueue.writeAllocationNode = (BoxParser.EsdsData) esdsData2.initializationData;
        return read;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c2, code lost:
    
        if (((androidx.media3.exoplayer.source.SampleQueue.SharedSampleMetadata) r10.valueAt(r10.size() - 1)).format.equals(r9.upstreamFormat) == false) goto L43;
     */
    @Override // androidx.media3.extractor.TrackOutput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void sampleMetadata(long j, int i, int i2, int i3, TrackOutput.CryptoData cryptoData) {
        int i4 = i & 1;
        boolean z = i4 != 0;
        if (this.upstreamKeyframeRequired) {
            if (!z) {
                return;
            } else {
                this.upstreamKeyframeRequired = false;
            }
        }
        if (this.allSamplesAreSyncSamples) {
            if (j < this.startTimeUs) {
                return;
            }
            if (i4 == 0) {
                if (!this.loggedUnexpectedNonSyncSample) {
                    Log.w("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.upstreamFormat);
                    this.loggedUnexpectedNonSyncSample = true;
                }
                i |= 1;
            }
        }
        long j2 = (this.sampleDataQueue.totalBytesWritten - i2) - i3;
        synchronized (this) {
            try {
                int i5 = this.length;
                if (i5 > 0) {
                    int relativeIndex = getRelativeIndex(i5 - 1);
                    Log.checkArgument(this.offsets[relativeIndex] + ((long) this.sizes[relativeIndex]) <= j2);
                }
                this.isLastSampleQueued = (536870912 & i) != 0;
                this.largestQueuedTimestampUs = Math.max(this.largestQueuedTimestampUs, j);
                int relativeIndex2 = getRelativeIndex(this.length);
                this.timesUs[relativeIndex2] = j;
                this.offsets[relativeIndex2] = j2;
                this.sizes[relativeIndex2] = i2;
                this.flags[relativeIndex2] = i;
                this.cryptoDatas[relativeIndex2] = cryptoData;
                this.sourceIds[relativeIndex2] = 0;
                if (!(((SparseArray) this.sharedSampleMetadata.trimmer).size() == 0)) {
                    SparseArray sparseArray = (SparseArray) this.sharedSampleMetadata.trimmer;
                }
                Format format = this.upstreamFormat;
                format.getClass();
                DrmSessionManager drmSessionManager = this.drmSessionManager;
                DrmSessionManager.DrmSessionReference preacquireSession = drmSessionManager != null ? drmSessionManager.preacquireSession(this.drmEventDispatcher, format) : DrmSessionManager.DrmSessionReference.EMPTY;
                Splitter splitter = this.sharedSampleMetadata;
                int i6 = this.absoluteFirstIndex + this.length;
                SharedSampleMetadata sharedSampleMetadata = new SharedSampleMetadata(format, preacquireSession);
                int i7 = splitter.limit;
                SparseArray sparseArray2 = (SparseArray) splitter.trimmer;
                if (i7 == -1) {
                    Log.checkState(sparseArray2.size() == 0);
                    splitter.limit = 0;
                }
                if (sparseArray2.size() > 0) {
                    int keyAt = sparseArray2.keyAt(sparseArray2.size() - 1);
                    Log.checkArgument(i6 >= keyAt);
                    if (keyAt == i6) {
                        ((FrameworkMediaDrm$$ExternalSyntheticLambda0) splitter.strategy).accept(sparseArray2.valueAt(sparseArray2.size() - 1));
                    }
                }
                sparseArray2.append(i6, sharedSampleMetadata);
                int i8 = this.length + 1;
                this.length = i8;
                int i9 = this.capacity;
                if (i8 == i9) {
                    int i10 = i9 + 1000;
                    long[] jArr = new long[i10];
                    long[] jArr2 = new long[i10];
                    long[] jArr3 = new long[i10];
                    int[] iArr = new int[i10];
                    int[] iArr2 = new int[i10];
                    TrackOutput.CryptoData[] cryptoDataArr = new TrackOutput.CryptoData[i10];
                    int i11 = this.relativeFirstIndex;
                    int i12 = i9 - i11;
                    System.arraycopy(this.offsets, i11, jArr2, 0, i12);
                    System.arraycopy(this.timesUs, this.relativeFirstIndex, jArr3, 0, i12);
                    System.arraycopy(this.flags, this.relativeFirstIndex, iArr, 0, i12);
                    System.arraycopy(this.sizes, this.relativeFirstIndex, iArr2, 0, i12);
                    System.arraycopy(this.cryptoDatas, this.relativeFirstIndex, cryptoDataArr, 0, i12);
                    System.arraycopy(this.sourceIds, this.relativeFirstIndex, jArr, 0, i12);
                    int i13 = this.relativeFirstIndex;
                    System.arraycopy(this.offsets, 0, jArr2, i12, i13);
                    System.arraycopy(this.timesUs, 0, jArr3, i12, i13);
                    System.arraycopy(this.flags, 0, iArr, i12, i13);
                    System.arraycopy(this.sizes, 0, iArr2, i12, i13);
                    System.arraycopy(this.cryptoDatas, 0, cryptoDataArr, i12, i13);
                    System.arraycopy(this.sourceIds, 0, jArr, i12, i13);
                    this.offsets = jArr2;
                    this.timesUs = jArr3;
                    this.flags = iArr;
                    this.sizes = iArr2;
                    this.cryptoDatas = cryptoDataArr;
                    this.sourceIds = jArr;
                    this.relativeFirstIndex = 0;
                    this.capacity = i10;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized boolean seekTo(long j, boolean z) {
        int findSampleBefore;
        synchronized (this) {
            this.readPosition = 0;
            SampleDataQueue sampleDataQueue = this.sampleDataQueue;
            sampleDataQueue.readAllocationNode = sampleDataQueue.firstAllocationNode;
        }
        int relativeIndex = getRelativeIndex(0);
        int i = this.readPosition;
        int i2 = this.length;
        if ((i != i2) && j >= this.timesUs[relativeIndex] && (j <= this.largestQueuedTimestampUs || z)) {
            if (this.allSamplesAreSyncSamples) {
                int i3 = i2 - i;
                findSampleBefore = 0;
                while (true) {
                    if (findSampleBefore >= i3) {
                        if (!z) {
                            i3 = -1;
                        }
                        findSampleBefore = i3;
                    } else {
                        if (this.timesUs[relativeIndex] >= j) {
                            break;
                        }
                        relativeIndex++;
                        if (relativeIndex == this.capacity) {
                            relativeIndex = 0;
                        }
                        findSampleBefore++;
                    }
                }
            } else {
                findSampleBefore = findSampleBefore(relativeIndex, i2 - i, j, true);
            }
            if (findSampleBefore == -1) {
                return false;
            }
            this.startTimeUs = j;
            this.readPosition += findSampleBefore;
            return true;
        }
        return false;
    }

    @Override // androidx.media3.extractor.TrackOutput
    public final void sampleData(ParsableByteArray parsableByteArray, int i, int i2) {
        while (true) {
            SampleDataQueue sampleDataQueue = this.sampleDataQueue;
            if (i > 0) {
                int preAppend = sampleDataQueue.preAppend(i);
                BoxParser.EsdsData esdsData = sampleDataQueue.writeAllocationNode;
                Allocation allocation = (Allocation) esdsData.mimeType;
                parsableByteArray.readBytes(allocation.data, ((int) (sampleDataQueue.totalBytesWritten - esdsData.bitrate)) + allocation.offset, preAppend);
                i -= preAppend;
                long j = sampleDataQueue.totalBytesWritten + preAppend;
                sampleDataQueue.totalBytesWritten = j;
                BoxParser.EsdsData esdsData2 = sampleDataQueue.writeAllocationNode;
                if (j == esdsData2.peakBitrate) {
                    sampleDataQueue.writeAllocationNode = (BoxParser.EsdsData) esdsData2.initializationData;
                }
            } else {
                sampleDataQueue.getClass();
                return;
            }
        }
    }
}
