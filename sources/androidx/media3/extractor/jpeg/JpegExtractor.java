package androidx.media3.extractor.jpeg;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.source.ProgressiveMediaPeriod;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SingleSampleExtractor;
import androidx.media3.extractor.TrackOutput;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public final class JpegExtractor implements Extractor {
    public final /* synthetic */ int $r8$classId = 0;
    public final Object extractor;

    public JpegExtractor(int i) {
        if ((i & 1) != 0) {
            this.extractor = new SingleSampleExtractor(65496, 2, "image/jpeg");
        } else {
            this.extractor = new JpegMotionPhotoExtractor();
        }
    }

    private final void release$androidx$media3$exoplayer$source$DefaultMediaSourceFactory$UnknownSubtitlesExtractor() {
    }

    private final void seek$androidx$media3$exoplayer$source$DefaultMediaSourceFactory$UnknownSubtitlesExtractor(long j, long j2) {
    }

    @Override // androidx.media3.extractor.Extractor
    public final void init(ExtractorOutput extractorOutput) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Extractor) this.extractor).init(extractorOutput);
                break;
            default:
                ProgressiveMediaPeriod progressiveMediaPeriod = (ProgressiveMediaPeriod) extractorOutput;
                TrackOutput track = progressiveMediaPeriod.track(0, 3);
                progressiveMediaPeriod.seekMap(new SeekMap.Unseekable(-9223372036854775807L));
                progressiveMediaPeriod.endTracks();
                Format format = (Format) this.extractor;
                Format.Builder buildUpon = format.buildUpon();
                buildUpon.sampleMimeType = MimeTypes.normalizeMimeType("text/x-unknown");
                buildUpon.codecs = format.sampleMimeType;
                track.format(new Format(buildUpon));
                break;
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final int read(ExtractorInput extractorInput, PositionHolder positionHolder) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return ((Extractor) this.extractor).read(extractorInput, positionHolder);
            default:
                return ((DefaultExtractorInput) extractorInput).skip(Integer.MAX_VALUE) == -1 ? -1 : 0;
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final void release() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Extractor) this.extractor).release();
                break;
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final void seek(long j, long j2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Extractor) this.extractor).seek(j, j2);
                break;
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean sniff(ExtractorInput extractorInput) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return ((Extractor) this.extractor).sniff(extractorInput);
            default:
                return true;
        }
    }

    public JpegExtractor(Format format) {
        this.extractor = format;
    }
}
