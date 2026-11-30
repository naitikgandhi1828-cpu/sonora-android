package com.google.common.base;

import android.os.Handler;
import android.util.Log;
import android.util.SparseArray;
import androidx.collection.MutableObjectIntMap;
import androidx.collection.ObjectIntMapKt;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.foundation.lazy.layout.DefaultLazyKey;
import androidx.compose.foundation.lazy.layout.IntervalList$Interval;
import androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent$Interval;
import androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap;
import androidx.compose.foundation.lazy.layout.LazyLayoutKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.drm.FrameworkMediaDrm$$ExternalSyntheticLambda0;
import androidx.media3.exoplayer.mediacodec.MediaCodecAdapter;
import androidx.media3.exoplayer.source.MediaSource$MediaPeriodId;
import androidx.media3.exoplayer.source.MediaSourceEventListener$EventDispatcher$ListenerAndHandler;
import androidx.media3.exoplayer.video.MediaCodecVideoRenderer;
import androidx.media3.extractor.BinarySearchSeeker$TimestampSearchResult;
import androidx.media3.extractor.BinarySearchSeeker$TimestampSeeker;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.ts.TsUtil;
import androidx.media3.session.MediaLibrarySessionImpl;
import androidx.media3.session.MediaNotificationManager$$ExternalSyntheticLambda7;
import androidx.media3.session.MediaSession$ControllerInfo;
import androidx.media3.session.MediaSessionLegacyStub;
import coil.request.RequestService;
import coil.util.Bitmaps;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap$Builder$DuplicateKey;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.util.concurrent.FutureCallback;
import com.sonora.player.audio.dsp.DspParams;
import com.sonora.player.library.MediaLibrary$$ExternalSyntheticLambda5;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.json.internal.JsonPath$Tombstone;
import okhttp3.Protocol;

/* loaded from: classes.dex */
public class Splitter implements LazyLayoutKeyIndexMap, BinarySearchSeeker$TimestampSeeker, FutureCallback {
    public final /* synthetic */ int $r8$classId;
    public int limit;
    public Object strategy;
    public Object trimmer;

    public /* synthetic */ Splitter(int i, char c) {
        this.$r8$classId = i;
    }

    public void addInterval(int i, LazyLayoutIntervalContent$Interval lazyLayoutIntervalContent$Interval) {
        if (i < 0) {
            throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m("size should be >=0, but was ", i).toString());
        }
        if (i == 0) {
            return;
        }
        IntervalList$Interval intervalList$Interval = new IntervalList$Interval(this.limit, i, lazyLayoutIntervalContent$Interval);
        this.limit += i;
        ((MutableVector) this.trimmer).add(intervalList$Interval);
    }

    public ImmutableMap buildOrThrow() {
        RegularImmutableMap regularImmutableMap;
        ImmutableMap$Builder$DuplicateKey immutableMap$Builder$DuplicateKey = (ImmutableMap$Builder$DuplicateKey) this.strategy;
        if (immutableMap$Builder$DuplicateKey != null) {
            throw immutableMap$Builder$DuplicateKey.exception();
        }
        int i = this.limit;
        Object[] objArr = (Object[]) this.trimmer;
        if (i == 0) {
            regularImmutableMap = RegularImmutableMap.EMPTY;
        } else if (i == 1) {
            Objects.requireNonNull(objArr[0]);
            Objects.requireNonNull(objArr[1]);
            regularImmutableMap = new RegularImmutableMap(1, null, objArr);
        } else {
            Bitmaps.checkPositionIndex(i, objArr.length >> 1);
            Object createHashTable = RegularImmutableMap.createHashTable(objArr, i, ImmutableSet.chooseTableSize(i), 0);
            if (createHashTable instanceof Object[]) {
                Object[] objArr2 = (Object[]) createHashTable;
                this.strategy = (ImmutableMap$Builder$DuplicateKey) objArr2[2];
                Object obj = objArr2[0];
                int intValue = ((Integer) objArr2[1]).intValue();
                objArr = Arrays.copyOf(objArr, intValue * 2);
                createHashTable = obj;
                i = intValue;
            }
            regularImmutableMap = new RegularImmutableMap(i, createHashTable, objArr);
        }
        ImmutableMap$Builder$DuplicateKey immutableMap$Builder$DuplicateKey2 = (ImmutableMap$Builder$DuplicateKey) this.strategy;
        if (immutableMap$Builder$DuplicateKey2 == null) {
            return regularImmutableMap;
        }
        throw immutableMap$Builder$DuplicateKey2.exception();
    }

    public void checkIndexBounds(int i) {
        if (i < 0 || i >= this.limit) {
            StringBuilder m16m = Scale$$ExternalSyntheticOutline0.m16m(i, "Index ", ", size ");
            m16m.append(this.limit);
            throw new IndexOutOfBoundsException(m16m.toString());
        }
    }

    public void dispatchEvent(Consumer consumer) {
        Iterator it = ((CopyOnWriteArrayList) this.strategy).iterator();
        while (it.hasNext()) {
            MediaSourceEventListener$EventDispatcher$ListenerAndHandler mediaSourceEventListener$EventDispatcher$ListenerAndHandler = (MediaSourceEventListener$EventDispatcher$ListenerAndHandler) it.next();
            Util.postOrRun(mediaSourceEventListener$EventDispatcher$ListenerAndHandler.handler, new MediaLibrary$$ExternalSyntheticLambda5(consumer, 10, mediaSourceEventListener$EventDispatcher$ListenerAndHandler.listener));
        }
    }

    public String format(String str, Object... objArr) {
        if (objArr.length > 0) {
            str = String.format(Locale.US, str, objArr);
        }
        return ((String) this.strategy).concat(str);
    }

    /* renamed from: get, reason: collision with other method in class */
    public Object m675get(int i) {
        SparseArray sparseArray;
        if (this.limit == -1) {
            this.limit = 0;
        }
        while (true) {
            int i2 = this.limit;
            sparseArray = (SparseArray) this.trimmer;
            if (i2 <= 0 || i >= sparseArray.keyAt(i2)) {
                break;
            }
            this.limit--;
        }
        while (this.limit < sparseArray.size() - 1 && i >= sparseArray.keyAt(this.limit + 1)) {
            this.limit++;
        }
        return sparseArray.valueAt(this.limit);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap
    public int getIndex(Object obj) {
        MutableObjectIntMap mutableObjectIntMap = (MutableObjectIntMap) this.trimmer;
        int findKeyIndex = mutableObjectIntMap.findKeyIndex(obj);
        if (findKeyIndex >= 0) {
            return mutableObjectIntMap.values[findKeyIndex];
        }
        return -1;
    }

    public Object getKey(int i) {
        int i2 = i - this.limit;
        if (i2 >= 0) {
            Object[] objArr = (Object[]) this.strategy;
            Intrinsics.checkNotNullParameter(objArr, "<this>");
            if (i2 <= objArr.length - 1) {
                return objArr[i2];
            }
        }
        return null;
    }

    public String getPath() {
        StringBuilder sb = new StringBuilder("$");
        int i = this.limit + 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = ((Object[]) this.trimmer)[i2];
            if (obj instanceof SerialDescriptor) {
                SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
                if (!Intrinsics.areEqual(serialDescriptor.getKind(), StructureKind.MAP.INSTANCE$2)) {
                    int i3 = ((int[]) this.strategy)[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(serialDescriptor.getElementName(i3));
                    }
                } else if (((int[]) this.strategy)[i2] != -1) {
                    sb.append("[");
                    sb.append(((int[]) this.strategy)[i2]);
                    sb.append("]");
                }
            } else if (obj != JsonPath$Tombstone.INSTANCE) {
                sb.append("['");
                sb.append(obj);
                sb.append("']");
            }
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    public int getRoleFlags() {
        int i = this.limit;
        if (i != 2) {
            return i != 3 ? 0 : 512;
        }
        return 2048;
    }

    @Override // com.google.common.util.concurrent.FutureCallback
    public void onFailure(Throwable th) {
    }

    @Override // androidx.media3.extractor.BinarySearchSeeker$TimestampSeeker
    public void onSeekFinished() {
        byte[] bArr = Util.EMPTY_BYTE_ARRAY;
        ParsableByteArray parsableByteArray = (ParsableByteArray) this.strategy;
        parsableByteArray.getClass();
        parsableByteArray.reset(bArr.length, bArr);
    }

    @Override // com.google.common.util.concurrent.FutureCallback
    public void onSuccess(Object obj) {
        List list = (List) obj;
        MediaLibrarySessionImpl mediaLibrarySessionImpl = ((MediaSessionLegacyStub) this.strategy).sessionImpl;
        Handler handler = mediaLibrarySessionImpl.applicationHandler;
        MediaSession$ControllerInfo mediaSession$ControllerInfo = (MediaSession$ControllerInfo) this.trimmer;
        Util.postOrRun(handler, new MediaLibrary$$ExternalSyntheticLambda5(mediaLibrarySessionImpl, mediaSession$ControllerInfo, new MediaNotificationManager$$ExternalSyntheticLambda7(this.limit, 1, this, list, mediaSession$ControllerInfo)));
    }

    public Splitter put(Object obj, Object obj2) {
        int i = (this.limit + 1) * 2;
        Object[] objArr = (Object[]) this.trimmer;
        if (i > objArr.length) {
            this.trimmer = Arrays.copyOf(objArr, ImmutableCollection.ArrayBasedBuilder.expandedCapacity(objArr.length, i));
        }
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=" + obj2);
        }
        if (obj2 == null) {
            throw new NullPointerException("null value in entry: " + obj + "=null");
        }
        Object[] objArr2 = (Object[]) this.trimmer;
        int i2 = this.limit;
        int i3 = i2 * 2;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.limit = i2 + 1;
        return this;
    }

    @Override // androidx.media3.extractor.BinarySearchSeeker$TimestampSeeker
    public BinarySearchSeeker$TimestampSearchResult searchForTimestamp(DefaultExtractorInput defaultExtractorInput, long j) {
        long j2 = defaultExtractorInput.position;
        int min = (int) Math.min(112800, defaultExtractorInput.streamLength - j2);
        ParsableByteArray parsableByteArray = (ParsableByteArray) this.strategy;
        parsableByteArray.reset(min);
        defaultExtractorInput.peekFully(parsableByteArray.data, 0, min, false);
        int i = parsableByteArray.limit;
        long j3 = -1;
        long j4 = -1;
        long j5 = -9223372036854775807L;
        while (parsableByteArray.bytesLeft() >= 188) {
            byte[] bArr = parsableByteArray.data;
            int i2 = parsableByteArray.position;
            while (i2 < i && bArr[i2] != 71) {
                i2++;
            }
            int i3 = i2 + 188;
            if (i3 > i) {
                break;
            }
            long readPcrFromPacket = TsUtil.readPcrFromPacket(parsableByteArray, i2, this.limit);
            if (readPcrFromPacket != -9223372036854775807L) {
                long adjustTsTimestamp = ((TimestampAdjuster) this.trimmer).adjustTsTimestamp(readPcrFromPacket);
                if (adjustTsTimestamp > j) {
                    return j5 == -9223372036854775807L ? new BinarySearchSeeker$TimestampSearchResult(-1, adjustTsTimestamp, j2) : new BinarySearchSeeker$TimestampSearchResult(0, -9223372036854775807L, j2 + j4);
                }
                if (100000 + adjustTsTimestamp > j) {
                    return new BinarySearchSeeker$TimestampSearchResult(0, -9223372036854775807L, j2 + i2);
                }
                j5 = adjustTsTimestamp;
                j4 = i2;
            }
            parsableByteArray.setPosition(i3);
            j3 = i3;
        }
        return j5 != -9223372036854775807L ? new BinarySearchSeeker$TimestampSearchResult(-2, j5, j2 + j3) : BinarySearchSeeker$TimestampSearchResult.NO_TIMESTAMP_IN_RANGE_RESULT;
    }

    public List splitToList(final CharSequence charSequence) {
        charSequence.getClass();
        final RequestService requestService = (RequestService) this.strategy;
        requestService.getClass();
        Iterator it = new Iterator(this, charSequence) { // from class: com.google.common.base.Splitter$1$1
            public int limit;
            public String next;
            public final CharSequence toSplit;
            public final CharMatcher$None trimmer;
            public int state = 2;
            public int offset = 0;

            {
                this.trimmer = (CharMatcher$None) this.trimmer;
                this.limit = this.limit;
                this.toSplit = charSequence;
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                String str;
                int i = this.state;
                if (i == 4) {
                    throw new IllegalStateException();
                }
                int ordinal = Transition$$ExternalSyntheticOutline0.ordinal(i);
                if (ordinal == 0) {
                    return true;
                }
                if (ordinal == 2) {
                    return false;
                }
                this.state = 4;
                int i2 = this.offset;
                while (true) {
                    int i3 = this.offset;
                    if (i3 == -1) {
                        this.state = 3;
                        str = null;
                        break;
                    }
                    CharMatcher$Is charMatcher$Is = (CharMatcher$Is) RequestService.this.systemCallbacks;
                    CharSequence charSequence2 = this.toSplit;
                    int length = charSequence2.length();
                    Bitmaps.checkPositionIndex(i3, length);
                    while (true) {
                        if (i3 >= length) {
                            i3 = -1;
                            break;
                        }
                        if (charMatcher$Is.matches(charSequence2.charAt(i3))) {
                            break;
                        }
                        i3++;
                    }
                    if (i3 == -1) {
                        i3 = charSequence2.length();
                        this.offset = -1;
                    } else {
                        this.offset = i3 + 1;
                    }
                    int i4 = this.offset;
                    if (i4 == i2) {
                        int i5 = i4 + 1;
                        this.offset = i5;
                        if (i5 > charSequence2.length()) {
                            this.offset = -1;
                        }
                    } else {
                        CharMatcher$None charMatcher$None = this.trimmer;
                        if (i2 < i3) {
                            charSequence2.charAt(i2);
                            charMatcher$None.getClass();
                        }
                        if (i3 > i2) {
                            charSequence2.charAt(i3 - 1);
                            charMatcher$None.getClass();
                        }
                        int i6 = this.limit;
                        if (i6 == 1) {
                            i3 = charSequence2.length();
                            this.offset = -1;
                            if (i3 > i2) {
                                charSequence2.charAt(i3 - 1);
                                charMatcher$None.getClass();
                            }
                        } else {
                            this.limit = i6 - 1;
                        }
                        str = charSequence2.subSequence(i2, i3).toString();
                    }
                }
                this.next = str;
                if (this.state == 3) {
                    return false;
                }
                this.state = 1;
                return true;
            }

            @Override // java.util.Iterator
            public final Object next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.state = 2;
                String str = this.next;
                this.next = null;
                return str;
            }

            @Override // java.util.Iterator
            public final void remove() {
                throw new UnsupportedOperationException();
            }
        };
        ArrayList arrayList = new ArrayList();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public String toString() {
        switch (this.$r8$classId) {
            case 16:
                return getPath();
            case 17:
                StringBuilder sb = new StringBuilder();
                if (((Protocol) this.trimmer) == Protocol.HTTP_1_0) {
                    sb.append("HTTP/1.0");
                } else {
                    sb.append("HTTP/1.1");
                }
                sb.append(' ');
                sb.append(this.limit);
                sb.append(' ');
                sb.append((String) this.strategy);
                String sb2 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder().apply(builderAction).toString()");
                return sb2;
            default:
                return super.toString();
        }
    }

    public void w(String str, Object... objArr) {
        Log.w((String) this.trimmer, format(str, objArr));
    }

    public /* synthetic */ Splitter(Object obj, int i, Serializable serializable, int i2) {
        this.$r8$classId = i2;
        this.trimmer = obj;
        this.limit = i;
        this.strategy = serializable;
    }

    public Splitter(String str, String[] strArr) {
        String sb;
        this.$r8$classId = 12;
        if (strArr.length == 0) {
            sb = "";
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            for (String str2 : strArr) {
                if (sb2.length() > 1) {
                    sb2.append(",");
                }
                sb2.append(str2);
            }
            sb2.append("] ");
            sb = sb2.toString();
        }
        this.strategy = sb;
        this.trimmer = str;
        int length = str.length();
        Object[] objArr = {str, 23};
        if (length <= 23) {
            int i = 2;
            while (i <= 7 && !Log.isLoggable((String) this.trimmer, i)) {
                i++;
            }
            this.limit = i;
            return;
        }
        throw new IllegalArgumentException(String.format("tag \"%s\" is longer than the %d character maximum", objArr));
    }

    public IntervalList$Interval get(int i) {
        checkIndexBounds(i);
        IntervalList$Interval intervalList$Interval = (IntervalList$Interval) this.strategy;
        if (intervalList$Interval != null) {
            int i2 = intervalList$Interval.size;
            int i3 = intervalList$Interval.startIndex;
            if (i < i2 + i3 && i3 <= i) {
                return intervalList$Interval;
            }
        }
        MutableVector mutableVector = (MutableVector) this.trimmer;
        IntervalList$Interval intervalList$Interval2 = (IntervalList$Interval) mutableVector.content[LazyLayoutKt.access$binarySearch(i, mutableVector)];
        this.strategy = intervalList$Interval2;
        return intervalList$Interval2;
    }

    public Splitter(int i, String sourceName, List ids) {
        this.$r8$classId = 15;
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(sourceName, "sourceName");
        this.trimmer = ids;
        this.limit = i;
        this.strategy = sourceName;
    }

    public Splitter(FrameworkMediaDrm$$ExternalSyntheticLambda0 frameworkMediaDrm$$ExternalSyntheticLambda0) {
        this.$r8$classId = 6;
        this.trimmer = new SparseArray();
        this.strategy = frameworkMediaDrm$$ExternalSyntheticLambda0;
        this.limit = -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x007e, code lost:
    
        if (r9 == null) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Splitter(IntRange intRange, LazyLayoutKt lazyLayoutKt) {
        Object defaultLazyKey;
        this.$r8$classId = 2;
        Splitter intervals$1 = lazyLayoutKt.getIntervals$1();
        int i = intRange.first;
        if (i >= 0) {
            int min = Math.min(intRange.last, intervals$1.limit - 1);
            if (min < i) {
                MutableObjectIntMap mutableObjectIntMap = ObjectIntMapKt.EmptyObjectIntMap;
                Intrinsics.checkNotNull(mutableObjectIntMap, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>");
                this.trimmer = mutableObjectIntMap;
                this.strategy = new Object[0];
                this.limit = 0;
                return;
            }
            int i2 = (min - i) + 1;
            this.strategy = new Object[i2];
            this.limit = i;
            MutableObjectIntMap mutableObjectIntMap2 = new MutableObjectIntMap(i2);
            intervals$1.checkIndexBounds(i);
            intervals$1.checkIndexBounds(min);
            if (min >= i) {
                MutableVector mutableVector = (MutableVector) intervals$1.trimmer;
                int access$binarySearch = LazyLayoutKt.access$binarySearch(i, mutableVector);
                int i3 = ((IntervalList$Interval) mutableVector.content[access$binarySearch]).startIndex;
                while (i3 <= min) {
                    IntervalList$Interval intervalList$Interval = (IntervalList$Interval) mutableVector.content[access$binarySearch];
                    Function1 key = intervalList$Interval.value.getKey();
                    int i4 = intervalList$Interval.startIndex;
                    int max = Math.max(i, i4);
                    int min2 = Math.min(min, (intervalList$Interval.size + i4) - 1);
                    if (max <= min2) {
                        while (true) {
                            if (key != null) {
                                defaultLazyKey = key.invoke(Integer.valueOf(max - i4));
                            }
                            defaultLazyKey = new DefaultLazyKey(max);
                            mutableObjectIntMap2.set(max, defaultLazyKey);
                            ((Object[]) this.strategy)[max - this.limit] = defaultLazyKey;
                            max = max != min2 ? max + 1 : max;
                        }
                    }
                    i3 += intervalList$Interval.size;
                    access$binarySearch++;
                }
                this.trimmer = mutableObjectIntMap2;
                return;
            }
            throw new IllegalArgumentException(("toIndex (" + min + ") should be not smaller than fromIndex (" + i + ')').toString());
        }
        throw new IllegalStateException("negative nearestRange.first");
    }

    public Splitter(int i, TimestampAdjuster timestampAdjuster) {
        this.$r8$classId = 9;
        this.limit = i;
        this.trimmer = timestampAdjuster;
        this.strategy = new ParsableByteArray();
    }

    public Splitter(DspParams dspParams, DspParams dspParams2, int i) {
        this.$r8$classId = 14;
        this.trimmer = dspParams;
        this.strategy = dspParams2;
        this.limit = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Splitter(int i, byte b) {
        this(4);
        this.$r8$classId = i;
        switch (i) {
            case 13:
                break;
            default:
                this.trimmer = new MutableVector(new IntervalList$Interval[16]);
                break;
        }
    }

    public Splitter(RequestService requestService) {
        this.$r8$classId = 0;
        this.strategy = requestService;
        this.trimmer = CharMatcher$None.INSTANCE;
        this.limit = Integer.MAX_VALUE;
    }

    public Splitter(int i, String str, int i2, ArrayList arrayList, byte[] bArr) {
        List unmodifiableList;
        this.$r8$classId = 10;
        this.limit = i2;
        if (arrayList == null) {
            unmodifiableList = Collections.emptyList();
        } else {
            unmodifiableList = Collections.unmodifiableList(arrayList);
        }
        this.trimmer = unmodifiableList;
        this.strategy = bArr;
    }

    public Splitter(CopyOnWriteArrayList copyOnWriteArrayList, int i, MediaSource$MediaPeriodId mediaSource$MediaPeriodId) {
        this.$r8$classId = 5;
        this.strategy = copyOnWriteArrayList;
        this.limit = i;
        this.trimmer = mediaSource$MediaPeriodId;
    }

    public Splitter(ViewConfiguration viewConfiguration) {
        this.$r8$classId = 3;
        this.trimmer = viewConfiguration;
    }

    public Splitter(int i) {
        this.$r8$classId = 13;
        this.trimmer = new Object[i * 2];
        this.limit = 0;
    }

    public Splitter(MediaSessionLegacyStub mediaSessionLegacyStub, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        this.$r8$classId = 11;
        this.strategy = mediaSessionLegacyStub;
        this.trimmer = mediaSession$ControllerInfo;
        this.limit = i;
    }

    public Splitter(MediaCodecVideoRenderer mediaCodecVideoRenderer, MediaCodecAdapter mediaCodecAdapter, int i, long j) {
        this.$r8$classId = 7;
        this.strategy = mediaCodecVideoRenderer;
        this.trimmer = mediaCodecAdapter;
        this.limit = i;
    }
}
