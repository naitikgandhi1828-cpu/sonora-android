package androidx.media3.extractor.mkv;

import android.util.Pair;
import android.util.SparseArray;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.media3.common.C;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.DataReader;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.LongArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.AvcConfig;
import androidx.media3.extractor.ChunkIndex;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.HevcConfig;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.TrueHdSampleRechunker;
import androidx.media3.extractor.VorbisBitArray;
import androidx.media3.extractor.mkv.DefaultEbmlReader;
import androidx.media3.extractor.text.SubtitleParser;
import coil.ImageLoader$Builder;
import coil.memory.RealWeakMemoryCache;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableList;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class MatroskaExtractor implements Extractor {
    public static final byte[] SSA_DIALOGUE_FORMAT;
    public static final byte[] SSA_PREFIX;
    public static final byte[] SUBRIP_PREFIX = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final Map TRACK_NAME_TO_ROTATION_DEGREES;
    public static final byte[] VTT_PREFIX;
    public static final UUID WAVE_SUBFORMAT_PCM;
    public int blockAdditionalId;
    public long blockDurationUs;
    public int blockFlags;
    public long blockGroupDiscardPaddingNs;
    public boolean blockHasReferenceBlock;
    public int blockSampleCount;
    public int blockSampleIndex;
    public int[] blockSampleSizes;
    public int blockState;
    public long blockTimeUs;
    public int blockTrackNumber;
    public int blockTrackNumberLength;
    public long clusterTimecodeUs;
    public LongArray cueClusterPositions;
    public LongArray cueTimesUs;
    public long cuesContentPosition;
    public Track currentTrack;
    public long durationTimecode;
    public long durationUs;
    public final ParsableByteArray encryptionInitializationVector;
    public final ParsableByteArray encryptionSubsampleData;
    public ByteBuffer encryptionSubsampleDataBuffer;
    public ExtractorOutput extractorOutput;
    public boolean haveOutputSample;
    public final ParsableByteArray nalLength;
    public final ParsableByteArray nalStartCode;
    public final boolean parseSubtitlesDuringExtraction;
    public final DefaultEbmlReader reader;
    public int sampleBytesRead;
    public int sampleBytesWritten;
    public int sampleCurrentNalBytesRemaining;
    public boolean sampleEncodingHandled;
    public boolean sampleInitializationVectorRead;
    public int samplePartitionCount;
    public boolean samplePartitionCountRead;
    public byte sampleSignalByte;
    public boolean sampleSignalByteRead;
    public final ParsableByteArray sampleStrippedBytes;
    public final ParsableByteArray scratch;
    public int seekEntryId;
    public final ParsableByteArray seekEntryIdBytes;
    public long seekEntryPosition;
    public boolean seekForCues;
    public final boolean seekForCuesEnabled;
    public long seekPositionAfterBuildingCues;
    public boolean seenClusterPositionForCurrentCuePoint;
    public long segmentContentPosition;
    public long segmentContentSize;
    public boolean sentSeekMap;
    public final SubtitleParser.Factory subtitleParserFactory;
    public final ParsableByteArray subtitleSample;
    public final ParsableByteArray supplementalData;
    public long timecodeScale;
    public final SparseArray tracks;
    public final VarintReader varintReader;
    public final ParsableByteArray vorbisNumPageSamples;

    public final class Track {
        public int audioBitDepth;
        public int bitsPerChannel;
        public int blockAddIdType;
        public int channelCount;
        public long codecDelayNs;
        public String codecId;
        public byte[] codecPrivate;
        public int colorRange;
        public int colorSpace;
        public int colorTransfer;
        public TrackOutput.CryptoData cryptoData;
        public int defaultSampleDurationNs;
        public int displayHeight;
        public int displayUnit;
        public int displayWidth;
        public byte[] dolbyVisionConfigBytes;
        public DrmInitData drmInitData;
        public boolean flagDefault;
        public boolean flagForced;
        public boolean hasColorInfo;
        public boolean hasContentEncryption;
        public int height;
        public String language;
        public int maxBlockAdditionId;
        public int maxContentLuminance;
        public int maxFrameAverageLuminance;
        public float maxMasteringLuminance;
        public float minMasteringLuminance;
        public int nalUnitLengthFieldLength;
        public String name;
        public int number;
        public TrackOutput output;
        public float primaryBChromaticityX;
        public float primaryBChromaticityY;
        public float primaryGChromaticityX;
        public float primaryGChromaticityY;
        public float primaryRChromaticityX;
        public float primaryRChromaticityY;
        public byte[] projectionData;
        public float projectionPosePitch;
        public float projectionPoseRoll;
        public float projectionPoseYaw;
        public int projectionType;
        public int sampleRate;
        public byte[] sampleStrippedBytes;
        public long seekPreRollNs;
        public int stereoMode;
        public TrueHdSampleRechunker trueHdSampleRechunker;
        public int type;
        public float whitePointChromaticityX;
        public float whitePointChromaticityY;
        public int width;

        public final byte[] getCodecPrivate(String str) {
            byte[] bArr = this.codecPrivate;
            if (bArr != null) {
                return bArr;
            }
            throw ParserException.createForMalformedContainer(null, "Missing CodecPrivate for codec " + str);
        }
    }

    static {
        int i = Util.SDK_INT;
        SSA_DIALOGUE_FORMAT = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        SSA_PREFIX = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        VTT_PREFIX = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        WAVE_SUBFORMAT_PCM = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap hashMap = new HashMap();
        ErrorCode$EnumUnboxingLocalUtility.m(0, hashMap, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        ErrorCode$EnumUnboxingLocalUtility.m(180, hashMap, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        TRACK_NAME_TO_ROTATION_DEGREES = Collections.unmodifiableMap(hashMap);
    }

    public MatroskaExtractor(SubtitleParser.Factory factory, int i) {
        DefaultEbmlReader defaultEbmlReader = new DefaultEbmlReader();
        this.segmentContentPosition = -1L;
        this.timecodeScale = -9223372036854775807L;
        this.durationTimecode = -9223372036854775807L;
        this.durationUs = -9223372036854775807L;
        this.cuesContentPosition = -1L;
        this.seekPositionAfterBuildingCues = -1L;
        this.clusterTimecodeUs = -9223372036854775807L;
        this.reader = defaultEbmlReader;
        defaultEbmlReader.processor = new DrawResult(this);
        this.subtitleParserFactory = factory;
        this.seekForCuesEnabled = (i & 1) == 0;
        this.parseSubtitlesDuringExtraction = (i & 2) == 0;
        this.varintReader = new VarintReader();
        this.tracks = new SparseArray();
        this.scratch = new ParsableByteArray(4);
        this.vorbisNumPageSamples = new ParsableByteArray(ByteBuffer.allocate(4).putInt(-1).array());
        this.seekEntryIdBytes = new ParsableByteArray(4);
        this.nalStartCode = new ParsableByteArray(NalUnitUtil.NAL_START_CODE);
        this.nalLength = new ParsableByteArray(4);
        this.sampleStrippedBytes = new ParsableByteArray();
        this.subtitleSample = new ParsableByteArray();
        this.encryptionInitializationVector = new ParsableByteArray(8);
        this.encryptionSubsampleData = new ParsableByteArray();
        this.supplementalData = new ParsableByteArray();
        this.blockSampleSizes = new int[1];
    }

    public static byte[] formatSubtitleTimecode(long j, long j2, String str) {
        Log.checkArgument(j != -9223372036854775807L);
        int i = (int) (j / 3600000000L);
        long j3 = j - (i * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (i2 * 60000000);
        int i3 = (int) (j4 / 1000000);
        String format = String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2)));
        int i4 = Util.SDK_INT;
        return format.getBytes(StandardCharsets.UTF_8);
    }

    public final void assertInCues(int i) {
        if (this.cueTimesUs == null || this.cueClusterPositions == null) {
            throw ParserException.createForMalformedContainer(null, "Element " + i + " must be in a Cues");
        }
    }

    public final void assertInTrackEntry(int i) {
        if (this.currentTrack != null) {
            return;
        }
        throw ParserException.createForMalformedContainer(null, "Element " + i + " must be in a TrackEntry");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void commitSampleToOutput(Track track, long j, int i, int i2, int i3) {
        byte[] formatSubtitleTimecode;
        int i4;
        int i5;
        TrueHdSampleRechunker trueHdSampleRechunker = track.trueHdSampleRechunker;
        if (trueHdSampleRechunker != null) {
            trueHdSampleRechunker.sampleMetadata(track.output, j, i, i2, i3, track.cryptoData);
        } else {
            if ("S_TEXT/UTF8".equals(track.codecId) || "S_TEXT/ASS".equals(track.codecId) || "S_TEXT/WEBVTT".equals(track.codecId)) {
                if (this.blockSampleCount > 1) {
                    Log.w("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j2 = this.blockDurationUs;
                    if (j2 == -9223372036854775807L) {
                        Log.w("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        String str = track.codecId;
                        ParsableByteArray parsableByteArray = this.subtitleSample;
                        byte[] bArr = parsableByteArray.data;
                        str.getClass();
                        switch (str) {
                            case "S_TEXT/ASS":
                                formatSubtitleTimecode = formatSubtitleTimecode(j2, 10000L, "%01d:%02d:%02d:%02d");
                                i4 = 21;
                                break;
                            case "S_TEXT/WEBVTT":
                                formatSubtitleTimecode = formatSubtitleTimecode(j2, 1000L, "%02d:%02d:%02d.%03d");
                                i4 = 25;
                                break;
                            case "S_TEXT/UTF8":
                                formatSubtitleTimecode = formatSubtitleTimecode(j2, 1000L, "%02d:%02d:%02d,%03d");
                                i4 = 19;
                                break;
                            default:
                                throw new IllegalArgumentException();
                        }
                        System.arraycopy(formatSubtitleTimecode, 0, bArr, i4, formatSubtitleTimecode.length);
                        int i6 = parsableByteArray.position;
                        while (true) {
                            if (i6 < parsableByteArray.limit) {
                                if (parsableByteArray.data[i6] == 0) {
                                    parsableByteArray.setLimit(i6);
                                } else {
                                    i6++;
                                }
                            }
                        }
                        track.output.sampleData(parsableByteArray, parsableByteArray.limit, 0);
                        i5 = i2 + parsableByteArray.limit;
                        if ((i & 268435456) != 0) {
                            int i7 = this.blockSampleCount;
                            ParsableByteArray parsableByteArray2 = this.supplementalData;
                            if (i7 > 1) {
                                parsableByteArray2.reset(0);
                            } else {
                                int i8 = parsableByteArray2.limit;
                                track.output.sampleData(parsableByteArray2, i8, 2);
                                i5 += i8;
                            }
                        }
                        track.output.sampleMetadata(j, i, i5, i3, track.cryptoData);
                    }
                }
            }
            i5 = i2;
            if ((i & 268435456) != 0) {
            }
            track.output.sampleMetadata(j, i, i5, i3, track.cryptoData);
        }
        this.haveOutputSample = true;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void init(ExtractorOutput extractorOutput) {
        if (this.parseSubtitlesDuringExtraction) {
            extractorOutput = new ImageLoader$Builder(extractorOutput, this.subtitleParserFactory);
        }
        this.extractorOutput = extractorOutput;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:553:0x0a8e, code lost:
    
        if (r1.readLong() == r11.getLeastSignificantBits()) goto L520;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0de9, code lost:
    
        r20 = true;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0ae3  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0afa  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0b15  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0cff  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0b22  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0afc  */
    /* JADX WARN: Type inference failed for: r0v91, types: [androidx.media3.extractor.mkv.MatroskaExtractor$Track, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v98 */
    /* JADX WARN: Type inference failed for: r0v99, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r1v36, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r4v25, types: [androidx.media3.extractor.DefaultExtractorInput] */
    @Override // androidx.media3.extractor.Extractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int read(ExtractorInput extractorInput, PositionHolder positionHolder) {
        String str;
        String str2;
        String str3;
        ArrayDeque arrayDeque;
        String str4;
        String str5;
        PositionHolder positionHolder2;
        boolean z;
        int i;
        String str6;
        ?? r4;
        int parseUnsignedVarintLength;
        int assembleVarint;
        String str7;
        String str8;
        String str9;
        String str10;
        char c;
        char c2;
        char c3;
        String str11;
        List singletonList;
        int i2;
        String str12;
        int i3;
        RuntimeException runtimeException;
        Pair pair;
        String str13;
        int i4;
        String str14;
        Format.Builder builder;
        boolean equals;
        int i5;
        int i6;
        ColorInfo colorInfo;
        byte[] bArr;
        int i7;
        String str15;
        Track track;
        Joiner parse;
        List list;
        String str16;
        String str17;
        String str18;
        SeekMap unseekable;
        int i8;
        MatroskaExtractor matroskaExtractor = this;
        String str19 = "A_MPEG/L2";
        String str20 = "A_VORBIS";
        String str21 = "A_TRUEHD";
        String str22 = "A_MS/ACM";
        String str23 = "V_MPEG4/ISO/SP";
        String str24 = "V_MPEG4/ISO/AP";
        String str25 = "A_OPUS";
        matroskaExtractor.haveOutputSample = false;
        boolean z2 = true;
        while (z2 && !matroskaExtractor.haveOutputSample) {
            DefaultEbmlReader defaultEbmlReader = matroskaExtractor.reader;
            Log.checkStateNotNull(defaultEbmlReader.processor);
            while (true) {
                ArrayDeque arrayDeque2 = defaultEbmlReader.masterElementsStack;
                DefaultEbmlReader.MasterElement masterElement = (DefaultEbmlReader.MasterElement) arrayDeque2.peek();
                if (masterElement != null) {
                    arrayDeque = arrayDeque2;
                    if (((DefaultExtractorInput) extractorInput).position >= masterElement.elementEndPosition) {
                        DrawResult drawResult = defaultEbmlReader.processor;
                        int i9 = ((DefaultEbmlReader.MasterElement) arrayDeque.pop()).elementId;
                        MatroskaExtractor matroskaExtractor2 = (MatroskaExtractor) drawResult.block;
                        Log.checkStateNotNull(matroskaExtractor2.extractorOutput);
                        SparseArray sparseArray = matroskaExtractor2.tracks;
                        if (i9 == 160) {
                            str = str20;
                            str2 = str21;
                            str3 = str22;
                            str7 = str25;
                            str4 = str19;
                            if (matroskaExtractor2.blockState == 2) {
                                Track track2 = (Track) sparseArray.get(matroskaExtractor2.blockTrackNumber);
                                track2.output.getClass();
                                if (matroskaExtractor2.blockGroupDiscardPaddingNs > 0) {
                                    str5 = str7;
                                    if (str5.equals(track2.codecId)) {
                                        byte[] array = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(matroskaExtractor2.blockGroupDiscardPaddingNs).array();
                                        ParsableByteArray parsableByteArray = matroskaExtractor2.supplementalData;
                                        parsableByteArray.getClass();
                                        parsableByteArray.reset(array.length, array);
                                    }
                                } else {
                                    str5 = str7;
                                }
                                int i10 = 0;
                                for (int i11 = 0; i11 < matroskaExtractor2.blockSampleCount; i11++) {
                                    i10 += matroskaExtractor2.blockSampleSizes[i11];
                                }
                                for (int i12 = 0; i12 < matroskaExtractor2.blockSampleCount; i12++) {
                                    long j = matroskaExtractor2.blockTimeUs + ((track2.defaultSampleDurationNs * i12) / 1000);
                                    int i13 = matroskaExtractor2.blockFlags;
                                    if (i12 == 0 && !matroskaExtractor2.blockHasReferenceBlock) {
                                        i13 |= 1;
                                    }
                                    int i14 = matroskaExtractor2.blockSampleSizes[i12];
                                    i10 -= i14;
                                    matroskaExtractor2.commitSampleToOutput(track2, j, i13, i14, i10);
                                }
                                matroskaExtractor2.blockState = 0;
                            }
                            str5 = str7;
                        } else if (i9 != 174) {
                            if (i9 == 19899) {
                                str16 = str20;
                                str2 = str21;
                                str3 = str22;
                                str17 = str23;
                                str18 = str24;
                                str4 = str19;
                                int i15 = matroskaExtractor2.seekEntryId;
                                if (i15 != -1) {
                                    long j2 = matroskaExtractor2.seekEntryPosition;
                                    if (j2 != -1) {
                                        if (i15 == 475249515) {
                                            matroskaExtractor2.cuesContentPosition = j2;
                                        }
                                    }
                                }
                                throw ParserException.createForMalformedContainer(null, "Mandatory element SeekID or SeekPosition not found");
                            }
                            if (i9 == 25152) {
                                str16 = str20;
                                str2 = str21;
                                str3 = str22;
                                str17 = str23;
                                str18 = str24;
                                str4 = str19;
                                matroskaExtractor2.assertInTrackEntry(i9);
                                Track track3 = matroskaExtractor2.currentTrack;
                                if (track3.hasContentEncryption) {
                                    TrackOutput.CryptoData cryptoData = track3.cryptoData;
                                    if (cryptoData == null) {
                                        throw ParserException.createForMalformedContainer(null, "Encrypted Track found but ContentEncKeyID was not found");
                                    }
                                    track3.drmInitData = new DrmInitData(null, true, new DrmInitData.SchemeData(C.UUID_NIL, null, "video/webm", cryptoData.encryptionKey));
                                }
                            } else if (i9 == 28032) {
                                str16 = str20;
                                str2 = str21;
                                str3 = str22;
                                str17 = str23;
                                str18 = str24;
                                str4 = str19;
                                matroskaExtractor2.assertInTrackEntry(i9);
                                Track track4 = matroskaExtractor2.currentTrack;
                                if (track4.hasContentEncryption && track4.sampleStrippedBytes != null) {
                                    throw ParserException.createForMalformedContainer(null, "Combining encryption and compression is not supported");
                                }
                            } else if (i9 == 357149030) {
                                str16 = str20;
                                str2 = str21;
                                str3 = str22;
                                str17 = str23;
                                str18 = str24;
                                str4 = str19;
                                if (matroskaExtractor2.timecodeScale == -9223372036854775807L) {
                                    matroskaExtractor2.timecodeScale = 1000000L;
                                }
                                long j3 = matroskaExtractor2.durationTimecode;
                                if (j3 != -9223372036854775807L) {
                                    matroskaExtractor2.durationUs = matroskaExtractor2.scaleTimecodeToUs(j3);
                                }
                            } else if (i9 == 374648427) {
                                str16 = str20;
                                str2 = str21;
                                str3 = str22;
                                str17 = str23;
                                str18 = str24;
                                str4 = str19;
                                if (sparseArray.size() == 0) {
                                    throw ParserException.createForMalformedContainer(null, "No valid tracks were found");
                                }
                                matroskaExtractor2.extractorOutput.endTracks();
                            } else if (i9 != 475249515) {
                                str = str20;
                                str2 = str21;
                                str3 = str22;
                                str4 = str19;
                                str5 = str25;
                            } else {
                                if (matroskaExtractor2.sentSeekMap) {
                                    str16 = str20;
                                    str2 = str21;
                                    str3 = str22;
                                    str17 = str23;
                                    str18 = str24;
                                    str4 = str19;
                                } else {
                                    ExtractorOutput extractorOutput = matroskaExtractor2.extractorOutput;
                                    LongArray longArray = matroskaExtractor2.cueTimesUs;
                                    LongArray longArray2 = matroskaExtractor2.cueClusterPositions;
                                    if (matroskaExtractor2.segmentContentPosition == -1 || matroskaExtractor2.durationUs == -9223372036854775807L || longArray == null || (i8 = longArray.size) == 0 || longArray2 == null || longArray2.size != i8) {
                                        str16 = str20;
                                        str2 = str21;
                                        str3 = str22;
                                        str17 = str23;
                                        str18 = str24;
                                        str4 = str19;
                                        unseekable = new SeekMap.Unseekable(matroskaExtractor2.durationUs);
                                    } else {
                                        int[] iArr = new int[i8];
                                        long[] jArr = new long[i8];
                                        long[] jArr2 = new long[i8];
                                        str18 = str24;
                                        long[] jArr3 = new long[i8];
                                        str17 = str23;
                                        int i16 = 0;
                                        while (i16 < i8) {
                                            jArr3[i16] = longArray.get(i16);
                                            jArr[i16] = longArray2.get(i16) + matroskaExtractor2.segmentContentPosition;
                                            i16++;
                                            str21 = str21;
                                            str22 = str22;
                                        }
                                        str2 = str21;
                                        str3 = str22;
                                        int i17 = 0;
                                        while (true) {
                                            int i18 = i8 - 1;
                                            if (i17 < i18) {
                                                int i19 = i17 + 1;
                                                iArr[i17] = (int) (jArr[i19] - jArr[i17]);
                                                jArr2[i17] = jArr3[i19] - jArr3[i17];
                                                i17 = i19;
                                            } else {
                                                int i20 = i18;
                                                while (true) {
                                                    if (i20 > 0) {
                                                        str4 = str19;
                                                        str16 = str20;
                                                        if (jArr3[i20] > matroskaExtractor2.durationUs) {
                                                            i20--;
                                                            str19 = str4;
                                                            str20 = str16;
                                                        }
                                                    } else {
                                                        str4 = str19;
                                                        str16 = str20;
                                                    }
                                                }
                                                iArr[i20] = (int) ((matroskaExtractor2.segmentContentPosition + matroskaExtractor2.segmentContentSize) - jArr[i20]);
                                                jArr2[i20] = matroskaExtractor2.durationUs - jArr3[i20];
                                                if (i20 < i18) {
                                                    Log.w("MatroskaExtractor", "Discarding trailing cue points with timestamps greater than total duration");
                                                    int i21 = i20 + 1;
                                                    iArr = Arrays.copyOf(iArr, i21);
                                                    jArr = Arrays.copyOf(jArr, i21);
                                                    jArr2 = Arrays.copyOf(jArr2, i21);
                                                    jArr3 = Arrays.copyOf(jArr3, i21);
                                                }
                                                unseekable = new ChunkIndex(iArr, jArr, jArr2, jArr3);
                                            }
                                        }
                                    }
                                    extractorOutput.seekMap(unseekable);
                                    matroskaExtractor2.sentSeekMap = true;
                                }
                                matroskaExtractor2.cueTimesUs = null;
                                matroskaExtractor2.cueClusterPositions = null;
                            }
                            str5 = str25;
                            str24 = str18;
                            str23 = str17;
                            str = str16;
                        } else {
                            String str26 = str20;
                            String str27 = str21;
                            String str28 = str22;
                            String str29 = str23;
                            String str30 = str24;
                            str4 = str19;
                            ?? r0 = matroskaExtractor2.currentTrack;
                            Log.checkStateNotNull(r0);
                            String str31 = r0.codecId;
                            if (str31 == null) {
                                throw ParserException.createForMalformedContainer(null, "CodecId is missing in TrackEntry element");
                            }
                            switch (str31.hashCode()) {
                                case -2095576542:
                                    str8 = str26;
                                    str24 = str30;
                                    str23 = str29;
                                    str9 = str27;
                                    str10 = str28;
                                    if (str31.equals(str24)) {
                                        c = 0;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case -2095575984:
                                    str8 = str26;
                                    str23 = str29;
                                    str9 = str27;
                                    str10 = str28;
                                    if (str31.equals(str23)) {
                                        str24 = str30;
                                        c = 1;
                                        break;
                                    } else {
                                        str24 = str30;
                                        c = 65535;
                                        break;
                                    }
                                case -1985379776:
                                    str8 = str26;
                                    str9 = str27;
                                    str10 = str28;
                                    str24 = str30;
                                    if (str31.equals(str10)) {
                                        str23 = str29;
                                        c = 2;
                                        break;
                                    } else {
                                        str23 = str29;
                                        c = 65535;
                                        break;
                                    }
                                case -1784763192:
                                    str8 = str26;
                                    str9 = str27;
                                    str24 = str30;
                                    str23 = str29;
                                    if (str31.equals(str9)) {
                                        str10 = str28;
                                        c = 3;
                                        break;
                                    }
                                    str10 = str28;
                                    c = 65535;
                                    break;
                                case -1730367663:
                                    str8 = str26;
                                    str24 = str30;
                                    str23 = str29;
                                    if (str31.equals(str8)) {
                                        str9 = str27;
                                        str10 = str28;
                                        c = 4;
                                        break;
                                    }
                                    str9 = str27;
                                    str10 = str28;
                                    c = 65535;
                                    break;
                                case -1482641358:
                                    if (str31.equals(str4)) {
                                        str8 = str26;
                                        str24 = str30;
                                        str23 = str29;
                                        str9 = str27;
                                        str10 = str28;
                                        c = 5;
                                        break;
                                    }
                                    str8 = str26;
                                    str24 = str30;
                                    str23 = str29;
                                    str9 = str27;
                                    str10 = str28;
                                    c = 65535;
                                    break;
                                case -1482641357:
                                    if (str31.equals("A_MPEG/L3")) {
                                        c2 = 6;
                                        c = c2;
                                        str8 = str26;
                                        str24 = str30;
                                        str23 = str29;
                                        str9 = str27;
                                        str10 = str28;
                                        break;
                                    }
                                    str8 = str26;
                                    str24 = str30;
                                    str23 = str29;
                                    str9 = str27;
                                    str10 = str28;
                                    c = 65535;
                                    break;
                                case -1373388978:
                                    if (str31.equals("V_MS/VFW/FOURCC")) {
                                        c2 = 7;
                                        c = c2;
                                        str8 = str26;
                                        str24 = str30;
                                        str23 = str29;
                                        str9 = str27;
                                        str10 = str28;
                                        break;
                                    }
                                    str8 = str26;
                                    str24 = str30;
                                    str23 = str29;
                                    str9 = str27;
                                    str10 = str28;
                                    c = 65535;
                                    break;
                                case -933872740:
                                    if (str31.equals("S_DVBSUB")) {
                                        str8 = str26;
                                        str24 = str30;
                                        str23 = str29;
                                        str9 = str27;
                                        str10 = str28;
                                        c = '\b';
                                        break;
                                    }
                                    str8 = str26;
                                    str24 = str30;
                                    str23 = str29;
                                    str9 = str27;
                                    str10 = str28;
                                    c = 65535;
                                    break;
                                case -538363189:
                                    if (str31.equals("V_MPEG4/ISO/ASP")) {
                                        c2 = '\t';
                                        c = c2;
                                        str8 = str26;
                                        str24 = str30;
                                        str23 = str29;
                                        str9 = str27;
                                        str10 = str28;
                                        break;
                                    }
                                    str8 = str26;
                                    str24 = str30;
                                    str23 = str29;
                                    str9 = str27;
                                    str10 = str28;
                                    c = 65535;
                                    break;
                                case -538363109:
                                    if (str31.equals("V_MPEG4/ISO/AVC")) {
                                        c2 = '\n';
                                        c = c2;
                                        str8 = str26;
                                        str24 = str30;
                                        str23 = str29;
                                        str9 = str27;
                                        str10 = str28;
                                        break;
                                    }
                                    str8 = str26;
                                    str24 = str30;
                                    str23 = str29;
                                    str9 = str27;
                                    str10 = str28;
                                    c = 65535;
                                    break;
                                case -425012669:
                                    if (str31.equals("S_VOBSUB")) {
                                        c2 = 11;
                                        c = c2;
                                        str8 = str26;
                                        str24 = str30;
                                        str23 = str29;
                                        str9 = str27;
                                        str10 = str28;
                                        break;
                                    }
                                    str8 = str26;
                                    str24 = str30;
                                    str23 = str29;
                                    str9 = str27;
                                    str10 = str28;
                                    c = 65535;
                                    break;
                                case -356037306:
                                    if (str31.equals("A_DTS/LOSSLESS")) {
                                        c2 = '\f';
                                        c = c2;
                                        str8 = str26;
                                        str24 = str30;
                                        str23 = str29;
                                        str9 = str27;
                                        str10 = str28;
                                        break;
                                    }
                                    str8 = str26;
                                    str24 = str30;
                                    str23 = str29;
                                    str9 = str27;
                                    str10 = str28;
                                    c = 65535;
                                    break;
                                case 62923557:
                                    if (str31.equals("A_AAC")) {
                                        c2 = '\r';
                                        c = c2;
                                        str8 = str26;
                                        str24 = str30;
                                        str23 = str29;
                                        str9 = str27;
                                        str10 = str28;
                                        break;
                                    }
                                    str8 = str26;
                                    str24 = str30;
                                    str23 = str29;
                                    str9 = str27;
                                    str10 = str28;
                                    c = 65535;
                                    break;
                                case 62923603:
                                    if (str31.equals("A_AC3")) {
                                        c2 = 14;
                                        c = c2;
                                        str8 = str26;
                                        str24 = str30;
                                        str23 = str29;
                                        str9 = str27;
                                        str10 = str28;
                                        break;
                                    }
                                    str8 = str26;
                                    str24 = str30;
                                    str23 = str29;
                                    str9 = str27;
                                    str10 = str28;
                                    c = 65535;
                                    break;
                                case 62927045:
                                    if (str31.equals("A_DTS")) {
                                        str8 = str26;
                                        str24 = str30;
                                        str23 = str29;
                                        str9 = str27;
                                        str10 = str28;
                                        c = 15;
                                        break;
                                    }
                                    str8 = str26;
                                    str24 = str30;
                                    str23 = str29;
                                    str9 = str27;
                                    str10 = str28;
                                    c = 65535;
                                    break;
                                case 82318131:
                                    if (str31.equals("V_AV1")) {
                                        str8 = str26;
                                        str24 = str30;
                                        str23 = str29;
                                        str9 = str27;
                                        str10 = str28;
                                        c = 16;
                                        break;
                                    }
                                    str8 = str26;
                                    str24 = str30;
                                    str23 = str29;
                                    str9 = str27;
                                    str10 = str28;
                                    c = 65535;
                                    break;
                                case 82338133:
                                    if (str31.equals("V_VP8")) {
                                        c2 = 17;
                                        c = c2;
                                        str8 = str26;
                                        str24 = str30;
                                        str23 = str29;
                                        str9 = str27;
                                        str10 = str28;
                                        break;
                                    }
                                    str8 = str26;
                                    str24 = str30;
                                    str23 = str29;
                                    str9 = str27;
                                    str10 = str28;
                                    c = 65535;
                                    break;
                                case 82338134:
                                    if (str31.equals("V_VP9")) {
                                        c2 = 18;
                                        c = c2;
                                        str8 = str26;
                                        str24 = str30;
                                        str23 = str29;
                                        str9 = str27;
                                        str10 = str28;
                                        break;
                                    }
                                    str8 = str26;
                                    str24 = str30;
                                    str23 = str29;
                                    str9 = str27;
                                    str10 = str28;
                                    c = 65535;
                                    break;
                                case 99146302:
                                    if (str31.equals("S_HDMV/PGS")) {
                                        c2 = 19;
                                        c = c2;
                                        str8 = str26;
                                        str24 = str30;
                                        str23 = str29;
                                        str9 = str27;
                                        str10 = str28;
                                        break;
                                    }
                                    str8 = str26;
                                    str24 = str30;
                                    str23 = str29;
                                    str9 = str27;
                                    str10 = str28;
                                    c = 65535;
                                    break;
                                case 444813526:
                                    if (str31.equals("V_THEORA")) {
                                        str8 = str26;
                                        str24 = str30;
                                        str23 = str29;
                                        str9 = str27;
                                        str10 = str28;
                                        c = 20;
                                        break;
                                    }
                                    str8 = str26;
                                    str24 = str30;
                                    str23 = str29;
                                    str9 = str27;
                                    str10 = str28;
                                    c = 65535;
                                    break;
                                case 542569478:
                                    if (str31.equals("A_DTS/EXPRESS")) {
                                        c2 = 21;
                                        c = c2;
                                        str8 = str26;
                                        str24 = str30;
                                        str23 = str29;
                                        str9 = str27;
                                        str10 = str28;
                                        break;
                                    }
                                    str8 = str26;
                                    str24 = str30;
                                    str23 = str29;
                                    str9 = str27;
                                    str10 = str28;
                                    c = 65535;
                                    break;
                                case 635596514:
                                    if (str31.equals("A_PCM/FLOAT/IEEE")) {
                                        c2 = 22;
                                        c = c2;
                                        str8 = str26;
                                        str24 = str30;
                                        str23 = str29;
                                        str9 = str27;
                                        str10 = str28;
                                        break;
                                    }
                                    str8 = str26;
                                    str24 = str30;
                                    str23 = str29;
                                    str9 = str27;
                                    str10 = str28;
                                    c = 65535;
                                    break;
                                case 725948237:
                                    if (str31.equals("A_PCM/INT/BIG")) {
                                        c2 = 23;
                                        c = c2;
                                        str8 = str26;
                                        str24 = str30;
                                        str23 = str29;
                                        str9 = str27;
                                        str10 = str28;
                                        break;
                                    }
                                    str8 = str26;
                                    str24 = str30;
                                    str23 = str29;
                                    str9 = str27;
                                    str10 = str28;
                                    c = 65535;
                                    break;
                                case 725957860:
                                    if (str31.equals("A_PCM/INT/LIT")) {
                                        str8 = str26;
                                        str24 = str30;
                                        str23 = str29;
                                        str9 = str27;
                                        str10 = str28;
                                        c = 24;
                                        break;
                                    }
                                    str8 = str26;
                                    str24 = str30;
                                    str23 = str29;
                                    str9 = str27;
                                    str10 = str28;
                                    c = 65535;
                                    break;
                                case 738597099:
                                    if (str31.equals("S_TEXT/ASS")) {
                                        str8 = str26;
                                        str24 = str30;
                                        str23 = str29;
                                        str9 = str27;
                                        str10 = str28;
                                        c = 25;
                                        break;
                                    }
                                    str8 = str26;
                                    str24 = str30;
                                    str23 = str29;
                                    str9 = str27;
                                    str10 = str28;
                                    c = 65535;
                                    break;
                                case 855502857:
                                    if (str31.equals("V_MPEGH/ISO/HEVC")) {
                                        c2 = 26;
                                        c = c2;
                                        str8 = str26;
                                        str24 = str30;
                                        str23 = str29;
                                        str9 = str27;
                                        str10 = str28;
                                        break;
                                    }
                                    str8 = str26;
                                    str24 = str30;
                                    str23 = str29;
                                    str9 = str27;
                                    str10 = str28;
                                    c = 65535;
                                    break;
                                case 1045209816:
                                    if (str31.equals("S_TEXT/WEBVTT")) {
                                        c2 = 27;
                                        c = c2;
                                        str8 = str26;
                                        str24 = str30;
                                        str23 = str29;
                                        str9 = str27;
                                        str10 = str28;
                                        break;
                                    }
                                    str8 = str26;
                                    str24 = str30;
                                    str23 = str29;
                                    str9 = str27;
                                    str10 = str28;
                                    c = 65535;
                                    break;
                                case 1422270023:
                                    if (str31.equals("S_TEXT/UTF8")) {
                                        c2 = 28;
                                        c = c2;
                                        str8 = str26;
                                        str24 = str30;
                                        str23 = str29;
                                        str9 = str27;
                                        str10 = str28;
                                        break;
                                    }
                                    str8 = str26;
                                    str24 = str30;
                                    str23 = str29;
                                    str9 = str27;
                                    str10 = str28;
                                    c = 65535;
                                    break;
                                case 1809237540:
                                    if (str31.equals("V_MPEG2")) {
                                        c2 = 29;
                                        c = c2;
                                        str8 = str26;
                                        str24 = str30;
                                        str23 = str29;
                                        str9 = str27;
                                        str10 = str28;
                                        break;
                                    }
                                    str8 = str26;
                                    str24 = str30;
                                    str23 = str29;
                                    str9 = str27;
                                    str10 = str28;
                                    c = 65535;
                                    break;
                                case 1950749482:
                                    if (str31.equals("A_EAC3")) {
                                        c2 = 30;
                                        c = c2;
                                        str8 = str26;
                                        str24 = str30;
                                        str23 = str29;
                                        str9 = str27;
                                        str10 = str28;
                                        break;
                                    }
                                    str8 = str26;
                                    str24 = str30;
                                    str23 = str29;
                                    str9 = str27;
                                    str10 = str28;
                                    c = 65535;
                                    break;
                                case 1950789798:
                                    if (str31.equals("A_FLAC")) {
                                        c2 = 31;
                                        c = c2;
                                        str8 = str26;
                                        str24 = str30;
                                        str23 = str29;
                                        str9 = str27;
                                        str10 = str28;
                                        break;
                                    }
                                    str8 = str26;
                                    str24 = str30;
                                    str23 = str29;
                                    str9 = str27;
                                    str10 = str28;
                                    c = 65535;
                                    break;
                                case 1951062397:
                                    if (str31.equals(str25)) {
                                        str8 = str26;
                                        str24 = str30;
                                        str23 = str29;
                                        str9 = str27;
                                        str10 = str28;
                                        c = ' ';
                                        break;
                                    }
                                    str8 = str26;
                                    str24 = str30;
                                    str23 = str29;
                                    str9 = str27;
                                    str10 = str28;
                                    c = 65535;
                                    break;
                                default:
                                    str8 = str26;
                                    str24 = str30;
                                    str23 = str29;
                                    str9 = str27;
                                    str10 = str28;
                                    c = 65535;
                                    break;
                            }
                            switch (c) {
                                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case OffsetKt.Right /* 5 */:
                                case OffsetKt.End /* 6 */:
                                case 7:
                                case '\b':
                                case OffsetKt.Start /* 9 */:
                                case OffsetKt.Left /* 10 */:
                                case 11:
                                case '\f':
                                case '\r':
                                case 14:
                                case OffsetKt.Horizontal /* 15 */:
                                case 16:
                                case 17:
                                case 18:
                                case 19:
                                case 20:
                                case 21:
                                case 22:
                                case 23:
                                case 24:
                                case 25:
                                case 26:
                                case 27:
                                case 28:
                                case 29:
                                case 30:
                                case 31:
                                case ' ':
                                    ExtractorOutput extractorOutput2 = matroskaExtractor2.extractorOutput;
                                    int i22 = r0.number;
                                    String str32 = "video/x-unknown";
                                    switch (str31.hashCode()) {
                                        case -2095576542:
                                            str7 = str25;
                                            if (str31.equals(str24)) {
                                                c3 = 0;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case -2095575984:
                                            str7 = str25;
                                            if (str31.equals(str23)) {
                                                c3 = 1;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case -1985379776:
                                            str7 = str25;
                                            if (str31.equals(str10)) {
                                                c3 = 2;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case -1784763192:
                                            str7 = str25;
                                            if (str31.equals(str9)) {
                                                c3 = 3;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case -1730367663:
                                            str7 = str25;
                                            if (str31.equals(str8)) {
                                                c3 = 4;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case -1482641358:
                                            str7 = str25;
                                            if (str31.equals(str4)) {
                                                c3 = 5;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case -1482641357:
                                            str7 = str25;
                                            if (str31.equals("A_MPEG/L3")) {
                                                c3 = 6;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case -1373388978:
                                            str7 = str25;
                                            if (str31.equals("V_MS/VFW/FOURCC")) {
                                                c3 = 7;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case -933872740:
                                            str7 = str25;
                                            if (str31.equals("S_DVBSUB")) {
                                                c3 = '\b';
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case -538363189:
                                            str7 = str25;
                                            if (str31.equals("V_MPEG4/ISO/ASP")) {
                                                c3 = '\t';
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case -538363109:
                                            str7 = str25;
                                            if (str31.equals("V_MPEG4/ISO/AVC")) {
                                                c3 = '\n';
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case -425012669:
                                            str7 = str25;
                                            if (str31.equals("S_VOBSUB")) {
                                                c3 = 11;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case -356037306:
                                            str7 = str25;
                                            if (str31.equals("A_DTS/LOSSLESS")) {
                                                c3 = '\f';
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 62923557:
                                            str7 = str25;
                                            if (str31.equals("A_AAC")) {
                                                c3 = '\r';
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 62923603:
                                            str7 = str25;
                                            if (str31.equals("A_AC3")) {
                                                c3 = 14;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 62927045:
                                            str7 = str25;
                                            if (str31.equals("A_DTS")) {
                                                c3 = 15;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 82318131:
                                            str7 = str25;
                                            if (str31.equals("V_AV1")) {
                                                c3 = 16;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 82338133:
                                            str7 = str25;
                                            if (str31.equals("V_VP8")) {
                                                c3 = 17;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 82338134:
                                            str7 = str25;
                                            if (str31.equals("V_VP9")) {
                                                c3 = 18;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 99146302:
                                            str7 = str25;
                                            if (str31.equals("S_HDMV/PGS")) {
                                                c3 = 19;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 444813526:
                                            str7 = str25;
                                            if (str31.equals("V_THEORA")) {
                                                c3 = 20;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 542569478:
                                            str7 = str25;
                                            if (str31.equals("A_DTS/EXPRESS")) {
                                                c3 = 21;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 635596514:
                                            str7 = str25;
                                            if (str31.equals("A_PCM/FLOAT/IEEE")) {
                                                c3 = 22;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 725948237:
                                            str7 = str25;
                                            if (str31.equals("A_PCM/INT/BIG")) {
                                                c3 = 23;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 725957860:
                                            str7 = str25;
                                            if (str31.equals("A_PCM/INT/LIT")) {
                                                c3 = 24;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 738597099:
                                            str7 = str25;
                                            if (str31.equals("S_TEXT/ASS")) {
                                                c3 = 25;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 855502857:
                                            str7 = str25;
                                            if (str31.equals("V_MPEGH/ISO/HEVC")) {
                                                c3 = 26;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 1045209816:
                                            str7 = str25;
                                            if (str31.equals("S_TEXT/WEBVTT")) {
                                                c3 = 27;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 1422270023:
                                            str7 = str25;
                                            if (str31.equals("S_TEXT/UTF8")) {
                                                c3 = 28;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 1809237540:
                                            str7 = str25;
                                            if (str31.equals("V_MPEG2")) {
                                                c3 = 29;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 1950749482:
                                            str7 = str25;
                                            if (str31.equals("A_EAC3")) {
                                                c3 = 30;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 1950789798:
                                            str7 = str25;
                                            if (str31.equals("A_FLAC")) {
                                                c3 = 31;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 1951062397:
                                            if (str31.equals(str25)) {
                                                str7 = str25;
                                                c3 = ' ';
                                                break;
                                            }
                                        default:
                                            str7 = str25;
                                            c3 = 65535;
                                            break;
                                    }
                                    switch (c3) {
                                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                        case 1:
                                        case OffsetKt.Start /* 9 */:
                                            str = str8;
                                            str11 = "text/x-ssa";
                                            byte[] bArr2 = r0.codecPrivate;
                                            str32 = "video/mp4v-es";
                                            singletonList = bArr2 == null ? null : Collections.singletonList(bArr2);
                                            i2 = -1;
                                            str12 = null;
                                            i3 = -1;
                                            if (r0.dolbyVisionConfigBytes != null && (parse = Joiner.parse(new ParsableByteArray(r0.dolbyVisionConfigBytes))) != null) {
                                                str12 = parse.separator;
                                                str32 = "video/dolby-vision";
                                            }
                                            int i23 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            str2 = str9;
                                            str3 = str10;
                                            equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                            Map map = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (equals) {
                                                builder.channelCount = r0.channelCount;
                                                builder.sampleRate = r0.sampleRate;
                                                builder.pcmEncoding = i2;
                                                i5 = 1;
                                            } else if (MimeTypes.isVideo(str32)) {
                                                if (r0.displayUnit == 0) {
                                                    int i24 = r0.displayWidth;
                                                    i6 = -1;
                                                    if (i24 == -1) {
                                                        i24 = r0.width;
                                                    }
                                                    r0.displayWidth = i24;
                                                    int i25 = r0.displayHeight;
                                                    if (i25 == -1) {
                                                        i25 = r0.height;
                                                    }
                                                    r0.displayHeight = i25;
                                                } else {
                                                    i6 = -1;
                                                }
                                                float f = (r0.displayWidth == i6 || (i7 = r0.displayHeight) == i6) ? -1.0f : (r0.height * r1) / (r0.width * i7);
                                                if (r0.hasColorInfo) {
                                                    if (r0.primaryRChromaticityX == -1.0f || r0.primaryRChromaticityY == -1.0f || r0.primaryGChromaticityX == -1.0f || r0.primaryGChromaticityY == -1.0f || r0.primaryBChromaticityX == -1.0f || r0.primaryBChromaticityY == -1.0f || r0.whitePointChromaticityX == -1.0f || r0.whitePointChromaticityY == -1.0f || r0.maxMasteringLuminance == -1.0f || r0.minMasteringLuminance == -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        byte[] bArr3 = new byte[25];
                                                        ByteBuffer order = ByteBuffer.wrap(bArr3).order(ByteOrder.LITTLE_ENDIAN);
                                                        order.put((byte) 0);
                                                        order.putShort((short) ((r0.primaryRChromaticityX * 50000.0f) + 0.5f));
                                                        order.putShort((short) ((r0.primaryRChromaticityY * 50000.0f) + 0.5f));
                                                        order.putShort((short) ((r0.primaryGChromaticityX * 50000.0f) + 0.5f));
                                                        order.putShort((short) ((r0.primaryGChromaticityY * 50000.0f) + 0.5f));
                                                        order.putShort((short) ((r0.primaryBChromaticityX * 50000.0f) + 0.5f));
                                                        order.putShort((short) ((r0.primaryBChromaticityY * 50000.0f) + 0.5f));
                                                        order.putShort((short) ((r0.whitePointChromaticityX * 50000.0f) + 0.5f));
                                                        order.putShort((short) ((r0.whitePointChromaticityY * 50000.0f) + 0.5f));
                                                        order.putShort((short) (r0.maxMasteringLuminance + 0.5f));
                                                        order.putShort((short) (r0.minMasteringLuminance + 0.5f));
                                                        order.putShort((short) r0.maxContentLuminance);
                                                        order.putShort((short) r0.maxFrameAverageLuminance);
                                                        bArr = bArr3;
                                                    }
                                                    int i26 = r0.colorSpace;
                                                    int i27 = r0.colorRange;
                                                    int i28 = r0.colorTransfer;
                                                    int i29 = r0.bitsPerChannel;
                                                    colorInfo = new ColorInfo(i26, i27, i28, i29, i29, bArr);
                                                } else {
                                                    colorInfo = null;
                                                }
                                                String str33 = r0.name;
                                                int intValue = (str33 == null || !map.containsKey(str33)) ? -1 : ((Integer) map.get(r0.name)).intValue();
                                                if (r0.projectionType == 0 && Float.compare(r0.projectionPoseYaw, 0.0f) == 0 && Float.compare(r0.projectionPosePitch, 0.0f) == 0) {
                                                    if (Float.compare(r0.projectionPoseRoll, 0.0f) == 0) {
                                                        intValue = 0;
                                                    } else if (Float.compare(r0.projectionPoseRoll, 90.0f) == 0) {
                                                        intValue = 90;
                                                    } else if (Float.compare(r0.projectionPoseRoll, -180.0f) == 0 || Float.compare(r0.projectionPoseRoll, 180.0f) == 0) {
                                                        intValue = 180;
                                                    } else if (Float.compare(r0.projectionPoseRoll, -90.0f) == 0) {
                                                        intValue = 270;
                                                    }
                                                }
                                                builder.width = r0.width;
                                                builder.height = r0.height;
                                                builder.pixelWidthHeightRatio = f;
                                                builder.rotationDegrees = intValue;
                                                builder.projectionData = r0.projectionData;
                                                builder.stereoMode = r0.stereoMode;
                                                builder.colorInfo = colorInfo;
                                                i5 = 2;
                                            } else {
                                                if (!"application/x-subrip".equals(str32) && !str11.equals(str32) && !"text/vtt".equals(str32) && !"application/vobsub".equals(str32) && !"application/pgs".equals(str32) && !"application/dvbsubs".equals(str32)) {
                                                    throw ParserException.createForMalformedContainer(null, "Unexpected MIME type.");
                                                }
                                                i5 = 3;
                                            }
                                            str15 = r0.name;
                                            if (str15 != null && !map.containsKey(str15)) {
                                                builder.label = r0.name;
                                            }
                                            builder.id = Integer.toString(i22);
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                            builder.maxInputSize = i3;
                                            builder.language = r0.language;
                                            builder.selectionFlags = i23;
                                            builder.initializationData = singletonList;
                                            builder.codecs = str12;
                                            builder.drmInitData = r0.drmInitData;
                                            Format format = new Format(builder);
                                            TrackOutput track5 = extractorOutput2.track(r0.number, i5);
                                            r0.output = track5;
                                            track5.format(format);
                                            sparseArray.put(r0.number, r0);
                                            matroskaExtractor2 = matroskaExtractor2;
                                            track = null;
                                            break;
                                        case 2:
                                            str = str8;
                                            str11 = "text/x-ssa";
                                            ParsableByteArray parsableByteArray2 = new ParsableByteArray(r0.getCodecPrivate(r0.codecId));
                                            try {
                                                int readLittleEndianUnsignedShort = parsableByteArray2.readLittleEndianUnsignedShort();
                                                if (readLittleEndianUnsignedShort != 1) {
                                                    if (readLittleEndianUnsignedShort == 65534) {
                                                        parsableByteArray2.setPosition(24);
                                                        long readLong = parsableByteArray2.readLong();
                                                        UUID uuid = WAVE_SUBFORMAT_PCM;
                                                        if (readLong == uuid.getMostSignificantBits()) {
                                                            break;
                                                        }
                                                    }
                                                    Log.w("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                                                    str32 = "audio/x-unknown";
                                                    i2 = -1;
                                                    singletonList = null;
                                                    str12 = null;
                                                    i3 = -1;
                                                    if (r0.dolbyVisionConfigBytes != null) {
                                                        str12 = parse.separator;
                                                        str32 = "video/dolby-vision";
                                                        break;
                                                    }
                                                    int i232 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                                    builder = new Format.Builder();
                                                    str2 = str9;
                                                    str3 = str10;
                                                    equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                                    Map map2 = TRACK_NAME_TO_ROTATION_DEGREES;
                                                    if (equals) {
                                                    }
                                                    str15 = r0.name;
                                                    if (str15 != null) {
                                                        builder.label = r0.name;
                                                        break;
                                                    }
                                                    builder.id = Integer.toString(i22);
                                                    builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                                    builder.maxInputSize = i3;
                                                    builder.language = r0.language;
                                                    builder.selectionFlags = i232;
                                                    builder.initializationData = singletonList;
                                                    builder.codecs = str12;
                                                    builder.drmInitData = r0.drmInitData;
                                                    Format format2 = new Format(builder);
                                                    TrackOutput track52 = extractorOutput2.track(r0.number, i5);
                                                    r0.output = track52;
                                                    track52.format(format2);
                                                    sparseArray.put(r0.number, r0);
                                                    matroskaExtractor2 = matroskaExtractor2;
                                                    track = null;
                                                    break;
                                                }
                                                i2 = Util.getPcmEncoding(r0.audioBitDepth);
                                                if (i2 == 0) {
                                                    Log.w("MatroskaExtractor", "Unsupported PCM bit depth: " + r0.audioBitDepth + ". Setting mimeType to audio/x-unknown");
                                                    str32 = "audio/x-unknown";
                                                    i2 = -1;
                                                    singletonList = null;
                                                    str12 = null;
                                                    i3 = -1;
                                                    if (r0.dolbyVisionConfigBytes != null) {
                                                    }
                                                    int i2322 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                                    builder = new Format.Builder();
                                                    str2 = str9;
                                                    str3 = str10;
                                                    equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                                    Map map22 = TRACK_NAME_TO_ROTATION_DEGREES;
                                                    if (equals) {
                                                    }
                                                    str15 = r0.name;
                                                    if (str15 != null) {
                                                    }
                                                    builder.id = Integer.toString(i22);
                                                    builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                                    builder.maxInputSize = i3;
                                                    builder.language = r0.language;
                                                    builder.selectionFlags = i2322;
                                                    builder.initializationData = singletonList;
                                                    builder.codecs = str12;
                                                    builder.drmInitData = r0.drmInitData;
                                                    Format format22 = new Format(builder);
                                                    TrackOutput track522 = extractorOutput2.track(r0.number, i5);
                                                    r0.output = track522;
                                                    track522.format(format22);
                                                    sparseArray.put(r0.number, r0);
                                                    matroskaExtractor2 = matroskaExtractor2;
                                                    track = null;
                                                } else {
                                                    str32 = "audio/raw";
                                                    singletonList = null;
                                                    str12 = null;
                                                    i3 = -1;
                                                    if (r0.dolbyVisionConfigBytes != null) {
                                                    }
                                                    int i23222 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                                    builder = new Format.Builder();
                                                    str2 = str9;
                                                    str3 = str10;
                                                    equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                                    Map map222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                                    if (equals) {
                                                    }
                                                    str15 = r0.name;
                                                    if (str15 != null) {
                                                    }
                                                    builder.id = Integer.toString(i22);
                                                    builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                                    builder.maxInputSize = i3;
                                                    builder.language = r0.language;
                                                    builder.selectionFlags = i23222;
                                                    builder.initializationData = singletonList;
                                                    builder.codecs = str12;
                                                    builder.drmInitData = r0.drmInitData;
                                                    Format format222 = new Format(builder);
                                                    TrackOutput track5222 = extractorOutput2.track(r0.number, i5);
                                                    r0.output = track5222;
                                                    track5222.format(format222);
                                                    sparseArray.put(r0.number, r0);
                                                    matroskaExtractor2 = matroskaExtractor2;
                                                    track = null;
                                                }
                                            } catch (ArrayIndexOutOfBoundsException unused) {
                                                throw ParserException.createForMalformedContainer(null, "Error parsing MS/ACM codec private");
                                            }
                                            break;
                                        case 3:
                                            str = str8;
                                            str11 = "text/x-ssa";
                                            r0.trueHdSampleRechunker = new TrueHdSampleRechunker();
                                            str32 = "audio/true-hd";
                                            i2 = -1;
                                            singletonList = null;
                                            str12 = null;
                                            i3 = -1;
                                            if (r0.dolbyVisionConfigBytes != null) {
                                            }
                                            int i232222 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            str2 = str9;
                                            str3 = str10;
                                            equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                            Map map2222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (equals) {
                                            }
                                            str15 = r0.name;
                                            if (str15 != null) {
                                            }
                                            builder.id = Integer.toString(i22);
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                            builder.maxInputSize = i3;
                                            builder.language = r0.language;
                                            builder.selectionFlags = i232222;
                                            builder.initializationData = singletonList;
                                            builder.codecs = str12;
                                            builder.drmInitData = r0.drmInitData;
                                            Format format2222 = new Format(builder);
                                            TrackOutput track52222 = extractorOutput2.track(r0.number, i5);
                                            r0.output = track52222;
                                            track52222.format(format2222);
                                            sparseArray.put(r0.number, r0);
                                            matroskaExtractor2 = matroskaExtractor2;
                                            track = null;
                                            break;
                                        case 4:
                                            str11 = "text/x-ssa";
                                            byte[] codecPrivate = r0.getCodecPrivate(str31);
                                            try {
                                                try {
                                                    if (codecPrivate[0] != 2) {
                                                        throw ParserException.createForMalformedContainer(null, "Error parsing vorbis codec private");
                                                    }
                                                    int i30 = 0;
                                                    int i31 = 1;
                                                    while (true) {
                                                        int i32 = codecPrivate[i31] & 255;
                                                        if (i32 != 255) {
                                                            int i33 = i31 + 1;
                                                            int i34 = i30 + i32;
                                                            int i35 = 0;
                                                            while (true) {
                                                                str = str8;
                                                                int i36 = codecPrivate[i33] & 255;
                                                                if (i36 != 255) {
                                                                    int i37 = i33 + 1;
                                                                    int i38 = i35 + i36;
                                                                    if (codecPrivate[i37] != 1) {
                                                                        throw ParserException.createForMalformedContainer(null, "Error parsing vorbis codec private");
                                                                    }
                                                                    byte[] bArr4 = new byte[i34];
                                                                    System.arraycopy(codecPrivate, i37, bArr4, 0, i34);
                                                                    int i39 = i37 + i34;
                                                                    if (codecPrivate[i39] != 3) {
                                                                        throw ParserException.createForMalformedContainer(null, "Error parsing vorbis codec private");
                                                                    }
                                                                    int i40 = i39 + i38;
                                                                    if (codecPrivate[i40] != 5) {
                                                                        throw ParserException.createForMalformedContainer(null, "Error parsing vorbis codec private");
                                                                    }
                                                                    byte[] bArr5 = new byte[codecPrivate.length - i40];
                                                                    System.arraycopy(codecPrivate, i40, bArr5, 0, codecPrivate.length - i40);
                                                                    ArrayList arrayList = new ArrayList(2);
                                                                    arrayList.add(bArr4);
                                                                    arrayList.add(bArr5);
                                                                    str32 = "audio/vorbis";
                                                                    singletonList = arrayList;
                                                                    i3 = 8192;
                                                                    i2 = -1;
                                                                    str12 = null;
                                                                    if (r0.dolbyVisionConfigBytes != null) {
                                                                    }
                                                                    int i2322222 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                                                    builder = new Format.Builder();
                                                                    str2 = str9;
                                                                    str3 = str10;
                                                                    equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                                                    Map map22222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                                                    if (equals) {
                                                                    }
                                                                    str15 = r0.name;
                                                                    if (str15 != null) {
                                                                    }
                                                                    builder.id = Integer.toString(i22);
                                                                    builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                                                    builder.maxInputSize = i3;
                                                                    builder.language = r0.language;
                                                                    builder.selectionFlags = i2322222;
                                                                    builder.initializationData = singletonList;
                                                                    builder.codecs = str12;
                                                                    builder.drmInitData = r0.drmInitData;
                                                                    Format format22222 = new Format(builder);
                                                                    TrackOutput track522222 = extractorOutput2.track(r0.number, i5);
                                                                    r0.output = track522222;
                                                                    track522222.format(format22222);
                                                                    sparseArray.put(r0.number, r0);
                                                                    matroskaExtractor2 = matroskaExtractor2;
                                                                    track = null;
                                                                    break;
                                                                } else {
                                                                    i35 += 255;
                                                                    i33++;
                                                                    str8 = str;
                                                                }
                                                            }
                                                        } else {
                                                            i30 += 255;
                                                            i31++;
                                                        }
                                                    }
                                                } catch (ArrayIndexOutOfBoundsException unused2) {
                                                    throw ParserException.createForMalformedContainer(r0, "Error parsing vorbis codec private");
                                                }
                                            } catch (ArrayIndexOutOfBoundsException unused3) {
                                                r0 = 0;
                                            }
                                            break;
                                        case OffsetKt.Right /* 5 */:
                                            str11 = "text/x-ssa";
                                            str32 = "audio/mpeg-L2";
                                            str = str8;
                                            i2 = -1;
                                            singletonList = null;
                                            str12 = null;
                                            i3 = 4096;
                                            if (r0.dolbyVisionConfigBytes != null) {
                                            }
                                            int i23222222 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            str2 = str9;
                                            str3 = str10;
                                            equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                            Map map222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (equals) {
                                            }
                                            str15 = r0.name;
                                            if (str15 != null) {
                                            }
                                            builder.id = Integer.toString(i22);
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                            builder.maxInputSize = i3;
                                            builder.language = r0.language;
                                            builder.selectionFlags = i23222222;
                                            builder.initializationData = singletonList;
                                            builder.codecs = str12;
                                            builder.drmInitData = r0.drmInitData;
                                            Format format222222 = new Format(builder);
                                            TrackOutput track5222222 = extractorOutput2.track(r0.number, i5);
                                            r0.output = track5222222;
                                            track5222222.format(format222222);
                                            sparseArray.put(r0.number, r0);
                                            matroskaExtractor2 = matroskaExtractor2;
                                            track = null;
                                            break;
                                        case OffsetKt.End /* 6 */:
                                            str11 = "text/x-ssa";
                                            str32 = "audio/mpeg";
                                            str = str8;
                                            i2 = -1;
                                            singletonList = null;
                                            str12 = null;
                                            i3 = 4096;
                                            if (r0.dolbyVisionConfigBytes != null) {
                                            }
                                            int i232222222 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            str2 = str9;
                                            str3 = str10;
                                            equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                            Map map2222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (equals) {
                                            }
                                            str15 = r0.name;
                                            if (str15 != null) {
                                            }
                                            builder.id = Integer.toString(i22);
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                            builder.maxInputSize = i3;
                                            builder.language = r0.language;
                                            builder.selectionFlags = i232222222;
                                            builder.initializationData = singletonList;
                                            builder.codecs = str12;
                                            builder.drmInitData = r0.drmInitData;
                                            Format format2222222 = new Format(builder);
                                            TrackOutput track52222222 = extractorOutput2.track(r0.number, i5);
                                            r0.output = track52222222;
                                            track52222222.format(format2222222);
                                            sparseArray.put(r0.number, r0);
                                            matroskaExtractor2 = matroskaExtractor2;
                                            track = null;
                                            break;
                                        case 7:
                                            str11 = "text/x-ssa";
                                            ParsableByteArray parsableByteArray3 = new ParsableByteArray(r0.getCodecPrivate(r0.codecId));
                                            try {
                                                parsableByteArray3.skipBytes(16);
                                                long readLittleEndianUnsignedInt = parsableByteArray3.readLittleEndianUnsignedInt();
                                                if (readLittleEndianUnsignedInt == 1482049860) {
                                                    try {
                                                        pair = new Pair("video/divx", null);
                                                    } catch (ArrayIndexOutOfBoundsException unused4) {
                                                        runtimeException = null;
                                                        throw ParserException.createForMalformedContainer(runtimeException, "Error parsing FourCC private data");
                                                    }
                                                } else if (readLittleEndianUnsignedInt != 859189832) {
                                                    if (readLittleEndianUnsignedInt == 826496599) {
                                                        int i41 = parsableByteArray3.position + 20;
                                                        byte[] bArr6 = parsableByteArray3.data;
                                                        while (i41 < bArr6.length - 4) {
                                                            if (bArr6[i41] == 0) {
                                                                i4 = 1;
                                                                if (bArr6[i41 + 1] != 0 || bArr6[i41 + 2] != 1) {
                                                                    i41 += i4;
                                                                } else if (bArr6[i41 + 3] == 15) {
                                                                    pair = new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArr6, i41, bArr6.length)));
                                                                    str13 = null;
                                                                }
                                                            }
                                                            i4 = 1;
                                                            i41 += i4;
                                                        }
                                                        try {
                                                            throw ParserException.createForMalformedContainer(null, "Failed to find FourCC VC1 initialization data");
                                                        } catch (ArrayIndexOutOfBoundsException unused5) {
                                                            runtimeException = null;
                                                            throw ParserException.createForMalformedContainer(runtimeException, "Error parsing FourCC private data");
                                                        }
                                                    }
                                                    Log.w("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                                                    str13 = null;
                                                    pair = new Pair("video/x-unknown", null);
                                                    str32 = (String) pair.first;
                                                    str = str8;
                                                    str12 = str13;
                                                    singletonList = (List) pair.second;
                                                    i2 = -1;
                                                    i3 = -1;
                                                    if (r0.dolbyVisionConfigBytes != null) {
                                                    }
                                                    int i2322222222 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                                    builder = new Format.Builder();
                                                    str2 = str9;
                                                    str3 = str10;
                                                    equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                                    Map map22222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                                    if (equals) {
                                                    }
                                                    str15 = r0.name;
                                                    if (str15 != null) {
                                                    }
                                                    builder.id = Integer.toString(i22);
                                                    builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                                    builder.maxInputSize = i3;
                                                    builder.language = r0.language;
                                                    builder.selectionFlags = i2322222222;
                                                    builder.initializationData = singletonList;
                                                    builder.codecs = str12;
                                                    builder.drmInitData = r0.drmInitData;
                                                    Format format22222222 = new Format(builder);
                                                    TrackOutput track522222222 = extractorOutput2.track(r0.number, i5);
                                                    r0.output = track522222222;
                                                    track522222222.format(format22222222);
                                                    sparseArray.put(r0.number, r0);
                                                    matroskaExtractor2 = matroskaExtractor2;
                                                    track = null;
                                                    break;
                                                } else {
                                                    pair = new Pair("video/3gpp", null);
                                                }
                                                str13 = null;
                                                str32 = (String) pair.first;
                                                str = str8;
                                                str12 = str13;
                                                singletonList = (List) pair.second;
                                                i2 = -1;
                                                i3 = -1;
                                                if (r0.dolbyVisionConfigBytes != null) {
                                                }
                                                int i23222222222 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                                builder = new Format.Builder();
                                                str2 = str9;
                                                str3 = str10;
                                                equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                                Map map222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                                if (equals) {
                                                }
                                                str15 = r0.name;
                                                if (str15 != null) {
                                                }
                                                builder.id = Integer.toString(i22);
                                                builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                                builder.maxInputSize = i3;
                                                builder.language = r0.language;
                                                builder.selectionFlags = i23222222222;
                                                builder.initializationData = singletonList;
                                                builder.codecs = str12;
                                                builder.drmInitData = r0.drmInitData;
                                                Format format222222222 = new Format(builder);
                                                TrackOutput track5222222222 = extractorOutput2.track(r0.number, i5);
                                                r0.output = track5222222222;
                                                track5222222222.format(format222222222);
                                                sparseArray.put(r0.number, r0);
                                                matroskaExtractor2 = matroskaExtractor2;
                                                track = null;
                                            } catch (ArrayIndexOutOfBoundsException unused6) {
                                                runtimeException = null;
                                            }
                                            break;
                                        case '\b':
                                            str11 = "text/x-ssa";
                                            byte[] bArr7 = new byte[4];
                                            System.arraycopy(r0.getCodecPrivate(str31), 0, bArr7, 0, 4);
                                            singletonList = ImmutableList.of((Object) bArr7);
                                            str = str8;
                                            str32 = "application/dvbsubs";
                                            i2 = -1;
                                            str12 = null;
                                            i3 = -1;
                                            if (r0.dolbyVisionConfigBytes != null) {
                                            }
                                            int i232222222222 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            str2 = str9;
                                            str3 = str10;
                                            equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                            Map map2222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (equals) {
                                            }
                                            str15 = r0.name;
                                            if (str15 != null) {
                                            }
                                            builder.id = Integer.toString(i22);
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                            builder.maxInputSize = i3;
                                            builder.language = r0.language;
                                            builder.selectionFlags = i232222222222;
                                            builder.initializationData = singletonList;
                                            builder.codecs = str12;
                                            builder.drmInitData = r0.drmInitData;
                                            Format format2222222222 = new Format(builder);
                                            TrackOutput track52222222222 = extractorOutput2.track(r0.number, i5);
                                            r0.output = track52222222222;
                                            track52222222222.format(format2222222222);
                                            sparseArray.put(r0.number, r0);
                                            matroskaExtractor2 = matroskaExtractor2;
                                            track = null;
                                            break;
                                        case OffsetKt.Left /* 10 */:
                                            str11 = "text/x-ssa";
                                            AvcConfig parse2 = AvcConfig.parse(new ParsableByteArray(r0.getCodecPrivate(r0.codecId)));
                                            r0.nalUnitLengthFieldLength = parse2.nalUnitLengthFieldLength;
                                            singletonList = parse2.initializationData;
                                            str32 = "video/avc";
                                            str14 = parse2.codecs;
                                            str12 = str14;
                                            str = str8;
                                            i2 = -1;
                                            i3 = -1;
                                            if (r0.dolbyVisionConfigBytes != null) {
                                            }
                                            int i2322222222222 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            str2 = str9;
                                            str3 = str10;
                                            equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                            Map map22222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (equals) {
                                            }
                                            str15 = r0.name;
                                            if (str15 != null) {
                                            }
                                            builder.id = Integer.toString(i22);
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                            builder.maxInputSize = i3;
                                            builder.language = r0.language;
                                            builder.selectionFlags = i2322222222222;
                                            builder.initializationData = singletonList;
                                            builder.codecs = str12;
                                            builder.drmInitData = r0.drmInitData;
                                            Format format22222222222 = new Format(builder);
                                            TrackOutput track522222222222 = extractorOutput2.track(r0.number, i5);
                                            r0.output = track522222222222;
                                            track522222222222.format(format22222222222);
                                            sparseArray.put(r0.number, r0);
                                            matroskaExtractor2 = matroskaExtractor2;
                                            track = null;
                                            break;
                                        case 11:
                                            str11 = "text/x-ssa";
                                            singletonList = ImmutableList.of((Object) r0.getCodecPrivate(str31));
                                            str = str8;
                                            str32 = "application/vobsub";
                                            i2 = -1;
                                            str12 = null;
                                            i3 = -1;
                                            if (r0.dolbyVisionConfigBytes != null) {
                                            }
                                            int i23222222222222 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            str2 = str9;
                                            str3 = str10;
                                            equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                            Map map222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (equals) {
                                            }
                                            str15 = r0.name;
                                            if (str15 != null) {
                                            }
                                            builder.id = Integer.toString(i22);
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                            builder.maxInputSize = i3;
                                            builder.language = r0.language;
                                            builder.selectionFlags = i23222222222222;
                                            builder.initializationData = singletonList;
                                            builder.codecs = str12;
                                            builder.drmInitData = r0.drmInitData;
                                            Format format222222222222 = new Format(builder);
                                            TrackOutput track5222222222222 = extractorOutput2.track(r0.number, i5);
                                            r0.output = track5222222222222;
                                            track5222222222222.format(format222222222222);
                                            sparseArray.put(r0.number, r0);
                                            matroskaExtractor2 = matroskaExtractor2;
                                            track = null;
                                            break;
                                        case '\f':
                                            str11 = "text/x-ssa";
                                            str32 = "audio/vnd.dts.hd";
                                            str = str8;
                                            i2 = -1;
                                            singletonList = null;
                                            str12 = null;
                                            i3 = -1;
                                            if (r0.dolbyVisionConfigBytes != null) {
                                            }
                                            int i232222222222222 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            str2 = str9;
                                            str3 = str10;
                                            equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                            Map map2222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (equals) {
                                            }
                                            str15 = r0.name;
                                            if (str15 != null) {
                                            }
                                            builder.id = Integer.toString(i22);
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                            builder.maxInputSize = i3;
                                            builder.language = r0.language;
                                            builder.selectionFlags = i232222222222222;
                                            builder.initializationData = singletonList;
                                            builder.codecs = str12;
                                            builder.drmInitData = r0.drmInitData;
                                            Format format2222222222222 = new Format(builder);
                                            TrackOutput track52222222222222 = extractorOutput2.track(r0.number, i5);
                                            r0.output = track52222222222222;
                                            track52222222222222.format(format2222222222222);
                                            sparseArray.put(r0.number, r0);
                                            matroskaExtractor2 = matroskaExtractor2;
                                            track = null;
                                            break;
                                        case '\r':
                                            str11 = "text/x-ssa";
                                            List singletonList2 = Collections.singletonList(r0.getCodecPrivate(str31));
                                            byte[] bArr8 = r0.codecPrivate;
                                            AacUtil.Config parseAudioSpecificConfig = AacUtil.parseAudioSpecificConfig(new VorbisBitArray(bArr8.length, bArr8), false);
                                            r0.sampleRate = parseAudioSpecificConfig.sampleRateHz;
                                            r0.channelCount = parseAudioSpecificConfig.channelCount;
                                            str32 = "audio/mp4a-latm";
                                            str = str8;
                                            str12 = parseAudioSpecificConfig.codecs;
                                            i3 = -1;
                                            list = singletonList2;
                                            singletonList = list;
                                            i2 = -1;
                                            if (r0.dolbyVisionConfigBytes != null) {
                                            }
                                            int i2322222222222222 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            str2 = str9;
                                            str3 = str10;
                                            equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                            Map map22222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (equals) {
                                            }
                                            str15 = r0.name;
                                            if (str15 != null) {
                                            }
                                            builder.id = Integer.toString(i22);
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                            builder.maxInputSize = i3;
                                            builder.language = r0.language;
                                            builder.selectionFlags = i2322222222222222;
                                            builder.initializationData = singletonList;
                                            builder.codecs = str12;
                                            builder.drmInitData = r0.drmInitData;
                                            Format format22222222222222 = new Format(builder);
                                            TrackOutput track522222222222222 = extractorOutput2.track(r0.number, i5);
                                            r0.output = track522222222222222;
                                            track522222222222222.format(format22222222222222);
                                            sparseArray.put(r0.number, r0);
                                            matroskaExtractor2 = matroskaExtractor2;
                                            track = null;
                                            break;
                                        case 14:
                                            str11 = "text/x-ssa";
                                            str32 = "audio/ac3";
                                            str = str8;
                                            i2 = -1;
                                            singletonList = null;
                                            str12 = null;
                                            i3 = -1;
                                            if (r0.dolbyVisionConfigBytes != null) {
                                            }
                                            int i23222222222222222 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            str2 = str9;
                                            str3 = str10;
                                            equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                            Map map222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (equals) {
                                            }
                                            str15 = r0.name;
                                            if (str15 != null) {
                                            }
                                            builder.id = Integer.toString(i22);
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                            builder.maxInputSize = i3;
                                            builder.language = r0.language;
                                            builder.selectionFlags = i23222222222222222;
                                            builder.initializationData = singletonList;
                                            builder.codecs = str12;
                                            builder.drmInitData = r0.drmInitData;
                                            Format format222222222222222 = new Format(builder);
                                            TrackOutput track5222222222222222 = extractorOutput2.track(r0.number, i5);
                                            r0.output = track5222222222222222;
                                            track5222222222222222.format(format222222222222222);
                                            sparseArray.put(r0.number, r0);
                                            matroskaExtractor2 = matroskaExtractor2;
                                            track = null;
                                            break;
                                        case OffsetKt.Horizontal /* 15 */:
                                        case 21:
                                            str11 = "text/x-ssa";
                                            str32 = "audio/vnd.dts";
                                            str = str8;
                                            i2 = -1;
                                            singletonList = null;
                                            str12 = null;
                                            i3 = -1;
                                            if (r0.dolbyVisionConfigBytes != null) {
                                            }
                                            int i232222222222222222 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            str2 = str9;
                                            str3 = str10;
                                            equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                            Map map2222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (equals) {
                                            }
                                            str15 = r0.name;
                                            if (str15 != null) {
                                            }
                                            builder.id = Integer.toString(i22);
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                            builder.maxInputSize = i3;
                                            builder.language = r0.language;
                                            builder.selectionFlags = i232222222222222222;
                                            builder.initializationData = singletonList;
                                            builder.codecs = str12;
                                            builder.drmInitData = r0.drmInitData;
                                            Format format2222222222222222 = new Format(builder);
                                            TrackOutput track52222222222222222 = extractorOutput2.track(r0.number, i5);
                                            r0.output = track52222222222222222;
                                            track52222222222222222.format(format2222222222222222);
                                            sparseArray.put(r0.number, r0);
                                            matroskaExtractor2 = matroskaExtractor2;
                                            track = null;
                                            break;
                                        case 16:
                                            str11 = "text/x-ssa";
                                            str32 = "video/av01";
                                            str = str8;
                                            i2 = -1;
                                            singletonList = null;
                                            str12 = null;
                                            i3 = -1;
                                            if (r0.dolbyVisionConfigBytes != null) {
                                            }
                                            int i2322222222222222222 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            str2 = str9;
                                            str3 = str10;
                                            equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                            Map map22222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (equals) {
                                            }
                                            str15 = r0.name;
                                            if (str15 != null) {
                                            }
                                            builder.id = Integer.toString(i22);
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                            builder.maxInputSize = i3;
                                            builder.language = r0.language;
                                            builder.selectionFlags = i2322222222222222222;
                                            builder.initializationData = singletonList;
                                            builder.codecs = str12;
                                            builder.drmInitData = r0.drmInitData;
                                            Format format22222222222222222 = new Format(builder);
                                            TrackOutput track522222222222222222 = extractorOutput2.track(r0.number, i5);
                                            r0.output = track522222222222222222;
                                            track522222222222222222.format(format22222222222222222);
                                            sparseArray.put(r0.number, r0);
                                            matroskaExtractor2 = matroskaExtractor2;
                                            track = null;
                                            break;
                                        case 17:
                                            str11 = "text/x-ssa";
                                            str32 = "video/x-vnd.on2.vp8";
                                            str = str8;
                                            i2 = -1;
                                            singletonList = null;
                                            str12 = null;
                                            i3 = -1;
                                            if (r0.dolbyVisionConfigBytes != null) {
                                            }
                                            int i23222222222222222222 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            str2 = str9;
                                            str3 = str10;
                                            equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                            Map map222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (equals) {
                                            }
                                            str15 = r0.name;
                                            if (str15 != null) {
                                            }
                                            builder.id = Integer.toString(i22);
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                            builder.maxInputSize = i3;
                                            builder.language = r0.language;
                                            builder.selectionFlags = i23222222222222222222;
                                            builder.initializationData = singletonList;
                                            builder.codecs = str12;
                                            builder.drmInitData = r0.drmInitData;
                                            Format format222222222222222222 = new Format(builder);
                                            TrackOutput track5222222222222222222 = extractorOutput2.track(r0.number, i5);
                                            r0.output = track5222222222222222222;
                                            track5222222222222222222.format(format222222222222222222);
                                            sparseArray.put(r0.number, r0);
                                            matroskaExtractor2 = matroskaExtractor2;
                                            track = null;
                                            break;
                                        case 18:
                                            str11 = "text/x-ssa";
                                            str32 = "video/x-vnd.on2.vp9";
                                            str = str8;
                                            i2 = -1;
                                            singletonList = null;
                                            str12 = null;
                                            i3 = -1;
                                            if (r0.dolbyVisionConfigBytes != null) {
                                            }
                                            int i232222222222222222222 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            str2 = str9;
                                            str3 = str10;
                                            equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                            Map map2222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (equals) {
                                            }
                                            str15 = r0.name;
                                            if (str15 != null) {
                                            }
                                            builder.id = Integer.toString(i22);
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                            builder.maxInputSize = i3;
                                            builder.language = r0.language;
                                            builder.selectionFlags = i232222222222222222222;
                                            builder.initializationData = singletonList;
                                            builder.codecs = str12;
                                            builder.drmInitData = r0.drmInitData;
                                            Format format2222222222222222222 = new Format(builder);
                                            TrackOutput track52222222222222222222 = extractorOutput2.track(r0.number, i5);
                                            r0.output = track52222222222222222222;
                                            track52222222222222222222.format(format2222222222222222222);
                                            sparseArray.put(r0.number, r0);
                                            matroskaExtractor2 = matroskaExtractor2;
                                            track = null;
                                            break;
                                        case 19:
                                            str11 = "text/x-ssa";
                                            str = str8;
                                            str32 = "application/pgs";
                                            i2 = -1;
                                            singletonList = null;
                                            str12 = null;
                                            i3 = -1;
                                            if (r0.dolbyVisionConfigBytes != null) {
                                            }
                                            int i2322222222222222222222 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            str2 = str9;
                                            str3 = str10;
                                            equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                            Map map22222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (equals) {
                                            }
                                            str15 = r0.name;
                                            if (str15 != null) {
                                            }
                                            builder.id = Integer.toString(i22);
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                            builder.maxInputSize = i3;
                                            builder.language = r0.language;
                                            builder.selectionFlags = i2322222222222222222222;
                                            builder.initializationData = singletonList;
                                            builder.codecs = str12;
                                            builder.drmInitData = r0.drmInitData;
                                            Format format22222222222222222222 = new Format(builder);
                                            TrackOutput track522222222222222222222 = extractorOutput2.track(r0.number, i5);
                                            r0.output = track522222222222222222222;
                                            track522222222222222222222.format(format22222222222222222222);
                                            sparseArray.put(r0.number, r0);
                                            matroskaExtractor2 = matroskaExtractor2;
                                            track = null;
                                            break;
                                        case 20:
                                            str11 = "text/x-ssa";
                                            str = str8;
                                            i2 = -1;
                                            singletonList = null;
                                            str12 = null;
                                            i3 = -1;
                                            if (r0.dolbyVisionConfigBytes != null) {
                                            }
                                            int i23222222222222222222222 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            str2 = str9;
                                            str3 = str10;
                                            equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                            Map map222222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (equals) {
                                            }
                                            str15 = r0.name;
                                            if (str15 != null) {
                                            }
                                            builder.id = Integer.toString(i22);
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                            builder.maxInputSize = i3;
                                            builder.language = r0.language;
                                            builder.selectionFlags = i23222222222222222222222;
                                            builder.initializationData = singletonList;
                                            builder.codecs = str12;
                                            builder.drmInitData = r0.drmInitData;
                                            Format format222222222222222222222 = new Format(builder);
                                            TrackOutput track5222222222222222222222 = extractorOutput2.track(r0.number, i5);
                                            r0.output = track5222222222222222222222;
                                            track5222222222222222222222.format(format222222222222222222222);
                                            sparseArray.put(r0.number, r0);
                                            matroskaExtractor2 = matroskaExtractor2;
                                            track = null;
                                            break;
                                        case 22:
                                            str11 = "text/x-ssa";
                                            if (r0.audioBitDepth == 32) {
                                                str = str8;
                                                str32 = "audio/raw";
                                                i2 = 4;
                                                singletonList = null;
                                                str12 = null;
                                                i3 = -1;
                                                if (r0.dolbyVisionConfigBytes != null) {
                                                }
                                                int i232222222222222222222222 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                                builder = new Format.Builder();
                                                str2 = str9;
                                                str3 = str10;
                                                equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                                Map map2222222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                                if (equals) {
                                                }
                                                str15 = r0.name;
                                                if (str15 != null) {
                                                }
                                                builder.id = Integer.toString(i22);
                                                builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                                builder.maxInputSize = i3;
                                                builder.language = r0.language;
                                                builder.selectionFlags = i232222222222222222222222;
                                                builder.initializationData = singletonList;
                                                builder.codecs = str12;
                                                builder.drmInitData = r0.drmInitData;
                                                Format format2222222222222222222222 = new Format(builder);
                                                TrackOutput track52222222222222222222222 = extractorOutput2.track(r0.number, i5);
                                                r0.output = track52222222222222222222222;
                                                track52222222222222222222222.format(format2222222222222222222222);
                                                sparseArray.put(r0.number, r0);
                                                matroskaExtractor2 = matroskaExtractor2;
                                                track = null;
                                                break;
                                            } else {
                                                Log.w("MatroskaExtractor", "Unsupported floating point PCM bit depth: " + r0.audioBitDepth + ". Setting mimeType to audio/x-unknown");
                                                str = str8;
                                                str32 = "audio/x-unknown";
                                                i2 = -1;
                                                singletonList = null;
                                                str12 = null;
                                                i3 = -1;
                                                if (r0.dolbyVisionConfigBytes != null) {
                                                }
                                                int i2322222222222222222222222 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                                builder = new Format.Builder();
                                                str2 = str9;
                                                str3 = str10;
                                                equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                                Map map22222222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                                if (equals) {
                                                }
                                                str15 = r0.name;
                                                if (str15 != null) {
                                                }
                                                builder.id = Integer.toString(i22);
                                                builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                                builder.maxInputSize = i3;
                                                builder.language = r0.language;
                                                builder.selectionFlags = i2322222222222222222222222;
                                                builder.initializationData = singletonList;
                                                builder.codecs = str12;
                                                builder.drmInitData = r0.drmInitData;
                                                Format format22222222222222222222222 = new Format(builder);
                                                TrackOutput track522222222222222222222222 = extractorOutput2.track(r0.number, i5);
                                                r0.output = track522222222222222222222222;
                                                track522222222222222222222222.format(format22222222222222222222222);
                                                sparseArray.put(r0.number, r0);
                                                matroskaExtractor2 = matroskaExtractor2;
                                                track = null;
                                            }
                                            break;
                                        case 23:
                                            str11 = "text/x-ssa";
                                            int i42 = r0.audioBitDepth;
                                            if (i42 == 8) {
                                                str = str8;
                                                str32 = "audio/raw";
                                                i2 = 3;
                                                singletonList = null;
                                                str12 = null;
                                                i3 = -1;
                                                if (r0.dolbyVisionConfigBytes != null) {
                                                }
                                                int i23222222222222222222222222 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                                builder = new Format.Builder();
                                                str2 = str9;
                                                str3 = str10;
                                                equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                                Map map222222222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                                if (equals) {
                                                }
                                                str15 = r0.name;
                                                if (str15 != null) {
                                                }
                                                builder.id = Integer.toString(i22);
                                                builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                                builder.maxInputSize = i3;
                                                builder.language = r0.language;
                                                builder.selectionFlags = i23222222222222222222222222;
                                                builder.initializationData = singletonList;
                                                builder.codecs = str12;
                                                builder.drmInitData = r0.drmInitData;
                                                Format format222222222222222222222222 = new Format(builder);
                                                TrackOutput track5222222222222222222222222 = extractorOutput2.track(r0.number, i5);
                                                r0.output = track5222222222222222222222222;
                                                track5222222222222222222222222.format(format222222222222222222222222);
                                                sparseArray.put(r0.number, r0);
                                                matroskaExtractor2 = matroskaExtractor2;
                                                track = null;
                                                break;
                                            } else {
                                                if (i42 == 16) {
                                                    i2 = 268435456;
                                                } else if (i42 == 24) {
                                                    i2 = 1342177280;
                                                } else if (i42 == 32) {
                                                    i2 = 1610612736;
                                                } else {
                                                    Log.w("MatroskaExtractor", "Unsupported big endian PCM bit depth: " + r0.audioBitDepth + ". Setting mimeType to audio/x-unknown");
                                                    str = str8;
                                                    str32 = "audio/x-unknown";
                                                    i2 = -1;
                                                    singletonList = null;
                                                    str12 = null;
                                                    i3 = -1;
                                                    if (r0.dolbyVisionConfigBytes != null) {
                                                    }
                                                    int i232222222222222222222222222 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                                    builder = new Format.Builder();
                                                    str2 = str9;
                                                    str3 = str10;
                                                    equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                                    Map map2222222222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                                    if (equals) {
                                                    }
                                                    str15 = r0.name;
                                                    if (str15 != null) {
                                                    }
                                                    builder.id = Integer.toString(i22);
                                                    builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                                    builder.maxInputSize = i3;
                                                    builder.language = r0.language;
                                                    builder.selectionFlags = i232222222222222222222222222;
                                                    builder.initializationData = singletonList;
                                                    builder.codecs = str12;
                                                    builder.drmInitData = r0.drmInitData;
                                                    Format format2222222222222222222222222 = new Format(builder);
                                                    TrackOutput track52222222222222222222222222 = extractorOutput2.track(r0.number, i5);
                                                    r0.output = track52222222222222222222222222;
                                                    track52222222222222222222222222.format(format2222222222222222222222222);
                                                    sparseArray.put(r0.number, r0);
                                                    matroskaExtractor2 = matroskaExtractor2;
                                                    track = null;
                                                }
                                                str = str8;
                                                str32 = "audio/raw";
                                                singletonList = null;
                                                str12 = null;
                                                i3 = -1;
                                                if (r0.dolbyVisionConfigBytes != null) {
                                                }
                                                int i2322222222222222222222222222 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                                builder = new Format.Builder();
                                                str2 = str9;
                                                str3 = str10;
                                                equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                                Map map22222222222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                                if (equals) {
                                                }
                                                str15 = r0.name;
                                                if (str15 != null) {
                                                }
                                                builder.id = Integer.toString(i22);
                                                builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                                builder.maxInputSize = i3;
                                                builder.language = r0.language;
                                                builder.selectionFlags = i2322222222222222222222222222;
                                                builder.initializationData = singletonList;
                                                builder.codecs = str12;
                                                builder.drmInitData = r0.drmInitData;
                                                Format format22222222222222222222222222 = new Format(builder);
                                                TrackOutput track522222222222222222222222222 = extractorOutput2.track(r0.number, i5);
                                                r0.output = track522222222222222222222222222;
                                                track522222222222222222222222222.format(format22222222222222222222222222);
                                                sparseArray.put(r0.number, r0);
                                                matroskaExtractor2 = matroskaExtractor2;
                                                track = null;
                                            }
                                            break;
                                        case 24:
                                            str11 = "text/x-ssa";
                                            i2 = Util.getPcmEncoding(r0.audioBitDepth);
                                            if (i2 == 0) {
                                                Log.w("MatroskaExtractor", "Unsupported little endian PCM bit depth: " + r0.audioBitDepth + ". Setting mimeType to audio/x-unknown");
                                                str = str8;
                                                str32 = "audio/x-unknown";
                                                i2 = -1;
                                                singletonList = null;
                                                str12 = null;
                                                i3 = -1;
                                                if (r0.dolbyVisionConfigBytes != null) {
                                                }
                                                int i23222222222222222222222222222 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                                builder = new Format.Builder();
                                                str2 = str9;
                                                str3 = str10;
                                                equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                                Map map222222222222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                                if (equals) {
                                                }
                                                str15 = r0.name;
                                                if (str15 != null) {
                                                }
                                                builder.id = Integer.toString(i22);
                                                builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                                builder.maxInputSize = i3;
                                                builder.language = r0.language;
                                                builder.selectionFlags = i23222222222222222222222222222;
                                                builder.initializationData = singletonList;
                                                builder.codecs = str12;
                                                builder.drmInitData = r0.drmInitData;
                                                Format format222222222222222222222222222 = new Format(builder);
                                                TrackOutput track5222222222222222222222222222 = extractorOutput2.track(r0.number, i5);
                                                r0.output = track5222222222222222222222222222;
                                                track5222222222222222222222222222.format(format222222222222222222222222222);
                                                sparseArray.put(r0.number, r0);
                                                matroskaExtractor2 = matroskaExtractor2;
                                                track = null;
                                                break;
                                            }
                                            str = str8;
                                            str32 = "audio/raw";
                                            singletonList = null;
                                            str12 = null;
                                            i3 = -1;
                                            if (r0.dolbyVisionConfigBytes != null) {
                                            }
                                            int i232222222222222222222222222222 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            str2 = str9;
                                            str3 = str10;
                                            equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                            Map map2222222222222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (equals) {
                                            }
                                            str15 = r0.name;
                                            if (str15 != null) {
                                            }
                                            builder.id = Integer.toString(i22);
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                            builder.maxInputSize = i3;
                                            builder.language = r0.language;
                                            builder.selectionFlags = i232222222222222222222222222222;
                                            builder.initializationData = singletonList;
                                            builder.codecs = str12;
                                            builder.drmInitData = r0.drmInitData;
                                            Format format2222222222222222222222222222 = new Format(builder);
                                            TrackOutput track52222222222222222222222222222 = extractorOutput2.track(r0.number, i5);
                                            r0.output = track52222222222222222222222222222;
                                            track52222222222222222222222222222.format(format2222222222222222222222222222);
                                            sparseArray.put(r0.number, r0);
                                            matroskaExtractor2 = matroskaExtractor2;
                                            track = null;
                                            break;
                                        case 25:
                                            str11 = "text/x-ssa";
                                            singletonList = ImmutableList.of((Object) SSA_DIALOGUE_FORMAT, (Object) r0.getCodecPrivate(str31));
                                            str = str8;
                                            str32 = str11;
                                            i2 = -1;
                                            str12 = null;
                                            i3 = -1;
                                            if (r0.dolbyVisionConfigBytes != null) {
                                            }
                                            int i2322222222222222222222222222222 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            str2 = str9;
                                            str3 = str10;
                                            equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                            Map map22222222222222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (equals) {
                                            }
                                            str15 = r0.name;
                                            if (str15 != null) {
                                            }
                                            builder.id = Integer.toString(i22);
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                            builder.maxInputSize = i3;
                                            builder.language = r0.language;
                                            builder.selectionFlags = i2322222222222222222222222222222;
                                            builder.initializationData = singletonList;
                                            builder.codecs = str12;
                                            builder.drmInitData = r0.drmInitData;
                                            Format format22222222222222222222222222222 = new Format(builder);
                                            TrackOutput track522222222222222222222222222222 = extractorOutput2.track(r0.number, i5);
                                            r0.output = track522222222222222222222222222222;
                                            track522222222222222222222222222222.format(format22222222222222222222222222222);
                                            sparseArray.put(r0.number, r0);
                                            matroskaExtractor2 = matroskaExtractor2;
                                            track = null;
                                            break;
                                        case 26:
                                            str11 = "text/x-ssa";
                                            HevcConfig parseImpl = HevcConfig.parseImpl(new ParsableByteArray(r0.getCodecPrivate(r0.codecId)), false, null);
                                            r0.nalUnitLengthFieldLength = parseImpl.nalUnitLengthFieldLength;
                                            str32 = "video/hevc";
                                            singletonList = parseImpl.initializationData;
                                            str14 = parseImpl.codecs;
                                            str12 = str14;
                                            str = str8;
                                            i2 = -1;
                                            i3 = -1;
                                            if (r0.dolbyVisionConfigBytes != null) {
                                            }
                                            int i23222222222222222222222222222222 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            str2 = str9;
                                            str3 = str10;
                                            equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                            Map map222222222222222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (equals) {
                                            }
                                            str15 = r0.name;
                                            if (str15 != null) {
                                            }
                                            builder.id = Integer.toString(i22);
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                            builder.maxInputSize = i3;
                                            builder.language = r0.language;
                                            builder.selectionFlags = i23222222222222222222222222222222;
                                            builder.initializationData = singletonList;
                                            builder.codecs = str12;
                                            builder.drmInitData = r0.drmInitData;
                                            Format format222222222222222222222222222222 = new Format(builder);
                                            TrackOutput track5222222222222222222222222222222 = extractorOutput2.track(r0.number, i5);
                                            r0.output = track5222222222222222222222222222222;
                                            track5222222222222222222222222222222.format(format222222222222222222222222222222);
                                            sparseArray.put(r0.number, r0);
                                            matroskaExtractor2 = matroskaExtractor2;
                                            track = null;
                                            break;
                                        case 27:
                                            str11 = "text/x-ssa";
                                            str = str8;
                                            str32 = "text/vtt";
                                            i2 = -1;
                                            singletonList = null;
                                            str12 = null;
                                            i3 = -1;
                                            if (r0.dolbyVisionConfigBytes != null) {
                                            }
                                            int i232222222222222222222222222222222 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            str2 = str9;
                                            str3 = str10;
                                            equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                            Map map2222222222222222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (equals) {
                                            }
                                            str15 = r0.name;
                                            if (str15 != null) {
                                            }
                                            builder.id = Integer.toString(i22);
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                            builder.maxInputSize = i3;
                                            builder.language = r0.language;
                                            builder.selectionFlags = i232222222222222222222222222222222;
                                            builder.initializationData = singletonList;
                                            builder.codecs = str12;
                                            builder.drmInitData = r0.drmInitData;
                                            Format format2222222222222222222222222222222 = new Format(builder);
                                            TrackOutput track52222222222222222222222222222222 = extractorOutput2.track(r0.number, i5);
                                            r0.output = track52222222222222222222222222222222;
                                            track52222222222222222222222222222222.format(format2222222222222222222222222222222);
                                            sparseArray.put(r0.number, r0);
                                            matroskaExtractor2 = matroskaExtractor2;
                                            track = null;
                                            break;
                                        case 28:
                                            str11 = "text/x-ssa";
                                            str = str8;
                                            str32 = "application/x-subrip";
                                            i2 = -1;
                                            singletonList = null;
                                            str12 = null;
                                            i3 = -1;
                                            if (r0.dolbyVisionConfigBytes != null) {
                                            }
                                            int i2322222222222222222222222222222222 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            str2 = str9;
                                            str3 = str10;
                                            equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                            Map map22222222222222222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (equals) {
                                            }
                                            str15 = r0.name;
                                            if (str15 != null) {
                                            }
                                            builder.id = Integer.toString(i22);
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                            builder.maxInputSize = i3;
                                            builder.language = r0.language;
                                            builder.selectionFlags = i2322222222222222222222222222222222;
                                            builder.initializationData = singletonList;
                                            builder.codecs = str12;
                                            builder.drmInitData = r0.drmInitData;
                                            Format format22222222222222222222222222222222 = new Format(builder);
                                            TrackOutput track522222222222222222222222222222222 = extractorOutput2.track(r0.number, i5);
                                            r0.output = track522222222222222222222222222222222;
                                            track522222222222222222222222222222222.format(format22222222222222222222222222222222);
                                            sparseArray.put(r0.number, r0);
                                            matroskaExtractor2 = matroskaExtractor2;
                                            track = null;
                                            break;
                                        case 29:
                                            str11 = "text/x-ssa";
                                            str32 = "video/mpeg2";
                                            str = str8;
                                            i2 = -1;
                                            singletonList = null;
                                            str12 = null;
                                            i3 = -1;
                                            if (r0.dolbyVisionConfigBytes != null) {
                                            }
                                            int i23222222222222222222222222222222222 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            str2 = str9;
                                            str3 = str10;
                                            equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                            Map map222222222222222222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (equals) {
                                            }
                                            str15 = r0.name;
                                            if (str15 != null) {
                                            }
                                            builder.id = Integer.toString(i22);
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                            builder.maxInputSize = i3;
                                            builder.language = r0.language;
                                            builder.selectionFlags = i23222222222222222222222222222222222;
                                            builder.initializationData = singletonList;
                                            builder.codecs = str12;
                                            builder.drmInitData = r0.drmInitData;
                                            Format format222222222222222222222222222222222 = new Format(builder);
                                            TrackOutput track5222222222222222222222222222222222 = extractorOutput2.track(r0.number, i5);
                                            r0.output = track5222222222222222222222222222222222;
                                            track5222222222222222222222222222222222.format(format222222222222222222222222222222222);
                                            sparseArray.put(r0.number, r0);
                                            matroskaExtractor2 = matroskaExtractor2;
                                            track = null;
                                            break;
                                        case 30:
                                            str11 = "text/x-ssa";
                                            str32 = "audio/eac3";
                                            str = str8;
                                            i2 = -1;
                                            singletonList = null;
                                            str12 = null;
                                            i3 = -1;
                                            if (r0.dolbyVisionConfigBytes != null) {
                                            }
                                            int i232222222222222222222222222222222222 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            str2 = str9;
                                            str3 = str10;
                                            equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                            Map map2222222222222222222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (equals) {
                                            }
                                            str15 = r0.name;
                                            if (str15 != null) {
                                            }
                                            builder.id = Integer.toString(i22);
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                            builder.maxInputSize = i3;
                                            builder.language = r0.language;
                                            builder.selectionFlags = i232222222222222222222222222222222222;
                                            builder.initializationData = singletonList;
                                            builder.codecs = str12;
                                            builder.drmInitData = r0.drmInitData;
                                            Format format2222222222222222222222222222222222 = new Format(builder);
                                            TrackOutput track52222222222222222222222222222222222 = extractorOutput2.track(r0.number, i5);
                                            r0.output = track52222222222222222222222222222222222;
                                            track52222222222222222222222222222222222.format(format2222222222222222222222222222222222);
                                            sparseArray.put(r0.number, r0);
                                            matroskaExtractor2 = matroskaExtractor2;
                                            track = null;
                                            break;
                                        case 31:
                                            str11 = "text/x-ssa";
                                            str32 = "audio/flac";
                                            singletonList = Collections.singletonList(r0.getCodecPrivate(str31));
                                            str = str8;
                                            i2 = -1;
                                            str12 = null;
                                            i3 = -1;
                                            if (r0.dolbyVisionConfigBytes != null) {
                                            }
                                            int i2322222222222222222222222222222222222 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            str2 = str9;
                                            str3 = str10;
                                            equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                            Map map22222222222222222222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (equals) {
                                            }
                                            str15 = r0.name;
                                            if (str15 != null) {
                                            }
                                            builder.id = Integer.toString(i22);
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                            builder.maxInputSize = i3;
                                            builder.language = r0.language;
                                            builder.selectionFlags = i2322222222222222222222222222222222222;
                                            builder.initializationData = singletonList;
                                            builder.codecs = str12;
                                            builder.drmInitData = r0.drmInitData;
                                            Format format22222222222222222222222222222222222 = new Format(builder);
                                            TrackOutput track522222222222222222222222222222222222 = extractorOutput2.track(r0.number, i5);
                                            r0.output = track522222222222222222222222222222222222;
                                            track522222222222222222222222222222222222.format(format22222222222222222222222222222222222);
                                            sparseArray.put(r0.number, r0);
                                            matroskaExtractor2 = matroskaExtractor2;
                                            track = null;
                                            break;
                                        case ' ':
                                            ArrayList arrayList2 = new ArrayList(3);
                                            arrayList2.add(r0.getCodecPrivate(r0.codecId));
                                            ByteBuffer allocate = ByteBuffer.allocate(8);
                                            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                                            str11 = "text/x-ssa";
                                            arrayList2.add(allocate.order(byteOrder).putLong(r0.codecDelayNs).array());
                                            arrayList2.add(ByteBuffer.allocate(8).order(byteOrder).putLong(r0.seekPreRollNs).array());
                                            str32 = "audio/opus";
                                            str = str8;
                                            i3 = 5760;
                                            str12 = null;
                                            list = arrayList2;
                                            singletonList = list;
                                            i2 = -1;
                                            if (r0.dolbyVisionConfigBytes != null) {
                                            }
                                            int i23222222222222222222222222222222222222 = (r0.flagDefault ? 1 : 0) | (r0.flagForced ? 2 : 0);
                                            builder = new Format.Builder();
                                            str2 = str9;
                                            str3 = str10;
                                            equals = "audio".equals(MimeTypes.getTopLevelType(str32));
                                            Map map222222222222222222222222222222222222 = TRACK_NAME_TO_ROTATION_DEGREES;
                                            if (equals) {
                                            }
                                            str15 = r0.name;
                                            if (str15 != null) {
                                            }
                                            builder.id = Integer.toString(i22);
                                            builder.sampleMimeType = MimeTypes.normalizeMimeType(str32);
                                            builder.maxInputSize = i3;
                                            builder.language = r0.language;
                                            builder.selectionFlags = i23222222222222222222222222222222222222;
                                            builder.initializationData = singletonList;
                                            builder.codecs = str12;
                                            builder.drmInitData = r0.drmInitData;
                                            Format format222222222222222222222222222222222222 = new Format(builder);
                                            TrackOutput track5222222222222222222222222222222222222 = extractorOutput2.track(r0.number, i5);
                                            r0.output = track5222222222222222222222222222222222222;
                                            track5222222222222222222222222222222222222.format(format222222222222222222222222222222222222);
                                            sparseArray.put(r0.number, r0);
                                            matroskaExtractor2 = matroskaExtractor2;
                                            track = null;
                                            break;
                                        default:
                                            throw ParserException.createForMalformedContainer(null, "Unrecognized codec identifier.");
                                    }
                                default:
                                    str = str8;
                                    str2 = str9;
                                    str3 = str10;
                                    str7 = str25;
                                    track = null;
                                    break;
                            }
                            matroskaExtractor2.currentTrack = track;
                            str5 = str7;
                        }
                    } else {
                        str = str20;
                        str2 = str21;
                        str3 = str22;
                    }
                } else {
                    str = str20;
                    str2 = str21;
                    str3 = str22;
                    arrayDeque = arrayDeque2;
                }
                ?? r1 = 0;
                str4 = str19;
                str5 = str25;
                int i43 = defaultEbmlReader.elementState;
                VarintReader varintReader = defaultEbmlReader.varintReader;
                if (i43 == 0) {
                    DefaultExtractorInput defaultExtractorInput = (DefaultExtractorInput) extractorInput;
                    int i44 = 4;
                    long readUnsignedVarint = varintReader.readUnsignedVarint(defaultExtractorInput, true, false, 4);
                    if (readUnsignedVarint == -2) {
                        defaultExtractorInput.peekBufferPosition = 0;
                        while (true) {
                            byte[] bArr9 = defaultEbmlReader.scratch;
                            r4 = (DefaultExtractorInput) extractorInput;
                            r4.peekFully(bArr9, r1, i44, r1);
                            parseUnsignedVarintLength = VarintReader.parseUnsignedVarintLength(bArr9[r1]);
                            if (parseUnsignedVarintLength != -1 && parseUnsignedVarintLength <= i44) {
                                assembleVarint = (int) VarintReader.assembleVarint(parseUnsignedVarintLength, r1, bArr9);
                                ((MatroskaExtractor) defaultEbmlReader.processor.block).getClass();
                                if (assembleVarint == 357149030 || assembleVarint == 524531317 || assembleVarint == 475249515 || assembleVarint == 374648427) {
                                }
                            }
                            r4.skipFully(1);
                            r1 = 0;
                            i44 = 4;
                        }
                        r4.skipFully(parseUnsignedVarintLength);
                        readUnsignedVarint = assembleVarint;
                    }
                    z = true;
                    if (readUnsignedVarint == -1) {
                        z2 = false;
                    } else {
                        defaultEbmlReader.elementId = (int) readUnsignedVarint;
                        defaultEbmlReader.elementState = 1;
                    }
                } else {
                    z = true;
                }
                if (defaultEbmlReader.elementState == z) {
                    defaultEbmlReader.elementContentSize = varintReader.readUnsignedVarint((DefaultExtractorInput) extractorInput, false, z, 8);
                    defaultEbmlReader.elementState = 2;
                }
                DrawResult drawResult2 = defaultEbmlReader.processor;
                int i45 = defaultEbmlReader.elementId;
                ((MatroskaExtractor) drawResult2.block).getClass();
                switch (i45) {
                    case 131:
                    case 136:
                    case 155:
                    case 159:
                    case 176:
                    case 179:
                    case 186:
                    case 215:
                    case 231:
                    case 238:
                    case 241:
                    case 251:
                    case 16871:
                    case 16980:
                    case 17029:
                    case 17143:
                    case 18401:
                    case 18408:
                    case 20529:
                    case 20530:
                    case 21420:
                    case 21432:
                    case 21680:
                    case 21682:
                    case 21690:
                    case 21930:
                    case 21938:
                    case 21945:
                    case 21946:
                    case 21947:
                    case 21948:
                    case 21949:
                    case 21998:
                    case 22186:
                    case 22203:
                    case 25188:
                    case 30114:
                    case 30321:
                    case 2352003:
                    case 2807729:
                        i = 2;
                        break;
                    case 134:
                    case 17026:
                    case 21358:
                    case 2274716:
                        i = 3;
                        break;
                    case 160:
                    case 166:
                    case 174:
                    case 183:
                    case 187:
                    case 224:
                    case 225:
                    case 16868:
                    case 18407:
                    case 19899:
                    case 20532:
                    case 20533:
                    case 21936:
                    case 21968:
                    case 25152:
                    case 28032:
                    case 30113:
                    case 30320:
                    case 290298740:
                    case 357149030:
                    case 374648427:
                    case 408125543:
                    case 440786851:
                    case 475249515:
                    case 524531317:
                        i = 1;
                        break;
                    case 161:
                    case 163:
                    case 165:
                    case 16877:
                    case 16981:
                    case 18402:
                    case 21419:
                    case 25506:
                    case 30322:
                        i = 4;
                        break;
                    case 181:
                    case 17545:
                    case 21969:
                    case 21970:
                    case 21971:
                    case 21972:
                    case 21973:
                    case 21974:
                    case 21975:
                    case 21976:
                    case 21977:
                    case 21978:
                    case 30323:
                    case 30324:
                    case 30325:
                        i = 5;
                        break;
                    default:
                        i = 0;
                        break;
                }
                if (i == 0) {
                    ((DefaultExtractorInput) extractorInput).skipFully((int) defaultEbmlReader.elementContentSize);
                    defaultEbmlReader.elementState = 0;
                    str25 = str5;
                    str19 = str4;
                    str20 = str;
                    str21 = str2;
                    str22 = str3;
                } else if (i == 1) {
                    long j4 = ((DefaultExtractorInput) extractorInput).position;
                    arrayDeque.push(new DefaultEbmlReader.MasterElement(defaultEbmlReader.elementContentSize + j4, defaultEbmlReader.elementId));
                    defaultEbmlReader.processor.startMasterElement(defaultEbmlReader.elementId, j4, defaultEbmlReader.elementContentSize);
                    defaultEbmlReader.elementState = 0;
                } else if (i == 2) {
                    long j5 = defaultEbmlReader.elementContentSize;
                    if (j5 > 8) {
                        throw ParserException.createForMalformedContainer(null, "Invalid integer size: " + defaultEbmlReader.elementContentSize);
                    }
                    defaultEbmlReader.processor.integerElement(defaultEbmlReader.readInteger((DefaultExtractorInput) extractorInput, (int) j5), defaultEbmlReader.elementId);
                    defaultEbmlReader.elementState = 0;
                } else if (i == 3) {
                    long j6 = defaultEbmlReader.elementContentSize;
                    if (j6 > 2147483647L) {
                        throw ParserException.createForMalformedContainer(null, "String element size: " + defaultEbmlReader.elementContentSize);
                    }
                    DrawResult drawResult3 = defaultEbmlReader.processor;
                    int i46 = defaultEbmlReader.elementId;
                    int i47 = (int) j6;
                    if (i47 == 0) {
                        str6 = "";
                    } else {
                        byte[] bArr10 = new byte[i47];
                        ((DefaultExtractorInput) extractorInput).readFully(bArr10, 0, i47, false);
                        while (i47 > 0 && bArr10[i47 - 1] == 0) {
                            i47--;
                        }
                        str6 = new String(bArr10, 0, i47);
                    }
                    MatroskaExtractor matroskaExtractor3 = (MatroskaExtractor) drawResult3.block;
                    matroskaExtractor3.getClass();
                    if (i46 == 134) {
                        matroskaExtractor3.assertInTrackEntry(i46);
                        matroskaExtractor3.currentTrack.codecId = str6;
                    } else if (i46 != 17026) {
                        if (i46 == 21358) {
                            matroskaExtractor3.assertInTrackEntry(i46);
                            matroskaExtractor3.currentTrack.name = str6;
                        } else if (i46 == 2274716) {
                            matroskaExtractor3.assertInTrackEntry(i46);
                            matroskaExtractor3.currentTrack.language = str6;
                        }
                    } else if (!"webm".equals(str6) && !"matroska".equals(str6)) {
                        throw ParserException.createForMalformedContainer(null, "DocType " + str6 + " not supported");
                    }
                    defaultEbmlReader.elementState = 0;
                } else if (i == 4) {
                    defaultEbmlReader.processor.binaryElement(defaultEbmlReader.elementId, (int) defaultEbmlReader.elementContentSize, (DefaultExtractorInput) extractorInput);
                    defaultEbmlReader.elementState = 0;
                } else {
                    if (i != 5) {
                        throw ParserException.createForMalformedContainer(null, "Invalid element type " + i);
                    }
                    long j7 = defaultEbmlReader.elementContentSize;
                    if (j7 != 4 && j7 != 8) {
                        throw ParserException.createForMalformedContainer(null, "Invalid float size: " + defaultEbmlReader.elementContentSize);
                    }
                    DrawResult drawResult4 = defaultEbmlReader.processor;
                    int i48 = defaultEbmlReader.elementId;
                    int i49 = (int) j7;
                    double intBitsToFloat = i49 == 4 ? Float.intBitsToFloat((int) r13) : Double.longBitsToDouble(defaultEbmlReader.readInteger((DefaultExtractorInput) extractorInput, i49));
                    MatroskaExtractor matroskaExtractor4 = (MatroskaExtractor) drawResult4.block;
                    if (i48 == 181) {
                        matroskaExtractor4.assertInTrackEntry(i48);
                        matroskaExtractor4.currentTrack.sampleRate = (int) intBitsToFloat;
                    } else if (i48 != 17545) {
                        switch (i48) {
                            case 21969:
                                matroskaExtractor4.assertInTrackEntry(i48);
                                matroskaExtractor4.currentTrack.primaryRChromaticityX = (float) intBitsToFloat;
                                break;
                            case 21970:
                                matroskaExtractor4.assertInTrackEntry(i48);
                                matroskaExtractor4.currentTrack.primaryRChromaticityY = (float) intBitsToFloat;
                                break;
                            case 21971:
                                matroskaExtractor4.assertInTrackEntry(i48);
                                matroskaExtractor4.currentTrack.primaryGChromaticityX = (float) intBitsToFloat;
                                break;
                            case 21972:
                                matroskaExtractor4.assertInTrackEntry(i48);
                                matroskaExtractor4.currentTrack.primaryGChromaticityY = (float) intBitsToFloat;
                                break;
                            case 21973:
                                matroskaExtractor4.assertInTrackEntry(i48);
                                matroskaExtractor4.currentTrack.primaryBChromaticityX = (float) intBitsToFloat;
                                break;
                            case 21974:
                                matroskaExtractor4.assertInTrackEntry(i48);
                                matroskaExtractor4.currentTrack.primaryBChromaticityY = (float) intBitsToFloat;
                                break;
                            case 21975:
                                matroskaExtractor4.assertInTrackEntry(i48);
                                matroskaExtractor4.currentTrack.whitePointChromaticityX = (float) intBitsToFloat;
                                break;
                            case 21976:
                                matroskaExtractor4.assertInTrackEntry(i48);
                                matroskaExtractor4.currentTrack.whitePointChromaticityY = (float) intBitsToFloat;
                                break;
                            case 21977:
                                matroskaExtractor4.assertInTrackEntry(i48);
                                matroskaExtractor4.currentTrack.maxMasteringLuminance = (float) intBitsToFloat;
                                break;
                            case 21978:
                                matroskaExtractor4.assertInTrackEntry(i48);
                                matroskaExtractor4.currentTrack.minMasteringLuminance = (float) intBitsToFloat;
                                break;
                            default:
                                switch (i48) {
                                    case 30323:
                                        matroskaExtractor4.assertInTrackEntry(i48);
                                        matroskaExtractor4.currentTrack.projectionPoseYaw = (float) intBitsToFloat;
                                        break;
                                    case 30324:
                                        matroskaExtractor4.assertInTrackEntry(i48);
                                        matroskaExtractor4.currentTrack.projectionPosePitch = (float) intBitsToFloat;
                                        break;
                                    case 30325:
                                        matroskaExtractor4.assertInTrackEntry(i48);
                                        matroskaExtractor4.currentTrack.projectionPoseRoll = (float) intBitsToFloat;
                                        break;
                                    default:
                                        matroskaExtractor4.getClass();
                                        break;
                                }
                        }
                    } else {
                        matroskaExtractor4.durationTimecode = (long) intBitsToFloat;
                    }
                    defaultEbmlReader.elementState = 0;
                }
            }
            if (z2) {
                long j8 = ((DefaultExtractorInput) extractorInput).position;
                matroskaExtractor = this;
                if (matroskaExtractor.seekForCues) {
                    matroskaExtractor.seekPositionAfterBuildingCues = j8;
                    positionHolder.position = matroskaExtractor.cuesContentPosition;
                    matroskaExtractor.seekForCues = false;
                    return 1;
                }
                positionHolder2 = positionHolder;
                if (matroskaExtractor.sentSeekMap) {
                    long j9 = matroskaExtractor.seekPositionAfterBuildingCues;
                    if (j9 != -1) {
                        positionHolder2.position = j9;
                        matroskaExtractor.seekPositionAfterBuildingCues = -1L;
                        return 1;
                    }
                } else {
                    continue;
                }
            } else {
                matroskaExtractor = this;
                positionHolder2 = positionHolder;
            }
            str25 = str5;
            str19 = str4;
            str20 = str;
            str21 = str2;
            str22 = str3;
        }
        if (z2) {
            return 0;
        }
        int i50 = 0;
        while (true) {
            SparseArray sparseArray2 = matroskaExtractor.tracks;
            if (i50 >= sparseArray2.size()) {
                return -1;
            }
            Track track6 = (Track) sparseArray2.valueAt(i50);
            track6.output.getClass();
            TrueHdSampleRechunker trueHdSampleRechunker = track6.trueHdSampleRechunker;
            if (trueHdSampleRechunker != null) {
                trueHdSampleRechunker.outputPendingSampleMetadata(track6.output, track6.cryptoData);
            }
            i50++;
        }
    }

    public final void readScratch(DefaultExtractorInput defaultExtractorInput, int i) {
        ParsableByteArray parsableByteArray = this.scratch;
        if (parsableByteArray.limit >= i) {
            return;
        }
        byte[] bArr = parsableByteArray.data;
        if (bArr.length < i) {
            parsableByteArray.ensureCapacity(Math.max(bArr.length * 2, i));
        }
        byte[] bArr2 = parsableByteArray.data;
        int i2 = parsableByteArray.limit;
        defaultExtractorInput.readFully(bArr2, i2, i - i2, false);
        parsableByteArray.setLimit(i);
    }

    @Override // androidx.media3.extractor.Extractor
    public final void release() {
    }

    public final void resetWriteSampleData() {
        this.sampleBytesRead = 0;
        this.sampleBytesWritten = 0;
        this.sampleCurrentNalBytesRemaining = 0;
        this.sampleEncodingHandled = false;
        this.sampleSignalByteRead = false;
        this.samplePartitionCountRead = false;
        this.samplePartitionCount = 0;
        this.sampleSignalByte = (byte) 0;
        this.sampleInitializationVectorRead = false;
        this.sampleStrippedBytes.reset(0);
    }

    public final long scaleTimecodeToUs(long j) {
        long j2 = this.timecodeScale;
        if (j2 == -9223372036854775807L) {
            throw ParserException.createForMalformedContainer(null, "Can't scale timecode prior to timecodeScale being set.");
        }
        int i = Util.SDK_INT;
        return Util.scaleLargeValue(j, j2, 1000L, RoundingMode.DOWN);
    }

    @Override // androidx.media3.extractor.Extractor
    public final void seek(long j, long j2) {
        this.clusterTimecodeUs = -9223372036854775807L;
        this.blockState = 0;
        DefaultEbmlReader defaultEbmlReader = this.reader;
        defaultEbmlReader.elementState = 0;
        defaultEbmlReader.masterElementsStack.clear();
        VarintReader varintReader = defaultEbmlReader.varintReader;
        varintReader.state = 0;
        varintReader.length = 0;
        VarintReader varintReader2 = this.varintReader;
        varintReader2.state = 0;
        varintReader2.length = 0;
        resetWriteSampleData();
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.tracks;
            if (i >= sparseArray.size()) {
                return;
            }
            TrueHdSampleRechunker trueHdSampleRechunker = ((Track) sparseArray.valueAt(i)).trueHdSampleRechunker;
            if (trueHdSampleRechunker != null) {
                trueHdSampleRechunker.foundSyncframe = false;
                trueHdSampleRechunker.chunkSampleCount = 0;
            }
            i++;
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean sniff(ExtractorInput extractorInput) {
        RealWeakMemoryCache realWeakMemoryCache = new RealWeakMemoryCache(5);
        DefaultExtractorInput defaultExtractorInput = (DefaultExtractorInput) extractorInput;
        long j = defaultExtractorInput.streamLength;
        long j2 = 1024;
        if (j != -1 && j <= 1024) {
            j2 = j;
        }
        int i = (int) j2;
        ParsableByteArray parsableByteArray = (ParsableByteArray) realWeakMemoryCache.cache;
        defaultExtractorInput.peekFully(parsableByteArray.data, 0, 4, false);
        realWeakMemoryCache.operationsSinceCleanUp = 4;
        for (long readUnsignedInt = parsableByteArray.readUnsignedInt(); readUnsignedInt != 440786851; readUnsignedInt = ((readUnsignedInt << 8) & (-256)) | (parsableByteArray.data[0] & 255)) {
            int i2 = realWeakMemoryCache.operationsSinceCleanUp + 1;
            realWeakMemoryCache.operationsSinceCleanUp = i2;
            if (i2 == i) {
                return false;
            }
            defaultExtractorInput.peekFully(parsableByteArray.data, 0, 1, false);
        }
        long readUint = realWeakMemoryCache.readUint(defaultExtractorInput);
        long j3 = realWeakMemoryCache.operationsSinceCleanUp;
        if (readUint == Long.MIN_VALUE) {
            return false;
        }
        if (j != -1 && j3 + readUint >= j) {
            return false;
        }
        while (true) {
            long j4 = realWeakMemoryCache.operationsSinceCleanUp;
            long j5 = j3 + readUint;
            if (j4 >= j5) {
                return j4 == j5;
            }
            if (realWeakMemoryCache.readUint(defaultExtractorInput) == Long.MIN_VALUE) {
                return false;
            }
            long readUint2 = realWeakMemoryCache.readUint(defaultExtractorInput);
            if (readUint2 < 0 || readUint2 > 2147483647L) {
                return false;
            }
            if (readUint2 != 0) {
                int i3 = (int) readUint2;
                defaultExtractorInput.advancePeekPosition(i3, false);
                realWeakMemoryCache.operationsSinceCleanUp += i3;
            }
        }
    }

    public final int writeSampleData(DefaultExtractorInput defaultExtractorInput, Track track, int i, boolean z) {
        int sampleData;
        int sampleData2;
        int i2;
        if ("S_TEXT/UTF8".equals(track.codecId)) {
            writeSubtitleSampleData(defaultExtractorInput, SUBRIP_PREFIX, i);
            int i3 = this.sampleBytesWritten;
            resetWriteSampleData();
            return i3;
        }
        if ("S_TEXT/ASS".equals(track.codecId)) {
            writeSubtitleSampleData(defaultExtractorInput, SSA_PREFIX, i);
            int i4 = this.sampleBytesWritten;
            resetWriteSampleData();
            return i4;
        }
        if ("S_TEXT/WEBVTT".equals(track.codecId)) {
            writeSubtitleSampleData(defaultExtractorInput, VTT_PREFIX, i);
            int i5 = this.sampleBytesWritten;
            resetWriteSampleData();
            return i5;
        }
        TrackOutput trackOutput = track.output;
        boolean z2 = this.sampleEncodingHandled;
        ParsableByteArray parsableByteArray = this.sampleStrippedBytes;
        if (!z2) {
            boolean z3 = track.hasContentEncryption;
            ParsableByteArray parsableByteArray2 = this.scratch;
            if (z3) {
                this.blockFlags &= -1073741825;
                if (!this.sampleSignalByteRead) {
                    defaultExtractorInput.readFully(parsableByteArray2.data, 0, 1, false);
                    this.sampleBytesRead++;
                    byte b = parsableByteArray2.data[0];
                    if ((b & 128) == 128) {
                        throw ParserException.createForMalformedContainer(null, "Extension bit is set in signal byte");
                    }
                    this.sampleSignalByte = b;
                    this.sampleSignalByteRead = true;
                }
                byte b2 = this.sampleSignalByte;
                if ((b2 & 1) == 1) {
                    boolean z4 = (b2 & 2) == 2;
                    this.blockFlags |= 1073741824;
                    if (!this.sampleInitializationVectorRead) {
                        ParsableByteArray parsableByteArray3 = this.encryptionInitializationVector;
                        defaultExtractorInput.readFully(parsableByteArray3.data, 0, 8, false);
                        this.sampleBytesRead += 8;
                        this.sampleInitializationVectorRead = true;
                        parsableByteArray2.data[0] = (byte) ((z4 ? 128 : 0) | 8);
                        parsableByteArray2.setPosition(0);
                        trackOutput.sampleData(parsableByteArray2, 1, 1);
                        this.sampleBytesWritten++;
                        parsableByteArray3.setPosition(0);
                        trackOutput.sampleData(parsableByteArray3, 8, 1);
                        this.sampleBytesWritten += 8;
                    }
                    if (z4) {
                        if (!this.samplePartitionCountRead) {
                            defaultExtractorInput.readFully(parsableByteArray2.data, 0, 1, false);
                            this.sampleBytesRead++;
                            parsableByteArray2.setPosition(0);
                            this.samplePartitionCount = parsableByteArray2.readUnsignedByte();
                            this.samplePartitionCountRead = true;
                        }
                        int i6 = this.samplePartitionCount * 4;
                        parsableByteArray2.reset(i6);
                        defaultExtractorInput.readFully(parsableByteArray2.data, 0, i6, false);
                        this.sampleBytesRead += i6;
                        short s = (short) ((this.samplePartitionCount / 2) + 1);
                        int i7 = (s * 6) + 2;
                        ByteBuffer byteBuffer = this.encryptionSubsampleDataBuffer;
                        if (byteBuffer == null || byteBuffer.capacity() < i7) {
                            this.encryptionSubsampleDataBuffer = ByteBuffer.allocate(i7);
                        }
                        this.encryptionSubsampleDataBuffer.position(0);
                        this.encryptionSubsampleDataBuffer.putShort(s);
                        int i8 = 0;
                        int i9 = 0;
                        while (true) {
                            i2 = this.samplePartitionCount;
                            if (i8 >= i2) {
                                break;
                            }
                            int readUnsignedIntToInt = parsableByteArray2.readUnsignedIntToInt();
                            if (i8 % 2 == 0) {
                                this.encryptionSubsampleDataBuffer.putShort((short) (readUnsignedIntToInt - i9));
                            } else {
                                this.encryptionSubsampleDataBuffer.putInt(readUnsignedIntToInt - i9);
                            }
                            i8++;
                            i9 = readUnsignedIntToInt;
                        }
                        int i10 = (i - this.sampleBytesRead) - i9;
                        if (i2 % 2 == 1) {
                            this.encryptionSubsampleDataBuffer.putInt(i10);
                        } else {
                            this.encryptionSubsampleDataBuffer.putShort((short) i10);
                            this.encryptionSubsampleDataBuffer.putInt(0);
                        }
                        byte[] array = this.encryptionSubsampleDataBuffer.array();
                        ParsableByteArray parsableByteArray4 = this.encryptionSubsampleData;
                        parsableByteArray4.reset(i7, array);
                        trackOutput.sampleData(parsableByteArray4, i7, 1);
                        this.sampleBytesWritten += i7;
                    }
                }
            } else {
                byte[] bArr = track.sampleStrippedBytes;
                if (bArr != null) {
                    parsableByteArray.reset(bArr.length, bArr);
                }
            }
            if ("A_OPUS".equals(track.codecId) ? z : track.maxBlockAdditionId > 0) {
                this.blockFlags |= 268435456;
                this.supplementalData.reset(0);
                int i11 = (parsableByteArray.limit + i) - this.sampleBytesRead;
                parsableByteArray2.reset(4);
                byte[] bArr2 = parsableByteArray2.data;
                bArr2[0] = (byte) ((i11 >> 24) & 255);
                bArr2[1] = (byte) ((i11 >> 16) & 255);
                bArr2[2] = (byte) ((i11 >> 8) & 255);
                bArr2[3] = (byte) (i11 & 255);
                trackOutput.sampleData(parsableByteArray2, 4, 2);
                this.sampleBytesWritten += 4;
            }
            this.sampleEncodingHandled = true;
        }
        int i12 = i + parsableByteArray.limit;
        if (!"V_MPEG4/ISO/AVC".equals(track.codecId) && !"V_MPEGH/ISO/HEVC".equals(track.codecId)) {
            if (track.trueHdSampleRechunker != null) {
                Log.checkState(parsableByteArray.limit == 0);
                track.trueHdSampleRechunker.startSample(defaultExtractorInput);
            }
            while (true) {
                int i13 = this.sampleBytesRead;
                if (i13 >= i12) {
                    break;
                }
                int i14 = i12 - i13;
                int bytesLeft = parsableByteArray.bytesLeft();
                if (bytesLeft > 0) {
                    sampleData2 = Math.min(i14, bytesLeft);
                    trackOutput.sampleData(parsableByteArray, sampleData2, 0);
                } else {
                    sampleData2 = trackOutput.sampleData((DataReader) defaultExtractorInput, i14, false);
                }
                this.sampleBytesRead += sampleData2;
                this.sampleBytesWritten += sampleData2;
            }
        } else {
            ParsableByteArray parsableByteArray5 = this.nalLength;
            byte[] bArr3 = parsableByteArray5.data;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i15 = track.nalUnitLengthFieldLength;
            int i16 = 4 - i15;
            while (this.sampleBytesRead < i12) {
                int i17 = this.sampleCurrentNalBytesRemaining;
                if (i17 == 0) {
                    int min = Math.min(i15, parsableByteArray.bytesLeft());
                    defaultExtractorInput.readFully(bArr3, i16 + min, i15 - min, false);
                    if (min > 0) {
                        parsableByteArray.readBytes(bArr3, i16, min);
                    }
                    this.sampleBytesRead += i15;
                    parsableByteArray5.setPosition(0);
                    this.sampleCurrentNalBytesRemaining = parsableByteArray5.readUnsignedIntToInt();
                    ParsableByteArray parsableByteArray6 = this.nalStartCode;
                    parsableByteArray6.setPosition(0);
                    trackOutput.sampleData(parsableByteArray6, 4, 0);
                    this.sampleBytesWritten += 4;
                } else {
                    int bytesLeft2 = parsableByteArray.bytesLeft();
                    if (bytesLeft2 > 0) {
                        sampleData = Math.min(i17, bytesLeft2);
                        trackOutput.sampleData(parsableByteArray, sampleData, 0);
                    } else {
                        sampleData = trackOutput.sampleData((DataReader) defaultExtractorInput, i17, false);
                    }
                    this.sampleBytesRead += sampleData;
                    this.sampleBytesWritten += sampleData;
                    this.sampleCurrentNalBytesRemaining -= sampleData;
                }
            }
        }
        if ("A_VORBIS".equals(track.codecId)) {
            ParsableByteArray parsableByteArray7 = this.vorbisNumPageSamples;
            parsableByteArray7.setPosition(0);
            trackOutput.sampleData(parsableByteArray7, 4, 0);
            this.sampleBytesWritten += 4;
        }
        int i18 = this.sampleBytesWritten;
        resetWriteSampleData();
        return i18;
    }

    public final void writeSubtitleSampleData(DefaultExtractorInput defaultExtractorInput, byte[] bArr, int i) {
        int length = bArr.length + i;
        ParsableByteArray parsableByteArray = this.subtitleSample;
        byte[] bArr2 = parsableByteArray.data;
        if (bArr2.length < length) {
            byte[] copyOf = Arrays.copyOf(bArr, length + i);
            parsableByteArray.reset(copyOf.length, copyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        defaultExtractorInput.readFully(parsableByteArray.data, bArr.length, i, false);
        parsableByteArray.setPosition(0);
        parsableByteArray.setLimit(length);
    }
}
