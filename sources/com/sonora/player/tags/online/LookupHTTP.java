package com.sonora.player.tags.online;

import coil.network.HttpException;
import com.sonora.player.App$$ExternalSyntheticLambda3;
import com.sonora.player.tags.ID3TagWriter$$ExternalSyntheticLambda3;
import com.sonora.player.tags.online.TagLookupError;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.time.DurationKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.JsonImpl;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class LookupHTTP {
    public static final LookupHTTP INSTANCE = new LookupHTTP();
    public static final String userAgent = "Sonora/" + ((Object) "1.9") + " ( offline music player )";
    public static final SynchronizedLazyImpl okHttp$delegate = ResultKt.lazy(new App$$ExternalSyntheticLambda3(18));
    public static final JsonImpl json = DurationKt.Json$default(new ID3TagWriter$$ExternalSyntheticLambda3(8));

    public final class Finished {
        public final Object value;

        public Finished(Object obj) {
            this.value = obj;
        }
    }

    public static Object decodeOffMain(KSerializer kSerializer, byte[] bArr, ContinuationImpl continuationImpl) {
        return JobKt.withContext(Dispatchers.Default, new LookupHTTP$decodeOffMain$2(kSerializer, bArr, null), continuationImpl);
    }

    public static String encode(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 16);
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        for (byte b : bytes) {
            char c = (char) (b & 255);
            if (('a' > c || c >= '{') && (('A' > c || c >= '[') && (('0' > c || c >= ':') && StringsKt.indexOf$default((CharSequence) "-._~!$'()*+,/:;?@", c, 0, false, 6) < 0))) {
                sb.append('%');
                sb.append("0123456789ABCDEF".charAt((b >> 4) & 15));
                sb.append("0123456789ABCDEF".charAt(b & 15));
            } else {
                sb.append(c);
            }
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    public static /* synthetic */ Serializable get$default(LookupHTTP lookupHTTP, String str, double d, ContinuationImpl continuationImpl, int i) {
        if ((i & 2) != 0) {
            d = 9.0d;
        }
        return lookupHTTP.get(str, d, "application/json", continuationImpl);
    }

    public static String url(String base, List items) {
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(items, "items");
        if (StringsKt__StringsJVMKt.startsWith(base, "https://", false)) {
            return ErrorCode$EnumUnboxingLocalUtility.m(base, "?", CollectionsKt.joinToString$default(items, "&", null, null, new ID3TagWriter$$ExternalSyntheticLambda3(9), 30));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable get(String str, double d, String str2, ContinuationImpl continuationImpl) {
        LookupHTTP$get$1 lookupHTTP$get$1;
        int i;
        LookupHTTP lookupHTTP = this;
        try {
            if (continuationImpl instanceof LookupHTTP$get$1) {
                lookupHTTP$get$1 = (LookupHTTP$get$1) continuationImpl;
                int i2 = lookupHTTP$get$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    lookupHTTP$get$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = lookupHTTP$get$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    i = lookupHTTP$get$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("User-Agent", userAgent);
                        if (str2 != null) {
                            linkedHashMap.put("Accept", str2);
                        }
                        OkHttpLookupFetcher okHttpLookupFetcher = (OkHttpLookupFetcher) okHttp$delegate.getValue();
                        LookupRequest lookupRequest = new LookupRequest(str, d, linkedHashMap, false, 8);
                        lookupHTTP$get$1.L$0 = lookupHTTP;
                        lookupHTTP$get$1.label = 1;
                        obj = okHttpLookupFetcher.fetch(lookupRequest, lookupHTTP$get$1);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        lookupHTTP = lookupHTTP$get$1.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    LookupResponse lookupResponse = (LookupResponse) obj;
                    return new Pair(lookupResponse.body, new Integer(lookupResponse.status));
                }
            }
            if (i != 0) {
            }
            LookupResponse lookupResponse2 = (LookupResponse) obj;
            return new Pair(lookupResponse2.body, new Integer(lookupResponse2.status));
        } catch (Throwable th) {
            lookupHTTP.getClass();
            if ((th instanceof CancellationException) || (th instanceof TagLookupError)) {
                throw th;
            }
            LookupNetworkError lookupNetworkError = th instanceof LookupNetworkError ? th : null;
            if (lookupNetworkError == null) {
                int i3 = TagLookupError.$r8$clinit;
                throw LookupImages.getBadResponse();
            }
            int ordinal = lookupNetworkError.reason.ordinal();
            if (ordinal == 0) {
                throw new TagLookupError(TagLookupError.Kind.timedOut);
            }
            if (ordinal == 1) {
                throw new TagLookupError(TagLookupError.Kind.offline);
            }
            if (ordinal != 2) {
                throw new HttpException();
            }
            int i4 = TagLookupError.$r8$clinit;
            throw LookupImages.getBadResponse();
        }
        lookupHTTP$get$1 = new LookupHTTP$get$1(this, continuationImpl);
        Object obj2 = lookupHTTP$get$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = lookupHTTP$get$1.label;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0086 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Type inference failed for: r10v2, types: [kotlinx.serialization.KSerializer] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object json(ArrayListSerializer arrayListSerializer, String str, double d, ContinuationImpl continuationImpl) {
        LookupHTTP$json$2 lookupHTTP$json$2;
        int i;
        ArrayListSerializer arrayListSerializer2;
        int intValue;
        if (continuationImpl instanceof LookupHTTP$json$2) {
            lookupHTTP$json$2 = (LookupHTTP$json$2) continuationImpl;
            int i2 = lookupHTTP$json$2.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lookupHTTP$json$2.label = i2 - Integer.MIN_VALUE;
                Object obj = lookupHTTP$json$2.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = lookupHTTP$json$2.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    lookupHTTP$json$2.L$0 = this;
                    lookupHTTP$json$2.L$1 = arrayListSerializer;
                    lookupHTTP$json$2.label = 1;
                    obj = get$default(this, str, d, lookupHTTP$json$2, 4);
                    arrayListSerializer2 = arrayListSerializer;
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return obj;
                        }
                        int i3 = TagLookupError.$r8$clinit;
                        throw LookupImages.getBadResponse();
                    }
                    ?? r10 = lookupHTTP$json$2.L$1;
                    this = lookupHTTP$json$2.L$0;
                    ResultKt.throwOnFailure(obj);
                    arrayListSerializer2 = r10;
                }
                Pair pair = (Pair) obj;
                byte[] bArr = (byte[]) pair.first;
                intValue = ((Number) pair.second).intValue();
                if (intValue == 200) {
                    if (intValue == 404) {
                        int i4 = TagLookupError.$r8$clinit;
                        throw LookupImages.getNoResults();
                    }
                    int i5 = TagLookupError.$r8$clinit;
                    throw LookupImages.getBadResponse();
                }
                lookupHTTP$json$2.L$0 = null;
                lookupHTTP$json$2.L$1 = null;
                lookupHTTP$json$2.label = 2;
                this.getClass();
                obj = decodeOffMain(arrayListSerializer2, bArr, lookupHTTP$json$2);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
                if (obj == null) {
                }
            }
        }
        lookupHTTP$json$2 = new LookupHTTP$json$2(this, continuationImpl);
        Object obj2 = lookupHTTP$json$2.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = lookupHTTP$json$2.label;
        if (i != 0) {
        }
        Pair pair2 = (Pair) obj2;
        byte[] bArr2 = (byte[]) pair2.first;
        intValue = ((Number) pair2.second).intValue();
        if (intValue == 200) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object withDeadline(double d, Function1 function1, ContinuationImpl continuationImpl) {
        LookupHTTP$withDeadline$1 lookupHTTP$withDeadline$1;
        int i;
        Finished finished;
        if (continuationImpl instanceof LookupHTTP$withDeadline$1) {
            lookupHTTP$withDeadline$1 = (LookupHTTP$withDeadline$1) continuationImpl;
            int i2 = lookupHTTP$withDeadline$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lookupHTTP$withDeadline$1.label = i2 - Integer.MIN_VALUE;
                Object obj = lookupHTTP$withDeadline$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = lookupHTTP$withDeadline$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    LookupHTTP$withDeadline$finished$1 lookupHTTP$withDeadline$finished$1 = new LookupHTTP$withDeadline$finished$1(function1, null);
                    lookupHTTP$withDeadline$1.label = 1;
                    obj = JobKt.withTimeoutOrNull((long) (d * 1000), lookupHTTP$withDeadline$finished$1, lookupHTTP$withDeadline$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                finished = (Finished) obj;
                if (finished == null) {
                    return finished.value;
                }
                throw new TagLookupError(TagLookupError.Kind.timedOut);
            }
        }
        lookupHTTP$withDeadline$1 = new LookupHTTP$withDeadline$1(this, continuationImpl);
        Object obj2 = lookupHTTP$withDeadline$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = lookupHTTP$withDeadline$1.label;
        if (i != 0) {
        }
        finished = (Finished) obj2;
        if (finished == null) {
        }
    }
}
