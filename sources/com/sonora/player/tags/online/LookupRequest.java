package com.sonora.player.tags.online;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.EmptyMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LookupRequest {
    public final Map headers;
    public final boolean shared;
    public final double timeout;
    public final String url;

    public LookupRequest(String url, double d, Map headers, boolean z) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.url = url;
        this.timeout = d;
        this.headers = headers;
        this.shared = z;
    }

    public /* synthetic */ LookupRequest(String str, double d, LinkedHashMap linkedHashMap, boolean z, int i) {
        this(str, d, (i & 4) != 0 ? EmptyMap.INSTANCE : linkedHashMap, (i & 8) != 0 ? false : z);
    }
}
