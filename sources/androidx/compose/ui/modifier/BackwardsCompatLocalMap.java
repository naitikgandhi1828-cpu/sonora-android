package androidx.compose.ui.modifier;

import androidx.compose.ui.unit.IntSizeKt;
import androidx.media3.extractor.ts.TsUtil;

/* loaded from: classes.dex */
public final class BackwardsCompatLocalMap extends IntSizeKt {
    public ModifierLocalProvider element;

    @Override // androidx.compose.ui.unit.IntSizeKt
    public final boolean contains$ui_release(ProvidableModifierLocal providableModifierLocal) {
        return providableModifierLocal == this.element.getKey();
    }

    @Override // androidx.compose.ui.unit.IntSizeKt
    public final Object get$ui_release(ProvidableModifierLocal providableModifierLocal) {
        if (providableModifierLocal == this.element.getKey()) {
            return this.element.getValue();
        }
        TsUtil.throwIllegalStateException("Check failed.");
        throw null;
    }
}
