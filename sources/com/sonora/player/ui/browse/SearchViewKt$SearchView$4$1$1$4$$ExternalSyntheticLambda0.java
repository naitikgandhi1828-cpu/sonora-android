package com.sonora.player.ui.browse;

import androidx.compose.runtime.internal.ComposableLambdaImpl;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.library.AlbumGroup;
import com.sonora.player.ui.nav.Navigator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class SearchViewKt$SearchView$4$1$1$4$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Navigator f$0;
    public final /* synthetic */ AlbumGroup f$1;

    public /* synthetic */ SearchViewKt$SearchView$4$1$1$4$$ExternalSyntheticLambda0(Navigator navigator, AlbumGroup albumGroup, int i) {
        this.$r8$classId = i;
        this.f$0 = navigator;
        this.f$1 = albumGroup;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.f$0.push(new ComposableLambdaImpl(1992804043, new SearchViewKt$SearchView$4$1$1$4$2(this.f$1, 4), true));
                break;
            case 1:
                this.f$0.push(new ComposableLambdaImpl(-1093471721, new SearchViewKt$SearchView$4$1$1$4$2(this.f$1, 2), true));
                break;
            default:
                this.f$0.push(new ComposableLambdaImpl(1908580999, new SearchViewKt$SearchView$4$1$1$4$2(this.f$1, 5), true));
                break;
        }
        return Unit.INSTANCE;
    }
}
