package androidx.media3.extractor.ts;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.ui.text.TextRangeKt;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.VorbisBitArray;
import androidx.media3.extractor.ts.TsPayloadReader;
import coil.ImageLoaders;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;

/* loaded from: classes.dex */
public final class MpeghReader implements ElementaryStreamReader {
    public boolean configFound;
    public boolean dataPending;
    public int flags;
    public String formatId;
    public int frameBytes;
    public TrackOutput output;
    public int payloadBytesRead;
    public int syncBytes;
    public int truncationSamples;
    public int state = 0;
    public final ParsableByteArray headerScratchBytes = new ParsableByteArray(2, new byte[15]);
    public final VorbisBitArray headerScratchBits = new VorbisBitArray();
    public final ParsableByteArray dataScratchBytes = new ParsableByteArray();
    public final MpeghUtil$MhasPacketHeader header = new MpeghUtil$MhasPacketHeader();
    public int samplingRate = -2147483647;
    public int standardFrameLength = -1;
    public long mainStreamLabel = -1;
    public boolean rapPending = true;
    public boolean headerDataFinished = true;
    public double timeUs = -9.223372036854776E18d;
    public double timeUsPending = -9.223372036854776E18d;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0466 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x044d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0400  */
    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void consume(ParsableByteArray parsableByteArray) {
        int i;
        int i2;
        int i3;
        int i4;
        char c;
        byte[] bArr;
        long j;
        long j2;
        int i5;
        long readBitsToLong;
        boolean z;
        Log.checkStateNotNull(this.output);
        while (parsableByteArray.bytesLeft() > 0) {
            int i6 = this.state;
            int i7 = 8;
            int i8 = 1;
            if (i6 != 0) {
                MpeghUtil$MhasPacketHeader mpeghUtil$MhasPacketHeader = this.header;
                ParsableByteArray parsableByteArray2 = this.dataScratchBytes;
                if (i6 == 1) {
                    int bytesLeft = parsableByteArray.bytesLeft();
                    ParsableByteArray parsableByteArray3 = this.headerScratchBytes;
                    int min = Math.min(bytesLeft, parsableByteArray3.bytesLeft());
                    parsableByteArray.readBytes(parsableByteArray3.data, parsableByteArray3.position, min);
                    parsableByteArray3.skipBytes(min);
                    if (parsableByteArray3.bytesLeft() == 0) {
                        int i9 = parsableByteArray3.limit;
                        byte[] bArr2 = parsableByteArray3.data;
                        VorbisBitArray vorbisBitArray = this.headerScratchBits;
                        vorbisBitArray.reset(i9, bArr2);
                        vorbisBitArray.getBytePosition();
                        int readEscapedIntValue = TextRangeKt.readEscapedIntValue(vorbisBitArray, 3, 8, 8);
                        mpeghUtil$MhasPacketHeader.packetType = readEscapedIntValue;
                        if (readEscapedIntValue != -1) {
                            Log.checkArgument(Math.max(Math.max(2, 8), 32) <= 63);
                            ImageLoaders.checkedAdd(ImageLoaders.checkedAdd(3L, 255L), 4294967296L);
                            if (vorbisBitArray.bitsLeft() >= 2) {
                                readBitsToLong = vorbisBitArray.readBitsToLong(2);
                                if (readBitsToLong == 3) {
                                    if (vorbisBitArray.bitsLeft() >= 8) {
                                        long readBitsToLong2 = vorbisBitArray.readBitsToLong(8);
                                        readBitsToLong += readBitsToLong2;
                                        if (readBitsToLong2 == 255) {
                                            if (vorbisBitArray.bitsLeft() >= 32) {
                                                readBitsToLong += vorbisBitArray.readBitsToLong(32);
                                            }
                                        }
                                    }
                                }
                                mpeghUtil$MhasPacketHeader.packetLabel = readBitsToLong;
                                if (readBitsToLong != -1) {
                                    if (readBitsToLong > 16) {
                                        throw ParserException.createForUnsupportedContainerFeature("Contains sub-stream with an invalid packet label " + mpeghUtil$MhasPacketHeader.packetLabel);
                                    }
                                    if (readBitsToLong == 0) {
                                        int i10 = mpeghUtil$MhasPacketHeader.packetType;
                                        if (i10 == 1) {
                                            throw ParserException.createForMalformedContainer(null, "Mpegh3daConfig packet with invalid packet label 0");
                                        }
                                        if (i10 == 2) {
                                            throw ParserException.createForMalformedContainer(null, "Mpegh3daFrame packet with invalid packet label 0");
                                        }
                                        if (i10 == 17) {
                                            throw ParserException.createForMalformedContainer(null, "AudioTruncation packet with invalid packet label 0");
                                        }
                                    }
                                    int readEscapedIntValue2 = TextRangeKt.readEscapedIntValue(vorbisBitArray, 11, 24, 24);
                                    mpeghUtil$MhasPacketHeader.packetLength = readEscapedIntValue2;
                                    if (readEscapedIntValue2 != -1) {
                                        z = true;
                                        if (z) {
                                            this.payloadBytesRead = 0;
                                            this.frameBytes = mpeghUtil$MhasPacketHeader.packetLength + i9 + this.frameBytes;
                                        }
                                        if (z) {
                                            int i11 = parsableByteArray3.limit;
                                            if (i11 < 15) {
                                                parsableByteArray3.setLimit(i11 + 1);
                                                this.headerDataFinished = false;
                                            }
                                        } else {
                                            parsableByteArray3.setPosition(0);
                                            this.output.sampleData(parsableByteArray3, parsableByteArray3.limit, 0);
                                            parsableByteArray3.reset(2);
                                            parsableByteArray2.reset(mpeghUtil$MhasPacketHeader.packetLength);
                                            this.headerDataFinished = true;
                                            this.state = 2;
                                        }
                                    }
                                }
                            }
                            readBitsToLong = -1;
                            mpeghUtil$MhasPacketHeader.packetLabel = readBitsToLong;
                            if (readBitsToLong != -1) {
                            }
                        }
                        z = false;
                        if (z) {
                        }
                        if (z) {
                        }
                    } else {
                        this.headerDataFinished = false;
                    }
                } else {
                    if (i6 != 2) {
                        throw new IllegalStateException();
                    }
                    int i12 = mpeghUtil$MhasPacketHeader.packetType;
                    if (i12 == 1 || i12 == 17) {
                        int i13 = parsableByteArray.position;
                        int min2 = Math.min(parsableByteArray.bytesLeft(), parsableByteArray2.bytesLeft());
                        parsableByteArray.readBytes(parsableByteArray2.data, parsableByteArray2.position, min2);
                        parsableByteArray2.skipBytes(min2);
                        parsableByteArray.setPosition(i13);
                    }
                    int min3 = Math.min(parsableByteArray.bytesLeft(), mpeghUtil$MhasPacketHeader.packetLength - this.payloadBytesRead);
                    this.output.sampleData(parsableByteArray, min3, 0);
                    int i14 = this.payloadBytesRead + min3;
                    this.payloadBytesRead = i14;
                    if (i14 != mpeghUtil$MhasPacketHeader.packetLength) {
                        continue;
                    } else {
                        int i15 = mpeghUtil$MhasPacketHeader.packetType;
                        if (i15 == 1) {
                            byte[] bArr3 = parsableByteArray2.data;
                            VorbisBitArray vorbisBitArray2 = new VorbisBitArray(bArr3.length, bArr3);
                            int readBits = vorbisBitArray2.readBits(8);
                            int readBits2 = vorbisBitArray2.readBits(5);
                            if (readBits2 != 31) {
                                switch (readBits2) {
                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                        i3 = 96000;
                                        break;
                                    case 1:
                                        i3 = 88200;
                                        break;
                                    case 2:
                                        i3 = 64000;
                                        break;
                                    case 3:
                                        i3 = 48000;
                                        break;
                                    case 4:
                                        i3 = 44100;
                                        break;
                                    case OffsetKt.Right /* 5 */:
                                        i3 = 32000;
                                        break;
                                    case OffsetKt.End /* 6 */:
                                        i3 = 24000;
                                        break;
                                    case 7:
                                        i3 = 22050;
                                        break;
                                    case 8:
                                        i3 = 16000;
                                        break;
                                    case OffsetKt.Start /* 9 */:
                                        i3 = 12000;
                                        break;
                                    case OffsetKt.Left /* 10 */:
                                        i3 = 11025;
                                        break;
                                    case 11:
                                        i3 = 8000;
                                        break;
                                    case 12:
                                        i3 = 7350;
                                        break;
                                    case 13:
                                    case 14:
                                    default:
                                        throw ParserException.createForUnsupportedContainerFeature("Unsupported sampling rate index " + readBits2);
                                    case OffsetKt.Horizontal /* 15 */:
                                        i3 = 57600;
                                        break;
                                    case 16:
                                        i3 = 51200;
                                        break;
                                    case 17:
                                        i3 = 40000;
                                        break;
                                    case 18:
                                        i3 = 38400;
                                        break;
                                    case 19:
                                        i3 = 34150;
                                        break;
                                    case 20:
                                        i3 = 28800;
                                        break;
                                    case 21:
                                        i3 = 25600;
                                        break;
                                    case 22:
                                        i3 = 20000;
                                        break;
                                    case 23:
                                        i3 = 19200;
                                        break;
                                    case 24:
                                        i3 = 17075;
                                        break;
                                    case 25:
                                        i3 = 14400;
                                        break;
                                    case 26:
                                        i3 = 12800;
                                        break;
                                    case 27:
                                        i3 = 9600;
                                        break;
                                }
                            } else {
                                i3 = vorbisBitArray2.readBits(24);
                            }
                            int readBits3 = vorbisBitArray2.readBits(3);
                            if (readBits3 == 0) {
                                i4 = 768;
                            } else if (readBits3 == 1) {
                                i4 = 1024;
                            } else if (readBits3 == 2 || readBits3 == 3) {
                                i4 = 2048;
                            } else {
                                if (readBits3 != 4) {
                                    throw ParserException.createForUnsupportedContainerFeature("Unsupported coreSbrFrameLengthIndex " + readBits3);
                                }
                                i4 = 4096;
                            }
                            int i16 = i4;
                            if (readBits3 == 0 || readBits3 == 1) {
                                c = 0;
                            } else if (readBits3 == 2) {
                                c = 2;
                            } else if (readBits3 == 3) {
                                c = 3;
                            } else {
                                if (readBits3 != 4) {
                                    throw ParserException.createForUnsupportedContainerFeature("Unsupported coreSbrFrameLengthIndex " + readBits3);
                                }
                                c = 1;
                            }
                            vorbisBitArray2.skipBits(2);
                            TextRangeKt.skipSpeakerConfig3d(vorbisBitArray2);
                            int readBits4 = vorbisBitArray2.readBits(5);
                            int i17 = 0;
                            int i18 = 0;
                            while (true) {
                                int i19 = 16;
                                if (i17 < readBits4 + 1) {
                                    int readBits5 = vorbisBitArray2.readBits(3);
                                    i18 = TextRangeKt.readEscapedIntValue(vorbisBitArray2, 5, 8, 16) + 1 + i18;
                                    if ((readBits5 == 0 || readBits5 == 2) && vorbisBitArray2.readBit()) {
                                        TextRangeKt.skipSpeakerConfig3d(vorbisBitArray2);
                                    }
                                    i17++;
                                } else {
                                    int readEscapedIntValue3 = TextRangeKt.readEscapedIntValue(vorbisBitArray2, 4, 8, 16) + 1;
                                    vorbisBitArray2.skipBit();
                                    int i20 = 0;
                                    while (true) {
                                        double d = 2.0d;
                                        if (i20 < readEscapedIntValue3) {
                                            int readBits6 = vorbisBitArray2.readBits(2);
                                            if (readBits6 == 0) {
                                                vorbisBitArray2.skipBits(3);
                                                if (vorbisBitArray2.readBit()) {
                                                    vorbisBitArray2.skipBits(13);
                                                }
                                                if (c > 0) {
                                                    TextRangeKt.skipSbrConfig(vorbisBitArray2);
                                                }
                                            } else if (readBits6 == i8) {
                                                vorbisBitArray2.skipBits(3);
                                                boolean readBit = vorbisBitArray2.readBit();
                                                if (readBit) {
                                                    vorbisBitArray2.skipBits(13);
                                                }
                                                if (readBit) {
                                                    vorbisBitArray2.skipBit();
                                                }
                                                if (c > 0) {
                                                    TextRangeKt.skipSbrConfig(vorbisBitArray2);
                                                    i5 = vorbisBitArray2.readBits(2);
                                                } else {
                                                    i5 = 0;
                                                }
                                                if (i5 > 0) {
                                                    vorbisBitArray2.skipBits(6);
                                                    int readBits7 = vorbisBitArray2.readBits(2);
                                                    vorbisBitArray2.skipBits(4);
                                                    if (vorbisBitArray2.readBit()) {
                                                        vorbisBitArray2.skipBits(5);
                                                    }
                                                    if (i5 == 2 || i5 == 3) {
                                                        vorbisBitArray2.skipBits(6);
                                                    }
                                                    if (readBits7 == 2) {
                                                        vorbisBitArray2.skipBit();
                                                    }
                                                }
                                                int floor = ((int) Math.floor(Math.log(i18 - 1) / Math.log(2.0d))) + 1;
                                                int readBits8 = vorbisBitArray2.readBits(2);
                                                if (readBits8 > 0 && vorbisBitArray2.readBit()) {
                                                    vorbisBitArray2.skipBits(floor);
                                                }
                                                if (vorbisBitArray2.readBit()) {
                                                    vorbisBitArray2.skipBits(floor);
                                                }
                                                if (c == 0 && readBits8 == 0) {
                                                    vorbisBitArray2.skipBit();
                                                }
                                            } else if (readBits6 == 3) {
                                                TextRangeKt.readEscapedIntValue(vorbisBitArray2, 4, i7, i19);
                                                int readEscapedIntValue4 = TextRangeKt.readEscapedIntValue(vorbisBitArray2, 4, i7, i19);
                                                if (vorbisBitArray2.readBit()) {
                                                    TextRangeKt.readEscapedIntValue(vorbisBitArray2, i7, i19, 0);
                                                }
                                                vorbisBitArray2.skipBit();
                                                if (readEscapedIntValue4 > 0) {
                                                    vorbisBitArray2.skipBits(readEscapedIntValue4 * 8);
                                                }
                                            }
                                            i20++;
                                            i7 = 8;
                                            i8 = 1;
                                            i19 = 16;
                                        } else {
                                            if (vorbisBitArray2.readBit()) {
                                                int i21 = 8;
                                                int i22 = 1;
                                                int readEscapedIntValue5 = TextRangeKt.readEscapedIntValue(vorbisBitArray2, 2, 4, 8) + 1;
                                                int i23 = 0;
                                                bArr = null;
                                                while (i23 < readEscapedIntValue5) {
                                                    int readEscapedIntValue6 = TextRangeKt.readEscapedIntValue(vorbisBitArray2, 4, i21, 16);
                                                    int readEscapedIntValue7 = TextRangeKt.readEscapedIntValue(vorbisBitArray2, 4, i21, 16);
                                                    if (readEscapedIntValue6 == 7) {
                                                        int readBits9 = vorbisBitArray2.readBits(4) + i22;
                                                        vorbisBitArray2.skipBits(4);
                                                        byte[] bArr4 = new byte[readBits9];
                                                        for (int i24 = 0; i24 < readBits9; i24++) {
                                                            bArr4[i24] = (byte) vorbisBitArray2.readBits(i21);
                                                        }
                                                        bArr = bArr4;
                                                    } else {
                                                        vorbisBitArray2.skipBits(readEscapedIntValue7 * i21);
                                                    }
                                                    i23++;
                                                    i21 = 8;
                                                    i22 = 1;
                                                }
                                            } else {
                                                bArr = null;
                                            }
                                            switch (i3) {
                                                case 14700:
                                                case 16000:
                                                    d = 3.0d;
                                                    this.samplingRate = (int) (i3 * d);
                                                    this.standardFrameLength = (int) (i16 * d);
                                                    j = this.mainStreamLabel;
                                                    j2 = mpeghUtil$MhasPacketHeader.packetLabel;
                                                    if (j != j2) {
                                                        this.mainStreamLabel = j2;
                                                        String concat = readBits != -1 ? "mhm1".concat(String.format(".%02X", Integer.valueOf(readBits))) : "mhm1";
                                                        RegularImmutableList of = (bArr == null || bArr.length <= 0) ? null : ImmutableList.of((Object) Util.EMPTY_BYTE_ARRAY, (Object) bArr);
                                                        Format.Builder builder = new Format.Builder();
                                                        builder.id = this.formatId;
                                                        builder.sampleMimeType = MimeTypes.normalizeMimeType("audio/mhm1");
                                                        builder.sampleRate = this.samplingRate;
                                                        builder.codecs = concat;
                                                        builder.initializationData = of;
                                                        this.output.format(new Format(builder));
                                                    }
                                                    this.configFound = true;
                                                    break;
                                                case 22050:
                                                case 24000:
                                                    this.samplingRate = (int) (i3 * d);
                                                    this.standardFrameLength = (int) (i16 * d);
                                                    j = this.mainStreamLabel;
                                                    j2 = mpeghUtil$MhasPacketHeader.packetLabel;
                                                    if (j != j2) {
                                                    }
                                                    this.configFound = true;
                                                    break;
                                                case 29400:
                                                case 32000:
                                                case 58800:
                                                case 64000:
                                                    d = 1.5d;
                                                    this.samplingRate = (int) (i3 * d);
                                                    this.standardFrameLength = (int) (i16 * d);
                                                    j = this.mainStreamLabel;
                                                    j2 = mpeghUtil$MhasPacketHeader.packetLabel;
                                                    if (j != j2) {
                                                    }
                                                    this.configFound = true;
                                                    break;
                                                case 44100:
                                                case 48000:
                                                case 88200:
                                                case 96000:
                                                    d = 1.0d;
                                                    this.samplingRate = (int) (i3 * d);
                                                    this.standardFrameLength = (int) (i16 * d);
                                                    j = this.mainStreamLabel;
                                                    j2 = mpeghUtil$MhasPacketHeader.packetLabel;
                                                    if (j != j2) {
                                                    }
                                                    this.configFound = true;
                                                    break;
                                                default:
                                                    throw ParserException.createForUnsupportedContainerFeature("Unsupported sampling rate " + i3);
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (i15 == 17) {
                            byte[] bArr5 = parsableByteArray2.data;
                            VorbisBitArray vorbisBitArray3 = new VorbisBitArray(bArr5.length, bArr5);
                            if (vorbisBitArray3.readBit()) {
                                vorbisBitArray3.skipBits(2);
                                i2 = vorbisBitArray3.readBits(13);
                            } else {
                                i2 = 0;
                            }
                            this.truncationSamples = i2;
                        } else if (i15 == 2) {
                            if (this.configFound) {
                                this.rapPending = false;
                                i = 1;
                            } else {
                                i = 0;
                            }
                            double d2 = ((this.standardFrameLength - this.truncationSamples) * 1000000.0d) / this.samplingRate;
                            long round = Math.round(this.timeUs);
                            if (this.dataPending) {
                                this.dataPending = false;
                                this.timeUs = this.timeUsPending;
                            } else {
                                this.timeUs += d2;
                            }
                            this.output.sampleMetadata(round, i, this.frameBytes, 0, null);
                            this.configFound = false;
                            this.truncationSamples = 0;
                            this.frameBytes = 0;
                        }
                        this.state = 1;
                    }
                }
            } else {
                int i25 = this.flags;
                if ((i25 & 2) == 0) {
                    parsableByteArray.setPosition(parsableByteArray.limit);
                } else {
                    if ((i25 & 4) == 0) {
                        while (parsableByteArray.bytesLeft() > 0) {
                            int i26 = this.syncBytes << 8;
                            this.syncBytes = i26;
                            int readUnsignedByte = i26 | parsableByteArray.readUnsignedByte();
                            this.syncBytes = readUnsignedByte;
                            if ((readUnsignedByte & 16777215) == 12583333) {
                                parsableByteArray.setPosition(parsableByteArray.position - 3);
                                this.syncBytes = 0;
                            }
                        }
                    }
                    this.state = 1;
                }
            }
        }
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
        this.flags = i;
        if (!this.rapPending && (this.frameBytes != 0 || !this.headerDataFinished)) {
            this.dataPending = true;
        }
        if (j != -9223372036854775807L) {
            if (this.dataPending) {
                this.timeUsPending = j;
            } else {
                this.timeUs = j;
            }
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void seek() {
        this.state = 0;
        this.syncBytes = 0;
        this.headerScratchBytes.reset(2);
        this.payloadBytesRead = 0;
        this.frameBytes = 0;
        this.samplingRate = -2147483647;
        this.standardFrameLength = -1;
        this.truncationSamples = 0;
        this.mainStreamLabel = -1L;
        this.configFound = false;
        this.dataPending = false;
        this.headerDataFinished = true;
        this.rapPending = true;
        this.timeUs = -9.223372036854776E18d;
        this.timeUsPending = -9.223372036854776E18d;
    }
}
