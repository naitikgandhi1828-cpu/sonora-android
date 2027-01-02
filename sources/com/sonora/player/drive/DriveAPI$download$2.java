package com.sonora.player.drive;

import androidx.emoji2.text.MetadataRepo;
import coil.ImageLoaders;
import com.sonora.player.drive.DriveAPI;
import java.io.File;
import java.io.IOException;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealCall;

/* loaded from: classes.dex */
public final class DriveAPI$download$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ File $destination;
    public final /* synthetic */ Function1 $progress;
    public final /* synthetic */ HttpUrl $url;
    public final /* synthetic */ boolean $wifiOnly;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ DriveAPI this$0;

    /* renamed from: com.sonora.player.drive.DriveAPI$download$2$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ File $destination;
        public final /* synthetic */ File $staging;
        public final /* synthetic */ DriveAPI this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DriveAPI driveAPI, File file, File file2, Continuation continuation) {
            super(2, continuation);
            this.this$0 = driveAPI;
            this.$staging = file;
            this.$destination = file2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.$staging, this.$destination, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            File file = this.$destination;
            ResultKt.throwOnFailure(obj);
            File file2 = this.$staging;
            SynchronizedLazyImpl synchronizedLazyImpl = DriveAPI.sharedClient$delegate;
            try {
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                if (!file2.renameTo(file)) {
                    if (file.exists() && !file.delete()) {
                        throw new IOException("Couldn't replace “" + file.getName() + "”.");
                    }
                    if (!file2.renameTo(file)) {
                        try {
                            FilesKt.copyTo$default(file2, file);
                            file2.delete();
                        } catch (Exception e) {
                            file.delete();
                            throw e;
                        }
                    }
                }
                return new Long(file.length());
            } catch (DriveDiskError e2) {
                throw e2;
            } catch (Exception e3) {
                throw new DriveDiskError(e3.getMessage(), e3);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DriveAPI$download$2(boolean z, DriveAPI driveAPI, HttpUrl httpUrl, Function1 function1, File file, Continuation continuation) {
        super(2, continuation);
        this.$wifiOnly = z;
        this.this$0 = driveAPI;
        this.$url = httpUrl;
        this.$progress = function1;
        this.$destination = file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DriveAPI$download$2 driveAPI$download$2 = new DriveAPI$download$2(this.$wifiOnly, this.this$0, this.$url, this.$progress, this.$destination, continuation);
        driveAPI$download$2.L$0 = obj;
        return driveAPI$download$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DriveAPI$download$2) create((String) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OkHttpClient okHttpClient;
        File file;
        File file2;
        Function1 function1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        DriveAPI driveAPI = this.this$0;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            if (!this.$wifiOnly || (function1 = driveAPI.wifiOnlyClient) == null) {
                okHttpClient = (OkHttpClient) driveAPI.downloadClient$delegate.getValue();
            } else {
                OkHttpClient okHttpClient2 = (OkHttpClient) function1.invoke(driveAPI.client);
                if (okHttpClient2 == null) {
                    throw new DriveNoWifiException("No Wi-Fi connection.");
                }
                OkHttpClient.Builder newBuilder = okHttpClient2.newBuilder();
                TimeUnit unit = TimeUnit.SECONDS;
                Intrinsics.checkNotNullParameter(unit, "unit");
                newBuilder.readTimeout = Util.checkDuration(60L, unit);
                TimeUnit unit2 = TimeUnit.HOURS;
                Intrinsics.checkNotNullParameter(unit2, "unit");
                newBuilder.callTimeout = Util.checkDuration(2L, unit2);
                okHttpClient = new OkHttpClient(newBuilder);
            }
            Request.Builder builder = new Request.Builder();
            builder.url = this.$url;
            builder.method("GET", null);
            builder.header("Authorization", "Bearer " + str);
            builder.header("User-Agent", driveAPI.userAgent);
            Request build = builder.build();
            File file3 = new File(driveAPI.stagingFolder, UUID.randomUUID() + ".part");
            try {
                Function1 function12 = this.$progress;
                this.L$0 = file3;
                this.label = 1;
                try {
                    CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, ImageLoaders.intercepted(this));
                    cancellableContinuationImpl.initCancellability();
                    RealCall newCall = okHttpClient.newCall(build);
                    cancellableContinuationImpl.invokeOnCancellation(new DriveAPI$fetch$2$1(newCall, 1));
                    newCall.enqueue(new MetadataRepo(cancellableContinuationImpl, file3, driveAPI, function12));
                    obj = cancellableContinuationImpl.getResult();
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    file2 = file3;
                } catch (Throwable th) {
                    th = th;
                    file = file3;
                    file.delete();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                file = (File) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    long longValue = ((Number) obj).longValue();
                    file.delete();
                    return new Long(longValue);
                } catch (Throwable th3) {
                    th = th3;
                    file.delete();
                    throw th;
                }
            }
            file2 = (File) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th4) {
                th = th4;
                file = file2;
                file.delete();
                throw th;
            }
        }
        DriveAPI.DownloadAnswer downloadAnswer = (DriveAPI.DownloadAnswer) obj;
        int i2 = downloadAnswer.status;
        if (200 > i2 || i2 >= 300) {
            SynchronizedLazyImpl synchronizedLazyImpl = DriveAPI.sharedClient$delegate;
            throw CloseableKt.apiError(i2, downloadAnswer.errorBody);
        }
        try {
            CoroutineContext coroutineContext = this._context;
            Intrinsics.checkNotNull(coroutineContext);
            JobKt.ensureActive(coroutineContext);
            try {
                DefaultScheduler defaultScheduler = Dispatchers.Default;
                DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(driveAPI, file2, this.$destination, null);
                this.L$0 = file2;
                this.label = 2;
                obj = JobKt.withContext(defaultIoScheduler, anonymousClass1, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
                file = file2;
                long longValue2 = ((Number) obj).longValue();
                file.delete();
                return new Long(longValue2);
            } catch (Throwable th5) {
                th = th5;
                th = th;
                file = file2;
                file.delete();
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }
}
