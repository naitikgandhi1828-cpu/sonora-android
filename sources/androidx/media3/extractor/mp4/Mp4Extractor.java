package androidx.media3.extractor.mp4;

import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.container.MdtaMetadataEntry;
import androidx.media3.container.Mp4Box$ContainerBox;
import androidx.media3.container.Mp4Box$LeafBox;
import androidx.media3.container.Mp4LocationData;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.GaplessInfoHolder;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;
import androidx.media3.extractor.SniffFailure;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.TrueHdSampleRechunker;
import androidx.media3.extractor.metadata.mp4.MotionPhotoMetadata;
import androidx.media3.extractor.metadata.mp4.SmtaMetadataEntry;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.media3.session.DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0;
import coil.ImageLoader$Builder;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class Mp4Extractor implements Extractor, SeekMap {
    public long[][] accumulatedSampleSizes;
    public ParsableByteArray atomData;
    public final ParsableByteArray atomHeader;
    public int atomHeaderBytesRead;
    public long atomSize;
    public int atomType;
    public final ArrayDeque containerAtoms;
    public long durationUs;
    public long edvdAtomOffset;
    public ExtractorOutput extractorOutput;
    public int fileType;
    public int firstVideoTrackIndex;
    public final int flags;
    public boolean isSampleDependedOn;
    public RegularImmutableList lastSniffFailures;
    public MotionPhotoMetadata motionPhotoMetadata;
    public final ParsableByteArray nalPrefix;
    public final ParsableByteArray nalStartCode;
    public int parserState;
    public boolean readingEditableVideoTracks;
    public int sampleBytesRead;
    public int sampleBytesWritten;
    public int sampleCurrentNalBytesRemaining;
    public long sampleOffsetForEditableVideoTracks;
    public int sampleTrackIndex;
    public final ParsableByteArray scratch;
    public boolean seekToEdvdAtom;
    public boolean seenFtypAtom;
    public final SefReader sefReader;
    public final ArrayList slowMotionMetadataEntries;
    public final SubtitleParser.Factory subtitleParserFactory;
    public Mp4Track[] tracks;

    public final class Mp4Track {
        public int sampleIndex;
        public final TrackSampleTable sampleTable;
        public final Track track;
        public final TrackOutput trackOutput;
        public final TrueHdSampleRechunker trueHdSampleRechunker;

        public Mp4Track(Track track, TrackSampleTable trackSampleTable, TrackOutput trackOutput) {
            this.track = track;
            this.sampleTable = trackSampleTable;
            this.trackOutput = trackOutput;
            this.trueHdSampleRechunker = "audio/true-hd".equals(track.format.sampleMimeType) ? new TrueHdSampleRechunker() : null;
        }
    }

    public Mp4Extractor(SubtitleParser.Factory factory, int i) {
        this.subtitleParserFactory = factory;
        this.flags = i;
        ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
        this.lastSniffFailures = RegularImmutableList.EMPTY;
        this.parserState = (i & 4) != 0 ? 3 : 0;
        this.sefReader = new SefReader();
        this.slowMotionMetadataEntries = new ArrayList();
        this.atomHeader = new ParsableByteArray(16);
        this.containerAtoms = new ArrayDeque();
        this.nalStartCode = new ParsableByteArray(NalUnitUtil.NAL_START_CODE);
        this.nalPrefix = new ParsableByteArray(5);
        this.scratch = new ParsableByteArray();
        this.sampleTrackIndex = -1;
        this.extractorOutput = ExtractorOutput.PLACEHOLDER;
        this.tracks = new Mp4Track[0];
        this.isSampleDependedOn = (i & 32) == 0;
    }

    @Override // androidx.media3.extractor.SeekMap
    public final long getDurationUs() {
        return this.durationUs;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00df A[EDGE_INSN: B:70:0x00df->B:71:0x00df BREAK  A[LOOP:1: B:28:0x006c->B:59:0x00d7], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f4  */
    @Override // androidx.media3.extractor.SeekMap
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SeekMap.SeekPoints getSeekPoints(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int i;
        Mp4Track[] mp4TrackArr;
        boolean z;
        int i2;
        int[] iArr;
        int i3;
        int indexOfLaterOrEqualSynchronizationSample;
        Mp4Track[] mp4TrackArr2 = this.tracks;
        int length = mp4TrackArr2.length;
        SeekPoint seekPoint = SeekPoint.START;
        if (length == 0) {
            return new SeekMap.SeekPoints(seekPoint, seekPoint);
        }
        int i4 = this.firstVideoTrackIndex;
        boolean z2 = false;
        int i5 = -1;
        if (i4 != -1) {
            TrackSampleTable trackSampleTable = mp4TrackArr2[i4].sampleTable;
            long[] jArr = trackSampleTable.timestampsUs;
            int binarySearchFloor = Util.binarySearchFloor(jArr, j, false);
            while (true) {
                if (binarySearchFloor < 0) {
                    binarySearchFloor = -1;
                    break;
                }
                if ((trackSampleTable.flags[binarySearchFloor] & 1) != 0) {
                    break;
                }
                binarySearchFloor--;
            }
            if (binarySearchFloor == -1) {
                binarySearchFloor = trackSampleTable.getIndexOfLaterOrEqualSynchronizationSample(j);
            }
            if (binarySearchFloor == -1) {
                return new SeekMap.SeekPoints(seekPoint, seekPoint);
            }
            j3 = jArr[binarySearchFloor];
            long[] jArr2 = trackSampleTable.offsets;
            j2 = jArr2[binarySearchFloor];
            if (j3 < j && binarySearchFloor < trackSampleTable.sampleCount - 1 && (indexOfLaterOrEqualSynchronizationSample = trackSampleTable.getIndexOfLaterOrEqualSynchronizationSample(j)) != -1 && indexOfLaterOrEqualSynchronizationSample != binarySearchFloor) {
                j4 = jArr[indexOfLaterOrEqualSynchronizationSample];
                j5 = jArr2[indexOfLaterOrEqualSynchronizationSample];
                i = 0;
                long j6 = j2;
                while (true) {
                    mp4TrackArr = this.tracks;
                    if (i < mp4TrackArr.length) {
                        break;
                    }
                    if (i != this.firstVideoTrackIndex) {
                        TrackSampleTable trackSampleTable2 = mp4TrackArr[i].sampleTable;
                        long[] jArr3 = trackSampleTable2.timestampsUs;
                        int binarySearchFloor2 = Util.binarySearchFloor(jArr3, j3, z2);
                        while (true) {
                            iArr = trackSampleTable2.flags;
                            if (binarySearchFloor2 < 0) {
                                i3 = i5;
                                break;
                            }
                            if ((iArr[binarySearchFloor2] & 1) != 0) {
                                i3 = binarySearchFloor2;
                                break;
                            }
                            binarySearchFloor2--;
                        }
                        if (i3 == i5) {
                            i3 = trackSampleTable2.getIndexOfLaterOrEqualSynchronizationSample(j3);
                        }
                        long[] jArr4 = trackSampleTable2.offsets;
                        if (i3 != i5) {
                            j6 = Math.min(jArr4[i3], j6);
                        }
                        if (j4 != -9223372036854775807L) {
                            z = false;
                            int binarySearchFloor3 = Util.binarySearchFloor(jArr3, j4, false);
                            while (true) {
                                if (binarySearchFloor3 < 0) {
                                    i2 = -1;
                                    binarySearchFloor3 = -1;
                                    break;
                                }
                                if ((iArr[binarySearchFloor3] & 1) != 0) {
                                    i2 = -1;
                                    break;
                                }
                                binarySearchFloor3--;
                            }
                            if (binarySearchFloor3 == i2) {
                                binarySearchFloor3 = trackSampleTable2.getIndexOfLaterOrEqualSynchronizationSample(j4);
                            }
                            if (binarySearchFloor3 != i2) {
                                j5 = Math.min(jArr4[binarySearchFloor3], j5);
                            }
                        } else {
                            i2 = -1;
                            z = false;
                        }
                    } else {
                        int i6 = i5;
                        z = z2;
                        i2 = i6;
                    }
                    i++;
                    boolean z3 = z;
                    i5 = i2;
                    z2 = z3;
                }
                SeekPoint seekPoint2 = new SeekPoint(j3, j6);
                return j4 != -9223372036854775807L ? new SeekMap.SeekPoints(seekPoint2, seekPoint2) : new SeekMap.SeekPoints(seekPoint2, new SeekPoint(j4, j5));
            }
        } else {
            j2 = Long.MAX_VALUE;
            j3 = j;
        }
        j4 = -9223372036854775807L;
        j5 = -1;
        i = 0;
        long j62 = j2;
        while (true) {
            mp4TrackArr = this.tracks;
            if (i < mp4TrackArr.length) {
            }
            i++;
            boolean z32 = z;
            i5 = i2;
            z2 = z32;
        }
        SeekPoint seekPoint22 = new SeekPoint(j3, j62);
        if (j4 != -9223372036854775807L) {
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final List getSniffFailureDetails() {
        return this.lastSniffFailures;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void init(ExtractorOutput extractorOutput) {
        if ((this.flags & 16) == 0) {
            extractorOutput = new ImageLoader$Builder(extractorOutput, this.subtitleParserFactory);
        }
        this.extractorOutput = extractorOutput;
    }

    @Override // androidx.media3.extractor.SeekMap
    public final boolean isSeekable() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x022a, code lost:
    
        if (r9 >= r7) goto L456;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x022c, code lost:
    
        r9 = r6.readInt() + r9;
        r4 = r6.readInt();
        r17 = r7;
        r7 = (r4 >> 24) & 255;
        r29 = r1;
        r30 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0248, code lost:
    
        if (r7 == 169) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x024c, code lost:
    
        if (r7 != 253) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0258, code lost:
    
        if (r4 != 1735291493) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0286, code lost:
    
        if (r4 != 1684632427) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0288, code lost:
    
        r3 = androidx.media3.extractor.mp4.Sniffer.parseIndexAndCountAttribute(r4, r6, "TPOS");
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0278, code lost:
    
        r6.setPosition(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x027b, code lost:
    
        r32 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0467, code lost:
    
        if (r3 == null) goto L458;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0469, code lost:
    
        r8.add(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x046c, code lost:
    
        r7 = r17;
        r1 = r29;
        r3 = r30;
        r2 = r32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0295, code lost:
    
        if (r4 != 1953655662) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0297, code lost:
    
        r3 = androidx.media3.extractor.mp4.Sniffer.parseIndexAndCountAttribute(r4, r6, "TRCK");
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x02a1, code lost:
    
        if (r4 != 1953329263) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x02a3, code lost:
    
        r0 = androidx.media3.extractor.mp4.Sniffer.parseIntegerAttribute(r4, "TBPM", r6, true, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x02ab, code lost:
    
        r6.setPosition(r9);
        r3 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x02b3, code lost:
    
        if (r4 != 1668311404) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x02b5, code lost:
    
        r3 = androidx.media3.extractor.mp4.Sniffer.parseIntegerAttribute(r4, "TCMP", r6, true, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x02c0, code lost:
    
        if (r4 != 1668249202) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x02c2, code lost:
    
        r3 = androidx.media3.extractor.mp4.Sniffer.parseCoverArt(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x02ca, code lost:
    
        if (r4 != 1631670868) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x02cc, code lost:
    
        r3 = androidx.media3.extractor.mp4.Sniffer.parseTextAttribute(r4, r6, "TPE2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x02d6, code lost:
    
        if (r4 != 1936682605) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x02d8, code lost:
    
        r3 = androidx.media3.extractor.mp4.Sniffer.parseTextAttribute(r4, r6, "TSOT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x02e2, code lost:
    
        if (r4 != 1936679276) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x02e4, code lost:
    
        r3 = androidx.media3.extractor.mp4.Sniffer.parseTextAttribute(r4, r6, "TSOA");
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x02ee, code lost:
    
        if (r4 != 1936679282) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x02f0, code lost:
    
        r3 = androidx.media3.extractor.mp4.Sniffer.parseTextAttribute(r4, r6, "TSOP");
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x02fa, code lost:
    
        if (r4 != 1936679265) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x02fc, code lost:
    
        r3 = androidx.media3.extractor.mp4.Sniffer.parseTextAttribute(r4, r6, "TSO2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0307, code lost:
    
        if (r4 != 1936679791) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0309, code lost:
    
        r3 = androidx.media3.extractor.mp4.Sniffer.parseTextAttribute(r4, r6, "TSOC");
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0314, code lost:
    
        if (r4 != 1920233063) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0316, code lost:
    
        r3 = androidx.media3.extractor.mp4.Sniffer.parseIntegerAttribute(r4, "ITUNESADVISORY", r6, false, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0322, code lost:
    
        if (r4 != 1885823344) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0324, code lost:
    
        r0 = androidx.media3.extractor.mp4.Sniffer.parseIntegerAttribute(r4, "ITUNESGAPLESS", r6, false, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0331, code lost:
    
        if (r4 != 1936683886) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0333, code lost:
    
        r3 = androidx.media3.extractor.mp4.Sniffer.parseTextAttribute(r4, r6, "TVSHOWSORT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x033e, code lost:
    
        if (r4 != 1953919848) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0340, code lost:
    
        r3 = androidx.media3.extractor.mp4.Sniffer.parseTextAttribute(r4, r6, "TVSHOW");
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x034b, code lost:
    
        if (r4 != 757935405) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x034d, code lost:
    
        r3 = null;
        r4 = null;
        r0 = -1;
        r1 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0351, code lost:
    
        r11 = r6.position;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0353, code lost:
    
        if (r11 >= r9) goto L459;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0355, code lost:
    
        r20 = r6.readInt();
        r7 = r6.readInt();
        r6.skipBytes(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0366, code lost:
    
        if (r7 != 1835360622) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0368, code lost:
    
        r3 = r6.readNullTerminatedString(r20 - 12);
        r32 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0394, code lost:
    
        r2 = r32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0376, code lost:
    
        r32 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x037d, code lost:
    
        if (r7 != 1851878757) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x037f, code lost:
    
        r4 = r6.readNullTerminatedString(r20 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0389, code lost:
    
        if (r7 != 1684108385) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x038b, code lost:
    
        r1 = r20;
        r0 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x038f, code lost:
    
        r6.skipBytes(r20 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0398, code lost:
    
        r32 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x039d, code lost:
    
        if (r3 == null) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x039f, code lost:
    
        if (r4 == null) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x03a2, code lost:
    
        if (r0 != (-1)) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x03a5, code lost:
    
        r6.setPosition(r0);
        r6.skipBytes(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x03b7, code lost:
    
        r3 = new androidx.media3.extractor.metadata.id3.InternalFrame(r3, r4, r6.readNullTerminatedString(r1 - 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x03ba, code lost:
    
        r6.setPosition(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x03b9, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x03bf, code lost:
    
        r32 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x043f, code lost:
    
        androidx.media3.common.util.Log.d("MetadataUtil", "Skipped unknown metadata entry: " + androidx.media3.decoder.Buffer.getBoxTypeString(r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0452, code lost:
    
        r6.setPosition(r9);
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x025a, code lost:
    
        r1 = androidx.media3.extractor.metadata.id3.Id3Util.resolveV1Genre(androidx.media3.extractor.mp4.Sniffer.parseIntegerAttribute(r6) - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0264, code lost:
    
        if (r1 == null) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x0266, code lost:
    
        r3 = new androidx.media3.extractor.metadata.id3.TextInformationFrame("TCON", null, com.google.common.collect.ImmutableList.of((java.lang.Object) r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x0271, code lost:
    
        androidx.media3.common.util.Log.w("MetadataUtil", "Failed to parse standard genre code");
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0277, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x028f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x047b, code lost:
    
        r6.setPosition(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x047e, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x024e, code lost:
    
        r32 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x03c6, code lost:
    
        r1 = 16777215 & r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x03cd, code lost:
    
        if (r1 != 6516084) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x03cf, code lost:
    
        r3 = androidx.media3.extractor.mp4.Sniffer.parseCommentAttribute(r4, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x03d7, code lost:
    
        if (r1 == 7233901) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x03dc, code lost:
    
        if (r1 != 7631467) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x03e3, code lost:
    
        if (r1 == 6516589) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x03e8, code lost:
    
        if (r1 != 7828084) goto L206;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x03ef, code lost:
    
        if (r1 != 6578553) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x03f1, code lost:
    
        r3 = androidx.media3.extractor.mp4.Sniffer.parseTextAttribute(r4, r6, "TDRC");
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x03fb, code lost:
    
        if (r1 != 4280916) goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x03fd, code lost:
    
        r3 = androidx.media3.extractor.mp4.Sniffer.parseTextAttribute(r4, r6, "TPE1");
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x0407, code lost:
    
        if (r1 != 7630703) goto L215;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0409, code lost:
    
        r3 = androidx.media3.extractor.mp4.Sniffer.parseTextAttribute(r4, r6, "TSSE");
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x0413, code lost:
    
        if (r1 != 6384738) goto L218;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x0415, code lost:
    
        r3 = androidx.media3.extractor.mp4.Sniffer.parseTextAttribute(r4, r6, "TALB");
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x041f, code lost:
    
        if (r1 != 7108978) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x0421, code lost:
    
        r3 = androidx.media3.extractor.mp4.Sniffer.parseTextAttribute(r4, r6, "USLT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x042b, code lost:
    
        if (r1 != 6776174) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x042d, code lost:
    
        r3 = androidx.media3.extractor.mp4.Sniffer.parseTextAttribute(r4, r6, "TCON");
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x0435, code lost:
    
        if (r1 != 6779504) goto L227;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x0437, code lost:
    
        r3 = androidx.media3.extractor.mp4.Sniffer.parseTextAttribute(r4, r6, "TIT1");
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0457, code lost:
    
        r3 = androidx.media3.extractor.mp4.Sniffer.parseTextAttribute(r4, r6, "TCOM");
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x045f, code lost:
    
        r3 = androidx.media3.extractor.mp4.Sniffer.parseTextAttribute(r4, r6, "TIT2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x047f, code lost:
    
        r29 = r1;
        r32 = r2;
        r30 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x048c, code lost:
    
        if (r8.isEmpty() == false) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x048e, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x0495, code lost:
    
        r7 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x0490, code lost:
    
        r0 = new androidx.media3.common.Metadata(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x021a, code lost:
    
        r6.setPosition(r7);
        r7 = r7 + r9;
        r6.skipBytes(8);
        r8 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0228, code lost:
    
        r9 = r6.position;
     */
    /* JADX WARN: Removed duplicated region for block: B:288:0x055e  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x089b  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x08b6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:456:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void processAtomEnded(long j) {
        Mp4Extractor mp4Extractor;
        int i;
        int i2;
        int i3;
        ArrayList arrayList;
        Metadata metadata;
        ArrayDeque arrayDeque;
        Metadata metadata2;
        boolean z;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Metadata metadata3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        Metadata metadata4;
        Metadata metadata5;
        Metadata metadata6;
        Metadata metadata7;
        Metadata metadata8;
        long j2;
        Metadata metadata9;
        ArrayList arrayList6;
        int i4;
        long j3;
        int i5;
        Metadata copyWithAppendedEntries;
        int i6;
        int i7;
        int i8;
        Metadata metadata10;
        boolean z2;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayDeque arrayDeque2;
        Metadata metadata11;
        Metadata copyWithAppendedEntriesFrom;
        int i9;
        int i10;
        Metadata metadata12;
        MdtaMetadataEntry findMdtaMetadataEntryWithKey;
        int i11;
        int i12;
        MdtaMetadataEntry mdtaMetadataEntry;
        Mp4Extractor mp4Extractor2 = this;
        int i13 = 4;
        int i14 = 8;
        int i15 = 16;
        int i16 = 12;
        int i17 = 1;
        while (true) {
            ArrayDeque arrayDeque3 = mp4Extractor2.containerAtoms;
            if (arrayDeque3.isEmpty() || ((Mp4Box$ContainerBox) arrayDeque3.peek()).endPosition != j) {
                break;
            }
            Mp4Box$ContainerBox mp4Box$ContainerBox = (Mp4Box$ContainerBox) arrayDeque3.pop();
            if (mp4Box$ContainerBox.flags == 1836019574) {
                Mp4Box$ContainerBox containerBoxOfType = mp4Box$ContainerBox.getContainerBoxOfType(1835365473);
                ArrayList arrayList9 = new ArrayList();
                int i18 = 1684108385;
                long j4 = 0;
                int i19 = mp4Extractor2.flags;
                if (containerBoxOfType != null) {
                    byte[] bArr = BoxParser.opusMagic;
                    Mp4Box$LeafBox leafBoxOfType = containerBoxOfType.getLeafBoxOfType(1751411826);
                    Mp4Box$LeafBox leafBoxOfType2 = containerBoxOfType.getLeafBoxOfType(1801812339);
                    Mp4Box$LeafBox leafBoxOfType3 = containerBoxOfType.getLeafBoxOfType(1768715124);
                    if (leafBoxOfType != null && leafBoxOfType2 != null && leafBoxOfType3 != null) {
                        ParsableByteArray parsableByteArray = leafBoxOfType.data;
                        parsableByteArray.setPosition(i15);
                        if (parsableByteArray.readInt() == 1835299937) {
                            ParsableByteArray parsableByteArray2 = leafBoxOfType2.data;
                            parsableByteArray2.setPosition(i16);
                            int readInt = parsableByteArray2.readInt();
                            String[] strArr = new String[readInt];
                            int i20 = 0;
                            while (i20 < readInt) {
                                int readInt2 = parsableByteArray2.readInt();
                                parsableByteArray2.skipBytes(i13);
                                strArr[i20] = parsableByteArray2.readString(readInt2 - 8, StandardCharsets.UTF_8);
                                i20 += i17;
                                i13 = 4;
                            }
                            ParsableByteArray parsableByteArray3 = leafBoxOfType3.data;
                            parsableByteArray3.setPosition(i14);
                            ArrayList arrayList10 = new ArrayList();
                            while (parsableByteArray3.bytesLeft() > i14) {
                                int i21 = parsableByteArray3.position;
                                int readInt3 = parsableByteArray3.readInt();
                                int readInt4 = parsableByteArray3.readInt() - i17;
                                if (readInt4 < 0 || readInt4 >= readInt) {
                                    ErrorCode$EnumUnboxingLocalUtility.m(readInt4, "Skipped metadata with unknown key index: ", "BoxParsers");
                                } else {
                                    String str = strArr[readInt4];
                                    int i22 = i21 + readInt3;
                                    while (true) {
                                        int i23 = parsableByteArray3.position;
                                        if (i23 >= i22) {
                                            mdtaMetadataEntry = null;
                                            break;
                                        }
                                        int readInt5 = parsableByteArray3.readInt();
                                        if (parsableByteArray3.readInt() == i18) {
                                            int readInt6 = parsableByteArray3.readInt();
                                            int readInt7 = parsableByteArray3.readInt();
                                            int i24 = readInt5 - 16;
                                            byte[] bArr2 = new byte[i24];
                                            parsableByteArray3.readBytes(bArr2, 0, i24);
                                            mdtaMetadataEntry = new MdtaMetadataEntry(str, bArr2, readInt7, readInt6);
                                            break;
                                        }
                                        parsableByteArray3.setPosition(i23 + readInt5);
                                        i18 = 1684108385;
                                    }
                                    if (mdtaMetadataEntry != null) {
                                        arrayList10.add(mdtaMetadataEntry);
                                    }
                                }
                                parsableByteArray3.setPosition(i21 + readInt3);
                                i14 = 8;
                                i17 = 1;
                                i18 = 1684108385;
                            }
                            if (!arrayList10.isEmpty()) {
                                metadata = new Metadata(arrayList10);
                                if (mp4Extractor2.readingEditableVideoTracks) {
                                    if (metadata != null && (i19 & 64) != 0 && (findMdtaMetadataEntryWithKey = Sniffer.findMdtaMetadataEntryWithKey(metadata, "editable.tracks.offset")) != null) {
                                        long readUnsignedLongToLong = new ParsableByteArray(findMdtaMetadataEntryWithKey.value).readUnsignedLongToLong();
                                        if (readUnsignedLongToLong > 0) {
                                            mp4Extractor2.edvdAtomOffset = readUnsignedLongToLong;
                                            mp4Extractor2.seekToEdvdAtom = true;
                                            mp4Extractor = mp4Extractor2;
                                            i2 = 1;
                                            arrayDeque = arrayDeque3;
                                            i = 16;
                                            arrayDeque.clear();
                                            if (mp4Extractor.seekToEdvdAtom) {
                                                mp4Extractor.parserState = 2;
                                            }
                                        }
                                    }
                                    i3 = 1;
                                    arrayList = arrayList9;
                                } else {
                                    Log.checkStateNotNull(metadata);
                                    MdtaMetadataEntry findMdtaMetadataEntryWithKey2 = Sniffer.findMdtaMetadataEntryWithKey(metadata, "editable.tracks.samples.location");
                                    if (findMdtaMetadataEntryWithKey2 != null && findMdtaMetadataEntryWithKey2.value[0] == 0) {
                                        mp4Extractor2.sampleOffsetForEditableVideoTracks = mp4Extractor2.edvdAtomOffset + 16;
                                    }
                                    MdtaMetadataEntry findMdtaMetadataEntryWithKey3 = Sniffer.findMdtaMetadataEntryWithKey(metadata, "editable.tracks.map");
                                    Log.checkStateNotNull(findMdtaMetadataEntryWithKey3);
                                    ArrayList editableTrackTypesFromMap = findMdtaMetadataEntryWithKey3.getEditableTrackTypesFromMap();
                                    arrayList = new ArrayList(editableTrackTypesFromMap.size());
                                    int i25 = 0;
                                    while (i25 < editableTrackTypesFromMap.size()) {
                                        int intValue = ((Integer) editableTrackTypesFromMap.get(i25)).intValue();
                                        if (intValue != 0) {
                                            i11 = 1;
                                            i12 = intValue != 1 ? intValue != 2 ? intValue != 3 ? 0 : 4 : 3 : 2;
                                        } else {
                                            i11 = 1;
                                            i12 = 1;
                                        }
                                        arrayList.add(Integer.valueOf(i12));
                                        i25 += i11;
                                    }
                                    i3 = 1;
                                }
                            }
                        }
                    }
                    metadata = null;
                    if (mp4Extractor2.readingEditableVideoTracks) {
                    }
                } else {
                    i3 = i17;
                    arrayList = arrayList9;
                    metadata = null;
                }
                ArrayList arrayList11 = new ArrayList();
                boolean z3 = mp4Extractor2.fileType == i3;
                GaplessInfoHolder gaplessInfoHolder = new GaplessInfoHolder();
                Mp4Box$LeafBox leafBoxOfType4 = mp4Box$ContainerBox.getLeafBoxOfType(1969517665);
                if (leafBoxOfType4 != null) {
                    byte[] bArr3 = BoxParser.opusMagic;
                    ParsableByteArray parsableByteArray4 = leafBoxOfType4.data;
                    int i26 = 8;
                    parsableByteArray4.setPosition(8);
                    Metadata metadata13 = new Metadata(new Metadata.Entry[0]);
                    while (parsableByteArray4.bytesLeft() >= i26) {
                        int i27 = parsableByteArray4.position;
                        int readInt8 = parsableByteArray4.readInt();
                        int readInt9 = parsableByteArray4.readInt();
                        if (readInt9 == 1835365473) {
                            parsableByteArray4.setPosition(i27);
                            int i28 = i27 + readInt8;
                            parsableByteArray4.skipBytes(i26);
                            int i29 = parsableByteArray4.position;
                            parsableByteArray4.skipBytes(4);
                            arrayDeque2 = arrayDeque3;
                            arrayList8 = arrayList11;
                            if (parsableByteArray4.readInt() != 1751411826) {
                                i29 += 4;
                            }
                            parsableByteArray4.setPosition(i29);
                            while (true) {
                                int i30 = parsableByteArray4.position;
                                if (i30 >= i28) {
                                    metadata10 = metadata;
                                    z2 = z3;
                                    arrayList7 = arrayList;
                                    metadata12 = null;
                                    break;
                                }
                                int readInt10 = parsableByteArray4.readInt();
                                if (parsableByteArray4.readInt() == 1768715124) {
                                    break;
                                }
                                parsableByteArray4.setPosition(i30 + readInt10);
                                z3 = z3;
                            }
                            metadata13 = metadata13.copyWithAppendedEntriesFrom(metadata12);
                        } else {
                            metadata10 = metadata;
                            z2 = z3;
                            arrayList7 = arrayList;
                            arrayList8 = arrayList11;
                            arrayDeque2 = arrayDeque3;
                            Metadata metadata14 = null;
                            if (readInt9 == 1936553057) {
                                parsableByteArray4.setPosition(i27);
                                int i31 = i27 + readInt8;
                                parsableByteArray4.skipBytes(12);
                                while (true) {
                                    int i32 = parsableByteArray4.position;
                                    if (i32 >= i31) {
                                        break;
                                    }
                                    int readInt11 = parsableByteArray4.readInt();
                                    if (parsableByteArray4.readInt() != 1935766900) {
                                        parsableByteArray4.setPosition(i32 + readInt11);
                                        metadata14 = null;
                                    } else if (readInt11 >= 16) {
                                        parsableByteArray4.skipBytes(4);
                                        int i33 = -1;
                                        int i34 = 0;
                                        int i35 = 0;
                                        while (i34 < 2) {
                                            int readUnsignedByte = parsableByteArray4.readUnsignedByte();
                                            int readUnsignedByte2 = parsableByteArray4.readUnsignedByte();
                                            if (readUnsignedByte == 0) {
                                                i33 = readUnsignedByte2;
                                                i10 = 1;
                                            } else {
                                                i10 = 1;
                                                if (readUnsignedByte == 1) {
                                                    i35 = readUnsignedByte2;
                                                }
                                            }
                                            i34 += i10;
                                        }
                                        if (i33 == 12) {
                                            i9 = 240;
                                        } else if (i33 == 13) {
                                            i9 = 120;
                                        } else if (i33 != 21) {
                                            i9 = -2147483647;
                                        } else {
                                            if (parsableByteArray4.bytesLeft() >= 8 && parsableByteArray4.position + 8 <= i31) {
                                                int readInt12 = parsableByteArray4.readInt();
                                                int readInt13 = parsableByteArray4.readInt();
                                                if (readInt12 >= 12 && readInt13 == 1936877170) {
                                                    i9 = parsableByteArray4.readUnsignedFixedPoint1616();
                                                    if (i9 != -2147483647) {
                                                        metadata14 = new Metadata(new SmtaMetadataEntry(i9, i35));
                                                    }
                                                }
                                            }
                                            i9 = -2147483647;
                                            if (i9 != -2147483647) {
                                            }
                                        }
                                        if (i9 != -2147483647) {
                                        }
                                    }
                                }
                                metadata14 = null;
                                copyWithAppendedEntriesFrom = metadata13.copyWithAppendedEntriesFrom(metadata14);
                            } else if (readInt9 == -1451722374) {
                                short readShort = parsableByteArray4.readShort();
                                parsableByteArray4.skipBytes(2);
                                String readString = parsableByteArray4.readString(readShort, StandardCharsets.UTF_8);
                                int max = Math.max(readString.lastIndexOf(43), readString.lastIndexOf(45));
                                try {
                                    metadata11 = new Metadata(new Mp4LocationData(Float.parseFloat(readString.substring(0, max)), Float.parseFloat(readString.substring(max, readString.length() - 1))));
                                } catch (IndexOutOfBoundsException | NumberFormatException unused) {
                                    metadata11 = null;
                                }
                                copyWithAppendedEntriesFrom = metadata13.copyWithAppendedEntriesFrom(metadata11);
                            }
                            metadata13 = copyWithAppendedEntriesFrom;
                        }
                        parsableByteArray4.setPosition(i27 + readInt8);
                        i26 = 8;
                        arrayDeque3 = arrayDeque2;
                        arrayList11 = arrayList8;
                        metadata = metadata10;
                        arrayList = arrayList7;
                        z3 = z2;
                    }
                    metadata2 = metadata;
                    z = z3;
                    arrayList2 = arrayList;
                    arrayList3 = arrayList11;
                    arrayDeque = arrayDeque3;
                    gaplessInfoHolder.setFromMetadata(metadata13);
                    metadata3 = metadata13;
                } else {
                    metadata2 = metadata;
                    z = z3;
                    arrayList2 = arrayList;
                    arrayList3 = arrayList11;
                    arrayDeque = arrayDeque3;
                    metadata3 = null;
                }
                Mp4Box$LeafBox leafBoxOfType5 = mp4Box$ContainerBox.getLeafBoxOfType(1836476516);
                leafBoxOfType5.getClass();
                Metadata metadata15 = new Metadata(BoxParser.parseMvhd(leafBoxOfType5.data));
                ArrayList parseTraks = BoxParser.parseTraks(mp4Box$ContainerBox, gaplessInfoHolder, -9223372036854775807L, null, (i19 & 1) != 0, z, new DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0(10));
                mp4Extractor = this;
                if (mp4Extractor.readingEditableVideoTracks) {
                    boolean z4 = arrayList2.size() == parseTraks.size();
                    Locale locale = Locale.US;
                    Log.checkState("The number of auxiliary track types from metadata (" + arrayList2.size() + ") is not same as the number of editable video tracks (" + parseTraks.size() + ")", z4);
                }
                long j5 = -9223372036854775807L;
                long j6 = -9223372036854775807L;
                int i36 = -1;
                int i37 = 0;
                int i38 = 0;
                while (i37 < parseTraks.size()) {
                    TrackSampleTable trackSampleTable = (TrackSampleTable) parseTraks.get(i37);
                    if (trackSampleTable.sampleCount == 0) {
                        metadata7 = metadata3;
                        metadata8 = metadata15;
                        arrayList4 = parseTraks;
                        arrayList6 = arrayList3;
                        metadata9 = metadata2;
                        i4 = 1;
                    } else {
                        Track track = trackSampleTable.track;
                        Metadata metadata16 = metadata3;
                        Metadata metadata17 = metadata15;
                        long j7 = track.durationUs;
                        if (j7 == j5) {
                            j7 = trackSampleTable.durationUs;
                        }
                        long max2 = Math.max(j6, j7);
                        ExtractorOutput extractorOutput = mp4Extractor.extractorOutput;
                        int i39 = i38 + 1;
                        int i40 = track.type;
                        Mp4Track mp4Track = new Mp4Track(track, trackSampleTable, extractorOutput.track(i38, i40));
                        Format format = track.format;
                        boolean equals = "audio/true-hd".equals(format.sampleMimeType);
                        int i41 = trackSampleTable.maximumSize;
                        int i42 = equals ? i41 * 16 : i41 + 30;
                        Format.Builder buildUpon = format.buildUpon();
                        buildUpon.maxInputSize = i42;
                        if (i40 == 2) {
                            int i43 = i19 & 8;
                            int i44 = format.roleFlags;
                            if (i43 != 0) {
                                arrayList4 = parseTraks;
                                i44 |= i36 == -1 ? 1 : 2;
                            } else {
                                arrayList4 = parseTraks;
                            }
                            if (format.frameRate == -1.0f && j7 > 0 && (i8 = trackSampleTable.sampleCount) > 0) {
                                buildUpon.frameRate = i8 / (j7 / 1000000.0f);
                            }
                            if (mp4Extractor.readingEditableVideoTracks) {
                                i44 |= 32768;
                                arrayList5 = arrayList2;
                                buildUpon.auxiliaryTrackType = ((Integer) arrayList5.get(i37)).intValue();
                            } else {
                                arrayList5 = arrayList2;
                            }
                            buildUpon.roleFlags = i44;
                        } else {
                            arrayList4 = parseTraks;
                            arrayList5 = arrayList2;
                        }
                        if (i40 == 1 && (i6 = gaplessInfoHolder.encoderDelay) != -1 && (i7 = gaplessInfoHolder.encoderPadding) != -1) {
                            buildUpon.encoderDelay = i6;
                            buildUpon.encoderPadding = i7;
                        }
                        ArrayList arrayList12 = mp4Extractor.slowMotionMetadataEntries;
                        if (arrayList12.isEmpty()) {
                            metadata5 = metadata16;
                            metadata6 = metadata17;
                            metadata4 = null;
                        } else {
                            metadata4 = new Metadata(arrayList12);
                            metadata5 = metadata16;
                            metadata6 = metadata17;
                        }
                        Metadata[] metadataArr = {metadata4, metadata5, metadata6};
                        arrayList2 = arrayList5;
                        Metadata metadata18 = new Metadata(new Metadata.Entry[0]);
                        metadata7 = metadata5;
                        if (metadata2 != null) {
                            metadata9 = metadata2;
                            int i45 = 0;
                            while (true) {
                                Metadata.Entry[] entryArr = metadata9.entries;
                                metadata8 = metadata6;
                                if (i45 >= entryArr.length) {
                                    break;
                                }
                                Metadata.Entry entry = entryArr[i45];
                                if (entry instanceof MdtaMetadataEntry) {
                                    MdtaMetadataEntry mdtaMetadataEntry2 = (MdtaMetadataEntry) entry;
                                    j3 = max2;
                                    if (!mdtaMetadataEntry2.key.equals("com.android.capture.fps")) {
                                        i5 = 1;
                                        copyWithAppendedEntries = metadata18.copyWithAppendedEntries(mdtaMetadataEntry2);
                                    } else if (i40 == 2) {
                                        i5 = 1;
                                        copyWithAppendedEntries = metadata18.copyWithAppendedEntries(mdtaMetadataEntry2);
                                    }
                                    metadata18 = copyWithAppendedEntries;
                                    i45 += i5;
                                    metadata6 = metadata8;
                                    max2 = j3;
                                } else {
                                    j3 = max2;
                                }
                                i5 = 1;
                                i45 += i5;
                                metadata6 = metadata8;
                                max2 = j3;
                            }
                            j2 = max2;
                        } else {
                            metadata8 = metadata6;
                            j2 = max2;
                            metadata9 = metadata2;
                        }
                        for (int i46 = 0; i46 < 3; i46++) {
                            metadata18 = metadata18.copyWithAppendedEntriesFrom(metadataArr[i46]);
                        }
                        if (metadata18.entries.length > 0) {
                            buildUpon.metadata = metadata18;
                        }
                        mp4Track.trackOutput.format(new Format(buildUpon));
                        if (i40 == 2 && i36 == -1) {
                            i36 = arrayList3.size();
                        }
                        arrayList6 = arrayList3;
                        arrayList6.add(mp4Track);
                        i38 = i39;
                        j6 = j2;
                        i4 = 1;
                    }
                    i37 += i4;
                    arrayList3 = arrayList6;
                    metadata2 = metadata9;
                    metadata3 = metadata7;
                    metadata15 = metadata8;
                    parseTraks = arrayList4;
                    j5 = -9223372036854775807L;
                }
                i = 16;
                mp4Extractor.firstVideoTrackIndex = i36;
                mp4Extractor.durationUs = j6;
                Mp4Track[] mp4TrackArr = (Mp4Track[]) arrayList3.toArray(new Mp4Track[0]);
                mp4Extractor.tracks = mp4TrackArr;
                long[][] jArr = new long[mp4TrackArr.length][];
                int[] iArr = new int[mp4TrackArr.length];
                long[] jArr2 = new long[mp4TrackArr.length];
                boolean[] zArr = new boolean[mp4TrackArr.length];
                for (int i47 = 0; i47 < mp4TrackArr.length; i47++) {
                    jArr[i47] = new long[mp4TrackArr[i47].sampleTable.sampleCount];
                    jArr2[i47] = mp4TrackArr[i47].sampleTable.timestampsUs[0];
                }
                int i48 = 0;
                while (i48 < mp4TrackArr.length) {
                    long j8 = Long.MAX_VALUE;
                    int i49 = -1;
                    for (int i50 = 0; i50 < mp4TrackArr.length; i50++) {
                        if (!zArr[i50]) {
                            long j9 = jArr2[i50];
                            if (j9 <= j8) {
                                i49 = i50;
                                j8 = j9;
                            }
                        }
                    }
                    int i51 = iArr[i49];
                    long[] jArr3 = jArr[i49];
                    jArr3[i51] = j4;
                    TrackSampleTable trackSampleTable2 = mp4TrackArr[i49].sampleTable;
                    j4 += trackSampleTable2.sizes[i51];
                    int i52 = i51 + 1;
                    iArr[i49] = i52;
                    if (i52 < jArr3.length) {
                        jArr2[i49] = trackSampleTable2.timestampsUs[i52];
                    } else {
                        zArr[i49] = true;
                        i48++;
                    }
                }
                i2 = 1;
                mp4Extractor.accumulatedSampleSizes = jArr;
                mp4Extractor.extractorOutput.endTracks();
                mp4Extractor.extractorOutput.seekMap(mp4Extractor);
                arrayDeque.clear();
                if (mp4Extractor.seekToEdvdAtom) {
                }
            } else {
                mp4Extractor = mp4Extractor2;
                i = i15;
                i2 = i17;
                if (!arrayDeque3.isEmpty()) {
                    ((Mp4Box$ContainerBox) arrayDeque3.peek()).containerChildren.add(mp4Box$ContainerBox);
                }
            }
            mp4Extractor2 = mp4Extractor;
            i17 = i2;
            i15 = i;
            i13 = 4;
            i14 = 8;
            i16 = 12;
        }
        Mp4Extractor mp4Extractor3 = mp4Extractor2;
        if (mp4Extractor3.parserState != 2) {
            mp4Extractor3.parserState = 0;
            mp4Extractor3.atomHeaderBytesRead = 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x001b, code lost:
    
        if (r11 == 1) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0414, code lost:
    
        r6 = r42.atomSize - r42.atomHeaderBytesRead;
        r8 = r43.getPosition() + r6;
        r3 = r42.atomData;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0422, code lost:
    
        if (r3 == null) goto L239;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0424, code lost:
    
        r43.readFully(r3.data, r42.atomHeaderBytesRead, (int) r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0431, code lost:
    
        if (r42.atomType != 1718909296) goto L236;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0433, code lost:
    
        r42.seenFtypAtom = true;
        r3.setPosition(8);
        r6 = r3.readInt();
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0445, code lost:
    
        if (r6 == 1751476579) goto L220;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0447, code lost:
    
        if (r6 == 1903435808) goto L219;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0449, code lost:
    
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x044e, code lost:
    
        if (r6 == 0) goto L223;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0451, code lost:
    
        r3.skipBytes(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0459, code lost:
    
        if (r3.bytesLeft() <= 0) goto L387;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x045b, code lost:
    
        r6 = r3.readInt();
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x045f, code lost:
    
        if (r6 == 1751476579) goto L231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0461, code lost:
    
        if (r6 == 1903435808) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0463, code lost:
    
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0468, code lost:
    
        if (r6 == 0) goto L391;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0465, code lost:
    
        r6 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0467, code lost:
    
        r6 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x046b, code lost:
    
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x046c, code lost:
    
        r42.fileType = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x049e, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x04a8, code lost:
    
        processAtomEnded(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x04ad, code lost:
    
        if (r42.seekToEdvdAtom == false) goto L252;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x04af, code lost:
    
        r42.readingEditableVideoTracks = true;
        r44.position = r42.edvdAtomOffset;
        r42.seekToEdvdAtom = false;
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x04ba, code lost:
    
        if (r3 == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x04bf, code lost:
    
        if (r42.parserState == 2) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x04c1, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x04c3, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x044b, code lost:
    
        r6 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x044d, code lost:
    
        r6 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0473, code lost:
    
        if (r12.isEmpty() != false) goto L247;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0475, code lost:
    
        ((androidx.media3.container.Mp4Box$ContainerBox) r12.peek()).leafChildren.add(new androidx.media3.container.Mp4Box$LeafBox(r42.atomType, r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x048a, code lost:
    
        if (r42.seenFtypAtom != false) goto L244;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0491, code lost:
    
        if (r42.atomType != 1835295092) goto L244;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0493, code lost:
    
        r42.fileType = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0498, code lost:
    
        if (r6 >= 262144) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x049a, code lost:
    
        r43.skipFully((int) r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x04a0, code lost:
    
        r44.position = r43.getPosition() + r6;
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x001f, code lost:
    
        if (r11 == r8) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0021, code lost:
    
        if (r11 != r4) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0023, code lost:
    
        r3 = r42.slowMotionMetadataEntries;
        r11 = r42.sefReader;
        r12 = r11.readerState;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0029, code lost:
    
        if (r12 == 0) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x002b, code lost:
    
        if (r12 == 1) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x002d, code lost:
    
        r14 = r11.dataReferences;
        r6 = 2816;
        r5 = 2192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0035, code lost:
    
        if (r12 == r8) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0037, code lost:
    
        if (r12 != r4) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0039, code lost:
    
        r17 = r43.getPosition();
        r11 = (int) ((r43.getLength() - r43.getPosition()) - r11.tailLength);
        r12 = new androidx.media3.common.util.ParsableByteArray(r11);
        r43.readFully(r12.data, r7, r11);
        r1 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x005c, code lost:
    
        if (r1 >= r14.size()) goto L393;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x005e, code lost:
    
        r8 = (androidx.media3.extractor.mp4.SefReader.DataReference) r14.get(r1);
        r12.setPosition((int) (r8.startOffset - r17));
        r12.skipBytes(r9);
        r10 = r12.readLittleEndianInt();
        r11 = java.nio.charset.StandardCharsets.UTF_8;
        r9 = r12.readString(r10, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x007d, code lost:
    
        switch(r9.hashCode()) {
            case -1711564334: goto L39;
            case -1332107749: goto L35;
            case -1251387154: goto L31;
            case -830665521: goto L27;
            case 1760745220: goto L23;
            default: goto L22;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x0080, code lost:
    
        r7 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x00b8, code lost:
    
        switch(r7) {
            case 0: goto L51;
            case 1: goto L50;
            case 2: goto L49;
            case 3: goto L48;
            case 4: goto L46;
            default: goto L395;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x00c2, code lost:
    
        r7 = 2817;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x00d0, code lost:
    
        r8 = r8.size - (r10 + 8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x00d4, code lost:
    
        if (r7 == 2192) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x00d6, code lost:
    
        if (r7 == 2816) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x00d8, code lost:
    
        if (r7 == 2817) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x00dc, code lost:
    
        if (r7 == 2819) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x00e0, code lost:
    
        if (r7 != 2820) goto L394;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x00e8, code lost:
    
        throw new java.lang.IllegalStateException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x0158, code lost:
    
        r1 = r1 + 1;
        r9 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x00eb, code lost:
    
        r7 = new java.util.ArrayList();
        r8 = androidx.media3.extractor.mp4.SefReader.ASTERISK_SPLITTER.splitToList(r12.readString(r8, r11));
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x00ff, code lost:
    
        if (r9 >= r8.size()) goto L396;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x0101, code lost:
    
        r10 = androidx.media3.extractor.mp4.SefReader.COLON_SPLITTER.splitToList((java.lang.CharSequence) r8.get(r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x0111, code lost:
    
        if (r10.size() != r4) goto L392;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x0114, code lost:
    
        r7.add(new androidx.media3.extractor.metadata.mp4.SlowMotionData.Segment(1 << (java.lang.Integer.parseInt((java.lang.String) r10.get(2)) - 1), java.lang.Long.parseLong((java.lang.String) r10.get(0)), java.lang.Long.parseLong((java.lang.String) r10.get(1))));
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x0142, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x0144, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x0149, code lost:
    
        throw androidx.media3.common.ParserException.createForMalformedContainer(r0, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x014e, code lost:
    
        throw androidx.media3.common.ParserException.createForMalformedContainer(null, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x014f, code lost:
    
        r3.add(new androidx.media3.extractor.metadata.mp4.SlowMotionData(r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x00c6, code lost:
    
        r7 = 2820;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x00c9, code lost:
    
        r7 = 2816;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x00cb, code lost:
    
        r7 = 2819;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x00ce, code lost:
    
        r7 = 2192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x00c1, code lost:
    
        throw androidx.media3.common.ParserException.createForMalformedContainer(null, "Invalid SEF name");
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0088, code lost:
    
        if (r9.equals("Super_SlowMotion_BGM") != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x008b, code lost:
    
        r7 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x0093, code lost:
    
        if (r9.equals("Super_SlowMotion_Deflickering_On") != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0096, code lost:
    
        r7 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x009e, code lost:
    
        if (r9.equals("Super_SlowMotion_Data") != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x00a1, code lost:
    
        r7 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x00a9, code lost:
    
        if (r9.equals("Super_SlowMotion_Edit_Data") != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x00ac, code lost:
    
        r7 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x00b4, code lost:
    
        if (r9.equals("SlowMotion_Data") != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x00b7, code lost:
    
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x015d, code lost:
    
        r44.position = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x0161, code lost:
    
        r1 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x022c, code lost:
    
        if (r44.position != 0) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x022e, code lost:
    
        r42.parserState = 0;
        r42.atomHeaderBytesRead = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x0233, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x0169, code lost:
    
        throw new java.lang.IllegalStateException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x016a, code lost:
    
        r7 = r43.getLength();
        r3 = r11.tailLength - 20;
        r9 = new androidx.media3.common.util.ParsableByteArray(r3);
        r43.readFully(r9.data, 0, r3);
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x0180, code lost:
    
        if (r1 >= (r3 / 12)) goto L397;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x0182, code lost:
    
        r9.skipBytes(2);
        r10 = r9.readLittleEndianShort();
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x018a, code lost:
    
        if (r10 == r5) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x018c, code lost:
    
        if (r10 == r6) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x018e, code lost:
    
        if (r10 == 2817) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x0194, code lost:
    
        if (r10 == 2819) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x0196, code lost:
    
        if (r10 == 2820) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x0198, code lost:
    
        r9.skipBytes(8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x01bb, code lost:
    
        r1 = r1 + 1;
        r5 = 2192;
        r6 = 2816;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x01a3, code lost:
    
        r14.add(new androidx.media3.extractor.mp4.SefReader.DataReference((r7 - r11.tailLength) - r9.readLittleEndianInt(), r9.readLittleEndianInt()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x01c5, code lost:
    
        if (r14.isEmpty() == false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x01c7, code lost:
    
        r44.position = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:0x01cd, code lost:
    
        r11.readerState = r4;
        r44.position = ((androidx.media3.extractor.mp4.SefReader.DataReference) r14.get(0)).startOffset;
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x01db, code lost:
    
        r4 = new androidx.media3.common.util.ParsableByteArray(8);
        r43.readFully(r4.data, r7, 8);
        r11.tailLength = r4.readLittleEndianInt() + 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x01f6, code lost:
    
        if (r4.readInt() == 1397048916) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x01f8, code lost:
    
        r44.position = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x01fe, code lost:
    
        r44.position = r43.getPosition() - (r11.tailLength - 12);
        r11.readerState = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x020f, code lost:
    
        r3 = r43.getLength();
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x0215, code lost:
    
        if (r3 == (-1)) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x0219, code lost:
    
        if (r3 >= 8) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x021c, code lost:
    
        r3 = r3 - 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x0221, code lost:
    
        r44.position = r3;
        r1 = 1;
        r11.readerState = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x021f, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x0239, code lost:
    
        throw new java.lang.IllegalStateException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x023a, code lost:
    
        r4 = r43.getPosition();
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x0241, code lost:
    
        if (r42.sampleTrackIndex != (-1)) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x0243, code lost:
    
        r8 = -1;
        r9 = -1;
        r10 = true;
        r11 = true;
        r12 = 0;
        r16 = Long.MAX_VALUE;
        r25 = Long.MAX_VALUE;
        r27 = Long.MAX_VALUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x0257, code lost:
    
        r3 = r42.tracks;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x025a, code lost:
    
        if (r12 >= r3.length) goto L398;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x025c, code lost:
    
        r3 = r3[r12];
        r13 = r3.sampleIndex;
        r3 = r3.sampleTable;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x0264, code lost:
    
        if (r13 != r3.sampleCount) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x029c, code lost:
    
        r12 = r12 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x0268, code lost:
    
        r6 = r3.offsets[r13];
        r3 = r42.accumulatedSampleSizes;
        r18 = androidx.media3.common.util.Util.SDK_INT;
        r33 = r3[r12][r13];
        r6 = r6 - r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x0279, code lost:
    
        if (r6 < 0) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x027d, code lost:
    
        if (r6 < 262144) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x0280, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x0283, code lost:
    
        if (r3 != false) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x0285, code lost:
    
        if (r11 != false) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x028d, code lost:
    
        r11 = r3;
        r27 = r6;
        r9 = r12;
        r25 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x0295, code lost:
    
        if (r33 >= r16) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x0297, code lost:
    
        r10 = r3;
        r8 = r12;
        r16 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:316:0x0287, code lost:
    
        if (r3 != r11) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x028b, code lost:
    
        if (r6 >= r27) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x0282, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x02a6, code lost:
    
        if (r16 == Long.MAX_VALUE) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x02a8, code lost:
    
        if (r10 == false) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x02b1, code lost:
    
        if (r25 >= (r16 + 10485760)) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x02b4, code lost:
    
        r42.sampleTrackIndex = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x02b7, code lost:
    
        if (r8 != (-1)) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x02b9, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x02b3, code lost:
    
        r8 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x02bc, code lost:
    
        r3 = r42.tracks[r42.sampleTrackIndex];
        r13 = r3.trackOutput;
        r12 = r3.sampleIndex;
        r11 = r3.sampleTable;
        r6 = r11.offsets[r12] + r42.sampleOffsetForEditableVideoTracks;
        r8 = r11.sizes[r12];
        r4 = (r6 - r4) + r42.sampleBytesRead;
     */
    /* JADX WARN: Code restructure failed: missing block: B:331:0x02dd, code lost:
    
        if (r4 < 0) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x02e1, code lost:
    
        if (r4 < 262144) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x02e5, code lost:
    
        r2 = r3.track;
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x02ea, code lost:
    
        if (r2.sampleTransformation != 1) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x02ec, code lost:
    
        r4 = r4 + 8;
        r8 = r8 - 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x02f0, code lost:
    
        r43.skipFully((int) r4);
        r4 = r2.format;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x02fe, code lost:
    
        if (java.util.Objects.equals(r4.sampleMimeType, "video/avc") != false) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x0300, code lost:
    
        r5 = 1;
        r42.isSampleDependedOn = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x0305, code lost:
    
        r2 = r2.nalUnitLengthFieldLength;
        r10 = r3.trueHdSampleRechunker;
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x0309, code lost:
    
        if (r2 == 0) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x030b, code lost:
    
        r4 = r42.nalPrefix;
        r6 = r4.data;
        r6[0] = 0;
        r6[r5] = 0;
        r6[2] = 0;
        r7 = r2 + 1;
        r9 = 4 - r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x031e, code lost:
    
        if (r42.sampleBytesWritten >= r8) goto L402;
     */
    /* JADX WARN: Code restructure failed: missing block: B:345:0x0320, code lost:
    
        r2 = r42.sampleCurrentNalBytesRemaining;
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x0322, code lost:
    
        if (r2 != 0) goto L400;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x0366, code lost:
    
        r2 = r13.sampleData((androidx.media3.common.DataReader) r43, r2, false);
        r42.sampleBytesRead += r2;
        r42.sampleBytesWritten += r2;
        r42.sampleCurrentNalBytesRemaining -= r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x0324, code lost:
    
        r43.readFully(r6, r9, r7);
        r42.sampleBytesRead += r7;
        r4.setPosition(0);
        r5 = r4.readInt();
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x0335, code lost:
    
        if (r5 < 1) goto L401;
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x0337, code lost:
    
        r42.sampleCurrentNalBytesRemaining = r5 - 1;
        r5 = r42.nalStartCode;
        r5.setPosition(0);
        r13.sampleData(r5, 4, 0);
        r13.sampleData(r4, 1, 0);
        r42.sampleBytesWritten += 5;
        r8 = r8 + r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x0350, code lost:
    
        if (r42.isSampleDependedOn != false) goto L407;
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x0358, code lost:
    
        if (androidx.media3.container.NalUnitUtil.isH264NalUnitDependedOn(r6[4]) == false) goto L408;
     */
    /* JADX WARN: Code restructure failed: missing block: B:360:0x035a, code lost:
    
        r42.isSampleDependedOn = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:366:0x0365, code lost:
    
        throw androidx.media3.common.ParserException.createForMalformedContainer(null, "Invalid NAL length");
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x037b, code lost:
    
        r1 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:369:0x03bc, code lost:
    
        r4 = r11.timestampsUs[r12];
        r2 = r11.flags[r12];
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x03c6, code lost:
    
        if (r42.isSampleDependedOn != false) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x03c8, code lost:
    
        r2 = r2 | 67108864;
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x03cb, code lost:
    
        if (r10 == null) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x03cd, code lost:
    
        r10.sampleMetadata(r13, r4, r2, r1, 0, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x03e4, code lost:
    
        if ((r12 + 1) != r11.sampleCount) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:375:0x03e6, code lost:
    
        r10.outputPendingSampleMetadata(r13, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x03f5, code lost:
    
        r3.sampleIndex++;
        r42.sampleTrackIndex = -1;
        r42.sampleBytesRead = 0;
        r42.sampleBytesWritten = 0;
        r42.sampleCurrentNalBytesRemaining = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:377:0x0407, code lost:
    
        if ((r14 & 32) != 0) goto L207;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x0409, code lost:
    
        r10 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x040c, code lost:
    
        r42.isSampleDependedOn = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:380:?, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:381:0x040b, code lost:
    
        r10 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x03eb, code lost:
    
        r13.sampleMetadata(r4, r2, r1, 0, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x0385, code lost:
    
        if ("audio/ac4".equals(r4.sampleMimeType) == false) goto L191;
     */
    /* JADX WARN: Code restructure failed: missing block: B:386:0x0389, code lost:
    
        if (r42.sampleBytesWritten != 0) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x038b, code lost:
    
        androidx.media3.extractor.AacUtil.getAc4SampleHeader(r8, r15);
        r5 = 7;
        r13.sampleData(r15, 7, 0);
        r42.sampleBytesWritten += 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:388:0x039a, code lost:
    
        r8 = r8 + r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:390:0x03a1, code lost:
    
        r2 = r42.sampleBytesWritten;
     */
    /* JADX WARN: Code restructure failed: missing block: B:391:0x03a3, code lost:
    
        if (r2 >= r8) goto L410;
     */
    /* JADX WARN: Code restructure failed: missing block: B:392:0x03a5, code lost:
    
        r2 = r13.sampleData((androidx.media3.common.DataReader) r43, r8 - r2, false);
        r42.sampleBytesRead += r2;
        r42.sampleBytesWritten += r2;
        r42.sampleCurrentNalBytesRemaining -= r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:394:0x0399, code lost:
    
        r5 = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:395:0x039c, code lost:
    
        if (r10 == null) goto L411;
     */
    /* JADX WARN: Code restructure failed: missing block: B:396:0x039e, code lost:
    
        r10.startSample(r43);
     */
    /* JADX WARN: Code restructure failed: missing block: B:397:0x0304, code lost:
    
        r5 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:398:0x0410, code lost:
    
        r44.position = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:399:0x0413, code lost:
    
        return 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x06d0 A[LOOP:1: B:3:0x000a->B:20:0x06d0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x06ce A[SYNTHETIC] */
    @Override // androidx.media3.extractor.Extractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int read(ExtractorInput extractorInput, PositionHolder positionHolder) {
        boolean z;
        int i;
        Mp4Box$ContainerBox mp4Box$ContainerBox;
        int i2;
        int i3;
        boolean z2;
        int i4 = 3;
        do {
            int i5 = 0;
            int i6 = 2;
            int i7 = 4;
            while (true) {
                int i8 = this.parserState;
                ArrayDeque arrayDeque = this.containerAtoms;
                int i9 = this.flags;
                ParsableByteArray parsableByteArray = this.scratch;
                if (i8 != 0) {
                    break;
                }
                int i10 = this.atomHeaderBytesRead;
                ParsableByteArray parsableByteArray2 = this.atomHeader;
                if (i10 != 0) {
                    i = 2;
                } else if (extractorInput.readFully(parsableByteArray2.data, 0, 8, true)) {
                    i = 2;
                    this.atomHeaderBytesRead = 8;
                    parsableByteArray2.setPosition(0);
                    this.atomSize = parsableByteArray2.readUnsignedInt();
                    this.atomType = parsableByteArray2.readInt();
                } else {
                    i = 2;
                    if (this.fileType == 2 && (i9 & 2) != 0) {
                        TrackOutput track = this.extractorOutput.track(0, 4);
                        MotionPhotoMetadata motionPhotoMetadata = this.motionPhotoMetadata;
                        Metadata metadata = motionPhotoMetadata == null ? null : new Metadata(motionPhotoMetadata);
                        Format.Builder builder = new Format.Builder();
                        builder.metadata = metadata;
                        track.format(new Format(builder));
                        this.extractorOutput.endTracks();
                        this.extractorOutput.seekMap(new SeekMap.Unseekable(-9223372036854775807L));
                    }
                    i3 = 0;
                    i2 = 4;
                    z2 = false;
                    if (z2) {
                        return -1;
                    }
                    i5 = i3;
                    i6 = i;
                    i7 = i2;
                    i4 = 3;
                }
                long j = this.atomSize;
                if (j == 1) {
                    extractorInput.readFully(parsableByteArray2.data, 8, 8);
                    this.atomHeaderBytesRead += 8;
                    this.atomSize = parsableByteArray2.readUnsignedLongToLong();
                } else if (j == 0) {
                    long length = extractorInput.getLength();
                    if (length == -1 && (mp4Box$ContainerBox = (Mp4Box$ContainerBox) arrayDeque.peek()) != null) {
                        length = mp4Box$ContainerBox.endPosition;
                    }
                    if (length != -1) {
                        this.atomSize = (length - extractorInput.getPosition()) + this.atomHeaderBytesRead;
                    }
                }
                long j2 = this.atomSize;
                int i11 = this.atomHeaderBytesRead;
                if (j2 < i11) {
                    throw ParserException.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
                }
                int i12 = this.atomType;
                if (i12 == 1836019574 || i12 == 1953653099 || i12 == 1835297121 || i12 == 1835626086 || i12 == 1937007212 || i12 == 1701082227 || i12 == 1835365473 || i12 == 1701082724) {
                    long position = extractorInput.getPosition();
                    long j3 = this.atomSize;
                    long j4 = this.atomHeaderBytesRead;
                    long j5 = (position + j3) - j4;
                    if (j3 == j4 || this.atomType != 1835365473) {
                        i2 = 4;
                    } else {
                        parsableByteArray.reset(8);
                        extractorInput.peekFully(parsableByteArray.data, 0, 8);
                        byte[] bArr = BoxParser.opusMagic;
                        int i13 = parsableByteArray.position;
                        i2 = 4;
                        parsableByteArray.skipBytes(4);
                        if (parsableByteArray.readInt() != 1751411826) {
                            i13 += 4;
                        }
                        parsableByteArray.setPosition(i13);
                        extractorInput.skipFully(parsableByteArray.position);
                        extractorInput.resetPeekPosition();
                    }
                    arrayDeque.push(new Mp4Box$ContainerBox(j5, this.atomType));
                    if (this.atomSize == this.atomHeaderBytesRead) {
                        processAtomEnded(j5);
                        i3 = 0;
                    } else {
                        i3 = 0;
                        this.parserState = 0;
                        this.atomHeaderBytesRead = 0;
                    }
                } else {
                    if (i12 == 1835296868 || i12 == 1836476516 || i12 == 1751411826 || i12 == 1937011556 || i12 == 1937011827 || i12 == 1937011571 || i12 == 1668576371 || i12 == 1701606260 || i12 == 1937011555 || i12 == 1937011578 || i12 == 1937013298 || i12 == 1937007471 || i12 == 1668232756 || i12 == 1953196132 || i12 == 1718909296 || i12 == 1969517665 || i12 == 1801812339 || i12 == 1768715124) {
                        Log.checkState(i11 == 8);
                        Log.checkState(this.atomSize <= 2147483647L);
                        ParsableByteArray parsableByteArray3 = new ParsableByteArray((int) this.atomSize);
                        System.arraycopy(parsableByteArray2.data, 0, parsableByteArray3.data, 0, 8);
                        this.atomData = parsableByteArray3;
                        this.parserState = 1;
                    } else {
                        long position2 = extractorInput.getPosition();
                        long j6 = this.atomHeaderBytesRead;
                        long j7 = position2 - j6;
                        if (this.atomType == 1836086884) {
                            this.motionPhotoMetadata = new MotionPhotoMetadata(0L, j7, -9223372036854775807L, j7 + j6, this.atomSize - j6);
                        }
                        this.atomData = null;
                        this.parserState = 1;
                    }
                    i3 = 0;
                    i2 = 4;
                }
                z2 = true;
                if (z2) {
                }
            }
        } while (!z);
        return 1;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void release() {
    }

    @Override // androidx.media3.extractor.Extractor
    public final void seek(long j, long j2) {
        this.containerAtoms.clear();
        this.atomHeaderBytesRead = 0;
        this.sampleTrackIndex = -1;
        this.sampleBytesRead = 0;
        this.sampleBytesWritten = 0;
        this.sampleCurrentNalBytesRemaining = 0;
        this.isSampleDependedOn = (this.flags & 32) == 0;
        if (j == 0) {
            if (this.parserState != 3) {
                this.parserState = 0;
                this.atomHeaderBytesRead = 0;
                return;
            } else {
                SefReader sefReader = this.sefReader;
                sefReader.dataReferences.clear();
                sefReader.readerState = 0;
                this.slowMotionMetadataEntries.clear();
                return;
            }
        }
        for (Mp4Track mp4Track : this.tracks) {
            TrackSampleTable trackSampleTable = mp4Track.sampleTable;
            int binarySearchFloor = Util.binarySearchFloor(trackSampleTable.timestampsUs, j2, false);
            while (true) {
                if (binarySearchFloor < 0) {
                    binarySearchFloor = -1;
                    break;
                } else if ((trackSampleTable.flags[binarySearchFloor] & 1) != 0) {
                    break;
                } else {
                    binarySearchFloor--;
                }
            }
            if (binarySearchFloor == -1) {
                binarySearchFloor = trackSampleTable.getIndexOfLaterOrEqualSynchronizationSample(j2);
            }
            mp4Track.sampleIndex = binarySearchFloor;
            TrueHdSampleRechunker trueHdSampleRechunker = mp4Track.trueHdSampleRechunker;
            if (trueHdSampleRechunker != null) {
                trueHdSampleRechunker.foundSyncframe = false;
                trueHdSampleRechunker.chunkSampleCount = 0;
            }
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean sniff(ExtractorInput extractorInput) {
        RegularImmutableList regularImmutableList;
        SniffFailure sniffInternal = Sniffer.sniffInternal(extractorInput, false, (this.flags & 2) != 0);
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
