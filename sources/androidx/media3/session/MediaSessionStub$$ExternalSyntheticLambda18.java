package androidx.media3.session;

import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime;
import androidx.media3.exoplayer.analytics.MediaMetricsListener;
import androidx.media3.exoplayer.source.MediaSource$MediaPeriodId;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.SubtitleTranscodingTrackOutput;
import androidx.media3.session.MediaControllerImplBase;
import androidx.media3.session.MediaSessionStub;
import com.google.common.collect.RegularImmutableList;
import java.util.HashMap;
import okio.Path;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaSessionStub$$ExternalSyntheticLambda18 implements ListenerSet.Event, Consumer, MediaControllerImplBase.RemoteSessionTask, MediaSessionStub.ControllerPlayerTask, MediaSessionStub.SessionTask {
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ int f$1;
    public final /* synthetic */ long f$2;

    public /* synthetic */ MediaSessionStub$$ExternalSyntheticLambda18(int i, long j, Object obj) {
        this.f$0 = obj;
        this.f$1 = i;
        this.f$2 = j;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        CuesWithTiming cuesWithTiming = (CuesWithTiming) obj;
        SubtitleTranscodingTrackOutput subtitleTranscodingTrackOutput = (SubtitleTranscodingTrackOutput) this.f$0;
        Log.checkStateNotNull(subtitleTranscodingTrackOutput.currentFormat);
        byte[] encode = Path.Companion.encode(cuesWithTiming.cues, cuesWithTiming.durationUs);
        ParsableByteArray parsableByteArray = subtitleTranscodingTrackOutput.parsableScratch;
        parsableByteArray.getClass();
        parsableByteArray.reset(encode.length, encode);
        subtitleTranscodingTrackOutput.delegate.sampleData(parsableByteArray, encode.length, 0);
        long j = cuesWithTiming.startTimeUs;
        long j2 = this.f$2;
        if (j == -9223372036854775807L) {
            Log.checkState(subtitleTranscodingTrackOutput.currentFormat.subsampleOffsetUs == Long.MAX_VALUE);
        } else {
            long j3 = subtitleTranscodingTrackOutput.currentFormat.subsampleOffsetUs;
            j2 = j3 == Long.MAX_VALUE ? j2 + j : j + j3;
        }
        subtitleTranscodingTrackOutput.delegate.sampleMetadata(j2, this.f$1, encode.length, 0, null);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        MediaMetricsListener mediaMetricsListener = (MediaMetricsListener) obj;
        mediaMetricsListener.getClass();
        AnalyticsListener$EventTime analyticsListener$EventTime = (AnalyticsListener$EventTime) this.f$0;
        MediaSource$MediaPeriodId mediaSource$MediaPeriodId = analyticsListener$EventTime.mediaPeriodId;
        if (mediaSource$MediaPeriodId != null) {
            String sessionForMediaPeriodId = mediaMetricsListener.sessionManager.getSessionForMediaPeriodId(analyticsListener$EventTime.timeline, mediaSource$MediaPeriodId);
            HashMap hashMap = mediaMetricsListener.bandwidthBytes;
            Long l = (Long) hashMap.get(sessionForMediaPeriodId);
            HashMap hashMap2 = mediaMetricsListener.bandwidthTimeMs;
            Long l2 = (Long) hashMap2.get(sessionForMediaPeriodId);
            hashMap.put(sessionForMediaPeriodId, Long.valueOf((l == null ? 0L : l.longValue()) + this.f$2));
            hashMap2.put(sessionForMediaPeriodId, Long.valueOf((l2 != null ? l2.longValue() : 0L) + this.f$1));
        }
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public void run(IMediaSession iMediaSession, int i) {
        iMediaSession.seekToWithMediaItemIndex(((MediaControllerImplBase) this.f$0).controllerStub, i, this.f$1, this.f$2);
    }

    public /* synthetic */ MediaSessionStub$$ExternalSyntheticLambda18(AnalyticsListener$EventTime analyticsListener$EventTime, int i, long j, long j2) {
        this.f$0 = analyticsListener$EventTime;
        this.f$1 = i;
        this.f$2 = j;
    }

    @Override // androidx.media3.session.MediaSessionStub.ControllerPlayerTask
    public void run(PlayerWrapper playerWrapper, MediaSession$ControllerInfo mediaSession$ControllerInfo) {
        playerWrapper.seekTo(this.f$2, ((MediaSessionStub) this.f$0).maybeCorrectMediaItemIndex(mediaSession$ControllerInfo, playerWrapper, this.f$1));
    }

    public /* synthetic */ MediaSessionStub$$ExternalSyntheticLambda18(SubtitleTranscodingTrackOutput subtitleTranscodingTrackOutput, long j, int i) {
        this.f$0 = subtitleTranscodingTrackOutput;
        this.f$2 = j;
        this.f$1 = i;
    }

    @Override // androidx.media3.session.MediaSessionStub.SessionTask
    public Object run(MediaLibrarySessionImpl mediaLibrarySessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        long j;
        int i2 = this.f$1;
        int currentMediaItemIndex = i2 == -1 ? mediaLibrarySessionImpl.playerWrapper.getCurrentMediaItemIndex() : i2;
        if (i2 == -1) {
            j = mediaLibrarySessionImpl.playerWrapper.getCurrentPosition();
        } else {
            j = this.f$2;
        }
        return mediaLibrarySessionImpl.onSetMediaItemsOnHandler(mediaSession$ControllerInfo, (RegularImmutableList) this.f$0, currentMediaItemIndex, j);
    }
}
