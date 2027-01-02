package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.material3.FabPlacement;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.CommitTextCommand;
import androidx.compose.ui.text.input.EditCommand;
import androidx.compose.ui.text.input.SetSelectionCommand;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.media3.extractor.ts.TsUtil;
import coil.size.Dimension;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TextFieldPreparedSelection {
    public final AnnotatedString annotatedString;
    public final TextFieldValue currentValue;
    public final TextLayoutResult layoutResult;
    public final TextLayoutResultProxy layoutResultProxy;
    public final FabPlacement offsetMapping;
    public final long originalSelection;
    public final AnnotatedString originalText;
    public long selection;
    public final TextPreparedSelectionState state;

    public TextFieldPreparedSelection(TextFieldValue textFieldValue, FabPlacement fabPlacement, TextLayoutResultProxy textLayoutResultProxy, TextPreparedSelectionState textPreparedSelectionState) {
        AnnotatedString annotatedString = textFieldValue.annotatedString;
        TextLayoutResult textLayoutResult = textLayoutResultProxy != null ? textLayoutResultProxy.value : null;
        long j = textFieldValue.selection;
        this.originalText = annotatedString;
        this.originalSelection = j;
        this.layoutResult = textLayoutResult;
        this.offsetMapping = fabPlacement;
        this.state = textPreparedSelectionState;
        this.selection = j;
        this.annotatedString = annotatedString;
        this.currentValue = textFieldValue;
        this.layoutResultProxy = textLayoutResultProxy;
    }

    public final List deleteIfSelectedOr(Function1 function1) {
        if (!TextRange.m521getCollapsedimpl(this.selection)) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new EditCommand[]{new CommitTextCommand("", 0), new SetSelectionCommand(TextRange.m524getMinimpl(this.selection), TextRange.m524getMinimpl(this.selection))});
        }
        EditCommand editCommand = (EditCommand) function1.invoke(this);
        if (editCommand != null) {
            return Dimension.listOf(editCommand);
        }
        return null;
    }

    public final Integer getLineEndByOffset() {
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (textLayoutResult == null) {
            return null;
        }
        int m523getMaximpl = TextRange.m523getMaximpl(this.selection);
        FabPlacement fabPlacement = this.offsetMapping;
        fabPlacement.originalToTransformed(m523getMaximpl);
        int lineEnd = textLayoutResult.getLineEnd(textLayoutResult.getLineForOffset(m523getMaximpl), true);
        fabPlacement.transformedToOriginal(lineEnd);
        return Integer.valueOf(lineEnd);
    }

    public final Integer getLineStartByOffset() {
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (textLayoutResult == null) {
            return null;
        }
        int m524getMinimpl = TextRange.m524getMinimpl(this.selection);
        FabPlacement fabPlacement = this.offsetMapping;
        fabPlacement.originalToTransformed(m524getMinimpl);
        int lineStart = textLayoutResult.getLineStart(textLayoutResult.getLineForOffset(m524getMinimpl));
        fabPlacement.transformedToOriginal(lineStart);
        return Integer.valueOf(lineStart);
    }

    public final Integer getNextWordOffset() {
        int length;
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (textLayoutResult == null) {
            return null;
        }
        int transformedEndOffset = transformedEndOffset();
        while (true) {
            AnnotatedString annotatedString = this.originalText;
            if (transformedEndOffset < annotatedString.text.length()) {
                int length2 = this.annotatedString.text.length() - 1;
                if (transformedEndOffset <= length2) {
                    length2 = transformedEndOffset;
                }
                long m518getWordBoundaryjx7JFs = textLayoutResult.m518getWordBoundaryjx7JFs(length2);
                int i = TextRange.$r8$clinit;
                int i2 = (int) (m518getWordBoundaryjx7JFs & 4294967295L);
                if (i2 > transformedEndOffset) {
                    this.offsetMapping.transformedToOriginal(i2);
                    length = i2;
                    break;
                }
                transformedEndOffset++;
            } else {
                length = annotatedString.text.length();
                break;
            }
        }
        return Integer.valueOf(length);
    }

    public final Integer getPreviousWordOffset() {
        int i;
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (textLayoutResult == null) {
            return null;
        }
        int transformedEndOffset = transformedEndOffset();
        while (true) {
            if (transformedEndOffset <= 0) {
                i = 0;
                break;
            }
            int length = this.annotatedString.text.length() - 1;
            if (transformedEndOffset <= length) {
                length = transformedEndOffset;
            }
            long m518getWordBoundaryjx7JFs = textLayoutResult.m518getWordBoundaryjx7JFs(length);
            int i2 = TextRange.$r8$clinit;
            int i3 = (int) (m518getWordBoundaryjx7JFs >> 32);
            if (i3 < transformedEndOffset) {
                this.offsetMapping.transformedToOriginal(i3);
                i = i3;
                break;
            }
            transformedEndOffset--;
        }
        return Integer.valueOf(i);
    }

    public final boolean isLtr() {
        TextLayoutResult textLayoutResult = this.layoutResult;
        return (textLayoutResult != null ? textLayoutResult.getParagraphDirection(transformedEndOffset()) : null) != ResolvedTextDirection.Rtl;
    }

    public final int jumpByLinesOffset(TextLayoutResult textLayoutResult, int i) {
        int transformedEndOffset = transformedEndOffset();
        TextPreparedSelectionState textPreparedSelectionState = this.state;
        if (textPreparedSelectionState.cachedX == null) {
            textPreparedSelectionState.cachedX = Float.valueOf(textLayoutResult.getCursorRect(transformedEndOffset).left);
        }
        int lineForOffset = textLayoutResult.getLineForOffset(transformedEndOffset) + i;
        if (lineForOffset < 0) {
            return 0;
        }
        MultiParagraph multiParagraph = textLayoutResult.multiParagraph;
        if (lineForOffset >= multiParagraph.lineCount) {
            return this.annotatedString.text.length();
        }
        float lineBottom = multiParagraph.getLineBottom(lineForOffset) - 1;
        Float f = textPreparedSelectionState.cachedX;
        Intrinsics.checkNotNull(f);
        float floatValue = f.floatValue();
        if ((isLtr() && floatValue >= textLayoutResult.getLineRight(lineForOffset)) || (!isLtr() && floatValue <= textLayoutResult.getLineLeft(lineForOffset))) {
            return textLayoutResult.getLineEnd(lineForOffset, true);
        }
        int m511getOffsetForPositionk4lQ0M = multiParagraph.m511getOffsetForPositionk4lQ0M(TsUtil.Offset(f.floatValue(), lineBottom));
        this.offsetMapping.transformedToOriginal(m511getOffsetForPositionk4lQ0M);
        return m511getOffsetForPositionk4lQ0M;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x000f, code lost:
    
        if (r0 == null) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int jumpByPagesOffset(TextLayoutResultProxy textLayoutResultProxy, int i) {
        Rect rect;
        LayoutCoordinates layoutCoordinates = textLayoutResultProxy.innerTextFieldCoordinates;
        if (layoutCoordinates != null) {
            LayoutCoordinates layoutCoordinates2 = textLayoutResultProxy.decorationBoxCoordinates;
            rect = layoutCoordinates2 != null ? layoutCoordinates2.localBoundingBoxOf(layoutCoordinates, true) : null;
        }
        rect = Rect.Zero;
        long j = this.currentValue.selection;
        int i2 = TextRange.$r8$clinit;
        int i3 = (int) (j & 4294967295L);
        FabPlacement fabPlacement = this.offsetMapping;
        fabPlacement.originalToTransformed(i3);
        TextLayoutResult textLayoutResult = textLayoutResultProxy.value;
        Rect cursorRect = textLayoutResult.getCursorRect(i3);
        int m511getOffsetForPositionk4lQ0M = textLayoutResult.multiParagraph.m511getOffsetForPositionk4lQ0M(TsUtil.Offset(cursorRect.left, (Size.m292getHeightimpl(FragmentManager$FragmentIntentSenderContract.Size(rect.getWidth(), rect.getHeight())) * i) + cursorRect.top));
        fabPlacement.transformedToOriginal(m511getOffsetForPositionk4lQ0M);
        return m511getOffsetForPositionk4lQ0M;
    }

    public final void moveCursorLeft() {
        AnnotatedString annotatedString = this.annotatedString;
        TextPreparedSelectionState textPreparedSelectionState = this.state;
        textPreparedSelectionState.cachedX = null;
        if (annotatedString.text.length() > 0) {
            if (isLtr()) {
                textPreparedSelectionState.cachedX = null;
                if (annotatedString.text.length() > 0) {
                    String str = annotatedString.text;
                    long j = this.selection;
                    int i = TextRange.$r8$clinit;
                    int findPrecedingBreak = BasicTextKt.findPrecedingBreak(str, (int) (j & 4294967295L));
                    if (findPrecedingBreak != -1) {
                        setSelection(findPrecedingBreak, findPrecedingBreak);
                        return;
                    }
                    return;
                }
                return;
            }
            textPreparedSelectionState.cachedX = null;
            if (annotatedString.text.length() > 0) {
                String str2 = annotatedString.text;
                long j2 = this.selection;
                int i2 = TextRange.$r8$clinit;
                int findFollowingBreak = BasicTextKt.findFollowingBreak(str2, (int) (j2 & 4294967295L));
                if (findFollowingBreak != -1) {
                    setSelection(findFollowingBreak, findFollowingBreak);
                }
            }
        }
    }

    public final void moveCursorNextByParagraph() {
        this.state.cachedX = null;
        AnnotatedString annotatedString = this.annotatedString;
        if (annotatedString.text.length() > 0) {
            int m523getMaximpl = TextRange.m523getMaximpl(this.selection);
            String str = annotatedString.text;
            int findParagraphEnd = BasicTextKt.findParagraphEnd(str, m523getMaximpl);
            if (findParagraphEnd == TextRange.m523getMaximpl(this.selection) && findParagraphEnd != str.length()) {
                findParagraphEnd = BasicTextKt.findParagraphEnd(str, findParagraphEnd + 1);
            }
            setSelection(findParagraphEnd, findParagraphEnd);
        }
    }

    public final void moveCursorPrevByParagraph() {
        this.state.cachedX = null;
        AnnotatedString annotatedString = this.annotatedString;
        if (annotatedString.text.length() > 0) {
            int m524getMinimpl = TextRange.m524getMinimpl(this.selection);
            String str = annotatedString.text;
            int findParagraphStart = BasicTextKt.findParagraphStart(str, m524getMinimpl);
            if (findParagraphStart == TextRange.m524getMinimpl(this.selection) && findParagraphStart != 0) {
                findParagraphStart = BasicTextKt.findParagraphStart(str, findParagraphStart - 1);
            }
            setSelection(findParagraphStart, findParagraphStart);
        }
    }

    public final void moveCursorRight() {
        AnnotatedString annotatedString = this.annotatedString;
        TextPreparedSelectionState textPreparedSelectionState = this.state;
        textPreparedSelectionState.cachedX = null;
        if (annotatedString.text.length() > 0) {
            if (isLtr()) {
                textPreparedSelectionState.cachedX = null;
                if (annotatedString.text.length() > 0) {
                    String str = annotatedString.text;
                    long j = this.selection;
                    int i = TextRange.$r8$clinit;
                    int findFollowingBreak = BasicTextKt.findFollowingBreak(str, (int) (j & 4294967295L));
                    if (findFollowingBreak != -1) {
                        setSelection(findFollowingBreak, findFollowingBreak);
                        return;
                    }
                    return;
                }
                return;
            }
            textPreparedSelectionState.cachedX = null;
            if (annotatedString.text.length() > 0) {
                String str2 = annotatedString.text;
                long j2 = this.selection;
                int i2 = TextRange.$r8$clinit;
                int findPrecedingBreak = BasicTextKt.findPrecedingBreak(str2, (int) (j2 & 4294967295L));
                if (findPrecedingBreak != -1) {
                    setSelection(findPrecedingBreak, findPrecedingBreak);
                }
            }
        }
    }

    public final void moveCursorToLineEnd() {
        Integer lineEndByOffset;
        this.state.cachedX = null;
        if (this.annotatedString.text.length() <= 0 || (lineEndByOffset = getLineEndByOffset()) == null) {
            return;
        }
        int intValue = lineEndByOffset.intValue();
        setSelection(intValue, intValue);
    }

    public final void moveCursorToLineStart() {
        Integer lineStartByOffset;
        this.state.cachedX = null;
        if (this.annotatedString.text.length() <= 0 || (lineStartByOffset = getLineStartByOffset()) == null) {
            return;
        }
        int intValue = lineStartByOffset.intValue();
        setSelection(intValue, intValue);
    }

    public final void selectMovement() {
        if (this.annotatedString.text.length() > 0) {
            int i = TextRange.$r8$clinit;
            this.selection = TextRangeKt.TextRange((int) (this.originalSelection >> 32), (int) (this.selection & 4294967295L));
        }
    }

    public final void setSelection(int i, int i2) {
        this.selection = TextRangeKt.TextRange(i, i2);
    }

    public final int transformedEndOffset() {
        long j = this.selection;
        int i = TextRange.$r8$clinit;
        int i2 = (int) (j & 4294967295L);
        this.offsetMapping.originalToTransformed(i2);
        return i2;
    }
}
