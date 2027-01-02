package androidx.compose.ui.modifier;

import androidx.compose.ui.unit.IntSizeKt;

/* loaded from: classes.dex */
public final class EmptyMap extends IntSizeKt {
    public static final EmptyMap INSTANCE = new EmptyMap();

    @Override // androidx.compose.ui.unit.IntSizeKt
    public final boolean contains$ui_release(ProvidableModifierLocal providableModifierLocal) {
        return false;
    }

    @Override // androidx.compose.ui.unit.IntSizeKt
    public final Object get$ui_release(ProvidableModifierLocal providableModifierLocal) {
        throw new IllegalStateException("");
    }
}
