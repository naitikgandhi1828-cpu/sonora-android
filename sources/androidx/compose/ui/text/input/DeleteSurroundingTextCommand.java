package androidx.compose.ui.text.input;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.media3.common.util.TimedValueQueue;
import androidx.media3.extractor.wav.WavFormat;

/* loaded from: classes.dex */
public final class DeleteSurroundingTextCommand implements EditCommand {
    public final int lengthAfterCursor;
    public final int lengthBeforeCursor;

    public DeleteSurroundingTextCommand(int i, int i2) {
        this.lengthBeforeCursor = i;
        this.lengthAfterCursor = i2;
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException(("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i + " and " + i2 + " respectively.").toString());
        }
    }

    @Override // androidx.compose.ui.text.input.EditCommand
    public final void applyTo(WavFormat wavFormat) {
        int i = wavFormat.frameRateHz;
        int i2 = this.lengthAfterCursor;
        int i3 = i + i2;
        int i4 = (i ^ i3) & (i2 ^ i3);
        TimedValueQueue timedValueQueue = (TimedValueQueue) wavFormat.extraData;
        if (i4 < 0) {
            i3 = timedValueQueue.getLength();
        }
        wavFormat.delete$ui_text_release(wavFormat.frameRateHz, Math.min(i3, timedValueQueue.getLength()));
        int i5 = wavFormat.numChannels;
        int i6 = this.lengthBeforeCursor;
        int i7 = i5 - i6;
        if (((i6 ^ i5) & (i5 ^ i7)) < 0) {
            i7 = 0;
        }
        wavFormat.delete$ui_text_release(Math.max(0, i7), wavFormat.numChannels);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeleteSurroundingTextCommand)) {
            return false;
        }
        DeleteSurroundingTextCommand deleteSurroundingTextCommand = (DeleteSurroundingTextCommand) obj;
        return this.lengthBeforeCursor == deleteSurroundingTextCommand.lengthBeforeCursor && this.lengthAfterCursor == deleteSurroundingTextCommand.lengthAfterCursor;
    }

    public final int hashCode() {
        return (this.lengthBeforeCursor * 31) + this.lengthAfterCursor;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeleteSurroundingTextCommand(lengthBeforeCursor=");
        sb.append(this.lengthBeforeCursor);
        sb.append(", lengthAfterCursor=");
        return Scale$$ExternalSyntheticOutline0.m(sb, this.lengthAfterCursor, ')');
    }
}
