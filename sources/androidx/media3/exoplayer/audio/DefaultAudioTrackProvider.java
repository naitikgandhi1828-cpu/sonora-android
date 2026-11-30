package androidx.media3.exoplayer.audio;

import android.media.AudioAttributes;
import android.media.AudioTrack;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.Ac4Util$Ac4Presentation;

/* loaded from: classes.dex */
public final class DefaultAudioTrackProvider {
    public static final DefaultAudioTrackProvider DEFAULT$1 = new DefaultAudioTrackProvider();
    public static final DefaultAudioTrackProvider DEFAULT = new DefaultAudioTrackProvider();

    public static AudioAttributes getAudioTrackAttributesV21(androidx.media3.common.AudioAttributes audioAttributes, boolean z) {
        return z ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : (AudioAttributes) audioAttributes.getAudioAttributesV21().flagsBuilder;
    }

    public static int getMaximumEncodedRateBytesPerSecond(int i) {
        if (i == 20) {
            return 63750;
        }
        if (i == 30) {
            return 2250000;
        }
        switch (i) {
            case OffsetKt.Right /* 5 */:
                return 80000;
            case OffsetKt.End /* 6 */:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case OffsetKt.Start /* 9 */:
                return 40000;
            case OffsetKt.Left /* 10 */:
                return 100000;
            case 11:
                return 16000;
            case 12:
                return 7000;
            default:
                switch (i) {
                    case 14:
                        return 3062500;
                    case OffsetKt.Horizontal /* 15 */:
                        return 8000;
                    case 16:
                        return 256000;
                    case 17:
                        return 336000;
                    case 18:
                        return 768000;
                    default:
                        throw new IllegalArgumentException();
                }
        }
    }

    public AudioTrack getAudioTrack(Ac4Util$Ac4Presentation ac4Util$Ac4Presentation, androidx.media3.common.AudioAttributes audioAttributes, int i) {
        int i2 = Util.SDK_INT;
        boolean z = ac4Util$Ac4Presentation.isChannelCoded;
        int i3 = ac4Util$Ac4Presentation.channelMode;
        int i4 = ac4Util$Ac4Presentation.topChannelPairs;
        int i5 = ac4Util$Ac4Presentation.numOfUmxObjects;
        if (i2 < 23) {
            return new AudioTrack(getAudioTrackAttributesV21(audioAttributes, z), Util.getAudioFormat(i5, i4, i3), ac4Util$Ac4Presentation.level, 1, i);
        }
        AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(getAudioTrackAttributesV21(audioAttributes, z)).setAudioFormat(Util.getAudioFormat(i5, i4, i3)).setTransferMode(1).setBufferSizeInBytes(ac4Util$Ac4Presentation.level).setSessionId(i);
        if (i2 >= 29) {
            sessionId.setOffloadedPlayback(ac4Util$Ac4Presentation.hasBackChannels);
        }
        return sessionId.build();
    }
}
