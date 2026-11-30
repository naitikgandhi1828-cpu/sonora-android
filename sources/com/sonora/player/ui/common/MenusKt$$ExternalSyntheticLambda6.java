package com.sonora.player.ui.common;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Modifier;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.dsp.DspEntryKt;
import com.sonora.player.ui.nav.Navigator;
import com.sonora.player.ui.nav.NavigatorKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final /* synthetic */ class MenusKt$$ExternalSyntheticLambda6 implements Function2 {
    public final /* synthetic */ int $r8$classId = 0;
    public final /* synthetic */ ComposableLambdaImpl f$0;
    public final /* synthetic */ Modifier f$1;
    public final /* synthetic */ boolean f$2;
    public final /* synthetic */ Object f$3;
    public final /* synthetic */ int f$4;
    public final /* synthetic */ int f$5;

    public /* synthetic */ MenusKt$$ExternalSyntheticLambda6(ComposableLambdaImpl composableLambdaImpl, Modifier modifier, boolean z, Function1 function1, int i, int i2) {
        this.f$0 = composableLambdaImpl;
        this.f$1 = modifier;
        this.f$2 = z;
        this.f$3 = function1;
        this.f$4 = i;
        this.f$5 = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Integer) obj2).getClass();
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.f$4 | 1);
                CloseableKt.MenuButton(updateChangedFlags, this.f$5, (ComposerImpl) obj, this.f$0, this.f$1, (Function1) this.f$3, this.f$2);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(this.f$4 | 1);
                ComposableLambdaImpl composableLambdaImpl = this.f$0;
                int i = this.f$5;
                boolean z = this.f$2;
                DspEntryKt.SwitchRow(updateChangedFlags2, i, (ComposerImpl) obj, composableLambdaImpl, this.f$1, (Function1) this.f$3, z);
                break;
            default:
                ((Integer) obj2).getClass();
                int updateChangedFlags3 = AnchoredGroupPath.updateChangedFlags(this.f$4 | 1);
                ComposableLambdaImpl composableLambdaImpl2 = this.f$0;
                NavigatorKt.NavigatorHost((Navigator) this.f$3, this.f$1, this.f$2, composableLambdaImpl2, (ComposerImpl) obj, updateChangedFlags3, this.f$5);
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ MenusKt$$ExternalSyntheticLambda6(Navigator navigator, Modifier modifier, boolean z, ComposableLambdaImpl composableLambdaImpl, int i, int i2) {
        this.f$3 = navigator;
        this.f$1 = modifier;
        this.f$2 = z;
        this.f$0 = composableLambdaImpl;
        this.f$4 = i;
        this.f$5 = i2;
    }

    public /* synthetic */ MenusKt$$ExternalSyntheticLambda6(boolean z, Function1 function1, Modifier modifier, ComposableLambdaImpl composableLambdaImpl, int i, int i2) {
        this.f$2 = z;
        this.f$3 = function1;
        this.f$1 = modifier;
        this.f$0 = composableLambdaImpl;
        this.f$4 = i;
        this.f$5 = i2;
    }
}
