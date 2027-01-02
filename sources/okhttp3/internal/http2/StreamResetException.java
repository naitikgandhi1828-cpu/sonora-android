package okhttp3.internal.http2;

import androidx.compose.foundation.layout.OffsetKt;
import java.io.IOException;

/* loaded from: classes.dex */
public final class StreamResetException extends IOException {
    public final int errorCode;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public StreamResetException(int i) {
        super("stream was reset: ".concat(r0));
        String str;
        ErrorCode$EnumUnboxingLocalUtility.m756m("errorCode", i);
        switch (i) {
            case 1:
                str = "NO_ERROR";
                break;
            case 2:
                str = "PROTOCOL_ERROR";
                break;
            case 3:
                str = "INTERNAL_ERROR";
                break;
            case 4:
                str = "FLOW_CONTROL_ERROR";
                break;
            case OffsetKt.Right /* 5 */:
                str = "SETTINGS_TIMEOUT";
                break;
            case OffsetKt.End /* 6 */:
                str = "STREAM_CLOSED";
                break;
            case 7:
                str = "FRAME_SIZE_ERROR";
                break;
            case 8:
                str = "REFUSED_STREAM";
                break;
            case OffsetKt.Start /* 9 */:
                str = "CANCEL";
                break;
            case OffsetKt.Left /* 10 */:
                str = "COMPRESSION_ERROR";
                break;
            case 11:
                str = "CONNECT_ERROR";
                break;
            case 12:
                str = "ENHANCE_YOUR_CALM";
                break;
            case 13:
                str = "INADEQUATE_SECURITY";
                break;
            case 14:
                str = "HTTP_1_1_REQUIRED";
                break;
            default:
                str = "null";
                break;
        }
        this.errorCode = i;
    }
}
