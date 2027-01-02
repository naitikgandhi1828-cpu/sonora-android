package androidx.compose.ui.input.nestedscroll;

import androidx.compose.runtime.Pending$keyMap$2;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import coil.ImageLoader$Builder;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class NestedScrollElement extends ModifierNodeElement {
    public final NestedScrollConnection connection;
    public final ImageLoader$Builder dispatcher;

    public NestedScrollElement(NestedScrollConnection nestedScrollConnection, ImageLoader$Builder imageLoader$Builder) {
        this.connection = nestedScrollConnection;
        this.dispatcher = imageLoader$Builder;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        return new NestedScrollNode(this.connection, this.dispatcher);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof NestedScrollElement)) {
            return false;
        }
        NestedScrollElement nestedScrollElement = (NestedScrollElement) obj;
        return Intrinsics.areEqual(nestedScrollElement.connection, this.connection) && Intrinsics.areEqual(nestedScrollElement.dispatcher, this.dispatcher);
    }

    public final int hashCode() {
        int hashCode = this.connection.hashCode() * 31;
        ImageLoader$Builder imageLoader$Builder = this.dispatcher;
        return hashCode + (imageLoader$Builder != null ? imageLoader$Builder.hashCode() : 0);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        NestedScrollNode nestedScrollNode = (NestedScrollNode) node;
        nestedScrollNode.connection = this.connection;
        ImageLoader$Builder imageLoader$Builder = nestedScrollNode.resolvedDispatcher;
        if (((NestedScrollNode) imageLoader$Builder.applicationContext) == nestedScrollNode) {
            imageLoader$Builder.applicationContext = null;
        }
        ImageLoader$Builder imageLoader$Builder2 = this.dispatcher;
        if (imageLoader$Builder2 == null) {
            nestedScrollNode.resolvedDispatcher = new ImageLoader$Builder(6);
        } else if (!imageLoader$Builder2.equals(imageLoader$Builder)) {
            nestedScrollNode.resolvedDispatcher = imageLoader$Builder2;
        }
        if (nestedScrollNode.isAttached) {
            ImageLoader$Builder imageLoader$Builder3 = nestedScrollNode.resolvedDispatcher;
            imageLoader$Builder3.applicationContext = nestedScrollNode;
            imageLoader$Builder3.defaults = new Pending$keyMap$2(28, nestedScrollNode);
            imageLoader$Builder3.options = nestedScrollNode.getCoroutineScope();
        }
    }
}
