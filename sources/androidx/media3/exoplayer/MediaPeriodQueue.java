package androidx.media3.exoplayer;

import android.util.Pair;
import androidx.compose.runtime.snapshots.Snapshot$Companion$$ExternalSyntheticLambda0;
import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.SystemHandlerWrapper;
import androidx.media3.common.util.Util$$ExternalSyntheticLambda3;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector;
import androidx.media3.exoplayer.source.MediaSource$MediaPeriodId;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class MediaPeriodQueue {
    public final DefaultAnalyticsCollector analyticsCollector;
    public final SystemHandlerWrapper analyticsCollectorHandler;
    public int length;
    public MediaPeriodHolder loading;
    public final Snapshot$Companion$$ExternalSyntheticLambda0 mediaPeriodHolderFactory;
    public long nextWindowSequenceNumber;
    public Object oldFrontPeriodUid;
    public long oldFrontPeriodWindowSequenceNumber;
    public MediaPeriodHolder playing;
    public MediaPeriodHolder preloading;
    public MediaPeriodHolder reading;
    public int repeatMode;
    public boolean shuffleModeEnabled;
    public final Timeline.Period period = new Timeline.Period();
    public final Timeline.Window window = new Timeline.Window();
    public ArrayList preloadPriorityList = new ArrayList();

    public MediaPeriodQueue(DefaultAnalyticsCollector defaultAnalyticsCollector, SystemHandlerWrapper systemHandlerWrapper, Snapshot$Companion$$ExternalSyntheticLambda0 snapshot$Companion$$ExternalSyntheticLambda0) {
        this.analyticsCollector = defaultAnalyticsCollector;
        this.analyticsCollectorHandler = systemHandlerWrapper;
        this.mediaPeriodHolderFactory = snapshot$Companion$$ExternalSyntheticLambda0;
    }

    public static MediaSource$MediaPeriodId resolveMediaPeriodIdForAds(Timeline timeline, Object obj, long j, long j2, Timeline.Window window, Timeline.Period period) {
        timeline.getPeriodByUid(obj, period);
        timeline.getWindow(period.windowIndex, window);
        int indexOfPeriod = timeline.getIndexOfPeriod(obj);
        Object obj2 = obj;
        while (true) {
            int i = period.adPlaybackState.adGroupCount;
            if (i == 0) {
                break;
            }
            if ((i == 1 && period.isLivePostrollPlaceholder(0)) || !period.isServerSideInsertedAdGroup(period.adPlaybackState.removedAdGroupCount)) {
                break;
            }
            long j3 = 0;
            if (period.getAdGroupIndexForPositionUs(0L) != -1) {
                break;
            }
            if (period.durationUs != 0) {
                int i2 = i - (period.isLivePostrollPlaceholder(i + (-1)) ? 2 : 1);
                for (int i3 = 0; i3 <= i2; i3++) {
                    j3 += period.adPlaybackState.getAdGroup(i3).contentResumeOffsetUs;
                }
                if (period.durationUs > j3) {
                    break;
                }
            }
            if (indexOfPeriod > window.lastPeriodIndex) {
                break;
            }
            timeline.getPeriod(indexOfPeriod, period, true);
            obj2 = period.uid;
            obj2.getClass();
            indexOfPeriod++;
        }
        timeline.getPeriodByUid(obj2, period);
        int adGroupIndexForPositionUs = period.getAdGroupIndexForPositionUs(j);
        return adGroupIndexForPositionUs == -1 ? new MediaSource$MediaPeriodId(period.getAdGroupIndexAfterPositionUs(j), j2, obj2) : new MediaSource$MediaPeriodId(obj2, adGroupIndexForPositionUs, period.getFirstAdIndexToPlay(adGroupIndexForPositionUs), j2, -1);
    }

    public final MediaPeriodHolder advancePlayingPeriod() {
        MediaPeriodHolder mediaPeriodHolder = this.playing;
        if (mediaPeriodHolder == null) {
            return null;
        }
        if (mediaPeriodHolder == this.reading) {
            this.reading = mediaPeriodHolder.next;
        }
        mediaPeriodHolder.release();
        int i = this.length - 1;
        this.length = i;
        if (i == 0) {
            this.loading = null;
            MediaPeriodHolder mediaPeriodHolder2 = this.playing;
            this.oldFrontPeriodUid = mediaPeriodHolder2.uid;
            this.oldFrontPeriodWindowSequenceNumber = mediaPeriodHolder2.info.id.windowSequenceNumber;
        }
        this.playing = this.playing.next;
        notifyQueueUpdate();
        return this.playing;
    }

    public final void clear() {
        if (this.length == 0) {
            return;
        }
        MediaPeriodHolder mediaPeriodHolder = this.playing;
        Log.checkStateNotNull(mediaPeriodHolder);
        this.oldFrontPeriodUid = mediaPeriodHolder.uid;
        this.oldFrontPeriodWindowSequenceNumber = mediaPeriodHolder.info.id.windowSequenceNumber;
        while (mediaPeriodHolder != null) {
            mediaPeriodHolder.release();
            mediaPeriodHolder = mediaPeriodHolder.next;
        }
        this.playing = null;
        this.loading = null;
        this.reading = null;
        this.length = 0;
        notifyQueueUpdate();
    }

    public final MediaPeriodInfo getFirstMediaPeriodInfoOfNextPeriod(Timeline timeline, MediaPeriodHolder mediaPeriodHolder, long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        long resolvePeriodUidToWindowSequenceNumberInPreloadPeriods;
        MediaPeriodInfo mediaPeriodInfo = mediaPeriodHolder.info;
        MediaSource$MediaPeriodId mediaSource$MediaPeriodId = mediaPeriodInfo.id;
        int nextPeriodIndex = timeline.getNextPeriodIndex(timeline.getIndexOfPeriod(mediaSource$MediaPeriodId.periodUid), this.period, this.window, this.repeatMode, this.shuffleModeEnabled);
        if (nextPeriodIndex == -1) {
            return null;
        }
        Timeline.Period period = this.period;
        boolean z = true;
        int i = timeline.getPeriod(nextPeriodIndex, period, true).windowIndex;
        Object obj = period.uid;
        obj.getClass();
        long j6 = mediaSource$MediaPeriodId.windowSequenceNumber;
        if (timeline.getWindow(i, this.window, 0L).firstPeriodIndex == nextPeriodIndex) {
            Pair periodPositionUs = timeline.getPeriodPositionUs(this.window, this.period, i, -9223372036854775807L, Math.max(0L, j));
            if (periodPositionUs == null) {
                return null;
            }
            obj = periodPositionUs.first;
            long longValue = ((Long) periodPositionUs.second).longValue();
            MediaPeriodHolder mediaPeriodHolder2 = mediaPeriodHolder.next;
            if (mediaPeriodHolder2 == null || !mediaPeriodHolder2.uid.equals(obj)) {
                resolvePeriodUidToWindowSequenceNumberInPreloadPeriods = resolvePeriodUidToWindowSequenceNumberInPreloadPeriods(obj);
                if (resolvePeriodUidToWindowSequenceNumberInPreloadPeriods == -1) {
                    resolvePeriodUidToWindowSequenceNumberInPreloadPeriods = this.nextWindowSequenceNumber;
                    this.nextWindowSequenceNumber = 1 + resolvePeriodUidToWindowSequenceNumberInPreloadPeriods;
                }
            } else {
                resolvePeriodUidToWindowSequenceNumberInPreloadPeriods = mediaPeriodHolder2.info.id.windowSequenceNumber;
            }
            j6 = resolvePeriodUidToWindowSequenceNumberInPreloadPeriods;
            j2 = longValue;
            j3 = -9223372036854775807L;
        } else {
            j2 = 0;
            j3 = 0;
        }
        MediaSource$MediaPeriodId resolveMediaPeriodIdForAds = resolveMediaPeriodIdForAds(timeline, obj, j2, j6, this.window, this.period);
        if (j3 != -9223372036854775807L) {
            j5 = mediaPeriodInfo.requestedContentPositionUs;
            if (j5 != -9223372036854775807L) {
                int i2 = timeline.getPeriodByUid(mediaSource$MediaPeriodId.periodUid, period).adPlaybackState.adGroupCount;
                int i3 = period.adPlaybackState.removedAdGroupCount;
                if (i2 <= 0 || !period.isServerSideInsertedAdGroup(i3) || (i2 <= 1 && period.getAdGroupTimeUs(i3) == Long.MIN_VALUE)) {
                    z = false;
                }
                if (resolveMediaPeriodIdForAds.isAd() && z) {
                    j4 = j2;
                    return getMediaPeriodInfo(timeline, resolveMediaPeriodIdForAds, j5, j4);
                }
                if (z) {
                    j4 = j5;
                    j5 = j3;
                    return getMediaPeriodInfo(timeline, resolveMediaPeriodIdForAds, j5, j4);
                }
            }
        }
        j4 = j2;
        j5 = j3;
        return getMediaPeriodInfo(timeline, resolveMediaPeriodIdForAds, j5, j4);
    }

    public final MediaPeriodInfo getFollowingMediaPeriodInfo(Timeline timeline, MediaPeriodHolder mediaPeriodHolder, long j) {
        MediaPeriodInfo mediaPeriodInfo = mediaPeriodHolder.info;
        long j2 = (mediaPeriodHolder.rendererPositionOffsetUs + mediaPeriodInfo.durationUs) - j;
        if (mediaPeriodInfo.isLastInTimelinePeriod) {
            return getFirstMediaPeriodInfoOfNextPeriod(timeline, mediaPeriodHolder, j2);
        }
        MediaSource$MediaPeriodId mediaSource$MediaPeriodId = mediaPeriodInfo.id;
        Object obj = mediaSource$MediaPeriodId.periodUid;
        Timeline.Period period = this.period;
        timeline.getPeriodByUid(obj, period);
        boolean isAd = mediaSource$MediaPeriodId.isAd();
        Object obj2 = mediaSource$MediaPeriodId.periodUid;
        if (!isAd) {
            int i = mediaSource$MediaPeriodId.nextAdGroupIndex;
            if (i != -1 && period.isLivePostrollPlaceholder(i)) {
                return getFirstMediaPeriodInfoOfNextPeriod(timeline, mediaPeriodHolder, j2);
            }
            int firstAdIndexToPlay = period.getFirstAdIndexToPlay(i);
            boolean z = period.isServerSideInsertedAdGroup(i) && period.getAdState(i, firstAdIndexToPlay) == 3;
            if (firstAdIndexToPlay != period.adPlaybackState.getAdGroup(i).count && !z) {
                return getMediaPeriodInfoForAd(timeline, mediaSource$MediaPeriodId.periodUid, mediaSource$MediaPeriodId.nextAdGroupIndex, firstAdIndexToPlay, mediaPeriodInfo.durationUs, mediaSource$MediaPeriodId.windowSequenceNumber);
            }
            timeline.getPeriodByUid(obj2, period);
            long adGroupTimeUs = period.getAdGroupTimeUs(i);
            return getMediaPeriodInfoForContent(timeline, mediaSource$MediaPeriodId.periodUid, adGroupTimeUs == Long.MIN_VALUE ? period.durationUs : period.adPlaybackState.getAdGroup(i).contentResumeOffsetUs + adGroupTimeUs, mediaPeriodInfo.durationUs, mediaSource$MediaPeriodId.windowSequenceNumber);
        }
        AdPlaybackState adPlaybackState = period.adPlaybackState;
        int i2 = mediaSource$MediaPeriodId.adGroupIndex;
        int i3 = adPlaybackState.getAdGroup(i2).count;
        if (i3 != -1) {
            int nextAdIndexToPlay = period.adPlaybackState.getAdGroup(i2).getNextAdIndexToPlay(mediaSource$MediaPeriodId.adIndexInAdGroup);
            if (nextAdIndexToPlay < i3) {
                return getMediaPeriodInfoForAd(timeline, mediaSource$MediaPeriodId.periodUid, i2, nextAdIndexToPlay, mediaPeriodInfo.requestedContentPositionUs, mediaSource$MediaPeriodId.windowSequenceNumber);
            }
            long j3 = mediaPeriodInfo.requestedContentPositionUs;
            if (j3 == -9223372036854775807L) {
                Pair periodPositionUs = timeline.getPeriodPositionUs(this.window, period, period.windowIndex, -9223372036854775807L, Math.max(0L, j2));
                if (periodPositionUs != null) {
                    j3 = ((Long) periodPositionUs.second).longValue();
                }
            }
            timeline.getPeriodByUid(obj2, period);
            int i4 = mediaSource$MediaPeriodId.adGroupIndex;
            long adGroupTimeUs2 = period.getAdGroupTimeUs(i4);
            return getMediaPeriodInfoForContent(timeline, mediaSource$MediaPeriodId.periodUid, Math.max(adGroupTimeUs2 == Long.MIN_VALUE ? period.durationUs : period.adPlaybackState.getAdGroup(i4).contentResumeOffsetUs + adGroupTimeUs2, j3), mediaPeriodInfo.requestedContentPositionUs, mediaSource$MediaPeriodId.windowSequenceNumber);
        }
        return null;
    }

    public final MediaPeriodInfo getMediaPeriodInfo(Timeline timeline, MediaSource$MediaPeriodId mediaSource$MediaPeriodId, long j, long j2) {
        timeline.getPeriodByUid(mediaSource$MediaPeriodId.periodUid, this.period);
        if (!mediaSource$MediaPeriodId.isAd()) {
            return getMediaPeriodInfoForContent(timeline, mediaSource$MediaPeriodId.periodUid, j2, j, mediaSource$MediaPeriodId.windowSequenceNumber);
        }
        return getMediaPeriodInfoForAd(timeline, mediaSource$MediaPeriodId.periodUid, mediaSource$MediaPeriodId.adGroupIndex, mediaSource$MediaPeriodId.adIndexInAdGroup, j, mediaSource$MediaPeriodId.windowSequenceNumber);
    }

    public final MediaPeriodInfo getMediaPeriodInfoForAd(Timeline timeline, Object obj, int i, int i2, long j, long j2) {
        MediaSource$MediaPeriodId mediaSource$MediaPeriodId = new MediaSource$MediaPeriodId(obj, i, i2, j2, -1);
        Timeline.Period period = this.period;
        long adDurationUs = timeline.getPeriodByUid(obj, period).getAdDurationUs(i, i2);
        long j3 = i2 == period.getFirstAdIndexToPlay(i) ? period.adPlaybackState.adResumePositionUs : 0L;
        return new MediaPeriodInfo(mediaSource$MediaPeriodId, (adDurationUs == -9223372036854775807L || j3 < adDurationUs) ? j3 : Math.max(0L, adDurationUs - 1), j, -9223372036854775807L, adDurationUs, period.isServerSideInsertedAdGroup(i), false, false, false);
    }

    public final MediaPeriodInfo getMediaPeriodInfoForContent(Timeline timeline, Object obj, long j, long j2, long j3) {
        AdPlaybackState.AdGroup adGroup;
        int i;
        boolean z;
        long j4;
        long j5;
        Timeline.Period period = this.period;
        timeline.getPeriodByUid(obj, period);
        int adGroupIndexAfterPositionUs = period.getAdGroupIndexAfterPositionUs(j);
        boolean z2 = adGroupIndexAfterPositionUs != -1 && period.isLivePostrollPlaceholder(adGroupIndexAfterPositionUs);
        if (adGroupIndexAfterPositionUs == -1) {
            AdPlaybackState adPlaybackState = period.adPlaybackState;
            if (adPlaybackState.adGroupCount > 0 && period.isServerSideInsertedAdGroup(adPlaybackState.removedAdGroupCount)) {
                z = true;
            }
            z = false;
            break;
        }
        if (period.isServerSideInsertedAdGroup(adGroupIndexAfterPositionUs) && period.getAdGroupTimeUs(adGroupIndexAfterPositionUs) == period.durationUs && (i = (adGroup = period.adPlaybackState.getAdGroup(adGroupIndexAfterPositionUs)).count) != -1) {
            for (int i2 = 0; i2 < i; i2++) {
                int i3 = adGroup.states[i2];
                if (i3 != 0 && i3 != 1) {
                }
            }
            z = true;
            adGroupIndexAfterPositionUs = -1;
        }
        z = false;
        break;
        MediaSource$MediaPeriodId mediaSource$MediaPeriodId = new MediaSource$MediaPeriodId(adGroupIndexAfterPositionUs, j3, obj);
        boolean z3 = !mediaSource$MediaPeriodId.isAd() && adGroupIndexAfterPositionUs == -1;
        boolean isLastInWindow = isLastInWindow(timeline, mediaSource$MediaPeriodId);
        boolean isLastInTimeline = isLastInTimeline(timeline, mediaSource$MediaPeriodId, z3);
        boolean z4 = (adGroupIndexAfterPositionUs == -1 || !period.isServerSideInsertedAdGroup(adGroupIndexAfterPositionUs) || z2) ? false : true;
        if (adGroupIndexAfterPositionUs == -1 || z2) {
            if (!z) {
                j4 = -9223372036854775807L;
                long j6 = (j4 != -9223372036854775807L || j4 == Long.MIN_VALUE) ? period.durationUs : j4;
                return new MediaPeriodInfo(mediaSource$MediaPeriodId, (j6 != -9223372036854775807L || j < j6) ? j : Math.max(0L, j6 - ((isLastInTimeline || !z) ? 1 : 0)), j2, j4, j6, z4, z3, isLastInWindow, isLastInTimeline);
            }
            j5 = period.durationUs;
        } else {
            j5 = period.getAdGroupTimeUs(adGroupIndexAfterPositionUs);
        }
        j4 = j5;
        if (j4 != -9223372036854775807L) {
        }
        if (j6 != -9223372036854775807L) {
        }
        return new MediaPeriodInfo(mediaSource$MediaPeriodId, (j6 != -9223372036854775807L || j < j6) ? j : Math.max(0L, j6 - ((isLastInTimeline || !z) ? 1 : 0)), j2, j4, j6, z4, z3, isLastInWindow, isLastInTimeline);
    }

    public final MediaPeriodInfo getUpdatedMediaPeriodInfo(Timeline timeline, MediaPeriodInfo mediaPeriodInfo) {
        MediaSource$MediaPeriodId mediaSource$MediaPeriodId = mediaPeriodInfo.id;
        boolean isAd = mediaSource$MediaPeriodId.isAd();
        int i = mediaSource$MediaPeriodId.nextAdGroupIndex;
        boolean z = !isAd && i == -1;
        boolean isLastInWindow = isLastInWindow(timeline, mediaSource$MediaPeriodId);
        boolean isLastInTimeline = isLastInTimeline(timeline, mediaSource$MediaPeriodId, z);
        Object obj = mediaSource$MediaPeriodId.periodUid;
        Timeline.Period period = this.period;
        timeline.getPeriodByUid(obj, period);
        long adGroupTimeUs = (mediaSource$MediaPeriodId.isAd() || i == -1) ? -9223372036854775807L : period.getAdGroupTimeUs(i);
        boolean isAd2 = mediaSource$MediaPeriodId.isAd();
        int i2 = mediaSource$MediaPeriodId.adGroupIndex;
        return new MediaPeriodInfo(mediaSource$MediaPeriodId, mediaPeriodInfo.startPositionUs, mediaPeriodInfo.requestedContentPositionUs, adGroupTimeUs, isAd2 ? period.getAdDurationUs(i2, mediaSource$MediaPeriodId.adIndexInAdGroup) : (adGroupTimeUs == -9223372036854775807L || adGroupTimeUs == Long.MIN_VALUE) ? period.durationUs : adGroupTimeUs, mediaSource$MediaPeriodId.isAd() ? period.isServerSideInsertedAdGroup(i2) : i != -1 && period.isServerSideInsertedAdGroup(i), z, isLastInWindow, isLastInTimeline);
    }

    public final boolean isLastInTimeline(Timeline timeline, MediaSource$MediaPeriodId mediaSource$MediaPeriodId, boolean z) {
        int indexOfPeriod = timeline.getIndexOfPeriod(mediaSource$MediaPeriodId.periodUid);
        if (timeline.getWindow(timeline.getPeriod(indexOfPeriod, this.period, false).windowIndex, this.window, 0L).isDynamic) {
            return false;
        }
        return timeline.getNextPeriodIndex(indexOfPeriod, this.period, this.window, this.repeatMode, this.shuffleModeEnabled) == -1 && z;
    }

    public final boolean isLastInWindow(Timeline timeline, MediaSource$MediaPeriodId mediaSource$MediaPeriodId) {
        if (!(!mediaSource$MediaPeriodId.isAd() && mediaSource$MediaPeriodId.nextAdGroupIndex == -1)) {
            return false;
        }
        Object obj = mediaSource$MediaPeriodId.periodUid;
        return timeline.getWindow(timeline.getPeriodByUid(obj, this.period).windowIndex, this.window, 0L).lastPeriodIndex == timeline.getIndexOfPeriod(obj);
    }

    public final void maybeUpdatePreloadMediaPeriodHolder() {
        MediaPeriodHolder mediaPeriodHolder = this.preloading;
        if (mediaPeriodHolder == null || mediaPeriodHolder.isFullyPreloaded()) {
            this.preloading = null;
            for (int i = 0; i < this.preloadPriorityList.size(); i++) {
                MediaPeriodHolder mediaPeriodHolder2 = (MediaPeriodHolder) this.preloadPriorityList.get(i);
                if (!mediaPeriodHolder2.isFullyPreloaded()) {
                    this.preloading = mediaPeriodHolder2;
                    return;
                }
            }
        }
    }

    public final void notifyQueueUpdate() {
        ImmutableList.Builder builder = ImmutableList.builder();
        for (MediaPeriodHolder mediaPeriodHolder = this.playing; mediaPeriodHolder != null; mediaPeriodHolder = mediaPeriodHolder.next) {
            builder.add(mediaPeriodHolder.info.id);
        }
        MediaPeriodHolder mediaPeriodHolder2 = this.reading;
        this.analyticsCollectorHandler.post(new Util$$ExternalSyntheticLambda3(this, builder, mediaPeriodHolder2 == null ? null : mediaPeriodHolder2.info.id, 3));
    }

    public final boolean removeAfter(MediaPeriodHolder mediaPeriodHolder) {
        Log.checkStateNotNull(mediaPeriodHolder);
        boolean z = false;
        if (mediaPeriodHolder.equals(this.loading)) {
            return false;
        }
        this.loading = mediaPeriodHolder;
        while (true) {
            mediaPeriodHolder = mediaPeriodHolder.next;
            if (mediaPeriodHolder == null) {
                break;
            }
            if (mediaPeriodHolder == this.reading) {
                this.reading = this.playing;
                z = true;
            }
            mediaPeriodHolder.release();
            this.length--;
        }
        MediaPeriodHolder mediaPeriodHolder2 = this.loading;
        mediaPeriodHolder2.getClass();
        if (mediaPeriodHolder2.next != null) {
            mediaPeriodHolder2.disableTrackSelectionsInResult();
            mediaPeriodHolder2.next = null;
            mediaPeriodHolder2.enableTrackSelectionsInResult();
        }
        notifyQueueUpdate();
        return z;
    }

    public final MediaSource$MediaPeriodId resolveMediaPeriodIdForAdsAfterPeriodPositionChange(Timeline timeline, Object obj, long j) {
        long resolvePeriodUidToWindowSequenceNumberInPreloadPeriods;
        int indexOfPeriod;
        Object obj2 = obj;
        Timeline.Period period = this.period;
        int i = timeline.getPeriodByUid(obj2, period).windowIndex;
        Object obj3 = this.oldFrontPeriodUid;
        if (obj3 == null || (indexOfPeriod = timeline.getIndexOfPeriod(obj3)) == -1 || timeline.getPeriod(indexOfPeriod, period, false).windowIndex != i) {
            MediaPeriodHolder mediaPeriodHolder = this.playing;
            while (true) {
                if (mediaPeriodHolder == null) {
                    MediaPeriodHolder mediaPeriodHolder2 = this.playing;
                    while (true) {
                        if (mediaPeriodHolder2 != null) {
                            int indexOfPeriod2 = timeline.getIndexOfPeriod(mediaPeriodHolder2.uid);
                            if (indexOfPeriod2 != -1 && timeline.getPeriod(indexOfPeriod2, period, false).windowIndex == i) {
                                resolvePeriodUidToWindowSequenceNumberInPreloadPeriods = mediaPeriodHolder2.info.id.windowSequenceNumber;
                                break;
                            }
                            mediaPeriodHolder2 = mediaPeriodHolder2.next;
                        } else {
                            resolvePeriodUidToWindowSequenceNumberInPreloadPeriods = resolvePeriodUidToWindowSequenceNumberInPreloadPeriods(obj2);
                            if (resolvePeriodUidToWindowSequenceNumberInPreloadPeriods == -1) {
                                resolvePeriodUidToWindowSequenceNumberInPreloadPeriods = this.nextWindowSequenceNumber;
                                this.nextWindowSequenceNumber = 1 + resolvePeriodUidToWindowSequenceNumberInPreloadPeriods;
                                if (this.playing == null) {
                                    this.oldFrontPeriodUid = obj2;
                                    this.oldFrontPeriodWindowSequenceNumber = resolvePeriodUidToWindowSequenceNumberInPreloadPeriods;
                                }
                            }
                        }
                    }
                } else {
                    if (mediaPeriodHolder.uid.equals(obj2)) {
                        resolvePeriodUidToWindowSequenceNumberInPreloadPeriods = mediaPeriodHolder.info.id.windowSequenceNumber;
                        break;
                    }
                    mediaPeriodHolder = mediaPeriodHolder.next;
                }
            }
        } else {
            resolvePeriodUidToWindowSequenceNumberInPreloadPeriods = this.oldFrontPeriodWindowSequenceNumber;
        }
        timeline.getPeriodByUid(obj2, period);
        int i2 = period.windowIndex;
        Timeline.Window window = this.window;
        timeline.getWindow(i2, window);
        boolean z = false;
        for (int indexOfPeriod3 = timeline.getIndexOfPeriod(obj); indexOfPeriod3 >= window.firstPeriodIndex; indexOfPeriod3--) {
            timeline.getPeriod(indexOfPeriod3, period, true);
            boolean z2 = period.adPlaybackState.adGroupCount > 0;
            z |= z2;
            if (period.getAdGroupIndexForPositionUs(period.durationUs) != -1) {
                obj2 = period.uid;
                obj2.getClass();
            }
            if (z && (!z2 || period.durationUs != 0)) {
                break;
            }
        }
        return resolveMediaPeriodIdForAds(timeline, obj2, j, resolvePeriodUidToWindowSequenceNumberInPreloadPeriods, this.window, this.period);
    }

    public final long resolvePeriodUidToWindowSequenceNumberInPreloadPeriods(Object obj) {
        for (int i = 0; i < this.preloadPriorityList.size(); i++) {
            MediaPeriodHolder mediaPeriodHolder = (MediaPeriodHolder) this.preloadPriorityList.get(i);
            if (mediaPeriodHolder.uid.equals(obj)) {
                return mediaPeriodHolder.info.id.windowSequenceNumber;
            }
        }
        return -1L;
    }

    public final boolean updateForPlaybackModeChange(Timeline timeline) {
        MediaPeriodHolder mediaPeriodHolder;
        MediaPeriodHolder mediaPeriodHolder2 = this.playing;
        if (mediaPeriodHolder2 == null) {
            return true;
        }
        int indexOfPeriod = timeline.getIndexOfPeriod(mediaPeriodHolder2.uid);
        while (true) {
            indexOfPeriod = timeline.getNextPeriodIndex(indexOfPeriod, this.period, this.window, this.repeatMode, this.shuffleModeEnabled);
            while (true) {
                mediaPeriodHolder2.getClass();
                mediaPeriodHolder = mediaPeriodHolder2.next;
                if (mediaPeriodHolder == null || mediaPeriodHolder2.info.isLastInTimelinePeriod) {
                    break;
                }
                mediaPeriodHolder2 = mediaPeriodHolder;
            }
            if (indexOfPeriod == -1 || mediaPeriodHolder == null || timeline.getIndexOfPeriod(mediaPeriodHolder.uid) != indexOfPeriod) {
                break;
            }
            mediaPeriodHolder2 = mediaPeriodHolder;
        }
        boolean removeAfter = removeAfter(mediaPeriodHolder2);
        mediaPeriodHolder2.info = getUpdatedMediaPeriodInfo(timeline, mediaPeriodHolder2.info);
        return !removeAfter;
    }

    public final boolean updateQueuedPeriods(Timeline timeline, long j, long j2) {
        MediaPeriodInfo mediaPeriodInfo;
        MediaPeriodHolder mediaPeriodHolder = this.playing;
        MediaPeriodHolder mediaPeriodHolder2 = null;
        while (mediaPeriodHolder != null) {
            MediaPeriodInfo mediaPeriodInfo2 = mediaPeriodHolder.info;
            if (mediaPeriodHolder2 == null) {
                mediaPeriodInfo = getUpdatedMediaPeriodInfo(timeline, mediaPeriodInfo2);
            } else {
                MediaPeriodInfo followingMediaPeriodInfo = getFollowingMediaPeriodInfo(timeline, mediaPeriodHolder2, j);
                if (followingMediaPeriodInfo == null) {
                    return !removeAfter(mediaPeriodHolder2);
                }
                if (mediaPeriodInfo2.startPositionUs != followingMediaPeriodInfo.startPositionUs || !mediaPeriodInfo2.id.equals(followingMediaPeriodInfo.id)) {
                    return !removeAfter(mediaPeriodHolder2);
                }
                mediaPeriodInfo = followingMediaPeriodInfo;
            }
            mediaPeriodHolder.info = mediaPeriodInfo.copyWithRequestedContentPositionUs(mediaPeriodInfo2.requestedContentPositionUs);
            long j3 = mediaPeriodInfo2.durationUs;
            if (j3 != -9223372036854775807L) {
                long j4 = mediaPeriodInfo.durationUs;
                if (j3 != j4) {
                    mediaPeriodHolder.updateClipping();
                    return (removeAfter(mediaPeriodHolder) || (mediaPeriodHolder == this.reading && !mediaPeriodHolder.info.isFollowedByTransitionToSameStream && ((j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j2 > ((j4 > (-9223372036854775807L) ? 1 : (j4 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : mediaPeriodHolder.rendererPositionOffsetUs + j4) ? 1 : (j2 == ((j4 > (-9223372036854775807L) ? 1 : (j4 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : mediaPeriodHolder.rendererPositionOffsetUs + j4) ? 0 : -1)) >= 0))) ? false : true;
                }
            }
            mediaPeriodHolder2 = mediaPeriodHolder;
            mediaPeriodHolder = mediaPeriodHolder.next;
        }
        return true;
    }
}
