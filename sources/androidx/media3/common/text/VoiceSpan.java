package androidx.media3.common.text;

import androidx.media3.common.util.Util;

/* loaded from: classes.dex */
public final class VoiceSpan {
    public static final String FIELD_NAME;
    public final String name;

    static {
        int i = Util.SDK_INT;
        FIELD_NAME = Integer.toString(0, 36);
    }

    public VoiceSpan(String str) {
        this.name = str;
    }
}
