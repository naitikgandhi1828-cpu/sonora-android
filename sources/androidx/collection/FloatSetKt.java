package androidx.collection;

import kotlin.collections.ArraysKt;

/* loaded from: classes.dex */
public abstract class FloatSetKt {
    public static final float[] EmptyFloatArray;

    static {
        long[] jArr = ScatterMapKt.EmptyGroup;
        int unloadedCapacity = ScatterMapKt.unloadedCapacity(0);
        int max = unloadedCapacity > 0 ? Math.max(7, ScatterMapKt.normalizeCapacity(unloadedCapacity)) : 0;
        if (max != 0) {
            jArr = new long[((max + 15) & (-8)) >> 3];
            ArraysKt.fill$default(jArr);
        }
        int i = max >> 3;
        long j = 255 << ((max & 7) << 3);
        jArr[i] = (jArr[i] & (~j)) | j;
        float[] fArr = new float[max];
        EmptyFloatArray = new float[0];
    }
}
