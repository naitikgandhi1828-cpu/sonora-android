package androidx.compose.ui.text.font;

import androidx.compose.runtime.State;

/* loaded from: classes.dex */
public final class TypefaceResult$Immutable implements State {
    public final boolean cacheable;
    public final Object value;

    public TypefaceResult$Immutable(Object obj, boolean z) {
        this.value = obj;
        this.cacheable = z;
    }

    @Override // androidx.compose.runtime.State
    public final Object getValue() {
        return this.value;
    }
}
