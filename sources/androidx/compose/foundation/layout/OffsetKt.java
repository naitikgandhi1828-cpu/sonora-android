package androidx.compose.foundation.layout;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.material3.MaterialThemeKt$MaterialTheme$1;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.graphics.Insets;
import coil.ImageLoader$Builder;
import coil.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public abstract class OffsetKt {
    public static final int End = 6;
    public static final int Horizontal = 15;
    public static final int Left = 10;
    public static final int Right = 5;
    public static final int Start = 9;

    /* renamed from: Left, reason: collision with other field name */
    public static final Arrangement$End$1 f0Left = new Arrangement$End$1(1);

    /* renamed from: Right, reason: collision with other field name */
    public static final Arrangement$End$1 f1Right = new Arrangement$End$1(2);

    /* JADX WARN: Removed duplicated region for block: B:10:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void BoxWithConstraints(Modifier modifier, Alignment alignment, boolean z, final ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Alignment alignment2;
        int i4;
        final Modifier modifier3;
        final Alignment alignment3;
        boolean changed;
        Object rememberedValue;
        final boolean z2;
        RecomposeScopeImpl endRestartGroup;
        composerImpl.startRestartGroup(1781813501);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerImpl.changed(modifier) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            alignment2 = alignment;
            i3 |= composerImpl.changed(alignment) ? 32 : 16;
            i4 = i3 | 384;
            if ((i & 3072) == 0) {
                i4 |= composerImpl.changedInstance(composableLambdaImpl) ? 2048 : 1024;
            }
            if ((i4 & 1171) == 1170 || !composerImpl.getSkipping()) {
                modifier3 = i5 == 0 ? Modifier.Companion.$$INSTANCE : modifier2;
                alignment3 = i6 == 0 ? Alignment.Companion.TopStart : alignment2;
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(alignment3, false);
                changed = ((i4 & 7168) != 2048) | composerImpl.changed(maybeCachedBoxMeasurePolicy);
                rememberedValue = composerImpl.rememberedValue();
                if (!changed || rememberedValue == Composer$Companion.Empty) {
                    rememberedValue = new MaterialThemeKt$MaterialTheme$1(maybeCachedBoxMeasurePolicy, 4, composableLambdaImpl);
                    composerImpl.updateRememberedValue(rememberedValue);
                }
                LayoutIdKt.SubcomposeLayout(modifier3, (Function2) rememberedValue, composerImpl, i4 & 14, 0);
                z2 = false;
            } else {
                composerImpl.skipToGroupEnd();
                z2 = z;
                modifier3 = modifier2;
                alignment3 = alignment2;
            }
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.block = new Function2() { // from class: androidx.compose.foundation.layout.BoxWithConstraintsKt$BoxWithConstraints$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                        ComposableLambdaImpl composableLambdaImpl2 = composableLambdaImpl;
                        Alignment alignment4 = alignment3;
                        OffsetKt.BoxWithConstraints(Modifier.this, alignment4, z2, composableLambdaImpl2, (ComposerImpl) obj, updateChangedFlags, i2);
                        return Unit.INSTANCE;
                    }
                };
                return;
            }
            return;
        }
        alignment2 = alignment;
        i4 = i3 | 384;
        if ((i & 3072) == 0) {
        }
        if ((i4 & 1171) == 1170) {
        }
        if (i5 == 0) {
        }
        if (i6 == 0) {
        }
        MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(alignment3, false);
        changed = ((i4 & 7168) != 2048) | composerImpl.changed(maybeCachedBoxMeasurePolicy2);
        rememberedValue = composerImpl.rememberedValue();
        if (!changed) {
        }
        rememberedValue = new MaterialThemeKt$MaterialTheme$1(maybeCachedBoxMeasurePolicy2, 4, composableLambdaImpl);
        composerImpl.updateRememberedValue(rememberedValue);
        LayoutIdKt.SubcomposeLayout(modifier3, (Function2) rememberedValue, composerImpl, i4 & 14, 0);
        z2 = false;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* renamed from: PaddingValues-a9UjIt4$default, reason: not valid java name */
    public static PaddingValuesImpl m86PaddingValuesa9UjIt4$default(float f, float f2, int i) {
        float f3 = 0;
        if ((i & 2) != 0) {
            f = 0;
        }
        return new PaddingValuesImpl(f3, f, 0, f2);
    }

    public static final void Spacer(ComposerImpl composerImpl, Modifier modifier) {
        SpacerMeasurePolicy spacerMeasurePolicy = SpacerMeasurePolicy.INSTANCE;
        int i = composerImpl.compoundKeyHash;
        Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, modifier);
        PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
        ComposeUiNode.Companion.getClass();
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
        ImageLoader$Builder imageLoader$Builder = composerImpl.applier;
        composerImpl.startReusableNode();
        if (composerImpl.inserting) {
            composerImpl.createNode(layoutNode$Companion$Constructor$1);
        } else {
            composerImpl.useNode();
        }
        AnchoredGroupPath.m237setimpl(composerImpl, spacerMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
        AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
        if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i))) {
            Scale$$ExternalSyntheticOutline0.m(i, composerImpl, i, composeUiNode$Companion$SetModifier$1);
        }
        composerImpl.end(true);
    }

    public static final float calculateEndPadding(PaddingValues paddingValues, LayoutDirection layoutDirection) {
        return layoutDirection == LayoutDirection.Ltr ? paddingValues.mo84calculateRightPaddingu2uoSUM(layoutDirection) : paddingValues.mo83calculateLeftPaddingu2uoSUM(layoutDirection);
    }

    public static final float calculateStartPadding(PaddingValues paddingValues, LayoutDirection layoutDirection) {
        return layoutDirection == LayoutDirection.Ltr ? paddingValues.mo83calculateLeftPaddingu2uoSUM(layoutDirection) : paddingValues.mo84calculateRightPaddingu2uoSUM(layoutDirection);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m87constructorimpl(long j, int i) {
        return MathKt.Constraints(i == 1 ? Constraints.m567getMinWidthimpl(j) : Constraints.m566getMinHeightimpl(j), i == 1 ? Constraints.m565getMaxWidthimpl(j) : Constraints.m564getMaxHeightimpl(j), i == 1 ? Constraints.m566getMinHeightimpl(j) : Constraints.m567getMinWidthimpl(j), i == 1 ? Constraints.m564getMaxHeightimpl(j) : Constraints.m565getMaxWidthimpl(j));
    }

    public static final RowColumnParentData getRowColumnParentData(Measurable measurable) {
        Object parentData = measurable.getParentData();
        if (parentData instanceof RowColumnParentData) {
            return (RowColumnParentData) parentData;
        }
        return null;
    }

    public static final float getWeight(RowColumnParentData rowColumnParentData) {
        if (rowColumnParentData != null) {
            return rowColumnParentData.weight;
        }
        return 0.0f;
    }

    public static final Modifier imePadding(Modifier modifier) {
        return Actual_jvmKt.composed(modifier, new FlowMeasurePolicy$maxMainAxisIntrinsicItemSize$1(3, 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v47 */
    /* JADX WARN: Type inference failed for: r1v48, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v49 */
    public static final MeasureResult measure(RowColumnMeasurePolicy rowColumnMeasurePolicy, int i, int i2, int i3, int i4, int i5, MeasureScope measureScope, List list, Placeable[] placeableArr, int i6, int i7, int[] iArr, int i8) {
        int[] iArr2;
        String str;
        float f;
        String str2;
        long j;
        String str3;
        String str4;
        int i9;
        RowColumnMeasurePolicy rowColumnMeasurePolicy2;
        int i10;
        int coerceIn;
        int i11;
        String str5;
        String str6;
        float f2;
        String str7;
        String str8;
        int i12;
        float f3;
        String str9;
        long j2;
        String str10;
        int i13;
        String str11;
        long j3;
        String str12;
        long j4;
        String str13;
        float f4;
        float f5;
        float f6;
        boolean z;
        int i14;
        long j5;
        int i15;
        int i16;
        ?? r1;
        List list2 = list;
        int i17 = i7;
        long j6 = i5;
        int i18 = i17 - i6;
        int[] iArr3 = new int[i18];
        int i19 = i6;
        float f7 = 0.0f;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        while (i19 < i17) {
            Measurable measurable = (Measurable) list2.get(i19);
            float weight = getWeight(getRowColumnParentData(measurable));
            if (weight > 0.0f) {
                f7 += weight;
                i20++;
                j5 = j6;
                i15 = i18;
            } else {
                int i24 = i3 - i21;
                Placeable placeable = placeableArr[i19];
                if (placeable == null) {
                    i15 = i18;
                    if (i3 == Integer.MAX_VALUE) {
                        j5 = j6;
                        r1 = 0;
                        i16 = Integer.MAX_VALUE;
                    } else {
                        i16 = i24 < 0 ? 0 : i24;
                        j5 = j6;
                        r1 = 0;
                    }
                    placeable = measurable.mo415measureBRTryo0(rowColumnMeasurePolicy.mo77createConstraintsxF2OJ5Q(r1, i16, i4, r1));
                } else {
                    j5 = j6;
                    i15 = i18;
                }
                Placeable placeable2 = placeable;
                int mainAxisSize = rowColumnMeasurePolicy.mainAxisSize(placeable2);
                int crossAxisSize = rowColumnMeasurePolicy.crossAxisSize(placeable2);
                iArr3[i19 - i6] = mainAxisSize;
                int i25 = i24 - mainAxisSize;
                if (i25 < 0) {
                    i25 = 0;
                }
                i22 = Math.min(i5, i25);
                i21 += mainAxisSize + i22;
                int max = Math.max(i23, crossAxisSize);
                placeableArr[i19] = placeable2;
                i23 = max;
            }
            i19++;
            list2 = list;
            i18 = i15;
            j6 = j5;
        }
        long j7 = j6;
        int i26 = i18;
        int i27 = i23;
        if (i20 == 0) {
            i11 = i21 - i22;
            i9 = i;
            iArr2 = iArr3;
            coerceIn = 0;
            i10 = 0;
            rowColumnMeasurePolicy2 = rowColumnMeasurePolicy;
        } else {
            int i28 = i3 != Integer.MAX_VALUE ? i3 : i;
            long j8 = (i20 - 1) * j7;
            int[] iArr4 = iArr3;
            long coerceAtLeast = Collections.coerceAtLeast((i28 - i21) - j8, 0L);
            float f8 = coerceAtLeast / f7;
            int i29 = i6;
            long j9 = coerceAtLeast;
            while (true) {
                iArr2 = iArr4;
                str = "weightedSize ";
                f = f7;
                str2 = "weightChildrenCount ";
                j = coerceAtLeast;
                str3 = "arrangementSpacingPx ";
                str4 = "remainingToTarget ";
                if (i29 >= i17) {
                    break;
                }
                float weight2 = getWeight(getRowColumnParentData((Measurable) list.get(i29)));
                long j10 = j8;
                float f9 = f8 * weight2;
                try {
                    j9 -= Math.round(f9);
                    i29++;
                    i17 = i7;
                    iArr4 = iArr2;
                    f7 = f;
                    coerceAtLeast = j;
                    j8 = j10;
                } catch (IllegalArgumentException e) {
                    throw new IllegalArgumentException("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/297974033 mainAxisMax " + i3 + "mainAxisMin " + i + "targetSpace " + i28 + "arrangementSpacingPx " + j7 + "weightChildrenCount " + i20 + "fixedSpace " + i21 + "arrangementSpacingTotal " + j10 + str4 + j + "totalWeight " + f + "weightUnitSpace " + f8 + "itemWeight " + weight2 + str + f9).initCause(e);
                }
            }
            List list3 = list;
            long j11 = j8;
            String str14 = "weightUnitSpace ";
            long j12 = j7;
            String str15 = "totalWeight ";
            long j13 = j;
            i9 = i;
            String str16 = "fixedSpace ";
            int i30 = i21;
            int i31 = 0;
            int i32 = i6;
            int i33 = i7;
            int i34 = i27;
            String str17 = "arrangementSpacingTotal ";
            while (i32 < i33) {
                if (placeableArr[i32] == null) {
                    Measurable measurable2 = (Measurable) list3.get(i32);
                    RowColumnParentData rowColumnParentData = getRowColumnParentData(measurable2);
                    int i35 = i20;
                    float weight3 = getWeight(rowColumnParentData);
                    if (weight3 <= 0.0f) {
                        throw new IllegalStateException("All weights <= 0 should have placeables");
                    }
                    String str18 = str2;
                    int signum = Long.signum(j9);
                    long j14 = j12;
                    j9 -= signum;
                    float f10 = f8 * weight3;
                    int max2 = Math.max(0, Math.round(f10) + signum);
                    if (rowColumnParentData != null) {
                        try {
                            z = rowColumnParentData.fill;
                        } catch (IllegalArgumentException e2) {
                            e = e2;
                            str13 = str3;
                            f4 = f8;
                            f5 = weight3;
                            str8 = str15;
                            f6 = f10;
                            throw new IllegalArgumentException("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/300280216 mainAxisMax " + i3 + "mainAxisMin " + i9 + "targetSpace " + i28 + str13 + j14 + str18 + i35 + str16 + i30 + str17 + j11 + str4 + j13 + str8 + f + str14 + f4 + "weight " + f5 + str + f6 + "crossAxisDesiredSize nullremainderUnit " + signum + "childMainAxisSize " + max2).initCause(e);
                        }
                    } else {
                        z = true;
                    }
                    try {
                        if (z && max2 != Integer.MAX_VALUE) {
                            str13 = str3;
                            f4 = f8;
                            i14 = max2;
                            f5 = weight3;
                            str8 = str15;
                            f6 = f10;
                            Placeable mo415measureBRTryo0 = measurable2.mo415measureBRTryo0(rowColumnMeasurePolicy.mo77createConstraintsxF2OJ5Q(i14, max2, i4, true));
                            int mainAxisSize2 = rowColumnMeasurePolicy.mainAxisSize(mo415measureBRTryo0);
                            int crossAxisSize2 = rowColumnMeasurePolicy.crossAxisSize(mo415measureBRTryo0);
                            iArr2[i32 - i6] = mainAxisSize2;
                            i31 += mainAxisSize2;
                            int max3 = Math.max(i34, crossAxisSize2);
                            placeableArr[i32] = mo415measureBRTryo0;
                            i34 = max3;
                            str7 = str;
                            i12 = i30;
                            f3 = f;
                            i13 = i35;
                            j3 = j14;
                            j2 = j13;
                            str6 = str13;
                            str5 = str17;
                            str9 = str4;
                            str10 = str14;
                            long j15 = j11;
                            str12 = str16;
                            str11 = str18;
                            j4 = j15;
                            f2 = f4;
                        }
                        Placeable mo415measureBRTryo02 = measurable2.mo415measureBRTryo0(rowColumnMeasurePolicy.mo77createConstraintsxF2OJ5Q(i14, max2, i4, true));
                        int mainAxisSize22 = rowColumnMeasurePolicy.mainAxisSize(mo415measureBRTryo02);
                        int crossAxisSize22 = rowColumnMeasurePolicy.crossAxisSize(mo415measureBRTryo02);
                        iArr2[i32 - i6] = mainAxisSize22;
                        i31 += mainAxisSize22;
                        int max32 = Math.max(i34, crossAxisSize22);
                        placeableArr[i32] = mo415measureBRTryo02;
                        i34 = max32;
                        str7 = str;
                        i12 = i30;
                        f3 = f;
                        i13 = i35;
                        j3 = j14;
                        j2 = j13;
                        str6 = str13;
                        str5 = str17;
                        str9 = str4;
                        str10 = str14;
                        long j152 = j11;
                        str12 = str16;
                        str11 = str18;
                        j4 = j152;
                        f2 = f4;
                    } catch (IllegalArgumentException e3) {
                        e = e3;
                        throw new IllegalArgumentException("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/300280216 mainAxisMax " + i3 + "mainAxisMin " + i9 + "targetSpace " + i28 + str13 + j14 + str18 + i35 + str16 + i30 + str17 + j11 + str4 + j13 + str8 + f + str14 + f4 + "weight " + f5 + str + f6 + "crossAxisDesiredSize nullremainderUnit " + signum + "childMainAxisSize " + max2).initCause(e);
                    }
                    str13 = str3;
                    f4 = f8;
                    f5 = weight3;
                    str8 = str15;
                    i14 = 0;
                    f6 = f10;
                } else {
                    str5 = str17;
                    str6 = str3;
                    f2 = f8;
                    str7 = str;
                    str8 = str15;
                    i12 = i30;
                    f3 = f;
                    str9 = str4;
                    j2 = j13;
                    str10 = str14;
                    i13 = i20;
                    long j16 = j11;
                    str11 = str2;
                    j3 = j12;
                    str12 = str16;
                    j4 = j16;
                }
                i32++;
                list3 = list;
                i20 = i13;
                j13 = j2;
                str14 = str10;
                str4 = str9;
                str17 = str5;
                j12 = j3;
                str3 = str6;
                f = f3;
                str2 = str11;
                i33 = i7;
                str15 = str8;
                f8 = f2;
                long j17 = j4;
                i30 = i12;
                str = str7;
                str16 = str12;
                j11 = j17;
            }
            rowColumnMeasurePolicy2 = rowColumnMeasurePolicy;
            int i36 = i30;
            i10 = 0;
            coerceIn = Collections.coerceIn((int) (i31 + j11), 0, i3 - i36);
            i27 = i34;
            i11 = i36;
        }
        int i37 = coerceIn + i11;
        if (i37 < 0) {
            i37 = i10;
        }
        int max4 = Math.max(i37, i9);
        int max5 = Math.max(i27, Math.max(i2, i10));
        int[] iArr5 = new int[i26];
        for (int i38 = i10; i38 < i26; i38++) {
            iArr5[i38] = i10;
        }
        rowColumnMeasurePolicy2.populateMainAxisPositions(max4, iArr2, iArr5, measureScope);
        return rowColumnMeasurePolicy.placeHelper(placeableArr, measureScope, iArr5, max4, max5, iArr, i8, i6, i7);
    }

    public static final Modifier offset(Function1 function1) {
        return new OffsetPxElement(function1);
    }

    /* renamed from: offset-VpY3zN4$default, reason: not valid java name */
    public static Modifier m89offsetVpY3zN4$default(float f) {
        return new OffsetElement(f, 0);
    }

    public static final Modifier padding(Modifier modifier, PaddingValues paddingValues) {
        return modifier.then(new PaddingValuesElement(paddingValues));
    }

    /* renamed from: padding-3ABfNKs, reason: not valid java name */
    public static final Modifier m90padding3ABfNKs(Modifier modifier, float f) {
        return modifier.then(new PaddingElement(f, f, f, f));
    }

    /* renamed from: padding-VpY3zN4, reason: not valid java name */
    public static final Modifier m91paddingVpY3zN4(Modifier modifier, float f, float f2) {
        return modifier.then(new PaddingElement(f, f2, f, f2));
    }

    /* renamed from: padding-VpY3zN4$default, reason: not valid java name */
    public static Modifier m92paddingVpY3zN4$default(Modifier modifier, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = 0;
        }
        if ((i & 2) != 0) {
            f2 = 0;
        }
        return m91paddingVpY3zN4(modifier, f, f2);
    }

    /* renamed from: padding-qDBjuR0, reason: not valid java name */
    public static final Modifier m93paddingqDBjuR0(Modifier modifier, float f, float f2, float f3, float f4) {
        return modifier.then(new PaddingElement(f, f2, f3, f4));
    }

    /* renamed from: padding-qDBjuR0$default, reason: not valid java name */
    public static Modifier m94paddingqDBjuR0$default(Modifier modifier, float f, float f2, float f3, float f4, int i) {
        if ((i & 1) != 0) {
            f = 0;
        }
        if ((i & 2) != 0) {
            f2 = 0;
        }
        if ((i & 4) != 0) {
            f3 = 0;
        }
        if ((i & 8) != 0) {
            f4 = 0;
        }
        return m93paddingqDBjuR0(modifier, f, f2, f3, f4);
    }

    /* renamed from: toBoxConstraints-OenEA2s, reason: not valid java name */
    public static final long m95toBoxConstraintsOenEA2s(long j) {
        return MathKt.Constraints(Constraints.m567getMinWidthimpl(j), Constraints.m565getMaxWidthimpl(j), Constraints.m566getMinHeightimpl(j), Constraints.m564getMaxHeightimpl(j));
    }

    public static final InsetsValues toInsetsValues(Insets insets) {
        return new InsetsValues(insets.left, insets.top, insets.right, insets.bottom);
    }

    public static final void valueToString_impl$lambda$0$appendPlus(StringBuilder sb, String str) {
        if (sb.length() > 0) {
            sb.append('+');
        }
        sb.append(str);
    }

    public static final Modifier width(Modifier modifier) {
        return modifier.then(new IntrinsicWidthElement());
    }

    public abstract int align$foundation_layout_release(int i, LayoutDirection layoutDirection);
}
