package com.sonora.player.ui.common;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final /* synthetic */ class DialogsKt$$ExternalSyntheticLambda4 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ boolean f$1;
    public final /* synthetic */ Function f$2;
    public final /* synthetic */ int f$3;

    public /* synthetic */ DialogsKt$$ExternalSyntheticLambda4(Object obj, boolean z, Function function, int i, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = z;
        this.f$2 = function;
        this.f$3 = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        ComposerImpl composerImpl = (ComposerImpl) obj;
        ((Integer) obj2).getClass();
        switch (i) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.f$3 | 1);
                DialogsKt.AlertTextButton((AlertButton) this.f$0, this.f$1, (Function1) this.f$2, composerImpl, updateChangedFlags);
                break;
            case 1:
                int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(this.f$3 | 1);
                DialogsKt.SheetChoice((AlertButton) this.f$0, this.f$1, (Function1) this.f$2, composerImpl, updateChangedFlags2);
                break;
            default:
                int updateChangedFlags3 = AnchoredGroupPath.updateChangedFlags(this.f$3 | 1);
                SonoraThemeKt.SonoraTheme((ThemeManager) this.f$0, this.f$1, (ComposableLambdaImpl) this.f$2, composerImpl, updateChangedFlags3);
                break;
        }
        return Unit.INSTANCE;
    }
}
