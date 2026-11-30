package com.sonora.player.drive;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import coil.ImageLoaders;
import coil.decode.BitmapFactoryDecoder$$ExternalSyntheticLambda0;
import coil.disk.DiskLruCache$$ExternalSyntheticLambda0;
import coil.network.HttpException;
import coil.util.Bitmaps;
import com.sonora.player.App$$ExternalSyntheticLambda0;
import com.sonora.player.App$$ExternalSyntheticLambda3;
import com.sonora.player.drive.About;
import com.sonora.player.drive.DriveError;
import com.sonora.player.drive.ErrorEnvelope;
import com.sonora.player.library.AudioFormats;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.time.DurationKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.JobKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonImpl;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import okio.Okio;

/* loaded from: classes.dex */
public final class DriveAPI {
    public static final JsonImpl json;
    public static final MediaType jsonType;
    public static final SynchronizedLazyImpl sharedClient$delegate;
    public final String apiBase;
    public final List busyRetryDelaysMs;
    public final OkHttpClient client;
    public final SynchronizedLazyImpl downloadClient$delegate;
    public final File stagingFolder;
    public final GoogleDriveAuth tokens;
    public final String userAgent;
    public final Function1 wifiOnlyClient;

    public final class DownloadAnswer {
        public final byte[] errorBody;
        public final int status;

        public DownloadAnswer(int i, byte[] bArr) {
            this.status = i;
            this.errorBody = bArr;
        }
    }

    public final class Fetched {
        public final byte[] body;
        public final Long retryAfterMs;
        public final int status;

        public Fetched(int i, byte[] bArr, Long l) {
            this.status = i;
            this.body = bArr;
            this.retryAfterMs = l;
        }
    }

    static {
        int i = 8;
        sharedClient$delegate = ResultKt.lazy(new App$$ExternalSyntheticLambda3(i));
        Pattern pattern = MediaType.TYPE_SUBTYPE;
        jsonType = Okio.get("application/json");
        json = DurationKt.Json$default(new App$$ExternalSyntheticLambda0(i));
    }

    public DriveAPI(GoogleDriveAuth googleDriveAuth, File file, DiskLruCache$$ExternalSyntheticLambda0 diskLruCache$$ExternalSyntheticLambda0) {
        OkHttpClient client = (OkHttpClient) sharedClient$delegate.getValue();
        List listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Long[]{1000L, 2000L});
        Intrinsics.checkNotNullParameter(client, "client");
        this.tokens = googleDriveAuth;
        this.stagingFolder = file;
        this.client = client;
        this.apiBase = "https://www.googleapis.com/drive/v3";
        this.wifiOnlyClient = diskLruCache$$ExternalSyntheticLambda0;
        this.busyRetryDelaysMs = listOf;
        this.userAgent = "Sonora/1.9 ( offline music player )";
        this.downloadClient$delegate = ResultKt.lazy(new BitmapFactoryDecoder$$ExternalSyntheticLambda0(2, this));
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ba, code lost:
    
        if (r8.equals("rateLimitExceeded") == false) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Type inference failed for: r6v0, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x00e2 -> B:11:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable access$fetchPatiently(DriveAPI driveAPI, Request request, ContinuationImpl continuationImpl) {
        DriveAPI$fetchPatiently$1 driveAPI$fetchPatiently$1;
        int i;
        int i2;
        int i3;
        DriveAPI driveAPI2;
        Fetched fetched;
        int i4;
        ?? r6;
        Long l;
        ErrorEnvelope.Body body;
        List list;
        ErrorEnvelope.Detail detail;
        Object fetch;
        driveAPI.getClass();
        if (continuationImpl instanceof DriveAPI$fetchPatiently$1) {
            driveAPI$fetchPatiently$1 = (DriveAPI$fetchPatiently$1) continuationImpl;
            int i5 = driveAPI$fetchPatiently$1.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                driveAPI$fetchPatiently$1.label = i5 - Integer.MIN_VALUE;
                Object obj = driveAPI$fetchPatiently$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = driveAPI$fetchPatiently$1.label;
                if (i == 0) {
                    if (i == 1) {
                        i3 = driveAPI$fetchPatiently$1.I$0;
                        request = driveAPI$fetchPatiently$1.L$1;
                        driveAPI2 = driveAPI$fetchPatiently$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            fetched = (Fetched) obj;
                            i4 = fetched.status;
                            r6 = fetched.body;
                            if (200 > i4) {
                            }
                            l = (Long) CollectionsKt.getOrNull(i3, driveAPI2.busyRetryDelaysMs);
                            int i6 = fetched.status;
                            if (l != null) {
                            }
                            throw CloseableKt.apiError(i6, r6);
                        } catch (IOException e) {
                            int i7 = DriveError.$r8$clinit;
                            throw Bitmaps.fromNetworkError(e);
                        }
                    }
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i8 = driveAPI$fetchPatiently$1.I$0;
                    request = driveAPI$fetchPatiently$1.L$1;
                    driveAPI2 = driveAPI$fetchPatiently$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    i2 = i8;
                    driveAPI = driveAPI2;
                    OkHttpClient okHttpClient = driveAPI.client;
                    driveAPI$fetchPatiently$1.L$0 = driveAPI;
                    driveAPI$fetchPatiently$1.L$1 = request;
                    driveAPI$fetchPatiently$1.I$0 = i2;
                    driveAPI$fetchPatiently$1.label = 1;
                    fetch = fetch(okHttpClient, request, driveAPI$fetchPatiently$1);
                    if (fetch == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    driveAPI2 = driveAPI;
                    i3 = i2;
                    obj = fetch;
                    fetched = (Fetched) obj;
                    i4 = fetched.status;
                    r6 = fetched.body;
                    if (200 > i4 && i4 < 300) {
                        return r6;
                    }
                    l = (Long) CollectionsKt.getOrNull(i3, driveAPI2.busyRetryDelaysMs);
                    int i62 = fetched.status;
                    if (l != null) {
                        if (i62 != 429 && i62 < 500) {
                            if (i62 == 403) {
                                ErrorEnvelope decodeError = CloseableKt.decodeError(r6);
                                String str = (decodeError == null || (body = decodeError.error) == null || (list = body.errors) == null || (detail = (ErrorEnvelope.Detail) CollectionsKt.firstOrNull(list)) == null) ? null : detail.reason;
                                if (str == null) {
                                    str = "";
                                }
                                if (!str.equals("userRateLimitExceeded")) {
                                }
                            }
                        }
                        i8 = i3 + 1;
                        long longValue = l.longValue();
                        Long l2 = fetched.retryAfterMs;
                        long max = Math.max(longValue, Math.min(l2 != null ? l2.longValue() : 0L, 5000L));
                        driveAPI$fetchPatiently$1.L$0 = driveAPI2;
                        driveAPI$fetchPatiently$1.L$1 = request;
                        driveAPI$fetchPatiently$1.I$0 = i8;
                        driveAPI$fetchPatiently$1.label = 2;
                        if (JobKt.delay(max, driveAPI$fetchPatiently$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        i2 = i8;
                        driveAPI = driveAPI2;
                        OkHttpClient okHttpClient2 = driveAPI.client;
                        driveAPI$fetchPatiently$1.L$0 = driveAPI;
                        driveAPI$fetchPatiently$1.L$1 = request;
                        driveAPI$fetchPatiently$1.I$0 = i2;
                        driveAPI$fetchPatiently$1.label = 1;
                        fetch = fetch(okHttpClient2, request, driveAPI$fetchPatiently$1);
                        if (fetch == coroutineSingletons) {
                        }
                    }
                    throw CloseableKt.apiError(i62, r6);
                }
                ResultKt.throwOnFailure(obj);
                i2 = 0;
                OkHttpClient okHttpClient22 = driveAPI.client;
                driveAPI$fetchPatiently$1.L$0 = driveAPI;
                driveAPI$fetchPatiently$1.L$1 = request;
                driveAPI$fetchPatiently$1.I$0 = i2;
                driveAPI$fetchPatiently$1.label = 1;
                fetch = fetch(okHttpClient22, request, driveAPI$fetchPatiently$1);
                if (fetch == coroutineSingletons) {
                }
            }
        }
        driveAPI$fetchPatiently$1 = new DriveAPI$fetchPatiently$1(driveAPI, continuationImpl);
        Object obj2 = driveAPI$fetchPatiently$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = driveAPI$fetchPatiently$1.label;
        if (i == 0) {
        }
    }

    public static final void access$writeBody(DriveAPI driveAPI, InputStream inputStream, File file, Function1 function1) {
        byte[] bArr;
        long j;
        long j2;
        try {
            driveAPI.stagingFolder.mkdirs();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                bArr = new byte[65536];
                j = 0;
                j2 = 0;
            } finally {
            }
            while (true) {
                int read = inputStream.read(bArr);
                if (read < 0) {
                    try {
                        fileOutputStream.flush();
                        CloseableKt.closeFinally(fileOutputStream, null);
                        return;
                    } catch (IOException e) {
                        throw new DriveDiskError(e.getMessage(), e);
                    }
                }
                try {
                    fileOutputStream.write(bArr, 0, read);
                    j += read;
                    long nanoTime = System.nanoTime();
                    if (j2 == 0 || nanoTime - j2 >= 300000000) {
                        function1.invoke(Long.valueOf(j));
                        j2 = nanoTime;
                    }
                } catch (IOException e2) {
                    throw new DriveDiskError(e2.getMessage(), e2);
                }
            }
        } catch (Exception e3) {
            throw new DriveDiskError(e3.getMessage(), e3);
        }
    }

    public static Object fetch(OkHttpClient okHttpClient, Request request, ContinuationImpl continuationImpl) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, ImageLoaders.intercepted(continuationImpl));
        cancellableContinuationImpl.initCancellability();
        RealCall newCall = okHttpClient.newCall(request);
        int i = 0;
        cancellableContinuationImpl.invokeOnCancellation(new DriveAPI$fetch$2$1(newCall, i));
        newCall.enqueue(new DriveAPI$fetch$2$2(cancellableContinuationImpl, i));
        return cancellableContinuationImpl.getResult();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object account(ContinuationImpl continuationImpl) {
        DriveAPI$account$1 driveAPI$account$1;
        int i;
        if (continuationImpl instanceof DriveAPI$account$1) {
            driveAPI$account$1 = (DriveAPI$account$1) continuationImpl;
            int i2 = driveAPI$account$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                driveAPI$account$1.label = i2 - Integer.MIN_VALUE;
                Object obj = driveAPI$account$1.result;
                Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = driveAPI$account$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    HttpUrl url = url("/about", new App$$ExternalSyntheticLambda0(11));
                    KSerializer serializer = About.Companion.serializer();
                    driveAPI$account$1.label = 1;
                    obj = withToken(new DriveAPI$getJSON$2(url, this, serializer, null), driveAPI$account$1);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                About.User user = ((About) obj).user;
                return new DriveAccount(user == null ? user.emailAddress : null, user != null ? user.displayName : null);
            }
        }
        driveAPI$account$1 = new DriveAPI$account$1(this, continuationImpl);
        Object obj3 = driveAPI$account$1.result;
        Object obj22 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = driveAPI$account$1.label;
        if (i != 0) {
        }
        About.User user2 = ((About) obj3).user;
        return new DriveAccount(user2 == null ? user2.emailAddress : null, user2 != null ? user2.displayName : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x00ba A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0267 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0227  */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v16, types: [com.sonora.player.drive.DriveItem, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:135:0x00bb -> B:10:0x00c2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object list(DriveFolderRef driveFolderRef, ContinuationImpl continuationImpl) {
        DriveAPI$list$1 driveAPI$list$1;
        DriveAPI driveAPI;
        int i;
        String m;
        ArrayList arrayList;
        LinkedHashSet linkedHashSet;
        String str;
        int i2;
        String str2;
        Object withToken;
        int i3;
        DriveAPI$list$1 driveAPI$list$12;
        DriveAPI driveAPI2;
        CoroutineSingletons coroutineSingletons;
        ?? r8;
        String m2;
        String str3;
        boolean z;
        Long longOrNull;
        String content;
        String str4;
        int i4 = 1;
        boolean z2 = false;
        boolean z3 = false;
        if (continuationImpl instanceof DriveAPI$list$1) {
            driveAPI$list$1 = (DriveAPI$list$1) continuationImpl;
            int i5 = driveAPI$list$1.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                driveAPI$list$1.label = i5 - Integer.MIN_VALUE;
                driveAPI = this;
                Object obj = driveAPI$list$1.result;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = driveAPI$list$1.label;
                Continuation continuation = null;
                Object obj2 = null;
                if (i == 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2 = driveAPI$list$1.I$0;
                    Set set = driveAPI$list$1.L$3;
                    ?? r7 = driveAPI$list$1.L$2;
                    String str5 = driveAPI$list$1.L$1;
                    DriveAPI driveAPI3 = driveAPI$list$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    LinkedHashSet linkedHashSet2 = set;
                    driveAPI = driveAPI3;
                    String str6 = str5;
                    ArrayList arrayList2 = r7;
                    FileList fileList = (FileList) obj;
                    List<DriveFile> list = fileList.files;
                    if (list == null) {
                        list = EmptyList.INSTANCE;
                    }
                    ?? r3 = z3;
                    Object obj3 = obj2;
                    for (DriveFile file : list) {
                        Intrinsics.checkNotNullParameter(file, "file");
                        String str7 = file.id;
                        Object obj4 = obj3;
                        if (str7 != null) {
                            String str8 = file.name;
                            obj4 = obj3;
                            if (str8 != null) {
                                String str9 = file.mimeType;
                                obj4 = obj3;
                                if (str9 != null) {
                                    obj4 = obj3;
                                    if (str7.length() != 0) {
                                        obj4 = obj3;
                                        if (str8.length() != 0) {
                                            if (str9.equals("application/vnd.google-apps.shortcut")) {
                                                DriveShortcut driveShortcut = file.shortcutDetails;
                                                str7 = driveShortcut != null ? driveShortcut.targetId : null;
                                                str9 = driveShortcut != null ? driveShortcut.targetMimeType : null;
                                                if (str7 != null && str7.length() != 0 && str9 != null) {
                                                    i3 = i4;
                                                }
                                                driveAPI$list$12 = driveAPI$list$1;
                                                driveAPI2 = driveAPI;
                                                coroutineSingletons = coroutineSingletons2;
                                                r8 = 0;
                                                if (r8 != 0 && linkedHashSet2.add(r8.id)) {
                                                    arrayList2.add(r8);
                                                }
                                                driveAPI$list$1 = driveAPI$list$12;
                                                driveAPI = driveAPI2;
                                                coroutineSingletons2 = coroutineSingletons;
                                                i4 = 1;
                                                r3 = 0;
                                                obj3 = null;
                                            } else {
                                                i3 = r3;
                                            }
                                            String str10 = str7;
                                            if (str9.equals("application/vnd.google-apps.folder")) {
                                                obj4 = new DriveItem(null, str10, str8, null, null, str8, true, false);
                                            } else {
                                                if (!StringsKt__StringsJVMKt.startsWith(str9, "application/vnd.google-apps", r3)) {
                                                    Object obj5 = DriveFileNames.mimeExtensions;
                                                    Locale locale = Locale.ROOT;
                                                    String lowerCase = str9.toLowerCase(locale);
                                                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                                    driveAPI$list$12 = driveAPI$list$1;
                                                    String lowerCase2 = DriveFileNames.pathExtension(str8).toLowerCase(locale);
                                                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                                                    driveAPI2 = driveAPI;
                                                    if (lowerCase2.length() <= 0 || !AudioFormats.isPlayable(lowerCase2)) {
                                                        int length = lowerCase2.length();
                                                        coroutineSingletons = coroutineSingletons2;
                                                        if (1 <= length && length < 6) {
                                                            int i6 = 0;
                                                            while (i6 < lowerCase2.length()) {
                                                                char charAt = lowerCase2.charAt(i6);
                                                                String str11 = lowerCase2;
                                                                if (('a' <= charAt && charAt < '{') || ('0' <= charAt && charAt < ':')) {
                                                                    i6++;
                                                                    lowerCase2 = str11;
                                                                }
                                                            }
                                                            m2 = null;
                                                            if (m2 == null) {
                                                                String pathExtension = DriveFileNames.pathExtension(str8);
                                                                Locale locale2 = Locale.ROOT;
                                                                String lowerCase3 = pathExtension.toLowerCase(locale2);
                                                                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                                                                String lowerCase4 = str9.toLowerCase(locale2);
                                                                Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                                                                if (StringsKt__StringsJVMKt.startsWith(lowerCase4, "video/", false) && DriveFileNames.videoExtensions.contains(lowerCase3)) {
                                                                    String deletingPathExtension = DriveFileNames.deletingPathExtension(str8);
                                                                    if (deletingPathExtension.length() == 0) {
                                                                        deletingPathExtension = "Untitled";
                                                                    }
                                                                    str4 = deletingPathExtension.concat(".m4a");
                                                                } else {
                                                                    str4 = null;
                                                                }
                                                                if (str4 != null) {
                                                                    str3 = str4;
                                                                    z = true;
                                                                }
                                                                r8 = 0;
                                                            } else {
                                                                str3 = m2;
                                                                z = false;
                                                            }
                                                            if (i3 != 0) {
                                                                longOrNull = null;
                                                            } else {
                                                                JsonElement jsonElement = file.size;
                                                                JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
                                                                longOrNull = (jsonPrimitive == null || (content = jsonPrimitive.getContent()) == null) ? null : StringsKt__StringsJVMKt.toLongOrNull(content);
                                                            }
                                                            r8 = new DriveItem(longOrNull, str10, str8, i3 != 0 ? null : file.modifiedTime, i3 != 0 ? null : file.md5Checksum, str3, false, z);
                                                        }
                                                        String str12 = (String) DriveFileNames.mimeExtensions.get(lowerCase);
                                                        if (str12 != null && AudioFormats.isPlayable(str12)) {
                                                            m2 = ErrorCode$EnumUnboxingLocalUtility.m(str8, ".", str12);
                                                            if (m2 == null) {
                                                            }
                                                            if (i3 != 0) {
                                                            }
                                                            r8 = new DriveItem(longOrNull, str10, str8, i3 != 0 ? null : file.modifiedTime, i3 != 0 ? null : file.md5Checksum, str3, false, z);
                                                        }
                                                        m2 = null;
                                                        if (m2 == null) {
                                                        }
                                                        if (i3 != 0) {
                                                        }
                                                        r8 = new DriveItem(longOrNull, str10, str8, i3 != 0 ? null : file.modifiedTime, i3 != 0 ? null : file.md5Checksum, str3, false, z);
                                                    } else if (StringsKt__StringsJVMKt.startsWith(lowerCase, "video/", false) && DriveFileNames.videoExtensions.contains(lowerCase2)) {
                                                        coroutineSingletons = coroutineSingletons2;
                                                        m2 = null;
                                                        if (m2 == null) {
                                                        }
                                                        if (i3 != 0) {
                                                        }
                                                        r8 = new DriveItem(longOrNull, str10, str8, i3 != 0 ? null : file.modifiedTime, i3 != 0 ? null : file.md5Checksum, str3, false, z);
                                                    } else {
                                                        coroutineSingletons = coroutineSingletons2;
                                                        m2 = str8;
                                                        if (m2 == null) {
                                                        }
                                                        if (i3 != 0) {
                                                        }
                                                        r8 = new DriveItem(longOrNull, str10, str8, i3 != 0 ? null : file.modifiedTime, i3 != 0 ? null : file.md5Checksum, str3, false, z);
                                                    }
                                                    if (r8 != 0) {
                                                        arrayList2.add(r8);
                                                    }
                                                    driveAPI$list$1 = driveAPI$list$12;
                                                    driveAPI = driveAPI2;
                                                    coroutineSingletons2 = coroutineSingletons;
                                                    i4 = 1;
                                                    r3 = 0;
                                                    obj3 = null;
                                                }
                                                driveAPI$list$12 = driveAPI$list$1;
                                                driveAPI2 = driveAPI;
                                                coroutineSingletons = coroutineSingletons2;
                                                r8 = 0;
                                                if (r8 != 0) {
                                                }
                                                driveAPI$list$1 = driveAPI$list$12;
                                                driveAPI = driveAPI2;
                                                coroutineSingletons2 = coroutineSingletons;
                                                i4 = 1;
                                                r3 = 0;
                                                obj3 = null;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        driveAPI$list$12 = driveAPI$list$1;
                        driveAPI2 = driveAPI;
                        coroutineSingletons = coroutineSingletons2;
                        r8 = obj4;
                        if (r8 != 0) {
                        }
                        driveAPI$list$1 = driveAPI$list$12;
                        driveAPI = driveAPI2;
                        coroutineSingletons2 = coroutineSingletons;
                        i4 = 1;
                        r3 = 0;
                        obj3 = null;
                    }
                    DriveAPI$list$1 driveAPI$list$13 = driveAPI$list$1;
                    DriveAPI driveAPI4 = driveAPI;
                    CoroutineSingletons coroutineSingletons3 = coroutineSingletons2;
                    String str13 = fileList.nextPageToken;
                    if (str13 != null || str13.length() <= 0) {
                        str13 = null;
                    }
                    i4 = 1;
                    i2++;
                    if (str13 != null || i2 >= 200) {
                        int i7 = 0;
                        return CollectionsKt.sortedWith(arrayList2, new DriveAPI$$ExternalSyntheticLambda5(i7, new DriveAPI$$ExternalSyntheticLambda4(i7, new DriveNameOrder())));
                    }
                    driveAPI$list$1 = driveAPI$list$13;
                    driveAPI = driveAPI4;
                    coroutineSingletons2 = coroutineSingletons3;
                    z2 = false;
                    continuation = null;
                    String str14 = str6;
                    str2 = str13;
                    arrayList = arrayList2;
                    linkedHashSet = linkedHashSet2;
                    str = str14;
                    CoroutineContext coroutineContext = driveAPI$list$1._context;
                    Intrinsics.checkNotNull(coroutineContext);
                    JobKt.ensureActive(coroutineContext);
                    HttpUrl url = driveAPI.url("/files", new DriveAPI$$ExternalSyntheticLambda3(z2 ? 1 : 0, str, str2));
                    KSerializer serializer = FileList.Companion.serializer();
                    driveAPI$list$1.L$0 = driveAPI;
                    driveAPI$list$1.L$1 = str;
                    driveAPI$list$1.L$2 = arrayList;
                    driveAPI$list$1.L$3 = linkedHashSet;
                    driveAPI$list$1.I$0 = i2;
                    driveAPI$list$1.label = i4;
                    withToken = driveAPI.withToken(new DriveAPI$getJSON$2(url, driveAPI, serializer, continuation), driveAPI$list$1);
                    if (withToken != coroutineSingletons2) {
                        return coroutineSingletons2;
                    }
                    LinkedHashSet linkedHashSet3 = linkedHashSet;
                    arrayList2 = arrayList;
                    obj = withToken;
                    str6 = str;
                    linkedHashSet2 = linkedHashSet3;
                    z3 = z2;
                    obj2 = continuation;
                    FileList fileList2 = (FileList) obj;
                    List<DriveFile> list2 = fileList2.files;
                    if (list2 == null) {
                    }
                    ?? r32 = z3;
                    Object obj32 = obj2;
                    while (r11.hasNext()) {
                    }
                    DriveAPI$list$1 driveAPI$list$132 = driveAPI$list$1;
                    DriveAPI driveAPI42 = driveAPI;
                    CoroutineSingletons coroutineSingletons32 = coroutineSingletons2;
                    String str132 = fileList2.nextPageToken;
                    if (str132 != null) {
                    }
                    str132 = null;
                    i4 = 1;
                    i2++;
                    if (str132 != null) {
                    }
                    int i72 = 0;
                    return CollectionsKt.sortedWith(arrayList2, new DriveAPI$$ExternalSyntheticLambda5(i72, new DriveAPI$$ExternalSyntheticLambda4(i72, new DriveNameOrder())));
                }
                ResultKt.throwOnFailure(obj);
                int ordinal = driveFolderRef.kind.ordinal();
                if (ordinal == 0) {
                    m = Scale$$ExternalSyntheticOutline0.m("'", StringsKt__StringsJVMKt.replace(StringsKt__StringsJVMKt.replace(driveFolderRef.id, "\\", "\\\\", false), "'", "\\'", false), "' in parents and trashed=false");
                } else {
                    if (ordinal != 1) {
                        throw new HttpException();
                    }
                    m = "sharedWithMe and trashed=false";
                }
                arrayList = new ArrayList();
                linkedHashSet = new LinkedHashSet();
                str = m;
                i2 = 0;
                str2 = null;
                CoroutineContext coroutineContext2 = driveAPI$list$1._context;
                Intrinsics.checkNotNull(coroutineContext2);
                JobKt.ensureActive(coroutineContext2);
                HttpUrl url2 = driveAPI.url("/files", new DriveAPI$$ExternalSyntheticLambda3(z2 ? 1 : 0, str, str2));
                KSerializer serializer2 = FileList.Companion.serializer();
                driveAPI$list$1.L$0 = driveAPI;
                driveAPI$list$1.L$1 = str;
                driveAPI$list$1.L$2 = arrayList;
                driveAPI$list$1.L$3 = linkedHashSet;
                driveAPI$list$1.I$0 = i2;
                driveAPI$list$1.label = i4;
                withToken = driveAPI.withToken(new DriveAPI$getJSON$2(url2, driveAPI, serializer2, continuation), driveAPI$list$1);
                if (withToken != coroutineSingletons2) {
                }
            }
        }
        driveAPI = this;
        driveAPI$list$1 = new DriveAPI$list$1(driveAPI, continuationImpl);
        Object obj6 = driveAPI$list$1.result;
        CoroutineSingletons coroutineSingletons22 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = driveAPI$list$1.label;
        Continuation continuation2 = null;
        Object obj22 = null;
        if (i == 0) {
        }
    }

    public final HttpUrl url(String str, Function1 function1) {
        String str2 = this.apiBase + str;
        Intrinsics.checkNotNullParameter(str2, "<this>");
        HttpUrl httpUrl = null;
        try {
            HttpUrl.Builder builder = new HttpUrl.Builder();
            builder.parse$okhttp(null, str2);
            httpUrl = builder.build();
        } catch (IllegalArgumentException unused) {
        }
        if (httpUrl == null) {
            throw DriveError.BadResponse.INSTANCE;
        }
        HttpUrl.Builder newBuilder = httpUrl.newBuilder();
        function1.invoke(newBuilder);
        return newBuilder.build();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|(1:(2:(1:(1:(1:12)(2:15|16))(3:17|18|(1:20)))(3:21|22|23)|13)(1:30))(2:38|(1:40))|31|32|33|(1:35)(1:13)))|41|6|(0)(0)|31|32|33|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a0, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0086, code lost:
    
        r2 = r8;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ac A[PHI: r10
      0x00ac: PHI (r10v12 java.lang.Object) = (r10v7 java.lang.Object), (r10v11 java.lang.Object), (r10v1 java.lang.Object), (r10v1 java.lang.Object) binds: [B:34:0x0083, B:19:0x00a9, B:23:0x004a, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00ab A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object withToken(Function2 function2, ContinuationImpl continuationImpl) {
        DriveAPI$withToken$1 driveAPI$withToken$1;
        int i;
        String str;
        Function2 function22;
        if (continuationImpl instanceof DriveAPI$withToken$1) {
            driveAPI$withToken$1 = (DriveAPI$withToken$1) continuationImpl;
            int i2 = driveAPI$withToken$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                driveAPI$withToken$1.label = i2 - Integer.MIN_VALUE;
                Object obj = driveAPI$withToken$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = driveAPI$withToken$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    driveAPI$withToken$1.L$0 = this;
                    driveAPI$withToken$1.L$1 = function2;
                    driveAPI$withToken$1.label = 1;
                    GoogleDriveAuth googleDriveAuth = this.tokens;
                    googleDriveAuth.getClass();
                    obj = GoogleDriveAuth.onMain(new GoogleDriveAuth$accessToken$2(googleDriveAuth, null), driveAPI$withToken$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            String str2 = driveAPI$withToken$1.L$2;
                            function2 = driveAPI$withToken$1.L$1;
                            DriveAPI driveAPI = (DriveAPI) driveAPI$withToken$1.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                            } catch (DriveError.Unauthorized unused) {
                                str = str2;
                                function22 = function2;
                                GoogleDriveAuth googleDriveAuth2 = driveAPI.tokens;
                                driveAPI$withToken$1.L$0 = function22;
                                driveAPI$withToken$1.L$1 = null;
                                driveAPI$withToken$1.L$2 = null;
                                driveAPI$withToken$1.label = 3;
                                googleDriveAuth2.getClass();
                                obj = GoogleDriveAuth.onMain(new GoogleDriveAuth$refreshedToken$2(googleDriveAuth2, str, null), driveAPI$withToken$1);
                                if (obj == coroutineSingletons) {
                                }
                                driveAPI$withToken$1.L$0 = null;
                                driveAPI$withToken$1.label = 4;
                                obj = function22.invoke(obj, driveAPI$withToken$1);
                                if (obj == coroutineSingletons) {
                                }
                            }
                        } else if (i == 3) {
                            function22 = (Function2) driveAPI$withToken$1.L$0;
                            ResultKt.throwOnFailure(obj);
                            driveAPI$withToken$1.L$0 = null;
                            driveAPI$withToken$1.label = 4;
                            obj = function22.invoke(obj, driveAPI$withToken$1);
                            if (obj == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } else {
                            if (i != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                    }
                    function2 = driveAPI$withToken$1.L$1;
                    this = (DriveAPI) driveAPI$withToken$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                str = (String) obj;
                driveAPI$withToken$1.L$0 = this;
                driveAPI$withToken$1.L$1 = function2;
                driveAPI$withToken$1.L$2 = str;
                driveAPI$withToken$1.label = 2;
                obj = function2.invoke(str, driveAPI$withToken$1);
                return obj != coroutineSingletons ? coroutineSingletons : obj;
            }
        }
        driveAPI$withToken$1 = new DriveAPI$withToken$1(this, continuationImpl);
        Object obj2 = driveAPI$withToken$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = driveAPI$withToken$1.label;
        if (i != 0) {
        }
        str = (String) obj2;
        driveAPI$withToken$1.L$0 = this;
        driveAPI$withToken$1.L$1 = function2;
        driveAPI$withToken$1.L$2 = str;
        driveAPI$withToken$1.label = 2;
        obj2 = function2.invoke(str, driveAPI$withToken$1);
        if (obj2 != coroutineSingletons2) {
        }
    }
}
