package coil.memory;

import android.graphics.Bitmap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MemoryCache$Value {
    public final Bitmap bitmap;
    public final Map extras;

    public MemoryCache$Value(Bitmap bitmap, Map map) {
        this.bitmap = bitmap;
        this.extras = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MemoryCache$Value) {
            MemoryCache$Value memoryCache$Value = (MemoryCache$Value) obj;
            if (Intrinsics.areEqual(this.bitmap, memoryCache$Value.bitmap) && Intrinsics.areEqual(this.extras, memoryCache$Value.extras)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.extras.hashCode() + (this.bitmap.hashCode() * 31);
    }

    public final String toString() {
        return "Value(bitmap=" + this.bitmap + ", extras=" + this.extras + ')';
    }
}
