package androidx.compose.foundation.text.modifiers;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.foundation.text.modifiers.TextStringSimpleNode;
import androidx.compose.runtime.Pending$keyMap$2;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.PainterNode$measure$1;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.HorizontalAlignmentLine;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.node.LookaheadCapablePlaceable;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.node.Snake;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.text.AndroidParagraph;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.ParagraphIntrinsics;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.android.TextLayout;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.WindowCompat;
import coil.size.Dimension;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.reflect.KProperty;
import okhttp3.Request;

/* loaded from: classes.dex */
public final class TextStringSimpleNode extends Modifier.Node implements LayoutModifierNode, DrawModifierNode, SemanticsModifierNode {
    public ParagraphLayoutCache _layoutCache;
    public Map baselineCache;
    public FontFamily.Resolver fontFamilyResolver;
    public int maxLines;
    public int minLines;
    public int overflow;
    public ColorProducer overrideColor;
    public TextStringSimpleNode$applySemantics$1 semanticsTextLayoutResult;
    public boolean softWrap;
    public TextStyle style;
    public String text;
    public TextSubstitutionValue textSubstitution;

    public final class TextSubstitutionValue {
        public boolean isShowingSubstitution = false;
        public ParagraphLayoutCache layoutCache = null;
        public final String original;
        public String substitution;

        public TextSubstitutionValue(String str, String str2) {
            this.original = str;
            this.substitution = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TextSubstitutionValue)) {
                return false;
            }
            TextSubstitutionValue textSubstitutionValue = (TextSubstitutionValue) obj;
            return Intrinsics.areEqual(this.original, textSubstitutionValue.original) && Intrinsics.areEqual(this.substitution, textSubstitutionValue.substitution) && this.isShowingSubstitution == textSubstitutionValue.isShowingSubstitution && Intrinsics.areEqual(this.layoutCache, textSubstitutionValue.layoutCache);
        }

        public final int hashCode() {
            int m = Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(this.original.hashCode() * 31, 31, this.substitution), 31, this.isShowingSubstitution);
            ParagraphLayoutCache paragraphLayoutCache = this.layoutCache;
            return m + (paragraphLayoutCache == null ? 0 : paragraphLayoutCache.hashCode());
        }

        public final String toString() {
            return "TextSubstitution(layoutCache=" + this.layoutCache + ", isShowingSubstitution=" + this.isShowingSubstitution + ')';
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [androidx.compose.foundation.text.modifiers.TextStringSimpleNode$applySemantics$1] */
    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final void applySemantics(SemanticsConfiguration semanticsConfiguration) {
        TextStringSimpleNode$applySemantics$1 textStringSimpleNode$applySemantics$1 = this.semanticsTextLayoutResult;
        TextStringSimpleNode$applySemantics$1 textStringSimpleNode$applySemantics$12 = textStringSimpleNode$applySemantics$1;
        if (textStringSimpleNode$applySemantics$1 == null) {
            final int i = 0;
            ?? r1 = new Function1(this) { // from class: androidx.compose.foundation.text.modifiers.TextStringSimpleNode$applySemantics$1
                public final /* synthetic */ TextStringSimpleNode this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                    this.this$0 = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:27:0x014b  */
                /* JADX WARN: Removed duplicated region for block: B:29:0x0151  */
                /* JADX WARN: Removed duplicated region for block: B:32:0x0153  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invoke(Object obj) {
                    Density density;
                    TextLayoutResult textLayoutResult;
                    switch (i) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            List list = (List) obj;
                            TextStringSimpleNode textStringSimpleNode = this.this$0;
                            ParagraphLayoutCache layoutCache = textStringSimpleNode.getLayoutCache();
                            TextStyle textStyle = textStringSimpleNode.style;
                            ColorProducer colorProducer = textStringSimpleNode.overrideColor;
                            TextStyle m531mergedA7vx0o$default = TextStyle.m531mergedA7vx0o$default(textStyle, colorProducer != null ? colorProducer.mo248invoke0d7_KjU() : Color.Unspecified, 0L, null, null, null, 0L, null, 0, 0L, 16777214);
                            LayoutDirection layoutDirection = layoutCache.intrinsicsLayoutDirection;
                            TextLayoutResult textLayoutResult2 = null;
                            if (layoutDirection != null && (density = layoutCache.density) != null) {
                                AnnotatedString annotatedString = new AnnotatedString(layoutCache.text, null, 6);
                                if (layoutCache.paragraph != null && layoutCache.paragraphIntrinsics != null) {
                                    long m558copyZbe2FdA$default = Constraints.m558copyZbe2FdA$default(layoutCache.prevConstraints, 0, 0, 0, 0, 10);
                                    EmptyList emptyList = EmptyList.INSTANCE;
                                    int i2 = layoutCache.maxLines;
                                    boolean z = layoutCache.softWrap;
                                    int i3 = layoutCache.overflow;
                                    FontFamily.Resolver resolver = layoutCache.fontFamilyResolver;
                                    textLayoutResult = new TextLayoutResult(new TextLayoutInput(annotatedString, m531mergedA7vx0o$default, emptyList, i2, z, i3, density, layoutDirection, resolver, m558copyZbe2FdA$default), new MultiParagraph(new Request.Builder(annotatedString, m531mergedA7vx0o$default, emptyList, density, resolver), m558copyZbe2FdA$default, layoutCache.maxLines, WindowCompat.m608equalsimpl0$1(layoutCache.overflow, 2)), layoutCache.layoutSize);
                                    if (textLayoutResult != null) {
                                        list.add(textLayoutResult);
                                        textLayoutResult2 = textLayoutResult;
                                    }
                                    break;
                                }
                            }
                            textLayoutResult = null;
                            if (textLayoutResult != null) {
                            }
                            break;
                        case 1:
                            String str = ((AnnotatedString) obj).text;
                            TextStringSimpleNode textStringSimpleNode2 = this.this$0;
                            TextStringSimpleNode.TextSubstitutionValue textSubstitutionValue = textStringSimpleNode2.textSubstitution;
                            if (textSubstitutionValue == null) {
                                TextStringSimpleNode.TextSubstitutionValue textSubstitutionValue2 = new TextStringSimpleNode.TextSubstitutionValue(textStringSimpleNode2.text, str);
                                ParagraphLayoutCache paragraphLayoutCache = new ParagraphLayoutCache(str, textStringSimpleNode2.style, textStringSimpleNode2.fontFamilyResolver, textStringSimpleNode2.overflow, textStringSimpleNode2.softWrap, textStringSimpleNode2.maxLines, textStringSimpleNode2.minLines);
                                paragraphLayoutCache.setDensity$foundation_release(textStringSimpleNode2.getLayoutCache().density);
                                textSubstitutionValue2.layoutCache = paragraphLayoutCache;
                                textStringSimpleNode2.textSubstitution = textSubstitutionValue2;
                            } else if (!Intrinsics.areEqual(str, textSubstitutionValue.substitution)) {
                                textSubstitutionValue.substitution = str;
                                ParagraphLayoutCache paragraphLayoutCache2 = textSubstitutionValue.layoutCache;
                                if (paragraphLayoutCache2 != null) {
                                    TextStyle textStyle2 = textStringSimpleNode2.style;
                                    FontFamily.Resolver resolver2 = textStringSimpleNode2.fontFamilyResolver;
                                    int i4 = textStringSimpleNode2.overflow;
                                    boolean z2 = textStringSimpleNode2.softWrap;
                                    int i5 = textStringSimpleNode2.maxLines;
                                    int i6 = textStringSimpleNode2.minLines;
                                    paragraphLayoutCache2.text = str;
                                    paragraphLayoutCache2.style = textStyle2;
                                    paragraphLayoutCache2.fontFamilyResolver = resolver2;
                                    paragraphLayoutCache2.overflow = i4;
                                    paragraphLayoutCache2.softWrap = z2;
                                    paragraphLayoutCache2.maxLines = i5;
                                    paragraphLayoutCache2.minLines = i6;
                                    paragraphLayoutCache2.paragraph = null;
                                    paragraphLayoutCache2.paragraphIntrinsics = null;
                                    paragraphLayoutCache2.intrinsicsLayoutDirection = null;
                                    paragraphLayoutCache2.cachedIntrinsicHeightInputWidth = -1;
                                    paragraphLayoutCache2.cachedIntrinsicHeight = -1;
                                    paragraphLayoutCache2.prevConstraints = MathKt.createConstraints(0, 0, 0, 0);
                                    paragraphLayoutCache2.layoutSize = IntSizeKt.IntSize(0, 0);
                                    paragraphLayoutCache2.didOverflow = false;
                                    Unit unit = Unit.INSTANCE;
                                }
                            }
                            Snake.invalidateSemantics(textStringSimpleNode2);
                            Snake.invalidateMeasurement(textStringSimpleNode2);
                            Snake.invalidateDraw(textStringSimpleNode2);
                            break;
                        default:
                            boolean booleanValue = ((Boolean) obj).booleanValue();
                            TextStringSimpleNode textStringSimpleNode3 = this.this$0;
                            TextStringSimpleNode.TextSubstitutionValue textSubstitutionValue3 = textStringSimpleNode3.textSubstitution;
                            if (textSubstitutionValue3 != null) {
                                textSubstitutionValue3.isShowingSubstitution = booleanValue;
                                Snake.invalidateSemantics(textStringSimpleNode3);
                                Snake.invalidateMeasurement(textStringSimpleNode3);
                                Snake.invalidateDraw(textStringSimpleNode3);
                                break;
                            } else {
                                break;
                            }
                    }
                    return Boolean.TRUE;
                }
            };
            this.semanticsTextLayoutResult = r1;
            textStringSimpleNode$applySemantics$12 = r1;
        }
        AnnotatedString annotatedString = new AnnotatedString(this.text, null, 6);
        KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
        semanticsConfiguration.set(SemanticsProperties.Text, Dimension.listOf(annotatedString));
        TextSubstitutionValue textSubstitutionValue = this.textSubstitution;
        if (textSubstitutionValue != null) {
            boolean z = textSubstitutionValue.isShowingSubstitution;
            SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.IsShowingTextSubstitution;
            KProperty[] kPropertyArr2 = SemanticsPropertiesKt.$$delegatedProperties;
            KProperty kProperty = kPropertyArr2[15];
            semanticsPropertyKey.setValue(semanticsConfiguration, Boolean.valueOf(z));
            AnnotatedString annotatedString2 = new AnnotatedString(textSubstitutionValue.substitution, null, 6);
            SemanticsPropertyKey semanticsPropertyKey2 = SemanticsProperties.TextSubstitution;
            KProperty kProperty2 = kPropertyArr2[14];
            semanticsPropertyKey2.setValue(semanticsConfiguration, annotatedString2);
        }
        final int i2 = 1;
        semanticsConfiguration.set(SemanticsActions.SetTextSubstitution, new AccessibilityAction(null, new Function1(this) { // from class: androidx.compose.foundation.text.modifiers.TextStringSimpleNode$applySemantics$1
            public final /* synthetic */ TextStringSimpleNode this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:27:0x014b  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x0151  */
            /* JADX WARN: Removed duplicated region for block: B:32:0x0153  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke(Object obj) {
                Density density;
                TextLayoutResult textLayoutResult;
                switch (i2) {
                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                        List list = (List) obj;
                        TextStringSimpleNode textStringSimpleNode = this.this$0;
                        ParagraphLayoutCache layoutCache = textStringSimpleNode.getLayoutCache();
                        TextStyle textStyle = textStringSimpleNode.style;
                        ColorProducer colorProducer = textStringSimpleNode.overrideColor;
                        TextStyle m531mergedA7vx0o$default = TextStyle.m531mergedA7vx0o$default(textStyle, colorProducer != null ? colorProducer.mo248invoke0d7_KjU() : Color.Unspecified, 0L, null, null, null, 0L, null, 0, 0L, 16777214);
                        LayoutDirection layoutDirection = layoutCache.intrinsicsLayoutDirection;
                        TextLayoutResult textLayoutResult2 = null;
                        if (layoutDirection != null && (density = layoutCache.density) != null) {
                            AnnotatedString annotatedString3 = new AnnotatedString(layoutCache.text, null, 6);
                            if (layoutCache.paragraph != null && layoutCache.paragraphIntrinsics != null) {
                                long m558copyZbe2FdA$default = Constraints.m558copyZbe2FdA$default(layoutCache.prevConstraints, 0, 0, 0, 0, 10);
                                EmptyList emptyList = EmptyList.INSTANCE;
                                int i22 = layoutCache.maxLines;
                                boolean z2 = layoutCache.softWrap;
                                int i3 = layoutCache.overflow;
                                FontFamily.Resolver resolver = layoutCache.fontFamilyResolver;
                                textLayoutResult = new TextLayoutResult(new TextLayoutInput(annotatedString3, m531mergedA7vx0o$default, emptyList, i22, z2, i3, density, layoutDirection, resolver, m558copyZbe2FdA$default), new MultiParagraph(new Request.Builder(annotatedString3, m531mergedA7vx0o$default, emptyList, density, resolver), m558copyZbe2FdA$default, layoutCache.maxLines, WindowCompat.m608equalsimpl0$1(layoutCache.overflow, 2)), layoutCache.layoutSize);
                                if (textLayoutResult != null) {
                                    list.add(textLayoutResult);
                                    textLayoutResult2 = textLayoutResult;
                                }
                                break;
                            }
                        }
                        textLayoutResult = null;
                        if (textLayoutResult != null) {
                        }
                        break;
                    case 1:
                        String str = ((AnnotatedString) obj).text;
                        TextStringSimpleNode textStringSimpleNode2 = this.this$0;
                        TextStringSimpleNode.TextSubstitutionValue textSubstitutionValue2 = textStringSimpleNode2.textSubstitution;
                        if (textSubstitutionValue2 == null) {
                            TextStringSimpleNode.TextSubstitutionValue textSubstitutionValue22 = new TextStringSimpleNode.TextSubstitutionValue(textStringSimpleNode2.text, str);
                            ParagraphLayoutCache paragraphLayoutCache = new ParagraphLayoutCache(str, textStringSimpleNode2.style, textStringSimpleNode2.fontFamilyResolver, textStringSimpleNode2.overflow, textStringSimpleNode2.softWrap, textStringSimpleNode2.maxLines, textStringSimpleNode2.minLines);
                            paragraphLayoutCache.setDensity$foundation_release(textStringSimpleNode2.getLayoutCache().density);
                            textSubstitutionValue22.layoutCache = paragraphLayoutCache;
                            textStringSimpleNode2.textSubstitution = textSubstitutionValue22;
                        } else if (!Intrinsics.areEqual(str, textSubstitutionValue2.substitution)) {
                            textSubstitutionValue2.substitution = str;
                            ParagraphLayoutCache paragraphLayoutCache2 = textSubstitutionValue2.layoutCache;
                            if (paragraphLayoutCache2 != null) {
                                TextStyle textStyle2 = textStringSimpleNode2.style;
                                FontFamily.Resolver resolver2 = textStringSimpleNode2.fontFamilyResolver;
                                int i4 = textStringSimpleNode2.overflow;
                                boolean z22 = textStringSimpleNode2.softWrap;
                                int i5 = textStringSimpleNode2.maxLines;
                                int i6 = textStringSimpleNode2.minLines;
                                paragraphLayoutCache2.text = str;
                                paragraphLayoutCache2.style = textStyle2;
                                paragraphLayoutCache2.fontFamilyResolver = resolver2;
                                paragraphLayoutCache2.overflow = i4;
                                paragraphLayoutCache2.softWrap = z22;
                                paragraphLayoutCache2.maxLines = i5;
                                paragraphLayoutCache2.minLines = i6;
                                paragraphLayoutCache2.paragraph = null;
                                paragraphLayoutCache2.paragraphIntrinsics = null;
                                paragraphLayoutCache2.intrinsicsLayoutDirection = null;
                                paragraphLayoutCache2.cachedIntrinsicHeightInputWidth = -1;
                                paragraphLayoutCache2.cachedIntrinsicHeight = -1;
                                paragraphLayoutCache2.prevConstraints = MathKt.createConstraints(0, 0, 0, 0);
                                paragraphLayoutCache2.layoutSize = IntSizeKt.IntSize(0, 0);
                                paragraphLayoutCache2.didOverflow = false;
                                Unit unit = Unit.INSTANCE;
                            }
                        }
                        Snake.invalidateSemantics(textStringSimpleNode2);
                        Snake.invalidateMeasurement(textStringSimpleNode2);
                        Snake.invalidateDraw(textStringSimpleNode2);
                        break;
                    default:
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        TextStringSimpleNode textStringSimpleNode3 = this.this$0;
                        TextStringSimpleNode.TextSubstitutionValue textSubstitutionValue3 = textStringSimpleNode3.textSubstitution;
                        if (textSubstitutionValue3 != null) {
                            textSubstitutionValue3.isShowingSubstitution = booleanValue;
                            Snake.invalidateSemantics(textStringSimpleNode3);
                            Snake.invalidateMeasurement(textStringSimpleNode3);
                            Snake.invalidateDraw(textStringSimpleNode3);
                            break;
                        } else {
                            break;
                        }
                }
                return Boolean.TRUE;
            }
        }));
        final int i3 = 2;
        semanticsConfiguration.set(SemanticsActions.ShowTextSubstitution, new AccessibilityAction(null, new Function1(this) { // from class: androidx.compose.foundation.text.modifiers.TextStringSimpleNode$applySemantics$1
            public final /* synthetic */ TextStringSimpleNode this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:27:0x014b  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x0151  */
            /* JADX WARN: Removed duplicated region for block: B:32:0x0153  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke(Object obj) {
                Density density;
                TextLayoutResult textLayoutResult;
                switch (i3) {
                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                        List list = (List) obj;
                        TextStringSimpleNode textStringSimpleNode = this.this$0;
                        ParagraphLayoutCache layoutCache = textStringSimpleNode.getLayoutCache();
                        TextStyle textStyle = textStringSimpleNode.style;
                        ColorProducer colorProducer = textStringSimpleNode.overrideColor;
                        TextStyle m531mergedA7vx0o$default = TextStyle.m531mergedA7vx0o$default(textStyle, colorProducer != null ? colorProducer.mo248invoke0d7_KjU() : Color.Unspecified, 0L, null, null, null, 0L, null, 0, 0L, 16777214);
                        LayoutDirection layoutDirection = layoutCache.intrinsicsLayoutDirection;
                        TextLayoutResult textLayoutResult2 = null;
                        if (layoutDirection != null && (density = layoutCache.density) != null) {
                            AnnotatedString annotatedString3 = new AnnotatedString(layoutCache.text, null, 6);
                            if (layoutCache.paragraph != null && layoutCache.paragraphIntrinsics != null) {
                                long m558copyZbe2FdA$default = Constraints.m558copyZbe2FdA$default(layoutCache.prevConstraints, 0, 0, 0, 0, 10);
                                EmptyList emptyList = EmptyList.INSTANCE;
                                int i22 = layoutCache.maxLines;
                                boolean z2 = layoutCache.softWrap;
                                int i32 = layoutCache.overflow;
                                FontFamily.Resolver resolver = layoutCache.fontFamilyResolver;
                                textLayoutResult = new TextLayoutResult(new TextLayoutInput(annotatedString3, m531mergedA7vx0o$default, emptyList, i22, z2, i32, density, layoutDirection, resolver, m558copyZbe2FdA$default), new MultiParagraph(new Request.Builder(annotatedString3, m531mergedA7vx0o$default, emptyList, density, resolver), m558copyZbe2FdA$default, layoutCache.maxLines, WindowCompat.m608equalsimpl0$1(layoutCache.overflow, 2)), layoutCache.layoutSize);
                                if (textLayoutResult != null) {
                                    list.add(textLayoutResult);
                                    textLayoutResult2 = textLayoutResult;
                                }
                                break;
                            }
                        }
                        textLayoutResult = null;
                        if (textLayoutResult != null) {
                        }
                        break;
                    case 1:
                        String str = ((AnnotatedString) obj).text;
                        TextStringSimpleNode textStringSimpleNode2 = this.this$0;
                        TextStringSimpleNode.TextSubstitutionValue textSubstitutionValue2 = textStringSimpleNode2.textSubstitution;
                        if (textSubstitutionValue2 == null) {
                            TextStringSimpleNode.TextSubstitutionValue textSubstitutionValue22 = new TextStringSimpleNode.TextSubstitutionValue(textStringSimpleNode2.text, str);
                            ParagraphLayoutCache paragraphLayoutCache = new ParagraphLayoutCache(str, textStringSimpleNode2.style, textStringSimpleNode2.fontFamilyResolver, textStringSimpleNode2.overflow, textStringSimpleNode2.softWrap, textStringSimpleNode2.maxLines, textStringSimpleNode2.minLines);
                            paragraphLayoutCache.setDensity$foundation_release(textStringSimpleNode2.getLayoutCache().density);
                            textSubstitutionValue22.layoutCache = paragraphLayoutCache;
                            textStringSimpleNode2.textSubstitution = textSubstitutionValue22;
                        } else if (!Intrinsics.areEqual(str, textSubstitutionValue2.substitution)) {
                            textSubstitutionValue2.substitution = str;
                            ParagraphLayoutCache paragraphLayoutCache2 = textSubstitutionValue2.layoutCache;
                            if (paragraphLayoutCache2 != null) {
                                TextStyle textStyle2 = textStringSimpleNode2.style;
                                FontFamily.Resolver resolver2 = textStringSimpleNode2.fontFamilyResolver;
                                int i4 = textStringSimpleNode2.overflow;
                                boolean z22 = textStringSimpleNode2.softWrap;
                                int i5 = textStringSimpleNode2.maxLines;
                                int i6 = textStringSimpleNode2.minLines;
                                paragraphLayoutCache2.text = str;
                                paragraphLayoutCache2.style = textStyle2;
                                paragraphLayoutCache2.fontFamilyResolver = resolver2;
                                paragraphLayoutCache2.overflow = i4;
                                paragraphLayoutCache2.softWrap = z22;
                                paragraphLayoutCache2.maxLines = i5;
                                paragraphLayoutCache2.minLines = i6;
                                paragraphLayoutCache2.paragraph = null;
                                paragraphLayoutCache2.paragraphIntrinsics = null;
                                paragraphLayoutCache2.intrinsicsLayoutDirection = null;
                                paragraphLayoutCache2.cachedIntrinsicHeightInputWidth = -1;
                                paragraphLayoutCache2.cachedIntrinsicHeight = -1;
                                paragraphLayoutCache2.prevConstraints = MathKt.createConstraints(0, 0, 0, 0);
                                paragraphLayoutCache2.layoutSize = IntSizeKt.IntSize(0, 0);
                                paragraphLayoutCache2.didOverflow = false;
                                Unit unit = Unit.INSTANCE;
                            }
                        }
                        Snake.invalidateSemantics(textStringSimpleNode2);
                        Snake.invalidateMeasurement(textStringSimpleNode2);
                        Snake.invalidateDraw(textStringSimpleNode2);
                        break;
                    default:
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        TextStringSimpleNode textStringSimpleNode3 = this.this$0;
                        TextStringSimpleNode.TextSubstitutionValue textSubstitutionValue3 = textStringSimpleNode3.textSubstitution;
                        if (textSubstitutionValue3 != null) {
                            textSubstitutionValue3.isShowingSubstitution = booleanValue;
                            Snake.invalidateSemantics(textStringSimpleNode3);
                            Snake.invalidateMeasurement(textStringSimpleNode3);
                            Snake.invalidateDraw(textStringSimpleNode3);
                            break;
                        } else {
                            break;
                        }
                }
                return Boolean.TRUE;
            }
        }));
        semanticsConfiguration.set(SemanticsActions.ClearTextSubstitution, new AccessibilityAction(null, new Pending$keyMap$2(15, this)));
        semanticsConfiguration.set(SemanticsActions.GetTextLayoutResult, new AccessibilityAction(null, textStringSimpleNode$applySemantics$12));
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void draw(LayoutNodeDrawScope layoutNodeDrawScope) {
        if (this.isAttached) {
            ParagraphLayoutCache layoutCache = getLayoutCache(layoutNodeDrawScope);
            AndroidParagraph androidParagraph = layoutCache.paragraph;
            if (androidParagraph == null) {
                throw new IllegalArgumentException(("no paragraph (layoutCache=" + this._layoutCache + ", textSubstitution=" + this.textSubstitution + ')').toString());
            }
            Canvas canvas = layoutNodeDrawScope.canvasDrawScope.drawContext.getCanvas();
            boolean z = layoutCache.didOverflow;
            if (z) {
                long j = layoutCache.layoutSize;
                canvas.save();
                canvas.mo298clipRectN_I0leg(0.0f, 0.0f, (int) (j >> 32), (int) (j & 4294967295L), 1);
            }
            try {
                SpanStyle spanStyle = this.style.spanStyle;
                TextDecoration textDecoration = spanStyle.textDecoration;
                if (textDecoration == null) {
                    textDecoration = TextDecoration.None;
                }
                TextDecoration textDecoration2 = textDecoration;
                Shadow shadow = spanStyle.shadow;
                if (shadow == null) {
                    shadow = Shadow.None;
                }
                Shadow shadow2 = shadow;
                DrawStyle drawStyle = spanStyle.drawStyle;
                if (drawStyle == null) {
                    drawStyle = Fill.INSTANCE;
                }
                DrawStyle drawStyle2 = drawStyle;
                Brush brush = spanStyle.textForegroundStyle.getBrush();
                if (brush != null) {
                    androidParagraph.m509painthn5TExg(canvas, brush, this.style.spanStyle.textForegroundStyle.getAlpha(), shadow2, textDecoration2, drawStyle2, 3);
                } else {
                    ColorProducer colorProducer = this.overrideColor;
                    long mo248invoke0d7_KjU = colorProducer != null ? colorProducer.mo248invoke0d7_KjU() : Color.Unspecified;
                    if (mo248invoke0d7_KjU == 16) {
                        mo248invoke0d7_KjU = this.style.m532getColor0d7_KjU() != 16 ? this.style.m532getColor0d7_KjU() : Color.Black;
                    }
                    androidParagraph.m508paintLG529CI(canvas, mo248invoke0d7_KjU, shadow2, textDecoration2, drawStyle2, 3);
                }
                if (z) {
                    canvas.restore();
                }
            } catch (Throwable th) {
                if (z) {
                    canvas.restore();
                }
                throw th;
            }
        }
    }

    public final ParagraphLayoutCache getLayoutCache() {
        if (this._layoutCache == null) {
            this._layoutCache = new ParagraphLayoutCache(this.text, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines);
        }
        ParagraphLayoutCache paragraphLayoutCache = this._layoutCache;
        Intrinsics.checkNotNull(paragraphLayoutCache);
        return paragraphLayoutCache;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int maxIntrinsicHeight(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        return getLayoutCache(lookaheadCapablePlaceable).intrinsicHeight(i, lookaheadCapablePlaceable.getLayoutDirection());
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int maxIntrinsicWidth(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        return BasicTextKt.ceilToIntPx(getLayoutCache(lookaheadCapablePlaceable).setLayoutDirection(lookaheadCapablePlaceable.getLayoutDirection()).getMaxIntrinsicWidth());
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public final MeasureResult mo14measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        long j2;
        boolean z;
        ParagraphIntrinsics paragraphIntrinsics;
        ParagraphLayoutCache layoutCache = getLayoutCache(measureScope);
        LayoutDirection layoutDirection = measureScope.getLayoutDirection();
        if (layoutCache.minLines > 1) {
            MinLinesConstrainer minLinesConstrainer = layoutCache.mMinLinesConstrainer;
            TextStyle textStyle = layoutCache.style;
            Density density = layoutCache.density;
            Intrinsics.checkNotNull(density);
            MinLinesConstrainer from = MathKt.from(minLinesConstrainer, layoutDirection, textStyle, density, layoutCache.fontFamilyResolver);
            layoutCache.mMinLinesConstrainer = from;
            j2 = from.m164coerceMinLinesOh53vG4$foundation_release(j, layoutCache.minLines);
        } else {
            j2 = j;
        }
        AndroidParagraph androidParagraph = layoutCache.paragraph;
        if (androidParagraph == null || (paragraphIntrinsics = layoutCache.paragraphIntrinsics) == null || paragraphIntrinsics.getHasStaleResolvedFonts() || layoutDirection != layoutCache.intrinsicsLayoutDirection || (!Constraints.m559equalsimpl0(j2, layoutCache.prevConstraints) && (Constraints.m565getMaxWidthimpl(j2) != Constraints.m565getMaxWidthimpl(layoutCache.prevConstraints) || Constraints.m564getMaxHeightimpl(j2) < androidParagraph.getHeight() || androidParagraph.layout.didExceedMaxLines))) {
            AndroidParagraph m167layoutTextK40F9xA = layoutCache.m167layoutTextK40F9xA(j2, layoutDirection);
            layoutCache.prevConstraints = j2;
            long m715constrain4WqzIAM = MathKt.m715constrain4WqzIAM(j2, IntSizeKt.IntSize(BasicTextKt.ceilToIntPx(m167layoutTextK40F9xA.getWidth()), BasicTextKt.ceilToIntPx(m167layoutTextK40F9xA.getHeight())));
            layoutCache.layoutSize = m715constrain4WqzIAM;
            layoutCache.didOverflow = !WindowCompat.m608equalsimpl0$1(layoutCache.overflow, 3) && (((float) ((int) (m715constrain4WqzIAM >> 32))) < m167layoutTextK40F9xA.getWidth() || ((float) ((int) (m715constrain4WqzIAM & 4294967295L))) < m167layoutTextK40F9xA.getHeight());
            layoutCache.paragraph = m167layoutTextK40F9xA;
            z = true;
        } else {
            if (!Constraints.m559equalsimpl0(j2, layoutCache.prevConstraints)) {
                AndroidParagraph androidParagraph2 = layoutCache.paragraph;
                Intrinsics.checkNotNull(androidParagraph2);
                long m715constrain4WqzIAM2 = MathKt.m715constrain4WqzIAM(j2, IntSizeKt.IntSize(BasicTextKt.ceilToIntPx(Math.min(androidParagraph2.paragraphIntrinsics.layoutIntrinsics.getMaxIntrinsicWidth(), androidParagraph2.getWidth())), BasicTextKt.ceilToIntPx(androidParagraph2.getHeight())));
                layoutCache.layoutSize = m715constrain4WqzIAM2;
                layoutCache.didOverflow = !WindowCompat.m608equalsimpl0$1(layoutCache.overflow, 3) && (((float) ((int) (m715constrain4WqzIAM2 >> 32))) < androidParagraph2.getWidth() || ((float) ((int) (m715constrain4WqzIAM2 & 4294967295L))) < androidParagraph2.getHeight());
                layoutCache.prevConstraints = j2;
            }
            z = false;
        }
        ParagraphIntrinsics paragraphIntrinsics2 = layoutCache.paragraphIntrinsics;
        if (paragraphIntrinsics2 != null) {
            paragraphIntrinsics2.getHasStaleResolvedFonts();
        }
        AndroidParagraph androidParagraph3 = layoutCache.paragraph;
        Intrinsics.checkNotNull(androidParagraph3);
        long j3 = layoutCache.layoutSize;
        if (z) {
            Snake.m483requireCoordinator64DMado(this, 2).invalidateLayer();
            Map map = this.baselineCache;
            if (map == null) {
                map = new LinkedHashMap(2);
            }
            HorizontalAlignmentLine horizontalAlignmentLine = AlignmentLineKt.FirstBaseline;
            TextLayout textLayout = androidParagraph3.layout;
            map.put(horizontalAlignmentLine, Integer.valueOf(Math.round(textLayout.getLineBaseline(0))));
            map.put(AlignmentLineKt.LastBaseline, Integer.valueOf(Math.round(textLayout.getLineBaseline(textLayout.lineCount - 1))));
            this.baselineCache = map;
        }
        int i = (int) (j3 >> 32);
        int i2 = (int) (j3 & 4294967295L);
        int min = Math.min(i, 262142);
        int min2 = i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i, 262142);
        int access$maxAllowedForSize = MathKt.access$maxAllowedForSize(min2 == Integer.MAX_VALUE ? min : min2);
        Placeable mo415measureBRTryo0 = measurable.mo415measureBRTryo0(MathKt.Constraints(min, min2, Math.min(access$maxAllowedForSize, i2), i2 != Integer.MAX_VALUE ? Math.min(access$maxAllowedForSize, i2) : Integer.MAX_VALUE));
        Map map2 = this.baselineCache;
        Intrinsics.checkNotNull(map2);
        return measureScope.layout$1(i, i2, map2, new PainterNode$measure$1(mo415measureBRTryo0, 11));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int minIntrinsicHeight(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        return getLayoutCache(lookaheadCapablePlaceable).intrinsicHeight(i, lookaheadCapablePlaceable.getLayoutDirection());
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int minIntrinsicWidth(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        return BasicTextKt.ceilToIntPx(getLayoutCache(lookaheadCapablePlaceable).setLayoutDirection(lookaheadCapablePlaceable.getLayoutDirection()).getMinIntrinsicWidth());
    }

    public final ParagraphLayoutCache getLayoutCache(Density density) {
        ParagraphLayoutCache paragraphLayoutCache;
        TextSubstitutionValue textSubstitutionValue = this.textSubstitution;
        if (textSubstitutionValue != null && textSubstitutionValue.isShowingSubstitution && (paragraphLayoutCache = textSubstitutionValue.layoutCache) != null) {
            paragraphLayoutCache.setDensity$foundation_release(density);
            return paragraphLayoutCache;
        }
        ParagraphLayoutCache layoutCache = getLayoutCache();
        layoutCache.setDensity$foundation_release(density);
        return layoutCache;
    }
}
