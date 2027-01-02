package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import coil.util.Collections;

/* loaded from: classes.dex */
public final class FlowRowScopeInstance implements RowScope {
    public static final FlowRowScopeInstance INSTANCE = new FlowRowScopeInstance();

    @Override // androidx.compose.foundation.layout.RowScope
    public final Modifier weight(Modifier modifier, float f, boolean z) {
        if (f > 0.0d) {
            return modifier.then(new LayoutWeightElement(Collections.coerceAtMost(f, Float.MAX_VALUE), z));
        }
        throw new IllegalArgumentException(("invalid weight " + f + "; must be greater than zero").toString());
    }
}
