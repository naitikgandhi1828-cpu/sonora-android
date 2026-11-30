package androidx.media3.extractor.ts;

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
import androidx.media3.extractor.ts.TsPayloadReader;
import coil.ImageLoader$Builder;
import java.util.Collections;

/* loaded from: classes.dex */
public final class H265Reader implements ElementaryStreamReader {
    public String formatId;
    public boolean hasOutputFormat;
    public TrackOutput output;
    public SampleReader sampleReader;
    public final ImageLoader$Builder seiReader;
    public long totalBytesWritten;
    public final boolean[] prefixFlags = new boolean[3];
    public final NalUnitTargetBuffer vps = new NalUnitTargetBuffer(32);
    public final NalUnitTargetBuffer sps = new NalUnitTargetBuffer(33);
    public final NalUnitTargetBuffer pps = new NalUnitTargetBuffer(34);
    public final NalUnitTargetBuffer prefixSei = new NalUnitTargetBuffer(39);
    public final NalUnitTargetBuffer suffixSei = new NalUnitTargetBuffer(40);
    public long pesTimeUs = -9223372036854775807L;
    public final ParsableByteArray seiWrapper = new ParsableByteArray();

    public final class SampleReader {
        public boolean isFirstPrefixNalUnit;
        public boolean isFirstSlice;
        public boolean lookingForFirstSliceFlag;
        public int nalUnitBytesRead;
        public boolean nalUnitHasKeyframeData;
        public long nalUnitPosition;
        public long nalUnitTimeUs;
        public final TrackOutput output;
        public boolean readingPrefix;
        public boolean readingSample;
        public boolean sampleIsKeyframe;
        public long samplePosition;
        public long sampleTimeUs;

        public SampleReader(TrackOutput trackOutput) {
            this.output = trackOutput;
        }

        public final void outputSample(int i) {
            long j = this.sampleTimeUs;
            if (j == -9223372036854775807L) {
                return;
            }
            boolean z = this.sampleIsKeyframe;
            this.output.sampleMetadata(j, z ? 1 : 0, (int) (this.nalUnitPosition - this.samplePosition), i, null);
        }
    }

    public H265Reader(ImageLoader$Builder imageLoader$Builder) {
        this.seiReader = imageLoader$Builder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x025a A[SYNTHETIC] */
    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void consume(ParsableByteArray parsableByteArray) {
        int i;
        boolean z;
        NalUnitTargetBuffer nalUnitTargetBuffer;
        NalUnitTargetBuffer nalUnitTargetBuffer2;
        int i2;
        int i3;
        byte[] bArr;
        int i4;
        int i5;
        NalUnitTargetBuffer nalUnitTargetBuffer3;
        boolean endNalUnit;
        NalUnitTargetBuffer nalUnitTargetBuffer4;
        int i6;
        boolean z2;
        boolean z3;
        boolean z4;
        ParsableByteArray parsableByteArray2 = parsableByteArray;
        Log.checkStateNotNull(this.output);
        int i7 = Util.SDK_INT;
        while (parsableByteArray.bytesLeft() > 0) {
            int i8 = parsableByteArray2.position;
            int i9 = parsableByteArray2.limit;
            byte[] bArr2 = parsableByteArray2.data;
            this.totalBytesWritten += parsableByteArray.bytesLeft();
            boolean z5 = 0;
            this.output.sampleData(parsableByteArray2, parsableByteArray.bytesLeft(), 0);
            while (i8 < i9) {
                int findNalUnit = NalUnitUtil.findNalUnit(bArr2, i8, i9, this.prefixFlags);
                if (findNalUnit == i9) {
                    nalUnitData$1(bArr2, i8, i9);
                    return;
                }
                int i10 = findNalUnit + 3;
                int i11 = (bArr2[i10] & 126) >> 1;
                int i12 = findNalUnit - i8;
                if (i12 > 0) {
                    nalUnitData$1(bArr2, i8, findNalUnit);
                }
                int i13 = i9 - findNalUnit;
                long j = this.totalBytesWritten - i13;
                int i14 = i12 < 0 ? -i12 : z5;
                long j2 = this.pesTimeUs;
                SampleReader sampleReader = this.sampleReader;
                boolean z6 = this.hasOutputFormat;
                if (sampleReader.readingPrefix && sampleReader.isFirstSlice) {
                    sampleReader.sampleIsKeyframe = sampleReader.nalUnitHasKeyframeData;
                    sampleReader.readingPrefix = z5;
                } else if (sampleReader.isFirstPrefixNalUnit || sampleReader.isFirstSlice) {
                    if (z6 && sampleReader.readingSample) {
                        i = i11;
                        sampleReader.outputSample(((int) (j - sampleReader.nalUnitPosition)) + i13);
                    } else {
                        i = i11;
                    }
                    sampleReader.samplePosition = sampleReader.nalUnitPosition;
                    sampleReader.sampleTimeUs = sampleReader.nalUnitTimeUs;
                    sampleReader.sampleIsKeyframe = sampleReader.nalUnitHasKeyframeData;
                    sampleReader.readingSample = true;
                    z = this.hasOutputFormat;
                    ImageLoader$Builder imageLoader$Builder = this.seiReader;
                    NalUnitTargetBuffer nalUnitTargetBuffer5 = this.pps;
                    NalUnitTargetBuffer nalUnitTargetBuffer6 = this.sps;
                    NalUnitTargetBuffer nalUnitTargetBuffer7 = this.vps;
                    ReorderingSeiMessageQueue reorderingSeiMessageQueue = (ReorderingSeiMessageQueue) imageLoader$Builder.options;
                    if (!z) {
                        nalUnitTargetBuffer7.endNalUnit(i14);
                        nalUnitTargetBuffer6.endNalUnit(i14);
                        nalUnitTargetBuffer5.endNalUnit(i14);
                        if (nalUnitTargetBuffer7.isCompleted && nalUnitTargetBuffer6.isCompleted && nalUnitTargetBuffer5.isCompleted) {
                            String str = this.formatId;
                            i3 = i9;
                            int i15 = nalUnitTargetBuffer7.nalLength;
                            bArr = bArr2;
                            i4 = i10;
                            byte[] bArr3 = new byte[nalUnitTargetBuffer6.nalLength + i15 + nalUnitTargetBuffer5.nalLength];
                            i2 = i13;
                            System.arraycopy((byte[]) nalUnitTargetBuffer7.nalData, 0, bArr3, 0, i15);
                            i5 = i;
                            System.arraycopy((byte[]) nalUnitTargetBuffer6.nalData, 0, bArr3, nalUnitTargetBuffer7.nalLength, nalUnitTargetBuffer6.nalLength);
                            System.arraycopy((byte[]) nalUnitTargetBuffer5.nalData, 0, bArr3, nalUnitTargetBuffer7.nalLength + nalUnitTargetBuffer6.nalLength, nalUnitTargetBuffer5.nalLength);
                            String str2 = null;
                            NalUnitUtil.H265SpsData parseH265SpsNalUnit = NalUnitUtil.parseH265SpsNalUnit((byte[]) nalUnitTargetBuffer6.nalData, 3, nalUnitTargetBuffer6.nalLength, null);
                            NalUnitUtil.H265ProfileTierLevel h265ProfileTierLevel = parseH265SpsNalUnit.profileTierLevel;
                            if (h265ProfileTierLevel != null) {
                                nalUnitTargetBuffer3 = nalUnitTargetBuffer5;
                                nalUnitTargetBuffer2 = nalUnitTargetBuffer6;
                                nalUnitTargetBuffer = nalUnitTargetBuffer7;
                                str2 = CodecSpecificDataUtil.buildHevcCodecString(h265ProfileTierLevel.generalProfileSpace, h265ProfileTierLevel.generalTierFlag, h265ProfileTierLevel.generalProfileIdc, h265ProfileTierLevel.generalProfileCompatibilityFlags, h265ProfileTierLevel.constraintBytes, h265ProfileTierLevel.generalLevelIdc);
                            } else {
                                nalUnitTargetBuffer = nalUnitTargetBuffer7;
                                nalUnitTargetBuffer2 = nalUnitTargetBuffer6;
                                nalUnitTargetBuffer3 = nalUnitTargetBuffer5;
                            }
                            Format.Builder builder = new Format.Builder();
                            builder.id = str;
                            builder.sampleMimeType = MimeTypes.normalizeMimeType("video/hevc");
                            builder.codecs = str2;
                            builder.width = parseH265SpsNalUnit.width;
                            builder.height = parseH265SpsNalUnit.height;
                            builder.colorInfo = new ColorInfo(parseH265SpsNalUnit.colorSpace, parseH265SpsNalUnit.colorRange, parseH265SpsNalUnit.colorTransfer, parseH265SpsNalUnit.bitDepthLumaMinus8 + 8, parseH265SpsNalUnit.bitDepthChromaMinus8 + 8, null);
                            builder.pixelWidthHeightRatio = parseH265SpsNalUnit.pixelWidthHeightRatio;
                            builder.maxNumReorderSamples = parseH265SpsNalUnit.maxNumReorderPics;
                            builder.initializationData = Collections.singletonList(bArr3);
                            Format format = new Format(builder);
                            this.output.format(format);
                            int i16 = format.maxNumReorderSamples;
                            if (i16 == -1) {
                                throw new IllegalStateException();
                            }
                            reorderingSeiMessageQueue.getClass();
                            Log.checkState(i16 >= 0);
                            reorderingSeiMessageQueue.reorderingQueueSize = i16;
                            reorderingSeiMessageQueue.flushQueueDownToSize(i16);
                            this.hasOutputFormat = true;
                            NalUnitTargetBuffer nalUnitTargetBuffer8 = this.prefixSei;
                            endNalUnit = nalUnitTargetBuffer8.endNalUnit(i14);
                            ParsableByteArray parsableByteArray3 = this.seiWrapper;
                            if (endNalUnit) {
                                parsableByteArray3.reset(NalUnitUtil.unescapeStream(nalUnitTargetBuffer8.nalLength, (byte[]) nalUnitTargetBuffer8.nalData), (byte[]) nalUnitTargetBuffer8.nalData);
                                parsableByteArray3.skipBytes(5);
                                reorderingSeiMessageQueue.add(j2, parsableByteArray3);
                            }
                            nalUnitTargetBuffer4 = this.suffixSei;
                            if (nalUnitTargetBuffer4.endNalUnit(i14)) {
                                parsableByteArray3.reset(NalUnitUtil.unescapeStream(nalUnitTargetBuffer4.nalLength, (byte[]) nalUnitTargetBuffer4.nalData), (byte[]) nalUnitTargetBuffer4.nalData);
                                parsableByteArray3.skipBytes(5);
                                reorderingSeiMessageQueue.add(j2, parsableByteArray3);
                            }
                            long j3 = this.pesTimeUs;
                            SampleReader sampleReader2 = this.sampleReader;
                            boolean z7 = this.hasOutputFormat;
                            sampleReader2.isFirstSlice = false;
                            sampleReader2.isFirstPrefixNalUnit = false;
                            sampleReader2.nalUnitTimeUs = j3;
                            sampleReader2.nalUnitBytesRead = 0;
                            sampleReader2.nalUnitPosition = j;
                            i6 = i5;
                            if (i6 >= 32 || i6 == 40) {
                                z2 = true;
                                z3 = false;
                            } else {
                                if (!sampleReader2.readingSample || sampleReader2.readingPrefix) {
                                    z4 = false;
                                } else {
                                    if (z7) {
                                        sampleReader2.outputSample(i2);
                                    }
                                    z4 = false;
                                    sampleReader2.readingSample = false;
                                }
                                if ((32 > i6 || i6 > 35) && i6 != 39) {
                                    z2 = true;
                                    z3 = z4;
                                } else {
                                    z2 = true;
                                    sampleReader2.isFirstPrefixNalUnit = !sampleReader2.readingPrefix;
                                    sampleReader2.readingPrefix = true;
                                    z3 = z4;
                                }
                            }
                            boolean z8 = (i6 >= 16 || i6 > 21) ? z3 ? 1 : 0 : z2;
                            sampleReader2.nalUnitHasKeyframeData = z8;
                            sampleReader2.lookingForFirstSliceFlag = (!z8 || i6 <= 9) ? z2 : z3 ? 1 : 0;
                            if (!this.hasOutputFormat) {
                                nalUnitTargetBuffer.startNalUnit(i6);
                                nalUnitTargetBuffer2.startNalUnit(i6);
                                nalUnitTargetBuffer3.startNalUnit(i6);
                            }
                            nalUnitTargetBuffer8.startNalUnit(i6);
                            nalUnitTargetBuffer4.startNalUnit(i6);
                            i9 = i3;
                            bArr2 = bArr;
                            i8 = i4;
                            z5 = z3;
                        }
                    }
                    nalUnitTargetBuffer = nalUnitTargetBuffer7;
                    nalUnitTargetBuffer2 = nalUnitTargetBuffer6;
                    i2 = i13;
                    i3 = i9;
                    bArr = bArr2;
                    i4 = i10;
                    i5 = i;
                    nalUnitTargetBuffer3 = nalUnitTargetBuffer5;
                    NalUnitTargetBuffer nalUnitTargetBuffer82 = this.prefixSei;
                    endNalUnit = nalUnitTargetBuffer82.endNalUnit(i14);
                    ParsableByteArray parsableByteArray32 = this.seiWrapper;
                    if (endNalUnit) {
                    }
                    nalUnitTargetBuffer4 = this.suffixSei;
                    if (nalUnitTargetBuffer4.endNalUnit(i14)) {
                    }
                    long j32 = this.pesTimeUs;
                    SampleReader sampleReader22 = this.sampleReader;
                    boolean z72 = this.hasOutputFormat;
                    sampleReader22.isFirstSlice = false;
                    sampleReader22.isFirstPrefixNalUnit = false;
                    sampleReader22.nalUnitTimeUs = j32;
                    sampleReader22.nalUnitBytesRead = 0;
                    sampleReader22.nalUnitPosition = j;
                    i6 = i5;
                    if (i6 >= 32) {
                    }
                    z2 = true;
                    z3 = false;
                    if (i6 >= 16) {
                    }
                    sampleReader22.nalUnitHasKeyframeData = z8;
                    sampleReader22.lookingForFirstSliceFlag = (!z8 || i6 <= 9) ? z2 : z3 ? 1 : 0;
                    if (!this.hasOutputFormat) {
                    }
                    nalUnitTargetBuffer82.startNalUnit(i6);
                    nalUnitTargetBuffer4.startNalUnit(i6);
                    i9 = i3;
                    bArr2 = bArr;
                    i8 = i4;
                    z5 = z3;
                }
                i = i11;
                z = this.hasOutputFormat;
                ImageLoader$Builder imageLoader$Builder2 = this.seiReader;
                NalUnitTargetBuffer nalUnitTargetBuffer52 = this.pps;
                NalUnitTargetBuffer nalUnitTargetBuffer62 = this.sps;
                NalUnitTargetBuffer nalUnitTargetBuffer72 = this.vps;
                ReorderingSeiMessageQueue reorderingSeiMessageQueue2 = (ReorderingSeiMessageQueue) imageLoader$Builder2.options;
                if (!z) {
                }
                nalUnitTargetBuffer = nalUnitTargetBuffer72;
                nalUnitTargetBuffer2 = nalUnitTargetBuffer62;
                i2 = i13;
                i3 = i9;
                bArr = bArr2;
                i4 = i10;
                i5 = i;
                nalUnitTargetBuffer3 = nalUnitTargetBuffer52;
                NalUnitTargetBuffer nalUnitTargetBuffer822 = this.prefixSei;
                endNalUnit = nalUnitTargetBuffer822.endNalUnit(i14);
                ParsableByteArray parsableByteArray322 = this.seiWrapper;
                if (endNalUnit) {
                }
                nalUnitTargetBuffer4 = this.suffixSei;
                if (nalUnitTargetBuffer4.endNalUnit(i14)) {
                }
                long j322 = this.pesTimeUs;
                SampleReader sampleReader222 = this.sampleReader;
                boolean z722 = this.hasOutputFormat;
                sampleReader222.isFirstSlice = false;
                sampleReader222.isFirstPrefixNalUnit = false;
                sampleReader222.nalUnitTimeUs = j322;
                sampleReader222.nalUnitBytesRead = 0;
                sampleReader222.nalUnitPosition = j;
                i6 = i5;
                if (i6 >= 32) {
                }
                z2 = true;
                z3 = false;
                if (i6 >= 16) {
                }
                sampleReader222.nalUnitHasKeyframeData = z8;
                sampleReader222.lookingForFirstSliceFlag = (!z8 || i6 <= 9) ? z2 : z3 ? 1 : 0;
                if (!this.hasOutputFormat) {
                }
                nalUnitTargetBuffer822.startNalUnit(i6);
                nalUnitTargetBuffer4.startNalUnit(i6);
                i9 = i3;
                bArr2 = bArr;
                i8 = i4;
                z5 = z3;
            }
            parsableByteArray2 = parsableByteArray;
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
        this.sampleReader = new SampleReader(track);
        this.seiReader.createTracks(extractorOutput, trackIdGenerator);
    }

    public final void nalUnitData$1(byte[] bArr, int i, int i2) {
        SampleReader sampleReader = this.sampleReader;
        if (sampleReader.lookingForFirstSliceFlag) {
            int i3 = sampleReader.nalUnitBytesRead;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                sampleReader.isFirstSlice = (bArr[i4] & 128) != 0;
                sampleReader.lookingForFirstSliceFlag = false;
            } else {
                sampleReader.nalUnitBytesRead = (i2 - i) + i3;
            }
        }
        if (!this.hasOutputFormat) {
            this.vps.appendToNalUnit(bArr, i, i2);
            this.sps.appendToNalUnit(bArr, i, i2);
            this.pps.appendToNalUnit(bArr, i, i2);
        }
        this.prefixSei.appendToNalUnit(bArr, i, i2);
        this.suffixSei.appendToNalUnit(bArr, i, i2);
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void packetFinished(boolean z) {
        Log.checkStateNotNull(this.output);
        int i = Util.SDK_INT;
        if (z) {
            ((ReorderingSeiMessageQueue) this.seiReader.options).flushQueueDownToSize(0);
            SampleReader sampleReader = this.sampleReader;
            long j = this.totalBytesWritten;
            sampleReader.sampleIsKeyframe = sampleReader.nalUnitHasKeyframeData;
            sampleReader.outputSample((int) (j - sampleReader.nalUnitPosition));
            sampleReader.samplePosition = sampleReader.nalUnitPosition;
            sampleReader.nalUnitPosition = j;
            sampleReader.outputSample(0);
            sampleReader.readingSample = false;
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void packetStarted(long j, int i) {
        this.pesTimeUs = j;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void seek() {
        this.totalBytesWritten = 0L;
        this.pesTimeUs = -9223372036854775807L;
        NalUnitUtil.clearPrefixFlags(this.prefixFlags);
        this.vps.reset();
        this.sps.reset();
        this.pps.reset();
        this.prefixSei.reset();
        this.suffixSei.reset();
        ((ReorderingSeiMessageQueue) this.seiReader.options).flushQueueDownToSize(0);
        SampleReader sampleReader = this.sampleReader;
        if (sampleReader != null) {
            sampleReader.lookingForFirstSliceFlag = false;
            sampleReader.isFirstSlice = false;
            sampleReader.isFirstPrefixNalUnit = false;
            sampleReader.readingSample = false;
            sampleReader.readingPrefix = false;
        }
    }
}
