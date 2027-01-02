package androidx.media3.extractor.ts;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.exoplayer.source.ProgressiveMediaPeriod;
import androidx.media3.extractor.ConstantBitrateSeekMap;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.VorbisBitArray;
import androidx.media3.extractor.ts.TsPayloadReader;
import java.io.EOFException;

/* loaded from: classes.dex */
public final class AdtsExtractor implements Extractor {
    public ProgressiveMediaPeriod extractorOutput;
    public long firstSampleTimestampUs;
    public final int flags;
    public boolean hasCalculatedAverageFrameSize;
    public boolean hasOutputSeekMap;
    public final ParsableByteArray scratch;
    public final VorbisBitArray scratchBits;
    public boolean startedPacket;
    public final AdtsReader reader = new AdtsReader(0, null, true);
    public final ParsableByteArray packetBuffer = new ParsableByteArray(2048);
    public int averageFrameSize = -1;
    public long firstFramePosition = -1;

    public AdtsExtractor(int i) {
        this.flags = i;
        ParsableByteArray parsableByteArray = new ParsableByteArray(10);
        this.scratch = parsableByteArray;
        byte[] bArr = parsableByteArray.data;
        this.scratchBits = new VorbisBitArray(bArr.length, bArr);
    }

    @Override // androidx.media3.extractor.Extractor
    public final void init(ExtractorOutput extractorOutput) {
        this.extractorOutput = (ProgressiveMediaPeriod) extractorOutput;
        this.reader.createTracks(extractorOutput, new TsPayloadReader.TrackIdGenerator(0, 1));
        ((ProgressiveMediaPeriod) extractorOutput).endTracks();
    }

    public final int peekId3Header(DefaultExtractorInput defaultExtractorInput) {
        int i = 0;
        while (true) {
            ParsableByteArray parsableByteArray = this.scratch;
            defaultExtractorInput.peekFully(parsableByteArray.data, 0, 10, false);
            parsableByteArray.setPosition(0);
            if (parsableByteArray.readUnsignedInt24() != 4801587) {
                break;
            }
            parsableByteArray.skipBytes(3);
            int readSynchSafeInt = parsableByteArray.readSynchSafeInt();
            i += readSynchSafeInt + 10;
            defaultExtractorInput.advancePeekPosition(readSynchSafeInt, false);
        }
        defaultExtractorInput.peekBufferPosition = 0;
        defaultExtractorInput.advancePeekPosition(i, false);
        if (this.firstFramePosition == -1) {
            this.firstFramePosition = i;
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0120 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c6  */
    @Override // androidx.media3.extractor.Extractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int read(ExtractorInput extractorInput, PositionHolder positionHolder) {
        DefaultExtractorInput defaultExtractorInput;
        long j;
        int i;
        Log.checkStateNotNull(this.extractorOutput);
        long j2 = ((DefaultExtractorInput) extractorInput).streamLength;
        int i2 = this.flags;
        int i3 = i2 & 2;
        int i4 = 0;
        boolean z = 1;
        if (i3 != 0 || ((i2 & 1) != 0 && j2 != -1)) {
            VorbisBitArray vorbisBitArray = this.scratchBits;
            ParsableByteArray parsableByteArray = this.scratch;
            if (!this.hasCalculatedAverageFrameSize) {
                this.averageFrameSize = -1;
                defaultExtractorInput = (DefaultExtractorInput) extractorInput;
                defaultExtractorInput.peekBufferPosition = 0;
                j = 0;
                if (defaultExtractorInput.position == 0) {
                    peekId3Header(defaultExtractorInput);
                }
                i = 0;
                while (true) {
                    try {
                        DefaultExtractorInput defaultExtractorInput2 = (DefaultExtractorInput) extractorInput;
                        if (!defaultExtractorInput2.peekFully(parsableByteArray.data, i4, 2, z)) {
                            break;
                        }
                        parsableByteArray.setPosition(i4);
                        if (((parsableByteArray.readUnsignedShort() & 65526) == 65520 ? z : i4) == 0) {
                            i = i4;
                            break;
                        }
                        if (!defaultExtractorInput2.peekFully(parsableByteArray.data, i4, 4, z)) {
                            break;
                        }
                        vorbisBitArray.setPosition(14);
                        int readBits = vorbisBitArray.readBits(13);
                        if (readBits <= 6) {
                            this.hasCalculatedAverageFrameSize = z;
                            throw ParserException.createForMalformedContainer(null, "Malformed ADTS stream");
                        }
                        j += readBits;
                        i++;
                        if (i != 1000 && defaultExtractorInput2.advancePeekPosition(readBits - 6, true)) {
                            z = 1;
                            i4 = 0;
                        }
                    } catch (EOFException unused) {
                    }
                }
            }
        }
        int i5 = -1;
        ParsableByteArray parsableByteArray2 = this.packetBuffer;
        int read = ((DefaultExtractorInput) extractorInput).read(parsableByteArray2.data, 0, 2048);
        boolean z2 = read != i5;
        boolean z3 = this.hasOutputSeekMap;
        AdtsReader adtsReader = this.reader;
        if (!z3) {
            boolean z4 = (i2 & 1) != 0 && this.averageFrameSize > 0;
            if (!z4 || adtsReader.sampleDurationUs != -9223372036854775807L || z2) {
                if (z4) {
                    long j3 = adtsReader.sampleDurationUs;
                    if (j3 != -9223372036854775807L) {
                        ProgressiveMediaPeriod progressiveMediaPeriod = this.extractorOutput;
                        boolean z5 = i3 != 0;
                        int i6 = this.averageFrameSize;
                        progressiveMediaPeriod.seekMap(new ConstantBitrateSeekMap(j2, this.firstFramePosition, (int) ((i6 * 8000000) / j3), i6, z5));
                        this.hasOutputSeekMap = true;
                    }
                }
                this.extractorOutput.seekMap(new SeekMap.Unseekable(-9223372036854775807L));
                this.hasOutputSeekMap = true;
            }
        }
        if (!z2) {
            return -1;
        }
        parsableByteArray2.setPosition(0);
        parsableByteArray2.setLimit(read);
        if (!this.startedPacket) {
            adtsReader.timeUs = this.firstSampleTimestampUs;
            this.startedPacket = true;
        }
        adtsReader.consume(parsableByteArray2);
        return 0;
        defaultExtractorInput.peekBufferPosition = 0;
        if (i > 0) {
            this.averageFrameSize = (int) (j / i);
            i5 = -1;
        } else {
            i5 = -1;
            this.averageFrameSize = -1;
        }
        this.hasCalculatedAverageFrameSize = true;
        ParsableByteArray parsableByteArray22 = this.packetBuffer;
        int read2 = ((DefaultExtractorInput) extractorInput).read(parsableByteArray22.data, 0, 2048);
        if (read2 != i5) {
        }
        boolean z32 = this.hasOutputSeekMap;
        AdtsReader adtsReader2 = this.reader;
        if (!z32) {
        }
        if (!z2) {
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final void release() {
    }

    @Override // androidx.media3.extractor.Extractor
    public final void seek(long j, long j2) {
        this.startedPacket = false;
        this.reader.seek();
        this.firstSampleTimestampUs = j2;
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean sniff(ExtractorInput extractorInput) {
        DefaultExtractorInput defaultExtractorInput = (DefaultExtractorInput) extractorInput;
        int peekId3Header = peekId3Header(defaultExtractorInput);
        int i = peekId3Header;
        int i2 = 0;
        int i3 = 0;
        do {
            ParsableByteArray parsableByteArray = this.scratch;
            defaultExtractorInput.peekFully(parsableByteArray.data, 0, 2, false);
            parsableByteArray.setPosition(0);
            if ((parsableByteArray.readUnsignedShort() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                defaultExtractorInput.peekFully(parsableByteArray.data, 0, 4, false);
                VorbisBitArray vorbisBitArray = this.scratchBits;
                vorbisBitArray.setPosition(14);
                int readBits = vorbisBitArray.readBits(13);
                if (readBits <= 6) {
                    i++;
                    defaultExtractorInput.peekBufferPosition = 0;
                    defaultExtractorInput.advancePeekPosition(i, false);
                } else {
                    defaultExtractorInput.advancePeekPosition(readBits - 6, false);
                    i3 += readBits;
                }
            } else {
                i++;
                defaultExtractorInput.peekBufferPosition = 0;
                defaultExtractorInput.advancePeekPosition(i, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i - peekId3Header < 8192);
        return false;
    }
}
