package androidx.media3.exoplayer.drm;

import android.graphics.Bitmap;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.media3.common.ParserException;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime;
import androidx.media3.exoplayer.analytics.MediaMetricsListener;
import androidx.media3.exoplayer.drm.DrmSessionManager;
import androidx.media3.exoplayer.image.ImageDecoderException;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.SampleQueue;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.ts.TsUtil;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import java.io.IOException;
import java.util.Collection;

/* loaded from: classes.dex */
public final /* synthetic */ class FrameworkMediaDrm$$ExternalSyntheticLambda0 implements ListenerSet.Event, DrmSessionManager.DrmSessionReference, Function, Consumer {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ FrameworkMediaDrm$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    public static Bitmap decode(int i, byte[] bArr) {
        try {
            return TsUtil.decode(bArr, i, -1);
        } catch (ParserException e) {
            throw new ImageDecoderException("Could not decode image data with BitmapFactory. (data.length = " + bArr.length + ", input length = " + i + ")", e);
        } catch (IOException e2) {
            throw new ImageDecoderException(e2);
        }
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        ((SampleQueue.SharedSampleMetadata) obj).drmSessionReference.release();
    }

    @Override // com.google.common.base.Function
    public Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 24:
                Extractor extractor = (Extractor) obj;
                extractor.getClass();
                return extractor.getClass().getSimpleName();
            case 25:
                return ImmutableList.copyOf((Collection) Maps.transform(new FrameworkMediaDrm$$ExternalSyntheticLambda0(27), ((MediaPeriod) obj).getTrackGroups().trackGroups));
            case 26:
            default:
                return Long.valueOf(((CuesWithTiming) obj).durationUs);
            case 27:
                return Integer.valueOf(((TrackGroup) obj).type);
            case 28:
                return Long.valueOf(((CuesWithTiming) obj).startTimeUs);
        }
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        MediaMetricsListener mediaMetricsListener = (MediaMetricsListener) obj;
        switch (this.$r8$classId) {
            case 1:
                mediaMetricsListener.getClass();
                break;
            case 2:
                mediaMetricsListener.getClass();
                break;
            case 3:
                mediaMetricsListener.getClass();
                break;
            case 4:
                mediaMetricsListener.getClass();
                break;
            case OffsetKt.Right /* 5 */:
                mediaMetricsListener.getClass();
                break;
            case OffsetKt.End /* 6 */:
                mediaMetricsListener.getClass();
                break;
            case 7:
                mediaMetricsListener.getClass();
                break;
            case 8:
                mediaMetricsListener.getClass();
                mediaMetricsListener.ioErrorType = 1;
                break;
            case OffsetKt.Start /* 9 */:
                mediaMetricsListener.getClass();
                break;
            case OffsetKt.Left /* 10 */:
                mediaMetricsListener.getClass();
                break;
            case 11:
                mediaMetricsListener.getClass();
                break;
            case 12:
                mediaMetricsListener.getClass();
                break;
            case 13:
                mediaMetricsListener.getClass();
                break;
            case 14:
                mediaMetricsListener.getClass();
                break;
            case OffsetKt.Horizontal /* 15 */:
                mediaMetricsListener.getClass();
                break;
            case 16:
                mediaMetricsListener.getClass();
                break;
            case 17:
                mediaMetricsListener.getClass();
                break;
            case 18:
                mediaMetricsListener.getClass();
                break;
            case 19:
                mediaMetricsListener.getClass();
                break;
            case 20:
                mediaMetricsListener.getClass();
                break;
            default:
                mediaMetricsListener.getClass();
                break;
        }
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionManager.DrmSessionReference
    public void release() {
    }

    public /* synthetic */ FrameworkMediaDrm$$ExternalSyntheticLambda0(AnalyticsListener$EventTime analyticsListener$EventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z) {
        this.$r8$classId = 8;
    }
}
