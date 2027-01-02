package androidx.compose.foundation.layout;

import androidx.collection.IntIntPair;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.FlowLayoutBuildingBlocks;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.ConsumedData;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MultiContentMeasurePolicyImpl;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.NodeCoordinator$drawBlock$1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public abstract class FlowLayoutKt {
    public static final CrossAxisAlignment$VerticalCrossAxisAlignment CROSS_AXIS_ALIGNMENT_TOP = new CrossAxisAlignment$VerticalCrossAxisAlignment();

    public static final void FlowRow(Modifier modifier, final Arrangement.Horizontal horizontal, final Arrangement.Vertical vertical, int i, int i2, FlowRowOverflow flowRowOverflow, final ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, final int i3) {
        int i4;
        FlowLayoutOverflowState flowLayoutOverflowState;
        int i5;
        int i6;
        FlowRowOverflow flowRowOverflow2;
        Modifier.Companion companion;
        boolean z;
        FlowRowOverflow flowRowOverflow3;
        Object obj;
        final FlowRowOverflow flowRowOverflow4;
        final Modifier modifier2;
        final int i7;
        final int i8;
        composerImpl.startRestartGroup(437853230);
        int i9 = i3 | 6;
        if ((i3 & 48) == 0) {
            i9 |= composerImpl.changed(horizontal) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i9 |= composerImpl.changed(vertical) ? 256 : 128;
        }
        int i10 = i9 | 224256;
        if ((1572864 & i3) == 0) {
            i10 |= composerImpl.changedInstance(composableLambdaImpl) ? 1048576 : 524288;
        }
        int i11 = i10;
        if ((599187 & i11) == 599186 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            modifier2 = modifier;
            i7 = i;
            i8 = i2;
            flowRowOverflow4 = flowRowOverflow;
        } else {
            Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
            FlowRowOverflow flowRowOverflow5 = FlowRowOverflow.Clip;
            int i12 = i11 & 458752;
            boolean z2 = i12 == 131072;
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj2 = Composer$Companion.Empty;
            if (z2 || rememberedValue == obj2) {
                rememberedValue = new FlowLayoutOverflowState(flowRowOverflow5.minLinesToShowCollapse, flowRowOverflow5.minCrossAxisSizeToShowCollapse);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            FlowLayoutOverflowState flowLayoutOverflowState2 = (FlowLayoutOverflowState) rememberedValue;
            int i13 = i11 >> 3;
            boolean changed = (((i13 & 7168) ^ 3072) > 2048 && composerImpl.changed(Integer.MAX_VALUE)) | ((((i13 & 14) ^ 6) > 4 && composerImpl.changed(horizontal)) || (i13 & 6) == 4) | ((((i13 & 112) ^ 48) > 32 && composerImpl.changed(vertical)) || (i13 & 48) == 32) | (((i13 & 896) ^ 384) > 256 && composerImpl.changed(Integer.MAX_VALUE)) | composerImpl.changed(flowLayoutOverflowState2);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changed || rememberedValue2 == obj2) {
                i4 = Integer.MAX_VALUE;
                flowLayoutOverflowState = flowLayoutOverflowState2;
                i5 = Integer.MAX_VALUE;
                i6 = i12;
                flowRowOverflow2 = flowRowOverflow5;
                companion = companion2;
                Object flowMeasurePolicy = new FlowMeasurePolicy(horizontal, vertical, horizontal.mo71getSpacingD9Ej5fM(), CROSS_AXIS_ALIGNMENT_TOP, vertical.mo71getSpacingD9Ej5fM(), Integer.MAX_VALUE, Integer.MAX_VALUE, flowLayoutOverflowState);
                composerImpl.updateRememberedValue(flowMeasurePolicy);
                rememberedValue2 = flowMeasurePolicy;
            } else {
                i4 = Integer.MAX_VALUE;
                flowLayoutOverflowState = flowLayoutOverflowState2;
                i5 = Integer.MAX_VALUE;
                i6 = i12;
                flowRowOverflow2 = flowRowOverflow5;
                companion = companion2;
            }
            FlowMeasurePolicy flowMeasurePolicy2 = (FlowMeasurePolicy) rememberedValue2;
            boolean z3 = ((3670016 & i11) == 1048576) | (i6 == 131072);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (z3 || rememberedValue3 == obj2) {
                ArrayList arrayList = new ArrayList();
                z = true;
                arrayList.add(new ComposableLambdaImpl(-139531073, new NodeCoordinator$drawBlock$1(3, composableLambdaImpl), true));
                flowRowOverflow3 = flowRowOverflow2;
                Function1 function1 = flowRowOverflow3.seeMoreGetter;
                FlowLayoutOverflowState flowLayoutOverflowState3 = flowLayoutOverflowState;
                Function2 function2 = function1 != null ? (Function2) function1.invoke(flowLayoutOverflowState3) : null;
                Function1 function12 = flowRowOverflow3.collapseGetter;
                Function2 function22 = function12 != null ? (Function2) function12.invoke(flowLayoutOverflowState3) : null;
                int ordinal = Transition$$ExternalSyntheticOutline0.ordinal(2);
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        if (function2 != null) {
                            arrayList.add(function2);
                        }
                        if (function22 != null) {
                            arrayList.add(function22);
                        }
                    }
                } else if (function2 != null) {
                    arrayList.add(function2);
                }
                composerImpl.updateRememberedValue(arrayList);
                obj = arrayList;
            } else {
                flowRowOverflow3 = flowRowOverflow2;
                z = true;
                obj = rememberedValue3;
            }
            ComposableLambdaImpl composableLambdaImpl2 = new ComposableLambdaImpl(-1953651383, new NodeCoordinator$drawBlock$1(17, (List) obj), z);
            boolean changed2 = composerImpl.changed(flowMeasurePolicy2);
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (changed2 || rememberedValue4 == obj2) {
                rememberedValue4 = new MultiContentMeasurePolicyImpl(flowMeasurePolicy2);
                composerImpl.updateRememberedValue(rememberedValue4);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) rememberedValue4;
            int i14 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, companion);
            ComposeUiNode.Companion.getClass();
            Function0 function0 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(function0);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, measurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i14))) {
                Scale$$ExternalSyntheticOutline0.m(i14, composerImpl, i14, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            composableLambdaImpl2.invoke(composerImpl, 0);
            composerImpl.end(z);
            flowRowOverflow4 = flowRowOverflow3;
            modifier2 = companion;
            i7 = i5;
            i8 = i4;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: androidx.compose.foundation.layout.FlowLayoutKt$FlowRow$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    ((Number) obj4).intValue();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i3 | 1);
                    ComposableLambdaImpl composableLambdaImpl3 = composableLambdaImpl;
                    int i15 = i7;
                    int i16 = i8;
                    FlowLayoutKt.FlowRow(Modifier.this, horizontal, vertical, i15, i16, flowRowOverflow4, composableLambdaImpl3, (ComposerImpl) obj3, updateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final long intrinsicCrossAxisSize(List list, Function3 function3, Function3 function32, int i, int i2, int i3, int i4, int i5, FlowLayoutOverflowState flowLayoutOverflowState) {
        int i6;
        IntIntPair intIntPair;
        int i7 = 0;
        if (list.isEmpty()) {
            return IntIntPair.m4constructorimpl(0, 0);
        }
        int i8 = Integer.MAX_VALUE;
        FlowLayoutBuildingBlocks flowLayoutBuildingBlocks = new FlowLayoutBuildingBlocks(i4, flowLayoutOverflowState, MathKt.Constraints(0, i, 0, Integer.MAX_VALUE), i5, i2, i3);
        Measurable measurable = (Measurable) CollectionsKt.getOrNull(0, list);
        int intValue = measurable != null ? ((Number) function32.invoke(measurable, 0, Integer.valueOf(i))).intValue() : 0;
        int intValue2 = measurable != null ? ((Number) function3.invoke(measurable, 0, Integer.valueOf(intValue))).intValue() : 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        if (flowLayoutBuildingBlocks.m78getWrapInfoOpUlnko(list.size() > 1, 0, IntIntPair.m4constructorimpl(i, Integer.MAX_VALUE), measurable == null ? null : new IntIntPair(IntIntPair.m4constructorimpl(intValue2, intValue)), 0, 0, 0, false, false).downChange) {
            IntIntPair m80ellipsisSizeF35zmw$foundation_layout_release = flowLayoutOverflowState.m80ellipsisSizeF35zmw$foundation_layout_release(0, 0, measurable != null);
            return IntIntPair.m4constructorimpl(m80ellipsisSizeF35zmw$foundation_layout_release != null ? (int) (m80ellipsisSizeF35zmw$foundation_layout_release.packedValue & 4294967295L) : 0, 0);
        }
        int size = list.size();
        int i12 = i;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            if (i13 >= size) {
                i13 = i14;
                break;
            }
            int i16 = i12 - intValue2;
            int i17 = i13 + 1;
            int max = Math.max(i11, intValue);
            Measurable measurable2 = (Measurable) CollectionsKt.getOrNull(i17, list);
            int intValue3 = measurable2 != null ? ((Number) function32.invoke(measurable2, Integer.valueOf(i17), Integer.valueOf(i))).intValue() : i7;
            int intValue4 = measurable2 != null ? ((Number) function3.invoke(measurable2, Integer.valueOf(i17), Integer.valueOf(intValue3))).intValue() + i2 : 0;
            boolean z = i13 + 2 < list.size();
            int i18 = i17 - i15;
            long m4constructorimpl = IntIntPair.m4constructorimpl(i16, i8);
            if (measurable2 == null) {
                i6 = i17;
                intIntPair = null;
            } else {
                i6 = i17;
                intIntPair = new IntIntPair(IntIntPair.m4constructorimpl(intValue4, intValue3));
            }
            i13 = i6;
            ConsumedData m78getWrapInfoOpUlnko = flowLayoutBuildingBlocks.m78getWrapInfoOpUlnko(z, i18, m4constructorimpl, intIntPair, i9, i10, max, false, false);
            if (m78getWrapInfoOpUlnko.positionChange) {
                int i19 = max + i3 + i10;
                FlowLayoutBuildingBlocks.WrapEllipsisInfo wrapEllipsisInfo = flowLayoutBuildingBlocks.getWrapEllipsisInfo(m78getWrapInfoOpUlnko, measurable2 != null, i9, i19, i16, i18);
                int i20 = intValue4 - i2;
                i9++;
                if (m78getWrapInfoOpUlnko.downChange) {
                    if (wrapEllipsisInfo != null && !wrapEllipsisInfo.placeEllipsisOnLastContentLine) {
                        i19 += ((int) (wrapEllipsisInfo.ellipsisSize & 4294967295L)) + i3;
                    }
                    i10 = i19;
                } else {
                    i12 = i;
                    i10 = i19;
                    intValue2 = i20;
                    i15 = i13;
                    i11 = 0;
                }
            } else {
                i11 = max;
                i12 = i16;
                intValue2 = intValue4;
            }
            intValue = intValue3;
            i14 = i13;
            i7 = 0;
            i8 = Integer.MAX_VALUE;
        }
        return IntIntPair.m4constructorimpl(i10 - i3, i13);
    }

    /* renamed from: measureAndCache-rqJ1uqs, reason: not valid java name */
    public static final void m79measureAndCacherqJ1uqs(Measurable measurable, FlowMeasurePolicy flowMeasurePolicy, long j, Function1 function1) {
        if (OffsetKt.getWeight(OffsetKt.getRowColumnParentData(measurable)) != 0.0f) {
            flowMeasurePolicy.getClass();
            measurable.minIntrinsicHeight(measurable.minIntrinsicWidth(Integer.MAX_VALUE));
            return;
        }
        OffsetKt.getRowColumnParentData(measurable);
        Placeable mo415measureBRTryo0 = measurable.mo415measureBRTryo0(j);
        function1.invoke(mo415measureBRTryo0);
        flowMeasurePolicy.getClass();
        mo415measureBRTryo0.getMeasuredWidth();
        mo415measureBRTryo0.getMeasuredHeight();
    }
}
