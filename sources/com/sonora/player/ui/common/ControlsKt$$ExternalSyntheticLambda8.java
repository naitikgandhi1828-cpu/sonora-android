package com.sonora.player.ui.common;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Modifier;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationKt;

/* loaded from: classes.dex */
public final /* synthetic */ class ControlsKt$$ExternalSyntheticLambda8 implements Function2 {
    public final /* synthetic */ int $r8$classId = 1;
    public final /* synthetic */ String f$0;
    public final /* synthetic */ Function1 f$1;
    public final /* synthetic */ Object f$2;
    public final /* synthetic */ String f$3;
    public final /* synthetic */ boolean f$4;
    public final /* synthetic */ Function0 f$5;
    public final /* synthetic */ int f$6;

    public /* synthetic */ ControlsKt$$ExternalSyntheticLambda8(String str, String str2, String str3, boolean z, Function1 function1, Function0 function0, int i) {
        this.f$0 = str;
        this.f$3 = str2;
        this.f$2 = str3;
        this.f$4 = z;
        this.f$1 = function1;
        this.f$5 = function0;
        this.f$6 = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Integer) obj2).getClass();
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.f$6 | 1);
                boolean z = this.f$4;
                Function0 function0 = this.f$5;
                DurationKt.ThemedSearchField(this.f$0, this.f$1, (Modifier) this.f$2, this.f$3, z, function0, (ComposerImpl) obj, updateChangedFlags);
                break;
            default:
                ((Integer) obj2).intValue();
                CloseableKt.DeleteFilesDialog(this.f$0, this.f$3, (String) this.f$2, this.f$4, this.f$1, this.f$5, (ComposerImpl) obj, AnchoredGroupPath.updateChangedFlags(this.f$6 | 1));
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ ControlsKt$$ExternalSyntheticLambda8(String str, Function1 function1, Modifier modifier, String str2, boolean z, Function0 function0, int i) {
        this.f$0 = str;
        this.f$1 = function1;
        this.f$2 = modifier;
        this.f$3 = str2;
        this.f$4 = z;
        this.f$5 = function0;
        this.f$6 = i;
    }
}
