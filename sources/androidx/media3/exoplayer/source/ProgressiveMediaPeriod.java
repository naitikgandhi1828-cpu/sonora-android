package androidx.media3.exoplayer.source;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.emoji2.text.MetadataRepo;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.HttpDataSource$CleartextNotPermittedException;
import androidx.media3.datasource.StatsDataSource;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.drm.DrmSessionManager;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.SampleQueue;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.upstream.DefaultAllocator;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.exoplayer.upstream.Loader.LoadTask;
import androidx.media3.exoplayer.util.ReleasableExecutor$1;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.DiscardingTrackOutput;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ForwardingSeekMap;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.VorbisUtil$Mode;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import androidx.media3.extractor.mp3.Mp3Extractor;
import androidx.media3.session.MediaSessionStub$$ExternalSyntheticLambda1;
import coil.ImageLoader$Builder;
import com.google.android.gms.internal.auth.zzdt;
import com.google.common.base.Splitter;
import com.sonora.player.library.MediaLibrary$$ExternalSyntheticLambda5;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import okio.Path;

/* loaded from: classes.dex */
public final class ProgressiveMediaPeriod implements MediaPeriod, ExtractorOutput, Loader.Callback {
    public static final Format ICY_FORMAT;
    public static final Map ICY_METADATA_HEADERS;
    public final DefaultAllocator allocator;
    public MediaPeriod.Callback callback;
    public final long continueLoadingCheckIntervalBytes;
    public final String customCacheKey;
    public final DataSource dataSource;
    public int dataType;
    public final DrmSessionEventListener.EventDispatcher drmEventDispatcher;
    public final DrmSessionManager drmSessionManager;
    public long durationUs;
    public int enabledTrackCount;
    public int extractedSamplesCountAtStartOfLoad;
    public final Handler handler;
    public boolean haveAudioVideoTracks;
    public IcyHeaders icyHeaders;
    public boolean isLengthKnown;
    public boolean isLive;
    public boolean isSingleSample;
    public long lastSeekPositionUs;
    public final ProgressiveMediaSource listener;
    public final VorbisUtil$Mode loadCondition;
    public final Path.Companion loadErrorHandlingPolicy;
    public final Loader loader;
    public boolean loadingFinished;
    public final ProgressiveMediaPeriod$$ExternalSyntheticLambda0 maybeFinishPrepareRunnable;
    public final Splitter mediaSourceEventDispatcher;
    public boolean notifyDiscontinuity;
    public final ProgressiveMediaPeriod$$ExternalSyntheticLambda0 onContinueLoadingRequestedRunnable;
    public boolean pendingDeferredRetry;
    public boolean pendingInitialDiscontinuity;
    public long pendingResetPositionUs;
    public boolean prepared;
    public final ImageLoader$Builder progressiveMediaExtractor;
    public boolean released;
    public TrackId[] sampleQueueTrackIds;
    public SampleQueue[] sampleQueues;
    public boolean sampleQueuesBuilt;
    public SeekMap seekMap;
    public boolean seenFirstTrackSelection;
    public final long singleSampleDurationUs;
    public final boolean suppressPrepareError;
    public MetadataRepo trackState;
    public final Uri uri;

    public final class ExtractingLoadable implements Loader.Loadable {
        public final StatsDataSource dataSource;
        public DataSpec dataSpec;
        public final ProgressiveMediaPeriod extractorOutput;
        public TrackOutput icyTrackOutput;
        public volatile boolean loadCanceled;
        public final VorbisUtil$Mode loadCondition;
        public final ImageLoader$Builder progressiveMediaExtractor;
        public long seekTimeUs;
        public boolean seenIcyMetadata;
        public final Uri uri;
        public final PositionHolder positionHolder = new PositionHolder();
        public boolean pendingExtractorSeek = true;

        public ExtractingLoadable(Uri uri, DataSource dataSource, ImageLoader$Builder imageLoader$Builder, ProgressiveMediaPeriod progressiveMediaPeriod, VorbisUtil$Mode vorbisUtil$Mode) {
            this.uri = uri;
            this.dataSource = new StatsDataSource(dataSource);
            this.progressiveMediaExtractor = imageLoader$Builder;
            this.extractorOutput = progressiveMediaPeriod;
            this.loadCondition = vorbisUtil$Mode;
            LoadEventInfo.idSource.getAndIncrement();
            this.dataSpec = buildDataSpec(0L);
        }

        public final DataSpec buildDataSpec(long j) {
            Collections.emptyMap();
            String str = ProgressiveMediaPeriod.this.customCacheKey;
            Map map = ProgressiveMediaPeriod.ICY_METADATA_HEADERS;
            Uri uri = this.uri;
            Log.checkStateNotNull(uri, "The uri must be set.");
            return new DataSpec(uri, 1, null, map, j, -1L, str, 6);
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
        public final void cancelLoad() {
            this.loadCanceled = true;
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
        public final void load() {
            DataSource dataSource;
            Extractor extractor;
            int i;
            int i2 = 0;
            while (i2 == 0 && !this.loadCanceled) {
                try {
                    long j = this.positionHolder.position;
                    DataSpec buildDataSpec = buildDataSpec(j);
                    this.dataSpec = buildDataSpec;
                    long open = this.dataSource.open(buildDataSpec);
                    if (this.loadCanceled) {
                        if (i2 != 1 && this.progressiveMediaExtractor.getCurrentInputPosition() != -1) {
                            this.positionHolder.position = this.progressiveMediaExtractor.getCurrentInputPosition();
                        }
                        StatsDataSource statsDataSource = this.dataSource;
                        if (statsDataSource != null) {
                            try {
                                statsDataSource.close();
                                return;
                            } catch (IOException unused) {
                                return;
                            }
                        }
                        return;
                    }
                    if (open != -1) {
                        open += j;
                        ProgressiveMediaPeriod progressiveMediaPeriod = ProgressiveMediaPeriod.this;
                        progressiveMediaPeriod.handler.post(new ProgressiveMediaPeriod$$ExternalSyntheticLambda0(progressiveMediaPeriod, 0));
                    }
                    long j2 = open;
                    ProgressiveMediaPeriod.this.icyHeaders = IcyHeaders.parse(this.dataSource.dataSource.getResponseHeaders());
                    StatsDataSource statsDataSource2 = this.dataSource;
                    IcyHeaders icyHeaders = ProgressiveMediaPeriod.this.icyHeaders;
                    if (icyHeaders == null || (i = icyHeaders.metadataInterval) == -1) {
                        dataSource = statsDataSource2;
                    } else {
                        dataSource = new IcyDataSource(statsDataSource2, i, this);
                        ProgressiveMediaPeriod progressiveMediaPeriod2 = ProgressiveMediaPeriod.this;
                        progressiveMediaPeriod2.getClass();
                        TrackOutput prepareTrackOutput = progressiveMediaPeriod2.prepareTrackOutput(new TrackId(0, true));
                        this.icyTrackOutput = prepareTrackOutput;
                        prepareTrackOutput.format(ProgressiveMediaPeriod.ICY_FORMAT);
                    }
                    long j3 = j;
                    this.progressiveMediaExtractor.init(dataSource, this.uri, this.dataSource.dataSource.getResponseHeaders(), j, j2, this.extractorOutput);
                    if (ProgressiveMediaPeriod.this.icyHeaders != null && (extractor = (Extractor) this.progressiveMediaExtractor.defaults) != null && (extractor instanceof Mp3Extractor)) {
                        ((Mp3Extractor) extractor).disableSeeking = true;
                    }
                    if (this.pendingExtractorSeek) {
                        ImageLoader$Builder imageLoader$Builder = this.progressiveMediaExtractor;
                        long j4 = this.seekTimeUs;
                        Extractor extractor2 = (Extractor) imageLoader$Builder.defaults;
                        extractor2.getClass();
                        extractor2.seek(j3, j4);
                        this.pendingExtractorSeek = false;
                    }
                    while (true) {
                        long j5 = j3;
                        while (i2 == 0 && !this.loadCanceled) {
                            try {
                                this.loadCondition.block();
                                ImageLoader$Builder imageLoader$Builder2 = this.progressiveMediaExtractor;
                                PositionHolder positionHolder = this.positionHolder;
                                Extractor extractor3 = (Extractor) imageLoader$Builder2.defaults;
                                extractor3.getClass();
                                DefaultExtractorInput defaultExtractorInput = (DefaultExtractorInput) imageLoader$Builder2.options;
                                defaultExtractorInput.getClass();
                                i2 = extractor3.read(defaultExtractorInput, positionHolder);
                                j3 = this.progressiveMediaExtractor.getCurrentInputPosition();
                                if (j3 > ProgressiveMediaPeriod.this.continueLoadingCheckIntervalBytes + j5) {
                                    VorbisUtil$Mode vorbisUtil$Mode = this.loadCondition;
                                    synchronized (vorbisUtil$Mode) {
                                        vorbisUtil$Mode.blockFlag = false;
                                    }
                                    ProgressiveMediaPeriod progressiveMediaPeriod3 = ProgressiveMediaPeriod.this;
                                    progressiveMediaPeriod3.handler.post(progressiveMediaPeriod3.onContinueLoadingRequestedRunnable);
                                }
                            } catch (InterruptedException unused2) {
                                throw new InterruptedIOException();
                            }
                        }
                    }
                    if (i2 == 1) {
                        i2 = 0;
                    } else if (this.progressiveMediaExtractor.getCurrentInputPosition() != -1) {
                        this.positionHolder.position = this.progressiveMediaExtractor.getCurrentInputPosition();
                    }
                    StatsDataSource statsDataSource3 = this.dataSource;
                    if (statsDataSource3 != null) {
                        try {
                            statsDataSource3.close();
                        } catch (IOException unused3) {
                        }
                    }
                } catch (Throwable th) {
                    if (i2 != 1 && this.progressiveMediaExtractor.getCurrentInputPosition() != -1) {
                        this.positionHolder.position = this.progressiveMediaExtractor.getCurrentInputPosition();
                    }
                    StatsDataSource statsDataSource4 = this.dataSource;
                    if (statsDataSource4 != null) {
                        try {
                            statsDataSource4.close();
                        } catch (IOException unused4) {
                        }
                    }
                    throw th;
                }
            }
        }
    }

    public final class SampleStreamImpl implements SampleStream {
        public final int track;

        public SampleStreamImpl(int i) {
            this.track = i;
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final boolean isReady() {
            ProgressiveMediaPeriod progressiveMediaPeriod = ProgressiveMediaPeriod.this;
            return !progressiveMediaPeriod.suppressRead() && progressiveMediaPeriod.sampleQueues[this.track].isReady(progressiveMediaPeriod.loadingFinished);
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final void maybeThrowError() {
            ProgressiveMediaPeriod progressiveMediaPeriod = ProgressiveMediaPeriod.this;
            SampleQueue sampleQueue = progressiveMediaPeriod.sampleQueues[this.track];
            DrmSession drmSession = sampleQueue.currentDrmSession;
            if (drmSession != null && drmSession.getState() == 1) {
                DrmSession.DrmSessionException error = sampleQueue.currentDrmSession.getError();
                error.getClass();
                throw error;
            }
            int minimumLoadableRetryCount = progressiveMediaPeriod.loadErrorHandlingPolicy.getMinimumLoadableRetryCount(progressiveMediaPeriod.dataType);
            Loader loader = progressiveMediaPeriod.loader;
            IOException iOException = loader.fatalError;
            if (iOException != null) {
                throw iOException;
            }
            Loader.LoadTask loadTask = loader.currentTask;
            if (loadTask != null) {
                if (minimumLoadableRetryCount == Integer.MIN_VALUE) {
                    minimumLoadableRetryCount = loadTask.defaultMinRetryCount;
                }
                IOException iOException2 = loadTask.currentError;
                if (iOException2 != null && loadTask.errorCount > minimumLoadableRetryCount) {
                    throw iOException2;
                }
            }
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final int readData(LoaderManagerImpl loaderManagerImpl, DecoderInputBuffer decoderInputBuffer, int i) {
            int i2;
            ProgressiveMediaPeriod progressiveMediaPeriod = ProgressiveMediaPeriod.this;
            int i3 = this.track;
            if (progressiveMediaPeriod.suppressRead()) {
                return -3;
            }
            progressiveMediaPeriod.maybeNotifyDownstreamFormat(i3);
            SampleQueue sampleQueue = progressiveMediaPeriod.sampleQueues[i3];
            boolean z = progressiveMediaPeriod.loadingFinished;
            sampleQueue.getClass();
            boolean z2 = (i & 2) != 0;
            zzdt zzdtVar = sampleQueue.extrasHolder;
            synchronized (sampleQueue) {
                try {
                    decoderInputBuffer.waitingForKeys = false;
                    int i4 = sampleQueue.readPosition;
                    i2 = -5;
                    if (i4 != sampleQueue.length) {
                        Format format = ((SampleQueue.SharedSampleMetadata) sampleQueue.sharedSampleMetadata.m675get(sampleQueue.absoluteFirstIndex + i4)).format;
                        if (!z2 && format == sampleQueue.downstreamFormat) {
                            int relativeIndex = sampleQueue.getRelativeIndex(sampleQueue.readPosition);
                            if (sampleQueue.mayReadSample(relativeIndex)) {
                                decoderInputBuffer.flags = sampleQueue.flags[relativeIndex];
                                if (sampleQueue.readPosition == sampleQueue.length - 1 && (z || sampleQueue.isLastSampleQueued)) {
                                    decoderInputBuffer.addFlag(536870912);
                                }
                                decoderInputBuffer.timeUs = sampleQueue.timesUs[relativeIndex];
                                zzdtVar.zza = sampleQueue.sizes[relativeIndex];
                                zzdtVar.zzb = sampleQueue.offsets[relativeIndex];
                                zzdtVar.zzc = sampleQueue.cryptoDatas[relativeIndex];
                                i2 = -4;
                            } else {
                                decoderInputBuffer.waitingForKeys = true;
                                i2 = -3;
                            }
                        }
                        sampleQueue.onFormatResult(format, loaderManagerImpl);
                    } else {
                        if (!z && !sampleQueue.isLastSampleQueued) {
                            Format format2 = sampleQueue.upstreamFormat;
                            if (format2 == null || (!z2 && format2 == sampleQueue.downstreamFormat)) {
                                i2 = -3;
                            }
                            sampleQueue.onFormatResult(format2, loaderManagerImpl);
                        }
                        decoderInputBuffer.flags = 4;
                        decoderInputBuffer.timeUs = Long.MIN_VALUE;
                        i2 = -4;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (i2 == -4 && !decoderInputBuffer.getFlag(4)) {
                boolean z3 = (i & 1) != 0;
                if ((i & 4) == 0) {
                    if (z3) {
                        SampleDataQueue sampleDataQueue = sampleQueue.sampleDataQueue;
                        SampleDataQueue.readSampleData(sampleDataQueue.readAllocationNode, decoderInputBuffer, sampleQueue.extrasHolder, sampleDataQueue.scratch);
                    } else {
                        SampleDataQueue sampleDataQueue2 = sampleQueue.sampleDataQueue;
                        sampleDataQueue2.readAllocationNode = SampleDataQueue.readSampleData(sampleDataQueue2.readAllocationNode, decoderInputBuffer, sampleQueue.extrasHolder, sampleDataQueue2.scratch);
                    }
                }
                if (!z3) {
                    sampleQueue.readPosition++;
                }
            }
            if (i2 == -3) {
                progressiveMediaPeriod.maybeStartDeferredRetry(i3);
            }
            return i2;
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final int skipData(long j) {
            int i;
            ProgressiveMediaPeriod progressiveMediaPeriod = ProgressiveMediaPeriod.this;
            int i2 = this.track;
            boolean z = false;
            if (progressiveMediaPeriod.suppressRead()) {
                return 0;
            }
            progressiveMediaPeriod.maybeNotifyDownstreamFormat(i2);
            SampleQueue sampleQueue = progressiveMediaPeriod.sampleQueues[i2];
            boolean z2 = progressiveMediaPeriod.loadingFinished;
            synchronized (sampleQueue) {
                int relativeIndex = sampleQueue.getRelativeIndex(sampleQueue.readPosition);
                int i3 = sampleQueue.readPosition;
                int i4 = sampleQueue.length;
                if ((i3 != i4) && j >= sampleQueue.timesUs[relativeIndex]) {
                    if (j <= sampleQueue.largestQueuedTimestampUs || !z2) {
                        i = sampleQueue.findSampleBefore(relativeIndex, i4 - i3, j, true);
                        if (i == -1) {
                            i = 0;
                        }
                    } else {
                        i = i4 - i3;
                    }
                }
                i = 0;
            }
            synchronized (sampleQueue) {
                if (i >= 0) {
                    try {
                        if (sampleQueue.readPosition + i <= sampleQueue.length) {
                            z = true;
                        }
                    } finally {
                    }
                }
                Log.checkArgument(z);
                sampleQueue.readPosition += i;
            }
            if (i == 0) {
                progressiveMediaPeriod.maybeStartDeferredRetry(i2);
            }
            return i;
        }
    }

    public final class TrackId {
        public final int id;
        public final boolean isIcyTrack;

        public TrackId(int i, boolean z) {
            this.id = i;
            this.isIcyTrack = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || TrackId.class != obj.getClass()) {
                return false;
            }
            TrackId trackId = (TrackId) obj;
            return this.id == trackId.id && this.isIcyTrack == trackId.isIcyTrack;
        }

        public final int hashCode() {
            return (this.id * 31) + (this.isIcyTrack ? 1 : 0);
        }
    }

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        ICY_METADATA_HEADERS = Collections.unmodifiableMap(hashMap);
        Format.Builder builder = new Format.Builder();
        builder.id = "icy";
        builder.sampleMimeType = MimeTypes.normalizeMimeType("application/x-icy");
        ICY_FORMAT = new Format(builder);
    }

    public ProgressiveMediaPeriod(Uri uri, DataSource dataSource, ImageLoader$Builder imageLoader$Builder, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher, Path.Companion companion, Splitter splitter, ProgressiveMediaSource progressiveMediaSource, DefaultAllocator defaultAllocator, String str, int i, boolean z, long j, ReleasableExecutor$1 releasableExecutor$1) {
        this.uri = uri;
        this.dataSource = dataSource;
        this.drmSessionManager = drmSessionManager;
        this.drmEventDispatcher = eventDispatcher;
        this.loadErrorHandlingPolicy = companion;
        this.mediaSourceEventDispatcher = splitter;
        this.listener = progressiveMediaSource;
        this.allocator = defaultAllocator;
        this.customCacheKey = str;
        this.continueLoadingCheckIntervalBytes = i;
        this.suppressPrepareError = z;
        this.loader = releasableExecutor$1 != null ? new Loader(releasableExecutor$1) : new Loader("ProgressiveMediaPeriod");
        this.progressiveMediaExtractor = imageLoader$Builder;
        this.singleSampleDurationUs = j;
        this.loadCondition = new VorbisUtil$Mode();
        this.maybeFinishPrepareRunnable = new ProgressiveMediaPeriod$$ExternalSyntheticLambda0(this, 1);
        this.onContinueLoadingRequestedRunnable = new ProgressiveMediaPeriod$$ExternalSyntheticLambda0(this, 2);
        this.handler = Util.createHandlerForCurrentLooper(null);
        this.sampleQueueTrackIds = new TrackId[0];
        this.sampleQueues = new SampleQueue[0];
        this.pendingResetPositionUs = -9223372036854775807L;
        this.dataType = 1;
    }

    public final void assertPrepared() {
        Log.checkState(this.prepared);
        this.trackState.getClass();
        this.seekMap.getClass();
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public final boolean continueLoading(LoadingInfo loadingInfo) {
        if (this.loadingFinished) {
            return false;
        }
        Loader loader = this.loader;
        if (loader.fatalError != null || this.pendingDeferredRetry) {
            return false;
        }
        if (this.prepared && this.enabledTrackCount == 0) {
            return false;
        }
        boolean open = this.loadCondition.open();
        if (loader.isLoading()) {
            return open;
        }
        startLoading();
        return true;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void discardBuffer(long j) {
        long j2;
        int i;
        if (this.isSingleSample) {
            return;
        }
        assertPrepared();
        if (isPendingReset()) {
            return;
        }
        boolean[] zArr = (boolean[]) this.trackState.mRootNode;
        int length = this.sampleQueues.length;
        for (int i2 = 0; i2 < length; i2++) {
            SampleQueue sampleQueue = this.sampleQueues[i2];
            boolean z = zArr[i2];
            SampleDataQueue sampleDataQueue = sampleQueue.sampleDataQueue;
            synchronized (sampleQueue) {
                try {
                    int i3 = sampleQueue.length;
                    j2 = -1;
                    if (i3 != 0) {
                        long[] jArr = sampleQueue.timesUs;
                        int i4 = sampleQueue.relativeFirstIndex;
                        if (j >= jArr[i4]) {
                            int findSampleBefore = sampleQueue.findSampleBefore(i4, (!z || (i = sampleQueue.readPosition) == i3) ? i3 : i + 1, j, false);
                            if (findSampleBefore != -1) {
                                j2 = sampleQueue.discardSamples(findSampleBefore);
                            }
                        }
                    }
                } finally {
                }
            }
            sampleDataQueue.discardDownstreamTo(j2);
        }
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public final void endTracks() {
        this.sampleQueuesBuilt = true;
        this.handler.post(this.maybeFinishPrepareRunnable);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long getAdjustedSeekPositionUs(long j, SeekParameters seekParameters) {
        assertPrepared();
        if (!this.seekMap.isSeekable()) {
            return 0L;
        }
        SeekMap.SeekPoints seekPoints = this.seekMap.getSeekPoints(j);
        long j2 = seekPoints.first.timeUs;
        long j3 = seekPoints.second.timeUs;
        long j4 = seekParameters.toleranceBeforeUs;
        long j5 = seekParameters.toleranceAfterUs;
        if (j4 == 0 && j5 == 0) {
            return j;
        }
        int i = Util.SDK_INT;
        long j6 = j - j4;
        if (((j4 ^ j) & (j ^ j6)) < 0) {
            j6 = Long.MIN_VALUE;
        }
        long j7 = j + j5;
        if (((j5 ^ j7) & (j ^ j7)) < 0) {
            j7 = Long.MAX_VALUE;
        }
        boolean z = false;
        boolean z2 = j6 <= j2 && j2 <= j7;
        if (j6 <= j3 && j3 <= j7) {
            z = true;
        }
        if (z2 && z) {
            if (Math.abs(j2 - j) <= Math.abs(j3 - j)) {
                return j2;
            }
        } else {
            if (z2) {
                return j2;
            }
            if (!z) {
                return j6;
            }
        }
        return j3;
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public final long getBufferedPositionUs() {
        long j;
        boolean z;
        long j2;
        assertPrepared();
        if (this.loadingFinished || this.enabledTrackCount == 0) {
            return Long.MIN_VALUE;
        }
        if (isPendingReset()) {
            return this.pendingResetPositionUs;
        }
        if (this.haveAudioVideoTracks) {
            int length = this.sampleQueues.length;
            j = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                MetadataRepo metadataRepo = this.trackState;
                if (((boolean[]) metadataRepo.mEmojiCharArray)[i] && ((boolean[]) metadataRepo.mRootNode)[i]) {
                    SampleQueue sampleQueue = this.sampleQueues[i];
                    synchronized (sampleQueue) {
                        z = sampleQueue.isLastSampleQueued;
                    }
                    if (z) {
                        continue;
                    } else {
                        SampleQueue sampleQueue2 = this.sampleQueues[i];
                        synchronized (sampleQueue2) {
                            j2 = sampleQueue2.largestQueuedTimestampUs;
                        }
                        j = Math.min(j, j2);
                    }
                }
            }
        } else {
            j = Long.MAX_VALUE;
        }
        if (j == Long.MAX_VALUE) {
            j = getLargestQueuedTimestampUs(false);
        }
        return j == Long.MIN_VALUE ? this.lastSeekPositionUs : j;
    }

    public final int getExtractedSamplesCount() {
        int i = 0;
        for (SampleQueue sampleQueue : this.sampleQueues) {
            i += sampleQueue.absoluteFirstIndex + sampleQueue.length;
        }
        return i;
    }

    public final long getLargestQueuedTimestampUs(boolean z) {
        long j;
        long j2 = Long.MIN_VALUE;
        for (int i = 0; i < this.sampleQueues.length; i++) {
            if (!z) {
                MetadataRepo metadataRepo = this.trackState;
                metadataRepo.getClass();
                if (!((boolean[]) metadataRepo.mRootNode)[i]) {
                    continue;
                }
            }
            SampleQueue sampleQueue = this.sampleQueues[i];
            synchronized (sampleQueue) {
                j = sampleQueue.largestQueuedTimestampUs;
            }
            j2 = Math.max(j2, j);
        }
        return j2;
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public final long getNextLoadPositionUs() {
        return getBufferedPositionUs();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final TrackGroupArray getTrackGroups() {
        assertPrepared();
        return (TrackGroupArray) this.trackState.mMetadataList;
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public final boolean isLoading() {
        boolean z;
        if (this.loader.isLoading()) {
            VorbisUtil$Mode vorbisUtil$Mode = this.loadCondition;
            synchronized (vorbisUtil$Mode) {
                z = vorbisUtil$Mode.blockFlag;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public final boolean isPendingReset() {
        return this.pendingResetPositionUs != -9223372036854775807L;
    }

    public final void maybeFinishPrepare() {
        long j;
        Format format;
        int i;
        Format format2;
        if (this.released || this.prepared || !this.sampleQueuesBuilt || this.seekMap == null) {
            return;
        }
        for (SampleQueue sampleQueue : this.sampleQueues) {
            synchronized (sampleQueue) {
                format2 = sampleQueue.upstreamFormatRequired ? null : sampleQueue.upstreamFormat;
            }
            if (format2 == null) {
                return;
            }
        }
        VorbisUtil$Mode vorbisUtil$Mode = this.loadCondition;
        synchronized (vorbisUtil$Mode) {
            vorbisUtil$Mode.blockFlag = false;
        }
        int length = this.sampleQueues.length;
        TrackGroup[] trackGroupArr = new TrackGroup[length];
        boolean[] zArr = new boolean[length];
        int i2 = 0;
        while (true) {
            j = this.singleSampleDurationUs;
            if (i2 >= length) {
                break;
            }
            SampleQueue sampleQueue2 = this.sampleQueues[i2];
            synchronized (sampleQueue2) {
                format = sampleQueue2.upstreamFormatRequired ? null : sampleQueue2.upstreamFormat;
            }
            format.getClass();
            String str = format.sampleMimeType;
            boolean equals = "audio".equals(MimeTypes.getTopLevelType(str));
            boolean z = equals || MimeTypes.isVideo(str);
            zArr[i2] = z;
            this.haveAudioVideoTracks |= z;
            this.isSingleSample = j != -9223372036854775807L && length == 1 && MimeTypes.isImage(str);
            IcyHeaders icyHeaders = this.icyHeaders;
            if (icyHeaders != null) {
                if (equals || this.sampleQueueTrackIds[i2].isIcyTrack) {
                    Metadata metadata = format.metadata;
                    Metadata metadata2 = metadata == null ? new Metadata(icyHeaders) : metadata.copyWithAppendedEntries(icyHeaders);
                    Format.Builder buildUpon = format.buildUpon();
                    buildUpon.metadata = metadata2;
                    format = new Format(buildUpon);
                }
                if (equals && format.averageBitrate == -1 && format.peakBitrate == -1 && (i = icyHeaders.bitrate) != -1) {
                    Format.Builder buildUpon2 = format.buildUpon();
                    buildUpon2.averageBitrate = i;
                    format = new Format(buildUpon2);
                }
            }
            int cryptoType = this.drmSessionManager.getCryptoType(format);
            Format.Builder buildUpon3 = format.buildUpon();
            buildUpon3.cryptoType = cryptoType;
            Format format3 = new Format(buildUpon3);
            trackGroupArr[i2] = new TrackGroup(Integer.toString(i2), format3);
            this.pendingInitialDiscontinuity = format3.hasPrerollSamples | this.pendingInitialDiscontinuity;
            i2++;
        }
        this.trackState = new MetadataRepo(new TrackGroupArray(trackGroupArr), zArr);
        if (this.isSingleSample && this.durationUs == -9223372036854775807L) {
            this.durationUs = j;
            this.seekMap = new ForwardingSeekMap(this.seekMap) { // from class: androidx.media3.exoplayer.source.ProgressiveMediaPeriod.1
                @Override // androidx.media3.extractor.ForwardingSeekMap, androidx.media3.extractor.SeekMap
                public final long getDurationUs() {
                    return ProgressiveMediaPeriod.this.durationUs;
                }
            };
        }
        this.listener.onSourceInfoRefreshed(this.durationUs, this.seekMap.isSeekable(), this.isLive);
        this.prepared = true;
        MediaPeriod.Callback callback = this.callback;
        callback.getClass();
        callback.onPrepared(this);
    }

    public final void maybeNotifyDownstreamFormat(int i) {
        assertPrepared();
        MetadataRepo metadataRepo = this.trackState;
        boolean[] zArr = (boolean[]) metadataRepo.mTypeface;
        if (zArr[i]) {
            return;
        }
        Format format = ((TrackGroupArray) metadataRepo.mMetadataList).get(i).formats[0];
        int trackType = MimeTypes.getTrackType(format.sampleMimeType);
        long j = this.lastSeekPositionUs;
        Splitter splitter = this.mediaSourceEventDispatcher;
        splitter.dispatchEvent(new MediaSessionStub$$ExternalSyntheticLambda1(splitter, 4, new MediaLoadData(trackType, format, Util.usToMs(j), -9223372036854775807L)));
        zArr[i] = true;
    }

    public final void maybeStartDeferredRetry(int i) {
        assertPrepared();
        boolean[] zArr = (boolean[]) this.trackState.mEmojiCharArray;
        if (this.pendingDeferredRetry && zArr[i] && !this.sampleQueues[i].isReady(false)) {
            this.pendingResetPositionUs = 0L;
            this.pendingDeferredRetry = false;
            this.notifyDiscontinuity = true;
            this.lastSeekPositionUs = 0L;
            this.extractedSamplesCountAtStartOfLoad = 0;
            for (SampleQueue sampleQueue : this.sampleQueues) {
                sampleQueue.reset(false);
            }
            MediaPeriod.Callback callback = this.callback;
            callback.getClass();
            callback.onContinueLoadingRequested(this);
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void maybeThrowPrepareError() {
        int minimumLoadableRetryCount;
        Loader loader;
        IOException iOException;
        try {
            minimumLoadableRetryCount = this.loadErrorHandlingPolicy.getMinimumLoadableRetryCount(this.dataType);
            loader = this.loader;
            iOException = loader.fatalError;
        } catch (IOException e) {
            if (!this.suppressPrepareError) {
                throw e;
            }
            Log.e("ProgressiveMediaPeriod", "Suppressing preparation error because suppressPrepareError=true", e);
            this.sampleQueuesBuilt = true;
            setSeekMap(new SeekMap.Unseekable(-9223372036854775807L));
        }
        if (iOException != null) {
            throw iOException;
        }
        Loader.LoadTask loadTask = loader.currentTask;
        if (loadTask != null) {
            if (minimumLoadableRetryCount == Integer.MIN_VALUE) {
                minimumLoadableRetryCount = loadTask.defaultMinRetryCount;
            }
            IOException iOException2 = loadTask.currentError;
            if (iOException2 != null && loadTask.errorCount > minimumLoadableRetryCount) {
                throw iOException2;
            }
        }
        if (this.loadingFinished && !this.prepared) {
            throw ParserException.createForMalformedContainer(null, "Loading finished before preparation is complete.");
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    public final void onLoadCanceled(Loader.Loadable loadable, boolean z) {
        ExtractingLoadable extractingLoadable = (ExtractingLoadable) loadable;
        Uri uri = extractingLoadable.dataSource.lastOpenedUri;
        LoadEventInfo loadEventInfo = new LoadEventInfo();
        this.loadErrorHandlingPolicy.getClass();
        long j = extractingLoadable.seekTimeUs;
        long j2 = this.durationUs;
        Splitter splitter = this.mediaSourceEventDispatcher;
        splitter.dispatchEvent(new MediaSourceEventListener$EventDispatcher$$ExternalSyntheticLambda1(splitter, loadEventInfo, new MediaLoadData(-1, null, Util.usToMs(j), Util.usToMs(j2)), 2));
        if (z) {
            return;
        }
        for (SampleQueue sampleQueue : this.sampleQueues) {
            sampleQueue.reset(false);
        }
        if (this.enabledTrackCount > 0) {
            MediaPeriod.Callback callback = this.callback;
            callback.getClass();
            callback.onContinueLoadingRequested(this);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    public final void onLoadCompleted(Loader.Loadable loadable) {
        SeekMap seekMap;
        ExtractingLoadable extractingLoadable = (ExtractingLoadable) loadable;
        if (this.durationUs == -9223372036854775807L && (seekMap = this.seekMap) != null) {
            boolean isSeekable = seekMap.isSeekable();
            long largestQueuedTimestampUs = getLargestQueuedTimestampUs(true);
            long j = largestQueuedTimestampUs == Long.MIN_VALUE ? 0L : largestQueuedTimestampUs + 10000;
            this.durationUs = j;
            this.listener.onSourceInfoRefreshed(j, isSeekable, this.isLive);
        }
        Uri uri = extractingLoadable.dataSource.lastOpenedUri;
        LoadEventInfo loadEventInfo = new LoadEventInfo();
        this.loadErrorHandlingPolicy.getClass();
        long j2 = extractingLoadable.seekTimeUs;
        long j3 = this.durationUs;
        Splitter splitter = this.mediaSourceEventDispatcher;
        splitter.dispatchEvent(new MediaSourceEventListener$EventDispatcher$$ExternalSyntheticLambda1(splitter, loadEventInfo, new MediaLoadData(-1, null, Util.usToMs(j2), Util.usToMs(j3)), 1));
        this.loadingFinished = true;
        MediaPeriod.Callback callback = this.callback;
        callback.getClass();
        callback.onContinueLoadingRequested(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005c  */
    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Loader.LoadErrorAction onLoadError(Loader.Loadable loadable, IOException iOException, int i) {
        long j;
        Loader.LoadErrorAction loadErrorAction;
        SeekMap seekMap;
        ExtractingLoadable extractingLoadable = (ExtractingLoadable) loadable;
        Uri uri = extractingLoadable.dataSource.lastOpenedUri;
        LoadEventInfo loadEventInfo = new LoadEventInfo();
        int i2 = Util.SDK_INT;
        this.loadErrorHandlingPolicy.getClass();
        if (!(iOException instanceof ParserException) && !(iOException instanceof FileNotFoundException) && !(iOException instanceof HttpDataSource$CleartextNotPermittedException) && !(iOException instanceof Loader.UnexpectedLoaderException)) {
            int i3 = DataSourceException.$r8$clinit;
            for (Throwable th = iOException; th != null; th = th.getCause()) {
                if (!(th instanceof DataSourceException) || ((DataSourceException) th).reason != 2008) {
                }
            }
            j = Math.min((i - 1) * 1000, 5000);
            if (j != -9223372036854775807L) {
                loadErrorAction = Loader.DONT_RETRY_FATAL;
            } else {
                int extractedSamplesCount = getExtractedSamplesCount();
                int i4 = extractedSamplesCount > this.extractedSamplesCountAtStartOfLoad ? 1 : 0;
                if (this.isLengthKnown || !((seekMap = this.seekMap) == null || seekMap.getDurationUs() == -9223372036854775807L)) {
                    this.extractedSamplesCountAtStartOfLoad = extractedSamplesCount;
                } else if (!this.prepared || suppressRead()) {
                    this.notifyDiscontinuity = this.prepared;
                    this.lastSeekPositionUs = 0L;
                    this.extractedSamplesCountAtStartOfLoad = 0;
                    for (SampleQueue sampleQueue : this.sampleQueues) {
                        sampleQueue.reset(false);
                    }
                    extractingLoadable.positionHolder.position = 0L;
                    extractingLoadable.seekTimeUs = 0L;
                    extractingLoadable.pendingExtractorSeek = true;
                    extractingLoadable.seenIcyMetadata = false;
                } else {
                    this.pendingDeferredRetry = true;
                    loadErrorAction = Loader.DONT_RETRY;
                }
                loadErrorAction = new Loader.LoadErrorAction(j, i4);
            }
            Loader.LoadErrorAction loadErrorAction2 = loadErrorAction;
            int i5 = loadErrorAction2.type;
            boolean z = !(i5 != 0 || i5 == 1);
            long j2 = extractingLoadable.seekTimeUs;
            long j3 = this.durationUs;
            Splitter splitter = this.mediaSourceEventDispatcher;
            splitter.dispatchEvent(new MediaSourceEventListener$EventDispatcher$$ExternalSyntheticLambda3(splitter, loadEventInfo, new MediaLoadData(-1, null, Util.usToMs(j2), Util.usToMs(j3)), iOException, z));
            return loadErrorAction2;
        }
        j = -9223372036854775807L;
        if (j != -9223372036854775807L) {
        }
        Loader.LoadErrorAction loadErrorAction22 = loadErrorAction;
        int i52 = loadErrorAction22.type;
        boolean z2 = !(i52 != 0 || i52 == 1);
        long j22 = extractingLoadable.seekTimeUs;
        long j32 = this.durationUs;
        Splitter splitter2 = this.mediaSourceEventDispatcher;
        splitter2.dispatchEvent(new MediaSourceEventListener$EventDispatcher$$ExternalSyntheticLambda3(splitter2, loadEventInfo, new MediaLoadData(-1, null, Util.usToMs(j22), Util.usToMs(j32)), iOException, z2));
        return loadErrorAction22;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void prepare(MediaPeriod.Callback callback, long j) {
        this.callback = callback;
        this.loadCondition.open();
        startLoading();
    }

    public final TrackOutput prepareTrackOutput(TrackId trackId) {
        int length = this.sampleQueues.length;
        for (int i = 0; i < length; i++) {
            if (trackId.equals(this.sampleQueueTrackIds[i])) {
                return this.sampleQueues[i];
            }
        }
        if (this.sampleQueuesBuilt) {
            Log.w("ProgressiveMediaPeriod", "Extractor added new track (id=" + trackId.id + ") after finishing tracks.");
            return new DiscardingTrackOutput();
        }
        DrmSessionManager drmSessionManager = this.drmSessionManager;
        drmSessionManager.getClass();
        SampleQueue sampleQueue = new SampleQueue(this.allocator, drmSessionManager, this.drmEventDispatcher);
        sampleQueue.upstreamFormatChangeListener = this;
        int i2 = length + 1;
        TrackId[] trackIdArr = (TrackId[]) Arrays.copyOf(this.sampleQueueTrackIds, i2);
        trackIdArr[length] = trackId;
        int i3 = Util.SDK_INT;
        this.sampleQueueTrackIds = trackIdArr;
        SampleQueue[] sampleQueueArr = (SampleQueue[]) Arrays.copyOf(this.sampleQueues, i2);
        sampleQueueArr[length] = sampleQueue;
        this.sampleQueues = sampleQueueArr;
        return sampleQueue;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long readDiscontinuity() {
        if (this.pendingInitialDiscontinuity) {
            this.pendingInitialDiscontinuity = false;
            return this.lastSeekPositionUs;
        }
        if (!this.notifyDiscontinuity) {
            return -9223372036854775807L;
        }
        if (!this.loadingFinished && getExtractedSamplesCount() <= this.extractedSamplesCountAtStartOfLoad) {
            return -9223372036854775807L;
        }
        this.notifyDiscontinuity = false;
        return this.lastSeekPositionUs;
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public final void reevaluateBuffer(long j) {
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public final void seekMap(SeekMap seekMap) {
        this.handler.post(new MediaLibrary$$ExternalSyntheticLambda5(this, 11, seekMap));
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long seekToUs(long j) {
        boolean seekTo;
        assertPrepared();
        boolean[] zArr = (boolean[]) this.trackState.mEmojiCharArray;
        if (!this.seekMap.isSeekable()) {
            j = 0;
        }
        this.notifyDiscontinuity = false;
        boolean z = true;
        boolean z2 = this.lastSeekPositionUs == j;
        this.lastSeekPositionUs = j;
        if (isPendingReset()) {
            this.pendingResetPositionUs = j;
            return j;
        }
        if (this.dataType != 7 && (this.loadingFinished || this.loader.isLoading())) {
            int length = this.sampleQueues.length;
            for (int i = 0; i < length; i++) {
                SampleQueue sampleQueue = this.sampleQueues[i];
                int i2 = sampleQueue.absoluteFirstIndex;
                if (sampleQueue.readPosition + i2 != 0 || !z2) {
                    if (this.isSingleSample) {
                        synchronized (sampleQueue) {
                            synchronized (sampleQueue) {
                                sampleQueue.readPosition = 0;
                                SampleDataQueue sampleDataQueue = sampleQueue.sampleDataQueue;
                                sampleDataQueue.readAllocationNode = sampleDataQueue.firstAllocationNode;
                            }
                        }
                        int i3 = sampleQueue.absoluteFirstIndex;
                        if (i2 >= i3 && i2 <= sampleQueue.length + i3) {
                            sampleQueue.startTimeUs = Long.MIN_VALUE;
                            sampleQueue.readPosition = i2 - i3;
                            seekTo = true;
                        }
                        seekTo = false;
                    } else {
                        seekTo = sampleQueue.seekTo(j, false);
                    }
                    if (!seekTo && (zArr[i] || !this.haveAudioVideoTracks)) {
                        z = false;
                        break;
                    }
                }
            }
            if (z) {
                return j;
            }
        }
        this.pendingDeferredRetry = false;
        this.pendingResetPositionUs = j;
        this.loadingFinished = false;
        this.pendingInitialDiscontinuity = false;
        if (this.loader.isLoading()) {
            for (SampleQueue sampleQueue2 : this.sampleQueues) {
                sampleQueue2.discardToEnd();
            }
            Loader.LoadTask loadTask = this.loader.currentTask;
            Log.checkStateNotNull(loadTask);
            loadTask.cancel(false);
        } else {
            this.loader.fatalError = null;
            for (SampleQueue sampleQueue3 : this.sampleQueues) {
                sampleQueue3.reset(false);
            }
        }
        return j;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long selectTracks(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
        ExoTrackSelection exoTrackSelection;
        assertPrepared();
        MetadataRepo metadataRepo = this.trackState;
        TrackGroupArray trackGroupArray = (TrackGroupArray) metadataRepo.mMetadataList;
        boolean[] zArr3 = (boolean[]) metadataRepo.mRootNode;
        int i = this.enabledTrackCount;
        for (int i2 = 0; i2 < exoTrackSelectionArr.length; i2++) {
            SampleStream sampleStream = sampleStreamArr[i2];
            if (sampleStream != null && (exoTrackSelectionArr[i2] == null || !zArr[i2])) {
                int i3 = ((SampleStreamImpl) sampleStream).track;
                Log.checkState(zArr3[i3]);
                this.enabledTrackCount--;
                zArr3[i3] = false;
                sampleStreamArr[i2] = null;
            }
        }
        boolean z = !this.seenFirstTrackSelection ? j == 0 || this.isSingleSample : i != 0;
        for (int i4 = 0; i4 < exoTrackSelectionArr.length; i4++) {
            if (sampleStreamArr[i4] == null && (exoTrackSelection = exoTrackSelectionArr[i4]) != null) {
                Log.checkState(exoTrackSelection.length() == 1);
                Log.checkState(exoTrackSelection.getIndexInTrackGroup(0) == 0);
                int indexOf = trackGroupArray.trackGroups.indexOf(exoTrackSelection.getTrackGroup());
                if (indexOf < 0) {
                    indexOf = -1;
                }
                Log.checkState(!zArr3[indexOf]);
                this.enabledTrackCount++;
                zArr3[indexOf] = true;
                this.pendingInitialDiscontinuity = exoTrackSelection.getSelectedFormat().hasPrerollSamples | this.pendingInitialDiscontinuity;
                sampleStreamArr[i4] = new SampleStreamImpl(indexOf);
                zArr2[i4] = true;
                if (!z) {
                    SampleQueue sampleQueue = this.sampleQueues[indexOf];
                    z = (sampleQueue.absoluteFirstIndex + sampleQueue.readPosition == 0 || sampleQueue.seekTo(j, true)) ? false : true;
                }
            }
        }
        if (this.enabledTrackCount == 0) {
            this.pendingDeferredRetry = false;
            this.notifyDiscontinuity = false;
            this.pendingInitialDiscontinuity = false;
            Loader loader = this.loader;
            if (loader.isLoading()) {
                for (SampleQueue sampleQueue2 : this.sampleQueues) {
                    sampleQueue2.discardToEnd();
                }
                Loader.LoadTask loadTask = loader.currentTask;
                Log.checkStateNotNull(loadTask);
                loadTask.cancel(false);
            } else {
                this.loadingFinished = false;
                for (SampleQueue sampleQueue3 : this.sampleQueues) {
                    sampleQueue3.reset(false);
                }
            }
        } else if (z) {
            j = seekToUs(j);
            for (int i5 = 0; i5 < sampleStreamArr.length; i5++) {
                if (sampleStreamArr[i5] != null) {
                    zArr2[i5] = true;
                }
            }
        }
        this.seenFirstTrackSelection = true;
        return j;
    }

    public final void setSeekMap(SeekMap seekMap) {
        this.seekMap = this.icyHeaders == null ? seekMap : new SeekMap.Unseekable(-9223372036854775807L);
        this.durationUs = seekMap.getDurationUs();
        boolean z = !this.isLengthKnown && seekMap.getDurationUs() == -9223372036854775807L;
        this.isLive = z;
        this.dataType = z ? 7 : 1;
        if (this.prepared) {
            this.listener.onSourceInfoRefreshed(this.durationUs, seekMap.isSeekable(), this.isLive);
        } else {
            maybeFinishPrepare();
        }
    }

    public final void startLoading() {
        ExtractingLoadable extractingLoadable = new ExtractingLoadable(this.uri, this.dataSource, this.progressiveMediaExtractor, this, this.loadCondition);
        if (this.prepared) {
            Log.checkState(isPendingReset());
            long j = this.durationUs;
            if (j != -9223372036854775807L && this.pendingResetPositionUs > j) {
                this.loadingFinished = true;
                this.pendingResetPositionUs = -9223372036854775807L;
                return;
            }
            SeekMap seekMap = this.seekMap;
            seekMap.getClass();
            long j2 = seekMap.getSeekPoints(this.pendingResetPositionUs).first.position;
            long j3 = this.pendingResetPositionUs;
            extractingLoadable.positionHolder.position = j2;
            extractingLoadable.seekTimeUs = j3;
            extractingLoadable.pendingExtractorSeek = true;
            extractingLoadable.seenIcyMetadata = false;
            for (SampleQueue sampleQueue : this.sampleQueues) {
                sampleQueue.startTimeUs = this.pendingResetPositionUs;
            }
            this.pendingResetPositionUs = -9223372036854775807L;
        }
        this.extractedSamplesCountAtStartOfLoad = getExtractedSamplesCount();
        int minimumLoadableRetryCount = this.loadErrorHandlingPolicy.getMinimumLoadableRetryCount(this.dataType);
        Loader loader = this.loader;
        loader.getClass();
        Looper myLooper = Looper.myLooper();
        Log.checkStateNotNull(myLooper);
        loader.fatalError = null;
        Loader.LoadTask loadTask = loader.new LoadTask(myLooper, extractingLoadable, this, minimumLoadableRetryCount, SystemClock.elapsedRealtime());
        Log.checkState(loader.currentTask == null);
        loader.currentTask = loadTask;
        SystemClock.elapsedRealtime();
        loadTask.callback.getClass();
        loadTask.currentError = null;
        Loader.LoadTask loadTask2 = loader.currentTask;
        loadTask2.getClass();
        loader.downloadExecutor.execute(loadTask2);
        LoadEventInfo loadEventInfo = new LoadEventInfo(extractingLoadable.dataSpec);
        long j4 = extractingLoadable.seekTimeUs;
        long j5 = this.durationUs;
        Splitter splitter = this.mediaSourceEventDispatcher;
        splitter.dispatchEvent(new MediaSourceEventListener$EventDispatcher$$ExternalSyntheticLambda1(splitter, loadEventInfo, new MediaLoadData(-1, null, Util.usToMs(j4), Util.usToMs(j5)), 0));
    }

    public final boolean suppressRead() {
        return this.notifyDiscontinuity || isPendingReset();
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public final TrackOutput track(int i, int i2) {
        return prepareTrackOutput(new TrackId(i, false));
    }
}
