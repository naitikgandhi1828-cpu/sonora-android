package com.sonora.player.audio;

import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class QueueModel$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ QueueModel f$0;

    public /* synthetic */ QueueModel$$ExternalSyntheticLambda0(QueueModel queueModel, int i) {
        this.$r8$classId = i;
        this.f$0 = queueModel;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String it = (String) obj;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(this.f$0.track.invoke(it) != null);
            default:
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(this.f$0.track.invoke(it) != null);
        }
    }
}
