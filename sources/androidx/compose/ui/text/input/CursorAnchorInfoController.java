package androidx.compose.ui.text.input;

import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.material3.FabPlacement;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.InvertMatrixKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.core.view.WindowCompat;
import coil.ImageLoader$Builder;
import coil.util.Collections;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class CursorAnchorInfoController {
    public Rect decorationBoxBounds;
    public boolean hasPendingImmediateRequest;
    public boolean includeCharacterBounds;
    public boolean includeEditorBounds;
    public boolean includeInsertionMarker;
    public boolean includeLineBounds;
    public Rect innerTextFieldBounds;
    public final ImageLoader$Builder inputMethodManager;
    public boolean monitorEnabled;
    public FabPlacement offsetMapping;
    public final AndroidComposeView rootPositionCalculator;
    public TextFieldValue textFieldValue;
    public TextLayoutResult textLayoutResult;
    public final Object lock = new Object();
    public Lambda textFieldToRootTransform = TextInputServiceAndroid$stopInput$1.INSTANCE$2;
    public final CursorAnchorInfo.Builder builder = new CursorAnchorInfo.Builder();
    public final float[] matrix = Matrix.m340constructorimpl$default();
    public final android.graphics.Matrix androidMatrix = new android.graphics.Matrix();

    public CursorAnchorInfoController(AndroidComposeView androidComposeView, ImageLoader$Builder imageLoader$Builder) {
        this.rootPositionCalculator = androidComposeView;
        this.inputMethodManager = imageLoader$Builder;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r3v3, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public final void updateCursorAnchorInfo() {
        boolean z;
        ImageLoader$Builder imageLoader$Builder = this.inputMethodManager;
        ?? r2 = imageLoader$Builder.defaults;
        InputMethodManager inputMethodManager = (InputMethodManager) r2.getValue();
        View view = (View) imageLoader$Builder.applicationContext;
        if (inputMethodManager.isActive(view)) {
            ?? r3 = this.textFieldToRootTransform;
            float[] fArr = this.matrix;
            r3.invoke(new Matrix(fArr));
            AndroidComposeView androidComposeView = this.rootPositionCalculator;
            androidComposeView.recalculateWindowPosition();
            Matrix.m346timesAssign58bKbWc(fArr, androidComposeView.viewToWindowMatrix);
            float m281getXimpl = Offset.m281getXimpl(androidComposeView.windowPosition);
            float m282getYimpl = Offset.m282getYimpl(androidComposeView.windowPosition);
            float[] fArr2 = androidComposeView.tmpMatrix;
            Matrix.m343resetimpl(fArr2);
            Matrix.m347translateimpl(m281getXimpl, m282getYimpl, 0.0f, fArr2);
            float m497dotp89u6pk = InvertMatrixKt.m497dotp89u6pk(0, 0, fArr2, fArr);
            float m497dotp89u6pk2 = InvertMatrixKt.m497dotp89u6pk(0, 1, fArr2, fArr);
            float m497dotp89u6pk3 = InvertMatrixKt.m497dotp89u6pk(0, 2, fArr2, fArr);
            float m497dotp89u6pk4 = InvertMatrixKt.m497dotp89u6pk(0, 3, fArr2, fArr);
            float m497dotp89u6pk5 = InvertMatrixKt.m497dotp89u6pk(1, 0, fArr2, fArr);
            float m497dotp89u6pk6 = InvertMatrixKt.m497dotp89u6pk(1, 1, fArr2, fArr);
            float m497dotp89u6pk7 = InvertMatrixKt.m497dotp89u6pk(1, 2, fArr2, fArr);
            float m497dotp89u6pk8 = InvertMatrixKt.m497dotp89u6pk(1, 3, fArr2, fArr);
            float m497dotp89u6pk9 = InvertMatrixKt.m497dotp89u6pk(2, 0, fArr2, fArr);
            float m497dotp89u6pk10 = InvertMatrixKt.m497dotp89u6pk(2, 1, fArr2, fArr);
            float m497dotp89u6pk11 = InvertMatrixKt.m497dotp89u6pk(2, 2, fArr2, fArr);
            float m497dotp89u6pk12 = InvertMatrixKt.m497dotp89u6pk(2, 3, fArr2, fArr);
            float m497dotp89u6pk13 = InvertMatrixKt.m497dotp89u6pk(3, 0, fArr2, fArr);
            float m497dotp89u6pk14 = InvertMatrixKt.m497dotp89u6pk(3, 1, fArr2, fArr);
            float m497dotp89u6pk15 = InvertMatrixKt.m497dotp89u6pk(3, 2, fArr2, fArr);
            float m497dotp89u6pk16 = InvertMatrixKt.m497dotp89u6pk(3, 3, fArr2, fArr);
            fArr[0] = m497dotp89u6pk;
            fArr[1] = m497dotp89u6pk2;
            fArr[2] = m497dotp89u6pk3;
            fArr[3] = m497dotp89u6pk4;
            fArr[4] = m497dotp89u6pk5;
            fArr[5] = m497dotp89u6pk6;
            fArr[6] = m497dotp89u6pk7;
            fArr[7] = m497dotp89u6pk8;
            fArr[8] = m497dotp89u6pk9;
            fArr[9] = m497dotp89u6pk10;
            fArr[10] = m497dotp89u6pk11;
            fArr[11] = m497dotp89u6pk12;
            fArr[12] = m497dotp89u6pk13;
            fArr[13] = m497dotp89u6pk14;
            fArr[14] = m497dotp89u6pk15;
            fArr[15] = m497dotp89u6pk16;
            android.graphics.Matrix matrix = this.androidMatrix;
            ColorKt.m332setFromEL8BTi8(matrix, fArr);
            TextFieldValue textFieldValue = this.textFieldValue;
            Intrinsics.checkNotNull(textFieldValue);
            FabPlacement fabPlacement = this.offsetMapping;
            Intrinsics.checkNotNull(fabPlacement);
            TextLayoutResult textLayoutResult = this.textLayoutResult;
            Intrinsics.checkNotNull(textLayoutResult);
            Rect rect = this.innerTextFieldBounds;
            Intrinsics.checkNotNull(rect);
            Rect rect2 = this.decorationBoxBounds;
            Intrinsics.checkNotNull(rect2);
            boolean z2 = this.includeInsertionMarker;
            boolean z3 = this.includeCharacterBounds;
            boolean z4 = this.includeEditorBounds;
            boolean z5 = this.includeLineBounds;
            CursorAnchorInfo.Builder builder = this.builder;
            builder.reset();
            builder.setMatrix(matrix);
            long j = textFieldValue.selection;
            int m524getMinimpl = TextRange.m524getMinimpl(j);
            builder.setSelectionRange(m524getMinimpl, TextRange.m523getMaximpl(j));
            ResolvedTextDirection resolvedTextDirection = ResolvedTextDirection.Rtl;
            if (!z2 || m524getMinimpl < 0) {
                z = z5;
            } else {
                fabPlacement.originalToTransformed(m524getMinimpl);
                Rect cursorRect = textLayoutResult.getCursorRect(m524getMinimpl);
                z = z5;
                float coerceIn = Collections.coerceIn(cursorRect.left, 0.0f, (int) (textLayoutResult.size >> 32));
                boolean containsInclusive = WindowCompat.containsInclusive(rect, coerceIn, cursorRect.top);
                boolean containsInclusive2 = WindowCompat.containsInclusive(rect, coerceIn, cursorRect.bottom);
                boolean z6 = textLayoutResult.getBidiRunDirection(m524getMinimpl) == resolvedTextDirection;
                int i = (containsInclusive || containsInclusive2) ? 1 : 0;
                if (!containsInclusive || !containsInclusive2) {
                    i |= 2;
                }
                int i2 = z6 ? i | 4 : i;
                float f = cursorRect.top;
                float f2 = cursorRect.bottom;
                builder.setInsertionMarkerLocation(coerceIn, f, f2, f2, i2);
            }
            if (z3) {
                TextRange textRange = textFieldValue.composition;
                int m524getMinimpl2 = textRange != null ? TextRange.m524getMinimpl(textRange.packedValue) : -1;
                int m523getMaximpl = textRange != null ? TextRange.m523getMaximpl(textRange.packedValue) : -1;
                if (m524getMinimpl2 >= 0 && m524getMinimpl2 < m523getMaximpl) {
                    builder.setComposingText(m524getMinimpl2, textFieldValue.annotatedString.text.subSequence(m524getMinimpl2, m523getMaximpl));
                    fabPlacement.originalToTransformed(m524getMinimpl2);
                    fabPlacement.originalToTransformed(m523getMaximpl);
                    int i3 = 4;
                    float[] fArr3 = new float[(m523getMaximpl - m524getMinimpl2) * 4];
                    textLayoutResult.multiParagraph.m510fillBoundingBoxes8ffj60Q(TextRangeKt.TextRange(m524getMinimpl2, m523getMaximpl), fArr3);
                    int i4 = m524getMinimpl2;
                    while (i4 < m523getMaximpl) {
                        fabPlacement.originalToTransformed(i4);
                        int i5 = (i4 - m524getMinimpl2) * i3;
                        float f3 = fArr3[i5];
                        float f4 = fArr3[i5 + 1];
                        int i6 = m523getMaximpl;
                        float f5 = fArr3[i5 + 2];
                        float f6 = fArr3[i5 + 3];
                        float[] fArr4 = fArr3;
                        int i7 = (rect.right <= f3 || f5 <= rect.left || rect.bottom <= f4 || f6 <= rect.top) ? 0 : 1;
                        if (!WindowCompat.containsInclusive(rect, f3, f4) || !WindowCompat.containsInclusive(rect, f5, f6)) {
                            i7 |= 2;
                        }
                        int i8 = m524getMinimpl2;
                        if (textLayoutResult.getBidiRunDirection(i4) == resolvedTextDirection) {
                            i7 |= 4;
                        }
                        builder.addCharacterBounds(i4, f3, f4, f5, f6, i7);
                        i4++;
                        m523getMaximpl = i6;
                        fArr3 = fArr4;
                        m524getMinimpl2 = i8;
                        i3 = 4;
                    }
                }
            }
            int i9 = Build.VERSION.SDK_INT;
            if (i9 >= 33 && z4) {
                CursorAnchorInfoApi33Helper.setEditorBoundsInfo(builder, rect2);
            }
            if (i9 >= 34 && z) {
                CursorAnchorInfoApi34Helper.addVisibleLineBounds(builder, textLayoutResult, rect);
            }
            ((InputMethodManager) r2.getValue()).updateCursorAnchorInfo(view, builder.build());
            this.hasPendingImmediateRequest = false;
        }
    }
}
