package androidx.media3.extractor.mp4;

import android.util.Pair;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.text.modifiers.SelectionController$modifier$1;
import androidx.compose.foundation.text.selection.MouseSelectionObserver;
import androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$$ExternalSyntheticLambda0;
import androidx.compose.foundation.text.selection.SelectionManager;
import androidx.compose.foundation.text.selection.SelectionRegistrar;
import androidx.compose.foundation.text.selection.SelectionRegistrarImpl;
import androidx.compose.foundation.text.selection.SelectionRegistrarKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.emoji2.text.MetadataRepo;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimedValueQueue;
import androidx.media3.common.util.Util;
import androidx.media3.container.Mp4Box$ContainerBox;
import androidx.media3.container.Mp4Box$LeafBox;
import androidx.media3.container.Mp4TimestampData;
import androidx.media3.decoder.Buffer;
import androidx.media3.exoplayer.audio.AudioOffloadSupport;
import androidx.media3.exoplayer.upstream.Allocation;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.Ac4Util$Ac4Presentation;
import androidx.media3.extractor.AvcConfig;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.FlacStreamMetadata;
import androidx.media3.extractor.GaplessInfoHolder;
import androidx.media3.extractor.HevcConfig;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.VorbisBitArray;
import androidx.media3.extractor.ogg.OggSeeker;
import androidx.media3.extractor.wav.WavFormat;
import coil.memory.RealStrongMemoryCache;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import kotlin.time.DurationKt;
import okhttp3.internal.http2.Huffman;

/* loaded from: classes.dex */
public abstract class BoxParser {
    public static final byte[] opusMagic;

    public final class ChunkIterator {
        public final ParsableByteArray chunkOffsets;
        public final boolean chunkOffsetsAreLongs;
        public int index;
        public final int length;
        public int nextSamplesPerChunkChangeIndex;
        public int numSamples;
        public long offset;
        public int remainingSamplesPerChunkChanges;
        public final ParsableByteArray stsc;

        public ChunkIterator(ParsableByteArray parsableByteArray, ParsableByteArray parsableByteArray2, boolean z) {
            this.stsc = parsableByteArray;
            this.chunkOffsets = parsableByteArray2;
            this.chunkOffsetsAreLongs = z;
            parsableByteArray2.setPosition(12);
            this.length = parsableByteArray2.readUnsignedIntToInt();
            parsableByteArray.setPosition(12);
            this.remainingSamplesPerChunkChanges = parsableByteArray.readUnsignedIntToInt();
            AacUtil.checkContainerInput("first_chunk must be 1", parsableByteArray.readInt() == 1);
            this.index = -1;
        }

        public final boolean moveNext() {
            int i = this.index + 1;
            this.index = i;
            if (i == this.length) {
                return false;
            }
            boolean z = this.chunkOffsetsAreLongs;
            ParsableByteArray parsableByteArray = this.chunkOffsets;
            this.offset = z ? parsableByteArray.readUnsignedLongToLong() : parsableByteArray.readUnsignedInt();
            if (this.index == this.nextSamplesPerChunkChangeIndex) {
                ParsableByteArray parsableByteArray2 = this.stsc;
                this.numSamples = parsableByteArray2.readUnsignedIntToInt();
                parsableByteArray2.skipBytes(4);
                int i2 = this.remainingSamplesPerChunkChanges - 1;
                this.remainingSamplesPerChunkChanges = i2;
                this.nextSamplesPerChunkChangeIndex = i2 > 0 ? parsableByteArray2.readUnsignedIntToInt() - 1 : -1;
            }
            return true;
        }
    }

    public interface SampleSizeBox {
        int getFixedSampleSize();

        int getSampleCount();

        int readNextSampleSize();
    }

    public final class StriData {
        public boolean eyeViewsReversed;
        public boolean hasLeftEyeView;
        public boolean hasRightEyeView;

        public AudioOffloadSupport build() {
            if (this.hasLeftEyeView || !(this.hasRightEyeView || this.eyeViewsReversed)) {
                return new AudioOffloadSupport(this);
            }
            throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupported is false");
        }
    }

    static {
        int i = Util.SDK_INT;
        opusMagic = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static EsdsData parseEsdsFromParent(int i, ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(i + 12);
        parsableByteArray.skipBytes(1);
        parseExpandableClassSize(parsableByteArray);
        parsableByteArray.skipBytes(2);
        int readUnsignedByte = parsableByteArray.readUnsignedByte();
        if ((readUnsignedByte & 128) != 0) {
            parsableByteArray.skipBytes(2);
        }
        if ((readUnsignedByte & 64) != 0) {
            parsableByteArray.skipBytes(parsableByteArray.readUnsignedByte());
        }
        if ((readUnsignedByte & 32) != 0) {
            parsableByteArray.skipBytes(2);
        }
        parsableByteArray.skipBytes(1);
        parseExpandableClassSize(parsableByteArray);
        String mimeTypeFromMp4ObjectType = MimeTypes.getMimeTypeFromMp4ObjectType(parsableByteArray.readUnsignedByte());
        if ("audio/mpeg".equals(mimeTypeFromMp4ObjectType) || "audio/vnd.dts".equals(mimeTypeFromMp4ObjectType) || "audio/vnd.dts.hd".equals(mimeTypeFromMp4ObjectType)) {
            return new EsdsData(mimeTypeFromMp4ObjectType, null, -1L, -1L);
        }
        parsableByteArray.skipBytes(4);
        long readUnsignedInt = parsableByteArray.readUnsignedInt();
        long readUnsignedInt2 = parsableByteArray.readUnsignedInt();
        parsableByteArray.skipBytes(1);
        int parseExpandableClassSize = parseExpandableClassSize(parsableByteArray);
        byte[] bArr = new byte[parseExpandableClassSize];
        parsableByteArray.readBytes(bArr, 0, parseExpandableClassSize);
        return new EsdsData(mimeTypeFromMp4ObjectType, bArr, readUnsignedInt2 > 0 ? readUnsignedInt2 : -1L, readUnsignedInt > 0 ? readUnsignedInt : -1L);
    }

    public static int parseExpandableClassSize(ParsableByteArray parsableByteArray) {
        int readUnsignedByte = parsableByteArray.readUnsignedByte();
        int i = readUnsignedByte & 127;
        while ((readUnsignedByte & 128) == 128) {
            readUnsignedByte = parsableByteArray.readUnsignedByte();
            i = (i << 7) | (readUnsignedByte & 127);
        }
        return i;
    }

    public static int parseFullBoxVersion(int i) {
        return (i >> 24) & 255;
    }

    public static Mp4TimestampData parseMvhd(ParsableByteArray parsableByteArray) {
        long readLong;
        long readLong2;
        parsableByteArray.setPosition(8);
        if (parseFullBoxVersion(parsableByteArray.readInt()) == 0) {
            readLong = parsableByteArray.readUnsignedInt();
            readLong2 = parsableByteArray.readUnsignedInt();
        } else {
            readLong = parsableByteArray.readLong();
            readLong2 = parsableByteArray.readLong();
        }
        return new Mp4TimestampData(readLong, readLong2, parsableByteArray.readUnsignedInt());
    }

    public static Pair parseSampleEntryEncryptionData(ParsableByteArray parsableByteArray, int i, int i2) {
        Integer num;
        TrackEncryptionBox trackEncryptionBox;
        Pair create;
        int i3;
        int i4;
        byte[] bArr;
        int i5 = parsableByteArray.position;
        while (i5 - i < i2) {
            parsableByteArray.setPosition(i5);
            int readInt = parsableByteArray.readInt();
            AacUtil.checkContainerInput("childAtomSize must be positive", readInt > 0);
            if (parsableByteArray.readInt() == 1936289382) {
                int i6 = i5 + 8;
                int i7 = 0;
                int i8 = -1;
                String str = null;
                Integer num2 = null;
                while (i6 - i5 < readInt) {
                    parsableByteArray.setPosition(i6);
                    int readInt2 = parsableByteArray.readInt();
                    int readInt3 = parsableByteArray.readInt();
                    if (readInt3 == 1718775137) {
                        num2 = Integer.valueOf(parsableByteArray.readInt());
                    } else if (readInt3 == 1935894637) {
                        parsableByteArray.skipBytes(4);
                        str = parsableByteArray.readString(4, StandardCharsets.UTF_8);
                    } else if (readInt3 == 1935894633) {
                        i8 = i6;
                        i7 = readInt2;
                    }
                    i6 += readInt2;
                }
                if ("cenc".equals(str) || "cbc1".equals(str) || "cens".equals(str) || "cbcs".equals(str)) {
                    AacUtil.checkContainerInput("frma atom is mandatory", num2 != null);
                    AacUtil.checkContainerInput("schi atom is mandatory", i8 != -1);
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 >= i7) {
                            num = num2;
                            trackEncryptionBox = null;
                            break;
                        }
                        parsableByteArray.setPosition(i9);
                        int readInt4 = parsableByteArray.readInt();
                        if (parsableByteArray.readInt() == 1952804451) {
                            int parseFullBoxVersion = parseFullBoxVersion(parsableByteArray.readInt());
                            parsableByteArray.skipBytes(1);
                            if (parseFullBoxVersion == 0) {
                                parsableByteArray.skipBytes(1);
                                i3 = 0;
                                i4 = 0;
                            } else {
                                int readUnsignedByte = parsableByteArray.readUnsignedByte();
                                int i10 = (readUnsignedByte & 240) >> 4;
                                i3 = readUnsignedByte & 15;
                                i4 = i10;
                            }
                            boolean z = parsableByteArray.readUnsignedByte() == 1;
                            int readUnsignedByte2 = parsableByteArray.readUnsignedByte();
                            byte[] bArr2 = new byte[16];
                            parsableByteArray.readBytes(bArr2, 0, 16);
                            if (z && readUnsignedByte2 == 0) {
                                int readUnsignedByte3 = parsableByteArray.readUnsignedByte();
                                byte[] bArr3 = new byte[readUnsignedByte3];
                                parsableByteArray.readBytes(bArr3, 0, readUnsignedByte3);
                                bArr = bArr3;
                            } else {
                                bArr = null;
                            }
                            num = num2;
                            trackEncryptionBox = new TrackEncryptionBox(z, str, readUnsignedByte2, bArr2, i4, i3, bArr);
                        } else {
                            i9 += readInt4;
                        }
                    }
                    AacUtil.checkContainerInput("tenc atom is mandatory", trackEncryptionBox != null);
                    int i11 = Util.SDK_INT;
                    create = Pair.create(num, trackEncryptionBox);
                } else {
                    create = null;
                }
                if (create != null) {
                    return create;
                }
            }
            i5 += readInt;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:337:0x07c2, code lost:
    
        if (r11 == 2) goto L389;
     */
    /* JADX WARN: Removed duplicated region for block: B:270:0x094e  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x09d4  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0a06 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:307:0x09bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static TimedValueQueue parseStsd(ParsableByteArray parsableByteArray, int i, int i2, String str, DrmInitData drmInitData, boolean z) {
        int i3;
        String str2;
        int i4;
        String str3;
        int i5;
        int i6;
        char c;
        char c2;
        ParsableByteArray parsableByteArray2;
        String str4;
        int i7;
        int i8;
        char c3;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        String str5;
        int i15;
        char c4;
        DrmInitData drmInitData2;
        String str6;
        String str7;
        String str8;
        ParsableByteArray parsableByteArray3;
        int i16;
        String str9;
        int i17;
        int i18;
        int i19;
        String str10;
        String str11;
        EsdsData esdsData;
        int i20;
        int i21;
        String str12;
        EsdsData esdsData2;
        String str13;
        List list;
        String str14;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        TimedValueQueue timedValueQueue;
        int i27;
        int i28;
        int i29;
        int i30;
        boolean readBit;
        int readBits;
        boolean z2;
        int i31;
        int i32;
        int i33;
        int i34;
        boolean readBit2;
        int i35;
        boolean z3;
        String str15;
        DrmInitData copyWithSchemeType;
        int i36;
        long j;
        RegularImmutableList of;
        ParsableByteArray parsableByteArray4 = parsableByteArray;
        String str16 = str;
        DrmInitData drmInitData3 = drmInitData;
        String str17 = "audio/mhm1";
        parsableByteArray4.setPosition(12);
        int readInt = parsableByteArray.readInt();
        TimedValueQueue timedValueQueue2 = new TimedValueQueue(readInt);
        int i37 = 0;
        while (i37 < readInt) {
            int i38 = parsableByteArray4.position;
            int readInt2 = parsableByteArray.readInt();
            String str18 = "childAtomSize must be positive";
            AacUtil.checkContainerInput("childAtomSize must be positive", readInt2 > 0);
            int readInt3 = parsableByteArray.readInt();
            if (readInt3 == 1635148593 || readInt3 == 1635148595 || readInt3 == 1701733238 || readInt3 == 1831958048 || readInt3 == 1836070006 || readInt3 == 1752589105 || readInt3 == 1751479857 || readInt3 == 1932670515 || readInt3 == 1211250227 || readInt3 == 1748121139 || readInt3 == 1987063864 || readInt3 == 1987063865 || readInt3 == 1635135537 || readInt3 == 1685479798 || readInt3 == 1685479729 || readInt3 == 1685481573) {
                i3 = readInt;
                str2 = str17;
                i4 = i37;
                str3 = str16;
                i5 = i38;
                i6 = readInt2;
                c = 7;
                c2 = 29812;
                parsableByteArray2 = parsableByteArray4;
            } else if (readInt3 == 1685481521) {
                i3 = readInt;
                str2 = str17;
                i4 = i37;
                str3 = str16;
                i5 = i38;
                i6 = readInt2;
                c = 7;
                c2 = 29812;
                parsableByteArray2 = parsableByteArray4;
            } else {
                if (readInt3 == 1836069985 || readInt3 == 1701733217 || readInt3 == 1633889587 || readInt3 == 1700998451 || readInt3 == 1633889588 || readInt3 == 1835823201 || readInt3 == 1685353315 || readInt3 == 1685353317 || readInt3 == 1685353320 || readInt3 == 1685353324 || readInt3 == 1685353336 || readInt3 == 1935764850 || readInt3 == 1935767394 || readInt3 == 1819304813 || readInt3 == 1936684916 || readInt3 == 1953984371 || readInt3 == 778924082 || readInt3 == 778924083 || readInt3 == 1835557169 || readInt3 == 1835560241 || readInt3 == 1634492771 || readInt3 == 1634492791 || readInt3 == 1970037111 || readInt3 == 1332770163 || readInt3 == 1716281667) {
                    c3 = 29812;
                } else if (readInt3 == 1767992678) {
                    c3 = 29812;
                } else {
                    if (readInt3 == 1414810956 || readInt3 == 1954034535 || readInt3 == 2004251764 || readInt3 == 1937010800 || readInt3 == 1664495672) {
                        parsableByteArray4.setPosition(i38 + 16);
                        String str19 = "application/ttml+xml";
                        if (readInt3 != 1414810956) {
                            if (readInt3 == 1954034535) {
                                int i39 = readInt2 - 16;
                                byte[] bArr = new byte[i39];
                                parsableByteArray4.readBytes(bArr, 0, i39);
                                of = ImmutableList.of((Object) bArr);
                                str19 = "application/x-quicktime-tx3g";
                                j = Long.MAX_VALUE;
                                Format.Builder builder = new Format.Builder();
                                builder.id = Integer.toString(i);
                                builder.sampleMimeType = MimeTypes.normalizeMimeType(str19);
                                builder.language = str16;
                                builder.subsampleOffsetUs = j;
                                builder.initializationData = of;
                                timedValueQueue2.values = new Format(builder);
                                i7 = readInt;
                                str4 = str17;
                                i8 = i37;
                                str3 = str16;
                                i5 = i38;
                                i6 = readInt2;
                            } else if (readInt3 == 2004251764) {
                                str19 = "application/x-mp4-vtt";
                            } else if (readInt3 == 1937010800) {
                                j = 0;
                                of = null;
                                Format.Builder builder2 = new Format.Builder();
                                builder2.id = Integer.toString(i);
                                builder2.sampleMimeType = MimeTypes.normalizeMimeType(str19);
                                builder2.language = str16;
                                builder2.subsampleOffsetUs = j;
                                builder2.initializationData = of;
                                timedValueQueue2.values = new Format(builder2);
                                i7 = readInt;
                                str4 = str17;
                                i8 = i37;
                                str3 = str16;
                                i5 = i38;
                                i6 = readInt2;
                            } else {
                                if (readInt3 != 1664495672) {
                                    throw new IllegalStateException();
                                }
                                timedValueQueue2.size = 1;
                                str19 = "application/x-mp4-cea-608";
                            }
                        }
                        j = Long.MAX_VALUE;
                        of = null;
                        Format.Builder builder22 = new Format.Builder();
                        builder22.id = Integer.toString(i);
                        builder22.sampleMimeType = MimeTypes.normalizeMimeType(str19);
                        builder22.language = str16;
                        builder22.subsampleOffsetUs = j;
                        builder22.initializationData = of;
                        timedValueQueue2.values = new Format(builder22);
                        i7 = readInt;
                        str4 = str17;
                        i8 = i37;
                        str3 = str16;
                        i5 = i38;
                        i6 = readInt2;
                    } else {
                        if (readInt3 == 1835365492) {
                            parsableByteArray4.setPosition(i38 + 16);
                            if (readInt3 == 1835365492) {
                                parsableByteArray.readNullTerminatedString();
                                String readNullTerminatedString = parsableByteArray.readNullTerminatedString();
                                if (readNullTerminatedString != null) {
                                    Format.Builder builder3 = new Format.Builder();
                                    builder3.id = Integer.toString(i);
                                    builder3.sampleMimeType = MimeTypes.normalizeMimeType(readNullTerminatedString);
                                    timedValueQueue2.values = new Format(builder3);
                                }
                            }
                        } else if (readInt3 == 1667329389) {
                            Format.Builder builder4 = new Format.Builder();
                            builder4.id = Integer.toString(i);
                            builder4.sampleMimeType = MimeTypes.normalizeMimeType("application/x-camera-motion");
                            timedValueQueue2.values = new Format(builder4);
                        }
                        i7 = readInt;
                        str4 = str17;
                        i8 = i37;
                        str3 = str16;
                        i5 = i38;
                        i6 = readInt2;
                    }
                    parsableByteArray2 = parsableByteArray4;
                    parsableByteArray2.setPosition(i5 + i6);
                    i37 = i8 + 1;
                    str16 = str3;
                    parsableByteArray4 = parsableByteArray2;
                    readInt = i7;
                    str17 = str4;
                    drmInitData3 = drmInitData;
                }
                parsableByteArray4.setPosition(i38 + 16);
                if (z) {
                    i9 = parsableByteArray.readUnsignedShort();
                    parsableByteArray4.skipBytes(6);
                } else {
                    parsableByteArray4.skipBytes(8);
                    i9 = 0;
                }
                if (i9 == 0 || i9 == 1) {
                    int readUnsignedShort = parsableByteArray.readUnsignedShort();
                    parsableByteArray4.skipBytes(6);
                    int readUnsignedFixedPoint1616 = parsableByteArray.readUnsignedFixedPoint1616();
                    parsableByteArray4.setPosition(parsableByteArray4.position - 4);
                    int readInt4 = parsableByteArray.readInt();
                    if (i9 == 1) {
                        parsableByteArray4.skipBytes(16);
                    }
                    i10 = readUnsignedShort;
                    i11 = readUnsignedFixedPoint1616;
                    i12 = readInt4;
                    i13 = -1;
                } else if (i9 == 2) {
                    parsableByteArray4.skipBytes(16);
                    int round = (int) Math.round(Double.longBitsToDouble(parsableByteArray.readLong()));
                    i10 = parsableByteArray.readUnsignedIntToInt();
                    parsableByteArray4.skipBytes(4);
                    int readUnsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
                    int readUnsignedIntToInt2 = parsableByteArray.readUnsignedIntToInt();
                    boolean z4 = (readUnsignedIntToInt2 & 1) != 0;
                    boolean z5 = (readUnsignedIntToInt2 & 2) != 0;
                    if (z4) {
                        if (readUnsignedIntToInt == 32) {
                            i13 = 4;
                            i36 = 8;
                            parsableByteArray4.skipBytes(i36);
                            i11 = round;
                            i12 = 0;
                        }
                        i13 = -1;
                        i36 = 8;
                        parsableByteArray4.skipBytes(i36);
                        i11 = round;
                        i12 = 0;
                    } else if (readUnsignedIntToInt == 8) {
                        i36 = 8;
                        i13 = 3;
                        parsableByteArray4.skipBytes(i36);
                        i11 = round;
                        i12 = 0;
                    } else {
                        if (readUnsignedIntToInt == 16) {
                            i13 = z5 ? 268435456 : 2;
                        } else if (readUnsignedIntToInt == 24) {
                            i13 = z5 ? 1342177280 : 21;
                        } else {
                            if (readUnsignedIntToInt == 32) {
                                i13 = z5 ? 1610612736 : 22;
                            }
                            i13 = -1;
                        }
                        i36 = 8;
                        parsableByteArray4.skipBytes(i36);
                        i11 = round;
                        i12 = 0;
                    }
                    i8 = i15;
                    str4 = str5;
                    i7 = i14;
                    parsableByteArray2.setPosition(i5 + i6);
                    i37 = i8 + 1;
                    str16 = str3;
                    parsableByteArray4 = parsableByteArray2;
                    readInt = i7;
                    str17 = str4;
                    drmInitData3 = drmInitData;
                } else {
                    i14 = readInt;
                    str5 = str17;
                    i15 = i37;
                    str3 = str16;
                    i5 = i38;
                    i6 = readInt2;
                    c4 = 7;
                    parsableByteArray2 = parsableByteArray4;
                    i8 = i15;
                    str4 = str5;
                    i7 = i14;
                    parsableByteArray2.setPosition(i5 + i6);
                    i37 = i8 + 1;
                    str16 = str3;
                    parsableByteArray4 = parsableByteArray2;
                    readInt = i7;
                    str17 = str4;
                    drmInitData3 = drmInitData;
                }
                if (readInt3 == 1767992678) {
                    i10 = -1;
                    i11 = -1;
                }
                int i40 = parsableByteArray4.position;
                int i41 = i10;
                if (readInt3 == 1701733217) {
                    Pair parseSampleEntryEncryptionData = parseSampleEntryEncryptionData(parsableByteArray4, i38, readInt2);
                    if (parseSampleEntryEncryptionData != null) {
                        readInt3 = ((Integer) parseSampleEntryEncryptionData.first).intValue();
                        if (drmInitData3 == null) {
                            i14 = readInt;
                            copyWithSchemeType = null;
                        } else {
                            i14 = readInt;
                            copyWithSchemeType = drmInitData3.copyWithSchemeType(((TrackEncryptionBox) parseSampleEntryEncryptionData.second).schemeType);
                        }
                        ((TrackEncryptionBox[]) timedValueQueue2.timestamps)[i37] = (TrackEncryptionBox) parseSampleEntryEncryptionData.second;
                        drmInitData2 = copyWithSchemeType;
                    } else {
                        i14 = readInt;
                        drmInitData2 = drmInitData3;
                    }
                    parsableByteArray4.setPosition(i40);
                } else {
                    i14 = readInt;
                    drmInitData2 = drmInitData3;
                }
                String str20 = "audio/ac3";
                int i42 = i11;
                if (readInt3 == 1633889587) {
                    str6 = "audio/ac3";
                } else if (readInt3 == 1700998451) {
                    str6 = "audio/eac3";
                } else if (readInt3 == 1633889588) {
                    str6 = "audio/ac4";
                } else if (readInt3 == 1685353315) {
                    str6 = "audio/vnd.dts";
                } else if (readInt3 == 1685353320 || readInt3 == 1685353324) {
                    str6 = "audio/vnd.dts.hd";
                } else if (readInt3 == 1685353317) {
                    str6 = "audio/vnd.dts.hd;profile=lbr";
                } else if (readInt3 == 1685353336) {
                    str6 = "audio/vnd.dts.uhd;profile=p2";
                } else if (readInt3 == 1935764850) {
                    str6 = "audio/3gpp";
                } else if (readInt3 == 1935767394) {
                    str6 = "audio/amr-wb";
                } else {
                    if (readInt3 != 1936684916) {
                        if (readInt3 == 1953984371) {
                            str6 = "audio/raw";
                            i13 = 268435456;
                        } else if (readInt3 != 1819304813) {
                            str6 = (readInt3 == 778924082 || readInt3 == 778924083) ? "audio/mpeg" : readInt3 == 1835557169 ? "audio/mha1" : readInt3 == 1835560241 ? str17 : readInt3 == 1634492771 ? "audio/alac" : readInt3 == 1634492791 ? "audio/g711-alaw" : readInt3 == 1970037111 ? "audio/g711-mlaw" : readInt3 == 1332770163 ? "audio/opus" : readInt3 == 1716281667 ? "audio/flac" : readInt3 == 1835823201 ? "audio/true-hd" : readInt3 == 1767992678 ? "audio/iamf" : null;
                        } else if (i13 != -1) {
                            str6 = "audio/raw";
                        }
                    }
                    str6 = "audio/raw";
                    i13 = 2;
                }
                int i43 = i13;
                i15 = i37;
                int i44 = i41;
                int i45 = i42;
                List list2 = null;
                String str21 = null;
                EsdsData esdsData3 = null;
                while (i40 - i38 < readInt2) {
                    parsableByteArray4.setPosition(i40);
                    int readInt5 = parsableByteArray.readInt();
                    int i46 = readInt2;
                    AacUtil.checkContainerInput(str18, readInt5 > 0);
                    int readInt6 = parsableByteArray.readInt();
                    int i47 = i38;
                    if (readInt6 == 1835557187) {
                        parsableByteArray4.setPosition(i40 + 8);
                        parsableByteArray4.skipBytes(1);
                        int readUnsignedByte = parsableByteArray.readUnsignedByte();
                        parsableByteArray4.skipBytes(1);
                        String format = Objects.equals(str6, str17) ? String.format("mhm1.%02X", Integer.valueOf(readUnsignedByte)) : String.format("mha1.%02X", Integer.valueOf(readUnsignedByte));
                        int readUnsignedShort2 = parsableByteArray.readUnsignedShort();
                        str7 = str17;
                        byte[] bArr2 = new byte[readUnsignedShort2];
                        str21 = format;
                        parsableByteArray4.readBytes(bArr2, 0, readUnsignedShort2);
                        list2 = list2 == null ? ImmutableList.of((Object) bArr2) : ImmutableList.of((Object) bArr2, list2.get(0));
                    } else {
                        str7 = str17;
                        if (readInt6 == 1835557200) {
                            parsableByteArray4.setPosition(i40 + 8);
                            int readUnsignedByte2 = parsableByteArray.readUnsignedByte();
                            if (readUnsignedByte2 > 0) {
                                byte[] bArr3 = new byte[readUnsignedByte2];
                                parsableByteArray4.readBytes(bArr3, 0, readUnsignedByte2);
                                list2 = list2 == null ? ImmutableList.of((Object) bArr3) : ImmutableList.of(list2.get(0), (Object) bArr3);
                            }
                        } else {
                            if (readInt6 == 1702061171 || (z && readInt6 == 2002876005)) {
                                str8 = str20;
                                String str22 = str18;
                                String str23 = str6;
                                List list3 = list2;
                                int i48 = i45;
                                int i49 = i44;
                                parsableByteArray3 = parsableByteArray4;
                                int i50 = readInt5;
                                int i51 = i40;
                                i16 = i12;
                                str9 = str16;
                                if (readInt6 == 1702061171) {
                                    str10 = str22;
                                    i17 = i51;
                                    i18 = i17;
                                    i19 = i50;
                                } else {
                                    i17 = parsableByteArray3.position;
                                    i18 = i51;
                                    AacUtil.checkContainerInput(null, i17 >= i18);
                                    while (true) {
                                        i19 = i50;
                                        if (i17 - i18 < i19) {
                                            parsableByteArray3.setPosition(i17);
                                            int readInt7 = parsableByteArray.readInt();
                                            str10 = str22;
                                            AacUtil.checkContainerInput(str10, readInt7 > 0);
                                            if (parsableByteArray.readInt() != 1702061171) {
                                                i17 += readInt7;
                                                i50 = i19;
                                                str22 = str10;
                                            }
                                        } else {
                                            str10 = str22;
                                            i17 = -1;
                                        }
                                    }
                                }
                                if (i17 != -1) {
                                    EsdsData parseEsdsFromParent = parseEsdsFromParent(i17, parsableByteArray3);
                                    String str24 = (String) parseEsdsFromParent.mimeType;
                                    byte[] bArr4 = (byte[]) parseEsdsFromParent.initializationData;
                                    if (bArr4 == null) {
                                        esdsData = parseEsdsFromParent;
                                        str11 = str10;
                                        i45 = i48;
                                        str6 = str24;
                                        list2 = list3;
                                    } else if ("audio/vorbis".equals(str24)) {
                                        ParsableByteArray parsableByteArray5 = new ParsableByteArray(bArr4);
                                        parsableByteArray5.skipBytes(1);
                                        int i52 = 0;
                                        while (true) {
                                            if (parsableByteArray5.bytesLeft() > 0) {
                                                esdsData2 = parseEsdsFromParent;
                                                if ((parsableByteArray5.data[parsableByteArray5.position] & 255) == 255) {
                                                    i52 += 255;
                                                    parsableByteArray5.skipBytes(1);
                                                    parseEsdsFromParent = esdsData2;
                                                }
                                            } else {
                                                esdsData2 = parseEsdsFromParent;
                                            }
                                        }
                                        int readUnsignedByte3 = parsableByteArray5.readUnsignedByte() + i52;
                                        int i53 = 0;
                                        while (true) {
                                            if (parsableByteArray5.bytesLeft() > 0) {
                                                str11 = str10;
                                                if ((parsableByteArray5.data[parsableByteArray5.position] & 255) == 255) {
                                                    i53 += 255;
                                                    parsableByteArray5.skipBytes(1);
                                                    str10 = str11;
                                                }
                                            } else {
                                                str11 = str10;
                                            }
                                        }
                                        int readUnsignedByte4 = parsableByteArray5.readUnsignedByte() + i53;
                                        byte[] bArr5 = new byte[readUnsignedByte3];
                                        int i54 = parsableByteArray5.position;
                                        System.arraycopy(bArr4, i54, bArr5, 0, readUnsignedByte3);
                                        int i55 = i54 + readUnsignedByte3 + readUnsignedByte4;
                                        int length = bArr4.length - i55;
                                        byte[] bArr6 = new byte[length];
                                        System.arraycopy(bArr4, i55, bArr6, 0, length);
                                        list2 = ImmutableList.of((Object) bArr5, (Object) bArr6);
                                        i45 = i48;
                                        str6 = str24;
                                        esdsData3 = esdsData2;
                                    } else {
                                        esdsData = parseEsdsFromParent;
                                        str11 = str10;
                                        if ("audio/mp4a-latm".equals(str24)) {
                                            AacUtil.Config parseAudioSpecificConfig = AacUtil.parseAudioSpecificConfig(new VorbisBitArray(bArr4.length, bArr4), false);
                                            i21 = parseAudioSpecificConfig.sampleRateHz;
                                            i20 = parseAudioSpecificConfig.channelCount;
                                            str12 = parseAudioSpecificConfig.codecs;
                                        } else {
                                            i20 = i49;
                                            i21 = i48;
                                            str12 = str21;
                                        }
                                        list2 = ImmutableList.of((Object) bArr4);
                                        str21 = str12;
                                        i45 = i21;
                                        str6 = str24;
                                        i49 = i20;
                                    }
                                    esdsData3 = esdsData;
                                } else {
                                    str11 = str10;
                                    i45 = i48;
                                    list2 = list3;
                                    str6 = str23;
                                }
                                i44 = i49;
                            } else {
                                if (readInt6 == 1684103987) {
                                    parsableByteArray4.setPosition(i40 + 8);
                                    String num = Integer.toString(i);
                                    VorbisBitArray vorbisBitArray = new VorbisBitArray();
                                    vorbisBitArray.reset(parsableByteArray4);
                                    int i56 = AacUtil.SAMPLE_RATE_BY_FSCOD[vorbisBitArray.readBits(2)];
                                    list = list2;
                                    vorbisBitArray.skipBits(8);
                                    str13 = str18;
                                    int i57 = AacUtil.CHANNEL_COUNT_BY_ACMOD[vorbisBitArray.readBits(3)];
                                    if (vorbisBitArray.readBits(1) != 0) {
                                        i57++;
                                    }
                                    int i58 = AacUtil.BITRATE_BY_HALF_FRMSIZECOD[vorbisBitArray.readBits(5)] * 1000;
                                    vorbisBitArray.byteAlign();
                                    parsableByteArray4.setPosition(vorbisBitArray.getBytePosition());
                                    Format.Builder builder5 = new Format.Builder();
                                    builder5.id = num;
                                    builder5.sampleMimeType = MimeTypes.normalizeMimeType(str20);
                                    builder5.channelCount = i57;
                                    builder5.sampleRate = i56;
                                    builder5.drmInitData = drmInitData2;
                                    builder5.language = str16;
                                    builder5.averageBitrate = i58;
                                    builder5.peakBitrate = i58;
                                    timedValueQueue2.values = new Format(builder5);
                                    str8 = str20;
                                    str14 = str6;
                                    i25 = i45;
                                    i24 = i44;
                                    parsableByteArray3 = parsableByteArray4;
                                    i22 = readInt5;
                                    i23 = i40;
                                } else {
                                    str13 = str18;
                                    list = list2;
                                    if (readInt6 == 1684366131) {
                                        parsableByteArray4.setPosition(i40 + 8);
                                        String num2 = Integer.toString(i);
                                        VorbisBitArray vorbisBitArray2 = new VorbisBitArray();
                                        vorbisBitArray2.reset(parsableByteArray4);
                                        int readBits2 = vorbisBitArray2.readBits(13) * 1000;
                                        vorbisBitArray2.skipBits(3);
                                        int i59 = AacUtil.SAMPLE_RATE_BY_FSCOD[vorbisBitArray2.readBits(2)];
                                        vorbisBitArray2.skipBits(10);
                                        str8 = str20;
                                        int i60 = AacUtil.CHANNEL_COUNT_BY_ACMOD[vorbisBitArray2.readBits(3)];
                                        if (vorbisBitArray2.readBits(1) != 0) {
                                            i60++;
                                        }
                                        vorbisBitArray2.skipBits(3);
                                        int readBits3 = vorbisBitArray2.readBits(4);
                                        vorbisBitArray2.skipBits(1);
                                        if (readBits3 > 0) {
                                            vorbisBitArray2.skipBits(6);
                                            i40 = i40;
                                            if (vorbisBitArray2.readBits(1) != 0) {
                                                i60 += 2;
                                            }
                                            vorbisBitArray2.skipBits(1);
                                        }
                                        int i61 = i45;
                                        if (vorbisBitArray2.bitsLeft() > 7) {
                                            vorbisBitArray2.skipBits(7);
                                            if (vorbisBitArray2.readBits(1) != 0) {
                                                str15 = "audio/eac3-joc";
                                                vorbisBitArray2.byteAlign();
                                                parsableByteArray4.setPosition(vorbisBitArray2.getBytePosition());
                                                Format.Builder builder6 = new Format.Builder();
                                                builder6.id = num2;
                                                builder6.sampleMimeType = MimeTypes.normalizeMimeType(str15);
                                                builder6.channelCount = i60;
                                                builder6.sampleRate = i59;
                                                builder6.drmInitData = drmInitData2;
                                                builder6.language = str16;
                                                builder6.peakBitrate = readBits2;
                                                timedValueQueue2.values = new Format(builder6);
                                                str14 = str6;
                                                i24 = i44;
                                                parsableByteArray3 = parsableByteArray4;
                                                i22 = readInt5;
                                                i23 = i40;
                                                i25 = i61;
                                            }
                                        }
                                        str15 = "audio/eac3";
                                        vorbisBitArray2.byteAlign();
                                        parsableByteArray4.setPosition(vorbisBitArray2.getBytePosition());
                                        Format.Builder builder62 = new Format.Builder();
                                        builder62.id = num2;
                                        builder62.sampleMimeType = MimeTypes.normalizeMimeType(str15);
                                        builder62.channelCount = i60;
                                        builder62.sampleRate = i59;
                                        builder62.drmInitData = drmInitData2;
                                        builder62.language = str16;
                                        builder62.peakBitrate = readBits2;
                                        timedValueQueue2.values = new Format(builder62);
                                        str14 = str6;
                                        i24 = i44;
                                        parsableByteArray3 = parsableByteArray4;
                                        i22 = readInt5;
                                        i23 = i40;
                                        i25 = i61;
                                    } else {
                                        str8 = str20;
                                        int i62 = i45;
                                        if (readInt6 == 1684103988) {
                                            parsableByteArray4.setPosition(i40 + 8);
                                            String num3 = Integer.toString(i);
                                            VorbisBitArray vorbisBitArray3 = new VorbisBitArray();
                                            vorbisBitArray3.reset(parsableByteArray4);
                                            int bitsLeft = vorbisBitArray3.bitsLeft();
                                            int readBits4 = vorbisBitArray3.readBits(3);
                                            if (readBits4 > 1) {
                                                throw ParserException.createForUnsupportedContainerFeature("Unsupported AC-4 DSI version: " + readBits4);
                                            }
                                            int readBits5 = vorbisBitArray3.readBits(7);
                                            int i63 = vorbisBitArray3.readBit() ? 48000 : 44100;
                                            vorbisBitArray3.skipBits(4);
                                            int i64 = i44;
                                            int readBits6 = vorbisBitArray3.readBits(9);
                                            int i65 = 1;
                                            if (readBits5 > 1) {
                                                if (readBits4 == 0) {
                                                    throw ParserException.createForUnsupportedContainerFeature("Invalid AC-4 DSI version: " + readBits4);
                                                }
                                                if (vorbisBitArray3.readBit()) {
                                                    vorbisBitArray3.skipBits(16);
                                                    if (vorbisBitArray3.readBit()) {
                                                        vorbisBitArray3.skipBits(128);
                                                    }
                                                }
                                                i65 = 1;
                                            }
                                            if (readBits4 == i65) {
                                                if (vorbisBitArray3.bitsLeft() < 66) {
                                                    throw ParserException.createForUnsupportedContainerFeature("Invalid AC-4 DSI bitrate.");
                                                }
                                                vorbisBitArray3.skipBits(66);
                                                vorbisBitArray3.byteAlign();
                                            }
                                            Ac4Util$Ac4Presentation ac4Util$Ac4Presentation = new Ac4Util$Ac4Presentation();
                                            ac4Util$Ac4Presentation.isChannelCoded = true;
                                            ac4Util$Ac4Presentation.channelMode = -1;
                                            ac4Util$Ac4Presentation.numOfUmxObjects = -1;
                                            ac4Util$Ac4Presentation.hasBackChannels = true;
                                            ac4Util$Ac4Presentation.topChannelPairs = 2;
                                            ac4Util$Ac4Presentation.level = 0;
                                            str14 = str6;
                                            int i66 = 0;
                                            while (i66 < readBits6) {
                                                if (readBits4 == 0) {
                                                    readBit = vorbisBitArray3.readBit();
                                                    int readBits7 = vorbisBitArray3.readBits(5);
                                                    i26 = i12;
                                                    i22 = readInt5;
                                                    readBits = vorbisBitArray3.readBits(5);
                                                    z2 = false;
                                                    i31 = 0;
                                                    i23 = i40;
                                                    i32 = readBits7;
                                                    i33 = 0;
                                                } else {
                                                    int i67 = readBits6;
                                                    int readBits8 = vorbisBitArray3.readBits(8);
                                                    int readBits9 = vorbisBitArray3.readBits(8);
                                                    int readBits10 = readBits9 == 255 ? vorbisBitArray3.readBits(16) + readBits9 : readBits9;
                                                    if (readBits8 > 2) {
                                                        vorbisBitArray3.skipBits(readBits10 * 8);
                                                        i66++;
                                                        readBits6 = i67;
                                                    } else {
                                                        int bitsLeft2 = (bitsLeft - vorbisBitArray3.bitsLeft()) / 8;
                                                        int readBits11 = vorbisBitArray3.readBits(5);
                                                        z2 = readBits11 == 31;
                                                        i26 = i12;
                                                        i22 = readInt5;
                                                        readBits = readBits8;
                                                        i33 = bitsLeft2;
                                                        i31 = readBits10;
                                                        i23 = i40;
                                                        i32 = readBits11;
                                                        readBit = false;
                                                    }
                                                }
                                                if (readBit || z2 || i32 != 6) {
                                                    timedValueQueue = timedValueQueue2;
                                                    ac4Util$Ac4Presentation.level = vorbisBitArray3.readBits(3);
                                                    if (vorbisBitArray3.readBit()) {
                                                        vorbisBitArray3.skipBits(5);
                                                    }
                                                    vorbisBitArray3.skipBits(2);
                                                    if (readBits4 == 1 && (readBits == 1 || readBits == 2)) {
                                                        vorbisBitArray3.skipBits(2);
                                                    }
                                                    vorbisBitArray3.skipBits(5);
                                                    vorbisBitArray3.skipBits(10);
                                                    if (readBits4 == 1) {
                                                        if (readBits > 0) {
                                                            ac4Util$Ac4Presentation.isChannelCoded = vorbisBitArray3.readBit();
                                                        }
                                                        if (ac4Util$Ac4Presentation.isChannelCoded) {
                                                            if (readBits != 1) {
                                                                i35 = 2;
                                                            }
                                                            int readBits12 = vorbisBitArray3.readBits(5);
                                                            if (readBits12 >= 0 && readBits12 <= 15) {
                                                                ac4Util$Ac4Presentation.channelMode = readBits12;
                                                            }
                                                            if (readBits12 < 11 || readBits12 > 14) {
                                                                i35 = 2;
                                                            } else {
                                                                ac4Util$Ac4Presentation.hasBackChannels = vorbisBitArray3.readBit();
                                                                i35 = 2;
                                                                ac4Util$Ac4Presentation.topChannelPairs = vorbisBitArray3.readBits(2);
                                                            }
                                                            vorbisBitArray3.skipBits(24);
                                                        } else {
                                                            i35 = 2;
                                                        }
                                                        if (readBits == 1 || readBits == i35) {
                                                            if (vorbisBitArray3.readBit() && vorbisBitArray3.readBit()) {
                                                                vorbisBitArray3.skipBits(i35);
                                                            }
                                                            if (vorbisBitArray3.readBit()) {
                                                                vorbisBitArray3.skipBit();
                                                                int i68 = 8;
                                                                int readBits13 = vorbisBitArray3.readBits(8);
                                                                int i69 = 0;
                                                                while (i69 < readBits13) {
                                                                    vorbisBitArray3.skipBits(i68);
                                                                    i69++;
                                                                    i68 = 8;
                                                                }
                                                            }
                                                        }
                                                        i34 = 1;
                                                    } else {
                                                        i34 = 1;
                                                    }
                                                    if (!readBit && !z2) {
                                                        vorbisBitArray3.skipBit();
                                                        if (i32 == 0 || i32 == i34 || i32 == 2) {
                                                            if (readBits == 0) {
                                                                for (int i70 = 0; i70 < 2; i70 += i34) {
                                                                    AacUtil.parseDsiSubstream(vorbisBitArray3, ac4Util$Ac4Presentation);
                                                                }
                                                            } else {
                                                                int i71 = 0;
                                                                for (int i72 = 2; i71 < i72; i72 = 2) {
                                                                    AacUtil.parseDsiSubstreamGroup(vorbisBitArray3, ac4Util$Ac4Presentation);
                                                                    i71 += i34;
                                                                }
                                                            }
                                                        } else if (i32 == 3 || i32 == 4) {
                                                            if (readBits == 0) {
                                                                for (int i73 = 0; i73 < 3; i73 += i34) {
                                                                    AacUtil.parseDsiSubstream(vorbisBitArray3, ac4Util$Ac4Presentation);
                                                                }
                                                            } else {
                                                                int i74 = 0;
                                                                for (int i75 = 3; i74 < i75; i75 = 3) {
                                                                    AacUtil.parseDsiSubstreamGroup(vorbisBitArray3, ac4Util$Ac4Presentation);
                                                                    i74 += i34;
                                                                }
                                                            }
                                                        } else if (i32 != 5) {
                                                            int readBits14 = vorbisBitArray3.readBits(7);
                                                            for (int i76 = 0; i76 < readBits14; i76 += i34) {
                                                                vorbisBitArray3.skipBits(8);
                                                            }
                                                        } else if (readBits == 0) {
                                                            AacUtil.parseDsiSubstream(vorbisBitArray3, ac4Util$Ac4Presentation);
                                                        } else {
                                                            int readBits15 = vorbisBitArray3.readBits(3);
                                                            for (int i77 = 0; i77 < readBits15 + 2; i77 += i34) {
                                                                AacUtil.parseDsiSubstreamGroup(vorbisBitArray3, ac4Util$Ac4Presentation);
                                                            }
                                                        }
                                                    } else if (readBits == 0) {
                                                        AacUtil.parseDsiSubstream(vorbisBitArray3, ac4Util$Ac4Presentation);
                                                    } else {
                                                        AacUtil.parseDsiSubstreamGroup(vorbisBitArray3, ac4Util$Ac4Presentation);
                                                    }
                                                    vorbisBitArray3.skipBit();
                                                    readBit2 = vorbisBitArray3.readBit();
                                                } else {
                                                    timedValueQueue = timedValueQueue2;
                                                    readBit2 = true;
                                                }
                                                if (readBit2) {
                                                    int readBits16 = vorbisBitArray3.readBits(7);
                                                    for (int i78 = 0; i78 < readBits16; i78++) {
                                                        vorbisBitArray3.skipBits(15);
                                                    }
                                                }
                                                if (readBits > 0) {
                                                    if (vorbisBitArray3.readBit()) {
                                                        if (vorbisBitArray3.bitsLeft() < 66) {
                                                            z3 = false;
                                                        } else {
                                                            vorbisBitArray3.skipBits(66);
                                                            z3 = true;
                                                        }
                                                        if (!z3) {
                                                            throw ParserException.createForUnsupportedContainerFeature("Can't parse bitrate DSI.");
                                                        }
                                                    }
                                                    if (vorbisBitArray3.readBit()) {
                                                        vorbisBitArray3.byteAlign();
                                                        vorbisBitArray3.skipBytes(vorbisBitArray3.readBits(16));
                                                        i27 = 5;
                                                        int readBits17 = vorbisBitArray3.readBits(5);
                                                        for (int i79 = 0; i79 < readBits17; i79++) {
                                                            vorbisBitArray3.skipBits(3);
                                                            vorbisBitArray3.skipBits(8);
                                                        }
                                                    } else {
                                                        i27 = 5;
                                                    }
                                                } else {
                                                    i27 = 5;
                                                }
                                                vorbisBitArray3.byteAlign();
                                                if (readBits4 == 1) {
                                                    int bitsLeft3 = ((bitsLeft - vorbisBitArray3.bitsLeft()) / 8) - i33;
                                                    if (i31 < bitsLeft3) {
                                                        throw ParserException.createForUnsupportedContainerFeature("pres_bytes is smaller than presentation bytes read.");
                                                    }
                                                    vorbisBitArray3.skipBytes(i31 - bitsLeft3);
                                                }
                                                if (ac4Util$Ac4Presentation.isChannelCoded && ac4Util$Ac4Presentation.channelMode == -1) {
                                                    throw ParserException.createForUnsupportedContainerFeature("Can't determine channel mode of presentation " + i66);
                                                }
                                                if (ac4Util$Ac4Presentation.isChannelCoded) {
                                                    i28 = ac4Util$Ac4Presentation.numOfUmxObjects + 1;
                                                    if (ac4Util$Ac4Presentation.level == 4) {
                                                        i29 = i28 == 17 ? 21 : i28;
                                                    }
                                                    if (i28 <= 0) {
                                                        throw ParserException.createForUnsupportedContainerFeature("Can't determine channel count of presentation.");
                                                    }
                                                    Format.Builder builder7 = new Format.Builder();
                                                    builder7.id = num3;
                                                    builder7.sampleMimeType = MimeTypes.normalizeMimeType("audio/ac4");
                                                    builder7.channelCount = i28;
                                                    builder7.sampleRate = i63;
                                                    builder7.drmInitData = drmInitData2;
                                                    str9 = str;
                                                    builder7.language = str9;
                                                    timedValueQueue2 = timedValueQueue;
                                                    timedValueQueue2.values = new Format(builder7);
                                                    i25 = i62;
                                                    i24 = i64;
                                                    i16 = i26;
                                                    parsableByteArray3 = parsableByteArray;
                                                } else {
                                                    int i80 = ac4Util$Ac4Presentation.channelMode;
                                                    boolean z6 = ac4Util$Ac4Presentation.hasBackChannels;
                                                    int i81 = ac4Util$Ac4Presentation.topChannelPairs;
                                                    switch (i80) {
                                                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                            i30 = 11;
                                                            i29 = 1;
                                                            break;
                                                        case 1:
                                                            i30 = 11;
                                                            i29 = 2;
                                                            break;
                                                        case 2:
                                                            i30 = 11;
                                                            i29 = 3;
                                                            break;
                                                        case 3:
                                                            i29 = i27;
                                                            i30 = 11;
                                                            break;
                                                        case 4:
                                                            i30 = 11;
                                                            i29 = 6;
                                                            break;
                                                        case OffsetKt.Right /* 5 */:
                                                        case 7:
                                                        case OffsetKt.Start /* 9 */:
                                                            i30 = 11;
                                                            i29 = 7;
                                                            break;
                                                        case OffsetKt.End /* 6 */:
                                                        case 8:
                                                        case OffsetKt.Left /* 10 */:
                                                            i30 = 11;
                                                            i29 = 8;
                                                            break;
                                                        case 11:
                                                            i30 = 11;
                                                            i29 = 11;
                                                            break;
                                                        case 12:
                                                            i30 = 11;
                                                            i29 = 12;
                                                            break;
                                                        case 13:
                                                            i30 = 11;
                                                            i29 = 13;
                                                            break;
                                                        case 14:
                                                            i30 = 11;
                                                            i29 = 14;
                                                            break;
                                                        case OffsetKt.Horizontal /* 15 */:
                                                            i30 = 11;
                                                            i29 = 24;
                                                            break;
                                                        default:
                                                            i30 = 11;
                                                            i29 = -1;
                                                            break;
                                                    }
                                                    if (i80 != i30 && i80 != 12) {
                                                        if (i80 != 13 && i80 != 14) {
                                                        }
                                                    }
                                                    if (!z6) {
                                                        i29 -= 2;
                                                    }
                                                    if (i81 == 0) {
                                                        i29 -= 4;
                                                    } else if (i81 == 1) {
                                                        i29 -= 2;
                                                    }
                                                }
                                                i28 = i29;
                                                if (i28 <= 0) {
                                                }
                                            }
                                            i26 = i12;
                                            i22 = readInt5;
                                            timedValueQueue = timedValueQueue2;
                                            i23 = i40;
                                            i27 = 5;
                                            if (ac4Util$Ac4Presentation.isChannelCoded) {
                                            }
                                            i28 = i29;
                                            if (i28 <= 0) {
                                            }
                                        } else {
                                            int i82 = i12;
                                            str14 = str6;
                                            int i83 = i44;
                                            i22 = readInt5;
                                            i23 = i40;
                                            str9 = str16;
                                            if (readInt6 != 1684892784) {
                                                i16 = i82;
                                                if (readInt6 == 1684305011 || readInt6 == 1969517683) {
                                                    parsableByteArray3 = parsableByteArray;
                                                    Format.Builder builder8 = new Format.Builder();
                                                    builder8.id = Integer.toString(i);
                                                    builder8.sampleMimeType = MimeTypes.normalizeMimeType(str14);
                                                    i24 = i83;
                                                    builder8.channelCount = i24;
                                                    i25 = i62;
                                                    builder8.sampleRate = i25;
                                                    builder8.drmInitData = drmInitData2;
                                                    builder8.language = str9;
                                                    timedValueQueue2.values = new Format(builder8);
                                                } else {
                                                    if (readInt6 == 1682927731) {
                                                        int i84 = i22 - 8;
                                                        byte[] bArr7 = opusMagic;
                                                        byte[] copyOf = Arrays.copyOf(bArr7, bArr7.length + i84);
                                                        parsableByteArray3 = parsableByteArray;
                                                        parsableByteArray3.setPosition(i23 + 8);
                                                        parsableByteArray3.readBytes(copyOf, bArr7.length, i84);
                                                        list2 = AacUtil.buildInitializationData(copyOf);
                                                        i45 = i62;
                                                        i44 = i83;
                                                        str6 = str14;
                                                        i18 = i23;
                                                        i19 = i22;
                                                    } else {
                                                        parsableByteArray3 = parsableByteArray;
                                                        if (readInt6 == 1684425825) {
                                                            byte[] bArr8 = new byte[i22 - 8];
                                                            bArr8[0] = 102;
                                                            bArr8[1] = 76;
                                                            bArr8[2] = 97;
                                                            bArr8[3] = 67;
                                                            parsableByteArray3.setPosition(i23 + 12);
                                                            parsableByteArray3.readBytes(bArr8, 4, i22 - 12);
                                                            list2 = ImmutableList.of((Object) bArr8);
                                                            i45 = i62;
                                                            i44 = i83;
                                                            str6 = str14;
                                                            i18 = i23;
                                                            i19 = i22;
                                                        } else if (readInt6 == 1634492771) {
                                                            int i85 = i22 - 12;
                                                            byte[] bArr9 = new byte[i85];
                                                            parsableByteArray3.setPosition(i23 + 12);
                                                            parsableByteArray3.readBytes(bArr9, 0, i85);
                                                            byte[] bArr10 = CodecSpecificDataUtil.NAL_START_CODE;
                                                            ParsableByteArray parsableByteArray6 = new ParsableByteArray(bArr9);
                                                            parsableByteArray6.setPosition(9);
                                                            int readUnsignedByte5 = parsableByteArray6.readUnsignedByte();
                                                            parsableByteArray6.setPosition(20);
                                                            Pair create = Pair.create(Integer.valueOf(parsableByteArray6.readUnsignedIntToInt()), Integer.valueOf(readUnsignedByte5));
                                                            int intValue = ((Integer) create.first).intValue();
                                                            i44 = ((Integer) create.second).intValue();
                                                            i45 = intValue;
                                                            list2 = ImmutableList.of((Object) bArr9);
                                                            str11 = str13;
                                                            str6 = str14;
                                                            i18 = i23;
                                                            i19 = i22;
                                                        } else if (readInt6 == 1767990114) {
                                                            parsableByteArray3.setPosition(i23 + 9);
                                                            long j2 = 0;
                                                            for (int i86 = 0; i86 < 9; i86++) {
                                                                if (parsableByteArray3.position == parsableByteArray3.limit) {
                                                                    throw new IllegalStateException("Attempting to read a byte over the limit.");
                                                                }
                                                                long readUnsignedByte6 = parsableByteArray.readUnsignedByte();
                                                                j2 |= (readUnsignedByte6 & 127) << (i86 * 7);
                                                                if ((readUnsignedByte6 & 128) == 0) {
                                                                    int checkedCast = DurationKt.checkedCast(j2);
                                                                    byte[] bArr11 = new byte[checkedCast];
                                                                    parsableByteArray3.readBytes(bArr11, 0, checkedCast);
                                                                    list2 = ImmutableList.of((Object) bArr11);
                                                                    i45 = i62;
                                                                    i44 = i83;
                                                                    str6 = str14;
                                                                    i18 = i23;
                                                                    i19 = i22;
                                                                    str11 = str13;
                                                                }
                                                            }
                                                            int checkedCast2 = DurationKt.checkedCast(j2);
                                                            byte[] bArr112 = new byte[checkedCast2];
                                                            parsableByteArray3.readBytes(bArr112, 0, checkedCast2);
                                                            list2 = ImmutableList.of((Object) bArr112);
                                                            i45 = i62;
                                                            i44 = i83;
                                                            str6 = str14;
                                                            i18 = i23;
                                                            i19 = i22;
                                                            str11 = str13;
                                                        } else {
                                                            i25 = i62;
                                                            i24 = i83;
                                                        }
                                                    }
                                                    str11 = str13;
                                                }
                                            } else {
                                                if (i82 <= 0) {
                                                    throw ParserException.createForMalformedContainer(null, "Invalid sample rate for Dolby TrueHD MLP stream: " + i82);
                                                }
                                                list2 = list;
                                                str11 = str13;
                                                str6 = str14;
                                                i18 = i23;
                                                i19 = i22;
                                                i45 = i82;
                                                i16 = i45;
                                                i44 = 2;
                                                parsableByteArray3 = parsableByteArray;
                                            }
                                        }
                                        i44 = i24;
                                        i45 = i25;
                                        list2 = list;
                                        str11 = str13;
                                        str6 = str14;
                                        i18 = i23;
                                        i19 = i22;
                                    }
                                }
                                i16 = i12;
                                str9 = str16;
                                i44 = i24;
                                i45 = i25;
                                list2 = list;
                                str11 = str13;
                                str6 = str14;
                                i18 = i23;
                                i19 = i22;
                            }
                            int i87 = i18 + i19;
                            str16 = str9;
                            parsableByteArray4 = parsableByteArray3;
                            readInt2 = i46;
                            i38 = i47;
                            str17 = str7;
                            str20 = str8;
                            str18 = str11;
                            int i88 = i16;
                            i40 = i87;
                            i12 = i88;
                        }
                    }
                    str8 = str20;
                    str11 = str18;
                    parsableByteArray3 = parsableByteArray4;
                    i19 = readInt5;
                    i18 = i40;
                    i16 = i12;
                    str9 = str16;
                    int i872 = i18 + i19;
                    str16 = str9;
                    parsableByteArray4 = parsableByteArray3;
                    readInt2 = i46;
                    i38 = i47;
                    str17 = str7;
                    str20 = str8;
                    str18 = str11;
                    int i882 = i16;
                    i40 = i872;
                    i12 = i882;
                }
                String str25 = str6;
                List list4 = list2;
                str5 = str17;
                int i89 = i45;
                int i90 = i44;
                str3 = str16;
                i5 = i38;
                i6 = readInt2;
                c4 = 7;
                parsableByteArray2 = parsableByteArray4;
                if (((Format) timedValueQueue2.values) == null && str25 != null) {
                    Format.Builder builder9 = new Format.Builder();
                    builder9.id = Integer.toString(i);
                    builder9.sampleMimeType = MimeTypes.normalizeMimeType(str25);
                    builder9.codecs = str21;
                    builder9.channelCount = i90;
                    builder9.sampleRate = i89;
                    builder9.pcmEncoding = i43;
                    builder9.initializationData = list4;
                    builder9.drmInitData = drmInitData2;
                    builder9.language = str3;
                    EsdsData esdsData4 = esdsData3;
                    if (esdsData4 != null) {
                        builder9.averageBitrate = DurationKt.saturatedCast(esdsData4.bitrate);
                        builder9.peakBitrate = DurationKt.saturatedCast(esdsData4.peakBitrate);
                    }
                    timedValueQueue2.values = new Format(builder9);
                }
                i8 = i15;
                str4 = str5;
                i7 = i14;
                parsableByteArray2.setPosition(i5 + i6);
                i37 = i8 + 1;
                str16 = str3;
                parsableByteArray4 = parsableByteArray2;
                readInt = i7;
                str17 = str4;
                drmInitData3 = drmInitData;
            }
            i7 = i3;
            str4 = str2;
            i8 = i4;
            parseVideoSampleEntry(parsableByteArray, readInt3, i5, i6, i, i2, drmInitData, timedValueQueue2, i8);
            parsableByteArray2.setPosition(i5 + i6);
            i37 = i8 + 1;
            str16 = str3;
            parsableByteArray4 = parsableByteArray2;
            readInt = i7;
            str17 = str4;
            drmInitData3 = drmInitData;
        }
        return timedValueQueue2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:302:0x00d9, code lost:
    
        if (r15 == 0) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x00db, code lost:
    
        r15 = -9223372036854775807L;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x075a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x07a9  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x07bc  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x083a  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0840  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0846  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x084d  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0851  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0866  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0912  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0956  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0854  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0849  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0843  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x083c  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x07ab  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x07a3  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x05c9 A[ADDED_TO_REGION, LOOP:14: B:246:0x05c9->B:249:0x05d4, LOOP_START, PHI: r17
      0x05c9: PHI (r17v7 int) = (r17v3 int), (r17v8 int) binds: [B:245:0x05c7, B:249:0x05d4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x062f  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0632  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:314:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0980 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:378:0x01d1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x065d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0674  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList parseTraks(Mp4Box$ContainerBox mp4Box$ContainerBox, GaplessInfoHolder gaplessInfoHolder, long j, DrmInitData drmInitData, boolean z, boolean z2, Function function) {
        long j2;
        int i;
        int i2;
        long j3;
        long scaleLargeValue;
        int i3;
        int i4;
        int i5;
        ArrayList arrayList;
        int i6;
        long j4;
        Mp4Box$LeafBox leafBoxOfType;
        Mp4Box$ContainerBox mp4Box$ContainerBox2;
        long[] jArr;
        long[] jArr2;
        Track track;
        Function function2;
        Mp4Box$ContainerBox containerBoxOfType;
        Pair create;
        int i7;
        Mp4Box$ContainerBox mp4Box$ContainerBox3;
        long readInt;
        int i8;
        SampleSizeBox wavFormat;
        boolean z3;
        int i9;
        int i10;
        int i11;
        int fixedSampleSize;
        Format format;
        long[] jArr3;
        int[] iArr;
        int[] iArr2;
        int i12;
        long j5;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        Format format2;
        int i18;
        int i19;
        boolean z4;
        int i20;
        int i21;
        Track track2;
        int i22;
        int[] iArr3;
        long[] jArr4;
        int[] iArr4;
        long j6;
        int i23;
        SampleSizeBox sampleSizeBox;
        int i24;
        long[] jArr5;
        int[] iArr5;
        int i25;
        int[] iArr6;
        long j7;
        int i26;
        long[] jArr6;
        Format format3;
        TrackSampleTable trackSampleTable;
        TrackSampleTable trackSampleTable2;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        long[] jArr7;
        int i32;
        boolean z5;
        Track track3;
        long[] jArr8;
        int[] iArr7;
        int[] iArr8;
        long[] jArr9;
        int[] iArr9;
        long[] jArr10;
        int i33;
        ArrayList arrayList2;
        Mp4Box$ContainerBox mp4Box$ContainerBox4 = mp4Box$ContainerBox;
        byte b = -1;
        ArrayList arrayList3 = new ArrayList();
        int i34 = 0;
        while (true) {
            ArrayList arrayList4 = mp4Box$ContainerBox4.containerChildren;
            if (i34 >= arrayList4.size()) {
                return arrayList3;
            }
            Mp4Box$ContainerBox mp4Box$ContainerBox5 = (Mp4Box$ContainerBox) arrayList4.get(i34);
            if (mp4Box$ContainerBox5.flags != 1953653099) {
                arrayList2 = arrayList3;
                i4 = i34;
            } else {
                Mp4Box$LeafBox leafBoxOfType2 = mp4Box$ContainerBox4.getLeafBoxOfType(1836476516);
                leafBoxOfType2.getClass();
                Mp4Box$ContainerBox containerBoxOfType2 = mp4Box$ContainerBox5.getContainerBoxOfType(1835297121);
                containerBoxOfType2.getClass();
                Mp4Box$LeafBox leafBoxOfType3 = containerBoxOfType2.getLeafBoxOfType(1751411826);
                leafBoxOfType3.getClass();
                ParsableByteArray parsableByteArray = leafBoxOfType3.data;
                parsableByteArray.setPosition(16);
                int readInt2 = parsableByteArray.readInt();
                byte b2 = readInt2 == 1936684398 ? (byte) 1 : readInt2 == 1986618469 ? (byte) 2 : (readInt2 == 1952807028 || readInt2 == 1935832172 || readInt2 == 1937072756 || readInt2 == 1668047728) ? (byte) 3 : readInt2 == 1835365473 ? (byte) 5 : b;
                if (b2 == b) {
                    function2 = function;
                    arrayList = arrayList3;
                    i4 = i34;
                    mp4Box$ContainerBox2 = mp4Box$ContainerBox5;
                    track = null;
                } else {
                    Mp4Box$LeafBox leafBoxOfType4 = mp4Box$ContainerBox5.getLeafBoxOfType(1953196132);
                    leafBoxOfType4.getClass();
                    ParsableByteArray parsableByteArray2 = leafBoxOfType4.data;
                    parsableByteArray2.setPosition(8);
                    int parseFullBoxVersion = parseFullBoxVersion(parsableByteArray2.readInt());
                    parsableByteArray2.skipBytes(parseFullBoxVersion != 0 ? 16 : 8);
                    int readInt3 = parsableByteArray2.readInt();
                    parsableByteArray2.skipBytes(4);
                    int i35 = parsableByteArray2.position;
                    int i36 = parseFullBoxVersion != 0 ? 8 : 4;
                    int i37 = 0;
                    while (true) {
                        if (i37 >= i36) {
                            parsableByteArray2.skipBytes(i36);
                            break;
                        }
                        if (parsableByteArray2.data[i35 + i37] != b) {
                            j2 = parseFullBoxVersion == 0 ? parsableByteArray2.readUnsignedInt() : parsableByteArray2.readUnsignedLongToLong();
                        } else {
                            i37++;
                        }
                    }
                    parsableByteArray2.skipBytes(16);
                    int readInt4 = parsableByteArray2.readInt();
                    int readInt5 = parsableByteArray2.readInt();
                    parsableByteArray2.skipBytes(4);
                    int readInt6 = parsableByteArray2.readInt();
                    int readInt7 = parsableByteArray2.readInt();
                    if (readInt4 == 0 && readInt5 == 65536) {
                        i = -65536;
                        if (readInt6 == -65536 && readInt7 == 0) {
                            i2 = 90;
                            j3 = j == -9223372036854775807L ? j2 : j;
                            long j8 = parseMvhd(leafBoxOfType2.data).timescale;
                            if (j3 == -9223372036854775807L) {
                                scaleLargeValue = -9223372036854775807L;
                            } else {
                                int i38 = Util.SDK_INT;
                                scaleLargeValue = Util.scaleLargeValue(j3, 1000000L, j8, RoundingMode.DOWN);
                            }
                            Mp4Box$ContainerBox containerBoxOfType3 = containerBoxOfType2.getContainerBoxOfType(1835626086);
                            containerBoxOfType3.getClass();
                            Mp4Box$ContainerBox containerBoxOfType4 = containerBoxOfType3.getContainerBoxOfType(1937007212);
                            containerBoxOfType4.getClass();
                            Mp4Box$LeafBox leafBoxOfType5 = containerBoxOfType2.getLeafBoxOfType(1835296868);
                            leafBoxOfType5.getClass();
                            ParsableByteArray parsableByteArray3 = leafBoxOfType5.data;
                            parsableByteArray3.setPosition(8);
                            int parseFullBoxVersion2 = parseFullBoxVersion(parsableByteArray3.readInt());
                            parsableByteArray3.skipBytes(parseFullBoxVersion2 == 0 ? 8 : 16);
                            long readUnsignedInt = parsableByteArray3.readUnsignedInt();
                            i3 = parsableByteArray3.position;
                            i4 = i34;
                            i5 = parseFullBoxVersion2 == 0 ? 4 : 8;
                            arrayList = arrayList3;
                            i6 = 0;
                            while (true) {
                                if (i6 >= i5) {
                                    parsableByteArray3.skipBytes(i5);
                                    break;
                                }
                                i8 = i3;
                                if (parsableByteArray3.data[i3 + i6] != -1) {
                                    long readUnsignedInt2 = parseFullBoxVersion2 == 0 ? parsableByteArray3.readUnsignedInt() : parsableByteArray3.readUnsignedLongToLong();
                                    if (readUnsignedInt2 != 0) {
                                        int i39 = Util.SDK_INT;
                                        j4 = Util.scaleLargeValue(readUnsignedInt2, 1000000L, readUnsignedInt, RoundingMode.DOWN);
                                    }
                                } else {
                                    i6++;
                                    i3 = i8;
                                }
                            }
                            j4 = -9223372036854775807L;
                            int readUnsignedShort = parsableByteArray3.readUnsignedShort();
                            String str = "" + ((char) (((readUnsignedShort >> 10) & 31) + 96)) + ((char) (((readUnsignedShort >> 5) & 31) + 96)) + ((char) ((readUnsignedShort & 31) + 96));
                            leafBoxOfType = containerBoxOfType4.getLeafBoxOfType(1937011556);
                            if (leafBoxOfType == null) {
                                throw ParserException.createForMalformedContainer(null, "Malformed sample table (stbl) missing sample description (stsd)");
                            }
                            TimedValueQueue parseStsd = parseStsd(leafBoxOfType.data, readInt3, i2, str, drmInitData, z2);
                            if (z || (containerBoxOfType = mp4Box$ContainerBox5.getContainerBoxOfType(1701082227)) == null) {
                                mp4Box$ContainerBox2 = mp4Box$ContainerBox5;
                            } else {
                                Mp4Box$LeafBox leafBoxOfType6 = containerBoxOfType.getLeafBoxOfType(1701606260);
                                if (leafBoxOfType6 == null) {
                                    mp4Box$ContainerBox2 = mp4Box$ContainerBox5;
                                    create = null;
                                } else {
                                    ParsableByteArray parsableByteArray4 = leafBoxOfType6.data;
                                    parsableByteArray4.setPosition(8);
                                    int parseFullBoxVersion3 = parseFullBoxVersion(parsableByteArray4.readInt());
                                    int readUnsignedIntToInt = parsableByteArray4.readUnsignedIntToInt();
                                    long[] jArr11 = new long[readUnsignedIntToInt];
                                    long[] jArr12 = new long[readUnsignedIntToInt];
                                    int i40 = 0;
                                    while (i40 < readUnsignedIntToInt) {
                                        jArr11[i40] = parseFullBoxVersion3 == 1 ? parsableByteArray4.readUnsignedLongToLong() : parsableByteArray4.readUnsignedInt();
                                        if (parseFullBoxVersion3 == 1) {
                                            mp4Box$ContainerBox3 = mp4Box$ContainerBox5;
                                            i7 = readUnsignedIntToInt;
                                            readInt = parsableByteArray4.readLong();
                                        } else {
                                            i7 = readUnsignedIntToInt;
                                            mp4Box$ContainerBox3 = mp4Box$ContainerBox5;
                                            readInt = parsableByteArray4.readInt();
                                        }
                                        jArr12[i40] = readInt;
                                        if (parsableByteArray4.readShort() != 1) {
                                            throw new IllegalArgumentException("Unsupported media rate.");
                                        }
                                        parsableByteArray4.skipBytes(2);
                                        i40++;
                                        readUnsignedIntToInt = i7;
                                        mp4Box$ContainerBox5 = mp4Box$ContainerBox3;
                                    }
                                    mp4Box$ContainerBox2 = mp4Box$ContainerBox5;
                                    create = Pair.create(jArr11, jArr12);
                                }
                                if (create != null) {
                                    jArr2 = (long[]) create.first;
                                    jArr = (long[]) create.second;
                                    Format format4 = (Format) parseStsd.values;
                                    track = format4 != null ? null : new Track(readInt3, b2, readUnsignedInt, j8, scaleLargeValue, j4, format4, parseStsd.size, (TrackEncryptionBox[]) parseStsd.timestamps, parseStsd.first, jArr2, jArr);
                                    function2 = function;
                                }
                            }
                            jArr = null;
                            jArr2 = null;
                            Format format42 = (Format) parseStsd.values;
                            if (format42 != null) {
                            }
                            function2 = function;
                        }
                    } else {
                        i = -65536;
                    }
                    if (readInt4 == 0 && readInt5 == i) {
                        if (readInt6 == 65536 && readInt7 == 0) {
                            i2 = 270;
                            if (j == -9223372036854775807L) {
                            }
                            long j82 = parseMvhd(leafBoxOfType2.data).timescale;
                            if (j3 == -9223372036854775807L) {
                            }
                            Mp4Box$ContainerBox containerBoxOfType32 = containerBoxOfType2.getContainerBoxOfType(1835626086);
                            containerBoxOfType32.getClass();
                            Mp4Box$ContainerBox containerBoxOfType42 = containerBoxOfType32.getContainerBoxOfType(1937007212);
                            containerBoxOfType42.getClass();
                            Mp4Box$LeafBox leafBoxOfType52 = containerBoxOfType2.getLeafBoxOfType(1835296868);
                            leafBoxOfType52.getClass();
                            ParsableByteArray parsableByteArray32 = leafBoxOfType52.data;
                            parsableByteArray32.setPosition(8);
                            int parseFullBoxVersion22 = parseFullBoxVersion(parsableByteArray32.readInt());
                            parsableByteArray32.skipBytes(parseFullBoxVersion22 == 0 ? 8 : 16);
                            long readUnsignedInt3 = parsableByteArray32.readUnsignedInt();
                            i3 = parsableByteArray32.position;
                            i4 = i34;
                            if (parseFullBoxVersion22 == 0) {
                            }
                            arrayList = arrayList3;
                            i6 = 0;
                            while (true) {
                                if (i6 >= i5) {
                                }
                                i6++;
                                i3 = i8;
                            }
                            j4 = -9223372036854775807L;
                            int readUnsignedShort2 = parsableByteArray32.readUnsignedShort();
                            String str2 = "" + ((char) (((readUnsignedShort2 >> 10) & 31) + 96)) + ((char) (((readUnsignedShort2 >> 5) & 31) + 96)) + ((char) ((readUnsignedShort2 & 31) + 96));
                            leafBoxOfType = containerBoxOfType42.getLeafBoxOfType(1937011556);
                            if (leafBoxOfType == null) {
                            }
                        } else {
                            i = -65536;
                        }
                    }
                    i2 = (readInt4 == i && readInt5 == 0 && readInt6 == 0 && readInt7 == i) ? 180 : 0;
                    if (j == -9223372036854775807L) {
                    }
                    long j822 = parseMvhd(leafBoxOfType2.data).timescale;
                    if (j3 == -9223372036854775807L) {
                    }
                    Mp4Box$ContainerBox containerBoxOfType322 = containerBoxOfType2.getContainerBoxOfType(1835626086);
                    containerBoxOfType322.getClass();
                    Mp4Box$ContainerBox containerBoxOfType422 = containerBoxOfType322.getContainerBoxOfType(1937007212);
                    containerBoxOfType422.getClass();
                    Mp4Box$LeafBox leafBoxOfType522 = containerBoxOfType2.getLeafBoxOfType(1835296868);
                    leafBoxOfType522.getClass();
                    ParsableByteArray parsableByteArray322 = leafBoxOfType522.data;
                    parsableByteArray322.setPosition(8);
                    int parseFullBoxVersion222 = parseFullBoxVersion(parsableByteArray322.readInt());
                    parsableByteArray322.skipBytes(parseFullBoxVersion222 == 0 ? 8 : 16);
                    long readUnsignedInt32 = parsableByteArray322.readUnsignedInt();
                    i3 = parsableByteArray322.position;
                    i4 = i34;
                    if (parseFullBoxVersion222 == 0) {
                    }
                    arrayList = arrayList3;
                    i6 = 0;
                    while (true) {
                        if (i6 >= i5) {
                        }
                        i6++;
                        i3 = i8;
                    }
                    j4 = -9223372036854775807L;
                    int readUnsignedShort22 = parsableByteArray322.readUnsignedShort();
                    String str22 = "" + ((char) (((readUnsignedShort22 >> 10) & 31) + 96)) + ((char) (((readUnsignedShort22 >> 5) & 31) + 96)) + ((char) ((readUnsignedShort22 & 31) + 96));
                    leafBoxOfType = containerBoxOfType422.getLeafBoxOfType(1937011556);
                    if (leafBoxOfType == null) {
                    }
                }
                Track track4 = (Track) function2.apply(track);
                if (track4 == null) {
                    arrayList2 = arrayList;
                } else {
                    Mp4Box$ContainerBox containerBoxOfType5 = mp4Box$ContainerBox2.getContainerBoxOfType(1835297121);
                    containerBoxOfType5.getClass();
                    Mp4Box$ContainerBox containerBoxOfType6 = containerBoxOfType5.getContainerBoxOfType(1835626086);
                    containerBoxOfType6.getClass();
                    Mp4Box$ContainerBox containerBoxOfType7 = containerBoxOfType6.getContainerBoxOfType(1937007212);
                    containerBoxOfType7.getClass();
                    Mp4Box$LeafBox leafBoxOfType7 = containerBoxOfType7.getLeafBoxOfType(1937011578);
                    Format format5 = track4.format;
                    if (leafBoxOfType7 != null) {
                        wavFormat = new Huffman.Node(leafBoxOfType7, format5);
                    } else {
                        Mp4Box$LeafBox leafBoxOfType8 = containerBoxOfType7.getLeafBoxOfType(1937013298);
                        if (leafBoxOfType8 == null) {
                            throw ParserException.createForMalformedContainer(null, "Track has no sample table size information");
                        }
                        wavFormat = new WavFormat(leafBoxOfType8);
                    }
                    int sampleCount = wavFormat.getSampleCount();
                    if (sampleCount == 0) {
                        trackSampleTable2 = new TrackSampleTable(track4, new long[0], new int[0], 0, new long[0], new int[0], 0L);
                    } else {
                        if (track4.type == 2) {
                            long j9 = track4.mediaDurationUs;
                            if (j9 > 0) {
                                Format.Builder buildUpon = format5.buildUpon();
                                buildUpon.frameRate = sampleCount / (j9 / 1000000.0f);
                                track4 = new Track(track4.id, track4.type, track4.timescale, track4.movieTimescale, track4.durationUs, track4.mediaDurationUs, new Format(buildUpon), track4.sampleTransformation, track4.sampleDescriptionEncryptionBoxes, track4.nalUnitLengthFieldLength, track4.editListDurations, track4.editListMediaTimes);
                            }
                        }
                        Mp4Box$LeafBox leafBoxOfType9 = containerBoxOfType7.getLeafBoxOfType(1937007471);
                        if (leafBoxOfType9 == null) {
                            leafBoxOfType9 = containerBoxOfType7.getLeafBoxOfType(1668232756);
                            leafBoxOfType9.getClass();
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        Mp4Box$LeafBox leafBoxOfType10 = containerBoxOfType7.getLeafBoxOfType(1937011555);
                        leafBoxOfType10.getClass();
                        Mp4Box$LeafBox leafBoxOfType11 = containerBoxOfType7.getLeafBoxOfType(1937011827);
                        leafBoxOfType11.getClass();
                        Mp4Box$LeafBox leafBoxOfType12 = containerBoxOfType7.getLeafBoxOfType(1937011571);
                        ParsableByteArray parsableByteArray5 = leafBoxOfType12 != null ? leafBoxOfType12.data : null;
                        Mp4Box$LeafBox leafBoxOfType13 = containerBoxOfType7.getLeafBoxOfType(1668576371);
                        ParsableByteArray parsableByteArray6 = leafBoxOfType13 != null ? leafBoxOfType13.data : null;
                        ChunkIterator chunkIterator = new ChunkIterator(leafBoxOfType10.data, leafBoxOfType9.data, z3);
                        ParsableByteArray parsableByteArray7 = leafBoxOfType11.data;
                        parsableByteArray7.setPosition(12);
                        int readUnsignedIntToInt2 = parsableByteArray7.readUnsignedIntToInt() - 1;
                        int readUnsignedIntToInt3 = parsableByteArray7.readUnsignedIntToInt();
                        int readUnsignedIntToInt4 = parsableByteArray7.readUnsignedIntToInt();
                        if (parsableByteArray6 != null) {
                            parsableByteArray6.setPosition(12);
                            i9 = parsableByteArray6.readUnsignedIntToInt();
                        } else {
                            i9 = 0;
                        }
                        if (parsableByteArray5 != null) {
                            parsableByteArray5.setPosition(12);
                            i10 = parsableByteArray5.readUnsignedIntToInt();
                            if (i10 > 0) {
                                i11 = parsableByteArray5.readUnsignedIntToInt() - 1;
                                fixedSampleSize = wavFormat.getFixedSampleSize();
                                format = track4.format;
                                String str3 = format.sampleMimeType;
                                int i41 = i11;
                                if (fixedSampleSize == -1 && (("audio/raw".equals(str3) || "audio/g711-mlaw".equals(str3) || "audio/g711-alaw".equals(str3)) && readUnsignedIntToInt2 == 0 && i9 == 0 && i10 == 0)) {
                                    int i42 = chunkIterator.length;
                                    long[] jArr13 = new long[i42];
                                    int[] iArr10 = new int[i42];
                                    while (chunkIterator.moveNext()) {
                                        int i43 = chunkIterator.index;
                                        jArr13[i43] = chunkIterator.offset;
                                        iArr10[i43] = chunkIterator.numSamples;
                                    }
                                    long j10 = readUnsignedIntToInt4;
                                    int i44 = 8192 / fixedSampleSize;
                                    int i45 = 0;
                                    for (int i46 = 0; i46 < i42; i46++) {
                                        i45 += Util.ceilDivide(iArr10[i46], i44);
                                    }
                                    long[] jArr14 = new long[i45];
                                    int[] iArr11 = new int[i45];
                                    long[] jArr15 = new long[i45];
                                    int[] iArr12 = new int[i45];
                                    int i47 = 0;
                                    int i48 = 0;
                                    int i49 = 0;
                                    int i50 = 0;
                                    while (i47 < i42) {
                                        int i51 = iArr10[i47];
                                        long j11 = jArr13[i47];
                                        int i52 = i50;
                                        int i53 = i42;
                                        int i54 = i49;
                                        int i55 = i52;
                                        long[] jArr16 = jArr13;
                                        int i56 = i51;
                                        while (i56 > 0) {
                                            int min = Math.min(i44, i56);
                                            jArr14[i55] = j11;
                                            int[] iArr13 = iArr10;
                                            int i57 = fixedSampleSize * min;
                                            iArr11[i55] = i57;
                                            i54 = Math.max(i54, i57);
                                            jArr15[i55] = i48 * j10;
                                            iArr12[i55] = 1;
                                            j11 += iArr11[i55];
                                            i48 += min;
                                            i56 -= min;
                                            i55++;
                                            i44 = i44;
                                            iArr10 = iArr13;
                                            jArr14 = jArr14;
                                        }
                                        i47++;
                                        i44 = i44;
                                        jArr13 = jArr16;
                                        iArr10 = iArr10;
                                        int i58 = i55;
                                        i49 = i54;
                                        i42 = i53;
                                        i50 = i58;
                                    }
                                    long[] jArr17 = jArr14;
                                    j6 = j10 * i48;
                                    format2 = format;
                                    track2 = track4;
                                    iArr4 = iArr12;
                                    iArr3 = iArr11;
                                    jArr4 = jArr15;
                                    i22 = i49;
                                    jArr3 = jArr17;
                                } else {
                                    jArr3 = new long[sampleCount];
                                    iArr = new int[sampleCount];
                                    long[] jArr18 = new long[sampleCount];
                                    int i59 = i10;
                                    iArr2 = new int[sampleCount];
                                    Track track5 = track4;
                                    int i60 = readUnsignedIntToInt2;
                                    i12 = i59;
                                    long j12 = 0;
                                    j5 = 0;
                                    i13 = 0;
                                    i14 = 0;
                                    i15 = 0;
                                    i16 = 0;
                                    i17 = 0;
                                    format2 = format;
                                    int i61 = i41;
                                    int i62 = i9;
                                    int i63 = readUnsignedIntToInt3;
                                    int i64 = readUnsignedIntToInt4;
                                    while (true) {
                                        if (i13 < sampleCount) {
                                            i18 = i14;
                                            i19 = i15;
                                            break;
                                        }
                                        boolean z6 = true;
                                        while (i15 == 0) {
                                            z6 = chunkIterator.moveNext();
                                            if (!z6) {
                                                break;
                                            }
                                            int i65 = i14;
                                            long j13 = chunkIterator.offset;
                                            i15 = chunkIterator.numSamples;
                                            j5 = j13;
                                            wavFormat = wavFormat;
                                            i14 = i65;
                                            sampleCount = sampleCount;
                                        }
                                        i23 = sampleCount;
                                        int i66 = i14;
                                        sampleSizeBox = wavFormat;
                                        if (!z6) {
                                            Log.w("BoxParsers", "Unexpected end of chunk data");
                                            jArr3 = Arrays.copyOf(jArr3, i13);
                                            iArr = Arrays.copyOf(iArr, i13);
                                            jArr18 = Arrays.copyOf(jArr18, i13);
                                            iArr2 = Arrays.copyOf(iArr2, i13);
                                            sampleCount = i13;
                                            i19 = i15;
                                            i18 = i66;
                                            break;
                                        }
                                        if (parsableByteArray6 != null) {
                                            while (i17 == 0 && i62 > 0) {
                                                i17 = parsableByteArray6.readUnsignedIntToInt();
                                                i16 = parsableByteArray6.readInt();
                                                i62--;
                                            }
                                            i17--;
                                        }
                                        int i67 = i16;
                                        jArr3[i13] = j5;
                                        int readNextSampleSize = sampleSizeBox.readNextSampleSize();
                                        iArr[i13] = readNextSampleSize;
                                        int i68 = readNextSampleSize > i66 ? readNextSampleSize : i66;
                                        jArr18[i13] = j12 + i67;
                                        iArr2[i13] = parsableByteArray5 == null ? 1 : 0;
                                        if (i13 == i61) {
                                            iArr2[i13] = 1;
                                            i24 = -1;
                                            i12--;
                                            if (i12 > 0) {
                                                parsableByteArray5.getClass();
                                                i61 = parsableByteArray5.readUnsignedIntToInt() - 1;
                                            }
                                        } else {
                                            i24 = -1;
                                        }
                                        int[] iArr14 = iArr2;
                                        int i69 = i12;
                                        j12 += i64;
                                        i63 += i24;
                                        if (i63 == 0 && i60 > 0) {
                                            i60--;
                                            i63 = parsableByteArray7.readUnsignedIntToInt();
                                            i64 = parsableByteArray7.readInt();
                                        }
                                        j5 += iArr[i13];
                                        i15--;
                                        i13++;
                                        i16 = i67;
                                        iArr2 = iArr14;
                                        i14 = i68;
                                        i12 = i69;
                                        wavFormat = sampleSizeBox;
                                        sampleCount = i23;
                                    }
                                    long j14 = j12 + i16;
                                    if (parsableByteArray6 != null) {
                                        while (i62 > 0) {
                                            if (parsableByteArray6.readUnsignedIntToInt() != 0) {
                                                z4 = false;
                                                break;
                                            }
                                            parsableByteArray6.readInt();
                                            i62--;
                                        }
                                    }
                                    z4 = true;
                                    if (i12 != 0 && i63 == 0 && i19 == 0 && i60 == 0) {
                                        i20 = i17;
                                        if (i20 == 0 && z4) {
                                            i21 = sampleCount;
                                            track2 = track5;
                                            i22 = i18;
                                            iArr3 = iArr;
                                            jArr4 = jArr18;
                                            sampleCount = i21;
                                            iArr4 = iArr2;
                                            j6 = j14;
                                        }
                                    } else {
                                        i20 = i17;
                                    }
                                    StringBuilder sb = new StringBuilder("Inconsistent stbl box for track ");
                                    i21 = sampleCount;
                                    track2 = track5;
                                    sb.append(track2.id);
                                    sb.append(": remainingSynchronizationSamples ");
                                    sb.append(i12);
                                    sb.append(", remainingSamplesAtTimestampDelta ");
                                    sb.append(i63);
                                    sb.append(", remainingSamplesInChunk ");
                                    sb.append(i19);
                                    sb.append(", remainingTimestampDeltaChanges ");
                                    sb.append(i60);
                                    sb.append(", remainingSamplesAtTimestampOffset ");
                                    sb.append(i20);
                                    sb.append(z4 ? ", ctts invalid" : "");
                                    Log.w("BoxParsers", sb.toString());
                                    i22 = i18;
                                    iArr3 = iArr;
                                    jArr4 = jArr18;
                                    sampleCount = i21;
                                    iArr4 = iArr2;
                                    j6 = j14;
                                }
                                RoundingMode roundingMode = RoundingMode.DOWN;
                                long scaleLargeValue2 = Util.scaleLargeValue(j6, 1000000L, track2.timescale, roundingMode);
                                long j15 = track2.timescale;
                                jArr5 = track2.editListDurations;
                                if (jArr5 != null) {
                                    Util.scaleLargeTimestampsInPlace(jArr4, j15);
                                    trackSampleTable2 = new TrackSampleTable(track2, jArr3, iArr3, i22, jArr4, iArr4, scaleLargeValue2);
                                } else {
                                    int length = jArr5.length;
                                    int i70 = track2.type;
                                    long[] jArr19 = track2.editListMediaTimes;
                                    if (length == 1 && i70 == 1 && jArr4.length >= 2) {
                                        jArr19.getClass();
                                        long j16 = jArr19[0];
                                        i25 = sampleCount;
                                        jArr6 = jArr19;
                                        i26 = i70;
                                        iArr6 = iArr4;
                                        long scaleLargeValue3 = j16 + Util.scaleLargeValue(jArr5[0], track2.timescale, track2.movieTimescale, roundingMode);
                                        int length2 = jArr4.length - 1;
                                        int constrainValue = Util.constrainValue(4, 0, length2);
                                        iArr5 = iArr3;
                                        int constrainValue2 = Util.constrainValue(jArr4.length - 4, 0, length2);
                                        long j17 = jArr4[0];
                                        if (j17 <= j16 && j16 < jArr4[constrainValue] && jArr4[constrainValue2] < scaleLargeValue3 && scaleLargeValue3 <= j6) {
                                            format3 = format2;
                                            long j18 = format3.sampleRate;
                                            long scaleLargeValue4 = Util.scaleLargeValue(j16 - j17, j18, track2.timescale, roundingMode);
                                            j7 = j6;
                                            long scaleLargeValue5 = Util.scaleLargeValue(j6 - scaleLargeValue3, j18, track2.timescale, roundingMode);
                                            if ((scaleLargeValue4 != 0 || scaleLargeValue5 != 0) && scaleLargeValue4 <= 2147483647L && scaleLargeValue5 <= 2147483647L) {
                                                gaplessInfoHolder.encoderDelay = (int) scaleLargeValue4;
                                                gaplessInfoHolder.encoderPadding = (int) scaleLargeValue5;
                                                Util.scaleLargeTimestampsInPlace(jArr4, j15);
                                                trackSampleTable = new TrackSampleTable(track2, jArr3, iArr5, i22, jArr4, iArr6, Util.scaleLargeValue(jArr5[0], 1000000L, track2.movieTimescale, roundingMode));
                                                trackSampleTable2 = trackSampleTable;
                                            }
                                            if (jArr5.length != 1) {
                                                i27 = 0;
                                                if (jArr5[0] == 0) {
                                                    jArr6.getClass();
                                                    long j19 = jArr6[0];
                                                    for (int i71 = 0; i71 < jArr4.length; i71++) {
                                                        jArr4[i71] = Util.scaleLargeValue(jArr4[i71] - j19, 1000000L, track2.timescale, RoundingMode.DOWN);
                                                    }
                                                    trackSampleTable = new TrackSampleTable(track2, jArr3, iArr5, i22, jArr4, iArr6, Util.scaleLargeValue(j7 - j19, 1000000L, track2.timescale, RoundingMode.DOWN));
                                                    trackSampleTable2 = trackSampleTable;
                                                } else {
                                                    i29 = i26;
                                                    i28 = 1;
                                                }
                                            } else {
                                                i27 = 0;
                                                i28 = 1;
                                                i29 = i26;
                                            }
                                            boolean z7 = i29 != i28 ? 1 : i27;
                                            int[] iArr15 = new int[jArr5.length];
                                            int[] iArr16 = new int[jArr5.length];
                                            jArr6.getClass();
                                            i30 = i27;
                                            int i72 = i30;
                                            int i73 = i72;
                                            int i74 = i73;
                                            while (i30 < jArr5.length) {
                                                int i75 = i29;
                                                long j20 = jArr6[i30];
                                                if (j20 != -1) {
                                                    int i76 = i74;
                                                    jArr10 = jArr5;
                                                    long scaleLargeValue6 = Util.scaleLargeValue(jArr5[i30], track2.timescale, track2.movieTimescale, RoundingMode.DOWN);
                                                    int i77 = 1;
                                                    iArr15[i30] = Util.binarySearchFloor(jArr4, j20, true);
                                                    while (true) {
                                                        int i78 = iArr15[i30];
                                                        if (i78 < 0 || (iArr6[i78] & 1) != 0) {
                                                            break;
                                                        }
                                                        iArr15[i30] = i78 - i77;
                                                        i77 = 1;
                                                    }
                                                    long j21 = j20 + scaleLargeValue6;
                                                    iArr16[i30] = Util.binarySearchCeil(jArr4, j21, z7);
                                                    i33 = i75;
                                                    if (i33 == 2) {
                                                        while (true) {
                                                            int i79 = iArr16[i30];
                                                            if (i79 >= jArr4.length - 1) {
                                                                break;
                                                            }
                                                            int i80 = i79 + 1;
                                                            if (jArr4[i80] > j21) {
                                                                break;
                                                            }
                                                            iArr16[i30] = i80;
                                                        }
                                                    }
                                                    int i81 = iArr16[i30];
                                                    int i82 = iArr15[i30];
                                                    int i83 = (i81 - i82) + i73;
                                                    i72 = (i76 != i82 ? 1 : 0) | i72;
                                                    i73 = i83;
                                                    i74 = i81;
                                                } else {
                                                    jArr10 = jArr5;
                                                    i33 = i75;
                                                }
                                                i30++;
                                                i29 = i33;
                                                jArr5 = jArr10;
                                            }
                                            long[] jArr20 = jArr5;
                                            i31 = (i73 == i25 ? 1 : 0) | i72;
                                            long[] jArr21 = i31 == 0 ? new long[i73] : jArr3;
                                            int[] iArr17 = i31 == 0 ? new int[i73] : iArr5;
                                            if (i31 != 0) {
                                                i22 = 0;
                                            }
                                            int[] iArr18 = i31 == 0 ? new int[i73] : iArr6;
                                            long[] jArr22 = new long[i73];
                                            jArr7 = jArr20;
                                            long j22 = 0;
                                            int i84 = i22;
                                            i32 = 0;
                                            z5 = false;
                                            int i85 = 0;
                                            Format format6 = format3;
                                            while (i32 < jArr7.length) {
                                                long j23 = jArr6[i32];
                                                int i86 = iArr15[i32];
                                                int[] iArr19 = iArr15;
                                                int i87 = iArr16[i32];
                                                if (i31 != 0) {
                                                    iArr7 = iArr16;
                                                    int i88 = i87 - i86;
                                                    System.arraycopy(jArr3, i86, jArr21, i85, i88);
                                                    jArr8 = jArr3;
                                                    iArr8 = iArr5;
                                                    System.arraycopy(iArr8, i86, iArr17, i85, i88);
                                                    jArr9 = jArr21;
                                                    iArr9 = iArr6;
                                                    System.arraycopy(iArr9, i86, iArr18, i85, i88);
                                                } else {
                                                    jArr8 = jArr3;
                                                    iArr7 = iArr16;
                                                    iArr8 = iArr5;
                                                    jArr9 = jArr21;
                                                    iArr9 = iArr6;
                                                }
                                                int i89 = i84;
                                                while (i86 < i87) {
                                                    RoundingMode roundingMode2 = RoundingMode.DOWN;
                                                    int i90 = i32;
                                                    boolean z8 = z5;
                                                    long scaleLargeValue7 = Util.scaleLargeValue(j22, 1000000L, track2.movieTimescale, roundingMode2);
                                                    long[] jArr23 = jArr7;
                                                    long j24 = j22;
                                                    long scaleLargeValue8 = Util.scaleLargeValue(jArr4[i86] - j23, 1000000L, track2.timescale, roundingMode2);
                                                    if (scaleLargeValue8 < 0) {
                                                        z8 = true;
                                                    }
                                                    jArr22[i85] = scaleLargeValue7 + scaleLargeValue8;
                                                    if (i31 != 0 && iArr17[i85] > i89) {
                                                        i89 = iArr8[i86];
                                                    }
                                                    i85++;
                                                    i86++;
                                                    i32 = i90;
                                                    z5 = z8;
                                                    jArr7 = jArr23;
                                                    j22 = j24;
                                                }
                                                int i91 = i32;
                                                long[] jArr24 = jArr7;
                                                j22 += jArr24[i91];
                                                i32 = i91 + 1;
                                                iArr6 = iArr9;
                                                i84 = i89;
                                                iArr15 = iArr19;
                                                jArr21 = jArr9;
                                                iArr16 = iArr7;
                                                jArr7 = jArr24;
                                                iArr5 = iArr8;
                                                jArr3 = jArr8;
                                            }
                                            long[] jArr25 = jArr21;
                                            long scaleLargeValue9 = Util.scaleLargeValue(j22, 1000000L, track2.movieTimescale, RoundingMode.DOWN);
                                            if (z5) {
                                                track3 = track2;
                                            } else {
                                                Format.Builder buildUpon2 = format6.buildUpon();
                                                buildUpon2.hasPrerollSamples = true;
                                                track3 = new Track(track2.id, track2.type, track2.timescale, track2.movieTimescale, track2.durationUs, track2.mediaDurationUs, new Format(buildUpon2), track2.sampleTransformation, track2.sampleDescriptionEncryptionBoxes, track2.nalUnitLengthFieldLength, track2.editListDurations, track2.editListMediaTimes);
                                            }
                                            trackSampleTable2 = new TrackSampleTable(track3, jArr25, iArr17, i84, jArr22, iArr18, scaleLargeValue9);
                                        } else {
                                            j7 = j6;
                                        }
                                    } else {
                                        iArr5 = iArr3;
                                        i25 = sampleCount;
                                        iArr6 = iArr4;
                                        j7 = j6;
                                        i26 = i70;
                                        jArr6 = jArr19;
                                    }
                                    format3 = format2;
                                    if (jArr5.length != 1) {
                                    }
                                    if (i29 != i28) {
                                    }
                                    int[] iArr152 = new int[jArr5.length];
                                    int[] iArr162 = new int[jArr5.length];
                                    jArr6.getClass();
                                    i30 = i27;
                                    int i722 = i30;
                                    int i732 = i722;
                                    int i742 = i732;
                                    while (i30 < jArr5.length) {
                                    }
                                    long[] jArr202 = jArr5;
                                    i31 = (i732 == i25 ? 1 : 0) | i722;
                                    if (i31 == 0) {
                                    }
                                    if (i31 == 0) {
                                    }
                                    if (i31 != 0) {
                                    }
                                    if (i31 == 0) {
                                    }
                                    long[] jArr222 = new long[i732];
                                    jArr7 = jArr202;
                                    long j222 = 0;
                                    int i842 = i22;
                                    i32 = 0;
                                    z5 = false;
                                    int i852 = 0;
                                    Format format62 = format3;
                                    while (i32 < jArr7.length) {
                                    }
                                    long[] jArr252 = jArr21;
                                    long scaleLargeValue92 = Util.scaleLargeValue(j222, 1000000L, track2.movieTimescale, RoundingMode.DOWN);
                                    if (z5) {
                                    }
                                    trackSampleTable2 = new TrackSampleTable(track3, jArr252, iArr17, i842, jArr222, iArr18, scaleLargeValue92);
                                }
                            } else {
                                parsableByteArray5 = null;
                            }
                        } else {
                            i10 = 0;
                        }
                        i11 = -1;
                        fixedSampleSize = wavFormat.getFixedSampleSize();
                        format = track4.format;
                        String str32 = format.sampleMimeType;
                        int i412 = i11;
                        if (fixedSampleSize == -1) {
                        }
                        jArr3 = new long[sampleCount];
                        iArr = new int[sampleCount];
                        long[] jArr182 = new long[sampleCount];
                        int i592 = i10;
                        iArr2 = new int[sampleCount];
                        Track track52 = track4;
                        int i602 = readUnsignedIntToInt2;
                        i12 = i592;
                        long j122 = 0;
                        j5 = 0;
                        i13 = 0;
                        i14 = 0;
                        i15 = 0;
                        i16 = 0;
                        i17 = 0;
                        format2 = format;
                        int i612 = i412;
                        int i622 = i9;
                        int i632 = readUnsignedIntToInt3;
                        int i642 = readUnsignedIntToInt4;
                        while (true) {
                            if (i13 < sampleCount) {
                            }
                            j5 += iArr[i13];
                            i15--;
                            i13++;
                            i16 = i67;
                            iArr2 = iArr14;
                            i14 = i68;
                            i12 = i69;
                            wavFormat = sampleSizeBox;
                            sampleCount = i23;
                        }
                        long j142 = j122 + i16;
                        if (parsableByteArray6 != null) {
                        }
                        z4 = true;
                        if (i12 != 0) {
                        }
                        i20 = i17;
                        StringBuilder sb2 = new StringBuilder("Inconsistent stbl box for track ");
                        i21 = sampleCount;
                        track2 = track52;
                        sb2.append(track2.id);
                        sb2.append(": remainingSynchronizationSamples ");
                        sb2.append(i12);
                        sb2.append(", remainingSamplesAtTimestampDelta ");
                        sb2.append(i632);
                        sb2.append(", remainingSamplesInChunk ");
                        sb2.append(i19);
                        sb2.append(", remainingTimestampDeltaChanges ");
                        sb2.append(i602);
                        sb2.append(", remainingSamplesAtTimestampOffset ");
                        sb2.append(i20);
                        sb2.append(z4 ? ", ctts invalid" : "");
                        Log.w("BoxParsers", sb2.toString());
                        i22 = i18;
                        iArr3 = iArr;
                        jArr4 = jArr182;
                        sampleCount = i21;
                        iArr4 = iArr2;
                        j6 = j142;
                        RoundingMode roundingMode3 = RoundingMode.DOWN;
                        long scaleLargeValue22 = Util.scaleLargeValue(j6, 1000000L, track2.timescale, roundingMode3);
                        long j152 = track2.timescale;
                        jArr5 = track2.editListDurations;
                        if (jArr5 != null) {
                        }
                    }
                    arrayList2 = arrayList;
                    arrayList2.add(trackSampleTable2);
                }
            }
            i34 = i4 + 1;
            arrayList3 = arrayList2;
            b = -1;
            mp4Box$ContainerBox4 = mp4Box$ContainerBox;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:289:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0657  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void parseVideoSampleEntry(ParsableByteArray parsableByteArray, int i, int i2, int i3, int i4, int i5, DrmInitData drmInitData, TimedValueQueue timedValueQueue, int i6) {
        String str;
        int i7;
        List list;
        DrmInitData drmInitData2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        MetadataRepo metadataRepo;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int readBits;
        int i18;
        int i19;
        int i20;
        int i21;
        ColorInfo colorInfo;
        int i22;
        int readBits2;
        int i23;
        int i24;
        int i25;
        String str2;
        int i26;
        ViewModelProvider viewModelProvider;
        int i27;
        int i28 = i2;
        int i29 = i3;
        DrmInitData drmInitData3 = drmInitData;
        TimedValueQueue timedValueQueue2 = timedValueQueue;
        parsableByteArray.setPosition(i28 + 16);
        parsableByteArray.skipBytes(16);
        int readUnsignedShort = parsableByteArray.readUnsignedShort();
        int readUnsignedShort2 = parsableByteArray.readUnsignedShort();
        parsableByteArray.skipBytes(50);
        int i30 = parsableByteArray.position;
        int i31 = i;
        if (i31 == 1701733238) {
            Pair parseSampleEntryEncryptionData = parseSampleEntryEncryptionData(parsableByteArray, i28, i29);
            if (parseSampleEntryEncryptionData != null) {
                i31 = ((Integer) parseSampleEntryEncryptionData.first).intValue();
                drmInitData3 = drmInitData3 == null ? null : drmInitData3.copyWithSchemeType(((TrackEncryptionBox) parseSampleEntryEncryptionData.second).schemeType);
                ((TrackEncryptionBox[]) timedValueQueue2.timestamps)[i6] = (TrackEncryptionBox) parseSampleEntryEncryptionData.second;
            }
            parsableByteArray.setPosition(i30);
        }
        String str3 = "video/3gpp";
        String str4 = i31 == 1831958048 ? "video/mpeg" : i31 == 1211250227 ? "video/3gpp" : null;
        float f = 1.0f;
        MetadataRepo metadataRepo2 = null;
        ByteBuffer byteBuffer = null;
        List list2 = null;
        String str5 = null;
        byte[] bArr = null;
        int i32 = -1;
        int i33 = -1;
        int i34 = -1;
        int i35 = -1;
        int i36 = -1;
        int i37 = 8;
        int i38 = 8;
        EsdsData esdsData = null;
        boolean z = false;
        while (i30 - i28 < i29) {
            parsableByteArray.setPosition(i30);
            int i39 = parsableByteArray.position;
            int readInt = parsableByteArray.readInt();
            if (readInt == 0 && parsableByteArray.position - i28 == i29) {
                break;
            }
            String str6 = "childAtomSize must be positive";
            AacUtil.checkContainerInput("childAtomSize must be positive", readInt > 0);
            int readInt2 = parsableByteArray.readInt();
            if (readInt2 == 1635148611) {
                AacUtil.checkContainerInput(null, str4 == null);
                parsableByteArray.setPosition(i39 + 8);
                AvcConfig parse = AvcConfig.parse(parsableByteArray);
                timedValueQueue2.first = parse.nalUnitLengthFieldLength;
                if (!z) {
                    f = parse.pixelWidthHeightRatio;
                }
                ArrayList arrayList = parse.initializationData;
                str4 = "video/avc";
                String str7 = parse.codecs;
                int i40 = parse.maxNumReorderFrames;
                int i41 = parse.colorSpace;
                int i42 = parse.colorRange;
                int i43 = parse.colorTransfer;
                int i44 = parse.bitdepthLuma;
                i38 = parse.bitdepthChroma;
                drmInitData2 = drmInitData3;
                i8 = readUnsignedShort;
                i9 = readUnsignedShort2;
                i10 = i30;
                str = str3;
                i34 = i41;
                i35 = i42;
                i11 = i32;
                i7 = i43;
                list2 = arrayList;
                i12 = i31;
                str5 = str7;
                i33 = i40;
                i13 = i44;
            } else if (readInt2 == 1752589123) {
                AacUtil.checkContainerInput(null, str4 == null);
                parsableByteArray.setPosition(i39 + 8);
                HevcConfig parseImpl = HevcConfig.parseImpl(parsableByteArray, false, null);
                timedValueQueue2.first = parseImpl.nalUnitLengthFieldLength;
                if (!z) {
                    f = parseImpl.pixelWidthHeightRatio;
                }
                int i45 = parseImpl.stereoMode;
                if (i45 != -1) {
                    i32 = i45;
                }
                List list3 = parseImpl.initializationData;
                int i46 = parseImpl.maxNumReorderPics;
                String str8 = parseImpl.codecs;
                int i47 = parseImpl.colorSpace;
                int i48 = parseImpl.colorRange;
                list2 = list3;
                int i49 = parseImpl.colorTransfer;
                int i50 = parseImpl.bitdepthLuma;
                i38 = parseImpl.bitdepthChroma;
                drmInitData2 = drmInitData3;
                i8 = readUnsignedShort;
                i9 = readUnsignedShort2;
                i10 = i30;
                str = str3;
                i34 = i47;
                i35 = i48;
                i7 = i49;
                i11 = i32;
                i13 = i50;
                i33 = i46;
                i12 = i31;
                str5 = str8;
                metadataRepo2 = parseImpl.vpsData;
                str4 = "video/hevc";
            } else if (readInt2 == 1818785347) {
                AacUtil.checkContainerInput("lhvC must follow hvcC atom", "video/hevc".equals(str4));
                AacUtil.checkContainerInput("must have at least two layers", metadataRepo2 != null && ((ImmutableList) metadataRepo2.mMetadataList).size() >= 2);
                parsableByteArray.setPosition(i39 + 8);
                metadataRepo2.getClass();
                HevcConfig parseImpl2 = HevcConfig.parseImpl(parsableByteArray, true, metadataRepo2);
                AacUtil.checkContainerInput("nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms", timedValueQueue2.first == parseImpl2.nalUnitLengthFieldLength);
                int i51 = parseImpl2.colorSpace;
                int i52 = i34;
                if (i51 != -1) {
                    AacUtil.checkContainerInput("colorSpace must be the same for both views", i52 == i51);
                }
                int i53 = parseImpl2.colorRange;
                int i54 = i35;
                if (i53 != -1) {
                    AacUtil.checkContainerInput("colorRange must be the same for both views", i54 == i53);
                }
                int i55 = parseImpl2.colorTransfer;
                if (i55 != -1) {
                    i27 = i36;
                    AacUtil.checkContainerInput("colorTransfer must be the same for both views", i27 == i55);
                } else {
                    i27 = i36;
                }
                i13 = i37;
                int i56 = i27;
                AacUtil.checkContainerInput("bitdepthLuma must be the same for both views", i13 == parseImpl2.bitdepthLuma);
                int i57 = i38;
                AacUtil.checkContainerInput("bitdepthChroma must be the same for both views", i57 == parseImpl2.bitdepthChroma);
                List list4 = list2;
                if (list4 == null) {
                    throw ParserException.createForMalformedContainer(null, "initializationData must be already set from hvcC atom");
                }
                ImmutableList.Builder builder = ImmutableList.builder();
                builder.addAll(list4);
                builder.addAll(parseImpl2.initializationData);
                list2 = builder.build();
                drmInitData2 = drmInitData3;
                i8 = readUnsignedShort;
                i9 = readUnsignedShort2;
                i10 = i30;
                str = str3;
                i35 = i54;
                i7 = i56;
                i11 = i32;
                i38 = i57;
                str5 = parseImpl2.codecs;
                i34 = i52;
                i12 = i31;
                str4 = "video/mv-hevc";
            } else {
                str = str3;
                List list5 = list2;
                int i58 = i34;
                int i59 = i35;
                i7 = i36;
                int i60 = i37;
                int i61 = i38;
                if (readInt2 == 1986361461) {
                    parsableByteArray.setPosition(i39 + 8);
                    int i62 = parsableByteArray.position;
                    drmInitData2 = drmInitData3;
                    ViewModelProvider viewModelProvider2 = null;
                    while (i62 - i39 < readInt) {
                        parsableByteArray.setPosition(i62);
                        int readInt3 = parsableByteArray.readInt();
                        List list6 = list5;
                        AacUtil.checkContainerInput(str6, readInt3 > 0);
                        int i63 = readUnsignedShort2;
                        if (parsableByteArray.readInt() == 1702454643) {
                            parsableByteArray.setPosition(i62 + 8);
                            int i64 = parsableByteArray.position;
                            while (true) {
                                if (i64 - i62 >= readInt3) {
                                    i25 = readUnsignedShort;
                                    str2 = str6;
                                    i26 = i30;
                                    viewModelProvider = null;
                                    break;
                                }
                                parsableByteArray.setPosition(i64);
                                int readInt4 = parsableByteArray.readInt();
                                AacUtil.checkContainerInput(str6, readInt4 > 0);
                                str2 = str6;
                                if (parsableByteArray.readInt() == 1937011305) {
                                    parsableByteArray.skipBytes(4);
                                    int readUnsignedByte = parsableByteArray.readUnsignedByte();
                                    i25 = readUnsignedShort;
                                    i26 = i30;
                                    boolean z2 = (readUnsignedByte & 1) == 1;
                                    boolean z3 = (readUnsignedByte & 2) == 2;
                                    boolean z4 = (readUnsignedByte & 8) == 8;
                                    StriData striData = new StriData();
                                    striData.hasLeftEyeView = z2;
                                    striData.hasRightEyeView = z3;
                                    striData.eyeViewsReversed = z4;
                                    viewModelProvider = new ViewModelProvider(striData);
                                } else {
                                    i64 += readInt4;
                                    str6 = str2;
                                }
                            }
                            viewModelProvider2 = viewModelProvider;
                        } else {
                            i25 = readUnsignedShort;
                            str2 = str6;
                            i26 = i30;
                        }
                        i62 += readInt3;
                        list5 = list6;
                        readUnsignedShort2 = i63;
                        str6 = str2;
                        readUnsignedShort = i25;
                        i30 = i26;
                    }
                    list = list5;
                    i8 = readUnsignedShort;
                    i9 = readUnsignedShort2;
                    i10 = i30;
                    DrawResult drawResult = viewModelProvider2 == null ? null : new DrawResult(viewModelProvider2);
                    if (drawResult != null) {
                        StriData striData2 = (StriData) ((ViewModelProvider) drawResult.block).impl;
                        if (metadataRepo2 == null || ((ImmutableList) metadataRepo2.mMetadataList).size() < 2) {
                            i23 = i32;
                            if (i23 == -1) {
                                i24 = striData2.eyeViewsReversed ? 5 : 4;
                                i11 = i24;
                                i13 = i60;
                                i38 = i61;
                                i34 = i58;
                                i12 = i31;
                                i35 = i59;
                            }
                            i24 = i23;
                            i11 = i24;
                            i13 = i60;
                            i38 = i61;
                            i34 = i58;
                            i12 = i31;
                            i35 = i59;
                        } else {
                            AacUtil.checkContainerInput("both eye views must be marked as available", striData2.hasLeftEyeView && striData2.hasRightEyeView);
                            AacUtil.checkContainerInput("for MV-HEVC, eye_views_reversed must be set to false", !striData2.eyeViewsReversed);
                        }
                    }
                    i23 = i32;
                    i24 = i23;
                    i11 = i24;
                    i13 = i60;
                    i38 = i61;
                    i34 = i58;
                    i12 = i31;
                    i35 = i59;
                } else {
                    list = list5;
                    drmInitData2 = drmInitData3;
                    i8 = readUnsignedShort;
                    i9 = readUnsignedShort2;
                    i10 = i30;
                    i11 = i32;
                    if (readInt2 == 1685480259 || readInt2 == 1685485123) {
                        i12 = i31;
                        metadataRepo = metadataRepo2;
                        Joiner parse2 = Joiner.parse(parsableByteArray);
                        if (parse2 != null) {
                            str4 = "video/dolby-vision";
                            str5 = parse2.separator;
                        }
                    } else if (readInt2 == 1987076931) {
                        AacUtil.checkContainerInput(null, str4 == null);
                        String str9 = i31 == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                        parsableByteArray.setPosition(i39 + 12);
                        byte readUnsignedByte2 = (byte) parsableByteArray.readUnsignedByte();
                        byte readUnsignedByte3 = (byte) parsableByteArray.readUnsignedByte();
                        int readUnsignedByte4 = parsableByteArray.readUnsignedByte();
                        int i65 = readUnsignedByte4 >> 4;
                        byte b = (byte) ((readUnsignedByte4 >> 1) & 7);
                        if (str9.equals("video/x-vnd.on2.vp9")) {
                            byte[] bArr2 = CodecSpecificDataUtil.NAL_START_CODE;
                            list2 = ImmutableList.of((Object) new byte[]{1, 1, readUnsignedByte2, 2, 1, readUnsignedByte3, 3, 1, (byte) i65, 4, 1, b});
                        } else {
                            list2 = list;
                        }
                        boolean z5 = (readUnsignedByte4 & 1) != 0;
                        int readUnsignedByte5 = parsableByteArray.readUnsignedByte();
                        int readUnsignedByte6 = parsableByteArray.readUnsignedByte();
                        i34 = ColorInfo.isoColorPrimariesToColorSpace(readUnsignedByte5);
                        str4 = str9;
                        i35 = z5 ? 1 : 2;
                        i7 = ColorInfo.isoTransferCharacteristicsToColorTransfer(readUnsignedByte6);
                        i13 = i65;
                        i38 = i13;
                        i12 = i31;
                    } else if (readInt2 == 1635135811) {
                        int i66 = readInt - 8;
                        byte[] bArr3 = new byte[i66];
                        parsableByteArray.readBytes(bArr3, 0, i66);
                        list2 = ImmutableList.of((Object) bArr3);
                        parsableByteArray.setPosition(i39 + 8);
                        byte[] bArr4 = parsableByteArray.data;
                        VorbisBitArray vorbisBitArray = new VorbisBitArray(bArr4.length, bArr4);
                        vorbisBitArray.setPosition(parsableByteArray.position * 8);
                        vorbisBitArray.skipBytes(1);
                        int readBits3 = vorbisBitArray.readBits(3);
                        vorbisBitArray.skipBits(6);
                        boolean readBit = vorbisBitArray.readBit();
                        boolean readBit2 = vorbisBitArray.readBit();
                        if (readBits3 == 2 && readBit) {
                            i14 = readBit2 ? 12 : 10;
                            i15 = readBit2 ? 12 : 10;
                        } else if (readBits3 <= 2) {
                            int i67 = readBit ? 10 : 8;
                            i15 = readBit ? 10 : 8;
                            i14 = i67;
                        } else {
                            i14 = -1;
                            i15 = -1;
                        }
                        vorbisBitArray.skipBits(13);
                        vorbisBitArray.skipBit();
                        int readBits4 = vorbisBitArray.readBits(4);
                        if (readBits4 != 1) {
                            Log.i("BoxParsers", "Unsupported obu_type: " + readBits4);
                            colorInfo = new ColorInfo(-1, -1, -1, i14, i15, null);
                        } else if (vorbisBitArray.readBit()) {
                            Log.i("BoxParsers", "Unsupported obu_extension_flag");
                            colorInfo = new ColorInfo(-1, -1, -1, i14, i15, null);
                        } else {
                            boolean readBit3 = vorbisBitArray.readBit();
                            vorbisBitArray.skipBit();
                            if (!readBit3 || vorbisBitArray.readBits(8) <= 127) {
                                int readBits5 = vorbisBitArray.readBits(3);
                                vorbisBitArray.skipBit();
                                if (vorbisBitArray.readBit()) {
                                    Log.i("BoxParsers", "Unsupported reduced_still_picture_header");
                                    colorInfo = new ColorInfo(-1, -1, -1, i14, i15, null);
                                } else if (vorbisBitArray.readBit()) {
                                    Log.i("BoxParsers", "Unsupported timing_info_present_flag");
                                    colorInfo = new ColorInfo(-1, -1, -1, i14, i15, null);
                                } else if (vorbisBitArray.readBit()) {
                                    Log.i("BoxParsers", "Unsupported initial_display_delay_present_flag");
                                    colorInfo = new ColorInfo(-1, -1, -1, i14, i15, null);
                                } else {
                                    int readBits6 = vorbisBitArray.readBits(5);
                                    for (int i68 = 0; i68 <= readBits6; i68++) {
                                        vorbisBitArray.skipBits(12);
                                        if (vorbisBitArray.readBits(5) > 7) {
                                            vorbisBitArray.skipBit();
                                        }
                                    }
                                    int readBits7 = vorbisBitArray.readBits(4);
                                    int readBits8 = vorbisBitArray.readBits(4);
                                    vorbisBitArray.skipBits(readBits7 + 1);
                                    vorbisBitArray.skipBits(readBits8 + 1);
                                    if (vorbisBitArray.readBit()) {
                                        i16 = 7;
                                        vorbisBitArray.skipBits(7);
                                    } else {
                                        i16 = 7;
                                    }
                                    vorbisBitArray.skipBits(i16);
                                    boolean readBit4 = vorbisBitArray.readBit();
                                    if (readBit4) {
                                        vorbisBitArray.skipBits(2);
                                    }
                                    if (vorbisBitArray.readBit()) {
                                        i17 = 1;
                                        readBits = 2;
                                    } else {
                                        i17 = 1;
                                        readBits = vorbisBitArray.readBits(1);
                                    }
                                    if (readBits > 0 && !vorbisBitArray.readBit()) {
                                        vorbisBitArray.skipBits(i17);
                                    }
                                    if (readBit4) {
                                        i18 = 3;
                                        vorbisBitArray.skipBits(3);
                                    } else {
                                        i18 = 3;
                                    }
                                    vorbisBitArray.skipBits(i18);
                                    boolean readBit5 = vorbisBitArray.readBit();
                                    if (readBits5 == 2 && readBit5) {
                                        vorbisBitArray.skipBit();
                                    }
                                    boolean z6 = readBits5 != 1 && vorbisBitArray.readBit();
                                    if (vorbisBitArray.readBit()) {
                                        int readBits9 = vorbisBitArray.readBits(8);
                                        int readBits10 = vorbisBitArray.readBits(8);
                                        int readBits11 = vorbisBitArray.readBits(8);
                                        if (z6) {
                                            i22 = 1;
                                        } else {
                                            i22 = 1;
                                            if (readBits9 == 1 && readBits10 == 13 && readBits11 == 0) {
                                                readBits2 = 1;
                                                int isoColorPrimariesToColorSpace = ColorInfo.isoColorPrimariesToColorSpace(readBits9);
                                                i20 = readBits2 != i22 ? 1 : 2;
                                                i21 = ColorInfo.isoTransferCharacteristicsToColorTransfer(readBits10);
                                                i19 = isoColorPrimariesToColorSpace;
                                            }
                                        }
                                        readBits2 = vorbisBitArray.readBits(i22);
                                        int isoColorPrimariesToColorSpace2 = ColorInfo.isoColorPrimariesToColorSpace(readBits9);
                                        i20 = readBits2 != i22 ? 1 : 2;
                                        i21 = ColorInfo.isoTransferCharacteristicsToColorTransfer(readBits10);
                                        i19 = isoColorPrimariesToColorSpace2;
                                    } else {
                                        i19 = -1;
                                        i20 = -1;
                                        i21 = -1;
                                    }
                                    colorInfo = new ColorInfo(i19, i20, i21, i14, i15, null);
                                    int i69 = colorInfo.lumaBitdepth;
                                    int i70 = colorInfo.chromaBitdepth;
                                    int i71 = colorInfo.colorSpace;
                                    int i72 = colorInfo.colorRange;
                                    i7 = colorInfo.colorTransfer;
                                    i38 = i70;
                                    i34 = i71;
                                    i12 = i31;
                                    i35 = i72;
                                    str4 = "video/av01";
                                    i13 = i69;
                                }
                            } else {
                                Log.i("BoxParsers", "Excessive obu_size");
                                colorInfo = new ColorInfo(-1, -1, -1, i14, i15, null);
                            }
                        }
                        int i692 = colorInfo.lumaBitdepth;
                        int i702 = colorInfo.chromaBitdepth;
                        int i712 = colorInfo.colorSpace;
                        int i722 = colorInfo.colorRange;
                        i7 = colorInfo.colorTransfer;
                        i38 = i702;
                        i34 = i712;
                        i12 = i31;
                        i35 = i722;
                        str4 = "video/av01";
                        i13 = i692;
                    } else if (readInt2 == 1668050025) {
                        if (byteBuffer == null) {
                            byteBuffer = ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
                        }
                        ByteBuffer byteBuffer2 = byteBuffer;
                        byteBuffer2.position(21);
                        byteBuffer2.putShort(parsableByteArray.readShort());
                        byteBuffer2.putShort(parsableByteArray.readShort());
                        byteBuffer = byteBuffer2;
                        i12 = i31;
                        i13 = i60;
                        i38 = i61;
                        i34 = i58;
                        i35 = i59;
                    } else {
                        if (readInt2 == 1835295606) {
                            if (byteBuffer == null) {
                                byteBuffer = ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
                            }
                            ByteBuffer byteBuffer3 = byteBuffer;
                            short readShort = parsableByteArray.readShort();
                            short readShort2 = parsableByteArray.readShort();
                            short readShort3 = parsableByteArray.readShort();
                            short readShort4 = parsableByteArray.readShort();
                            short readShort5 = parsableByteArray.readShort();
                            short readShort6 = parsableByteArray.readShort();
                            short readShort7 = parsableByteArray.readShort();
                            i12 = i31;
                            short readShort8 = parsableByteArray.readShort();
                            long readUnsignedInt = parsableByteArray.readUnsignedInt();
                            long readUnsignedInt2 = parsableByteArray.readUnsignedInt();
                            byteBuffer3.position(1);
                            byteBuffer3.putShort(readShort5);
                            byteBuffer3.putShort(readShort6);
                            byteBuffer3.putShort(readShort);
                            byteBuffer3.putShort(readShort2);
                            byteBuffer3.putShort(readShort3);
                            byteBuffer3.putShort(readShort4);
                            byteBuffer3.putShort(readShort7);
                            byteBuffer3.putShort(readShort8);
                            byteBuffer3.putShort((short) (readUnsignedInt / 10000));
                            byteBuffer3.putShort((short) (readUnsignedInt2 / 10000));
                            byteBuffer = byteBuffer3;
                            i13 = i60;
                            metadataRepo2 = metadataRepo2;
                        } else {
                            i12 = i31;
                            metadataRepo = metadataRepo2;
                            if (readInt2 == 1681012275) {
                                AacUtil.checkContainerInput(null, str4 == null);
                                str4 = str;
                                i13 = i60;
                                metadataRepo2 = metadataRepo;
                            } else if (readInt2 == 1702061171) {
                                AacUtil.checkContainerInput(null, str4 == null);
                                EsdsData parseEsdsFromParent = parseEsdsFromParent(i39, parsableByteArray);
                                byte[] bArr5 = (byte[]) parseEsdsFromParent.initializationData;
                                List of = bArr5 != null ? ImmutableList.of((Object) bArr5) : list;
                                esdsData = parseEsdsFromParent;
                                str4 = (String) parseEsdsFromParent.mimeType;
                                i13 = i60;
                                metadataRepo2 = metadataRepo;
                                i34 = i58;
                                i38 = i61;
                                i35 = i59;
                                list2 = of;
                            } else if (readInt2 == 1885434736) {
                                parsableByteArray.setPosition(i39 + 8);
                                f = parsableByteArray.readUnsignedIntToInt() / parsableByteArray.readUnsignedIntToInt();
                                i13 = i60;
                                metadataRepo2 = metadataRepo;
                                z = true;
                                i34 = i58;
                                i38 = i61;
                                i35 = i59;
                            } else if (readInt2 == 1937126244) {
                                int i73 = i39 + 8;
                                while (true) {
                                    if (i73 - i39 >= readInt) {
                                        bArr = null;
                                        break;
                                    }
                                    parsableByteArray.setPosition(i73);
                                    int readInt5 = parsableByteArray.readInt();
                                    if (parsableByteArray.readInt() == 1886547818) {
                                        bArr = Arrays.copyOfRange(parsableByteArray.data, i73, readInt5 + i73);
                                        break;
                                    }
                                    i73 += readInt5;
                                }
                                i13 = i60;
                                metadataRepo2 = metadataRepo;
                            } else if (readInt2 == 1936995172) {
                                int readUnsignedByte7 = parsableByteArray.readUnsignedByte();
                                parsableByteArray.skipBytes(3);
                                if (readUnsignedByte7 == 0) {
                                    int readUnsignedByte8 = parsableByteArray.readUnsignedByte();
                                    if (readUnsignedByte8 == 0) {
                                        i11 = 0;
                                    } else if (readUnsignedByte8 == 1) {
                                        i11 = 1;
                                    } else if (readUnsignedByte8 == 2) {
                                        i11 = 2;
                                    } else if (readUnsignedByte8 == 3) {
                                        i11 = 3;
                                    }
                                }
                                i13 = i60;
                                metadataRepo2 = metadataRepo;
                                i34 = i58;
                                i38 = i61;
                                i35 = i59;
                            } else if (readInt2 == 1668246642 && i58 == -1 && i7 == -1) {
                                int readInt6 = parsableByteArray.readInt();
                                if (readInt6 == 1852009592 || readInt6 == 1852009571) {
                                    int readUnsignedShort3 = parsableByteArray.readUnsignedShort();
                                    int readUnsignedShort4 = parsableByteArray.readUnsignedShort();
                                    parsableByteArray.skipBytes(2);
                                    boolean z7 = readInt == 19 && (parsableByteArray.readUnsignedByte() & 128) != 0;
                                    list2 = list;
                                    i13 = i60;
                                    metadataRepo2 = metadataRepo;
                                    i34 = ColorInfo.isoColorPrimariesToColorSpace(readUnsignedShort3);
                                    i38 = i61;
                                    i35 = z7 ? 1 : 2;
                                    i7 = ColorInfo.isoTransferCharacteristicsToColorTransfer(readUnsignedShort4);
                                } else {
                                    Log.w("BoxParsers", "Unsupported color type: " + Buffer.getBoxTypeString(readInt6));
                                }
                            }
                        }
                        i34 = i58;
                        i38 = i61;
                        i35 = i59;
                    }
                    i13 = i60;
                    metadataRepo2 = metadataRepo;
                    i34 = i58;
                    i38 = i61;
                    i35 = i59;
                }
                list2 = list;
            }
            i28 = i2;
            timedValueQueue2 = timedValueQueue;
            i30 = i10 + readInt;
            i31 = i12;
            readUnsignedShort2 = i9;
            readUnsignedShort = i8;
            i29 = i3;
            i32 = i11;
            i37 = i13;
            drmInitData3 = drmInitData2;
            i36 = i7;
            str3 = str;
        }
        int i74 = readUnsignedShort;
        List list7 = list2;
        int i75 = i34;
        int i76 = i35;
        int i77 = i36;
        int i78 = i37;
        int i79 = i38;
        DrmInitData drmInitData4 = drmInitData3;
        int i80 = readUnsignedShort2;
        int i81 = i32;
        if (str4 == null) {
            return;
        }
        Format.Builder builder2 = new Format.Builder();
        builder2.id = Integer.toString(i4);
        builder2.sampleMimeType = MimeTypes.normalizeMimeType(str4);
        builder2.codecs = str5;
        builder2.width = i74;
        builder2.height = i80;
        builder2.pixelWidthHeightRatio = f;
        builder2.rotationDegrees = i5;
        builder2.projectionData = bArr;
        builder2.stereoMode = i81;
        builder2.initializationData = list7;
        builder2.maxNumReorderSamples = i33;
        builder2.drmInitData = drmInitData4;
        builder2.colorInfo = new ColorInfo(i75, i76, i77, i78, i79, byteBuffer != null ? byteBuffer.array() : null);
        EsdsData esdsData2 = esdsData;
        if (esdsData2 != null) {
            builder2.averageBitrate = DurationKt.saturatedCast(esdsData2.bitrate);
            builder2.peakBitrate = DurationKt.saturatedCast(esdsData2.peakBitrate);
        }
        timedValueQueue.values = new Format(builder2);
    }

    public final class EsdsData implements MouseSelectionObserver, OggSeeker {
        public long bitrate;
        public Object initializationData;
        public Object mimeType;
        public long peakBitrate;

        public EsdsData(long j, int i) {
            Log.checkState(((Allocation) this.mimeType) == null);
            this.bitrate = j;
            this.peakBitrate = j + i;
        }

        public static final long access$calculateAverageTime(EsdsData esdsData, long j, long j2) {
            esdsData.getClass();
            if (j2 == 0) {
                return j;
            }
            long j3 = 4;
            return (j / j3) + ((j2 / j3) * 3);
        }

        @Override // androidx.media3.extractor.ogg.OggSeeker
        public SeekMap createSeekMap() {
            Log.checkState(this.bitrate != -1);
            return new SeekMap.Unseekable(1, this.bitrate, (FlacStreamMetadata) this.mimeType);
        }

        @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
        /* renamed from: onDrag-3MmeM6k */
        public boolean mo170onDrag3MmeM6k(long j, SelectionAdjustment$Companion$$ExternalSyntheticLambda0 selectionAdjustment$Companion$$ExternalSyntheticLambda0) {
            LayoutCoordinates layoutCoordinates = (LayoutCoordinates) ((SelectionController$modifier$1) this.mimeType).invoke();
            if (layoutCoordinates == null) {
                return true;
            }
            if (!layoutCoordinates.isAttached()) {
                return false;
            }
            SelectionRegistrar selectionRegistrar = (SelectionRegistrar) this.initializationData;
            if (!SelectionRegistrarKt.hasSelection(selectionRegistrar, this.peakBitrate)) {
                return false;
            }
            if (!((SelectionRegistrarImpl) selectionRegistrar).m177notifySelectionUpdatenjBpvok(layoutCoordinates, j, this.bitrate, selectionAdjustment$Companion$$ExternalSyntheticLambda0, false)) {
                return true;
            }
            this.bitrate = j;
            return true;
        }

        @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
        public void onDragDone() {
            SelectionManager.AnonymousClass5 anonymousClass5 = ((SelectionRegistrarImpl) ((SelectionRegistrar) this.initializationData)).onSelectionUpdateEndCallback;
            if (anonymousClass5 != null) {
                anonymousClass5.invoke();
            }
        }

        @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
        /* renamed from: onStart-3MmeM6k */
        public boolean mo171onStart3MmeM6k(long j, SelectionAdjustment$Companion$$ExternalSyntheticLambda0 selectionAdjustment$Companion$$ExternalSyntheticLambda0) {
            LayoutCoordinates layoutCoordinates = (LayoutCoordinates) ((SelectionController$modifier$1) this.mimeType).invoke();
            if (layoutCoordinates == null || !layoutCoordinates.isAttached()) {
                return false;
            }
            SelectionRegistrarImpl selectionRegistrarImpl = (SelectionRegistrarImpl) ((SelectionRegistrar) this.initializationData);
            SelectionManager.AnonymousClass2 anonymousClass2 = selectionRegistrarImpl.onSelectionUpdateStartCallback;
            if (anonymousClass2 != null) {
                anonymousClass2.invoke(Boolean.FALSE, layoutCoordinates, new Offset(j), selectionAdjustment$Companion$$ExternalSyntheticLambda0);
            }
            this.bitrate = j;
            return SelectionRegistrarKt.hasSelection(selectionRegistrarImpl, this.peakBitrate);
        }

        @Override // androidx.media3.extractor.ogg.OggSeeker
        public long read(DefaultExtractorInput defaultExtractorInput) {
            long j = this.peakBitrate;
            if (j < 0) {
                return -1L;
            }
            long j2 = -(j + 2);
            this.peakBitrate = -1L;
            return j2;
        }

        @Override // androidx.media3.extractor.ogg.OggSeeker
        public void startSeek(long j) {
            long[] jArr = (long[]) ((RealStrongMemoryCache) this.initializationData).weakMemoryCache;
            this.peakBitrate = jArr[Util.binarySearchFloor(jArr, j, true)];
        }

        public EsdsData(String str, byte[] bArr, long j, long j2) {
            this.mimeType = str;
            this.initializationData = bArr;
            this.bitrate = j;
            this.peakBitrate = j2;
        }
    }
}
