package com.sonora.player.ui.nav;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.util.MathHelpersKt;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.library.AlbumGroup;
import com.sonora.player.ui.browse.SearchViewKt$SearchView$4$1$1$4$$ExternalSyntheticLambda0;
import com.sonora.player.ui.common.MenusKt$MenuEntries$1$1;
import com.sonora.player.ui.common.SonoraThemeKt;
import com.sonora.player.ui.player.InfoRow;
import com.sonora.player.ui.player.InfoSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class NavigatorKt$NavigatorHost$2$2$2$1 implements Function2 {
    public final /* synthetic */ Object $content;
    public final /* synthetic */ int $id;
    public final /* synthetic */ Navigator $navigator;
    public final /* synthetic */ int $r8$classId = 0;
    public final /* synthetic */ Object $root;

    /* renamed from: com.sonora.player.ui.nav.NavigatorKt$NavigatorHost$2$2$2$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function2 {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ ComposableLambdaImpl $root;

        public /* synthetic */ AnonymousClass1(ComposableLambdaImpl composableLambdaImpl, int i) {
            this.$r8$classId = i;
            this.$root = composableLambdaImpl;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    ComposerImpl composerImpl = (ComposerImpl) obj;
                    if ((((Number) obj2).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                    } else {
                        this.$root.invoke(composerImpl, 0);
                    }
                    break;
                default:
                    ComposerImpl composerImpl2 = (ComposerImpl) obj;
                    if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    } else {
                        FillElement fillElement = SizeKt.FillWholeMaxSize;
                        MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                        int i = composerImpl2.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl2.currentCompositionLocalScope();
                        Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl2, fillElement);
                        ComposeUiNode.Companion.getClass();
                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                        composerImpl2.startReusableNode();
                        if (composerImpl2.inserting) {
                            composerImpl2.createNode(layoutNode$Companion$Constructor$1);
                        } else {
                            composerImpl2.useNode();
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl2, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                        AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                        if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i))) {
                            Scale$$ExternalSyntheticOutline0.m(i, composerImpl2, i, composeUiNode$Companion$SetModifier$1);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier, ComposeUiNode.Companion.SetModifier);
                        this.$root.invoke((Object) BoxScopeInstance.INSTANCE, (Object) composerImpl2, (Object) 6);
                        composerImpl2.end(true);
                    }
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    public NavigatorKt$NavigatorHost$2$2$2$1(int i, Function2 function2, Navigator navigator, ComposableLambdaImpl composableLambdaImpl) {
        this.$id = i;
        this.$content = function2;
        this.$navigator = navigator;
        this.$root = composableLambdaImpl;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AlbumGroup albumGroup;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ComposerImpl composerImpl = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else if (this.$id == 0) {
                    composerImpl.startReplaceGroup(261060706);
                    AnchoredGroupPath.CompositionLocalProvider(SonoraThemeKt.LocalBackAction.defaultProvidedValue$runtime_release(null), ThreadMap_jvmKt.rememberComposableLambda(1059234695, new AnonymousClass1((ComposableLambdaImpl) this.$root, 0), composerImpl), composerImpl, 56);
                    composerImpl.end(false);
                } else {
                    Function2 function2 = (Function2) this.$content;
                    if (function2 != null) {
                        composerImpl.startReplaceGroup(261201322);
                        StaticProvidableCompositionLocal staticProvidableCompositionLocal = SonoraThemeKt.LocalBackAction;
                        composerImpl.startReplaceGroup(-1099950489);
                        Navigator navigator = this.$navigator;
                        boolean changedInstance = composerImpl.changedInstance(navigator);
                        Object rememberedValue = composerImpl.rememberedValue();
                        if (changedInstance || rememberedValue == Composer$Companion.Empty) {
                            rememberedValue = new NavigatorKt$$ExternalSyntheticLambda1(navigator, 10);
                            composerImpl.updateRememberedValue(rememberedValue);
                        }
                        composerImpl.end(false);
                        AnchoredGroupPath.CompositionLocalProvider(staticProvidableCompositionLocal.defaultProvidedValue$runtime_release((Function0) rememberedValue), ThreadMap_jvmKt.rememberComposableLambda(-1239132240, new MenusKt$MenuEntries$1$1(4, function2), composerImpl), composerImpl, 56);
                        composerImpl.end(false);
                    } else {
                        composerImpl.startReplaceGroup(261333940);
                        composerImpl.end(false);
                    }
                }
                break;
            default:
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    int i = 0;
                    for (InfoRow infoRow : ((InfoSection) this.$content).rows) {
                        int i2 = i + 1;
                        if (this.$id == 0 && i == 0 && (albumGroup = (AlbumGroup) this.$root) != null) {
                            composerImpl2.startReplaceGroup(1609044437);
                            composerImpl2.startReplaceGroup(1991568956);
                            Navigator navigator2 = this.$navigator;
                            boolean changedInstance2 = composerImpl2.changedInstance(navigator2) | composerImpl2.changedInstance(albumGroup);
                            Object rememberedValue2 = composerImpl2.rememberedValue();
                            if (changedInstance2 || rememberedValue2 == Composer$Companion.Empty) {
                                rememberedValue2 = new SearchViewKt$SearchView$4$1$1$4$$ExternalSyntheticLambda0(navigator2, albumGroup, 2);
                                composerImpl2.updateRememberedValue(rememberedValue2);
                            }
                            composerImpl2.end(false);
                            MathHelpersKt.InfoLine(infoRow, (Function0) rememberedValue2, composerImpl2, 0, 0);
                            composerImpl2.end(false);
                        } else {
                            composerImpl2.startReplaceGroup(1609173614);
                            MathHelpersKt.InfoLine(infoRow, null, composerImpl2, 0, 2);
                            composerImpl2.end(false);
                        }
                        i = i2;
                    }
                }
                break;
        }
        return Unit.INSTANCE;
    }

    public NavigatorKt$NavigatorHost$2$2$2$1(InfoSection infoSection, int i, AlbumGroup albumGroup, Navigator navigator) {
        this.$content = infoSection;
        this.$id = i;
        this.$root = albumGroup;
        this.$navigator = navigator;
    }
}
