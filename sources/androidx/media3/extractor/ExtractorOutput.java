package androidx.media3.extractor;

import okio.Path;

/* loaded from: classes.dex */
public interface ExtractorOutput {
    public static final Path.Companion PLACEHOLDER = new Path.Companion(5);

    void endTracks();

    void seekMap(SeekMap seekMap);

    TrackOutput track(int i, int i2);
}
