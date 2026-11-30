package com.sonora.player.ui.common;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Modifier;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.dsp.DSPHomeViewKt;
import com.sonora.player.ui.dsp.DspEntryKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final /* synthetic */ class DialogsKt$$ExternalSyntheticLambda7 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Modifier f$0;
    public final /* synthetic */ int f$1;

    public /* synthetic */ DialogsKt$$ExternalSyntheticLambda7(Modifier modifier, int i, int i2) {
        this.$r8$classId = i2;
        this.f$0 = modifier;
        this.f$1 = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        ComposerImpl composerImpl = (ComposerImpl) obj;
        ((Integer) obj2).getClass();
        switch (i) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                DialogsKt.ToastHost(this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$1 | 1));
                break;
            case 1:
                DSPHomeViewKt.SleepTimerView(this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$1 | 1));
                break;
            case 2:
                DSPHomeViewKt.OutputView(this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$1 | 1));
                break;
            case 3:
                DSPHomeViewKt.EffectsRackView(this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$1 | 1));
                break;
            default:
                DspEntryKt.EqualizerView(this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$1 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
