package androidx.media3.extractor.ts;

import android.util.Pair;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.ts.TsPayloadReader;
import coil.memory.RealStrongMemoryCache;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: classes.dex */
public final class H262Reader implements ElementaryStreamReader {
    public static final double[] FRAME_RATE_VALUES = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public final CsdBuffer csdBuffer;
    public String formatId;
    public long frameDurationUs;
    public boolean hasOutputFormat;
    public TrackOutput output;
    public long pesTimeUs;
    public final boolean[] prefixFlags = new boolean[4];
    public boolean sampleHasPicture;
    public boolean sampleIsKeyframe;
    public long samplePosition;
    public long sampleTimeUs;
    public boolean startedFirstSample;
    public long totalBytesWritten;
    public final NalUnitTargetBuffer userData;
    public final ParsableByteArray userDataParsable;
    public final RealStrongMemoryCache userDataReader;

    public final class CsdBuffer {
        public static final byte[] START_CODE = {0, 0, 1};
        public byte[] data;
        public boolean isFilling;
        public int length;
        public int sequenceExtensionPosition;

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

    public H262Reader(RealStrongMemoryCache realStrongMemoryCache) {
        this.userDataReader = realStrongMemoryCache;
        CsdBuffer csdBuffer = new CsdBuffer();
        csdBuffer.data = new byte[128];
        this.csdBuffer = csdBuffer;
        if (realStrongMemoryCache != null) {
            this.userData = new NalUnitTargetBuffer(178);
            this.userDataParsable = new ParsableByteArray();
        } else {
            this.userData = null;
            this.userDataParsable = null;
        }
        this.pesTimeUs = -9223372036854775807L;
        this.sampleTimeUs = -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01ed  */
    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void consume(ParsableByteArray parsableByteArray) {
        CsdBuffer csdBuffer;
        NalUnitTargetBuffer nalUnitTargetBuffer;
        int i;
        int i2;
        char c;
        int i3;
        boolean z;
        int i4;
        long j;
        boolean z2;
        boolean z3;
        long j2;
        int i5;
        float f;
        long j3;
        float f2;
        int i6;
        char c2 = 4;
        Log.checkStateNotNull(this.output);
        int i7 = parsableByteArray.position;
        int i8 = parsableByteArray.limit;
        byte[] bArr = parsableByteArray.data;
        this.totalBytesWritten += parsableByteArray.bytesLeft();
        boolean z4 = 0;
        this.output.sampleData(parsableByteArray, parsableByteArray.bytesLeft(), 0);
        while (true) {
            int findNalUnit = NalUnitUtil.findNalUnit(bArr, i7, i8, this.prefixFlags);
            csdBuffer = this.csdBuffer;
            nalUnitTargetBuffer = this.userData;
            if (findNalUnit == i8) {
                break;
            }
            int i9 = findNalUnit + 3;
            int i10 = parsableByteArray.data[i9] & 255;
            int i11 = findNalUnit - i7;
            if (this.hasOutputFormat) {
                i = i8;
                i2 = i9;
                c = 3;
                i3 = i7;
            } else {
                if (i11 > 0) {
                    csdBuffer.onData(bArr, i7, findNalUnit);
                }
                int i12 = i11 < 0 ? -i11 : z4;
                if (csdBuffer.isFilling) {
                    int i13 = csdBuffer.length - i12;
                    csdBuffer.length = i13;
                    if (csdBuffer.sequenceExtensionPosition == 0 && i10 == 181) {
                        csdBuffer.sequenceExtensionPosition = i13;
                        i = i8;
                        i2 = i9;
                        i3 = i7;
                    } else {
                        csdBuffer.isFilling = z4;
                        String str = this.formatId;
                        str.getClass();
                        byte[] copyOf = Arrays.copyOf(csdBuffer.data, csdBuffer.length);
                        int i14 = copyOf[c2] & 255;
                        byte b = copyOf[5];
                        i2 = i9;
                        i = i8;
                        int i15 = ((b & 255) >> 4) | (i14 << 4);
                        int i16 = ((b & 15) << 8) | (copyOf[6] & 255);
                        int i17 = (copyOf[7] & 240) >> 4;
                        if (i17 != 2) {
                            if (i17 == 3) {
                                f2 = i16 * 16;
                                i6 = i15 * 9;
                            } else if (i17 != 4) {
                                f = 1.0f;
                            } else {
                                f2 = i16 * 121;
                                i6 = i15 * 100;
                            }
                            f = f2 / i6;
                        } else {
                            f = (i16 * 4) / (i15 * 3);
                        }
                        Format.Builder builder = new Format.Builder();
                        builder.id = str;
                        builder.sampleMimeType = MimeTypes.normalizeMimeType("video/mpeg2");
                        builder.width = i15;
                        builder.height = i16;
                        builder.pixelWidthHeightRatio = f;
                        builder.initializationData = Collections.singletonList(copyOf);
                        Format format = new Format(builder);
                        int i18 = (copyOf[7] & 15) - 1;
                        if (i18 < 0 || i18 >= 8) {
                            i3 = i7;
                            j3 = 0;
                        } else {
                            double d = FRAME_RATE_VALUES[i18];
                            byte b2 = copyOf[csdBuffer.sequenceExtensionPosition + 9];
                            int i19 = (b2 & 96) >> 5;
                            if (i19 != (b2 & 31)) {
                                double d2 = i19 + 1.0d;
                                i3 = i7;
                                d *= d2 / (r5 + 1);
                            } else {
                                i3 = i7;
                            }
                            j3 = (long) (1000000.0d / d);
                        }
                        Pair create = Pair.create(format, Long.valueOf(j3));
                        this.output.format((Format) create.first);
                        this.frameDurationUs = ((Long) create.second).longValue();
                        this.hasOutputFormat = true;
                        c = 3;
                    }
                } else {
                    i = i8;
                    i2 = i9;
                    i3 = i7;
                    if (i10 == 179) {
                        csdBuffer.isFilling = true;
                    }
                }
                c = 3;
                csdBuffer.onData(CsdBuffer.START_CODE, 0, 3);
            }
            if (nalUnitTargetBuffer != null) {
                if (i11 > 0) {
                    nalUnitTargetBuffer.appendToNalUnit(bArr, i3, findNalUnit);
                    i5 = 0;
                } else {
                    i5 = -i11;
                }
                if (nalUnitTargetBuffer.endNalUnit(i5)) {
                    int unescapeStream = NalUnitUtil.unescapeStream(nalUnitTargetBuffer.nalLength, (byte[]) nalUnitTargetBuffer.nalData);
                    int i20 = Util.SDK_INT;
                    byte[] bArr2 = (byte[]) nalUnitTargetBuffer.nalData;
                    ParsableByteArray parsableByteArray2 = this.userDataParsable;
                    parsableByteArray2.reset(unescapeStream, bArr2);
                    this.userDataReader.consume(this.sampleTimeUs, parsableByteArray2);
                }
                if (i10 == 178) {
                    z = true;
                    if (parsableByteArray.data[findNalUnit + 2] == 1) {
                        nalUnitTargetBuffer.startNalUnit(i10);
                    }
                    if (i10 != 0 || i10 == 179) {
                        i4 = i - findNalUnit;
                        if (this.sampleHasPicture && this.hasOutputFormat) {
                            j2 = this.sampleTimeUs;
                            if (j2 != -9223372036854775807L) {
                                this.output.sampleMetadata(j2, this.sampleIsKeyframe ? 1 : 0, ((int) (this.totalBytesWritten - this.samplePosition)) - i4, i4, null);
                            }
                        }
                        if (this.startedFirstSample || this.sampleHasPicture) {
                            this.samplePosition = this.totalBytesWritten - i4;
                            j = this.pesTimeUs;
                            if (j == -9223372036854775807L) {
                                long j4 = this.sampleTimeUs;
                                j = j4 != -9223372036854775807L ? j4 + this.frameDurationUs : -9223372036854775807L;
                            }
                            this.sampleTimeUs = j;
                            z2 = false;
                            this.sampleIsKeyframe = false;
                            this.pesTimeUs = -9223372036854775807L;
                            z3 = true;
                            this.startedFirstSample = true;
                        } else {
                            z2 = false;
                            z3 = true;
                        }
                        this.sampleHasPicture = i10 != 0 ? z3 : z2;
                    } else {
                        if (i10 == 184) {
                            this.sampleIsKeyframe = z;
                        }
                        z2 = false;
                    }
                    z4 = z2;
                    i8 = i;
                    i7 = i2;
                    c2 = 4;
                }
            }
            z = true;
            if (i10 != 0) {
            }
            i4 = i - findNalUnit;
            if (this.sampleHasPicture) {
                j2 = this.sampleTimeUs;
                if (j2 != -9223372036854775807L) {
                }
            }
            if (this.startedFirstSample) {
            }
            this.samplePosition = this.totalBytesWritten - i4;
            j = this.pesTimeUs;
            if (j == -9223372036854775807L) {
            }
            this.sampleTimeUs = j;
            z2 = false;
            this.sampleIsKeyframe = false;
            this.pesTimeUs = -9223372036854775807L;
            z3 = true;
            this.startedFirstSample = true;
            this.sampleHasPicture = i10 != 0 ? z3 : z2;
            z4 = z2;
            i8 = i;
            i7 = i2;
            c2 = 4;
        }
        if (!this.hasOutputFormat) {
            csdBuffer.onData(bArr, i7, i8);
        }
        if (nalUnitTargetBuffer != null) {
            nalUnitTargetBuffer.appendToNalUnit(bArr, i7, i8);
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void createTracks(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.generateNewId();
        trackIdGenerator.maybeThrowUninitializedError();
        this.formatId = trackIdGenerator.formatId;
        trackIdGenerator.maybeThrowUninitializedError();
        this.output = extractorOutput.track(trackIdGenerator.trackId, 2);
        RealStrongMemoryCache realStrongMemoryCache = this.userDataReader;
        if (realStrongMemoryCache != null) {
            realStrongMemoryCache.createTracks(extractorOutput, trackIdGenerator);
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void packetFinished(boolean z) {
        Log.checkStateNotNull(this.output);
        if (z) {
            boolean z2 = this.sampleIsKeyframe;
            this.output.sampleMetadata(this.sampleTimeUs, z2 ? 1 : 0, (int) (this.totalBytesWritten - this.samplePosition), 0, null);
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
        csdBuffer.sequenceExtensionPosition = 0;
        NalUnitTargetBuffer nalUnitTargetBuffer = this.userData;
        if (nalUnitTargetBuffer != null) {
            nalUnitTargetBuffer.reset();
        }
        this.totalBytesWritten = 0L;
        this.startedFirstSample = false;
        this.pesTimeUs = -9223372036854775807L;
        this.sampleTimeUs = -9223372036854775807L;
    }
}
