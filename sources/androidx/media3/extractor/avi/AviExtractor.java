package androidx.media3.extractor.avi;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.media3.common.DataReader;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.Ac4Util$SyncFrameInfo;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import coil.ImageLoader$Builder;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.collect.ImmutableList;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import okio.Path;

/* loaded from: classes.dex */
public final class AviExtractor implements Extractor {
    public AviMainHeaderChunk aviHeader;
    public final Ac4Util$SyncFrameInfo chunkHeaderHolder;
    public ChunkReader[] chunkReaders;
    public ChunkReader currentChunkReader;
    public long durationUs;
    public ExtractorOutput extractorOutput;
    public int hdrlSize;
    public int idx1BodySize;
    public long moviEnd;
    public long moviStart;
    public final boolean parseSubtitlesDuringExtraction;
    public long pendingReposition;
    public final ParsableByteArray scratch;
    public boolean seekMapHasBeenOutput;
    public int state;
    public final Path.Companion subtitleParserFactory;

    public AviExtractor(int i, Path.Companion companion) {
        this.subtitleParserFactory = companion;
        this.parseSubtitlesDuringExtraction = (i & 1) == 0;
        this.scratch = new ParsableByteArray(12);
        this.chunkHeaderHolder = new Ac4Util$SyncFrameInfo();
        this.extractorOutput = new Path.Companion(6);
        this.chunkReaders = new ChunkReader[0];
        this.moviStart = -1L;
        this.moviEnd = -1L;
        this.hdrlSize = -1;
        this.durationUs = -9223372036854775807L;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void init(ExtractorOutput extractorOutput) {
        this.state = 0;
        if (this.parseSubtitlesDuringExtraction) {
            extractorOutput = new ImageLoader$Builder(extractorOutput, this.subtitleParserFactory);
        }
        this.extractorOutput = extractorOutput;
        this.pendingReposition = -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0109  */
    @Override // androidx.media3.extractor.Extractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int read(ExtractorInput extractorInput, PositionHolder positionHolder) {
        boolean z;
        ChunkReader chunkReader;
        long j;
        ChunkReader chunkReader2;
        long j2 = this.pendingReposition;
        int i = 0;
        if (j2 != -1) {
            long j3 = ((DefaultExtractorInput) extractorInput).position;
            if (j2 < j3 || j2 > 262144 + j3) {
                positionHolder.position = j2;
                z = true;
                this.pendingReposition = -1L;
                if (!z) {
                    return 1;
                }
                int i2 = this.state;
                ChunkReader chunkReader3 = null;
                Ac4Util$SyncFrameInfo ac4Util$SyncFrameInfo = this.chunkHeaderHolder;
                ParsableByteArray parsableByteArray = this.scratch;
                switch (i2) {
                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                        if (!sniff(extractorInput)) {
                            throw ParserException.createForMalformedContainer(null, "AVI Header List not found");
                        }
                        ((DefaultExtractorInput) extractorInput).skipFully(12);
                        this.state = 1;
                        return 0;
                    case 1:
                        ((DefaultExtractorInput) extractorInput).readFully(parsableByteArray.data, 0, 12, false);
                        parsableByteArray.setPosition(0);
                        ac4Util$SyncFrameInfo.getClass();
                        ac4Util$SyncFrameInfo.sampleRate = parsableByteArray.readLittleEndianInt();
                        ac4Util$SyncFrameInfo.frameSize = parsableByteArray.readLittleEndianInt();
                        ac4Util$SyncFrameInfo.sampleCount = 0;
                        if (ac4Util$SyncFrameInfo.sampleRate != 1414744396) {
                            throw ParserException.createForMalformedContainer(null, "LIST expected, found: " + ac4Util$SyncFrameInfo.sampleRate);
                        }
                        int readLittleEndianInt = parsableByteArray.readLittleEndianInt();
                        ac4Util$SyncFrameInfo.sampleCount = readLittleEndianInt;
                        if (readLittleEndianInt == 1819436136) {
                            this.hdrlSize = ac4Util$SyncFrameInfo.frameSize;
                            this.state = 2;
                            return 0;
                        }
                        throw ParserException.createForMalformedContainer(null, "hdrl expected, found: " + ac4Util$SyncFrameInfo.sampleCount);
                    case 2:
                        int i3 = this.hdrlSize - 4;
                        ParsableByteArray parsableByteArray2 = new ParsableByteArray(i3);
                        ((DefaultExtractorInput) extractorInput).readFully(parsableByteArray2.data, 0, i3, false);
                        ListChunk parseFrom = ListChunk.parseFrom(1819436136, parsableByteArray2);
                        int i4 = parseFrom.type;
                        if (i4 != 1819436136) {
                            throw ParserException.createForMalformedContainer(null, "Unexpected header list type " + i4);
                        }
                        AviMainHeaderChunk aviMainHeaderChunk = (AviMainHeaderChunk) parseFrom.getChild(AviMainHeaderChunk.class);
                        if (aviMainHeaderChunk == null) {
                            throw ParserException.createForMalformedContainer(null, "AviHeader not found");
                        }
                        this.aviHeader = aviMainHeaderChunk;
                        this.durationUs = aviMainHeaderChunk.totalFrames * aviMainHeaderChunk.frameDurationUs;
                        ArrayList arrayList = new ArrayList();
                        ImmutableList.Itr listIterator = parseFrom.children.listIterator(0);
                        int i5 = 0;
                        while (listIterator.hasNext()) {
                            AviChunk aviChunk = (AviChunk) listIterator.next();
                            if (aviChunk.getType() == 1819440243) {
                                ListChunk listChunk = (ListChunk) aviChunk;
                                int i6 = i5 + 1;
                                AviStreamHeaderChunk aviStreamHeaderChunk = (AviStreamHeaderChunk) listChunk.getChild(AviStreamHeaderChunk.class);
                                StreamFormatChunk streamFormatChunk = (StreamFormatChunk) listChunk.getChild(StreamFormatChunk.class);
                                if (aviStreamHeaderChunk == null) {
                                    Log.w("AviExtractor", "Missing Stream Header");
                                } else if (streamFormatChunk == null) {
                                    Log.w("AviExtractor", "Missing Stream Format");
                                } else {
                                    long j4 = aviStreamHeaderChunk.rate;
                                    int i7 = Util.SDK_INT;
                                    long scaleLargeValue = Util.scaleLargeValue(aviStreamHeaderChunk.length, aviStreamHeaderChunk.scale * 1000000, j4, RoundingMode.DOWN);
                                    Format format = streamFormatChunk.format;
                                    Format.Builder buildUpon = format.buildUpon();
                                    buildUpon.id = Integer.toString(i5);
                                    int i8 = aviStreamHeaderChunk.suggestedBufferSize;
                                    if (i8 != 0) {
                                        buildUpon.maxInputSize = i8;
                                    }
                                    StreamNameChunk streamNameChunk = (StreamNameChunk) listChunk.getChild(StreamNameChunk.class);
                                    if (streamNameChunk != null) {
                                        buildUpon.label = streamNameChunk.name;
                                    }
                                    int trackType = MimeTypes.getTrackType(format.sampleMimeType);
                                    if (trackType == 1 || trackType == 2) {
                                        TrackOutput track = this.extractorOutput.track(i5, trackType);
                                        track.format(new Format(buildUpon));
                                        chunkReader = new ChunkReader(i5, trackType, scaleLargeValue, aviStreamHeaderChunk.length, track);
                                        this.durationUs = Math.max(this.durationUs, scaleLargeValue);
                                        if (chunkReader != null) {
                                            arrayList.add(chunkReader);
                                        }
                                        i5 = i6;
                                    }
                                }
                                chunkReader = null;
                                if (chunkReader != null) {
                                }
                                i5 = i6;
                            }
                        }
                        this.chunkReaders = (ChunkReader[]) arrayList.toArray(new ChunkReader[0]);
                        this.extractorOutput.endTracks();
                        this.state = 3;
                        return 0;
                    case 3:
                        long j5 = this.moviStart;
                        if (j5 != -1 && ((DefaultExtractorInput) extractorInput).position != j5) {
                            this.pendingReposition = j5;
                            return 0;
                        }
                        ((DefaultExtractorInput) extractorInput).peekFully(parsableByteArray.data, 0, 12, false);
                        DefaultExtractorInput defaultExtractorInput = (DefaultExtractorInput) extractorInput;
                        defaultExtractorInput.peekBufferPosition = 0;
                        parsableByteArray.setPosition(0);
                        ac4Util$SyncFrameInfo.getClass();
                        ac4Util$SyncFrameInfo.sampleRate = parsableByteArray.readLittleEndianInt();
                        ac4Util$SyncFrameInfo.frameSize = parsableByteArray.readLittleEndianInt();
                        ac4Util$SyncFrameInfo.sampleCount = 0;
                        int readLittleEndianInt2 = parsableByteArray.readLittleEndianInt();
                        int i9 = ac4Util$SyncFrameInfo.sampleRate;
                        if (i9 == 1179011410) {
                            defaultExtractorInput.skipFully(12);
                            return 0;
                        }
                        if (i9 != 1414744396 || readLittleEndianInt2 != 1769369453) {
                            this.pendingReposition = defaultExtractorInput.position + ac4Util$SyncFrameInfo.frameSize + 8;
                            return 0;
                        }
                        long j6 = defaultExtractorInput.position;
                        this.moviStart = j6;
                        this.moviEnd = j6 + ac4Util$SyncFrameInfo.frameSize + 8;
                        if (!this.seekMapHasBeenOutput) {
                            AviMainHeaderChunk aviMainHeaderChunk2 = this.aviHeader;
                            aviMainHeaderChunk2.getClass();
                            if ((aviMainHeaderChunk2.flags & 16) == 16) {
                                this.state = 4;
                                this.pendingReposition = this.moviEnd;
                                return 0;
                            }
                            this.extractorOutput.seekMap(new SeekMap.Unseekable(this.durationUs));
                            this.seekMapHasBeenOutput = true;
                        }
                        this.pendingReposition = defaultExtractorInput.position + 12;
                        this.state = 6;
                        return 0;
                    case 4:
                        ((DefaultExtractorInput) extractorInput).readFully(parsableByteArray.data, 0, 8, false);
                        parsableByteArray.setPosition(0);
                        int readLittleEndianInt3 = parsableByteArray.readLittleEndianInt();
                        int readLittleEndianInt4 = parsableByteArray.readLittleEndianInt();
                        if (readLittleEndianInt3 != 829973609) {
                            this.pendingReposition = ((DefaultExtractorInput) extractorInput).position + readLittleEndianInt4;
                            return 0;
                        }
                        this.state = 5;
                        this.idx1BodySize = readLittleEndianInt4;
                        return 0;
                    case OffsetKt.Right /* 5 */:
                        ParsableByteArray parsableByteArray3 = new ParsableByteArray(this.idx1BodySize);
                        ((DefaultExtractorInput) extractorInput).readFully(parsableByteArray3.data, 0, this.idx1BodySize, false);
                        if (parsableByteArray3.bytesLeft() < 16) {
                            j = 0;
                        } else {
                            int i10 = parsableByteArray3.position;
                            parsableByteArray3.skipBytes(8);
                            long readLittleEndianInt5 = parsableByteArray3.readLittleEndianInt();
                            long j7 = this.moviStart;
                            j = readLittleEndianInt5 > j7 ? 0L : j7 + 8;
                            parsableByteArray3.setPosition(i10);
                        }
                        while (parsableByteArray3.bytesLeft() >= 16) {
                            int readLittleEndianInt6 = parsableByteArray3.readLittleEndianInt();
                            int readLittleEndianInt7 = parsableByteArray3.readLittleEndianInt();
                            long readLittleEndianInt8 = parsableByteArray3.readLittleEndianInt() + j;
                            parsableByteArray3.readLittleEndianInt();
                            ChunkReader[] chunkReaderArr = this.chunkReaders;
                            int length = chunkReaderArr.length;
                            while (true) {
                                if (i < length) {
                                    chunkReader2 = chunkReaderArr[i];
                                    if (chunkReader2.chunkId != readLittleEndianInt6 && chunkReader2.alternativeChunkId != readLittleEndianInt6) {
                                        i++;
                                    }
                                } else {
                                    chunkReader2 = null;
                                }
                            }
                            if (chunkReader2 != null) {
                                boolean z2 = (readLittleEndianInt7 & 16) == 16;
                                if (chunkReader2.firstIndexChunkOffset == -1) {
                                    chunkReader2.firstIndexChunkOffset = readLittleEndianInt8;
                                }
                                if (z2) {
                                    if (chunkReader2.indexSize == chunkReader2.keyFrameIndices.length) {
                                        long[] jArr = chunkReader2.keyFrameOffsets;
                                        chunkReader2.keyFrameOffsets = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                        int[] iArr = chunkReader2.keyFrameIndices;
                                        chunkReader2.keyFrameIndices = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
                                    }
                                    long[] jArr2 = chunkReader2.keyFrameOffsets;
                                    int i11 = chunkReader2.indexSize;
                                    jArr2[i11] = readLittleEndianInt8;
                                    chunkReader2.keyFrameIndices[i11] = chunkReader2.indexChunkCount;
                                    chunkReader2.indexSize = i11 + 1;
                                }
                                chunkReader2.indexChunkCount++;
                            }
                            i = 0;
                        }
                        for (ChunkReader chunkReader4 : this.chunkReaders) {
                            chunkReader4.keyFrameOffsets = Arrays.copyOf(chunkReader4.keyFrameOffsets, chunkReader4.indexSize);
                            chunkReader4.keyFrameIndices = Arrays.copyOf(chunkReader4.keyFrameIndices, chunkReader4.indexSize);
                        }
                        this.seekMapHasBeenOutput = true;
                        this.extractorOutput.seekMap(new SeekMap.Unseekable(2, this.durationUs, this));
                        this.state = 6;
                        this.pendingReposition = this.moviStart;
                        return 0;
                    case OffsetKt.End /* 6 */:
                        if (((DefaultExtractorInput) extractorInput).position >= this.moviEnd) {
                            return -1;
                        }
                        ChunkReader chunkReader5 = this.currentChunkReader;
                        if (chunkReader5 != null) {
                            int i12 = chunkReader5.bytesRemainingInCurrentChunk;
                            int sampleData = i12 - chunkReader5.trackOutput.sampleData((DataReader) extractorInput, i12, false);
                            chunkReader5.bytesRemainingInCurrentChunk = sampleData;
                            boolean z3 = sampleData == 0;
                            if (z3) {
                                if (chunkReader5.currentChunkSize > 0) {
                                    int i13 = chunkReader5.currentChunkIndex;
                                    chunkReader5.trackOutput.sampleMetadata((chunkReader5.durationUs * i13) / chunkReader5.streamHeaderChunkCount, Arrays.binarySearch(chunkReader5.keyFrameIndices, i13) >= 0 ? 1 : 0, chunkReader5.currentChunkSize, 0, null);
                                }
                                chunkReader5.currentChunkIndex++;
                            }
                            if (!z3) {
                                return 0;
                            }
                            this.currentChunkReader = null;
                            return 0;
                        }
                        DefaultExtractorInput defaultExtractorInput2 = (DefaultExtractorInput) extractorInput;
                        if ((defaultExtractorInput2.position & 1) == 1) {
                            defaultExtractorInput2.skipFully(1);
                        }
                        defaultExtractorInput2.peekFully(parsableByteArray.data, 0, 12, false);
                        parsableByteArray.setPosition(0);
                        int readLittleEndianInt9 = parsableByteArray.readLittleEndianInt();
                        if (readLittleEndianInt9 == 1414744396) {
                            parsableByteArray.setPosition(8);
                            defaultExtractorInput2.skipFully(parsableByteArray.readLittleEndianInt() == 1769369453 ? 12 : 8);
                            defaultExtractorInput2.peekBufferPosition = 0;
                            return 0;
                        }
                        int readLittleEndianInt10 = parsableByteArray.readLittleEndianInt();
                        if (readLittleEndianInt9 == 1263424842) {
                            this.pendingReposition = defaultExtractorInput2.position + readLittleEndianInt10 + 8;
                            return 0;
                        }
                        defaultExtractorInput2.skipFully(8);
                        defaultExtractorInput2.peekBufferPosition = 0;
                        for (ChunkReader chunkReader6 : this.chunkReaders) {
                            if (chunkReader6.chunkId == readLittleEndianInt9 || chunkReader6.alternativeChunkId == readLittleEndianInt9) {
                                chunkReader3 = chunkReader6;
                                if (chunkReader3 != null) {
                                    this.pendingReposition = defaultExtractorInput2.position + readLittleEndianInt10;
                                    return 0;
                                }
                                chunkReader3.currentChunkSize = readLittleEndianInt10;
                                chunkReader3.bytesRemainingInCurrentChunk = readLittleEndianInt10;
                                this.currentChunkReader = chunkReader3;
                                return 0;
                            }
                        }
                        if (chunkReader3 != null) {
                        }
                        break;
                    default:
                        throw new AssertionError();
                }
            } else {
                ((DefaultExtractorInput) extractorInput).skipFully((int) (j2 - j3));
            }
        }
        z = false;
        this.pendingReposition = -1L;
        if (!z) {
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final void release() {
    }

    @Override // androidx.media3.extractor.Extractor
    public final void seek(long j, long j2) {
        this.pendingReposition = -1L;
        this.currentChunkReader = null;
        for (ChunkReader chunkReader : this.chunkReaders) {
            if (chunkReader.indexSize == 0) {
                chunkReader.currentChunkIndex = 0;
            } else {
                chunkReader.currentChunkIndex = chunkReader.keyFrameIndices[Util.binarySearchFloor(chunkReader.keyFrameOffsets, j, true)];
            }
        }
        if (j != 0) {
            this.state = 6;
        } else if (this.chunkReaders.length == 0) {
            this.state = 0;
        } else {
            this.state = 3;
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean sniff(ExtractorInput extractorInput) {
        ParsableByteArray parsableByteArray = this.scratch;
        ((DefaultExtractorInput) extractorInput).peekFully(parsableByteArray.data, 0, 12, false);
        parsableByteArray.setPosition(0);
        if (parsableByteArray.readLittleEndianInt() != 1179011410) {
            return false;
        }
        parsableByteArray.skipBytes(4);
        return parsableByteArray.readLittleEndianInt() == 541677121;
    }
}
