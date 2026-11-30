package com.sonora.player.ui.browse;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScopeImpl;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderState;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import coil.ImageLoaders;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.library.AlbumGroup;
import com.sonora.player.library.Track;
import com.sonora.player.ui.common.ListsKt;
import com.sonora.player.ui.common.ListsKt$ChoiceDialog$2;
import com.sonora.player.ui.common.SonoraThemeKt;
import com.sonora.player.ui.nav.Navigator;
import com.sonora.player.ui.nav.NavigatorKt;
import com.sonora.player.ui.player.NowPlayingViewKt$NowPlayingScreen$2$4$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class BrowseViewsKt$AlbumSheet$1 implements Function3 {
    public final /* synthetic */ Object $album;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ BrowseViewsKt$AlbumSheet$1(int i, Object obj) {
        this.$r8$classId = i;
        this.$album = obj;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ColumnScopeInstance ThemedSheet = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl = (ComposerImpl) obj2;
                int intValue = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedSheet, "$this$ThemedSheet");
                if ((intValue & 17) == 16 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    ImageLoaders.AlbumDetailScreen((AlbumGroup) this.$album, ThreadMap_jvmKt.rememberComposableLambda(-1354630677, new ListsKt$ChoiceDialog$2((Function0) composerImpl.consume(SonoraThemeKt.LocalDismiss), 1), composerImpl), composerImpl, 56);
                }
                break;
            case 1:
                SliderState it = (SliderState) obj;
                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                int intValue2 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(it, "it");
                if ((intValue2 & 17) == 16 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.CircleShape;
                    BoxKt.Box(ImageKt.m34backgroundbw27NRU(ClipKt.m245shadows4CzXII$default(SizeKt.m103size3ABfNKs(Modifier.Companion.$$INSTANCE, 22), 2, roundedCornerShape, 28), ((SliderColors) this.$album).thumbColor, roundedCornerShape), composerImpl2, 0);
                }
                break;
            case 2:
                BoxWithConstraintsScopeImpl BoxWithConstraints = (BoxWithConstraintsScopeImpl) obj;
                ComposerImpl composerImpl3 = (ComposerImpl) obj2;
                int intValue3 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                if ((intValue3 & 6) == 0) {
                    intValue3 |= composerImpl3.changed(BoxWithConstraints) ? 4 : 2;
                }
                if ((intValue3 & 19) == 18 && composerImpl3.getSkipping()) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    ((ComposableLambdaImpl) this.$album).invoke((Object) new Dp(BoxWithConstraints.m76getMaxWidthD9Ej5fM()), (Object) composerImpl3, (Object) 0);
                }
                break;
            case 3:
                ColumnScopeInstance ThemedSheet2 = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl4 = (ComposerImpl) obj2;
                int intValue4 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedSheet2, "$this$ThemedSheet");
                if ((intValue4 & 17) == 16 && composerImpl4.getSkipping()) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    composerImpl4.startReplaceGroup(1962972959);
                    Object rememberedValue = composerImpl4.rememberedValue();
                    if (rememberedValue == Composer$Companion.Empty) {
                        rememberedValue = new Navigator();
                        composerImpl4.updateRememberedValue(rememberedValue);
                    }
                    composerImpl4.end(false);
                    NavigatorKt.NavigatorHost((Navigator) rememberedValue, null, false, ThreadMap_jvmKt.rememberComposableLambda(1509001577, new NowPlayingViewKt$NowPlayingScreen$2$4$1.AnonymousClass2((Track) this.$album, 2), composerImpl4), composerImpl4, 3072, 6);
                }
                break;
            default:
                RowScope ThemedRow = (RowScope) obj;
                ComposerImpl composerImpl5 = (ComposerImpl) obj2;
                int intValue5 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedRow, "$this$ThemedRow");
                if ((intValue5 & 17) == 16 && composerImpl5.getSkipping()) {
                    composerImpl5.skipToGroupEnd();
                } else {
                    ListsKt.m690ColorSwatcheYu_1M(((Color) this.$album).value, null, 28, false, null, composerImpl5, 384, 26);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
