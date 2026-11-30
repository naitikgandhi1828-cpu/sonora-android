package androidx.compose.material3;

import androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$5;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.material3.internal.MutableWindowInsets;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.modifier.ProvidableModifierLocal;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public abstract class ScaffoldKt {
    public static final float FabSpacing = 16;

    /* renamed from: Scaffold-TvnljyQ, reason: not valid java name */
    public static final void m220ScaffoldTvnljyQ(Modifier modifier, Function2 function2, final Function2 function22, Function2 function23, Function2 function24, int i, final long j, long j2, final WindowInsets windowInsets, final ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, final int i2) {
        int i3;
        int i4;
        Function2 function25;
        Function2 function26;
        Function2 function27;
        long m204contentColorForek8zF_U;
        Modifier modifier2;
        final Modifier modifier3;
        final Function2 function28;
        final Function2 function29;
        final Function2 function210;
        final int i5;
        final long j3;
        composerImpl.startRestartGroup(-1219521777);
        int i6 = i2 | 54;
        if ((i2 & 384) == 0) {
            i6 |= composerImpl.changedInstance(function22) ? 256 : 128;
        }
        int i7 = i6 | 224256;
        if ((1572864 & i2) == 0) {
            i7 |= composerImpl.changed(j) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i7 |= 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i7 |= composerImpl.changed(windowInsets) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i7 |= composerImpl.changedInstance(composableLambdaImpl) ? 536870912 : 268435456;
        }
        if ((306783379 & i7) == 306783378 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            modifier3 = modifier;
            function28 = function2;
            function29 = function23;
            function210 = function24;
            i5 = i;
            j3 = j2;
        } else {
            composerImpl.startDefaults();
            if ((i2 & 1) == 0 || composerImpl.getDefaultsInvalid()) {
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                i3 = i7 & (-29360129);
                i4 = 2;
                function25 = ComposableSingletons$ScaffoldKt.f5lambda1;
                function26 = ComposableSingletons$ScaffoldKt.f6lambda3;
                function27 = ComposableSingletons$ScaffoldKt.f7lambda4;
                m204contentColorForek8zF_U = ColorSchemeKt.m204contentColorForek8zF_U(j, composerImpl);
                modifier2 = companion;
            } else {
                composerImpl.skipToGroupEnd();
                i3 = i7 & (-29360129);
                modifier2 = modifier;
                function25 = function2;
                function26 = function23;
                function27 = function24;
                i4 = i;
                m204contentColorForek8zF_U = j2;
            }
            composerImpl.endDefaults();
            int i8 = (234881024 & i3) ^ 100663296;
            boolean z = (i8 > 67108864 && composerImpl.changed(windowInsets)) || (i3 & 100663296) == 67108864;
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (z || rememberedValue == obj) {
                rememberedValue = new MutableWindowInsets(windowInsets);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            MutableWindowInsets mutableWindowInsets = (MutableWindowInsets) rememberedValue;
            boolean changed = ((i8 > 67108864 && composerImpl.changed(windowInsets)) || (100663296 & i3) == 67108864) | composerImpl.changed(mutableWindowInsets);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changed || rememberedValue2 == obj) {
                rememberedValue2 = new ScaffoldKt$Scaffold$1$1(mutableWindowInsets, 0, windowInsets);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            ProvidableModifierLocal providableModifierLocal = WindowInsetsPaddingKt.ModifierLocalConsumedWindowInsets;
            SurfaceKt.m226SurfaceT9BRK9s(Actual_jvmKt.composed(modifier2, new DragGestureDetectorKt$detectDragGestures$5(1, (Function1) rememberedValue2)), null, j, m204contentColorForek8zF_U, 0.0f, 0.0f, ThreadMap_jvmKt.rememberComposableLambda(-1979205334, new ScaffoldKt$Scaffold$2(i4, function25, composableLambdaImpl, function26, function27, mutableWindowInsets, function22), composerImpl), composerImpl, ((i3 >> 12) & 896) | 12582912, 114);
            modifier3 = modifier2;
            function28 = function25;
            function29 = function26;
            function210 = function27;
            i5 = i4;
            j3 = m204contentColorForek8zF_U;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: androidx.compose.material3.ScaffoldKt$Scaffold$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Number) obj3).intValue();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i2 | 1);
                    ComposableLambdaImpl composableLambdaImpl2 = composableLambdaImpl;
                    long j4 = j;
                    long j5 = j3;
                    ScaffoldKt.m220ScaffoldTvnljyQ(Modifier.this, function28, function22, function29, function210, i5, j4, j5, windowInsets, composableLambdaImpl2, (ComposerImpl) obj2, updateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* renamed from: access$ScaffoldLayout-FMILGgc, reason: not valid java name */
    public static final void m221access$ScaffoldLayoutFMILGgc(final int i, final Function2 function2, final ComposableLambdaImpl composableLambdaImpl, final Function2 function22, final Function2 function23, final WindowInsets windowInsets, final Function2 function24, ComposerImpl composerImpl, final int i2) {
        int i3;
        composerImpl.startRestartGroup(-975511942);
        if ((i2 & 6) == 0) {
            i3 = (composerImpl.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerImpl.changedInstance(function2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerImpl.changedInstance(composableLambdaImpl) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= composerImpl.changedInstance(function22) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= composerImpl.changedInstance(function23) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= composerImpl.changed(windowInsets) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= composerImpl.changedInstance(function24) ? 1048576 : 524288;
        }
        if ((i3 & 599187) == 599186 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            boolean z = ((i3 & 112) == 32) | ((i3 & 7168) == 2048) | ((458752 & i3) == 131072) | ((57344 & i3) == 16384) | ((i3 & 14) == 4) | ((3670016 & i3) == 1048576) | ((i3 & 896) == 256);
            Object rememberedValue = composerImpl.rememberedValue();
            if (z || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new ScaffoldKt$Scaffold$2(function2, function22, function23, i, windowInsets, function24, composableLambdaImpl);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            LayoutIdKt.SubcomposeLayout((Modifier) null, (Function2) rememberedValue, composerImpl, 0, 1);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: androidx.compose.material3.ScaffoldKt$ScaffoldLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i2 | 1);
                    ComposableLambdaImpl composableLambdaImpl2 = composableLambdaImpl;
                    Function2 function25 = function22;
                    Function2 function26 = function23;
                    ScaffoldKt.m221access$ScaffoldLayoutFMILGgc(i, function2, composableLambdaImpl2, function25, function26, windowInsets, function24, (ComposerImpl) obj, updateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }
}
