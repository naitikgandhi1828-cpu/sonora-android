package androidx.compose.ui.platform;

import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Matrix;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import com.google.common.collect.RegularImmutableMap;
import java.io.Serializable;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class LayerMatrixCache {
    public Object androidMatrixCache;
    public Serializable getMatrix;
    public Object inverseMatrixCache;
    public boolean isDirty;
    public boolean isInverseDirty;
    public boolean isInverseValid;
    public Serializable matrixCache;
    public Object previousAndroidMatrix;

    /* JADX WARN: Multi-variable type inference failed */
    public LayerMatrixCache(Function2 function2) {
        this.getMatrix = (Lambda) function2;
        this.isDirty = true;
        this.isInverseDirty = true;
        this.isInverseValid = true;
    }

    /* renamed from: calculateInverseMatrix-bWbORWo, reason: not valid java name */
    public float[] m501calculateInverseMatrixbWbORWo(Object obj) {
        float[] fArr = (float[]) this.inverseMatrixCache;
        if (fArr == null) {
            fArr = Matrix.m340constructorimpl$default();
            this.inverseMatrixCache = fArr;
        }
        if (this.isInverseDirty) {
            this.isInverseValid = InvertMatrixKt.m498invertToJiSxe2E(m502calculateMatrixGrdbGEg(obj), fArr);
            this.isInverseDirty = false;
        }
        if (this.isInverseValid) {
            return fArr;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [float[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.Lambda] */
    /* renamed from: calculateMatrix-GrdbGEg, reason: not valid java name */
    public float[] m502calculateMatrixGrdbGEg(Object obj) {
        float[] fArr = (float[]) this.matrixCache;
        float[] fArr2 = fArr;
        if (fArr == null) {
            ?? m340constructorimpl$default = Matrix.m340constructorimpl$default();
            this.matrixCache = m340constructorimpl$default;
            fArr2 = m340constructorimpl$default;
        }
        if (!this.isDirty) {
            return fArr2;
        }
        android.graphics.Matrix matrix = (android.graphics.Matrix) this.androidMatrixCache;
        if (matrix == null) {
            matrix = new android.graphics.Matrix();
            this.androidMatrixCache = matrix;
        }
        ((Lambda) this.getMatrix).invoke(obj, matrix);
        android.graphics.Matrix matrix2 = (android.graphics.Matrix) this.previousAndroidMatrix;
        if (matrix2 == null || !matrix.equals(matrix2)) {
            ColorKt.m333setFromtUYjHk(matrix, fArr2);
            this.androidMatrixCache = matrix2;
            this.previousAndroidMatrix = matrix;
        }
        this.isDirty = false;
        return fArr2;
    }

    public void invalidate() {
        this.isDirty = true;
        this.isInverseDirty = true;
    }

    public LayerMatrixCache() {
        this.previousAndroidMatrix = RegularImmutableMap.EMPTY;
        this.isInverseDirty = true;
        ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
        this.matrixCache = RegularImmutableList.EMPTY;
    }
}
