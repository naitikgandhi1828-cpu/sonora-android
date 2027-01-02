package androidx.compose.foundation.lazy.grid;

import androidx.compose.material3.MenuKt$DropdownMenuContent$2;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public final class GridSlotCache {
    public long cachedConstraints = MathKt.Constraints$default(0, 0, 15);
    public float cachedDensity;
    public LazyGridSlots cachedSizes;
    public final MenuKt$DropdownMenuContent$2 calculation;

    public GridSlotCache(MenuKt$DropdownMenuContent$2 menuKt$DropdownMenuContent$2) {
        this.calculation = menuKt$DropdownMenuContent$2;
    }
}
