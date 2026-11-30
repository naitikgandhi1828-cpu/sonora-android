package androidx.media3.extractor.amr;

import androidx.media3.common.DataReader;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.LongArray;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.ProgressiveMediaPeriod;
import androidx.media3.extractor.ConstantBitrateSeekMap;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.DiscardingTrackOutput;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.IndexSeekMap;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class AmrExtractor implements Extractor {
    public static final byte[] amrSignatureNb;
    public static final byte[] amrSignatureWb;
    public static final int[] frameSizeBytesByTypeNb = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] frameSizeBytesByTypeWb = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public int currentSampleBytesRemaining;
    public int currentSampleSize;
    public long currentSampleTimeUs;
    public TrackOutput currentTrackOutput;
    public ProgressiveMediaPeriod extractorOutput;
    public long firstSamplePosition;
    public final int flags;
    public boolean hasOutputFormat;
    public boolean isSeekInProgress;
    public boolean isWideBand;
    public int numSamplesWithSameSize;
    public TrackOutput realTrackOutput;
    public SeekMap seekMap;
    public long seekTimeUs;
    public final DiscardingTrackOutput skippingTrackOutput;
    public long timeOffsetUs;
    public final byte[] scratch = new byte[1];
    public int firstSampleSize = -1;

    static {
        int i = Util.SDK_INT;
        Charset charset = StandardCharsets.UTF_8;
        amrSignatureNb = "#!AMR\n".getBytes(charset);
        amrSignatureWb = "#!AMR-WB\n".getBytes(charset);
    }

    public AmrExtractor(int i) {
        this.flags = i;
        DiscardingTrackOutput discardingTrackOutput = new DiscardingTrackOutput();
        this.skippingTrackOutput = discardingTrackOutput;
        this.currentTrackOutput = discardingTrackOutput;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void init(ExtractorOutput extractorOutput) {
        ProgressiveMediaPeriod progressiveMediaPeriod = (ProgressiveMediaPeriod) extractorOutput;
        this.extractorOutput = progressiveMediaPeriod;
        TrackOutput track = progressiveMediaPeriod.track(0, 1);
        this.realTrackOutput = track;
        this.currentTrackOutput = track;
        progressiveMediaPeriod.endTracks();
    }

    public final int peekNextSampleSize(DefaultExtractorInput defaultExtractorInput) {
        boolean z;
        defaultExtractorInput.peekBufferPosition = 0;
        byte[] bArr = this.scratch;
        defaultExtractorInput.peekFully(bArr, 0, 1, false);
        byte b = bArr[0];
        if ((b & 131) > 0) {
            throw ParserException.createForMalformedContainer(null, "Invalid padding bits for frame header " + ((int) b));
        }
        int i = (b >> 3) & 15;
        if (i >= 0 && i <= 15 && (((z = this.isWideBand) && (i < 10 || i > 13)) || (!z && (i < 12 || i > 14)))) {
            return z ? frameSizeBytesByTypeWb[i] : frameSizeBytesByTypeNb[i];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.isWideBand ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw ParserException.createForMalformedContainer(null, sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0178  */
    @Override // androidx.media3.extractor.Extractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int read(ExtractorInput extractorInput, PositionHolder positionHolder) {
        int i;
        int i2;
        Log.checkStateNotNull(this.realTrackOutput);
        int i3 = Util.SDK_INT;
        if (((DefaultExtractorInput) extractorInput).position == 0 && !readAmrHeader((DefaultExtractorInput) extractorInput)) {
            throw ParserException.createForMalformedContainer(null, "Could not find AMR header.");
        }
        if (!this.hasOutputFormat) {
            this.hasOutputFormat = true;
            boolean z = this.isWideBand;
            String str = z ? "audio/amr-wb" : "audio/3gpp";
            int i4 = z ? 16000 : 8000;
            int i5 = z ? frameSizeBytesByTypeWb[8] : frameSizeBytesByTypeNb[7];
            TrackOutput trackOutput = this.currentTrackOutput;
            Format.Builder builder = new Format.Builder();
            builder.sampleMimeType = MimeTypes.normalizeMimeType(str);
            builder.maxInputSize = i5;
            builder.channelCount = 1;
            builder.sampleRate = i4;
            trackOutput.format(new Format(builder));
        }
        if (this.currentSampleBytesRemaining == 0) {
            try {
                int peekNextSampleSize = peekNextSampleSize((DefaultExtractorInput) extractorInput);
                this.currentSampleSize = peekNextSampleSize;
                this.currentSampleBytesRemaining = peekNextSampleSize;
                if (this.firstSampleSize == -1) {
                    this.firstSamplePosition = ((DefaultExtractorInput) extractorInput).position;
                    this.firstSampleSize = peekNextSampleSize;
                }
                if (this.firstSampleSize == peekNextSampleSize) {
                    this.numSamplesWithSameSize++;
                }
                SeekMap seekMap = this.seekMap;
                if (seekMap instanceof IndexSeekMap) {
                    IndexSeekMap indexSeekMap = (IndexSeekMap) seekMap;
                    long j = this.timeOffsetUs + this.currentSampleTimeUs + 20000;
                    long j2 = ((DefaultExtractorInput) extractorInput).position + peekNextSampleSize;
                    LongArray longArray = indexSeekMap.timesUs;
                    int i6 = longArray.size;
                    if (i6 == 0 || j - longArray.get(i6 - 1) >= 100000) {
                        indexSeekMap.addSeekPoint(j, j2);
                    }
                    if (this.isSeekInProgress && Math.abs(this.seekTimeUs - j) < 20000) {
                        this.isSeekInProgress = false;
                        this.currentTrackOutput = this.realTrackOutput;
                    }
                }
            } catch (EOFException unused) {
            }
        }
        int sampleData = this.currentTrackOutput.sampleData((DataReader) extractorInput, this.currentSampleBytesRemaining, true);
        if (sampleData != -1) {
            int i7 = this.currentSampleBytesRemaining - sampleData;
            this.currentSampleBytesRemaining = i7;
            if (i7 <= 0) {
                this.currentTrackOutput.sampleMetadata(this.timeOffsetUs + this.currentSampleTimeUs, 1, this.currentSampleSize, 0, null);
                this.currentSampleTimeUs += 20000;
            }
            i = 0;
            DefaultExtractorInput defaultExtractorInput = (DefaultExtractorInput) extractorInput;
            if (this.seekMap == null) {
                int i8 = this.flags;
                if ((i8 & 4) != 0) {
                    this.seekMap = new IndexSeekMap(-9223372036854775807L, new long[]{this.firstSamplePosition}, new long[]{0});
                } else if ((i8 & 1) == 0 || !((i2 = this.firstSampleSize) == -1 || i2 == this.currentSampleSize)) {
                    this.seekMap = new SeekMap.Unseekable(-9223372036854775807L);
                } else if (this.numSamplesWithSameSize >= 20 || i == -1) {
                    this.seekMap = new ConstantBitrateSeekMap(defaultExtractorInput.streamLength, this.firstSamplePosition, (int) ((i2 * 8000000) / 20000), i2, (i8 & 2) != 0);
                }
                SeekMap seekMap2 = this.seekMap;
                if (seekMap2 != null) {
                    this.extractorOutput.seekMap(seekMap2);
                }
            }
            if (i == -1) {
                SeekMap seekMap3 = this.seekMap;
                if (seekMap3 instanceof IndexSeekMap) {
                    ((IndexSeekMap) seekMap3).durationUs = this.timeOffsetUs + this.currentSampleTimeUs;
                    this.extractorOutput.seekMap(seekMap3);
                }
            }
            return i;
        }
        i = -1;
        DefaultExtractorInput defaultExtractorInput2 = (DefaultExtractorInput) extractorInput;
        if (this.seekMap == null) {
        }
        if (i == -1) {
        }
        return i;
    }

    public final boolean readAmrHeader(DefaultExtractorInput defaultExtractorInput) {
        defaultExtractorInput.peekBufferPosition = 0;
        byte[] bArr = amrSignatureNb;
        byte[] bArr2 = new byte[bArr.length];
        defaultExtractorInput.peekFully(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.isWideBand = false;
            defaultExtractorInput.skipFully(bArr.length);
            return true;
        }
        defaultExtractorInput.peekBufferPosition = 0;
        byte[] bArr3 = amrSignatureWb;
        byte[] bArr4 = new byte[bArr3.length];
        defaultExtractorInput.peekFully(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.isWideBand = true;
        defaultExtractorInput.skipFully(bArr3.length);
        return true;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void release() {
    }

    @Override // androidx.media3.extractor.Extractor
    public final void seek(long j, long j2) {
        this.currentSampleTimeUs = 0L;
        this.currentSampleSize = 0;
        this.currentSampleBytesRemaining = 0;
        this.seekTimeUs = j2;
        SeekMap seekMap = this.seekMap;
        if (!(seekMap instanceof IndexSeekMap)) {
            if (j == 0 || !(seekMap instanceof ConstantBitrateSeekMap)) {
                this.timeOffsetUs = 0L;
                return;
            } else {
                this.timeOffsetUs = (Math.max(0L, j - ((ConstantBitrateSeekMap) seekMap).firstFrameBytePosition) * 8000000) / r7.bitrate;
                return;
            }
        }
        IndexSeekMap indexSeekMap = (IndexSeekMap) seekMap;
        LongArray longArray = indexSeekMap.timesUs;
        long j3 = longArray.size == 0 ? -9223372036854775807L : longArray.get(Util.binarySearchFloor(indexSeekMap.positions, j));
        this.timeOffsetUs = j3;
        if (Math.abs(this.seekTimeUs - j3) < 20000) {
            return;
        }
        this.isSeekInProgress = true;
        this.currentTrackOutput = this.skippingTrackOutput;
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean sniff(ExtractorInput extractorInput) {
        return readAmrHeader((DefaultExtractorInput) extractorInput);
    }
}
