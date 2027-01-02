package androidx.media3.extractor.mp4;

import android.util.Pair;
import android.util.SparseArray;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.container.Mp4Box$ContainerBox;
import androidx.media3.container.Mp4Box$LeafBox;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.container.ReorderingSeiMessageQueue;
import androidx.media3.extractor.ChunkIndex;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.GaplessInfoHolder;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SniffFailure;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.text.SubtitleParser;
import coil.ImageLoader$Builder;
import coil.memory.RealStrongMemoryCache;
import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class FragmentedMp4Extractor implements Extractor {
    public static final Format EMSG_FORMAT;
    public static final byte[] PIFF_SAMPLE_ENCRYPTION_BOX_EXTENDED_TYPE = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public ParsableByteArray atomData;
    public final ParsableByteArray atomHeader;
    public int atomHeaderBytesRead;
    public long atomSize;
    public int atomType;
    public TrackOutput[] ceaTrackOutputs;
    public final List closedCaptionFormats;
    public final ArrayDeque containerAtoms;
    public TrackBundle currentTrackBundle;
    public long durationUs;
    public TrackOutput[] emsgTrackOutputs;
    public long endOfMdatPosition;
    public final RealStrongMemoryCache eventMessageEncoder;
    public ExtractorOutput extractorOutput;
    public final int flags;
    public boolean haveOutputSeekMap;
    public boolean isSampleDependedOn;
    public RegularImmutableList lastSniffFailures;
    public final ParsableByteArray nalBuffer;
    public final ParsableByteArray nalPrefix;
    public final ParsableByteArray nalStartCode;
    public int parserState;
    public int pendingMetadataSampleBytes;
    public final ArrayDeque pendingMetadataSampleInfos;
    public long pendingSeekTimeUs;
    public boolean processSeiNalUnitPayload;
    public final ReorderingSeiMessageQueue reorderingSeiMessageQueue;
    public int sampleBytesWritten;
    public int sampleCurrentNalBytesRemaining;
    public int sampleSize;
    public final ParsableByteArray scratch;
    public final byte[] scratchBytes;
    public long segmentIndexEarliestPresentationTimeUs;
    public final SubtitleParser.Factory subtitleParserFactory;
    public final SparseArray trackBundles;

    public final class MetadataSampleInfo {
        public final boolean sampleTimeIsRelative;
        public final long sampleTimeUs;
        public final int size;

        public MetadataSampleInfo(int i, long j, boolean z) {
            this.sampleTimeUs = j;
            this.sampleTimeIsRelative = z;
            this.size = i;
        }
    }

    public final class TrackBundle {
        public int currentSampleInTrackRun;
        public int currentSampleIndex;
        public int currentTrackRunIndex;
        public boolean currentlyInFragment;
        public DefaultSampleValues defaultSampleValues;
        public int firstSampleToOutputIndex;
        public TrackSampleTable moovSampleTable;
        public final TrackOutput output;
        public final TrackFragment fragment = new TrackFragment();
        public final ParsableByteArray scratch = new ParsableByteArray();
        public final ParsableByteArray encryptionSignalByte = new ParsableByteArray(1);
        public final ParsableByteArray defaultInitializationVector = new ParsableByteArray();

        public TrackBundle(TrackOutput trackOutput, TrackSampleTable trackSampleTable, DefaultSampleValues defaultSampleValues) {
            this.output = trackOutput;
            this.moovSampleTable = trackSampleTable;
            this.defaultSampleValues = defaultSampleValues;
            this.moovSampleTable = trackSampleTable;
            this.defaultSampleValues = defaultSampleValues;
            trackOutput.format(trackSampleTable.track.format);
            resetFragmentInfo();
        }

        public final int getCurrentSampleFlags() {
            int i = !this.currentlyInFragment ? this.moovSampleTable.flags[this.currentSampleIndex] : this.fragment.sampleIsSyncFrameTable[this.currentSampleIndex] ? 1 : 0;
            return getEncryptionBoxIfEncrypted() != null ? i | 1073741824 : i;
        }

        public final TrackEncryptionBox getEncryptionBoxIfEncrypted() {
            if (!this.currentlyInFragment) {
                return null;
            }
            TrackFragment trackFragment = this.fragment;
            DefaultSampleValues defaultSampleValues = trackFragment.header;
            int i = Util.SDK_INT;
            int i2 = defaultSampleValues.sampleDescriptionIndex;
            TrackEncryptionBox trackEncryptionBox = trackFragment.trackEncryptionBox;
            if (trackEncryptionBox == null) {
                trackEncryptionBox = this.moovSampleTable.track.sampleDescriptionEncryptionBoxes[i2];
            }
            if (trackEncryptionBox == null || !trackEncryptionBox.isEncrypted) {
                return null;
            }
            return trackEncryptionBox;
        }

        public final boolean next() {
            this.currentSampleIndex++;
            if (!this.currentlyInFragment) {
                return false;
            }
            int i = this.currentSampleInTrackRun + 1;
            this.currentSampleInTrackRun = i;
            int[] iArr = this.fragment.trunLength;
            int i2 = this.currentTrackRunIndex;
            if (i != iArr[i2]) {
                return true;
            }
            this.currentTrackRunIndex = i2 + 1;
            this.currentSampleInTrackRun = 0;
            return false;
        }

        public final int outputSampleEncryptionData(int i, int i2) {
            ParsableByteArray parsableByteArray;
            TrackEncryptionBox encryptionBoxIfEncrypted = getEncryptionBoxIfEncrypted();
            if (encryptionBoxIfEncrypted == null) {
                return 0;
            }
            TrackFragment trackFragment = this.fragment;
            int i3 = encryptionBoxIfEncrypted.perSampleIvSize;
            if (i3 != 0) {
                parsableByteArray = trackFragment.sampleEncryptionData;
            } else {
                int i4 = Util.SDK_INT;
                byte[] bArr = encryptionBoxIfEncrypted.defaultInitializationVector;
                int length = bArr.length;
                ParsableByteArray parsableByteArray2 = this.defaultInitializationVector;
                parsableByteArray2.reset(length, bArr);
                i3 = bArr.length;
                parsableByteArray = parsableByteArray2;
            }
            boolean z = trackFragment.definesEncryptionData && trackFragment.sampleHasSubsampleEncryptionTable[this.currentSampleIndex];
            boolean z2 = z || i2 != 0;
            ParsableByteArray parsableByteArray3 = this.encryptionSignalByte;
            parsableByteArray3.data[0] = (byte) ((z2 ? 128 : 0) | i3);
            parsableByteArray3.setPosition(0);
            TrackOutput trackOutput = this.output;
            trackOutput.sampleData(parsableByteArray3, 1, 1);
            trackOutput.sampleData(parsableByteArray, i3, 1);
            if (!z2) {
                return i3 + 1;
            }
            ParsableByteArray parsableByteArray4 = this.scratch;
            if (!z) {
                parsableByteArray4.reset(8);
                byte[] bArr2 = parsableByteArray4.data;
                bArr2[0] = 0;
                bArr2[1] = 1;
                bArr2[2] = (byte) 0;
                bArr2[3] = (byte) (i2 & 255);
                bArr2[4] = (byte) ((i >> 24) & 255);
                bArr2[5] = (byte) ((i >> 16) & 255);
                bArr2[6] = (byte) ((i >> 8) & 255);
                bArr2[7] = (byte) (i & 255);
                trackOutput.sampleData(parsableByteArray4, 8, 1);
                return i3 + 9;
            }
            ParsableByteArray parsableByteArray5 = trackFragment.sampleEncryptionData;
            int readUnsignedShort = parsableByteArray5.readUnsignedShort();
            parsableByteArray5.skipBytes(-2);
            int i5 = (readUnsignedShort * 6) + 2;
            if (i2 != 0) {
                parsableByteArray4.reset(i5);
                byte[] bArr3 = parsableByteArray4.data;
                parsableByteArray5.readBytes(bArr3, 0, i5);
                int i6 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
                bArr3[2] = (byte) ((i6 >> 8) & 255);
                bArr3[3] = (byte) (i6 & 255);
            } else {
                parsableByteArray4 = parsableByteArray5;
            }
            trackOutput.sampleData(parsableByteArray4, i5, 1);
            return i3 + 1 + i5;
        }

        public final void resetFragmentInfo() {
            TrackFragment trackFragment = this.fragment;
            trackFragment.trunCount = 0;
            trackFragment.nextFragmentDecodeTime = 0L;
            trackFragment.nextFragmentDecodeTimeIncludesMoov = false;
            trackFragment.definesEncryptionData = false;
            trackFragment.sampleEncryptionDataNeedsFill = false;
            trackFragment.trackEncryptionBox = null;
            this.currentSampleIndex = 0;
            this.currentTrackRunIndex = 0;
            this.currentSampleInTrackRun = 0;
            this.firstSampleToOutputIndex = 0;
            this.currentlyInFragment = false;
        }
    }

    static {
        Format.Builder builder = new Format.Builder();
        builder.sampleMimeType = MimeTypes.normalizeMimeType("application/x-emsg");
        EMSG_FORMAT = new Format(builder);
    }

    public FragmentedMp4Extractor(SubtitleParser.Factory factory, int i) {
        ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
        RegularImmutableList regularImmutableList = RegularImmutableList.EMPTY;
        this.subtitleParserFactory = factory;
        this.flags = i;
        this.closedCaptionFormats = Collections.unmodifiableList(regularImmutableList);
        this.eventMessageEncoder = new RealStrongMemoryCache(7, (byte) 0);
        this.atomHeader = new ParsableByteArray(16);
        this.nalStartCode = new ParsableByteArray(NalUnitUtil.NAL_START_CODE);
        this.nalPrefix = new ParsableByteArray(5);
        this.nalBuffer = new ParsableByteArray();
        byte[] bArr = new byte[16];
        this.scratchBytes = bArr;
        this.scratch = new ParsableByteArray(bArr);
        this.containerAtoms = new ArrayDeque();
        this.pendingMetadataSampleInfos = new ArrayDeque();
        this.trackBundles = new SparseArray();
        this.lastSniffFailures = regularImmutableList;
        this.durationUs = -9223372036854775807L;
        this.pendingSeekTimeUs = -9223372036854775807L;
        this.segmentIndexEarliestPresentationTimeUs = -9223372036854775807L;
        this.extractorOutput = ExtractorOutput.PLACEHOLDER;
        this.emsgTrackOutputs = new TrackOutput[0];
        this.ceaTrackOutputs = new TrackOutput[0];
        this.reorderingSeiMessageQueue = new ReorderingSeiMessageQueue(new FragmentedMp4Extractor$$ExternalSyntheticLambda0(this));
    }

    public static DrmInitData getDrmInitDataFromAtoms(ArrayList arrayList) {
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i = 0; i < size; i++) {
            Mp4Box$LeafBox mp4Box$LeafBox = (Mp4Box$LeafBox) arrayList.get(i);
            if (mp4Box$LeafBox.flags == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = mp4Box$LeafBox.data.data;
                Splitter parsePsshAtom = Sniffer.parsePsshAtom(bArr);
                UUID uuid = parsePsshAtom == null ? null : (UUID) parsePsshAtom.trimmer;
                if (uuid == null) {
                    Log.w("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new DrmInitData.SchemeData(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new DrmInitData(null, false, (DrmInitData.SchemeData[]) arrayList2.toArray(new DrmInitData.SchemeData[0]));
    }

    public static void parseSenc(ParsableByteArray parsableByteArray, int i, TrackFragment trackFragment) {
        parsableByteArray.setPosition(i + 8);
        int readInt = parsableByteArray.readInt();
        byte[] bArr = BoxParser.opusMagic;
        if ((readInt & 1) != 0) {
            throw ParserException.createForUnsupportedContainerFeature("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (readInt & 2) != 0;
        int readUnsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
        if (readUnsignedIntToInt == 0) {
            Arrays.fill(trackFragment.sampleHasSubsampleEncryptionTable, 0, trackFragment.sampleCount, false);
            return;
        }
        if (readUnsignedIntToInt != trackFragment.sampleCount) {
            StringBuilder m16m = Scale$$ExternalSyntheticOutline0.m16m(readUnsignedIntToInt, "Senc sample count ", " is different from fragment sample count");
            m16m.append(trackFragment.sampleCount);
            throw ParserException.createForMalformedContainer(null, m16m.toString());
        }
        Arrays.fill(trackFragment.sampleHasSubsampleEncryptionTable, 0, readUnsignedIntToInt, z);
        int bytesLeft = parsableByteArray.bytesLeft();
        ParsableByteArray parsableByteArray2 = trackFragment.sampleEncryptionData;
        parsableByteArray2.reset(bytesLeft);
        trackFragment.definesEncryptionData = true;
        trackFragment.sampleEncryptionDataNeedsFill = true;
        parsableByteArray.readBytes(parsableByteArray2.data, 0, parsableByteArray2.limit);
        parsableByteArray2.setPosition(0);
        trackFragment.sampleEncryptionDataNeedsFill = false;
    }

    @Override // androidx.media3.extractor.Extractor
    public final List getSniffFailureDetails() {
        return this.lastSniffFailures;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void init(ExtractorOutput extractorOutput) {
        int i;
        int i2 = this.flags;
        if ((i2 & 32) == 0) {
            extractorOutput = new ImageLoader$Builder(extractorOutput, this.subtitleParserFactory);
        }
        this.extractorOutput = extractorOutput;
        int i3 = 0;
        this.parserState = 0;
        this.atomHeaderBytesRead = 0;
        TrackOutput[] trackOutputArr = new TrackOutput[2];
        this.emsgTrackOutputs = trackOutputArr;
        int i4 = 100;
        if ((i2 & 4) != 0) {
            trackOutputArr[0] = extractorOutput.track(100, 5);
            i = 1;
            i4 = 101;
        } else {
            i = 0;
        }
        TrackOutput[] trackOutputArr2 = (TrackOutput[]) Util.nullSafeArrayCopy(i, this.emsgTrackOutputs);
        this.emsgTrackOutputs = trackOutputArr2;
        for (TrackOutput trackOutput : trackOutputArr2) {
            trackOutput.format(EMSG_FORMAT);
        }
        List list = this.closedCaptionFormats;
        this.ceaTrackOutputs = new TrackOutput[list.size()];
        while (i3 < this.ceaTrackOutputs.length) {
            TrackOutput track = this.extractorOutput.track(i4, 3);
            track.format((Format) list.get(i3));
            this.ceaTrackOutputs[i3] = track;
            i3++;
            i4++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:185:0x0393, code lost:
    
        if ((r0 + androidx.media3.common.util.Util.scaleLargeValue(r6[0], 1000000, r14.timescale, r44)) >= r14.durationUs) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:0x07c7, code lost:
    
        r5 = r0;
        r5.parserState = 0;
        r5.atomHeaderBytesRead = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x07cd, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void processAtomEnded$1(long j) {
        FragmentedMp4Extractor fragmentedMp4Extractor;
        int i;
        SparseArray sparseArray;
        ArrayList arrayList;
        int i2;
        int i3;
        ArrayList arrayList2;
        int i4;
        FragmentedMp4Extractor fragmentedMp4Extractor2;
        int i5;
        int i6;
        boolean z;
        SparseArray sparseArray2;
        int i7;
        int i8;
        int i9;
        Mp4Box$ContainerBox mp4Box$ContainerBox;
        ArrayList arrayList3;
        int i10;
        TrackBundle trackBundle;
        TrackFragment trackFragment;
        TrackBundle trackBundle2;
        int i11;
        boolean z2;
        boolean z3;
        boolean z4;
        int i12;
        int i13;
        boolean z5;
        boolean z6;
        int i14;
        DefaultSampleValues defaultSampleValues;
        boolean z7;
        int i15;
        boolean z8;
        TrackBundle trackBundle3;
        Track track;
        long[] jArr;
        int i16;
        DefaultSampleValues defaultSampleValues2;
        DefaultSampleValues defaultSampleValues3;
        ArrayList arrayList4;
        FragmentedMp4Extractor fragmentedMp4Extractor3 = this;
        int i17 = 1;
        while (true) {
            ArrayDeque arrayDeque = fragmentedMp4Extractor3.containerAtoms;
            if (arrayDeque.isEmpty() || ((Mp4Box$ContainerBox) arrayDeque.peek()).endPosition != j) {
                break;
            }
            Mp4Box$ContainerBox mp4Box$ContainerBox2 = (Mp4Box$ContainerBox) arrayDeque.pop();
            int i18 = mp4Box$ContainerBox2.flags;
            SparseArray sparseArray3 = fragmentedMp4Extractor3.trackBundles;
            ArrayList arrayList5 = mp4Box$ContainerBox2.leafChildren;
            int i19 = fragmentedMp4Extractor3.flags;
            int i20 = 12;
            if (i18 == 1836019574) {
                DrmInitData drmInitDataFromAtoms = getDrmInitDataFromAtoms(arrayList5);
                Mp4Box$ContainerBox containerBoxOfType = mp4Box$ContainerBox2.getContainerBoxOfType(1836475768);
                containerBoxOfType.getClass();
                SparseArray sparseArray4 = new SparseArray();
                ArrayList arrayList6 = containerBoxOfType.leafChildren;
                int size = arrayList6.size();
                long j2 = -9223372036854775807L;
                int i21 = 0;
                while (i21 < size) {
                    Mp4Box$LeafBox mp4Box$LeafBox = (Mp4Box$LeafBox) arrayList6.get(i21);
                    int i22 = mp4Box$LeafBox.flags;
                    ParsableByteArray parsableByteArray = mp4Box$LeafBox.data;
                    if (i22 == 1953654136) {
                        parsableByteArray.setPosition(i20);
                        arrayList4 = arrayList6;
                        Pair create = Pair.create(Integer.valueOf(parsableByteArray.readInt()), new DefaultSampleValues(parsableByteArray.readInt() - i17, parsableByteArray.readInt(), parsableByteArray.readInt(), parsableByteArray.readInt()));
                        sparseArray4.put(((Integer) create.first).intValue(), (DefaultSampleValues) create.second);
                    } else {
                        arrayList4 = arrayList6;
                        if (i22 == 1835362404) {
                            parsableByteArray.setPosition(8);
                            j2 = BoxParser.parseFullBoxVersion(parsableByteArray.readInt()) == 0 ? parsableByteArray.readUnsignedInt() : parsableByteArray.readUnsignedLongToLong();
                        }
                    }
                    i21++;
                    i17 = 1;
                    arrayList6 = arrayList4;
                    i20 = 12;
                }
                ArrayList parseTraks = BoxParser.parseTraks(mp4Box$ContainerBox2, new GaplessInfoHolder(), j2, drmInitDataFromAtoms, (i19 & 16) != 0, false, new FragmentedMp4Extractor$$ExternalSyntheticLambda0(fragmentedMp4Extractor3));
                int size2 = parseTraks.size();
                if (sparseArray3.size() == 0) {
                    for (int i23 = 0; i23 < size2; i23++) {
                        TrackSampleTable trackSampleTable = (TrackSampleTable) parseTraks.get(i23);
                        Track track2 = trackSampleTable.track;
                        TrackOutput track3 = fragmentedMp4Extractor3.extractorOutput.track(i23, track2.type);
                        int size3 = sparseArray4.size();
                        int i24 = track2.id;
                        if (size3 == 1) {
                            defaultSampleValues3 = (DefaultSampleValues) sparseArray4.valueAt(0);
                        } else {
                            defaultSampleValues3 = (DefaultSampleValues) sparseArray4.get(i24);
                            defaultSampleValues3.getClass();
                        }
                        sparseArray3.put(i24, new TrackBundle(track3, trackSampleTable, defaultSampleValues3));
                        fragmentedMp4Extractor3.durationUs = Math.max(fragmentedMp4Extractor3.durationUs, track2.durationUs);
                    }
                    fragmentedMp4Extractor3.extractorOutput.endTracks();
                } else {
                    Log.checkState(sparseArray3.size() == size2);
                    for (int i25 = 0; i25 < size2; i25++) {
                        TrackSampleTable trackSampleTable2 = (TrackSampleTable) parseTraks.get(i25);
                        Track track4 = trackSampleTable2.track;
                        TrackBundle trackBundle4 = (TrackBundle) sparseArray3.get(track4.id);
                        if (sparseArray4.size() == 1) {
                            defaultSampleValues2 = (DefaultSampleValues) sparseArray4.valueAt(0);
                        } else {
                            defaultSampleValues2 = (DefaultSampleValues) sparseArray4.get(track4.id);
                            defaultSampleValues2.getClass();
                        }
                        trackBundle4.moovSampleTable = trackSampleTable2;
                        trackBundle4.defaultSampleValues = defaultSampleValues2;
                        trackBundle4.output.format(trackSampleTable2.track.format);
                        trackBundle4.resetFragmentInfo();
                    }
                }
                fragmentedMp4Extractor = fragmentedMp4Extractor3;
                i = 1;
            } else {
                SparseArray sparseArray5 = sparseArray3;
                if (i18 == 1836019558) {
                    ArrayList arrayList7 = mp4Box$ContainerBox2.containerChildren;
                    int size4 = arrayList7.size();
                    int i26 = 0;
                    while (i26 < size4) {
                        Mp4Box$ContainerBox mp4Box$ContainerBox3 = (Mp4Box$ContainerBox) arrayList7.get(i26);
                        if (mp4Box$ContainerBox3.flags == 1953653094) {
                            Mp4Box$LeafBox leafBoxOfType = mp4Box$ContainerBox3.getLeafBoxOfType(1952868452);
                            leafBoxOfType.getClass();
                            ParsableByteArray parsableByteArray2 = leafBoxOfType.data;
                            parsableByteArray2.setPosition(8);
                            int readInt = parsableByteArray2.readInt();
                            byte[] bArr = BoxParser.opusMagic;
                            TrackBundle trackBundle5 = (TrackBundle) sparseArray5.get(parsableByteArray2.readInt());
                            if (trackBundle5 == null) {
                                trackBundle5 = null;
                            } else {
                                int i27 = readInt & 1;
                                TrackFragment trackFragment2 = trackBundle5.fragment;
                                if (i27 != 0) {
                                    long readUnsignedLongToLong = parsableByteArray2.readUnsignedLongToLong();
                                    trackFragment2.dataPosition = readUnsignedLongToLong;
                                    trackFragment2.auxiliaryDataPosition = readUnsignedLongToLong;
                                }
                                DefaultSampleValues defaultSampleValues4 = trackBundle5.defaultSampleValues;
                                trackFragment2.header = new DefaultSampleValues((readInt & 2) != 0 ? parsableByteArray2.readInt() - 1 : defaultSampleValues4.sampleDescriptionIndex, (readInt & 8) != 0 ? parsableByteArray2.readInt() : defaultSampleValues4.duration, (readInt & 16) != 0 ? parsableByteArray2.readInt() : defaultSampleValues4.size, (readInt & 32) != 0 ? parsableByteArray2.readInt() : defaultSampleValues4.flags);
                            }
                            if (trackBundle5 != null) {
                                TrackFragment trackFragment3 = trackBundle5.fragment;
                                long j3 = trackFragment3.nextFragmentDecodeTime;
                                boolean z9 = trackFragment3.nextFragmentDecodeTimeIncludesMoov;
                                trackBundle5.resetFragmentInfo();
                                trackBundle5.currentlyInFragment = true;
                                Mp4Box$LeafBox leafBoxOfType2 = mp4Box$ContainerBox3.getLeafBoxOfType(1952867444);
                                if (leafBoxOfType2 == null || (i19 & 2) != 0) {
                                    trackFragment3.nextFragmentDecodeTime = j3;
                                    trackFragment3.nextFragmentDecodeTimeIncludesMoov = z9;
                                } else {
                                    ParsableByteArray parsableByteArray3 = leafBoxOfType2.data;
                                    parsableByteArray3.setPosition(8);
                                    trackFragment3.nextFragmentDecodeTime = BoxParser.parseFullBoxVersion(parsableByteArray3.readInt()) == 1 ? parsableByteArray3.readUnsignedLongToLong() : parsableByteArray3.readUnsignedInt();
                                    trackFragment3.nextFragmentDecodeTimeIncludesMoov = true;
                                }
                                ArrayList arrayList8 = mp4Box$ContainerBox3.leafChildren;
                                int size5 = arrayList8.size();
                                int i28 = 0;
                                int i29 = 0;
                                int i30 = 0;
                                while (true) {
                                    i5 = 1953658222;
                                    if (i28 >= size5) {
                                        break;
                                    }
                                    ArrayList arrayList9 = arrayList7;
                                    Mp4Box$LeafBox mp4Box$LeafBox2 = (Mp4Box$LeafBox) arrayList8.get(i28);
                                    int i31 = size4;
                                    if (mp4Box$LeafBox2.flags == 1953658222) {
                                        ParsableByteArray parsableByteArray4 = mp4Box$LeafBox2.data;
                                        parsableByteArray4.setPosition(12);
                                        int readUnsignedIntToInt = parsableByteArray4.readUnsignedIntToInt();
                                        if (readUnsignedIntToInt > 0) {
                                            i30 += readUnsignedIntToInt;
                                            i16 = 1;
                                            i29++;
                                            i28 += i16;
                                            size4 = i31;
                                            arrayList7 = arrayList9;
                                        }
                                    }
                                    i16 = 1;
                                    i28 += i16;
                                    size4 = i31;
                                    arrayList7 = arrayList9;
                                }
                                arrayList = arrayList7;
                                i2 = size4;
                                trackBundle5.currentTrackRunIndex = 0;
                                trackBundle5.currentSampleInTrackRun = 0;
                                trackBundle5.currentSampleIndex = 0;
                                trackFragment3.trunCount = i29;
                                trackFragment3.sampleCount = i30;
                                if (trackFragment3.trunLength.length < i29) {
                                    trackFragment3.trunDataPosition = new long[i29];
                                    trackFragment3.trunLength = new int[i29];
                                }
                                if (trackFragment3.sampleSizeTable.length < i30) {
                                    int i32 = (i30 * 125) / 100;
                                    trackFragment3.sampleSizeTable = new int[i32];
                                    trackFragment3.samplePresentationTimesUs = new long[i32];
                                    trackFragment3.sampleIsSyncFrameTable = new boolean[i32];
                                    trackFragment3.sampleHasSubsampleEncryptionTable = new boolean[i32];
                                }
                                int i33 = 0;
                                int i34 = 0;
                                int i35 = 0;
                                while (true) {
                                    long j4 = 0;
                                    if (i33 < size5) {
                                        Mp4Box$LeafBox mp4Box$LeafBox3 = (Mp4Box$LeafBox) arrayList8.get(i33);
                                        if (mp4Box$LeafBox3.flags == i5) {
                                            int i36 = i34 + 1;
                                            ParsableByteArray parsableByteArray5 = mp4Box$LeafBox3.data;
                                            parsableByteArray5.setPosition(8);
                                            int readInt2 = parsableByteArray5.readInt();
                                            byte[] bArr2 = BoxParser.opusMagic;
                                            TrackSampleTable trackSampleTable3 = trackBundle5.moovSampleTable;
                                            i9 = size5;
                                            DefaultSampleValues defaultSampleValues5 = trackFragment3.header;
                                            int i37 = Util.SDK_INT;
                                            sparseArray2 = sparseArray5;
                                            trackFragment3.trunLength[i34] = parsableByteArray5.readUnsignedIntToInt();
                                            long[] jArr2 = trackFragment3.trunDataPosition;
                                            mp4Box$ContainerBox = mp4Box$ContainerBox3;
                                            int i38 = i35;
                                            long j5 = trackFragment3.dataPosition;
                                            jArr2[i34] = j5;
                                            if ((readInt2 & 1) != 0) {
                                                arrayList3 = arrayList5;
                                                i10 = i19;
                                                trackBundle2 = trackBundle5;
                                                jArr2[i34] = j5 + parsableByteArray5.readInt();
                                            } else {
                                                arrayList3 = arrayList5;
                                                i10 = i19;
                                                trackBundle2 = trackBundle5;
                                            }
                                            boolean z10 = (readInt2 & 4) != 0;
                                            int i39 = defaultSampleValues5.flags;
                                            if (z10) {
                                                i39 = parsableByteArray5.readInt();
                                            }
                                            boolean z11 = (readInt2 & 256) != 0;
                                            boolean z12 = (readInt2 & 512) != 0;
                                            boolean z13 = (readInt2 & 1024) != 0;
                                            boolean z14 = (readInt2 & 2048) != 0;
                                            Track track5 = trackSampleTable3.track;
                                            long[] jArr3 = track5.editListDurations;
                                            if (jArr3 != null) {
                                                i11 = i39;
                                                i8 = i26;
                                                if (jArr3.length != 1 || (jArr = track5.editListMediaTimes) == null) {
                                                    z4 = z10;
                                                    z2 = z13;
                                                    z3 = z14;
                                                } else {
                                                    long j6 = jArr3[0];
                                                    if (j6 == 0) {
                                                        z4 = z10;
                                                        z2 = z13;
                                                        z3 = z14;
                                                    } else {
                                                        RoundingMode roundingMode = RoundingMode.DOWN;
                                                        z4 = z10;
                                                        long scaleLargeValue = Util.scaleLargeValue(j6, 1000000L, track5.movieTimescale, roundingMode);
                                                        z2 = z13;
                                                        z3 = z14;
                                                    }
                                                    j4 = jArr[0];
                                                }
                                            } else {
                                                i8 = i26;
                                                i11 = i39;
                                                z2 = z13;
                                                z3 = z14;
                                                z4 = z10;
                                            }
                                            int[] iArr = trackFragment3.sampleSizeTable;
                                            long[] jArr4 = trackFragment3.samplePresentationTimesUs;
                                            boolean[] zArr = trackFragment3.sampleIsSyncFrameTable;
                                            boolean z15 = track5.type == 2 && (i10 & 1) != 0;
                                            int i40 = i38 + trackFragment3.trunLength[i34];
                                            boolean z16 = z15;
                                            i7 = i33;
                                            trackFragment = trackFragment3;
                                            long j7 = trackFragment3.nextFragmentDecodeTime;
                                            int i41 = i38;
                                            while (i41 < i40) {
                                                if (z11) {
                                                    i12 = i40;
                                                    z5 = z11;
                                                    i13 = parsableByteArray5.readInt();
                                                } else {
                                                    i12 = i40;
                                                    i13 = defaultSampleValues5.duration;
                                                    z5 = z11;
                                                }
                                                if (i13 < 0) {
                                                    throw ParserException.createForMalformedContainer(null, "Unexpected negative value: " + i13);
                                                }
                                                if (z12) {
                                                    z6 = z12;
                                                    i14 = parsableByteArray5.readInt();
                                                } else {
                                                    z6 = z12;
                                                    i14 = defaultSampleValues5.size;
                                                }
                                                if (i14 < 0) {
                                                    throw ParserException.createForMalformedContainer(null, "Unexpected negative value: " + i14);
                                                }
                                                int readInt3 = z2 ? parsableByteArray5.readInt() : (i41 == 0 && z4) ? i11 : defaultSampleValues5.flags;
                                                if (z3) {
                                                    defaultSampleValues = defaultSampleValues5;
                                                    z7 = z4;
                                                    i15 = parsableByteArray5.readInt();
                                                } else {
                                                    defaultSampleValues = defaultSampleValues5;
                                                    z7 = z4;
                                                    i15 = 0;
                                                }
                                                long scaleLargeValue2 = Util.scaleLargeValue((i15 + j7) - j4, 1000000L, track5.timescale, RoundingMode.DOWN);
                                                jArr4[i41] = scaleLargeValue2;
                                                ParsableByteArray parsableByteArray6 = parsableByteArray5;
                                                if (trackFragment.nextFragmentDecodeTimeIncludesMoov) {
                                                    z8 = z2;
                                                    trackBundle3 = trackBundle2;
                                                    track = track5;
                                                } else {
                                                    trackBundle3 = trackBundle2;
                                                    track = track5;
                                                    z8 = z2;
                                                    jArr4[i41] = scaleLargeValue2 + trackBundle3.moovSampleTable.durationUs;
                                                }
                                                iArr[i41] = i14;
                                                zArr[i41] = ((readInt3 >> 16) & 1) == 0 && (!z16 || i41 == 0);
                                                j7 += i13;
                                                i41++;
                                                track5 = track;
                                                i40 = i12;
                                                z11 = z5;
                                                z12 = z6;
                                                defaultSampleValues5 = defaultSampleValues;
                                                z4 = z7;
                                                z2 = z8;
                                                trackBundle2 = trackBundle3;
                                                parsableByteArray5 = parsableByteArray6;
                                            }
                                            int i42 = i40;
                                            trackBundle = trackBundle2;
                                            trackFragment.nextFragmentDecodeTime = j7;
                                            i34 = i36;
                                            i35 = i42;
                                        } else {
                                            sparseArray2 = sparseArray5;
                                            i7 = i33;
                                            i8 = i26;
                                            i9 = size5;
                                            mp4Box$ContainerBox = mp4Box$ContainerBox3;
                                            arrayList3 = arrayList5;
                                            i10 = i19;
                                            trackBundle = trackBundle5;
                                            trackFragment = trackFragment3;
                                        }
                                        i33 = i7 + 1;
                                        trackFragment3 = trackFragment;
                                        size5 = i9;
                                        sparseArray5 = sparseArray2;
                                        mp4Box$ContainerBox3 = mp4Box$ContainerBox;
                                        arrayList5 = arrayList3;
                                        i19 = i10;
                                        i26 = i8;
                                        i5 = 1953658222;
                                        trackBundle5 = trackBundle;
                                    } else {
                                        sparseArray = sparseArray5;
                                        i3 = i26;
                                        Mp4Box$ContainerBox mp4Box$ContainerBox4 = mp4Box$ContainerBox3;
                                        arrayList2 = arrayList5;
                                        i4 = i19;
                                        TrackBundle trackBundle6 = trackBundle5;
                                        TrackFragment trackFragment4 = trackFragment3;
                                        TrackSampleTable trackSampleTable4 = trackBundle6.moovSampleTable;
                                        DefaultSampleValues defaultSampleValues6 = trackFragment4.header;
                                        defaultSampleValues6.getClass();
                                        TrackEncryptionBox trackEncryptionBox = trackSampleTable4.track.sampleDescriptionEncryptionBoxes[defaultSampleValues6.sampleDescriptionIndex];
                                        Mp4Box$LeafBox leafBoxOfType3 = mp4Box$ContainerBox4.getLeafBoxOfType(1935763834);
                                        if (leafBoxOfType3 != null) {
                                            trackEncryptionBox.getClass();
                                            ParsableByteArray parsableByteArray7 = leafBoxOfType3.data;
                                            parsableByteArray7.setPosition(8);
                                            int readInt4 = parsableByteArray7.readInt();
                                            byte[] bArr3 = BoxParser.opusMagic;
                                            if ((readInt4 & 1) == 1) {
                                                parsableByteArray7.skipBytes(8);
                                            }
                                            int readUnsignedByte = parsableByteArray7.readUnsignedByte();
                                            int readUnsignedIntToInt2 = parsableByteArray7.readUnsignedIntToInt();
                                            if (readUnsignedIntToInt2 > trackFragment4.sampleCount) {
                                                StringBuilder m16m = Scale$$ExternalSyntheticOutline0.m16m(readUnsignedIntToInt2, "Saiz sample count ", " is greater than fragment sample count");
                                                m16m.append(trackFragment4.sampleCount);
                                                throw ParserException.createForMalformedContainer(null, m16m.toString());
                                            }
                                            int i43 = trackEncryptionBox.perSampleIvSize;
                                            if (readUnsignedByte == 0) {
                                                boolean[] zArr2 = trackFragment4.sampleHasSubsampleEncryptionTable;
                                                i6 = 0;
                                                for (int i44 = 0; i44 < readUnsignedIntToInt2; i44++) {
                                                    int readUnsignedByte2 = parsableByteArray7.readUnsignedByte();
                                                    i6 += readUnsignedByte2;
                                                    zArr2[i44] = readUnsignedByte2 > i43;
                                                }
                                                z = false;
                                            } else {
                                                boolean z17 = readUnsignedByte > i43;
                                                i6 = readUnsignedByte * readUnsignedIntToInt2;
                                                z = false;
                                                Arrays.fill(trackFragment4.sampleHasSubsampleEncryptionTable, 0, readUnsignedIntToInt2, z17);
                                            }
                                            Arrays.fill(trackFragment4.sampleHasSubsampleEncryptionTable, readUnsignedIntToInt2, trackFragment4.sampleCount, z);
                                            if (i6 > 0) {
                                                trackFragment4.sampleEncryptionData.reset(i6);
                                                trackFragment4.definesEncryptionData = true;
                                                trackFragment4.sampleEncryptionDataNeedsFill = true;
                                            }
                                        }
                                        Mp4Box$LeafBox leafBoxOfType4 = mp4Box$ContainerBox4.getLeafBoxOfType(1935763823);
                                        if (leafBoxOfType4 != null) {
                                            ParsableByteArray parsableByteArray8 = leafBoxOfType4.data;
                                            parsableByteArray8.setPosition(8);
                                            int readInt5 = parsableByteArray8.readInt();
                                            byte[] bArr4 = BoxParser.opusMagic;
                                            if ((readInt5 & 1) == 1) {
                                                parsableByteArray8.skipBytes(8);
                                            }
                                            int readUnsignedIntToInt3 = parsableByteArray8.readUnsignedIntToInt();
                                            if (readUnsignedIntToInt3 != 1) {
                                                throw ParserException.createForMalformedContainer(null, "Unexpected saio entry count: " + readUnsignedIntToInt3);
                                            }
                                            trackFragment4.auxiliaryDataPosition += BoxParser.parseFullBoxVersion(readInt5) == 0 ? parsableByteArray8.readUnsignedInt() : parsableByteArray8.readUnsignedLongToLong();
                                        }
                                        byte[] bArr5 = null;
                                        Mp4Box$LeafBox leafBoxOfType5 = mp4Box$ContainerBox4.getLeafBoxOfType(1936027235);
                                        if (leafBoxOfType5 != null) {
                                            parseSenc(leafBoxOfType5.data, 0, trackFragment4);
                                        }
                                        String str = trackEncryptionBox != null ? trackEncryptionBox.schemeType : null;
                                        ParsableByteArray parsableByteArray9 = null;
                                        ParsableByteArray parsableByteArray10 = null;
                                        for (int i45 = 0; i45 < arrayList8.size(); i45++) {
                                            Mp4Box$LeafBox mp4Box$LeafBox4 = (Mp4Box$LeafBox) arrayList8.get(i45);
                                            ParsableByteArray parsableByteArray11 = mp4Box$LeafBox4.data;
                                            int i46 = mp4Box$LeafBox4.flags;
                                            if (i46 == 1935828848) {
                                                parsableByteArray11.setPosition(12);
                                                if (parsableByteArray11.readInt() == 1936025959) {
                                                    parsableByteArray9 = parsableByteArray11;
                                                }
                                            } else if (i46 == 1936158820) {
                                                parsableByteArray11.setPosition(12);
                                                if (parsableByteArray11.readInt() == 1936025959) {
                                                    parsableByteArray10 = parsableByteArray11;
                                                }
                                            }
                                        }
                                        if (parsableByteArray9 != null && parsableByteArray10 != null) {
                                            parsableByteArray9.setPosition(8);
                                            int parseFullBoxVersion = BoxParser.parseFullBoxVersion(parsableByteArray9.readInt());
                                            parsableByteArray9.skipBytes(4);
                                            if (parseFullBoxVersion == 1) {
                                                parsableByteArray9.skipBytes(4);
                                            }
                                            if (parsableByteArray9.readInt() != 1) {
                                                throw ParserException.createForUnsupportedContainerFeature("Entry count in sbgp != 1 (unsupported).");
                                            }
                                            parsableByteArray10.setPosition(8);
                                            int parseFullBoxVersion2 = BoxParser.parseFullBoxVersion(parsableByteArray10.readInt());
                                            parsableByteArray10.skipBytes(4);
                                            if (parseFullBoxVersion2 == 1) {
                                                if (parsableByteArray10.readUnsignedInt() == 0) {
                                                    throw ParserException.createForUnsupportedContainerFeature("Variable length description in sgpd found (unsupported)");
                                                }
                                            } else if (parseFullBoxVersion2 >= 2) {
                                                parsableByteArray10.skipBytes(4);
                                            }
                                            if (parsableByteArray10.readUnsignedInt() != 1) {
                                                throw ParserException.createForUnsupportedContainerFeature("Entry count in sgpd != 1 (unsupported).");
                                            }
                                            parsableByteArray10.skipBytes(1);
                                            int readUnsignedByte3 = parsableByteArray10.readUnsignedByte();
                                            int i47 = (readUnsignedByte3 & 240) >> 4;
                                            int i48 = readUnsignedByte3 & 15;
                                            boolean z18 = parsableByteArray10.readUnsignedByte() == 1;
                                            if (z18) {
                                                int readUnsignedByte4 = parsableByteArray10.readUnsignedByte();
                                                byte[] bArr6 = new byte[16];
                                                parsableByteArray10.readBytes(bArr6, 0, 16);
                                                if (readUnsignedByte4 == 0) {
                                                    int readUnsignedByte5 = parsableByteArray10.readUnsignedByte();
                                                    bArr5 = new byte[readUnsignedByte5];
                                                    parsableByteArray10.readBytes(bArr5, 0, readUnsignedByte5);
                                                }
                                                trackFragment4.definesEncryptionData = true;
                                                trackFragment4.trackEncryptionBox = new TrackEncryptionBox(z18, str, readUnsignedByte4, bArr6, i47, i48, bArr5);
                                            }
                                        }
                                        int size6 = arrayList8.size();
                                        for (int i49 = 0; i49 < size6; i49++) {
                                            Mp4Box$LeafBox mp4Box$LeafBox5 = (Mp4Box$LeafBox) arrayList8.get(i49);
                                            if (mp4Box$LeafBox5.flags == 1970628964) {
                                                ParsableByteArray parsableByteArray12 = mp4Box$LeafBox5.data;
                                                parsableByteArray12.setPosition(8);
                                                byte[] bArr7 = this.scratchBytes;
                                                parsableByteArray12.readBytes(bArr7, 0, 16);
                                                if (Arrays.equals(bArr7, PIFF_SAMPLE_ENCRYPTION_BOX_EXTENDED_TYPE)) {
                                                    parseSenc(parsableByteArray12, 16, trackFragment4);
                                                }
                                            }
                                        }
                                        fragmentedMp4Extractor2 = this;
                                    }
                                }
                            }
                        }
                        sparseArray = sparseArray5;
                        arrayList = arrayList7;
                        i2 = size4;
                        i3 = i26;
                        arrayList2 = arrayList5;
                        i4 = i19;
                        fragmentedMp4Extractor2 = fragmentedMp4Extractor3;
                        i26 = i3 + 1;
                        fragmentedMp4Extractor3 = fragmentedMp4Extractor2;
                        size4 = i2;
                        arrayList7 = arrayList;
                        sparseArray5 = sparseArray;
                        arrayList5 = arrayList2;
                        i19 = i4;
                    }
                    fragmentedMp4Extractor = fragmentedMp4Extractor3;
                    SparseArray sparseArray6 = sparseArray5;
                    DrmInitData drmInitDataFromAtoms2 = getDrmInitDataFromAtoms(arrayList5);
                    if (drmInitDataFromAtoms2 != null) {
                        int size7 = sparseArray6.size();
                        int i50 = 0;
                        while (i50 < size7) {
                            SparseArray sparseArray7 = sparseArray6;
                            TrackBundle trackBundle7 = (TrackBundle) sparseArray7.valueAt(i50);
                            TrackSampleTable trackSampleTable5 = trackBundle7.moovSampleTable;
                            DefaultSampleValues defaultSampleValues7 = trackBundle7.fragment.header;
                            int i51 = Util.SDK_INT;
                            TrackEncryptionBox trackEncryptionBox2 = trackSampleTable5.track.sampleDescriptionEncryptionBoxes[defaultSampleValues7.sampleDescriptionIndex];
                            DrmInitData copyWithSchemeType = drmInitDataFromAtoms2.copyWithSchemeType(trackEncryptionBox2 != null ? trackEncryptionBox2.schemeType : null);
                            Format.Builder buildUpon = trackBundle7.moovSampleTable.track.format.buildUpon();
                            buildUpon.drmInitData = copyWithSchemeType;
                            trackBundle7.output.format(new Format(buildUpon));
                            i50++;
                            sparseArray6 = sparseArray7;
                        }
                    }
                    SparseArray sparseArray8 = sparseArray6;
                    if (fragmentedMp4Extractor.pendingSeekTimeUs != -9223372036854775807L) {
                        int size8 = sparseArray8.size();
                        for (int i52 = 0; i52 < size8; i52++) {
                            TrackBundle trackBundle8 = (TrackBundle) sparseArray8.valueAt(i52);
                            long j8 = fragmentedMp4Extractor.pendingSeekTimeUs;
                            int i53 = trackBundle8.currentSampleIndex;
                            while (true) {
                                TrackFragment trackFragment5 = trackBundle8.fragment;
                                if (i53 < trackFragment5.sampleCount && trackFragment5.samplePresentationTimesUs[i53] <= j8) {
                                    if (trackFragment5.sampleIsSyncFrameTable[i53]) {
                                        trackBundle8.firstSampleToOutputIndex = i53;
                                    }
                                    i53++;
                                }
                            }
                        }
                        i = 1;
                        fragmentedMp4Extractor.pendingSeekTimeUs = -9223372036854775807L;
                    } else {
                        i = 1;
                    }
                } else {
                    fragmentedMp4Extractor = fragmentedMp4Extractor3;
                    i = 1;
                    if (!arrayDeque.isEmpty()) {
                        ((Mp4Box$ContainerBox) arrayDeque.peek()).containerChildren.add(mp4Box$ContainerBox2);
                    }
                }
            }
            fragmentedMp4Extractor3 = fragmentedMp4Extractor;
            i17 = i;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:190:0x00b4, code lost:
    
        r4 = r31.parserState;
        r7 = r31.flags;
        r10 = r3.fragment;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x00be, code lost:
    
        if (r4 != 3) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x00c2, code lost:
    
        if (r3.currentlyInFragment != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x00c4, code lost:
    
        r4 = r3.moovSampleTable.sizes[r3.currentSampleIndex];
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x00d3, code lost:
    
        r31.sampleSize = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x00d7, code lost:
    
        if ((r7 & 64) == 0) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x00e5, code lost:
    
        if (java.util.Objects.equals(r3.moovSampleTable.track.format.sampleMimeType, "video/avc") != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x00e8, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x00eb, code lost:
    
        r31.isSampleDependedOn = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x00f1, code lost:
    
        if (r3.currentSampleIndex >= r3.firstSampleToOutputIndex) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x00f3, code lost:
    
        ((androidx.media3.extractor.DefaultExtractorInput) r32).skipFully(r31.sampleSize);
        r1 = r3.getEncryptionBoxIfEncrypted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x00fe, code lost:
    
        if (r1 != null) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x0101, code lost:
    
        r2 = r10.sampleEncryptionData;
        r1 = r1.perSampleIvSize;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x0105, code lost:
    
        if (r1 == 0) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x0107, code lost:
    
        r2.skipBytes(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x010a, code lost:
    
        r1 = r3.currentSampleIndex;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x010e, code lost:
    
        if (r10.definesEncryptionData == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0114, code lost:
    
        if (r10.sampleHasSubsampleEncryptionTable[r1] == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0116, code lost:
    
        r2.skipBytes(r2.readUnsignedShort() * 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x0122, code lost:
    
        if (r3.next() != false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x0124, code lost:
    
        r31.currentTrackBundle = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x0127, code lost:
    
        r31.parserState = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:?, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x0133, code lost:
    
        if (r3.moovSampleTable.track.sampleTransformation != r2) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x0135, code lost:
    
        r31.sampleSize -= 8;
        ((androidx.media3.extractor.DefaultExtractorInput) r32).skipFully(8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x0150, code lost:
    
        if ("audio/ac4".equals(r3.moovSampleTable.track.format.sampleMimeType) == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x0152, code lost:
    
        r31.sampleBytesWritten = r3.outputSampleEncryptionData(r31.sampleSize, 7);
        r4 = r31.sampleSize;
        r12 = r31.scratch;
        androidx.media3.extractor.AacUtil.getAc4SampleHeader(r4, r12);
        r3.output.sampleData(r12, 7, 0);
        r31.sampleBytesWritten += 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0175, code lost:
    
        r31.sampleSize += r31.sampleBytesWritten;
        r31.parserState = 4;
        r31.sampleCurrentNalBytesRemaining = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x016d, code lost:
    
        r31.sampleBytesWritten = r3.outputSampleEncryptionData(r31.sampleSize, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x00ea, code lost:
    
        r4 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x00cd, code lost:
    
        r4 = r10.sampleSizeTable[r3.currentSampleIndex];
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0181, code lost:
    
        r4 = r3.moovSampleTable;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x0185, code lost:
    
        if (r3.currentlyInFragment != false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x0187, code lost:
    
        r10 = r4.timestampsUs[r3.currentSampleIndex];
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x0194, code lost:
    
        r4 = r4.track;
        r12 = r4.nalUnitLengthFieldLength;
        r13 = r3.output;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x019a, code lost:
    
        if (r12 == 0) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x019c, code lost:
    
        r15 = r31.nalPrefix;
        r5 = r15.data;
        r5[0] = 0;
        r5[r2] = 0;
        r5[2] = 0;
        r6 = r12 + 1;
        r12 = 4 - r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x01ae, code lost:
    
        r29 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x01b4, code lost:
    
        if (r31.sampleBytesWritten >= r31.sampleSize) goto L410;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x01b6, code lost:
    
        r2 = r31.sampleCurrentNalBytesRemaining;
        r17 = r7;
        r7 = r4.format;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x01be, code lost:
    
        if (r2 != 0) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x01c0, code lost:
    
        r20 = r4;
        ((androidx.media3.extractor.DefaultExtractorInput) r32).readFully(r5, r12, r6, false);
        r15.setPosition(0);
        r2 = r15.readInt();
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x01d1, code lost:
    
        if (r2 < 1) goto L411;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x01d3, code lost:
    
        r31.sampleCurrentNalBytesRemaining = r2 - 1;
        r2 = r31.nalStartCode;
        r2.setPosition(0);
        r21 = r6;
        r13.sampleData(r2, 4, 0);
        r13.sampleData(r15, 1, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x01e9, code lost:
    
        if (r31.ceaTrackOutputs.length <= 0) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x01eb, code lost:
    
        r2 = r5[4];
        r4 = java.util.Objects.equals(r7.sampleMimeType, "video/avc");
        r6 = r7.codecs;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x01f5, code lost:
    
        if (r4 != false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x01fb, code lost:
    
        if (androidx.media3.common.MimeTypes.containsCodecsCorrespondingToMimeType(r6, "video/avc") == false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x01fe, code lost:
    
        r22 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x020f, code lost:
    
        if (java.util.Objects.equals(r7.sampleMimeType, "video/hevc") != false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x0215, code lost:
    
        if (androidx.media3.common.MimeTypes.containsCodecsCorrespondingToMimeType(r6, "video/hevc") == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x0224, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x0225, code lost:
    
        r31.processSeiNalUnitPayload = r2;
        r31.sampleBytesWritten += 5;
        r31.sampleSize += r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x0234, code lost:
    
        if (r31.isSampleDependedOn != false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x0242, code lost:
    
        if (java.util.Objects.equals(r3.moovSampleTable.track.format.sampleMimeType, "video/avc") == false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x024b, code lost:
    
        if (androidx.media3.container.NalUnitUtil.isH264NalUnitDependedOn(r5[4]) == false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x024d, code lost:
    
        r31.isSampleDependedOn = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x0250, code lost:
    
        r7 = r17;
        r4 = r20;
        r6 = r21;
        r15 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x0258, code lost:
    
        r14 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x021d, code lost:
    
        if (((r2 & 126) >> 1) != 39) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x021f, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x0202, code lost:
    
        r22 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x0207, code lost:
    
        if ((r2 & 31) == 6) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x0221, code lost:
    
        r22 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x0263, code lost:
    
        throw androidx.media3.common.ParserException.createForMalformedContainer(null, "Invalid NAL length");
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x0264, code lost:
    
        r20 = r4;
        r21 = r6;
        r22 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x026d, code lost:
    
        if (r31.processSeiNalUnitPayload == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x026f, code lost:
    
        r4 = r31.nalBuffer;
        r4.reset(r2);
        r23 = r5;
        ((androidx.media3.extractor.DefaultExtractorInput) r32).readFully(r4.data, 0, r31.sampleCurrentNalBytesRemaining, false);
        r13.sampleData(r4, r31.sampleCurrentNalBytesRemaining, 0);
        r2 = r31.sampleCurrentNalBytesRemaining;
        r5 = androidx.media3.container.NalUnitUtil.unescapeStream(r4.limit, r4.data);
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x0296, code lost:
    
        if (java.util.Objects.equals(r7.sampleMimeType, "video/hevc") != false) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x029e, code lost:
    
        if (androidx.media3.common.MimeTypes.containsCodecsCorrespondingToMimeType(r7.codecs, "video/hevc") == false) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x02a1, code lost:
    
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x02a4, code lost:
    
        r4.setPosition(r6);
        r4.setLimit(r5);
        r5 = r7.maxNumReorderSamples;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x02ad, code lost:
    
        if (r5 != (-1)) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x02b1, code lost:
    
        if (r9.reorderingQueueSize == 0) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x02b3, code lost:
    
        r9.reorderingQueueSize = 0;
        r9.flushQueueDownToSize(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:0x02cb, code lost:
    
        r9.add(r10, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x02d4, code lost:
    
        if ((r3.getCurrentSampleFlags() & 4) == 0) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x02d6, code lost:
    
        r9.flushQueueDownToSize(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x02e4, code lost:
    
        r31.sampleBytesWritten += r2;
        r31.sampleCurrentNalBytesRemaining -= r2;
        r7 = r17;
        r4 = r20;
        r6 = r21;
        r15 = r22;
        r5 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x02bc, code lost:
    
        if (r9.reorderingQueueSize == r5) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x02be, code lost:
    
        if (r5 < 0) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x02c0, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x02c3, code lost:
    
        androidx.media3.common.util.Log.checkState(r6);
        r9.reorderingQueueSize = r5;
        r9.flushQueueDownToSize(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x02c2, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x02a3, code lost:
    
        r6 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x02dd, code lost:
    
        r23 = r5;
        r2 = r13.sampleData((androidx.media3.common.DataReader) r32, r2, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x02fa, code lost:
    
        r17 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x0313, code lost:
    
        r1 = r3.getCurrentSampleFlags();
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x0319, code lost:
    
        if ((r17 & 64) == 0) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x031d, code lost:
    
        if (r31.isSampleDependedOn != false) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x031f, code lost:
    
        r1 = r1 | 67108864;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x0322, code lost:
    
        r25 = r1;
        r1 = r3.getEncryptionBoxIfEncrypted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x0328, code lost:
    
        if (r1 == null) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x032a, code lost:
    
        r28 = r1.cryptoData;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x0331, code lost:
    
        r13.sampleMetadata(r10, r25, r31.sampleSize, 0, r28);
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x0342, code lost:
    
        if (r29.isEmpty() != false) goto L414;
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x0344, code lost:
    
        r1 = (androidx.media3.extractor.mp4.FragmentedMp4Extractor.MetadataSampleInfo) r29.removeFirst();
        r31.pendingMetadataSampleBytes -= r1.size;
        r2 = r1.sampleTimeIsRelative;
        r4 = r1.sampleTimeUs;
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x0355, code lost:
    
        if (r2 == false) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x0357, code lost:
    
        r4 = r4 + r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x0358, code lost:
    
        r2 = r31.emsgTrackOutputs;
        r6 = r2.length;
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x035c, code lost:
    
        if (r7 >= r6) goto L417;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x035e, code lost:
    
        r2[r7].sampleMetadata(r4, 1, r1.size, r31.pendingMetadataSampleBytes, null);
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x0376, code lost:
    
        if (r3.next() != false) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x0378, code lost:
    
        r31.currentTrackBundle = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x037b, code lost:
    
        r31.parserState = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x037f, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x032f, code lost:
    
        r28 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x02fd, code lost:
    
        r17 = r7;
        r29 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x0301, code lost:
    
        r2 = r31.sampleBytesWritten;
        r4 = r31.sampleSize;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x0305, code lost:
    
        if (r2 >= r4) goto L418;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x0307, code lost:
    
        r31.sampleBytesWritten += r13.sampleData((androidx.media3.common.DataReader) r32, r4 - r2, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x018e, code lost:
    
        r10 = r10.samplePresentationTimesUs[r3.currentSampleIndex];
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.media3.extractor.Extractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int read(ExtractorInput extractorInput, PositionHolder positionHolder) {
        String readNullTerminatedString;
        String readNullTerminatedString2;
        long scaleLargeValue;
        long readUnsignedInt;
        long j;
        long j2;
        long readUnsignedLongToLong;
        long readUnsignedLongToLong2;
        int i;
        loop0: while (true) {
            int i2 = 1;
            while (true) {
                int i3 = this.parserState;
                ArrayDeque arrayDeque = this.containerAtoms;
                SparseArray sparseArray = this.trackBundles;
                ReorderingSeiMessageQueue reorderingSeiMessageQueue = this.reorderingSeiMessageQueue;
                if (i3 != 0) {
                    ArrayDeque arrayDeque2 = this.pendingMetadataSampleInfos;
                    if (i3 != i2) {
                        long j3 = Long.MAX_VALUE;
                        if (i3 != 2) {
                            TrackBundle trackBundle = this.currentTrackBundle;
                            if (trackBundle != null) {
                                break loop0;
                            }
                            int size = sparseArray.size();
                            TrackBundle trackBundle2 = null;
                            for (int i4 = 0; i4 < size; i4 += i2) {
                                TrackBundle trackBundle3 = (TrackBundle) sparseArray.valueAt(i4);
                                boolean z = trackBundle3.currentlyInFragment;
                                if (z || trackBundle3.currentSampleIndex != trackBundle3.moovSampleTable.sampleCount) {
                                    TrackFragment trackFragment = trackBundle3.fragment;
                                    if (!z || trackBundle3.currentTrackRunIndex != trackFragment.trunCount) {
                                        long j4 = !z ? trackBundle3.moovSampleTable.offsets[trackBundle3.currentSampleIndex] : trackFragment.trunDataPosition[trackBundle3.currentTrackRunIndex];
                                        if (j4 < j3) {
                                            j3 = j4;
                                            trackBundle2 = trackBundle3;
                                        }
                                    }
                                }
                            }
                            if (trackBundle2 == null) {
                                int i5 = (int) (this.endOfMdatPosition - ((DefaultExtractorInput) extractorInput).position);
                                if (i5 < 0) {
                                    throw ParserException.createForMalformedContainer(null, "Offset to end of mdat was negative.");
                                }
                                ((DefaultExtractorInput) extractorInput).skipFully(i5);
                                this.parserState = 0;
                                this.atomHeaderBytesRead = 0;
                            } else {
                                int i6 = (int) ((!trackBundle2.currentlyInFragment ? trackBundle2.moovSampleTable.offsets[trackBundle2.currentSampleIndex] : trackBundle2.fragment.trunDataPosition[trackBundle2.currentTrackRunIndex]) - ((DefaultExtractorInput) extractorInput).position);
                                if (i6 < 0) {
                                    Log.w("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                                    i6 = 0;
                                }
                                ((DefaultExtractorInput) extractorInput).skipFully(i6);
                                this.currentTrackBundle = trackBundle2;
                                trackBundle = trackBundle2;
                            }
                        } else {
                            int size2 = sparseArray.size();
                            TrackBundle trackBundle4 = null;
                            for (int i7 = 0; i7 < size2; i7++) {
                                TrackFragment trackFragment2 = ((TrackBundle) sparseArray.valueAt(i7)).fragment;
                                if (trackFragment2.sampleEncryptionDataNeedsFill) {
                                    long j5 = trackFragment2.auxiliaryDataPosition;
                                    if (j5 < j3) {
                                        trackBundle4 = (TrackBundle) sparseArray.valueAt(i7);
                                        j3 = j5;
                                    }
                                }
                            }
                            if (trackBundle4 == null) {
                                this.parserState = 3;
                            } else {
                                int i8 = (int) (j3 - ((DefaultExtractorInput) extractorInput).position);
                                if (i8 < 0) {
                                    throw ParserException.createForMalformedContainer(null, "Offset to encryption data was negative.");
                                }
                                DefaultExtractorInput defaultExtractorInput = (DefaultExtractorInput) extractorInput;
                                defaultExtractorInput.skipFully(i8);
                                TrackFragment trackFragment3 = trackBundle4.fragment;
                                ParsableByteArray parsableByteArray = trackFragment3.sampleEncryptionData;
                                defaultExtractorInput.readFully(parsableByteArray.data, 0, parsableByteArray.limit, false);
                                parsableByteArray.setPosition(0);
                                trackFragment3.sampleEncryptionDataNeedsFill = false;
                            }
                        }
                    } else {
                        int i9 = ((int) this.atomSize) - this.atomHeaderBytesRead;
                        ParsableByteArray parsableByteArray2 = this.atomData;
                        if (parsableByteArray2 != null) {
                            ((DefaultExtractorInput) extractorInput).readFully(parsableByteArray2.data, 8, i9, false);
                            int i10 = this.atomType;
                            Mp4Box$LeafBox mp4Box$LeafBox = new Mp4Box$LeafBox(i10, parsableByteArray2);
                            long j6 = ((DefaultExtractorInput) extractorInput).position;
                            if (!arrayDeque.isEmpty()) {
                                ((Mp4Box$ContainerBox) arrayDeque.peek()).leafChildren.add(mp4Box$LeafBox);
                            } else if (i10 == 1936286840) {
                                parsableByteArray2.setPosition(8);
                                int parseFullBoxVersion = BoxParser.parseFullBoxVersion(parsableByteArray2.readInt());
                                parsableByteArray2.skipBytes(4);
                                long readUnsignedInt2 = parsableByteArray2.readUnsignedInt();
                                if (parseFullBoxVersion == 0) {
                                    readUnsignedLongToLong = parsableByteArray2.readUnsignedInt();
                                    readUnsignedLongToLong2 = parsableByteArray2.readUnsignedInt();
                                } else {
                                    readUnsignedLongToLong = parsableByteArray2.readUnsignedLongToLong();
                                    readUnsignedLongToLong2 = parsableByteArray2.readUnsignedLongToLong();
                                }
                                long j7 = readUnsignedLongToLong2 + j6;
                                int i11 = Util.SDK_INT;
                                long scaleLargeValue2 = Util.scaleLargeValue(readUnsignedLongToLong, 1000000L, readUnsignedInt2, RoundingMode.DOWN);
                                parsableByteArray2.skipBytes(2);
                                int readUnsignedShort = parsableByteArray2.readUnsignedShort();
                                int[] iArr = new int[readUnsignedShort];
                                long[] jArr = new long[readUnsignedShort];
                                long[] jArr2 = new long[readUnsignedShort];
                                long[] jArr3 = new long[readUnsignedShort];
                                long j8 = j7;
                                long j9 = scaleLargeValue2;
                                long j10 = readUnsignedLongToLong;
                                int i12 = 0;
                                while (i12 < readUnsignedShort) {
                                    int readInt = parsableByteArray2.readInt();
                                    if ((readInt & Integer.MIN_VALUE) != 0) {
                                        throw ParserException.createForMalformedContainer(null, "Unhandled indirect reference");
                                    }
                                    long readUnsignedInt3 = parsableByteArray2.readUnsignedInt();
                                    iArr[i12] = readInt & Integer.MAX_VALUE;
                                    jArr[i12] = j8;
                                    jArr3[i12] = j9;
                                    j10 += readUnsignedInt3;
                                    int i13 = readUnsignedShort;
                                    long[] jArr4 = jArr2;
                                    long[] jArr5 = jArr3;
                                    j9 = Util.scaleLargeValue(j10, 1000000L, readUnsignedInt2, RoundingMode.DOWN);
                                    jArr4[i12] = j9 - jArr5[i12];
                                    parsableByteArray2.skipBytes(4);
                                    j8 += iArr[i12];
                                    i12++;
                                    jArr3 = jArr5;
                                    jArr2 = jArr4;
                                    jArr = jArr;
                                    readUnsignedShort = i13;
                                }
                                Pair create = Pair.create(Long.valueOf(scaleLargeValue2), new ChunkIndex(iArr, jArr, jArr2, jArr3));
                                this.segmentIndexEarliestPresentationTimeUs = ((Long) create.first).longValue();
                                this.extractorOutput.seekMap((SeekMap) create.second);
                                this.haveOutputSeekMap = true;
                            } else if (i10 == 1701671783 && this.emsgTrackOutputs.length != 0) {
                                parsableByteArray2.setPosition(8);
                                int parseFullBoxVersion2 = BoxParser.parseFullBoxVersion(parsableByteArray2.readInt());
                                if (parseFullBoxVersion2 == 0) {
                                    readNullTerminatedString = parsableByteArray2.readNullTerminatedString();
                                    readNullTerminatedString.getClass();
                                    readNullTerminatedString2 = parsableByteArray2.readNullTerminatedString();
                                    readNullTerminatedString2.getClass();
                                    long readUnsignedInt4 = parsableByteArray2.readUnsignedInt();
                                    long readUnsignedInt5 = parsableByteArray2.readUnsignedInt();
                                    RoundingMode roundingMode = RoundingMode.DOWN;
                                    long scaleLargeValue3 = Util.scaleLargeValue(readUnsignedInt5, 1000000L, readUnsignedInt4, roundingMode);
                                    long j11 = this.segmentIndexEarliestPresentationTimeUs;
                                    long j12 = j11 != -9223372036854775807L ? j11 + scaleLargeValue3 : -9223372036854775807L;
                                    scaleLargeValue = Util.scaleLargeValue(parsableByteArray2.readUnsignedInt(), 1000L, readUnsignedInt4, roundingMode);
                                    readUnsignedInt = parsableByteArray2.readUnsignedInt();
                                    j = scaleLargeValue3;
                                    j2 = j12;
                                } else if (parseFullBoxVersion2 != 1) {
                                    ErrorCode$EnumUnboxingLocalUtility.m(parseFullBoxVersion2, "Skipping unsupported emsg version: ", "FragmentedMp4Extractor");
                                } else {
                                    long readUnsignedInt6 = parsableByteArray2.readUnsignedInt();
                                    long readUnsignedLongToLong3 = parsableByteArray2.readUnsignedLongToLong();
                                    RoundingMode roundingMode2 = RoundingMode.DOWN;
                                    long scaleLargeValue4 = Util.scaleLargeValue(readUnsignedLongToLong3, 1000000L, readUnsignedInt6, roundingMode2);
                                    scaleLargeValue = Util.scaleLargeValue(parsableByteArray2.readUnsignedInt(), 1000L, readUnsignedInt6, roundingMode2);
                                    readUnsignedInt = parsableByteArray2.readUnsignedInt();
                                    readNullTerminatedString = parsableByteArray2.readNullTerminatedString();
                                    readNullTerminatedString.getClass();
                                    readNullTerminatedString2 = parsableByteArray2.readNullTerminatedString();
                                    readNullTerminatedString2.getClass();
                                    j = -9223372036854775807L;
                                    j2 = scaleLargeValue4;
                                }
                                byte[] bArr = new byte[parsableByteArray2.bytesLeft()];
                                parsableByteArray2.readBytes(bArr, 0, parsableByteArray2.bytesLeft());
                                RealStrongMemoryCache realStrongMemoryCache = this.eventMessageEncoder;
                                ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) realStrongMemoryCache.weakMemoryCache;
                                byteArrayOutputStream.reset();
                                DataOutputStream dataOutputStream = (DataOutputStream) realStrongMemoryCache.cache;
                                try {
                                    dataOutputStream.writeBytes(readNullTerminatedString);
                                    dataOutputStream.writeByte(0);
                                    dataOutputStream.writeBytes(readNullTerminatedString2);
                                    dataOutputStream.writeByte(0);
                                    dataOutputStream.writeLong(scaleLargeValue);
                                    dataOutputStream.writeLong(readUnsignedInt);
                                    dataOutputStream.write(bArr);
                                    dataOutputStream.flush();
                                    ParsableByteArray parsableByteArray3 = new ParsableByteArray(byteArrayOutputStream.toByteArray());
                                    int bytesLeft = parsableByteArray3.bytesLeft();
                                    for (TrackOutput trackOutput : this.emsgTrackOutputs) {
                                        parsableByteArray3.setPosition(0);
                                        trackOutput.sampleData(parsableByteArray3, bytesLeft, 0);
                                    }
                                    if (j2 == -9223372036854775807L) {
                                        arrayDeque2.addLast(new MetadataSampleInfo(bytesLeft, j, true));
                                        this.pendingMetadataSampleBytes += bytesLeft;
                                    } else if (arrayDeque2.isEmpty()) {
                                        TrackOutput[] trackOutputArr = this.emsgTrackOutputs;
                                        int length = trackOutputArr.length;
                                        int i14 = 0;
                                        while (i14 < length) {
                                            trackOutputArr[i14].sampleMetadata(j2, 1, bytesLeft, 0, null);
                                            i14++;
                                            j2 = j2;
                                        }
                                    } else {
                                        arrayDeque2.addLast(new MetadataSampleInfo(bytesLeft, j2, false));
                                        this.pendingMetadataSampleBytes += bytesLeft;
                                    }
                                } catch (IOException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                        } else {
                            ((DefaultExtractorInput) extractorInput).skipFully(i9);
                        }
                        processAtomEnded$1(((DefaultExtractorInput) extractorInput).position);
                    }
                } else {
                    int i15 = this.atomHeaderBytesRead;
                    ParsableByteArray parsableByteArray4 = this.atomHeader;
                    if (i15 == 0) {
                        if (!((DefaultExtractorInput) extractorInput).readFully(parsableByteArray4.data, 0, 8, true)) {
                            reorderingSeiMessageQueue.flushQueueDownToSize(0);
                            return -1;
                        }
                        this.atomHeaderBytesRead = 8;
                        parsableByteArray4.setPosition(0);
                        this.atomSize = parsableByteArray4.readUnsignedInt();
                        this.atomType = parsableByteArray4.readInt();
                    }
                    long j13 = this.atomSize;
                    if (j13 == 1) {
                        ((DefaultExtractorInput) extractorInput).readFully(parsableByteArray4.data, 8, 8, false);
                        this.atomHeaderBytesRead += 8;
                        this.atomSize = parsableByteArray4.readUnsignedLongToLong();
                    } else if (j13 == 0) {
                        long j14 = ((DefaultExtractorInput) extractorInput).streamLength;
                        if (j14 == -1 && !arrayDeque.isEmpty()) {
                            j14 = ((Mp4Box$ContainerBox) arrayDeque.peek()).endPosition;
                        }
                        if (j14 != -1) {
                            this.atomSize = (j14 - ((DefaultExtractorInput) extractorInput).position) + this.atomHeaderBytesRead;
                        }
                    }
                    long j15 = this.atomSize;
                    int i16 = this.atomHeaderBytesRead;
                    if (j15 < i16) {
                        throw ParserException.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
                    }
                    long j16 = ((DefaultExtractorInput) extractorInput).position - i16;
                    int i17 = this.atomType;
                    if ((i17 == 1836019558 || i17 == 1835295092) && !this.haveOutputSeekMap) {
                        this.extractorOutput.seekMap(new SeekMap.Unseekable(this.durationUs, j16));
                        this.haveOutputSeekMap = true;
                    }
                    if (this.atomType == 1836019558) {
                        int size3 = sparseArray.size();
                        for (int i18 = 0; i18 < size3; i18++) {
                            TrackFragment trackFragment4 = ((TrackBundle) sparseArray.valueAt(i18)).fragment;
                            trackFragment4.getClass();
                            trackFragment4.auxiliaryDataPosition = j16;
                            trackFragment4.dataPosition = j16;
                        }
                    }
                    int i19 = this.atomType;
                    if (i19 == 1835295092) {
                        this.currentTrackBundle = null;
                        this.endOfMdatPosition = j16 + this.atomSize;
                        this.parserState = 2;
                        i = 1;
                    } else if (i19 == 1836019574 || i19 == 1953653099 || i19 == 1835297121 || i19 == 1835626086 || i19 == 1937007212 || i19 == 1836019558 || i19 == 1953653094 || i19 == 1836475768 || i19 == 1701082227) {
                        i = 1;
                        long j17 = (((DefaultExtractorInput) extractorInput).position + this.atomSize) - 8;
                        arrayDeque.push(new Mp4Box$ContainerBox(j17, i19));
                        if (this.atomSize == this.atomHeaderBytesRead) {
                            processAtomEnded$1(j17);
                        } else {
                            this.parserState = 0;
                            this.atomHeaderBytesRead = 0;
                        }
                    } else if (i19 == 1751411826 || i19 == 1835296868 || i19 == 1836476516 || i19 == 1936286840 || i19 == 1937011556 || i19 == 1937011827 || i19 == 1668576371 || i19 == 1937011555 || i19 == 1937011578 || i19 == 1937013298 || i19 == 1937007471 || i19 == 1668232756 || i19 == 1937011571 || i19 == 1952867444 || i19 == 1952868452 || i19 == 1953196132 || i19 == 1953654136 || i19 == 1953658222 || i19 == 1886614376 || i19 == 1935763834 || i19 == 1935763823 || i19 == 1936027235 || i19 == 1970628964 || i19 == 1935828848 || i19 == 1936158820 || i19 == 1701606260 || i19 == 1835362404 || i19 == 1701671783) {
                        if (this.atomHeaderBytesRead != 8) {
                            throw ParserException.createForUnsupportedContainerFeature("Leaf atom defines extended atom size (unsupported).");
                        }
                        if (this.atomSize > 2147483647L) {
                            throw ParserException.createForUnsupportedContainerFeature("Leaf atom with length > 2147483647 (unsupported).");
                        }
                        ParsableByteArray parsableByteArray5 = new ParsableByteArray((int) this.atomSize);
                        System.arraycopy(parsableByteArray4.data, 0, parsableByteArray5.data, 0, 8);
                        this.atomData = parsableByteArray5;
                        i = 1;
                        this.parserState = 1;
                    } else {
                        if (this.atomSize > 2147483647L) {
                            throw ParserException.createForUnsupportedContainerFeature("Skipping atom with length > 2147483647 (unsupported).");
                        }
                        this.atomData = null;
                        this.parserState = 1;
                        i = 1;
                    }
                    i2 = i;
                }
            }
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final void release() {
    }

    @Override // androidx.media3.extractor.Extractor
    public final void seek(long j, long j2) {
        SparseArray sparseArray = this.trackBundles;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            ((TrackBundle) sparseArray.valueAt(i)).resetFragmentInfo();
        }
        this.pendingMetadataSampleInfos.clear();
        this.pendingMetadataSampleBytes = 0;
        this.reorderingSeiMessageQueue.flushQueueDownToSize(0);
        this.pendingSeekTimeUs = j2;
        this.containerAtoms.clear();
        this.parserState = 0;
        this.atomHeaderBytesRead = 0;
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean sniff(ExtractorInput extractorInput) {
        RegularImmutableList regularImmutableList;
        SniffFailure sniffInternal = Sniffer.sniffInternal(extractorInput, true, false);
        if (sniffInternal != null) {
            regularImmutableList = ImmutableList.of((Object) sniffInternal);
        } else {
            ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
            regularImmutableList = RegularImmutableList.EMPTY;
        }
        this.lastSniffFailures = regularImmutableList;
        return sniffInternal == null;
    }
}
