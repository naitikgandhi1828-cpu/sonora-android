package androidx.compose.material3.internal;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.material3.MenuKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAbsoluteAlignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpOffset;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1;
import androidx.compose.ui.window.PopupPositionProvider;
import androidx.media3.extractor.ts.TsUtil;
import coil.util.Collections;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DropdownMenuPositionProvider implements PopupPositionProvider {
    public final AnchorAlignmentOffsetPosition$Vertical bottomToAnchorTop;
    public final WindowAlignmentMarginPosition$Vertical bottomToWindowBottom;
    public final AnchorAlignmentOffsetPosition$Vertical centerToAnchorTop;
    public final long contentOffset;
    public final Density density;
    public final AnchorAlignmentOffsetPosition$Horizontal endToAnchorEnd;
    public final WindowAlignmentMarginPosition$Horizontal leftToWindowLeft;
    public final Function2 onPositionCalculated;
    public final WindowAlignmentMarginPosition$Horizontal rightToWindowRight;
    public final AnchorAlignmentOffsetPosition$Horizontal startToAnchorStart;
    public final AnchorAlignmentOffsetPosition$Vertical topToAnchorBottom;
    public final WindowAlignmentMarginPosition$Vertical topToWindowTop;
    public final int verticalMargin;

    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.compose.material3.internal.AnchorAlignmentOffsetPosition$Horizontal] */
    /* JADX WARN: Type inference failed for: r1v2, types: [androidx.compose.material3.internal.AnchorAlignmentOffsetPosition$Horizontal] */
    /* JADX WARN: Type inference failed for: r4v5, types: [androidx.compose.material3.internal.WindowAlignmentMarginPosition$Vertical] */
    /* JADX WARN: Type inference failed for: r4v6, types: [androidx.compose.material3.internal.WindowAlignmentMarginPosition$Vertical] */
    /* JADX WARN: Type inference failed for: r5v0, types: [androidx.compose.material3.internal.AnchorAlignmentOffsetPosition$Vertical] */
    /* JADX WARN: Type inference failed for: r5v1, types: [androidx.compose.material3.internal.AnchorAlignmentOffsetPosition$Vertical] */
    /* JADX WARN: Type inference failed for: r5v2, types: [androidx.compose.material3.internal.AnchorAlignmentOffsetPosition$Vertical] */
    /* JADX WARN: Type inference failed for: r7v5, types: [androidx.compose.material3.internal.WindowAlignmentMarginPosition$Horizontal] */
    /* JADX WARN: Type inference failed for: r7v6, types: [androidx.compose.material3.internal.WindowAlignmentMarginPosition$Horizontal] */
    public DropdownMenuPositionProvider(long j, Density density, AndroidDialog_androidKt$Dialog$dialog$1$1$1 androidDialog_androidKt$Dialog$dialog$1$1$1) {
        final int mo53roundToPx0680j_4 = density.mo53roundToPx0680j_4(MenuKt.MenuVerticalMargin);
        this.contentOffset = j;
        this.density = density;
        this.verticalMargin = mo53roundToPx0680j_4;
        this.onPositionCalculated = androidDialog_androidKt$Dialog$dialog$1$1$1;
        final int mo53roundToPx0680j_42 = density.mo53roundToPx0680j_4(Float.intBitsToFloat((int) (j >> 32)));
        final BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
        this.startToAnchorStart = new MenuPosition$Horizontal(horizontal, horizontal, mo53roundToPx0680j_42) { // from class: androidx.compose.material3.internal.AnchorAlignmentOffsetPosition$Horizontal
            public final BiasAlignment.Horizontal anchorAlignment;
            public final BiasAlignment.Horizontal menuAlignment;
            public final int offset;

            {
                this.menuAlignment = horizontal;
                this.anchorAlignment = horizontal;
                this.offset = mo53roundToPx0680j_42;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AnchorAlignmentOffsetPosition$Horizontal)) {
                    return false;
                }
                AnchorAlignmentOffsetPosition$Horizontal anchorAlignmentOffsetPosition$Horizontal = (AnchorAlignmentOffsetPosition$Horizontal) obj;
                return this.menuAlignment.equals(anchorAlignmentOffsetPosition$Horizontal.menuAlignment) && this.anchorAlignment.equals(anchorAlignmentOffsetPosition$Horizontal.anchorAlignment) && this.offset == anchorAlignmentOffsetPosition$Horizontal.offset;
            }

            public final int hashCode() {
                return Integer.hashCode(this.offset) + Scale$$ExternalSyntheticOutline0.m(this.anchorAlignment.bias, Float.hashCode(this.menuAlignment.bias) * 31, 31);
            }

            @Override // androidx.compose.material3.internal.MenuPosition$Horizontal
            /* renamed from: position-95KtPRI, reason: not valid java name */
            public final int mo229position95KtPRI(IntRect intRect, long j2, int i, LayoutDirection layoutDirection) {
                int i2 = intRect.right;
                int i3 = intRect.left;
                int align = this.anchorAlignment.align(0, i2 - i3, layoutDirection);
                int i4 = -this.menuAlignment.align(0, i, layoutDirection);
                LayoutDirection layoutDirection2 = LayoutDirection.Ltr;
                int i5 = this.offset;
                if (layoutDirection != layoutDirection2) {
                    i5 = -i5;
                }
                return i3 + align + i4 + i5;
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("Horizontal(menuAlignment=");
                sb.append(this.menuAlignment);
                sb.append(", anchorAlignment=");
                sb.append(this.anchorAlignment);
                sb.append(", offset=");
                return Scale$$ExternalSyntheticOutline0.m(sb, this.offset, ')');
            }
        };
        final BiasAlignment.Horizontal horizontal2 = Alignment.Companion.End;
        this.endToAnchorEnd = new MenuPosition$Horizontal(horizontal2, horizontal2, mo53roundToPx0680j_42) { // from class: androidx.compose.material3.internal.AnchorAlignmentOffsetPosition$Horizontal
            public final BiasAlignment.Horizontal anchorAlignment;
            public final BiasAlignment.Horizontal menuAlignment;
            public final int offset;

            {
                this.menuAlignment = horizontal2;
                this.anchorAlignment = horizontal2;
                this.offset = mo53roundToPx0680j_42;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AnchorAlignmentOffsetPosition$Horizontal)) {
                    return false;
                }
                AnchorAlignmentOffsetPosition$Horizontal anchorAlignmentOffsetPosition$Horizontal = (AnchorAlignmentOffsetPosition$Horizontal) obj;
                return this.menuAlignment.equals(anchorAlignmentOffsetPosition$Horizontal.menuAlignment) && this.anchorAlignment.equals(anchorAlignmentOffsetPosition$Horizontal.anchorAlignment) && this.offset == anchorAlignmentOffsetPosition$Horizontal.offset;
            }

            public final int hashCode() {
                return Integer.hashCode(this.offset) + Scale$$ExternalSyntheticOutline0.m(this.anchorAlignment.bias, Float.hashCode(this.menuAlignment.bias) * 31, 31);
            }

            @Override // androidx.compose.material3.internal.MenuPosition$Horizontal
            /* renamed from: position-95KtPRI, reason: not valid java name */
            public final int mo229position95KtPRI(IntRect intRect, long j2, int i, LayoutDirection layoutDirection) {
                int i2 = intRect.right;
                int i3 = intRect.left;
                int align = this.anchorAlignment.align(0, i2 - i3, layoutDirection);
                int i4 = -this.menuAlignment.align(0, i, layoutDirection);
                LayoutDirection layoutDirection2 = LayoutDirection.Ltr;
                int i5 = this.offset;
                if (layoutDirection != layoutDirection2) {
                    i5 = -i5;
                }
                return i3 + align + i4 + i5;
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("Horizontal(menuAlignment=");
                sb.append(this.menuAlignment);
                sb.append(", anchorAlignment=");
                sb.append(this.anchorAlignment);
                sb.append(", offset=");
                return Scale$$ExternalSyntheticOutline0.m(sb, this.offset, ')');
            }
        };
        final BiasAbsoluteAlignment.Horizontal horizontal3 = Actual_jvmKt.Left;
        this.leftToWindowLeft = new MenuPosition$Horizontal(horizontal3) { // from class: androidx.compose.material3.internal.WindowAlignmentMarginPosition$Horizontal
            public final BiasAbsoluteAlignment.Horizontal alignment;

            {
                this.alignment = horizontal3;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof WindowAlignmentMarginPosition$Horizontal) {
                    return this.alignment.equals(((WindowAlignmentMarginPosition$Horizontal) obj).alignment);
                }
                return false;
            }

            public final int hashCode() {
                return Integer.hashCode(0) + (Float.hashCode(this.alignment.bias) * 31);
            }

            @Override // androidx.compose.material3.internal.MenuPosition$Horizontal
            /* renamed from: position-95KtPRI */
            public final int mo229position95KtPRI(IntRect intRect, long j2, int i, LayoutDirection layoutDirection) {
                int i2 = (int) (j2 >> 32);
                if (i >= i2) {
                    return Math.round((1 + (layoutDirection != LayoutDirection.Ltr ? 0.0f * (-1) : 0.0f)) * ((i2 - i) / 2.0f));
                }
                return Collections.coerceIn(this.alignment.align(i, i2, layoutDirection), 0, i2 - i);
            }

            public final String toString() {
                return "Horizontal(alignment=" + this.alignment + ", margin=0)";
            }
        };
        final BiasAbsoluteAlignment.Horizontal horizontal4 = Actual_jvmKt.Right;
        this.rightToWindowRight = new MenuPosition$Horizontal(horizontal4) { // from class: androidx.compose.material3.internal.WindowAlignmentMarginPosition$Horizontal
            public final BiasAbsoluteAlignment.Horizontal alignment;

            {
                this.alignment = horizontal4;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof WindowAlignmentMarginPosition$Horizontal) {
                    return this.alignment.equals(((WindowAlignmentMarginPosition$Horizontal) obj).alignment);
                }
                return false;
            }

            public final int hashCode() {
                return Integer.hashCode(0) + (Float.hashCode(this.alignment.bias) * 31);
            }

            @Override // androidx.compose.material3.internal.MenuPosition$Horizontal
            /* renamed from: position-95KtPRI */
            public final int mo229position95KtPRI(IntRect intRect, long j2, int i, LayoutDirection layoutDirection) {
                int i2 = (int) (j2 >> 32);
                if (i >= i2) {
                    return Math.round((1 + (layoutDirection != LayoutDirection.Ltr ? 0.0f * (-1) : 0.0f)) * ((i2 - i) / 2.0f));
                }
                return Collections.coerceIn(this.alignment.align(i, i2, layoutDirection), 0, i2 - i);
            }

            public final String toString() {
                return "Horizontal(alignment=" + this.alignment + ", margin=0)";
            }
        };
        final int mo53roundToPx0680j_43 = density.mo53roundToPx0680j_4(Float.intBitsToFloat((int) (j & 4294967295L)));
        final BiasAlignment.Vertical vertical = Alignment.Companion.Top;
        final BiasAlignment.Vertical vertical2 = Alignment.Companion.Bottom;
        this.topToAnchorBottom = new MenuPosition$Vertical(vertical, vertical2, mo53roundToPx0680j_43) { // from class: androidx.compose.material3.internal.AnchorAlignmentOffsetPosition$Vertical
            public final BiasAlignment.Vertical anchorAlignment;
            public final BiasAlignment.Vertical menuAlignment;
            public final int offset;

            {
                this.menuAlignment = vertical;
                this.anchorAlignment = vertical2;
                this.offset = mo53roundToPx0680j_43;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AnchorAlignmentOffsetPosition$Vertical)) {
                    return false;
                }
                AnchorAlignmentOffsetPosition$Vertical anchorAlignmentOffsetPosition$Vertical = (AnchorAlignmentOffsetPosition$Vertical) obj;
                return this.menuAlignment.equals(anchorAlignmentOffsetPosition$Vertical.menuAlignment) && this.anchorAlignment.equals(anchorAlignmentOffsetPosition$Vertical.anchorAlignment) && this.offset == anchorAlignmentOffsetPosition$Vertical.offset;
            }

            public final int hashCode() {
                return Integer.hashCode(this.offset) + Scale$$ExternalSyntheticOutline0.m(this.anchorAlignment.bias, Float.hashCode(this.menuAlignment.bias) * 31, 31);
            }

            @Override // androidx.compose.material3.internal.MenuPosition$Vertical
            /* renamed from: position-JVtK1S4, reason: not valid java name */
            public final int mo230positionJVtK1S4(IntRect intRect, long j2, int i) {
                int align = this.anchorAlignment.align(0, intRect.getHeight());
                return intRect.top + align + (-this.menuAlignment.align(0, i)) + this.offset;
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("Vertical(menuAlignment=");
                sb.append(this.menuAlignment);
                sb.append(", anchorAlignment=");
                sb.append(this.anchorAlignment);
                sb.append(", offset=");
                return Scale$$ExternalSyntheticOutline0.m(sb, this.offset, ')');
            }
        };
        this.bottomToAnchorTop = new MenuPosition$Vertical(vertical2, vertical, mo53roundToPx0680j_43) { // from class: androidx.compose.material3.internal.AnchorAlignmentOffsetPosition$Vertical
            public final BiasAlignment.Vertical anchorAlignment;
            public final BiasAlignment.Vertical menuAlignment;
            public final int offset;

            {
                this.menuAlignment = vertical2;
                this.anchorAlignment = vertical;
                this.offset = mo53roundToPx0680j_43;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AnchorAlignmentOffsetPosition$Vertical)) {
                    return false;
                }
                AnchorAlignmentOffsetPosition$Vertical anchorAlignmentOffsetPosition$Vertical = (AnchorAlignmentOffsetPosition$Vertical) obj;
                return this.menuAlignment.equals(anchorAlignmentOffsetPosition$Vertical.menuAlignment) && this.anchorAlignment.equals(anchorAlignmentOffsetPosition$Vertical.anchorAlignment) && this.offset == anchorAlignmentOffsetPosition$Vertical.offset;
            }

            public final int hashCode() {
                return Integer.hashCode(this.offset) + Scale$$ExternalSyntheticOutline0.m(this.anchorAlignment.bias, Float.hashCode(this.menuAlignment.bias) * 31, 31);
            }

            @Override // androidx.compose.material3.internal.MenuPosition$Vertical
            /* renamed from: position-JVtK1S4, reason: not valid java name */
            public final int mo230positionJVtK1S4(IntRect intRect, long j2, int i) {
                int align = this.anchorAlignment.align(0, intRect.getHeight());
                return intRect.top + align + (-this.menuAlignment.align(0, i)) + this.offset;
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("Vertical(menuAlignment=");
                sb.append(this.menuAlignment);
                sb.append(", anchorAlignment=");
                sb.append(this.anchorAlignment);
                sb.append(", offset=");
                return Scale$$ExternalSyntheticOutline0.m(sb, this.offset, ')');
            }
        };
        final BiasAlignment.Vertical vertical3 = Alignment.Companion.CenterVertically;
        this.centerToAnchorTop = new MenuPosition$Vertical(vertical3, vertical, mo53roundToPx0680j_43) { // from class: androidx.compose.material3.internal.AnchorAlignmentOffsetPosition$Vertical
            public final BiasAlignment.Vertical anchorAlignment;
            public final BiasAlignment.Vertical menuAlignment;
            public final int offset;

            {
                this.menuAlignment = vertical3;
                this.anchorAlignment = vertical;
                this.offset = mo53roundToPx0680j_43;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AnchorAlignmentOffsetPosition$Vertical)) {
                    return false;
                }
                AnchorAlignmentOffsetPosition$Vertical anchorAlignmentOffsetPosition$Vertical = (AnchorAlignmentOffsetPosition$Vertical) obj;
                return this.menuAlignment.equals(anchorAlignmentOffsetPosition$Vertical.menuAlignment) && this.anchorAlignment.equals(anchorAlignmentOffsetPosition$Vertical.anchorAlignment) && this.offset == anchorAlignmentOffsetPosition$Vertical.offset;
            }

            public final int hashCode() {
                return Integer.hashCode(this.offset) + Scale$$ExternalSyntheticOutline0.m(this.anchorAlignment.bias, Float.hashCode(this.menuAlignment.bias) * 31, 31);
            }

            @Override // androidx.compose.material3.internal.MenuPosition$Vertical
            /* renamed from: position-JVtK1S4, reason: not valid java name */
            public final int mo230positionJVtK1S4(IntRect intRect, long j2, int i) {
                int align = this.anchorAlignment.align(0, intRect.getHeight());
                return intRect.top + align + (-this.menuAlignment.align(0, i)) + this.offset;
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("Vertical(menuAlignment=");
                sb.append(this.menuAlignment);
                sb.append(", anchorAlignment=");
                sb.append(this.anchorAlignment);
                sb.append(", offset=");
                return Scale$$ExternalSyntheticOutline0.m(sb, this.offset, ')');
            }
        };
        this.topToWindowTop = new MenuPosition$Vertical(vertical, mo53roundToPx0680j_4) { // from class: androidx.compose.material3.internal.WindowAlignmentMarginPosition$Vertical
            public final BiasAlignment.Vertical alignment;
            public final int margin;

            {
                this.alignment = vertical;
                this.margin = mo53roundToPx0680j_4;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof WindowAlignmentMarginPosition$Vertical)) {
                    return false;
                }
                WindowAlignmentMarginPosition$Vertical windowAlignmentMarginPosition$Vertical = (WindowAlignmentMarginPosition$Vertical) obj;
                return this.alignment.equals(windowAlignmentMarginPosition$Vertical.alignment) && this.margin == windowAlignmentMarginPosition$Vertical.margin;
            }

            public final int hashCode() {
                return Integer.hashCode(this.margin) + (Float.hashCode(this.alignment.bias) * 31);
            }

            @Override // androidx.compose.material3.internal.MenuPosition$Vertical
            /* renamed from: position-JVtK1S4 */
            public final int mo230positionJVtK1S4(IntRect intRect, long j2, int i) {
                int i2 = (int) (j2 & 4294967295L);
                int i3 = this.margin;
                if (i < i2 - (i3 * 2)) {
                    return Collections.coerceIn(this.alignment.align(i, i2), i3, (i2 - i3) - i);
                }
                return Math.round((1 + 0.0f) * ((i2 - i) / 2.0f));
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("Vertical(alignment=");
                sb.append(this.alignment);
                sb.append(", margin=");
                return Scale$$ExternalSyntheticOutline0.m(sb, this.margin, ')');
            }
        };
        this.bottomToWindowBottom = new MenuPosition$Vertical(vertical2, mo53roundToPx0680j_4) { // from class: androidx.compose.material3.internal.WindowAlignmentMarginPosition$Vertical
            public final BiasAlignment.Vertical alignment;
            public final int margin;

            {
                this.alignment = vertical2;
                this.margin = mo53roundToPx0680j_4;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof WindowAlignmentMarginPosition$Vertical)) {
                    return false;
                }
                WindowAlignmentMarginPosition$Vertical windowAlignmentMarginPosition$Vertical = (WindowAlignmentMarginPosition$Vertical) obj;
                return this.alignment.equals(windowAlignmentMarginPosition$Vertical.alignment) && this.margin == windowAlignmentMarginPosition$Vertical.margin;
            }

            public final int hashCode() {
                return Integer.hashCode(this.margin) + (Float.hashCode(this.alignment.bias) * 31);
            }

            @Override // androidx.compose.material3.internal.MenuPosition$Vertical
            /* renamed from: position-JVtK1S4 */
            public final int mo230positionJVtK1S4(IntRect intRect, long j2, int i) {
                int i2 = (int) (j2 & 4294967295L);
                int i3 = this.margin;
                if (i < i2 - (i3 * 2)) {
                    return Collections.coerceIn(this.alignment.align(i, i2), i3, (i2 - i3) - i);
                }
                return Math.round((1 + 0.0f) * ((i2 - i) / 2.0f));
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("Vertical(alignment=");
                sb.append(this.alignment);
                sb.append(", margin=");
                return Scale$$ExternalSyntheticOutline0.m(sb, this.margin, ')');
            }
        };
    }

    @Override // androidx.compose.ui.window.PopupPositionProvider
    /* renamed from: calculatePosition-llwVHH4 */
    public final long mo43calculatePositionllwVHH4(IntRect intRect, long j, LayoutDirection layoutDirection, long j2) {
        int i;
        int i2;
        int i3 = intRect.right;
        int i4 = intRect.left;
        int height = intRect.getHeight() / 2;
        int i5 = intRect.top;
        int i6 = (int) (j >> 32);
        List listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new MenuPosition$Horizontal[]{this.startToAnchorStart, this.endToAnchorEnd, ((int) (TsUtil.IntOffset(((i3 - i4) / 2) + i4, height + i5) >> 32)) < i6 / 2 ? this.leftToWindowLeft : this.rightToWindowRight});
        int size = listOf.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size) {
                i = 0;
                break;
            }
            int i8 = (int) (j2 >> 32);
            int i9 = size;
            int i10 = i7;
            List list = listOf;
            int i11 = i6;
            i = ((MenuPosition$Horizontal) listOf.get(i7)).mo229position95KtPRI(intRect, j, i8, layoutDirection);
            if (i10 == CollectionsKt__CollectionsKt.getLastIndex(list) || (i >= 0 && i8 + i <= i11)) {
                break;
            }
            i7 = i10 + 1;
            size = i9;
            i6 = i11;
            listOf = list;
        }
        int i12 = (int) (j & 4294967295L);
        int i13 = 0;
        List listOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new MenuPosition$Vertical[]{this.topToAnchorBottom, this.bottomToAnchorTop, this.centerToAnchorTop, ((int) (TsUtil.IntOffset(((intRect.right - i4) / 2) + i4, (intRect.getHeight() / 2) + i5) & 4294967295L)) < i12 / 2 ? this.topToWindowTop : this.bottomToWindowBottom});
        int size2 = listOf2.size();
        for (int i14 = 0; i14 < size2; i14++) {
            int i15 = (int) (j2 & 4294967295L);
            int mo230positionJVtK1S4 = ((MenuPosition$Vertical) listOf2.get(i14)).mo230positionJVtK1S4(intRect, j, i15);
            if (i14 == CollectionsKt__CollectionsKt.getLastIndex(listOf2) || (mo230positionJVtK1S4 >= (i2 = this.verticalMargin) && i15 + mo230positionJVtK1S4 <= i12 - i2)) {
                i13 = mo230positionJVtK1S4;
                break;
            }
        }
        long IntOffset = TsUtil.IntOffset(i, i13);
        int i16 = (int) (IntOffset >> 32);
        int i17 = (int) (IntOffset & 4294967295L);
        this.onPositionCalculated.invoke(intRect, new IntRect(i16, i17, ((int) (j2 >> 32)) + i16, ((int) (j2 & 4294967295L)) + i17));
        return IntOffset;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DropdownMenuPositionProvider)) {
            return false;
        }
        DropdownMenuPositionProvider dropdownMenuPositionProvider = (DropdownMenuPositionProvider) obj;
        return this.contentOffset == dropdownMenuPositionProvider.contentOffset && Intrinsics.areEqual(this.density, dropdownMenuPositionProvider.density) && this.verticalMargin == dropdownMenuPositionProvider.verticalMargin && Intrinsics.areEqual(this.onPositionCalculated, dropdownMenuPositionProvider.onPositionCalculated);
    }

    public final int hashCode() {
        return this.onPositionCalculated.hashCode() + Transition$$ExternalSyntheticOutline0.m(this.verticalMargin, (this.density.hashCode() + (Long.hashCode(this.contentOffset) * 31)) * 31, 31);
    }

    public final String toString() {
        return "DropdownMenuPositionProvider(contentOffset=" + ((Object) DpOffset.m574toStringimpl(this.contentOffset)) + ", density=" + this.density + ", verticalMargin=" + this.verticalMargin + ", onPositionCalculated=" + this.onPositionCalculated + ')';
    }
}
