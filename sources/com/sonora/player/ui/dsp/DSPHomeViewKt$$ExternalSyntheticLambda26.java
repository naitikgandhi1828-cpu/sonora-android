package com.sonora.player.ui.dsp;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.settings.AppSettings;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final /* synthetic */ class DSPHomeViewKt$$ExternalSyntheticLambda26 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ AppSettings f$0;
    public final /* synthetic */ int f$1;

    public /* synthetic */ DSPHomeViewKt$$ExternalSyntheticLambda26(AppSettings appSettings, int i, int i2) {
        this.$r8$classId = i2;
        this.f$0 = appSettings;
        this.f$1 = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        ComposerImpl composerImpl = (ComposerImpl) obj;
        ((Integer) obj2).intValue();
        switch (i) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                DSPHomeViewKt.SleepOptionsCard(this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$1 | 1));
                break;
            case 1:
                DSPHomeViewKt.SleepPresetGrid(this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$1 | 1));
                break;
            case 2:
                DSPHomeViewKt.SleepCustomCard(this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$1 | 1));
                break;
            case 3:
                DSPHomeViewKt.StereoCard(this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$1 | 1));
                break;
            case 4:
                DSPHomeViewKt.GainCard(this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$1 | 1));
                break;
            case OffsetKt.Right /* 5 */:
                DSPHomeViewKt.ReverbCard(this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$1 | 1));
                break;
            case OffsetKt.End /* 6 */:
                DSPHomeViewKt.SpatialCard(this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$1 | 1));
                break;
            case 7:
                DSPHomeViewKt.ToneCard(this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$1 | 1));
                break;
            case 8:
                DSPHomeViewKt.TempoCard(this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$1 | 1));
                break;
            case OffsetKt.Start /* 9 */:
                DSPHomeViewKt.LimiterCard(this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$1 | 1));
                break;
            case OffsetKt.Left /* 10 */:
                DSPHomeViewKt.ReplayGainCard(this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$1 | 1));
                break;
            case 11:
                DspEntryKt.PreampRow(this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$1 | 1));
                break;
            case 12:
                DspEntryKt.OutputRow(this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$1 | 1));
                break;
            case 13:
                DspEntryKt.EnableRow(this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$1 | 1));
                break;
            default:
                DspEntryKt.AutoPreampCaption(this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$1 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
