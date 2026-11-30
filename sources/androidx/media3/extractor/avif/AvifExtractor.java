package androidx.media3.extractor.avif;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SingleSampleExtractor;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public final class AvifExtractor implements Extractor {
    public final /* synthetic */ int $r8$classId;
    public final SingleSampleExtractor imageExtractor;
    public final ParsableByteArray scratch;

    public AvifExtractor(int i) {
        this.$r8$classId = i;
        switch (i) {
            case 1:
                this.scratch = new ParsableByteArray(4);
                this.imageExtractor = new SingleSampleExtractor(-1, -1, "image/heif");
                break;
            case 2:
                this.scratch = new ParsableByteArray(4);
                this.imageExtractor = new SingleSampleExtractor(-1, -1, "image/webp");
                break;
            default:
                this.scratch = new ParsableByteArray(4);
                this.imageExtractor = new SingleSampleExtractor(-1, -1, "image/avif");
                break;
        }
    }

    private final void release$androidx$media3$extractor$avif$AvifExtractor() {
    }

    private final void release$androidx$media3$extractor$heif$HeifExtractor() {
    }

    private final void release$androidx$media3$extractor$webp$WebpExtractor() {
    }

    @Override // androidx.media3.extractor.Extractor
    public final void init(ExtractorOutput extractorOutput) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.imageExtractor.init(extractorOutput);
                break;
            case 1:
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
            case 1:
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
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                DefaultExtractorInput defaultExtractorInput = (DefaultExtractorInput) extractorInput;
                defaultExtractorInput.advancePeekPosition(4, false);
                ParsableByteArray parsableByteArray = this.scratch;
                parsableByteArray.reset(4);
                defaultExtractorInput.peekFully(parsableByteArray.data, 0, 4, false);
                if (parsableByteArray.readUnsignedInt() == 1718909296) {
                    parsableByteArray.reset(4);
                    defaultExtractorInput.peekFully(parsableByteArray.data, 0, 4, false);
                    if (parsableByteArray.readUnsignedInt() == 1635150182) {
                    }
                }
                break;
            case 1:
                DefaultExtractorInput defaultExtractorInput2 = (DefaultExtractorInput) extractorInput;
                defaultExtractorInput2.advancePeekPosition(4, false);
                ParsableByteArray parsableByteArray2 = this.scratch;
                parsableByteArray2.reset(4);
                defaultExtractorInput2.peekFully(parsableByteArray2.data, 0, 4, false);
                if (parsableByteArray2.readUnsignedInt() == 1718909296) {
                    parsableByteArray2.reset(4);
                    defaultExtractorInput2.peekFully(parsableByteArray2.data, 0, 4, false);
                    if (parsableByteArray2.readUnsignedInt() == 1751476579) {
                    }
                }
                break;
            default:
                ParsableByteArray parsableByteArray3 = this.scratch;
                parsableByteArray3.reset(4);
                DefaultExtractorInput defaultExtractorInput3 = (DefaultExtractorInput) extractorInput;
                defaultExtractorInput3.peekFully(parsableByteArray3.data, 0, 4, false);
                if (parsableByteArray3.readUnsignedInt() == 1380533830) {
                    defaultExtractorInput3.advancePeekPosition(4, false);
                    parsableByteArray3.reset(4);
                    defaultExtractorInput3.peekFully(parsableByteArray3.data, 0, 4, false);
                    if (parsableByteArray3.readUnsignedInt() == 1464156752) {
                    }
                }
                break;
        }
        return false;
    }
}
