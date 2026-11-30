package androidx.compose.material3;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* loaded from: classes.dex */
public abstract class SurfaceKt {
    public static final DynamicProvidableCompositionLocal LocalAbsoluteTonalElevation = new DynamicProvidableCompositionLocal(NeverEqualPolicy.INSTANCE$3, ShapesKt$LocalShapes$1.INSTANCE$10);

    /* renamed from: Surface-T9BRK9s, reason: not valid java name */
    public static final void m226SurfaceT9BRK9s(final Modifier modifier, Shape shape, final long j, long j2, float f, float f2, final ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i, int i2) {
        final Shape shape2 = (i2 & 2) != 0 ? ColorKt.RectangleShape : shape;
        long m204contentColorForek8zF_U = (i2 & 8) != 0 ? ColorSchemeKt.m204contentColorForek8zF_U(j, composerImpl) : j2;
        float f3 = (i2 & 16) != 0 ? 0 : f;
        final float f4 = (i2 & 32) != 0 ? 0 : f2;
        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = LocalAbsoluteTonalElevation;
        final float f5 = ((Dp) composerImpl.consume(dynamicProvidableCompositionLocal)).value + f3;
        AnchoredGroupPath.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.LocalContentColor.defaultProvidedValue$runtime_release(new Color(m204contentColorForek8zF_U)), dynamicProvidableCompositionLocal.defaultProvidedValue$runtime_release(new Dp(f5))}, ThreadMap_jvmKt.rememberComposableLambda(-70914509, new Function2() { // from class: androidx.compose.material3.SurfaceKt$Surface$1

            /* renamed from: androidx.compose.material3.SurfaceKt$Surface$1$2, reason: invalid class name */
            public final class AnonymousClass2 extends Lambda implements Function1 {
                public final /* synthetic */ int $r8$classId;
                public static final AnonymousClass2 INSTANCE$1 = new AnonymousClass2(1, 1);
                public static final AnonymousClass2 INSTANCE$2 = new AnonymousClass2(1, 2);
                public static final AnonymousClass2 INSTANCE$3 = new AnonymousClass2(1, 3);
                public static final AnonymousClass2 INSTANCE$4 = new AnonymousClass2(1, 4);
                public static final AnonymousClass2 INSTANCE$5 = new AnonymousClass2(1, 5);
                public static final AnonymousClass2 INSTANCE$6 = new AnonymousClass2(1, 6);
                public static final AnonymousClass2 INSTANCE = new AnonymousClass2(1, 0);
                public static final AnonymousClass2 INSTANCE$7 = new AnonymousClass2(1, 7);

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public /* synthetic */ AnonymousClass2(int i, int i2) {
                    super(i);
                    this.$r8$classId = i2;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit unit = Unit.INSTANCE;
                    switch (this.$r8$classId) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
                            SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.IsTraversalGroup;
                            KProperty kProperty = SemanticsPropertiesKt.$$delegatedProperties[5];
                            semanticsPropertyKey.setValue((SemanticsConfiguration) obj, Boolean.TRUE);
                            return unit;
                        case 1:
                            return unit;
                        case 2:
                            SemanticsPropertiesKt.setTraversalGroup((SemanticsConfiguration) obj);
                            return unit;
                        case 3:
                            return Boolean.TRUE;
                        case 4:
                            KProperty[] kPropertyArr2 = SemanticsPropertiesKt.$$delegatedProperties;
                            ((SemanticsConfiguration) obj).set(SemanticsProperties.IsDialog, unit);
                            return unit;
                        case OffsetKt.Right /* 5 */:
                            return unit;
                        case OffsetKt.End /* 6 */:
                            return unit;
                        default:
                            List list = (List) obj;
                            return new TopAppBarState(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue(), ((Number) list.get(2)).floatValue());
                    }
                }
            }

            /* renamed from: androidx.compose.material3.SurfaceKt$Surface$1$3, reason: invalid class name */
            public final class AnonymousClass3 extends SuspendLambda implements Function2 {
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(2, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    AnonymousClass3 anonymousClass3 = (AnonymousClass3) create((SuspendingPointerInputModifierNodeImpl) obj, (Continuation) obj2);
                    Unit unit = Unit.INSTANCE;
                    anonymousClass3.invokeSuspend(unit);
                    return unit;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                long Color;
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                int intValue = ((Number) obj2).intValue() & 3;
                Unit unit = Unit.INSTANCE;
                if (intValue == 2 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    ColorScheme colorScheme = (ColorScheme) composerImpl2.consume(ColorSchemeKt.LocalColorScheme);
                    boolean booleanValue = ((Boolean) composerImpl2.consume(ColorSchemeKt.LocalTonalElevationEnabled)).booleanValue();
                    long j3 = colorScheme.surface;
                    long j4 = j;
                    if (Color.m314equalsimpl0(j4, j3) && booleanValue) {
                        boolean m572equalsimpl0 = Dp.m572equalsimpl0(f5, 0);
                        j4 = colorScheme.surface;
                        if (!m572equalsimpl0) {
                            Color = ColorKt.Color(Color.m319getRedimpl(r11), Color.m318getGreenimpl(r11), Color.m316getBlueimpl(r11), ((((float) Math.log(r6 + 1)) * 4.5f) + 2.0f) / 100.0f, Color.m317getColorSpaceimpl(colorScheme.surfaceTint));
                            j4 = ColorKt.m323compositeOverOWjLjI(Color, j4);
                        }
                    }
                    float mo59toPx0680j_4 = ((Density) composerImpl2.consume(CompositionLocalsKt.LocalDensity)).mo59toPx0680j_4(f4);
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    Shape shape3 = shape2;
                    Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(SemanticsModifierKt.semantics(ClipKt.clip(ImageKt.m34backgroundbw27NRU(Modifier.this.then(mo59toPx0680j_4 > 0.0f ? ColorKt.m330graphicsLayerAp8cVGQ$default(companion, 0.0f, mo59toPx0680j_4, 0.0f, shape3, false, 124895) : companion).then(companion), j4, shape3), shape3), false, AnonymousClass2.INSTANCE), unit, new AnonymousClass3(2, null));
                    MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, true);
                    int i3 = composerImpl2.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl2.currentCompositionLocalScope();
                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl2, pointerInput);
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
                    if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i3))) {
                        Scale$$ExternalSyntheticOutline0.m(i3, composerImpl2, i3, composeUiNode$Companion$SetModifier$1);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier, ComposeUiNode.Companion.SetModifier);
                    composableLambdaImpl.invoke(composerImpl2, 0);
                    composerImpl2.end(true);
                }
                return unit;
            }
        }, composerImpl), composerImpl, 56);
    }
}
