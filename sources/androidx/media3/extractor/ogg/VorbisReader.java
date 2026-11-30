package androidx.media3.extractor.ogg;

import androidx.lifecycle.ViewModelProvider;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.MpegAudioUtil$Header;
import androidx.media3.extractor.VorbisBitArray;
import androidx.media3.extractor.VorbisUtil$Mode;
import coil.memory.RealStrongMemoryCache;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import okhttp3.Dispatcher;

/* loaded from: classes.dex */
public final class VorbisReader extends StreamReader {
    public ViewModelProvider commentHeader;
    public int previousPacketBlockSize;
    public boolean seenFirstAudioPacket;
    public MpegAudioUtil$Header vorbisIdHeader;
    public Dispatcher vorbisSetup;

    @Override // androidx.media3.extractor.ogg.StreamReader
    public final void onSeekEnd(long j) {
        this.currentGranule = j;
        this.seenFirstAudioPacket = j != 0;
        MpegAudioUtil$Header mpegAudioUtil$Header = this.vorbisIdHeader;
        this.previousPacketBlockSize = mpegAudioUtil$Header != null ? mpegAudioUtil$Header.bitrate : 0;
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    public final long preparePayload(ParsableByteArray parsableByteArray) {
        byte b = parsableByteArray.data[0];
        if ((b & 1) == 1) {
            return -1L;
        }
        Dispatcher dispatcher = this.vorbisSetup;
        Log.checkStateNotNull(dispatcher);
        boolean z = ((VorbisUtil$Mode[]) dispatcher.runningSyncCalls)[(b >> 1) & (255 >>> (8 - dispatcher.maxRequestsPerHost))].blockFlag;
        MpegAudioUtil$Header mpegAudioUtil$Header = (MpegAudioUtil$Header) dispatcher.executorServiceOrNull;
        int i = !z ? mpegAudioUtil$Header.bitrate : mpegAudioUtil$Header.samplesPerFrame;
        long j = this.seenFirstAudioPacket ? (this.previousPacketBlockSize + i) / 4 : 0;
        byte[] bArr = parsableByteArray.data;
        int length = bArr.length;
        int i2 = parsableByteArray.limit + 4;
        if (length < i2) {
            byte[] copyOf = Arrays.copyOf(bArr, i2);
            parsableByteArray.reset(copyOf.length, copyOf);
        } else {
            parsableByteArray.setLimit(i2);
        }
        byte[] bArr2 = parsableByteArray.data;
        int i3 = parsableByteArray.limit;
        bArr2[i3 - 4] = (byte) (j & 255);
        bArr2[i3 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i3 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i3 - 1] = (byte) ((j >>> 24) & 255);
        this.seenFirstAudioPacket = true;
        this.previousPacketBlockSize = i;
        return j;
    }

    /* JADX WARN: Type inference failed for: r1v46, types: [byte[], java.io.Serializable] */
    @Override // androidx.media3.extractor.ogg.StreamReader
    public final boolean readHeaders(ParsableByteArray parsableByteArray, long j, RealStrongMemoryCache realStrongMemoryCache) {
        Dispatcher dispatcher;
        MpegAudioUtil$Header mpegAudioUtil$Header;
        MpegAudioUtil$Header mpegAudioUtil$Header2;
        byte[] bArr;
        long j2;
        if (this.vorbisSetup != null) {
            ((Format) realStrongMemoryCache.weakMemoryCache).getClass();
            return false;
        }
        MpegAudioUtil$Header mpegAudioUtil$Header3 = this.vorbisIdHeader;
        int i = 4;
        if (mpegAudioUtil$Header3 == null) {
            AacUtil.verifyVorbisHeaderCapturePattern(1, parsableByteArray, false);
            parsableByteArray.readLittleEndianUnsignedIntToInt();
            int readUnsignedByte = parsableByteArray.readUnsignedByte();
            int readLittleEndianUnsignedIntToInt = parsableByteArray.readLittleEndianUnsignedIntToInt();
            int readLittleEndianInt = parsableByteArray.readLittleEndianInt();
            if (readLittleEndianInt <= 0) {
                readLittleEndianInt = -1;
            }
            int readLittleEndianInt2 = parsableByteArray.readLittleEndianInt();
            int i2 = readLittleEndianInt2 <= 0 ? -1 : readLittleEndianInt2;
            parsableByteArray.readLittleEndianInt();
            int readUnsignedByte2 = parsableByteArray.readUnsignedByte();
            int pow = (int) Math.pow(2.0d, readUnsignedByte2 & 15);
            int pow2 = (int) Math.pow(2.0d, (readUnsignedByte2 & 240) >> 4);
            parsableByteArray.readUnsignedByte();
            ?? copyOf = Arrays.copyOf(parsableByteArray.data, parsableByteArray.limit);
            MpegAudioUtil$Header mpegAudioUtil$Header4 = new MpegAudioUtil$Header();
            mpegAudioUtil$Header4.version = readUnsignedByte;
            mpegAudioUtil$Header4.frameSize = readLittleEndianUnsignedIntToInt;
            mpegAudioUtil$Header4.sampleRate = readLittleEndianInt;
            mpegAudioUtil$Header4.channels = i2;
            mpegAudioUtil$Header4.bitrate = pow;
            mpegAudioUtil$Header4.samplesPerFrame = pow2;
            mpegAudioUtil$Header4.mimeType = copyOf;
            this.vorbisIdHeader = mpegAudioUtil$Header4;
        } else {
            ViewModelProvider viewModelProvider = this.commentHeader;
            if (viewModelProvider == null) {
                this.commentHeader = AacUtil.readVorbisCommentHeader(parsableByteArray, true, true);
            } else {
                int i3 = parsableByteArray.limit;
                byte[] bArr2 = new byte[i3];
                System.arraycopy(parsableByteArray.data, 0, bArr2, 0, i3);
                int i4 = 5;
                AacUtil.verifyVorbisHeaderCapturePattern(5, parsableByteArray, false);
                int readUnsignedByte3 = parsableByteArray.readUnsignedByte() + 1;
                VorbisBitArray vorbisBitArray = new VorbisBitArray(parsableByteArray.data);
                vorbisBitArray.skipBits(parsableByteArray.position * 8);
                int i5 = 0;
                while (true) {
                    int i6 = 2;
                    int i7 = 16;
                    if (i5 >= readUnsignedByte3) {
                        MpegAudioUtil$Header mpegAudioUtil$Header5 = mpegAudioUtil$Header3;
                        byte[] bArr3 = bArr2;
                        int i8 = 6;
                        int readBits = vorbisBitArray.readBits(6) + 1;
                        for (int i9 = 0; i9 < readBits; i9++) {
                            if (vorbisBitArray.readBits(16) != 0) {
                                throw ParserException.createForMalformedContainer(null, "placeholder of time domain transforms not zeroed out");
                            }
                        }
                        int readBits2 = vorbisBitArray.readBits(6) + 1;
                        int i10 = 0;
                        while (true) {
                            int i11 = 3;
                            if (i10 < readBits2) {
                                int readBits3 = vorbisBitArray.readBits(i7);
                                if (readBits3 == 0) {
                                    int i12 = 8;
                                    vorbisBitArray.skipBits(8);
                                    vorbisBitArray.skipBits(16);
                                    vorbisBitArray.skipBits(16);
                                    vorbisBitArray.skipBits(6);
                                    vorbisBitArray.skipBits(8);
                                    int readBits4 = vorbisBitArray.readBits(4) + 1;
                                    int i13 = 0;
                                    while (i13 < readBits4) {
                                        vorbisBitArray.skipBits(i12);
                                        i13++;
                                        i12 = 8;
                                    }
                                } else {
                                    if (readBits3 != 1) {
                                        throw ParserException.createForMalformedContainer(null, "floor type greater than 1 not decodable: " + readBits3);
                                    }
                                    int readBits5 = vorbisBitArray.readBits(5);
                                    int[] iArr = new int[readBits5];
                                    int i14 = -1;
                                    for (int i15 = 0; i15 < readBits5; i15++) {
                                        int readBits6 = vorbisBitArray.readBits(4);
                                        iArr[i15] = readBits6;
                                        if (readBits6 > i14) {
                                            i14 = readBits6;
                                        }
                                    }
                                    int i16 = i14 + 1;
                                    int[] iArr2 = new int[i16];
                                    int i17 = 0;
                                    while (i17 < i16) {
                                        iArr2[i17] = vorbisBitArray.readBits(i11) + 1;
                                        int readBits7 = vorbisBitArray.readBits(i6);
                                        int i18 = 8;
                                        if (readBits7 > 0) {
                                            vorbisBitArray.skipBits(8);
                                        }
                                        int i19 = 0;
                                        while (i19 < (1 << readBits7)) {
                                            vorbisBitArray.skipBits(i18);
                                            i19++;
                                            i18 = 8;
                                        }
                                        i17++;
                                        i11 = 3;
                                        i6 = 2;
                                    }
                                    vorbisBitArray.skipBits(i6);
                                    int readBits8 = vorbisBitArray.readBits(4);
                                    int i20 = 0;
                                    int i21 = 0;
                                    for (int i22 = 0; i22 < readBits5; i22++) {
                                        i20 += iArr2[iArr[i22]];
                                        while (i21 < i20) {
                                            vorbisBitArray.skipBits(readBits8);
                                            i21++;
                                        }
                                    }
                                }
                                i10++;
                                i8 = 6;
                                i7 = 16;
                                i6 = 2;
                            } else {
                                int readBits9 = vorbisBitArray.readBits(i8) + 1;
                                int i23 = 0;
                                while (i23 < readBits9) {
                                    if (vorbisBitArray.readBits(16) > 2) {
                                        throw ParserException.createForMalformedContainer(null, "residueType greater than 2 is not decodable");
                                    }
                                    vorbisBitArray.skipBits(24);
                                    vorbisBitArray.skipBits(24);
                                    vorbisBitArray.skipBits(24);
                                    int readBits10 = vorbisBitArray.readBits(i8) + 1;
                                    int i24 = 8;
                                    vorbisBitArray.skipBits(8);
                                    int[] iArr3 = new int[readBits10];
                                    for (int i25 = 0; i25 < readBits10; i25++) {
                                        iArr3[i25] = ((vorbisBitArray.readBit() ? vorbisBitArray.readBits(5) : 0) * 8) + vorbisBitArray.readBits(3);
                                    }
                                    int i26 = 0;
                                    while (i26 < readBits10) {
                                        int i27 = 0;
                                        while (i27 < i24) {
                                            if ((iArr3[i26] & (1 << i27)) != 0) {
                                                vorbisBitArray.skipBits(i24);
                                            }
                                            i27++;
                                            i24 = 8;
                                        }
                                        i26++;
                                        i24 = 8;
                                    }
                                    i23++;
                                    i8 = 6;
                                }
                                int readBits11 = vorbisBitArray.readBits(i8) + 1;
                                int i28 = 0;
                                while (i28 < readBits11) {
                                    int readBits12 = vorbisBitArray.readBits(16);
                                    if (readBits12 != 0) {
                                        Log.e("VorbisUtil", "mapping type other than 0 not supported: " + readBits12);
                                        mpegAudioUtil$Header = mpegAudioUtil$Header5;
                                    } else {
                                        int readBits13 = vorbisBitArray.readBit() ? vorbisBitArray.readBits(4) + 1 : 1;
                                        boolean readBit = vorbisBitArray.readBit();
                                        mpegAudioUtil$Header = mpegAudioUtil$Header5;
                                        int i29 = mpegAudioUtil$Header.version;
                                        if (readBit) {
                                            int readBits14 = vorbisBitArray.readBits(8) + 1;
                                            for (int i30 = 0; i30 < readBits14; i30++) {
                                                int i31 = i29 - 1;
                                                vorbisBitArray.skipBits(AacUtil.iLog(i31));
                                                vorbisBitArray.skipBits(AacUtil.iLog(i31));
                                            }
                                        }
                                        if (vorbisBitArray.readBits(2) != 0) {
                                            throw ParserException.createForMalformedContainer(null, "to reserved bits must be zero after mapping coupling steps");
                                        }
                                        if (readBits13 > 1) {
                                            for (int i32 = 0; i32 < i29; i32++) {
                                                vorbisBitArray.skipBits(4);
                                            }
                                        }
                                        for (int i33 = 0; i33 < readBits13; i33++) {
                                            vorbisBitArray.skipBits(8);
                                            vorbisBitArray.skipBits(8);
                                            vorbisBitArray.skipBits(8);
                                        }
                                    }
                                    i28++;
                                    mpegAudioUtil$Header5 = mpegAudioUtil$Header;
                                }
                                MpegAudioUtil$Header mpegAudioUtil$Header6 = mpegAudioUtil$Header5;
                                int readBits15 = vorbisBitArray.readBits(6);
                                int i34 = readBits15 + 1;
                                VorbisUtil$Mode[] vorbisUtil$ModeArr = new VorbisUtil$Mode[i34];
                                for (int i35 = 0; i35 < i34; i35++) {
                                    boolean readBit2 = vorbisBitArray.readBit();
                                    vorbisBitArray.readBits(16);
                                    vorbisBitArray.readBits(16);
                                    vorbisBitArray.readBits(8);
                                    VorbisUtil$Mode vorbisUtil$Mode = new VorbisUtil$Mode();
                                    vorbisUtil$Mode.blockFlag = readBit2;
                                    vorbisUtil$ModeArr[i35] = vorbisUtil$Mode;
                                }
                                if (!vorbisBitArray.readBit()) {
                                    throw ParserException.createForMalformedContainer(null, "framing bit after modes not set as expected");
                                }
                                dispatcher = new Dispatcher(mpegAudioUtil$Header6, viewModelProvider, bArr3, vorbisUtil$ModeArr, AacUtil.iLog(readBits15));
                            }
                        }
                    } else {
                        if (vorbisBitArray.readBits(24) != 5653314) {
                            throw ParserException.createForMalformedContainer(null, "expected code book to start with [0x56, 0x43, 0x42] at " + ((vorbisBitArray.byteOffset * 8) + vorbisBitArray.bitOffset));
                        }
                        int readBits16 = vorbisBitArray.readBits(16);
                        int readBits17 = vorbisBitArray.readBits(24);
                        if (vorbisBitArray.readBit()) {
                            vorbisBitArray.skipBits(i4);
                            for (int i36 = 0; i36 < readBits17; i36 += vorbisBitArray.readBits(AacUtil.iLog(readBits17 - i36))) {
                            }
                        } else {
                            boolean readBit3 = vorbisBitArray.readBit();
                            for (int i37 = 0; i37 < readBits17; i37++) {
                                if (!readBit3) {
                                    vorbisBitArray.skipBits(i4);
                                } else if (vorbisBitArray.readBit()) {
                                    vorbisBitArray.skipBits(i4);
                                }
                            }
                        }
                        int readBits18 = vorbisBitArray.readBits(i);
                        if (readBits18 > 2) {
                            throw ParserException.createForMalformedContainer(null, "lookup type greater than 2 not decodable: " + readBits18);
                        }
                        if (readBits18 == 1 || readBits18 == 2) {
                            vorbisBitArray.skipBits(32);
                            vorbisBitArray.skipBits(32);
                            int readBits19 = vorbisBitArray.readBits(i) + 1;
                            vorbisBitArray.skipBits(1);
                            if (readBits18 != 1) {
                                mpegAudioUtil$Header2 = mpegAudioUtil$Header3;
                                bArr = bArr2;
                                j2 = readBits17 * readBits16;
                            } else if (readBits16 != 0) {
                                mpegAudioUtil$Header2 = mpegAudioUtil$Header3;
                                bArr = bArr2;
                                j2 = (long) Math.floor(Math.pow(readBits17, 1.0d / readBits16));
                            } else {
                                mpegAudioUtil$Header2 = mpegAudioUtil$Header3;
                                bArr = bArr2;
                                j2 = 0;
                            }
                            vorbisBitArray.skipBits((int) (j2 * readBits19));
                        } else {
                            mpegAudioUtil$Header2 = mpegAudioUtil$Header3;
                            bArr = bArr2;
                        }
                        i5++;
                        mpegAudioUtil$Header3 = mpegAudioUtil$Header2;
                        bArr2 = bArr;
                        i = 4;
                        i4 = 5;
                    }
                }
            }
        }
        dispatcher = null;
        this.vorbisSetup = dispatcher;
        if (dispatcher == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        MpegAudioUtil$Header mpegAudioUtil$Header7 = (MpegAudioUtil$Header) dispatcher.executorServiceOrNull;
        arrayList.add((byte[]) mpegAudioUtil$Header7.mimeType);
        arrayList.add((byte[]) dispatcher.runningAsyncCalls);
        Metadata parseVorbisComments = AacUtil.parseVorbisComments(ImmutableList.copyOf((String[]) ((ViewModelProvider) dispatcher.readyAsyncCalls).impl));
        Format.Builder builder = new Format.Builder();
        builder.sampleMimeType = MimeTypes.normalizeMimeType("audio/vorbis");
        builder.averageBitrate = mpegAudioUtil$Header7.channels;
        builder.peakBitrate = mpegAudioUtil$Header7.sampleRate;
        builder.channelCount = mpegAudioUtil$Header7.version;
        builder.sampleRate = mpegAudioUtil$Header7.frameSize;
        builder.initializationData = arrayList;
        builder.metadata = parseVorbisComments;
        realStrongMemoryCache.weakMemoryCache = new Format(builder);
        return true;
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    public final void reset(boolean z) {
        super.reset(z);
        if (z) {
            this.vorbisSetup = null;
            this.vorbisIdHeader = null;
            this.commentHeader = null;
        }
        this.previousPacketBlockSize = 0;
        this.seenFirstAudioPacket = false;
    }
}
