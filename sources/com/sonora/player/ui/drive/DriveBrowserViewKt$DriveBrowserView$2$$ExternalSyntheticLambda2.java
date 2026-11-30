package com.sonora.player.ui.drive;

import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final /* synthetic */ class DriveBrowserViewKt$DriveBrowserView$2$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ ContextScope f$0;
    public final /* synthetic */ DriveBrowserState f$1;

    public /* synthetic */ DriveBrowserViewKt$DriveBrowserView$2$$ExternalSyntheticLambda2(ContextScope contextScope, DriveBrowserState driveBrowserState, int i) {
        this.$r8$classId = i;
        this.f$0 = contextScope;
        this.f$1 = driveBrowserState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                JobKt.launch$default(this.f$0, null, null, new DriveBrowserViewKt$DriveBrowserView$2$1$1$3$1(this.f$1, null), 3);
                break;
            default:
                JobKt.launch$default(this.f$0, null, null, new DriveBrowserViewKt$DriveBrowserView$3$2$1$1$2$2$1$1(this.f$1, null), 3);
                break;
        }
        return Unit.INSTANCE;
    }
}
