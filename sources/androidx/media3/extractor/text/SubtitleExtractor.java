package androidx.media3.extractor.text;

import androidx.compose.runtime.snapshots.Snapshot$Companion$$ExternalSyntheticLambda0;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.ProgressiveMediaPeriod;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.IndexSeekMap;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.text.SubtitleParser;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import kotlin.time.DurationKt;

/* loaded from: classes.dex */
public final class SubtitleExtractor implements Extractor {
    public int bytesRead;
    public final Format format;
    public final ArrayList samples;
    public long seekTimeUs;
    public int state;
    public final SubtitleParser subtitleParser;
    public long[] timestamps;
    public TrackOutput trackOutput;
    public byte[] subtitleData = Util.EMPTY_BYTE_ARRAY;
    public final ParsableByteArray scratchSampleArray = new ParsableByteArray();

    public final class Sample implements Comparable {
        public final byte[] data;
        public final long timeUs;

        public Sample(long j, byte[] bArr) {
            this.timeUs = j;
            this.data = bArr;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return Long.compare(this.timeUs, ((Sample) obj).timeUs);
        }
    }

    public SubtitleExtractor(SubtitleParser subtitleParser, Format format) {
        this.subtitleParser = subtitleParser;
        Format.Builder buildUpon = format.buildUpon();
        buildUpon.sampleMimeType = MimeTypes.normalizeMimeType("application/x-media3-cues");
        buildUpon.codecs = format.sampleMimeType;
        buildUpon.cueReplacementBehavior = subtitleParser.getCueReplacementBehavior();
        this.format = new Format(buildUpon);
        this.samples = new ArrayList();
        this.state = 0;
        this.timestamps = Util.EMPTY_LONG_ARRAY;
        this.seekTimeUs = -9223372036854775807L;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void init(ExtractorOutput extractorOutput) {
        Log.checkState(this.state == 0);
        ProgressiveMediaPeriod progressiveMediaPeriod = (ProgressiveMediaPeriod) extractorOutput;
        TrackOutput track = progressiveMediaPeriod.track(0, 3);
        this.trackOutput = track;
        track.format(this.format);
        progressiveMediaPeriod.endTracks();
        progressiveMediaPeriod.seekMap(new IndexSeekMap(-9223372036854775807L, new long[]{0}, new long[]{0}));
        this.state = 1;
    }

    @Override // androidx.media3.extractor.Extractor
    public final int read(ExtractorInput extractorInput, PositionHolder positionHolder) {
        int i = this.state;
        Log.checkState((i == 0 || i == 5) ? false : true);
        if (this.state == 1) {
            int checkedCast = ((DefaultExtractorInput) extractorInput).streamLength != -1 ? DurationKt.checkedCast(((DefaultExtractorInput) extractorInput).streamLength) : 1024;
            if (checkedCast > this.subtitleData.length) {
                this.subtitleData = new byte[checkedCast];
            }
            this.bytesRead = 0;
            this.state = 2;
        }
        int i2 = this.state;
        ArrayList arrayList = this.samples;
        if (i2 == 2) {
            byte[] bArr = this.subtitleData;
            if (bArr.length == this.bytesRead) {
                this.subtitleData = Arrays.copyOf(bArr, bArr.length + 1024);
            }
            byte[] bArr2 = this.subtitleData;
            int i3 = this.bytesRead;
            DefaultExtractorInput defaultExtractorInput = (DefaultExtractorInput) extractorInput;
            int read = defaultExtractorInput.read(bArr2, i3, bArr2.length - i3);
            if (read != -1) {
                this.bytesRead += read;
            }
            long j = defaultExtractorInput.streamLength;
            if ((j != -1 && this.bytesRead == j) || read == -1) {
                try {
                    long j2 = this.seekTimeUs;
                    this.subtitleParser.parse(this.subtitleData, 0, this.bytesRead, j2 != -9223372036854775807L ? new SubtitleParser.OutputOptions(j2, true) : SubtitleParser.OutputOptions.ALL, new Snapshot$Companion$$ExternalSyntheticLambda0(14, this));
                    Collections.sort(arrayList);
                    this.timestamps = new long[arrayList.size()];
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        this.timestamps[i4] = ((Sample) arrayList.get(i4)).timeUs;
                    }
                    this.subtitleData = Util.EMPTY_BYTE_ARRAY;
                    this.state = 4;
                } catch (RuntimeException e) {
                    throw ParserException.createForMalformedContainer(e, "SubtitleParser failed.");
                }
            }
        }
        if (this.state == 3) {
            if (((DefaultExtractorInput) extractorInput).skip(((DefaultExtractorInput) extractorInput).streamLength != -1 ? DurationKt.checkedCast(((DefaultExtractorInput) extractorInput).streamLength) : 1024) == -1) {
                long j3 = this.seekTimeUs;
                for (int binarySearchFloor = j3 == -9223372036854775807L ? 0 : Util.binarySearchFloor(this.timestamps, j3, true); binarySearchFloor < arrayList.size(); binarySearchFloor++) {
                    writeToOutput((Sample) arrayList.get(binarySearchFloor));
                }
                this.state = 4;
            }
        }
        return this.state == 4 ? -1 : 0;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void release() {
        if (this.state == 5) {
            return;
        }
        this.subtitleParser.reset();
        this.state = 5;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void seek(long j, long j2) {
        int i = this.state;
        Log.checkState((i == 0 || i == 5) ? false : true);
        this.seekTimeUs = j2;
        if (this.state == 2) {
            this.state = 1;
        }
        if (this.state == 4) {
            this.state = 3;
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean sniff(ExtractorInput extractorInput) {
        return true;
    }

    public final void writeToOutput(Sample sample) {
        Log.checkStateNotNull(this.trackOutput);
        byte[] bArr = sample.data;
        int length = bArr.length;
        ParsableByteArray parsableByteArray = this.scratchSampleArray;
        parsableByteArray.getClass();
        parsableByteArray.reset(bArr.length, bArr);
        this.trackOutput.sampleData(parsableByteArray, length, 0);
        this.trackOutput.sampleMetadata(sample.timeUs, 1, length, 0, null);
    }
}
