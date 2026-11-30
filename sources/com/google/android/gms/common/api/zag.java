package com.google.android.gms.common.api;

import com.google.android.gms.common.api.internal.BasePendingResult;

/* loaded from: classes.dex */
public final class zag extends BasePendingResult {
    public final Status zae;

    public zag(Status status) {
        super(null);
        this.zae = status;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final Result createFailedResult(Status status) {
        return this.zae;
    }
}
