package com.sonora.player.ui.common;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Modifier;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.settings.EQBand;
import com.sonora.player.ui.dsp.DspEntryKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final /* synthetic */ class ListsKt$$ExternalSyntheticLambda19 implements Function2 {
    public final /* synthetic */ int $r8$classId = 1;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ boolean f$1;
    public final /* synthetic */ Function1 f$2;
    public final /* synthetic */ Modifier f$3;
    public final /* synthetic */ Object f$4;
    public final /* synthetic */ Object f$5;
    public final /* synthetic */ boolean f$6;
    public final /* synthetic */ int f$7;
    public final /* synthetic */ int f$8;

    public /* synthetic */ ListsKt$$ExternalSyntheticLambda19(EQBand eQBand, Function1 function1, boolean z, boolean z2, Function0 function0, Function0 function02, Modifier modifier, int i, int i2) {
        this.f$0 = eQBand;
        this.f$2 = function1;
        this.f$1 = z;
        this.f$6 = z2;
        this.f$4 = function0;
        this.f$5 = function02;
        this.f$3 = modifier;
        this.f$7 = i;
        this.f$8 = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Integer) obj2).getClass();
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.f$7 | 1);
                String str = (String) this.f$0;
                boolean z = this.f$6;
                ListsKt.ToggleRow(str, this.f$1, this.f$2, this.f$3, (String) this.f$4, (String) this.f$5, z, (ComposerImpl) obj, updateChangedFlags, this.f$8);
                break;
            default:
                ((Integer) obj2).getClass();
                int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(this.f$8 | 1);
                Modifier modifier = this.f$3;
                int i = this.f$7;
                DspEntryKt.EQBandSlider((EQBand) this.f$0, this.f$2, this.f$1, this.f$6, (Function0) this.f$4, (Function0) this.f$5, modifier, i, (ComposerImpl) obj, updateChangedFlags2);
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ ListsKt$$ExternalSyntheticLambda19(String str, boolean z, Function1 function1, Modifier modifier, String str2, String str3, boolean z2, int i, int i2) {
        this.f$0 = str;
        this.f$1 = z;
        this.f$2 = function1;
        this.f$3 = modifier;
        this.f$4 = str2;
        this.f$5 = str3;
        this.f$6 = z2;
        this.f$7 = i;
        this.f$8 = i2;
    }
}
