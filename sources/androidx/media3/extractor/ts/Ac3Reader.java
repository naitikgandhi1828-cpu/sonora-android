package androidx.media3.extractor.ts;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.Ac4Util$SyncFrameInfo;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.VorbisBitArray;
import androidx.media3.extractor.ts.TsPayloadReader;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.Objects;

/* loaded from: classes.dex */
public final class Ac3Reader implements ElementaryStreamReader {
    public final /* synthetic */ int $r8$classId;
    public int bytesRead;
    public Format format;
    public String formatId;
    public final VorbisBitArray headerScratchBits;
    public final ParsableByteArray headerScratchBytes;
    public final String language;
    public boolean lastByteWas0B;
    public TrackOutput output;
    public final int roleFlags;
    public long sampleDurationUs;
    public int sampleSize;
    public int state;
    public long timeUs;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Ac3Reader() {
        this(0, 0, null);
        this.$r8$classId = 0;
    }

    private final void packetFinished$androidx$media3$extractor$ts$Ac3Reader(boolean z) {
    }

    private final void packetFinished$androidx$media3$extractor$ts$Ac4Reader(boolean z) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03b4  */
    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void consume(ParsableByteArray parsableByteArray) {
        int i;
        int ac3SyncframeSize;
        int i2;
        int i3;
        int i4;
        String str;
        int i5;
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
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Log.checkStateNotNull(this.output);
                while (parsableByteArray.bytesLeft() > 0) {
                    int i17 = this.state;
                    ParsableByteArray parsableByteArray2 = this.headerScratchBytes;
                    if (i17 == 0) {
                        while (true) {
                            if (parsableByteArray.bytesLeft() <= 0) {
                                break;
                            }
                            if (this.lastByteWas0B) {
                                int readUnsignedByte = parsableByteArray.readUnsignedByte();
                                if (readUnsignedByte == 119) {
                                    this.lastByteWas0B = false;
                                    this.state = 1;
                                    byte[] bArr = parsableByteArray2.data;
                                    bArr[0] = 11;
                                    bArr[1] = 119;
                                    this.bytesRead = 2;
                                } else {
                                    this.lastByteWas0B = readUnsignedByte == 11;
                                }
                            } else {
                                this.lastByteWas0B = parsableByteArray.readUnsignedByte() == 11;
                            }
                        }
                    } else if (i17 == 1) {
                        byte[] bArr2 = parsableByteArray2.data;
                        int min = Math.min(parsableByteArray.bytesLeft(), 128 - this.bytesRead);
                        parsableByteArray.readBytes(bArr2, this.bytesRead, min);
                        int i18 = this.bytesRead + min;
                        this.bytesRead = i18;
                        if (i18 == 128) {
                            VorbisBitArray vorbisBitArray = this.headerScratchBits;
                            vorbisBitArray.setPosition(0);
                            int position = vorbisBitArray.getPosition();
                            vorbisBitArray.skipBits(40);
                            Object[] objArr = vorbisBitArray.readBits(5) > 10;
                            vorbisBitArray.setPosition(position);
                            int[] iArr = AacUtil.CHANNEL_COUNT_BY_ACMOD;
                            int[] iArr2 = AacUtil.SAMPLE_RATE_BY_FSCOD;
                            if (objArr == true) {
                                vorbisBitArray.skipBits(16);
                                int readBits = vorbisBitArray.readBits(2);
                                char c = readBits != 0 ? readBits != 1 ? readBits != 2 ? (char) 65535 : (char) 2 : (char) 1 : (char) 0;
                                vorbisBitArray.skipBits(3);
                                ac3SyncframeSize = (vorbisBitArray.readBits(11) + 1) * 2;
                                int readBits2 = vorbisBitArray.readBits(2);
                                if (readBits2 == 3) {
                                    i5 = AacUtil.SAMPLE_RATE_BY_FSCOD2[vorbisBitArray.readBits(2)];
                                    i6 = 3;
                                    i7 = 6;
                                } else {
                                    int readBits3 = vorbisBitArray.readBits(2);
                                    int i19 = AacUtil.BLOCKS_PER_SYNCFRAME_BY_NUMBLKSCOD[readBits3];
                                    i5 = iArr2[readBits2];
                                    i6 = readBits3;
                                    i7 = i19;
                                }
                                i4 = i7 * 256;
                                int i20 = (ac3SyncframeSize * i5) / (i7 * 32);
                                int readBits4 = vorbisBitArray.readBits(3);
                                boolean readBit = vorbisBitArray.readBit();
                                i3 = iArr[readBits4] + (readBit ? 1 : 0);
                                vorbisBitArray.skipBits(10);
                                if (vorbisBitArray.readBit()) {
                                    vorbisBitArray.skipBits(8);
                                }
                                if (readBits4 == 0) {
                                    vorbisBitArray.skipBits(5);
                                    if (vorbisBitArray.readBit()) {
                                        vorbisBitArray.skipBits(8);
                                    }
                                }
                                if (c == 1 && vorbisBitArray.readBit()) {
                                    vorbisBitArray.skipBits(16);
                                }
                                if (vorbisBitArray.readBit()) {
                                    if (readBits4 > 2) {
                                        vorbisBitArray.skipBits(2);
                                    }
                                    if ((readBits4 & 1) == 0 || readBits4 <= 2) {
                                        i12 = 6;
                                    } else {
                                        i12 = 6;
                                        vorbisBitArray.skipBits(6);
                                    }
                                    if ((readBits4 & 4) != 0) {
                                        vorbisBitArray.skipBits(i12);
                                    }
                                    if (readBit && vorbisBitArray.readBit()) {
                                        vorbisBitArray.skipBits(5);
                                    }
                                    if (c == 0) {
                                        if (vorbisBitArray.readBit()) {
                                            i13 = 6;
                                            vorbisBitArray.skipBits(6);
                                        } else {
                                            i13 = 6;
                                        }
                                        if (readBits4 == 0 && vorbisBitArray.readBit()) {
                                            vorbisBitArray.skipBits(i13);
                                        }
                                        if (vorbisBitArray.readBit()) {
                                            vorbisBitArray.skipBits(i13);
                                        }
                                        int readBits5 = vorbisBitArray.readBits(2);
                                        if (readBits5 == 1) {
                                            vorbisBitArray.skipBits(5);
                                            i15 = 2;
                                        } else {
                                            if (readBits5 == 2) {
                                                vorbisBitArray.skipBits(12);
                                            } else if (readBits5 == 3) {
                                                int readBits6 = vorbisBitArray.readBits(5);
                                                if (vorbisBitArray.readBit()) {
                                                    vorbisBitArray.skipBits(5);
                                                    if (vorbisBitArray.readBit()) {
                                                        i16 = 4;
                                                        vorbisBitArray.skipBits(4);
                                                    } else {
                                                        i16 = 4;
                                                    }
                                                    if (vorbisBitArray.readBit()) {
                                                        vorbisBitArray.skipBits(i16);
                                                    }
                                                    if (vorbisBitArray.readBit()) {
                                                        vorbisBitArray.skipBits(i16);
                                                    }
                                                    if (vorbisBitArray.readBit()) {
                                                        vorbisBitArray.skipBits(i16);
                                                    }
                                                    if (vorbisBitArray.readBit()) {
                                                        vorbisBitArray.skipBits(i16);
                                                    }
                                                    if (vorbisBitArray.readBit()) {
                                                        vorbisBitArray.skipBits(i16);
                                                    }
                                                    if (vorbisBitArray.readBit()) {
                                                        vorbisBitArray.skipBits(i16);
                                                    }
                                                    if (vorbisBitArray.readBit()) {
                                                        if (vorbisBitArray.readBit()) {
                                                            vorbisBitArray.skipBits(i16);
                                                        }
                                                        if (vorbisBitArray.readBit()) {
                                                            vorbisBitArray.skipBits(i16);
                                                        }
                                                    }
                                                }
                                                if (vorbisBitArray.readBit()) {
                                                    vorbisBitArray.skipBits(5);
                                                    if (vorbisBitArray.readBit()) {
                                                        vorbisBitArray.skipBits(7);
                                                        if (vorbisBitArray.readBit()) {
                                                            i14 = 8;
                                                            vorbisBitArray.skipBits(8);
                                                            i15 = 2;
                                                            vorbisBitArray.skipBits((readBits6 + 2) * i14);
                                                            vorbisBitArray.byteAlign();
                                                        }
                                                    }
                                                }
                                                i14 = 8;
                                                i15 = 2;
                                                vorbisBitArray.skipBits((readBits6 + 2) * i14);
                                                vorbisBitArray.byteAlign();
                                            }
                                            i15 = 2;
                                        }
                                        if (readBits4 < i15) {
                                            if (vorbisBitArray.readBit()) {
                                                vorbisBitArray.skipBits(14);
                                            }
                                            if (readBits4 == 0 && vorbisBitArray.readBit()) {
                                                vorbisBitArray.skipBits(14);
                                            }
                                        }
                                        if (vorbisBitArray.readBit()) {
                                            i8 = i6;
                                            if (i8 == 0) {
                                                vorbisBitArray.skipBits(5);
                                            } else {
                                                int i21 = 5;
                                                int i22 = 0;
                                                while (i22 < i7) {
                                                    if (vorbisBitArray.readBit()) {
                                                        vorbisBitArray.skipBits(i21);
                                                    }
                                                    i22++;
                                                    i21 = 5;
                                                }
                                            }
                                            if (vorbisBitArray.readBit()) {
                                                i9 = 3;
                                            } else {
                                                vorbisBitArray.skipBits(5);
                                                if (readBits4 == 2) {
                                                    vorbisBitArray.skipBits(4);
                                                }
                                                if (readBits4 >= 6) {
                                                    vorbisBitArray.skipBits(2);
                                                }
                                                if (vorbisBitArray.readBit()) {
                                                    i11 = 8;
                                                    vorbisBitArray.skipBits(8);
                                                } else {
                                                    i11 = 8;
                                                }
                                                if (readBits4 == 0 && vorbisBitArray.readBit()) {
                                                    vorbisBitArray.skipBits(i11);
                                                }
                                                i9 = 3;
                                                if (readBits2 < 3) {
                                                    vorbisBitArray.skipBit();
                                                }
                                            }
                                            if (c == 0 && i8 != i9) {
                                                vorbisBitArray.skipBit();
                                            }
                                            if (c == 2 || !(i8 == i9 || vorbisBitArray.readBit())) {
                                                i10 = 6;
                                            } else {
                                                i10 = 6;
                                                vorbisBitArray.skipBits(6);
                                            }
                                            str = (!vorbisBitArray.readBit() && vorbisBitArray.readBits(i10) == 1 && vorbisBitArray.readBits(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
                                            i = i20;
                                        }
                                    }
                                }
                                i8 = i6;
                                if (vorbisBitArray.readBit()) {
                                }
                                if (c == 0) {
                                    vorbisBitArray.skipBit();
                                }
                                if (c == 2) {
                                }
                                i10 = 6;
                                if (!vorbisBitArray.readBit()) {
                                }
                                i = i20;
                            } else {
                                vorbisBitArray.skipBits(32);
                                int readBits7 = vorbisBitArray.readBits(2);
                                String str2 = readBits7 == 3 ? null : "audio/ac3";
                                int readBits8 = vorbisBitArray.readBits(6);
                                i = AacUtil.BITRATE_BY_HALF_FRMSIZECOD[readBits8 / 2] * 1000;
                                ac3SyncframeSize = AacUtil.getAc3SyncframeSize(readBits7, readBits8);
                                vorbisBitArray.skipBits(8);
                                int readBits9 = vorbisBitArray.readBits(3);
                                if ((readBits9 & 1) == 0 || readBits9 == 1) {
                                    i2 = 2;
                                } else {
                                    i2 = 2;
                                    vorbisBitArray.skipBits(2);
                                }
                                if ((readBits9 & 4) != 0) {
                                    vorbisBitArray.skipBits(i2);
                                }
                                if (readBits9 == i2) {
                                    vorbisBitArray.skipBits(i2);
                                }
                                int i23 = readBits7 < 3 ? iArr2[readBits7] : -1;
                                i3 = iArr[readBits9] + (vorbisBitArray.readBit() ? 1 : 0);
                                i4 = 1536;
                                str = str2;
                                i5 = i23;
                            }
                            Format format = this.format;
                            if (format == null || i3 != format.channelCount || i5 != format.sampleRate || !Objects.equals(str, format.sampleMimeType)) {
                                Format.Builder builder = new Format.Builder();
                                builder.id = this.formatId;
                                builder.sampleMimeType = MimeTypes.normalizeMimeType(str);
                                builder.channelCount = i3;
                                builder.sampleRate = i5;
                                builder.language = this.language;
                                builder.roleFlags = this.roleFlags;
                                builder.peakBitrate = i;
                                if ("audio/ac3".equals(str)) {
                                    builder.averageBitrate = i;
                                }
                                Format format2 = new Format(builder);
                                this.format = format2;
                                this.output.format(format2);
                            }
                            this.sampleSize = ac3SyncframeSize;
                            this.sampleDurationUs = (i4 * 1000000) / this.format.sampleRate;
                            parsableByteArray2.setPosition(0);
                            this.output.sampleData(parsableByteArray2, 128, 0);
                            this.state = 2;
                        }
                    } else if (i17 == 2) {
                        int min2 = Math.min(parsableByteArray.bytesLeft(), this.sampleSize - this.bytesRead);
                        this.output.sampleData(parsableByteArray, min2, 0);
                        int i24 = this.bytesRead + min2;
                        this.bytesRead = i24;
                        if (i24 == this.sampleSize) {
                            Log.checkState(this.timeUs != -9223372036854775807L);
                            this.output.sampleMetadata(this.timeUs, 1, this.sampleSize, 0, null);
                            this.timeUs += this.sampleDurationUs;
                            this.state = 0;
                        }
                    }
                }
                break;
            default:
                Log.checkStateNotNull(this.output);
                while (parsableByteArray.bytesLeft() > 0) {
                    int i25 = this.state;
                    ParsableByteArray parsableByteArray3 = this.headerScratchBytes;
                    if (i25 == 0) {
                        while (parsableByteArray.bytesLeft() > 0) {
                            if (this.lastByteWas0B) {
                                int readUnsignedByte2 = parsableByteArray.readUnsignedByte();
                                this.lastByteWas0B = readUnsignedByte2 == 172;
                                if (readUnsignedByte2 == 64 || readUnsignedByte2 == 65) {
                                    Object[] objArr2 = readUnsignedByte2 == 65;
                                    this.state = 1;
                                    byte[] bArr3 = parsableByteArray3.data;
                                    bArr3[0] = -84;
                                    bArr3[1] = (byte) (objArr2 == true ? 65 : 64);
                                    this.bytesRead = 2;
                                }
                            } else {
                                this.lastByteWas0B = parsableByteArray.readUnsignedByte() == 172;
                            }
                        }
                    } else if (i25 == 1) {
                        byte[] bArr4 = parsableByteArray3.data;
                        int min3 = Math.min(parsableByteArray.bytesLeft(), 16 - this.bytesRead);
                        parsableByteArray.readBytes(bArr4, this.bytesRead, min3);
                        int i26 = this.bytesRead + min3;
                        this.bytesRead = i26;
                        if (i26 == 16) {
                            VorbisBitArray vorbisBitArray2 = this.headerScratchBits;
                            vorbisBitArray2.setPosition(0);
                            Ac4Util$SyncFrameInfo parseAc4SyncframeInfo = AacUtil.parseAc4SyncframeInfo(vorbisBitArray2);
                            Format format3 = this.format;
                            int i27 = parseAc4SyncframeInfo.sampleRate;
                            if (format3 == null || 2 != format3.channelCount || i27 != format3.sampleRate || !"audio/ac4".equals(format3.sampleMimeType)) {
                                Format.Builder builder2 = new Format.Builder();
                                builder2.id = this.formatId;
                                builder2.sampleMimeType = MimeTypes.normalizeMimeType("audio/ac4");
                                builder2.channelCount = 2;
                                builder2.sampleRate = i27;
                                builder2.language = this.language;
                                builder2.roleFlags = this.roleFlags;
                                Format format4 = new Format(builder2);
                                this.format = format4;
                                this.output.format(format4);
                            }
                            this.sampleSize = parseAc4SyncframeInfo.frameSize;
                            this.sampleDurationUs = (parseAc4SyncframeInfo.sampleCount * 1000000) / this.format.sampleRate;
                            parsableByteArray3.setPosition(0);
                            this.output.sampleData(parsableByteArray3, 16, 0);
                            this.state = 2;
                        }
                    } else if (i25 == 2) {
                        int min4 = Math.min(parsableByteArray.bytesLeft(), this.sampleSize - this.bytesRead);
                        this.output.sampleData(parsableByteArray, min4, 0);
                        int i28 = this.bytesRead + min4;
                        this.bytesRead = i28;
                        if (i28 == this.sampleSize) {
                            Log.checkState(this.timeUs != -9223372036854775807L);
                            this.output.sampleMetadata(this.timeUs, 1, this.sampleSize, 0, null);
                            this.timeUs += this.sampleDurationUs;
                            this.state = 0;
                        }
                    }
                }
                break;
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void createTracks(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                trackIdGenerator.generateNewId();
                trackIdGenerator.maybeThrowUninitializedError();
                this.formatId = trackIdGenerator.formatId;
                trackIdGenerator.maybeThrowUninitializedError();
                this.output = extractorOutput.track(trackIdGenerator.trackId, 1);
                break;
            default:
                trackIdGenerator.generateNewId();
                trackIdGenerator.maybeThrowUninitializedError();
                this.formatId = trackIdGenerator.formatId;
                trackIdGenerator.maybeThrowUninitializedError();
                this.output = extractorOutput.track(trackIdGenerator.trackId, 1);
                break;
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void packetFinished(boolean z) {
        int i = this.$r8$classId;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void packetStarted(long j, int i) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.timeUs = j;
                break;
            default:
                this.timeUs = j;
                break;
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void seek() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.state = 0;
                this.bytesRead = 0;
                this.lastByteWas0B = false;
                this.timeUs = -9223372036854775807L;
                break;
            default:
                this.state = 0;
                this.bytesRead = 0;
                this.lastByteWas0B = false;
                this.timeUs = -9223372036854775807L;
                break;
        }
    }

    public Ac3Reader(int i, int i2, String str) {
        this.$r8$classId = i2;
        switch (i2) {
            case 1:
                VorbisBitArray vorbisBitArray = new VorbisBitArray(16, new byte[16]);
                this.headerScratchBits = vorbisBitArray;
                this.headerScratchBytes = new ParsableByteArray(vorbisBitArray.data);
                this.state = 0;
                this.bytesRead = 0;
                this.lastByteWas0B = false;
                this.timeUs = -9223372036854775807L;
                this.language = str;
                this.roleFlags = i;
                break;
            default:
                VorbisBitArray vorbisBitArray2 = new VorbisBitArray(128, new byte[128]);
                this.headerScratchBits = vorbisBitArray2;
                this.headerScratchBytes = new ParsableByteArray(vorbisBitArray2.data);
                this.state = 0;
                this.timeUs = -9223372036854775807L;
                this.language = str;
                this.roleFlags = i;
                break;
        }
    }
}
