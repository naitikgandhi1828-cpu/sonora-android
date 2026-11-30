package okhttp3.internal.http1;

import androidx.compose.foundation.gestures.Orientation;
import androidx.media3.common.util.Log;
import androidx.media3.exoplayer.source.ProgressiveMediaPeriod;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ForwardingSeekMap;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;
import androidx.media3.extractor.TrackOutput;
import com.sonora.player.tags.MP4TagWriter$Pieces$Piece;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Headers;
import okhttp3.internal.http1.HeadersReader;
import okio.RealBufferedSource;

/* loaded from: classes.dex */
public final class HeadersReader implements ExtractorInput, ExtractorOutput {
    public long headerLimit;
    public final Object source;

    public /* synthetic */ HeadersReader(long j, Object obj) {
        this.headerLimit = j;
        this.source = obj;
    }

    public void add(byte[] bArr, int i, int i2) {
        if (i2 <= i) {
            return;
        }
        ((ArrayList) this.source).add(new MP4TagWriter$Pieces$Piece(bArr, i, i2));
        this.headerLimit += i2 - i;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public void advancePeekPosition(int i) {
        ((DefaultExtractorInput) this.source).advancePeekPosition(i, false);
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public void endTracks() {
        ((ProgressiveMediaPeriod) this.source).endTracks();
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public long getLength() {
        return ((DefaultExtractorInput) this.source).streamLength - this.headerLimit;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public long getPeekPosition() {
        return ((DefaultExtractorInput) this.source).getPeekPosition() - this.headerLimit;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public long getPosition() {
        return ((DefaultExtractorInput) this.source).position - this.headerLimit;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public boolean peekFully(byte[] bArr, int i, int i2, boolean z) {
        return ((DefaultExtractorInput) this.source).peekFully(bArr, 0, i2, z);
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] bArr, int i, int i2) {
        return ((DefaultExtractorInput) this.source).read(bArr, i, i2);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public boolean readFully(byte[] bArr, int i, int i2, boolean z) {
        return ((DefaultExtractorInput) this.source).readFully(bArr, 0, i2, z);
    }

    public Headers readHeaders() {
        Headers.Builder builder = new Headers.Builder(0);
        while (true) {
            String readUtf8LineStrict = ((RealBufferedSource) this.source).readUtf8LineStrict(this.headerLimit);
            this.headerLimit -= readUtf8LineStrict.length();
            if (readUtf8LineStrict.length() == 0) {
                return builder.build();
            }
            int indexOf$default = StringsKt.indexOf$default((CharSequence) readUtf8LineStrict, ':', 1, false, 4);
            if (indexOf$default != -1) {
                String substring = readUtf8LineStrict.substring(0, indexOf$default);
                Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                String substring2 = readUtf8LineStrict.substring(indexOf$default + 1);
                Intrinsics.checkNotNullExpressionValue(substring2, "this as java.lang.String).substring(startIndex)");
                builder.addLenient$okhttp(substring, substring2);
            } else if (readUtf8LineStrict.charAt(0) == ':') {
                String substring3 = readUtf8LineStrict.substring(1);
                Intrinsics.checkNotNullExpressionValue(substring3, "this as java.lang.String).substring(startIndex)");
                builder.addLenient$okhttp("", substring3);
            } else {
                builder.addLenient$okhttp("", readUtf8LineStrict);
            }
        }
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public void resetPeekPosition() {
        ((DefaultExtractorInput) this.source).peekBufferPosition = 0;
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public void seekMap(final SeekMap seekMap) {
        ((ProgressiveMediaPeriod) this.source).seekMap(new ForwardingSeekMap(seekMap) { // from class: androidx.media3.extractor.jpeg.StartOffsetExtractorOutput$1
            @Override // androidx.media3.extractor.ForwardingSeekMap, androidx.media3.extractor.SeekMap
            public final SeekMap.SeekPoints getSeekPoints(long j) {
                SeekMap.SeekPoints seekPoints = seekMap.getSeekPoints(j);
                SeekPoint seekPoint = seekPoints.first;
                long j2 = seekPoint.timeUs;
                long j3 = HeadersReader.this.headerLimit;
                SeekPoint seekPoint2 = new SeekPoint(j2, seekPoint.position + j3);
                SeekPoint seekPoint3 = seekPoints.second;
                return new SeekMap.SeekPoints(seekPoint2, new SeekPoint(seekPoint3.timeUs, seekPoint3.position + j3));
            }
        });
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public void skipFully(int i) {
        ((DefaultExtractorInput) this.source).skipFully(i);
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public TrackOutput track(int i, int i2) {
        return ((ProgressiveMediaPeriod) this.source).track(i, i2);
    }

    public HeadersReader(RealBufferedSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.source = source;
        this.headerLimit = 262144L;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public void peekFully(byte[] bArr, int i, int i2) {
        ((DefaultExtractorInput) this.source).peekFully(bArr, i, i2, false);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public void readFully(byte[] bArr, int i, int i2) {
        ((DefaultExtractorInput) this.source).readFully(bArr, i, i2, false);
    }

    public void add(HeadersReader headersReader) {
        ((ArrayList) this.source).addAll((ArrayList) headersReader.source);
        this.headerLimit += headersReader.headerLimit;
    }

    public HeadersReader(DefaultExtractorInput defaultExtractorInput, long j) {
        this.source = defaultExtractorInput;
        Log.checkArgument(defaultExtractorInput.position >= j);
        this.headerLimit = j;
    }

    public HeadersReader() {
        this.source = new ArrayList();
    }

    public HeadersReader(Orientation orientation) {
        this.source = orientation;
        this.headerLimit = 0L;
    }
}
