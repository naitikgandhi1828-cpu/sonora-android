package androidx.compose.material3;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.DecayAnimationSpecImpl;
import androidx.compose.foundation.gestures.DraggableElement;
import androidx.compose.foundation.gestures.DraggableKt;
import androidx.compose.foundation.gestures.DraggableState;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$Center$1;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.Arrangement$Top$1;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.LimitInsets;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.material3.SurfaceKt$Surface$1;
import androidx.compose.material3.internal.Strings_androidKt;
import androidx.compose.material3.tokens.TopAppBarLargeTokens;
import androidx.compose.material3.tokens.TopAppBarSmallTokens;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.Pending$keyMap$2;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Recomposer$effectJob$1$1;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.HorizontalAlignmentLine;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.NodeCoordinator$drawBlock$1;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.ClearAndSetSemanticsElement;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.Velocity;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import coil.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.math.MathKt;
import okhttp3.Request;

/* loaded from: classes.dex */
public abstract class AppBarKt {
    public static final float TopAppBarHorizontalPadding;
    public static final float TopAppBarTitleInset;
    public static final CubicBezierEasing TopTitleAlphaEasing = new CubicBezierEasing(0.8f, 0.0f, 0.8f, 0.15f);
    public static final float LargeTitleBottomPadding = 28;

    static {
        float f = 4;
        TopAppBarHorizontalPadding = f;
        TopAppBarTitleInset = 16 - f;
    }

    /* renamed from: CenterAlignedTopAppBar-GHTll3U, reason: not valid java name */
    public static final void m199CenterAlignedTopAppBarGHTll3U(final ComposableLambdaImpl composableLambdaImpl, Modifier modifier, final Function2 function2, final Function3 function3, final float f, final WindowInsets windowInsets, final TopAppBarColors topAppBarColors, final Request.Builder builder, ComposerImpl composerImpl, final int i) {
        int i2;
        Modifier modifier2;
        final Modifier modifier3;
        composerImpl.startRestartGroup(1952988048);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(composableLambdaImpl) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i & 384) == 0) {
            i3 |= composerImpl.changedInstance(function2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerImpl.changedInstance(function3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerImpl.changed(f) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= composerImpl.changed(windowInsets) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= composerImpl.changed(topAppBarColors) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= composerImpl.changed(builder) ? 8388608 : 4194304;
        }
        if ((4793491 & i3) == 4793490 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            modifier3 = modifier;
        } else {
            composerImpl.startDefaults();
            if ((i & 1) == 0 || composerImpl.getDefaultsInvalid()) {
                modifier2 = Modifier.Companion.$$INSTANCE;
            } else {
                composerImpl.skipToGroupEnd();
                modifier2 = modifier;
            }
            composerImpl.endDefaults();
            int i4 = ((i3 >> 3) & 14) | 3072 | ((i3 << 3) & 112);
            int i5 = i3 << 6;
            m201SingleRowTopAppBarcJHQLPU(modifier2, composableLambdaImpl, TypographyKt.getValue(TopAppBarSmallTokens.HeadlineFont, composerImpl), function2, function3, (Dp.m572equalsimpl0(f, Float.NaN) || Dp.m572equalsimpl0(f, Float.POSITIVE_INFINITY)) ? TopAppBarDefaults.TopAppBarExpandedHeight : f, windowInsets, topAppBarColors, builder, composerImpl, i4 | (57344 & i5) | (458752 & i5) | (29360128 & i5) | (234881024 & i5) | (i5 & 1879048192));
            modifier3 = modifier2;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: androidx.compose.material3.AppBarKt$CenterAlignedTopAppBar$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    ComposableLambdaImpl composableLambdaImpl2 = ComposableLambdaImpl.this;
                    float f2 = f;
                    WindowInsets windowInsets2 = windowInsets;
                    AppBarKt.m199CenterAlignedTopAppBarGHTll3U(composableLambdaImpl2, modifier3, function2, function3, f2, windowInsets2, topAppBarColors, builder, (ComposerImpl) obj, updateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* renamed from: LargeTopAppBar-oKE7A98, reason: not valid java name */
    public static final void m200LargeTopAppBaroKE7A98(final ComposableLambdaImpl composableLambdaImpl, Modifier modifier, final Function2 function2, final Function3 function3, final float f, final float f2, final WindowInsets windowInsets, final TopAppBarColors topAppBarColors, final Request.Builder builder, ComposerImpl composerImpl, final int i) {
        int i2;
        Modifier modifier2;
        final Modifier modifier3;
        composerImpl.startRestartGroup(-630005584);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(composableLambdaImpl) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i & 384) == 0) {
            i3 |= composerImpl.changedInstance(function2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerImpl.changedInstance(function3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerImpl.changed(f) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= composerImpl.changed(f2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= composerImpl.changed(windowInsets) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= composerImpl.changed(topAppBarColors) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i3 |= composerImpl.changed(builder) ? 67108864 : 33554432;
        }
        if ((38347923 & i3) == 38347922 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            modifier3 = modifier;
        } else {
            composerImpl.startDefaults();
            if ((i & 1) == 0 || composerImpl.getDefaultsInvalid()) {
                modifier2 = Modifier.Companion.$$INSTANCE;
            } else {
                composerImpl.skipToGroupEnd();
                modifier2 = modifier;
            }
            composerImpl.endDefaults();
            TextStyle value = TypographyKt.getValue(TopAppBarLargeTokens.HeadlineFont, composerImpl);
            TextStyle value2 = TypographyKt.getValue(TopAppBarSmallTokens.HeadlineFont, composerImpl);
            float f3 = (Dp.m572equalsimpl0(f, Float.NaN) || Dp.m572equalsimpl0(f, Float.POSITIVE_INFINITY)) ? TopAppBarDefaults.LargeAppBarCollapsedHeight : f;
            float f4 = (Dp.m572equalsimpl0(f2, Float.NaN) || Dp.m572equalsimpl0(f2, Float.POSITIVE_INFINITY)) ? TopAppBarDefaults.LargeAppBarExpandedHeight : f2;
            int i4 = i3 << 12;
            Modifier modifier4 = modifier2;
            m202TwoRowsTopAppBarnS6u9G4(modifier4, composableLambdaImpl, value, LargeTitleBottomPadding, composableLambdaImpl, value2, function2, function3, f3, f4, windowInsets, topAppBarColors, builder, composerImpl, ((i3 >> 3) & 14) | 3072 | ((i3 << 3) & 112) | (57344 & i4) | (3670016 & i4) | (i4 & 29360128), (i3 >> 18) & 1022);
            modifier3 = modifier2;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: androidx.compose.material3.AppBarKt$LargeTopAppBar$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    ComposableLambdaImpl composableLambdaImpl2 = ComposableLambdaImpl.this;
                    float f5 = f2;
                    WindowInsets windowInsets2 = windowInsets;
                    AppBarKt.m200LargeTopAppBaroKE7A98(composableLambdaImpl2, modifier3, function2, function3, f, f5, windowInsets2, topAppBarColors, builder, (ComposerImpl) obj, updateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* renamed from: SingleRowTopAppBar-cJHQLPU, reason: not valid java name */
    public static final void m201SingleRowTopAppBarcJHQLPU(final Modifier modifier, final ComposableLambdaImpl composableLambdaImpl, final TextStyle textStyle, final Function2 function2, final Function3 function3, final float f, final WindowInsets windowInsets, final TopAppBarColors topAppBarColors, final Request.Builder builder, ComposerImpl composerImpl, final int i) {
        int i2;
        composerImpl.startRestartGroup(-342194911);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(composableLambdaImpl) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(textStyle) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changed(true) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImpl.changedInstance(function2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImpl.changedInstance(function3) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerImpl.changed(f) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerImpl.changed(windowInsets) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= composerImpl.changed(topAppBarColors) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= composerImpl.changed(builder) ? 536870912 : 268435456;
        }
        if ((306783379 & i2) == 306783378 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            if (Float.isNaN(f) || f == Float.POSITIVE_INFINITY) {
                throw new IllegalArgumentException("The expandedHeight is expected to be specified and finite");
            }
            final float coerceAtLeast = Collections.coerceAtLeast(((Density) composerImpl.consume(CompositionLocalsKt.LocalDensity)).mo59toPx0680j_4(f), 0.0f);
            int i3 = i2 & 1879048192;
            boolean changed = (i3 == 536870912) | composerImpl.changed(coerceAtLeast);
            Object rememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
            if (changed || rememberedValue == neverEqualPolicy) {
                rememberedValue = new Function0() { // from class: androidx.compose.material3.AppBarKt$SingleRowTopAppBar$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        TopAppBarState topAppBarState;
                        Request.Builder builder2 = Request.Builder.this;
                        Float valueOf = (builder2 == null || (topAppBarState = (TopAppBarState) builder2.url) == null) ? null : Float.valueOf(topAppBarState.heightOffsetLimit$delegate.getFloatValue());
                        float f2 = -coerceAtLeast;
                        if (!Intrinsics.areEqual(valueOf, f2)) {
                            TopAppBarState topAppBarState2 = builder2 != null ? (TopAppBarState) builder2.url : null;
                            if (topAppBarState2 != null) {
                                topAppBarState2.heightOffsetLimit$delegate.setFloatValue(f2);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                composerImpl.updateRememberedValue(rememberedValue);
            }
            AnchoredGroupPath.SideEffect((Function0) rememberedValue, composerImpl);
            boolean z = i3 == 536870912;
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (z || rememberedValue2 == neverEqualPolicy) {
                rememberedValue2 = AnchoredGroupPath.derivedStateOf(new Pending$keyMap$2(18, builder));
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            long m228containerColorvNxB06k$material3_release = topAppBarColors.m228containerColorvNxB06k$material3_release(((Number) ((State) rememberedValue2).getValue()).floatValue());
            Continuation continuation = null;
            State m17animateColorAsStateeuL9pac = SingleValueAnimationKt.m17animateColorAsStateeuL9pac(m228containerColorvNxB06k$material3_release, AnimatableKt.spring$default(0.0f, 400.0f, null, 5), null, composerImpl, 48, 12);
            final ComposableLambdaImpl rememberComposableLambda = ThreadMap_jvmKt.rememberComposableLambda(1370231018, new AppBarKt$TwoRowsTopAppBar$actionsRow$1(function3, 1), composerImpl);
            composerImpl.startReplaceGroup(-1193605157);
            Modifier modifier2 = Modifier.Companion.$$INSTANCE;
            if (builder != null) {
                Orientation orientation = Orientation.Vertical;
                boolean z2 = i3 == 536870912;
                Object rememberedValue3 = composerImpl.rememberedValue();
                if (z2 || rememberedValue3 == neverEqualPolicy) {
                    rememberedValue3 = new AppBarKt$TwoRowsTopAppBar$appBarDragModifier$1$1(builder, 1);
                    composerImpl.updateRememberedValue(rememberedValue3);
                }
                DraggableState rememberDraggableState = DraggableKt.rememberDraggableState((Function1) rememberedValue3, composerImpl);
                boolean z3 = i3 == 536870912;
                Object rememberedValue4 = composerImpl.rememberedValue();
                if (z3 || rememberedValue4 == neverEqualPolicy) {
                    rememberedValue4 = new AppBarKt$TwoRowsTopAppBar$appBarDragModifier$2$1(builder, continuation, 1);
                    composerImpl.updateRememberedValue(rememberedValue4);
                }
                modifier2 = modifier2.then(new DraggableElement(rememberDraggableState, orientation, (r19 & 4) != 0, (r19 & 8) != 0 ? null : null, (r19 & 16) != 0 ? false : false, DraggableKt.NoOpOnDragStarted, (Function3) rememberedValue4, (r19 & 128) != 0 ? false : false));
            }
            composerImpl.end(false);
            SurfaceKt.m226SurfaceT9BRK9s(modifier.then(modifier2), null, ((Color) m17animateColorAsStateeuL9pac.getValue()).value, 0L, 0.0f, 0.0f, ThreadMap_jvmKt.rememberComposableLambda(-1943739546, new Function2() { // from class: androidx.compose.material3.AppBarKt$SingleRowTopAppBar$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ComposerImpl composerImpl2 = (ComposerImpl) obj;
                    if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    } else {
                        Modifier m99heightInVpY3zN4$default = SizeKt.m99heightInVpY3zN4$default(ClipKt.clipToBounds(WindowInsetsPaddingKt.windowInsetsPadding(Modifier.Companion.$$INSTANCE, WindowInsets.this)), 0.0f, f, 1);
                        Request.Builder builder2 = builder;
                        boolean changed2 = composerImpl2.changed(builder2);
                        Object rememberedValue5 = composerImpl2.rememberedValue();
                        if (changed2 || rememberedValue5 == Composer$Companion.Empty) {
                            rememberedValue5 = new AppBarKt$TwoRowsTopAppBar$6$$ExternalSyntheticLambda1(builder2, 1);
                            composerImpl2.updateRememberedValue(rememberedValue5);
                        }
                        ScrolledOffset scrolledOffset = (ScrolledOffset) rememberedValue5;
                        TopAppBarColors topAppBarColors2 = topAppBarColors;
                        long j = topAppBarColors2.navigationIconContentColor;
                        Arrangement$Center$1 arrangement$Center$1 = Arrangement.Center;
                        ComposableLambdaImpl composableLambdaImpl2 = rememberComposableLambda;
                        AppBarKt.m203access$TopAppBarLayoutkXwM9vE(m99heightInVpY3zN4$default, scrolledOffset, j, topAppBarColors2.titleContentColor, topAppBarColors2.actionIconContentColor, composableLambdaImpl, textStyle, 1.0f, arrangement$Center$1, arrangement$Center$1, 0, false, function2, composableLambdaImpl2, composerImpl2, 113246208, 3126);
                    }
                    return Unit.INSTANCE;
                }
            }, composerImpl), composerImpl, 12582912, 122);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: androidx.compose.material3.AppBarKt$SingleRowTopAppBar$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    ComposableLambdaImpl composableLambdaImpl2 = composableLambdaImpl;
                    WindowInsets windowInsets2 = windowInsets;
                    TopAppBarColors topAppBarColors2 = topAppBarColors;
                    AppBarKt.m201SingleRowTopAppBarcJHQLPU(Modifier.this, composableLambdaImpl2, textStyle, function2, function3, f, windowInsets2, topAppBarColors2, builder, (ComposerImpl) obj, updateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* renamed from: TwoRowsTopAppBar-nS6u9G4, reason: not valid java name */
    public static final void m202TwoRowsTopAppBarnS6u9G4(final Modifier modifier, final ComposableLambdaImpl composableLambdaImpl, final TextStyle textStyle, final float f, final ComposableLambdaImpl composableLambdaImpl2, final TextStyle textStyle2, final Function2 function2, final Function3 function3, final float f2, final float f3, final WindowInsets windowInsets, final TopAppBarColors topAppBarColors, final Request.Builder builder, ComposerImpl composerImpl, final int i, final int i2) {
        int i3;
        int i4;
        TopAppBarState topAppBarState;
        composerImpl.startRestartGroup(1169193376);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImpl.changedInstance(composableLambdaImpl) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerImpl.changed(textStyle) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerImpl.changed(f) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerImpl.changedInstance(composableLambdaImpl2) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= composerImpl.changed(textStyle2) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= composerImpl.changedInstance(function2) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= composerImpl.changedInstance(function3) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= composerImpl.changed(f2) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= composerImpl.changed(f3) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (composerImpl.changed(windowInsets) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerImpl.changed(topAppBarColors) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= composerImpl.changed(builder) ? 256 : 128;
        }
        int i5 = i4;
        if ((i3 & 306783379) == 306783378 && (i5 & 147) == 146 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            if (Float.isNaN(f2) || f2 == Float.POSITIVE_INFINITY) {
                throw new IllegalArgumentException("The collapsedHeight is expected to be specified and finite");
            }
            if (Float.isNaN(f3) || f3 == Float.POSITIVE_INFINITY) {
                throw new IllegalArgumentException("The expandedHeight is expected to be specified and finite");
            }
            if (Float.compare(f3, f2) < 0) {
                throw new IllegalArgumentException("The expandedHeight is expected to be greater or equal to the collapsedHeight");
            }
            Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
            Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
            final Ref$IntRef ref$IntRef = new Ref$IntRef();
            Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
            ref$FloatRef.element = density.mo59toPx0680j_4(f3);
            ref$FloatRef2.element = density.mo59toPx0680j_4(f2);
            ref$IntRef.element = density.mo53roundToPx0680j_4(f);
            int i6 = i5 & 896;
            boolean changed = (i6 == 256) | composerImpl.changed(ref$FloatRef2.element) | composerImpl.changed(ref$FloatRef.element);
            Object rememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
            if (changed || rememberedValue == neverEqualPolicy) {
                rememberedValue = new NodeCoordinator$drawBlock$1.AnonymousClass1(builder, ref$FloatRef2, ref$FloatRef, 5);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            AnchoredGroupPath.SideEffect((Function0) rememberedValue, composerImpl);
            float collapsedFraction = (builder == null || (topAppBarState = (TopAppBarState) builder.url) == null) ? 0.0f : topAppBarState.getCollapsedFraction();
            long m228containerColorvNxB06k$material3_release = topAppBarColors.m228containerColorvNxB06k$material3_release(collapsedFraction);
            final ComposableLambdaImpl rememberComposableLambda = ThreadMap_jvmKt.rememberComposableLambda(-89435287, new AppBarKt$TwoRowsTopAppBar$actionsRow$1(function3, 0), composerImpl);
            final float transform = TopTitleAlphaEasing.transform(collapsedFraction);
            final float f4 = 1.0f - collapsedFraction;
            boolean z = collapsedFraction < 0.5f;
            final boolean z2 = !z;
            composerImpl.startReplaceGroup(1641266888);
            Modifier modifier2 = Modifier.Companion.$$INSTANCE;
            if (builder != null) {
                Orientation orientation = Orientation.Vertical;
                boolean z3 = i6 == 256;
                Object rememberedValue2 = composerImpl.rememberedValue();
                if (z3 || rememberedValue2 == neverEqualPolicy) {
                    rememberedValue2 = new AppBarKt$TwoRowsTopAppBar$appBarDragModifier$1$1(builder, 0);
                    composerImpl.updateRememberedValue(rememberedValue2);
                }
                DraggableState rememberDraggableState = DraggableKt.rememberDraggableState((Function1) rememberedValue2, composerImpl);
                boolean z4 = i6 == 256;
                Object rememberedValue3 = composerImpl.rememberedValue();
                if (z4 || rememberedValue3 == neverEqualPolicy) {
                    rememberedValue3 = new AppBarKt$TwoRowsTopAppBar$appBarDragModifier$2$1(builder, null, 0);
                    composerImpl.updateRememberedValue(rememberedValue3);
                }
                modifier2 = modifier2.then(new DraggableElement(rememberDraggableState, orientation, (r19 & 4) != 0, (r19 & 8) != 0 ? null : null, (r19 & 16) != 0 ? false : false, DraggableKt.NoOpOnDragStarted, (Function3) rememberedValue3, (r19 & 128) != 0 ? false : false));
            }
            composerImpl.end(false);
            final boolean z5 = z;
            SurfaceKt.m226SurfaceT9BRK9s(modifier.then(modifier2), null, m228containerColorvNxB06k$material3_release, 0L, 0.0f, 0.0f, ThreadMap_jvmKt.rememberComposableLambda(-1350062619, new Function2() { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ComposerImpl composerImpl2 = (ComposerImpl) obj;
                    if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    } else {
                        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                        ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl2, 0);
                        int i7 = composerImpl2.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl2.currentCompositionLocalScope();
                        Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl2, companion);
                        ComposeUiNode.Companion.getClass();
                        Function0 function0 = ComposeUiNode.Companion.Constructor;
                        composerImpl2.startReusableNode();
                        if (composerImpl2.inserting) {
                            composerImpl2.createNode(function0);
                        } else {
                            composerImpl2.useNode();
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl2, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                        AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                        if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i7))) {
                            Scale$$ExternalSyntheticOutline0.m(i7, composerImpl2, i7, composeUiNode$Companion$SetModifier$1);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier, ComposeUiNode.Companion.SetModifier);
                        WindowInsets windowInsets2 = WindowInsets.this;
                        Modifier clipToBounds = ClipKt.clipToBounds(WindowInsetsPaddingKt.windowInsetsPadding(companion, windowInsets2));
                        float f5 = f2;
                        Modifier m99heightInVpY3zN4$default = SizeKt.m99heightInVpY3zN4$default(clipToBounds, 0.0f, f5, 1);
                        AppBarKt$TwoRowsTopAppBar$6$$ExternalSyntheticLambda0 appBarKt$TwoRowsTopAppBar$6$$ExternalSyntheticLambda0 = new AppBarKt$TwoRowsTopAppBar$6$$ExternalSyntheticLambda0();
                        TopAppBarColors topAppBarColors2 = topAppBarColors;
                        long j = topAppBarColors2.navigationIconContentColor;
                        Arrangement$Center$1 arrangement$Center$1 = Arrangement.Center;
                        Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
                        ComposableLambdaImpl composableLambdaImpl3 = rememberComposableLambda;
                        AppBarKt.m203access$TopAppBarLayoutkXwM9vE(m99heightInVpY3zN4$default, appBarKt$TwoRowsTopAppBar$6$$ExternalSyntheticLambda0, j, topAppBarColors2.titleContentColor, topAppBarColors2.actionIconContentColor, composableLambdaImpl2, textStyle2, transform, arrangement$Center$1, arrangement$End$1, 0, z5, function2, composableLambdaImpl3, composerImpl2, 905969712, 3078);
                        Modifier m99heightInVpY3zN4$default2 = SizeKt.m99heightInVpY3zN4$default(ClipKt.clipToBounds(WindowInsetsPaddingKt.windowInsetsPadding(companion, new LimitInsets(windowInsets2, OffsetKt.Horizontal))), 0.0f, f3 - f5, 1);
                        Request.Builder builder2 = builder;
                        boolean changed2 = composerImpl2.changed(builder2);
                        Object rememberedValue4 = composerImpl2.rememberedValue();
                        if (changed2 || rememberedValue4 == Composer$Companion.Empty) {
                            rememberedValue4 = new AppBarKt$TwoRowsTopAppBar$6$$ExternalSyntheticLambda1(builder2, 0);
                            composerImpl2.updateRememberedValue(rememberedValue4);
                        }
                        Arrangement$Top$1 arrangement$Top$1 = Arrangement.Bottom;
                        int i8 = ref$IntRef.element;
                        ComposableLambdaImpl composableLambdaImpl4 = ComposableSingletons$AppBarKt.f2lambda17;
                        ComposableLambdaImpl composableLambdaImpl5 = ComposableSingletons$AppBarKt.f3lambda18;
                        AppBarKt.m203access$TopAppBarLayoutkXwM9vE(m99heightInVpY3zN4$default2, (ScrolledOffset) rememberedValue4, topAppBarColors2.navigationIconContentColor, topAppBarColors2.titleContentColor, topAppBarColors2.actionIconContentColor, composableLambdaImpl, textStyle, f4, arrangement$Top$1, arrangement$End$1, i8, z2, composableLambdaImpl4, composableLambdaImpl5, composerImpl2, 905969664, 3456);
                        composerImpl2.end(true);
                    }
                    return Unit.INSTANCE;
                }
            }, composerImpl), composerImpl, 12582912, 122);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$7
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(i2);
                    ComposableLambdaImpl composableLambdaImpl3 = composableLambdaImpl;
                    ComposableLambdaImpl composableLambdaImpl4 = composableLambdaImpl2;
                    WindowInsets windowInsets2 = windowInsets;
                    TopAppBarColors topAppBarColors2 = topAppBarColors;
                    AppBarKt.m202TwoRowsTopAppBarnS6u9G4(Modifier.this, composableLambdaImpl3, textStyle, f, composableLambdaImpl4, textStyle2, function2, function3, f2, f3, windowInsets2, topAppBarColors2, builder, (ComposerImpl) obj, updateChangedFlags, updateChangedFlags2);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* renamed from: access$TopAppBarLayout-kXwM9vE, reason: not valid java name */
    public static final void m203access$TopAppBarLayoutkXwM9vE(final Modifier modifier, final ScrolledOffset scrolledOffset, final long j, final long j2, final long j3, final ComposableLambdaImpl composableLambdaImpl, final TextStyle textStyle, final float f, final Arrangement.Vertical vertical, final Arrangement.Horizontal horizontal, final int i, final boolean z, final Function2 function2, final ComposableLambdaImpl composableLambdaImpl2, ComposerImpl composerImpl, final int i2, final int i3) {
        int i4;
        int i5;
        Modifier modifier2;
        composerImpl.startRestartGroup(-742442296);
        if ((i2 & 6) == 0) {
            i4 = (composerImpl.changed(modifier) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= (i2 & 64) == 0 ? composerImpl.changed(scrolledOffset) : composerImpl.changedInstance(scrolledOffset) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= composerImpl.changed(j) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= composerImpl.changed(j2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= composerImpl.changed(j3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= composerImpl.changedInstance(composableLambdaImpl) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= composerImpl.changed(textStyle) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= composerImpl.changed(f) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= composerImpl.changed(vertical) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i4 |= composerImpl.changed(horizontal) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = (composerImpl.changed(i) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= composerImpl.changed(z) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= composerImpl.changedInstance(function2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= composerImpl.changedInstance(composableLambdaImpl2) ? 2048 : 1024;
        }
        if ((i4 & 306783379) == 306783378 && (i5 & 1171) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            boolean z2 = ((i4 & 112) == 32 || ((i4 & 64) != 0 && composerImpl.changedInstance(scrolledOffset))) | ((1879048192 & i4) == 536870912) | ((234881024 & i4) == 67108864) | ((i5 & 14) == 4);
            Object rememberedValue = composerImpl.rememberedValue();
            if (z2 || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new MeasurePolicy() { // from class: androidx.compose.material3.AppBarKt$TopAppBarLayout$2$1
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* renamed from: measure-3p2s80s */
                    public final MeasureResult mo12measure3p2s80s(final MeasureScope measureScope, List list, final long j4) {
                        int m565getMaxWidthimpl;
                        int size = list.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            Measurable measurable = (Measurable) list.get(i6);
                            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable), "navigationIcon")) {
                                final Placeable mo415measureBRTryo0 = measurable.mo415measureBRTryo0(Constraints.m558copyZbe2FdA$default(j4, 0, 0, 0, 0, 14));
                                int size2 = list.size();
                                for (int i7 = 0; i7 < size2; i7++) {
                                    Measurable measurable2 = (Measurable) list.get(i7);
                                    if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable2), "actionIcons")) {
                                        final Placeable mo415measureBRTryo02 = measurable2.mo415measureBRTryo0(Constraints.m558copyZbe2FdA$default(j4, 0, 0, 0, 0, 14));
                                        if (Constraints.m565getMaxWidthimpl(j4) == Integer.MAX_VALUE) {
                                            m565getMaxWidthimpl = Constraints.m565getMaxWidthimpl(j4);
                                        } else {
                                            m565getMaxWidthimpl = (Constraints.m565getMaxWidthimpl(j4) - mo415measureBRTryo0.width) - mo415measureBRTryo02.width;
                                            if (m565getMaxWidthimpl < 0) {
                                                m565getMaxWidthimpl = 0;
                                            }
                                        }
                                        int i8 = m565getMaxWidthimpl;
                                        int size3 = list.size();
                                        for (int i9 = 0; i9 < size3; i9++) {
                                            Measurable measurable3 = (Measurable) list.get(i9);
                                            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable3), "title")) {
                                                final Placeable mo415measureBRTryo03 = measurable3.mo415measureBRTryo0(Constraints.m558copyZbe2FdA$default(j4, 0, i8, 0, 0, 12));
                                                HorizontalAlignmentLine horizontalAlignmentLine = AlignmentLineKt.LastBaseline;
                                                final int i10 = mo415measureBRTryo03.get(horizontalAlignmentLine) != Integer.MIN_VALUE ? mo415measureBRTryo03.get(horizontalAlignmentLine) : 0;
                                                float offset = ScrolledOffset.this.offset();
                                                int m564getMaxHeightimpl = Constraints.m564getMaxHeightimpl(j4) == Integer.MAX_VALUE ? Constraints.m564getMaxHeightimpl(j4) : Constraints.m564getMaxHeightimpl(j4) + (Float.isNaN(offset) ? 0 : MathKt.roundToInt(offset));
                                                int m565getMaxWidthimpl2 = Constraints.m565getMaxWidthimpl(j4);
                                                final int i11 = i;
                                                final Arrangement.Horizontal horizontal2 = horizontal;
                                                final Arrangement.Vertical vertical2 = vertical;
                                                final int i12 = m564getMaxHeightimpl;
                                                return measureScope.layout$1(m565getMaxWidthimpl2, m564getMaxHeightimpl, EmptyMap.INSTANCE, new Function1() { // from class: androidx.compose.material3.AppBarKt$TopAppBarLayout$2$1.1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(1);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        int max;
                                                        int m565getMaxWidthimpl3;
                                                        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                                                        Placeable placeable = Placeable.this;
                                                        int i13 = placeable.height;
                                                        int i14 = i12;
                                                        int i15 = 0;
                                                        Placeable.PlacementScope.placeRelative$default(placementScope, placeable, 0, (i14 - i13) / 2);
                                                        Arrangement$Center$1 arrangement$Center$1 = Arrangement.Center;
                                                        Arrangement.Horizontal horizontal3 = horizontal2;
                                                        boolean areEqual = Intrinsics.areEqual(horizontal3, arrangement$Center$1);
                                                        Placeable placeable2 = mo415measureBRTryo03;
                                                        Placeable placeable3 = mo415measureBRTryo02;
                                                        long j5 = j4;
                                                        if (areEqual) {
                                                            int m565getMaxWidthimpl4 = Constraints.m565getMaxWidthimpl(j5);
                                                            int i16 = placeable2.width;
                                                            max = (m565getMaxWidthimpl4 - i16) / 2;
                                                            int i17 = placeable.width;
                                                            if (max < i17) {
                                                                m565getMaxWidthimpl3 = i17 - max;
                                                            } else if (i16 + max > Constraints.m565getMaxWidthimpl(j5) - placeable3.width) {
                                                                m565getMaxWidthimpl3 = (Constraints.m565getMaxWidthimpl(j5) - placeable3.width) - (placeable2.width + max);
                                                            }
                                                            max += m565getMaxWidthimpl3;
                                                        } else if (Intrinsics.areEqual(horizontal3, Arrangement.End)) {
                                                            max = (Constraints.m565getMaxWidthimpl(j5) - placeable2.width) - placeable3.width;
                                                        } else {
                                                            max = Math.max(measureScope.mo53roundToPx0680j_4(AppBarKt.TopAppBarTitleInset), placeable.width);
                                                        }
                                                        Arrangement.Vertical vertical3 = vertical2;
                                                        if (Intrinsics.areEqual(vertical3, arrangement$Center$1)) {
                                                            i15 = (i14 - placeable2.height) / 2;
                                                        } else if (Intrinsics.areEqual(vertical3, Arrangement.Bottom)) {
                                                            int i18 = i11;
                                                            if (i18 == 0) {
                                                                i15 = i14 - placeable2.height;
                                                            } else {
                                                                int i19 = placeable2.height;
                                                                int i20 = i18 - (i19 - i10);
                                                                int i21 = i19 + i20;
                                                                if (i21 > Constraints.m564getMaxHeightimpl(j5)) {
                                                                    i20 -= i21 - Constraints.m564getMaxHeightimpl(j5);
                                                                }
                                                                i15 = (i14 - placeable2.height) - Math.max(0, i20);
                                                            }
                                                        }
                                                        Placeable.PlacementScope.placeRelative$default(placementScope, placeable2, max, i15);
                                                        Placeable.PlacementScope.placeRelative$default(placementScope, placeable3, Constraints.m565getMaxWidthimpl(j5) - placeable3.width, (i14 - placeable3.height) / 2);
                                                        return Unit.INSTANCE;
                                                    }
                                                });
                                            }
                                        }
                                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                    }
                                }
                                throw new NoSuchElementException("Collection contains no element matching the predicate.");
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                };
                composerImpl.updateRememberedValue(rememberedValue);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) rememberedValue;
            int i6 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, modifier);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
            AnchoredGroupPath.m237setimpl(composerImpl, measurePolicy, composeUiNode$Companion$SetModifier$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$12);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i6))) {
                Scale$$ExternalSyntheticOutline0.m(i6, composerImpl, i6, composeUiNode$Companion$SetModifier$13);
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetModifier;
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, composeUiNode$Companion$SetModifier$14);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier layoutId = LayoutIdKt.layoutId("navigationIcon");
            float f2 = TopAppBarHorizontalPadding;
            Modifier m94paddingqDBjuR0$default = OffsetKt.m94paddingqDBjuR0$default(layoutId, f2, 0.0f, 0.0f, 0.0f, 14);
            BiasAlignment biasAlignment = Alignment.Companion.TopStart;
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
            int i7 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, m94paddingqDBjuR0$default);
            composerImpl.startReusableNode();
            int i8 = i4;
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$12);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i7))) {
                Scale$$ExternalSyntheticOutline0.m(i7, composerImpl, i7, composeUiNode$Companion$SetModifier$13);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, composeUiNode$Companion$SetModifier$14);
            DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = ContentColorKt.LocalContentColor;
            AnchoredGroupPath.CompositionLocalProvider(dynamicProvidableCompositionLocal.defaultProvidedValue$runtime_release(new Color(j)), function2, composerImpl, 8 | ((i5 >> 3) & 112));
            composerImpl.end(true);
            Modifier m92paddingVpY3zN4$default = OffsetKt.m92paddingVpY3zN4$default(LayoutIdKt.layoutId("title"), f2, 0.0f, 2);
            if (z) {
                SurfaceKt$Surface$1.AnonymousClass2 anonymousClass2 = SurfaceKt$Surface$1.AnonymousClass2.INSTANCE$1;
                AtomicInteger atomicInteger = SemanticsModifierKt.lastIdentifier;
                modifier2 = new ClearAndSetSemanticsElement(anonymousClass2);
            } else {
                modifier2 = companion;
            }
            Modifier m330graphicsLayerAp8cVGQ$default = ColorKt.m330graphicsLayerAp8cVGQ$default(m92paddingVpY3zN4$default.then(modifier2), f, 0.0f, 0.0f, null, false, 131067);
            MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
            int i9 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl, m330graphicsLayerAp8cVGQ$default);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope3, composeUiNode$Companion$SetModifier$12);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i9))) {
                Scale$$ExternalSyntheticOutline0.m(i9, composerImpl, i9, composeUiNode$Companion$SetModifier$13);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier3, composeUiNode$Companion$SetModifier$14);
            int i10 = i8 >> 9;
            Strings_androidKt.m231ProvideContentColorTextStyle3JVO9M(j2, textStyle, composableLambdaImpl, composerImpl, (i10 & 14) | ((i8 >> 15) & 112) | (i10 & 896));
            composerImpl.end(true);
            Modifier m94paddingqDBjuR0$default2 = OffsetKt.m94paddingqDBjuR0$default(LayoutIdKt.layoutId("actionIcons"), 0.0f, 0.0f, f2, 0.0f, 11);
            MeasurePolicy maybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
            int i11 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope4 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier4 = Actual_jvmKt.materializeModifier(composerImpl, m94paddingqDBjuR0$default2);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy3, composeUiNode$Companion$SetModifier$1);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope4, composeUiNode$Companion$SetModifier$12);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i11))) {
                Scale$$ExternalSyntheticOutline0.m(i11, composerImpl, i11, composeUiNode$Companion$SetModifier$13);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier4, composeUiNode$Companion$SetModifier$14);
            AnchoredGroupPath.CompositionLocalProvider(dynamicProvidableCompositionLocal.defaultProvidedValue$runtime_release(new Color(j3)), composableLambdaImpl2, composerImpl, 8 | ((i5 >> 6) & 112));
            composerImpl.end(true);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: androidx.compose.material3.AppBarKt$TopAppBarLayout$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i2 | 1);
                    int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(i3);
                    ComposableLambdaImpl composableLambdaImpl3 = composableLambdaImpl2;
                    ComposableLambdaImpl composableLambdaImpl4 = composableLambdaImpl;
                    int i12 = i;
                    boolean z3 = z;
                    AppBarKt.m203access$TopAppBarLayoutkXwM9vE(Modifier.this, scrolledOffset, j, j2, j3, composableLambdaImpl4, textStyle, f, vertical, horizontal, i12, z3, function2, composableLambdaImpl3, (ComposerImpl) obj, updateChangedFlags, updateChangedFlags2);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$settleAppBar(TopAppBarState topAppBarState, float f, DecayAnimationSpecImpl decayAnimationSpecImpl, AnimationSpec animationSpec, ContinuationImpl continuationImpl) {
        AppBarKt$settleAppBar$1 appBarKt$settleAppBar$1;
        int i;
        Ref$FloatRef ref$FloatRef;
        AnimationSpec animationSpec2;
        float floatValue;
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState;
        Ref$FloatRef ref$FloatRef2;
        if (continuationImpl instanceof AppBarKt$settleAppBar$1) {
            appBarKt$settleAppBar$1 = (AppBarKt$settleAppBar$1) continuationImpl;
            int i2 = appBarKt$settleAppBar$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                appBarKt$settleAppBar$1.label = i2 - Integer.MIN_VALUE;
                AppBarKt$settleAppBar$1 appBarKt$settleAppBar$12 = appBarKt$settleAppBar$1;
                Object obj = appBarKt$settleAppBar$12.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = appBarKt$settleAppBar$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (topAppBarState.getCollapsedFraction() < 0.01f || topAppBarState.getCollapsedFraction() == 1.0f) {
                        return new Velocity(0L);
                    }
                    ref$FloatRef = new Ref$FloatRef();
                    ref$FloatRef.element = f;
                    if (decayAnimationSpecImpl != null && Math.abs(f) > 1.0f) {
                        Ref$FloatRef ref$FloatRef3 = new Ref$FloatRef();
                        AnimationState AnimationState$default = AnimatableKt.AnimationState$default(0.0f, f, 28);
                        AppBarKt$settleAppBar$2 appBarKt$settleAppBar$2 = new AppBarKt$settleAppBar$2(ref$FloatRef3, topAppBarState, ref$FloatRef);
                        appBarKt$settleAppBar$12.L$0 = topAppBarState;
                        appBarKt$settleAppBar$12.L$1 = animationSpec;
                        appBarKt$settleAppBar$12.L$2 = ref$FloatRef;
                        appBarKt$settleAppBar$12.label = 1;
                        if (AnimatableKt.animateDecay$default(AnimationState$default, decayAnimationSpecImpl, appBarKt$settleAppBar$2, appBarKt$settleAppBar$12) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ref$FloatRef2 = (Ref$FloatRef) appBarKt$settleAppBar$12.L$0;
                        ResultKt.throwOnFailure(obj);
                        ref$FloatRef = ref$FloatRef2;
                        return new Velocity(FragmentManager$FragmentIntentSenderContract.Velocity(0.0f, ref$FloatRef.element));
                    }
                    Ref$FloatRef ref$FloatRef4 = appBarKt$settleAppBar$12.L$2;
                    animationSpec = appBarKt$settleAppBar$12.L$1;
                    TopAppBarState topAppBarState2 = (TopAppBarState) appBarKt$settleAppBar$12.L$0;
                    ResultKt.throwOnFailure(obj);
                    ref$FloatRef = ref$FloatRef4;
                    topAppBarState = topAppBarState2;
                }
                animationSpec2 = animationSpec;
                if (animationSpec2 != null && topAppBarState._heightOffset.getFloatValue() < 0.0f) {
                    floatValue = topAppBarState._heightOffset.getFloatValue();
                    parcelableSnapshotMutableFloatState = topAppBarState.heightOffsetLimit$delegate;
                    if (floatValue > parcelableSnapshotMutableFloatState.getFloatValue()) {
                        AnimationState AnimationState$default2 = AnimatableKt.AnimationState$default(topAppBarState._heightOffset.getFloatValue(), 0.0f, 30);
                        Float f2 = new Float(topAppBarState.getCollapsedFraction() < 0.5f ? 0.0f : parcelableSnapshotMutableFloatState.getFloatValue());
                        Recomposer$effectJob$1$1 recomposer$effectJob$1$1 = new Recomposer$effectJob$1$1(20, topAppBarState);
                        appBarKt$settleAppBar$12.L$0 = ref$FloatRef;
                        appBarKt$settleAppBar$12.L$1 = null;
                        appBarKt$settleAppBar$12.L$2 = null;
                        appBarKt$settleAppBar$12.label = 2;
                        if (AnimatableKt.animateTo$default(AnimationState$default2, f2, animationSpec2, false, recomposer$effectJob$1$1, appBarKt$settleAppBar$12, 4) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        ref$FloatRef2 = ref$FloatRef;
                        ref$FloatRef = ref$FloatRef2;
                    }
                }
                return new Velocity(FragmentManager$FragmentIntentSenderContract.Velocity(0.0f, ref$FloatRef.element));
            }
        }
        appBarKt$settleAppBar$1 = new AppBarKt$settleAppBar$1(continuationImpl);
        AppBarKt$settleAppBar$1 appBarKt$settleAppBar$122 = appBarKt$settleAppBar$1;
        Object obj2 = appBarKt$settleAppBar$122.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = appBarKt$settleAppBar$122.label;
        if (i != 0) {
        }
        animationSpec2 = animationSpec;
        if (animationSpec2 != null) {
            floatValue = topAppBarState._heightOffset.getFloatValue();
            parcelableSnapshotMutableFloatState = topAppBarState.heightOffsetLimit$delegate;
            if (floatValue > parcelableSnapshotMutableFloatState.getFloatValue()) {
            }
        }
        return new Velocity(FragmentManager$FragmentIntentSenderContract.Velocity(0.0f, ref$FloatRef.element));
    }
}
