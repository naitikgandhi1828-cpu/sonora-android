package androidx.media3.extractor.ogg;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.exoplayer.source.ProgressiveMediaPeriod;
import androidx.media3.extractor.TrackOutput;
import coil.memory.RealStrongMemoryCache;

/* loaded from: classes.dex */
public abstract class StreamReader {
    public long currentGranule;
    public ProgressiveMediaPeriod extractorOutput;
    public boolean formatSet;
    public long lengthOfReadPacket;
    public OggSeeker oggSeeker;
    public long payloadStartPosition;
    public int sampleRate;
    public boolean seekMapSet;
    public int state;
    public long targetGranule;
    public TrackOutput trackOutput;
    public final OggPacket oggPacket = new OggPacket();
    public RealStrongMemoryCache setupData = new RealStrongMemoryCache(8, (char) 0);

    public void onSeekEnd(long j) {
        this.currentGranule = j;
    }

    public abstract long preparePayload(ParsableByteArray parsableByteArray);

    public abstract boolean readHeaders(ParsableByteArray parsableByteArray, long j, RealStrongMemoryCache realStrongMemoryCache);

    public void reset(boolean z) {
        if (z) {
            this.setupData = new RealStrongMemoryCache(8, (char) 0);
            this.payloadStartPosition = 0L;
            this.state = 0;
        } else {
            this.state = 1;
        }
        this.targetGranule = -1L;
        this.currentGranule = 0L;
    }
}
