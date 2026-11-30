package androidx.compose.material3;

import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;

/* loaded from: classes.dex */
public final class ModalBottomSheetProperties {
    public final boolean shouldDismissOnBackPress;

    public ModalBottomSheetProperties(boolean z) {
        this.shouldDismissOnBackPress = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ModalBottomSheetProperties)) {
            return false;
        }
        ((ModalBottomSheetProperties) obj).getClass();
        return true;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.shouldDismissOnBackPress) + (Transition$$ExternalSyntheticOutline0.ordinal(1) * 31);
    }
}
