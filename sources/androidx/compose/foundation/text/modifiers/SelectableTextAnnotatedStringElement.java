package androidx.compose.foundation.text.modifiers;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.node.Snake;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.core.view.WindowCompat;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SelectableTextAnnotatedStringElement extends ModifierNodeElement {
    public final ColorProducer color;
    public final FontFamily.Resolver fontFamilyResolver;
    public final int maxLines;
    public final int minLines;
    public final Function1 onTextLayout;
    public final int overflow;
    public final SelectionController selectionController;
    public final boolean softWrap;
    public final TextStyle style;
    public final AnnotatedString text;

    public SelectableTextAnnotatedStringElement(AnnotatedString annotatedString, TextStyle textStyle, FontFamily.Resolver resolver, Function1 function1, int i, boolean z, int i2, int i3, SelectionController selectionController, ColorProducer colorProducer) {
        this.text = annotatedString;
        this.style = textStyle;
        this.fontFamilyResolver = resolver;
        this.onTextLayout = function1;
        this.overflow = i;
        this.softWrap = z;
        this.maxLines = i2;
        this.minLines = i3;
        this.selectionController = selectionController;
        this.color = colorProducer;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        return new SelectableTextAnnotatedStringNode(this.text, this.style, this.fontFamilyResolver, this.onTextLayout, this.overflow, this.softWrap, this.maxLines, this.minLines, this.selectionController, this.color);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SelectableTextAnnotatedStringElement)) {
            return false;
        }
        SelectableTextAnnotatedStringElement selectableTextAnnotatedStringElement = (SelectableTextAnnotatedStringElement) obj;
        return Intrinsics.areEqual(this.color, selectableTextAnnotatedStringElement.color) && this.text.equals(selectableTextAnnotatedStringElement.text) && Intrinsics.areEqual(this.style, selectableTextAnnotatedStringElement.style) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.fontFamilyResolver, selectableTextAnnotatedStringElement.fontFamilyResolver) && this.onTextLayout == selectableTextAnnotatedStringElement.onTextLayout && WindowCompat.m608equalsimpl0$1(this.overflow, selectableTextAnnotatedStringElement.overflow) && this.softWrap == selectableTextAnnotatedStringElement.softWrap && this.maxLines == selectableTextAnnotatedStringElement.maxLines && this.minLines == selectableTextAnnotatedStringElement.minLines && this.selectionController.equals(selectableTextAnnotatedStringElement.selectionController);
    }

    public final int hashCode() {
        int hashCode = (this.fontFamilyResolver.hashCode() + ((this.style.hashCode() + (this.text.hashCode() * 31)) * 31)) * 31;
        Function1 function1 = this.onTextLayout;
        int hashCode2 = (this.selectionController.hashCode() + ((((Scale$$ExternalSyntheticOutline0.m(Transition$$ExternalSyntheticOutline0.m(this.overflow, (hashCode + (function1 != null ? function1.hashCode() : 0)) * 31, 31), 31, this.softWrap) + this.maxLines) * 31) + this.minLines) * 29791)) * 31;
        ColorProducer colorProducer = this.color;
        return hashCode2 + (colorProducer != null ? colorProducer.hashCode() : 0);
    }

    public final String toString() {
        return "SelectableTextAnnotatedStringElement(text=" + ((Object) this.text) + ", style=" + this.style + ", fontFamilyResolver=" + this.fontFamilyResolver + ", onTextLayout=" + this.onTextLayout + ", overflow=" + ((Object) WindowCompat.m609toStringimpl(this.overflow)) + ", softWrap=" + this.softWrap + ", maxLines=" + this.maxLines + ", minLines=" + this.minLines + ", placeholders=null, onPlaceholderLayout=null, selectionController=" + this.selectionController + ", color=" + this.color + ')';
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if (r4.spanStyle.hasSameNonLayoutAttributes$ui_text_release(r1.spanStyle) != false) goto L10;
     */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void update(Modifier.Node node) {
        boolean z;
        SelectableTextAnnotatedStringNode selectableTextAnnotatedStringNode = (SelectableTextAnnotatedStringNode) node;
        TextAnnotatedStringNode textAnnotatedStringNode = selectableTextAnnotatedStringNode.delegate;
        ColorProducer colorProducer = textAnnotatedStringNode.overrideColor;
        ColorProducer colorProducer2 = this.color;
        boolean areEqual = Intrinsics.areEqual(colorProducer2, colorProducer);
        textAnnotatedStringNode.overrideColor = colorProducer2;
        TextStyle textStyle = this.style;
        if (areEqual) {
            TextStyle textStyle2 = textAnnotatedStringNode.style;
            if (textStyle == textStyle2) {
                textStyle.getClass();
            }
            z = false;
            boolean updateText$foundation_release = textAnnotatedStringNode.updateText$foundation_release(this.text);
            boolean m168updateLayoutRelatedArgsMPT68mk = selectableTextAnnotatedStringNode.delegate.m168updateLayoutRelatedArgsMPT68mk(textStyle, this.minLines, this.maxLines, this.softWrap, this.fontFamilyResolver, this.overflow);
            SelectionController selectionController = this.selectionController;
            textAnnotatedStringNode.doInvalidations(z, updateText$foundation_release, m168updateLayoutRelatedArgsMPT68mk, textAnnotatedStringNode.updateCallbacks(this.onTextLayout, selectionController, selectableTextAnnotatedStringNode.onShowTranslation));
            selectableTextAnnotatedStringNode.selectionController = selectionController;
            Snake.invalidateMeasurement(selectableTextAnnotatedStringNode);
        }
        z = true;
        boolean updateText$foundation_release2 = textAnnotatedStringNode.updateText$foundation_release(this.text);
        boolean m168updateLayoutRelatedArgsMPT68mk2 = selectableTextAnnotatedStringNode.delegate.m168updateLayoutRelatedArgsMPT68mk(textStyle, this.minLines, this.maxLines, this.softWrap, this.fontFamilyResolver, this.overflow);
        SelectionController selectionController2 = this.selectionController;
        textAnnotatedStringNode.doInvalidations(z, updateText$foundation_release2, m168updateLayoutRelatedArgsMPT68mk2, textAnnotatedStringNode.updateCallbacks(this.onTextLayout, selectionController2, selectableTextAnnotatedStringNode.onShowTranslation));
        selectableTextAnnotatedStringNode.selectionController = selectionController2;
        Snake.invalidateMeasurement(selectableTextAnnotatedStringNode);
    }
}
