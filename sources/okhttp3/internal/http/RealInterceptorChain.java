package okhttp3.internal.http;

import androidx.compose.foundation.lazy.grid.GridItemSpan;
import androidx.compose.foundation.lazy.grid.LazyGridInterval;
import androidx.compose.foundation.lazy.grid.LazyGridIntervalContent;
import androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$Bucket;
import androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$LazyGridItemSpanScopeImpl;
import androidx.compose.foundation.lazy.layout.IntervalList$Interval;
import coil.memory.RealWeakMemoryCache;
import com.google.android.gms.tasks.zzw;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.connection.ExchangeFinder;
import okhttp3.internal.connection.RealCall;

/* loaded from: classes.dex */
public final class RealInterceptorChain {
    public final Object call;
    public int calls;
    public int connectTimeoutMillis;
    public final Object exchange;
    public int index;
    public final ArrayList interceptors;
    public int readTimeoutMillis;
    public Object request;
    public int writeTimeoutMillis;

    public RealInterceptorChain(LazyGridIntervalContent lazyGridIntervalContent) {
        this.call = lazyGridIntervalContent;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new LazyGridSpanLayoutProvider$Bucket(0, 0));
        this.interceptors = arrayList;
        this.writeTimeoutMillis = -1;
        this.exchange = new ArrayList();
        this.request = EmptyList.INSTANCE;
    }

    public static RealInterceptorChain copy$okhttp$default(RealInterceptorChain realInterceptorChain, int i, zzw zzwVar, Request request, int i2) {
        if ((i2 & 1) != 0) {
            i = realInterceptorChain.index;
        }
        int i3 = i;
        if ((i2 & 2) != 0) {
            zzwVar = (zzw) realInterceptorChain.exchange;
        }
        zzw zzwVar2 = zzwVar;
        if ((i2 & 4) != 0) {
            request = (Request) realInterceptorChain.request;
        }
        Request request2 = request;
        int i4 = realInterceptorChain.connectTimeoutMillis;
        int i5 = realInterceptorChain.readTimeoutMillis;
        int i6 = realInterceptorChain.writeTimeoutMillis;
        realInterceptorChain.getClass();
        Intrinsics.checkNotNullParameter(request2, "request");
        return new RealInterceptorChain((RealCall) realInterceptorChain.call, realInterceptorChain.interceptors, i3, zzwVar2, request2, i4, i5, i6);
    }

    public int getBucketSize() {
        return ((int) Math.sqrt((getTotalSize() * 1.0d) / this.calls)) + 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x009e, code lost:
    
        if (r9 < r7) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.lang.Object, java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public RealWeakMemoryCache getLineConfiguration(int i) {
        int i2;
        int i3;
        int i4;
        ArrayList arrayList;
        boolean z = true;
        if (!((LazyGridIntervalContent) this.call).hasCustomSpans) {
            int i5 = this.calls;
            int i6 = i * i5;
            int totalSize = getTotalSize() - i6;
            if (i5 > totalSize) {
                i5 = totalSize;
            }
            if (i5 < 0) {
                i5 = 0;
            }
            if (i5 == this.request.size()) {
                arrayList = this.request;
            } else {
                ArrayList arrayList2 = new ArrayList(i5);
                for (int i7 = 0; i7 < i5; i7++) {
                    arrayList2.add(new GridItemSpan(1));
                }
                this.request = arrayList2;
                arrayList = arrayList2;
            }
            return new RealWeakMemoryCache(i6, (List) arrayList);
        }
        int bucketSize = i / getBucketSize();
        ArrayList arrayList3 = this.interceptors;
        int min = Math.min(bucketSize, arrayList3.size() - 1);
        int bucketSize2 = getBucketSize() * min;
        int i8 = ((LazyGridSpanLayoutProvider$Bucket) arrayList3.get(min)).firstItemIndex;
        int i9 = ((LazyGridSpanLayoutProvider$Bucket) arrayList3.get(min)).firstItemKnownSpan;
        int i10 = this.index;
        ArrayList arrayList4 = (ArrayList) this.exchange;
        if (bucketSize2 <= i10 && i10 <= i) {
            i8 = this.connectTimeoutMillis;
            i9 = this.readTimeoutMillis;
            bucketSize2 = i10;
        } else if (min == this.writeTimeoutMillis && (i2 = i - bucketSize2) < arrayList4.size()) {
            i8 = ((Number) arrayList4.get(i2)).intValue();
            bucketSize2 = i;
            i9 = 0;
        }
        if (bucketSize2 % getBucketSize() == 0) {
            int bucketSize3 = getBucketSize();
            int i11 = i - bucketSize2;
            if (2 <= i11) {
            }
        }
        z = false;
        if (z) {
            this.writeTimeoutMillis = min;
            arrayList4.clear();
        }
        if (bucketSize2 > i) {
            throw new IllegalStateException("currentLine > lineIndex");
        }
        while (bucketSize2 < i && i8 < getTotalSize()) {
            if (z) {
                arrayList4.add(Integer.valueOf(i8));
            }
            int i12 = 0;
            while (i12 < this.calls && i8 < getTotalSize()) {
                if (i9 == 0) {
                    i4 = i9;
                    i9 = spanOf(i8);
                } else {
                    i4 = 0;
                }
                i12 += i9;
                if (i12 > this.calls) {
                    break;
                }
                i8++;
                i9 = i4;
            }
            bucketSize2++;
            if (bucketSize2 % getBucketSize() == 0 && i8 < getTotalSize()) {
                if (arrayList3.size() != bucketSize2 / getBucketSize()) {
                    throw new IllegalStateException("invalid starting point");
                }
                arrayList3.add(new LazyGridSpanLayoutProvider$Bucket(i8, i9));
            }
        }
        this.index = i;
        this.connectTimeoutMillis = i8;
        this.readTimeoutMillis = i9;
        ArrayList arrayList5 = new ArrayList();
        int i13 = 0;
        int i14 = i8;
        while (i13 < this.calls && i14 < getTotalSize()) {
            if (i9 == 0) {
                int i15 = i9;
                i9 = spanOf(i14);
                i3 = i15;
            } else {
                i3 = 0;
            }
            i13 += i9;
            if (i13 > this.calls) {
                break;
            }
            i14++;
            if (i9 <= 0) {
                throw new IllegalArgumentException("The span value should be higher than 0");
            }
            arrayList5.add(new GridItemSpan(i9));
            i9 = i3;
        }
        return new RealWeakMemoryCache(i8, (List) arrayList5);
    }

    public int getLineIndexOfItem(int i) {
        int i2;
        if (getTotalSize() <= 0) {
            return 0;
        }
        if (i >= getTotalSize()) {
            throw new IllegalArgumentException("ItemIndex > total count");
        }
        if (!((LazyGridIntervalContent) this.call).hasCustomSpans) {
            return i / this.calls;
        }
        ArrayList arrayList = this.interceptors;
        int size = arrayList.size();
        CollectionsKt__CollectionsKt.rangeCheck$CollectionsKt__CollectionsKt(arrayList.size(), 0, size);
        int i3 = size - 1;
        int i4 = 0;
        while (true) {
            if (i4 > i3) {
                i2 = -(i4 + 1);
                break;
            }
            i2 = (i4 + i3) >>> 1;
            int i5 = ((LazyGridSpanLayoutProvider$Bucket) arrayList.get(i2)).firstItemIndex - i;
            if (i5 >= 0) {
                if (i5 <= 0) {
                    break;
                }
                i3 = i2 - 1;
            } else {
                i4 = i2 + 1;
            }
        }
        if (i2 < 0) {
            i2 = (-i2) - 2;
        }
        int bucketSize = getBucketSize() * i2;
        int i6 = ((LazyGridSpanLayoutProvider$Bucket) arrayList.get(i2)).firstItemIndex;
        if (i6 > i) {
            throw new IllegalArgumentException("currentItemIndex > itemIndex");
        }
        int i7 = 0;
        while (i6 < i) {
            int i8 = i6 + 1;
            int spanOf = spanOf(i6);
            i7 += spanOf;
            int i9 = this.calls;
            if (i7 >= i9) {
                if (i7 == i9) {
                    bucketSize++;
                    i7 = 0;
                } else {
                    bucketSize++;
                    i7 = spanOf;
                }
            }
            if (bucketSize % getBucketSize() == 0 && bucketSize / getBucketSize() >= arrayList.size()) {
                arrayList.add(new LazyGridSpanLayoutProvider$Bucket(i8 - (i7 > 0 ? 1 : 0), 0));
            }
            i6 = i8;
        }
        return spanOf(i) + i7 > this.calls ? bucketSize + 1 : bucketSize;
    }

    public int getTotalSize() {
        return ((LazyGridIntervalContent) this.call).intervals.limit;
    }

    public Response proceed(Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        ArrayList arrayList = this.interceptors;
        int size = arrayList.size();
        int i = this.index;
        if (i >= size) {
            throw new IllegalStateException("Check failed.");
        }
        this.calls++;
        zzw zzwVar = (zzw) this.exchange;
        if (zzwVar != null) {
            if (!((ExchangeFinder) zzwVar.zze).sameHostAndPort((HttpUrl) request.url)) {
                throw new IllegalStateException(("network interceptor " + arrayList.get(i - 1) + " must retain the same host and port").toString());
            }
            if (this.calls != 1) {
                throw new IllegalStateException(("network interceptor " + arrayList.get(i - 1) + " must call proceed() exactly once").toString());
            }
        }
        int i2 = i + 1;
        RealInterceptorChain copy$okhttp$default = copy$okhttp$default(this, i2, null, request, 58);
        Interceptor interceptor = (Interceptor) arrayList.get(i);
        Response intercept = interceptor.intercept(copy$okhttp$default);
        if (intercept == null) {
            throw new NullPointerException("interceptor " + interceptor + " returned null");
        }
        if (zzwVar != null && i2 < arrayList.size() && copy$okhttp$default.calls != 1) {
            throw new IllegalStateException(("network interceptor " + interceptor + " must call proceed() exactly once").toString());
        }
        if (intercept.body != null) {
            return intercept;
        }
        throw new IllegalStateException(("interceptor " + interceptor + " returned a response with no body").toString());
    }

    public int spanOf(int i) {
        LazyGridSpanLayoutProvider$LazyGridItemSpanScopeImpl lazyGridSpanLayoutProvider$LazyGridItemSpanScopeImpl = LazyGridSpanLayoutProvider$LazyGridItemSpanScopeImpl.INSTANCE;
        LazyGridSpanLayoutProvider$LazyGridItemSpanScopeImpl.maxLineSpan = this.calls;
        IntervalList$Interval intervalList$Interval = ((LazyGridIntervalContent) this.call).intervals.get(i);
        return (int) ((GridItemSpan) ((LazyGridInterval) intervalList$Interval.value).span.invoke(lazyGridSpanLayoutProvider$LazyGridItemSpanScopeImpl, Integer.valueOf(i - intervalList$Interval.startIndex))).packedValue;
    }

    public RealInterceptorChain(RealCall call, ArrayList arrayList, int i, zzw zzwVar, Request request, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(request, "request");
        this.call = call;
        this.interceptors = arrayList;
        this.index = i;
        this.exchange = zzwVar;
        this.request = request;
        this.connectTimeoutMillis = i2;
        this.readTimeoutMillis = i3;
        this.writeTimeoutMillis = i4;
    }
}
