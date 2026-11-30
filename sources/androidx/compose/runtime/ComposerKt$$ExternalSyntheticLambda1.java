package androidx.compose.runtime;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.ViewLayer$Companion$getMatrix$1;
import androidx.media3.common.Format;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import androidx.media3.exoplayer.upstream.SlidingPercentile;
import androidx.media3.extractor.text.cea.Cea708Decoder;
import androidx.media3.extractor.text.webvtt.WebvttCueInfo;
import androidx.media3.extractor.text.webvtt.WebvttCueParser;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.collect.ComparisonChain;
import com.google.common.collect.Ordering;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class ComposerKt$$ExternalSyntheticLambda1 implements Comparator {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ComposerKt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return Intrinsics.compare(((Invalidation) obj).location, ((Invalidation) obj2).location);
            case 1:
                LayoutNode layoutNode = (LayoutNode) obj;
                LayoutNode layoutNode2 = (LayoutNode) obj2;
                float f = layoutNode.layoutDelegate.measurePassDelegate.zIndex;
                float f2 = layoutNode2.layoutDelegate.measurePassDelegate.zIndex;
                return f == f2 ? Intrinsics.compare(layoutNode.getPlaceOrder$ui_release(), layoutNode2.getPlaceOrder$ui_release()) : Float.compare(f, f2);
            case 2:
                return ((Number) ViewLayer$Companion$getMatrix$1.INSTANCE$1.invoke(obj, obj2)).intValue();
            case 3:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                return (((Number) pair.second).intValue() - ((Number) pair.first).intValue()) - (((Number) pair2.second).intValue() - ((Number) pair2.first).intValue());
            case 4:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i = 0; i < bArr.length; i++) {
                    byte b = bArr[i];
                    byte b2 = bArr2[i];
                    if (b != b2) {
                        return b - b2;
                    }
                }
                return 0;
            case OffsetKt.Right /* 5 */:
                return ((Format) obj2).bitrate - ((Format) obj).bitrate;
            case OffsetKt.End /* 6 */:
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                if (num.intValue() == -1) {
                    return num2.intValue() == -1 ? 0 : -1;
                }
                if (num2.intValue() == -1) {
                    return 1;
                }
                return num.intValue() - num2.intValue();
            case 7:
                return Integer.compare(((DefaultTrackSelector.ImageTrackInfo) ((List) obj).get(0)).pixelCount, ((DefaultTrackSelector.ImageTrackInfo) ((List) obj2).get(0)).pixelCount);
            case 8:
                return ((DefaultTrackSelector.AudioTrackInfo) Collections.max((List) obj)).compareTo((DefaultTrackSelector.AudioTrackInfo) Collections.max((List) obj2));
            case OffsetKt.Start /* 9 */:
                List list = (List) obj;
                List list2 = (List) obj2;
                return ComparisonChain.AnonymousClass1.classify(DefaultTrackSelector.VideoTrackInfo.$r8$lambda$mN6XX8i7M4d49ufL_31PyFTAA68((DefaultTrackSelector.VideoTrackInfo) Collections.max(list, new ComposerKt$$ExternalSyntheticLambda1(11)), (DefaultTrackSelector.VideoTrackInfo) Collections.max(list2, new ComposerKt$$ExternalSyntheticLambda1(11)))).compare(list.size(), list2.size()).compare((DefaultTrackSelector.VideoTrackInfo) Collections.max(list, new ComposerKt$$ExternalSyntheticLambda1(12)), (DefaultTrackSelector.VideoTrackInfo) Collections.max(list2, new ComposerKt$$ExternalSyntheticLambda1(12)), new ComposerKt$$ExternalSyntheticLambda1(12)).result();
            case OffsetKt.Left /* 10 */:
                return ((DefaultTrackSelector.TextTrackInfo) ((List) obj).get(0)).compareTo((DefaultTrackSelector.TextTrackInfo) ((List) obj2).get(0));
            case 11:
                return DefaultTrackSelector.VideoTrackInfo.$r8$lambda$mN6XX8i7M4d49ufL_31PyFTAA68((DefaultTrackSelector.VideoTrackInfo) obj, (DefaultTrackSelector.VideoTrackInfo) obj2);
            case 12:
                DefaultTrackSelector.VideoTrackInfo videoTrackInfo = (DefaultTrackSelector.VideoTrackInfo) obj;
                DefaultTrackSelector.VideoTrackInfo videoTrackInfo2 = (DefaultTrackSelector.VideoTrackInfo) obj2;
                Ordering reverse = (videoTrackInfo.isWithinMaxConstraints && videoTrackInfo.isWithinRendererCapabilities) ? DefaultTrackSelector.FORMAT_VALUE_ORDERING : DefaultTrackSelector.FORMAT_VALUE_ORDERING.reverse();
                ComparisonChain comparisonChain = ComparisonChain.ACTIVE;
                boolean z = videoTrackInfo.parameters.forceLowestBitrate;
                int i2 = videoTrackInfo.bitrate;
                if (z) {
                    comparisonChain = comparisonChain.compare(Integer.valueOf(i2), Integer.valueOf(videoTrackInfo2.bitrate), DefaultTrackSelector.FORMAT_VALUE_ORDERING.reverse());
                }
                return comparisonChain.compare(Integer.valueOf(videoTrackInfo.pixelCount), Integer.valueOf(videoTrackInfo2.pixelCount), reverse).compare(Integer.valueOf(i2), Integer.valueOf(videoTrackInfo2.bitrate), reverse).result();
            case 13:
                return ((SlidingPercentile.Sample) obj).index - ((SlidingPercentile.Sample) obj2).index;
            case 14:
                return Float.compare(((SlidingPercentile.Sample) obj).value, ((SlidingPercentile.Sample) obj2).value);
            case OffsetKt.Horizontal /* 15 */:
                return Integer.compare(((Cea708Decoder.Cea708CueInfo) obj2).priority, ((Cea708Decoder.Cea708CueInfo) obj).priority);
            case 16:
                return Integer.compare(((WebvttCueParser.Element) obj).startTag.position, ((WebvttCueParser.Element) obj2).startTag.position);
            default:
                return Long.compare(((WebvttCueInfo) obj).startTimeUs, ((WebvttCueInfo) obj2).startTimeUs);
        }
    }
}
