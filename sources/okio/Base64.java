package okio;

import okio.Path;

/* renamed from: okio.-Base64, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class Base64 {
    public static final byte[] BASE64;

    static {
        ByteString byteString = ByteString.EMPTY;
        BASE64 = Path.Companion.encodeUtf8("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/").data;
        Path.Companion.encodeUtf8("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
    }
}
