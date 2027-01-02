package com.sonora.player.drive;

import coil.ImageLoaders;
import coil.util.Bitmaps;
import com.google.android.gms.signin.zaa;
import com.sonora.player.drive.DriveAPI;
import com.sonora.player.drive.DriveError;
import com.sonora.player.drive.ErrorEnvelope;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.internal.Util;
import okio.Okio;
import okio.RealBufferedSink;

/* loaded from: classes.dex */
public final class DriveAPI$moveToBin$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ HttpUrl $url;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ DriveAPI this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DriveAPI$moveToBin$2(HttpUrl httpUrl, DriveAPI driveAPI, Continuation continuation) {
        super(2, continuation);
        this.$url = httpUrl;
        this.this$0 = driveAPI;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DriveAPI$moveToBin$2 driveAPI$moveToBin$2 = new DriveAPI$moveToBin$2(this.$url, this.this$0, continuation);
        driveAPI$moveToBin$2.L$0 = obj;
        return driveAPI$moveToBin$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DriveAPI$moveToBin$2) create((String) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object fetch;
        String str;
        Charset charset;
        ErrorEnvelope.Body body;
        ErrorEnvelope.Body body2;
        List list;
        ErrorEnvelope.Detail detail;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        String str2 = null;
        final int i2 = 0;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str3 = (String) this.L$0;
                Request.Builder builder = new Request.Builder();
                builder.url = this.$url;
                final MediaType mediaType = DriveAPI.jsonType;
                Charset charset2 = Charsets.UTF_8;
                if (mediaType != null) {
                    Pattern pattern = MediaType.TYPE_SUBTYPE;
                    String[] strArr = mediaType.parameterNamesAndValues;
                    int progressionLastElement = zaa.getProgressionLastElement(0, strArr.length - 1, 2);
                    if (progressionLastElement >= 0) {
                        int i3 = 0;
                        while (!StringsKt__StringsJVMKt.equals(strArr[i3], "charset")) {
                            if (i3 != progressionLastElement) {
                                i3 += 2;
                            }
                        }
                        str = strArr[i3 + 1];
                        if (str != null) {
                            charset2 = null;
                        } else {
                            try {
                                charset = Charset.forName(str);
                            } catch (IllegalArgumentException unused) {
                                charset = null;
                            }
                            charset2 = charset;
                        }
                        if (charset2 == null) {
                            charset2 = Charsets.UTF_8;
                            Pattern pattern2 = MediaType.TYPE_SUBTYPE;
                            String str4 = mediaType + "; charset=utf-8";
                            Intrinsics.checkNotNullParameter(str4, "<this>");
                            try {
                                mediaType = Okio.get(str4);
                            } catch (IllegalArgumentException unused2) {
                                mediaType = null;
                            }
                        }
                    }
                    str = null;
                    if (str != null) {
                    }
                    if (charset2 == null) {
                    }
                }
                final byte[] bytes = "{\"trashed\":true}".getBytes(charset2);
                Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                final int length = bytes.length;
                Util.checkOffsetAndCount(bytes.length, 0, length);
                builder.method("PATCH", new ImageLoaders() { // from class: okhttp3.RequestBody$Companion$toRequestBody$2
                    @Override // coil.ImageLoaders
                    public final long contentLength() {
                        return length;
                    }

                    @Override // coil.ImageLoaders
                    public final MediaType contentType() {
                        return MediaType.this;
                    }

                    @Override // coil.ImageLoaders
                    public final void writeTo(RealBufferedSink realBufferedSink) {
                        byte[] bArr = bytes;
                        if (realBufferedSink.closed) {
                            throw new IllegalStateException("closed");
                        }
                        realBufferedSink.bufferField.write(bArr, i2, length);
                        realBufferedSink.emitCompleteSegments();
                    }
                });
                builder.header("Authorization", "Bearer " + str3);
                builder.header("Accept", "application/json");
                DriveAPI driveAPI = this.this$0;
                builder.header("User-Agent", driveAPI.userAgent);
                Request build = builder.build();
                OkHttpClient okHttpClient = driveAPI.client;
                this.label = 1;
                fetch = DriveAPI.fetch(okHttpClient, build, this);
                if (fetch == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                fetch = obj;
            }
            DriveAPI.Fetched fetched = (DriveAPI.Fetched) fetch;
            int i4 = fetched.status;
            if ((200 <= i4 && i4 < 300) || i4 == 404) {
                return Unit.INSTANCE;
            }
            if (i4 == 401) {
                throw DriveError.Unauthorized.INSTANCE;
            }
            SynchronizedLazyImpl synchronizedLazyImpl = DriveAPI.sharedClient$delegate;
            byte[] bArr = fetched.body;
            ErrorEnvelope decodeError = CloseableKt.decodeError(bArr);
            String str5 = (decodeError == null || (body2 = decodeError.error) == null || (list = body2.errors) == null || (detail = (ErrorEnvelope.Detail) CollectionsKt.firstOrNull(list)) == null) ? null : detail.reason;
            if (str5 == null) {
                str5 = "";
            }
            if (decodeError != null && (body = decodeError.error) != null) {
                str2 = body.message;
            }
            String lowerCase = (str2 != null ? str2 : "").toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (str5.equals("insufficientFilePermissions") || str5.equals("appNotAuthorizedToFile") || StringsKt.contains(lowerCase, "sufficient permissions for this file", false)) {
                throw new DriveError.Api("This song belongs to someone else in Google Drive, so only they can delete it.");
            }
            if (str5.equals("insufficientPermissions") || StringsKt.contains(lowerCase, "insufficient authentication scopes", false)) {
                throw new DriveError.Api("Sonora isn't allowed to delete from Google Drive yet. Switch on “Allow deleting from Drive” on the Google Drive screen.");
            }
            throw CloseableKt.apiError(fetched.status, bArr);
        } catch (IOException e) {
            int i5 = DriveError.$r8$clinit;
            throw Bitmaps.fromNetworkError(e);
        }
    }
}
