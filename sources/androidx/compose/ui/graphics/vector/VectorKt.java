package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;

/* loaded from: classes.dex */
public abstract class VectorKt {
    public static final /* synthetic */ int $r8$clinit = 0;

    static {
        int i = Color.$r8$clinit;
    }

    public static final boolean tintableWithAlphaMask(BlendModeColorFilter blendModeColorFilter) {
        if (blendModeColorFilter instanceof BlendModeColorFilter) {
            if (ColorKt.m324equalsimpl0(blendModeColorFilter.blendMode, 5) || ColorKt.m324equalsimpl0(blendModeColorFilter.blendMode, 3)) {
                return true;
            }
        } else if (blendModeColorFilter == null) {
            return true;
        }
        return false;
    }
}
