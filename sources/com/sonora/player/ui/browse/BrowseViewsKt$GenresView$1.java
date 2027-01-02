package com.sonora.player.ui.browse;

import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.State;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.common.ListsKt;
import com.sonora.player.ui.nav.Navigator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class BrowseViewsKt$GenresView$1 implements Function3 {
    public final /* synthetic */ State $genres$delegate;
    public final /* synthetic */ Navigator $nav;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ BrowseViewsKt$GenresView$1(int i, State state, Navigator navigator) {
        this.$r8$classId = i;
        this.$nav = navigator;
        this.$genres$delegate = state;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                BoxScope ThemedScaffold = (BoxScope) obj;
                ComposerImpl composerImpl = (ComposerImpl) obj2;
                int intValue = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedScaffold, "$this$ThemedScaffold");
                if ((intValue & 17) == 16 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    composerImpl.startReplaceGroup(-230624249);
                    Navigator navigator = this.$nav;
                    boolean changedInstance = composerImpl.changedInstance(navigator);
                    Object rememberedValue = composerImpl.rememberedValue();
                    if (changedInstance || rememberedValue == Composer$Companion.Empty) {
                        rememberedValue = new BrowseViewsKt$AlbumsView$3$$ExternalSyntheticLambda1(2, this.$genres$delegate, navigator);
                        composerImpl.updateRememberedValue(rememberedValue);
                    }
                    composerImpl.end(false);
                    ListsKt.ThemedList(null, null, null, false, null, (Function1) rememberedValue, composerImpl, 0, 31);
                }
                break;
            default:
                BoxScope ThemedScaffold2 = (BoxScope) obj;
                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                int intValue2 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedScaffold2, "$this$ThemedScaffold");
                if ((intValue2 & 17) == 16 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    composerImpl2.startReplaceGroup(-1852946274);
                    Navigator navigator2 = this.$nav;
                    boolean changedInstance2 = composerImpl2.changedInstance(navigator2);
                    Object rememberedValue2 = composerImpl2.rememberedValue();
                    if (changedInstance2 || rememberedValue2 == Composer$Companion.Empty) {
                        rememberedValue2 = new BrowseViewsKt$AlbumsView$3$$ExternalSyntheticLambda1(1, this.$genres$delegate, navigator2);
                        composerImpl2.updateRememberedValue(rememberedValue2);
                    }
                    composerImpl2.end(false);
                    ListsKt.ThemedList(null, null, null, false, null, (Function1) rememberedValue2, composerImpl2, 0, 31);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
