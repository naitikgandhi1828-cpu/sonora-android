package com.sonora.player.drive;

import kotlin.text.StringsKt;

/* loaded from: classes.dex */
public final class DriveDiskError extends Exception {
    /* JADX WARN: Code restructure failed: missing block: B:5:0x000a, code lost:
    
        if (r2 == null) goto L8;
     */
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DriveDiskError(String str, Exception exc) {
        super(str, exc);
        if (str != null) {
            str = StringsKt.isBlank(str) ? null : str;
        }
        str = "Couldn't save the file on this phone.";
    }
}
