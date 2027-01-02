package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.modifiers.SelectionController$modifier$1;
import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.TextLayoutResult;
import coil.util.Collections;

/* loaded from: classes.dex */
public final class MultiWidgetSelectionDelegate {
    public int _previousLastVisibleOffset = -1;
    public TextLayoutResult _previousTextLayoutResult;
    public final SelectionController$modifier$1 coordinatesCallback;
    public final SelectionController$modifier$1 layoutResultCallback;
    public final long selectableId;

    public MultiWidgetSelectionDelegate(long j, SelectionController$modifier$1 selectionController$modifier$1, SelectionController$modifier$1 selectionController$modifier$12) {
        this.selectableId = j;
        this.coordinatesCallback = selectionController$modifier$1;
        this.layoutResultCallback = selectionController$modifier$12;
    }

    /* renamed from: getHandlePosition-dBAh8RU, reason: not valid java name */
    public final long m172getHandlePositiondBAh8RU(Selection selection, boolean z) {
        TextLayoutResult textLayoutResult;
        Selection.AnchorInfo anchorInfo = selection.start;
        long j = this.selectableId;
        if (!z || anchorInfo.selectableId == j) {
            Selection.AnchorInfo anchorInfo2 = selection.end;
            if ((!z && anchorInfo2.selectableId != j) || getLayoutCoordinates() == null || (textLayoutResult = (TextLayoutResult) this.layoutResultCallback.invoke()) == null) {
                return 9205357640488583168L;
            }
            return SimpleLayoutKt.getSelectionHandleCoordinates(textLayoutResult, Collections.coerceIn(z ? anchorInfo.offset : anchorInfo2.offset, 0, getLastVisibleOffset(textLayoutResult)), z, selection.handlesCrossed);
        }
        return 9205357640488583168L;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized int getLastVisibleOffset(TextLayoutResult textLayoutResult) {
        boolean z;
        int lineForVerticalPosition;
        int i;
        try {
            if (this._previousTextLayoutResult != textLayoutResult) {
                MultiParagraph multiParagraph = textLayoutResult.multiParagraph;
                boolean z2 = multiParagraph.didExceedMaxLines;
                int i2 = 0;
                if (!z2 && ((int) (textLayoutResult.size & 4294967295L)) >= multiParagraph.height) {
                    z = false;
                    if (z && !z2) {
                        lineForVerticalPosition = multiParagraph.getLineForVerticalPosition((int) (textLayoutResult.size & 4294967295L));
                        i = textLayoutResult.multiParagraph.lineCount - 1;
                        if (lineForVerticalPosition > i) {
                            lineForVerticalPosition = i;
                        }
                        while (lineForVerticalPosition >= 0 && textLayoutResult.multiParagraph.getLineTop(lineForVerticalPosition) >= ((int) (textLayoutResult.size & 4294967295L))) {
                            lineForVerticalPosition--;
                        }
                        if (lineForVerticalPosition < 0) {
                            i2 = lineForVerticalPosition;
                        }
                        this._previousLastVisibleOffset = textLayoutResult.getLineEnd(i2, true);
                        this._previousTextLayoutResult = textLayoutResult;
                    }
                    i2 = multiParagraph.lineCount - 1;
                    this._previousLastVisibleOffset = textLayoutResult.getLineEnd(i2, true);
                    this._previousTextLayoutResult = textLayoutResult;
                }
                z = true;
                if (z) {
                    lineForVerticalPosition = multiParagraph.getLineForVerticalPosition((int) (textLayoutResult.size & 4294967295L));
                    i = textLayoutResult.multiParagraph.lineCount - 1;
                    if (lineForVerticalPosition > i) {
                    }
                    while (lineForVerticalPosition >= 0) {
                        lineForVerticalPosition--;
                    }
                    if (lineForVerticalPosition < 0) {
                    }
                    this._previousLastVisibleOffset = textLayoutResult.getLineEnd(i2, true);
                    this._previousTextLayoutResult = textLayoutResult;
                }
                i2 = multiParagraph.lineCount - 1;
                this._previousLastVisibleOffset = textLayoutResult.getLineEnd(i2, true);
                this._previousTextLayoutResult = textLayoutResult;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this._previousLastVisibleOffset;
    }

    public final LayoutCoordinates getLayoutCoordinates() {
        LayoutCoordinates layoutCoordinates = (LayoutCoordinates) this.coordinatesCallback.invoke();
        if (layoutCoordinates == null || !layoutCoordinates.isAttached()) {
            return null;
        }
        return layoutCoordinates;
    }

    public final AnnotatedString getText() {
        TextLayoutResult textLayoutResult = (TextLayoutResult) this.layoutResultCallback.invoke();
        return textLayoutResult == null ? new AnnotatedString("", null, 6) : textLayoutResult.layoutInput.text;
    }
}
