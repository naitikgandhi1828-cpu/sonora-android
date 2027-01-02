package androidx.compose.foundation.text.modifiers;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.node.Snake;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.core.view.WindowCompat;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public final class TextStringSimpleElement extends ModifierNodeElement {
    public final ColorProducer color;
    public final FontFamily.Resolver fontFamilyResolver;
    public final int maxLines;
    public final int minLines;
    public final int overflow;
    public final boolean softWrap;
    public final TextStyle style;
    public final String text;

    public TextStringSimpleElement(String str, TextStyle textStyle, FontFamily.Resolver resolver, int i, boolean z, int i2, int i3, ColorProducer colorProducer) {
        this.text = str;
        this.style = textStyle;
        this.fontFamilyResolver = resolver;
        this.overflow = i;
        this.softWrap = z;
        this.maxLines = i2;
        this.minLines = i3;
        this.color = colorProducer;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        TextStringSimpleNode textStringSimpleNode = new TextStringSimpleNode();
        textStringSimpleNode.text = this.text;
        textStringSimpleNode.style = this.style;
        textStringSimpleNode.fontFamilyResolver = this.fontFamilyResolver;
        textStringSimpleNode.overflow = this.overflow;
        textStringSimpleNode.softWrap = this.softWrap;
        textStringSimpleNode.maxLines = this.maxLines;
        textStringSimpleNode.minLines = this.minLines;
        textStringSimpleNode.overrideColor = this.color;
        return textStringSimpleNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextStringSimpleElement)) {
            return false;
        }
        TextStringSimpleElement textStringSimpleElement = (TextStringSimpleElement) obj;
        return Intrinsics.areEqual(this.color, textStringSimpleElement.color) && Intrinsics.areEqual(this.text, textStringSimpleElement.text) && Intrinsics.areEqual(this.style, textStringSimpleElement.style) && Intrinsics.areEqual(this.fontFamilyResolver, textStringSimpleElement.fontFamilyResolver) && WindowCompat.m608equalsimpl0$1(this.overflow, textStringSimpleElement.overflow) && this.softWrap == textStringSimpleElement.softWrap && this.maxLines == textStringSimpleElement.maxLines && this.minLines == textStringSimpleElement.minLines;
    }

    public final int hashCode() {
        int m = (((Scale$$ExternalSyntheticOutline0.m(Transition$$ExternalSyntheticOutline0.m(this.overflow, (this.fontFamilyResolver.hashCode() + ((this.style.hashCode() + (this.text.hashCode() * 31)) * 31)) * 31, 31), 31, this.softWrap) + this.maxLines) * 31) + this.minLines) * 31;
        ColorProducer colorProducer = this.color;
        return m + (colorProducer != null ? colorProducer.hashCode() : 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if (r3.spanStyle.hasSameNonLayoutAttributes$ui_text_release(r0.spanStyle) != false) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0034  */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void update(Modifier.Node node) {
        boolean z;
        String str;
        String str2;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z3;
        boolean z4;
        FontFamily.Resolver resolver;
        FontFamily.Resolver resolver2;
        int i5;
        int i6;
        TextStringSimpleNode textStringSimpleNode = (TextStringSimpleNode) node;
        ColorProducer colorProducer = textStringSimpleNode.overrideColor;
        ColorProducer colorProducer2 = this.color;
        boolean areEqual = Intrinsics.areEqual(colorProducer2, colorProducer);
        textStringSimpleNode.overrideColor = colorProducer2;
        boolean z5 = true;
        TextStyle textStyle = this.style;
        if (areEqual) {
            TextStyle textStyle2 = textStringSimpleNode.style;
            if (textStyle == textStyle2) {
                textStyle.getClass();
            }
            z = false;
            str = textStringSimpleNode.text;
            str2 = this.text;
            if (Intrinsics.areEqual(str, str2)) {
                textStringSimpleNode.text = str2;
                textStringSimpleNode.textSubstitution = null;
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z6 = !textStringSimpleNode.style.hasSameLayoutAffectingAttributes(textStyle);
            textStringSimpleNode.style = textStyle;
            i = textStringSimpleNode.minLines;
            i2 = this.minLines;
            if (i != i2) {
                textStringSimpleNode.minLines = i2;
                z6 = true;
            }
            i3 = textStringSimpleNode.maxLines;
            i4 = this.maxLines;
            if (i3 != i4) {
                textStringSimpleNode.maxLines = i4;
                z6 = true;
            }
            z3 = textStringSimpleNode.softWrap;
            z4 = this.softWrap;
            if (z3 != z4) {
                textStringSimpleNode.softWrap = z4;
                z6 = true;
            }
            resolver = textStringSimpleNode.fontFamilyResolver;
            resolver2 = this.fontFamilyResolver;
            if (!Intrinsics.areEqual(resolver, resolver2)) {
                textStringSimpleNode.fontFamilyResolver = resolver2;
                z6 = true;
            }
            i5 = textStringSimpleNode.overflow;
            i6 = this.overflow;
            if (WindowCompat.m608equalsimpl0$1(i5, i6)) {
                textStringSimpleNode.overflow = i6;
            } else {
                z5 = z6;
            }
            if (!z2 || z5) {
                ParagraphLayoutCache layoutCache = textStringSimpleNode.getLayoutCache();
                String str3 = textStringSimpleNode.text;
                TextStyle textStyle3 = textStringSimpleNode.style;
                FontFamily.Resolver resolver3 = textStringSimpleNode.fontFamilyResolver;
                int i7 = textStringSimpleNode.overflow;
                boolean z7 = textStringSimpleNode.softWrap;
                int i8 = textStringSimpleNode.maxLines;
                int i9 = textStringSimpleNode.minLines;
                layoutCache.text = str3;
                layoutCache.style = textStyle3;
                layoutCache.fontFamilyResolver = resolver3;
                layoutCache.overflow = i7;
                layoutCache.softWrap = z7;
                layoutCache.maxLines = i8;
                layoutCache.minLines = i9;
                layoutCache.paragraph = null;
                layoutCache.paragraphIntrinsics = null;
                layoutCache.intrinsicsLayoutDirection = null;
                layoutCache.cachedIntrinsicHeightInputWidth = -1;
                layoutCache.cachedIntrinsicHeight = -1;
                layoutCache.prevConstraints = MathKt.createConstraints(0, 0, 0, 0);
                layoutCache.layoutSize = IntSizeKt.IntSize(0, 0);
                layoutCache.didOverflow = false;
            }
            if (textStringSimpleNode.isAttached) {
                return;
            }
            if (z2 || (z && textStringSimpleNode.semanticsTextLayoutResult != null)) {
                Snake.invalidateSemantics(textStringSimpleNode);
            }
            if (z2 || z5) {
                Snake.invalidateMeasurement(textStringSimpleNode);
                Snake.invalidateDraw(textStringSimpleNode);
            }
            if (z) {
                Snake.invalidateDraw(textStringSimpleNode);
                return;
            }
            return;
        }
        z = true;
        str = textStringSimpleNode.text;
        str2 = this.text;
        if (Intrinsics.areEqual(str, str2)) {
        }
        boolean z62 = !textStringSimpleNode.style.hasSameLayoutAffectingAttributes(textStyle);
        textStringSimpleNode.style = textStyle;
        i = textStringSimpleNode.minLines;
        i2 = this.minLines;
        if (i != i2) {
        }
        i3 = textStringSimpleNode.maxLines;
        i4 = this.maxLines;
        if (i3 != i4) {
        }
        z3 = textStringSimpleNode.softWrap;
        z4 = this.softWrap;
        if (z3 != z4) {
        }
        resolver = textStringSimpleNode.fontFamilyResolver;
        resolver2 = this.fontFamilyResolver;
        if (!Intrinsics.areEqual(resolver, resolver2)) {
        }
        i5 = textStringSimpleNode.overflow;
        i6 = this.overflow;
        if (WindowCompat.m608equalsimpl0$1(i5, i6)) {
        }
        if (!z2) {
        }
        ParagraphLayoutCache layoutCache2 = textStringSimpleNode.getLayoutCache();
        String str32 = textStringSimpleNode.text;
        TextStyle textStyle32 = textStringSimpleNode.style;
        FontFamily.Resolver resolver32 = textStringSimpleNode.fontFamilyResolver;
        int i72 = textStringSimpleNode.overflow;
        boolean z72 = textStringSimpleNode.softWrap;
        int i82 = textStringSimpleNode.maxLines;
        int i92 = textStringSimpleNode.minLines;
        layoutCache2.text = str32;
        layoutCache2.style = textStyle32;
        layoutCache2.fontFamilyResolver = resolver32;
        layoutCache2.overflow = i72;
        layoutCache2.softWrap = z72;
        layoutCache2.maxLines = i82;
        layoutCache2.minLines = i92;
        layoutCache2.paragraph = null;
        layoutCache2.paragraphIntrinsics = null;
        layoutCache2.intrinsicsLayoutDirection = null;
        layoutCache2.cachedIntrinsicHeightInputWidth = -1;
        layoutCache2.cachedIntrinsicHeight = -1;
        layoutCache2.prevConstraints = MathKt.createConstraints(0, 0, 0, 0);
        layoutCache2.layoutSize = IntSizeKt.IntSize(0, 0);
        layoutCache2.didOverflow = false;
        if (textStringSimpleNode.isAttached) {
        }
    }
}
