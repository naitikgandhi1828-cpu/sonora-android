package androidx.compose.ui.text.input;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.media3.common.util.TimedValueQueue;
import androidx.media3.extractor.wav.WavFormat;
import coil.util.Collections;

/* loaded from: classes.dex */
public final class SetComposingRegionCommand implements EditCommand {
    public final int end;
    public final int start;

    public SetComposingRegionCommand(int i, int i2) {
        this.start = i;
        this.end = i2;
    }

    @Override // androidx.compose.ui.text.input.EditCommand
    public final void applyTo(WavFormat wavFormat) {
        if (wavFormat.blockSize != -1) {
            wavFormat.blockSize = -1;
            wavFormat.bitsPerSample = -1;
        }
        TimedValueQueue timedValueQueue = (TimedValueQueue) wavFormat.extraData;
        int coerceIn = Collections.coerceIn(this.start, 0, timedValueQueue.getLength());
        int coerceIn2 = Collections.coerceIn(this.end, 0, timedValueQueue.getLength());
        if (coerceIn != coerceIn2) {
            if (coerceIn < coerceIn2) {
                wavFormat.setComposition$ui_text_release(coerceIn, coerceIn2);
            } else {
                wavFormat.setComposition$ui_text_release(coerceIn2, coerceIn);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SetComposingRegionCommand)) {
            return false;
        }
        SetComposingRegionCommand setComposingRegionCommand = (SetComposingRegionCommand) obj;
        return this.start == setComposingRegionCommand.start && this.end == setComposingRegionCommand.end;
    }

    public final int hashCode() {
        return (this.start * 31) + this.end;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetComposingRegionCommand(start=");
        sb.append(this.start);
        sb.append(", end=");
        return Scale$$ExternalSyntheticOutline0.m(sb, this.end, ')');
    }
}
