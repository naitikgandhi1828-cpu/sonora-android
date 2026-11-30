package androidx.media3.session;

import android.app.NotificationManager;
import android.content.Context;
import androidx.compose.foundation.lazy.grid.GridItemSpan;
import androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1;
import androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem;
import androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine;
import androidx.compose.foundation.lazy.grid.LazyGridSlots;
import androidx.compose.ui.text.TextRangeKt;
import androidx.media3.common.util.Log;
import androidx.media3.exoplayer.upstream.DefaultBandwidthMeter;
import coil.memory.RealWeakMemoryCache;
import com.sonora.player.R;
import kotlin.math.MathKt;
import okhttp3.internal.http.RealInterceptorChain;

/* loaded from: classes.dex */
public final class DefaultMediaNotificationProvider {
    public final Object channelId;
    public final int channelNameResourceId;
    public final Object context;
    public final Object notificationManager;
    public Object pendingOnBitmapLoadedFutureCallback;
    public int smallIconResourceId;

    public DefaultMediaNotificationProvider(LazyGridSlots lazyGridSlots, int i, int i2, LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1 lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1, RealInterceptorChain realInterceptorChain) {
        this.pendingOnBitmapLoadedFutureCallback = lazyGridSlots;
        this.context = lazyGridSlots;
        this.channelNameResourceId = i;
        this.smallIconResourceId = i2;
        this.channelId = lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1;
        this.notificationManager = realInterceptorChain;
    }

    /* renamed from: childConstraints-JhjzzOo$foundation_release, reason: not valid java name */
    public long m636childConstraintsJhjzzOo$foundation_release(int i, int i2) {
        int i3;
        LazyGridSlots lazyGridSlots = (LazyGridSlots) this.context;
        int[] iArr = lazyGridSlots.sizes;
        if (i2 == 1) {
            i3 = iArr[i];
        } else {
            int i4 = (i2 + i) - 1;
            int[] iArr2 = lazyGridSlots.positions;
            i3 = (iArr2[i4] + iArr[i4]) - iArr2[i];
        }
        if (i3 < 0) {
            i3 = 0;
        }
        if (i3 >= 0) {
            return MathKt.createConstraints(i3, i3, 0, Integer.MAX_VALUE);
        }
        TextRangeKt.throwIllegalArgumentException("width(" + i3 + ") must be >= 0");
        throw null;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, java.util.List] */
    public LazyGridMeasuredLine getAndMeasure(int i) {
        RealWeakMemoryCache lineConfiguration = ((RealInterceptorChain) this.notificationManager).getLineConfiguration(i);
        ?? r6 = lineConfiguration.cache;
        int size = r6.size();
        int i2 = lineConfiguration.operationsSinceCleanUp;
        int i3 = (size == 0 || i2 + size == this.channelNameResourceId) ? 0 : this.smallIconResourceId;
        LazyGridMeasuredItem[] lazyGridMeasuredItemArr = new LazyGridMeasuredItem[size];
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            int i6 = (int) ((GridItemSpan) r6.get(i5)).packedValue;
            LazyGridMeasuredItem m116getAndMeasurem8Kt_7k = ((LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1) this.channelId).m116getAndMeasurem8Kt_7k(i2 + i5, m636childConstraintsJhjzzOo$foundation_release(i4, i6), i4, i6, i3);
            i4 += i6;
            lazyGridMeasuredItemArr[i5] = m116getAndMeasurem8Kt_7k;
        }
        return new LazyGridMeasuredLine(i, lazyGridMeasuredItemArr, (LazyGridSlots) this.pendingOnBitmapLoadedFutureCallback, r6, i3);
    }

    public DefaultMediaNotificationProvider(DefaultBandwidthMeter.Builder builder) {
        Context context = builder.context;
        String str = (String) builder.clock;
        int i = builder.slidingWindowMaxWeight;
        this.context = context;
        this.channelId = str;
        this.channelNameResourceId = i;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        Log.checkStateNotNull(notificationManager);
        this.notificationManager = notificationManager;
        this.smallIconResourceId = R.drawable.media3_notification_small_icon;
    }
}
