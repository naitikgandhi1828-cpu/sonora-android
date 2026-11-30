package androidx.media3.extractor.avi;

import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;
import androidx.media3.extractor.TrackOutput;

/* loaded from: classes.dex */
public final class ChunkReader {
    public final int alternativeChunkId;
    public int bytesRemainingInCurrentChunk;
    public final int chunkId;
    public int currentChunkIndex;
    public int currentChunkSize;
    public final long durationUs;
    public long firstIndexChunkOffset;
    public int indexChunkCount;
    public int indexSize;
    public int[] keyFrameIndices;
    public long[] keyFrameOffsets;
    public final int streamHeaderChunkCount;
    public final TrackOutput trackOutput;

    public ChunkReader(int i, int i2, long j, int i3, TrackOutput trackOutput) {
        boolean z = true;
        if (i2 != 1 && i2 != 2) {
            z = false;
        }
        Log.checkArgument(z);
        this.durationUs = j;
        this.streamHeaderChunkCount = i3;
        this.trackOutput = trackOutput;
        int i4 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.chunkId = (i2 == 2 ? 1667497984 : 1651965952) | i4;
        this.alternativeChunkId = i2 == 2 ? i4 | 1650720768 : -1;
        this.firstIndexChunkOffset = -1L;
        this.keyFrameOffsets = new long[512];
        this.keyFrameIndices = new int[512];
    }

    public final SeekPoint getSeekPoint(int i) {
        return new SeekPoint(((this.durationUs * 1) / this.streamHeaderChunkCount) * this.keyFrameIndices[i], this.keyFrameOffsets[i]);
    }

    public final SeekMap.SeekPoints getSeekPoints(long j) {
        if (this.indexSize == 0) {
            SeekPoint seekPoint = new SeekPoint(0L, this.firstIndexChunkOffset);
            return new SeekMap.SeekPoints(seekPoint, seekPoint);
        }
        int i = (int) (j / ((this.durationUs * 1) / this.streamHeaderChunkCount));
        int binarySearchFloor = Util.binarySearchFloor(this.keyFrameIndices, i, true, true);
        if (this.keyFrameIndices[binarySearchFloor] == i) {
            SeekPoint seekPoint2 = getSeekPoint(binarySearchFloor);
            return new SeekMap.SeekPoints(seekPoint2, seekPoint2);
        }
        SeekPoint seekPoint3 = getSeekPoint(binarySearchFloor);
        int i2 = binarySearchFloor + 1;
        return i2 < this.keyFrameOffsets.length ? new SeekMap.SeekPoints(seekPoint3, getSeekPoint(i2)) : new SeekMap.SeekPoints(seekPoint3, seekPoint3);
    }
}
