package androidx.media3.extractor.ogg;

import androidx.media3.common.Format;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.FlacStreamMetadata;
import androidx.media3.extractor.mp4.BoxParser;
import coil.memory.RealStrongMemoryCache;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class FlacReader extends StreamReader {
    public BoxParser.EsdsData flacOggSeeker;
    public FlacStreamMetadata streamMetadata;

    @Override // androidx.media3.extractor.ogg.StreamReader
    public final long preparePayload(ParsableByteArray parsableByteArray) {
        byte[] bArr = parsableByteArray.data;
        if (bArr[0] != -1) {
            return -1L;
        }
        int i = (bArr[2] & 255) >> 4;
        if (i == 6 || i == 7) {
            parsableByteArray.skipBytes(4);
            parsableByteArray.readUtf8EncodedLong();
        }
        int readFrameBlockSizeSamplesFromKey = AacUtil.readFrameBlockSizeSamplesFromKey(i, parsableByteArray);
        parsableByteArray.setPosition(0);
        return readFrameBlockSizeSamplesFromKey;
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    public final boolean readHeaders(ParsableByteArray parsableByteArray, long j, RealStrongMemoryCache realStrongMemoryCache) {
        byte[] bArr = parsableByteArray.data;
        FlacStreamMetadata flacStreamMetadata = this.streamMetadata;
        if (flacStreamMetadata == null) {
            FlacStreamMetadata flacStreamMetadata2 = new FlacStreamMetadata(17, bArr);
            this.streamMetadata = flacStreamMetadata2;
            realStrongMemoryCache.weakMemoryCache = flacStreamMetadata2.getFormat(Arrays.copyOfRange(bArr, 9, parsableByteArray.limit), null);
            return true;
        }
        byte b = bArr[0];
        if ((b & Byte.MAX_VALUE) != 3) {
            if (b != -1) {
                return true;
            }
            BoxParser.EsdsData esdsData = this.flacOggSeeker;
            if (esdsData != null) {
                esdsData.bitrate = j;
                realStrongMemoryCache.cache = esdsData;
            }
            ((Format) realStrongMemoryCache.weakMemoryCache).getClass();
            return false;
        }
        RealStrongMemoryCache readSeekTableMetadataBlock = AacUtil.readSeekTableMetadataBlock(parsableByteArray);
        FlacStreamMetadata flacStreamMetadata3 = new FlacStreamMetadata(flacStreamMetadata.minBlockSizeSamples, flacStreamMetadata.maxBlockSizeSamples, flacStreamMetadata.minFrameSize, flacStreamMetadata.maxFrameSize, flacStreamMetadata.sampleRate, flacStreamMetadata.channels, flacStreamMetadata.bitsPerSample, flacStreamMetadata.totalSamples, readSeekTableMetadataBlock, flacStreamMetadata.metadata);
        this.streamMetadata = flacStreamMetadata3;
        BoxParser.EsdsData esdsData2 = new BoxParser.EsdsData();
        esdsData2.mimeType = flacStreamMetadata3;
        esdsData2.initializationData = readSeekTableMetadataBlock;
        esdsData2.bitrate = -1L;
        esdsData2.peakBitrate = -1L;
        this.flacOggSeeker = esdsData2;
        return true;
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    public final void reset(boolean z) {
        super.reset(z);
        if (z) {
            this.streamMetadata = null;
            this.flacOggSeeker = null;
        }
    }
}
