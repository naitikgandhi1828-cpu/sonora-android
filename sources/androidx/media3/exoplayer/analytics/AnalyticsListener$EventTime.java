package androidx.media3.exoplayer.analytics;

import androidx.media3.common.Timeline;
import androidx.media3.exoplayer.source.MediaSource$MediaPeriodId;
import coil.size.Dimension;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class AnalyticsListener$EventTime {
    public final MediaSource$MediaPeriodId currentMediaPeriodId;
    public final long currentPlaybackPositionMs;
    public final Timeline currentTimeline;
    public final int currentWindowIndex;
    public final long eventPlaybackPositionMs;
    public final MediaSource$MediaPeriodId mediaPeriodId;
    public final long realtimeMs;
    public final Timeline timeline;
    public final long totalBufferedDurationMs;
    public final int windowIndex;

    public AnalyticsListener$EventTime(long j, Timeline timeline, int i, MediaSource$MediaPeriodId mediaSource$MediaPeriodId, long j2, Timeline timeline2, int i2, MediaSource$MediaPeriodId mediaSource$MediaPeriodId2, long j3, long j4) {
        this.realtimeMs = j;
        this.timeline = timeline;
        this.windowIndex = i;
        this.mediaPeriodId = mediaSource$MediaPeriodId;
        this.eventPlaybackPositionMs = j2;
        this.currentTimeline = timeline2;
        this.currentWindowIndex = i2;
        this.currentMediaPeriodId = mediaSource$MediaPeriodId2;
        this.currentPlaybackPositionMs = j3;
        this.totalBufferedDurationMs = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AnalyticsListener$EventTime.class != obj.getClass()) {
            return false;
        }
        AnalyticsListener$EventTime analyticsListener$EventTime = (AnalyticsListener$EventTime) obj;
        return this.realtimeMs == analyticsListener$EventTime.realtimeMs && this.windowIndex == analyticsListener$EventTime.windowIndex && this.eventPlaybackPositionMs == analyticsListener$EventTime.eventPlaybackPositionMs && this.currentWindowIndex == analyticsListener$EventTime.currentWindowIndex && this.currentPlaybackPositionMs == analyticsListener$EventTime.currentPlaybackPositionMs && this.totalBufferedDurationMs == analyticsListener$EventTime.totalBufferedDurationMs && Dimension.equal(this.timeline, analyticsListener$EventTime.timeline) && Dimension.equal(this.mediaPeriodId, analyticsListener$EventTime.mediaPeriodId) && Dimension.equal(this.currentTimeline, analyticsListener$EventTime.currentTimeline) && Dimension.equal(this.currentMediaPeriodId, analyticsListener$EventTime.currentMediaPeriodId);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.realtimeMs), this.timeline, Integer.valueOf(this.windowIndex), this.mediaPeriodId, Long.valueOf(this.eventPlaybackPositionMs), this.currentTimeline, Integer.valueOf(this.currentWindowIndex), this.currentMediaPeriodId, Long.valueOf(this.currentPlaybackPositionMs), Long.valueOf(this.totalBufferedDurationMs)});
    }
}
