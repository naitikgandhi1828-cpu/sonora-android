package androidx.compose.material3;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.gestures.DraggableElement;
import androidx.compose.foundation.gestures.DraggableKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeElement;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.internal.AccessibilityUtilKt;
import androidx.compose.material3.tokens.SliderTokens;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.ProgressBarRangeInfo;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.util.MathHelpersKt;
import androidx.tracing.Trace;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatRange;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;

/* loaded from: classes.dex */
public abstract class SliderKt {
    public static final float ThumbTrackGapSize;
    public static final float ThumbWidth;
    public static final float TrackHeight = SliderTokens.InactiveTrackHeight;
    public static final float TrackInsideCornerSize;

    static {
        float f = SliderTokens.HandleWidth;
        ThumbWidth = f;
        Trace.m640DpSizeYgX7TsA(f, SliderTokens.HandleHeight);
        ThumbTrackGapSize = SliderTokens.ActiveHandleLeadingSpace;
        TrackInsideCornerSize = 2;
    }

    public static final void Slider(final float f, final Function1 function1, final Modifier modifier, final boolean z, final Function0 function0, final SliderColors sliderColors, MutableInteractionSourceImpl mutableInteractionSourceImpl, final int i, final Function3 function3, final Function3 function32, final ClosedFloatingPointRange closedFloatingPointRange, ComposerImpl composerImpl, final int i2, final int i3) {
        int i4;
        int i5;
        MutableInteractionSourceImpl mutableInteractionSourceImpl2;
        final MutableInteractionSourceImpl mutableInteractionSourceImpl3;
        composerImpl.startRestartGroup(1191170377);
        if ((i2 & 6) == 0) {
            i4 = (composerImpl.changed(f) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerImpl.changedInstance(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= composerImpl.changed(modifier) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= composerImpl.changed(z) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= composerImpl.changedInstance(function0) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= composerImpl.changed(sliderColors) ? 131072 : 65536;
        }
        int i6 = i4 | 1572864;
        if ((12582912 & i2) == 0) {
            i6 |= composerImpl.changed(i) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i6 |= composerImpl.changedInstance(function3) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i6 |= composerImpl.changedInstance(function32) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (composerImpl.changed(closedFloatingPointRange) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i6 & 306783379) == 306783378 && (i5 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            mutableInteractionSourceImpl3 = mutableInteractionSourceImpl;
        } else {
            composerImpl.startDefaults();
            int i7 = i2 & 1;
            NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
            if (i7 == 0 || composerImpl.getDefaultsInvalid()) {
                Object rememberedValue = composerImpl.rememberedValue();
                if (rememberedValue == neverEqualPolicy) {
                    rememberedValue = new MutableInteractionSourceImpl();
                    composerImpl.updateRememberedValue(rememberedValue);
                }
                mutableInteractionSourceImpl2 = (MutableInteractionSourceImpl) rememberedValue;
            } else {
                composerImpl.skipToGroupEnd();
                mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
            }
            composerImpl.endDefaults();
            boolean z2 = true;
            boolean z3 = (29360128 & i6) == 8388608;
            if ((((i5 & 14) ^ 6) <= 4 || !composerImpl.changed(closedFloatingPointRange)) && (i5 & 6) != 4) {
                z2 = false;
            }
            boolean z4 = z3 | z2;
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (z4 || rememberedValue2 == neverEqualPolicy) {
                rememberedValue2 = new SliderState(f, i, function0, closedFloatingPointRange);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            SliderState sliderState = (SliderState) rememberedValue2;
            sliderState.onValueChangeFinished = function0;
            sliderState.onValueChange = function1;
            sliderState.setValue(f);
            int i8 = ((i6 >> 3) & 1008) | ((i6 >> 6) & 57344);
            int i9 = i6 >> 9;
            Slider(sliderState, modifier, z, null, mutableInteractionSourceImpl2, function3, function32, composerImpl, i8 | (458752 & i9) | (i9 & 3670016));
            mutableInteractionSourceImpl3 = mutableInteractionSourceImpl2;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: androidx.compose.material3.SliderKt$Slider$8
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i2 | 1);
                    int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(i3);
                    int i10 = i;
                    Function3 function33 = function3;
                    SliderKt.Slider(f, function1, modifier, z, function0, sliderColors, mutableInteractionSourceImpl3, i10, function33, function32, closedFloatingPointRange, (ComposerImpl) obj, updateChangedFlags, updateChangedFlags2);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x0161, code lost:
    
        if (r5 == r3) goto L69;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SliderImpl(Modifier modifier, SliderState sliderState, boolean z, MutableInteractionSourceImpl mutableInteractionSourceImpl, Function3 function3, Function3 function32, ComposerImpl composerImpl, int i) {
        int i2;
        Modifier modifier2;
        Modifier then;
        Modifier then2;
        NeverEqualPolicy neverEqualPolicy;
        int i3 = 0;
        composerImpl.startRestartGroup(1390990089);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(sliderState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changed(mutableInteractionSourceImpl) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImpl.changedInstance(function3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImpl.changedInstance(function32) ? 131072 : 65536;
        }
        int i4 = i2;
        if ((i4 & 74899) == 74898 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            sliderState.isRtl = composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection) == LayoutDirection.Rtl;
            Modifier modifier3 = Modifier.Companion.$$INSTANCE;
            if (z) {
                SliderKt$sliderTapModifier$1 sliderKt$sliderTapModifier$1 = new SliderKt$sliderTapModifier$1(sliderState, null);
                PointerEvent pointerEvent = SuspendingPointerInputFilterKt.EmptyPointerEvent;
                modifier2 = new SuspendPointerInputElement(sliderState, mutableInteractionSourceImpl, sliderKt$sliderTapModifier$1, 4);
            } else {
                modifier2 = modifier3;
            }
            Orientation orientation = Orientation.Horizontal;
            boolean z2 = sliderState.isRtl;
            boolean booleanValue = ((Boolean) sliderState.isDragging$delegate.getValue()).booleanValue();
            boolean changedInstance = composerImpl.changedInstance(sliderState);
            Object rememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy2 = Composer$Companion.Empty;
            if (changedInstance || rememberedValue == neverEqualPolicy2) {
                rememberedValue = new SliderKt$SliderImpl$drag$1$1(sliderState, null);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            Modifier modifier4 = modifier2;
            then = modifier3.then(new DraggableElement(sliderState, orientation, (r19 & 4) != 0 ? true : z, (r19 & 8) != 0 ? null : mutableInteractionSourceImpl, (r19 & 16) != 0 ? false : booleanValue, DraggableKt.NoOpOnDragStarted, (Function3) rememberedValue, (r19 & 128) != 0 ? false : z2));
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = InteractiveComponentSizeKt.LocalMinimumInteractiveComponentSize;
            then2 = modifier.then(MinimumInteractiveModifier.INSTANCE).then(new SizeElement(ThumbWidth, (r13 & 2) != 0 ? Float.NaN : TrackHeight, (r13 & 4) != 0 ? Float.NaN : 0.0f, (r13 & 8) != 0 ? Float.NaN : 0.0f, false));
            Modifier then3 = SemanticsModifierKt.semantics(then2, false, new SliderKt$sliderSemantics$1(i3, sliderState, z)).then(AccessibilityUtilKt.IncreaseHorizontalSemanticsBounds);
            final float floatValue = sliderState.valueState$delegate.getFloatValue();
            ClosedFloatingPointRange closedFloatingPointRange = sliderState.valueRange;
            final ClosedFloatRange closedFloatRange = new ClosedFloatRange(((Number) closedFloatingPointRange.getStart()).floatValue(), ((Number) closedFloatingPointRange.getEndInclusive()).floatValue());
            final int i5 = sliderState.steps;
            Modifier then4 = FocusableKt.focusable(SemanticsModifierKt.semantics(then3, true, new Function1() { // from class: androidx.compose.foundation.ProgressSemanticsKt$progressSemantics$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
                    Float valueOf = Float.valueOf(floatValue);
                    ClosedFloatRange closedFloatRange2 = closedFloatRange;
                    if (closedFloatRange2.isEmpty()) {
                        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + closedFloatRange2 + '.');
                    }
                    float f = closedFloatRange2._start;
                    if (!closedFloatRange2.lessThanOrEquals(valueOf, Float.valueOf(f)) || closedFloatRange2.lessThanOrEquals(Float.valueOf(f), valueOf)) {
                        float f2 = closedFloatRange2._endInclusive;
                        if (closedFloatRange2.lessThanOrEquals(Float.valueOf(f2), valueOf) && !closedFloatRange2.lessThanOrEquals(valueOf, Float.valueOf(f2))) {
                            valueOf = Float.valueOf(f2);
                        }
                    } else {
                        valueOf = Float.valueOf(f);
                    }
                    SemanticsPropertiesKt.setProgressBarRangeInfo(semanticsConfiguration, new ProgressBarRangeInfo(valueOf.floatValue(), closedFloatRange2, i5));
                    return Unit.INSTANCE;
                }
            }), z, mutableInteractionSourceImpl).then(modifier4).then(then);
            boolean changedInstance2 = composerImpl.changedInstance(sliderState);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changedInstance2) {
                neverEqualPolicy = neverEqualPolicy2;
            } else {
                neverEqualPolicy = neverEqualPolicy2;
            }
            rememberedValue2 = new SliderKt$SliderImpl$2$1(i3, sliderState);
            composerImpl.updateRememberedValue(rememberedValue2);
            MeasurePolicy measurePolicy = (MeasurePolicy) rememberedValue2;
            int i6 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, then4);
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
            Modifier wrapContentWidth$default = SizeKt.wrapContentWidth$default(LayoutIdKt.layoutId(SliderComponents.THUMB));
            boolean changedInstance3 = composerImpl.changedInstance(sliderState);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changedInstance3 || rememberedValue3 == neverEqualPolicy) {
                rememberedValue3 = new SliderKt$SliderImpl$1$1$1(sliderState, i3);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            Modifier onSizeChanged = LayoutIdKt.onSizeChanged(wrapContentWidth$default, (Function1) rememberedValue3);
            BiasAlignment biasAlignment = Alignment.Companion.TopStart;
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
            int i7 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, onSizeChanged);
            composerImpl.startReusableNode();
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
            int i8 = (i4 >> 3) & 14;
            function3.invoke(sliderState, composerImpl, Integer.valueOf(((i4 >> 9) & 112) | i8));
            composerImpl.end(true);
            Modifier layoutId = LayoutIdKt.layoutId(SliderComponents.TRACK);
            MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
            int i9 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl, layoutId);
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
            function32.invoke(sliderState, composerImpl, Integer.valueOf(i8 | ((i4 >> 12) & 112)));
            composerImpl.end(true);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new SliderKt$SliderImpl$3(modifier, sliderState, z, mutableInteractionSourceImpl, function3, function32, i);
        }
    }

    public static final float access$snapValueToTick(float f, float f2, float f3, float[] fArr) {
        Float valueOf;
        if (fArr.length == 0) {
            valueOf = null;
        } else {
            float f4 = fArr[0];
            int length = fArr.length - 1;
            if (length == 0) {
                valueOf = Float.valueOf(f4);
            } else {
                float abs = Math.abs(MathHelpersKt.lerp(f2, f3, f4) - f);
                IntProgressionIterator it = new IntRange(1, length, 1).iterator();
                while (it.hasNext) {
                    float f5 = fArr[it.nextInt()];
                    float abs2 = Math.abs(MathHelpersKt.lerp(f2, f3, f5) - f);
                    if (Float.compare(abs, abs2) > 0) {
                        f4 = f5;
                        abs = abs2;
                    }
                }
                valueOf = Float.valueOf(f4);
            }
        }
        return valueOf != null ? MathHelpersKt.lerp(f2, f3, valueOf.floatValue()) : f;
    }

    public static final void Slider(SliderState sliderState, Modifier modifier, boolean z, SliderColors sliderColors, MutableInteractionSourceImpl mutableInteractionSourceImpl, Function3 function3, Function3 function32, ComposerImpl composerImpl, int i) {
        int i2;
        int i3;
        SliderColors defaultSliderColors$material3_release;
        SliderColors sliderColors2;
        composerImpl.startRestartGroup(-1303883986);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(sliderState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImpl.changed(mutableInteractionSourceImpl) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImpl.changedInstance(function3) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerImpl.changedInstance(function32) ? 1048576 : 524288;
        }
        if ((599187 & i2) == 599186 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            sliderColors2 = sliderColors;
        } else {
            composerImpl.startDefaults();
            if ((i & 1) != 0 && !composerImpl.getDefaultsInvalid()) {
                composerImpl.skipToGroupEnd();
                i3 = i2 & (-7169);
                defaultSliderColors$material3_release = sliderColors;
            } else {
                SliderDefaults sliderDefaults = SliderDefaults.INSTANCE;
                i3 = i2 & (-7169);
                defaultSliderColors$material3_release = SliderDefaults.getDefaultSliderColors$material3_release((ColorScheme) composerImpl.consume(ColorSchemeKt.LocalColorScheme));
            }
            composerImpl.endDefaults();
            if (sliderState.steps >= 0) {
                int i4 = i3 >> 3;
                SliderImpl(modifier, sliderState, z, mutableInteractionSourceImpl, function3, function32, composerImpl, (i3 & 896) | (i4 & 14) | ((i3 << 3) & 112) | (i4 & 7168) | (57344 & i4) | (i4 & 458752));
                sliderColors2 = defaultSliderColors$material3_release;
            } else {
                throw new IllegalArgumentException("steps should be >= 0");
            }
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new SliderKt$Slider$13(sliderState, modifier, z, sliderColors2, mutableInteractionSourceImpl, function3, function32, i);
        }
    }
}
