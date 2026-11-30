package okhttp3.internal.connection;

import com.google.android.gms.tasks.zzw;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.RealInterceptorChain;

/* loaded from: classes.dex */
public final class ConnectInterceptor implements Interceptor {
    public static final ConnectInterceptor INSTANCE = new ConnectInterceptor();

    @Override // okhttp3.Interceptor
    public final Response intercept(RealInterceptorChain realInterceptorChain) {
        RealCall call = (RealCall) realInterceptorChain.call;
        call.getClass();
        synchronized (call) {
            try {
                if (!call.expectMoreExchanges) {
                    throw new IllegalStateException("released");
                }
                if (call.responseBodyOpen) {
                    throw new IllegalStateException("Check failed.");
                }
                if (call.requestBodyOpen) {
                    throw new IllegalStateException("Check failed.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ExchangeFinder finder = call.exchangeFinder;
        Intrinsics.checkNotNull(finder);
        OkHttpClient client = call.client;
        Intrinsics.checkNotNullParameter(client, "client");
        try {
            ExchangeCodec newCodec$okhttp = finder.findHealthyConnection(realInterceptorChain.connectTimeoutMillis, realInterceptorChain.readTimeoutMillis, realInterceptorChain.writeTimeoutMillis, client.retryOnConnectionFailure, !Intrinsics.areEqual((String) ((Request) realInterceptorChain.request).method, "GET")).newCodec$okhttp(client, realInterceptorChain);
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(finder, "finder");
            zzw zzwVar = new zzw();
            zzwVar.zza = call;
            zzwVar.zze = finder;
            zzwVar.zzb = newCodec$okhttp;
            zzwVar.zzf = newCodec$okhttp.getConnection();
            call.interceptorScopedExchange = zzwVar;
            call.exchange = zzwVar;
            synchronized (call) {
                call.requestBodyOpen = true;
                call.responseBodyOpen = true;
            }
            if (call.canceled) {
                throw new IOException("Canceled");
            }
            return RealInterceptorChain.copy$okhttp$default(realInterceptorChain, 0, zzwVar, null, 61).proceed((Request) realInterceptorChain.request);
        } catch (IOException e) {
            finder.trackFailure(e);
            throw new RouteException(e);
        } catch (RouteException e2) {
            finder.trackFailure(e2.lastConnectException);
            throw e2;
        }
    }
}
