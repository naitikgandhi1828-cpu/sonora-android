package androidx.compose.foundation.text.input.internal;

import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.material3.FabPlacement;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.loader.app.LoaderManagerImpl;
import coil.util.Collections;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LegacyCursorAnchorInfoController {
    public Rect decorationBoxBounds;
    public boolean hasPendingImmediateRequest;
    public boolean includeCharacterBounds;
    public boolean includeEditorBounds;
    public boolean includeInsertionMarker;
    public boolean includeLineBounds;
    public Rect innerTextFieldBounds;
    public final LoaderManagerImpl inputMethodManager;
    public final AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$request$1 localToScreen;
    public boolean monitorEnabled;
    public FabPlacement offsetMapping;
    public TextFieldValue textFieldValue;
    public TextLayoutResult textLayoutResult;
    public final Object lock = new Object();
    public final CursorAnchorInfo.Builder builder = new CursorAnchorInfo.Builder();
    public final float[] matrix = Matrix.m340constructorimpl$default();
    public final android.graphics.Matrix androidMatrix = new android.graphics.Matrix();

    public LegacyCursorAnchorInfoController(AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$request$1 androidLegacyPlatformTextInputServiceAdapter$startInput$2$1$request$1, LoaderManagerImpl loaderManagerImpl) {
        this.localToScreen = androidLegacyPlatformTextInputServiceAdapter$startInput$2$1$request$1;
        this.inputMethodManager = loaderManagerImpl;
    }

    public final void updateCursorAnchorInfo() {
        FabPlacement fabPlacement;
        CursorAnchorInfo.Builder builder;
        TextLayoutResult textLayoutResult;
        LoaderManagerImpl loaderManagerImpl = this.inputMethodManager;
        InputMethodManager imm = loaderManagerImpl.getImm();
        View view = (View) loaderManagerImpl.mLifecycleOwner;
        if (!imm.isActive(view) || this.textFieldValue == null || this.offsetMapping == null || this.textLayoutResult == null || this.innerTextFieldBounds == null || this.decorationBoxBounds == null) {
            return;
        }
        float[] fArr = this.matrix;
        Matrix.m343resetimpl(fArr);
        LayoutCoordinates layoutCoordinates = (LayoutCoordinates) this.localToScreen.$node.layoutCoordinates$delegate.getValue();
        if (layoutCoordinates != null) {
            if (!layoutCoordinates.isAttached()) {
                layoutCoordinates = null;
            }
            if (layoutCoordinates != null) {
                layoutCoordinates.mo426transformToScreen58bKbWc(fArr);
            }
        }
        Rect rect = this.decorationBoxBounds;
        Intrinsics.checkNotNull(rect);
        float f = -rect.left;
        Rect rect2 = this.decorationBoxBounds;
        Intrinsics.checkNotNull(rect2);
        Matrix.m347translateimpl(f, -rect2.top, 0.0f, fArr);
        android.graphics.Matrix matrix = this.androidMatrix;
        ColorKt.m332setFromEL8BTi8(matrix, fArr);
        TextFieldValue textFieldValue = this.textFieldValue;
        Intrinsics.checkNotNull(textFieldValue);
        FabPlacement fabPlacement2 = this.offsetMapping;
        Intrinsics.checkNotNull(fabPlacement2);
        TextLayoutResult textLayoutResult2 = this.textLayoutResult;
        Intrinsics.checkNotNull(textLayoutResult2);
        Rect rect3 = this.innerTextFieldBounds;
        Intrinsics.checkNotNull(rect3);
        Rect rect4 = this.decorationBoxBounds;
        Intrinsics.checkNotNull(rect4);
        boolean z = this.includeInsertionMarker;
        boolean z2 = this.includeCharacterBounds;
        boolean z3 = this.includeEditorBounds;
        boolean z4 = this.includeLineBounds;
        CursorAnchorInfo.Builder builder2 = this.builder;
        builder2.reset();
        builder2.setMatrix(matrix);
        long j = textFieldValue.selection;
        int m524getMinimpl = TextRange.m524getMinimpl(j);
        builder2.setSelectionRange(m524getMinimpl, TextRange.m523getMaximpl(j));
        ResolvedTextDirection resolvedTextDirection = ResolvedTextDirection.Rtl;
        if (!z || m524getMinimpl < 0) {
            fabPlacement = fabPlacement2;
            builder = builder2;
            textLayoutResult = textLayoutResult2;
        } else {
            fabPlacement2.originalToTransformed(m524getMinimpl);
            textLayoutResult = textLayoutResult2;
            Rect cursorRect = textLayoutResult.getCursorRect(m524getMinimpl);
            fabPlacement = fabPlacement2;
            float coerceIn = Collections.coerceIn(cursorRect.left, 0.0f, (int) (textLayoutResult.size >> 32));
            boolean containsInclusive = HandwritingGesture_androidKt.containsInclusive(rect3, coerceIn, cursorRect.top);
            boolean containsInclusive2 = HandwritingGesture_androidKt.containsInclusive(rect3, coerceIn, cursorRect.bottom);
            boolean z5 = textLayoutResult.getBidiRunDirection(m524getMinimpl) == resolvedTextDirection;
            int i = (containsInclusive || containsInclusive2) ? 1 : 0;
            if (!containsInclusive || !containsInclusive2) {
                i |= 2;
            }
            int i2 = z5 ? i | 4 : i;
            float f2 = cursorRect.top;
            float f3 = cursorRect.bottom;
            builder = builder2;
            builder2.setInsertionMarkerLocation(coerceIn, f2, f3, f3, i2);
        }
        if (z2) {
            TextRange textRange = textFieldValue.composition;
            int m524getMinimpl2 = textRange != null ? TextRange.m524getMinimpl(textRange.packedValue) : -1;
            int m523getMaximpl = textRange != null ? TextRange.m523getMaximpl(textRange.packedValue) : -1;
            if (m524getMinimpl2 >= 0 && m524getMinimpl2 < m523getMaximpl) {
                builder.setComposingText(m524getMinimpl2, textFieldValue.annotatedString.text.subSequence(m524getMinimpl2, m523getMaximpl));
                FabPlacement fabPlacement3 = fabPlacement;
                fabPlacement3.originalToTransformed(m524getMinimpl2);
                fabPlacement3.originalToTransformed(m523getMaximpl);
                float[] fArr2 = new float[(m523getMaximpl - m524getMinimpl2) * 4];
                textLayoutResult.multiParagraph.m510fillBoundingBoxes8ffj60Q(TextRangeKt.TextRange(m524getMinimpl2, m523getMaximpl), fArr2);
                int i3 = m524getMinimpl2;
                while (i3 < m523getMaximpl) {
                    fabPlacement3.originalToTransformed(i3);
                    int i4 = (i3 - m524getMinimpl2) * 4;
                    float f4 = fArr2[i4];
                    int i5 = m523getMaximpl;
                    float f5 = fArr2[i4 + 1];
                    FabPlacement fabPlacement4 = fabPlacement3;
                    float f6 = fArr2[i4 + 2];
                    float f7 = fArr2[i4 + 3];
                    float[] fArr3 = fArr2;
                    int i6 = (rect3.right <= f4 || f6 <= rect3.left || rect3.bottom <= f5 || f7 <= rect3.top) ? 0 : 1;
                    if (!HandwritingGesture_androidKt.containsInclusive(rect3, f4, f5) || !HandwritingGesture_androidKt.containsInclusive(rect3, f6, f7)) {
                        i6 |= 2;
                    }
                    int i7 = m524getMinimpl2;
                    if (textLayoutResult.getBidiRunDirection(i3) == resolvedTextDirection) {
                        i6 |= 4;
                    }
                    builder.addCharacterBounds(i3, f4, f5, f6, f7, i6);
                    i3++;
                    m523getMaximpl = i5;
                    fabPlacement3 = fabPlacement4;
                    fArr2 = fArr3;
                    m524getMinimpl2 = i7;
                }
            }
        }
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 33 && z3) {
            CursorAnchorInfoApi33Helper.setEditorBoundsInfo(builder, rect4);
        }
        if (i8 >= 34 && z4) {
            CursorAnchorInfoApi34Helper.addVisibleLineBounds(builder, textLayoutResult, rect3);
        }
        loaderManagerImpl.getImm().updateCursorAnchorInfo(view, builder.build());
        this.hasPendingImmediateRequest = false;
    }
}
