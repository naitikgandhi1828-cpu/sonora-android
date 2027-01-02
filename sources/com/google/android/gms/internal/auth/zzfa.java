package com.google.android.gms.internal.auth;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public abstract class zzfa {
    public static final Charset zzb;
    public static final byte[] zzd;

    static {
        Charset.forName("US-ASCII");
        zzb = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        zzd = bArr;
        ByteBuffer.wrap(bArr);
    }
}
