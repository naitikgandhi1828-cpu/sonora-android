package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.common.DataReader;
import androidx.media3.common.Format;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.ProgressiveMediaPeriod;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.wav.WavExtractor;
import androidx.media3.extractor.wav.WavFormat;
import androidx.media3.extractor.wav.WavSeekMap;
import java.math.RoundingMode;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class DataSpec {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final int flags;
    public final byte[] httpBody;
    public final int httpMethod;
    public final Map httpRequestHeaders;
    public final String key;
    public final long length;
    public final long position;
    public final Uri uri;

    public final class Builder implements WavExtractor.OutputWriter {
        public int flags;
        public Object httpBody;
        public int httpMethod;
        public Object httpRequestHeaders;
        public Object key;
        public long length;
        public long position;
        public Object uri;

        public Builder(ProgressiveMediaPeriod progressiveMediaPeriod, TrackOutput trackOutput, WavFormat wavFormat, String str, int i) {
            this.uri = progressiveMediaPeriod;
            this.httpBody = trackOutput;
            this.httpRequestHeaders = wavFormat;
            int i2 = wavFormat.bitsPerSample;
            int i3 = wavFormat.numChannels;
            int i4 = (i2 * i3) / 8;
            int i5 = wavFormat.blockSize;
            if (i5 != i4) {
                throw ParserException.createForMalformedContainer(null, "Expected block size: " + i4 + "; got: " + i5);
            }
            int i6 = wavFormat.frameRateHz;
            int i7 = i6 * i4;
            int i8 = i7 * 8;
            int max = Math.max(i4, i7 / 10);
            this.httpMethod = max;
            Format.Builder builder = new Format.Builder();
            builder.sampleMimeType = MimeTypes.normalizeMimeType(str);
            builder.averageBitrate = i8;
            builder.peakBitrate = i8;
            builder.maxInputSize = max;
            builder.channelCount = i3;
            builder.sampleRate = i6;
            builder.pcmEncoding = i;
            this.key = new Format(builder);
        }

        public DataSpec build() {
            Log.checkStateNotNull((Uri) this.uri, "The uri must be set.");
            return new DataSpec((Uri) this.uri, this.httpMethod, (byte[]) this.httpBody, (Map) this.httpRequestHeaders, this.position, this.length, (String) this.key, this.flags);
        }

        @Override // androidx.media3.extractor.wav.WavExtractor.OutputWriter
        public void init(long j, int i) {
            ((ProgressiveMediaPeriod) this.uri).seekMap(new WavSeekMap((WavFormat) this.httpRequestHeaders, 1, i, j));
            ((TrackOutput) this.httpBody).format((Format) this.key);
        }

        @Override // androidx.media3.extractor.wav.WavExtractor.OutputWriter
        public void reset(long j) {
            this.position = j;
            this.flags = 0;
            this.length = 0L;
        }

        @Override // androidx.media3.extractor.wav.WavExtractor.OutputWriter
        public boolean sampleData(DefaultExtractorInput defaultExtractorInput, long j) {
            int i;
            int i2;
            long j2 = j;
            while (j2 > 0 && (i = this.flags) < (i2 = this.httpMethod)) {
                int sampleData = ((TrackOutput) this.httpBody).sampleData((DataReader) defaultExtractorInput, (int) Math.min(i2 - i, j2), true);
                if (sampleData == -1) {
                    j2 = 0;
                } else {
                    this.flags += sampleData;
                    j2 -= sampleData;
                }
            }
            WavFormat wavFormat = (WavFormat) this.httpRequestHeaders;
            int i3 = this.flags;
            int i4 = wavFormat.blockSize;
            int i5 = i3 / i4;
            if (i5 > 0) {
                long j3 = this.position;
                long j4 = this.length;
                long j5 = wavFormat.frameRateHz;
                int i6 = Util.SDK_INT;
                long scaleLargeValue = j3 + Util.scaleLargeValue(j4, 1000000L, j5, RoundingMode.DOWN);
                int i7 = i5 * i4;
                int i8 = this.flags - i7;
                ((TrackOutput) this.httpBody).sampleMetadata(scaleLargeValue, 1, i7, i8, null);
                this.length += i5;
                this.flags = i8;
            }
            return j2 <= 0;
        }
    }

    static {
        MediaLibraryInfo.registerModule("media3.datasource");
    }

    public DataSpec(Uri uri, int i, byte[] bArr, Map map, long j, long j2, String str, int i2) {
        Log.checkArgument(j >= 0);
        Log.checkArgument(j >= 0);
        Log.checkArgument(j2 > 0 || j2 == -1);
        uri.getClass();
        this.uri = uri;
        this.httpMethod = i;
        this.httpBody = (bArr == null || bArr.length == 0) ? null : bArr;
        this.httpRequestHeaders = Collections.unmodifiableMap(new HashMap(map));
        this.position = j;
        this.length = j2;
        this.key = str;
        this.flags = i2;
    }

    public final Builder buildUpon() {
        Builder builder = new Builder();
        builder.uri = this.uri;
        builder.httpMethod = this.httpMethod;
        builder.httpBody = this.httpBody;
        builder.httpRequestHeaders = this.httpRequestHeaders;
        builder.position = this.position;
        builder.length = this.length;
        builder.key = this.key;
        builder.flags = this.flags;
        return builder;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("DataSpec[");
        int i = this.httpMethod;
        if (i == 1) {
            str = "GET";
        } else if (i == 2) {
            str = "POST";
        } else {
            if (i != 3) {
                throw new IllegalStateException();
            }
            str = "HEAD";
        }
        sb.append(str);
        sb.append(" ");
        sb.append(this.uri);
        sb.append(", ");
        sb.append(this.position);
        sb.append(", ");
        sb.append(this.length);
        sb.append(", ");
        sb.append(this.key);
        sb.append(", ");
        sb.append(this.flags);
        sb.append("]");
        return sb.toString();
    }
}
