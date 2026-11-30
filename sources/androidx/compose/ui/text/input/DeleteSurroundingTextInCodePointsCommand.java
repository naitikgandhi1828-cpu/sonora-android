package androidx.compose.ui.text.input;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.media3.common.util.TimedValueQueue;
import androidx.media3.extractor.wav.WavFormat;

/* loaded from: classes.dex */
public final class DeleteSurroundingTextInCodePointsCommand implements EditCommand {
    public final int lengthAfterCursor;
    public final int lengthBeforeCursor;

    public DeleteSurroundingTextInCodePointsCommand(int i, int i2) {
        this.lengthBeforeCursor = i;
        this.lengthAfterCursor = i2;
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException(("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i + " and " + i2 + " respectively.").toString());
        }
    }

    @Override // androidx.compose.ui.text.input.EditCommand
    public final void applyTo(WavFormat wavFormat) {
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 < this.lengthBeforeCursor) {
                int i4 = i3 + 1;
                int i5 = wavFormat.numChannels;
                if (i5 <= i4) {
                    i3 = i5;
                    break;
                } else {
                    i3 = (Character.isHighSurrogate(wavFormat.get$ui_text_release((i5 - i4) + (-1))) && Character.isLowSurrogate(wavFormat.get$ui_text_release(wavFormat.numChannels - i4))) ? i3 + 2 : i4;
                    i2++;
                }
            } else {
                break;
            }
        }
        int i6 = 0;
        while (true) {
            if (i >= this.lengthAfterCursor) {
                break;
            }
            int i7 = i6 + 1;
            int i8 = wavFormat.frameRateHz + i7;
            TimedValueQueue timedValueQueue = (TimedValueQueue) wavFormat.extraData;
            if (i8 >= timedValueQueue.getLength()) {
                i6 = timedValueQueue.getLength() - wavFormat.frameRateHz;
                break;
            } else {
                i6 = (Character.isHighSurrogate(wavFormat.get$ui_text_release((wavFormat.frameRateHz + i7) + (-1))) && Character.isLowSurrogate(wavFormat.get$ui_text_release(wavFormat.frameRateHz + i7))) ? i6 + 2 : i7;
                i++;
            }
        }
        int i9 = wavFormat.frameRateHz;
        wavFormat.delete$ui_text_release(i9, i6 + i9);
        int i10 = wavFormat.numChannels;
        wavFormat.delete$ui_text_release(i10 - i3, i10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeleteSurroundingTextInCodePointsCommand)) {
            return false;
        }
        DeleteSurroundingTextInCodePointsCommand deleteSurroundingTextInCodePointsCommand = (DeleteSurroundingTextInCodePointsCommand) obj;
        return this.lengthBeforeCursor == deleteSurroundingTextInCodePointsCommand.lengthBeforeCursor && this.lengthAfterCursor == deleteSurroundingTextInCodePointsCommand.lengthAfterCursor;
    }

    public final int hashCode() {
        return (this.lengthBeforeCursor * 31) + this.lengthAfterCursor;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=");
        sb.append(this.lengthBeforeCursor);
        sb.append(", lengthAfterCursor=");
        return Scale$$ExternalSyntheticOutline0.m(sb, this.lengthAfterCursor, ')');
    }
}
