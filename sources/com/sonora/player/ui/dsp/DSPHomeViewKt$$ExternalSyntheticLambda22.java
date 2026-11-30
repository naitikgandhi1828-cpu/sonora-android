package com.sonora.player.ui.dsp;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import coil.ImageLoaders;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.browse.SongSelectionKt;
import com.sonora.player.ui.common.SonoraThemeKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final /* synthetic */ class DSPHomeViewKt$$ExternalSyntheticLambda22 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ boolean f$0;
    public final /* synthetic */ int f$1;

    public /* synthetic */ DSPHomeViewKt$$ExternalSyntheticLambda22(int i, int i2, boolean z) {
        this.$r8$classId = i2;
        this.f$0 = z;
        this.f$1 = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ComposerImpl composerImpl = (ComposerImpl) obj;
        Integer num = (Integer) obj2;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                num.getClass();
                DSPHomeViewKt.DSPHomeScreen(AnchoredGroupPath.updateChangedFlags(this.f$1 | 1), composerImpl, this.f$0);
                break;
            case 1:
                num.intValue();
                SongSelectionKt.SelectionCheck(AnchoredGroupPath.updateChangedFlags(this.f$1 | 1), composerImpl, this.f$0);
                break;
            case 2:
                num.intValue();
                SonoraThemeKt.SystemBarIcons(AnchoredGroupPath.updateChangedFlags(this.f$1 | 1), composerImpl, this.f$0);
                break;
            case 3:
                num.intValue();
                SonoraThemeKt.SystemBarIcons(AnchoredGroupPath.updateChangedFlags(this.f$1 | 1), composerImpl, this.f$0);
                break;
            default:
                num.intValue();
                ImageLoaders.SyncedRows(AnchoredGroupPath.updateChangedFlags(this.f$1 | 1), composerImpl, this.f$0);
                break;
        }
        return Unit.INSTANCE;
    }
}
