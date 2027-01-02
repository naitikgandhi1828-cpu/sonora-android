package androidx.media3.extractor.text;

import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.session.DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0;
import com.google.common.collect.ByFunctionOrdering;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.NaturalOrdering;
import com.google.common.collect.RegularImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class CuesWithTimingSubtitle implements Subtitle {
    public static final ByFunctionOrdering CUES_BY_START_TIME_ASCENDING;
    public final ImmutableList eventCues;
    public final long[] eventTimesUs;

    static {
        NaturalOrdering naturalOrdering = NaturalOrdering.INSTANCE;
        DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0 defaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0 = new DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0(13);
        naturalOrdering.getClass();
        CUES_BY_START_TIME_ASCENDING = new ByFunctionOrdering(defaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0, naturalOrdering);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public CuesWithTimingSubtitle(RegularImmutableList regularImmutableList) {
        int i = 0;
        long j = -9223372036854775807L;
        if (regularImmutableList.size() == 1) {
            Iterator<E> it = regularImmutableList.iterator();
            Object next = it.next();
            if (it.hasNext()) {
                StringBuilder sb = new StringBuilder("expected one element but was: <");
                sb.append(next);
                while (i < 4 && it.hasNext()) {
                    sb.append(", ");
                    sb.append(it.next());
                    i++;
                }
                if (it.hasNext()) {
                    sb.append(", ...");
                }
                sb.append('>');
                throw new IllegalArgumentException(sb.toString());
            }
            CuesWithTiming cuesWithTiming = (CuesWithTiming) next;
            long j2 = cuesWithTiming.startTimeUs;
            long j3 = j2 == -9223372036854775807L ? 0L : j2;
            long j4 = cuesWithTiming.durationUs;
            ImmutableList immutableList = cuesWithTiming.cues;
            if (j4 == -9223372036854775807L) {
                this.eventCues = ImmutableList.of((Object) immutableList);
                this.eventTimesUs = new long[]{j3};
                return;
            } else {
                this.eventCues = ImmutableList.of((Object) immutableList, (Object) ImmutableList.of());
                this.eventTimesUs = new long[]{j3, j4 + j3};
                return;
            }
        }
        long[] jArr = new long[regularImmutableList.size() * 2];
        this.eventTimesUs = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        RegularImmutableList sortedCopyOf = ImmutableList.sortedCopyOf(CUES_BY_START_TIME_ASCENDING, regularImmutableList);
        int i2 = 0;
        while (i < sortedCopyOf.size()) {
            CuesWithTiming cuesWithTiming2 = (CuesWithTiming) sortedCopyOf.get(i);
            long j5 = cuesWithTiming2.startTimeUs;
            j5 = j5 == j ? 0L : j5;
            long j6 = cuesWithTiming2.durationUs;
            long j7 = j5 + j6;
            ImmutableList immutableList2 = cuesWithTiming2.cues;
            if (i2 != 0) {
                int i3 = i2 - 1;
                long j8 = this.eventTimesUs[i3];
                if (j8 >= j5) {
                    if (j8 == j5 && ((ImmutableList) arrayList.get(i3)).isEmpty()) {
                        arrayList.set(i3, immutableList2);
                    } else {
                        Log.w("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                        this.eventTimesUs[i3] = j5;
                        arrayList.set(i3, immutableList2);
                    }
                    if (j6 == -9223372036854775807L) {
                        this.eventTimesUs[i2] = j7;
                        arrayList.add(ImmutableList.of());
                        i2++;
                    }
                    i++;
                    j = -9223372036854775807L;
                }
            }
            this.eventTimesUs[i2] = j5;
            arrayList.add(immutableList2);
            i2++;
            if (j6 == -9223372036854775807L) {
            }
            i++;
            j = -9223372036854775807L;
        }
        this.eventCues = ImmutableList.copyOf((Collection) arrayList);
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public final List getCues(long j) {
        int binarySearchFloor = Util.binarySearchFloor(this.eventTimesUs, j, false);
        return binarySearchFloor == -1 ? ImmutableList.of() : (ImmutableList) this.eventCues.get(binarySearchFloor);
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public final long getEventTime(int i) {
        Log.checkArgument(i < this.eventCues.size());
        return this.eventTimesUs[i];
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public final int getEventTimeCount() {
        return this.eventCues.size();
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public final int getNextEventTimeIndex(long j) {
        int binarySearchCeil = Util.binarySearchCeil(this.eventTimesUs, j, false);
        if (binarySearchCeil < this.eventCues.size()) {
            return binarySearchCeil;
        }
        return -1;
    }
}
