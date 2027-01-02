package androidx.media3.extractor.flv;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.exoplayer.source.ProgressiveMediaPeriod;
import androidx.media3.exoplayer.source.UnrecognizedInputFormatException;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.AvcConfig;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.DiscardingTrackOutput;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.IndexSeekMap;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.VorbisBitArray;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class FlvExtractor implements Extractor {
    public AudioTagPayloadReader audioReader;
    public int bytesToNextTagHeader;
    public ProgressiveMediaPeriod extractorOutput;
    public long mediaTagTimestampOffsetUs;
    public final ScriptTagPayloadReader metadataReader;
    public boolean outputFirstSample;
    public boolean outputSeekMap;
    public int state;
    public int tagDataSize;
    public long tagTimestampUs;
    public int tagType;
    public VideoTagPayloadReader videoReader;
    public final ParsableByteArray scratch = new ParsableByteArray(4);
    public final ParsableByteArray headerBuffer = new ParsableByteArray(9);
    public final ParsableByteArray tagHeaderBuffer = new ParsableByteArray(11);
    public final ParsableByteArray tagData = new ParsableByteArray();

    public FlvExtractor() {
        ScriptTagPayloadReader scriptTagPayloadReader = new ScriptTagPayloadReader(4, new DiscardingTrackOutput());
        scriptTagPayloadReader.durationUs = -9223372036854775807L;
        scriptTagPayloadReader.keyFrameTimesUs = new long[0];
        scriptTagPayloadReader.keyFrameTagPositions = new long[0];
        this.metadataReader = scriptTagPayloadReader;
        this.state = 1;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void init(ExtractorOutput extractorOutput) {
        this.extractorOutput = (ProgressiveMediaPeriod) extractorOutput;
    }

    public final ParsableByteArray prepareTagData(DefaultExtractorInput defaultExtractorInput) {
        int i = this.tagDataSize;
        ParsableByteArray parsableByteArray = this.tagData;
        byte[] bArr = parsableByteArray.data;
        if (i > bArr.length) {
            parsableByteArray.reset(0, new byte[Math.max(bArr.length * 2, i)]);
        } else {
            parsableByteArray.setPosition(0);
        }
        parsableByteArray.setLimit(this.tagDataSize);
        defaultExtractorInput.readFully(parsableByteArray.data, 0, this.tagDataSize, false);
        return parsableByteArray;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x038d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x03a7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0007 A[SYNTHETIC] */
    @Override // androidx.media3.extractor.Extractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int read(ExtractorInput extractorInput, PositionHolder positionHolder) {
        long j;
        long j2;
        int i;
        boolean z;
        boolean z2;
        Log.checkStateNotNull(this.extractorOutput);
        while (true) {
            int i2 = this.state;
            if (i2 == 1) {
                ParsableByteArray parsableByteArray = this.headerBuffer;
                if (!((DefaultExtractorInput) extractorInput).readFully(parsableByteArray.data, 0, 9, true)) {
                    return -1;
                }
                parsableByteArray.setPosition(0);
                parsableByteArray.skipBytes(4);
                int readUnsignedByte = parsableByteArray.readUnsignedByte();
                boolean z3 = (readUnsignedByte & 4) != 0;
                boolean z4 = (readUnsignedByte & 1) != 0;
                if (z3 && this.audioReader == null) {
                    this.audioReader = new AudioTagPayloadReader(4, this.extractorOutput.track(8, 1));
                }
                if (z4 && this.videoReader == null) {
                    this.videoReader = new VideoTagPayloadReader(this.extractorOutput.track(9, 2));
                }
                this.extractorOutput.endTracks();
                this.bytesToNextTagHeader = parsableByteArray.readInt() - 5;
                this.state = 2;
            } else if (i2 == 2) {
                ((DefaultExtractorInput) extractorInput).skipFully(this.bytesToNextTagHeader);
                this.bytesToNextTagHeader = 0;
                this.state = 3;
            } else if (i2 == 3) {
                ParsableByteArray parsableByteArray2 = this.tagHeaderBuffer;
                if (!((DefaultExtractorInput) extractorInput).readFully(parsableByteArray2.data, 0, 11, true)) {
                    return -1;
                }
                parsableByteArray2.setPosition(0);
                this.tagType = parsableByteArray2.readUnsignedByte();
                this.tagDataSize = parsableByteArray2.readUnsignedInt24();
                this.tagTimestampUs = parsableByteArray2.readUnsignedInt24();
                this.tagTimestampUs = ((parsableByteArray2.readUnsignedByte() << 24) | this.tagTimestampUs) * 1000;
                parsableByteArray2.skipBytes(3);
                this.state = 4;
            } else {
                if (i2 != 4) {
                    throw new IllegalStateException();
                }
                boolean z5 = this.outputFirstSample;
                ScriptTagPayloadReader scriptTagPayloadReader = this.metadataReader;
                if (z5) {
                    j = this.mediaTagTimestampOffsetUs + this.tagTimestampUs;
                } else if (scriptTagPayloadReader.durationUs == -9223372036854775807L) {
                    j2 = 0;
                    i = this.tagType;
                    if (i != 8 && this.audioReader != null) {
                        if (!this.outputSeekMap) {
                            this.extractorOutput.seekMap(new SeekMap.Unseekable(-9223372036854775807L));
                            this.outputSeekMap = true;
                        }
                        AudioTagPayloadReader audioTagPayloadReader = this.audioReader;
                        ParsableByteArray prepareTagData = prepareTagData((DefaultExtractorInput) extractorInput);
                        if (audioTagPayloadReader.hasParsedAudioDataHeader) {
                            prepareTagData.skipBytes(1);
                        } else {
                            int readUnsignedByte2 = prepareTagData.readUnsignedByte();
                            int i3 = (readUnsignedByte2 >> 4) & 15;
                            audioTagPayloadReader.audioFormat = i3;
                            TrackOutput trackOutput = (TrackOutput) audioTagPayloadReader.window;
                            if (i3 == 2) {
                                int i4 = AudioTagPayloadReader.AUDIO_SAMPLING_RATE_TABLE[(readUnsignedByte2 >> 2) & 3];
                                Format.Builder builder = new Format.Builder();
                                builder.sampleMimeType = MimeTypes.normalizeMimeType("audio/mpeg");
                                builder.channelCount = 1;
                                builder.sampleRate = i4;
                                trackOutput.format(new Format(builder));
                                audioTagPayloadReader.hasOutputFormat = true;
                            } else if (i3 == 7 || i3 == 8) {
                                String str = i3 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw";
                                Format.Builder builder2 = new Format.Builder();
                                builder2.sampleMimeType = MimeTypes.normalizeMimeType(str);
                                builder2.channelCount = 1;
                                builder2.sampleRate = 8000;
                                trackOutput.format(new Format(builder2));
                                audioTagPayloadReader.hasOutputFormat = true;
                            } else if (i3 != 10) {
                                throw new UnrecognizedInputFormatException("Audio format not supported: " + audioTagPayloadReader.audioFormat);
                            }
                            audioTagPayloadReader.hasParsedAudioDataHeader = true;
                        }
                        int i5 = audioTagPayloadReader.audioFormat;
                        TrackOutput trackOutput2 = (TrackOutput) audioTagPayloadReader.window;
                        z2 = true;
                        if (i5 == 2) {
                            int bytesLeft = prepareTagData.bytesLeft();
                            trackOutput2.sampleData(prepareTagData, bytesLeft, 0);
                            ((TrackOutput) audioTagPayloadReader.window).sampleMetadata(j2, 1, bytesLeft, 0, null);
                        } else {
                            int readUnsignedByte3 = prepareTagData.readUnsignedByte();
                            if (readUnsignedByte3 == 0 && !audioTagPayloadReader.hasOutputFormat) {
                                int bytesLeft2 = prepareTagData.bytesLeft();
                                byte[] bArr = new byte[bytesLeft2];
                                prepareTagData.readBytes(bArr, 0, bytesLeft2);
                                AacUtil.Config parseAudioSpecificConfig = AacUtil.parseAudioSpecificConfig(new VorbisBitArray(bytesLeft2, bArr), false);
                                Format.Builder builder3 = new Format.Builder();
                                builder3.sampleMimeType = MimeTypes.normalizeMimeType("audio/mp4a-latm");
                                builder3.codecs = parseAudioSpecificConfig.codecs;
                                builder3.channelCount = parseAudioSpecificConfig.channelCount;
                                builder3.sampleRate = parseAudioSpecificConfig.sampleRateHz;
                                builder3.initializationData = Collections.singletonList(bArr);
                                trackOutput2.format(new Format(builder3));
                                audioTagPayloadReader.hasOutputFormat = true;
                            } else if (audioTagPayloadReader.audioFormat != 10 || readUnsignedByte3 == 1) {
                                int bytesLeft3 = prepareTagData.bytesLeft();
                                trackOutput2.sampleData(prepareTagData, bytesLeft3, 0);
                                ((TrackOutput) audioTagPayloadReader.window).sampleMetadata(j2, 1, bytesLeft3, 0, null);
                            }
                            z2 = false;
                        }
                    } else if (i == 9 || this.videoReader == null) {
                        if (i == 18 || this.outputSeekMap) {
                            ((DefaultExtractorInput) extractorInput).skipFully(this.tagDataSize);
                            z = false;
                        } else {
                            ParsableByteArray prepareTagData2 = prepareTagData((DefaultExtractorInput) extractorInput);
                            scriptTagPayloadReader.getClass();
                            scriptTagPayloadReader.getClass();
                            if (prepareTagData2.readUnsignedByte() == 2 && "onMetaData".equals(ScriptTagPayloadReader.readAmfString(prepareTagData2)) && prepareTagData2.bytesLeft() != 0 && prepareTagData2.readUnsignedByte() == 8) {
                                HashMap readAmfEcmaArray = ScriptTagPayloadReader.readAmfEcmaArray(prepareTagData2);
                                Object obj = readAmfEcmaArray.get("duration");
                                if (obj instanceof Double) {
                                    double doubleValue = ((Double) obj).doubleValue();
                                    if (doubleValue > 0.0d) {
                                        scriptTagPayloadReader.durationUs = (long) (doubleValue * 1000000.0d);
                                    }
                                }
                                Object obj2 = readAmfEcmaArray.get("keyframes");
                                if (obj2 instanceof Map) {
                                    Map map = (Map) obj2;
                                    Object obj3 = map.get("filepositions");
                                    Object obj4 = map.get("times");
                                    if ((obj3 instanceof List) && (obj4 instanceof List)) {
                                        List list = (List) obj3;
                                        List list2 = (List) obj4;
                                        int size = list2.size();
                                        scriptTagPayloadReader.keyFrameTimesUs = new long[size];
                                        scriptTagPayloadReader.keyFrameTagPositions = new long[size];
                                        int i6 = 0;
                                        while (i6 < size) {
                                            Object obj5 = list.get(i6);
                                            Object obj6 = list2.get(i6);
                                            if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                scriptTagPayloadReader.keyFrameTimesUs = new long[0];
                                                scriptTagPayloadReader.keyFrameTagPositions = new long[0];
                                                break;
                                            }
                                            scriptTagPayloadReader.keyFrameTimesUs[i6] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                            scriptTagPayloadReader.keyFrameTagPositions[i6] = ((Double) obj5).longValue();
                                            i6++;
                                            list = list;
                                        }
                                    }
                                }
                            }
                            long j3 = scriptTagPayloadReader.durationUs;
                            if (j3 != -9223372036854775807L) {
                                this.extractorOutput.seekMap(new IndexSeekMap(j3, scriptTagPayloadReader.keyFrameTagPositions, scriptTagPayloadReader.keyFrameTimesUs));
                                this.outputSeekMap = true;
                            }
                            z = true;
                        }
                        z2 = false;
                        if (!this.outputFirstSample && z2) {
                            this.outputFirstSample = true;
                            this.mediaTagTimestampOffsetUs = scriptTagPayloadReader.durationUs != -9223372036854775807L ? -this.tagTimestampUs : 0L;
                        }
                        this.bytesToNextTagHeader = 4;
                        this.state = 2;
                        if (z) {
                            return 0;
                        }
                    } else {
                        if (!this.outputSeekMap) {
                            this.extractorOutput.seekMap(new SeekMap.Unseekable(-9223372036854775807L));
                            this.outputSeekMap = true;
                        }
                        VideoTagPayloadReader videoTagPayloadReader = this.videoReader;
                        ParsableByteArray prepareTagData3 = prepareTagData((DefaultExtractorInput) extractorInput);
                        videoTagPayloadReader.getClass();
                        int readUnsignedByte4 = prepareTagData3.readUnsignedByte();
                        int i7 = (readUnsignedByte4 >> 4) & 15;
                        int i8 = readUnsignedByte4 & 15;
                        if (i8 != 7) {
                            throw new UnrecognizedInputFormatException(Scale$$ExternalSyntheticOutline0.m("Video format not supported: ", i8));
                        }
                        videoTagPayloadReader.frameType = i7;
                        if (i7 != 5) {
                            int readUnsignedByte5 = prepareTagData3.readUnsignedByte();
                            byte[] bArr2 = prepareTagData3.data;
                            int i9 = prepareTagData3.position;
                            int i10 = i9 + 1;
                            prepareTagData3.position = i10;
                            int i11 = ((bArr2[i9] & 255) << 24) >> 8;
                            prepareTagData3.position = i9 + 2;
                            int i12 = ((bArr2[i10] & 255) << 8) | i11;
                            prepareTagData3.position = i9 + 3;
                            long j4 = (((bArr2[r15] & 255) | i12) * 1000) + j2;
                            boolean z6 = true;
                            TrackOutput trackOutput3 = (TrackOutput) videoTagPayloadReader.window;
                            if (readUnsignedByte5 == 0 && !videoTagPayloadReader.hasOutputFormat) {
                                byte[] bArr3 = new byte[prepareTagData3.bytesLeft()];
                                ParsableByteArray parsableByteArray3 = new ParsableByteArray(bArr3);
                                prepareTagData3.readBytes(bArr3, 0, prepareTagData3.bytesLeft());
                                AvcConfig parse = AvcConfig.parse(parsableByteArray3);
                                videoTagPayloadReader.nalUnitLengthFieldLength = parse.nalUnitLengthFieldLength;
                                Format.Builder builder4 = new Format.Builder();
                                builder4.sampleMimeType = MimeTypes.normalizeMimeType("video/avc");
                                builder4.codecs = parse.codecs;
                                builder4.width = parse.width;
                                builder4.height = parse.height;
                                builder4.pixelWidthHeightRatio = parse.pixelWidthHeightRatio;
                                builder4.initializationData = parse.initializationData;
                                trackOutput3.format(new Format(builder4));
                                videoTagPayloadReader.hasOutputFormat = true;
                            } else if (readUnsignedByte5 == 1 && videoTagPayloadReader.hasOutputFormat) {
                                int i13 = videoTagPayloadReader.frameType == 1 ? 1 : 0;
                                if (videoTagPayloadReader.hasOutputKeyframe || i13 != 0) {
                                    ParsableByteArray parsableByteArray4 = videoTagPayloadReader.nalLength;
                                    byte[] bArr4 = parsableByteArray4.data;
                                    bArr4[0] = 0;
                                    bArr4[1] = 0;
                                    bArr4[2] = 0;
                                    int i14 = 4 - videoTagPayloadReader.nalUnitLengthFieldLength;
                                    int i15 = 0;
                                    while (prepareTagData3.bytesLeft() > 0) {
                                        prepareTagData3.readBytes(parsableByteArray4.data, i14, videoTagPayloadReader.nalUnitLengthFieldLength);
                                        parsableByteArray4.setPosition(0);
                                        int readUnsignedIntToInt = parsableByteArray4.readUnsignedIntToInt();
                                        ParsableByteArray parsableByteArray5 = videoTagPayloadReader.nalStartCode;
                                        parsableByteArray5.setPosition(0);
                                        trackOutput3.sampleData(parsableByteArray5, 4, 0);
                                        trackOutput3.sampleData(prepareTagData3, readUnsignedIntToInt, 0);
                                        i15 = i15 + 4 + readUnsignedIntToInt;
                                    }
                                    ((TrackOutput) videoTagPayloadReader.window).sampleMetadata(j4, i13, i15, 0, null);
                                    videoTagPayloadReader.hasOutputKeyframe = true;
                                    if (z6) {
                                        z2 = true;
                                    }
                                }
                            }
                            z6 = false;
                            if (z6) {
                            }
                        }
                        z2 = false;
                    }
                    z = true;
                    if (!this.outputFirstSample) {
                        this.outputFirstSample = true;
                        this.mediaTagTimestampOffsetUs = scriptTagPayloadReader.durationUs != -9223372036854775807L ? -this.tagTimestampUs : 0L;
                    }
                    this.bytesToNextTagHeader = 4;
                    this.state = 2;
                    if (z) {
                    }
                } else {
                    j = this.tagTimestampUs;
                }
                j2 = j;
                i = this.tagType;
                if (i != 8) {
                }
                if (i == 9) {
                }
                if (i == 18) {
                }
                ((DefaultExtractorInput) extractorInput).skipFully(this.tagDataSize);
                z = false;
                z2 = false;
                if (!this.outputFirstSample) {
                }
                this.bytesToNextTagHeader = 4;
                this.state = 2;
                if (z) {
                }
            }
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final void release() {
    }

    @Override // androidx.media3.extractor.Extractor
    public final void seek(long j, long j2) {
        if (j == 0) {
            this.state = 1;
            this.outputFirstSample = false;
        } else {
            this.state = 3;
        }
        this.bytesToNextTagHeader = 0;
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean sniff(ExtractorInput extractorInput) {
        ParsableByteArray parsableByteArray = this.scratch;
        DefaultExtractorInput defaultExtractorInput = (DefaultExtractorInput) extractorInput;
        defaultExtractorInput.peekFully(parsableByteArray.data, 0, 3, false);
        parsableByteArray.setPosition(0);
        if (parsableByteArray.readUnsignedInt24() != 4607062) {
            return false;
        }
        defaultExtractorInput.peekFully(parsableByteArray.data, 0, 2, false);
        parsableByteArray.setPosition(0);
        if ((parsableByteArray.readUnsignedShort() & 250) != 0) {
            return false;
        }
        defaultExtractorInput.peekFully(parsableByteArray.data, 0, 4, false);
        parsableByteArray.setPosition(0);
        int readInt = parsableByteArray.readInt();
        defaultExtractorInput.peekBufferPosition = 0;
        defaultExtractorInput.advancePeekPosition(readInt, false);
        defaultExtractorInput.peekFully(parsableByteArray.data, 0, 4, false);
        parsableByteArray.setPosition(0);
        return parsableByteArray.readInt() == 0;
    }
}
