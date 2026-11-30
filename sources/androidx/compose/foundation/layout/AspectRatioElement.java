package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class AspectRatioElement extends ModifierNodeElement {
    public final boolean matchHeightConstraintsFirst;

    public AspectRatioElement(boolean z) {
        this.matchHeightConstraintsFirst = z;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        AspectRatioNode aspectRatioNode = new AspectRatioNode();
        aspectRatioNode.aspectRatio = 1.0f;
        aspectRatioNode.matchHeightConstraintsFirst = this.matchHeightConstraintsFirst;
        return aspectRatioNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof AspectRatioElement ? (AspectRatioElement) obj : null) == null) {
            return false;
        }
        return this.matchHeightConstraintsFirst == ((AspectRatioElement) obj).matchHeightConstraintsFirst;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.matchHeightConstraintsFirst) + (Float.hashCode(1.0f) * 31);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        AspectRatioNode aspectRatioNode = (AspectRatioNode) node;
        aspectRatioNode.aspectRatio = 1.0f;
        aspectRatioNode.matchHeightConstraintsFirst = this.matchHeightConstraintsFirst;
    }
}
