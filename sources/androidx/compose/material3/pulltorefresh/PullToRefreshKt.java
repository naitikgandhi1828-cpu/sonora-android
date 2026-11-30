package androidx.compose.material3.pulltorefresh;

import android.graphics.Matrix;
import androidx.compose.animation.FlingCalculator;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$2$1$4;
import androidx.compose.material3.ModalBottomSheetKt$Scrim$dismissSheet$2$1$1;
import androidx.compose.material3.SliderKt$Slider$13;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.MultiParagraph$fillBoundingBoxes$1;
import androidx.media3.extractor.ts.TsUtil;
import coil.ImageLoader$Builder;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class PullToRefreshKt {
    public static final float StrokeWidth = (float) 2.5d;
    public static final float ArcRadius = (float) 5.5d;
    public static final float SpinnerSize = 16;
    public static final float SpinnerContainerSize = 40;
    public static final float ArrowWidth = 10;
    public static final float ArrowHeight = 5;
    public static final TweenSpec AlphaTween = AnimatableKt.tween$default(300, 0, EasingKt.LinearEasing, 2);

    public static final void PullToRefreshBox(boolean z, Function0 function0, Modifier modifier, PullToRefreshState pullToRefreshState, Alignment alignment, Function3 function3, ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i) {
        int i2;
        Alignment alignment2;
        composerImpl.startRestartGroup(1902956467);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(z) ? 4 : 2) | i;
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
            i2 |= composerImpl.changed(pullToRefreshState) ? 2048 : 1024;
        }
        int i3 = i2 | 24576;
        if ((196608 & i) == 0) {
            i3 |= composerImpl.changedInstance(function3) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= composerImpl.changedInstance(composableLambdaImpl) ? 1048576 : 524288;
        }
        if ((599187 & i3) == 599186 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            alignment2 = alignment;
        } else {
            composerImpl.startDefaults();
            if ((i & 1) == 0 || composerImpl.getDefaultsInvalid()) {
                alignment2 = Alignment.Companion.TopStart;
            } else {
                composerImpl.skipToGroupEnd();
                alignment2 = alignment;
            }
            composerImpl.endDefaults();
            Modifier then = modifier.then(new PullToRefreshElement(z, function0, true, pullToRefreshState, PullToRefreshDefaults.PositionalThreshold));
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(alignment2, false);
            int i4 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, then);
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
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i4))) {
                Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            composableLambdaImpl.invoke(boxScopeInstance, composerImpl, Integer.valueOf(((i3 >> 15) & 112) | 6));
            function3.invoke(boxScopeInstance, composerImpl, Integer.valueOf(((i3 >> 12) & 112) | 6));
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new SliderKt$Slider$13(z, function0, modifier, pullToRefreshState, alignment2, function3, composableLambdaImpl, i);
        }
    }

    /* renamed from: access$CircularArrowProgressIndicator-RPmYEkk, reason: not valid java name */
    public static final void m234access$CircularArrowProgressIndicatorRPmYEkk(final Function0 function0, final long j, ComposerImpl composerImpl, final int i) {
        int i2;
        Modifier modifier;
        int i3;
        composerImpl.startRestartGroup(-569718810);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(j) ? 32 : 16;
        }
        int i4 = i2;
        if ((i4 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            Object obj2 = rememberedValue;
            if (rememberedValue == obj) {
                AndroidPath Path = ColorKt.Path();
                Path.m306setFillTypeoQ8Xj4U(1);
                composerImpl.updateRememberedValue(Path);
                obj2 = Path;
            }
            Object obj3 = (Path) obj2;
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (rememberedValue2 == obj) {
                rememberedValue2 = AnchoredGroupPath.derivedStateOf(new ModalBottomSheetKt$Scrim$dismissSheet$2$1$1(function0, 2));
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            Object animateFloatAsState = AnimateAsStateKt.animateFloatAsState(((Number) ((State) rememberedValue2).getValue()).floatValue(), AlphaTween, null, composerImpl, 48, 28);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            int i5 = i4 & 14;
            boolean z = i5 == 4;
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (z || rememberedValue3 == obj) {
                rememberedValue3 = new ModalBottomSheetKt$ModalBottomSheet$2$1$4(function0, 5);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            Modifier m103size3ABfNKs = SizeKt.m103size3ABfNKs(SemanticsModifierKt.semantics(companion, true, (Function1) rememberedValue3), SpinnerSize);
            boolean changed = (i5 == 4) | composerImpl.changed(animateFloatAsState) | ((i4 & 112) == 32) | composerImpl.changedInstance(obj3);
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (changed || rememberedValue4 == obj) {
                modifier = m103size3ABfNKs;
                i3 = 0;
                Object multiParagraph$fillBoundingBoxes$1 = new MultiParagraph$fillBoundingBoxes$1(2, j, function0, animateFloatAsState, obj3);
                composerImpl.updateRememberedValue(multiParagraph$fillBoundingBoxes$1);
                rememberedValue4 = multiParagraph$fillBoundingBoxes$1;
            } else {
                modifier = m103size3ABfNKs;
                i3 = 0;
            }
            ImageKt.Canvas(modifier, (Function1) rememberedValue4, composerImpl, i3);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$CircularArrowProgressIndicator$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    ((Number) obj5).intValue();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    PullToRefreshKt.m234access$CircularArrowProgressIndicatorRPmYEkk(Function0.this, j, (ComposerImpl) obj4, updateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* renamed from: access$drawArrow-uDrxG_w, reason: not valid java name */
    public static final void m235access$drawArrowuDrxG_w(DrawScope drawScope, Path path, Rect rect, long j, float f, FlingCalculator flingCalculator) {
        AndroidPath androidPath = (AndroidPath) path;
        androidPath.reset();
        androidPath.moveTo(0.0f, 0.0f);
        float f2 = ArrowWidth;
        float mo59toPx0680j_4 = drawScope.mo59toPx0680j_4(f2);
        float f3 = flingCalculator.magicPhysicalCoefficient;
        androidPath.lineTo((mo59toPx0680j_4 * f3) / 2, drawScope.mo59toPx0680j_4(ArrowHeight) * f3);
        androidPath.lineTo(drawScope.mo59toPx0680j_4(f2) * f3, 0.0f);
        float m281getXimpl = (Offset.m281getXimpl(rect.m289getCenterF1C5BW0()) + (Math.min(rect.getWidth(), rect.getHeight()) / 2.0f)) - ((drawScope.mo59toPx0680j_4(f2) * f3) / 2.0f);
        float m282getYimpl = Offset.m282getYimpl(rect.m289getCenterF1C5BW0());
        float f4 = StrokeWidth;
        long Offset = TsUtil.Offset(m281getXimpl, m282getYimpl - drawScope.mo59toPx0680j_4(f4));
        Matrix matrix = androidPath.mMatrix;
        if (matrix == null) {
            androidPath.mMatrix = new Matrix();
        } else {
            matrix.reset();
        }
        Matrix matrix2 = androidPath.mMatrix;
        Intrinsics.checkNotNull(matrix2);
        matrix2.setTranslate(Offset.m281getXimpl(Offset), Offset.m282getYimpl(Offset));
        Matrix matrix3 = androidPath.mMatrix;
        Intrinsics.checkNotNull(matrix3);
        androidPath.internalPath.transform(matrix3);
        float mo59toPx0680j_42 = flingCalculator.friction - drawScope.mo59toPx0680j_4(f4);
        long mo390getCenterF1C5BW0 = drawScope.mo390getCenterF1C5BW0();
        ImageLoader$Builder drawContext = drawScope.getDrawContext();
        long m649getSizeNHjbRc = drawContext.m649getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            ((DrawResult) drawContext.applicationContext).m249rotateUv8p0NA(mo59toPx0680j_42, mo390getCenterF1C5BW0);
            DrawScope.m384drawPathLG529CI$default(drawScope, androidPath, j, f, new Stroke(drawScope.mo59toPx0680j_4(f4), 0.0f, 0, 0, null, 30), 48);
        } finally {
            Scale$$ExternalSyntheticOutline0.m(drawContext, m649getSizeNHjbRc);
        }
    }
}
