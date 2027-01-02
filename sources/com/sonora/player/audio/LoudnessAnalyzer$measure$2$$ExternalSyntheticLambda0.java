package com.sonora.player.audio;

import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.Job;

/* loaded from: classes.dex */
public final /* synthetic */ class LoudnessAnalyzer$measure$2$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Job f$0;

    public /* synthetic */ LoudnessAnalyzer$measure$2$$ExternalSyntheticLambda0(int i, Job job) {
        this.$r8$classId = i;
        this.f$0 = job;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Job job = this.f$0;
                boolean z = false;
                if (job != null && !job.isActive()) {
                    z = true;
                }
                return Boolean.valueOf(!z);
            case 1:
                Job job2 = this.f$0;
                boolean z2 = false;
                if (job2 != null && !job2.isActive()) {
                    z2 = true;
                }
                return Boolean.valueOf(!z2);
            default:
                Job job3 = this.f$0;
                if (job3 == null || job3.isActive()) {
                    return Unit.INSTANCE;
                }
                throw job3.getCancellationException();
        }
    }
}
