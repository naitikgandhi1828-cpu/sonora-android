package androidx.media3.session;

import android.graphics.Point;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.PlaybackStateEvent;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.material3.FabPlacement;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.common.C;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.FlagSet;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Rating;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.TrackSelectionOverride;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.NetworkTypeObserver;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.FileDataSource;
import androidx.media3.datasource.HttpDataSource$HttpDataSourceException;
import androidx.media3.datasource.HttpDataSource$InvalidContentTypeException;
import androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import androidx.media3.datasource.UdpDataSource;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector;
import androidx.media3.exoplayer.analytics.DefaultPlaybackSessionManager;
import androidx.media3.exoplayer.analytics.MediaMetricsListener;
import androidx.media3.exoplayer.analytics.MediaMetricsListener$$ExternalSyntheticApiModelOutline1;
import androidx.media3.exoplayer.audio.AudioCapabilities$$ExternalSyntheticApiModelOutline0;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.UnsupportedDrmException;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer;
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSource$MediaPeriodId;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.jpeg.JpegExtractor;
import androidx.media3.extractor.text.SubtitleExtractor;
import androidx.media3.session.MediaControllerImplBase;
import androidx.media3.session.MediaControllerStub;
import androidx.media3.session.MediaNotificationManager;
import androidx.media3.session.MediaSessionLegacyStub;
import androidx.media3.session.MediaSessionStub;
import androidx.media3.session.PlayerInfo;
import androidx.media3.session.legacy.MediaDescriptionCompat;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.util.concurrent.ImmediateFuture;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.Objects;
import java.util.UUID;
import okio.Path;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaSessionStub$$ExternalSyntheticLambda1 implements ListenerSet.IterationFinishedEvent, ListenerSet.Event, ExtractorsFactory, Consumer, DefaultTrackSelector.TrackInfo.Factory, MediaControllerImplBase.RemoteSessionTask, MediaControllerStub.ControllerTask, MediaSessionLegacyStub.SessionTask, MediaSessionStub.SessionTask {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ MediaSessionStub$$ExternalSyntheticLambda1(Object obj, int i, Object obj2) {
        this.$r8$classId = i;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                PlayerWrapper playerWrapper = (PlayerWrapper) obj;
                MediaSessionStub mediaSessionStub = (MediaSessionStub) this.f$0;
                mediaSessionStub.getClass();
                TrackSelectionParameters trackSelectionParameters = (TrackSelectionParameters) this.f$1;
                ImmutableMap immutableMap = trackSelectionParameters.overrides;
                if (!immutableMap.isEmpty()) {
                    TrackSelectionParameters.Builder clearOverrides = trackSelectionParameters.buildUpon().clearOverrides();
                    UnmodifiableIterator it = immutableMap.values().iterator();
                    while (it.hasNext()) {
                        TrackSelectionOverride trackSelectionOverride = (TrackSelectionOverride) it.next();
                        TrackGroup trackGroup = (TrackGroup) mediaSessionStub.trackGroupIdMap.inverse.get(trackSelectionOverride.mediaTrackGroup.id);
                        if (trackGroup == null || trackSelectionOverride.mediaTrackGroup.length != trackGroup.length) {
                            clearOverrides.addOverride(trackSelectionOverride);
                        } else {
                            clearOverrides.addOverride(new TrackSelectionOverride(trackGroup, trackSelectionOverride.trackIndices));
                        }
                    }
                    trackSelectionParameters = clearOverrides.build();
                }
                playerWrapper.setTrackSelectionParameters(trackSelectionParameters);
                break;
            case 4:
                Splitter splitter = (Splitter) this.f$0;
                ((MediaSourceEventListener) obj).onDownstreamFormatChanged(splitter.limit, (MediaSource$MediaPeriodId) splitter.trimmer, (MediaLoadData) this.f$1);
                break;
            default:
                MediaLibrarySessionImpl mediaLibrarySessionImpl = (MediaLibrarySessionImpl) ((MediaSessionStub) this.f$0).sessionImpl.get();
                if (mediaLibrarySessionImpl != null && !mediaLibrarySessionImpl.isReleased()) {
                    mediaLibrarySessionImpl.handleMediaControllerPlayRequest((MediaSession$ControllerInfo) this.f$1, false);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0085  */
    @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo.Factory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public RegularImmutableList create(int i, TrackGroup trackGroup, int[] iArr) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        Point point;
        int i7;
        int i8;
        switch (this.$r8$classId) {
            case OffsetKt.Right /* 5 */:
                int i9 = ((int[]) this.f$1)[i];
                DefaultTrackSelector.Parameters parameters = (DefaultTrackSelector.Parameters) this.f$0;
                int i10 = parameters.viewportWidth;
                int i11 = Integer.MAX_VALUE;
                if (i10 == Integer.MAX_VALUE || (i3 = parameters.viewportHeight) == Integer.MAX_VALUE) {
                    i2 = Integer.MAX_VALUE;
                } else {
                    int i12 = Integer.MAX_VALUE;
                    for (int i13 = 0; i13 < trackGroup.length; i13++) {
                        Format format = trackGroup.formats[i13];
                        int i14 = format.width;
                        if (i14 > 0 && (i4 = format.height) > 0) {
                            if (parameters.viewportOrientationMayChange) {
                                if ((i14 > i4) != (i10 > i3)) {
                                    i6 = i10;
                                    i5 = i3;
                                    int i15 = i14 * i6;
                                    int i16 = i4 * i5;
                                    point = i15 < i16 ? new Point(i5, Util.ceilDivide(i16, i14)) : new Point(Util.ceilDivide(i15, i4), i6);
                                    i7 = format.width;
                                    i8 = i7 * i4;
                                    if (i7 >= ((int) (point.x * 0.98f)) && i4 >= ((int) (point.y * 0.98f)) && i8 < i12) {
                                        i12 = i8;
                                    }
                                }
                            }
                            i5 = i10;
                            i6 = i3;
                            int i152 = i14 * i6;
                            int i162 = i4 * i5;
                            if (i152 < i162) {
                            }
                            i7 = format.width;
                            i8 = i7 * i4;
                            if (i7 >= ((int) (point.x * 0.98f))) {
                                i12 = i8;
                            }
                        }
                    }
                    i2 = i12;
                }
                ImmutableList.Builder builder = ImmutableList.builder();
                int i17 = 0;
                while (i17 < trackGroup.length) {
                    int pixelCount = trackGroup.formats[i17].getPixelCount();
                    builder.add(new DefaultTrackSelector.VideoTrackInfo(i, trackGroup, i17, parameters, iArr[i17], i9, i2 == i11 || (pixelCount != -1 && pixelCount <= i2)));
                    i17++;
                    i11 = Integer.MAX_VALUE;
                }
                return builder.build();
            default:
                ImmutableList.Builder builder2 = ImmutableList.builder();
                for (int i18 = 0; i18 < trackGroup.length; i18++) {
                    builder2.add(new DefaultTrackSelector.TextTrackInfo(i, trackGroup, i18, (DefaultTrackSelector.Parameters) this.f$0, iArr[i18], (String) this.f$1));
                }
                return builder2.build();
        }
    }

    @Override // androidx.media3.extractor.ExtractorsFactory
    public Extractor[] createExtractors() {
        DefaultMediaSourceFactory defaultMediaSourceFactory = (DefaultMediaSourceFactory) this.f$0;
        Path.Companion companion = defaultMediaSourceFactory.subtitleParserFactory;
        Format format = (Format) this.f$1;
        return new Extractor[]{companion.supportsFormat(format) ? new SubtitleExtractor(defaultMediaSourceFactory.subtitleParserFactory.create(format), format) : new JpegExtractor(format)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x05cc  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x05ed  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x05f5  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x060f  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0666  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x068e  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x06da A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x05fa  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x05b3  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x05b9  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x05bb  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x05be  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x05c0  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x05c4  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x05c7  */
    /* JADX WARN: Type inference failed for: r13v19, types: [androidx.media3.common.Format, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    @Override // androidx.media3.common.util.ListenerSet.IterationFinishedEvent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void invoke(Object obj, FlagSet flagSet) {
        int i;
        boolean z;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        FabPlacement fabPlacement;
        FabPlacement fabPlacement2;
        char c;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        PlaybackErrorEvent.Builder timeSinceCreatedMillis;
        PlaybackErrorEvent.Builder errorCode;
        PlaybackErrorEvent.Builder subErrorCode;
        PlaybackErrorEvent.Builder exception;
        PlaybackErrorEvent build;
        int i12;
        int i13;
        Format format;
        int i14;
        int i15;
        int i16;
        boolean z2;
        MediaMetricsListener mediaMetricsListener;
        PlaybackStateEvent.Builder state;
        PlaybackStateEvent.Builder timeSinceCreatedMillis2;
        PlaybackStateEvent build2;
        NetworkEvent.Builder networkType;
        NetworkEvent.Builder timeSinceCreatedMillis3;
        NetworkEvent build3;
        Format format2;
        DrmInitData drmInitData;
        int i17;
        int i18 = 1;
        DefaultAnalyticsCollector defaultAnalyticsCollector = (DefaultAnalyticsCollector) this.f$0;
        Player player = (Player) this.f$1;
        MediaMetricsListener mediaMetricsListener2 = (MediaMetricsListener) obj;
        SparseArray sparseArray = defaultAnalyticsCollector.eventTimes;
        SparseArray sparseArray2 = new SparseArray(flagSet.flags.size());
        for (int i19 = 0; i19 < flagSet.flags.size(); i19++) {
            int i20 = flagSet.get(i19);
            AnalyticsListener$EventTime analyticsListener$EventTime = (AnalyticsListener$EventTime) sparseArray.get(i20);
            analyticsListener$EventTime.getClass();
            sparseArray2.append(i20, analyticsListener$EventTime);
        }
        mediaMetricsListener2.getClass();
        if (flagSet.flags.size() == 0) {
            return;
        }
        for (int i21 = 0; i21 < flagSet.flags.size(); i21++) {
            int i22 = flagSet.get(i21);
            AnalyticsListener$EventTime analyticsListener$EventTime2 = (AnalyticsListener$EventTime) sparseArray2.get(i22);
            analyticsListener$EventTime2.getClass();
            if (i22 == 0) {
                DefaultPlaybackSessionManager defaultPlaybackSessionManager = mediaMetricsListener2.sessionManager;
                synchronized (defaultPlaybackSessionManager) {
                    try {
                        defaultPlaybackSessionManager.listener.getClass();
                        Timeline timeline = defaultPlaybackSessionManager.currentTimeline;
                        defaultPlaybackSessionManager.currentTimeline = analyticsListener$EventTime2.timeline;
                        Iterator it = defaultPlaybackSessionManager.sessions.values().iterator();
                        while (it.hasNext()) {
                            DefaultPlaybackSessionManager.SessionDescriptor sessionDescriptor = (DefaultPlaybackSessionManager.SessionDescriptor) it.next();
                            if (sessionDescriptor.tryResolvingToNewTimeline(timeline, defaultPlaybackSessionManager.currentTimeline) && !sessionDescriptor.isFinishedAtEventTime(analyticsListener$EventTime2)) {
                            }
                            it.remove();
                            if (sessionDescriptor.isCreated) {
                                if (sessionDescriptor.sessionId.equals(defaultPlaybackSessionManager.currentSessionId)) {
                                    defaultPlaybackSessionManager.clearCurrentSession(sessionDescriptor);
                                }
                                defaultPlaybackSessionManager.listener.onSessionFinished(analyticsListener$EventTime2, sessionDescriptor.sessionId);
                            }
                        }
                        defaultPlaybackSessionManager.updateCurrentSession(analyticsListener$EventTime2);
                    } finally {
                    }
                }
            } else if (i22 == 11) {
                DefaultPlaybackSessionManager defaultPlaybackSessionManager2 = mediaMetricsListener2.sessionManager;
                int i23 = mediaMetricsListener2.discontinuityReason;
                synchronized (defaultPlaybackSessionManager2) {
                    try {
                        defaultPlaybackSessionManager2.listener.getClass();
                        boolean z3 = i23 == 0;
                        Iterator it2 = defaultPlaybackSessionManager2.sessions.values().iterator();
                        while (it2.hasNext()) {
                            DefaultPlaybackSessionManager.SessionDescriptor sessionDescriptor2 = (DefaultPlaybackSessionManager.SessionDescriptor) it2.next();
                            if (sessionDescriptor2.isFinishedAtEventTime(analyticsListener$EventTime2)) {
                                it2.remove();
                                if (sessionDescriptor2.isCreated) {
                                    boolean equals = sessionDescriptor2.sessionId.equals(defaultPlaybackSessionManager2.currentSessionId);
                                    if (z3 && equals) {
                                        boolean z4 = sessionDescriptor2.isActive;
                                    }
                                    if (equals) {
                                        defaultPlaybackSessionManager2.clearCurrentSession(sessionDescriptor2);
                                    }
                                    defaultPlaybackSessionManager2.listener.onSessionFinished(analyticsListener$EventTime2, sessionDescriptor2.sessionId);
                                }
                            }
                        }
                        defaultPlaybackSessionManager2.updateCurrentSession(analyticsListener$EventTime2);
                    } finally {
                    }
                }
            } else {
                mediaMetricsListener2.sessionManager.updateSessions(analyticsListener$EventTime2);
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (flagSet.flags.get(0)) {
            AnalyticsListener$EventTime analyticsListener$EventTime3 = (AnalyticsListener$EventTime) sparseArray2.get(0);
            analyticsListener$EventTime3.getClass();
            if (mediaMetricsListener2.metricsBuilder != null) {
                mediaMetricsListener2.maybeUpdateTimelineMetadata(analyticsListener$EventTime3.timeline, analyticsListener$EventTime3.mediaPeriodId);
            }
        }
        if (flagSet.flags.get(2) && mediaMetricsListener2.metricsBuilder != null) {
            ImmutableList.Itr listIterator = player.getCurrentTracks().groups.listIterator(0);
            loop4: while (true) {
                if (!listIterator.hasNext()) {
                    drmInitData = null;
                    break;
                }
                Tracks.Group group = (Tracks.Group) listIterator.next();
                for (int i24 = 0; i24 < group.length; i24++) {
                    if (group.trackSelected[i24] && (drmInitData = group.mediaTrackGroup.formats[i24].drmInitData) != null) {
                        break loop4;
                    }
                }
            }
            if (drmInitData != null) {
                PlaybackMetrics.Builder builder = mediaMetricsListener2.metricsBuilder;
                int i25 = Util.SDK_INT;
                PlaybackMetrics.Builder m625m = MediaMetricsListener$$ExternalSyntheticApiModelOutline1.m625m((Object) builder);
                int i26 = 0;
                while (true) {
                    if (i26 >= drmInitData.schemeDataCount) {
                        i17 = 1;
                        break;
                    }
                    UUID uuid = drmInitData.schemeDatas[i26].uuid;
                    if (uuid.equals(C.WIDEVINE_UUID)) {
                        i17 = 3;
                        break;
                    } else if (uuid.equals(C.PLAYREADY_UUID)) {
                        i17 = 2;
                        break;
                    } else {
                        if (uuid.equals(C.CLEARKEY_UUID)) {
                            i17 = 6;
                            break;
                        }
                        i26++;
                    }
                }
                m625m.setDrmType(i17);
            }
        }
        if (flagSet.flags.get(1011)) {
            mediaMetricsListener2.audioUnderruns++;
        }
        PlaybackException playbackException = mediaMetricsListener2.pendingPlayerError;
        if (playbackException == null) {
            i6 = 13;
            i2 = 6;
            i3 = 8;
            i4 = 7;
            i5 = 9;
        } else {
            boolean z5 = mediaMetricsListener2.ioErrorType == 4;
            int i27 = playbackException.errorCode;
            if (i27 == 1001) {
                fabPlacement = new FabPlacement(20, 0);
            } else {
                if (playbackException instanceof ExoPlaybackException) {
                    ExoPlaybackException exoPlaybackException = (ExoPlaybackException) playbackException;
                    z = exoPlaybackException.type == 1;
                    i = exoPlaybackException.rendererFormatSupport;
                } else {
                    i = 0;
                    z = false;
                }
                Throwable cause = playbackException.getCause();
                cause.getClass();
                if (!(cause instanceof IOException)) {
                    int i28 = 24;
                    i2 = 6;
                    i3 = 8;
                    i4 = 7;
                    i5 = 9;
                    if (z && (i == 0 || i == 1)) {
                        fabPlacement = new FabPlacement(35, 0);
                    } else if (z && i == 3) {
                        fabPlacement = new FabPlacement(15, 0);
                    } else if (z && i == 2) {
                        fabPlacement = new FabPlacement(23, 0);
                    } else {
                        if (cause instanceof MediaCodecRenderer.DecoderInitializationException) {
                            i6 = 13;
                            fabPlacement = new FabPlacement(13, Util.getErrorCodeFromPlatformDiagnosticsInfo(((MediaCodecRenderer.DecoderInitializationException) cause).diagnosticInfo));
                        } else {
                            i6 = 13;
                            if (cause instanceof MediaCodecDecoderException) {
                                fabPlacement2 = new FabPlacement(14, ((MediaCodecDecoderException) cause).errorCode);
                            } else if (cause instanceof OutOfMemoryError) {
                                fabPlacement2 = new FabPlacement(14, 0);
                            } else if (cause instanceof AudioSink.InitializationException) {
                                fabPlacement = new FabPlacement(17, ((AudioSink.InitializationException) cause).audioTrackState);
                            } else if (cause instanceof AudioSink.WriteException) {
                                fabPlacement = new FabPlacement(18, ((AudioSink.WriteException) cause).errorCode);
                            } else if (cause instanceof MediaCodec.CryptoException) {
                                int errorCode2 = ((MediaCodec.CryptoException) cause).getErrorCode();
                                switch (Util.getErrorCodeForMediaDrmErrorCode(errorCode2)) {
                                    case 6002:
                                        break;
                                    case 6003:
                                        i28 = 28;
                                        break;
                                    case 6004:
                                        i28 = 25;
                                        break;
                                    case 6005:
                                        i28 = 26;
                                        break;
                                    default:
                                        i28 = 27;
                                        break;
                                }
                                fabPlacement = new FabPlacement(i28, errorCode2);
                            } else {
                                fabPlacement = new FabPlacement(22, 0);
                            }
                            fabPlacement = fabPlacement2;
                        }
                        PlaybackSession playbackSession = mediaMetricsListener2.playbackSession;
                        timeSinceCreatedMillis = MediaMetricsListener$$ExternalSyntheticApiModelOutline1.m624m().setTimeSinceCreatedMillis(elapsedRealtime - mediaMetricsListener2.startTimeMs);
                        errorCode = timeSinceCreatedMillis.setErrorCode(fabPlacement.left);
                        subErrorCode = errorCode.setSubErrorCode(fabPlacement.height);
                        exception = subErrorCode.setException(playbackException);
                        build = exception.build();
                        playbackSession.reportPlaybackErrorEvent(build);
                        i18 = 1;
                        mediaMetricsListener2.reportedEventsForCurrentSession = true;
                        mediaMetricsListener2.pendingPlayerError = null;
                    }
                    i6 = 13;
                    PlaybackSession playbackSession2 = mediaMetricsListener2.playbackSession;
                    timeSinceCreatedMillis = MediaMetricsListener$$ExternalSyntheticApiModelOutline1.m624m().setTimeSinceCreatedMillis(elapsedRealtime - mediaMetricsListener2.startTimeMs);
                    errorCode = timeSinceCreatedMillis.setErrorCode(fabPlacement.left);
                    subErrorCode = errorCode.setSubErrorCode(fabPlacement.height);
                    exception = subErrorCode.setException(playbackException);
                    build = exception.build();
                    playbackSession2.reportPlaybackErrorEvent(build);
                    i18 = 1;
                    mediaMetricsListener2.reportedEventsForCurrentSession = true;
                    mediaMetricsListener2.pendingPlayerError = null;
                } else if (cause instanceof HttpDataSource$InvalidResponseCodeException) {
                    fabPlacement = new FabPlacement(5, ((HttpDataSource$InvalidResponseCodeException) cause).responseCode);
                } else {
                    if ((cause instanceof HttpDataSource$InvalidContentTypeException) || (cause instanceof ParserException)) {
                        c = 4;
                        i7 = 9;
                        i8 = 8;
                        i9 = 6;
                        i10 = 7;
                        fabPlacement = new FabPlacement(z5 ? 10 : 11, 0);
                    } else {
                        boolean z6 = cause instanceof HttpDataSource$HttpDataSourceException;
                        if (z6 || (cause instanceof UdpDataSource.UdpDataSourceException)) {
                            i7 = 9;
                            if (NetworkTypeObserver.getInstance(mediaMetricsListener2.context).getNetworkType() == 1) {
                                fabPlacement = new FabPlacement(3, 0);
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    fabPlacement = new FabPlacement(6, 0);
                                    i5 = 9;
                                    i2 = 6;
                                    i6 = 13;
                                    i3 = 8;
                                    i4 = 7;
                                    PlaybackSession playbackSession22 = mediaMetricsListener2.playbackSession;
                                    timeSinceCreatedMillis = MediaMetricsListener$$ExternalSyntheticApiModelOutline1.m624m().setTimeSinceCreatedMillis(elapsedRealtime - mediaMetricsListener2.startTimeMs);
                                    errorCode = timeSinceCreatedMillis.setErrorCode(fabPlacement.left);
                                    subErrorCode = errorCode.setSubErrorCode(fabPlacement.height);
                                    exception = subErrorCode.setException(playbackException);
                                    build = exception.build();
                                    playbackSession22.reportPlaybackErrorEvent(build);
                                    i18 = 1;
                                    mediaMetricsListener2.reportedEventsForCurrentSession = true;
                                    mediaMetricsListener2.pendingPlayerError = null;
                                } else {
                                    i9 = 6;
                                    if (cause2 instanceof SocketTimeoutException) {
                                        fabPlacement = new FabPlacement(7, 0);
                                        i5 = 9;
                                        i2 = 6;
                                        i4 = 7;
                                        i6 = 13;
                                        i3 = 8;
                                        PlaybackSession playbackSession222 = mediaMetricsListener2.playbackSession;
                                        timeSinceCreatedMillis = MediaMetricsListener$$ExternalSyntheticApiModelOutline1.m624m().setTimeSinceCreatedMillis(elapsedRealtime - mediaMetricsListener2.startTimeMs);
                                        errorCode = timeSinceCreatedMillis.setErrorCode(fabPlacement.left);
                                        subErrorCode = errorCode.setSubErrorCode(fabPlacement.height);
                                        exception = subErrorCode.setException(playbackException);
                                        build = exception.build();
                                        playbackSession222.reportPlaybackErrorEvent(build);
                                        i18 = 1;
                                        mediaMetricsListener2.reportedEventsForCurrentSession = true;
                                        mediaMetricsListener2.pendingPlayerError = null;
                                    } else {
                                        i10 = 7;
                                        if (z6 && ((HttpDataSource$HttpDataSourceException) cause).type == 1) {
                                            fabPlacement = new FabPlacement(4, 0);
                                            i5 = 9;
                                            i2 = 6;
                                            i4 = 7;
                                            i6 = 13;
                                            i3 = 8;
                                            PlaybackSession playbackSession2222 = mediaMetricsListener2.playbackSession;
                                            timeSinceCreatedMillis = MediaMetricsListener$$ExternalSyntheticApiModelOutline1.m624m().setTimeSinceCreatedMillis(elapsedRealtime - mediaMetricsListener2.startTimeMs);
                                            errorCode = timeSinceCreatedMillis.setErrorCode(fabPlacement.left);
                                            subErrorCode = errorCode.setSubErrorCode(fabPlacement.height);
                                            exception = subErrorCode.setException(playbackException);
                                            build = exception.build();
                                            playbackSession2222.reportPlaybackErrorEvent(build);
                                            i18 = 1;
                                            mediaMetricsListener2.reportedEventsForCurrentSession = true;
                                            mediaMetricsListener2.pendingPlayerError = null;
                                        } else {
                                            c = 4;
                                            i8 = 8;
                                            fabPlacement = new FabPlacement(8, 0);
                                        }
                                    }
                                }
                            }
                        } else if (i27 == 1002) {
                            fabPlacement = new FabPlacement(21, 0);
                        } else if (cause instanceof DrmSession.DrmSessionException) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                int errorCodeFromPlatformDiagnosticsInfo = Util.getErrorCodeFromPlatformDiagnosticsInfo(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                switch (Util.getErrorCodeForMediaDrmErrorCode(errorCodeFromPlatformDiagnosticsInfo)) {
                                    case 6002:
                                        i11 = 24;
                                        break;
                                    case 6003:
                                        i11 = 28;
                                        break;
                                    case 6004:
                                        i11 = 25;
                                        break;
                                    case 6005:
                                        i11 = 26;
                                        break;
                                    default:
                                        i11 = 27;
                                        break;
                                }
                                fabPlacement = new FabPlacement(i11, errorCodeFromPlatformDiagnosticsInfo);
                            } else {
                                fabPlacement = (Util.SDK_INT < 23 || !(cause3 instanceof MediaDrmResetException)) ? cause3 instanceof NotProvisionedException ? new FabPlacement(24, 0) : cause3 instanceof DeniedByServerException ? new FabPlacement(29, 0) : cause3 instanceof UnsupportedDrmException ? new FabPlacement(23, 0) : cause3 instanceof DefaultDrmSessionManager.MissingSchemeDataException ? new FabPlacement(28, 0) : new FabPlacement(30, 0) : new FabPlacement(27, 0);
                            }
                        } else if ((cause instanceof FileDataSource.FileDataSourceException) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            cause4.getClass();
                            Throwable cause5 = cause4.getCause();
                            fabPlacement = ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? new FabPlacement(32, 0) : new FabPlacement(31, 0);
                        } else {
                            i7 = 9;
                            fabPlacement = new FabPlacement(9, 0);
                        }
                        i5 = i7;
                        i6 = 13;
                        i2 = 6;
                        i3 = 8;
                        i4 = 7;
                        PlaybackSession playbackSession22222 = mediaMetricsListener2.playbackSession;
                        timeSinceCreatedMillis = MediaMetricsListener$$ExternalSyntheticApiModelOutline1.m624m().setTimeSinceCreatedMillis(elapsedRealtime - mediaMetricsListener2.startTimeMs);
                        errorCode = timeSinceCreatedMillis.setErrorCode(fabPlacement.left);
                        subErrorCode = errorCode.setSubErrorCode(fabPlacement.height);
                        exception = subErrorCode.setException(playbackException);
                        build = exception.build();
                        playbackSession22222.reportPlaybackErrorEvent(build);
                        i18 = 1;
                        mediaMetricsListener2.reportedEventsForCurrentSession = true;
                        mediaMetricsListener2.pendingPlayerError = null;
                    }
                    i5 = i7;
                    i3 = i8;
                    i2 = i9;
                    i4 = i10;
                    i6 = 13;
                    PlaybackSession playbackSession222222 = mediaMetricsListener2.playbackSession;
                    timeSinceCreatedMillis = MediaMetricsListener$$ExternalSyntheticApiModelOutline1.m624m().setTimeSinceCreatedMillis(elapsedRealtime - mediaMetricsListener2.startTimeMs);
                    errorCode = timeSinceCreatedMillis.setErrorCode(fabPlacement.left);
                    subErrorCode = errorCode.setSubErrorCode(fabPlacement.height);
                    exception = subErrorCode.setException(playbackException);
                    build = exception.build();
                    playbackSession222222.reportPlaybackErrorEvent(build);
                    i18 = 1;
                    mediaMetricsListener2.reportedEventsForCurrentSession = true;
                    mediaMetricsListener2.pendingPlayerError = null;
                }
            }
            i6 = 13;
            i2 = 6;
            i3 = 8;
            i4 = 7;
            i5 = 9;
            PlaybackSession playbackSession2222222 = mediaMetricsListener2.playbackSession;
            timeSinceCreatedMillis = MediaMetricsListener$$ExternalSyntheticApiModelOutline1.m624m().setTimeSinceCreatedMillis(elapsedRealtime - mediaMetricsListener2.startTimeMs);
            errorCode = timeSinceCreatedMillis.setErrorCode(fabPlacement.left);
            subErrorCode = errorCode.setSubErrorCode(fabPlacement.height);
            exception = subErrorCode.setException(playbackException);
            build = exception.build();
            playbackSession2222222.reportPlaybackErrorEvent(build);
            i18 = 1;
            mediaMetricsListener2.reportedEventsForCurrentSession = true;
            mediaMetricsListener2.pendingPlayerError = null;
        }
        if (flagSet.flags.get(2)) {
            Tracks currentTracks = player.getCurrentTracks();
            boolean isTypeSelected = currentTracks.isTypeSelected(2);
            boolean isTypeSelected2 = currentTracks.isTypeSelected(i18);
            boolean isTypeSelected3 = currentTracks.isTypeSelected(3);
            if (isTypeSelected || isTypeSelected2 || isTypeSelected3) {
                if (isTypeSelected) {
                    i12 = i6;
                    i13 = 2;
                    format2 = null;
                } else {
                    Format format3 = mediaMetricsListener2.currentVideoFormat;
                    int i29 = Util.SDK_INT;
                    if (Objects.equals(format3, null)) {
                        format2 = null;
                        i12 = i6;
                        i13 = 2;
                    } else {
                        int i30 = mediaMetricsListener2.currentVideoFormat == null ? 1 : 0;
                        mediaMetricsListener2.currentVideoFormat = null;
                        i12 = i6;
                        format2 = null;
                        i13 = 2;
                        mediaMetricsListener2.reportTrackChangeEvent(1, elapsedRealtime, null, i30);
                    }
                }
                if (isTypeSelected2) {
                    format = format2;
                } else {
                    Format format4 = mediaMetricsListener2.currentAudioFormat;
                    int i31 = Util.SDK_INT;
                    Format format5 = format2;
                    if (Objects.equals(format4, format5)) {
                        format = format5;
                    } else {
                        int i32 = mediaMetricsListener2.currentAudioFormat == null ? 1 : 0;
                        mediaMetricsListener2.currentAudioFormat = format5;
                        format = format5;
                        mediaMetricsListener2.reportTrackChangeEvent(0, elapsedRealtime, format5, i32);
                    }
                }
                if (!isTypeSelected3) {
                    Format format6 = mediaMetricsListener2.currentTextFormat;
                    int i33 = Util.SDK_INT;
                    if (!Objects.equals(format6, format)) {
                        int i34 = mediaMetricsListener2.currentTextFormat == null ? 1 : 0;
                        mediaMetricsListener2.currentTextFormat = format;
                        mediaMetricsListener2.reportTrackChangeEvent(2, elapsedRealtime, format, i34);
                    }
                }
                if (mediaMetricsListener2.canReportPendingFormatUpdate(mediaMetricsListener2.pendingVideoFormat)) {
                    Format format7 = (Format) mediaMetricsListener2.pendingVideoFormat.mLifecycleOwner;
                    if (format7.height != -1) {
                        Format format8 = mediaMetricsListener2.currentVideoFormat;
                        int i35 = Util.SDK_INT;
                        if (!Objects.equals(format8, format7)) {
                            int i36 = mediaMetricsListener2.currentVideoFormat == null ? 1 : 0;
                            mediaMetricsListener2.currentVideoFormat = format7;
                            mediaMetricsListener2.reportTrackChangeEvent(1, elapsedRealtime, format7, i36);
                        }
                        mediaMetricsListener2.pendingVideoFormat = format;
                    }
                }
                if (mediaMetricsListener2.canReportPendingFormatUpdate(mediaMetricsListener2.pendingAudioFormat)) {
                    Format format9 = (Format) mediaMetricsListener2.pendingAudioFormat.mLifecycleOwner;
                    Format format10 = mediaMetricsListener2.currentAudioFormat;
                    int i37 = Util.SDK_INT;
                    if (!Objects.equals(format10, format9)) {
                        int i38 = mediaMetricsListener2.currentAudioFormat == null ? 1 : 0;
                        mediaMetricsListener2.currentAudioFormat = format9;
                        mediaMetricsListener2.reportTrackChangeEvent(0, elapsedRealtime, format9, i38);
                    }
                    mediaMetricsListener2.pendingAudioFormat = format;
                }
                if (mediaMetricsListener2.canReportPendingFormatUpdate(mediaMetricsListener2.pendingTextFormat)) {
                    Format format11 = (Format) mediaMetricsListener2.pendingTextFormat.mLifecycleOwner;
                    Format format12 = mediaMetricsListener2.currentTextFormat;
                    int i39 = Util.SDK_INT;
                    if (!Objects.equals(format12, format11)) {
                        int i40 = mediaMetricsListener2.currentTextFormat == null ? 1 : 0;
                        mediaMetricsListener2.currentTextFormat = format11;
                        mediaMetricsListener2.reportTrackChangeEvent(2, elapsedRealtime, format11, i40);
                    }
                    mediaMetricsListener2.pendingTextFormat = format;
                }
                switch (NetworkTypeObserver.getInstance(mediaMetricsListener2.context).getNetworkType()) {
                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                        i14 = 0;
                        break;
                    case 1:
                        i14 = i5;
                        break;
                    case 2:
                        i14 = i13;
                        break;
                    case 3:
                        i14 = 4;
                        break;
                    case 4:
                        i14 = 5;
                        break;
                    case OffsetKt.Right /* 5 */:
                        i14 = i2;
                        break;
                    case OffsetKt.End /* 6 */:
                    case 8:
                    default:
                        i14 = 1;
                        break;
                    case 7:
                        i14 = 3;
                        break;
                    case OffsetKt.Start /* 9 */:
                        i14 = i3;
                        break;
                    case OffsetKt.Left /* 10 */:
                        i14 = i4;
                        break;
                }
                if (i14 != mediaMetricsListener2.currentNetworkType) {
                    mediaMetricsListener2.currentNetworkType = i14;
                    PlaybackSession playbackSession3 = mediaMetricsListener2.playbackSession;
                    networkType = MediaMetricsListener$$ExternalSyntheticApiModelOutline1.m().setNetworkType(i14);
                    timeSinceCreatedMillis3 = networkType.setTimeSinceCreatedMillis(elapsedRealtime - mediaMetricsListener2.startTimeMs);
                    build3 = timeSinceCreatedMillis3.build();
                    playbackSession3.reportNetworkEvent(build3);
                }
                if (player.getPlaybackState() != i13) {
                    mediaMetricsListener2.isSeeking = false;
                }
                if (player.getPlayerError() != null) {
                    mediaMetricsListener2.hasFatalError = false;
                    i15 = 10;
                } else {
                    i15 = 10;
                    if (flagSet.flags.get(10)) {
                        mediaMetricsListener2.hasFatalError = true;
                    }
                }
                int playbackState = player.getPlaybackState();
                if (mediaMetricsListener2.isSeeking) {
                    if (mediaMetricsListener2.hasFatalError) {
                        i16 = i12;
                    } else if (playbackState == 4) {
                        z2 = true;
                        i16 = 11;
                    } else {
                        i16 = 12;
                        if (playbackState == i13) {
                            int i41 = mediaMetricsListener2.currentPlaybackState;
                            if (i41 != 0 && i41 != i13 && i41 != 12) {
                                i16 = !player.getPlayWhenReady() ? i4 : player.getPlaybackSuppressionReason() != 0 ? i15 : i2;
                            }
                            i16 = i13;
                        } else {
                            i13 = 3;
                            if (playbackState != 3) {
                                z2 = true;
                                if (playbackState != 1 || mediaMetricsListener2.currentPlaybackState == 0) {
                                    i16 = mediaMetricsListener2.currentPlaybackState;
                                }
                            } else if (player.getPlayWhenReady()) {
                                if (player.getPlaybackSuppressionReason() != 0) {
                                    i16 = i5;
                                }
                                i16 = i13;
                            } else {
                                i16 = 4;
                            }
                        }
                    }
                    z2 = true;
                } else {
                    z2 = true;
                    i16 = 5;
                }
                if (mediaMetricsListener2.currentPlaybackState != i16) {
                    mediaMetricsListener2.currentPlaybackState = i16;
                    mediaMetricsListener2.reportedEventsForCurrentSession = z2;
                    PlaybackSession playbackSession4 = mediaMetricsListener2.playbackSession;
                    state = AudioCapabilities$$ExternalSyntheticApiModelOutline0.m627m().setState(mediaMetricsListener2.currentPlaybackState);
                    timeSinceCreatedMillis2 = state.setTimeSinceCreatedMillis(elapsedRealtime - mediaMetricsListener2.startTimeMs);
                    build2 = timeSinceCreatedMillis2.build();
                    playbackSession4.reportPlaybackStateEvent(build2);
                }
                if (flagSet.flags.get(1028)) {
                    return;
                }
                DefaultPlaybackSessionManager defaultPlaybackSessionManager3 = mediaMetricsListener2.sessionManager;
                AnalyticsListener$EventTime analyticsListener$EventTime4 = (AnalyticsListener$EventTime) sparseArray2.get(1028);
                analyticsListener$EventTime4.getClass();
                synchronized (defaultPlaybackSessionManager3) {
                    try {
                        String str = defaultPlaybackSessionManager3.currentSessionId;
                        if (str != null) {
                            DefaultPlaybackSessionManager.SessionDescriptor sessionDescriptor3 = (DefaultPlaybackSessionManager.SessionDescriptor) defaultPlaybackSessionManager3.sessions.get(str);
                            sessionDescriptor3.getClass();
                            defaultPlaybackSessionManager3.clearCurrentSession(sessionDescriptor3);
                        }
                        Iterator it3 = defaultPlaybackSessionManager3.sessions.values().iterator();
                        while (it3.hasNext()) {
                            DefaultPlaybackSessionManager.SessionDescriptor sessionDescriptor4 = (DefaultPlaybackSessionManager.SessionDescriptor) it3.next();
                            it3.remove();
                            if (sessionDescriptor4.isCreated && (mediaMetricsListener = defaultPlaybackSessionManager3.listener) != null) {
                                mediaMetricsListener.onSessionFinished(analyticsListener$EventTime4, sessionDescriptor4.sessionId);
                            }
                        }
                    } finally {
                    }
                }
                return;
            }
        }
        i12 = i6;
        i13 = 2;
        format = 0;
        if (mediaMetricsListener2.canReportPendingFormatUpdate(mediaMetricsListener2.pendingVideoFormat)) {
        }
        if (mediaMetricsListener2.canReportPendingFormatUpdate(mediaMetricsListener2.pendingAudioFormat)) {
        }
        if (mediaMetricsListener2.canReportPendingFormatUpdate(mediaMetricsListener2.pendingTextFormat)) {
        }
        switch (NetworkTypeObserver.getInstance(mediaMetricsListener2.context).getNetworkType()) {
        }
        if (i14 != mediaMetricsListener2.currentNetworkType) {
        }
        if (player.getPlaybackState() != i13) {
        }
        if (player.getPlayerError() != null) {
        }
        int playbackState2 = player.getPlaybackState();
        if (mediaMetricsListener2.isSeeking) {
        }
        if (mediaMetricsListener2.currentPlaybackState != i16) {
        }
        if (flagSet.flags.get(1028)) {
        }
    }

    @Override // androidx.media3.session.MediaSessionStub.SessionTask
    public Object run(MediaLibrarySessionImpl mediaLibrarySessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        switch (this.$r8$classId) {
            case 17:
                return mediaLibrarySessionImpl.onCustomCommandOnHandler(mediaSession$ControllerInfo, (SessionCommand) this.f$0, (Bundle) this.f$1);
            case 18:
            default:
                return mediaLibrarySessionImpl.isReleased() ? new ImmediateFuture(new SessionResult(-100)) : Util.transformFutureAsync((ListenableFuture) ((MediaSessionStub.SessionTask) this.f$0).run(mediaLibrarySessionImpl, mediaSession$ControllerInfo, i), new MediaSessionStub$$ExternalSyntheticLambda76(mediaLibrarySessionImpl, mediaSession$ControllerInfo, (MediaSessionStub.MediaItemPlayerTask) this.f$1, 3));
            case 19:
                return mediaLibrarySessionImpl.onSetRatingOnHandler(mediaSession$ControllerInfo, (String) this.f$0, (Rating) this.f$1);
            case 20:
                return mediaLibrarySessionImpl.onSubscribeOnHandler(mediaSession$ControllerInfo, (String) this.f$0, (MediaLibraryService$LibraryParams) this.f$1);
            case 21:
                return mediaLibrarySessionImpl.isReleased() ? new ImmediateFuture(new SessionResult(-100)) : Util.transformFutureAsync((ListenableFuture) ((MediaSessionStub.SessionTask) this.f$0).run(mediaLibrarySessionImpl, mediaSession$ControllerInfo, i), new MediaSessionStub$$ExternalSyntheticLambda76(mediaLibrarySessionImpl, mediaSession$ControllerInfo, (MediaSessionStub$$ExternalSyntheticLambda8) this.f$1, 0));
        }
    }

    @Override // androidx.media3.session.MediaSessionLegacyStub.SessionTask
    public void run(MediaSession$ControllerInfo mediaSession$ControllerInfo) {
        switch (this.$r8$classId) {
            case OffsetKt.Horizontal /* 15 */:
                MediaLibrarySessionImpl mediaLibrarySessionImpl = ((MediaSessionLegacyStub) this.f$0).sessionImpl;
                MediaItem currentMediaItemWithCommandCheck = mediaLibrarySessionImpl.playerWrapper.getCurrentMediaItemWithCommandCheck();
                if (currentMediaItemWithCommandCheck != null) {
                    mediaLibrarySessionImpl.onSetRatingOnHandler(mediaSession$ControllerInfo, currentMediaItemWithCommandCheck.mediaId, (Rating) this.f$1);
                    break;
                }
                break;
            default:
                MediaSessionLegacyStub mediaSessionLegacyStub = (MediaSessionLegacyStub) this.f$0;
                mediaSessionLegacyStub.getClass();
                String str = ((MediaDescriptionCompat) this.f$1).mMediaId;
                if (TextUtils.isEmpty(str)) {
                    Log.w("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    break;
                } else {
                    PlayerWrapper playerWrapper = mediaSessionLegacyStub.sessionImpl.playerWrapper;
                    if (!playerWrapper.isCommandAvailable(17)) {
                        Log.w("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                        break;
                    } else {
                        Timeline currentTimeline = playerWrapper.getCurrentTimeline();
                        Timeline.Window window = new Timeline.Window();
                        for (int i = 0; i < currentTimeline.getWindowCount(); i++) {
                            if (TextUtils.equals(currentTimeline.getWindow(i, window, 0L).mediaItem.mediaId, str)) {
                                playerWrapper.removeMediaItem(i);
                                break;
                            }
                        }
                        break;
                    }
                }
        }
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public void run(IMediaSession iMediaSession, int i) {
        switch (this.$r8$classId) {
            case 7:
                MediaControllerImplBase mediaControllerImplBase = (MediaControllerImplBase) this.f$0;
                mediaControllerImplBase.getClass();
                iMediaSession.setPlaylistMetadata(mediaControllerImplBase.controllerStub, i, ((MediaMetadata) this.f$1).toBundle());
                break;
            case 8:
                iMediaSession.setVideoSurface(((MediaControllerImplBase) this.f$0).controllerStub, i, (Surface) this.f$1);
                break;
            case OffsetKt.Start /* 9 */:
                iMediaSession.setTrackSelectionParameters(((MediaControllerImplBase) this.f$0).controllerStub, i, ((TrackSelectionParameters) this.f$1).toBundle());
                break;
            case OffsetKt.Left /* 10 */:
            default:
                MediaControllerImplBase mediaControllerImplBase2 = (MediaControllerImplBase) this.f$0;
                mediaControllerImplBase2.getClass();
                iMediaSession.setMediaItemWithResetPosition(mediaControllerImplBase2.controllerStub, i, ((MediaItem) this.f$1).toBundle(true), true);
                break;
            case 11:
                MediaControllerImplBase mediaControllerImplBase3 = (MediaControllerImplBase) this.f$0;
                mediaControllerImplBase3.getClass();
                PlaybackParameters playbackParameters = (PlaybackParameters) this.f$1;
                Bundle bundle = new Bundle();
                bundle.putFloat(PlaybackParameters.FIELD_SPEED, playbackParameters.speed);
                bundle.putFloat(PlaybackParameters.FIELD_PITCH, playbackParameters.pitch);
                iMediaSession.setPlaybackParameters(mediaControllerImplBase3.controllerStub, i, bundle);
                break;
        }
    }

    @Override // androidx.media3.session.MediaControllerStub.ControllerTask
    public void run(MediaControllerImplBase mediaControllerImplBase) {
        PlayerInfo.BundlingExclusions bundlingExclusions;
        boolean z;
        boolean z2;
        Object obj = this.f$0;
        Object obj2 = this.f$1;
        switch (this.$r8$classId) {
            case 13:
                if (mediaControllerImplBase.isConnected()) {
                    PlayerInfo playerInfo = mediaControllerImplBase.pendingPlayerInfo;
                    PlayerInfo.BundlingExclusions bundlingExclusions2 = (PlayerInfo.BundlingExclusions) obj2;
                    PlayerInfo playerInfo2 = (PlayerInfo) obj;
                    if (playerInfo != null && (bundlingExclusions = mediaControllerImplBase.pendingBundlingExclusions) != null) {
                        Pair mergePlayerInfo = MediaUtils.mergePlayerInfo(playerInfo, bundlingExclusions, playerInfo2, bundlingExclusions2, mediaControllerImplBase.intersectedPlayerCommands);
                        playerInfo2 = (PlayerInfo) mergePlayerInfo.first;
                        bundlingExclusions2 = (PlayerInfo.BundlingExclusions) mergePlayerInfo.second;
                    }
                    mediaControllerImplBase.pendingPlayerInfo = null;
                    mediaControllerImplBase.pendingBundlingExclusions = null;
                    if (!mediaControllerImplBase.pendingMaskingSequencedFutureNumbers.isEmpty()) {
                        mediaControllerImplBase.pendingPlayerInfo = playerInfo2;
                        mediaControllerImplBase.pendingBundlingExclusions = bundlingExclusions2;
                        break;
                    } else {
                        PlayerInfo playerInfo3 = mediaControllerImplBase.playerInfo;
                        PlayerInfo playerInfo4 = (PlayerInfo) MediaUtils.mergePlayerInfo(playerInfo3, PlayerInfo.BundlingExclusions.NONE, playerInfo2, bundlingExclusions2, mediaControllerImplBase.intersectedPlayerCommands).first;
                        mediaControllerImplBase.playerInfo = playerInfo4;
                        Integer valueOf = (playerInfo3.oldPositionInfo.equals(playerInfo2.oldPositionInfo) && playerInfo3.newPositionInfo.equals(playerInfo2.newPositionInfo)) ? null : Integer.valueOf(playerInfo4.discontinuityReason);
                        MediaItem currentMediaItem = playerInfo3.getCurrentMediaItem();
                        MediaItem currentMediaItem2 = playerInfo4.getCurrentMediaItem();
                        int i = Util.SDK_INT;
                        Integer valueOf2 = !Objects.equals(currentMediaItem, currentMediaItem2) ? Integer.valueOf(playerInfo4.mediaItemTransitionReason) : null;
                        Integer valueOf3 = !playerInfo3.timeline.equals(playerInfo4.timeline) ? Integer.valueOf(playerInfo4.timelineChangeReason) : null;
                        int i2 = playerInfo3.playWhenReadyChangeReason;
                        int i3 = playerInfo4.playWhenReadyChangeReason;
                        mediaControllerImplBase.notifyPlayerInfoListenersWithReasons(playerInfo3, playerInfo4, valueOf3, (i2 == i3 && playerInfo3.playWhenReady == playerInfo4.playWhenReady) ? null : Integer.valueOf(i3), valueOf, valueOf2);
                        break;
                    }
                }
                break;
            default:
                if (mediaControllerImplBase.isConnected()) {
                    Player.Commands commands = mediaControllerImplBase.playerCommandsFromSession;
                    int i4 = Util.SDK_INT;
                    Player.Commands commands2 = (Player.Commands) obj2;
                    boolean equals = Objects.equals(commands, commands2);
                    SessionCommands sessionCommands = (SessionCommands) obj;
                    boolean equals2 = Objects.equals(mediaControllerImplBase.sessionCommands, sessionCommands);
                    if (!equals || !equals2) {
                        mediaControllerImplBase.sessionCommands = sessionCommands;
                        if (equals) {
                            z = false;
                        } else {
                            mediaControllerImplBase.playerCommandsFromSession = commands2;
                            Player.Commands commands3 = mediaControllerImplBase.intersectedPlayerCommands;
                            Player.Commands createIntersectedCommandsEnsuringCommandReleaseAvailable = MediaControllerImplBase.createIntersectedCommandsEnsuringCommandReleaseAvailable(commands2, mediaControllerImplBase.playerCommandsFromPlayer);
                            mediaControllerImplBase.intersectedPlayerCommands = createIntersectedCommandsEnsuringCommandReleaseAvailable;
                            z = !createIntersectedCommandsEnsuringCommandReleaseAvailable.equals(commands3);
                        }
                        if (!equals2 || z) {
                            RegularImmutableList regularImmutableList = mediaControllerImplBase.resolvedMediaButtonPreferences;
                            RegularImmutableList resolveMediaButtonPreferences = MediaControllerImplBase.resolveMediaButtonPreferences(mediaControllerImplBase.mediaButtonPreferencesOriginal, mediaControllerImplBase.customLayoutOriginal, sessionCommands, mediaControllerImplBase.intersectedPlayerCommands);
                            mediaControllerImplBase.resolvedMediaButtonPreferences = resolveMediaButtonPreferences;
                            z2 = !resolveMediaButtonPreferences.equals(regularImmutableList);
                        } else {
                            z2 = false;
                        }
                        if (z) {
                            mediaControllerImplBase.listeners.sendEvent(13, new MediaControllerImplBase$$ExternalSyntheticLambda1(mediaControllerImplBase, 15));
                        }
                        MediaController mediaController = mediaControllerImplBase.instance;
                        if (!equals2) {
                            mediaController.getClass();
                            Log.checkState(Looper.myLooper() == mediaController.applicationHandler.getLooper());
                            MediaNotificationManager.MediaControllerListener mediaControllerListener = mediaController.listener;
                            mediaControllerListener.mediaSessionService.onUpdateNotificationInternal(mediaControllerListener.session, false);
                        }
                        if (z2) {
                            mediaController.getClass();
                            Log.checkState(Looper.myLooper() == mediaController.applicationHandler.getLooper());
                            MediaNotificationManager.MediaControllerListener mediaControllerListener2 = mediaController.listener;
                            mediaControllerListener2.getClass();
                            mediaControllerListener2.onMediaButtonPreferencesChanged();
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        switch (this.$r8$classId) {
            case 2:
                MediaMetricsListener mediaMetricsListener = (MediaMetricsListener) obj;
                mediaMetricsListener.getClass();
                AnalyticsListener$EventTime analyticsListener$EventTime = (AnalyticsListener$EventTime) this.f$0;
                MediaSource$MediaPeriodId mediaSource$MediaPeriodId = analyticsListener$EventTime.mediaPeriodId;
                if (mediaSource$MediaPeriodId != null) {
                    MediaLoadData mediaLoadData = (MediaLoadData) this.f$1;
                    Format format = (Format) mediaLoadData.trackFormat;
                    format.getClass();
                    mediaSource$MediaPeriodId.getClass();
                    LoaderManagerImpl loaderManagerImpl = new LoaderManagerImpl(format, 28, mediaMetricsListener.sessionManager.getSessionForMediaPeriodId(analyticsListener$EventTime.timeline, mediaSource$MediaPeriodId));
                    int i = mediaLoadData.trackType;
                    if (i != 0) {
                        if (i == 1) {
                            mediaMetricsListener.pendingAudioFormat = loaderManagerImpl;
                            break;
                        } else if (i != 2) {
                            if (i == 3) {
                                mediaMetricsListener.pendingTextFormat = loaderManagerImpl;
                                break;
                            }
                        }
                    }
                    mediaMetricsListener.pendingVideoFormat = loaderManagerImpl;
                    break;
                }
                break;
            default:
                ((Player.Listener) obj).onMediaItemTransition(((Integer) this.f$1).intValue(), (MediaItem) this.f$0);
                break;
        }
    }
}
