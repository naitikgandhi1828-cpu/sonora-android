package coil.size;

import coil.RealImageLoader$executeMain$1;

/* loaded from: classes.dex */
public final class RealSizeResolver implements SizeResolver {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RealSizeResolver) {
            ((RealSizeResolver) obj).getClass();
            Size size = Size.ORIGINAL;
            if (size.equals(size)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Size.ORIGINAL.hashCode();
    }

    @Override // coil.size.SizeResolver
    public final Object size(RealImageLoader$executeMain$1 realImageLoader$executeMain$1) {
        return Size.ORIGINAL;
    }
}
