package com.sonora.player.ui.browse;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Modifier;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.dsp.StudioReverbViewKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final /* synthetic */ class RootViewKt$$ExternalSyntheticLambda16 implements Function2 {
    public final /* synthetic */ int $r8$classId = 1;
    public final /* synthetic */ boolean f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ int f$2;

    public /* synthetic */ RootViewKt$$ExternalSyntheticLambda16(Modifier modifier, boolean z, int i) {
        this.f$1 = modifier;
        this.f$0 = z;
        this.f$2 = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        ComposerImpl composerImpl = (ComposerImpl) obj;
        ((Integer) obj2).getClass();
        switch (i) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.f$2 | 1);
                RootViewKt.TabLifecycle(this.f$0, (ComposableLambdaImpl) this.f$1, composerImpl, updateChangedFlags);
                break;
            default:
                StudioReverbViewKt.StudioReverbView((Modifier) this.f$1, this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ RootViewKt$$ExternalSyntheticLambda16(boolean z, ComposableLambdaImpl composableLambdaImpl, int i) {
        this.f$0 = z;
        this.f$1 = composableLambdaImpl;
        this.f$2 = i;
    }
}
