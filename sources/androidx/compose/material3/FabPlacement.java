package androidx.compose.material3;

import androidx.compose.foundation.text.BasicTextKt;

/* loaded from: classes.dex */
public final class FabPlacement {
    public final int height;
    public final int left;

    public /* synthetic */ FabPlacement(int i, int i2) {
        this.left = i;
        this.height = i2;
    }

    public int getEncoding() {
        int i = this.height;
        if (i == 2) {
            return 10;
        }
        if (i == 5) {
            return 11;
        }
        if (i == 29) {
            return 12;
        }
        if (i == 42) {
            return 16;
        }
        if (i != 22) {
            return i != 23 ? 0 : 15;
        }
        return 1073741824;
    }

    public int originalToTransformed(int i) {
        if (i >= 0 && i <= this.left) {
            BasicTextKt.validateOriginalToTransformed(i, this.height, i);
        }
        return i;
    }

    public int transformedToOriginal(int i) {
        if (i >= 0 && i <= this.height) {
            BasicTextKt.validateTransformedToOriginal(i, this.left, i);
        }
        return i;
    }
}
