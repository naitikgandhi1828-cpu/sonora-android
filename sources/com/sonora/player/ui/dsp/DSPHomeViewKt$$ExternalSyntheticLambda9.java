package com.sonora.player.ui.dsp;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.settings.AppSettings;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final /* synthetic */ class DSPHomeViewKt$$ExternalSyntheticLambda9 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ AppSettings f$0;
    public final /* synthetic */ boolean f$1;
    public final /* synthetic */ int f$2;

    public /* synthetic */ DSPHomeViewKt$$ExternalSyntheticLambda9(AppSettings appSettings, boolean z, int i, int i2) {
        this.$r8$classId = i2;
        this.f$0 = appSettings;
        this.f$1 = z;
        this.f$2 = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        ComposerImpl composerImpl = (ComposerImpl) obj;
        ((Integer) obj2).intValue();
        switch (i) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                DSPHomeViewKt.ClassicReverbControls(this.f$0, this.f$1, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$2 | 1));
                break;
            case 1:
                StudioReverbViewKt.ToneSection(this.f$0, this.f$1, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$2 | 1));
                break;
            case 2:
                StudioReverbViewKt.CharacterSection(this.f$0, this.f$1, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$2 | 1));
                break;
            case 3:
                StudioReverbViewKt.StudioHeader(this.f$0, this.f$1, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$2 | 1));
                break;
            case 4:
                StudioReverbViewKt.StudioPresetGrid(this.f$0, this.f$1, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$2 | 1));
                break;
            default:
                StudioReverbViewKt.SpaceSection(this.f$0, this.f$1, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
