package androidx.media3.common;

import android.media.AudioAttributes;
import android.os.Bundle;
import androidx.media3.common.Player;
import androidx.media3.common.util.Util;

/* loaded from: classes.dex */
public final class AudioAttributes {
    public static final AudioAttributes DEFAULT = new AudioAttributes(0, 0, 1, 1, 0);
    public static final String FIELD_ALLOWED_CAPTURE_POLICY;
    public static final String FIELD_CONTENT_TYPE;
    public static final String FIELD_FLAGS;
    public static final String FIELD_SPATIALIZATION_BEHAVIOR;
    public static final String FIELD_USAGE;
    public final int allowedCapturePolicy;
    public Player.Commands.Builder audioAttributesV21;
    public final int contentType;
    public final int flags;
    public final int spatializationBehavior;
    public final int usage;

    static {
        int i = Util.SDK_INT;
        FIELD_CONTENT_TYPE = Integer.toString(0, 36);
        FIELD_FLAGS = Integer.toString(1, 36);
        FIELD_USAGE = Integer.toString(2, 36);
        FIELD_ALLOWED_CAPTURE_POLICY = Integer.toString(3, 36);
        FIELD_SPATIALIZATION_BEHAVIOR = Integer.toString(4, 36);
    }

    public AudioAttributes(int i, int i2, int i3, int i4, int i5) {
        this.contentType = i;
        this.flags = i2;
        this.usage = i3;
        this.allowedCapturePolicy = i4;
        this.spatializationBehavior = i5;
    }

    public static AudioAttributes fromBundle(Bundle bundle) {
        String str = FIELD_CONTENT_TYPE;
        int i = bundle.containsKey(str) ? bundle.getInt(str) : 0;
        String str2 = FIELD_FLAGS;
        int i2 = bundle.containsKey(str2) ? bundle.getInt(str2) : 0;
        String str3 = FIELD_USAGE;
        int i3 = bundle.containsKey(str3) ? bundle.getInt(str3) : 1;
        String str4 = FIELD_ALLOWED_CAPTURE_POLICY;
        int i4 = bundle.containsKey(str4) ? bundle.getInt(str4) : 1;
        String str5 = FIELD_SPATIALIZATION_BEHAVIOR;
        return new AudioAttributes(i, i2, i3, i4, bundle.containsKey(str5) ? bundle.getInt(str5) : 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AudioAttributes.class != obj.getClass()) {
            return false;
        }
        AudioAttributes audioAttributes = (AudioAttributes) obj;
        return this.contentType == audioAttributes.contentType && this.flags == audioAttributes.flags && this.usage == audioAttributes.usage && this.allowedCapturePolicy == audioAttributes.allowedCapturePolicy && this.spatializationBehavior == audioAttributes.spatializationBehavior;
    }

    public final Player.Commands.Builder getAudioAttributesV21() {
        if (this.audioAttributesV21 == null) {
            Player.Commands.Builder builder = new Player.Commands.Builder();
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.contentType).setFlags(this.flags).setUsage(this.usage);
            int i = Util.SDK_INT;
            if (i >= 29) {
                usage.setAllowedCapturePolicy(this.allowedCapturePolicy);
            }
            if (i >= 32) {
                usage.setSpatializationBehavior(this.spatializationBehavior);
            }
            builder.flagsBuilder = usage.build();
            this.audioAttributesV21 = builder;
        }
        return this.audioAttributesV21;
    }

    public final int hashCode() {
        return ((((((((527 + this.contentType) * 31) + this.flags) * 31) + this.usage) * 31) + this.allowedCapturePolicy) * 31) + this.spatializationBehavior;
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(FIELD_CONTENT_TYPE, this.contentType);
        bundle.putInt(FIELD_FLAGS, this.flags);
        bundle.putInt(FIELD_USAGE, this.usage);
        bundle.putInt(FIELD_ALLOWED_CAPTURE_POLICY, this.allowedCapturePolicy);
        bundle.putInt(FIELD_SPATIALIZATION_BEHAVIOR, this.spatializationBehavior);
        return bundle;
    }
}
