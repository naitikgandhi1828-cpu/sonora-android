package com.sonora.player.ui.common;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Modifier;
import coil.size.Dimension;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.player.ComposableSingletons$NowPlayingViewKt;
import com.sonora.player.ui.player.NowPlayingLayoutKt;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final /* synthetic */ class ListsKt$$ExternalSyntheticLambda9 implements Function2 {
    public final /* synthetic */ int $r8$classId = 3;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;
    public final /* synthetic */ Object f$3;
    public final /* synthetic */ Object f$4;
    public final /* synthetic */ Function f$5;
    public final /* synthetic */ int f$6;
    public final /* synthetic */ int f$7;

    public /* synthetic */ ListsKt$$ExternalSyntheticLambda9(int i, Modifier modifier, ComposableLambdaImpl composableLambdaImpl, ComposableLambdaImpl composableLambdaImpl2, ComposableLambdaImpl composableLambdaImpl3, ComposableLambdaImpl composableLambdaImpl4, ComposableLambdaImpl composableLambdaImpl5, int i2) {
        ComposableLambdaImpl composableLambdaImpl6 = ComposableSingletons$NowPlayingViewKt.f41lambda1;
        ComposableLambdaImpl composableLambdaImpl7 = ComposableSingletons$NowPlayingViewKt.f41lambda1;
        this.f$6 = i;
        this.f$2 = modifier;
        this.f$0 = composableLambdaImpl;
        this.f$3 = composableLambdaImpl2;
        this.f$4 = composableLambdaImpl3;
        this.f$1 = composableLambdaImpl4;
        this.f$5 = composableLambdaImpl5;
        this.f$7 = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f$6;
        Unit unit = Unit.INSTANCE;
        Object obj3 = this.f$2;
        Function function = this.f$5;
        Object obj4 = this.f$1;
        Object obj5 = this.f$4;
        Object obj6 = this.f$3;
        Object obj7 = this.f$0;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Integer) obj2).getClass();
                String str = (String) obj7;
                Modifier modifier = (Modifier) obj3;
                String str2 = (String) obj6;
                String str3 = (String) obj5;
                ListsKt.ProgressRow(str, (Double) obj4, modifier, str2, str3, (Function0) function, (ComposerImpl) obj, AnchoredGroupPath.updateChangedFlags(i | 1), this.f$7);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                String str4 = (String) obj5;
                String str5 = (String) obj4;
                Function0 function0 = (Function0) function;
                Dimension.NavRow((String) obj7, (String) obj6, str4, str5, function0, (Function0) obj3, (ComposerImpl) obj, updateChangedFlags, this.f$7);
                break;
            case 2:
                ((Integer) obj2).getClass();
                String str6 = (String) obj5;
                Modifier modifier2 = (Modifier) obj3;
                String str7 = (String) obj4;
                ComponentsKt.EmptyStateView((String) obj7, (String) obj6, str6, modifier2, str7, (Function0) function, (ComposerImpl) obj, AnchoredGroupPath.updateChangedFlags(i | 1), this.f$7);
                break;
            default:
                ((Integer) obj2).getClass();
                int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(this.f$7 | 1);
                ComposableLambdaImpl composableLambdaImpl = ComposableSingletons$NowPlayingViewKt.f41lambda1;
                ComposableLambdaImpl composableLambdaImpl2 = ComposableSingletons$NowPlayingViewKt.f41lambda1;
                int i2 = this.f$6;
                Modifier modifier3 = (Modifier) obj3;
                NowPlayingLayoutKt.NowPlayingPortraitLayout(i2, modifier3, (ComposableLambdaImpl) obj7, (ComposableLambdaImpl) obj6, (ComposableLambdaImpl) obj5, (ComposableLambdaImpl) obj4, (ComposableLambdaImpl) function, (ComposerImpl) obj, updateChangedFlags2);
                break;
        }
        return unit;
    }

    public /* synthetic */ ListsKt$$ExternalSyntheticLambda9(String str, Double d, Modifier modifier, String str2, String str3, Function0 function0, int i, int i2) {
        this.f$0 = str;
        this.f$1 = d;
        this.f$2 = modifier;
        this.f$3 = str2;
        this.f$4 = str3;
        this.f$5 = function0;
        this.f$6 = i;
        this.f$7 = i2;
    }

    public /* synthetic */ ListsKt$$ExternalSyntheticLambda9(String str, String str2, String str3, Modifier modifier, String str4, Function0 function0, int i, int i2) {
        this.f$0 = str;
        this.f$3 = str2;
        this.f$4 = str3;
        this.f$2 = modifier;
        this.f$1 = str4;
        this.f$5 = function0;
        this.f$6 = i;
        this.f$7 = i2;
    }

    public /* synthetic */ ListsKt$$ExternalSyntheticLambda9(String str, String str2, String str3, String str4, Function0 function0, Function0 function02, int i, int i2) {
        this.f$0 = str;
        this.f$3 = str2;
        this.f$4 = str3;
        this.f$1 = str4;
        this.f$5 = function0;
        this.f$2 = function02;
        this.f$6 = i;
        this.f$7 = i2;
    }
}
