package com.sonora.player.ui.tags;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import coil.ImageLoaders;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationKt;

/* loaded from: classes.dex */
public final /* synthetic */ class AutoTagViewKt$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ int f$1;
    public final /* synthetic */ int f$2;

    public /* synthetic */ AutoTagViewKt$$ExternalSyntheticLambda2(Object obj, int i, int i2, int i3) {
        this.$r8$classId = i3;
        this.f$1 = i;
        this.f$0 = obj;
        this.f$2 = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ComposerImpl composerImpl = (ComposerImpl) obj;
        Integer num = (Integer) obj2;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                num.getClass();
                DurationKt.WarningRow(this.f$1, AnchoredGroupPath.updateChangedFlags(this.f$2 | 1), composerImpl, (String) this.f$0);
                break;
            case 1:
                num.getClass();
                ImageLoaders.SetupStep(this.f$1, AnchoredGroupPath.updateChangedFlags(this.f$2 | 1), composerImpl, (String) this.f$0);
                break;
            case 2:
                num.getClass();
                CloseableKt.WarningLine(this.f$1, AnchoredGroupPath.updateChangedFlags(this.f$2 | 1), composerImpl, (String) this.f$0);
                break;
            default:
                num.intValue();
                DurationKt.DuplicateBanner(this.f$1, (Function0) this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ AutoTagViewKt$$ExternalSyntheticLambda2(String str, int i, int i2, int i3) {
        this.$r8$classId = i3;
        this.f$0 = str;
        this.f$1 = i;
        this.f$2 = i2;
    }
}
