package com.sonora.player.ui.common;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Modifier;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final /* synthetic */ class ListsKt$$ExternalSyntheticLambda8 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ String f$0;
    public final /* synthetic */ Modifier f$1;
    public final /* synthetic */ int f$2;
    public final /* synthetic */ int f$3;

    public /* synthetic */ ListsKt$$ExternalSyntheticLambda8(String str, Modifier modifier, int i, int i2, int i3) {
        this.$r8$classId = i3;
        this.f$0 = str;
        this.f$1 = modifier;
        this.f$2 = i;
        this.f$3 = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        ComposerImpl composerImpl = (ComposerImpl) obj;
        ((Integer) obj2).getClass();
        switch (i) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.f$2 | 1);
                ListsKt.SectionFooterText(this.f$0, this.f$1, composerImpl, updateChangedFlags, this.f$3);
                break;
            default:
                int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(this.f$2 | 1);
                ListsKt.SectionHeaderText(this.f$0, this.f$1, composerImpl, updateChangedFlags2, this.f$3);
                break;
        }
        return Unit.INSTANCE;
    }
}
