package androidx.media3.extractor.ogg;

import androidx.media3.common.Format;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.ProgressiveMediaPeriod;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.mp4.BoxParser;
import coil.memory.RealStrongMemoryCache;
import java.util.Arrays;
import okio.Path;

/* loaded from: classes.dex */
public final class OggExtractor implements Extractor {
    public ProgressiveMediaPeriod output;
    public StreamReader streamReader;
    public boolean streamReaderInitialized;

    @Override // androidx.media3.extractor.Extractor
    public final void init(ExtractorOutput extractorOutput) {
        this.output = (ProgressiveMediaPeriod) extractorOutput;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x017b  */
    @Override // androidx.media3.extractor.Extractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int read(ExtractorInput extractorInput, PositionHolder positionHolder) {
        int i;
        ParsableByteArray parsableByteArray;
        byte[] bArr;
        Log.checkStateNotNull(this.output);
        if (this.streamReader == null) {
            DefaultExtractorInput defaultExtractorInput = (DefaultExtractorInput) extractorInput;
            if (!sniffInternal(defaultExtractorInput)) {
                throw ParserException.createForMalformedContainer(null, "Failed to determine bitstream type");
            }
            defaultExtractorInput.peekBufferPosition = 0;
        }
        if (!this.streamReaderInitialized) {
            TrackOutput track = this.output.track(0, 1);
            this.output.endTracks();
            StreamReader streamReader = this.streamReader;
            streamReader.extractorOutput = this.output;
            streamReader.trackOutput = track;
            streamReader.reset(true);
            this.streamReaderInitialized = true;
        }
        StreamReader streamReader2 = this.streamReader;
        Log.checkStateNotNull(streamReader2.trackOutput);
        int i2 = Util.SDK_INT;
        int i3 = streamReader2.state;
        OggPacket oggPacket = streamReader2.oggPacket;
        if (i3 == 0) {
            while (true) {
                DefaultExtractorInput defaultExtractorInput2 = (DefaultExtractorInput) extractorInput;
                if (!oggPacket.populate(defaultExtractorInput2)) {
                    streamReader2.state = 3;
                    break;
                }
                long j = defaultExtractorInput2.position;
                long j2 = streamReader2.payloadStartPosition;
                streamReader2.lengthOfReadPacket = j - j2;
                RealStrongMemoryCache realStrongMemoryCache = streamReader2.setupData;
                ParsableByteArray parsableByteArray2 = oggPacket.packetArray;
                if (!streamReader2.readHeaders(parsableByteArray2, j2, realStrongMemoryCache)) {
                    Format format = (Format) streamReader2.setupData.weakMemoryCache;
                    streamReader2.sampleRate = format.sampleRate;
                    if (!streamReader2.formatSet) {
                        streamReader2.trackOutput.format(format);
                        streamReader2.formatSet = true;
                    }
                    BoxParser.EsdsData esdsData = (BoxParser.EsdsData) streamReader2.setupData.cache;
                    if (esdsData != null) {
                        streamReader2.oggSeeker = esdsData;
                    } else {
                        long j3 = ((DefaultExtractorInput) extractorInput).streamLength;
                        if (j3 != -1) {
                            OggPageHeader oggPageHeader = oggPacket.pageHeader;
                            boolean z = (oggPageHeader.type & 4) != 0;
                            long j4 = streamReader2.payloadStartPosition;
                            long j5 = oggPageHeader.headerSize + oggPageHeader.bodySize;
                            long j6 = oggPageHeader.granulePosition;
                            i = 2;
                            parsableByteArray = parsableByteArray2;
                            streamReader2.oggSeeker = new DefaultOggSeeker(streamReader2, j4, j3, j5, j6, z);
                            streamReader2.state = i;
                            bArr = parsableByteArray.data;
                            if (bArr.length != 65025) {
                                parsableByteArray.reset(parsableByteArray.limit, Arrays.copyOf(bArr, Math.max(65025, parsableByteArray.limit)));
                            }
                            return 0;
                        }
                        streamReader2.oggSeeker = new Path.Companion(7);
                    }
                    i = 2;
                    parsableByteArray = parsableByteArray2;
                    streamReader2.state = i;
                    bArr = parsableByteArray.data;
                    if (bArr.length != 65025) {
                    }
                    return 0;
                }
                streamReader2.payloadStartPosition = ((DefaultExtractorInput) extractorInput).position;
            }
        } else {
            if (i3 == 1) {
                ((DefaultExtractorInput) extractorInput).skipFully((int) streamReader2.payloadStartPosition);
                streamReader2.state = 2;
                return 0;
            }
            if (i3 == 2) {
                DefaultExtractorInput defaultExtractorInput3 = (DefaultExtractorInput) extractorInput;
                long read = streamReader2.oggSeeker.read(defaultExtractorInput3);
                if (read >= 0) {
                    positionHolder.position = read;
                    return 1;
                }
                if (read < -1) {
                    streamReader2.onSeekEnd(-(read + 2));
                }
                if (!streamReader2.seekMapSet) {
                    SeekMap createSeekMap = streamReader2.oggSeeker.createSeekMap();
                    Log.checkStateNotNull(createSeekMap);
                    streamReader2.extractorOutput.seekMap(createSeekMap);
                    streamReader2.seekMapSet = true;
                }
                if (streamReader2.lengthOfReadPacket > 0 || oggPacket.populate(defaultExtractorInput3)) {
                    streamReader2.lengthOfReadPacket = 0L;
                    ParsableByteArray parsableByteArray3 = oggPacket.packetArray;
                    long preparePayload = streamReader2.preparePayload(parsableByteArray3);
                    if (preparePayload >= 0) {
                        long j7 = streamReader2.currentGranule;
                        if (j7 + preparePayload >= streamReader2.targetGranule) {
                            streamReader2.trackOutput.sampleData(parsableByteArray3, parsableByteArray3.limit, 0);
                            streamReader2.trackOutput.sampleMetadata((j7 * 1000000) / streamReader2.sampleRate, 1, parsableByteArray3.limit, 0, null);
                            streamReader2.targetGranule = -1L;
                        }
                    }
                    streamReader2.currentGranule += preparePayload;
                    return 0;
                }
                streamReader2.state = 3;
            } else if (i3 != 3) {
                throw new IllegalStateException();
            }
        }
        return -1;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void release() {
    }

    @Override // androidx.media3.extractor.Extractor
    public final void seek(long j, long j2) {
        StreamReader streamReader = this.streamReader;
        if (streamReader != null) {
            OggPacket oggPacket = streamReader.oggPacket;
            OggPageHeader oggPageHeader = oggPacket.pageHeader;
            oggPageHeader.type = 0;
            oggPageHeader.granulePosition = 0L;
            oggPageHeader.pageSegmentCount = 0;
            oggPageHeader.headerSize = 0;
            oggPageHeader.bodySize = 0;
            oggPacket.packetArray.reset(0);
            oggPacket.currentSegmentIndex = -1;
            oggPacket.populated = false;
            if (j == 0) {
                streamReader.reset(!streamReader.seekMapSet);
                return;
            }
            if (streamReader.state != 0) {
                long j3 = (streamReader.sampleRate * j2) / 1000000;
                streamReader.targetGranule = j3;
                OggSeeker oggSeeker = streamReader.oggSeeker;
                int i = Util.SDK_INT;
                oggSeeker.startSeek(j3);
                streamReader.state = 2;
            }
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean sniff(ExtractorInput extractorInput) {
        try {
            return sniffInternal((DefaultExtractorInput) extractorInput);
        } catch (ParserException unused) {
            return false;
        }
    }

    public final boolean sniffInternal(DefaultExtractorInput defaultExtractorInput) {
        boolean z;
        OggPageHeader oggPageHeader = new OggPageHeader();
        if (oggPageHeader.populate(defaultExtractorInput, true) && (oggPageHeader.type & 2) == 2) {
            int min = Math.min(oggPageHeader.bodySize, 8);
            ParsableByteArray parsableByteArray = new ParsableByteArray(min);
            defaultExtractorInput.peekFully(parsableByteArray.data, 0, min, false);
            parsableByteArray.setPosition(0);
            if (parsableByteArray.bytesLeft() >= 5 && parsableByteArray.readUnsignedByte() == 127 && parsableByteArray.readUnsignedInt() == 1179402563) {
                this.streamReader = new FlacReader();
            } else {
                parsableByteArray.setPosition(0);
                try {
                    z = AacUtil.verifyVorbisHeaderCapturePattern(1, parsableByteArray, true);
                } catch (ParserException unused) {
                    z = false;
                }
                if (z) {
                    this.streamReader = new VorbisReader();
                } else {
                    parsableByteArray.setPosition(0);
                    if (OpusReader.peekPacketStartsWith(parsableByteArray, OpusReader.OPUS_ID_HEADER_SIGNATURE)) {
                        this.streamReader = new OpusReader();
                    }
                }
            }
            return true;
        }
        return false;
    }
}
