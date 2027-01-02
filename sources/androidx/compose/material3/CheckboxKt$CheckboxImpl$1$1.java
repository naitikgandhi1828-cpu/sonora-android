package androidx.compose.material3;

import android.graphics.Path;
import androidx.compose.animation.core.Transition;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxMeasurePolicy;
import androidx.compose.runtime.Recomposer$performRecompose$1$1;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPathMeasure;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.NodeCoordinator$drawBlock$1;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.util.MathHelpersKt;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.media3.extractor.ts.TsUtil;
import androidx.tracing.Trace;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class CheckboxKt$CheckboxImpl$1$1 extends Lambda implements Function1 {
    public final /* synthetic */ Object $borderColor;
    public final /* synthetic */ Object $boxColor;
    public final /* synthetic */ Object $checkCache;
    public final /* synthetic */ Object $checkCenterGravitationShiftFraction;
    public final /* synthetic */ Object $checkColor;
    public final /* synthetic */ Object $checkDrawFraction;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CheckboxKt$CheckboxImpl$1$1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i) {
        super(1);
        this.$r8$classId = i;
        this.$boxColor = obj;
        this.$borderColor = obj2;
        this.$checkColor = obj3;
        this.$checkDrawFraction = obj4;
        this.$checkCenterGravitationShiftFraction = obj5;
        this.$checkCache = obj6;
    }

    /* JADX WARN: Type inference failed for: r1v18, types: [java.lang.Object, java.util.Map] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Path path;
        Unit unit = Unit.INSTANCE;
        Object obj2 = this.$checkDrawFraction;
        Object obj3 = this.$checkColor;
        Object obj4 = this.$checkCache;
        Object obj5 = this.$boxColor;
        Object obj6 = this.$borderColor;
        Object obj7 = this.$checkCenterGravitationShiftFraction;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                DrawScope drawScope = (DrawScope) obj;
                float floor = (float) Math.floor(drawScope.mo59toPx0680j_4(CheckboxKt.StrokeWidth));
                long j = ((Color) ((State) obj5).getValue()).value;
                long j2 = ((Color) ((State) obj6).getValue()).value;
                float mo59toPx0680j_4 = drawScope.mo59toPx0680j_4(CheckboxKt.RadiusSize);
                float f = floor / 2.0f;
                Stroke stroke = new Stroke(floor, 0.0f, 0, 0, null, 30);
                float m294getWidthimpl = Size.m294getWidthimpl(drawScope.mo391getSizeNHjbRc());
                boolean m314equalsimpl0 = Color.m314equalsimpl0(j, j2);
                Fill fill = Fill.INSTANCE;
                if (m314equalsimpl0) {
                    drawScope.mo376drawRoundRectuAw5IA(j, (r26 & 2) != 0 ? 0L : 0L, FragmentManager$FragmentIntentSenderContract.Size(m294getWidthimpl, m294getWidthimpl), Trace.CornerRadius(mo59toPx0680j_4, mo59toPx0680j_4), (r26 & 16) != 0 ? Fill.INSTANCE : fill, (r26 & 32) != 0 ? 1.0f : 0.0f, null, 3);
                } else {
                    long Offset = TsUtil.Offset(floor, floor);
                    float f2 = m294getWidthimpl - (2 * floor);
                    long Size = FragmentManager$FragmentIntentSenderContract.Size(f2, f2);
                    float max = Math.max(0.0f, mo59toPx0680j_4 - floor);
                    drawScope.mo376drawRoundRectuAw5IA(j, (r26 & 2) != 0 ? 0L : Offset, Size, Trace.CornerRadius(max, max), (r26 & 16) != 0 ? Fill.INSTANCE : fill, (r26 & 32) != 0 ? 1.0f : 0.0f, null, 3);
                    float f3 = m294getWidthimpl - floor;
                    float f4 = mo59toPx0680j_4 - f;
                    drawScope.mo376drawRoundRectuAw5IA(j2, (r26 & 2) != 0 ? 0L : TsUtil.Offset(f, f), FragmentManager$FragmentIntentSenderContract.Size(f3, f3), Trace.CornerRadius(f4, f4), (r26 & 16) != 0 ? Fill.INSTANCE : stroke, (r26 & 32) != 0 ? 1.0f : 0.0f, null, 3);
                }
                long j3 = ((Color) ((State) obj3).getValue()).value;
                float floatValue = ((Number) ((Transition.TransitionAnimationState) obj2).value$delegate.getValue()).floatValue();
                float floatValue2 = ((Number) ((Transition.TransitionAnimationState) obj7).value$delegate.getValue()).floatValue();
                Stroke stroke2 = new Stroke(floor, 0.0f, 2, 0, null, 26);
                float m294getWidthimpl2 = Size.m294getWidthimpl(drawScope.mo391getSizeNHjbRc());
                float lerp = MathHelpersKt.lerp(0.4f, 0.5f, floatValue2);
                float lerp2 = MathHelpersKt.lerp(0.7f, 0.5f, floatValue2);
                float lerp3 = MathHelpersKt.lerp(0.5f, 0.5f, floatValue2);
                float lerp4 = MathHelpersKt.lerp(0.3f, 0.5f, floatValue2);
                CheckDrawingCache checkDrawingCache = (CheckDrawingCache) obj4;
                ((AndroidPath) checkDrawingCache.checkPath).reset();
                androidx.compose.ui.graphics.Path path2 = checkDrawingCache.checkPath;
                AndroidPath androidPath = (AndroidPath) path2;
                androidPath.moveTo(0.2f * m294getWidthimpl2, lerp3 * m294getWidthimpl2);
                androidPath.lineTo(lerp * m294getWidthimpl2, lerp2 * m294getWidthimpl2);
                androidPath.lineTo(0.8f * m294getWidthimpl2, m294getWidthimpl2 * lerp4);
                AndroidPathMeasure androidPathMeasure = checkDrawingCache.pathMeasure;
                if (path2 != null) {
                    androidPathMeasure.getClass();
                    if (!(path2 instanceof AndroidPath)) {
                        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                    }
                    path = ((AndroidPath) path2).internalPath;
                } else {
                    path = null;
                }
                androidPathMeasure.internalPathMeasure.setPath(path, false);
                androidx.compose.ui.graphics.Path path3 = checkDrawingCache.pathToDraw;
                ((AndroidPath) path3).reset();
                androidPathMeasure.getSegment(0.0f, androidPathMeasure.internalPathMeasure.getLength() * floatValue, path3);
                DrawScope.m384drawPathLG529CI$default(drawScope, checkDrawingCache.pathToDraw, j3, 0.0f, stroke2, 52);
                return unit;
            case 1:
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                Placeable[] placeableArr = (Placeable[]) obj5;
                int i = 0;
                int i2 = 0;
                for (int length = placeableArr.length; i < length; length = length) {
                    Placeable placeable = placeableArr[i];
                    Intrinsics.checkNotNull(placeable, "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable");
                    BoxKt.access$placeInBox(placementScope, placeable, (Measurable) ((List) obj6).get(i2), ((MeasureScope) obj3).getLayoutDirection(), ((Ref$IntRef) obj2).element, ((Ref$IntRef) obj7).element, ((BoxMeasurePolicy) obj4).alignment);
                    i++;
                    i2++;
                }
                return unit;
            default:
                SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
                ModalBottomSheetKt$Scrim$dismissSheet$2$1$1 modalBottomSheetKt$Scrim$dismissSheet$2$1$1 = new ModalBottomSheetKt$Scrim$dismissSheet$2$1$1((Function0) obj7, 1);
                KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
                semanticsConfiguration.set(SemanticsActions.Dismiss, new AccessibilityAction((String) obj6, modalBottomSheetKt$Scrim$dismissSheet$2$1$1));
                SheetState sheetState = (SheetState) obj5;
                SheetValue sheetValue = (SheetValue) sheetState.anchoredDraggableState.currentValue$delegate.getValue();
                SheetValue sheetValue2 = SheetValue.PartiallyExpanded;
                ContextScope contextScope = (ContextScope) obj4;
                if (sheetValue == sheetValue2) {
                    semanticsConfiguration.set(SemanticsActions.Expand, new AccessibilityAction((String) obj3, new NodeCoordinator$drawBlock$1.AnonymousClass1(sheetState, contextScope, sheetState, 7)));
                } else if (sheetState.anchoredDraggableState.getAnchors().anchors.containsKey(sheetValue2)) {
                    semanticsConfiguration.set(SemanticsActions.Collapse, new AccessibilityAction((String) obj2, new Recomposer$performRecompose$1$1(sheetState, 9, contextScope)));
                }
                return unit;
        }
    }
}
