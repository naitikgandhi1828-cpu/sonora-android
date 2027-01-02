package com.sonora.player.ui.dsp;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import coil.ImageLoaders;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final /* synthetic */ class DSPHomeViewKt$$ExternalSyntheticLambda42 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ String f$0;
    public final /* synthetic */ String f$1;
    public final /* synthetic */ int f$2;

    public /* synthetic */ DSPHomeViewKt$$ExternalSyntheticLambda42(int i, int i2, String str, String str2) {
        this.$r8$classId = i2;
        this.f$0 = str;
        this.f$1 = str2;
        this.f$2 = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        ComposerImpl composerImpl = (ComposerImpl) obj;
        ((Integer) obj2).intValue();
        switch (i) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                DSPHomeViewKt.InfoRow(this.f$0, this.f$1, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$2 | 1));
                break;
            default:
                ImageLoaders.CopyableRow(this.f$0, this.f$1, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
