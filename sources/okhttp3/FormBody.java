package okhttp3;

import coil.ImageLoaders;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.Okio;
import okio.RealBufferedSink;

/* loaded from: classes.dex */
public final class FormBody extends ImageLoaders {
    public static final MediaType CONTENT_TYPE;
    public final List encodedNames;
    public final List encodedValues;

    static {
        Pattern pattern = MediaType.TYPE_SUBTYPE;
        CONTENT_TYPE = Okio.get("application/x-www-form-urlencoded");
    }

    public FormBody(ArrayList arrayList, ArrayList arrayList2) {
        this.encodedNames = Util.toImmutableList(arrayList);
        this.encodedValues = Util.toImmutableList(arrayList2);
    }

    @Override // coil.ImageLoaders
    public final long contentLength() {
        return writeOrCountBytes(null, true);
    }

    @Override // coil.ImageLoaders
    public final MediaType contentType() {
        return CONTENT_TYPE;
    }

    public final long writeOrCountBytes(RealBufferedSink realBufferedSink, boolean z) {
        Buffer buffer;
        if (z) {
            buffer = new Buffer();
        } else {
            Intrinsics.checkNotNull(realBufferedSink);
            buffer = realBufferedSink.bufferField;
        }
        List list = this.encodedNames;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                buffer.m758writeByte(38);
            }
            buffer.m759writeUtf8((String) list.get(i));
            buffer.m758writeByte(61);
            buffer.m759writeUtf8((String) this.encodedValues.get(i));
        }
        if (!z) {
            return 0L;
        }
        long j = buffer.size;
        buffer.clear();
        return j;
    }

    @Override // coil.ImageLoaders
    public final void writeTo(RealBufferedSink realBufferedSink) {
        writeOrCountBytes(realBufferedSink, false);
    }
}
