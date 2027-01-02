package androidx.media3.exoplayer;

import android.util.Pair;
import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.ForwardingTimeline;
import androidx.media3.exoplayer.source.ShuffleOrder;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class PlaylistTimeline extends Timeline {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final int childCount;
    public final HashMap childIndexByUid;
    public final int[] firstPeriodInChildIndices;
    public final int[] firstWindowInChildIndices;
    public final int periodCount;
    public final ShuffleOrder shuffleOrder;
    public final Timeline[] timelines;
    public final Object[] uids;
    public final int windowCount;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PlaylistTimeline(ArrayList arrayList, ShuffleOrder shuffleOrder) {
        this(r0, r1, shuffleOrder);
        Timeline[] timelineArr = new Timeline[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            timelineArr[i2] = ((MediaSourceInfoHolder) it.next()).getTimeline();
            i2++;
        }
        Object[] objArr = new Object[arrayList.size()];
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            objArr[i] = ((MediaSourceInfoHolder) it2.next()).getUid();
            i++;
        }
    }

    @Override // androidx.media3.common.Timeline
    public final int getFirstWindowIndex(boolean z) {
        if (this.childCount == 0) {
            return -1;
        }
        int firstIndex = z ? this.shuffleOrder.getFirstIndex() : 0;
        do {
            Timeline[] timelineArr = this.timelines;
            if (!timelineArr[firstIndex].isEmpty()) {
                return timelineArr[firstIndex].getFirstWindowIndex(z) + this.firstWindowInChildIndices[firstIndex];
            }
            firstIndex = getNextChildIndex(firstIndex, z);
        } while (firstIndex != -1);
        return -1;
    }

    @Override // androidx.media3.common.Timeline
    public final int getIndexOfPeriod(Object obj) {
        int indexOfPeriod;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        Integer num = (Integer) this.childIndexByUid.get(obj2);
        int intValue = num == null ? -1 : num.intValue();
        if (intValue == -1 || (indexOfPeriod = this.timelines[intValue].getIndexOfPeriod(obj3)) == -1) {
            return -1;
        }
        return this.firstPeriodInChildIndices[intValue] + indexOfPeriod;
    }

    @Override // androidx.media3.common.Timeline
    public final int getLastWindowIndex(boolean z) {
        int i = this.childCount;
        if (i == 0) {
            return -1;
        }
        int lastIndex = z ? this.shuffleOrder.getLastIndex() : i - 1;
        do {
            Timeline[] timelineArr = this.timelines;
            if (!timelineArr[lastIndex].isEmpty()) {
                return timelineArr[lastIndex].getLastWindowIndex(z) + this.firstWindowInChildIndices[lastIndex];
            }
            lastIndex = getPreviousChildIndex(lastIndex, z);
        } while (lastIndex != -1);
        return -1;
    }

    public final int getNextChildIndex(int i, boolean z) {
        if (z) {
            return this.shuffleOrder.getNextIndex(i);
        }
        if (i < this.childCount - 1) {
            return i + 1;
        }
        return -1;
    }

    @Override // androidx.media3.common.Timeline
    public final int getNextWindowIndex(int i, int i2, boolean z) {
        int[] iArr = this.firstWindowInChildIndices;
        int binarySearchFloor = Util.binarySearchFloor(iArr, i + 1, false, false);
        int i3 = iArr[binarySearchFloor];
        Timeline[] timelineArr = this.timelines;
        int nextWindowIndex = timelineArr[binarySearchFloor].getNextWindowIndex(i - i3, i2 != 2 ? i2 : 0, z);
        if (nextWindowIndex != -1) {
            return i3 + nextWindowIndex;
        }
        int nextChildIndex = getNextChildIndex(binarySearchFloor, z);
        while (nextChildIndex != -1 && timelineArr[nextChildIndex].isEmpty()) {
            nextChildIndex = getNextChildIndex(nextChildIndex, z);
        }
        if (nextChildIndex != -1) {
            return timelineArr[nextChildIndex].getFirstWindowIndex(z) + iArr[nextChildIndex];
        }
        if (i2 == 2) {
            return getFirstWindowIndex(z);
        }
        return -1;
    }

    @Override // androidx.media3.common.Timeline
    public final Timeline.Period getPeriod(int i, Timeline.Period period, boolean z) {
        int[] iArr = this.firstPeriodInChildIndices;
        int binarySearchFloor = Util.binarySearchFloor(iArr, i + 1, false, false);
        int i2 = this.firstWindowInChildIndices[binarySearchFloor];
        this.timelines[binarySearchFloor].getPeriod(i - iArr[binarySearchFloor], period, z);
        period.windowIndex += i2;
        if (z) {
            Object obj = this.uids[binarySearchFloor];
            Object obj2 = period.uid;
            obj2.getClass();
            period.uid = Pair.create(obj, obj2);
        }
        return period;
    }

    @Override // androidx.media3.common.Timeline
    public final Timeline.Period getPeriodByUid(Object obj, Timeline.Period period) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        Integer num = (Integer) this.childIndexByUid.get(obj2);
        int intValue = num == null ? -1 : num.intValue();
        int i = this.firstWindowInChildIndices[intValue];
        this.timelines[intValue].getPeriodByUid(obj3, period);
        period.windowIndex += i;
        period.uid = obj;
        return period;
    }

    @Override // androidx.media3.common.Timeline
    public final int getPeriodCount() {
        return this.periodCount;
    }

    public final int getPreviousChildIndex(int i, boolean z) {
        if (z) {
            return this.shuffleOrder.getPreviousIndex(i);
        }
        if (i > 0) {
            return i - 1;
        }
        return -1;
    }

    @Override // androidx.media3.common.Timeline
    public final int getPreviousWindowIndex(int i, int i2, boolean z) {
        int[] iArr = this.firstWindowInChildIndices;
        int binarySearchFloor = Util.binarySearchFloor(iArr, i + 1, false, false);
        int i3 = iArr[binarySearchFloor];
        Timeline[] timelineArr = this.timelines;
        int previousWindowIndex = timelineArr[binarySearchFloor].getPreviousWindowIndex(i - i3, i2 != 2 ? i2 : 0, z);
        if (previousWindowIndex != -1) {
            return i3 + previousWindowIndex;
        }
        int previousChildIndex = getPreviousChildIndex(binarySearchFloor, z);
        while (previousChildIndex != -1 && timelineArr[previousChildIndex].isEmpty()) {
            previousChildIndex = getPreviousChildIndex(previousChildIndex, z);
        }
        if (previousChildIndex != -1) {
            return timelineArr[previousChildIndex].getLastWindowIndex(z) + iArr[previousChildIndex];
        }
        if (i2 == 2) {
            return getLastWindowIndex(z);
        }
        return -1;
    }

    @Override // androidx.media3.common.Timeline
    public final Object getUidOfPeriod(int i) {
        int[] iArr = this.firstPeriodInChildIndices;
        int binarySearchFloor = Util.binarySearchFloor(iArr, i + 1, false, false);
        return Pair.create(this.uids[binarySearchFloor], this.timelines[binarySearchFloor].getUidOfPeriod(i - iArr[binarySearchFloor]));
    }

    @Override // androidx.media3.common.Timeline
    public final Timeline.Window getWindow(int i, Timeline.Window window, long j) {
        int[] iArr = this.firstWindowInChildIndices;
        int binarySearchFloor = Util.binarySearchFloor(iArr, i + 1, false, false);
        int i2 = iArr[binarySearchFloor];
        int i3 = this.firstPeriodInChildIndices[binarySearchFloor];
        this.timelines[binarySearchFloor].getWindow(i - i2, window, j);
        Object obj = this.uids[binarySearchFloor];
        if (!Timeline.Window.SINGLE_WINDOW_UID.equals(window.uid)) {
            obj = Pair.create(obj, window.uid);
        }
        window.uid = obj;
        window.firstPeriodIndex += i3;
        window.lastPeriodIndex += i3;
        return window;
    }

    @Override // androidx.media3.common.Timeline
    public final int getWindowCount() {
        return this.windowCount;
    }

    /* renamed from: androidx.media3.exoplayer.PlaylistTimeline$1, reason: invalid class name */
    public final class AnonymousClass1 extends ForwardingTimeline {
        public final /* synthetic */ int $r8$classId = 0;
        public final Object window;

        public AnonymousClass1(Timeline timeline, MediaItem mediaItem) {
            super(timeline);
            this.window = mediaItem;
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        public Timeline.Period getPeriod(int i, Timeline.Period period, boolean z) {
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    Timeline timeline = this.timeline;
                    Timeline.Period period2 = timeline.getPeriod(i, period, z);
                    if (timeline.getWindow(period2.windowIndex, (Timeline.Window) this.window, 0L).isLive()) {
                        period2.set(period.id, period.uid, period.windowIndex, period.durationUs, period.positionInWindowUs, AdPlaybackState.NONE, true);
                    } else {
                        period2.isPlaceholder = true;
                    }
                    return period2;
                default:
                    return super.getPeriod(i, period, z);
            }
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        public Timeline.Window getWindow(int i, Timeline.Window window, long j) {
            switch (this.$r8$classId) {
                case 1:
                    super.getWindow(i, window, j);
                    MediaItem mediaItem = (MediaItem) this.window;
                    window.mediaItem = mediaItem;
                    MediaItem.LocalConfiguration localConfiguration = mediaItem.localConfiguration;
                    window.getClass();
                    return window;
                default:
                    return super.getWindow(i, window, j);
            }
        }

        public AnonymousClass1(Timeline timeline) {
            super(timeline);
            this.window = new Timeline.Window();
        }
    }

    public PlaylistTimeline(Timeline[] timelineArr, Object[] objArr, ShuffleOrder shuffleOrder) {
        this.shuffleOrder = shuffleOrder;
        this.childCount = shuffleOrder.getLength();
        int length = timelineArr.length;
        this.timelines = timelineArr;
        this.firstPeriodInChildIndices = new int[length];
        this.firstWindowInChildIndices = new int[length];
        this.uids = objArr;
        this.childIndexByUid = new HashMap();
        int length2 = timelineArr.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i < length2) {
            Timeline timeline = timelineArr[i];
            this.timelines[i4] = timeline;
            this.firstWindowInChildIndices[i4] = i2;
            this.firstPeriodInChildIndices[i4] = i3;
            i2 += timeline.getWindowCount();
            i3 += this.timelines[i4].getPeriodCount();
            this.childIndexByUid.put(objArr[i4], Integer.valueOf(i4));
            i++;
            i4++;
        }
        this.windowCount = i2;
        this.periodCount = i3;
    }
}
