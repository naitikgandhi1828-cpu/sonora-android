package com.sonora.player.ui.common;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.font.FontWeight;
import coil.util.Bitmaps;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final /* synthetic */ class ListsKt$$ExternalSyntheticLambda11 implements Function2 {
    public final /* synthetic */ int $r8$classId = 0;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ long f$1;
    public final /* synthetic */ float f$2;
    public final /* synthetic */ Object f$3;
    public final /* synthetic */ int f$4;

    public /* synthetic */ ListsKt$$ExternalSyntheticLambda11(Modifier modifier, long j, float f, Function2 function2, int i) {
        this.f$0 = modifier;
        this.f$1 = j;
        this.f$2 = f;
        this.f$3 = function2;
        this.f$4 = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Integer) obj2).getClass();
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.f$4 | 1);
                float f = this.f$2;
                Function2 function2 = (Function2) this.f$3;
                ListsKt.m693SeparatedColumnBazWgJc((Modifier) this.f$0, this.f$1, f, function2, (ComposerImpl) obj, updateChangedFlags);
                break;
            default:
                ((Integer) obj2).getClass();
                int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(this.f$4 | 1);
                String str = (String) this.f$0;
                long j = this.f$1;
                float f2 = this.f$2;
                Bitmaps.m659ShrinkToFitTextfWhpE4E(str, (FontWeight) this.f$3, j, f2, (ComposerImpl) obj, updateChangedFlags2);
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ ListsKt$$ExternalSyntheticLambda11(String str, FontWeight fontWeight, long j, float f, int i) {
        this.f$0 = str;
        this.f$3 = fontWeight;
        this.f$1 = j;
        this.f$2 = f;
        this.f$4 = i;
    }
}
