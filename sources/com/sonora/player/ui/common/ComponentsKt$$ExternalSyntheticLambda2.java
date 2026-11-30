package com.sonora.player.ui.common;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Modifier;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.browse.SelectionDialogs;
import com.sonora.player.ui.browse.SongSelection;
import com.sonora.player.ui.browse.SongSelectionKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final /* synthetic */ class ComponentsKt$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId = 1;
    public final /* synthetic */ String f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;
    public final /* synthetic */ Object f$3;
    public final /* synthetic */ Function0 f$4;
    public final /* synthetic */ int f$5;

    public /* synthetic */ ComponentsKt$$ExternalSyntheticLambda2(SongSelection songSelection, SelectionDialogs selectionDialogs, Function0 function0, String str, Modifier modifier, int i) {
        this.f$2 = songSelection;
        this.f$3 = selectionDialogs;
        this.f$4 = function0;
        this.f$0 = str;
        this.f$1 = modifier;
        this.f$5 = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Integer) obj2).getClass();
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.f$5 | 1);
                String str = this.f$0;
                String str2 = (String) this.f$3;
                Function0 function0 = this.f$4;
                ComponentsKt.SectionHeader(str, (Modifier) this.f$1, (String) this.f$2, str2, function0, (ComposerImpl) obj, updateChangedFlags);
                break;
            case 1:
                ((Integer) obj2).intValue();
                SongSelectionKt.SelectionBar((SongSelection) this.f$2, (SelectionDialogs) this.f$3, this.f$4, this.f$0, (Modifier) this.f$1, (ComposerImpl) obj, AnchoredGroupPath.updateChangedFlags(this.f$5 | 1));
                break;
            default:
                ((Integer) obj2).intValue();
                CloseableKt.CoverPickerView(this.f$0, (String) this.f$2, (String) this.f$3, (Function1) this.f$1, this.f$4, (ComposerImpl) obj, AnchoredGroupPath.updateChangedFlags(this.f$5 | 1));
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ ComponentsKt$$ExternalSyntheticLambda2(String str, Modifier modifier, String str2, String str3, Function0 function0, int i) {
        this.f$0 = str;
        this.f$1 = modifier;
        this.f$2 = str2;
        this.f$3 = str3;
        this.f$4 = function0;
        this.f$5 = i;
    }

    public /* synthetic */ ComponentsKt$$ExternalSyntheticLambda2(String str, String str2, String str3, Function1 function1, Function0 function0, int i) {
        this.f$0 = str;
        this.f$2 = str2;
        this.f$3 = str3;
        this.f$1 = function1;
        this.f$4 = function0;
        this.f$5 = i;
    }
}
