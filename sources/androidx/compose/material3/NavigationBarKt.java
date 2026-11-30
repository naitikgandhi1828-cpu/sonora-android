package androidx.compose.material3;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.LimitInsets;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsHolder;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.material3.SurfaceKt$Surface$1;
import androidx.compose.material3.internal.MappedInteractionSource;
import androidx.compose.material3.internal.Strings_androidKt;
import androidx.compose.material3.tokens.NavigationBarTokens;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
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
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.media3.extractor.ts.TsUtil;
import coil.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public abstract class NavigationBarKt {
    public static final float IndicatorHorizontalPadding;
    public static final float IndicatorVerticalOffset;
    public static final float IndicatorVerticalPadding;
    public static final float NavigationBarHeight;
    public static final float NavigationBarIndicatorToLabelPadding;
    public static final float NavigationBarItemHorizontalPadding;

    static {
        float f = NavigationBarTokens.ActiveIndicatorHeight;
        NavigationBarHeight = NavigationBarTokens.ContainerHeight;
        NavigationBarItemHorizontalPadding = 8;
        NavigationBarIndicatorToLabelPadding = 4;
        float f2 = NavigationBarTokens.ActiveIndicatorWidth;
        float f3 = NavigationBarTokens.IconSize;
        float f4 = 2;
        IndicatorHorizontalPadding = (f2 - f3) / f4;
        IndicatorVerticalPadding = (NavigationBarTokens.ActiveIndicatorHeight - f3) / f4;
        IndicatorVerticalOffset = 12;
    }

    /* renamed from: NavigationBar-HsRjFd4, reason: not valid java name */
    public static final void m216NavigationBarHsRjFd4(Modifier modifier, final long j, final long j2, final float f, WindowInsets windowInsets, final ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, final int i) {
        Modifier modifier2;
        int i2;
        WindowInsets limitInsets;
        WindowInsets windowInsets2;
        final Modifier modifier3;
        composerImpl.startRestartGroup(1596802123);
        int i3 = i | 6;
        if ((i & 48) == 0) {
            i3 |= composerImpl.changed(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerImpl.changed(j2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerImpl.changed(f) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= composerImpl.changedInstance(composableLambdaImpl) ? 131072 : 65536;
        }
        if ((74899 & i3) == 74898 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            modifier3 = modifier;
            windowInsets2 = windowInsets;
        } else {
            composerImpl.startDefaults();
            if ((i & 1) == 0 || composerImpl.getDefaultsInvalid()) {
                modifier2 = Modifier.Companion.$$INSTANCE;
                int i4 = NavigationBarDefaults.$r8$clinit;
                WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
                i2 = i3 & (-57345);
                limitInsets = new LimitInsets(Arrangement$End$1.current(composerImpl).systemBars, 32 | OffsetKt.Horizontal);
            } else {
                composerImpl.skipToGroupEnd();
                modifier2 = modifier;
                i2 = i3 & (-57345);
                limitInsets = windowInsets;
            }
            composerImpl.endDefaults();
            int i5 = (i2 & 14) | 12582912;
            int i6 = i2 << 3;
            SurfaceKt.m226SurfaceT9BRK9s(modifier2, null, j, j2, f, 0.0f, ThreadMap_jvmKt.rememberComposableLambda(105663120, new MaterialThemeKt$MaterialTheme$1(limitInsets, 11, composableLambdaImpl), composerImpl), composerImpl, i5 | (i6 & 896) | (i6 & 7168) | (i6 & 57344), 98);
            windowInsets2 = limitInsets;
            modifier3 = modifier2;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            final WindowInsets windowInsets3 = windowInsets2;
            endRestartGroup.block = new Function2() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBar$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    ComposableLambdaImpl composableLambdaImpl2 = composableLambdaImpl;
                    long j3 = j2;
                    float f2 = f;
                    NavigationBarKt.m216NavigationBarHsRjFd4(Modifier.this, j, j3, f2, windowInsets3, composableLambdaImpl2, (ComposerImpl) obj, updateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void NavigationBarItem(final RowScope rowScope, final boolean z, final Function0 function0, final ComposableLambdaImpl composableLambdaImpl, Modifier modifier, boolean z2, final Function2 function2, boolean z3, final NavigationBarItemColors navigationBarItemColors, MutableInteractionSourceImpl mutableInteractionSourceImpl, ComposerImpl composerImpl, final int i) {
        int i2;
        Modifier modifier2;
        MutableInteractionSourceImpl mutableInteractionSourceImpl2;
        boolean z4;
        boolean z5;
        MutableInteractionSourceImpl mutableInteractionSourceImpl3;
        final boolean z6;
        ComposableLambdaImpl rememberComposableLambda;
        final boolean z7;
        final Modifier modifier3;
        final boolean z8;
        final MutableInteractionSourceImpl mutableInteractionSourceImpl4;
        composerImpl.startRestartGroup(-663510974);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(rowScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changedInstance(composableLambdaImpl) ? 2048 : 1024;
        }
        int i3 = i2 | 221184;
        if ((1572864 & i) == 0) {
            i3 |= composerImpl.changedInstance(function2) ? 1048576 : 524288;
        }
        int i4 = i3 | 12582912;
        if ((100663296 & i) == 0) {
            i4 |= composerImpl.changed(navigationBarItemColors) ? 67108864 : 33554432;
        }
        int i5 = i4 | 805306368;
        if ((i5 & 306783379) == 306783378 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            modifier3 = modifier;
            z7 = z2;
            z8 = z3;
            mutableInteractionSourceImpl4 = mutableInteractionSourceImpl;
        } else {
            composerImpl.startDefaults();
            if ((i & 1) == 0 || composerImpl.getDefaultsInvalid()) {
                modifier2 = Modifier.Companion.$$INSTANCE;
                mutableInteractionSourceImpl2 = null;
                z4 = true;
                z5 = true;
            } else {
                composerImpl.skipToGroupEnd();
                modifier2 = modifier;
                z4 = z2;
                z5 = z3;
                mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
            }
            composerImpl.endDefaults();
            composerImpl.startReplaceGroup(-103235253);
            Object obj = Composer$Companion.Empty;
            if (mutableInteractionSourceImpl2 == null) {
                Object rememberedValue = composerImpl.rememberedValue();
                if (rememberedValue == obj) {
                    rememberedValue = new MutableInteractionSourceImpl();
                    composerImpl.updateRememberedValue(rememberedValue);
                }
                mutableInteractionSourceImpl3 = (MutableInteractionSourceImpl) rememberedValue;
            } else {
                mutableInteractionSourceImpl3 = mutableInteractionSourceImpl2;
            }
            composerImpl.end(false);
            MutableInteractionSourceImpl mutableInteractionSourceImpl5 = mutableInteractionSourceImpl3;
            final boolean z9 = z4;
            final boolean z10 = z5;
            ComposableLambdaImpl rememberComposableLambda2 = ThreadMap_jvmKt.rememberComposableLambda(-1419576100, new Function2() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Modifier modifier4;
                    ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                    if ((((Number) obj3).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    } else {
                        boolean z11 = z9;
                        boolean z12 = z;
                        NavigationBarItemColors navigationBarItemColors2 = NavigationBarItemColors.this;
                        State m17animateColorAsStateeuL9pac = SingleValueAnimationKt.m17animateColorAsStateeuL9pac(!z11 ? navigationBarItemColors2.disabledIconColor : z12 ? navigationBarItemColors2.selectedIconColor : navigationBarItemColors2.unselectedIconColor, AnimatableKt.tween$default(100, 0, null, 6), null, composerImpl2, 48, 12);
                        if (function2 == null || !(z10 || z12)) {
                            modifier4 = Modifier.Companion.$$INSTANCE;
                        } else {
                            SurfaceKt$Surface$1.AnonymousClass2 anonymousClass2 = SurfaceKt$Surface$1.AnonymousClass2.INSTANCE$5;
                            AtomicInteger atomicInteger = SemanticsModifierKt.lastIdentifier;
                            modifier4 = new ClearAndSetSemanticsElement(anonymousClass2);
                        }
                        MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                        int i6 = composerImpl2.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl2.currentCompositionLocalScope();
                        Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl2, modifier4);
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
                        if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i6))) {
                            Scale$$ExternalSyntheticOutline0.m(i6, composerImpl2, i6, composeUiNode$Companion$SetModifier$1);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier, ComposeUiNode.Companion.SetModifier);
                        AnchoredGroupPath.CompositionLocalProvider(ContentColorKt.LocalContentColor.defaultProvidedValue$runtime_release(new Color(((Color) m17animateColorAsStateeuL9pac.getValue()).value)), composableLambdaImpl, composerImpl2, 8);
                        composerImpl2.end(true);
                    }
                    return Unit.INSTANCE;
                }
            }, composerImpl);
            composerImpl.startReplaceGroup(-103209106);
            if (function2 == null) {
                z6 = z9;
                rememberComposableLambda = null;
            } else {
                z6 = z9;
                rememberComposableLambda = ThreadMap_jvmKt.rememberComposableLambda(1644987592, new Function2() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                        if ((((Number) obj3).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                            composerImpl2.skipToGroupEnd();
                        } else {
                            TextStyle value = TypographyKt.getValue(NavigationBarTokens.LabelTextFont, composerImpl2);
                            boolean z11 = z6;
                            NavigationBarItemColors navigationBarItemColors2 = NavigationBarItemColors.this;
                            Strings_androidKt.m231ProvideContentColorTextStyle3JVO9M(((Color) SingleValueAnimationKt.m17animateColorAsStateeuL9pac(!z11 ? navigationBarItemColors2.disabledTextColor : z ? navigationBarItemColors2.selectedTextColor : navigationBarItemColors2.unselectedTextColor, AnimatableKt.tween$default(100, 0, null, 6), null, composerImpl2, 48, 12).getValue()).value, value, function2, composerImpl2, 0);
                        }
                        return Unit.INSTANCE;
                    }
                }, composerImpl);
            }
            composerImpl.end(false);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (rememberedValue2 == obj) {
                rememberedValue2 = AnchoredGroupPath.mutableIntStateOf(0);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = (ParcelableSnapshotMutableIntState) rememberedValue2;
            Modifier weight = rowScope.weight(SizeKt.m96defaultMinSizeVpY3zN4$default(SelectableKt.m125selectableO2vRcR0(modifier2, z, mutableInteractionSourceImpl5, z6, new Role(4), function0), 0.0f, NavigationBarHeight, 1), 1.0f, true);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (rememberedValue3 == obj) {
                rememberedValue3 = new Recomposer$effectJob$1$1(22, parcelableSnapshotMutableIntState);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            Modifier onSizeChanged = LayoutIdKt.onSizeChanged(weight, (Function1) rememberedValue3);
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, true);
            int i6 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, onSizeChanged);
            ComposeUiNode.Companion.getClass();
            Function0 function02 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(function02);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i6))) {
                Scale$$ExternalSyntheticOutline0.m(i6, composerImpl, i6, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            State animateFloatAsState = AnimateAsStateKt.animateFloatAsState(z ? 1.0f : 0.0f, AnimatableKt.tween$default(100, 0, null, 6), null, composerImpl, 48, 28);
            long Offset = TsUtil.Offset((parcelableSnapshotMutableIntState.getIntValue() - r3.mo53roundToPx0680j_4(NavigationBarTokens.ActiveIndicatorWidth)) / 2, ((Density) composerImpl.consume(CompositionLocalsKt.LocalDensity)).mo59toPx0680j_4(IndicatorVerticalOffset));
            boolean changed = composerImpl.changed(mutableInteractionSourceImpl5) | composerImpl.changed(Offset);
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (changed || rememberedValue4 == obj) {
                rememberedValue4 = new MappedInteractionSource(mutableInteractionSourceImpl5, Offset);
                composerImpl.updateRememberedValue(rememberedValue4);
            }
            ComposableLambdaImpl rememberComposableLambda3 = ThreadMap_jvmKt.rememberComposableLambda(691730997, new NodeCoordinator$drawBlock$1(11, (MappedInteractionSource) rememberedValue4), composerImpl);
            ComposableLambdaImpl rememberComposableLambda4 = ThreadMap_jvmKt.rememberComposableLambda(-474426875, new MaterialThemeKt$MaterialTheme$1(animateFloatAsState, 12, navigationBarItemColors), composerImpl);
            boolean changed2 = composerImpl.changed(animateFloatAsState);
            Object rememberedValue5 = composerImpl.rememberedValue();
            if (changed2 || rememberedValue5 == obj) {
                rememberedValue5 = new NavigationBarKt$NavigationBarItem$2$2$1(animateFloatAsState, 0);
                composerImpl.updateRememberedValue(rememberedValue5);
            }
            NavigationBarItemLayout(rememberComposableLambda3, rememberComposableLambda4, rememberComposableLambda2, rememberComposableLambda, z5, (Function0) rememberedValue5, composerImpl, ((i5 >> 9) & 57344) | 438);
            composerImpl.end(true);
            z7 = z6;
            modifier3 = modifier2;
            z8 = z5;
            mutableInteractionSourceImpl4 = mutableInteractionSourceImpl2;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Number) obj3).intValue();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    ComposableLambdaImpl composableLambdaImpl2 = composableLambdaImpl;
                    Function2 function22 = function2;
                    boolean z11 = z8;
                    NavigationBarKt.NavigationBarItem(RowScope.this, z, function0, composableLambdaImpl2, modifier3, z7, function22, z11, navigationBarItemColors, mutableInteractionSourceImpl4, (ComposerImpl) obj2, updateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x0104, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r25.rememberedValue(), java.lang.Integer.valueOf(r15)) == false) goto L77;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void NavigationBarItemLayout(ComposableLambdaImpl composableLambdaImpl, ComposableLambdaImpl composableLambdaImpl2, ComposableLambdaImpl composableLambdaImpl3, final ComposableLambdaImpl composableLambdaImpl4, final boolean z, final Function0 function0, ComposerImpl composerImpl, int i) {
        int i2;
        NeverEqualPolicy neverEqualPolicy;
        boolean z2;
        composerImpl.startRestartGroup(-1427075886);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(composableLambdaImpl) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(composableLambdaImpl2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changedInstance(composableLambdaImpl3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changedInstance(composableLambdaImpl4) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImpl.changed(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImpl.changedInstance(function0) ? 131072 : 65536;
        }
        if ((74899 & i2) == 74898 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            int i3 = 458752 & i2;
            int i4 = 57344 & i2;
            boolean z3 = (i3 == 131072) | ((i2 & 7168) == 2048) | (i4 == 16384);
            Object rememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy2 = Composer$Companion.Empty;
            if (z3 || rememberedValue == neverEqualPolicy2) {
                rememberedValue = new MeasurePolicy() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItemLayout$2$1
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* renamed from: measure-3p2s80s */
                    public final MeasureResult mo12measure3p2s80s(final MeasureScope measureScope, List list, long j) {
                        Object obj;
                        Placeable placeable;
                        final Placeable placeable2;
                        float floatValue = ((Number) Function0.this.invoke()).floatValue();
                        long m558copyZbe2FdA$default = Constraints.m558copyZbe2FdA$default(j, 0, 0, 0, 0, 10);
                        int size = list.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Measurable measurable = (Measurable) list.get(i5);
                            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable), "icon")) {
                                final Placeable mo415measureBRTryo0 = measurable.mo415measureBRTryo0(m558copyZbe2FdA$default);
                                float f = 2;
                                int mo53roundToPx0680j_4 = measureScope.mo53roundToPx0680j_4(NavigationBarKt.IndicatorHorizontalPadding * f) + mo415measureBRTryo0.width;
                                int roundToInt = MathKt.roundToInt(mo53roundToPx0680j_4 * floatValue);
                                int mo53roundToPx0680j_42 = measureScope.mo53roundToPx0680j_4(NavigationBarKt.IndicatorVerticalPadding * f) + mo415measureBRTryo0.height;
                                int size2 = list.size();
                                int i6 = 0;
                                while (i6 < size2) {
                                    Measurable measurable2 = (Measurable) list.get(i6);
                                    int i7 = size2;
                                    if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable2), "indicatorRipple")) {
                                        final float f2 = floatValue;
                                        if (!(mo53roundToPx0680j_4 >= 0 && mo53roundToPx0680j_42 >= 0)) {
                                            TextRangeKt.throwIllegalArgumentException("width(" + mo53roundToPx0680j_4 + ") and height(" + mo53roundToPx0680j_42 + ") must be >= 0");
                                            throw null;
                                        }
                                        final Placeable mo415measureBRTryo02 = measurable2.mo415measureBRTryo0(MathKt.createConstraints(mo53roundToPx0680j_4, mo53roundToPx0680j_4, mo53roundToPx0680j_42, mo53roundToPx0680j_42));
                                        int size3 = list.size();
                                        int i8 = 0;
                                        while (true) {
                                            if (i8 >= size3) {
                                                obj = null;
                                                break;
                                            }
                                            Object obj2 = list.get(i8);
                                            int i9 = size3;
                                            obj = obj2;
                                            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId((Measurable) obj2), "indicator")) {
                                                break;
                                            }
                                            i8++;
                                            size3 = i9;
                                        }
                                        Measurable measurable3 = (Measurable) obj;
                                        if (measurable3 == null) {
                                            placeable = null;
                                        } else {
                                            if (roundToInt < 0 || mo53roundToPx0680j_42 < 0) {
                                                TextRangeKt.throwIllegalArgumentException("width(" + roundToInt + ") and height(" + mo53roundToPx0680j_42 + ") must be >= 0");
                                                throw null;
                                            }
                                            placeable = measurable3.mo415measureBRTryo0(MathKt.createConstraints(roundToInt, roundToInt, mo53roundToPx0680j_42, mo53roundToPx0680j_42));
                                        }
                                        ComposableLambdaImpl composableLambdaImpl5 = composableLambdaImpl4;
                                        if (composableLambdaImpl5 != null) {
                                            int size4 = list.size();
                                            for (int i10 = 0; i10 < size4; i10++) {
                                                Measurable measurable4 = (Measurable) list.get(i10);
                                                if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable4), "label")) {
                                                    placeable2 = measurable4.mo415measureBRTryo0(m558copyZbe2FdA$default);
                                                }
                                            }
                                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                        }
                                        placeable2 = null;
                                        EmptyMap emptyMap = EmptyMap.INSTANCE;
                                        if (composableLambdaImpl5 == null) {
                                            final int m565getMaxWidthimpl = Constraints.m565getMaxWidthimpl(j);
                                            final int m717constrainHeightK40F9xA = MathKt.m717constrainHeightK40F9xA(j, measureScope.mo53roundToPx0680j_4(NavigationBarKt.NavigationBarHeight));
                                            final int i11 = (m565getMaxWidthimpl - mo415measureBRTryo0.width) / 2;
                                            final int i12 = (m717constrainHeightK40F9xA - mo415measureBRTryo0.height) / 2;
                                            final int i13 = (m565getMaxWidthimpl - mo415measureBRTryo02.width) / 2;
                                            final int i14 = (m717constrainHeightK40F9xA - mo415measureBRTryo02.height) / 2;
                                            final Placeable placeable3 = placeable;
                                            return measureScope.layout$1(m565getMaxWidthimpl, m717constrainHeightK40F9xA, emptyMap, new Function1() { // from class: androidx.compose.material3.NavigationBarKt$placeIcon$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(1);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj3) {
                                                    Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj3;
                                                    Placeable placeable4 = Placeable.this;
                                                    if (placeable4 != null) {
                                                        Placeable.PlacementScope.placeRelative$default(placementScope, placeable4, (m565getMaxWidthimpl - placeable4.width) / 2, (m717constrainHeightK40F9xA - placeable4.height) / 2);
                                                    }
                                                    Placeable.PlacementScope.placeRelative$default(placementScope, mo415measureBRTryo0, i11, i12);
                                                    Placeable.PlacementScope.placeRelative$default(placementScope, mo415measureBRTryo02, i13, i14);
                                                    return Unit.INSTANCE;
                                                }
                                            });
                                        }
                                        Intrinsics.checkNotNull(placeable2);
                                        float f3 = mo415measureBRTryo0.height;
                                        float f4 = NavigationBarKt.IndicatorVerticalPadding;
                                        float mo59toPx0680j_4 = measureScope.mo59toPx0680j_4(f4) + f3;
                                        float f5 = NavigationBarKt.NavigationBarIndicatorToLabelPadding;
                                        float mo59toPx0680j_42 = measureScope.mo59toPx0680j_4(f5) + mo59toPx0680j_4 + placeable2.height;
                                        final float coerceAtLeast = Collections.coerceAtLeast((Constraints.m566getMinHeightimpl(j) - mo59toPx0680j_42) / f, measureScope.mo59toPx0680j_4(f4));
                                        float f6 = (coerceAtLeast * f) + mo59toPx0680j_42;
                                        final boolean z4 = z;
                                        final float f7 = (1 - f2) * ((z4 ? coerceAtLeast : (f6 - mo415measureBRTryo0.height) / f) - coerceAtLeast);
                                        final float mo59toPx0680j_43 = measureScope.mo59toPx0680j_4(f4) + mo415measureBRTryo0.height + coerceAtLeast + measureScope.mo59toPx0680j_4(f5);
                                        final int m565getMaxWidthimpl2 = Constraints.m565getMaxWidthimpl(j);
                                        final int i15 = (m565getMaxWidthimpl2 - placeable2.width) / 2;
                                        final int i16 = (m565getMaxWidthimpl2 - mo415measureBRTryo0.width) / 2;
                                        final int i17 = (m565getMaxWidthimpl2 - mo415measureBRTryo02.width) / 2;
                                        final float mo59toPx0680j_44 = coerceAtLeast - measureScope.mo59toPx0680j_4(f4);
                                        final Placeable placeable4 = placeable;
                                        return measureScope.layout$1(m565getMaxWidthimpl2, MathKt.roundToInt(f6), emptyMap, new Function1() { // from class: androidx.compose.material3.NavigationBarKt$placeLabelAndIcon$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj3) {
                                                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj3;
                                                float f8 = coerceAtLeast;
                                                float f9 = f7;
                                                Placeable placeable5 = Placeable.this;
                                                if (placeable5 != null) {
                                                    Placeable.PlacementScope.placeRelative$default(placementScope, placeable5, (m565getMaxWidthimpl2 - placeable5.width) / 2, MathKt.roundToInt((f8 - measureScope.mo53roundToPx0680j_4(NavigationBarKt.IndicatorVerticalPadding)) + f9));
                                                }
                                                if (z4 || f2 != 0.0f) {
                                                    Placeable.PlacementScope.placeRelative$default(placementScope, placeable2, i15, MathKt.roundToInt(mo59toPx0680j_43 + f9));
                                                }
                                                Placeable.PlacementScope.placeRelative$default(placementScope, mo415measureBRTryo0, i16, MathKt.roundToInt(f8 + f9));
                                                Placeable.PlacementScope.placeRelative$default(placementScope, mo415measureBRTryo02, i17, MathKt.roundToInt(mo59toPx0680j_44 + f9));
                                                return Unit.INSTANCE;
                                            }
                                        });
                                    }
                                    i6++;
                                    size2 = i7;
                                    floatValue = floatValue;
                                }
                                throw new NoSuchElementException("Collection contains no element matching the predicate.");
                            }
                            i5++;
                            floatValue = floatValue;
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                };
                composerImpl.updateRememberedValue(rememberedValue);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) rememberedValue;
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            int i5 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, companion);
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
            if (composerImpl.inserting) {
                neverEqualPolicy = neverEqualPolicy2;
            } else {
                neverEqualPolicy = neverEqualPolicy2;
            }
            Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$13);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetModifier;
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, composeUiNode$Companion$SetModifier$14);
            composableLambdaImpl.invoke(composerImpl, Integer.valueOf(i2 & 14));
            composableLambdaImpl2.invoke(composerImpl, Integer.valueOf((i2 >> 3) & 14));
            Modifier layoutId = LayoutIdKt.layoutId("icon");
            BiasAlignment biasAlignment = Alignment.Companion.TopStart;
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
            int i6 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, layoutId);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$12);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i6))) {
                Scale$$ExternalSyntheticOutline0.m(i6, composerImpl, i6, composeUiNode$Companion$SetModifier$13);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, composeUiNode$Companion$SetModifier$14);
            composableLambdaImpl3.invoke(composerImpl, Integer.valueOf((i2 >> 6) & 14));
            composerImpl.end(true);
            composerImpl.startReplaceGroup(1087198243);
            if (composableLambdaImpl4 != null) {
                Modifier layoutId2 = LayoutIdKt.layoutId("label");
                boolean z4 = (i4 == 16384) | (i3 == 131072);
                Object rememberedValue2 = composerImpl.rememberedValue();
                if (z4 || rememberedValue2 == neverEqualPolicy) {
                    rememberedValue2 = new SliderKt$sliderSemantics$1(2, function0, z);
                    composerImpl.updateRememberedValue(rememberedValue2);
                }
                Modifier m92paddingVpY3zN4$default = OffsetKt.m92paddingVpY3zN4$default(ColorKt.graphicsLayer(layoutId2, (Function1) rememberedValue2), NavigationBarItemHorizontalPadding / 2, 0.0f, 2);
                MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                int i7 = composerImpl.compoundKeyHash;
                PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
                Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl, m92paddingVpY3zN4$default);
                composerImpl.startReusableNode();
                if (composerImpl.inserting) {
                    composerImpl.createNode(layoutNode$Companion$Constructor$1);
                } else {
                    composerImpl.useNode();
                }
                AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
                AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope3, composeUiNode$Companion$SetModifier$12);
                if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i7))) {
                    Scale$$ExternalSyntheticOutline0.m(i7, composerImpl, i7, composeUiNode$Companion$SetModifier$13);
                }
                AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier3, composeUiNode$Companion$SetModifier$14);
                composableLambdaImpl4.invoke(composerImpl, Integer.valueOf((i2 >> 9) & 14));
                z2 = true;
                composerImpl.end(true);
            } else {
                z2 = true;
            }
            composerImpl.end(false);
            composerImpl.end(z2);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new SliderKt$SliderImpl$3(composableLambdaImpl, composableLambdaImpl2, composableLambdaImpl3, composableLambdaImpl4, z, function0, i);
        }
    }
}
