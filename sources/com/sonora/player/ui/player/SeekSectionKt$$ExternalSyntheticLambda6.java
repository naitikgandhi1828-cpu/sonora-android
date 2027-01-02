package com.sonora.player.ui.player;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.util.MathHelpersKt;
import coil.util.Bitmaps;
import coil.util.Lifecycles;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.library.Track;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final /* synthetic */ class SeekSectionKt$$ExternalSyntheticLambda6 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Track f$0;
    public final /* synthetic */ int f$1;

    public /* synthetic */ SeekSectionKt$$ExternalSyntheticLambda6(Track track, int i, int i2) {
        this.$r8$classId = i2;
        this.f$0 = track;
        this.f$1 = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        ComposerImpl composerImpl = (ComposerImpl) obj;
        ((Integer) obj2).intValue();
        switch (i) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Lifecycles.WaveformSeek(this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$1 | 1));
                break;
            case 1:
                Bitmaps.TitleBlock(this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$1 | 1));
                break;
            case 2:
                Bitmaps.TitleContent(this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$1 | 1));
                break;
            default:
                MathHelpersKt.TrackInfoView(this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$1 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
