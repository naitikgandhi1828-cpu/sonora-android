package androidx.compose.ui.text.input;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.media3.common.util.TimedValueQueue;
import androidx.media3.extractor.wav.WavFormat;
import coil.util.Collections;

/* loaded from: classes.dex */
public final class SetSelectionCommand implements EditCommand {
    public final int end;
    public final int start;

    public SetSelectionCommand(int i, int i2) {
        this.start = i;
        this.end = i2;
    }

    @Override // androidx.compose.ui.text.input.EditCommand
    public final void applyTo(WavFormat wavFormat) {
        int coerceIn = Collections.coerceIn(this.start, 0, ((TimedValueQueue) wavFormat.extraData).getLength());
        int coerceIn2 = Collections.coerceIn(this.end, 0, ((TimedValueQueue) wavFormat.extraData).getLength());
        if (coerceIn < coerceIn2) {
            wavFormat.setSelection$ui_text_release(coerceIn, coerceIn2);
        } else {
            wavFormat.setSelection$ui_text_release(coerceIn2, coerceIn);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SetSelectionCommand)) {
            return false;
        }
        SetSelectionCommand setSelectionCommand = (SetSelectionCommand) obj;
        return this.start == setSelectionCommand.start && this.end == setSelectionCommand.end;
    }

    public final int hashCode() {
        return (this.start * 31) + this.end;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetSelectionCommand(start=");
        sb.append(this.start);
        sb.append(", end=");
        return Scale$$ExternalSyntheticOutline0.m(sb, this.end, ')');
    }
}
