package com.sonora.player.ui.common;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Modifier;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.tags.online.LookupHint;
import com.sonora.player.ui.dsp.DspEntryKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationKt;

/* loaded from: classes.dex */
public final /* synthetic */ class ListsKt$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId = 0;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ String f$1;
    public final /* synthetic */ Object f$2;
    public final /* synthetic */ boolean f$3;
    public final /* synthetic */ Function2 f$4;
    public final /* synthetic */ int f$5;

    public /* synthetic */ ListsKt$$ExternalSyntheticLambda2(Modifier modifier, String str, String str2, boolean z, Function2 function2, int i) {
        this.f$0 = modifier;
        this.f$1 = str;
        this.f$2 = str2;
        this.f$3 = z;
        this.f$4 = function2;
        this.f$5 = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Integer) obj2).getClass();
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.f$5 | 1);
                boolean z = this.f$3;
                Function2 function2 = this.f$4;
                ListsKt.ThemedSection((Modifier) this.f$0, this.f$1, (String) this.f$2, z, function2, (ComposerImpl) obj, updateChangedFlags);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(this.f$5 | 1);
                String str = this.f$1;
                String str2 = (String) this.f$2;
                ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) this.f$4;
                DspEntryKt.ToggleCard(str, str2, this.f$3, (Function1) this.f$0, composableLambdaImpl, (ComposerImpl) obj, updateChangedFlags2);
                break;
            default:
                ((Integer) obj2).getClass();
                int updateChangedFlags3 = AnchoredGroupPath.updateChangedFlags(this.f$5 | 1);
                Function2 function22 = this.f$4;
                Function0 function0 = (Function0) this.f$2;
                DurationKt.AutoTagView(this.f$1, this.f$3, (LookupHint) this.f$0, function22, function0, (ComposerImpl) obj, updateChangedFlags3);
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ ListsKt$$ExternalSyntheticLambda2(String str, String str2, boolean z, Function1 function1, ComposableLambdaImpl composableLambdaImpl, int i) {
        this.f$1 = str;
        this.f$2 = str2;
        this.f$3 = z;
        this.f$0 = function1;
        this.f$4 = composableLambdaImpl;
        this.f$5 = i;
    }

    public /* synthetic */ ListsKt$$ExternalSyntheticLambda2(String str, boolean z, LookupHint lookupHint, Function2 function2, Function0 function0, int i) {
        this.f$1 = str;
        this.f$3 = z;
        this.f$0 = lookupHint;
        this.f$4 = function2;
        this.f$2 = function0;
        this.f$5 = i;
    }
}
