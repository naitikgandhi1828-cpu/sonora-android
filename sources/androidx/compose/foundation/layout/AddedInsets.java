package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AddedInsets implements WindowInsets {
    public final PaddingValuesInsets first;
    public final WindowInsets second;

    public AddedInsets(PaddingValuesInsets paddingValuesInsets, WindowInsets windowInsets) {
        this.first = paddingValuesInsets;
        this.second = windowInsets;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AddedInsets)) {
            return false;
        }
        AddedInsets addedInsets = (AddedInsets) obj;
        return addedInsets.first.equals(this.first) && Intrinsics.areEqual(addedInsets.second, this.second);
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int getBottom(Density density) {
        return this.second.getBottom(density) + this.first.getBottom(density);
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int getLeft(Density density, LayoutDirection layoutDirection) {
        return this.second.getLeft(density, layoutDirection) + this.first.getLeft(density, layoutDirection);
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int getRight(Density density, LayoutDirection layoutDirection) {
        return this.second.getRight(density, layoutDirection) + this.first.getRight(density, layoutDirection);
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int getTop(Density density) {
        return this.second.getTop(density) + this.first.getTop(density);
    }

    public final int hashCode() {
        return (this.second.hashCode() * 31) + this.first.paddingValues.hashCode();
    }

    public final String toString() {
        return "(" + this.first + " + " + this.second + ')';
    }
}
