package androidx.compose.foundation.text;

import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.foundation.IndicationKt$indication$2;
import androidx.compose.foundation.layout.InsetsPaddingModifier;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.PaddingValuesConsumingModifier;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.text.selection.SelectionMagnifierKt;
import androidx.compose.foundation.text.selection.SelectionManager;
import androidx.compose.foundation.text.selection.SelectionManager_androidKt$selectionMagnifier$1$2$1;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.material3.ScaffoldKt$Scaffold$1$1;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.Recomposer$performRecompose$1$1;
import androidx.compose.runtime.State;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.PainterNode$measure$1;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontFamilyResolverImpl;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.media3.extractor.ts.TsUtil;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class TextFieldSizeKt$textFieldMinSize$1 extends Lambda implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $style;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TextFieldSizeKt$textFieldMinSize$1(int i, Object obj) {
        super(3);
        this.$r8$classId = i;
        this.$style = obj;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long computeSizeForDefaultText;
        long computeSizeForDefaultText2;
        EmptyMap emptyMap = EmptyMap.INSTANCE;
        int i = 5;
        NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
        int i2 = 0;
        Object obj4 = this.$style;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ComposerImpl composerImpl = (ComposerImpl) obj2;
                ((Number) obj3).intValue();
                composerImpl.startReplaceGroup(1582736677);
                Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
                FontFamily.Resolver resolver = (FontFamily.Resolver) composerImpl.consume(CompositionLocalsKt.LocalFontFamilyResolver);
                LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection);
                TextStyle textStyle = (TextStyle) obj4;
                boolean changed = composerImpl.changed(textStyle) | composerImpl.changed(layoutDirection);
                Object rememberedValue = composerImpl.rememberedValue();
                if (changed || rememberedValue == neverEqualPolicy) {
                    rememberedValue = TsUtil.resolveDefaults(textStyle, layoutDirection);
                    composerImpl.updateRememberedValue(rememberedValue);
                }
                TextStyle textStyle2 = (TextStyle) rememberedValue;
                boolean changed2 = composerImpl.changed(resolver) | composerImpl.changed(textStyle2);
                Object rememberedValue2 = composerImpl.rememberedValue();
                if (changed2 || rememberedValue2 == neverEqualPolicy) {
                    SpanStyle spanStyle = textStyle2.spanStyle;
                    FontFamily fontFamily = spanStyle.fontFamily;
                    FontWeight fontWeight = spanStyle.fontWeight;
                    if (fontWeight == null) {
                        fontWeight = FontWeight.Normal;
                    }
                    FontStyle fontStyle = spanStyle.fontStyle;
                    int i3 = fontStyle != null ? fontStyle.value : 0;
                    FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                    rememberedValue2 = ((FontFamilyResolverImpl) resolver).m537resolveDPcqOEQ(fontFamily, fontWeight, i3, fontSynthesis != null ? fontSynthesis.value : 1);
                    composerImpl.updateRememberedValue(rememberedValue2);
                }
                State state = (State) rememberedValue2;
                Object rememberedValue3 = composerImpl.rememberedValue();
                Object obj5 = rememberedValue3;
                if (rememberedValue3 == neverEqualPolicy) {
                    Object value = state.getValue();
                    TextFieldSize textFieldSize = new TextFieldSize();
                    textFieldSize.layoutDirection = layoutDirection;
                    textFieldSize.density = density;
                    textFieldSize.fontFamilyResolver = resolver;
                    textFieldSize.resolvedStyle = textStyle;
                    textFieldSize.typeface = value;
                    computeSizeForDefaultText2 = TextFieldDelegateKt.computeSizeForDefaultText(textStyle, density, resolver, TextFieldDelegateKt.EmptyTextReplacement, 1);
                    textFieldSize.minSize = computeSizeForDefaultText2;
                    composerImpl.updateRememberedValue(textFieldSize);
                    obj5 = textFieldSize;
                }
                TextFieldSize textFieldSize2 = (TextFieldSize) obj5;
                Object value2 = state.getValue();
                if (layoutDirection != textFieldSize2.layoutDirection || !Intrinsics.areEqual(density, textFieldSize2.density) || !Intrinsics.areEqual(resolver, textFieldSize2.fontFamilyResolver) || !Intrinsics.areEqual(textStyle2, textFieldSize2.resolvedStyle) || !Intrinsics.areEqual(value2, textFieldSize2.typeface)) {
                    textFieldSize2.layoutDirection = layoutDirection;
                    textFieldSize2.density = density;
                    textFieldSize2.fontFamilyResolver = resolver;
                    textFieldSize2.resolvedStyle = textStyle2;
                    textFieldSize2.typeface = value2;
                    computeSizeForDefaultText = TextFieldDelegateKt.computeSizeForDefaultText(textStyle2, density, resolver, TextFieldDelegateKt.EmptyTextReplacement, 1);
                    textFieldSize2.minSize = computeSizeForDefaultText;
                }
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                boolean changedInstance = composerImpl.changedInstance(textFieldSize2);
                Object rememberedValue4 = composerImpl.rememberedValue();
                if (changedInstance || rememberedValue4 == neverEqualPolicy) {
                    rememberedValue4 = new TextFieldSizeKt$textFieldMinSize$1(4, textFieldSize2);
                    composerImpl.updateRememberedValue(rememberedValue4);
                }
                Modifier layout = LayoutIdKt.layout(companion, (Function3) rememberedValue4);
                composerImpl.end(false);
                return layout;
            case 1:
                Placeable mo415measureBRTryo0 = ((Measurable) obj2).mo415measureBRTryo0(((Constraints) obj3).value);
                return ((MeasureScope) obj).layout$1(mo415measureBRTryo0.width, mo415measureBRTryo0.height, emptyMap, new ScaffoldKt$Scaffold$1$1(mo415measureBRTryo0, r1, (ContentTransform) obj4));
            case 2:
                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                ((Number) obj3).intValue();
                composerImpl2.startReplaceGroup(114694318);
                PaddingValues paddingValues = (PaddingValues) obj4;
                boolean changed3 = composerImpl2.changed(paddingValues);
                Object rememberedValue5 = composerImpl2.rememberedValue();
                if (changed3 || rememberedValue5 == neverEqualPolicy) {
                    rememberedValue5 = new PaddingValuesConsumingModifier(paddingValues);
                    composerImpl2.updateRememberedValue(rememberedValue5);
                }
                PaddingValuesConsumingModifier paddingValuesConsumingModifier = (PaddingValuesConsumingModifier) rememberedValue5;
                composerImpl2.end(false);
                return paddingValuesConsumingModifier;
            case 3:
                ComposerImpl composerImpl3 = (ComposerImpl) obj2;
                ((Number) obj3).intValue();
                composerImpl3.startReplaceGroup(-1415685722);
                WindowInsets windowInsets = (WindowInsets) obj4;
                boolean changed4 = composerImpl3.changed(windowInsets);
                Object rememberedValue6 = composerImpl3.rememberedValue();
                if (changed4 || rememberedValue6 == neverEqualPolicy) {
                    rememberedValue6 = new InsetsPaddingModifier(windowInsets);
                    composerImpl3.updateRememberedValue(rememberedValue6);
                }
                InsetsPaddingModifier insetsPaddingModifier = (InsetsPaddingModifier) rememberedValue6;
                composerImpl3.end(false);
                return insetsPaddingModifier;
            case 4:
                long j = ((Constraints) obj3).value;
                long j2 = ((TextFieldSize) obj4).minSize;
                Placeable mo415measureBRTryo02 = ((Measurable) obj2).mo415measureBRTryo0(Constraints.m558copyZbe2FdA$default(j, Collections.coerceIn((int) (j2 >> 32), Constraints.m567getMinWidthimpl(j), Constraints.m565getMaxWidthimpl(j)), 0, Collections.coerceIn((int) (j2 & 4294967295L), Constraints.m566getMinHeightimpl(j), Constraints.m564getMaxHeightimpl(j)), 0, 10));
                return ((MeasureScope) obj).layout$1(mo415measureBRTryo02.width, mo415measureBRTryo02.height, emptyMap, new PainterNode$measure$1(mo415measureBRTryo02, 9));
            case OffsetKt.Right /* 5 */:
                Modifier modifier = (Modifier) obj;
                ComposerImpl composerImpl4 = (ComposerImpl) obj2;
                ((Number) obj3).intValue();
                composerImpl4.startReplaceGroup(-1914520728);
                Density density2 = (Density) composerImpl4.consume(CompositionLocalsKt.LocalDensity);
                Object rememberedValue7 = composerImpl4.rememberedValue();
                if (rememberedValue7 == neverEqualPolicy) {
                    rememberedValue7 = AnchoredGroupPath.mutableStateOf(new IntSize(0L), NeverEqualPolicy.INSTANCE$3);
                    composerImpl4.updateRememberedValue(rememberedValue7);
                }
                MutableState mutableState = (MutableState) rememberedValue7;
                SelectionManager selectionManager = (SelectionManager) obj4;
                boolean changedInstance2 = composerImpl4.changedInstance(selectionManager);
                Object rememberedValue8 = composerImpl4.rememberedValue();
                if (changedInstance2 || rememberedValue8 == neverEqualPolicy) {
                    rememberedValue8 = new Recomposer$performRecompose$1$1(selectionManager, 7, mutableState);
                    composerImpl4.updateRememberedValue(rememberedValue8);
                }
                Function0 function0 = (Function0) rememberedValue8;
                boolean changed5 = composerImpl4.changed(density2);
                Object rememberedValue9 = composerImpl4.rememberedValue();
                if (changed5 || rememberedValue9 == neverEqualPolicy) {
                    rememberedValue9 = new SelectionManager_androidKt$selectionMagnifier$1$2$1(density2, mutableState, i2);
                    composerImpl4.updateRememberedValue(rememberedValue9);
                }
                AnimationVector2D animationVector2D = SelectionMagnifierKt.UnspecifiedAnimationVector2D;
                Modifier composed = Actual_jvmKt.composed(modifier, new IndicationKt$indication$2(function0, i, (Function1) rememberedValue9));
                composerImpl4.end(false);
                return composed;
            default:
                Modifier modifier2 = (Modifier) obj;
                ComposerImpl composerImpl5 = (ComposerImpl) obj2;
                ((Number) obj3).intValue();
                composerImpl5.startReplaceGroup(1980580247);
                Density density3 = (Density) composerImpl5.consume(CompositionLocalsKt.LocalDensity);
                Object rememberedValue10 = composerImpl5.rememberedValue();
                if (rememberedValue10 == neverEqualPolicy) {
                    rememberedValue10 = AnchoredGroupPath.mutableStateOf(new IntSize(0L), NeverEqualPolicy.INSTANCE$3);
                    composerImpl5.updateRememberedValue(rememberedValue10);
                }
                MutableState mutableState2 = (MutableState) rememberedValue10;
                TextFieldSelectionManager textFieldSelectionManager = (TextFieldSelectionManager) obj4;
                boolean changedInstance3 = composerImpl5.changedInstance(textFieldSelectionManager);
                Object rememberedValue11 = composerImpl5.rememberedValue();
                if (changedInstance3 || rememberedValue11 == neverEqualPolicy) {
                    rememberedValue11 = new Recomposer$performRecompose$1$1(textFieldSelectionManager, 8, mutableState2);
                    composerImpl5.updateRememberedValue(rememberedValue11);
                }
                Function0 function02 = (Function0) rememberedValue11;
                boolean changed6 = composerImpl5.changed(density3);
                Object rememberedValue12 = composerImpl5.rememberedValue();
                if (changed6 || rememberedValue12 == neverEqualPolicy) {
                    rememberedValue12 = new SelectionManager_androidKt$selectionMagnifier$1$2$1(density3, mutableState2, 3);
                    composerImpl5.updateRememberedValue(rememberedValue12);
                }
                AnimationVector2D animationVector2D2 = SelectionMagnifierKt.UnspecifiedAnimationVector2D;
                Modifier composed2 = Actual_jvmKt.composed(modifier2, new IndicationKt$indication$2(function02, i, (Function1) rememberedValue12));
                composerImpl5.end(false);
                return composed2;
        }
    }
}
