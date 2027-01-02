package androidx.media3.common;

import androidx.collection.CircularIntArray;
import androidx.media3.common.util.Util;
import java.util.Objects;

/* loaded from: classes.dex */
public final class DeviceInfo {
    public static final String FIELD_MAX_VOLUME;
    public static final String FIELD_MIN_VOLUME;
    public static final String FIELD_PLAYBACK_TYPE;
    public static final String FIELD_ROUTING_CONTROLLER_ID;
    public static final DeviceInfo UNKNOWN = new CircularIntArray(0).build();
    public final int maxVolume;
    public final int minVolume;
    public final int playbackType;
    public final String routingControllerId;

    static {
        int i = Util.SDK_INT;
        FIELD_PLAYBACK_TYPE = Integer.toString(0, 36);
        FIELD_MIN_VOLUME = Integer.toString(1, 36);
        FIELD_MAX_VOLUME = Integer.toString(2, 36);
        FIELD_ROUTING_CONTROLLER_ID = Integer.toString(3, 36);
    }

    public DeviceInfo(CircularIntArray circularIntArray) {
        this.playbackType = circularIntArray.head;
        this.minVolume = circularIntArray.tail;
        this.maxVolume = circularIntArray.capacityBitmask;
        this.routingControllerId = (String) circularIntArray.elements;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceInfo)) {
            return false;
        }
        DeviceInfo deviceInfo = (DeviceInfo) obj;
        if (this.playbackType == deviceInfo.playbackType && this.minVolume == deviceInfo.minVolume && this.maxVolume == deviceInfo.maxVolume) {
            int i = Util.SDK_INT;
            if (Objects.equals(this.routingControllerId, deviceInfo.routingControllerId)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = (((((527 + this.playbackType) * 31) + this.minVolume) * 31) + this.maxVolume) * 31;
        String str = this.routingControllerId;
        return i + (str == null ? 0 : str.hashCode());
    }
}
