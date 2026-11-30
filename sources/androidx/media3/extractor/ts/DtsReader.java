package androidx.media3.extractor.ts;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.VorbisBitArray;
import androidx.media3.extractor.ts.TsPayloadReader;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.math.RoundingMode;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.time.DurationKt;

/* loaded from: classes.dex */
public final class DtsReader implements ElementaryStreamReader {
    public int bytesRead;
    public Format format;
    public String formatId;
    public int frameType;
    public final ParsableByteArray headerScratchBytes;
    public final String language;
    public TrackOutput output;
    public final int roleFlags;
    public long sampleDurationUs;
    public int sampleSize;
    public int syncBytes;
    public int state = 0;
    public long timeUs = -9223372036854775807L;
    public final AtomicInteger uhdAudioChunkId = new AtomicInteger();
    public int extensionSubstreamHeaderSize = -1;
    public int uhdHeaderSize = -1;

    public DtsReader(int i, int i2, String str) {
        this.headerScratchBytes = new ParsableByteArray(new byte[i2]);
        this.language = str;
        this.roleFlags = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:189:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04a0  */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r15v0, types: [androidx.media3.extractor.TrackOutput] */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2, types: [int] */
    /* JADX WARN: Type inference failed for: r18v3 */
    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void consume(ParsableByteArray parsableByteArray) {
        char c;
        boolean z;
        int i;
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
        byte b;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        long j;
        int i18;
        long j2;
        int i19;
        int i20;
        int i21;
        int i22;
        char c2 = 65535;
        boolean z3 = true;
        Log.checkStateNotNull(this.output);
        while (parsableByteArray.bytesLeft() > 0) {
            int i23 = this.state;
            ParsableByteArray parsableByteArray2 = this.headerScratchBytes;
            switch (i23) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    c = c2;
                    while (parsableByteArray.bytesLeft() > 0) {
                        int i24 = this.syncBytes << 8;
                        this.syncBytes = i24;
                        int readUnsignedByte = i24 | parsableByteArray.readUnsignedByte();
                        this.syncBytes = readUnsignedByte;
                        int i25 = (readUnsignedByte == 2147385345 || readUnsignedByte == -25230976 || readUnsignedByte == 536864768 || readUnsignedByte == -14745368) ? 1 : (readUnsignedByte == 1683496997 || readUnsignedByte == 622876772) ? 2 : (readUnsignedByte == 1078008818 || readUnsignedByte == -233094848) ? 3 : (readUnsignedByte == 1908687592 || readUnsignedByte == -398277519) ? 4 : 0;
                        this.frameType = i25;
                        if (i25 != 0) {
                            byte[] bArr = parsableByteArray2.data;
                            bArr[0] = (byte) ((readUnsignedByte >> 24) & 255);
                            bArr[1] = (byte) ((readUnsignedByte >> 16) & 255);
                            bArr[2] = (byte) ((readUnsignedByte >> 8) & 255);
                            bArr[3] = (byte) (readUnsignedByte & 255);
                            this.bytesRead = 4;
                            this.syncBytes = 0;
                            if (i25 == 3 || i25 == 4) {
                                z = true;
                                this.state = 4;
                            } else {
                                z = true;
                                if (i25 == 1) {
                                    this.state = 1;
                                } else {
                                    this.state = 2;
                                }
                            }
                            z3 = z;
                            c2 = c;
                        }
                    }
                    c2 = c;
                    z3 = true;
                    break;
                case 1:
                    if (continueRead$3(parsableByteArray, parsableByteArray2.data, 18)) {
                        byte[] bArr2 = parsableByteArray2.data;
                        if (this.format == null) {
                            String str = this.formatId;
                            VorbisBitArray normalizedFrame = AacUtil.getNormalizedFrame(bArr2);
                            normalizedFrame.skipBits(60);
                            int i26 = AacUtil.CHANNELS_BY_AMODE[normalizedFrame.readBits(6)];
                            int i27 = AacUtil.SAMPLE_RATE_BY_SFREQ[normalizedFrame.readBits(4)];
                            int readBits = normalizedFrame.readBits(5);
                            if (readBits >= 29) {
                                i10 = -1;
                                i9 = 2;
                            } else {
                                int i28 = AacUtil.TWICE_BITRATE_KBPS_BY_RATE[readBits] * 1000;
                                i9 = 2;
                                i10 = i28 / 2;
                            }
                            normalizedFrame.skipBits(10);
                            int i29 = i26 + (normalizedFrame.readBits(i9) > 0 ? 1 : 0);
                            Format.Builder builder = new Format.Builder();
                            builder.id = str;
                            builder.sampleMimeType = MimeTypes.normalizeMimeType("audio/vnd.dts");
                            builder.averageBitrate = i10;
                            builder.channelCount = i29;
                            builder.sampleRate = i27;
                            builder.drmInitData = null;
                            builder.language = this.language;
                            builder.roleFlags = this.roleFlags;
                            Format format = new Format(builder);
                            this.format = format;
                            this.output.format(format);
                        }
                        byte b2 = bArr2[0];
                        if (b2 != -2) {
                            if (b2 == -1) {
                                i7 = ((bArr2[7] & 3) << 12) | ((bArr2[6] & 255) << 4);
                                i8 = (bArr2[9] & 60) >> 2;
                            } else if (b2 != 31) {
                                i = (((3 & bArr2[5]) << 12) | ((bArr2[6] & 255) << 4) | ((bArr2[7] & 240) >> 4)) + 1;
                            } else {
                                i7 = ((bArr2[6] & 3) << 12) | ((bArr2[7] & 255) << 4);
                                i8 = (bArr2[8] & 60) >> 2;
                            }
                            i = (i7 | i8) + 1;
                            z2 = true;
                            if (z2) {
                                i = (i * 16) / 14;
                            }
                            this.sampleSize = i;
                            if (b2 == -2) {
                                c = 65535;
                                if (b2 == -1) {
                                    i4 = 2;
                                    i5 = (bArr2[4] & 7) << 4;
                                    b = bArr2[7];
                                } else if (b2 != 31) {
                                    i5 = (bArr2[4] & 1) << 6;
                                    i6 = bArr2[5] & 252;
                                    i4 = 2;
                                    i3 = (i6 >> i4) | i5;
                                    i2 = 1;
                                } else {
                                    i4 = 2;
                                    i5 = (bArr2[5] & 7) << 4;
                                    b = bArr2[6];
                                }
                                i6 = b & 60;
                                i3 = (i6 >> i4) | i5;
                                i2 = 1;
                            } else {
                                c = 65535;
                                i2 = 1;
                                i3 = ((bArr2[4] & 252) >> 2) | ((bArr2[5] & 1) << 6);
                            }
                            this.sampleDurationUs = DurationKt.checkedCast(Util.sampleCountToDurationUs((i3 + i2) * 32, this.format.sampleRate));
                            parsableByteArray2.setPosition(0);
                            this.output.sampleData(parsableByteArray2, 18, 0);
                            this.state = 6;
                            c2 = c;
                            z3 = true;
                        } else {
                            i = (((bArr2[4] & 3) << 12) | ((bArr2[7] & 255) << 4) | ((bArr2[6] & 240) >> 4)) + 1;
                        }
                        z2 = false;
                        if (z2) {
                        }
                        this.sampleSize = i;
                        if (b2 == -2) {
                        }
                        this.sampleDurationUs = DurationKt.checkedCast(Util.sampleCountToDurationUs((i3 + i2) * 32, this.format.sampleRate));
                        parsableByteArray2.setPosition(0);
                        this.output.sampleData(parsableByteArray2, 18, 0);
                        this.state = 6;
                        c2 = c;
                        z3 = true;
                    }
                    c2 = 65535;
                    z3 = true;
                case 2:
                    if (continueRead$3(parsableByteArray, parsableByteArray2.data, 7)) {
                        VorbisBitArray normalizedFrame2 = AacUtil.getNormalizedFrame(parsableByteArray2.data);
                        normalizedFrame2.skipBits(42);
                        this.extensionSubstreamHeaderSize = normalizedFrame2.readBits(normalizedFrame2.readBit() ? 12 : 8) + 1;
                        this.state = 3;
                    }
                    c2 = 65535;
                    z3 = true;
                case 3:
                    if (continueRead$3(parsableByteArray, parsableByteArray2.data, this.extensionSubstreamHeaderSize)) {
                        VorbisBitArray normalizedFrame3 = AacUtil.getNormalizedFrame(parsableByteArray2.data);
                        normalizedFrame3.skipBits(40);
                        int readBits2 = normalizedFrame3.readBits(2);
                        if (normalizedFrame3.readBit()) {
                            i11 = 20;
                            i12 = 12;
                        } else {
                            i11 = 16;
                            i12 = 8;
                        }
                        normalizedFrame3.skipBits(i12);
                        int readBits3 = normalizedFrame3.readBits(i11) + 1;
                        boolean readBit = normalizedFrame3.readBit();
                        if (readBit) {
                            i13 = normalizedFrame3.readBits(2);
                            i14 = (normalizedFrame3.readBits(3) + 1) * 512;
                            if (normalizedFrame3.readBit()) {
                                normalizedFrame3.skipBits(36);
                            }
                            int readBits4 = normalizedFrame3.readBits(3) + 1;
                            int readBits5 = normalizedFrame3.readBits(3) + 1;
                            if (readBits4 != 1 || readBits5 != 1) {
                                throw ParserException.createForUnsupportedContainerFeature("Multiple audio presentations or assets not supported");
                            }
                            int i30 = readBits2 + 1;
                            int readBits6 = normalizedFrame3.readBits(i30);
                            for (int i31 = 0; i31 < i30; i31++) {
                                if (((readBits6 >> i31) & 1) == 1) {
                                    normalizedFrame3.skipBits(8);
                                }
                            }
                            if (normalizedFrame3.readBit()) {
                                normalizedFrame3.skipBits(2);
                                int readBits7 = (normalizedFrame3.readBits(2) + 1) << 2;
                                int readBits8 = normalizedFrame3.readBits(2) + 1;
                                for (int i32 = 0; i32 < readBits8; i32++) {
                                    normalizedFrame3.skipBits(readBits7);
                                }
                            }
                        } else {
                            i13 = -1;
                            i14 = 0;
                        }
                        normalizedFrame3.skipBits(i11);
                        normalizedFrame3.skipBits(12);
                        if (readBit) {
                            if (normalizedFrame3.readBit()) {
                                normalizedFrame3.skipBits(4);
                            }
                            if (normalizedFrame3.readBit()) {
                                normalizedFrame3.skipBits(24);
                            }
                            if (normalizedFrame3.readBit()) {
                                i15 = 1;
                                normalizedFrame3.skipBytes(normalizedFrame3.readBits(10) + 1);
                            } else {
                                i15 = 1;
                            }
                            normalizedFrame3.skipBits(5);
                            int i33 = AacUtil.SAMPLE_RATE_BY_INDEX[normalizedFrame3.readBits(4)];
                            i16 = normalizedFrame3.readBits(8) + i15;
                            i17 = i33;
                        } else {
                            i15 = 1;
                            i16 = -1;
                            i17 = -2147483647;
                        }
                        if (readBit) {
                            if (i13 == 0) {
                                i18 = 32000;
                            } else if (i13 == i15) {
                                i18 = 44100;
                            } else {
                                if (i13 != 2) {
                                    throw ParserException.createForMalformedContainer(null, "Unsupported reference clock code in DTS HD header: " + i13);
                                }
                                i18 = 48000;
                            }
                            long j3 = i18;
                            int i34 = Util.SDK_INT;
                            j = Util.scaleLargeValue(i14, 1000000L, j3, RoundingMode.DOWN);
                        } else {
                            j = -9223372036854775807L;
                        }
                        updateFormatWithDtsHeaderInfo(new AacUtil.Config("audio/vnd.dts.hd;profile=lbr", i16, i17, readBits3, j));
                        this.sampleSize = readBits3;
                        this.sampleDurationUs = j == -9223372036854775807L ? 0L : j;
                        parsableByteArray2.setPosition(0);
                        this.output.sampleData(parsableByteArray2, this.extensionSubstreamHeaderSize, 0);
                        this.state = 6;
                    }
                    c2 = 65535;
                    z3 = true;
                    break;
                case 4:
                    if (continueRead$3(parsableByteArray, parsableByteArray2.data, 6)) {
                        VorbisBitArray normalizedFrame4 = AacUtil.getNormalizedFrame(parsableByteArray2.data);
                        normalizedFrame4.skipBits(32);
                        int parseUnsignedVarInt = AacUtil.parseUnsignedVarInt(normalizedFrame4, AacUtil.UHD_HEADER_SIZE_LENGTH_TABLE) + 1;
                        this.uhdHeaderSize = parseUnsignedVarInt;
                        int i35 = this.bytesRead;
                        if (i35 > parseUnsignedVarInt) {
                            int i36 = i35 - parseUnsignedVarInt;
                            this.bytesRead = i35 - i36;
                            parsableByteArray.setPosition(parsableByteArray.position - i36);
                        }
                        this.state = 5;
                    }
                    c2 = 65535;
                    z3 = true;
                case OffsetKt.Right /* 5 */:
                    if (continueRead$3(parsableByteArray, parsableByteArray2.data, this.uhdHeaderSize)) {
                        byte[] bArr3 = parsableByteArray2.data;
                        AtomicInteger atomicInteger = this.uhdAudioChunkId;
                        VorbisBitArray normalizedFrame5 = AacUtil.getNormalizedFrame(bArr3);
                        ?? r10 = normalizedFrame5.readBits(32) == 1078008818 ? z3 : 0;
                        int parseUnsignedVarInt2 = AacUtil.parseUnsignedVarInt(normalizedFrame5, AacUtil.UHD_FTOC_PAYLOAD_LENGTH_TABLE);
                        int i37 = parseUnsignedVarInt2 + 1;
                        if (r10 == 0) {
                            j2 = -9223372036854775807L;
                            i19 = -2147483647;
                        } else {
                            if (!normalizedFrame5.readBit()) {
                                throw ParserException.createForUnsupportedContainerFeature("Only supports full channel mask-based audio presentation");
                            }
                            int i38 = parseUnsignedVarInt2 - 1;
                            int i39 = ((bArr3[i38] << 8) & 65535) | (bArr3[parseUnsignedVarInt2] & 255);
                            int i40 = Util.SDK_INT;
                            int i41 = 65535;
                            int i42 = 0;
                            while (i42 < i38) {
                                byte b3 = bArr3[i42];
                                int[] iArr = Util.CRC16_BYTES_MSBF;
                                int i43 = (iArr[(((b3 & 255) >> 4) ^ ((i41 >> 12) & 255)) & 255] ^ ((i41 << 4) & 65535)) & 65535;
                                i41 = (((i43 << 4) & 65535) ^ iArr[((b3 & 15) ^ ((i43 >> 12) & 255)) & 255]) & 65535;
                                i42++;
                                z3 = true;
                            }
                            boolean z4 = z3;
                            if (i39 != i41) {
                                throw ParserException.createForMalformedContainer(null, "CRC check failed");
                            }
                            int readBits9 = normalizedFrame5.readBits(2);
                            if (readBits9 != 0) {
                                if (readBits9 == z4) {
                                    i21 = 480;
                                } else {
                                    if (readBits9 != 2) {
                                        throw ParserException.createForMalformedContainer(null, "Unsupported base duration index in DTS UHD header: " + readBits9);
                                    }
                                    i21 = 384;
                                }
                                i20 = 3;
                            } else {
                                i20 = 3;
                                i21 = 512;
                            }
                            int readBits10 = (normalizedFrame5.readBits(i20) + 1) * i21;
                            int readBits11 = normalizedFrame5.readBits(2);
                            if (readBits11 == 0) {
                                i22 = 32000;
                            } else if (readBits11 == 1) {
                                i22 = 44100;
                            } else {
                                if (readBits11 != 2) {
                                    throw ParserException.createForMalformedContainer(null, "Unsupported clock rate index in DTS UHD header: " + readBits11);
                                }
                                i22 = 48000;
                            }
                            if (normalizedFrame5.readBit()) {
                                normalizedFrame5.skipBits(36);
                            }
                            i19 = (1 << normalizedFrame5.readBits(2)) * i22;
                            j2 = Util.scaleLargeValue(readBits10, 1000000L, i22, RoundingMode.DOWN);
                        }
                        int i44 = 0;
                        for (int i45 = 0; i45 < r10; i45++) {
                            i44 += AacUtil.parseUnsignedVarInt(normalizedFrame5, AacUtil.UHD_METADATA_CHUNK_SIZE_LENGTH_TABLE);
                        }
                        if (r10 != 0) {
                            atomicInteger.set(AacUtil.parseUnsignedVarInt(normalizedFrame5, AacUtil.UHD_AUDIO_CHUNK_ID_LENGTH_TABLE));
                        }
                        int parseUnsignedVarInt3 = i44 + (atomicInteger.get() != 0 ? AacUtil.parseUnsignedVarInt(normalizedFrame5, AacUtil.UHD_AUDIO_CHUNK_SIZE_LENGTH_TABLE) : 0) + i37;
                        AacUtil.Config config = new AacUtil.Config("audio/vnd.dts.uhd;profile=p2", 2, i19, parseUnsignedVarInt3, j2);
                        if (this.frameType == 3) {
                            updateFormatWithDtsHeaderInfo(config);
                        }
                        this.sampleSize = parseUnsignedVarInt3;
                        this.sampleDurationUs = j2 == -9223372036854775807L ? 0L : j2;
                        parsableByteArray2.setPosition(0);
                        this.output.sampleData(parsableByteArray2, this.uhdHeaderSize, 0);
                        this.state = 6;
                        c2 = 65535;
                        z3 = true;
                    } else {
                        continue;
                    }
                case OffsetKt.End /* 6 */:
                    int min = Math.min(parsableByteArray.bytesLeft(), this.sampleSize - this.bytesRead);
                    this.output.sampleData(parsableByteArray, min, 0);
                    int i46 = this.bytesRead + min;
                    this.bytesRead = i46;
                    if (i46 == this.sampleSize) {
                        Log.checkState(this.timeUs != -9223372036854775807L ? z3 : false);
                        this.output.sampleMetadata(this.timeUs, this.frameType == 4 ? 0 : z3, this.sampleSize, 0, null);
                        this.timeUs += this.sampleDurationUs;
                        this.state = 0;
                    }
                default:
                    throw new IllegalStateException();
            }
        }
    }

    public final boolean continueRead$3(ParsableByteArray parsableByteArray, byte[] bArr, int i) {
        int min = Math.min(parsableByteArray.bytesLeft(), i - this.bytesRead);
        parsableByteArray.readBytes(bArr, this.bytesRead, min);
        int i2 = this.bytesRead + min;
        this.bytesRead = i2;
        return i2 == i;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void createTracks(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.generateNewId();
        trackIdGenerator.maybeThrowUninitializedError();
        this.formatId = trackIdGenerator.formatId;
        trackIdGenerator.maybeThrowUninitializedError();
        this.output = extractorOutput.track(trackIdGenerator.trackId, 1);
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void packetFinished(boolean z) {
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void packetStarted(long j, int i) {
        this.timeUs = j;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void seek() {
        this.state = 0;
        this.bytesRead = 0;
        this.syncBytes = 0;
        this.timeUs = -9223372036854775807L;
        this.uhdAudioChunkId.set(0);
    }

    public final void updateFormatWithDtsHeaderInfo(AacUtil.Config config) {
        int i;
        int i2 = config.sampleRateHz;
        if (i2 == -2147483647 || (i = config.channelCount) == -1) {
            return;
        }
        Format format = this.format;
        String str = config.codecs;
        if (format != null && i == format.channelCount && i2 == format.sampleRate && str.equals(format.sampleMimeType)) {
            return;
        }
        Format format2 = this.format;
        Format.Builder builder = format2 == null ? new Format.Builder() : format2.buildUpon();
        builder.id = this.formatId;
        builder.sampleMimeType = MimeTypes.normalizeMimeType(str);
        builder.channelCount = i;
        builder.sampleRate = i2;
        builder.language = this.language;
        builder.roleFlags = this.roleFlags;
        Format format3 = new Format(builder);
        this.format = format3;
        this.output.format(format3);
    }
}
