package androidx.media3.exoplayer.metadata;

import androidx.media3.common.Format;
import androidx.media3.extractor.metadata.emsg.EventMessageDecoder;
import androidx.media3.extractor.metadata.icy.IcyDecoder;
import androidx.media3.extractor.metadata.id3.Id3Decoder;
import androidx.media3.extractor.metadata.scte35.SpliceInfoDecoder;
import kotlin.math.MathKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class MetadataDecoderFactory$1 {
    public static final MetadataDecoderFactory$1 DEFAULT = new MetadataDecoderFactory$1();

    public final MathKt createDecoder(Format format) {
        String str = format.sampleMimeType;
        if (str != null) {
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new EventMessageDecoder(1);
                case "application/x-icy":
                    return new IcyDecoder();
                case "application/id3":
                    return new Id3Decoder(null);
                case "application/x-emsg":
                    return new EventMessageDecoder(0);
                case "application/x-scte35":
                    return new SpliceInfoDecoder();
            }
        }
        throw new IllegalArgumentException(ErrorCode$EnumUnboxingLocalUtility.m("Attempted to create decoder for unsupported MIME type: ", str));
    }

    public final boolean supportsFormat(Format format) {
        String str = format.sampleMimeType;
        return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }
}
