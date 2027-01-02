package androidx.media3.extractor.ts;

import android.util.SparseArray;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.exoplayer.source.ProgressiveMediaPeriod;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.VorbisBitArray;
import androidx.media3.extractor.ts.TsPayloadReader;
import coil.memory.RealStrongMemoryCache;
import okio.Path;

/* loaded from: classes.dex */
public final class PsExtractor implements Extractor {
    public boolean foundAllTracks;
    public boolean foundAudioTrack;
    public boolean foundVideoTrack;
    public boolean hasOutputSeekMap;
    public long lastTrackPosition;
    public ProgressiveMediaPeriod output;
    public PsBinarySearchSeeker psBinarySearchSeeker;
    public final TimestampAdjuster timestampAdjuster = new TimestampAdjuster(0);
    public final ParsableByteArray psPacketBuffer = new ParsableByteArray(4096);
    public final SparseArray psPayloadReaders = new SparseArray();
    public final PsDurationReader durationReader = new PsDurationReader(0);

    public final class PesReader {
        public boolean dtsFlag;
        public final ElementaryStreamReader pesPayloadReader;
        public final VorbisBitArray pesScratch = new VorbisBitArray(64, new byte[64]);
        public boolean ptsFlag;
        public boolean seenFirstDts;
        public long timeUs;
        public final TimestampAdjuster timestampAdjuster;

        public PesReader(ElementaryStreamReader elementaryStreamReader, TimestampAdjuster timestampAdjuster) {
            this.pesPayloadReader = elementaryStreamReader;
            this.timestampAdjuster = timestampAdjuster;
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final void init(ExtractorOutput extractorOutput) {
        this.output = (ProgressiveMediaPeriod) extractorOutput;
    }

    @Override // androidx.media3.extractor.Extractor
    public final int read(ExtractorInput extractorInput, PositionHolder positionHolder) {
        int i;
        long j;
        ParsableByteArray parsableByteArray;
        ElementaryStreamReader elementaryStreamReader;
        long j2;
        long j3;
        Log.checkStateNotNull(this.output);
        long j4 = ((DefaultExtractorInput) extractorInput).streamLength;
        int i2 = (j4 > (-1L) ? 1 : (j4 == (-1L) ? 0 : -1));
        int i3 = 1;
        PsDurationReader psDurationReader = this.durationReader;
        if (i2 != 0 && !psDurationReader.isDurationRead) {
            boolean z = psDurationReader.isLastScrValueRead;
            ParsableByteArray parsableByteArray2 = psDurationReader.packetBuffer;
            if (!z) {
                DefaultExtractorInput defaultExtractorInput = (DefaultExtractorInput) extractorInput;
                long j5 = defaultExtractorInput.streamLength;
                int min = (int) Math.min(20000L, j5);
                long j6 = j5 - min;
                if (defaultExtractorInput.position != j6) {
                    positionHolder.position = j6;
                } else {
                    parsableByteArray2.reset(min);
                    defaultExtractorInput.peekBufferPosition = 0;
                    defaultExtractorInput.peekFully(parsableByteArray2.data, 0, min, false);
                    int i4 = parsableByteArray2.position;
                    int i5 = parsableByteArray2.limit - 4;
                    while (true) {
                        if (i5 < i4) {
                            j3 = -9223372036854775807L;
                            break;
                        }
                        if (PsDurationReader.peekIntAtPosition(i5, parsableByteArray2.data) == 442) {
                            parsableByteArray2.setPosition(i5 + 4);
                            j3 = PsDurationReader.readScrValueFromPack(parsableByteArray2);
                            if (j3 != -9223372036854775807L) {
                                break;
                            }
                        }
                        i5--;
                    }
                    psDurationReader.lastScrValue = j3;
                    psDurationReader.isLastScrValueRead = true;
                    i3 = 0;
                }
            } else {
                if (psDurationReader.lastScrValue == -9223372036854775807L) {
                    psDurationReader.finishReadDuration((DefaultExtractorInput) extractorInput);
                    return 0;
                }
                if (psDurationReader.isFirstScrValueRead) {
                    long j7 = psDurationReader.firstScrValue;
                    if (j7 == -9223372036854775807L) {
                        psDurationReader.finishReadDuration((DefaultExtractorInput) extractorInput);
                        return 0;
                    }
                    TimestampAdjuster timestampAdjuster = psDurationReader.scrTimestampAdjuster;
                    psDurationReader.durationUs = timestampAdjuster.adjustTsTimestampGreaterThanPreviousTimestamp(psDurationReader.lastScrValue) - timestampAdjuster.adjustTsTimestamp(j7);
                    psDurationReader.finishReadDuration((DefaultExtractorInput) extractorInput);
                    return 0;
                }
                DefaultExtractorInput defaultExtractorInput2 = (DefaultExtractorInput) extractorInput;
                int min2 = (int) Math.min(20000L, defaultExtractorInput2.streamLength);
                long j8 = 0;
                if (defaultExtractorInput2.position != j8) {
                    positionHolder.position = j8;
                } else {
                    parsableByteArray2.reset(min2);
                    defaultExtractorInput2.peekBufferPosition = 0;
                    defaultExtractorInput2.peekFully(parsableByteArray2.data, 0, min2, false);
                    int i6 = parsableByteArray2.position;
                    int i7 = parsableByteArray2.limit;
                    while (true) {
                        if (i6 >= i7 - 3) {
                            j2 = -9223372036854775807L;
                            break;
                        }
                        if (PsDurationReader.peekIntAtPosition(i6, parsableByteArray2.data) == 442) {
                            parsableByteArray2.setPosition(i6 + 4);
                            j2 = PsDurationReader.readScrValueFromPack(parsableByteArray2);
                            if (j2 != -9223372036854775807L) {
                                break;
                            }
                        }
                        i6++;
                    }
                    psDurationReader.firstScrValue = j2;
                    psDurationReader.isFirstScrValueRead = true;
                    i3 = 0;
                }
            }
            return i3;
        }
        if (this.hasOutputSeekMap) {
            i = i2;
            j = j4;
        } else {
            this.hasOutputSeekMap = true;
            long j9 = psDurationReader.durationUs;
            if (j9 != -9223372036854775807L) {
                i = i2;
                j = j4;
                PsBinarySearchSeeker psBinarySearchSeeker = new PsBinarySearchSeeker(new Path.Companion(4), new RealStrongMemoryCache(psDurationReader.scrTimestampAdjuster), j9, j9 + 1, 0L, j4, 188L, 1000);
                this.psBinarySearchSeeker = psBinarySearchSeeker;
                this.output.seekMap(psBinarySearchSeeker.seekMap);
            } else {
                i = i2;
                j = j4;
                this.output.seekMap(new SeekMap.Unseekable(j9));
            }
        }
        PsBinarySearchSeeker psBinarySearchSeeker2 = this.psBinarySearchSeeker;
        if (psBinarySearchSeeker2 != null && psBinarySearchSeeker2.seekOperationParams != null) {
            return psBinarySearchSeeker2.handlePendingSeek((DefaultExtractorInput) extractorInput, positionHolder);
        }
        DefaultExtractorInput defaultExtractorInput3 = (DefaultExtractorInput) extractorInput;
        defaultExtractorInput3.peekBufferPosition = 0;
        long peekPosition = i != 0 ? j - defaultExtractorInput3.getPeekPosition() : -1L;
        if (peekPosition != -1 && peekPosition < 4) {
            return -1;
        }
        ParsableByteArray parsableByteArray3 = this.psPacketBuffer;
        if (!defaultExtractorInput3.peekFully(parsableByteArray3.data, 0, 4, true)) {
            return -1;
        }
        parsableByteArray3.setPosition(0);
        int readInt = parsableByteArray3.readInt();
        if (readInt == 441) {
            return -1;
        }
        if (readInt == 442) {
            defaultExtractorInput3.peekFully(parsableByteArray3.data, 0, 10, false);
            parsableByteArray3.setPosition(9);
            defaultExtractorInput3.skipFully((parsableByteArray3.readUnsignedByte() & 7) + 14);
            return 0;
        }
        if (readInt == 443) {
            defaultExtractorInput3.peekFully(parsableByteArray3.data, 0, 2, false);
            parsableByteArray3.setPosition(0);
            defaultExtractorInput3.skipFully(parsableByteArray3.readUnsignedShort() + 6);
            return 0;
        }
        if (((readInt & (-256)) >> 8) != 1) {
            defaultExtractorInput3.skipFully(1);
            return 0;
        }
        int i8 = readInt & 255;
        SparseArray sparseArray = this.psPayloadReaders;
        PesReader pesReader = (PesReader) sparseArray.get(i8);
        if (!this.foundAllTracks) {
            if (pesReader == null) {
                if (i8 == 189) {
                    elementaryStreamReader = new Ac3Reader();
                    this.foundAudioTrack = true;
                    this.lastTrackPosition = defaultExtractorInput3.position;
                } else if ((readInt & 224) == 192) {
                    elementaryStreamReader = new MpegAudioReader(null, 0);
                    this.foundAudioTrack = true;
                    this.lastTrackPosition = defaultExtractorInput3.position;
                } else if ((readInt & 240) == 224) {
                    elementaryStreamReader = new H262Reader(null);
                    this.foundVideoTrack = true;
                    this.lastTrackPosition = defaultExtractorInput3.position;
                } else {
                    elementaryStreamReader = null;
                }
                if (elementaryStreamReader != null) {
                    elementaryStreamReader.createTracks(this.output, new TsPayloadReader.TrackIdGenerator(i8, 256));
                    pesReader = new PesReader(elementaryStreamReader, this.timestampAdjuster);
                    sparseArray.put(i8, pesReader);
                }
            }
            if (defaultExtractorInput3.position > ((this.foundAudioTrack && this.foundVideoTrack) ? this.lastTrackPosition + 8192 : 1048576L)) {
                this.foundAllTracks = true;
                this.output.endTracks();
            }
        }
        defaultExtractorInput3.peekFully(parsableByteArray3.data, 0, 2, false);
        parsableByteArray3.setPosition(0);
        int readUnsignedShort = parsableByteArray3.readUnsignedShort() + 6;
        if (pesReader == null) {
            defaultExtractorInput3.skipFully(readUnsignedShort);
            return 0;
        }
        parsableByteArray3.reset(readUnsignedShort);
        defaultExtractorInput3.readFully(parsableByteArray3.data, 0, readUnsignedShort, false);
        parsableByteArray3.setPosition(6);
        VorbisBitArray vorbisBitArray = pesReader.pesScratch;
        parsableByteArray3.readBytes(vorbisBitArray.data, 0, 3);
        vorbisBitArray.setPosition(0);
        vorbisBitArray.skipBits(8);
        pesReader.ptsFlag = vorbisBitArray.readBit();
        pesReader.dtsFlag = vorbisBitArray.readBit();
        vorbisBitArray.skipBits(6);
        parsableByteArray3.readBytes(vorbisBitArray.data, 0, vorbisBitArray.readBits(8));
        vorbisBitArray.setPosition(0);
        pesReader.timeUs = 0L;
        if (pesReader.ptsFlag) {
            vorbisBitArray.skipBits(4);
            vorbisBitArray.skipBits(1);
            vorbisBitArray.skipBits(1);
            long readBits = (vorbisBitArray.readBits(3) << 30) | (vorbisBitArray.readBits(15) << 15) | vorbisBitArray.readBits(15);
            vorbisBitArray.skipBits(1);
            boolean z2 = pesReader.seenFirstDts;
            TimestampAdjuster timestampAdjuster2 = pesReader.timestampAdjuster;
            if (z2 || !pesReader.dtsFlag) {
                parsableByteArray = parsableByteArray3;
            } else {
                vorbisBitArray.skipBits(4);
                vorbisBitArray.skipBits(1);
                parsableByteArray = parsableByteArray3;
                vorbisBitArray.skipBits(1);
                vorbisBitArray.skipBits(1);
                timestampAdjuster2.adjustTsTimestamp((vorbisBitArray.readBits(3) << 30) | (vorbisBitArray.readBits(15) << 15) | vorbisBitArray.readBits(15));
                pesReader.seenFirstDts = true;
            }
            pesReader.timeUs = timestampAdjuster2.adjustTsTimestamp(readBits);
        } else {
            parsableByteArray = parsableByteArray3;
        }
        long j10 = pesReader.timeUs;
        ElementaryStreamReader elementaryStreamReader2 = pesReader.pesPayloadReader;
        elementaryStreamReader2.packetStarted(j10, 4);
        elementaryStreamReader2.consume(parsableByteArray);
        elementaryStreamReader2.packetFinished(false);
        parsableByteArray.setLimit(parsableByteArray.data.length);
        return 0;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void release() {
    }

    @Override // androidx.media3.extractor.Extractor
    public final void seek(long j, long j2) {
        long j3;
        TimestampAdjuster timestampAdjuster = this.timestampAdjuster;
        synchronized (timestampAdjuster) {
            j3 = timestampAdjuster.timestampOffsetUs;
        }
        boolean z = j3 == -9223372036854775807L;
        if (!z) {
            long firstSampleTimestampUs = timestampAdjuster.getFirstSampleTimestampUs();
            z = (firstSampleTimestampUs == -9223372036854775807L || firstSampleTimestampUs == 0 || firstSampleTimestampUs == j2) ? false : true;
        }
        if (z) {
            timestampAdjuster.reset(j2);
        }
        PsBinarySearchSeeker psBinarySearchSeeker = this.psBinarySearchSeeker;
        if (psBinarySearchSeeker != null) {
            psBinarySearchSeeker.setSeekTargetUs(j2);
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.psPayloadReaders;
            if (i >= sparseArray.size()) {
                return;
            }
            PesReader pesReader = (PesReader) sparseArray.valueAt(i);
            pesReader.seenFirstDts = false;
            pesReader.pesPayloadReader.seek();
            i++;
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean sniff(ExtractorInput extractorInput) {
        byte[] bArr = new byte[14];
        DefaultExtractorInput defaultExtractorInput = (DefaultExtractorInput) extractorInput;
        defaultExtractorInput.peekFully(bArr, 0, 14, false);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        defaultExtractorInput.advancePeekPosition(bArr[13] & 7, false);
        defaultExtractorInput.peekFully(bArr, 0, 3, false);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }
}
