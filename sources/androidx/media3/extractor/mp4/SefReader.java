package androidx.media3.extractor.mp4;

import coil.request.RequestService;
import com.google.common.base.CharMatcher$Is;
import com.google.common.base.Splitter;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class SefReader {
    public final ArrayList dataReferences = new ArrayList();
    public int readerState = 0;
    public int tailLength;
    public static final Splitter COLON_SPLITTER = new Splitter(new RequestService(new CharMatcher$Is(':')));
    public static final Splitter ASTERISK_SPLITTER = new Splitter(new RequestService(new CharMatcher$Is('*')));

    public final class DataReference {
        public final int size;
        public final long startOffset;

        public DataReference(long j, int i) {
            this.startOffset = j;
            this.size = i;
        }
    }
}
