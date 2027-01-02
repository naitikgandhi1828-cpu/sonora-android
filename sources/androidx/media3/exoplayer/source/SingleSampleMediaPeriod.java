package androidx.media3.exoplayer.source;

import android.net.Uri;
import android.os.Looper;
import android.os.SystemClock;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.common.Format;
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
import androidx.media3.datasource.TransferListener;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.exoplayer.upstream.Loader.LoadTask;
import androidx.media3.session.MediaSessionStub$$ExternalSyntheticLambda1;
import com.google.common.base.Splitter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import okio.Path;

/* loaded from: classes.dex */
public final class SingleSampleMediaPeriod implements MediaPeriod, Loader.Callback {
    public final DataSource.Factory dataSourceFactory;
    public final DataSpec dataSpec;
    public final long durationUs;
    public final Splitter eventDispatcher;
    public final Format format;
    public final Path.Companion loadErrorHandlingPolicy;
    public boolean loadingFinished;
    public byte[] sampleData;
    public int sampleSize;
    public final TrackGroupArray tracks;
    public final TransferListener transferListener;
    public final boolean treatLoadErrorsAsEndOfStream;
    public final ArrayList sampleStreams = new ArrayList();
    public final Loader loader = new Loader("SingleSampleMediaPeriod");

    public final class SampleStreamImpl implements SampleStream {
        public boolean notifiedDownstreamFormat;
        public int streamState;

        public SampleStreamImpl() {
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final boolean isReady() {
            return SingleSampleMediaPeriod.this.loadingFinished;
        }

        public final void maybeNotifyDownstreamFormat() {
            if (this.notifiedDownstreamFormat) {
                return;
            }
            SingleSampleMediaPeriod singleSampleMediaPeriod = SingleSampleMediaPeriod.this;
            Splitter splitter = singleSampleMediaPeriod.eventDispatcher;
            int i = 4;
            splitter.dispatchEvent(new MediaSessionStub$$ExternalSyntheticLambda1(splitter, i, new MediaLoadData(MimeTypes.getTrackType(singleSampleMediaPeriod.format.sampleMimeType), singleSampleMediaPeriod.format, Util.usToMs(0L), -9223372036854775807L)));
            this.notifiedDownstreamFormat = true;
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final void maybeThrowError() {
            IOException iOException;
            SingleSampleMediaPeriod singleSampleMediaPeriod = SingleSampleMediaPeriod.this;
            if (singleSampleMediaPeriod.treatLoadErrorsAsEndOfStream) {
                return;
            }
            Loader loader = singleSampleMediaPeriod.loader;
            IOException iOException2 = loader.fatalError;
            if (iOException2 != null) {
                throw iOException2;
            }
            Loader.LoadTask loadTask = loader.currentTask;
            if (loadTask != null && (iOException = loadTask.currentError) != null && loadTask.errorCount > loadTask.defaultMinRetryCount) {
                throw iOException;
            }
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final int readData(LoaderManagerImpl loaderManagerImpl, DecoderInputBuffer decoderInputBuffer, int i) {
            maybeNotifyDownstreamFormat();
            SingleSampleMediaPeriod singleSampleMediaPeriod = SingleSampleMediaPeriod.this;
            boolean z = singleSampleMediaPeriod.loadingFinished;
            if (z && singleSampleMediaPeriod.sampleData == null) {
                this.streamState = 2;
            }
            int i2 = this.streamState;
            if (i2 == 2) {
                decoderInputBuffer.addFlag(4);
                return -4;
            }
            if ((i & 2) != 0 || i2 == 0) {
                loaderManagerImpl.mLoaderViewModel = singleSampleMediaPeriod.format;
                this.streamState = 1;
                return -5;
            }
            if (!z) {
                return -3;
            }
            singleSampleMediaPeriod.sampleData.getClass();
            decoderInputBuffer.addFlag(1);
            decoderInputBuffer.timeUs = 0L;
            if ((i & 4) == 0) {
                decoderInputBuffer.ensureSpaceForWrite(singleSampleMediaPeriod.sampleSize);
                decoderInputBuffer.data.put(singleSampleMediaPeriod.sampleData, 0, singleSampleMediaPeriod.sampleSize);
            }
            if ((i & 1) == 0) {
                this.streamState = 2;
            }
            return -4;
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final int skipData(long j) {
            maybeNotifyDownstreamFormat();
            if (j <= 0 || this.streamState == 2) {
                return 0;
            }
            this.streamState = 2;
            return 1;
        }
    }

    public final class SourceLoadable implements Loader.Loadable {
        public final StatsDataSource dataSource;
        public final DataSpec dataSpec;
        public byte[] sampleData;

        public SourceLoadable(DataSpec dataSpec, DataSource dataSource) {
            LoadEventInfo.idSource.getAndIncrement();
            this.dataSpec = dataSpec;
            this.dataSource = new StatsDataSource(dataSource);
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
        public final void cancelLoad() {
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
        public final void load() {
            StatsDataSource statsDataSource = this.dataSource;
            statsDataSource.bytesRead = 0L;
            try {
                statsDataSource.open(this.dataSpec);
                int i = 0;
                while (i != -1) {
                    int i2 = (int) statsDataSource.bytesRead;
                    byte[] bArr = this.sampleData;
                    if (bArr == null) {
                        this.sampleData = new byte[1024];
                    } else if (i2 == bArr.length) {
                        this.sampleData = Arrays.copyOf(bArr, bArr.length * 2);
                    }
                    byte[] bArr2 = this.sampleData;
                    i = statsDataSource.read(bArr2, i2, bArr2.length - i2);
                }
                try {
                    statsDataSource.close();
                } catch (IOException unused) {
                }
            } catch (Throwable th) {
                try {
                    statsDataSource.close();
                } catch (IOException unused2) {
                }
                throw th;
            }
        }
    }

    public SingleSampleMediaPeriod(DataSpec dataSpec, DataSource.Factory factory, TransferListener transferListener, Format format, long j, Path.Companion companion, Splitter splitter, boolean z) {
        this.dataSpec = dataSpec;
        this.dataSourceFactory = factory;
        this.transferListener = transferListener;
        this.format = format;
        this.durationUs = j;
        this.loadErrorHandlingPolicy = companion;
        this.eventDispatcher = splitter;
        this.treatLoadErrorsAsEndOfStream = z;
        this.tracks = new TrackGroupArray(new TrackGroup("", format));
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public final boolean continueLoading(LoadingInfo loadingInfo) {
        if (!this.loadingFinished) {
            Loader loader = this.loader;
            if (!loader.isLoading() && loader.fatalError == null) {
                DataSource createDataSource = this.dataSourceFactory.createDataSource();
                TransferListener transferListener = this.transferListener;
                if (transferListener != null) {
                    createDataSource.addTransferListener(transferListener);
                }
                DataSpec dataSpec = this.dataSpec;
                SourceLoadable sourceLoadable = new SourceLoadable(dataSpec, createDataSource);
                this.loadErrorHandlingPolicy.getClass();
                Looper myLooper = Looper.myLooper();
                Log.checkStateNotNull(myLooper);
                loader.fatalError = null;
                Loader.LoadTask loadTask = loader.new LoadTask(myLooper, sourceLoadable, this, 3, SystemClock.elapsedRealtime());
                Log.checkState(loader.currentTask == null);
                loader.currentTask = loadTask;
                SystemClock.elapsedRealtime();
                loadTask.callback.getClass();
                loadTask.currentError = null;
                Loader.LoadTask loadTask2 = loader.currentTask;
                loadTask2.getClass();
                loader.downloadExecutor.execute(loadTask2);
                LoadEventInfo loadEventInfo = new LoadEventInfo(dataSpec);
                Splitter splitter = this.eventDispatcher;
                splitter.dispatchEvent(new MediaSourceEventListener$EventDispatcher$$ExternalSyntheticLambda1(splitter, loadEventInfo, new MediaLoadData(-1, this.format, Util.usToMs(0L), Util.usToMs(this.durationUs)), 0));
                return true;
            }
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void discardBuffer(long j) {
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long getAdjustedSeekPositionUs(long j, SeekParameters seekParameters) {
        return j;
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public final long getBufferedPositionUs() {
        return this.loadingFinished ? Long.MIN_VALUE : 0L;
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public final long getNextLoadPositionUs() {
        return (this.loadingFinished || this.loader.isLoading()) ? Long.MIN_VALUE : 0L;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final TrackGroupArray getTrackGroups() {
        return this.tracks;
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public final boolean isLoading() {
        return this.loader.isLoading();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void maybeThrowPrepareError() {
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    public final void onLoadCanceled(Loader.Loadable loadable, boolean z) {
        Uri uri = ((SourceLoadable) loadable).dataSource.lastOpenedUri;
        LoadEventInfo loadEventInfo = new LoadEventInfo();
        this.loadErrorHandlingPolicy.getClass();
        Splitter splitter = this.eventDispatcher;
        splitter.dispatchEvent(new MediaSourceEventListener$EventDispatcher$$ExternalSyntheticLambda1(splitter, loadEventInfo, new MediaLoadData(-1, null, Util.usToMs(0L), Util.usToMs(this.durationUs)), 2));
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    public final void onLoadCompleted(Loader.Loadable loadable) {
        SourceLoadable sourceLoadable = (SourceLoadable) loadable;
        this.sampleSize = (int) sourceLoadable.dataSource.bytesRead;
        byte[] bArr = sourceLoadable.sampleData;
        bArr.getClass();
        this.sampleData = bArr;
        this.loadingFinished = true;
        Uri uri = sourceLoadable.dataSource.lastOpenedUri;
        LoadEventInfo loadEventInfo = new LoadEventInfo();
        this.loadErrorHandlingPolicy.getClass();
        Splitter splitter = this.eventDispatcher;
        splitter.dispatchEvent(new MediaSourceEventListener$EventDispatcher$$ExternalSyntheticLambda1(splitter, loadEventInfo, new MediaLoadData(-1, this.format, Util.usToMs(0L), Util.usToMs(this.durationUs)), 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007c  */
    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Loader.LoadErrorAction onLoadError(Loader.Loadable loadable, IOException iOException, int i) {
        long j;
        Loader.LoadErrorAction loadErrorAction;
        Uri uri = ((SourceLoadable) loadable).dataSource.lastOpenedUri;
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
            boolean z = j != -9223372036854775807L || i >= 3;
            if (this.treatLoadErrorsAsEndOfStream || !z) {
                loadErrorAction = j == -9223372036854775807L ? new Loader.LoadErrorAction(j, 0) : Loader.DONT_RETRY_FATAL;
            } else {
                Log.w("SingleSampleMediaPeriod", "Loading failed, treating as end-of-stream.", iOException);
                this.loadingFinished = true;
                loadErrorAction = Loader.DONT_RETRY;
            }
            Loader.LoadErrorAction loadErrorAction2 = loadErrorAction;
            int i4 = loadErrorAction2.type;
            boolean z2 = i4 != 0 || i4 == 1;
            Splitter splitter = this.eventDispatcher;
            splitter.dispatchEvent(new MediaSourceEventListener$EventDispatcher$$ExternalSyntheticLambda3(splitter, loadEventInfo, new MediaLoadData(-1, this.format, Util.usToMs(0L), Util.usToMs(this.durationUs)), iOException, !z2));
            return loadErrorAction2;
        }
        j = -9223372036854775807L;
        if (j != -9223372036854775807L) {
        }
        if (this.treatLoadErrorsAsEndOfStream) {
        }
        if (j == -9223372036854775807L) {
        }
        Loader.LoadErrorAction loadErrorAction22 = loadErrorAction;
        int i42 = loadErrorAction22.type;
        if (i42 != 0) {
        }
        Splitter splitter2 = this.eventDispatcher;
        splitter2.dispatchEvent(new MediaSourceEventListener$EventDispatcher$$ExternalSyntheticLambda3(splitter2, loadEventInfo, new MediaLoadData(-1, this.format, Util.usToMs(0L), Util.usToMs(this.durationUs)), iOException, !z2));
        return loadErrorAction22;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void prepare(MediaPeriod.Callback callback, long j) {
        callback.onPrepared(this);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long readDiscontinuity() {
        return -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public final void reevaluateBuffer(long j) {
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long seekToUs(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.sampleStreams;
            if (i >= arrayList.size()) {
                return j;
            }
            SampleStreamImpl sampleStreamImpl = (SampleStreamImpl) arrayList.get(i);
            if (sampleStreamImpl.streamState == 2) {
                sampleStreamImpl.streamState = 1;
            }
            i++;
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long selectTracks(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
        for (int i = 0; i < exoTrackSelectionArr.length; i++) {
            SampleStream sampleStream = sampleStreamArr[i];
            ArrayList arrayList = this.sampleStreams;
            if (sampleStream != null && (exoTrackSelectionArr[i] == null || !zArr[i])) {
                arrayList.remove(sampleStream);
                sampleStreamArr[i] = null;
            }
            if (sampleStreamArr[i] == null && exoTrackSelectionArr[i] != null) {
                SampleStreamImpl sampleStreamImpl = new SampleStreamImpl();
                arrayList.add(sampleStreamImpl);
                sampleStreamArr[i] = sampleStreamImpl;
                zArr2[i] = true;
            }
        }
        return j;
    }
}
