package com.sonora.player.ui.dsp;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Modifier;
import coil.util.Bitmaps;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.signin.zaa;
import com.sonora.player.ui.browse.SongDeleteRequest;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final /* synthetic */ class DspPartsKt$$ExternalSyntheticLambda7 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;
    public final /* synthetic */ int f$3;
    public final /* synthetic */ int f$4;

    public /* synthetic */ DspPartsKt$$ExternalSyntheticLambda7(Object obj, Object obj2, Object obj3, int i, int i2, int i3) {
        this.$r8$classId = i3;
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = obj3;
        this.f$3 = i;
        this.f$4 = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Integer) obj2).getClass();
                DspEntryKt.CardTitle((String) this.f$0, (String) this.f$1, (Modifier) this.f$2, (ComposerImpl) obj, AnchoredGroupPath.updateChangedFlags(this.f$3 | 1), this.f$4);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.f$3 | 1);
                Function0 function0 = (Function0) this.f$2;
                zaa.DeleteSongDialog((SongDeleteRequest) this.f$0, (Function0) this.f$1, function0, (ComposerImpl) obj, updateChangedFlags, this.f$4);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(this.f$4 | 1);
                Function1 function1 = (Function1) this.f$1;
                Modifier modifier = (Modifier) this.f$2;
                Bitmaps.ThemedTabBar((List) this.f$0, this.f$3, function1, modifier, (ComposerImpl) obj, updateChangedFlags2);
                break;
            default:
                ((Integer) obj2).getClass();
                int updateChangedFlags3 = AnchoredGroupPath.updateChangedFlags(this.f$3 | 1);
                Number number = (Number) this.f$1;
                DspEntryKt.DspNote((String) this.f$0, (Modifier) this.f$2, number, (ComposerImpl) obj, updateChangedFlags3, this.f$4);
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ DspPartsKt$$ExternalSyntheticLambda7(String str, Modifier modifier, Number number, int i, int i2) {
        this.$r8$classId = 3;
        this.f$0 = str;
        this.f$2 = modifier;
        this.f$1 = number;
        this.f$3 = i;
        this.f$4 = i2;
    }

    public /* synthetic */ DspPartsKt$$ExternalSyntheticLambda7(List list, int i, Function1 function1, Modifier modifier, int i2) {
        this.$r8$classId = 2;
        this.f$0 = list;
        this.f$3 = i;
        this.f$1 = function1;
        this.f$2 = modifier;
        this.f$4 = i2;
    }
}
