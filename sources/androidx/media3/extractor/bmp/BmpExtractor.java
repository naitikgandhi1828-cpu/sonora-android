package androidx.media3.extractor.bmp;

import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SingleSampleExtractor;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public final class BmpExtractor implements Extractor {
    public final /* synthetic */ int $r8$classId;
    public final SingleSampleExtractor imageExtractor;

    public BmpExtractor(int i) {
        this.$r8$classId = i;
        switch (i) {
            case 1:
                this.imageExtractor = new SingleSampleExtractor(35152, 2, "image/png");
                break;
            default:
                this.imageExtractor = new SingleSampleExtractor(16973, 2, "image/bmp");
                break;
        }
    }

    private final void release$androidx$media3$extractor$bmp$BmpExtractor() {
    }

    private final void release$androidx$media3$extractor$png$PngExtractor() {
    }

    @Override // androidx.media3.extractor.Extractor
    public final void init(ExtractorOutput extractorOutput) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.imageExtractor.init(extractorOutput);
                break;
            default:
                this.imageExtractor.init(extractorOutput);
                break;
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final int read(ExtractorInput extractorInput, PositionHolder positionHolder) {
        switch (this.$r8$classId) {
        }
        return this.imageExtractor.read(extractorInput, positionHolder);
    }

    @Override // androidx.media3.extractor.Extractor
    public final void release() {
        int i = this.$r8$classId;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void seek(long j, long j2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.imageExtractor.seek(j, j2);
                break;
            default:
                this.imageExtractor.seek(j, j2);
                break;
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean sniff(ExtractorInput extractorInput) {
        switch (this.$r8$classId) {
        }
        return this.imageExtractor.sniff(extractorInput);
    }
}
