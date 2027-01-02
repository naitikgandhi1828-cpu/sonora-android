package androidx.media3.extractor.mp3;

import androidx.media3.common.DataReader;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.LongArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.ProgressiveMediaPeriod;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.ConstantBitrateSeekMap;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.DiscardingTrackOutput;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.GaplessInfoHolder;
import androidx.media3.extractor.Id3Peeker;
import androidx.media3.extractor.IndexSeekMap;
import androidx.media3.extractor.MpegAudioUtil$Header;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.metadata.id3.MlltFrame;
import androidx.media3.extractor.metadata.id3.TextInformationFrame;
import androidx.media3.extractor.mp3.Seeker;
import androidx.media3.session.DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0;
import coil.ImageLoaders;
import java.io.EOFException;
import java.math.RoundingMode;
import kotlin.time.DurationKt;

/* loaded from: classes.dex */
public final class Mp3Extractor implements Extractor {
    public static final DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0 REQUIRED_ID3_FRAME_PREDICATE = new DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0(9);
    public TrackOutput currentTrackOutput;
    public boolean disableSeeking;
    public long endPositionOfLastSampleRead;
    public ProgressiveMediaPeriod extractorOutput;
    public long firstSamplePosition;
    public final int flags;
    public boolean isSeekInProgress;
    public Metadata metadata;
    public TrackOutput realTrackOutput;
    public int sampleBytesRemaining;
    public long samplesRead;
    public long seekTimeUs;
    public Seeker seeker;
    public final DiscardingTrackOutput skippingTrackOutput;
    public int synchronizedHeaderData;
    public final ParsableByteArray scratch = new ParsableByteArray(10);
    public final MpegAudioUtil$Header synchronizedHeader = new MpegAudioUtil$Header();
    public final GaplessInfoHolder gaplessInfoHolder = new GaplessInfoHolder();
    public long basisTimeUs = -9223372036854775807L;
    public final Id3Peeker id3Peeker = new Id3Peeker(0);

    public Mp3Extractor(int i) {
        this.flags = i;
        DiscardingTrackOutput discardingTrackOutput = new DiscardingTrackOutput();
        this.skippingTrackOutput = discardingTrackOutput;
        this.currentTrackOutput = discardingTrackOutput;
        this.endPositionOfLastSampleRead = -1L;
    }

    public static long getId3TlenUs(Metadata metadata) {
        if (metadata == null) {
            return -9223372036854775807L;
        }
        int length = metadata.entries.length;
        for (int i = 0; i < length; i++) {
            Metadata.Entry entry = metadata.entries[i];
            if (entry instanceof TextInformationFrame) {
                TextInformationFrame textInformationFrame = (TextInformationFrame) entry;
                if (textInformationFrame.id.equals("TLEN")) {
                    return Util.msToUs(Long.parseLong((String) textInformationFrame.values.get(0)));
                }
            }
        }
        return -9223372036854775807L;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void init(ExtractorOutput extractorOutput) {
        ProgressiveMediaPeriod progressiveMediaPeriod = (ProgressiveMediaPeriod) extractorOutput;
        this.extractorOutput = progressiveMediaPeriod;
        TrackOutput track = progressiveMediaPeriod.track(0, 1);
        this.realTrackOutput = track;
        this.currentTrackOutput = track;
        this.extractorOutput.endTracks();
    }

    public final void maybeUpdateCbrDurationToLastSample() {
        SeekMap seekMap = this.seeker;
        if ((seekMap instanceof ConstantBitrateSeeker) && ((ConstantBitrateSeekMap) seekMap).isSeekable()) {
            long j = this.endPositionOfLastSampleRead;
            if (j == -1 || j == this.seeker.getDataEndPosition()) {
                return;
            }
            ConstantBitrateSeeker constantBitrateSeeker = (ConstantBitrateSeeker) this.seeker;
            long j2 = this.endPositionOfLastSampleRead;
            int i = constantBitrateSeeker.frameSize;
            this.seeker = new ConstantBitrateSeeker(j2, constantBitrateSeeker.firstFramePosition, constantBitrateSeeker.bitrate, i, constantBitrateSeeker.allowSeeksIfLengthUnknown);
            ProgressiveMediaPeriod progressiveMediaPeriod = this.extractorOutput;
            progressiveMediaPeriod.getClass();
            progressiveMediaPeriod.seekMap(this.seeker);
        }
    }

    public final boolean peekEndOfStreamOrHeader(DefaultExtractorInput defaultExtractorInput) {
        Seeker seeker = this.seeker;
        if (seeker != null) {
            long dataEndPosition = seeker.getDataEndPosition();
            if (dataEndPosition != -1 && defaultExtractorInput.getPeekPosition() > dataEndPosition - 4) {
                return true;
            }
        }
        try {
            return !defaultExtractorInput.peekFully(this.scratch.data, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0069, code lost:
    
        if (r6 != 1231971951) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x03a0  */
    @Override // androidx.media3.extractor.Extractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int read(ExtractorInput extractorInput, PositionHolder positionHolder) {
        MpegAudioUtil$Header mpegAudioUtil$Header;
        int i;
        int i2;
        ParsableByteArray parsableByteArray;
        ExtractorInput extractorInput2;
        int sampleData;
        int i3;
        int i4;
        int i5;
        GaplessInfoHolder gaplessInfoHolder;
        ParsableByteArray parsableByteArray2;
        int readInt;
        long[] jArr;
        int i6;
        int i7;
        long j;
        GaplessInfoHolder gaplessInfoHolder2;
        long j2;
        long j3;
        long j4;
        Seeker constantBitrateSeeker;
        Seeker seeker;
        long j5;
        long j6;
        Metadata metadata;
        MlltSeeker mlltSeeker;
        boolean z;
        boolean z2;
        Seeker constantBitrateSeeker2;
        long id3TlenUs;
        DefaultExtractorInput defaultExtractorInput;
        int readUnsignedByte;
        Mp3Extractor mp3Extractor = this;
        Log.checkStateNotNull(mp3Extractor.realTrackOutput);
        int i8 = Util.SDK_INT;
        int i9 = mp3Extractor.synchronizedHeaderData;
        MpegAudioUtil$Header mpegAudioUtil$Header2 = mp3Extractor.synchronizedHeader;
        if (i9 == 0) {
            try {
                mp3Extractor.synchronize((DefaultExtractorInput) extractorInput, false);
            } catch (EOFException unused) {
                mpegAudioUtil$Header = mpegAudioUtil$Header2;
                i = -1;
                i2 = -1;
            }
        }
        Seeker seeker2 = mp3Extractor.seeker;
        ParsableByteArray parsableByteArray3 = mp3Extractor.scratch;
        if (seeker2 == null) {
            ParsableByteArray parsableByteArray4 = new ParsableByteArray(mpegAudioUtil$Header2.frameSize);
            ((DefaultExtractorInput) extractorInput).peekFully(parsableByteArray4.data, 0, mpegAudioUtil$Header2.frameSize, false);
            if ((mpegAudioUtil$Header2.version & 1) != 0) {
                if (mpegAudioUtil$Header2.channels != 1) {
                    i4 = 36;
                    if (parsableByteArray4.limit >= i4 + 4) {
                        parsableByteArray4.setPosition(i4);
                        i5 = parsableByteArray4.readInt();
                        if (i5 != 1483304551) {
                        }
                        gaplessInfoHolder = mp3Extractor.gaplessInfoHolder;
                        long j7 = -1;
                        if (i5 != 1231971951) {
                            if (i5 == 1447187017) {
                                DefaultExtractorInput defaultExtractorInput2 = (DefaultExtractorInput) extractorInput;
                                long j8 = defaultExtractorInput2.position;
                                parsableByteArray4.skipBytes(6);
                                parsableByteArray2 = parsableByteArray3;
                                long readInt2 = mpegAudioUtil$Header2.frameSize + j8 + parsableByteArray4.readInt();
                                int readInt3 = parsableByteArray4.readInt();
                                if (readInt3 <= 0) {
                                    defaultExtractorInput = defaultExtractorInput2;
                                    mpegAudioUtil$Header = mpegAudioUtil$Header2;
                                } else {
                                    int i10 = mpegAudioUtil$Header2.sampleRate;
                                    long scaleLargeValue = Util.scaleLargeValue(readInt3, (i10 >= 32000 ? 1152 : 576) * 1000000, i10, RoundingMode.DOWN);
                                    int readUnsignedShort = parsableByteArray4.readUnsignedShort();
                                    int readUnsignedShort2 = parsableByteArray4.readUnsignedShort();
                                    int readUnsignedShort3 = parsableByteArray4.readUnsignedShort();
                                    parsableByteArray4.skipBytes(2);
                                    long j9 = j8 + mpegAudioUtil$Header2.frameSize;
                                    long[] jArr2 = new long[readUnsignedShort];
                                    long[] jArr3 = new long[readUnsignedShort];
                                    int i11 = 0;
                                    while (i11 < readUnsignedShort) {
                                        MpegAudioUtil$Header mpegAudioUtil$Header3 = mpegAudioUtil$Header2;
                                        jArr2[i11] = (i11 * scaleLargeValue) / readUnsignedShort;
                                        jArr3[i11] = j9;
                                        if (readUnsignedShort3 == 1) {
                                            readUnsignedByte = parsableByteArray4.readUnsignedByte();
                                        } else if (readUnsignedShort3 == 2) {
                                            readUnsignedByte = parsableByteArray4.readUnsignedShort();
                                        } else if (readUnsignedShort3 == 3) {
                                            readUnsignedByte = parsableByteArray4.readUnsignedInt24();
                                        } else if (readUnsignedShort3 != 4) {
                                            defaultExtractorInput = defaultExtractorInput2;
                                            mpegAudioUtil$Header = mpegAudioUtil$Header3;
                                        } else {
                                            readUnsignedByte = parsableByteArray4.readUnsignedIntToInt();
                                        }
                                        j9 += readUnsignedByte * readUnsignedShort2;
                                        i11++;
                                        mpegAudioUtil$Header2 = mpegAudioUtil$Header3;
                                    }
                                    MpegAudioUtil$Header mpegAudioUtil$Header4 = mpegAudioUtil$Header2;
                                    defaultExtractorInput = defaultExtractorInput2;
                                    long j10 = defaultExtractorInput.streamLength;
                                    if (j10 != -1 && j10 != readInt2) {
                                        Log.w("VbriSeeker", "VBRI data size mismatch: " + j10 + ", " + readInt2);
                                    }
                                    if (readInt2 != j9) {
                                        Log.w("VbriSeeker", "VBRI bytes and ToC mismatch (using max): " + readInt2 + ", " + j9 + "\nSeeking will be inaccurate.");
                                        readInt2 = Math.max(readInt2, j9);
                                    }
                                    mpegAudioUtil$Header = mpegAudioUtil$Header4;
                                    seeker = new VbriSeeker(jArr2, jArr3, scaleLargeValue, readInt2, mpegAudioUtil$Header.bitrate);
                                    defaultExtractorInput.skipFully(mpegAudioUtil$Header.frameSize);
                                    mp3Extractor = this;
                                    gaplessInfoHolder2 = gaplessInfoHolder;
                                }
                                seeker = null;
                                defaultExtractorInput.skipFully(mpegAudioUtil$Header.frameSize);
                                mp3Extractor = this;
                                gaplessInfoHolder2 = gaplessInfoHolder;
                            } else if (i5 != 1483304551) {
                                ((DefaultExtractorInput) extractorInput).peekBufferPosition = 0;
                                mpegAudioUtil$Header = mpegAudioUtil$Header2;
                                parsableByteArray2 = parsableByteArray3;
                                gaplessInfoHolder2 = gaplessInfoHolder;
                                seeker = null;
                            }
                            metadata = mp3Extractor.metadata;
                            DefaultExtractorInput defaultExtractorInput3 = (DefaultExtractorInput) extractorInput;
                            long j11 = defaultExtractorInput3.position;
                            if (metadata != null) {
                                for (Metadata.Entry entry : metadata.entries) {
                                    if (entry instanceof MlltFrame) {
                                        long id3TlenUs2 = getId3TlenUs(metadata);
                                        int length = ((MlltFrame) entry).bytesDeviations.length;
                                        boolean z3 = true;
                                        int i12 = length + 1;
                                        long[] jArr4 = new long[i12];
                                        long[] jArr5 = new long[i12];
                                        jArr4[0] = j11;
                                        jArr5[0] = 0;
                                        int i13 = 1;
                                        long j12 = 0;
                                        while (i13 <= length) {
                                            int i14 = i13 - 1;
                                            j11 += r11.bytesBetweenReference + r11.bytesDeviations[i14];
                                            j12 += r11.millisecondsBetweenReference + r11.millisecondsDeviations[i14];
                                            jArr4[i13] = j11;
                                            jArr5[i13] = j12;
                                            i13++;
                                            z3 = true;
                                            length = length;
                                        }
                                        mlltSeeker = new MlltSeeker(id3TlenUs2, jArr4, jArr5);
                                        z = mp3Extractor.disableSeeking;
                                        int i15 = mp3Extractor.flags;
                                        if (z) {
                                            if ((i15 & 4) != 0) {
                                                if (mlltSeeker != null) {
                                                    id3TlenUs = mlltSeeker.durationUs;
                                                } else if (seeker != null) {
                                                    id3TlenUs = seeker.getDurationUs();
                                                    j7 = seeker.getDataEndPosition();
                                                } else {
                                                    id3TlenUs = getId3TlenUs(mp3Extractor.metadata);
                                                }
                                                seeker = new IndexSeeker(id3TlenUs, defaultExtractorInput3.position, j7);
                                            } else if (mlltSeeker != null) {
                                                seeker = mlltSeeker;
                                            } else if (seeker == null) {
                                                seeker = null;
                                            }
                                            if (seeker == null || (!seeker.isSeekable() && (i15 & 1) != 0)) {
                                                if ((2 & i15) != 0) {
                                                    parsableByteArray = parsableByteArray2;
                                                    z2 = true;
                                                } else {
                                                    parsableByteArray = parsableByteArray2;
                                                    z2 = false;
                                                }
                                                defaultExtractorInput3.peekFully(parsableByteArray.data, 0, 4, false);
                                                parsableByteArray.setPosition(0);
                                                mpegAudioUtil$Header.setForHeaderData(parsableByteArray.readInt());
                                                constantBitrateSeeker2 = new ConstantBitrateSeeker(defaultExtractorInput3.streamLength, defaultExtractorInput3.position, mpegAudioUtil$Header.bitrate, mpegAudioUtil$Header.frameSize, z2);
                                                mp3Extractor.seeker = constantBitrateSeeker2;
                                                mp3Extractor.extractorOutput.seekMap(constantBitrateSeeker2);
                                                Format.Builder builder = new Format.Builder();
                                                builder.sampleMimeType = MimeTypes.normalizeMimeType((String) mpegAudioUtil$Header.mimeType);
                                                builder.maxInputSize = 4096;
                                                builder.channelCount = mpegAudioUtil$Header.channels;
                                                builder.sampleRate = mpegAudioUtil$Header.sampleRate;
                                                GaplessInfoHolder gaplessInfoHolder3 = gaplessInfoHolder2;
                                                builder.encoderDelay = gaplessInfoHolder3.encoderDelay;
                                                builder.encoderPadding = gaplessInfoHolder3.encoderPadding;
                                                builder.metadata = (i15 & 8) != 0 ? null : mp3Extractor.metadata;
                                                if (mp3Extractor.seeker.getAverageBitrate() != -2147483647) {
                                                    builder.averageBitrate = mp3Extractor.seeker.getAverageBitrate();
                                                }
                                                mp3Extractor.currentTrackOutput.format(new Format(builder));
                                                mp3Extractor.firstSamplePosition = defaultExtractorInput3.position;
                                            }
                                        } else {
                                            seeker = new Seeker.UnseekableSeeker(-9223372036854775807L);
                                        }
                                        constantBitrateSeeker2 = seeker;
                                        parsableByteArray = parsableByteArray2;
                                        mp3Extractor.seeker = constantBitrateSeeker2;
                                        mp3Extractor.extractorOutput.seekMap(constantBitrateSeeker2);
                                        Format.Builder builder2 = new Format.Builder();
                                        builder2.sampleMimeType = MimeTypes.normalizeMimeType((String) mpegAudioUtil$Header.mimeType);
                                        builder2.maxInputSize = 4096;
                                        builder2.channelCount = mpegAudioUtil$Header.channels;
                                        builder2.sampleRate = mpegAudioUtil$Header.sampleRate;
                                        GaplessInfoHolder gaplessInfoHolder32 = gaplessInfoHolder2;
                                        builder2.encoderDelay = gaplessInfoHolder32.encoderDelay;
                                        builder2.encoderPadding = gaplessInfoHolder32.encoderPadding;
                                        builder2.metadata = (i15 & 8) != 0 ? null : mp3Extractor.metadata;
                                        if (mp3Extractor.seeker.getAverageBitrate() != -2147483647) {
                                        }
                                        mp3Extractor.currentTrackOutput.format(new Format(builder2));
                                        mp3Extractor.firstSamplePosition = defaultExtractorInput3.position;
                                    }
                                }
                            }
                            mlltSeeker = null;
                            z = mp3Extractor.disableSeeking;
                            int i152 = mp3Extractor.flags;
                            if (z) {
                            }
                            constantBitrateSeeker2 = seeker;
                            parsableByteArray = parsableByteArray2;
                            mp3Extractor.seeker = constantBitrateSeeker2;
                            mp3Extractor.extractorOutput.seekMap(constantBitrateSeeker2);
                            Format.Builder builder22 = new Format.Builder();
                            builder22.sampleMimeType = MimeTypes.normalizeMimeType((String) mpegAudioUtil$Header.mimeType);
                            builder22.maxInputSize = 4096;
                            builder22.channelCount = mpegAudioUtil$Header.channels;
                            builder22.sampleRate = mpegAudioUtil$Header.sampleRate;
                            GaplessInfoHolder gaplessInfoHolder322 = gaplessInfoHolder2;
                            builder22.encoderDelay = gaplessInfoHolder322.encoderDelay;
                            builder22.encoderPadding = gaplessInfoHolder322.encoderPadding;
                            builder22.metadata = (i152 & 8) != 0 ? null : mp3Extractor.metadata;
                            if (mp3Extractor.seeker.getAverageBitrate() != -2147483647) {
                            }
                            mp3Extractor.currentTrackOutput.format(new Format(builder22));
                            mp3Extractor.firstSamplePosition = defaultExtractorInput3.position;
                        }
                        mpegAudioUtil$Header = mpegAudioUtil$Header2;
                        parsableByteArray2 = parsableByteArray3;
                        readInt = parsableByteArray4.readInt();
                        int readUnsignedIntToInt = (readInt & 1) == 0 ? parsableByteArray4.readUnsignedIntToInt() : -1;
                        long readUnsignedInt = (readInt & 2) == 0 ? parsableByteArray4.readUnsignedInt() : -1L;
                        if ((readInt & 4) != 4) {
                            long[] jArr6 = new long[100];
                            for (int i16 = 0; i16 < 100; i16++) {
                                jArr6[i16] = parsableByteArray4.readUnsignedByte();
                            }
                            jArr = jArr6;
                        } else {
                            jArr = null;
                        }
                        if ((readInt & 8) != 0) {
                            parsableByteArray4.skipBytes(4);
                        }
                        if (parsableByteArray4.bytesLeft() < 24) {
                            parsableByteArray4.skipBytes(21);
                            int readUnsignedInt24 = parsableByteArray4.readUnsignedInt24();
                            i7 = (16773120 & readUnsignedInt24) >> 12;
                            i6 = readUnsignedInt24 & 4095;
                        } else {
                            i6 = -1;
                            i7 = -1;
                        }
                        long j13 = readUnsignedIntToInt;
                        int i17 = mpegAudioUtil$Header.frameSize;
                        int i18 = mpegAudioUtil$Header.sampleRate;
                        int i19 = mpegAudioUtil$Header.bitrate;
                        int i20 = mpegAudioUtil$Header.samplesPerFrame;
                        if ((gaplessInfoHolder.encoderDelay != -1 || gaplessInfoHolder.encoderPadding == -1) && i7 != -1 && i6 != -1) {
                            gaplessInfoHolder.encoderDelay = i7;
                            gaplessInfoHolder.encoderPadding = i6;
                        }
                        DefaultExtractorInput defaultExtractorInput4 = (DefaultExtractorInput) extractorInput;
                        long j14 = defaultExtractorInput4.position;
                        j = defaultExtractorInput4.streamLength;
                        if (j != -1 || readUnsignedInt == -1) {
                            gaplessInfoHolder2 = gaplessInfoHolder;
                        } else {
                            gaplessInfoHolder2 = gaplessInfoHolder;
                            long j15 = j14 + readUnsignedInt;
                            if (j != j15) {
                                Log.i("Mp3Extractor", "Data size mismatch between stream (" + j + ") and Xing frame (" + j15 + "), using Xing value.");
                            }
                        }
                        defaultExtractorInput4.skipFully(mpegAudioUtil$Header.frameSize);
                        if (i5 != 1483304551) {
                            if (j13 == -1 || j13 == 0) {
                                j5 = -9223372036854775807L;
                                j6 = -9223372036854775807L;
                            } else {
                                j6 = Util.sampleCountToDurationUs((j13 * i20) - 1, i18);
                                j5 = -9223372036854775807L;
                            }
                            if (j6 != j5) {
                                constantBitrateSeeker = (readUnsignedInt == -1 || jArr == null) ? new XingSeeker(j14, i17, j6, i19, -1L, null) : new XingSeeker(j14, i17, j6, i19, readUnsignedInt, jArr);
                                seeker = constantBitrateSeeker;
                            }
                            seeker = null;
                        } else {
                            if (j13 == -1 || j13 == 0) {
                                j2 = -9223372036854775807L;
                                j3 = -9223372036854775807L;
                            } else {
                                j3 = Util.sampleCountToDurationUs((i20 * j13) - 1, i18);
                                j2 = -9223372036854775807L;
                            }
                            if (j3 != j2) {
                                if (readUnsignedInt != -1) {
                                    j = j14 + readUnsignedInt;
                                    j4 = readUnsignedInt - i17;
                                } else if (j != -1) {
                                    j4 = (j - j14) - i17;
                                }
                                long j16 = j;
                                long j17 = j4;
                                RoundingMode roundingMode = RoundingMode.HALF_UP;
                                constantBitrateSeeker = new ConstantBitrateSeeker(j16, j14 + i17, DurationKt.checkedCast(Util.scaleLargeValue(j17, 8000000L, j3, roundingMode)), DurationKt.checkedCast(ImageLoaders.divide(j17, j13, roundingMode)), false);
                                seeker = constantBitrateSeeker;
                            }
                            seeker = null;
                        }
                        mp3Extractor = this;
                        metadata = mp3Extractor.metadata;
                        DefaultExtractorInput defaultExtractorInput32 = (DefaultExtractorInput) extractorInput;
                        long j112 = defaultExtractorInput32.position;
                        if (metadata != null) {
                        }
                        mlltSeeker = null;
                        z = mp3Extractor.disableSeeking;
                        int i1522 = mp3Extractor.flags;
                        if (z) {
                        }
                        constantBitrateSeeker2 = seeker;
                        parsableByteArray = parsableByteArray2;
                        mp3Extractor.seeker = constantBitrateSeeker2;
                        mp3Extractor.extractorOutput.seekMap(constantBitrateSeeker2);
                        Format.Builder builder222 = new Format.Builder();
                        builder222.sampleMimeType = MimeTypes.normalizeMimeType((String) mpegAudioUtil$Header.mimeType);
                        builder222.maxInputSize = 4096;
                        builder222.channelCount = mpegAudioUtil$Header.channels;
                        builder222.sampleRate = mpegAudioUtil$Header.sampleRate;
                        GaplessInfoHolder gaplessInfoHolder3222 = gaplessInfoHolder2;
                        builder222.encoderDelay = gaplessInfoHolder3222.encoderDelay;
                        builder222.encoderPadding = gaplessInfoHolder3222.encoderPadding;
                        builder222.metadata = (i1522 & 8) != 0 ? null : mp3Extractor.metadata;
                        if (mp3Extractor.seeker.getAverageBitrate() != -2147483647) {
                        }
                        mp3Extractor.currentTrackOutput.format(new Format(builder222));
                        mp3Extractor.firstSamplePosition = defaultExtractorInput32.position;
                    }
                    if (parsableByteArray4.limit >= 40) {
                        parsableByteArray4.setPosition(36);
                        if (parsableByteArray4.readInt() == 1447187017) {
                            i5 = 1447187017;
                            gaplessInfoHolder = mp3Extractor.gaplessInfoHolder;
                            long j72 = -1;
                            if (i5 != 1231971951) {
                            }
                            mpegAudioUtil$Header = mpegAudioUtil$Header2;
                            parsableByteArray2 = parsableByteArray3;
                            readInt = parsableByteArray4.readInt();
                            if ((readInt & 1) == 0) {
                            }
                            if ((readInt & 2) == 0) {
                            }
                            if ((readInt & 4) != 4) {
                            }
                            if ((readInt & 8) != 0) {
                            }
                            if (parsableByteArray4.bytesLeft() < 24) {
                            }
                            long j132 = readUnsignedIntToInt;
                            int i172 = mpegAudioUtil$Header.frameSize;
                            int i182 = mpegAudioUtil$Header.sampleRate;
                            int i192 = mpegAudioUtil$Header.bitrate;
                            int i202 = mpegAudioUtil$Header.samplesPerFrame;
                            if (gaplessInfoHolder.encoderDelay != -1) {
                            }
                            gaplessInfoHolder.encoderDelay = i7;
                            gaplessInfoHolder.encoderPadding = i6;
                            DefaultExtractorInput defaultExtractorInput42 = (DefaultExtractorInput) extractorInput;
                            long j142 = defaultExtractorInput42.position;
                            j = defaultExtractorInput42.streamLength;
                            if (j != -1) {
                            }
                            gaplessInfoHolder2 = gaplessInfoHolder;
                            defaultExtractorInput42.skipFully(mpegAudioUtil$Header.frameSize);
                            if (i5 != 1483304551) {
                            }
                            mp3Extractor = this;
                            metadata = mp3Extractor.metadata;
                            DefaultExtractorInput defaultExtractorInput322 = (DefaultExtractorInput) extractorInput;
                            long j1122 = defaultExtractorInput322.position;
                            if (metadata != null) {
                            }
                            mlltSeeker = null;
                            z = mp3Extractor.disableSeeking;
                            int i15222 = mp3Extractor.flags;
                            if (z) {
                            }
                            constantBitrateSeeker2 = seeker;
                            parsableByteArray = parsableByteArray2;
                            mp3Extractor.seeker = constantBitrateSeeker2;
                            mp3Extractor.extractorOutput.seekMap(constantBitrateSeeker2);
                            Format.Builder builder2222 = new Format.Builder();
                            builder2222.sampleMimeType = MimeTypes.normalizeMimeType((String) mpegAudioUtil$Header.mimeType);
                            builder2222.maxInputSize = 4096;
                            builder2222.channelCount = mpegAudioUtil$Header.channels;
                            builder2222.sampleRate = mpegAudioUtil$Header.sampleRate;
                            GaplessInfoHolder gaplessInfoHolder32222 = gaplessInfoHolder2;
                            builder2222.encoderDelay = gaplessInfoHolder32222.encoderDelay;
                            builder2222.encoderPadding = gaplessInfoHolder32222.encoderPadding;
                            builder2222.metadata = (i15222 & 8) != 0 ? null : mp3Extractor.metadata;
                            if (mp3Extractor.seeker.getAverageBitrate() != -2147483647) {
                            }
                            mp3Extractor.currentTrackOutput.format(new Format(builder2222));
                            mp3Extractor.firstSamplePosition = defaultExtractorInput322.position;
                        }
                    }
                    i5 = 0;
                    gaplessInfoHolder = mp3Extractor.gaplessInfoHolder;
                    long j722 = -1;
                    if (i5 != 1231971951) {
                    }
                    mpegAudioUtil$Header = mpegAudioUtil$Header2;
                    parsableByteArray2 = parsableByteArray3;
                    readInt = parsableByteArray4.readInt();
                    if ((readInt & 1) == 0) {
                    }
                    if ((readInt & 2) == 0) {
                    }
                    if ((readInt & 4) != 4) {
                    }
                    if ((readInt & 8) != 0) {
                    }
                    if (parsableByteArray4.bytesLeft() < 24) {
                    }
                    long j1322 = readUnsignedIntToInt;
                    int i1722 = mpegAudioUtil$Header.frameSize;
                    int i1822 = mpegAudioUtil$Header.sampleRate;
                    int i1922 = mpegAudioUtil$Header.bitrate;
                    int i2022 = mpegAudioUtil$Header.samplesPerFrame;
                    if (gaplessInfoHolder.encoderDelay != -1) {
                    }
                    gaplessInfoHolder.encoderDelay = i7;
                    gaplessInfoHolder.encoderPadding = i6;
                    DefaultExtractorInput defaultExtractorInput422 = (DefaultExtractorInput) extractorInput;
                    long j1422 = defaultExtractorInput422.position;
                    j = defaultExtractorInput422.streamLength;
                    if (j != -1) {
                    }
                    gaplessInfoHolder2 = gaplessInfoHolder;
                    defaultExtractorInput422.skipFully(mpegAudioUtil$Header.frameSize);
                    if (i5 != 1483304551) {
                    }
                    mp3Extractor = this;
                    metadata = mp3Extractor.metadata;
                    DefaultExtractorInput defaultExtractorInput3222 = (DefaultExtractorInput) extractorInput;
                    long j11222 = defaultExtractorInput3222.position;
                    if (metadata != null) {
                    }
                    mlltSeeker = null;
                    z = mp3Extractor.disableSeeking;
                    int i152222 = mp3Extractor.flags;
                    if (z) {
                    }
                    constantBitrateSeeker2 = seeker;
                    parsableByteArray = parsableByteArray2;
                    mp3Extractor.seeker = constantBitrateSeeker2;
                    mp3Extractor.extractorOutput.seekMap(constantBitrateSeeker2);
                    Format.Builder builder22222 = new Format.Builder();
                    builder22222.sampleMimeType = MimeTypes.normalizeMimeType((String) mpegAudioUtil$Header.mimeType);
                    builder22222.maxInputSize = 4096;
                    builder22222.channelCount = mpegAudioUtil$Header.channels;
                    builder22222.sampleRate = mpegAudioUtil$Header.sampleRate;
                    GaplessInfoHolder gaplessInfoHolder322222 = gaplessInfoHolder2;
                    builder22222.encoderDelay = gaplessInfoHolder322222.encoderDelay;
                    builder22222.encoderPadding = gaplessInfoHolder322222.encoderPadding;
                    builder22222.metadata = (i152222 & 8) != 0 ? null : mp3Extractor.metadata;
                    if (mp3Extractor.seeker.getAverageBitrate() != -2147483647) {
                    }
                    mp3Extractor.currentTrackOutput.format(new Format(builder22222));
                    mp3Extractor.firstSamplePosition = defaultExtractorInput3222.position;
                }
                i4 = 21;
                if (parsableByteArray4.limit >= i4 + 4) {
                }
                if (parsableByteArray4.limit >= 40) {
                }
                i5 = 0;
                gaplessInfoHolder = mp3Extractor.gaplessInfoHolder;
                long j7222 = -1;
                if (i5 != 1231971951) {
                }
                mpegAudioUtil$Header = mpegAudioUtil$Header2;
                parsableByteArray2 = parsableByteArray3;
                readInt = parsableByteArray4.readInt();
                if ((readInt & 1) == 0) {
                }
                if ((readInt & 2) == 0) {
                }
                if ((readInt & 4) != 4) {
                }
                if ((readInt & 8) != 0) {
                }
                if (parsableByteArray4.bytesLeft() < 24) {
                }
                long j13222 = readUnsignedIntToInt;
                int i17222 = mpegAudioUtil$Header.frameSize;
                int i18222 = mpegAudioUtil$Header.sampleRate;
                int i19222 = mpegAudioUtil$Header.bitrate;
                int i20222 = mpegAudioUtil$Header.samplesPerFrame;
                if (gaplessInfoHolder.encoderDelay != -1) {
                }
                gaplessInfoHolder.encoderDelay = i7;
                gaplessInfoHolder.encoderPadding = i6;
                DefaultExtractorInput defaultExtractorInput4222 = (DefaultExtractorInput) extractorInput;
                long j14222 = defaultExtractorInput4222.position;
                j = defaultExtractorInput4222.streamLength;
                if (j != -1) {
                }
                gaplessInfoHolder2 = gaplessInfoHolder;
                defaultExtractorInput4222.skipFully(mpegAudioUtil$Header.frameSize);
                if (i5 != 1483304551) {
                }
                mp3Extractor = this;
                metadata = mp3Extractor.metadata;
                DefaultExtractorInput defaultExtractorInput32222 = (DefaultExtractorInput) extractorInput;
                long j112222 = defaultExtractorInput32222.position;
                if (metadata != null) {
                }
                mlltSeeker = null;
                z = mp3Extractor.disableSeeking;
                int i1522222 = mp3Extractor.flags;
                if (z) {
                }
                constantBitrateSeeker2 = seeker;
                parsableByteArray = parsableByteArray2;
                mp3Extractor.seeker = constantBitrateSeeker2;
                mp3Extractor.extractorOutput.seekMap(constantBitrateSeeker2);
                Format.Builder builder222222 = new Format.Builder();
                builder222222.sampleMimeType = MimeTypes.normalizeMimeType((String) mpegAudioUtil$Header.mimeType);
                builder222222.maxInputSize = 4096;
                builder222222.channelCount = mpegAudioUtil$Header.channels;
                builder222222.sampleRate = mpegAudioUtil$Header.sampleRate;
                GaplessInfoHolder gaplessInfoHolder3222222 = gaplessInfoHolder2;
                builder222222.encoderDelay = gaplessInfoHolder3222222.encoderDelay;
                builder222222.encoderPadding = gaplessInfoHolder3222222.encoderPadding;
                builder222222.metadata = (i1522222 & 8) != 0 ? null : mp3Extractor.metadata;
                if (mp3Extractor.seeker.getAverageBitrate() != -2147483647) {
                }
                mp3Extractor.currentTrackOutput.format(new Format(builder222222));
                mp3Extractor.firstSamplePosition = defaultExtractorInput32222.position;
            } else {
                if (mpegAudioUtil$Header2.channels == 1) {
                    i4 = 13;
                    if (parsableByteArray4.limit >= i4 + 4) {
                    }
                    if (parsableByteArray4.limit >= 40) {
                    }
                    i5 = 0;
                    gaplessInfoHolder = mp3Extractor.gaplessInfoHolder;
                    long j72222 = -1;
                    if (i5 != 1231971951) {
                    }
                    mpegAudioUtil$Header = mpegAudioUtil$Header2;
                    parsableByteArray2 = parsableByteArray3;
                    readInt = parsableByteArray4.readInt();
                    if ((readInt & 1) == 0) {
                    }
                    if ((readInt & 2) == 0) {
                    }
                    if ((readInt & 4) != 4) {
                    }
                    if ((readInt & 8) != 0) {
                    }
                    if (parsableByteArray4.bytesLeft() < 24) {
                    }
                    long j132222 = readUnsignedIntToInt;
                    int i172222 = mpegAudioUtil$Header.frameSize;
                    int i182222 = mpegAudioUtil$Header.sampleRate;
                    int i192222 = mpegAudioUtil$Header.bitrate;
                    int i202222 = mpegAudioUtil$Header.samplesPerFrame;
                    if (gaplessInfoHolder.encoderDelay != -1) {
                    }
                    gaplessInfoHolder.encoderDelay = i7;
                    gaplessInfoHolder.encoderPadding = i6;
                    DefaultExtractorInput defaultExtractorInput42222 = (DefaultExtractorInput) extractorInput;
                    long j142222 = defaultExtractorInput42222.position;
                    j = defaultExtractorInput42222.streamLength;
                    if (j != -1) {
                    }
                    gaplessInfoHolder2 = gaplessInfoHolder;
                    defaultExtractorInput42222.skipFully(mpegAudioUtil$Header.frameSize);
                    if (i5 != 1483304551) {
                    }
                    mp3Extractor = this;
                    metadata = mp3Extractor.metadata;
                    DefaultExtractorInput defaultExtractorInput322222 = (DefaultExtractorInput) extractorInput;
                    long j1122222 = defaultExtractorInput322222.position;
                    if (metadata != null) {
                    }
                    mlltSeeker = null;
                    z = mp3Extractor.disableSeeking;
                    int i15222222 = mp3Extractor.flags;
                    if (z) {
                    }
                    constantBitrateSeeker2 = seeker;
                    parsableByteArray = parsableByteArray2;
                    mp3Extractor.seeker = constantBitrateSeeker2;
                    mp3Extractor.extractorOutput.seekMap(constantBitrateSeeker2);
                    Format.Builder builder2222222 = new Format.Builder();
                    builder2222222.sampleMimeType = MimeTypes.normalizeMimeType((String) mpegAudioUtil$Header.mimeType);
                    builder2222222.maxInputSize = 4096;
                    builder2222222.channelCount = mpegAudioUtil$Header.channels;
                    builder2222222.sampleRate = mpegAudioUtil$Header.sampleRate;
                    GaplessInfoHolder gaplessInfoHolder32222222 = gaplessInfoHolder2;
                    builder2222222.encoderDelay = gaplessInfoHolder32222222.encoderDelay;
                    builder2222222.encoderPadding = gaplessInfoHolder32222222.encoderPadding;
                    builder2222222.metadata = (i15222222 & 8) != 0 ? null : mp3Extractor.metadata;
                    if (mp3Extractor.seeker.getAverageBitrate() != -2147483647) {
                    }
                    mp3Extractor.currentTrackOutput.format(new Format(builder2222222));
                    mp3Extractor.firstSamplePosition = defaultExtractorInput322222.position;
                }
                i4 = 21;
                if (parsableByteArray4.limit >= i4 + 4) {
                }
                if (parsableByteArray4.limit >= 40) {
                }
                i5 = 0;
                gaplessInfoHolder = mp3Extractor.gaplessInfoHolder;
                long j722222 = -1;
                if (i5 != 1231971951) {
                }
                mpegAudioUtil$Header = mpegAudioUtil$Header2;
                parsableByteArray2 = parsableByteArray3;
                readInt = parsableByteArray4.readInt();
                if ((readInt & 1) == 0) {
                }
                if ((readInt & 2) == 0) {
                }
                if ((readInt & 4) != 4) {
                }
                if ((readInt & 8) != 0) {
                }
                if (parsableByteArray4.bytesLeft() < 24) {
                }
                long j1322222 = readUnsignedIntToInt;
                int i1722222 = mpegAudioUtil$Header.frameSize;
                int i1822222 = mpegAudioUtil$Header.sampleRate;
                int i1922222 = mpegAudioUtil$Header.bitrate;
                int i2022222 = mpegAudioUtil$Header.samplesPerFrame;
                if (gaplessInfoHolder.encoderDelay != -1) {
                }
                gaplessInfoHolder.encoderDelay = i7;
                gaplessInfoHolder.encoderPadding = i6;
                DefaultExtractorInput defaultExtractorInput422222 = (DefaultExtractorInput) extractorInput;
                long j1422222 = defaultExtractorInput422222.position;
                j = defaultExtractorInput422222.streamLength;
                if (j != -1) {
                }
                gaplessInfoHolder2 = gaplessInfoHolder;
                defaultExtractorInput422222.skipFully(mpegAudioUtil$Header.frameSize);
                if (i5 != 1483304551) {
                }
                mp3Extractor = this;
                metadata = mp3Extractor.metadata;
                DefaultExtractorInput defaultExtractorInput3222222 = (DefaultExtractorInput) extractorInput;
                long j11222222 = defaultExtractorInput3222222.position;
                if (metadata != null) {
                }
                mlltSeeker = null;
                z = mp3Extractor.disableSeeking;
                int i152222222 = mp3Extractor.flags;
                if (z) {
                }
                constantBitrateSeeker2 = seeker;
                parsableByteArray = parsableByteArray2;
                mp3Extractor.seeker = constantBitrateSeeker2;
                mp3Extractor.extractorOutput.seekMap(constantBitrateSeeker2);
                Format.Builder builder22222222 = new Format.Builder();
                builder22222222.sampleMimeType = MimeTypes.normalizeMimeType((String) mpegAudioUtil$Header.mimeType);
                builder22222222.maxInputSize = 4096;
                builder22222222.channelCount = mpegAudioUtil$Header.channels;
                builder22222222.sampleRate = mpegAudioUtil$Header.sampleRate;
                GaplessInfoHolder gaplessInfoHolder322222222 = gaplessInfoHolder2;
                builder22222222.encoderDelay = gaplessInfoHolder322222222.encoderDelay;
                builder22222222.encoderPadding = gaplessInfoHolder322222222.encoderPadding;
                builder22222222.metadata = (i152222222 & 8) != 0 ? null : mp3Extractor.metadata;
                if (mp3Extractor.seeker.getAverageBitrate() != -2147483647) {
                }
                mp3Extractor.currentTrackOutput.format(new Format(builder22222222));
                mp3Extractor.firstSamplePosition = defaultExtractorInput3222222.position;
            }
            if (mp3Extractor.sampleBytesRemaining == 0) {
                ((DefaultExtractorInput) extractorInput2).peekBufferPosition = 0;
                DefaultExtractorInput defaultExtractorInput5 = (DefaultExtractorInput) extractorInput2;
                if (!mp3Extractor.peekEndOfStreamOrHeader(defaultExtractorInput5)) {
                    parsableByteArray.setPosition(0);
                    int readInt4 = parsableByteArray.readInt();
                    if (((-128000) & readInt4) != (mp3Extractor.synchronizedHeaderData & (-128000)) || AacUtil.getFrameSize(readInt4) == -1) {
                        defaultExtractorInput5.skipFully(1);
                        mp3Extractor.synchronizedHeaderData = 0;
                        i3 = 0;
                        i2 = i3;
                        i = -1;
                        if (i2 == i) {
                            Seeker seeker3 = mp3Extractor.seeker;
                            if (seeker3 instanceof IndexSeeker) {
                                long j18 = ((mp3Extractor.samplesRead * 1000000) / mpegAudioUtil$Header.sampleRate) + mp3Extractor.basisTimeUs;
                                if (seeker3.getDurationUs() != j18) {
                                    Seeker seeker4 = mp3Extractor.seeker;
                                    ((IndexSeeker) seeker4).indexSeekMap.durationUs = j18;
                                    mp3Extractor.extractorOutput.seekMap(seeker4);
                                }
                            }
                        }
                        return i2;
                    }
                    mpegAudioUtil$Header.setForHeaderData(readInt4);
                    if (mp3Extractor.basisTimeUs == -9223372036854775807L) {
                        mp3Extractor.basisTimeUs = mp3Extractor.seeker.getTimeUs(defaultExtractorInput5.position);
                    }
                    int i21 = mpegAudioUtil$Header.frameSize;
                    mp3Extractor.sampleBytesRemaining = i21;
                    long j19 = defaultExtractorInput5.position + i21;
                    mp3Extractor.endPositionOfLastSampleRead = j19;
                    Seeker seeker5 = mp3Extractor.seeker;
                    if (seeker5 instanceof IndexSeeker) {
                        IndexSeeker indexSeeker = (IndexSeeker) seeker5;
                        long j20 = (((mp3Extractor.samplesRead + mpegAudioUtil$Header.samplesPerFrame) * 1000000) / mpegAudioUtil$Header.sampleRate) + mp3Extractor.basisTimeUs;
                        LongArray longArray = indexSeeker.indexSeekMap.timesUs;
                        int i22 = longArray.size;
                        IndexSeekMap indexSeekMap = indexSeeker.indexSeekMap;
                        if (i22 == 0 || j20 - longArray.get(i22 - 1) >= 100000) {
                            indexSeekMap.addSeekPoint(j20, j19);
                        }
                        if (mp3Extractor.isSeekInProgress) {
                            long j21 = mp3Extractor.seekTimeUs;
                            LongArray longArray2 = indexSeekMap.timesUs;
                            int i23 = longArray2.size;
                            if (i23 != 0 && j21 - longArray2.get(i23 - 1) < 100000) {
                                mp3Extractor.isSeekInProgress = false;
                                mp3Extractor.currentTrackOutput = mp3Extractor.realTrackOutput;
                            }
                        }
                    }
                }
                i3 = -1;
                i2 = i3;
                i = -1;
                if (i2 == i) {
                }
                return i2;
            }
            sampleData = mp3Extractor.currentTrackOutput.sampleData((DataReader) extractorInput2, mp3Extractor.sampleBytesRemaining, true);
            if (sampleData != -1) {
                int i24 = mp3Extractor.sampleBytesRemaining - sampleData;
                mp3Extractor.sampleBytesRemaining = i24;
                if (i24 <= 0) {
                    mp3Extractor.currentTrackOutput.sampleMetadata(((mp3Extractor.samplesRead * 1000000) / mpegAudioUtil$Header.sampleRate) + mp3Extractor.basisTimeUs, 1, mpegAudioUtil$Header.frameSize, 0, null);
                    mp3Extractor.samplesRead += mpegAudioUtil$Header.samplesPerFrame;
                    mp3Extractor.sampleBytesRemaining = 0;
                    i3 = 0;
                    i2 = i3;
                    i = -1;
                    if (i2 == i) {
                    }
                    return i2;
                }
                i3 = 0;
                i2 = i3;
                i = -1;
                if (i2 == i) {
                }
                return i2;
            }
            i3 = -1;
            i2 = i3;
            i = -1;
            if (i2 == i) {
            }
            return i2;
        }
        mpegAudioUtil$Header = mpegAudioUtil$Header2;
        parsableByteArray = parsableByteArray3;
        long j22 = mp3Extractor.firstSamplePosition;
        if (j22 != 0) {
            extractorInput2 = extractorInput;
            long j23 = ((DefaultExtractorInput) extractorInput2).position;
            if (j23 < j22) {
                ((DefaultExtractorInput) extractorInput2).skipFully((int) (j22 - j23));
            }
            if (mp3Extractor.sampleBytesRemaining == 0) {
            }
            sampleData = mp3Extractor.currentTrackOutput.sampleData((DataReader) extractorInput2, mp3Extractor.sampleBytesRemaining, true);
            if (sampleData != -1) {
            }
            i3 = -1;
            i2 = i3;
            i = -1;
            if (i2 == i) {
            }
            return i2;
        }
        extractorInput2 = extractorInput;
        if (mp3Extractor.sampleBytesRemaining == 0) {
        }
        sampleData = mp3Extractor.currentTrackOutput.sampleData((DataReader) extractorInput2, mp3Extractor.sampleBytesRemaining, true);
        if (sampleData != -1) {
        }
        i3 = -1;
        i2 = i3;
        i = -1;
        if (i2 == i) {
        }
        return i2;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void release() {
    }

    @Override // androidx.media3.extractor.Extractor
    public final void seek(long j, long j2) {
        this.synchronizedHeaderData = 0;
        this.basisTimeUs = -9223372036854775807L;
        this.samplesRead = 0L;
        this.sampleBytesRemaining = 0;
        this.seekTimeUs = j2;
        Seeker seeker = this.seeker;
        if (seeker instanceof IndexSeeker) {
            LongArray longArray = ((IndexSeeker) seeker).indexSeekMap.timesUs;
            int i = longArray.size;
            if (i != 0 && j2 - longArray.get(i - 1) < 100000) {
                return;
            }
            this.isSeekInProgress = true;
            this.currentTrackOutput = this.skippingTrackOutput;
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean sniff(ExtractorInput extractorInput) {
        return synchronize((DefaultExtractorInput) extractorInput, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a3, code lost:
    
        if (r18 == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a5, code lost:
    
        r17.skipFully(r4 + r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ac, code lost:
    
        r16.synchronizedHeaderData = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ae, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00aa, code lost:
    
        r17.peekBufferPosition = 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean synchronize(DefaultExtractorInput defaultExtractorInput, boolean z) {
        int i;
        int i2;
        int frameSize;
        int i3 = z ? 32768 : 131072;
        defaultExtractorInput.peekBufferPosition = 0;
        if (defaultExtractorInput.position == 0) {
            Metadata peekId3Data = this.id3Peeker.peekId3Data(defaultExtractorInput, (this.flags & 8) == 0 ? null : REQUIRED_ID3_FRAME_PREDICATE);
            this.metadata = peekId3Data;
            if (peekId3Data != null) {
                this.gaplessInfoHolder.setFromMetadata(peekId3Data);
            }
            i = (int) defaultExtractorInput.getPeekPosition();
            if (!z) {
                defaultExtractorInput.skipFully(i);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (!peekEndOfStreamOrHeader(defaultExtractorInput)) {
                ParsableByteArray parsableByteArray = this.scratch;
                parsableByteArray.setPosition(0);
                int readInt = parsableByteArray.readInt();
                if ((i2 == 0 || ((-128000) & readInt) == (i2 & (-128000))) && (frameSize = AacUtil.getFrameSize(readInt)) != -1) {
                    i4++;
                    if (i4 != 1) {
                        if (i4 == 4) {
                            break;
                        }
                    } else {
                        this.synchronizedHeader.setForHeaderData(readInt);
                        i2 = readInt;
                    }
                    defaultExtractorInput.advancePeekPosition(frameSize - 4, false);
                } else {
                    int i6 = i5 + 1;
                    if (i5 == i3) {
                        if (z) {
                            return false;
                        }
                        maybeUpdateCbrDurationToLastSample();
                        throw new EOFException();
                    }
                    if (z) {
                        defaultExtractorInput.peekBufferPosition = 0;
                        defaultExtractorInput.advancePeekPosition(i + i6, false);
                    } else {
                        defaultExtractorInput.skipFully(1);
                    }
                    i4 = 0;
                    i5 = i6;
                    i2 = 0;
                }
            } else if (i4 <= 0) {
                maybeUpdateCbrDurationToLastSample();
                throw new EOFException();
            }
        }
    }
}
