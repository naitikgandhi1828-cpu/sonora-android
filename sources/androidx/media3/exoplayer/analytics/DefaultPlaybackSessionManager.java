package androidx.media3.exoplayer.analytics;

import android.media.metrics.PlaybackMetrics;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.ExoPlayer$Builder$$ExternalSyntheticLambda4;
import androidx.media3.exoplayer.audio.AudioCapabilities$$ExternalSyntheticApiModelOutline0;
import androidx.media3.exoplayer.source.MediaSource$MediaPeriodId;
import java.util.HashMap;
import java.util.Random;

/* loaded from: classes.dex */
public final class DefaultPlaybackSessionManager {
    public static final ExoPlayer$Builder$$ExternalSyntheticLambda4 DEFAULT_SESSION_ID_GENERATOR = new ExoPlayer$Builder$$ExternalSyntheticLambda4(2);
    public static final Random RANDOM = new Random();
    public String currentSessionId;
    public MediaMetricsListener listener;
    public final Timeline.Window window = new Timeline.Window();
    public final Timeline.Period period = new Timeline.Period();
    public final HashMap sessions = new HashMap();
    public Timeline currentTimeline = Timeline.EMPTY;
    public long lastRemovedCurrentWindowSequenceNumber = -1;

    public final class SessionDescriptor {
        public final MediaSource$MediaPeriodId adMediaPeriodId;
        public boolean isActive;
        public boolean isCreated;
        public final String sessionId;
        public int windowIndex;
        public long windowSequenceNumber;

        public SessionDescriptor(String str, int i, MediaSource$MediaPeriodId mediaSource$MediaPeriodId) {
            this.sessionId = str;
            this.windowIndex = i;
            this.windowSequenceNumber = mediaSource$MediaPeriodId == null ? -1L : mediaSource$MediaPeriodId.windowSequenceNumber;
            if (mediaSource$MediaPeriodId == null || !mediaSource$MediaPeriodId.isAd()) {
                return;
            }
            this.adMediaPeriodId = mediaSource$MediaPeriodId;
        }

        public final boolean isFinishedAtEventTime(AnalyticsListener$EventTime analyticsListener$EventTime) {
            MediaSource$MediaPeriodId mediaSource$MediaPeriodId = analyticsListener$EventTime.mediaPeriodId;
            if (mediaSource$MediaPeriodId == null) {
                return this.windowIndex != analyticsListener$EventTime.windowIndex;
            }
            long j = this.windowSequenceNumber;
            if (j == -1) {
                return false;
            }
            if (mediaSource$MediaPeriodId.windowSequenceNumber > j) {
                return true;
            }
            MediaSource$MediaPeriodId mediaSource$MediaPeriodId2 = this.adMediaPeriodId;
            if (mediaSource$MediaPeriodId2 == null) {
                return false;
            }
            Timeline timeline = analyticsListener$EventTime.timeline;
            int indexOfPeriod = timeline.getIndexOfPeriod(mediaSource$MediaPeriodId.periodUid);
            int indexOfPeriod2 = timeline.getIndexOfPeriod(mediaSource$MediaPeriodId2.periodUid);
            if (mediaSource$MediaPeriodId.windowSequenceNumber < mediaSource$MediaPeriodId2.windowSequenceNumber || indexOfPeriod < indexOfPeriod2) {
                return false;
            }
            if (indexOfPeriod > indexOfPeriod2) {
                return true;
            }
            boolean isAd = mediaSource$MediaPeriodId.isAd();
            int i = mediaSource$MediaPeriodId2.adGroupIndex;
            if (!isAd) {
                int i2 = mediaSource$MediaPeriodId.nextAdGroupIndex;
                return i2 == -1 || i2 > i;
            }
            int i3 = mediaSource$MediaPeriodId.adGroupIndex;
            if (i3 > i) {
                return true;
            }
            if (i3 == i) {
                if (mediaSource$MediaPeriodId.adIndexInAdGroup > mediaSource$MediaPeriodId2.adIndexInAdGroup) {
                    return true;
                }
            }
            return false;
        }

        /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
        
            if (r0 < r8.getWindowCount()) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean tryResolvingToNewTimeline(Timeline timeline, Timeline timeline2) {
            int i = this.windowIndex;
            if (i < timeline.getWindowCount()) {
                DefaultPlaybackSessionManager defaultPlaybackSessionManager = DefaultPlaybackSessionManager.this;
                timeline.getWindow(i, defaultPlaybackSessionManager.window);
                Timeline.Window window = defaultPlaybackSessionManager.window;
                for (int i2 = window.firstPeriodIndex; i2 <= window.lastPeriodIndex; i2++) {
                    int indexOfPeriod = timeline2.getIndexOfPeriod(timeline.getUidOfPeriod(i2));
                    if (indexOfPeriod != -1) {
                        i = timeline2.getPeriod(indexOfPeriod, defaultPlaybackSessionManager.period, false).windowIndex;
                        break;
                    }
                }
                i = -1;
            }
            this.windowIndex = i;
            if (i == -1) {
                return false;
            }
            MediaSource$MediaPeriodId mediaSource$MediaPeriodId = this.adMediaPeriodId;
            return mediaSource$MediaPeriodId == null || timeline2.getIndexOfPeriod(mediaSource$MediaPeriodId.periodUid) != -1;
        }
    }

    public final void clearCurrentSession(SessionDescriptor sessionDescriptor) {
        long j = sessionDescriptor.windowSequenceNumber;
        if (j != -1) {
            this.lastRemovedCurrentWindowSequenceNumber = j;
        }
        this.currentSessionId = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0041, code lost:
    
        if (r13 != (-1)) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0097 A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SessionDescriptor getOrAddSession(int i, MediaSource$MediaPeriodId mediaSource$MediaPeriodId) {
        long j;
        long j2;
        HashMap hashMap = this.sessions;
        SessionDescriptor sessionDescriptor = null;
        long j3 = Long.MAX_VALUE;
        for (SessionDescriptor sessionDescriptor2 : hashMap.values()) {
            if (sessionDescriptor2.windowSequenceNumber == -1 && i == sessionDescriptor2.windowIndex && mediaSource$MediaPeriodId != null) {
                DefaultPlaybackSessionManager defaultPlaybackSessionManager = DefaultPlaybackSessionManager.this;
                SessionDescriptor sessionDescriptor3 = (SessionDescriptor) defaultPlaybackSessionManager.sessions.get(defaultPlaybackSessionManager.currentSessionId);
                if (sessionDescriptor3 != null) {
                    j2 = sessionDescriptor3.windowSequenceNumber;
                }
                j2 = 1 + defaultPlaybackSessionManager.lastRemovedCurrentWindowSequenceNumber;
                long j4 = mediaSource$MediaPeriodId.windowSequenceNumber;
                if (j4 >= j2) {
                    sessionDescriptor2.windowSequenceNumber = j4;
                }
            }
            MediaSource$MediaPeriodId mediaSource$MediaPeriodId2 = sessionDescriptor2.adMediaPeriodId;
            if (mediaSource$MediaPeriodId != null) {
                long j5 = mediaSource$MediaPeriodId.windowSequenceNumber;
                if (mediaSource$MediaPeriodId2 == null) {
                    if (!mediaSource$MediaPeriodId.isAd() && j5 == sessionDescriptor2.windowSequenceNumber) {
                        j = sessionDescriptor2.windowSequenceNumber;
                        if (j == -1) {
                        }
                        sessionDescriptor = sessionDescriptor2;
                        j3 = j;
                    }
                } else if (j5 == mediaSource$MediaPeriodId2.windowSequenceNumber && mediaSource$MediaPeriodId.adGroupIndex == mediaSource$MediaPeriodId2.adGroupIndex && mediaSource$MediaPeriodId.adIndexInAdGroup == mediaSource$MediaPeriodId2.adIndexInAdGroup) {
                    j = sessionDescriptor2.windowSequenceNumber;
                    if (j == -1) {
                    }
                    sessionDescriptor = sessionDescriptor2;
                    j3 = j;
                }
            } else if (i == sessionDescriptor2.windowIndex) {
                j = sessionDescriptor2.windowSequenceNumber;
                if (j == -1 || j < j3) {
                    sessionDescriptor = sessionDescriptor2;
                    j3 = j;
                } else if (j == j3) {
                    int i2 = Util.SDK_INT;
                    if (sessionDescriptor.adMediaPeriodId != null && mediaSource$MediaPeriodId2 != null) {
                        sessionDescriptor = sessionDescriptor2;
                    }
                }
            }
        }
        if (sessionDescriptor != null) {
            return sessionDescriptor;
        }
        String str = (String) DEFAULT_SESSION_ID_GENERATOR.get();
        SessionDescriptor sessionDescriptor4 = new SessionDescriptor(str, i, mediaSource$MediaPeriodId);
        hashMap.put(str, sessionDescriptor4);
        return sessionDescriptor4;
    }

    public final synchronized String getSessionForMediaPeriodId(Timeline timeline, MediaSource$MediaPeriodId mediaSource$MediaPeriodId) {
        return getOrAddSession(timeline.getPeriodByUid(mediaSource$MediaPeriodId.periodUid, this.period).windowIndex, mediaSource$MediaPeriodId).sessionId;
    }

    public final void updateCurrentSession(AnalyticsListener$EventTime analyticsListener$EventTime) {
        MediaSource$MediaPeriodId mediaSource$MediaPeriodId;
        boolean isEmpty = analyticsListener$EventTime.timeline.isEmpty();
        HashMap hashMap = this.sessions;
        if (isEmpty) {
            String str = this.currentSessionId;
            if (str != null) {
                SessionDescriptor sessionDescriptor = (SessionDescriptor) hashMap.get(str);
                sessionDescriptor.getClass();
                clearCurrentSession(sessionDescriptor);
                return;
            }
            return;
        }
        SessionDescriptor sessionDescriptor2 = (SessionDescriptor) hashMap.get(this.currentSessionId);
        int i = analyticsListener$EventTime.windowIndex;
        MediaSource$MediaPeriodId mediaSource$MediaPeriodId2 = analyticsListener$EventTime.mediaPeriodId;
        this.currentSessionId = getOrAddSession(i, mediaSource$MediaPeriodId2).sessionId;
        updateSessions(analyticsListener$EventTime);
        if (mediaSource$MediaPeriodId2 == null || !mediaSource$MediaPeriodId2.isAd()) {
            return;
        }
        long j = mediaSource$MediaPeriodId2.windowSequenceNumber;
        if (sessionDescriptor2 != null && sessionDescriptor2.windowSequenceNumber == j && (mediaSource$MediaPeriodId = sessionDescriptor2.adMediaPeriodId) != null && mediaSource$MediaPeriodId.adGroupIndex == mediaSource$MediaPeriodId2.adGroupIndex && mediaSource$MediaPeriodId.adIndexInAdGroup == mediaSource$MediaPeriodId2.adIndexInAdGroup) {
            return;
        }
        getOrAddSession(i, new MediaSource$MediaPeriodId(j, mediaSource$MediaPeriodId2.periodUid));
        this.listener.getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0034 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036 A[Catch: all -> 0x0050, TRY_ENTER, TryCatch #0 {, blocks: (B:3:0x0001, B:8:0x0010, B:10:0x0014, B:12:0x0024, B:19:0x0036, B:21:0x0042, B:23:0x0048, B:27:0x002b, B:29:0x0053, B:31:0x005f, B:32:0x0063, B:34:0x0068, B:36:0x006e, B:38:0x0085, B:39:0x00b3, B:41:0x00b7, B:42:0x00be, B:44:0x00c8, B:46:0x00cc, B:48:0x00d9, B:51:0x00e0), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void updateSessions(AnalyticsListener$EventTime analyticsListener$EventTime) {
        PlaybackMetrics.Builder playerName;
        PlaybackMetrics.Builder playerVersion;
        long j;
        this.listener.getClass();
        if (analyticsListener$EventTime.timeline.isEmpty()) {
            return;
        }
        MediaSource$MediaPeriodId mediaSource$MediaPeriodId = analyticsListener$EventTime.mediaPeriodId;
        if (mediaSource$MediaPeriodId != null) {
            long j2 = mediaSource$MediaPeriodId.windowSequenceNumber;
            SessionDescriptor sessionDescriptor = (SessionDescriptor) this.sessions.get(this.currentSessionId);
            if (sessionDescriptor != null) {
                j = sessionDescriptor.windowSequenceNumber;
                if (j != -1) {
                    if (j2 >= j) {
                        return;
                    }
                    SessionDescriptor sessionDescriptor2 = (SessionDescriptor) this.sessions.get(this.currentSessionId);
                    if (sessionDescriptor2 != null && sessionDescriptor2.windowSequenceNumber == -1 && sessionDescriptor2.windowIndex != analyticsListener$EventTime.windowIndex) {
                        return;
                    }
                }
            }
            j = this.lastRemovedCurrentWindowSequenceNumber + 1;
            if (j2 >= j) {
            }
        }
        SessionDescriptor orAddSession = getOrAddSession(analyticsListener$EventTime.windowIndex, analyticsListener$EventTime.mediaPeriodId);
        if (this.currentSessionId == null) {
            this.currentSessionId = orAddSession.sessionId;
        }
        MediaSource$MediaPeriodId mediaSource$MediaPeriodId2 = analyticsListener$EventTime.mediaPeriodId;
        if (mediaSource$MediaPeriodId2 != null && mediaSource$MediaPeriodId2.isAd()) {
            MediaSource$MediaPeriodId mediaSource$MediaPeriodId3 = analyticsListener$EventTime.mediaPeriodId;
            Object obj = mediaSource$MediaPeriodId3.periodUid;
            SessionDescriptor orAddSession2 = getOrAddSession(analyticsListener$EventTime.windowIndex, new MediaSource$MediaPeriodId(mediaSource$MediaPeriodId3.adGroupIndex, mediaSource$MediaPeriodId3.windowSequenceNumber, obj));
            if (!orAddSession2.isCreated) {
                orAddSession2.isCreated = true;
                analyticsListener$EventTime.timeline.getPeriodByUid(analyticsListener$EventTime.mediaPeriodId.periodUid, this.period);
                Math.max(0L, Util.usToMs(this.period.getAdGroupTimeUs(analyticsListener$EventTime.mediaPeriodId.adGroupIndex)) + Util.usToMs(this.period.positionInWindowUs));
                this.listener.getClass();
            }
        }
        if (!orAddSession.isCreated) {
            orAddSession.isCreated = true;
            this.listener.getClass();
        }
        if (orAddSession.sessionId.equals(this.currentSessionId) && !orAddSession.isActive) {
            orAddSession.isActive = true;
            MediaMetricsListener mediaMetricsListener = this.listener;
            String str = orAddSession.sessionId;
            mediaMetricsListener.getClass();
            MediaSource$MediaPeriodId mediaSource$MediaPeriodId4 = analyticsListener$EventTime.mediaPeriodId;
            if (mediaSource$MediaPeriodId4 == null || !mediaSource$MediaPeriodId4.isAd()) {
                mediaMetricsListener.finishCurrentSession();
                mediaMetricsListener.activeSessionId = str;
                playerName = AudioCapabilities$$ExternalSyntheticApiModelOutline0.m().setPlayerName("AndroidXMedia3");
                playerVersion = playerName.setPlayerVersion("1.5.1");
                mediaMetricsListener.metricsBuilder = playerVersion;
                mediaMetricsListener.maybeUpdateTimelineMetadata(analyticsListener$EventTime.timeline, analyticsListener$EventTime.mediaPeriodId);
            }
        }
    }
}
