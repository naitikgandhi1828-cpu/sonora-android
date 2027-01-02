package com.sonora.player.ui.settings;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.signin.zaa;
import com.sonora.player.core.AppIcon;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import sh.calvin.reorderable.ReorderableLazyListState;

/* loaded from: classes.dex */
public final /* synthetic */ class AppIconPickerViewKt$$ExternalSyntheticLambda4 implements Function2 {
    public final /* synthetic */ int $r8$classId = 0;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ boolean f$2;
    public final /* synthetic */ boolean f$3;
    public final /* synthetic */ Modifier f$4;
    public final /* synthetic */ Function f$5;
    public final /* synthetic */ int f$6;

    public /* synthetic */ AppIconPickerViewKt$$ExternalSyntheticLambda4(AppIcon appIcon, AndroidImageBitmap androidImageBitmap, boolean z, boolean z2, Modifier modifier, Function0 function0, int i) {
        this.f$0 = appIcon;
        this.f$1 = androidImageBitmap;
        this.f$2 = z;
        this.f$3 = z2;
        this.f$4 = modifier;
        this.f$5 = function0;
        this.f$6 = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Integer) obj2).intValue();
                AppIconPickerViewKt.IconCell((AppIcon) this.f$0, (AndroidImageBitmap) this.f$1, this.f$2, this.f$3, this.f$4, (Function0) this.f$5, (ComposerImpl) obj, AnchoredGroupPath.updateChangedFlags(this.f$6 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.f$6 | 1);
                Long l = (Long) this.f$1;
                ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) this.f$5;
                zaa.ReorderableCollectionItem((ReorderableLazyListState) this.f$0, l, this.f$4, this.f$2, this.f$3, composableLambdaImpl, (ComposerImpl) obj, updateChangedFlags);
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ AppIconPickerViewKt$$ExternalSyntheticLambda4(ReorderableLazyListState reorderableLazyListState, Long l, Modifier modifier, boolean z, boolean z2, ComposableLambdaImpl composableLambdaImpl, int i) {
        this.f$0 = reorderableLazyListState;
        this.f$1 = l;
        this.f$4 = modifier;
        this.f$2 = z;
        this.f$3 = z2;
        this.f$5 = composableLambdaImpl;
        this.f$6 = i;
    }
}
