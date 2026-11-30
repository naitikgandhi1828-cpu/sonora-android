package com.sonora.player.ui.browse;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.util.MathHelpersKt;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.player.InfoRow;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import okio.Okio;

/* loaded from: classes.dex */
public final /* synthetic */ class RootViewKt$$ExternalSyntheticLambda12 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ int f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;
    public final /* synthetic */ int f$3;

    public /* synthetic */ RootViewKt$$ExternalSyntheticLambda12(int i, List list, ComposableLambdaImpl composableLambdaImpl, int i2) {
        this.$r8$classId = 0;
        this.f$0 = i;
        this.f$1 = list;
        this.f$2 = composableLambdaImpl;
        this.f$3 = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        ComposerImpl composerImpl = (ComposerImpl) obj;
        ((Integer) obj2).getClass();
        switch (i) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.f$3 | 1);
                RootViewKt.TabStack(this.f$0, (List) this.f$1, (ComposableLambdaImpl) this.f$2, composerImpl, updateChangedFlags);
                break;
            case 1:
                int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(this.f$0 | 1);
                Okio.StorageAccessCard((Function0) this.f$1, (Modifier) this.f$2, composerImpl, updateChangedFlags2, this.f$3);
                break;
            default:
                int updateChangedFlags3 = AnchoredGroupPath.updateChangedFlags(this.f$0 | 1);
                MathHelpersKt.InfoLine((InfoRow) this.f$1, (Function0) this.f$2, composerImpl, updateChangedFlags3, this.f$3);
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ RootViewKt$$ExternalSyntheticLambda12(Object obj, Object obj2, int i, int i2, int i3) {
        this.$r8$classId = i3;
        this.f$1 = obj;
        this.f$2 = obj2;
        this.f$0 = i;
        this.f$3 = i2;
    }
}
