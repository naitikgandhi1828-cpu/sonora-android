package com.sonora.player.drive;

import coil.ImageLoaders;
import com.google.android.gms.auth.api.identity.AuthorizationResult;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.FormBody;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealCall;

/* loaded from: classes.dex */
public final class GoogleDriveAuth$signOut$2$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ String $email;
    public final /* synthetic */ boolean $full;
    public final /* synthetic */ String $token;
    public int label;
    public final /* synthetic */ GoogleDriveAuth this$0;

    /* renamed from: com.sonora.player.drive.GoogleDriveAuth$signOut$2$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ String $email;
        public final /* synthetic */ boolean $full;
        public final /* synthetic */ String $token;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ GoogleDriveAuth this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, GoogleDriveAuth googleDriveAuth, boolean z, String str2, Continuation continuation) {
            super(2, continuation);
            this.$token = str;
            this.this$0 = googleDriveAuth;
            this.$full = z;
            this.$email = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$token, this.this$0, this.$full, this.$email, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x014b  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x014e A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:38:0x012f  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x0132 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object createFailure;
            String str;
            Object result;
            Object withContext;
            Object authorizeOnce;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            GoogleDriveAuth googleDriveAuth = this.this$0;
            try {
            } catch (Throwable th) {
                createFailure = ResultKt.createFailure(th);
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                str = this.$token;
                if (str == null) {
                    String str2 = this.$email;
                    String str3 = this.$full ? "https://www.googleapis.com/auth/drive" : "https://www.googleapis.com/auth/drive.readonly";
                    this.label = 1;
                    authorizeOnce = googleDriveAuth.authorizeOnce(str3, str2, this);
                    if (authorizeOnce == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                if (str != null && str.length() != 0) {
                    this.L$0 = str;
                    this.label = 2;
                    googleDriveAuth.getClass();
                    Request.Builder builder = new Request.Builder();
                    builder.url("https://oauth2.googleapis.com/revoke");
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList.add(HttpUrl.Companion.canonicalize$okhttp$default("token", 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, false, null, 91));
                    arrayList2.add(HttpUrl.Companion.canonicalize$okhttp$default(str, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, false, null, 91));
                    builder.method("POST", new FormBody(arrayList, arrayList2));
                    SynchronizedLazyImpl synchronizedLazyImpl = DriveAPI.sharedClient$delegate;
                    builder.header("User-Agent", "Sonora/1.9 ( offline music player )");
                    Request build = builder.build();
                    OkHttpClient.Builder newBuilder = googleDriveAuth.http.newBuilder();
                    TimeUnit unit2 = TimeUnit.SECONDS;
                    Intrinsics.checkNotNullParameter(unit2, "unit");
                    newBuilder.callTimeout = Util.checkDuration(15L, unit2);
                    RealCall newCall = new OkHttpClient(newBuilder).newCall(build);
                    CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, ImageLoaders.intercepted(this));
                    cancellableContinuationImpl.initCancellability();
                    cancellableContinuationImpl.invokeOnCancellation(new DriveAPI$fetch$2$1(newCall, 2));
                    newCall.enqueue(new DriveAPI$fetch$2$2(cancellableContinuationImpl, 1));
                    result = cancellableContinuationImpl.getResult();
                    if (result != coroutineSingletons) {
                        result = unit;
                    }
                    if (result == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    this.L$0 = null;
                    this.label = 3;
                    googleDriveAuth.getClass();
                    DefaultScheduler defaultScheduler = Dispatchers.Default;
                    withContext = JobKt.withContext(DefaultIoScheduler.INSTANCE, new GoogleDriveAuth$forgetInPlayServices$2(googleDriveAuth, str, null), this);
                    if (withContext != coroutineSingletons) {
                    }
                    if (withContext == coroutineSingletons) {
                    }
                }
            }
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ResultKt.throwOnFailure(obj);
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                this.L$0 = null;
                this.label = 3;
                googleDriveAuth.getClass();
                DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                withContext = JobKt.withContext(DefaultIoScheduler.INSTANCE, new GoogleDriveAuth$forgetInPlayServices$2(googleDriveAuth, str, null), this);
                if (withContext != coroutineSingletons) {
                    withContext = unit;
                }
                return withContext == coroutineSingletons ? coroutineSingletons : unit;
            }
            ResultKt.throwOnFailure(obj);
            authorizeOnce = obj;
            if (((AuthorizationResult) authorizeOnce).zbf != null) {
                authorizeOnce = null;
            }
            AuthorizationResult authorizationResult = (AuthorizationResult) authorizeOnce;
            createFailure = authorizationResult != null ? authorizationResult.zbb : null;
            if (createFailure instanceof Result.Failure) {
                createFailure = null;
            }
            str = (String) createFailure;
            if (str != null) {
                this.L$0 = str;
                this.label = 2;
                googleDriveAuth.getClass();
                Request.Builder builder2 = new Request.Builder();
                builder2.url("https://oauth2.googleapis.com/revoke");
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList22 = new ArrayList();
                arrayList3.add(HttpUrl.Companion.canonicalize$okhttp$default("token", 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, false, null, 91));
                arrayList22.add(HttpUrl.Companion.canonicalize$okhttp$default(str, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, false, null, 91));
                builder2.method("POST", new FormBody(arrayList3, arrayList22));
                SynchronizedLazyImpl synchronizedLazyImpl2 = DriveAPI.sharedClient$delegate;
                builder2.header("User-Agent", "Sonora/1.9 ( offline music player )");
                Request build2 = builder2.build();
                OkHttpClient.Builder newBuilder2 = googleDriveAuth.http.newBuilder();
                TimeUnit unit22 = TimeUnit.SECONDS;
                Intrinsics.checkNotNullParameter(unit22, "unit");
                newBuilder2.callTimeout = Util.checkDuration(15L, unit22);
                RealCall newCall2 = new OkHttpClient(newBuilder2).newCall(build2);
                CancellableContinuationImpl cancellableContinuationImpl2 = new CancellableContinuationImpl(1, ImageLoaders.intercepted(this));
                cancellableContinuationImpl2.initCancellability();
                cancellableContinuationImpl2.invokeOnCancellation(new DriveAPI$fetch$2$1(newCall2, 2));
                newCall2.enqueue(new DriveAPI$fetch$2$2(cancellableContinuationImpl2, 1));
                result = cancellableContinuationImpl2.getResult();
                if (result != coroutineSingletons) {
                }
                if (result == coroutineSingletons) {
                }
                this.L$0 = null;
                this.label = 3;
                googleDriveAuth.getClass();
                DefaultScheduler defaultScheduler22 = Dispatchers.Default;
                withContext = JobKt.withContext(DefaultIoScheduler.INSTANCE, new GoogleDriveAuth$forgetInPlayServices$2(googleDriveAuth, str, null), this);
                if (withContext != coroutineSingletons) {
                }
                if (withContext == coroutineSingletons) {
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleDriveAuth$signOut$2$1(String str, GoogleDriveAuth googleDriveAuth, boolean z, String str2, Continuation continuation) {
        super(2, continuation);
        this.$token = str;
        this.this$0 = googleDriveAuth;
        this.$full = z;
        this.$email = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GoogleDriveAuth$signOut$2$1(this.$token, this.this$0, this.$full, this.$email, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GoogleDriveAuth$signOut$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$token, this.this$0, this.$full, this.$email, null);
            this.label = 1;
            if (JobKt.withTimeoutOrNull(25000L, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
