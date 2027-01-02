package com.sonora.player.ui.common;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Modifier;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.browse.SongSelectionKt;
import kotlin.Function;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final /* synthetic */ class MenusKt$$ExternalSyntheticLambda3 implements Function2 {
    public final /* synthetic */ int $r8$classId = 0;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ long f$2;
    public final /* synthetic */ boolean f$3;
    public final /* synthetic */ Function f$4;
    public final /* synthetic */ int f$5;
    public final /* synthetic */ int f$6;

    public /* synthetic */ MenusKt$$ExternalSyntheticLambda3(Modifier modifier, String str, long j, boolean z, Function1 function1, int i, int i2) {
        this.f$0 = modifier;
        this.f$1 = str;
        this.f$2 = j;
        this.f$3 = z;
        this.f$4 = function1;
        this.f$5 = i;
        this.f$6 = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Integer) obj2).getClass();
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.f$5 | 1);
                Function1 function1 = (Function1) this.f$4;
                CloseableKt.m710MenuButtonT042LqI((Modifier) this.f$0, (String) this.f$1, this.f$2, this.f$3, function1, (ComposerImpl) obj, updateChangedFlags, this.f$6);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(this.f$5 | 1);
                String str = (String) this.f$1;
                String str2 = (String) this.f$0;
                Function0 function0 = (Function0) this.f$4;
                SongSelectionKt.m683BarButtonFHprtrg(str, str2, this.f$3, this.f$2, function0, (ComposerImpl) obj, updateChangedFlags2, this.f$6);
                break;
            default:
                ((Integer) obj2).getClass();
                int updateChangedFlags3 = AnchoredGroupPath.updateChangedFlags(this.f$5 | 1);
                Function1 function12 = (Function1) this.f$4;
                CloseableKt.m711ThemedMenuIBZrmw(this.f$3, (Function0) this.f$1, (Modifier) this.f$0, this.f$2, function12, (ComposerImpl) obj, updateChangedFlags3, this.f$6);
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ MenusKt$$ExternalSyntheticLambda3(String str, String str2, boolean z, long j, Function0 function0, int i, int i2) {
        this.f$1 = str;
        this.f$0 = str2;
        this.f$3 = z;
        this.f$2 = j;
        this.f$4 = function0;
        this.f$5 = i;
        this.f$6 = i2;
    }

    public /* synthetic */ MenusKt$$ExternalSyntheticLambda3(boolean z, Function0 function0, Modifier modifier, long j, Function1 function1, int i, int i2) {
        this.f$3 = z;
        this.f$1 = function0;
        this.f$0 = modifier;
        this.f$2 = j;
        this.f$4 = function1;
        this.f$5 = i;
        this.f$6 = i2;
    }
}
