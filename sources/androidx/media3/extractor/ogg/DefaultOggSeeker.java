package androidx.media3.extractor.ogg;

import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigInteger;

/* loaded from: classes.dex */
public final class DefaultOggSeeker implements OggSeeker {
    public long end;
    public long endGranule;
    public final OggPageHeader pageHeader;
    public final long payloadEndPosition;
    public final long payloadStartPosition;
    public long positionBeforeSeekToEnd;
    public long start;
    public long startGranule;
    public int state;
    public final StreamReader streamReader;
    public long targetGranule;
    public long totalGranules;

    public final class OggSeekMap implements SeekMap {
        public OggSeekMap() {
        }

        @Override // androidx.media3.extractor.SeekMap
        public final long getDurationUs() {
            return (DefaultOggSeeker.this.totalGranules * 1000000) / r5.streamReader.sampleRate;
        }

        @Override // androidx.media3.extractor.SeekMap
        public final SeekMap.SeekPoints getSeekPoints(long j) {
            DefaultOggSeeker defaultOggSeeker = DefaultOggSeeker.this;
            BigInteger valueOf = BigInteger.valueOf((defaultOggSeeker.streamReader.sampleRate * j) / 1000000);
            long j2 = defaultOggSeeker.payloadEndPosition;
            long j3 = defaultOggSeeker.payloadStartPosition;
            SeekPoint seekPoint = new SeekPoint(j, Util.constrainValue((valueOf.multiply(BigInteger.valueOf(j2 - j3)).divide(BigInteger.valueOf(defaultOggSeeker.totalGranules)).longValue() + j3) - 30000, defaultOggSeeker.payloadStartPosition, j2 - 1));
            return new SeekMap.SeekPoints(seekPoint, seekPoint);
        }

        @Override // androidx.media3.extractor.SeekMap
        public final boolean isSeekable() {
            return true;
        }
    }

    public DefaultOggSeeker(StreamReader streamReader, long j, long j2, long j3, long j4, boolean z) {
        Log.checkArgument(j >= 0 && j2 > j);
        this.streamReader = streamReader;
        this.payloadStartPosition = j;
        this.payloadEndPosition = j2;
        if (j3 == j2 - j || z) {
            this.totalGranules = j4;
            this.state = 4;
        } else {
            this.state = 0;
        }
        this.pageHeader = new OggPageHeader();
    }

    @Override // androidx.media3.extractor.ogg.OggSeeker
    public final SeekMap createSeekMap() {
        if (this.totalGranules != 0) {
            return new OggSeekMap();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c2  */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    @Override // androidx.media3.extractor.ogg.OggSeeker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long read(DefaultExtractorInput defaultExtractorInput) {
        OggPageHeader oggPageHeader;
        ?? r2;
        OggPageHeader oggPageHeader2;
        long constrainValue;
        long j;
        int i = this.state;
        long j2 = this.payloadEndPosition;
        OggPageHeader oggPageHeader3 = this.pageHeader;
        if (i == 0) {
            oggPageHeader = oggPageHeader3;
            long j3 = defaultExtractorInput.position;
            this.positionBeforeSeekToEnd = j3;
            this.state = 1;
            long j4 = j2 - 65307;
            if (j4 > j3) {
                return j4;
            }
            r2 = 0;
        } else if (i != 1) {
            if (i == 2) {
                long j5 = this.start;
                long j6 = this.end;
                if (j5 != j6) {
                    long j7 = defaultExtractorInput.position;
                    if (oggPageHeader3.skipToNextPage(defaultExtractorInput, j6)) {
                        oggPageHeader3.populate(defaultExtractorInput, false);
                        defaultExtractorInput.peekBufferPosition = 0;
                        long j8 = this.targetGranule;
                        long j9 = oggPageHeader3.granulePosition;
                        long j10 = j8 - j9;
                        int i2 = oggPageHeader3.headerSize + oggPageHeader3.bodySize;
                        if (0 > j10 || j10 >= 72000) {
                            if (j10 < 0) {
                                this.end = j7;
                                this.endGranule = j9;
                            } else {
                                this.start = defaultExtractorInput.position + i2;
                                this.startGranule = j9;
                            }
                            long j11 = this.end;
                            long j12 = this.start;
                            if (j11 - j12 < 100000) {
                                this.end = j12;
                                constrainValue = j12;
                            } else {
                                oggPageHeader2 = oggPageHeader3;
                                constrainValue = Util.constrainValue((((j11 - j12) * j10) / (this.endGranule - this.startGranule)) + (defaultExtractorInput.position - (i2 * (j10 <= 0 ? 2L : 1L))), j12, j11 - 1);
                                j = -1;
                                if (constrainValue != j) {
                                    return constrainValue;
                                }
                                this.state = 3;
                            }
                        }
                    } else {
                        long j13 = this.start;
                        if (j13 == j7) {
                            throw new IOException("No ogg page can be found.");
                        }
                        constrainValue = j13;
                    }
                    oggPageHeader2 = oggPageHeader3;
                    j = -1;
                    if (constrainValue != j) {
                    }
                }
                oggPageHeader2 = oggPageHeader3;
                j = -1;
                constrainValue = -1;
                if (constrainValue != j) {
                }
            } else {
                if (i != 3) {
                    if (i == 4) {
                        return -1L;
                    }
                    throw new IllegalStateException();
                }
                j = -1;
                oggPageHeader2 = oggPageHeader3;
            }
            OggPageHeader oggPageHeader4 = oggPageHeader2;
            while (true) {
                oggPageHeader4.skipToNextPage(defaultExtractorInput, j);
                oggPageHeader4.populate(defaultExtractorInput, false);
                if (oggPageHeader4.granulePosition > this.targetGranule) {
                    defaultExtractorInput.peekBufferPosition = 0;
                    this.state = 4;
                    return -(this.startGranule + 2);
                }
                defaultExtractorInput.skipFully(oggPageHeader4.headerSize + oggPageHeader4.bodySize);
                this.start = defaultExtractorInput.position;
                this.startGranule = oggPageHeader4.granulePosition;
                j = -1;
            }
        } else {
            oggPageHeader = oggPageHeader3;
            r2 = 0;
        }
        oggPageHeader.type = r2;
        oggPageHeader.granulePosition = 0L;
        oggPageHeader.pageSegmentCount = r2;
        oggPageHeader.headerSize = r2;
        oggPageHeader.bodySize = r2;
        if (!oggPageHeader.skipToNextPage(defaultExtractorInput, -1L)) {
            throw new EOFException();
        }
        oggPageHeader.populate(defaultExtractorInput, r2);
        defaultExtractorInput.skipFully(oggPageHeader.headerSize + oggPageHeader.bodySize);
        long j14 = oggPageHeader.granulePosition;
        while ((oggPageHeader.type & 4) != 4 && oggPageHeader.skipToNextPage(defaultExtractorInput, -1L) && defaultExtractorInput.position < j2 && oggPageHeader.populate(defaultExtractorInput, true)) {
            try {
                defaultExtractorInput.skipFully(oggPageHeader.headerSize + oggPageHeader.bodySize);
                j14 = oggPageHeader.granulePosition;
            } catch (EOFException unused) {
            }
        }
        this.totalGranules = j14;
        this.state = 4;
        return this.positionBeforeSeekToEnd;
    }

    @Override // androidx.media3.extractor.ogg.OggSeeker
    public final void startSeek(long j) {
        this.targetGranule = Util.constrainValue(j, 0L, this.totalGranules - 1);
        this.state = 2;
        this.start = this.payloadStartPosition;
        this.end = this.payloadEndPosition;
        this.startGranule = 0L;
        this.endGranule = this.totalGranules;
    }
}
