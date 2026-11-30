package androidx.media3.extractor.flv;

import androidx.media3.common.BasePlayer;

/* loaded from: classes.dex */
public final class AudioTagPayloadReader extends BasePlayer {
    public static final int[] AUDIO_SAMPLING_RATE_TABLE = {5512, 11025, 22050, 44100};
    public int audioFormat;
    public boolean hasOutputFormat;
    public boolean hasParsedAudioDataHeader;
}
