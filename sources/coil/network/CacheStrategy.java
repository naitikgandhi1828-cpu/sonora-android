package coil.network;

import android.graphics.Bitmap;
import coil.util.Contexts;
import coil.util.Time;
import coil.util.Utils;
import com.google.android.gms.dynamite.zzd;
import java.text.DateFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.internal.Util;
import okhttp3.internal.http.DatesKt;

/* loaded from: classes.dex */
public final class CacheStrategy {
    public final CacheResponse cacheResponse;
    public final Request networkRequest;

    public final class Factory {
        public final int ageSeconds;
        public final CacheResponse cacheResponse;
        public final String etag;
        public final Date expires;
        public final Date lastModified;
        public final String lastModifiedString;
        public final long receivedResponseMillis;
        public final Request request;
        public final long sentRequestMillis;
        public final Date servedDate;
        public final String servedDateString;

        public Factory(Request request, CacheResponse cacheResponse) {
            int i;
            this.request = request;
            this.cacheResponse = cacheResponse;
            this.ageSeconds = -1;
            if (cacheResponse != null) {
                this.sentRequestMillis = cacheResponse.sentRequestAtMillis;
                this.receivedResponseMillis = cacheResponse.receivedResponseAtMillis;
                Headers headers = cacheResponse.responseHeaders;
                int size = headers.size();
                for (int i2 = 0; i2 < size; i2++) {
                    String name = headers.name(i2);
                    Date date = null;
                    if (StringsKt__StringsJVMKt.equals(name, "Date")) {
                        String str = headers.get("Date");
                        if (str != null) {
                            zzd zzdVar = DatesKt.STANDARD_DATE_FORMAT;
                            if (str.length() != 0) {
                                ParsePosition parsePosition = new ParsePosition(0);
                                Date parse = ((DateFormat) DatesKt.STANDARD_DATE_FORMAT.get()).parse(str, parsePosition);
                                if (parsePosition.getIndex() == str.length()) {
                                    date = parse;
                                } else {
                                    String[] strArr = DatesKt.BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS;
                                    synchronized (strArr) {
                                        try {
                                            int length = strArr.length;
                                            int i3 = 0;
                                            while (true) {
                                                if (i3 >= length) {
                                                    break;
                                                }
                                                DateFormat[] dateFormatArr = DatesKt.BROWSER_COMPATIBLE_DATE_FORMATS;
                                                DateFormat dateFormat = dateFormatArr[i3];
                                                if (dateFormat == null) {
                                                    dateFormat = new SimpleDateFormat(DatesKt.BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS[i3], Locale.US);
                                                    dateFormat.setTimeZone(Util.UTC);
                                                    dateFormatArr[i3] = dateFormat;
                                                }
                                                parsePosition.setIndex(0);
                                                Date parse2 = dateFormat.parse(str, parsePosition);
                                                if (parsePosition.getIndex() != 0) {
                                                    date = parse2;
                                                    break;
                                                }
                                                i3++;
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                }
                            }
                        }
                        this.servedDate = date;
                        this.servedDateString = headers.value(i2);
                    } else if (StringsKt__StringsJVMKt.equals(name, "Expires")) {
                        String str2 = headers.get("Expires");
                        if (str2 != null) {
                            zzd zzdVar2 = DatesKt.STANDARD_DATE_FORMAT;
                            if (str2.length() != 0) {
                                ParsePosition parsePosition2 = new ParsePosition(0);
                                Date parse3 = ((DateFormat) DatesKt.STANDARD_DATE_FORMAT.get()).parse(str2, parsePosition2);
                                if (parsePosition2.getIndex() == str2.length()) {
                                    date = parse3;
                                } else {
                                    String[] strArr2 = DatesKt.BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS;
                                    synchronized (strArr2) {
                                        try {
                                            int length2 = strArr2.length;
                                            int i4 = 0;
                                            while (true) {
                                                if (i4 >= length2) {
                                                    break;
                                                }
                                                DateFormat[] dateFormatArr2 = DatesKt.BROWSER_COMPATIBLE_DATE_FORMATS;
                                                DateFormat dateFormat2 = dateFormatArr2[i4];
                                                if (dateFormat2 == null) {
                                                    dateFormat2 = new SimpleDateFormat(DatesKt.BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS[i4], Locale.US);
                                                    dateFormat2.setTimeZone(Util.UTC);
                                                    dateFormatArr2[i4] = dateFormat2;
                                                }
                                                parsePosition2.setIndex(0);
                                                Date parse4 = dateFormat2.parse(str2, parsePosition2);
                                                if (parsePosition2.getIndex() != 0) {
                                                    date = parse4;
                                                    break;
                                                }
                                                i4++;
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                }
                            }
                        }
                        this.expires = date;
                    } else if (StringsKt__StringsJVMKt.equals(name, "Last-Modified")) {
                        String str3 = headers.get("Last-Modified");
                        if (str3 != null) {
                            zzd zzdVar3 = DatesKt.STANDARD_DATE_FORMAT;
                            if (str3.length() != 0) {
                                ParsePosition parsePosition3 = new ParsePosition(0);
                                Date parse5 = ((DateFormat) DatesKt.STANDARD_DATE_FORMAT.get()).parse(str3, parsePosition3);
                                if (parsePosition3.getIndex() == str3.length()) {
                                    date = parse5;
                                } else {
                                    String[] strArr3 = DatesKt.BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS;
                                    synchronized (strArr3) {
                                        try {
                                            int length3 = strArr3.length;
                                            int i5 = 0;
                                            while (true) {
                                                if (i5 >= length3) {
                                                    break;
                                                }
                                                DateFormat[] dateFormatArr3 = DatesKt.BROWSER_COMPATIBLE_DATE_FORMATS;
                                                DateFormat dateFormat3 = dateFormatArr3[i5];
                                                if (dateFormat3 == null) {
                                                    dateFormat3 = new SimpleDateFormat(DatesKt.BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS[i5], Locale.US);
                                                    dateFormat3.setTimeZone(Util.UTC);
                                                    dateFormatArr3[i5] = dateFormat3;
                                                }
                                                parsePosition3.setIndex(0);
                                                Date parse6 = dateFormat3.parse(str3, parsePosition3);
                                                if (parsePosition3.getIndex() != 0) {
                                                    date = parse6;
                                                    break;
                                                }
                                                i5++;
                                            }
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                    }
                                }
                            }
                        }
                        this.lastModified = date;
                        this.lastModifiedString = headers.value(i2);
                    } else if (StringsKt__StringsJVMKt.equals(name, "ETag")) {
                        this.etag = headers.value(i2);
                    } else if (StringsKt__StringsJVMKt.equals(name, "Age")) {
                        String value = headers.value(i2);
                        Bitmap.Config config = Utils.DEFAULT_BITMAP_CONFIG;
                        Long longOrNull = StringsKt__StringsJVMKt.toLongOrNull(value);
                        if (longOrNull != null) {
                            long longValue = longOrNull.longValue();
                            i = longValue > 2147483647L ? Integer.MAX_VALUE : longValue < 0 ? 0 : (int) longValue;
                        } else {
                            i = -1;
                        }
                        this.ageSeconds = i;
                    }
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:36:0x0112  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0121  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x012f  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x0143  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x0159  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x015c  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x0129  */
        /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, kotlin.Lazy] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final CacheStrategy compute() {
            CacheResponse cacheResponse;
            long j;
            String str;
            String str2;
            long j2;
            long j3;
            String sb;
            long time;
            int i;
            String str3;
            String str4;
            int i2;
            Request request = this.request;
            CacheResponse cacheResponse2 = this.cacheResponse;
            if (cacheResponse2 == null) {
                return new CacheStrategy(request, null);
            }
            HttpUrl httpUrl = (HttpUrl) request.url;
            if (httpUrl.isHttps && !cacheResponse2.isTls) {
                return new CacheStrategy(request, null);
            }
            ?? r5 = cacheResponse2.cacheControl$delegate;
            CacheControl cacheControl = (CacheControl) r5.getValue();
            if (request.cacheControl().noStore || ((CacheControl) r5.getValue()).noStore || Intrinsics.areEqual(cacheResponse2.responseHeaders.get("Vary"), "*")) {
                return new CacheStrategy(request, null);
            }
            CacheControl cacheControl2 = request.cacheControl();
            if (!cacheControl2.noCache) {
                Headers headers = (Headers) request.headers;
                if (headers.get("If-Modified-Since") == null && headers.get("If-None-Match") == null) {
                    long j4 = this.receivedResponseMillis;
                    Date date = this.servedDate;
                    if (date != null) {
                        cacheResponse = cacheResponse2;
                        j = Math.max(0L, j4 - date.getTime());
                    } else {
                        cacheResponse = cacheResponse2;
                        j = 0;
                    }
                    int i3 = this.ageSeconds;
                    if (i3 != -1) {
                        str = "If-Modified-Since";
                        str2 = "If-None-Match";
                        j = Math.max(j, TimeUnit.SECONDS.toMillis(i3));
                    } else {
                        str = "If-Modified-Since";
                        str2 = "If-None-Match";
                    }
                    long j5 = this.sentRequestMillis;
                    long longValue = j + (j4 - j5) + (((Number) Time.provider.invoke()).longValue() - j4);
                    int i4 = ((CacheControl) r5.getValue()).maxAgeSeconds;
                    Date date2 = this.lastModified;
                    if (i4 != -1) {
                        time = TimeUnit.SECONDS.toMillis(i4);
                    } else {
                        Date date3 = this.expires;
                        if (date3 == null) {
                            if (date2 != null) {
                                ArrayList arrayList = httpUrl.queryNamesAndValues;
                                if (arrayList == null) {
                                    sb = null;
                                } else {
                                    StringBuilder sb2 = new StringBuilder();
                                    HttpUrl.Companion.toQueryString$okhttp(arrayList, sb2);
                                    sb = sb2.toString();
                                }
                                if (sb == null) {
                                    if (date != null) {
                                        j5 = date.getTime();
                                    }
                                    long time2 = j5 - date2.getTime();
                                    j2 = 0;
                                    if (time2 > 0) {
                                        j3 = time2 / 10;
                                        i = cacheControl2.maxAgeSeconds;
                                        if (i != -1) {
                                            j3 = Math.min(j3, TimeUnit.SECONDS.toMillis(i));
                                        }
                                        int i5 = cacheControl2.minFreshSeconds;
                                        long millis = i5 == -1 ? TimeUnit.SECONDS.toMillis(i5) : 0L;
                                        long millis2 = (!cacheControl.mustRevalidate || (i2 = cacheControl2.maxStaleSeconds) == -1) ? 0L : TimeUnit.SECONDS.toMillis(i2);
                                        if (cacheControl.noCache && longValue + millis < j3 + millis2) {
                                            return new CacheStrategy(null, cacheResponse);
                                        }
                                        CacheResponse cacheResponse3 = cacheResponse;
                                        str3 = this.etag;
                                        if (str3 == null) {
                                            str4 = str2;
                                        } else {
                                            if (date2 != null) {
                                                str3 = this.lastModifiedString;
                                                Intrinsics.checkNotNull(str3);
                                            } else {
                                                if (date == null) {
                                                    return new CacheStrategy(request, null);
                                                }
                                                str3 = this.servedDateString;
                                                Intrinsics.checkNotNull(str3);
                                            }
                                            str4 = str;
                                        }
                                        Request.Builder newBuilder = request.newBuilder();
                                        Headers.Builder builder = (Headers.Builder) newBuilder.headers;
                                        builder.getClass();
                                        Contexts.checkName(str4);
                                        Contexts.checkValue(str3, str4);
                                        builder.addLenient$okhttp(str4, str3);
                                        return new CacheStrategy(newBuilder.build(), cacheResponse3);
                                    }
                                    j3 = j2;
                                    i = cacheControl2.maxAgeSeconds;
                                    if (i != -1) {
                                    }
                                    int i52 = cacheControl2.minFreshSeconds;
                                    if (i52 == -1) {
                                    }
                                    if (cacheControl.mustRevalidate) {
                                    }
                                    if (cacheControl.noCache) {
                                    }
                                    CacheResponse cacheResponse32 = cacheResponse;
                                    str3 = this.etag;
                                    if (str3 == null) {
                                    }
                                    Request.Builder newBuilder2 = request.newBuilder();
                                    Headers.Builder builder2 = (Headers.Builder) newBuilder2.headers;
                                    builder2.getClass();
                                    Contexts.checkName(str4);
                                    Contexts.checkValue(str3, str4);
                                    builder2.addLenient$okhttp(str4, str3);
                                    return new CacheStrategy(newBuilder2.build(), cacheResponse32);
                                }
                            }
                            j2 = 0;
                            j3 = j2;
                            i = cacheControl2.maxAgeSeconds;
                            if (i != -1) {
                            }
                            int i522 = cacheControl2.minFreshSeconds;
                            if (i522 == -1) {
                            }
                            if (cacheControl.mustRevalidate) {
                            }
                            if (cacheControl.noCache) {
                            }
                            CacheResponse cacheResponse322 = cacheResponse;
                            str3 = this.etag;
                            if (str3 == null) {
                            }
                            Request.Builder newBuilder22 = request.newBuilder();
                            Headers.Builder builder22 = (Headers.Builder) newBuilder22.headers;
                            builder22.getClass();
                            Contexts.checkName(str4);
                            Contexts.checkValue(str3, str4);
                            builder22.addLenient$okhttp(str4, str3);
                            return new CacheStrategy(newBuilder22.build(), cacheResponse322);
                        }
                        if (date != null) {
                            j4 = date.getTime();
                        }
                        time = date3.getTime() - j4;
                        if (time <= 0) {
                            time = 0;
                        }
                    }
                    j3 = time;
                    i = cacheControl2.maxAgeSeconds;
                    if (i != -1) {
                    }
                    int i5222 = cacheControl2.minFreshSeconds;
                    if (i5222 == -1) {
                    }
                    if (cacheControl.mustRevalidate) {
                    }
                    if (cacheControl.noCache) {
                    }
                    CacheResponse cacheResponse3222 = cacheResponse;
                    str3 = this.etag;
                    if (str3 == null) {
                    }
                    Request.Builder newBuilder222 = request.newBuilder();
                    Headers.Builder builder222 = (Headers.Builder) newBuilder222.headers;
                    builder222.getClass();
                    Contexts.checkName(str4);
                    Contexts.checkValue(str3, str4);
                    builder222.addLenient$okhttp(str4, str3);
                    return new CacheStrategy(newBuilder222.build(), cacheResponse3222);
                }
            }
            return new CacheStrategy(request, null);
        }
    }

    public CacheStrategy(Request request, CacheResponse cacheResponse) {
        this.networkRequest = request;
        this.cacheResponse = cacheResponse;
    }
}
