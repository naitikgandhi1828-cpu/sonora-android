package okhttp3;

import androidx.compose.animation.core.AnimationVector;
import androidx.compose.animation.core.Animations;
import androidx.compose.animation.core.FloatAnimationSpec;
import androidx.compose.animation.core.FloatSpringSpec;
import androidx.media3.common.util.Log;
import androidx.media3.exoplayer.text.CuesResolver;
import androidx.media3.extractor.text.CuesWithTiming;
import coil.util.Collections;
import com.google.android.gms.signin.zaa;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import com.google.common.collect.RegularImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import okhttp3.internal.Util;

/* loaded from: classes.dex */
public final class Headers implements Iterable, KMappedMarker {
    public final String[] namesAndValues;

    public Headers(String[] strArr) {
        this.namesAndValues = strArr;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Headers) {
            if (Arrays.equals(this.namesAndValues, ((Headers) obj).namesAndValues)) {
                return true;
            }
        }
        return false;
    }

    public final String get(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        String[] strArr = this.namesAndValues;
        int length = strArr.length - 2;
        int progressionLastElement = zaa.getProgressionLastElement(length, 0, -2);
        if (progressionLastElement <= length) {
            while (!name.equalsIgnoreCase(strArr[length])) {
                if (length != progressionLastElement) {
                    length -= 2;
                }
            }
            return strArr[length + 1];
        }
        return null;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.namesAndValues);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int size = size();
        Pair[] pairArr = new Pair[size];
        for (int i = 0; i < size; i++) {
            pairArr[i] = new Pair(name(i), value(i));
        }
        return Intrinsics.iterator(pairArr);
    }

    public final String name(int i) {
        return this.namesAndValues[i * 2];
    }

    public final Builder newBuilder() {
        Builder builder = new Builder(0);
        ArrayList arrayList = builder.namesAndValues;
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        String[] elements = this.namesAndValues;
        Intrinsics.checkNotNullParameter(elements, "elements");
        arrayList.addAll(ArraysKt.asList(elements));
        return builder;
    }

    public final int size() {
        return this.namesAndValues.length / 2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i = 0; i < size; i++) {
            String name = name(i);
            String value = value(i);
            sb.append(name);
            sb.append(": ");
            if (Util.isSensitiveHeader(name)) {
                value = "██";
            }
            sb.append(value);
            sb.append("\n");
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    public final String value(int i) {
        return this.namesAndValues[(i * 2) + 1];
    }

    public final class Builder implements Animations, CuesResolver {
        public final ArrayList namesAndValues;

        public Builder(int i) {
            switch (i) {
                case 2:
                    this.namesAndValues = new ArrayList();
                    break;
                default:
                    this.namesAndValues = new ArrayList(20);
                    break;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
        @Override // androidx.media3.exoplayer.text.CuesResolver
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean addCues(CuesWithTiming cuesWithTiming, long j) {
            boolean z;
            int size;
            long j2 = cuesWithTiming.startTimeUs;
            Log.checkArgument(j2 != -9223372036854775807L);
            if (j2 <= j) {
                long j3 = cuesWithTiming.endTimeUs;
                if (j3 == -9223372036854775807L || j < j3) {
                    z = true;
                    ArrayList arrayList = this.namesAndValues;
                    for (size = arrayList.size() - 1; size >= 0; size--) {
                        if (j2 >= ((CuesWithTiming) arrayList.get(size)).startTimeUs) {
                            arrayList.add(size + 1, cuesWithTiming);
                            return z;
                        }
                        if (((CuesWithTiming) arrayList.get(size)).startTimeUs <= j) {
                            z = false;
                        }
                    }
                    arrayList.add(0, cuesWithTiming);
                    return z;
                }
            }
            z = false;
            ArrayList arrayList2 = this.namesAndValues;
            while (size >= 0) {
            }
            arrayList2.add(0, cuesWithTiming);
            return z;
        }

        public void addLenient$okhttp(String name, String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            ArrayList arrayList = this.namesAndValues;
            arrayList.add(name);
            arrayList.add(StringsKt.trim(value).toString());
        }

        public void addUnsafeNonAscii(String name, String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            if (name.length() <= 0) {
                throw new IllegalArgumentException("name is empty");
            }
            int length = name.length();
            for (int i = 0; i < length; i++) {
                char charAt = name.charAt(i);
                if ('!' > charAt || charAt >= 127) {
                    throw new IllegalArgumentException(Util.format("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i), name).toString());
                }
            }
            addLenient$okhttp(name, value);
        }

        public Headers build() {
            return new Headers((String[]) this.namesAndValues.toArray(new String[0]));
        }

        @Override // androidx.media3.exoplayer.text.CuesResolver
        public void clear() {
            this.namesAndValues.clear();
        }

        @Override // androidx.media3.exoplayer.text.CuesResolver
        public void discardCuesBeforeTimeUs(long j) {
            int indexOfCuesStartingAfter = getIndexOfCuesStartingAfter(j);
            if (indexOfCuesStartingAfter == 0) {
                return;
            }
            ArrayList arrayList = this.namesAndValues;
            long j2 = ((CuesWithTiming) arrayList.get(indexOfCuesStartingAfter - 1)).endTimeUs;
            if (j2 == -9223372036854775807L || j2 >= j) {
                indexOfCuesStartingAfter--;
            }
            arrayList.subList(0, indexOfCuesStartingAfter).clear();
        }

        @Override // androidx.compose.animation.core.Animations
        public FloatAnimationSpec get(int i) {
            return (FloatSpringSpec) this.namesAndValues.get(i);
        }

        @Override // androidx.media3.exoplayer.text.CuesResolver
        public ImmutableList getCuesAtTimeUs(long j) {
            int indexOfCuesStartingAfter = getIndexOfCuesStartingAfter(j);
            if (indexOfCuesStartingAfter == 0) {
                ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
                return RegularImmutableList.EMPTY;
            }
            CuesWithTiming cuesWithTiming = (CuesWithTiming) this.namesAndValues.get(indexOfCuesStartingAfter - 1);
            long j2 = cuesWithTiming.endTimeUs;
            if (j2 == -9223372036854775807L || j < j2) {
                return cuesWithTiming.cues;
            }
            ImmutableList.Itr itr2 = ImmutableList.EMPTY_ITR;
            return RegularImmutableList.EMPTY;
        }

        public int getIndexOfCuesStartingAfter(long j) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.namesAndValues;
                if (i >= arrayList.size()) {
                    return arrayList.size();
                }
                if (j < ((CuesWithTiming) arrayList.get(i)).startTimeUs) {
                    return i;
                }
                i++;
            }
        }

        @Override // androidx.media3.exoplayer.text.CuesResolver
        public long getNextCueChangeTimeUs(long j) {
            ArrayList arrayList = this.namesAndValues;
            if (arrayList.isEmpty()) {
                return Long.MIN_VALUE;
            }
            if (j < ((CuesWithTiming) arrayList.get(0)).startTimeUs) {
                return ((CuesWithTiming) arrayList.get(0)).startTimeUs;
            }
            for (int i = 1; i < arrayList.size(); i++) {
                CuesWithTiming cuesWithTiming = (CuesWithTiming) arrayList.get(i);
                if (j < cuesWithTiming.startTimeUs) {
                    long j2 = ((CuesWithTiming) arrayList.get(i - 1)).endTimeUs;
                    long j3 = cuesWithTiming.startTimeUs;
                    return (j2 == -9223372036854775807L || j2 <= j || j2 >= j3) ? j3 : j2;
                }
            }
            long j4 = ((CuesWithTiming) Maps.getLast(arrayList)).endTimeUs;
            if (j4 == -9223372036854775807L || j >= j4) {
                return Long.MIN_VALUE;
            }
            return j4;
        }

        @Override // androidx.media3.exoplayer.text.CuesResolver
        public long getPreviousCueChangeTimeUs(long j) {
            ArrayList arrayList = this.namesAndValues;
            if (arrayList.isEmpty() || j < ((CuesWithTiming) arrayList.get(0)).startTimeUs) {
                return -9223372036854775807L;
            }
            for (int i = 1; i < arrayList.size(); i++) {
                long j2 = ((CuesWithTiming) arrayList.get(i)).startTimeUs;
                if (j == j2) {
                    return j2;
                }
                if (j < j2) {
                    CuesWithTiming cuesWithTiming = (CuesWithTiming) arrayList.get(i - 1);
                    long j3 = cuesWithTiming.endTimeUs;
                    return (j3 == -9223372036854775807L || j3 > j) ? cuesWithTiming.startTimeUs : j3;
                }
            }
            CuesWithTiming cuesWithTiming2 = (CuesWithTiming) Maps.getLast(arrayList);
            long j4 = cuesWithTiming2.endTimeUs;
            return (j4 == -9223372036854775807L || j < j4) ? cuesWithTiming2.startTimeUs : j4;
        }

        public void removeAll(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            int i = 0;
            while (true) {
                ArrayList arrayList = this.namesAndValues;
                if (i >= arrayList.size()) {
                    return;
                }
                if (name.equalsIgnoreCase((String) arrayList.get(i))) {
                    arrayList.remove(i);
                    arrayList.remove(i);
                    i -= 2;
                }
                i += 2;
            }
        }

        public Builder(float f, float f2, AnimationVector animationVector) {
            IntRange until = Collections.until(0, animationVector.getSize$animation_core_release());
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(until, 10));
            IntProgressionIterator it = until.iterator();
            while (it.hasNext) {
                arrayList.add(new FloatSpringSpec(f, f2, animationVector.get$animation_core_release(it.nextInt())));
            }
            this.namesAndValues = arrayList;
        }
    }
}
