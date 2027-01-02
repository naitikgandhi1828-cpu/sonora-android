package androidx.media3.extractor.ts;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.VorbisBitArray;
import androidx.media3.extractor.ts.TsPayloadReader;
import coil.memory.RealStrongMemoryCache;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: classes.dex */
public final class H263Reader implements ElementaryStreamReader {
    public static final float[] PIXEL_WIDTH_HEIGHT_RATIO_BY_ASPECT_RATIO_INFO = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final CsdBuffer csdBuffer;
    public String formatId;
    public boolean hasOutputFormat;
    public TrackOutput output;
    public long pesTimeUs;
    public final boolean[] prefixFlags = new boolean[4];
    public SampleReader sampleReader;
    public long totalBytesWritten;
    public final NalUnitTargetBuffer userData;
    public final ParsableByteArray userDataParsable;
    public final RealStrongMemoryCache userDataReader;

    public final class CsdBuffer {
        public static final byte[] START_CODE = {0, 0, 1};
        public byte[] data;
        public boolean isFilling;
        public int length;
        public int state;
        public int volStartPosition;

        public final void onData(byte[] bArr, int i, int i2) {
            if (this.isFilling) {
                int i3 = i2 - i;
                byte[] bArr2 = this.data;
                int length = bArr2.length;
                int i4 = this.length + i3;
                if (length < i4) {
                    this.data = Arrays.copyOf(bArr2, i4 * 2);
                }
                System.arraycopy(bArr, i, this.data, this.length, i3);
                this.length += i3;
            }
        }
    }

    public final class SampleReader {
        public boolean lookingForVopCodingType;
        public final TrackOutput output;
        public boolean readingSample;
        public boolean sampleIsKeyframe;
        public long samplePosition;
        public long sampleTimeUs;
        public int startCodeValue;
        public int vopBytesRead;

        public SampleReader(TrackOutput trackOutput) {
            this.output = trackOutput;
        }

        public final void onData(byte[] bArr, int i, int i2) {
            if (this.lookingForVopCodingType) {
                int i3 = this.vopBytesRead;
                int i4 = (i + 1) - i3;
                if (i4 >= i2) {
                    this.vopBytesRead = (i2 - i) + i3;
                } else {
                    this.sampleIsKeyframe = ((bArr[i4] & 192) >> 6) == 0;
                    this.lookingForVopCodingType = false;
                }
            }
        }

        public final void onDataEnd(int i, long j, boolean z) {
            Log.checkState(this.sampleTimeUs != -9223372036854775807L);
            if (this.startCodeValue == 182 && z && this.readingSample) {
                this.output.sampleMetadata(this.sampleTimeUs, this.sampleIsKeyframe ? 1 : 0, (int) (j - this.samplePosition), i, null);
            }
            if (this.startCodeValue != 179) {
                this.samplePosition = j;
            }
        }
    }

    public H263Reader(RealStrongMemoryCache realStrongMemoryCache) {
        this.userDataReader = realStrongMemoryCache;
        CsdBuffer csdBuffer = new CsdBuffer();
        csdBuffer.data = new byte[128];
        this.csdBuffer = csdBuffer;
        this.pesTimeUs = -9223372036854775807L;
        this.userData = new NalUnitTargetBuffer(178);
        this.userDataParsable = new ParsableByteArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0139  */
    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void consume(ParsableByteArray parsableByteArray) {
        int i;
        int i2;
        boolean z;
        int i3;
        float f;
        ParsableByteArray parsableByteArray2 = parsableByteArray;
        boolean z2 = true;
        Log.checkStateNotNull(this.sampleReader);
        Log.checkStateNotNull(this.output);
        int i4 = parsableByteArray2.position;
        int i5 = parsableByteArray2.limit;
        byte[] bArr = parsableByteArray2.data;
        this.totalBytesWritten += parsableByteArray.bytesLeft();
        this.output.sampleData(parsableByteArray2, parsableByteArray.bytesLeft(), 0);
        while (true) {
            int findNalUnit = NalUnitUtil.findNalUnit(bArr, i4, i5, this.prefixFlags);
            CsdBuffer csdBuffer = this.csdBuffer;
            NalUnitTargetBuffer nalUnitTargetBuffer = this.userData;
            if (findNalUnit == i5) {
                if (!this.hasOutputFormat) {
                    csdBuffer.onData(bArr, i4, i5);
                }
                this.sampleReader.onData(bArr, i4, i5);
                if (nalUnitTargetBuffer != null) {
                    nalUnitTargetBuffer.appendToNalUnit(bArr, i4, i5);
                    return;
                }
                return;
            }
            int i6 = findNalUnit + 3;
            byte b = parsableByteArray2.data[i6];
            int i7 = b & 255;
            int i8 = findNalUnit - i4;
            if (this.hasOutputFormat) {
                i = i5;
                i2 = i6;
            } else {
                if (i8 > 0) {
                    csdBuffer.onData(bArr, i4, findNalUnit);
                }
                int i9 = i8 < 0 ? -i8 : 0;
                int i10 = csdBuffer.state;
                if (i10 != 0) {
                    i2 = i6;
                    if (i10 == z2) {
                        i = i5;
                        if (i7 != 181) {
                            Log.w("H263Reader", "Unexpected start code value");
                            csdBuffer.isFilling = false;
                            csdBuffer.length = 0;
                            csdBuffer.state = 0;
                        } else {
                            csdBuffer.state = 2;
                        }
                    } else if (i10 != 2) {
                        i = i5;
                        if (i10 != 3) {
                            if (i10 != 4) {
                                throw new IllegalStateException();
                            }
                            if (i7 == 179 || i7 == 181) {
                                csdBuffer.length -= i9;
                                csdBuffer.isFilling = false;
                                TrackOutput trackOutput = this.output;
                                int i11 = csdBuffer.volStartPosition;
                                String str = this.formatId;
                                str.getClass();
                                byte[] copyOf = Arrays.copyOf(csdBuffer.data, csdBuffer.length);
                                VorbisBitArray vorbisBitArray = new VorbisBitArray(copyOf.length, copyOf);
                                vorbisBitArray.skipBytes(i11);
                                vorbisBitArray.skipBytes(4);
                                vorbisBitArray.skipBit();
                                vorbisBitArray.skipBits(8);
                                if (vorbisBitArray.readBit()) {
                                    vorbisBitArray.skipBits(4);
                                    vorbisBitArray.skipBits(3);
                                }
                                int readBits = vorbisBitArray.readBits(4);
                                if (readBits == 15) {
                                    int readBits2 = vorbisBitArray.readBits(8);
                                    int readBits3 = vorbisBitArray.readBits(8);
                                    if (readBits3 == 0) {
                                        Log.w("H263Reader", "Invalid aspect ratio");
                                        f = 1.0f;
                                        if (vorbisBitArray.readBit()) {
                                            vorbisBitArray.skipBits(2);
                                            vorbisBitArray.skipBits(1);
                                            if (vorbisBitArray.readBit()) {
                                                vorbisBitArray.skipBits(15);
                                                vorbisBitArray.skipBit();
                                                vorbisBitArray.skipBits(15);
                                                vorbisBitArray.skipBit();
                                                vorbisBitArray.skipBits(15);
                                                vorbisBitArray.skipBit();
                                                vorbisBitArray.skipBits(3);
                                                vorbisBitArray.skipBits(11);
                                                vorbisBitArray.skipBit();
                                                vorbisBitArray.skipBits(15);
                                                vorbisBitArray.skipBit();
                                            }
                                        }
                                        if (vorbisBitArray.readBits(2) != 0) {
                                            Log.w("H263Reader", "Unhandled video object layer shape");
                                        }
                                        vorbisBitArray.skipBit();
                                        int readBits4 = vorbisBitArray.readBits(16);
                                        vorbisBitArray.skipBit();
                                        if (vorbisBitArray.readBit()) {
                                            if (readBits4 == 0) {
                                                Log.w("H263Reader", "Invalid vop_increment_time_resolution");
                                            } else {
                                                int i12 = 0;
                                                for (int i13 = readBits4 - 1; i13 > 0; i13 >>= 1) {
                                                    i12++;
                                                }
                                                vorbisBitArray.skipBits(i12);
                                            }
                                        }
                                        vorbisBitArray.skipBit();
                                        int readBits5 = vorbisBitArray.readBits(13);
                                        vorbisBitArray.skipBit();
                                        int readBits6 = vorbisBitArray.readBits(13);
                                        vorbisBitArray.skipBit();
                                        vorbisBitArray.skipBit();
                                        Format.Builder builder = new Format.Builder();
                                        builder.id = str;
                                        builder.sampleMimeType = MimeTypes.normalizeMimeType("video/mp4v-es");
                                        builder.width = readBits5;
                                        builder.height = readBits6;
                                        builder.pixelWidthHeightRatio = f;
                                        builder.initializationData = Collections.singletonList(copyOf);
                                        trackOutput.format(new Format(builder));
                                        this.hasOutputFormat = true;
                                    } else {
                                        f = readBits2 / readBits3;
                                        if (vorbisBitArray.readBit()) {
                                        }
                                        if (vorbisBitArray.readBits(2) != 0) {
                                        }
                                        vorbisBitArray.skipBit();
                                        int readBits42 = vorbisBitArray.readBits(16);
                                        vorbisBitArray.skipBit();
                                        if (vorbisBitArray.readBit()) {
                                        }
                                        vorbisBitArray.skipBit();
                                        int readBits52 = vorbisBitArray.readBits(13);
                                        vorbisBitArray.skipBit();
                                        int readBits62 = vorbisBitArray.readBits(13);
                                        vorbisBitArray.skipBit();
                                        vorbisBitArray.skipBit();
                                        Format.Builder builder2 = new Format.Builder();
                                        builder2.id = str;
                                        builder2.sampleMimeType = MimeTypes.normalizeMimeType("video/mp4v-es");
                                        builder2.width = readBits52;
                                        builder2.height = readBits62;
                                        builder2.pixelWidthHeightRatio = f;
                                        builder2.initializationData = Collections.singletonList(copyOf);
                                        trackOutput.format(new Format(builder2));
                                        this.hasOutputFormat = true;
                                    }
                                } else if (readBits < 7) {
                                    f = PIXEL_WIDTH_HEIGHT_RATIO_BY_ASPECT_RATIO_INFO[readBits];
                                    if (vorbisBitArray.readBit()) {
                                    }
                                    if (vorbisBitArray.readBits(2) != 0) {
                                    }
                                    vorbisBitArray.skipBit();
                                    int readBits422 = vorbisBitArray.readBits(16);
                                    vorbisBitArray.skipBit();
                                    if (vorbisBitArray.readBit()) {
                                    }
                                    vorbisBitArray.skipBit();
                                    int readBits522 = vorbisBitArray.readBits(13);
                                    vorbisBitArray.skipBit();
                                    int readBits622 = vorbisBitArray.readBits(13);
                                    vorbisBitArray.skipBit();
                                    vorbisBitArray.skipBit();
                                    Format.Builder builder22 = new Format.Builder();
                                    builder22.id = str;
                                    builder22.sampleMimeType = MimeTypes.normalizeMimeType("video/mp4v-es");
                                    builder22.width = readBits522;
                                    builder22.height = readBits622;
                                    builder22.pixelWidthHeightRatio = f;
                                    builder22.initializationData = Collections.singletonList(copyOf);
                                    trackOutput.format(new Format(builder22));
                                    this.hasOutputFormat = true;
                                } else {
                                    Log.w("H263Reader", "Invalid aspect ratio");
                                    f = 1.0f;
                                    if (vorbisBitArray.readBit()) {
                                    }
                                    if (vorbisBitArray.readBits(2) != 0) {
                                    }
                                    vorbisBitArray.skipBit();
                                    int readBits4222 = vorbisBitArray.readBits(16);
                                    vorbisBitArray.skipBit();
                                    if (vorbisBitArray.readBit()) {
                                    }
                                    vorbisBitArray.skipBit();
                                    int readBits5222 = vorbisBitArray.readBits(13);
                                    vorbisBitArray.skipBit();
                                    int readBits6222 = vorbisBitArray.readBits(13);
                                    vorbisBitArray.skipBit();
                                    vorbisBitArray.skipBit();
                                    Format.Builder builder222 = new Format.Builder();
                                    builder222.id = str;
                                    builder222.sampleMimeType = MimeTypes.normalizeMimeType("video/mp4v-es");
                                    builder222.width = readBits5222;
                                    builder222.height = readBits6222;
                                    builder222.pixelWidthHeightRatio = f;
                                    builder222.initializationData = Collections.singletonList(copyOf);
                                    trackOutput.format(new Format(builder222));
                                    this.hasOutputFormat = true;
                                }
                            }
                        } else if ((b & 240) != 32) {
                            Log.w("H263Reader", "Unexpected start code value");
                            csdBuffer.isFilling = false;
                            csdBuffer.length = 0;
                            csdBuffer.state = 0;
                        } else {
                            csdBuffer.volStartPosition = csdBuffer.length;
                            csdBuffer.state = 4;
                        }
                    } else {
                        i = i5;
                        if (i7 > 31) {
                            Log.w("H263Reader", "Unexpected start code value");
                            csdBuffer.isFilling = false;
                            csdBuffer.length = 0;
                            csdBuffer.state = 0;
                        } else {
                            csdBuffer.state = 3;
                        }
                    }
                } else {
                    i = i5;
                    i2 = i6;
                    if (i7 == 176) {
                        csdBuffer.state = 1;
                        csdBuffer.isFilling = true;
                    }
                }
                csdBuffer.onData(CsdBuffer.START_CODE, 0, 3);
                this.sampleReader.onData(bArr, i4, findNalUnit);
                if (nalUnitTargetBuffer != null) {
                    if (i8 > 0) {
                        nalUnitTargetBuffer.appendToNalUnit(bArr, i4, findNalUnit);
                        i3 = 0;
                    } else {
                        i3 = -i8;
                    }
                    if (nalUnitTargetBuffer.endNalUnit(i3)) {
                        int unescapeStream = NalUnitUtil.unescapeStream(nalUnitTargetBuffer.nalLength, (byte[]) nalUnitTargetBuffer.nalData);
                        int i14 = Util.SDK_INT;
                        byte[] bArr2 = (byte[]) nalUnitTargetBuffer.nalData;
                        ParsableByteArray parsableByteArray3 = this.userDataParsable;
                        parsableByteArray3.reset(unescapeStream, bArr2);
                        this.userDataReader.consume(this.pesTimeUs, parsableByteArray3);
                    }
                    if (i7 == 178) {
                        parsableByteArray2 = parsableByteArray;
                        z = true;
                        if (parsableByteArray2.data[findNalUnit + 2] == 1) {
                            nalUnitTargetBuffer.startNalUnit(i7);
                        }
                        int i15 = i - findNalUnit;
                        this.sampleReader.onDataEnd(i15, this.totalBytesWritten - i15, this.hasOutputFormat);
                        SampleReader sampleReader = this.sampleReader;
                        long j = this.pesTimeUs;
                        sampleReader.startCodeValue = i7;
                        sampleReader.sampleIsKeyframe = false;
                        sampleReader.readingSample = (i7 != 182 || i7 == 179) ? z : false;
                        sampleReader.lookingForVopCodingType = i7 == 182 ? z : false;
                        sampleReader.vopBytesRead = 0;
                        sampleReader.sampleTimeUs = j;
                        z2 = z;
                        i4 = i2;
                        i5 = i;
                    }
                }
                parsableByteArray2 = parsableByteArray;
                z = true;
                int i152 = i - findNalUnit;
                this.sampleReader.onDataEnd(i152, this.totalBytesWritten - i152, this.hasOutputFormat);
                SampleReader sampleReader2 = this.sampleReader;
                long j2 = this.pesTimeUs;
                sampleReader2.startCodeValue = i7;
                sampleReader2.sampleIsKeyframe = false;
                sampleReader2.readingSample = (i7 != 182 || i7 == 179) ? z : false;
                sampleReader2.lookingForVopCodingType = i7 == 182 ? z : false;
                sampleReader2.vopBytesRead = 0;
                sampleReader2.sampleTimeUs = j2;
                z2 = z;
                i4 = i2;
                i5 = i;
            }
            this.sampleReader.onData(bArr, i4, findNalUnit);
            if (nalUnitTargetBuffer != null) {
            }
            parsableByteArray2 = parsableByteArray;
            z = true;
            int i1522 = i - findNalUnit;
            this.sampleReader.onDataEnd(i1522, this.totalBytesWritten - i1522, this.hasOutputFormat);
            SampleReader sampleReader22 = this.sampleReader;
            long j22 = this.pesTimeUs;
            sampleReader22.startCodeValue = i7;
            sampleReader22.sampleIsKeyframe = false;
            sampleReader22.readingSample = (i7 != 182 || i7 == 179) ? z : false;
            sampleReader22.lookingForVopCodingType = i7 == 182 ? z : false;
            sampleReader22.vopBytesRead = 0;
            sampleReader22.sampleTimeUs = j22;
            z2 = z;
            i4 = i2;
            i5 = i;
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
        this.userDataReader.createTracks(extractorOutput, trackIdGenerator);
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void packetFinished(boolean z) {
        Log.checkStateNotNull(this.sampleReader);
        if (z) {
            this.sampleReader.onDataEnd(0, this.totalBytesWritten, this.hasOutputFormat);
            SampleReader sampleReader = this.sampleReader;
            sampleReader.readingSample = false;
            sampleReader.lookingForVopCodingType = false;
            sampleReader.sampleIsKeyframe = false;
            sampleReader.startCodeValue = -1;
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void packetStarted(long j, int i) {
        this.pesTimeUs = j;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void seek() {
        NalUnitUtil.clearPrefixFlags(this.prefixFlags);
        CsdBuffer csdBuffer = this.csdBuffer;
        csdBuffer.isFilling = false;
        csdBuffer.length = 0;
        csdBuffer.state = 0;
        SampleReader sampleReader = this.sampleReader;
        if (sampleReader != null) {
            sampleReader.readingSample = false;
            sampleReader.lookingForVopCodingType = false;
            sampleReader.sampleIsKeyframe = false;
            sampleReader.startCodeValue = -1;
        }
        NalUnitTargetBuffer nalUnitTargetBuffer = this.userData;
        if (nalUnitTargetBuffer != null) {
            nalUnitTargetBuffer.reset();
        }
        this.totalBytesWritten = 0L;
        this.pesTimeUs = -9223372036854775807L;
    }
}
