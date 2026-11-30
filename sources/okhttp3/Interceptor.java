package okhttp3;

import okhttp3.internal.http.RealInterceptorChain;

/* loaded from: classes.dex */
public interface Interceptor {
    Response intercept(RealInterceptorChain realInterceptorChain);
}
