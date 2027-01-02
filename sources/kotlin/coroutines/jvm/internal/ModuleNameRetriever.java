package kotlin.coroutines.jvm.internal;

import okhttp3.internal.platform.android.CloseGuard;

/* loaded from: classes.dex */
public abstract class ModuleNameRetriever {
    public static CloseGuard cache;
    public static final CloseGuard notOnJava9 = new CloseGuard(null, null, null);
}
