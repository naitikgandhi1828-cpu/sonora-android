package androidx.compose.runtime;

import androidx.compose.foundation.gestures.ScrollableKt$CanDragCalculation$1;

/* loaded from: classes.dex */
public final class ComputedValueHolder implements ValueHolder {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ComputedValueHolder)) {
            return false;
        }
        Object obj2 = ScrollableKt$CanDragCalculation$1.INSTANCE$1;
        ((ComputedValueHolder) obj).getClass();
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return ScrollableKt$CanDragCalculation$1.INSTANCE$1.hashCode();
    }

    @Override // androidx.compose.runtime.ValueHolder
    public final Object readValue(PersistentCompositionLocalMap persistentCompositionLocalMap) {
        return ScrollableKt$CanDragCalculation$1.INSTANCE$1.invoke(persistentCompositionLocalMap);
    }

    public final String toString() {
        return "ComputedValueHolder(compute=" + ScrollableKt$CanDragCalculation$1.INSTANCE$1 + ')';
    }
}
