package androidx.compose.foundation.text.modifiers;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode;
import androidx.compose.foundation.text.selection.MultiWidgetSelectionDelegate;
import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.foundation.text.selection.SelectionManager;
import androidx.compose.foundation.text.selection.SelectionRegistrarImpl;
import androidx.compose.runtime.Pending$keyMap$2;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.draw.PainterNode$measure$1;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.layout.AlignmentLineKt;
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
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.AnnotatedStringKt;
import androidx.compose.ui.text.LinkAnnotation;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.WindowCompat;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import coil.ImageLoader$Builder;
import coil.size.Dimension;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.reflect.KProperty;

/* loaded from: classes.dex */
public final class TextAnnotatedStringNode extends Modifier.Node implements LayoutModifierNode, DrawModifierNode, SemanticsModifierNode {
    public MultiParagraphLayoutCache _layoutCache;
    public Map baselineCache;
    public FontFamily.Resolver fontFamilyResolver;
    public int maxLines;
    public int minLines;
    public Function1 onPlaceholderLayout;
    public Function1 onShowTranslation;
    public Function1 onTextLayout;
    public int overflow;
    public ColorProducer overrideColor;
    public List placeholders;
    public SelectionController selectionController;
    public TextAnnotatedStringNode$applySemantics$1 semanticsTextLayoutResult;
    public boolean softWrap;
    public TextStyle style;
    public AnnotatedString text;
    public TextSubstitutionValue textSubstitution;

    public final class TextSubstitutionValue {
        public boolean isShowingSubstitution = false;
        public MultiParagraphLayoutCache layoutCache = null;
        public final AnnotatedString original;
        public AnnotatedString substitution;

        public TextSubstitutionValue(AnnotatedString annotatedString, AnnotatedString annotatedString2) {
            this.original = annotatedString;
            this.substitution = annotatedString2;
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
            int m = Scale$$ExternalSyntheticOutline0.m((this.substitution.hashCode() + (this.original.hashCode() * 31)) * 31, 31, this.isShowingSubstitution);
            MultiParagraphLayoutCache multiParagraphLayoutCache = this.layoutCache;
            return m + (multiParagraphLayoutCache == null ? 0 : multiParagraphLayoutCache.hashCode());
        }

        public final String toString() {
            return "TextSubstitutionValue(original=" + ((Object) this.original) + ", substitution=" + ((Object) this.substitution) + ", isShowingSubstitution=" + this.isShowingSubstitution + ", layoutCache=" + this.layoutCache + ')';
        }
    }

    public TextAnnotatedStringNode(AnnotatedString annotatedString, TextStyle textStyle, FontFamily.Resolver resolver, Function1 function1, int i, boolean z, int i2, int i3, List list, Function1 function12, SelectionController selectionController, ColorProducer colorProducer, Function1 function13) {
        this.text = annotatedString;
        this.style = textStyle;
        this.fontFamilyResolver = resolver;
        this.onTextLayout = function1;
        this.overflow = i;
        this.softWrap = z;
        this.maxLines = i2;
        this.minLines = i3;
        this.placeholders = list;
        this.onPlaceholderLayout = function12;
        this.selectionController = selectionController;
        this.overrideColor = colorProducer;
        this.onShowTranslation = function13;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode$applySemantics$1] */
    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final void applySemantics(SemanticsConfiguration semanticsConfiguration) {
        TextAnnotatedStringNode$applySemantics$1 textAnnotatedStringNode$applySemantics$1 = this.semanticsTextLayoutResult;
        TextAnnotatedStringNode$applySemantics$1 textAnnotatedStringNode$applySemantics$12 = textAnnotatedStringNode$applySemantics$1;
        if (textAnnotatedStringNode$applySemantics$1 == null) {
            final int i = 0;
            ?? r1 = new Function1(this) { // from class: androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode$applySemantics$1
                public final /* synthetic */ TextAnnotatedStringNode this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                    this.this$0 = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    TextLayoutResult textLayoutResult;
                    switch (i) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            List list = (List) obj;
                            TextAnnotatedStringNode textAnnotatedStringNode = this.this$0;
                            TextLayoutResult textLayoutResult2 = textAnnotatedStringNode.getLayoutCache().layoutCache;
                            if (textLayoutResult2 != null) {
                                TextLayoutInput textLayoutInput = textLayoutResult2.layoutInput;
                                AnnotatedString annotatedString = textLayoutInput.text;
                                TextStyle textStyle = textAnnotatedStringNode.style;
                                ColorProducer colorProducer = textAnnotatedStringNode.overrideColor;
                                textLayoutResult = new TextLayoutResult(new TextLayoutInput(annotatedString, TextStyle.m531mergedA7vx0o$default(textStyle, colorProducer != null ? colorProducer.mo248invoke0d7_KjU() : Color.Unspecified, 0L, null, null, null, 0L, null, 0, 0L, 16777214), textLayoutInput.placeholders, textLayoutInput.maxLines, textLayoutInput.softWrap, textLayoutInput.overflow, textLayoutInput.density, textLayoutInput.layoutDirection, textLayoutInput.fontFamilyResolver, textLayoutInput.constraints), textLayoutResult2.multiParagraph, textLayoutResult2.size);
                                list.add(textLayoutResult);
                            } else {
                                textLayoutResult = null;
                            }
                            break;
                        case 1:
                            AnnotatedString annotatedString2 = (AnnotatedString) obj;
                            TextAnnotatedStringNode textAnnotatedStringNode2 = this.this$0;
                            TextAnnotatedStringNode.TextSubstitutionValue textSubstitutionValue = textAnnotatedStringNode2.textSubstitution;
                            if (textSubstitutionValue == null) {
                                TextAnnotatedStringNode.TextSubstitutionValue textSubstitutionValue2 = new TextAnnotatedStringNode.TextSubstitutionValue(textAnnotatedStringNode2.text, annotatedString2);
                                MultiParagraphLayoutCache multiParagraphLayoutCache = new MultiParagraphLayoutCache(annotatedString2, textAnnotatedStringNode2.style, textAnnotatedStringNode2.fontFamilyResolver, textAnnotatedStringNode2.overflow, textAnnotatedStringNode2.softWrap, textAnnotatedStringNode2.maxLines, textAnnotatedStringNode2.minLines, textAnnotatedStringNode2.placeholders);
                                multiParagraphLayoutCache.setDensity$foundation_release(textAnnotatedStringNode2.getLayoutCache().density);
                                textSubstitutionValue2.layoutCache = multiParagraphLayoutCache;
                                textAnnotatedStringNode2.textSubstitution = textSubstitutionValue2;
                            } else if (!Intrinsics.areEqual(annotatedString2, textSubstitutionValue.substitution)) {
                                textSubstitutionValue.substitution = annotatedString2;
                                MultiParagraphLayoutCache multiParagraphLayoutCache2 = textSubstitutionValue.layoutCache;
                                if (multiParagraphLayoutCache2 != null) {
                                    TextStyle textStyle2 = textAnnotatedStringNode2.style;
                                    FontFamily.Resolver resolver = textAnnotatedStringNode2.fontFamilyResolver;
                                    int i2 = textAnnotatedStringNode2.overflow;
                                    boolean z = textAnnotatedStringNode2.softWrap;
                                    int i3 = textAnnotatedStringNode2.maxLines;
                                    int i4 = textAnnotatedStringNode2.minLines;
                                    List list2 = textAnnotatedStringNode2.placeholders;
                                    multiParagraphLayoutCache2.text = annotatedString2;
                                    multiParagraphLayoutCache2.style = textStyle2;
                                    multiParagraphLayoutCache2.fontFamilyResolver = resolver;
                                    multiParagraphLayoutCache2.overflow = i2;
                                    multiParagraphLayoutCache2.softWrap = z;
                                    multiParagraphLayoutCache2.maxLines = i3;
                                    multiParagraphLayoutCache2.minLines = i4;
                                    multiParagraphLayoutCache2.placeholders = list2;
                                    multiParagraphLayoutCache2.paragraphIntrinsics = null;
                                    multiParagraphLayoutCache2.layoutCache = null;
                                    multiParagraphLayoutCache2.cachedIntrinsicHeight = -1;
                                    multiParagraphLayoutCache2.cachedIntrinsicHeightInputWidth = -1;
                                    Unit unit = Unit.INSTANCE;
                                }
                            }
                            Snake.invalidateSemantics(textAnnotatedStringNode2);
                            Snake.invalidateMeasurement(textAnnotatedStringNode2);
                            Snake.invalidateDraw(textAnnotatedStringNode2);
                            break;
                        default:
                            boolean booleanValue = ((Boolean) obj).booleanValue();
                            TextAnnotatedStringNode textAnnotatedStringNode3 = this.this$0;
                            TextAnnotatedStringNode.TextSubstitutionValue textSubstitutionValue3 = textAnnotatedStringNode3.textSubstitution;
                            if (textSubstitutionValue3 != null) {
                                Function1 function1 = textAnnotatedStringNode3.onShowTranslation;
                                if (function1 != null) {
                                    function1.invoke(textSubstitutionValue3);
                                }
                                TextAnnotatedStringNode.TextSubstitutionValue textSubstitutionValue4 = textAnnotatedStringNode3.textSubstitution;
                                if (textSubstitutionValue4 != null) {
                                    textSubstitutionValue4.isShowingSubstitution = booleanValue;
                                }
                                Snake.invalidateSemantics(textAnnotatedStringNode3);
                                Snake.invalidateMeasurement(textAnnotatedStringNode3);
                                Snake.invalidateDraw(textAnnotatedStringNode3);
                                break;
                            } else {
                                break;
                            }
                    }
                    return Boolean.TRUE;
                }
            };
            this.semanticsTextLayoutResult = r1;
            textAnnotatedStringNode$applySemantics$12 = r1;
        }
        AnnotatedString annotatedString = this.text;
        KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
        semanticsConfiguration.set(SemanticsProperties.Text, Dimension.listOf(annotatedString));
        TextSubstitutionValue textSubstitutionValue = this.textSubstitution;
        if (textSubstitutionValue != null) {
            AnnotatedString annotatedString2 = textSubstitutionValue.substitution;
            SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.TextSubstitution;
            KProperty[] kPropertyArr2 = SemanticsPropertiesKt.$$delegatedProperties;
            KProperty kProperty = kPropertyArr2[14];
            semanticsPropertyKey.setValue(semanticsConfiguration, annotatedString2);
            boolean z = textSubstitutionValue.isShowingSubstitution;
            SemanticsPropertyKey semanticsPropertyKey2 = SemanticsProperties.IsShowingTextSubstitution;
            KProperty kProperty2 = kPropertyArr2[15];
            semanticsPropertyKey2.setValue(semanticsConfiguration, Boolean.valueOf(z));
        }
        final int i2 = 1;
        semanticsConfiguration.set(SemanticsActions.SetTextSubstitution, new AccessibilityAction(null, new Function1(this) { // from class: androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode$applySemantics$1
            public final /* synthetic */ TextAnnotatedStringNode this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextLayoutResult textLayoutResult;
                switch (i2) {
                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                        List list = (List) obj;
                        TextAnnotatedStringNode textAnnotatedStringNode = this.this$0;
                        TextLayoutResult textLayoutResult2 = textAnnotatedStringNode.getLayoutCache().layoutCache;
                        if (textLayoutResult2 != null) {
                            TextLayoutInput textLayoutInput = textLayoutResult2.layoutInput;
                            AnnotatedString annotatedString3 = textLayoutInput.text;
                            TextStyle textStyle = textAnnotatedStringNode.style;
                            ColorProducer colorProducer = textAnnotatedStringNode.overrideColor;
                            textLayoutResult = new TextLayoutResult(new TextLayoutInput(annotatedString3, TextStyle.m531mergedA7vx0o$default(textStyle, colorProducer != null ? colorProducer.mo248invoke0d7_KjU() : Color.Unspecified, 0L, null, null, null, 0L, null, 0, 0L, 16777214), textLayoutInput.placeholders, textLayoutInput.maxLines, textLayoutInput.softWrap, textLayoutInput.overflow, textLayoutInput.density, textLayoutInput.layoutDirection, textLayoutInput.fontFamilyResolver, textLayoutInput.constraints), textLayoutResult2.multiParagraph, textLayoutResult2.size);
                            list.add(textLayoutResult);
                        } else {
                            textLayoutResult = null;
                        }
                        break;
                    case 1:
                        AnnotatedString annotatedString22 = (AnnotatedString) obj;
                        TextAnnotatedStringNode textAnnotatedStringNode2 = this.this$0;
                        TextAnnotatedStringNode.TextSubstitutionValue textSubstitutionValue2 = textAnnotatedStringNode2.textSubstitution;
                        if (textSubstitutionValue2 == null) {
                            TextAnnotatedStringNode.TextSubstitutionValue textSubstitutionValue22 = new TextAnnotatedStringNode.TextSubstitutionValue(textAnnotatedStringNode2.text, annotatedString22);
                            MultiParagraphLayoutCache multiParagraphLayoutCache = new MultiParagraphLayoutCache(annotatedString22, textAnnotatedStringNode2.style, textAnnotatedStringNode2.fontFamilyResolver, textAnnotatedStringNode2.overflow, textAnnotatedStringNode2.softWrap, textAnnotatedStringNode2.maxLines, textAnnotatedStringNode2.minLines, textAnnotatedStringNode2.placeholders);
                            multiParagraphLayoutCache.setDensity$foundation_release(textAnnotatedStringNode2.getLayoutCache().density);
                            textSubstitutionValue22.layoutCache = multiParagraphLayoutCache;
                            textAnnotatedStringNode2.textSubstitution = textSubstitutionValue22;
                        } else if (!Intrinsics.areEqual(annotatedString22, textSubstitutionValue2.substitution)) {
                            textSubstitutionValue2.substitution = annotatedString22;
                            MultiParagraphLayoutCache multiParagraphLayoutCache2 = textSubstitutionValue2.layoutCache;
                            if (multiParagraphLayoutCache2 != null) {
                                TextStyle textStyle2 = textAnnotatedStringNode2.style;
                                FontFamily.Resolver resolver = textAnnotatedStringNode2.fontFamilyResolver;
                                int i22 = textAnnotatedStringNode2.overflow;
                                boolean z2 = textAnnotatedStringNode2.softWrap;
                                int i3 = textAnnotatedStringNode2.maxLines;
                                int i4 = textAnnotatedStringNode2.minLines;
                                List list2 = textAnnotatedStringNode2.placeholders;
                                multiParagraphLayoutCache2.text = annotatedString22;
                                multiParagraphLayoutCache2.style = textStyle2;
                                multiParagraphLayoutCache2.fontFamilyResolver = resolver;
                                multiParagraphLayoutCache2.overflow = i22;
                                multiParagraphLayoutCache2.softWrap = z2;
                                multiParagraphLayoutCache2.maxLines = i3;
                                multiParagraphLayoutCache2.minLines = i4;
                                multiParagraphLayoutCache2.placeholders = list2;
                                multiParagraphLayoutCache2.paragraphIntrinsics = null;
                                multiParagraphLayoutCache2.layoutCache = null;
                                multiParagraphLayoutCache2.cachedIntrinsicHeight = -1;
                                multiParagraphLayoutCache2.cachedIntrinsicHeightInputWidth = -1;
                                Unit unit = Unit.INSTANCE;
                            }
                        }
                        Snake.invalidateSemantics(textAnnotatedStringNode2);
                        Snake.invalidateMeasurement(textAnnotatedStringNode2);
                        Snake.invalidateDraw(textAnnotatedStringNode2);
                        break;
                    default:
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        TextAnnotatedStringNode textAnnotatedStringNode3 = this.this$0;
                        TextAnnotatedStringNode.TextSubstitutionValue textSubstitutionValue3 = textAnnotatedStringNode3.textSubstitution;
                        if (textSubstitutionValue3 != null) {
                            Function1 function1 = textAnnotatedStringNode3.onShowTranslation;
                            if (function1 != null) {
                                function1.invoke(textSubstitutionValue3);
                            }
                            TextAnnotatedStringNode.TextSubstitutionValue textSubstitutionValue4 = textAnnotatedStringNode3.textSubstitution;
                            if (textSubstitutionValue4 != null) {
                                textSubstitutionValue4.isShowingSubstitution = booleanValue;
                            }
                            Snake.invalidateSemantics(textAnnotatedStringNode3);
                            Snake.invalidateMeasurement(textAnnotatedStringNode3);
                            Snake.invalidateDraw(textAnnotatedStringNode3);
                            break;
                        } else {
                            break;
                        }
                }
                return Boolean.TRUE;
            }
        }));
        final int i3 = 2;
        semanticsConfiguration.set(SemanticsActions.ShowTextSubstitution, new AccessibilityAction(null, new Function1(this) { // from class: androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode$applySemantics$1
            public final /* synthetic */ TextAnnotatedStringNode this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                TextLayoutResult textLayoutResult;
                switch (i3) {
                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                        List list = (List) obj;
                        TextAnnotatedStringNode textAnnotatedStringNode = this.this$0;
                        TextLayoutResult textLayoutResult2 = textAnnotatedStringNode.getLayoutCache().layoutCache;
                        if (textLayoutResult2 != null) {
                            TextLayoutInput textLayoutInput = textLayoutResult2.layoutInput;
                            AnnotatedString annotatedString3 = textLayoutInput.text;
                            TextStyle textStyle = textAnnotatedStringNode.style;
                            ColorProducer colorProducer = textAnnotatedStringNode.overrideColor;
                            textLayoutResult = new TextLayoutResult(new TextLayoutInput(annotatedString3, TextStyle.m531mergedA7vx0o$default(textStyle, colorProducer != null ? colorProducer.mo248invoke0d7_KjU() : Color.Unspecified, 0L, null, null, null, 0L, null, 0, 0L, 16777214), textLayoutInput.placeholders, textLayoutInput.maxLines, textLayoutInput.softWrap, textLayoutInput.overflow, textLayoutInput.density, textLayoutInput.layoutDirection, textLayoutInput.fontFamilyResolver, textLayoutInput.constraints), textLayoutResult2.multiParagraph, textLayoutResult2.size);
                            list.add(textLayoutResult);
                        } else {
                            textLayoutResult = null;
                        }
                        break;
                    case 1:
                        AnnotatedString annotatedString22 = (AnnotatedString) obj;
                        TextAnnotatedStringNode textAnnotatedStringNode2 = this.this$0;
                        TextAnnotatedStringNode.TextSubstitutionValue textSubstitutionValue2 = textAnnotatedStringNode2.textSubstitution;
                        if (textSubstitutionValue2 == null) {
                            TextAnnotatedStringNode.TextSubstitutionValue textSubstitutionValue22 = new TextAnnotatedStringNode.TextSubstitutionValue(textAnnotatedStringNode2.text, annotatedString22);
                            MultiParagraphLayoutCache multiParagraphLayoutCache = new MultiParagraphLayoutCache(annotatedString22, textAnnotatedStringNode2.style, textAnnotatedStringNode2.fontFamilyResolver, textAnnotatedStringNode2.overflow, textAnnotatedStringNode2.softWrap, textAnnotatedStringNode2.maxLines, textAnnotatedStringNode2.minLines, textAnnotatedStringNode2.placeholders);
                            multiParagraphLayoutCache.setDensity$foundation_release(textAnnotatedStringNode2.getLayoutCache().density);
                            textSubstitutionValue22.layoutCache = multiParagraphLayoutCache;
                            textAnnotatedStringNode2.textSubstitution = textSubstitutionValue22;
                        } else if (!Intrinsics.areEqual(annotatedString22, textSubstitutionValue2.substitution)) {
                            textSubstitutionValue2.substitution = annotatedString22;
                            MultiParagraphLayoutCache multiParagraphLayoutCache2 = textSubstitutionValue2.layoutCache;
                            if (multiParagraphLayoutCache2 != null) {
                                TextStyle textStyle2 = textAnnotatedStringNode2.style;
                                FontFamily.Resolver resolver = textAnnotatedStringNode2.fontFamilyResolver;
                                int i22 = textAnnotatedStringNode2.overflow;
                                boolean z2 = textAnnotatedStringNode2.softWrap;
                                int i32 = textAnnotatedStringNode2.maxLines;
                                int i4 = textAnnotatedStringNode2.minLines;
                                List list2 = textAnnotatedStringNode2.placeholders;
                                multiParagraphLayoutCache2.text = annotatedString22;
                                multiParagraphLayoutCache2.style = textStyle2;
                                multiParagraphLayoutCache2.fontFamilyResolver = resolver;
                                multiParagraphLayoutCache2.overflow = i22;
                                multiParagraphLayoutCache2.softWrap = z2;
                                multiParagraphLayoutCache2.maxLines = i32;
                                multiParagraphLayoutCache2.minLines = i4;
                                multiParagraphLayoutCache2.placeholders = list2;
                                multiParagraphLayoutCache2.paragraphIntrinsics = null;
                                multiParagraphLayoutCache2.layoutCache = null;
                                multiParagraphLayoutCache2.cachedIntrinsicHeight = -1;
                                multiParagraphLayoutCache2.cachedIntrinsicHeightInputWidth = -1;
                                Unit unit = Unit.INSTANCE;
                            }
                        }
                        Snake.invalidateSemantics(textAnnotatedStringNode2);
                        Snake.invalidateMeasurement(textAnnotatedStringNode2);
                        Snake.invalidateDraw(textAnnotatedStringNode2);
                        break;
                    default:
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        TextAnnotatedStringNode textAnnotatedStringNode3 = this.this$0;
                        TextAnnotatedStringNode.TextSubstitutionValue textSubstitutionValue3 = textAnnotatedStringNode3.textSubstitution;
                        if (textSubstitutionValue3 != null) {
                            Function1 function1 = textAnnotatedStringNode3.onShowTranslation;
                            if (function1 != null) {
                                function1.invoke(textSubstitutionValue3);
                            }
                            TextAnnotatedStringNode.TextSubstitutionValue textSubstitutionValue4 = textAnnotatedStringNode3.textSubstitution;
                            if (textSubstitutionValue4 != null) {
                                textSubstitutionValue4.isShowingSubstitution = booleanValue;
                            }
                            Snake.invalidateSemantics(textAnnotatedStringNode3);
                            Snake.invalidateMeasurement(textAnnotatedStringNode3);
                            Snake.invalidateDraw(textAnnotatedStringNode3);
                            break;
                        } else {
                            break;
                        }
                }
                return Boolean.TRUE;
            }
        }));
        semanticsConfiguration.set(SemanticsActions.ClearTextSubstitution, new AccessibilityAction(null, new Pending$keyMap$2(14, this)));
        semanticsConfiguration.set(SemanticsActions.GetTextLayoutResult, new AccessibilityAction(null, textAnnotatedStringNode$applySemantics$12));
    }

    public final void doInvalidations(boolean z, boolean z2, boolean z3, boolean z4) {
        if (z2 || z3 || z4) {
            MultiParagraphLayoutCache layoutCache = getLayoutCache();
            AnnotatedString annotatedString = this.text;
            TextStyle textStyle = this.style;
            FontFamily.Resolver resolver = this.fontFamilyResolver;
            int i = this.overflow;
            boolean z5 = this.softWrap;
            int i2 = this.maxLines;
            int i3 = this.minLines;
            List list = this.placeholders;
            layoutCache.text = annotatedString;
            layoutCache.style = textStyle;
            layoutCache.fontFamilyResolver = resolver;
            layoutCache.overflow = i;
            layoutCache.softWrap = z5;
            layoutCache.maxLines = i2;
            layoutCache.minLines = i3;
            layoutCache.placeholders = list;
            layoutCache.paragraphIntrinsics = null;
            layoutCache.layoutCache = null;
            layoutCache.cachedIntrinsicHeight = -1;
            layoutCache.cachedIntrinsicHeightInputWidth = -1;
        }
        if (this.isAttached) {
            if (z2 || (z && this.semanticsTextLayoutResult != null)) {
                Snake.invalidateSemantics(this);
            }
            if (z2 || z3 || z4) {
                Snake.invalidateMeasurement(this);
                Snake.invalidateDraw(this);
            }
            if (z) {
                Snake.invalidateDraw(this);
            }
        }
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void draw(LayoutNodeDrawScope layoutNodeDrawScope) {
        Selection selection;
        long j;
        ImageLoader$Builder imageLoader$Builder;
        TextLayoutResult textLayoutResult;
        if (this.isAttached) {
            SelectionController selectionController = this.selectionController;
            CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
            if (selectionController != null && (selection = (Selection) ((SelectionRegistrarImpl) selectionController.selectionRegistrar).getSubselections().get(selectionController.selectableId)) != null) {
                Selection.AnchorInfo anchorInfo = selection.end;
                Selection.AnchorInfo anchorInfo2 = selection.start;
                boolean z = selection.handlesCrossed;
                int i = !z ? anchorInfo2.offset : anchorInfo.offset;
                int i2 = !z ? anchorInfo.offset : anchorInfo2.offset;
                if (i != i2) {
                    MultiWidgetSelectionDelegate multiWidgetSelectionDelegate = selectionController.selectable;
                    int lastVisibleOffset = (multiWidgetSelectionDelegate == null || (textLayoutResult = (TextLayoutResult) multiWidgetSelectionDelegate.layoutResultCallback.invoke()) == null) ? 0 : multiWidgetSelectionDelegate.getLastVisibleOffset(textLayoutResult);
                    if (i > lastVisibleOffset) {
                        i = lastVisibleOffset;
                    }
                    if (i2 > lastVisibleOffset) {
                        i2 = lastVisibleOffset;
                    }
                    TextLayoutResult textLayoutResult2 = selectionController.params.textLayoutResult;
                    AndroidPath pathForRange = textLayoutResult2 != null ? textLayoutResult2.getPathForRange(i, i2) : null;
                    if (pathForRange != null) {
                        TextLayoutResult textLayoutResult3 = selectionController.params.textLayoutResult;
                        if (textLayoutResult3 == null || WindowCompat.m608equalsimpl0$1(textLayoutResult3.layoutInput.overflow, 3) || !textLayoutResult3.getHasVisualOverflow()) {
                            DrawScope.m384drawPathLG529CI$default(layoutNodeDrawScope, pathForRange, selectionController.backgroundSelectionColor, 0.0f, null, 60);
                        } else {
                            float m294getWidthimpl = Size.m294getWidthimpl(canvasDrawScope.mo391getSizeNHjbRc());
                            float m292getHeightimpl = Size.m292getHeightimpl(canvasDrawScope.mo391getSizeNHjbRc());
                            ImageLoader$Builder imageLoader$Builder2 = canvasDrawScope.drawContext;
                            long m649getSizeNHjbRc = imageLoader$Builder2.m649getSizeNHjbRc();
                            imageLoader$Builder2.getCanvas().save();
                            try {
                                ((DrawResult) imageLoader$Builder2.applicationContext).m246clipRectN_I0leg(0.0f, 0.0f, m294getWidthimpl, m292getHeightimpl, 1);
                                long j2 = selectionController.backgroundSelectionColor;
                                imageLoader$Builder = imageLoader$Builder2;
                                try {
                                    DrawScope.m384drawPathLG529CI$default(layoutNodeDrawScope, pathForRange, j2, 0.0f, null, 60);
                                    Scale$$ExternalSyntheticOutline0.m(imageLoader$Builder, m649getSizeNHjbRc);
                                } catch (Throwable th) {
                                    th = th;
                                    j = m649getSizeNHjbRc;
                                    Scale$$ExternalSyntheticOutline0.m(imageLoader$Builder, j);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                j = m649getSizeNHjbRc;
                                imageLoader$Builder = imageLoader$Builder2;
                            }
                        }
                    }
                }
            }
            Canvas canvas = canvasDrawScope.drawContext.getCanvas();
            TextLayoutResult textLayoutResult4 = getLayoutCache(layoutNodeDrawScope).layoutCache;
            if (textLayoutResult4 == null) {
                throw new IllegalStateException("You must call layoutWithConstraints first");
            }
            boolean z2 = textLayoutResult4.getHasVisualOverflow() && !WindowCompat.m608equalsimpl0$1(this.overflow, 3);
            if (z2) {
                long j3 = textLayoutResult4.size;
                Rect m585Recttz77jQw = IntSizeKt.m585Recttz77jQw(0L, FragmentManager$FragmentIntentSenderContract.Size((int) (j3 >> 32), (int) (j3 & 4294967295L)));
                canvas.save();
                Canvas.m311clipRectmtrdDE$default(canvas, m585Recttz77jQw);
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
                MultiParagraph multiParagraph = textLayoutResult4.multiParagraph;
                if (brush != null) {
                    multiParagraph.m514painthn5TExg(canvas, brush, this.style.spanStyle.textForegroundStyle.getAlpha(), shadow2, textDecoration2, drawStyle2, 3);
                } else {
                    ColorProducer colorProducer = this.overrideColor;
                    long mo248invoke0d7_KjU = colorProducer != null ? colorProducer.mo248invoke0d7_KjU() : Color.Unspecified;
                    if (mo248invoke0d7_KjU == 16) {
                        mo248invoke0d7_KjU = this.style.m532getColor0d7_KjU() != 16 ? this.style.m532getColor0d7_KjU() : Color.Black;
                    }
                    multiParagraph.m513paintLG529CI(canvas, mo248invoke0d7_KjU, shadow2, textDecoration2, drawStyle2, 3);
                }
                if (z2) {
                    canvas.restore();
                }
                TextSubstitutionValue textSubstitutionValue = this.textSubstitution;
                if (textSubstitutionValue == null || !textSubstitutionValue.isShowingSubstitution) {
                    AnnotatedString annotatedString = this.text;
                    int length = annotatedString.text.length();
                    List list = annotatedString.annotations;
                    if (list != null) {
                        int size = list.size();
                        for (int i3 = 0; i3 < size; i3++) {
                            AnnotatedString.Range range = (AnnotatedString.Range) list.get(i3);
                            if ((range.item instanceof LinkAnnotation) && AnnotatedStringKt.intersect(0, length, range.start, range.end)) {
                                break;
                            }
                        }
                    }
                }
                List list2 = this.placeholders;
                if (list2 == null || list2.isEmpty()) {
                    return;
                }
                layoutNodeDrawScope.drawContent();
            } catch (Throwable th3) {
                if (z2) {
                    canvas.restore();
                }
                throw th3;
            }
        }
    }

    public final MultiParagraphLayoutCache getLayoutCache() {
        if (this._layoutCache == null) {
            this._layoutCache = new MultiParagraphLayoutCache(this.text, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines, this.placeholders);
        }
        MultiParagraphLayoutCache multiParagraphLayoutCache = this._layoutCache;
        Intrinsics.checkNotNull(multiParagraphLayoutCache);
        return multiParagraphLayoutCache;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int maxIntrinsicHeight(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        return getLayoutCache(lookaheadCapablePlaceable).intrinsicHeight(i, lookaheadCapablePlaceable.getLayoutDirection());
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int maxIntrinsicWidth(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        return BasicTextKt.ceilToIntPx(getLayoutCache(lookaheadCapablePlaceable).setLayoutDirection(lookaheadCapablePlaceable.getLayoutDirection()).getMaxIntrinsicWidth());
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0157  */
    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final MeasureResult mo14measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        boolean z;
        TextLayoutResult textLayoutResult;
        SelectionManager.AnonymousClass1 anonymousClass1;
        MultiParagraphLayoutCache layoutCache = getLayoutCache(measureScope);
        LayoutDirection layoutDirection = measureScope.getLayoutDirection();
        if (layoutCache.minLines > 1) {
            MinLinesConstrainer minLinesConstrainer = layoutCache.mMinLinesConstrainer;
            TextStyle textStyle = layoutCache.style;
            Density density = layoutCache.density;
            Intrinsics.checkNotNull(density);
            MinLinesConstrainer from = MathKt.from(minLinesConstrainer, layoutDirection, textStyle, density, layoutCache.fontFamilyResolver);
            layoutCache.mMinLinesConstrainer = from;
            j = from.m164coerceMinLinesOh53vG4$foundation_release(j, layoutCache.minLines);
        }
        TextLayoutResult textLayoutResult2 = layoutCache.layoutCache;
        if (textLayoutResult2 != null) {
            MultiParagraph multiParagraph = textLayoutResult2.multiParagraph;
            if (!multiParagraph.intrinsics.getHasStaleResolvedFonts()) {
                TextLayoutInput textLayoutInput = textLayoutResult2.layoutInput;
                if (layoutDirection == textLayoutInput.layoutDirection) {
                    long j2 = textLayoutInput.constraints;
                    if (Constraints.m559equalsimpl0(j, j2) || (Constraints.m565getMaxWidthimpl(j) == Constraints.m565getMaxWidthimpl(j2) && Constraints.m564getMaxHeightimpl(j) >= multiParagraph.height && !multiParagraph.didExceedMaxLines)) {
                        TextLayoutResult textLayoutResult3 = layoutCache.layoutCache;
                        Intrinsics.checkNotNull(textLayoutResult3);
                        if (Constraints.m559equalsimpl0(j, textLayoutResult3.layoutInput.constraints)) {
                            z = false;
                            textLayoutResult = layoutCache.layoutCache;
                            if (textLayoutResult == null) {
                                throw new IllegalStateException("You must call layoutWithConstraints first");
                            }
                            textLayoutResult.multiParagraph.intrinsics.getHasStaleResolvedFonts();
                            if (z) {
                                Snake.m483requireCoordinator64DMado(this, 2).invalidateLayer();
                                Function1 function1 = this.onTextLayout;
                                if (function1 != null) {
                                    function1.invoke(textLayoutResult);
                                }
                                SelectionController selectionController = this.selectionController;
                                if (selectionController != null) {
                                    TextLayoutResult textLayoutResult4 = selectionController.params.textLayoutResult;
                                    if (textLayoutResult4 != null && !Intrinsics.areEqual(textLayoutResult4.layoutInput.text, textLayoutResult.layoutInput.text) && (anonymousClass1 = ((SelectionRegistrarImpl) selectionController.selectionRegistrar).onSelectableChangeCallback) != null) {
                                        anonymousClass1.invoke(Long.valueOf(selectionController.selectableId));
                                    }
                                    selectionController.params = StaticTextSelectionParams.copy$default(selectionController.params, null, textLayoutResult, 1);
                                }
                                Map map = this.baselineCache;
                                if (map == null) {
                                    map = new LinkedHashMap(2);
                                }
                                map.put(AlignmentLineKt.FirstBaseline, Integer.valueOf(Math.round(textLayoutResult.firstBaseline)));
                                map.put(AlignmentLineKt.LastBaseline, Integer.valueOf(Math.round(textLayoutResult.lastBaseline)));
                                this.baselineCache = map;
                            }
                            Function1 function12 = this.onPlaceholderLayout;
                            if (function12 != null) {
                                function12.invoke(textLayoutResult.placeholderRects);
                            }
                            long j3 = textLayoutResult.size;
                            int i = (int) (j3 >> 32);
                            int i2 = (int) (j3 & 4294967295L);
                            int min = Math.min(i, 262142);
                            int min2 = i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i, 262142);
                            int access$maxAllowedForSize = MathKt.access$maxAllowedForSize(min2 == Integer.MAX_VALUE ? min : min2);
                            Placeable mo415measureBRTryo0 = measurable.mo415measureBRTryo0(MathKt.Constraints(min, min2, Math.min(access$maxAllowedForSize, i2), i2 != Integer.MAX_VALUE ? Math.min(access$maxAllowedForSize, i2) : Integer.MAX_VALUE));
                            Map map2 = this.baselineCache;
                            Intrinsics.checkNotNull(map2);
                            return measureScope.layout$1(i, i2, map2, new PainterNode$measure$1(mo415measureBRTryo0, 10));
                        }
                        TextLayoutResult textLayoutResult5 = layoutCache.layoutCache;
                        Intrinsics.checkNotNull(textLayoutResult5);
                        layoutCache.layoutCache = layoutCache.m166textLayoutResultVKLhPVY(layoutDirection, j, textLayoutResult5.multiParagraph);
                        z = true;
                        textLayoutResult = layoutCache.layoutCache;
                        if (textLayoutResult == null) {
                        }
                    }
                }
            }
        }
        layoutCache.layoutCache = layoutCache.m166textLayoutResultVKLhPVY(layoutDirection, j, layoutCache.m165layoutTextK40F9xA(j, layoutDirection));
        z = true;
        textLayoutResult = layoutCache.layoutCache;
        if (textLayoutResult == null) {
        }
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int minIntrinsicHeight(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        return getLayoutCache(lookaheadCapablePlaceable).intrinsicHeight(i, lookaheadCapablePlaceable.getLayoutDirection());
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int minIntrinsicWidth(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        return BasicTextKt.ceilToIntPx(getLayoutCache(lookaheadCapablePlaceable).setLayoutDirection(lookaheadCapablePlaceable.getLayoutDirection()).getMinIntrinsicWidth());
    }

    public final boolean updateCallbacks(Function1 function1, SelectionController selectionController, Function1 function12) {
        boolean z;
        if (this.onTextLayout != function1) {
            this.onTextLayout = function1;
            z = true;
        } else {
            z = false;
        }
        if (this.onPlaceholderLayout != null) {
            this.onPlaceholderLayout = null;
            z = true;
        }
        if (!Intrinsics.areEqual(this.selectionController, selectionController)) {
            this.selectionController = selectionController;
            z = true;
        }
        if (this.onShowTranslation == function12) {
            return z;
        }
        this.onShowTranslation = function12;
        return true;
    }

    /* renamed from: updateLayoutRelatedArgs-MPT68mk, reason: not valid java name */
    public final boolean m168updateLayoutRelatedArgsMPT68mk(TextStyle textStyle, int i, int i2, boolean z, FontFamily.Resolver resolver, int i3) {
        boolean z2 = !this.style.hasSameLayoutAffectingAttributes(textStyle);
        this.style = textStyle;
        if (!Intrinsics.areEqual(this.placeholders, (Object) null)) {
            this.placeholders = null;
            z2 = true;
        }
        if (this.minLines != i) {
            this.minLines = i;
            z2 = true;
        }
        if (this.maxLines != i2) {
            this.maxLines = i2;
            z2 = true;
        }
        if (this.softWrap != z) {
            this.softWrap = z;
            z2 = true;
        }
        if (!Intrinsics.areEqual(this.fontFamilyResolver, resolver)) {
            this.fontFamilyResolver = resolver;
            z2 = true;
        }
        if (WindowCompat.m608equalsimpl0$1(this.overflow, i3)) {
            return z2;
        }
        this.overflow = i3;
        return true;
    }

    public final boolean updateText$foundation_release(AnnotatedString annotatedString) {
        boolean areEqual = Intrinsics.areEqual(this.text.text, annotatedString.text);
        boolean equals = this.text.getSpanStyles().equals(annotatedString.getSpanStyles());
        AnnotatedString annotatedString2 = this.text;
        Object obj = EmptyList.INSTANCE;
        Collection collection = annotatedString2.paragraphStylesOrNull;
        if (collection == null) {
            collection = obj;
        }
        Collection collection2 = annotatedString.paragraphStylesOrNull;
        if (collection2 != null) {
            obj = collection2;
        }
        boolean z = (areEqual && equals && collection.equals(obj) && Intrinsics.areEqual(this.text.annotations, annotatedString.annotations)) ? false : true;
        if (z) {
            this.text = annotatedString;
        }
        if (!areEqual) {
            this.textSubstitution = null;
        }
        return z;
    }

    public final MultiParagraphLayoutCache getLayoutCache(Density density) {
        MultiParagraphLayoutCache multiParagraphLayoutCache;
        TextSubstitutionValue textSubstitutionValue = this.textSubstitution;
        if (textSubstitutionValue != null && textSubstitutionValue.isShowingSubstitution && (multiParagraphLayoutCache = textSubstitutionValue.layoutCache) != null) {
            multiParagraphLayoutCache.setDensity$foundation_release(density);
            return multiParagraphLayoutCache;
        }
        MultiParagraphLayoutCache layoutCache = getLayoutCache();
        layoutCache.setDensity$foundation_release(density);
        return layoutCache;
    }
}
