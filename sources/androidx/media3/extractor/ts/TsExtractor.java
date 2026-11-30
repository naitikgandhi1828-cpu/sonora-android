package androidx.media3.extractor.ts;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.text.SubtitleParser;
import coil.ImageLoader$Builder;
import coil.memory.RealStrongMemoryCache;
import com.google.common.base.Splitter;
import java.util.Collections;
import java.util.List;
import okio.Path;

/* loaded from: classes.dex */
public final class TsExtractor implements Extractor {
    public final SparseIntArray continuityCounters;
    public final PsDurationReader durationReader;
    public final int extractorFlags;
    public boolean hasOutputSeekMap;
    public ExtractorOutput output;
    public final ViewModelProvider payloadReaderFactory;
    public int pcrPid;
    public boolean pendingSeekToStart;
    public int remainingPmts;
    public final SubtitleParser.Factory subtitleParserFactory;
    public final List timestampAdjusters;
    public final SparseBooleanArray trackIds;
    public final SparseBooleanArray trackPids;
    public boolean tracksEnded;
    public PsBinarySearchSeeker tsBinarySearchSeeker;
    public final ParsableByteArray tsPacketBuffer = new ParsableByteArray(0, new byte[9400]);
    public final SparseArray tsPayloadReaders;

    public TsExtractor(int i, SubtitleParser.Factory factory, TimestampAdjuster timestampAdjuster, ViewModelProvider viewModelProvider) {
        this.payloadReaderFactory = viewModelProvider;
        this.extractorFlags = i;
        this.subtitleParserFactory = factory;
        this.timestampAdjusters = Collections.singletonList(timestampAdjuster);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.trackIds = sparseBooleanArray;
        this.trackPids = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.tsPayloadReaders = sparseArray;
        this.continuityCounters = new SparseIntArray();
        this.durationReader = new PsDurationReader(1);
        this.output = ExtractorOutput.PLACEHOLDER;
        this.pcrPid = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i2 = 0; i2 < size; i2++) {
            sparseArray.put(sparseArray2.keyAt(i2), (TsPayloadReader) sparseArray2.valueAt(i2));
        }
        sparseArray.put(0, new SectionReader(new RealStrongMemoryCache(this)));
    }

    @Override // androidx.media3.extractor.Extractor
    public final void init(ExtractorOutput extractorOutput) {
        if ((this.extractorFlags & 1) == 0) {
            extractorOutput = new ImageLoader$Builder(extractorOutput, this.subtitleParserFactory);
        }
        this.output = extractorOutput;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v3 */
    @Override // androidx.media3.extractor.Extractor
    public final int read(ExtractorInput extractorInput, PositionHolder positionHolder) {
        ?? r3;
        ?? r2;
        long j;
        boolean z;
        long j2 = ((DefaultExtractorInput) extractorInput).streamLength;
        if (this.tracksEnded) {
            long j3 = -9223372036854775807L;
            PsDurationReader psDurationReader = this.durationReader;
            if (j2 != -1 && !psDurationReader.isDurationRead) {
                int i = this.pcrPid;
                if (i <= 0) {
                    psDurationReader.finishReadDuration((DefaultExtractorInput) extractorInput);
                    return 0;
                }
                boolean z2 = psDurationReader.isLastScrValueRead;
                ParsableByteArray parsableByteArray = psDurationReader.packetBuffer;
                if (!z2) {
                    DefaultExtractorInput defaultExtractorInput = (DefaultExtractorInput) extractorInput;
                    long j4 = defaultExtractorInput.streamLength;
                    int min = (int) Math.min(112800, j4);
                    long j5 = j4 - min;
                    if (defaultExtractorInput.position == j5) {
                        parsableByteArray.reset(min);
                        defaultExtractorInput.peekBufferPosition = 0;
                        defaultExtractorInput.peekFully(parsableByteArray.data, 0, min, false);
                        int i2 = parsableByteArray.position;
                        int i3 = parsableByteArray.limit;
                        int i4 = i3 - 188;
                        while (true) {
                            if (i4 < i2) {
                                break;
                            }
                            byte[] bArr = parsableByteArray.data;
                            int i5 = -4;
                            int i6 = 0;
                            while (true) {
                                if (i5 > 4) {
                                    break;
                                }
                                int i7 = (i5 * 188) + i4;
                                if (i7 < i2 || i7 >= i3 || bArr[i7] != 71) {
                                    i6 = 0;
                                } else {
                                    i6++;
                                    if (i6 == 5) {
                                        long readPcrFromPacket = TsUtil.readPcrFromPacket(parsableByteArray, i4, i);
                                        if (readPcrFromPacket != -9223372036854775807L) {
                                            j3 = readPcrFromPacket;
                                            break;
                                        }
                                    }
                                }
                                i5++;
                            }
                            i4--;
                        }
                        psDurationReader.lastScrValue = j3;
                        psDurationReader.isLastScrValueRead = true;
                        return 0;
                    }
                    positionHolder.position = j5;
                } else {
                    if (psDurationReader.lastScrValue == -9223372036854775807L) {
                        psDurationReader.finishReadDuration((DefaultExtractorInput) extractorInput);
                        return 0;
                    }
                    if (psDurationReader.isFirstScrValueRead) {
                        long j6 = psDurationReader.firstScrValue;
                        if (j6 == -9223372036854775807L) {
                            psDurationReader.finishReadDuration((DefaultExtractorInput) extractorInput);
                            return 0;
                        }
                        TimestampAdjuster timestampAdjuster = psDurationReader.scrTimestampAdjuster;
                        psDurationReader.durationUs = timestampAdjuster.adjustTsTimestampGreaterThanPreviousTimestamp(psDurationReader.lastScrValue) - timestampAdjuster.adjustTsTimestamp(j6);
                        psDurationReader.finishReadDuration((DefaultExtractorInput) extractorInput);
                        return 0;
                    }
                    DefaultExtractorInput defaultExtractorInput2 = (DefaultExtractorInput) extractorInput;
                    int min2 = (int) Math.min(112800, defaultExtractorInput2.streamLength);
                    long j7 = 0;
                    if (defaultExtractorInput2.position == j7) {
                        parsableByteArray.reset(min2);
                        defaultExtractorInput2.peekBufferPosition = 0;
                        defaultExtractorInput2.peekFully(parsableByteArray.data, 0, min2, false);
                        int i8 = parsableByteArray.position;
                        int i9 = parsableByteArray.limit;
                        while (true) {
                            if (i8 >= i9) {
                                break;
                            }
                            if (parsableByteArray.data[i8] == 71) {
                                long readPcrFromPacket2 = TsUtil.readPcrFromPacket(parsableByteArray, i8, i);
                                if (readPcrFromPacket2 != -9223372036854775807L) {
                                    j3 = readPcrFromPacket2;
                                    break;
                                }
                            }
                            i8++;
                        }
                        psDurationReader.firstScrValue = j3;
                        psDurationReader.isFirstScrValueRead = true;
                        return 0;
                    }
                    positionHolder.position = j7;
                }
                return 1;
            }
            if (this.hasOutputSeekMap) {
                j = j2;
            } else {
                this.hasOutputSeekMap = true;
                long j8 = psDurationReader.durationUs;
                if (j8 != -9223372036854775807L) {
                    j = j2;
                    PsBinarySearchSeeker psBinarySearchSeeker = new PsBinarySearchSeeker(new Path.Companion(4), new Splitter(this.pcrPid, psDurationReader.scrTimestampAdjuster), j8, j8 + 1, 0L, j2, 188L, 940);
                    this.tsBinarySearchSeeker = psBinarySearchSeeker;
                    this.output.seekMap(psBinarySearchSeeker.seekMap);
                } else {
                    j = j2;
                    this.output.seekMap(new SeekMap.Unseekable(j8));
                }
            }
            if (this.pendingSeekToStart) {
                z = false;
                this.pendingSeekToStart = false;
                seek(0L, 0L);
                if (((DefaultExtractorInput) extractorInput).position != 0) {
                    positionHolder.position = 0L;
                    return 1;
                }
            } else {
                z = false;
            }
            r3 = 1;
            r3 = 1;
            PsBinarySearchSeeker psBinarySearchSeeker2 = this.tsBinarySearchSeeker;
            r2 = z;
            if (psBinarySearchSeeker2 != null) {
                r2 = z;
                if (psBinarySearchSeeker2.seekOperationParams != null) {
                    return psBinarySearchSeeker2.handlePendingSeek((DefaultExtractorInput) extractorInput, positionHolder);
                }
            }
        } else {
            r3 = 1;
            r2 = 0;
            j = j2;
        }
        ParsableByteArray parsableByteArray2 = this.tsPacketBuffer;
        byte[] bArr2 = parsableByteArray2.data;
        if (9400 - parsableByteArray2.position < 188) {
            int bytesLeft = parsableByteArray2.bytesLeft();
            if (bytesLeft > 0) {
                System.arraycopy(bArr2, parsableByteArray2.position, bArr2, r2, bytesLeft);
            }
            parsableByteArray2.reset(bytesLeft, bArr2);
        }
        while (true) {
            int bytesLeft2 = parsableByteArray2.bytesLeft();
            SparseArray sparseArray = this.tsPayloadReaders;
            if (bytesLeft2 >= 188) {
                int i10 = parsableByteArray2.position;
                int i11 = parsableByteArray2.limit;
                byte[] bArr3 = parsableByteArray2.data;
                while (i10 < i11 && bArr3[i10] != 71) {
                    i10++;
                }
                parsableByteArray2.setPosition(i10);
                int i12 = i10 + 188;
                int i13 = parsableByteArray2.limit;
                if (i12 > i13) {
                    return r2;
                }
                int readInt = parsableByteArray2.readInt();
                if ((8388608 & readInt) != 0) {
                    parsableByteArray2.setPosition(i12);
                    return r2;
                }
                int i14 = (4194304 & readInt) != 0 ? r3 : r2;
                int i15 = (2096896 & readInt) >> 8;
                boolean z3 = (readInt & 32) != 0 ? r3 : r2;
                TsPayloadReader tsPayloadReader = (readInt & 16) != 0 ? (TsPayloadReader) sparseArray.get(i15) : null;
                if (tsPayloadReader == null) {
                    parsableByteArray2.setPosition(i12);
                    return r2;
                }
                int i16 = readInt & 15;
                SparseIntArray sparseIntArray = this.continuityCounters;
                int i17 = sparseIntArray.get(i15, i16 - 1);
                sparseIntArray.put(i15, i16);
                if (i17 == i16) {
                    parsableByteArray2.setPosition(i12);
                    return r2;
                }
                if (i16 != ((i17 + r3) & 15)) {
                    tsPayloadReader.seek();
                }
                if (z3) {
                    int readUnsignedByte = parsableByteArray2.readUnsignedByte();
                    i14 |= (parsableByteArray2.readUnsignedByte() & 64) != 0 ? 2 : r2;
                    parsableByteArray2.skipBytes(readUnsignedByte - r3);
                }
                boolean z4 = this.tracksEnded;
                if (z4 || !this.trackPids.get(i15, r2)) {
                    parsableByteArray2.setLimit(i12);
                    tsPayloadReader.consume(i14, parsableByteArray2);
                    parsableByteArray2.setLimit(i13);
                }
                if (!z4 && this.tracksEnded && j != -1) {
                    this.pendingSeekToStart = r3;
                }
                parsableByteArray2.setPosition(i12);
                return r2;
            }
            int i18 = parsableByteArray2.limit;
            int read = ((DefaultExtractorInput) extractorInput).read(bArr2, i18, 9400 - i18);
            if (read == -1) {
                for (int i19 = r2; i19 < sparseArray.size(); i19++) {
                    TsPayloadReader tsPayloadReader2 = (TsPayloadReader) sparseArray.valueAt(i19);
                    if (tsPayloadReader2 instanceof PesReader) {
                        PesReader pesReader = (PesReader) tsPayloadReader2;
                        if (pesReader.state == 3 && pesReader.payloadSize == -1) {
                            pesReader.consume(r3, new ParsableByteArray());
                        }
                    }
                }
                return -1;
            }
            parsableByteArray2.setLimit(i18 + read);
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final void release() {
    }

    @Override // androidx.media3.extractor.Extractor
    public final void seek(long j, long j2) {
        PsBinarySearchSeeker psBinarySearchSeeker;
        long j3;
        List list = this.timestampAdjusters;
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            TimestampAdjuster timestampAdjuster = (TimestampAdjuster) list.get(i2);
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
        }
        if (j2 != 0 && (psBinarySearchSeeker = this.tsBinarySearchSeeker) != null) {
            psBinarySearchSeeker.setSeekTargetUs(j2);
        }
        this.tsPacketBuffer.reset(0);
        this.continuityCounters.clear();
        while (true) {
            SparseArray sparseArray = this.tsPayloadReaders;
            if (i >= sparseArray.size()) {
                return;
            }
            ((TsPayloadReader) sparseArray.valueAt(i)).seek();
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r1 = r1 + 1;
     */
    @Override // androidx.media3.extractor.Extractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean sniff(ExtractorInput extractorInput) {
        byte[] bArr = this.tsPacketBuffer.data;
        DefaultExtractorInput defaultExtractorInput = (DefaultExtractorInput) extractorInput;
        defaultExtractorInput.peekFully(bArr, 0, 940, false);
        int i = 0;
        while (i < 188) {
            for (int i2 = 0; i2 < 5; i2++) {
                if (bArr[(i2 * 188) + i] != 71) {
                    break;
                }
            }
            defaultExtractorInput.skipFully(i);
            return true;
        }
        return false;
    }
}
