package androidx.media3.extractor.mkv;

import androidx.compose.ui.draw.DrawResult;
import androidx.media3.extractor.DefaultExtractorInput;
import java.util.ArrayDeque;

/* loaded from: classes.dex */
public final class DefaultEbmlReader {
    public long elementContentSize;
    public int elementId;
    public int elementState;
    public DrawResult processor;
    public final byte[] scratch = new byte[8];
    public final ArrayDeque masterElementsStack = new ArrayDeque();
    public final VarintReader varintReader = new VarintReader();

    public final class MasterElement {
        public final long elementEndPosition;
        public final int elementId;

        public MasterElement(long j, int i) {
            this.elementId = i;
            this.elementEndPosition = j;
        }
    }

    public final long readInteger(DefaultExtractorInput defaultExtractorInput, int i) {
        defaultExtractorInput.readFully(this.scratch, 0, i, false);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | (r5[i2] & 255);
        }
        return j;
    }
}
