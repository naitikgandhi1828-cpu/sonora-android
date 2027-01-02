package okhttp3.internal.http;

import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.regex.Pattern;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.Okio;
import okio.RealBufferedSource;

/* loaded from: classes.dex */
public final class RealResponseBody extends ResponseBody {
    public final /* synthetic */ int $r8$classId;
    public final long contentLength;
    public final Object contentTypeString;
    public final BufferedSource source;

    public /* synthetic */ RealResponseBody(Object obj, long j, BufferedSource bufferedSource, int i) {
        this.$r8$classId = i;
        this.contentTypeString = obj;
        this.contentLength = j;
        this.source = bufferedSource;
    }

    @Override // okhttp3.ResponseBody
    public final long contentLength() {
        switch (this.$r8$classId) {
        }
        return this.contentLength;
    }

    @Override // okhttp3.ResponseBody
    public final MediaType contentType() {
        Object obj = this.contentTypeString;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                String str = (String) obj;
                if (str == null) {
                    return null;
                }
                Pattern pattern = MediaType.TYPE_SUBTYPE;
                try {
                    return Okio.get(str);
                } catch (IllegalArgumentException unused) {
                    return null;
                }
            default:
                return (MediaType) obj;
        }
    }

    @Override // okhttp3.ResponseBody
    public final BufferedSource source() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return (RealBufferedSource) this.source;
            default:
                return (Buffer) this.source;
        }
    }
}
