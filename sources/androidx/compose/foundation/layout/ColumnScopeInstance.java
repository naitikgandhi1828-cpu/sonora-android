package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import coil.util.Collections;

/* loaded from: classes.dex */
public final class ColumnScopeInstance {
    public static final ColumnScopeInstance INSTANCE = new ColumnScopeInstance();

    public final Modifier weight(Modifier modifier, boolean z) {
        if (1.0f > 0.0d) {
            return modifier.then(new LayoutWeightElement(Collections.coerceAtMost(1.0f, Float.MAX_VALUE), z));
        }
        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
    }
}
