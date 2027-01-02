package androidx.media3.exoplayer.mediacodec;

import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;

/* loaded from: classes.dex */
public final /* synthetic */ class LoudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0 implements MediaCodecUtil.ScoreProvider {
    public static final LoudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0 DEFAULT = new LoudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0();
    public static final LoudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0 DEFAULT$1 = new LoudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0();

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.ScoreProvider
    public int getScore(Object obj) {
        String str = ((MediaCodecInfo) obj).name;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Util.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }
}
