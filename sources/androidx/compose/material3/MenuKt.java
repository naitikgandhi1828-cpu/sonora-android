package androidx.compose.material3;

import androidx.compose.animation.CrossfadeKt$Crossfade$4$1;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.animation.core.TwoWayConverterImpl;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.HorizontalAlignElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.tokens.ListTokens;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.InspectionModeKt;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public abstract class MenuKt {
    public static final float MenuListItemContainerHeight;
    public static final float MenuVerticalMargin;
    public static final float DropdownMenuItemHorizontalPadding = 12;
    public static final float DropdownMenuVerticalPadding = 8;
    public static final float DropdownMenuItemDefaultMinWidth = 112;
    public static final float DropdownMenuItemDefaultMaxWidth = 280;

    static {
        float f = 48;
        MenuVerticalMargin = f;
        MenuListItemContainerHeight = f;
    }

    /* renamed from: DropdownMenuContent-Qj0Zi0g, reason: not valid java name */
    public static final void m212DropdownMenuContentQj0Zi0g(final Modifier modifier, final MutableTransitionState mutableTransitionState, final MutableState mutableState, final ScrollState scrollState, final Shape shape, final long j, final float f, final float f2, final ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, final int i) {
        int i2;
        boolean z;
        TweenSpec tween$default;
        boolean z2;
        int i3;
        composerImpl.startRestartGroup(-151448888);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerImpl.changed(mutableTransitionState) : composerImpl.changedInstance(mutableTransitionState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(mutableState) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changed(scrollState) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImpl.changed(shape) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i2 |= composerImpl.changed(j) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i2 |= composerImpl.changed(f) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= composerImpl.changed(f2) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= composerImpl.changed((Object) null) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= composerImpl.changedInstance(composableLambdaImpl) ? 536870912 : 268435456;
        }
        if ((i2 & 306783379) == 306783378 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            int i4 = 48 | ((i2 >> 3) & 14);
            int i5 = TransitionKt.$r8$clinit;
            boolean z3 = (((i4 & 14) ^ 6) > 4 && composerImpl.changed(mutableTransitionState)) || (i4 & 6) == 4;
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (z3 || rememberedValue == obj) {
                rememberedValue = new Transition(mutableTransitionState, null, "DropDownMenu");
                composerImpl.updateRememberedValue(rememberedValue);
            }
            Transition transition = (Transition) rememberedValue;
            composerImpl.startReplaceGroup(1030875195);
            transition.animateTo$animation_core_release(mutableTransitionState.targetState$delegate.getValue(), composerImpl, 0);
            composerImpl.end(false);
            boolean changed = composerImpl.changed(transition);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changed || rememberedValue2 == obj) {
                rememberedValue2 = new CrossfadeKt$Crossfade$4$1(transition, 1);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            AnchoredGroupPath.DisposableEffect(transition, (Function1) rememberedValue2, composerImpl);
            TwoWayConverterImpl twoWayConverterImpl = VectorConvertersKt.FloatToVector;
            boolean booleanValue = ((Boolean) transition.getCurrentState()).booleanValue();
            composerImpl.startReplaceGroup(2139028452);
            float f3 = booleanValue ? 1.0f : 0.8f;
            composerImpl.end(false);
            Float valueOf = Float.valueOf(f3);
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = transition.targetState$delegate;
            boolean booleanValue2 = ((Boolean) parcelableSnapshotMutableState.getValue()).booleanValue();
            composerImpl.startReplaceGroup(2139028452);
            float f4 = booleanValue2 ? 1.0f : 0.8f;
            composerImpl.end(false);
            Float valueOf2 = Float.valueOf(f4);
            Transition.Segment segment = transition.getSegment();
            composerImpl.startReplaceGroup(1033023423);
            Boolean bool = Boolean.FALSE;
            Boolean bool2 = Boolean.TRUE;
            if (segment.isTransitioningTo(bool, bool2)) {
                z2 = false;
                tween$default = AnimatableKt.tween$default(120, 0, EasingKt.LinearOutSlowInEasing, 2);
                z = true;
            } else {
                z = true;
                tween$default = AnimatableKt.tween$default(1, 74, null, 4);
                z2 = false;
            }
            composerImpl.end(z2);
            final Transition.TransitionAnimationState createTransitionAnimation = TransitionKt.createTransitionAnimation(transition, valueOf, valueOf2, tween$default, composerImpl);
            boolean booleanValue3 = ((Boolean) transition.getCurrentState()).booleanValue();
            composerImpl.startReplaceGroup(-249413128);
            float f5 = booleanValue3 ? 1.0f : 0.0f;
            composerImpl.end(false);
            Float valueOf3 = Float.valueOf(f5);
            boolean booleanValue4 = ((Boolean) parcelableSnapshotMutableState.getValue()).booleanValue();
            composerImpl.startReplaceGroup(-249413128);
            float f6 = booleanValue4 ? 1.0f : 0.0f;
            composerImpl.end(false);
            Float valueOf4 = Float.valueOf(f6);
            Transition.Segment segment2 = transition.getSegment();
            composerImpl.startReplaceGroup(-1355418157);
            TweenSpec tween$default2 = segment2.isTransitioningTo(bool, bool2) ? AnimatableKt.tween$default(30, 0, null, 6) : AnimatableKt.tween$default(75, 0, null, 6);
            composerImpl.end(false);
            final Transition.TransitionAnimationState createTransitionAnimation2 = TransitionKt.createTransitionAnimation(transition, valueOf3, valueOf4, tween$default2, composerImpl);
            final boolean booleanValue5 = ((Boolean) composerImpl.consume(InspectionModeKt.LocalInspectionMode)).booleanValue();
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            boolean changed2 = composerImpl.changed(booleanValue5) | composerImpl.changed(createTransitionAnimation) | (((i2 & 112) == 32 || ((i2 & 64) != 0 && composerImpl.changedInstance(mutableTransitionState))) ? z : false) | composerImpl.changed(createTransitionAnimation2);
            if ((i2 & 896) != 256) {
                z = false;
            }
            boolean z4 = changed2 | z;
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (z4 || rememberedValue3 == obj) {
                i3 = i2;
                Object obj2 = new Function1() { // from class: androidx.compose.material3.MenuKt$DropdownMenuContent$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) obj3;
                        MutableTransitionState mutableTransitionState2 = mutableTransitionState;
                        float f7 = 0.8f;
                        Transition.TransitionAnimationState transitionAnimationState = createTransitionAnimation;
                        float f8 = 1.0f;
                        ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = mutableTransitionState2.targetState$delegate;
                        boolean z5 = booleanValue5;
                        reusableGraphicsLayerScope.setScaleX(!z5 ? ((Number) transitionAnimationState.value$delegate.getValue()).floatValue() : ((Boolean) parcelableSnapshotMutableState2.getValue()).booleanValue() ? 1.0f : 0.8f);
                        if (!z5) {
                            f7 = ((Number) transitionAnimationState.value$delegate.getValue()).floatValue();
                        } else if (((Boolean) parcelableSnapshotMutableState2.getValue()).booleanValue()) {
                            f7 = 1.0f;
                        }
                        reusableGraphicsLayerScope.setScaleY(f7);
                        if (!z5) {
                            f8 = ((Number) createTransitionAnimation2.value$delegate.getValue()).floatValue();
                        } else if (!((Boolean) parcelableSnapshotMutableState2.getValue()).booleanValue()) {
                            f8 = 0.0f;
                        }
                        reusableGraphicsLayerScope.setAlpha(f8);
                        reusableGraphicsLayerScope.m352setTransformOrigin__ExYCQ(((TransformOrigin) mutableState.getValue()).packedValue);
                        return Unit.INSTANCE;
                    }
                };
                composerImpl.updateRememberedValue(obj2);
                rememberedValue3 = obj2;
            } else {
                i3 = i2;
            }
            int i6 = i3 >> 9;
            int i7 = i3 >> 6;
            SurfaceKt.m226SurfaceT9BRK9s(ColorKt.graphicsLayer(companion, (Function1) rememberedValue3), shape, j, 0L, f, f2, ThreadMap_jvmKt.rememberComposableLambda(1573559053, new MenuKt$DropdownMenuContent$2(modifier, scrollState, composableLambdaImpl, 0), composerImpl), composerImpl, (i6 & 896) | (i6 & 112) | 12582912 | (57344 & i7) | (458752 & i7) | (i7 & 3670016), 8);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: androidx.compose.material3.MenuKt$DropdownMenuContent$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    ((Number) obj4).intValue();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    ComposableLambdaImpl composableLambdaImpl2 = composableLambdaImpl;
                    MutableTransitionState mutableTransitionState2 = mutableTransitionState;
                    float f7 = f;
                    float f8 = f2;
                    MenuKt.m212DropdownMenuContentQj0Zi0g(Modifier.this, mutableTransitionState2, mutableState, scrollState, shape, j, f7, f8, composableLambdaImpl2, (ComposerImpl) obj3, updateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void DropdownMenuItemContent(final ComposableLambdaImpl composableLambdaImpl, final Function0 function0, final Modifier modifier, final Function2 function2, final Function2 function22, final boolean z, final MenuItemColors menuItemColors, final PaddingValues paddingValues, final MutableInteractionSourceImpl mutableInteractionSourceImpl, ComposerImpl composerImpl, final int i) {
        int i2;
        composerImpl.startRestartGroup(-1564716777);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(composableLambdaImpl) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changedInstance(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImpl.changedInstance(function22) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImpl.changed(z) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerImpl.changed(menuItemColors) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerImpl.changed(paddingValues) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= composerImpl.changed(mutableInteractionSourceImpl) ? 67108864 : 33554432;
        }
        if ((i2 & 38347923) == 38347922 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Modifier padding = OffsetKt.padding(SizeKt.m106sizeInqDBjuR0$default(ImageKt.m37clickableO2vRcR0(modifier, mutableInteractionSourceImpl, RippleKt.m219rippleOrFallbackImplementation9IZ8Weo(true, 0.0f, composerImpl, 6, 6), z, null, null, function0).then(SizeKt.FillWholeMaxWidth), DropdownMenuItemDefaultMinWidth, MenuListItemContainerHeight, DropdownMenuItemDefaultMaxWidth, 8), paddingValues);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
            int i3 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, padding);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i3))) {
                Scale$$ExternalSyntheticOutline0.m(i3, composerImpl, i3, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            TextKt.ProvideTextStyle(((Typography) composerImpl.consume(TypographyKt.LocalTypography)).labelLarge, ThreadMap_jvmKt.rememberComposableLambda(1065051884, new Function2() { // from class: androidx.compose.material3.MenuKt$DropdownMenuItemContent$1$1

                /* renamed from: androidx.compose.material3.MenuKt$DropdownMenuItemContent$1$1$1, reason: invalid class name */
                public final class AnonymousClass1 extends Lambda implements Function2 {
                    public final /* synthetic */ Function2 $leadingIcon;
                    public final /* synthetic */ int $r8$classId;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public /* synthetic */ AnonymousClass1(int i, Function2 function2) {
                        super(2);
                        this.$r8$classId = i;
                        this.$leadingIcon = function2;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (this.$r8$classId) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                ComposerImpl composerImpl = (ComposerImpl) obj;
                                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                                    composerImpl.skipToGroupEnd();
                                } else {
                                    Modifier m96defaultMinSizeVpY3zN4$default = SizeKt.m96defaultMinSizeVpY3zN4$default(Modifier.Companion.$$INSTANCE, ListTokens.ListItemLeadingIconSize, 0.0f, 2);
                                    MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                                    int i = composerImpl.compoundKeyHash;
                                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m96defaultMinSizeVpY3zN4$default);
                                    ComposeUiNode.Companion.getClass();
                                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                                    composerImpl.startReusableNode();
                                    if (composerImpl.inserting) {
                                        composerImpl.createNode(layoutNode$Companion$Constructor$1);
                                    } else {
                                        composerImpl.useNode();
                                    }
                                    AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                    AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                    if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i))) {
                                        Scale$$ExternalSyntheticOutline0.m(i, composerImpl, i, composeUiNode$Companion$SetModifier$1);
                                    }
                                    AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
                                    this.$leadingIcon.invoke(composerImpl, 0);
                                    composerImpl.end(true);
                                }
                                break;
                            case 1:
                                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                                    composerImpl2.skipToGroupEnd();
                                } else {
                                    Modifier then = OffsetKt.padding(Modifier.Companion.$$INSTANCE, AlertDialogKt.IconPadding).then(new HorizontalAlignElement(Alignment.Companion.CenterHorizontally));
                                    MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                                    int i2 = composerImpl2.compoundKeyHash;
                                    PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl2.currentCompositionLocalScope();
                                    Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl2, then);
                                    ComposeUiNode.Companion.getClass();
                                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
                                    composerImpl2.startReusableNode();
                                    if (composerImpl2.inserting) {
                                        composerImpl2.createNode(layoutNode$Companion$Constructor$12);
                                    } else {
                                        composerImpl2.useNode();
                                    }
                                    AnchoredGroupPath.m237setimpl(composerImpl2, maybeCachedBoxMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                                    AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                    if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i2))) {
                                        Scale$$ExternalSyntheticOutline0.m(i2, composerImpl2, i2, composeUiNode$Companion$SetModifier$12);
                                    }
                                    AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier2, ComposeUiNode.Companion.SetModifier);
                                    this.$leadingIcon.invoke(composerImpl2, 0);
                                    composerImpl2.end(true);
                                }
                                break;
                            case 2:
                                ComposerImpl composerImpl3 = (ComposerImpl) obj;
                                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                                    composerImpl3.skipToGroupEnd();
                                } else {
                                    Modifier then2 = OffsetKt.padding(ColumnScopeInstance.INSTANCE.weight(Modifier.Companion.$$INSTANCE, false), AlertDialogKt.TextPadding).then(new HorizontalAlignElement(Alignment.Companion.Start));
                                    MeasurePolicy maybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                                    int i3 = composerImpl3.compoundKeyHash;
                                    PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl3.currentCompositionLocalScope();
                                    Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl3, then2);
                                    ComposeUiNode.Companion.getClass();
                                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$13 = ComposeUiNode.Companion.Constructor;
                                    composerImpl3.startReusableNode();
                                    if (composerImpl3.inserting) {
                                        composerImpl3.createNode(layoutNode$Companion$Constructor$13);
                                    } else {
                                        composerImpl3.useNode();
                                    }
                                    AnchoredGroupPath.m237setimpl(composerImpl3, maybeCachedBoxMeasurePolicy3, ComposeUiNode.Companion.SetMeasurePolicy);
                                    AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope3, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                    if (composerImpl3.inserting || !Intrinsics.areEqual(composerImpl3.rememberedValue(), Integer.valueOf(i3))) {
                                        Scale$$ExternalSyntheticOutline0.m(i3, composerImpl3, i3, composeUiNode$Companion$SetModifier$13);
                                    }
                                    AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier3, ComposeUiNode.Companion.SetModifier);
                                    this.$leadingIcon.invoke(composerImpl3, 0);
                                    composerImpl3.end(true);
                                }
                                break;
                            case 3:
                                ComposerImpl composerImpl4 = (ComposerImpl) obj;
                                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl4.getSkipping()) {
                                    composerImpl4.skipToGroupEnd();
                                } else {
                                    Modifier m96defaultMinSizeVpY3zN4$default2 = SizeKt.m96defaultMinSizeVpY3zN4$default(Modifier.Companion.$$INSTANCE, ListTokens.ListItemTrailingIconSize, 0.0f, 2);
                                    MeasurePolicy maybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                                    int i4 = composerImpl4.compoundKeyHash;
                                    PersistentCompositionLocalMap currentCompositionLocalScope4 = composerImpl4.currentCompositionLocalScope();
                                    Modifier materializeModifier4 = Actual_jvmKt.materializeModifier(composerImpl4, m96defaultMinSizeVpY3zN4$default2);
                                    ComposeUiNode.Companion.getClass();
                                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$14 = ComposeUiNode.Companion.Constructor;
                                    composerImpl4.startReusableNode();
                                    if (composerImpl4.inserting) {
                                        composerImpl4.createNode(layoutNode$Companion$Constructor$14);
                                    } else {
                                        composerImpl4.useNode();
                                    }
                                    AnchoredGroupPath.m237setimpl(composerImpl4, maybeCachedBoxMeasurePolicy4, ComposeUiNode.Companion.SetMeasurePolicy);
                                    AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope4, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                    if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl4.rememberedValue(), Integer.valueOf(i4))) {
                                        Scale$$ExternalSyntheticOutline0.m(i4, composerImpl4, i4, composeUiNode$Companion$SetModifier$14);
                                    }
                                    AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier4, ComposeUiNode.Companion.SetModifier);
                                    this.$leadingIcon.invoke(composerImpl4, 0);
                                    composerImpl4.end(true);
                                }
                                break;
                            default:
                                ComposerImpl composerImpl5 = (ComposerImpl) obj;
                                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl5.getSkipping()) {
                                    composerImpl5.skipToGroupEnd();
                                } else {
                                    this.$leadingIcon.invoke(composerImpl5, 0);
                                }
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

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
                        composerImpl2.startReplaceGroup(1264683960);
                        boolean z2 = z;
                        MenuItemColors menuItemColors2 = menuItemColors;
                        Function2 function23 = Function2.this;
                        if (function23 != null) {
                            AnchoredGroupPath.CompositionLocalProvider(ContentColorKt.LocalContentColor.defaultProvidedValue$runtime_release(new Color(z2 ? menuItemColors2.leadingIconColor : menuItemColors2.disabledLeadingIconColor)), ThreadMap_jvmKt.rememberComposableLambda(2035552199, new AnonymousClass1(0, function23), composerImpl2), composerImpl2, 56);
                        }
                        composerImpl2.end(false);
                        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = ContentColorKt.LocalContentColor;
                        ProvidedValue defaultProvidedValue$runtime_release = dynamicProvidableCompositionLocal.defaultProvidedValue$runtime_release(new Color(z2 ? menuItemColors2.textColor : menuItemColors2.disabledTextColor));
                        ComposableLambdaImpl composableLambdaImpl2 = composableLambdaImpl;
                        Function2 function24 = function22;
                        AnchoredGroupPath.CompositionLocalProvider(defaultProvidedValue$runtime_release, ThreadMap_jvmKt.rememberComposableLambda(-1728894036, new MenuKt$DropdownMenuContent$2(function23, function24, composableLambdaImpl2, 5), composerImpl2), composerImpl2, 56);
                        if (function24 != null) {
                            AnchoredGroupPath.CompositionLocalProvider(dynamicProvidableCompositionLocal.defaultProvidedValue$runtime_release(new Color(z2 ? menuItemColors2.trailingIconColor : menuItemColors2.disabledTrailingIconColor)), ThreadMap_jvmKt.rememberComposableLambda(580312062, new AnonymousClass1(3, function24), composerImpl2), composerImpl2, 56);
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, composerImpl), composerImpl, 48);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: androidx.compose.material3.MenuKt$DropdownMenuItemContent$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    ComposableLambdaImpl composableLambdaImpl2 = ComposableLambdaImpl.this;
                    boolean z2 = z;
                    MenuItemColors menuItemColors2 = menuItemColors;
                    MenuKt.DropdownMenuItemContent(composableLambdaImpl2, function0, modifier, function2, function22, z2, menuItemColors2, paddingValues, mutableInteractionSourceImpl, (ComposerImpl) obj, updateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }
}
