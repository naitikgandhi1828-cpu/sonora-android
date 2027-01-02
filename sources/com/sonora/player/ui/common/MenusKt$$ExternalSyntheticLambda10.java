package com.sonora.player.ui.common;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final /* synthetic */ class MenusKt$$ExternalSyntheticLambda10 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Modifier f$0;
    public final /* synthetic */ boolean f$1;
    public final /* synthetic */ Function0 f$2;
    public final /* synthetic */ Function0 f$3;
    public final /* synthetic */ Function1 f$4;
    public final /* synthetic */ Object f$5;
    public final /* synthetic */ ComposableLambdaImpl f$6;
    public final /* synthetic */ int f$7;
    public final /* synthetic */ int f$8;

    public /* synthetic */ MenusKt$$ExternalSyntheticLambda10(Modifier modifier, boolean z, Function0 function0, Function0 function02, Function1 function1, Object obj, ComposableLambdaImpl composableLambdaImpl, int i, int i2, int i3) {
        this.$r8$classId = i3;
        this.f$0 = modifier;
        this.f$1 = z;
        this.f$2 = function0;
        this.f$3 = function02;
        this.f$4 = function1;
        this.f$5 = obj;
        this.f$6 = composableLambdaImpl;
        this.f$7 = i;
        this.f$8 = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Integer) obj2).getClass();
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.f$7 | 1);
                ComposableLambdaImpl composableLambdaImpl = this.f$6;
                CloseableKt.PressableBox(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, (Alignment) this.f$5, composableLambdaImpl, (ComposerImpl) obj, updateChangedFlags, this.f$8);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(this.f$7 | 1);
                ComposableLambdaImpl composableLambdaImpl2 = this.f$6;
                CloseableKt.PressableBox(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, (Alignment) this.f$5, composableLambdaImpl2, (ComposerImpl) obj, updateChangedFlags2, this.f$8);
                break;
            default:
                ((Integer) obj2).getClass();
                int updateChangedFlags3 = AnchoredGroupPath.updateChangedFlags(this.f$7 | 1);
                ComposableLambdaImpl composableLambdaImpl3 = this.f$6;
                ListsKt.ThemedRow(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, (BiasAlignment.Vertical) this.f$5, composableLambdaImpl3, (ComposerImpl) obj, updateChangedFlags3, this.f$8);
                break;
        }
        return Unit.INSTANCE;
    }
}
