package androidx.media3.extractor.ts;

import android.util.SparseArray;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.container.ReorderingSeiMessageQueue;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.VorbisBitArray;
import androidx.media3.extractor.ts.TsPayloadReader;
import coil.ImageLoader$Builder;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class H264Reader implements ElementaryStreamReader {
    public final boolean allowNonIdrKeyframes;
    public final boolean detectAccessUnits;
    public String formatId;
    public boolean hasOutputFormat;
    public TrackOutput output;
    public boolean randomAccessIndicator;
    public SampleReader sampleReader;
    public final ImageLoader$Builder seiReader;
    public long totalBytesWritten;
    public final boolean[] prefixFlags = new boolean[3];
    public final NalUnitTargetBuffer sps = new NalUnitTargetBuffer(7);
    public final NalUnitTargetBuffer pps = new NalUnitTargetBuffer(8);
    public final NalUnitTargetBuffer sei = new NalUnitTargetBuffer(6);
    public long pesTimeUs = -9223372036854775807L;
    public final ParsableByteArray seiWrapper = new ParsableByteArray();

    public final class SampleReader {
        public final boolean allowNonIdrKeyframes;
        public final VorbisBitArray bitArray;
        public byte[] buffer;
        public int bufferLength;
        public final boolean detectAccessUnits;
        public long nalUnitStartPosition;
        public long nalUnitTimeUs;
        public int nalUnitType;
        public final TrackOutput output;
        public boolean randomAccessIndicator;
        public boolean sampleIsKeyframe;
        public long samplePosition;
        public long sampleTimeUs;
        public final SparseArray sps = new SparseArray();
        public final SparseArray pps = new SparseArray();
        public SliceHeaderData previousSliceHeader = new SliceHeaderData();
        public SliceHeaderData sliceHeader = new SliceHeaderData();
        public boolean isFilling = false;
        public boolean readingSample = false;

        public final class SliceHeaderData {
            public boolean bottomFieldFlag;
            public boolean bottomFieldFlagPresent;
            public int deltaPicOrderCnt0;
            public int deltaPicOrderCnt1;
            public int deltaPicOrderCntBottom;
            public boolean fieldPicFlag;
            public int frameNum;
            public boolean hasSliceType;
            public boolean idrPicFlag;
            public int idrPicId;
            public boolean isComplete;
            public int nalRefIdc;
            public int picOrderCntLsb;
            public int picParameterSetId;
            public int sliceType;
            public NalUnitUtil.SpsData spsData;
        }

        public SampleReader(TrackOutput trackOutput, boolean z, boolean z2) {
            this.output = trackOutput;
            this.allowNonIdrKeyframes = z;
            this.detectAccessUnits = z2;
            byte[] bArr = new byte[128];
            this.buffer = bArr;
            this.bitArray = new VorbisBitArray(bArr, 0, 0);
            SliceHeaderData sliceHeaderData = this.sliceHeader;
            sliceHeaderData.hasSliceType = false;
            sliceHeaderData.isComplete = false;
        }

        public final void setSampleIsKeyframe() {
            boolean z;
            int i;
            boolean z2 = false;
            if (this.allowNonIdrKeyframes) {
                SliceHeaderData sliceHeaderData = this.sliceHeader;
                z = sliceHeaderData.hasSliceType && ((i = sliceHeaderData.sliceType) == 7 || i == 2);
            } else {
                z = this.randomAccessIndicator;
            }
            boolean z3 = this.sampleIsKeyframe;
            int i2 = this.nalUnitType;
            if (i2 == 5 || (z && i2 == 1)) {
                z2 = true;
            }
            this.sampleIsKeyframe = z3 | z2;
        }
    }

    public H264Reader(ImageLoader$Builder imageLoader$Builder, boolean z, boolean z2) {
        this.seiReader = imageLoader$Builder;
        this.allowNonIdrKeyframes = z;
        this.detectAccessUnits = z2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0266, code lost:
    
        if (r5.deltaPicOrderCntBottom != r6.deltaPicOrderCntBottom) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0277, code lost:
    
        if (r5.deltaPicOrderCnt1 != r6.deltaPicOrderCnt1) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0285, code lost:
    
        if (r5.idrPicId != r6.idrPicId) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x02fd, code lost:
    
        if (r5 != 1) goto L115;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02a3  */
    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void consume(ParsableByteArray parsableByteArray) {
        int i;
        int i2;
        byte[] bArr;
        int i3;
        int i4;
        long j;
        long j2;
        char c;
        NalUnitTargetBuffer nalUnitTargetBuffer;
        SampleReader sampleReader;
        boolean z;
        boolean z2;
        long j3;
        int i5;
        SampleReader sampleReader2;
        int i6;
        int i7;
        int i8;
        char c2 = 3;
        Log.checkStateNotNull(this.output);
        int i9 = Util.SDK_INT;
        int i10 = parsableByteArray.position;
        int i11 = parsableByteArray.limit;
        byte[] bArr2 = parsableByteArray.data;
        this.totalBytesWritten += parsableByteArray.bytesLeft();
        int i12 = 0;
        this.output.sampleData(parsableByteArray, parsableByteArray.bytesLeft(), 0);
        while (true) {
            int findNalUnit = NalUnitUtil.findNalUnit(bArr2, i10, i11, this.prefixFlags);
            if (findNalUnit == i11) {
                nalUnitData(bArr2, i10, i11);
                return;
            }
            int i13 = findNalUnit + 3;
            int i14 = bArr2[i13] & 31;
            int i15 = findNalUnit - i10;
            if (i15 > 0) {
                nalUnitData(bArr2, i10, findNalUnit);
            }
            int i16 = i11 - findNalUnit;
            long j4 = this.totalBytesWritten - i16;
            int i17 = i15 < 0 ? -i15 : i12;
            long j5 = this.pesTimeUs;
            boolean z3 = this.hasOutputFormat;
            ImageLoader$Builder imageLoader$Builder = this.seiReader;
            NalUnitTargetBuffer nalUnitTargetBuffer2 = this.pps;
            NalUnitTargetBuffer nalUnitTargetBuffer3 = this.sps;
            ReorderingSeiMessageQueue reorderingSeiMessageQueue = (ReorderingSeiMessageQueue) imageLoader$Builder.options;
            if (!z3 || this.sampleReader.detectAccessUnits) {
                nalUnitTargetBuffer3.endNalUnit(i17);
                nalUnitTargetBuffer2.endNalUnit(i17);
                if (this.hasOutputFormat) {
                    i = i16;
                    i2 = i11;
                    bArr = bArr2;
                    i3 = i13;
                    i4 = i14;
                    j = j4;
                    j2 = j5;
                    if (nalUnitTargetBuffer3.isCompleted) {
                        c = 3;
                        NalUnitUtil.SpsData parseSpsNalUnit = NalUnitUtil.parseSpsNalUnit((byte[]) nalUnitTargetBuffer3.nalData, 3, nalUnitTargetBuffer3.nalLength);
                        reorderingSeiMessageQueue.getClass();
                        int i18 = parseSpsNalUnit.maxNumReorderFrames;
                        Log.checkState(i18 >= 0);
                        reorderingSeiMessageQueue.reorderingQueueSize = i18;
                        reorderingSeiMessageQueue.flushQueueDownToSize(i18);
                        this.sampleReader.sps.append(parseSpsNalUnit.seqParameterSetId, parseSpsNalUnit);
                        nalUnitTargetBuffer3.reset();
                    } else {
                        c = 3;
                        if (nalUnitTargetBuffer2.isCompleted) {
                            VorbisBitArray vorbisBitArray = new VorbisBitArray((byte[]) nalUnitTargetBuffer2.nalData, 4, nalUnitTargetBuffer2.nalLength);
                            int readExpGolombCodeNum = vorbisBitArray.readExpGolombCodeNum();
                            int readExpGolombCodeNum2 = vorbisBitArray.readExpGolombCodeNum();
                            vorbisBitArray.skipBit();
                            this.sampleReader.pps.append(readExpGolombCodeNum, new NalUnitUtil.PpsData(readExpGolombCodeNum, readExpGolombCodeNum2, vorbisBitArray.readBit()));
                            nalUnitTargetBuffer2.reset();
                        }
                    }
                } else if (nalUnitTargetBuffer3.isCompleted && nalUnitTargetBuffer2.isCompleted) {
                    ArrayList arrayList = new ArrayList();
                    i2 = i11;
                    arrayList.add(Arrays.copyOf((byte[]) nalUnitTargetBuffer3.nalData, nalUnitTargetBuffer3.nalLength));
                    arrayList.add(Arrays.copyOf((byte[]) nalUnitTargetBuffer2.nalData, nalUnitTargetBuffer2.nalLength));
                    bArr = bArr2;
                    NalUnitUtil.SpsData parseSpsNalUnit2 = NalUnitUtil.parseSpsNalUnit((byte[]) nalUnitTargetBuffer3.nalData, 3, nalUnitTargetBuffer3.nalLength);
                    i3 = i13;
                    i4 = i14;
                    VorbisBitArray vorbisBitArray2 = new VorbisBitArray((byte[]) nalUnitTargetBuffer2.nalData, 4, nalUnitTargetBuffer2.nalLength);
                    int readExpGolombCodeNum3 = vorbisBitArray2.readExpGolombCodeNum();
                    int readExpGolombCodeNum4 = vorbisBitArray2.readExpGolombCodeNum();
                    vorbisBitArray2.skipBit();
                    NalUnitUtil.PpsData ppsData = new NalUnitUtil.PpsData(readExpGolombCodeNum3, readExpGolombCodeNum4, vorbisBitArray2.readBit());
                    byte[] bArr3 = CodecSpecificDataUtil.NAL_START_CODE;
                    i = i16;
                    String format = String.format("avc1.%02X%02X%02X", Integer.valueOf(parseSpsNalUnit2.profileIdc), Integer.valueOf(parseSpsNalUnit2.constraintsFlagsAndReservedZero2Bits), Integer.valueOf(parseSpsNalUnit2.levelIdc));
                    TrackOutput trackOutput = this.output;
                    Format.Builder builder = new Format.Builder();
                    j = j4;
                    builder.id = this.formatId;
                    builder.sampleMimeType = MimeTypes.normalizeMimeType("video/avc");
                    builder.codecs = format;
                    builder.width = parseSpsNalUnit2.width;
                    builder.height = parseSpsNalUnit2.height;
                    j2 = j5;
                    builder.colorInfo = new ColorInfo(parseSpsNalUnit2.colorSpace, parseSpsNalUnit2.colorRange, parseSpsNalUnit2.colorTransfer, parseSpsNalUnit2.bitDepthLumaMinus8 + 8, parseSpsNalUnit2.bitDepthChromaMinus8 + 8, null);
                    builder.pixelWidthHeightRatio = parseSpsNalUnit2.pixelWidthHeightRatio;
                    builder.initializationData = arrayList;
                    int i19 = parseSpsNalUnit2.maxNumReorderFrames;
                    builder.maxNumReorderSamples = i19;
                    trackOutput.format(new Format(builder));
                    this.hasOutputFormat = true;
                    reorderingSeiMessageQueue.getClass();
                    Log.checkState(i19 >= 0);
                    reorderingSeiMessageQueue.reorderingQueueSize = i19;
                    reorderingSeiMessageQueue.flushQueueDownToSize(i19);
                    this.sampleReader.sps.append(parseSpsNalUnit2.seqParameterSetId, parseSpsNalUnit2);
                    this.sampleReader.pps.append(readExpGolombCodeNum3, ppsData);
                    nalUnitTargetBuffer3.reset();
                    nalUnitTargetBuffer2.reset();
                    c = 3;
                }
                nalUnitTargetBuffer = this.sei;
                if (nalUnitTargetBuffer.endNalUnit(i17)) {
                    int unescapeStream = NalUnitUtil.unescapeStream(nalUnitTargetBuffer.nalLength, (byte[]) nalUnitTargetBuffer.nalData);
                    byte[] bArr4 = (byte[]) nalUnitTargetBuffer.nalData;
                    ParsableByteArray parsableByteArray2 = this.seiWrapper;
                    parsableByteArray2.reset(unescapeStream, bArr4);
                    parsableByteArray2.setPosition(4);
                    reorderingSeiMessageQueue.add(j2, parsableByteArray2);
                }
                sampleReader = this.sampleReader;
                z = this.hasOutputFormat;
                if (sampleReader.nalUnitType != 9) {
                    if (sampleReader.detectAccessUnits) {
                        SampleReader.SliceHeaderData sliceHeaderData = sampleReader.sliceHeader;
                        SampleReader.SliceHeaderData sliceHeaderData2 = sampleReader.previousSliceHeader;
                        if (sliceHeaderData.isComplete) {
                            if (sliceHeaderData2.isComplete) {
                                NalUnitUtil.SpsData spsData = sliceHeaderData.spsData;
                                Log.checkStateNotNull(spsData);
                                NalUnitUtil.SpsData spsData2 = sliceHeaderData2.spsData;
                                Log.checkStateNotNull(spsData2);
                                if (sliceHeaderData.frameNum == sliceHeaderData2.frameNum && sliceHeaderData.picParameterSetId == sliceHeaderData2.picParameterSetId && sliceHeaderData.fieldPicFlag == sliceHeaderData2.fieldPicFlag && ((!sliceHeaderData.bottomFieldFlagPresent || !sliceHeaderData2.bottomFieldFlagPresent || sliceHeaderData.bottomFieldFlag == sliceHeaderData2.bottomFieldFlag) && ((i7 = sliceHeaderData.nalRefIdc) == (i8 = sliceHeaderData2.nalRefIdc) || (i7 != 0 && i8 != 0)))) {
                                    int i20 = spsData2.picOrderCountType;
                                    int i21 = spsData.picOrderCountType;
                                    if (i21 == 0) {
                                        if (i20 == 0) {
                                            if (sliceHeaderData.picOrderCntLsb == sliceHeaderData2.picOrderCntLsb) {
                                            }
                                        }
                                    }
                                    if (i21 == 1) {
                                        if (i20 == 1) {
                                            if (sliceHeaderData.deltaPicOrderCnt0 == sliceHeaderData2.deltaPicOrderCnt0) {
                                            }
                                        }
                                    }
                                    boolean z4 = sliceHeaderData.idrPicFlag;
                                    if (z4 == sliceHeaderData2.idrPicFlag) {
                                        if (z4) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                    z2 = false;
                    sampleReader.setSampleIsKeyframe();
                    if (sampleReader.sampleIsKeyframe) {
                        this.randomAccessIndicator = z2;
                    }
                    long j6 = this.pesTimeUs;
                    if (this.hasOutputFormat || this.sampleReader.detectAccessUnits) {
                        i5 = i4;
                        nalUnitTargetBuffer3.startNalUnit(i5);
                        nalUnitTargetBuffer2.startNalUnit(i5);
                    } else {
                        i5 = i4;
                    }
                    nalUnitTargetBuffer.startNalUnit(i5);
                    sampleReader2 = this.sampleReader;
                    boolean z5 = this.randomAccessIndicator;
                    sampleReader2.nalUnitType = i5;
                    sampleReader2.nalUnitTimeUs = j6;
                    sampleReader2.nalUnitStartPosition = j;
                    sampleReader2.randomAccessIndicator = z5;
                    int i22 = sampleReader2.allowNonIdrKeyframes ? 1 : 1;
                    if (sampleReader2.detectAccessUnits || (i5 != 5 && i5 != i22 && i5 != 2)) {
                        i6 = 0;
                        i12 = i6;
                        c2 = c;
                        i11 = i2;
                        bArr2 = bArr;
                        i10 = i3;
                    }
                    SampleReader.SliceHeaderData sliceHeaderData3 = sampleReader2.previousSliceHeader;
                    sampleReader2.previousSliceHeader = sampleReader2.sliceHeader;
                    sampleReader2.sliceHeader = sliceHeaderData3;
                    i6 = 0;
                    sliceHeaderData3.hasSliceType = false;
                    sliceHeaderData3.isComplete = false;
                    sampleReader2.bufferLength = 0;
                    sampleReader2.isFilling = true;
                    i12 = i6;
                    c2 = c;
                    i11 = i2;
                    bArr2 = bArr;
                    i10 = i3;
                }
                if (z && sampleReader.readingSample) {
                    long j7 = sampleReader.nalUnitStartPosition;
                    int i23 = i + ((int) (j - j7));
                    j3 = sampleReader.sampleTimeUs;
                    if (j3 != -9223372036854775807L) {
                        sampleReader.output.sampleMetadata(j3, sampleReader.sampleIsKeyframe ? 1 : 0, (int) (j7 - sampleReader.samplePosition), i23, null);
                    }
                }
                sampleReader.samplePosition = sampleReader.nalUnitStartPosition;
                sampleReader.sampleTimeUs = sampleReader.nalUnitTimeUs;
                z2 = false;
                sampleReader.sampleIsKeyframe = false;
                sampleReader.readingSample = true;
                sampleReader.setSampleIsKeyframe();
                if (sampleReader.sampleIsKeyframe) {
                }
                long j62 = this.pesTimeUs;
                if (this.hasOutputFormat) {
                }
                i5 = i4;
                nalUnitTargetBuffer3.startNalUnit(i5);
                nalUnitTargetBuffer2.startNalUnit(i5);
                nalUnitTargetBuffer.startNalUnit(i5);
                sampleReader2 = this.sampleReader;
                boolean z52 = this.randomAccessIndicator;
                sampleReader2.nalUnitType = i5;
                sampleReader2.nalUnitTimeUs = j62;
                sampleReader2.nalUnitStartPosition = j;
                sampleReader2.randomAccessIndicator = z52;
                if (sampleReader2.allowNonIdrKeyframes) {
                }
                if (sampleReader2.detectAccessUnits) {
                }
                i6 = 0;
                i12 = i6;
                c2 = c;
                i11 = i2;
                bArr2 = bArr;
                i10 = i3;
            }
            i = i16;
            i2 = i11;
            bArr = bArr2;
            i3 = i13;
            i4 = i14;
            j = j4;
            j2 = j5;
            c = c2;
            nalUnitTargetBuffer = this.sei;
            if (nalUnitTargetBuffer.endNalUnit(i17)) {
            }
            sampleReader = this.sampleReader;
            z = this.hasOutputFormat;
            if (sampleReader.nalUnitType != 9) {
            }
            if (z) {
                long j72 = sampleReader.nalUnitStartPosition;
                int i232 = i + ((int) (j - j72));
                j3 = sampleReader.sampleTimeUs;
                if (j3 != -9223372036854775807L) {
                }
            }
            sampleReader.samplePosition = sampleReader.nalUnitStartPosition;
            sampleReader.sampleTimeUs = sampleReader.nalUnitTimeUs;
            z2 = false;
            sampleReader.sampleIsKeyframe = false;
            sampleReader.readingSample = true;
            sampleReader.setSampleIsKeyframe();
            if (sampleReader.sampleIsKeyframe) {
            }
            long j622 = this.pesTimeUs;
            if (this.hasOutputFormat) {
            }
            i5 = i4;
            nalUnitTargetBuffer3.startNalUnit(i5);
            nalUnitTargetBuffer2.startNalUnit(i5);
            nalUnitTargetBuffer.startNalUnit(i5);
            sampleReader2 = this.sampleReader;
            boolean z522 = this.randomAccessIndicator;
            sampleReader2.nalUnitType = i5;
            sampleReader2.nalUnitTimeUs = j622;
            sampleReader2.nalUnitStartPosition = j;
            sampleReader2.randomAccessIndicator = z522;
            if (sampleReader2.allowNonIdrKeyframes) {
            }
            if (sampleReader2.detectAccessUnits) {
            }
            i6 = 0;
            i12 = i6;
            c2 = c;
            i11 = i2;
            bArr2 = bArr;
            i10 = i3;
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void createTracks(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.generateNewId();
        trackIdGenerator.maybeThrowUninitializedError();
        this.formatId = trackIdGenerator.formatId;
        trackIdGenerator.maybeThrowUninitializedError();
        TrackOutput track = extractorOutput.track(trackIdGenerator.trackId, 2);
        this.output = track;
        this.sampleReader = new SampleReader(track, this.allowNonIdrKeyframes, this.detectAccessUnits);
        this.seiReader.createTracks(extractorOutput, trackIdGenerator);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0102  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void nalUnitData(byte[] bArr, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if (!this.hasOutputFormat || this.sampleReader.detectAccessUnits) {
            this.sps.appendToNalUnit(bArr, i, i2);
            this.pps.appendToNalUnit(bArr, i, i2);
        }
        this.sei.appendToNalUnit(bArr, i, i2);
        SampleReader sampleReader = this.sampleReader;
        if (sampleReader.isFilling) {
            int i8 = i2 - i;
            byte[] bArr2 = sampleReader.buffer;
            int length = bArr2.length;
            int i9 = sampleReader.bufferLength + i8;
            if (length < i9) {
                sampleReader.buffer = Arrays.copyOf(bArr2, i9 * 2);
            }
            System.arraycopy(bArr, i, sampleReader.buffer, sampleReader.bufferLength, i8);
            int i10 = sampleReader.bufferLength + i8;
            sampleReader.bufferLength = i10;
            byte[] bArr3 = sampleReader.buffer;
            VorbisBitArray vorbisBitArray = sampleReader.bitArray;
            vorbisBitArray.data = bArr3;
            int i11 = 0;
            vorbisBitArray.byteOffset = 0;
            vorbisBitArray.byteLimit = i10;
            vorbisBitArray.bitOffset = 0;
            vorbisBitArray.assertValidOffset();
            if (vorbisBitArray.canReadBits(8)) {
                vorbisBitArray.skipBit();
                int readBits = vorbisBitArray.readBits(2);
                vorbisBitArray.skipBits(5);
                if (vorbisBitArray.canReadExpGolombCodedNum()) {
                    vorbisBitArray.readExpGolombCodeNum();
                    if (vorbisBitArray.canReadExpGolombCodedNum()) {
                        int readExpGolombCodeNum = vorbisBitArray.readExpGolombCodeNum();
                        if (!sampleReader.detectAccessUnits) {
                            sampleReader.isFilling = false;
                            SampleReader.SliceHeaderData sliceHeaderData = sampleReader.sliceHeader;
                            sliceHeaderData.sliceType = readExpGolombCodeNum;
                            sliceHeaderData.hasSliceType = true;
                            return;
                        }
                        if (vorbisBitArray.canReadExpGolombCodedNum()) {
                            int readExpGolombCodeNum2 = vorbisBitArray.readExpGolombCodeNum();
                            SparseArray sparseArray = sampleReader.pps;
                            if (sparseArray.indexOfKey(readExpGolombCodeNum2) < 0) {
                                sampleReader.isFilling = false;
                                return;
                            }
                            NalUnitUtil.PpsData ppsData = (NalUnitUtil.PpsData) sparseArray.get(readExpGolombCodeNum2);
                            NalUnitUtil.SpsData spsData = (NalUnitUtil.SpsData) sampleReader.sps.get(ppsData.seqParameterSetId);
                            if (spsData.separateColorPlaneFlag) {
                                if (!vorbisBitArray.canReadBits(2)) {
                                    return;
                                } else {
                                    vorbisBitArray.skipBits(2);
                                }
                            }
                            int i12 = spsData.frameNumLength;
                            if (vorbisBitArray.canReadBits(i12)) {
                                int readBits2 = vorbisBitArray.readBits(i12);
                                if (spsData.frameMbsOnlyFlag) {
                                    z = false;
                                    z2 = false;
                                } else {
                                    if (!vorbisBitArray.canReadBits(1)) {
                                        return;
                                    }
                                    z = vorbisBitArray.readBit();
                                    if (z) {
                                        if (vorbisBitArray.canReadBits(1)) {
                                            z2 = vorbisBitArray.readBit();
                                            z3 = true;
                                            z4 = sampleReader.nalUnitType != 5;
                                            if (z4) {
                                                i3 = 0;
                                            } else if (!vorbisBitArray.canReadExpGolombCodedNum()) {
                                                return;
                                            } else {
                                                i3 = vorbisBitArray.readExpGolombCodeNum();
                                            }
                                            boolean z5 = ppsData.bottomFieldPicOrderInFramePresentFlag;
                                            i4 = spsData.picOrderCountType;
                                            if (i4 != 0) {
                                                int i13 = spsData.picOrderCntLsbLength;
                                                if (!vorbisBitArray.canReadBits(i13)) {
                                                    return;
                                                }
                                                i7 = vorbisBitArray.readBits(i13);
                                                if (!z5 || z) {
                                                    i5 = 0;
                                                    i6 = 0;
                                                } else {
                                                    if (!vorbisBitArray.canReadExpGolombCodedNum()) {
                                                        return;
                                                    }
                                                    i5 = vorbisBitArray.readSignedExpGolombCodedInt();
                                                    i6 = 0;
                                                }
                                            } else {
                                                if (i4 != 1 || spsData.deltaPicOrderAlwaysZeroFlag) {
                                                    i5 = 0;
                                                    i6 = 0;
                                                } else {
                                                    if (!vorbisBitArray.canReadExpGolombCodedNum()) {
                                                        return;
                                                    }
                                                    int readSignedExpGolombCodedInt = vorbisBitArray.readSignedExpGolombCodedInt();
                                                    if (!z5 || z) {
                                                        i5 = 0;
                                                        i6 = 0;
                                                        i11 = readSignedExpGolombCodedInt;
                                                    } else {
                                                        if (!vorbisBitArray.canReadExpGolombCodedNum()) {
                                                            return;
                                                        }
                                                        i6 = vorbisBitArray.readSignedExpGolombCodedInt();
                                                        i5 = 0;
                                                        i11 = readSignedExpGolombCodedInt;
                                                        i7 = 0;
                                                    }
                                                }
                                                i7 = i6;
                                            }
                                            SampleReader.SliceHeaderData sliceHeaderData2 = sampleReader.sliceHeader;
                                            sliceHeaderData2.spsData = spsData;
                                            sliceHeaderData2.nalRefIdc = readBits;
                                            sliceHeaderData2.sliceType = readExpGolombCodeNum;
                                            sliceHeaderData2.frameNum = readBits2;
                                            sliceHeaderData2.picParameterSetId = readExpGolombCodeNum2;
                                            sliceHeaderData2.fieldPicFlag = z;
                                            sliceHeaderData2.bottomFieldFlagPresent = z3;
                                            sliceHeaderData2.bottomFieldFlag = z2;
                                            sliceHeaderData2.idrPicFlag = z4;
                                            sliceHeaderData2.idrPicId = i3;
                                            sliceHeaderData2.picOrderCntLsb = i7;
                                            sliceHeaderData2.deltaPicOrderCntBottom = i5;
                                            sliceHeaderData2.deltaPicOrderCnt0 = i11;
                                            sliceHeaderData2.deltaPicOrderCnt1 = i6;
                                            sliceHeaderData2.isComplete = true;
                                            sliceHeaderData2.hasSliceType = true;
                                            sampleReader.isFilling = false;
                                        }
                                        return;
                                    }
                                    z2 = false;
                                }
                                z3 = z2;
                                if (sampleReader.nalUnitType != 5) {
                                }
                                if (z4) {
                                }
                                boolean z52 = ppsData.bottomFieldPicOrderInFramePresentFlag;
                                i4 = spsData.picOrderCountType;
                                if (i4 != 0) {
                                }
                                SampleReader.SliceHeaderData sliceHeaderData22 = sampleReader.sliceHeader;
                                sliceHeaderData22.spsData = spsData;
                                sliceHeaderData22.nalRefIdc = readBits;
                                sliceHeaderData22.sliceType = readExpGolombCodeNum;
                                sliceHeaderData22.frameNum = readBits2;
                                sliceHeaderData22.picParameterSetId = readExpGolombCodeNum2;
                                sliceHeaderData22.fieldPicFlag = z;
                                sliceHeaderData22.bottomFieldFlagPresent = z3;
                                sliceHeaderData22.bottomFieldFlag = z2;
                                sliceHeaderData22.idrPicFlag = z4;
                                sliceHeaderData22.idrPicId = i3;
                                sliceHeaderData22.picOrderCntLsb = i7;
                                sliceHeaderData22.deltaPicOrderCntBottom = i5;
                                sliceHeaderData22.deltaPicOrderCnt0 = i11;
                                sliceHeaderData22.deltaPicOrderCnt1 = i6;
                                sliceHeaderData22.isComplete = true;
                                sliceHeaderData22.hasSliceType = true;
                                sampleReader.isFilling = false;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void packetFinished(boolean z) {
        Log.checkStateNotNull(this.output);
        int i = Util.SDK_INT;
        if (z) {
            ((ReorderingSeiMessageQueue) this.seiReader.options).flushQueueDownToSize(0);
            SampleReader sampleReader = this.sampleReader;
            long j = this.totalBytesWritten;
            sampleReader.setSampleIsKeyframe();
            sampleReader.nalUnitStartPosition = j;
            long j2 = sampleReader.sampleTimeUs;
            if (j2 != -9223372036854775807L) {
                boolean z2 = sampleReader.sampleIsKeyframe;
                sampleReader.output.sampleMetadata(j2, z2 ? 1 : 0, (int) (j - sampleReader.samplePosition), 0, null);
            }
            sampleReader.readingSample = false;
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void packetStarted(long j, int i) {
        this.pesTimeUs = j;
        this.randomAccessIndicator |= (i & 2) != 0;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void seek() {
        this.totalBytesWritten = 0L;
        this.randomAccessIndicator = false;
        this.pesTimeUs = -9223372036854775807L;
        NalUnitUtil.clearPrefixFlags(this.prefixFlags);
        this.sps.reset();
        this.pps.reset();
        this.sei.reset();
        ((ReorderingSeiMessageQueue) this.seiReader.options).flushQueueDownToSize(0);
        SampleReader sampleReader = this.sampleReader;
        if (sampleReader != null) {
            sampleReader.isFilling = false;
            sampleReader.readingSample = false;
            SampleReader.SliceHeaderData sliceHeaderData = sampleReader.sliceHeader;
            sliceHeaderData.hasSliceType = false;
            sliceHeaderData.isComplete = false;
        }
    }
}
