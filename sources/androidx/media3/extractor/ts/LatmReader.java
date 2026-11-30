package androidx.media3.extractor.ts;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.VorbisBitArray;
import androidx.media3.extractor.ts.TsPayloadReader;
import java.util.Collections;

/* loaded from: classes.dex */
public final class LatmReader implements ElementaryStreamReader {
    public int audioMuxVersionA;
    public int bytesRead;
    public int channelCount;
    public String codecs;
    public Format format;
    public String formatId;
    public int frameLengthType;
    public final String language;
    public int numSubframes;
    public long otherDataLenBits;
    public boolean otherDataPresent;
    public TrackOutput output;
    public final int roleFlags;
    public final VorbisBitArray sampleBitArray;
    public final ParsableByteArray sampleDataBuffer;
    public long sampleDurationUs;
    public int sampleRateHz;
    public int sampleSize;
    public int secondHeaderByte;
    public int state;
    public boolean streamMuxRead;
    public long timeUs;

    public LatmReader(String str, int i) {
        this.language = str;
        this.roleFlags = i;
        ParsableByteArray parsableByteArray = new ParsableByteArray(1024);
        this.sampleDataBuffer = parsableByteArray;
        byte[] bArr = parsableByteArray.data;
        this.sampleBitArray = new VorbisBitArray(bArr.length, bArr);
        this.timeUs = -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:136:0x0196, code lost:
    
        if (r23.streamMuxRead == false) goto L68;
     */
    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void consume(ParsableByteArray parsableByteArray) {
        int readBits;
        int i;
        boolean readBit;
        Log.checkStateNotNull(this.output);
        while (parsableByteArray.bytesLeft() > 0) {
            int i2 = this.state;
            if (i2 != 0) {
                if (i2 != 1) {
                    ParsableByteArray parsableByteArray2 = this.sampleDataBuffer;
                    VorbisBitArray vorbisBitArray = this.sampleBitArray;
                    if (i2 == 2) {
                        int readUnsignedByte = ((this.secondHeaderByte & (-225)) << 8) | parsableByteArray.readUnsignedByte();
                        this.sampleSize = readUnsignedByte;
                        if (readUnsignedByte > parsableByteArray2.data.length) {
                            parsableByteArray2.reset(readUnsignedByte);
                            byte[] bArr = parsableByteArray2.data;
                            vorbisBitArray.getClass();
                            vorbisBitArray.reset(bArr.length, bArr);
                        }
                        this.bytesRead = 0;
                        this.state = 3;
                    } else {
                        if (i2 != 3) {
                            throw new IllegalStateException();
                        }
                        int min = Math.min(parsableByteArray.bytesLeft(), this.sampleSize - this.bytesRead);
                        parsableByteArray.readBytes(vorbisBitArray.data, this.bytesRead, min);
                        int i3 = this.bytesRead + min;
                        this.bytesRead = i3;
                        if (i3 == this.sampleSize) {
                            vorbisBitArray.setPosition(0);
                            if (!vorbisBitArray.readBit()) {
                                this.streamMuxRead = true;
                                int readBits2 = vorbisBitArray.readBits(1);
                                int readBits3 = readBits2 == 1 ? vorbisBitArray.readBits(1) : 0;
                                this.audioMuxVersionA = readBits3;
                                if (readBits3 != 0) {
                                    throw ParserException.createForMalformedContainer(null, null);
                                }
                                if (readBits2 == 1) {
                                    vorbisBitArray.readBits((vorbisBitArray.readBits(2) + 1) * 8);
                                }
                                if (!vorbisBitArray.readBit()) {
                                    throw ParserException.createForMalformedContainer(null, null);
                                }
                                this.numSubframes = vorbisBitArray.readBits(6);
                                int readBits4 = vorbisBitArray.readBits(4);
                                int readBits5 = vorbisBitArray.readBits(3);
                                if (readBits4 != 0 || readBits5 != 0) {
                                    throw ParserException.createForMalformedContainer(null, null);
                                }
                                if (readBits2 == 0) {
                                    int position = vorbisBitArray.getPosition();
                                    int bitsLeft = vorbisBitArray.bitsLeft();
                                    AacUtil.Config parseAudioSpecificConfig = AacUtil.parseAudioSpecificConfig(vorbisBitArray, true);
                                    this.codecs = parseAudioSpecificConfig.codecs;
                                    this.sampleRateHz = parseAudioSpecificConfig.sampleRateHz;
                                    this.channelCount = parseAudioSpecificConfig.channelCount;
                                    int bitsLeft2 = bitsLeft - vorbisBitArray.bitsLeft();
                                    vorbisBitArray.setPosition(position);
                                    byte[] bArr2 = new byte[(bitsLeft2 + 7) / 8];
                                    vorbisBitArray.readBits(bitsLeft2, bArr2);
                                    Format.Builder builder = new Format.Builder();
                                    builder.id = this.formatId;
                                    builder.sampleMimeType = MimeTypes.normalizeMimeType("audio/mp4a-latm");
                                    builder.codecs = this.codecs;
                                    builder.channelCount = this.channelCount;
                                    builder.sampleRate = this.sampleRateHz;
                                    builder.initializationData = Collections.singletonList(bArr2);
                                    builder.language = this.language;
                                    builder.roleFlags = this.roleFlags;
                                    Format format = new Format(builder);
                                    if (!format.equals(this.format)) {
                                        this.format = format;
                                        this.sampleDurationUs = 1024000000 / format.sampleRate;
                                        this.output.format(format);
                                    }
                                } else {
                                    int bitsLeft3 = vorbisBitArray.bitsLeft();
                                    AacUtil.Config parseAudioSpecificConfig2 = AacUtil.parseAudioSpecificConfig(vorbisBitArray, true);
                                    this.codecs = parseAudioSpecificConfig2.codecs;
                                    this.sampleRateHz = parseAudioSpecificConfig2.sampleRateHz;
                                    this.channelCount = parseAudioSpecificConfig2.channelCount;
                                    vorbisBitArray.skipBits(vorbisBitArray.readBits((vorbisBitArray.readBits(2) + 1) * 8) - (bitsLeft3 - vorbisBitArray.bitsLeft()));
                                }
                                int readBits6 = vorbisBitArray.readBits(3);
                                this.frameLengthType = readBits6;
                                if (readBits6 == 0) {
                                    vorbisBitArray.skipBits(8);
                                } else if (readBits6 == 1) {
                                    vorbisBitArray.skipBits(9);
                                } else if (readBits6 == 3 || readBits6 == 4 || readBits6 == 5) {
                                    vorbisBitArray.skipBits(6);
                                } else {
                                    if (readBits6 != 6 && readBits6 != 7) {
                                        throw new IllegalStateException();
                                    }
                                    vorbisBitArray.skipBits(1);
                                }
                                boolean readBit2 = vorbisBitArray.readBit();
                                this.otherDataPresent = readBit2;
                                this.otherDataLenBits = 0L;
                                if (readBit2) {
                                    if (readBits2 == 1) {
                                        this.otherDataLenBits = vorbisBitArray.readBits((vorbisBitArray.readBits(2) + 1) * 8);
                                    } else {
                                        do {
                                            readBit = vorbisBitArray.readBit();
                                            this.otherDataLenBits = (this.otherDataLenBits << 8) + vorbisBitArray.readBits(8);
                                        } while (readBit);
                                    }
                                }
                                if (vorbisBitArray.readBit()) {
                                    vorbisBitArray.skipBits(8);
                                }
                            }
                            if (this.audioMuxVersionA != 0) {
                                throw ParserException.createForMalformedContainer(null, null);
                            }
                            if (this.numSubframes != 0) {
                                throw ParserException.createForMalformedContainer(null, null);
                            }
                            if (this.frameLengthType != 0) {
                                throw ParserException.createForMalformedContainer(null, null);
                            }
                            int i4 = 0;
                            do {
                                readBits = vorbisBitArray.readBits(8);
                                i4 += readBits;
                            } while (readBits == 255);
                            int position2 = vorbisBitArray.getPosition();
                            if ((position2 & 7) == 0) {
                                parsableByteArray2.setPosition(position2 >> 3);
                                i = 0;
                            } else {
                                vorbisBitArray.readBits(i4 * 8, parsableByteArray2.data);
                                i = 0;
                                parsableByteArray2.setPosition(0);
                            }
                            this.output.sampleData(parsableByteArray2, i4, i);
                            Log.checkState(this.timeUs != -9223372036854775807L);
                            this.output.sampleMetadata(this.timeUs, 1, i4, 0, null);
                            this.timeUs += this.sampleDurationUs;
                            if (this.otherDataPresent) {
                                vorbisBitArray.skipBits((int) this.otherDataLenBits);
                            }
                            this.state = 0;
                        } else {
                            continue;
                        }
                    }
                } else {
                    int readUnsignedByte2 = parsableByteArray.readUnsignedByte();
                    if ((readUnsignedByte2 & 224) == 224) {
                        this.secondHeaderByte = readUnsignedByte2;
                        this.state = 2;
                    } else if (readUnsignedByte2 != 86) {
                        this.state = 0;
                    }
                }
            } else if (parsableByteArray.readUnsignedByte() == 86) {
                this.state = 1;
            }
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void createTracks(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.generateNewId();
        trackIdGenerator.maybeThrowUninitializedError();
        this.output = extractorOutput.track(trackIdGenerator.trackId, 1);
        trackIdGenerator.maybeThrowUninitializedError();
        this.formatId = trackIdGenerator.formatId;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void packetFinished(boolean z) {
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void packetStarted(long j, int i) {
        this.timeUs = j;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void seek() {
        this.state = 0;
        this.timeUs = -9223372036854775807L;
        this.streamMuxRead = false;
    }
}
