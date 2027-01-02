package com.sonora.player.audio;

import androidx.media3.common.PlaybackParameters;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.dsp.DspParams;
import com.sonora.player.audio.dsp.EqResponse;
import com.sonora.player.settings.AppSettings;
import kotlin.SynchronizedLazyImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class PlaybackEngine$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ PlaybackEngine f$0;

    public /* synthetic */ PlaybackEngine$$ExternalSyntheticLambda0(PlaybackEngine playbackEngine, int i) {
        this.$r8$classId = i;
        this.f$0 = playbackEngine;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008e  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke() {
        double pow;
        float f;
        double d = 0.0d;
        PlaybackEngine playbackEngine = this.f$0;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                playbackEngine.pausePending = false;
                playbackEngine.player.pause();
                playbackEngine.publishPlayState();
                return Unit.INSTANCE;
            case 1:
                SynchronizedLazyImpl synchronizedLazyImpl = DspParams.flatBands$delegate;
                return EqResponse.from(playbackEngine.settings, 0.0d);
            default:
                AppSettings settings = playbackEngine.settings;
                Intrinsics.checkNotNullParameter(settings, "settings");
                double playbackRate = settings.getPlaybackRate();
                double pitchCents = settings.getPitchCents();
                boolean tempoPitchLinked = settings.getTempoPitchLinked();
                float coerceIn = (Double.isInfinite(playbackRate) || Double.isNaN(playbackRate)) ? 1.0f : (float) Collections.coerceIn(playbackRate, 0.25d, 4.0d);
                if (!tempoPitchLinked) {
                    if (!Double.isInfinite(pitchCents) && !Double.isNaN(pitchCents)) {
                        d = Collections.coerceIn(pitchCents, -2400.0d, 2400.0d);
                    }
                    pow = Math.pow(2.0d, d / 1200.0d);
                } else {
                    if (Double.isInfinite(playbackRate) || Double.isNaN(playbackRate)) {
                        f = 1.0f;
                        return new PlaybackParameters(!((Math.abs(coerceIn - 1.0f) > 0.001f ? 1 : (Math.abs(coerceIn - 1.0f) == 0.001f ? 0 : -1)) >= 0) ? 1.0f : coerceIn, Math.abs(f - 1.0f) < 3.0E-4f ? 1.0f : f);
                    }
                    pow = Collections.coerceIn(playbackRate, 0.25d, 4.0d);
                }
                f = (float) pow;
                if ((Math.abs(coerceIn - 1.0f) > 0.001f ? 1 : (Math.abs(coerceIn - 1.0f) == 0.001f ? 0 : -1)) >= 0) {
                }
                if (Math.abs(f - 1.0f) < 3.0E-4f) {
                }
                return new PlaybackParameters(!((Math.abs(coerceIn - 1.0f) > 0.001f ? 1 : (Math.abs(coerceIn - 1.0f) == 0.001f ? 0 : -1)) >= 0) ? 1.0f : coerceIn, Math.abs(f - 1.0f) < 3.0E-4f ? 1.0f : f);
        }
    }
}
