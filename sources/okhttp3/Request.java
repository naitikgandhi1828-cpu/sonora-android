package okhttp3;

import android.R;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Base64;
import android.view.Menu;
import android.view.Surface;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.AnnotatedStringKt;
import androidx.compose.ui.text.ParagraphIntrinsicInfo;
import androidx.compose.ui.text.ParagraphIntrinsics;
import androidx.compose.ui.text.ParagraphStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.android.LayoutHelper$BidiRun;
import androidx.compose.ui.text.android.StaticLayoutFactory;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.platform.AndroidParagraphIntrinsics;
import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.unit.Density;
import androidx.media3.common.Format;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.mediacodec.MediaCodecInfo;
import androidx.media3.exoplayer.source.MediaSource$MediaPeriodId;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.ttml.DeleteTextSpan;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.media3.extractor.text.ttml.TtmlRegion;
import coil.ImageLoader$Builder;
import coil.ImageLoaders;
import coil.fetch.Fetcher;
import coil.map.StringMapper;
import coil.network.HttpException;
import coil.size.Dimension;
import coil.util.Contexts;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.signin.SignInOptions;
import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableList;
import com.google.common.collect.RegularImmutableMap;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http2.Http2Connection;

/* loaded from: classes.dex */
public final class Request {
    public final /* synthetic */ int $r8$classId = 2;
    public Object body;
    public Object headers;
    public Object lazyCacheControl;
    public Object method;
    public Object tags;
    public final Object url;

    public Request(Set set, String str, String str2) {
        SignInOptions signInOptions = SignInOptions.zaa;
        Set emptySet = set == null ? Collections.emptySet() : Collections.unmodifiableSet(set);
        this.url = emptySet;
        Map emptyMap = Collections.emptyMap();
        this.method = str;
        this.body = str2;
        this.tags = signInOptions;
        HashSet hashSet = new HashSet(emptySet);
        Iterator it = emptyMap.values().iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        this.headers = Collections.unmodifiableSet(hashSet);
    }

    public static void addMenuItem$ui_release(int i, Menu menu) {
        int i2;
        int ordinal = Transition$$ExternalSyntheticOutline0.ordinal(i);
        int ordinal2 = Transition$$ExternalSyntheticOutline0.ordinal(i);
        if (ordinal2 == 0) {
            i2 = R.string.copy;
        } else if (ordinal2 == 1) {
            i2 = R.string.paste;
        } else if (ordinal2 == 2) {
            i2 = R.string.cut;
        } else {
            if (ordinal2 != 3) {
                throw new HttpException();
            }
            i2 = R.string.selectAll;
        }
        menu.add(0, ordinal, Transition$$ExternalSyntheticOutline0.ordinal(i), i2).setShowAsAction(1);
    }

    public static void addOrRemoveMenuItem(Menu menu, int i, Function0 function0) {
        if (function0 != null && menu.findItem(Transition$$ExternalSyntheticOutline0.ordinal(i)) == null) {
            addMenuItem$ui_release(i, menu);
        } else {
            if (function0 != null || menu.findItem(Transition$$ExternalSyntheticOutline0.ordinal(i)) == null) {
                return;
            }
            menu.removeItem(Transition$$ExternalSyntheticOutline0.ordinal(i));
        }
    }

    public static MediaSource$MediaPeriodId findCurrentPlayerMediaPeriodInQueue(Player player, ImmutableList immutableList, MediaSource$MediaPeriodId mediaSource$MediaPeriodId, Timeline.Period period) {
        Timeline currentTimeline = player.getCurrentTimeline();
        int currentPeriodIndex = player.getCurrentPeriodIndex();
        Object uidOfPeriod = currentTimeline.isEmpty() ? null : currentTimeline.getUidOfPeriod(currentPeriodIndex);
        int adGroupIndexAfterPositionUs = (player.isPlayingAd() || currentTimeline.isEmpty()) ? -1 : currentTimeline.getPeriod(currentPeriodIndex, period, false).getAdGroupIndexAfterPositionUs(Util.msToUs(player.getCurrentPosition()) - period.positionInWindowUs);
        for (int i = 0; i < immutableList.size(); i++) {
            MediaSource$MediaPeriodId mediaSource$MediaPeriodId2 = (MediaSource$MediaPeriodId) immutableList.get(i);
            if (isMatchingMediaPeriod(mediaSource$MediaPeriodId2, uidOfPeriod, player.isPlayingAd(), player.getCurrentAdGroupIndex(), player.getCurrentAdIndexInAdGroup(), adGroupIndexAfterPositionUs)) {
                return mediaSource$MediaPeriodId2;
            }
        }
        if (immutableList.isEmpty() && mediaSource$MediaPeriodId != null) {
            if (isMatchingMediaPeriod(mediaSource$MediaPeriodId, uidOfPeriod, player.isPlayingAd(), player.getCurrentAdGroupIndex(), player.getCurrentAdIndexInAdGroup(), adGroupIndexAfterPositionUs)) {
                return mediaSource$MediaPeriodId;
            }
        }
        return null;
    }

    public static boolean isMatchingMediaPeriod(MediaSource$MediaPeriodId mediaSource$MediaPeriodId, Object obj, boolean z, int i, int i2, int i3) {
        if (!mediaSource$MediaPeriodId.periodUid.equals(obj)) {
            return false;
        }
        int i4 = mediaSource$MediaPeriodId.adGroupIndex;
        return (z && i4 == i && mediaSource$MediaPeriodId.adIndexInAdGroup == i2) || (!z && i4 == -1 && mediaSource$MediaPeriodId.nextAdGroupIndex == i3);
    }

    public void addTimelineForMediaPeriodId(Splitter splitter, MediaSource$MediaPeriodId mediaSource$MediaPeriodId, Timeline timeline) {
        if (mediaSource$MediaPeriodId == null) {
            return;
        }
        if (timeline.getIndexOfPeriod(mediaSource$MediaPeriodId.periodUid) != -1) {
            splitter.put(mediaSource$MediaPeriodId, timeline);
            return;
        }
        Timeline timeline2 = (Timeline) ((ImmutableMap) this.headers).get(mediaSource$MediaPeriodId);
        if (timeline2 != null) {
            splitter.put(mediaSource$MediaPeriodId, timeline2);
        }
    }

    public CacheControl cacheControl() {
        CacheControl cacheControl = (CacheControl) this.lazyCacheControl;
        if (cacheControl != null) {
            return cacheControl;
        }
        CacheControl cacheControl2 = CacheControl.FORCE_NETWORK;
        CacheControl parse = CloseableKt.parse((Headers) this.headers);
        this.lazyCacheControl = parse;
        return parse;
    }

    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.tags = new LinkedHashMap();
        builder.url = (HttpUrl) this.url;
        builder.method = (String) this.method;
        builder.body = (ImageLoaders) this.body;
        Map map = (Map) this.tags;
        builder.tags = map.isEmpty() ? new LinkedHashMap() : MapsKt__MapsKt.toMutableMap(map);
        builder.headers = ((Headers) this.headers).newBuilder();
        return builder;
    }

    public String toString() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                StringBuilder sb = new StringBuilder("Request{method=");
                sb.append((String) this.method);
                sb.append(", url=");
                sb.append((HttpUrl) this.url);
                Headers headers = (Headers) this.headers;
                if (headers.size() != 0) {
                    sb.append(", headers=[");
                    int i = 0;
                    for (Object obj : headers) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                            throw null;
                        }
                        Pair pair = (Pair) obj;
                        String str = (String) pair.first;
                        String str2 = (String) pair.second;
                        if (i > 0) {
                            sb.append(", ");
                        }
                        sb.append(str);
                        sb.append(':');
                        sb.append(str2);
                        i = i2;
                    }
                    sb.append(']');
                }
                Map map = (Map) this.tags;
                if (!map.isEmpty()) {
                    sb.append(", tags=");
                    sb.append(map);
                }
                sb.append('}');
                String sb2 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder().apply(builderAction).toString()");
                return sb2;
            default:
                return super.toString();
        }
    }

    public void updateMediaPeriodTimelines(Timeline timeline) {
        Splitter splitter = new Splitter(4);
        if (((ImmutableList) this.method).isEmpty()) {
            addTimelineForMediaPeriodId(splitter, (MediaSource$MediaPeriodId) this.tags, timeline);
            if (!Dimension.equal((MediaSource$MediaPeriodId) this.lazyCacheControl, (MediaSource$MediaPeriodId) this.tags)) {
                addTimelineForMediaPeriodId(splitter, (MediaSource$MediaPeriodId) this.lazyCacheControl, timeline);
            }
            if (!Dimension.equal((MediaSource$MediaPeriodId) this.body, (MediaSource$MediaPeriodId) this.tags) && !Dimension.equal((MediaSource$MediaPeriodId) this.body, (MediaSource$MediaPeriodId) this.lazyCacheControl)) {
                addTimelineForMediaPeriodId(splitter, (MediaSource$MediaPeriodId) this.body, timeline);
            }
        } else {
            for (int i = 0; i < ((ImmutableList) this.method).size(); i++) {
                addTimelineForMediaPeriodId(splitter, (MediaSource$MediaPeriodId) ((ImmutableList) this.method).get(i), timeline);
            }
            if (!((ImmutableList) this.method).contains((MediaSource$MediaPeriodId) this.body)) {
                addTimelineForMediaPeriodId(splitter, (MediaSource$MediaPeriodId) this.body, timeline);
            }
        }
        this.headers = splitter.buildOrThrow();
    }

    public final class Builder implements ParagraphIntrinsics, Subtitle {
        public Object body;
        public Object headers;
        public Object method;
        public Object tags;
        public Object url;

        public Builder(TtmlNode ttmlNode, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
            this.url = ttmlNode;
            this.body = hashMap2;
            this.tags = hashMap3;
            this.headers = Collections.unmodifiableMap(hashMap);
            TreeSet treeSet = new TreeSet();
            int i = 0;
            ttmlNode.getEventTimes(treeSet, false);
            long[] jArr = new long[treeSet.size()];
            Iterator it = treeSet.iterator();
            while (it.hasNext()) {
                jArr[i] = ((Long) it.next()).longValue();
                i++;
            }
            this.method = jArr;
        }

        public void add(StringMapper stringMapper, Class cls) {
            ((ArrayList) this.method).add(new Pair(stringMapper, cls));
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0076, code lost:
        
            if (r1.getRunCount() == 1) goto L25;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Bidi analyzeBidi(int i) {
            Bidi bidi;
            boolean[] zArr = (boolean[]) this.body;
            boolean z = zArr[i];
            ArrayList arrayList = (ArrayList) this.headers;
            if (z) {
                return (Bidi) arrayList.get(i);
            }
            ArrayList arrayList2 = (ArrayList) this.method;
            int intValue = i == 0 ? 0 : ((Number) arrayList2.get(i - 1)).intValue();
            int intValue2 = ((Number) arrayList2.get(i)).intValue();
            int i2 = intValue2 - intValue;
            char[] cArr = (char[]) this.tags;
            if (cArr == null || cArr.length < i2) {
                cArr = new char[i2];
            }
            char[] cArr2 = cArr;
            Layout layout = (Layout) this.url;
            TextUtils.getChars(layout.getText(), intValue, intValue2, cArr2, 0);
            if (Bidi.requiresBidi(cArr2, 0, i2)) {
                bidi = new Bidi(cArr2, 0, null, 0, i2, layout.getParagraphDirection(layout.getLineForOffset(getParagraphStart(i))) == -1 ? 1 : 0);
            }
            bidi = null;
            arrayList.set(i, bidi);
            zArr[i] = true;
            if (bidi != null) {
                char[] cArr3 = (char[]) this.tags;
                cArr2 = cArr2 == cArr3 ? null : cArr3;
            }
            this.tags = cArr2;
            return bidi;
        }

        public Request build() {
            Map unmodifiableMap;
            HttpUrl httpUrl = (HttpUrl) this.url;
            if (httpUrl == null) {
                throw new IllegalStateException("url == null");
            }
            String str = (String) this.method;
            Headers build = ((Headers.Builder) this.headers).build();
            ImageLoaders imageLoaders = (ImageLoaders) this.body;
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.tags;
            byte[] bArr = okhttp3.internal.Util.EMPTY_BYTE_ARRAY;
            Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
            if (linkedHashMap.isEmpty()) {
                unmodifiableMap = EmptyMap.INSTANCE;
            } else {
                unmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap));
                Intrinsics.checkNotNullExpressionValue(unmodifiableMap, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
            }
            return new Request(httpUrl, str, build, imageLoaders, unmodifiableMap);
        }

        public void cacheControl(CacheControl cacheControl) {
            Intrinsics.checkNotNullParameter(cacheControl, "cacheControl");
            String cacheControl2 = cacheControl.toString();
            if (cacheControl2.length() == 0) {
                ((Headers.Builder) this.headers).removeAll("Cache-Control");
            } else {
                header("Cache-Control", cacheControl2);
            }
        }

        @Override // androidx.media3.extractor.text.Subtitle
        public List getCues(long j) {
            TtmlNode ttmlNode = (TtmlNode) this.url;
            ArrayList arrayList = new ArrayList();
            ttmlNode.traverseForImage(j, ttmlNode.regionId, arrayList);
            TreeMap treeMap = new TreeMap();
            ttmlNode.traverseForText(j, false, ttmlNode.regionId, treeMap);
            HashMap hashMap = (HashMap) this.body;
            ttmlNode.traverseForStyle(j, (Map) this.headers, hashMap, ttmlNode.regionId, treeMap);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                android.util.Pair pair = (android.util.Pair) it.next();
                String str = (String) ((HashMap) this.tags).get(pair.second);
                if (str != null) {
                    byte[] decode = Base64.decode(str, 0);
                    Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                    TtmlRegion ttmlRegion = (TtmlRegion) hashMap.get(pair.first);
                    ttmlRegion.getClass();
                    arrayList2.add(new Cue(null, null, null, decodeByteArray, ttmlRegion.line, 0, ttmlRegion.lineAnchor, ttmlRegion.position, 0, Integer.MIN_VALUE, -3.4028235E38f, ttmlRegion.width, ttmlRegion.height, false, -16777216, ttmlRegion.verticalType, 0.0f));
                }
            }
            for (Map.Entry entry : treeMap.entrySet()) {
                TtmlRegion ttmlRegion2 = (TtmlRegion) hashMap.get(entry.getKey());
                ttmlRegion2.getClass();
                Cue.Builder builder = (Cue.Builder) entry.getValue();
                CharSequence charSequence = builder.text;
                charSequence.getClass();
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
                for (DeleteTextSpan deleteTextSpan : (DeleteTextSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), DeleteTextSpan.class)) {
                    spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(deleteTextSpan), spannableStringBuilder.getSpanEnd(deleteTextSpan), (CharSequence) "");
                }
                for (int i = 0; i < spannableStringBuilder.length(); i++) {
                    if (spannableStringBuilder.charAt(i) == ' ') {
                        int i2 = i + 1;
                        int i3 = i2;
                        while (i3 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i3) == ' ') {
                            i3++;
                        }
                        int i4 = i3 - i2;
                        if (i4 > 0) {
                            spannableStringBuilder.delete(i, i4 + i);
                        }
                    }
                }
                if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                    spannableStringBuilder.delete(0, 1);
                }
                for (int i5 = 0; i5 < spannableStringBuilder.length() - 1; i5++) {
                    if (spannableStringBuilder.charAt(i5) == '\n') {
                        int i6 = i5 + 1;
                        if (spannableStringBuilder.charAt(i6) == ' ') {
                            spannableStringBuilder.delete(i6, i5 + 2);
                        }
                    }
                }
                if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                    spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
                }
                for (int i7 = 0; i7 < spannableStringBuilder.length() - 1; i7++) {
                    if (spannableStringBuilder.charAt(i7) == ' ') {
                        int i8 = i7 + 1;
                        if (spannableStringBuilder.charAt(i8) == '\n') {
                            spannableStringBuilder.delete(i7, i8);
                        }
                    }
                }
                if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                    spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
                }
                builder.line = ttmlRegion2.line;
                builder.lineType = ttmlRegion2.lineType;
                builder.lineAnchor = ttmlRegion2.lineAnchor;
                builder.position = ttmlRegion2.position;
                builder.size = ttmlRegion2.width;
                builder.textSize = ttmlRegion2.textSize;
                builder.textSizeType = ttmlRegion2.textSizeType;
                builder.verticalType = ttmlRegion2.verticalType;
                arrayList2.add(builder.build());
            }
            return arrayList2;
        }

        public float getDownstreamHorizontal(int i, boolean z) {
            Layout layout = (Layout) this.url;
            int lineEnd = layout.getLineEnd(layout.getLineForOffset(i));
            if (i > lineEnd) {
                i = lineEnd;
            }
            return z ? layout.getPrimaryHorizontal(i) : layout.getSecondaryHorizontal(i);
        }

        @Override // androidx.media3.extractor.text.Subtitle
        public long getEventTime(int i) {
            return ((long[]) this.method)[i];
        }

        @Override // androidx.media3.extractor.text.Subtitle
        public int getEventTimeCount() {
            return ((long[]) this.method).length;
        }

        @Override // androidx.compose.ui.text.ParagraphIntrinsics
        public boolean getHasStaleResolvedFonts() {
            ArrayList arrayList = (ArrayList) this.tags;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((ParagraphIntrinsicInfo) arrayList.get(i)).intrinsics.getHasStaleResolvedFonts()) {
                    return true;
                }
            }
            return false;
        }

        public float getHorizontalPosition(int i, boolean z, boolean z2) {
            int i2;
            int i3;
            if (!z2) {
                return getDownstreamHorizontal(i, z);
            }
            Layout layout = (Layout) this.url;
            int lineForOffset = StaticLayoutFactory.getLineForOffset(layout, i, z2);
            int lineStart = layout.getLineStart(lineForOffset);
            int lineEnd = layout.getLineEnd(lineForOffset);
            if (i != lineStart && i != lineEnd) {
                return getDownstreamHorizontal(i, z);
            }
            if (i == 0 || i == layout.getText().length()) {
                return getDownstreamHorizontal(i, z);
            }
            int paragraphForOffset = getParagraphForOffset(i, z2);
            boolean z3 = layout.getParagraphDirection(layout.getLineForOffset(getParagraphStart(paragraphForOffset))) == -1;
            int lineEndToVisibleEnd = lineEndToVisibleEnd(lineEnd, lineStart);
            int paragraphStart = getParagraphStart(paragraphForOffset);
            int i4 = lineStart - paragraphStart;
            int i5 = lineEndToVisibleEnd - paragraphStart;
            Bidi analyzeBidi = analyzeBidi(paragraphForOffset);
            Bidi createLineBidi = analyzeBidi != null ? analyzeBidi.createLineBidi(i4, i5) : null;
            if (createLineBidi == null || createLineBidi.getRunCount() == 1) {
                boolean isRtlCharAt = layout.isRtlCharAt(lineStart);
                if (z || z3 == isRtlCharAt) {
                    z3 = !z3;
                }
                return i == lineStart ? z3 : !z3 ? layout.getLineLeft(lineForOffset) : layout.getLineRight(lineForOffset);
            }
            int runCount = createLineBidi.getRunCount();
            LayoutHelper$BidiRun[] layoutHelper$BidiRunArr = new LayoutHelper$BidiRun[runCount];
            for (int i6 = 0; i6 < runCount; i6++) {
                layoutHelper$BidiRunArr[i6] = new LayoutHelper$BidiRun(createLineBidi.getRunStart(i6) + lineStart, createLineBidi.getRunLimit(i6) + lineStart, createLineBidi.getRunLevel(i6) % 2 == 1);
            }
            int runCount2 = createLineBidi.getRunCount();
            byte[] bArr = new byte[runCount2];
            for (int i7 = 0; i7 < runCount2; i7++) {
                bArr[i7] = (byte) createLineBidi.getRunLevel(i7);
            }
            Bidi.reorderVisually(bArr, 0, layoutHelper$BidiRunArr, 0, runCount);
            if (i == lineStart) {
                int i8 = 0;
                while (true) {
                    if (i8 >= runCount) {
                        i3 = -1;
                        break;
                    }
                    if (layoutHelper$BidiRunArr[i8].start == i) {
                        i3 = i8;
                        break;
                    }
                    i8++;
                }
                boolean z4 = (z || z3 == layoutHelper$BidiRunArr[i3].isRtl) ? !z3 : z3;
                return (i3 == 0 && z4) ? layout.getLineLeft(lineForOffset) : (i3 != runCount - 1 || z4) ? z4 ? layout.getPrimaryHorizontal(layoutHelper$BidiRunArr[i3 - 1].start) : layout.getPrimaryHorizontal(layoutHelper$BidiRunArr[i3 + 1].start) : layout.getLineRight(lineForOffset);
            }
            int lineEndToVisibleEnd2 = i > lineEndToVisibleEnd ? lineEndToVisibleEnd(i, lineStart) : i;
            int i9 = 0;
            while (true) {
                if (i9 >= runCount) {
                    i2 = -1;
                    break;
                }
                if (layoutHelper$BidiRunArr[i9].end == lineEndToVisibleEnd2) {
                    i2 = i9;
                    break;
                }
                i9++;
            }
            boolean z5 = (z || z3 == layoutHelper$BidiRunArr[i2].isRtl) ? z3 : !z3;
            return (i2 == 0 && z5) ? layout.getLineLeft(lineForOffset) : (i2 != runCount - 1 || z5) ? z5 ? layout.getPrimaryHorizontal(layoutHelper$BidiRunArr[i2 - 1].end) : layout.getPrimaryHorizontal(layoutHelper$BidiRunArr[i2 + 1].end) : layout.getLineRight(lineForOffset);
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
        @Override // androidx.compose.ui.text.ParagraphIntrinsics
        public float getMaxIntrinsicWidth() {
            return ((Number) this.body.getValue()).floatValue();
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
        @Override // androidx.compose.ui.text.ParagraphIntrinsics
        public float getMinIntrinsicWidth() {
            return ((Number) this.headers.getValue()).floatValue();
        }

        @Override // androidx.media3.extractor.text.Subtitle
        public int getNextEventTimeIndex(long j) {
            long[] jArr = (long[]) this.method;
            int binarySearchCeil = Util.binarySearchCeil(jArr, j, false);
            if (binarySearchCeil < jArr.length) {
                return binarySearchCeil;
            }
            return -1;
        }

        public int getParagraphForOffset(int i, boolean z) {
            ArrayList arrayList = (ArrayList) this.method;
            int binarySearch$default = CollectionsKt__CollectionsKt.binarySearch$default(arrayList, Integer.valueOf(i));
            int i2 = binarySearch$default < 0 ? -(binarySearch$default + 1) : binarySearch$default + 1;
            if (z && i2 > 0) {
                int i3 = i2 - 1;
                if (i == ((Number) arrayList.get(i3)).intValue()) {
                    return i3;
                }
            }
            return i2;
        }

        public int getParagraphStart(int i) {
            if (i == 0) {
                return 0;
            }
            return ((Number) ((ArrayList) this.method).get(i - 1)).intValue();
        }

        public void header(String name, String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            Headers.Builder builder = (Headers.Builder) this.headers;
            builder.getClass();
            Contexts.checkName(name);
            Contexts.checkValue(value, name);
            builder.removeAll(name);
            builder.addLenient$okhttp(name, value);
        }

        public int lineEndToVisibleEnd(int i, int i2) {
            while (i > i2) {
                char charAt = ((Layout) this.url).getText().charAt(i - 1);
                if (charAt != ' ' && charAt != '\n' && charAt != 5760 && ((Intrinsics.compare(charAt, 8192) < 0 || Intrinsics.compare(charAt, 8202) > 0 || charAt == 8199) && charAt != 8287 && charAt != 12288)) {
                    break;
                }
                i--;
            }
            return i;
        }

        public void method(String method, ImageLoaders imageLoaders) {
            Intrinsics.checkNotNullParameter(method, "method");
            if (method.length() <= 0) {
                throw new IllegalArgumentException("method.isEmpty() == true");
            }
            if (imageLoaders == null) {
                if (method.equals("POST") || method.equals("PUT") || method.equals("PATCH") || method.equals("PROPPATCH") || method.equals("REPORT")) {
                    throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m("method ", method, " must have a request body.").toString());
                }
            } else if (!Dimension.permitsRequestBody(method)) {
                throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m("method ", method, " must not have a request body.").toString());
            }
            this.method = method;
            this.body = imageLoaders;
        }

        public void url(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            if (StringsKt__StringsJVMKt.startsWith(url, "ws:", true)) {
                String substring = url.substring(3);
                Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String).substring(startIndex)");
                url = "http:".concat(substring);
            } else if (StringsKt__StringsJVMKt.startsWith(url, "wss:", true)) {
                String substring2 = url.substring(4);
                Intrinsics.checkNotNullExpressionValue(substring2, "this as java.lang.String).substring(startIndex)");
                url = "https:".concat(substring2);
            }
            Intrinsics.checkNotNullParameter(url, "<this>");
            HttpUrl.Builder builder = new HttpUrl.Builder();
            builder.parse$okhttp(null, url);
            this.url = builder.build();
        }

        public void add(Fetcher.Factory factory, Class cls) {
            ((ArrayList) this.body).add(new Pair(factory, cls));
        }

        public Builder(AnnotatedString annotatedString, TextStyle textStyle, List list, Density density, FontFamily.Resolver resolver) {
            ParagraphStyle paragraphStyle;
            String str;
            ArrayList arrayList;
            int i;
            int i2;
            ArrayList arrayList2;
            String str2;
            int i3;
            int i4;
            AnnotatedString annotatedString2 = annotatedString;
            this.url = annotatedString2;
            this.method = list;
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
            final int i5 = 1;
            this.headers = ResultKt.lazy(lazyThreadSafetyMode, new Function0(this) { // from class: androidx.compose.ui.text.MultiParagraphIntrinsics$maxIntrinsicWidth$2
                public final /* synthetic */ Request.Builder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                    this.this$0 = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Object obj;
                    Object obj2;
                    switch (i5) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            ArrayList arrayList3 = (ArrayList) this.this$0.tags;
                            if (arrayList3.isEmpty()) {
                                obj = null;
                            } else {
                                Object obj3 = arrayList3.get(0);
                                float maxIntrinsicWidth = ((ParagraphIntrinsicInfo) obj3).intrinsics.layoutIntrinsics.getMaxIntrinsicWidth();
                                int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(arrayList3);
                                int i6 = 1;
                                if (1 <= lastIndex) {
                                    while (true) {
                                        Object obj4 = arrayList3.get(i6);
                                        float maxIntrinsicWidth2 = ((ParagraphIntrinsicInfo) obj4).intrinsics.layoutIntrinsics.getMaxIntrinsicWidth();
                                        if (Float.compare(maxIntrinsicWidth, maxIntrinsicWidth2) < 0) {
                                            obj3 = obj4;
                                            maxIntrinsicWidth = maxIntrinsicWidth2;
                                        }
                                        if (i6 != lastIndex) {
                                            i6++;
                                        }
                                    }
                                }
                                obj = obj3;
                            }
                            ParagraphIntrinsicInfo paragraphIntrinsicInfo = (ParagraphIntrinsicInfo) obj;
                            return Float.valueOf(paragraphIntrinsicInfo != null ? paragraphIntrinsicInfo.intrinsics.layoutIntrinsics.getMaxIntrinsicWidth() : 0.0f);
                        default:
                            ArrayList arrayList4 = (ArrayList) this.this$0.tags;
                            if (arrayList4.isEmpty()) {
                                obj2 = null;
                            } else {
                                Object obj5 = arrayList4.get(0);
                                float minIntrinsicWidth = ((ParagraphIntrinsicInfo) obj5).intrinsics.getMinIntrinsicWidth();
                                int lastIndex2 = CollectionsKt__CollectionsKt.getLastIndex(arrayList4);
                                int i7 = 1;
                                if (1 <= lastIndex2) {
                                    while (true) {
                                        Object obj6 = arrayList4.get(i7);
                                        float minIntrinsicWidth2 = ((ParagraphIntrinsicInfo) obj6).intrinsics.getMinIntrinsicWidth();
                                        if (Float.compare(minIntrinsicWidth, minIntrinsicWidth2) < 0) {
                                            obj5 = obj6;
                                            minIntrinsicWidth = minIntrinsicWidth2;
                                        }
                                        if (i7 != lastIndex2) {
                                            i7++;
                                        }
                                    }
                                }
                                obj2 = obj5;
                            }
                            ParagraphIntrinsicInfo paragraphIntrinsicInfo2 = (ParagraphIntrinsicInfo) obj2;
                            return Float.valueOf(paragraphIntrinsicInfo2 != null ? paragraphIntrinsicInfo2.intrinsics.getMinIntrinsicWidth() : 0.0f);
                    }
                }
            });
            final int i6 = 0;
            this.body = ResultKt.lazy(lazyThreadSafetyMode, new Function0(this) { // from class: androidx.compose.ui.text.MultiParagraphIntrinsics$maxIntrinsicWidth$2
                public final /* synthetic */ Request.Builder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                    this.this$0 = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Object obj;
                    Object obj2;
                    switch (i6) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            ArrayList arrayList3 = (ArrayList) this.this$0.tags;
                            if (arrayList3.isEmpty()) {
                                obj = null;
                            } else {
                                Object obj3 = arrayList3.get(0);
                                float maxIntrinsicWidth = ((ParagraphIntrinsicInfo) obj3).intrinsics.layoutIntrinsics.getMaxIntrinsicWidth();
                                int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(arrayList3);
                                int i62 = 1;
                                if (1 <= lastIndex) {
                                    while (true) {
                                        Object obj4 = arrayList3.get(i62);
                                        float maxIntrinsicWidth2 = ((ParagraphIntrinsicInfo) obj4).intrinsics.layoutIntrinsics.getMaxIntrinsicWidth();
                                        if (Float.compare(maxIntrinsicWidth, maxIntrinsicWidth2) < 0) {
                                            obj3 = obj4;
                                            maxIntrinsicWidth = maxIntrinsicWidth2;
                                        }
                                        if (i62 != lastIndex) {
                                            i62++;
                                        }
                                    }
                                }
                                obj = obj3;
                            }
                            ParagraphIntrinsicInfo paragraphIntrinsicInfo = (ParagraphIntrinsicInfo) obj;
                            return Float.valueOf(paragraphIntrinsicInfo != null ? paragraphIntrinsicInfo.intrinsics.layoutIntrinsics.getMaxIntrinsicWidth() : 0.0f);
                        default:
                            ArrayList arrayList4 = (ArrayList) this.this$0.tags;
                            if (arrayList4.isEmpty()) {
                                obj2 = null;
                            } else {
                                Object obj5 = arrayList4.get(0);
                                float minIntrinsicWidth = ((ParagraphIntrinsicInfo) obj5).intrinsics.getMinIntrinsicWidth();
                                int lastIndex2 = CollectionsKt__CollectionsKt.getLastIndex(arrayList4);
                                int i7 = 1;
                                if (1 <= lastIndex2) {
                                    while (true) {
                                        Object obj6 = arrayList4.get(i7);
                                        float minIntrinsicWidth2 = ((ParagraphIntrinsicInfo) obj6).intrinsics.getMinIntrinsicWidth();
                                        if (Float.compare(minIntrinsicWidth, minIntrinsicWidth2) < 0) {
                                            obj5 = obj6;
                                            minIntrinsicWidth = minIntrinsicWidth2;
                                        }
                                        if (i7 != lastIndex2) {
                                            i7++;
                                        }
                                    }
                                }
                                obj2 = obj5;
                            }
                            ParagraphIntrinsicInfo paragraphIntrinsicInfo2 = (ParagraphIntrinsicInfo) obj2;
                            return Float.valueOf(paragraphIntrinsicInfo2 != null ? paragraphIntrinsicInfo2.intrinsics.getMinIntrinsicWidth() : 0.0f);
                    }
                }
            });
            AnnotatedString annotatedString3 = AnnotatedStringKt.EmptyAnnotatedString;
            int length = annotatedString2.text.length();
            List list2 = annotatedString2.paragraphStylesOrNull;
            list2 = list2 == null ? EmptyList.INSTANCE : list2;
            ArrayList arrayList3 = new ArrayList();
            int size = list2.size();
            int i7 = 0;
            int i8 = 0;
            while (true) {
                paragraphStyle = textStyle.paragraphStyle;
                if (i7 >= size) {
                    break;
                }
                AnnotatedString.Range range = (AnnotatedString.Range) list2.get(i7);
                ParagraphStyle paragraphStyle2 = (ParagraphStyle) range.item;
                int i9 = range.start;
                if (i9 != i8) {
                    arrayList3.add(new AnnotatedString.Range(i8, i9, paragraphStyle));
                }
                ParagraphStyle merge = paragraphStyle.merge(paragraphStyle2);
                int i10 = range.end;
                arrayList3.add(new AnnotatedString.Range(i9, i10, merge));
                i7++;
                i8 = i10;
            }
            if (i8 != length) {
                arrayList3.add(new AnnotatedString.Range(i8, length, paragraphStyle));
            }
            if (arrayList3.isEmpty()) {
                arrayList3.add(new AnnotatedString.Range(0, 0, paragraphStyle));
            }
            ArrayList arrayList4 = new ArrayList(arrayList3.size());
            int size2 = arrayList3.size();
            int i11 = 0;
            while (i11 < size2) {
                AnnotatedString.Range range2 = (AnnotatedString.Range) arrayList3.get(i11);
                int i12 = range2.start;
                int i13 = range2.end;
                if (i12 != i13) {
                    str = annotatedString2.text.substring(i12, i13);
                    Intrinsics.checkNotNullExpressionValue(str, "this as java.lang.String…ing(startIndex, endIndex)");
                } else {
                    str = "";
                }
                AnnotatedString annotatedString4 = new AnnotatedString(str, AnnotatedStringKt.getLocalSpanStyles(annotatedString2, i12, i13), null, null);
                ParagraphStyle paragraphStyle3 = (ParagraphStyle) range2.item;
                if (TextDirection.m556equalsimpl0(paragraphStyle3.textDirection, Integer.MIN_VALUE)) {
                    arrayList = arrayList3;
                    i = i11;
                    i2 = size2;
                    arrayList2 = arrayList4;
                    str2 = str;
                    paragraphStyle3 = new ParagraphStyle(paragraphStyle3.textAlign, paragraphStyle.textDirection, paragraphStyle3.lineHeight, paragraphStyle3.textIndent, paragraphStyle3.platformStyle, paragraphStyle3.lineHeightStyle, paragraphStyle3.lineBreak, paragraphStyle3.hyphens, paragraphStyle3.textMotion);
                } else {
                    arrayList2 = arrayList4;
                    i2 = size2;
                    arrayList = arrayList3;
                    i = i11;
                    str2 = str;
                }
                TextStyle textStyle2 = new TextStyle(textStyle.spanStyle, paragraphStyle.merge(paragraphStyle3));
                List spanStyles = annotatedString4.getSpanStyles();
                List list3 = (List) this.method;
                ArrayList arrayList5 = new ArrayList(list3.size());
                int size3 = list3.size();
                int i14 = 0;
                while (true) {
                    i3 = range2.start;
                    if (i14 >= size3) {
                        break;
                    }
                    Object obj = list3.get(i14);
                    AnnotatedString.Range range3 = (AnnotatedString.Range) obj;
                    if (AnnotatedStringKt.intersect(i3, i13, range3.start, range3.end)) {
                        arrayList5.add(obj);
                    }
                    i14++;
                }
                ArrayList arrayList6 = new ArrayList(arrayList5.size());
                int size4 = arrayList5.size();
                for (int i15 = 0; i15 < size4; i15++) {
                    AnnotatedString.Range range4 = (AnnotatedString.Range) arrayList5.get(i15);
                    int i16 = range4.start;
                    if (i3 <= i16 && (i4 = range4.end) <= i13) {
                        arrayList6.add(new AnnotatedString.Range(i16 - i3, i4 - i3, range4.item));
                    } else {
                        throw new IllegalArgumentException("placeholder can not overlap with paragraph.");
                    }
                }
                ParagraphIntrinsicInfo paragraphIntrinsicInfo = new ParagraphIntrinsicInfo(new AndroidParagraphIntrinsics(str2, textStyle2, spanStyles, arrayList6, resolver, density), i3, i13);
                arrayList4 = arrayList2;
                arrayList4.add(paragraphIntrinsicInfo);
                i11 = i + 1;
                arrayList3 = arrayList;
                size2 = i2;
                annotatedString2 = annotatedString;
            }
            this.tags = arrayList4;
        }

        public Builder() {
            this.tags = new LinkedHashMap();
            this.method = "GET";
            this.headers = new Headers.Builder(0);
        }
    }

    public Request(Handshake$peerCertificates$2 handshake$peerCertificates$2) {
        Rect rect = Rect.Zero;
        this.url = handshake$peerCertificates$2;
        this.method = rect;
        this.headers = null;
        this.body = null;
        this.tags = null;
        this.lazyCacheControl = null;
    }

    public Request(HttpUrl url, String method, Headers headers, ImageLoaders imageLoaders, Map map) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        this.url = url;
        this.method = method;
        this.headers = headers;
        this.body = imageLoaders;
        this.tags = map;
    }

    public Request(MediaCodecInfo mediaCodecInfo, MediaFormat mediaFormat, Format format, Surface surface, MediaCrypto mediaCrypto, ImageLoader$Builder imageLoader$Builder) {
        this.url = mediaCodecInfo;
        this.method = mediaFormat;
        this.headers = format;
        this.body = surface;
        this.tags = mediaCrypto;
        this.lazyCacheControl = imageLoader$Builder;
    }

    public Request(TaskRunner taskRunner) {
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        this.url = taskRunner;
        this.lazyCacheControl = Http2Connection.Listener.REFUSE_INCOMING_STREAMS;
    }

    public Request(Timeline.Period period) {
        this.url = period;
        ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
        this.method = RegularImmutableList.EMPTY;
        this.headers = RegularImmutableMap.EMPTY;
    }
}
