package androidx.media3.extractor.jpeg;

import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.exoplayer.source.ProgressiveMediaPeriod;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.metadata.mp4.MotionPhotoMetadata;
import androidx.media3.extractor.mp4.Mp4Extractor;
import androidx.media3.extractor.text.SubtitleParser;
import com.google.common.collect.RegularImmutableList;
import okhttp3.internal.http1.HeadersReader;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public final class JpegMotionPhotoExtractor implements Extractor {
    public ProgressiveMediaPeriod extractorOutput;
    public DefaultExtractorInput lastExtractorInput;
    public int marker;
    public MotionPhotoMetadata motionPhotoMetadata;
    public Mp4Extractor mp4Extractor;
    public HeadersReader mp4ExtractorStartOffsetExtractorInput;
    public int segmentLength;
    public int state;
    public final ParsableByteArray scratch = new ParsableByteArray(6);
    public long mp4StartPosition = -1;

    public final void endReading() {
        ProgressiveMediaPeriod progressiveMediaPeriod = this.extractorOutput;
        progressiveMediaPeriod.getClass();
        progressiveMediaPeriod.endTracks();
        this.extractorOutput.seekMap(new SeekMap.Unseekable(-9223372036854775807L));
        this.state = 6;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void init(ExtractorOutput extractorOutput) {
        this.extractorOutput = (ProgressiveMediaPeriod) extractorOutput;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0186  */
    @Override // androidx.media3.extractor.Extractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int read(ExtractorInput extractorInput, PositionHolder positionHolder) {
        String readNullTerminatedString;
        HeadersReader headersReader;
        RegularImmutableList regularImmutableList;
        int i;
        MotionPhotoMetadata motionPhotoMetadata;
        long j;
        int i2 = this.state;
        ParsableByteArray parsableByteArray = this.scratch;
        if (i2 == 0) {
            parsableByteArray.reset(2);
            ((DefaultExtractorInput) extractorInput).readFully(parsableByteArray.data, 0, 2, false);
            int readUnsignedShort = parsableByteArray.readUnsignedShort();
            this.marker = readUnsignedShort;
            if (readUnsignedShort == 65498) {
                if (this.mp4StartPosition != -1) {
                    this.state = 4;
                    return 0;
                }
                endReading();
                return 0;
            }
            if ((readUnsignedShort >= 65488 && readUnsignedShort <= 65497) || readUnsignedShort == 65281) {
                return 0;
            }
            this.state = 1;
            return 0;
        }
        if (i2 == 1) {
            parsableByteArray.reset(2);
            ((DefaultExtractorInput) extractorInput).readFully(parsableByteArray.data, 0, 2, false);
            this.segmentLength = parsableByteArray.readUnsignedShort() - 2;
            this.state = 2;
            return 0;
        }
        if (i2 != 2) {
            if (i2 != 4) {
                if (i2 != 5) {
                    if (i2 == 6) {
                        return -1;
                    }
                    throw new IllegalStateException();
                }
                if (this.mp4ExtractorStartOffsetExtractorInput == null || extractorInput != this.lastExtractorInput) {
                    DefaultExtractorInput defaultExtractorInput = (DefaultExtractorInput) extractorInput;
                    this.lastExtractorInput = defaultExtractorInput;
                    this.mp4ExtractorStartOffsetExtractorInput = new HeadersReader(defaultExtractorInput, this.mp4StartPosition);
                }
                Mp4Extractor mp4Extractor = this.mp4Extractor;
                mp4Extractor.getClass();
                int read = mp4Extractor.read(this.mp4ExtractorStartOffsetExtractorInput, positionHolder);
                if (read == 1) {
                    positionHolder.position += this.mp4StartPosition;
                }
                return read;
            }
            long j2 = ((DefaultExtractorInput) extractorInput).position;
            long j3 = this.mp4StartPosition;
            if (j2 != j3) {
                positionHolder.position = j3;
                return 1;
            }
            DefaultExtractorInput defaultExtractorInput2 = (DefaultExtractorInput) extractorInput;
            if (defaultExtractorInput2.peekFully(parsableByteArray.data, 0, 1, true)) {
                defaultExtractorInput2.peekBufferPosition = 0;
                if (this.mp4Extractor == null) {
                    this.mp4Extractor = new Mp4Extractor(SubtitleParser.Factory.UNSUPPORTED, 8);
                }
                HeadersReader headersReader2 = new HeadersReader(defaultExtractorInput2, this.mp4StartPosition);
                this.mp4ExtractorStartOffsetExtractorInput = headersReader2;
                if (this.mp4Extractor.sniff(headersReader2)) {
                    Mp4Extractor mp4Extractor2 = this.mp4Extractor;
                    long j4 = this.mp4StartPosition;
                    ProgressiveMediaPeriod progressiveMediaPeriod = this.extractorOutput;
                    progressiveMediaPeriod.getClass();
                    mp4Extractor2.init(new HeadersReader(j4, progressiveMediaPeriod));
                    MotionPhotoMetadata motionPhotoMetadata2 = this.motionPhotoMetadata;
                    motionPhotoMetadata2.getClass();
                    ProgressiveMediaPeriod progressiveMediaPeriod2 = this.extractorOutput;
                    progressiveMediaPeriod2.getClass();
                    TrackOutput track = progressiveMediaPeriod2.track(1024, 4);
                    Format.Builder builder = new Format.Builder();
                    builder.containerMimeType = MimeTypes.normalizeMimeType("image/jpeg");
                    builder.metadata = new Metadata(motionPhotoMetadata2);
                    track.format(new Format(builder));
                    this.state = 5;
                } else {
                    endReading();
                }
            } else {
                endReading();
            }
            return 0;
        }
        if (this.marker == 65505) {
            ParsableByteArray parsableByteArray2 = new ParsableByteArray(this.segmentLength);
            ((DefaultExtractorInput) extractorInput).readFully(parsableByteArray2.data, 0, this.segmentLength, false);
            if (this.motionPhotoMetadata == null && "http://ns.adobe.com/xap/1.0/".equals(parsableByteArray2.readNullTerminatedString()) && (readNullTerminatedString = parsableByteArray2.readNullTerminatedString()) != null) {
                long j5 = ((DefaultExtractorInput) extractorInput).streamLength;
                if (j5 != -1) {
                    try {
                        headersReader = XmpMotionPhotoDescriptionParser.parseInternal(readNullTerminatedString);
                    } catch (ParserException | NumberFormatException | XmlPullParserException unused) {
                        Log.w("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        headersReader = null;
                    }
                    if (headersReader != null && (i = (regularImmutableList = (RegularImmutableList) headersReader.source).size) >= 2) {
                        boolean z = false;
                        long j6 = -1;
                        long j7 = -1;
                        long j8 = -1;
                        long j9 = -1;
                        for (int i3 = i - 1; i3 >= 0; i3--) {
                            MotionPhotoDescription$ContainerItem motionPhotoDescription$ContainerItem = (MotionPhotoDescription$ContainerItem) regularImmutableList.get(i3);
                            z |= "video/mp4".equals(motionPhotoDescription$ContainerItem.mime);
                            if (i3 == 0) {
                                j5 -= motionPhotoDescription$ContainerItem.padding;
                                j = 0;
                            } else {
                                j = j5 - motionPhotoDescription$ContainerItem.length;
                            }
                            long j10 = j;
                            long j11 = j5;
                            j5 = j10;
                            if (z && j5 != j11) {
                                j9 = j11 - j5;
                                j8 = j5;
                                z = false;
                            }
                            if (i3 == 0) {
                                j7 = j11;
                                j6 = j5;
                            }
                        }
                        if (j8 != -1 && j9 != -1 && j6 != -1 && j7 != -1) {
                            motionPhotoMetadata = new MotionPhotoMetadata(j6, j7, headersReader.headerLimit, j8, j9);
                            this.motionPhotoMetadata = motionPhotoMetadata;
                            if (motionPhotoMetadata != null) {
                                this.mp4StartPosition = motionPhotoMetadata.videoStartPosition;
                            }
                        }
                    }
                }
                motionPhotoMetadata = null;
                this.motionPhotoMetadata = motionPhotoMetadata;
                if (motionPhotoMetadata != null) {
                }
            }
        } else {
            ((DefaultExtractorInput) extractorInput).skipFully(this.segmentLength);
        }
        this.state = 0;
        return 0;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void release() {
        Mp4Extractor mp4Extractor = this.mp4Extractor;
        if (mp4Extractor != null) {
            mp4Extractor.getClass();
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final void seek(long j, long j2) {
        if (j == 0) {
            this.state = 0;
            this.mp4Extractor = null;
        } else if (this.state == 5) {
            Mp4Extractor mp4Extractor = this.mp4Extractor;
            mp4Extractor.getClass();
            mp4Extractor.seek(j, j2);
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean sniff(ExtractorInput extractorInput) {
        DefaultExtractorInput defaultExtractorInput = (DefaultExtractorInput) extractorInput;
        ParsableByteArray parsableByteArray = this.scratch;
        parsableByteArray.reset(2);
        defaultExtractorInput.peekFully(parsableByteArray.data, 0, 2, false);
        if (parsableByteArray.readUnsignedShort() != 65496) {
            return false;
        }
        parsableByteArray.reset(2);
        defaultExtractorInput.peekFully(parsableByteArray.data, 0, 2, false);
        int readUnsignedShort = parsableByteArray.readUnsignedShort();
        this.marker = readUnsignedShort;
        if (readUnsignedShort == 65504) {
            parsableByteArray.reset(2);
            defaultExtractorInput.peekFully(parsableByteArray.data, 0, 2, false);
            defaultExtractorInput.advancePeekPosition(parsableByteArray.readUnsignedShort() - 2, false);
            parsableByteArray.reset(2);
            defaultExtractorInput.peekFully(parsableByteArray.data, 0, 2, false);
            this.marker = parsableByteArray.readUnsignedShort();
        }
        if (this.marker != 65505) {
            return false;
        }
        defaultExtractorInput.advancePeekPosition(2, false);
        parsableByteArray.reset(6);
        defaultExtractorInput.peekFully(parsableByteArray.data, 0, 6, false);
        return parsableByteArray.readUnsignedInt() == 1165519206 && parsableByteArray.readUnsignedShort() == 0;
    }
}
