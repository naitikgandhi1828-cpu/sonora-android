package androidx.media3.common;

import android.os.Bundle;
import androidx.media3.common.util.Util;
import java.util.Objects;

/* loaded from: classes.dex */
public class PlaybackException extends Exception {
    public static final String FIELD_BUNDLE_EXTRAS;
    public static final String FIELD_INT_ERROR_CODE;
    public static final String FIELD_LONG_TIMESTAMP_MS;
    public static final String FIELD_STRING_CAUSE_CLASS_NAME;
    public static final String FIELD_STRING_CAUSE_MESSAGE;
    public static final String FIELD_STRING_MESSAGE;
    public final int errorCode;
    public final Bundle extras;
    public final long timestampMs;

    static {
        int i = Util.SDK_INT;
        FIELD_INT_ERROR_CODE = Integer.toString(0, 36);
        FIELD_LONG_TIMESTAMP_MS = Integer.toString(1, 36);
        FIELD_STRING_MESSAGE = Integer.toString(2, 36);
        FIELD_STRING_CAUSE_CLASS_NAME = Integer.toString(3, 36);
        FIELD_STRING_CAUSE_MESSAGE = Integer.toString(4, 36);
        FIELD_BUNDLE_EXTRAS = Integer.toString(5, 36);
    }

    public PlaybackException(String str, Throwable th, int i, Bundle bundle, long j) {
        super(str, th);
        this.errorCode = i;
        this.extras = bundle;
        this.timestampMs = j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0040, code lost:
    
        if (r3 == null) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean errorInfoEquals(PlaybackException playbackException) {
        if (this == playbackException) {
            return true;
        }
        if (playbackException != null && getClass() == playbackException.getClass()) {
            Throwable cause = getCause();
            Throwable cause2 = playbackException.getCause();
            if (cause != null && cause2 != null) {
                String message = cause.getMessage();
                String message2 = cause2.getMessage();
                int i = Util.SDK_INT;
                if (!Objects.equals(message, message2) || !cause.getClass().equals(cause2.getClass())) {
                    return false;
                }
            } else if (cause == null) {
            }
            if (this.errorCode == playbackException.errorCode) {
                String message3 = getMessage();
                String message4 = playbackException.getMessage();
                int i2 = Util.SDK_INT;
                if (Objects.equals(message3, message4) && this.timestampMs == playbackException.timestampMs) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(FIELD_INT_ERROR_CODE, this.errorCode);
        bundle.putLong(FIELD_LONG_TIMESTAMP_MS, this.timestampMs);
        bundle.putString(FIELD_STRING_MESSAGE, getMessage());
        bundle.putBundle(FIELD_BUNDLE_EXTRAS, this.extras);
        Throwable cause = getCause();
        if (cause != null) {
            bundle.putString(FIELD_STRING_CAUSE_CLASS_NAME, cause.getClass().getName());
            bundle.putString(FIELD_STRING_CAUSE_MESSAGE, cause.getMessage());
        }
        return bundle;
    }
}
