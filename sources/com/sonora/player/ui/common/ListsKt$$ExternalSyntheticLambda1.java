package com.sonora.player.ui.common;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.List;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationKt;

/* loaded from: classes.dex */
public final /* synthetic */ class ListsKt$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId = 0;
    public final /* synthetic */ Modifier f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ boolean f$2;
    public final /* synthetic */ Object f$3;
    public final /* synthetic */ Object f$4;
    public final /* synthetic */ Function f$5;
    public final /* synthetic */ int f$6;
    public final /* synthetic */ int f$7;

    public /* synthetic */ ListsKt$$ExternalSyntheticLambda1(Modifier modifier, PaddingValues paddingValues, boolean z, Arrangement.Vertical vertical, Alignment.Horizontal horizontal, ComposableLambdaImpl composableLambdaImpl, int i, int i2) {
        this.f$0 = modifier;
        this.f$1 = paddingValues;
        this.f$2 = z;
        this.f$3 = vertical;
        this.f$4 = horizontal;
        this.f$5 = composableLambdaImpl;
        this.f$6 = i;
        this.f$7 = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Integer) obj2).getClass();
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.f$6 | 1);
                ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) this.f$5;
                ListsKt.ThemedScrollColumn(this.f$0, (PaddingValues) this.f$1, this.f$2, (Arrangement.Vertical) this.f$3, (Alignment.Horizontal) this.f$4, composableLambdaImpl, (ComposerImpl) obj, updateChangedFlags, this.f$7);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(this.f$6 | 1);
                Function1 function1 = (Function1) this.f$5;
                DurationKt.SegmentedPicker((List) this.f$1, this.f$3, (Function1) this.f$4, this.f$0, this.f$2, function1, (ComposerImpl) obj, updateChangedFlags2, this.f$7);
                break;
            default:
                ((Integer) obj2).getClass();
                int updateChangedFlags3 = AnchoredGroupPath.updateChangedFlags(this.f$6 | 1);
                Function1 function12 = (Function1) this.f$5;
                ListsKt.ThemedList(this.f$0, (LazyListState) this.f$4, (PaddingValues) this.f$1, this.f$2, (Arrangement.Vertical) this.f$3, function12, (ComposerImpl) obj, updateChangedFlags3, this.f$7);
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ ListsKt$$ExternalSyntheticLambda1(Modifier modifier, LazyListState lazyListState, PaddingValues paddingValues, boolean z, Arrangement.Vertical vertical, Function1 function1, int i, int i2) {
        this.f$0 = modifier;
        this.f$4 = lazyListState;
        this.f$1 = paddingValues;
        this.f$2 = z;
        this.f$3 = vertical;
        this.f$5 = function1;
        this.f$6 = i;
        this.f$7 = i2;
    }

    public /* synthetic */ ListsKt$$ExternalSyntheticLambda1(List list, Object obj, Function1 function1, Modifier modifier, boolean z, Function1 function12, int i, int i2) {
        this.f$1 = list;
        this.f$3 = obj;
        this.f$4 = function1;
        this.f$0 = modifier;
        this.f$2 = z;
        this.f$5 = function12;
        this.f$6 = i;
        this.f$7 = i2;
    }
}
