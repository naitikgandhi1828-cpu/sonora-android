package com.sonora.player.ui.common;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Modifier;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.browse.SongSelection;
import com.sonora.player.ui.browse.SongSelectionKt;
import kotlin.Function;
import kotlin.Unit;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* loaded from: classes.dex */
public final /* synthetic */ class ListsKt$$ExternalSyntheticLambda16 implements Function2 {
    public final /* synthetic */ int $r8$classId = 1;
    public final /* synthetic */ String f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ int f$10;
    public final /* synthetic */ int f$11;
    public final /* synthetic */ Object f$2;
    public final /* synthetic */ Function f$3;
    public final /* synthetic */ Object f$4;
    public final /* synthetic */ String f$5;
    public final /* synthetic */ boolean f$6;
    public final /* synthetic */ boolean f$7;
    public final /* synthetic */ Function f$8;
    public final /* synthetic */ Function f$9;

    public /* synthetic */ ListsKt$$ExternalSyntheticLambda16(String str, SongSelection songSelection, Function0 function0, String str2, boolean z, boolean z2, Function2 function2, Function3 function3, Function3 function32, ComposableLambdaImpl composableLambdaImpl, int i, int i2) {
        this.f$0 = str;
        this.f$1 = songSelection;
        this.f$2 = function0;
        this.f$5 = str2;
        this.f$6 = z;
        this.f$7 = z2;
        this.f$3 = function2;
        this.f$8 = function3;
        this.f$9 = function32;
        this.f$4 = composableLambdaImpl;
        this.f$10 = i;
        this.f$11 = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Integer) obj2).getClass();
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.f$10 | 1);
                String str = this.f$0;
                Function1 function1 = (Function1) this.f$9;
                int i = this.f$11;
                ListsKt.PickerRow(str, (EnumEntriesList) this.f$1, (Enum) this.f$2, (Function1) this.f$3, (Modifier) this.f$4, this.f$5, this.f$6, this.f$7, (Function1) this.f$8, function1, (ComposerImpl) obj, updateChangedFlags, i);
                break;
            default:
                ((Integer) obj2).getClass();
                int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(this.f$10 | 1);
                ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) this.f$4;
                int i2 = this.f$11;
                SongSelectionKt.SelectableScaffold(this.f$0, (SongSelection) this.f$1, (Function0) this.f$2, this.f$5, this.f$6, this.f$7, (Function2) this.f$3, (Function3) this.f$8, (Function3) this.f$9, composableLambdaImpl, (ComposerImpl) obj, updateChangedFlags2, i2);
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ ListsKt$$ExternalSyntheticLambda16(String str, EnumEntriesList enumEntriesList, Enum r4, Function1 function1, Modifier modifier, String str2, boolean z, boolean z2, Function1 function12, Function1 function13, int i, int i2) {
        this.f$0 = str;
        this.f$1 = enumEntriesList;
        this.f$2 = r4;
        this.f$3 = function1;
        this.f$4 = modifier;
        this.f$5 = str2;
        this.f$6 = z;
        this.f$7 = z2;
        this.f$8 = function12;
        this.f$9 = function13;
        this.f$10 = i;
        this.f$11 = i2;
    }
}
