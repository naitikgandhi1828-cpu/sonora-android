package coil.compose;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.node.Snake;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ContentPainterElement extends ModifierNodeElement {
    public final Alignment alignment;
    public final float alpha;
    public final BlendModeColorFilter colorFilter;
    public final ContentScale contentScale;
    public final AsyncImagePainter painter;

    public ContentPainterElement(AsyncImagePainter asyncImagePainter, Alignment alignment, ContentScale contentScale, float f, BlendModeColorFilter blendModeColorFilter) {
        this.painter = asyncImagePainter;
        this.alignment = alignment;
        this.contentScale = contentScale;
        this.alpha = f;
        this.colorFilter = blendModeColorFilter;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        ContentPainterNode contentPainterNode = new ContentPainterNode();
        contentPainterNode.painter = this.painter;
        contentPainterNode.alignment = this.alignment;
        contentPainterNode.contentScale = this.contentScale;
        contentPainterNode.alpha = this.alpha;
        contentPainterNode.colorFilter = this.colorFilter;
        return contentPainterNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ContentPainterElement)) {
            return false;
        }
        ContentPainterElement contentPainterElement = (ContentPainterElement) obj;
        return this.painter.equals(contentPainterElement.painter) && Intrinsics.areEqual(this.alignment, contentPainterElement.alignment) && Intrinsics.areEqual(this.contentScale, contentPainterElement.contentScale) && Float.compare(this.alpha, contentPainterElement.alpha) == 0 && Intrinsics.areEqual(this.colorFilter, contentPainterElement.colorFilter);
    }

    public final int hashCode() {
        int m = Scale$$ExternalSyntheticOutline0.m(this.alpha, (this.contentScale.hashCode() + ((this.alignment.hashCode() + (this.painter.hashCode() * 31)) * 31)) * 31, 31);
        BlendModeColorFilter blendModeColorFilter = this.colorFilter;
        return m + (blendModeColorFilter == null ? 0 : blendModeColorFilter.hashCode());
    }

    public final String toString() {
        return "ContentPainterElement(painter=" + this.painter + ", alignment=" + this.alignment + ", contentScale=" + this.contentScale + ", alpha=" + this.alpha + ", colorFilter=" + this.colorFilter + ')';
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        ContentPainterNode contentPainterNode = (ContentPainterNode) node;
        long mo394getIntrinsicSizeNHjbRc = contentPainterNode.painter.mo394getIntrinsicSizeNHjbRc();
        AsyncImagePainter asyncImagePainter = this.painter;
        boolean m291equalsimpl0 = Size.m291equalsimpl0(mo394getIntrinsicSizeNHjbRc, asyncImagePainter.mo394getIntrinsicSizeNHjbRc());
        contentPainterNode.painter = asyncImagePainter;
        contentPainterNode.alignment = this.alignment;
        contentPainterNode.contentScale = this.contentScale;
        contentPainterNode.alpha = this.alpha;
        contentPainterNode.colorFilter = this.colorFilter;
        if (!m291equalsimpl0) {
            Snake.invalidateMeasurement(contentPainterNode);
        }
        Snake.invalidateDraw(contentPainterNode);
    }
}
