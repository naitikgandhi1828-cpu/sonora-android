package com.google.android.gms.common.api;

/* loaded from: classes.dex */
public class ApiException extends Exception {
    public final Status mStatus;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ApiException(Status status) {
        super(r0 + ": " + (r1 == null ? "" : r1));
        int i = status.zzb;
        String str = status.zzc;
        this.mStatus = status;
    }
}
