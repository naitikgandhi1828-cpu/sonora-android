package com.sonora.player.ui.browse;

import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.common.ListsKt;
import com.sonora.player.ui.nav.Navigator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineContextKt$$ExternalSyntheticLambda0;

/* loaded from: classes.dex */
public final /* synthetic */ class BrowseViewsKt$AlbumsView$3$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ State f$0;
    public final /* synthetic */ Navigator f$1;

    public /* synthetic */ BrowseViewsKt$AlbumsView$3$$ExternalSyntheticLambda1(int i, State state, Navigator navigator) {
        this.$r8$classId = i;
        this.f$0 = state;
        this.f$1 = navigator;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LazyListIntervalContent ThemedList = (LazyListIntervalContent) obj;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Intrinsics.checkNotNullParameter(ThemedList, "$this$ThemedList");
                ListsKt.m696plainItems2lqI77k$default(ThemedList, (List) this.f$0.getValue(), new CoroutineContextKt$$ExternalSyntheticLambda0(6), new ComposableLambdaImpl(-1177173973, new SearchViewKt$SearchView$4$1$1$2(this.f$1, 1), true));
                break;
            case 1:
                Intrinsics.checkNotNullParameter(ThemedList, "$this$ThemedList");
                ListsKt.m696plainItems2lqI77k$default(ThemedList, (List) this.f$0.getValue(), new CoroutineContextKt$$ExternalSyntheticLambda0(7), new ComposableLambdaImpl(1199252247, new SearchViewKt$SearchView$4$1$1$2(this.f$1, 2), true));
                break;
            default:
                Intrinsics.checkNotNullParameter(ThemedList, "$this$ThemedList");
                ListsKt.m696plainItems2lqI77k$default(ThemedList, (List) this.f$0.getValue(), new CoroutineContextKt$$ExternalSyntheticLambda0(10), new ComposableLambdaImpl(-1567899385, new SearchViewKt$SearchView$4$1$1$2(this.f$1, 3), true));
                break;
        }
        return Unit.INSTANCE;
    }
}
