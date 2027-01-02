package androidx.media3.extractor.text;

import androidx.compose.runtime.snapshots.Snapshot$Companion$$ExternalSyntheticLambda0;
import androidx.media3.common.Format;
import androidx.media3.common.util.Consumer;
import com.google.common.collect.ImmutableList;
import okio.Path;

/* loaded from: classes.dex */
public interface SubtitleParser {

    public interface Factory {
        public static final Path.Companion UNSUPPORTED = new Path.Companion(11);

        SubtitleParser create(Format format);

        int getCueReplacementBehavior(Format format);

        boolean supportsFormat(Format format);
    }

    public final class OutputOptions {
        public static final OutputOptions ALL = new OutputOptions(-9223372036854775807L, false);
        public final boolean outputAllCues;
        public final long startTimeUs;

        public OutputOptions(long j, boolean z) {
            this.startTimeUs = j;
            this.outputAllCues = z;
        }
    }

    int getCueReplacementBehavior();

    void parse(byte[] bArr, int i, int i2, OutputOptions outputOptions, Consumer consumer);

    default Subtitle parseToLegacySubtitle(byte[] bArr, int i, int i2) {
        ImmutableList.Builder builder = ImmutableList.builder();
        parse(bArr, 0, i2, OutputOptions.ALL, new Snapshot$Companion$$ExternalSyntheticLambda0(15, builder));
        return new CuesWithTimingSubtitle(builder.build());
    }

    default void reset() {
    }
}
