package com.sonora.player.ui.nav;

import androidx.compose.animation.Scale;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.runtime.saveable.SaveableStateHolderImpl;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.IntSizeKt;
import com.sonora.player.tags.ID3TagWriter$$ExternalSyntheticLambda3;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda6;
import com.sonora.player.ui.common.Toasts$$ExternalSyntheticLambda0;
import com.sonora.player.ui.dsp.DSPHomeViewKt$ReverbCard$2;
import com.sonora.player.ui.nav.Navigator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public abstract class NavigatorKt {
    public static final StaticProvidableCompositionLocal LocalNavigator = new StaticProvidableCompositionLocal(new Toasts$$ExternalSyntheticLambda0(19));

    /* JADX WARN: Removed duplicated region for block: B:13:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void NavigatorHost(final Navigator navigator, Modifier modifier, boolean z, final ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i, int i2) {
        int i3;
        boolean z2;
        boolean changedInstance;
        Object rememberedValue;
        Modifier modifier2;
        boolean z3;
        RecomposeScopeImpl endRestartGroup;
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        composerImpl.startRestartGroup(-2057568988);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changedInstance(navigator) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i3 | 48;
        int i5 = i2 & 4;
        if (i5 != 0) {
            i4 = i3 | 432;
        } else if ((i & 384) == 0) {
            z2 = z;
            i4 |= composerImpl.changed(z2) ? 256 : 128;
            if ((i & 3072) == 0) {
                i4 |= composerImpl.changedInstance(composableLambdaImpl) ? 2048 : 1024;
            }
            if ((i4 & 1171) == 1170 || !composerImpl.getSkipping()) {
                final Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                boolean z4 = i5 == 0 ? true : z2;
                final SaveableStateHolderImpl rememberSaveableStateHolder = MathKt.rememberSaveableStateHolder(composerImpl);
                SnapshotStateList snapshotStateList = navigator.stack;
                boolean z5 = (z4 || snapshotStateList.isEmpty()) ? false : true;
                composerImpl.startReplaceGroup(-1038003931);
                changedInstance = composerImpl.changedInstance(navigator);
                rememberedValue = composerImpl.rememberedValue();
                if (!changedInstance || rememberedValue == Composer$Companion.Empty) {
                    rememberedValue = new NavigatorKt$$ExternalSyntheticLambda1(navigator, 0);
                    composerImpl.updateRememberedValue(rememberedValue);
                }
                composerImpl.end(false);
                IntSizeKt.BackHandler(z5, (Function0) rememberedValue, composerImpl, 0);
                final Navigator.Entry entry = (Navigator.Entry) CollectionsKt.lastOrNull(snapshotStateList);
                final int size = snapshotStateList.size();
                AnchoredGroupPath.CompositionLocalProvider(LocalNavigator.defaultProvidedValue$runtime_release(navigator), ThreadMap_jvmKt.rememberComposableLambda(756355172, new Function2() { // from class: com.sonora.player.ui.nav.NavigatorKt$NavigatorHost$2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ComposerImpl composerImpl2 = (ComposerImpl) obj;
                        if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                            composerImpl2.skipToGroupEnd();
                        } else {
                            Navigator.Entry entry2 = Navigator.Entry.this;
                            Pair pair = new Pair(Integer.valueOf(entry2 != null ? entry2.id : 0), Integer.valueOf(size));
                            Modifier then = companion.then(SizeKt.FillWholeMaxSize);
                            composerImpl2.startReplaceGroup(818381793);
                            Object rememberedValue2 = composerImpl2.rememberedValue();
                            if (rememberedValue2 == Composer$Companion.Empty) {
                                rememberedValue2 = new ID3TagWriter$$ExternalSyntheticLambda3(29);
                                composerImpl2.updateRememberedValue(rememberedValue2);
                            }
                            composerImpl2.end(false);
                            Scale.AnimatedContent(pair, then, (Function1) rememberedValue2, null, "navigator", null, ThreadMap_jvmKt.rememberComposableLambda(728079313, new DSPHomeViewKt$ReverbCard$2(navigator, rememberSaveableStateHolder, composableLambdaImpl, 2), composerImpl2), composerImpl2, 1597824, 40);
                        }
                        return Unit.INSTANCE;
                    }
                }, composerImpl), composerImpl, 56);
                modifier2 = companion;
                z3 = z4;
            } else {
                composerImpl.skipToGroupEnd();
                modifier2 = modifier;
                z3 = z2;
            }
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.block = new MenusKt$$ExternalSyntheticLambda6(navigator, modifier2, z3, composableLambdaImpl, i, i2);
                return;
            }
            return;
        }
        z2 = z;
        if ((i & 3072) == 0) {
        }
        if ((i4 & 1171) == 1170) {
        }
        final Modifier companion2 = Modifier.Companion.$$INSTANCE;
        if (i5 == 0) {
        }
        final SaveableStateHolderImpl rememberSaveableStateHolder2 = MathKt.rememberSaveableStateHolder(composerImpl);
        SnapshotStateList snapshotStateList2 = navigator.stack;
        if (z4) {
        }
        composerImpl.startReplaceGroup(-1038003931);
        changedInstance = composerImpl.changedInstance(navigator);
        rememberedValue = composerImpl.rememberedValue();
        if (!changedInstance) {
        }
        rememberedValue = new NavigatorKt$$ExternalSyntheticLambda1(navigator, 0);
        composerImpl.updateRememberedValue(rememberedValue);
        composerImpl.end(false);
        IntSizeKt.BackHandler(z5, (Function0) rememberedValue, composerImpl, 0);
        final Navigator.Entry entry2 = (Navigator.Entry) CollectionsKt.lastOrNull(snapshotStateList2);
        final int size2 = snapshotStateList2.size();
        AnchoredGroupPath.CompositionLocalProvider(LocalNavigator.defaultProvidedValue$runtime_release(navigator), ThreadMap_jvmKt.rememberComposableLambda(756355172, new Function2() { // from class: com.sonora.player.ui.nav.NavigatorKt$NavigatorHost$2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    Navigator.Entry entry22 = Navigator.Entry.this;
                    Pair pair = new Pair(Integer.valueOf(entry22 != null ? entry22.id : 0), Integer.valueOf(size2));
                    Modifier then = companion2.then(SizeKt.FillWholeMaxSize);
                    composerImpl2.startReplaceGroup(818381793);
                    Object rememberedValue2 = composerImpl2.rememberedValue();
                    if (rememberedValue2 == Composer$Companion.Empty) {
                        rememberedValue2 = new ID3TagWriter$$ExternalSyntheticLambda3(29);
                        composerImpl2.updateRememberedValue(rememberedValue2);
                    }
                    composerImpl2.end(false);
                    Scale.AnimatedContent(pair, then, (Function1) rememberedValue2, null, "navigator", null, ThreadMap_jvmKt.rememberComposableLambda(728079313, new DSPHomeViewKt$ReverbCard$2(navigator, rememberSaveableStateHolder2, composableLambdaImpl, 2), composerImpl2), composerImpl2, 1597824, 40);
                }
                return Unit.INSTANCE;
            }
        }, composerImpl), composerImpl, 56);
        modifier2 = companion2;
        z3 = z4;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }
}
