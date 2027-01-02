package androidx.media3.extractor.ts;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.DiscardingTrackOutput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.VorbisBitArray;
import androidx.media3.extractor.ts.TsPayloadReader;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: classes.dex */
public final class AdtsReader implements ElementaryStreamReader {
    public static final byte[] ID3_IDENTIFIER = {73, 68, 51};
    public int currentFrameVersion;
    public TrackOutput currentOutput;
    public long currentSampleDuration;
    public final boolean exposeId3;
    public String formatId;
    public boolean foundFirstFrame;
    public boolean hasCrc;
    public boolean hasOutputFormat;
    public TrackOutput id3Output;
    public final String language;
    public TrackOutput output;
    public final int roleFlags;
    public int sampleSize;
    public final VorbisBitArray adtsScratch = new VorbisBitArray(7, new byte[7]);
    public final ParsableByteArray id3HeaderBuffer = new ParsableByteArray(Arrays.copyOf(ID3_IDENTIFIER, 10));
    public int state = 0;
    public int bytesRead = 0;
    public int matchState = 256;
    public int firstFrameVersion = -1;
    public int firstFrameSampleRateIndex = -1;
    public long sampleDurationUs = -9223372036854775807L;
    public long timeUs = -9223372036854775807L;

    public AdtsReader(int i, String str, boolean z) {
        this.exposeId3 = z;
        this.language = str;
        this.roleFlags = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0308  */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v9 */
    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void consume(ParsableByteArray parsableByteArray) {
        ?? r9;
        int i;
        int i2;
        byte b;
        byte[] bArr;
        int i3;
        int i4;
        char c;
        char c2;
        ?? r92;
        int i5;
        ?? r2 = 0;
        int i6 = 7;
        int i7 = 2;
        this.output.getClass();
        int i8 = Util.SDK_INT;
        while (parsableByteArray.bytesLeft() > 0) {
            int i9 = this.state;
            VorbisBitArray vorbisBitArray = this.adtsScratch;
            int i10 = 4;
            ParsableByteArray parsableByteArray2 = this.id3HeaderBuffer;
            if (i9 == 0) {
                byte[] bArr2 = parsableByteArray.data;
                int i11 = parsableByteArray.position;
                int i12 = parsableByteArray.limit;
                int i13 = r2;
                while (true) {
                    if (i11 >= i12) {
                        r9 = i13;
                        i = i7;
                        parsableByteArray.setPosition(i11);
                        break;
                    }
                    i2 = i11 + 1;
                    b = bArr2[i11];
                    int i14 = b & 255;
                    if (this.matchState == 512 && ((65280 | (((byte) i14) & 255)) & 65526) == 65520) {
                        if (this.foundFirstFrame) {
                            break;
                        }
                        int i15 = i11 - 1;
                        parsableByteArray.setPosition(i11);
                        byte[] bArr3 = vorbisBitArray.data;
                        if (parsableByteArray.bytesLeft() >= 1) {
                            parsableByteArray.readBytes(bArr3, i13, 1);
                            vorbisBitArray.setPosition(i10);
                            int readBits = vorbisBitArray.readBits(1);
                            int i16 = this.firstFrameVersion;
                            if (i16 == -1 || readBits == i16) {
                                if (this.firstFrameSampleRateIndex != -1) {
                                    byte[] bArr4 = vorbisBitArray.data;
                                    if (parsableByteArray.bytesLeft() < 1) {
                                        break;
                                    }
                                    parsableByteArray.readBytes(bArr4, i13, 1);
                                    vorbisBitArray.setPosition(i7);
                                    i5 = 4;
                                    if (vorbisBitArray.readBits(4) == this.firstFrameSampleRateIndex) {
                                        parsableByteArray.setPosition(i2);
                                    }
                                } else {
                                    i5 = 4;
                                }
                                byte[] bArr5 = vorbisBitArray.data;
                                if (parsableByteArray.bytesLeft() >= i5) {
                                    parsableByteArray.readBytes(bArr5, i13, i5);
                                    vorbisBitArray.setPosition(14);
                                    int readBits2 = vorbisBitArray.readBits(13);
                                    if (readBits2 >= 7) {
                                        byte[] bArr6 = parsableByteArray.data;
                                        int i17 = parsableByteArray.limit;
                                        int i18 = i15 + readBits2;
                                        if (i18 < i17) {
                                            byte b2 = bArr6[i18];
                                            bArr = bArr2;
                                            if (b2 != -1) {
                                                if (b2 == 73) {
                                                    int i19 = i18 + 1;
                                                    if (i19 != i17) {
                                                        if (bArr6[i19] == 68) {
                                                            int i20 = i18 + 2;
                                                            if (i20 != i17) {
                                                                if (bArr6[i20] == 51) {
                                                                    break;
                                                                }
                                                            } else {
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        break;
                                                    }
                                                }
                                            } else {
                                                int i21 = i18 + 1;
                                                if (i21 != i17) {
                                                    byte b3 = bArr6[i21];
                                                    if (((65280 | (b3 & 255)) & 65526) == 65520 && ((b3 & 8) >> 3) == readBits) {
                                                        break;
                                                    }
                                                } else {
                                                    break;
                                                }
                                            }
                                        } else {
                                            break;
                                        }
                                    }
                                } else {
                                    break;
                                }
                            } else {
                                bArr = bArr2;
                            }
                            int i22 = this.matchState;
                            i3 = i22 | i14;
                            if (i3 != 329) {
                                i4 = 2;
                                c = 256;
                                c2 = 3;
                                r92 = false;
                                this.matchState = 768;
                            } else if (i3 == 511) {
                                i4 = 2;
                                c = 256;
                                c2 = 3;
                                r92 = false;
                                this.matchState = 512;
                            } else if (i3 == 836) {
                                i4 = 2;
                                c = 256;
                                c2 = 3;
                                r92 = false;
                                this.matchState = 1024;
                            } else {
                                if (i3 == 1075) {
                                    i = 2;
                                    this.state = 2;
                                    this.bytesRead = 3;
                                    r9 = false;
                                    this.sampleSize = 0;
                                    parsableByteArray2.setPosition(0);
                                    parsableByteArray.setPosition(i2);
                                    break;
                                }
                                c = 256;
                                if (i22 != 256) {
                                    this.matchState = 256;
                                    i4 = 2;
                                    c2 = 3;
                                    r92 = false;
                                    bArr2 = bArr;
                                    i10 = 4;
                                    i7 = i4;
                                    i13 = r92;
                                } else {
                                    i4 = 2;
                                    c2 = 3;
                                    r92 = false;
                                }
                            }
                            i11 = i2;
                            bArr2 = bArr;
                            i10 = 4;
                            i7 = i4;
                            i13 = r92;
                        }
                    }
                    bArr = bArr2;
                    int i222 = this.matchState;
                    i3 = i222 | i14;
                    if (i3 != 329) {
                    }
                    i11 = i2;
                    bArr2 = bArr;
                    i10 = 4;
                    i7 = i4;
                    i13 = r92;
                }
                this.currentFrameVersion = (b & 8) >> 3;
                this.hasCrc = (b & 1) == 0;
                if (this.foundFirstFrame) {
                    this.state = 3;
                    this.bytesRead = 0;
                } else {
                    this.state = 1;
                    this.bytesRead = 0;
                }
                parsableByteArray.setPosition(i2);
                i = 2;
                r9 = false;
                i7 = i;
                r2 = r9;
                i6 = 7;
            } else if (i9 != 1) {
                if (i9 == i7) {
                    byte[] bArr7 = parsableByteArray2.data;
                    int min = Math.min(parsableByteArray.bytesLeft(), 10 - this.bytesRead);
                    parsableByteArray.readBytes(bArr7, this.bytesRead, min);
                    int i23 = this.bytesRead + min;
                    this.bytesRead = i23;
                    if (i23 == 10) {
                        this.id3Output.sampleData(parsableByteArray2, 10, r2 == true ? 1 : 0);
                        parsableByteArray2.setPosition(6);
                        TrackOutput trackOutput = this.id3Output;
                        int readSynchSafeInt = parsableByteArray2.readSynchSafeInt() + 10;
                        this.state = 4;
                        this.bytesRead = 10;
                        this.currentOutput = trackOutput;
                        this.currentSampleDuration = 0L;
                        this.sampleSize = readSynchSafeInt;
                    }
                } else if (i9 == 3) {
                    int i24 = this.hasCrc ? i6 : 5;
                    byte[] bArr8 = vorbisBitArray.data;
                    int min2 = Math.min(parsableByteArray.bytesLeft(), i24 - this.bytesRead);
                    parsableByteArray.readBytes(bArr8, this.bytesRead, min2);
                    int i25 = this.bytesRead + min2;
                    this.bytesRead = i25;
                    if (i25 == i24) {
                        vorbisBitArray.setPosition(r2 == true ? 1 : 0);
                        if (this.hasOutputFormat) {
                            vorbisBitArray.skipBits(10);
                        } else {
                            int readBits3 = vorbisBitArray.readBits(i7) + 1;
                            if (readBits3 != i7) {
                                Log.w("AdtsReader", "Detected audio object type: " + readBits3 + ", but assuming AAC LC.");
                                readBits3 = i7;
                            }
                            vorbisBitArray.skipBits(5);
                            int readBits4 = vorbisBitArray.readBits(3);
                            int i26 = this.firstFrameSampleRateIndex;
                            byte b4 = (byte) (((readBits3 << 3) & 248) | ((i26 >> 1) & i6));
                            byte b5 = (byte) (((readBits4 << 3) & 120) | ((i26 << i6) & 128));
                            byte[] bArr9 = new byte[i7];
                            bArr9[r2 == true ? 1 : 0] = b4;
                            bArr9[1] = b5;
                            AacUtil.Config parseAudioSpecificConfig = AacUtil.parseAudioSpecificConfig(new VorbisBitArray(i7, bArr9), r2);
                            Format.Builder builder = new Format.Builder();
                            builder.id = this.formatId;
                            builder.sampleMimeType = MimeTypes.normalizeMimeType("audio/mp4a-latm");
                            builder.codecs = parseAudioSpecificConfig.codecs;
                            builder.channelCount = parseAudioSpecificConfig.channelCount;
                            builder.sampleRate = parseAudioSpecificConfig.sampleRateHz;
                            builder.initializationData = Collections.singletonList(bArr9);
                            builder.language = this.language;
                            builder.roleFlags = this.roleFlags;
                            Format format = new Format(builder);
                            this.sampleDurationUs = 1024000000 / format.sampleRate;
                            this.output.format(format);
                            this.hasOutputFormat = true;
                        }
                        vorbisBitArray.skipBits(4);
                        int readBits5 = vorbisBitArray.readBits(13);
                        int i27 = readBits5 - 7;
                        if (this.hasCrc) {
                            i27 = readBits5 - 9;
                        }
                        TrackOutput trackOutput2 = this.output;
                        long j = this.sampleDurationUs;
                        this.state = 4;
                        this.bytesRead = r2 == true ? 1 : 0;
                        this.currentOutput = trackOutput2;
                        this.currentSampleDuration = j;
                        this.sampleSize = i27;
                    }
                } else {
                    if (i9 != 4) {
                        throw new IllegalStateException();
                    }
                    int min3 = Math.min(parsableByteArray.bytesLeft(), this.sampleSize - this.bytesRead);
                    this.currentOutput.sampleData(parsableByteArray, min3, r2 == true ? 1 : 0);
                    int i28 = this.bytesRead + min3;
                    this.bytesRead = i28;
                    if (i28 == this.sampleSize) {
                        Log.checkState(this.timeUs != -9223372036854775807L ? true : r2 == true ? 1 : 0);
                        this.currentOutput.sampleMetadata(this.timeUs, 1, this.sampleSize, 0, null);
                        this.timeUs += this.currentSampleDuration;
                        this.state = r2 == true ? 1 : 0;
                        this.bytesRead = r2 == true ? 1 : 0;
                        this.matchState = 256;
                    }
                }
            } else if (parsableByteArray.bytesLeft() != 0) {
                vorbisBitArray.data[r2 == true ? 1 : 0] = parsableByteArray.data[parsableByteArray.position];
                vorbisBitArray.setPosition(i7);
                int readBits6 = vorbisBitArray.readBits(4);
                int i29 = this.firstFrameSampleRateIndex;
                if (i29 == -1 || readBits6 == i29) {
                    if (!this.foundFirstFrame) {
                        this.foundFirstFrame = true;
                        this.firstFrameVersion = this.currentFrameVersion;
                        this.firstFrameSampleRateIndex = readBits6;
                    }
                    this.state = 3;
                    this.bytesRead = r2 == true ? 1 : 0;
                } else {
                    this.foundFirstFrame = r2;
                    this.state = r2 == true ? 1 : 0;
                    this.bytesRead = r2 == true ? 1 : 0;
                    this.matchState = 256;
                }
            }
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void createTracks(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.generateNewId();
        trackIdGenerator.maybeThrowUninitializedError();
        this.formatId = trackIdGenerator.formatId;
        trackIdGenerator.maybeThrowUninitializedError();
        TrackOutput track = extractorOutput.track(trackIdGenerator.trackId, 1);
        this.output = track;
        this.currentOutput = track;
        if (!this.exposeId3) {
            this.id3Output = new DiscardingTrackOutput();
            return;
        }
        trackIdGenerator.generateNewId();
        trackIdGenerator.maybeThrowUninitializedError();
        TrackOutput track2 = extractorOutput.track(trackIdGenerator.trackId, 5);
        this.id3Output = track2;
        Format.Builder builder = new Format.Builder();
        trackIdGenerator.maybeThrowUninitializedError();
        builder.id = trackIdGenerator.formatId;
        builder.sampleMimeType = MimeTypes.normalizeMimeType("application/id3");
        track2.format(new Format(builder));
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
        this.timeUs = -9223372036854775807L;
        this.foundFirstFrame = false;
        this.state = 0;
        this.bytesRead = 0;
        this.matchState = 256;
    }
}
