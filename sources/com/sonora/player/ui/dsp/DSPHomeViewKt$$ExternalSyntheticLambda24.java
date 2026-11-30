package com.sonora.player.ui.dsp;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.SleepTimer;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final /* synthetic */ class DSPHomeViewKt$$ExternalSyntheticLambda24 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ SleepTimer f$0;
    public final /* synthetic */ int f$1;

    public /* synthetic */ DSPHomeViewKt$$ExternalSyntheticLambda24(SleepTimer sleepTimer, int i, int i2) {
        this.$r8$classId = i2;
        this.f$0 = sleepTimer;
        this.f$1 = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        ComposerImpl composerImpl = (ComposerImpl) obj;
        ((Integer) obj2).intValue();
        switch (i) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                DSPHomeViewKt.SleepActiveCard(this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$1 | 1));
                break;
            default:
                DSPHomeViewKt.SleepCountdown(this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$1 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
