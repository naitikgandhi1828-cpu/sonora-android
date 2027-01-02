package androidx.media3.exoplayer;

import androidx.media3.common.AudioAttributes;
import androidx.media3.exoplayer.AudioFocusManager;
import androidx.media3.exoplayer.ExoPlayerImpl;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda1;
import androidx.media3.session.MediaControllerImplBase;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.function.IntConsumer;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final /* synthetic */ class ExoPlayerImplInternal$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ int f$1;

    public /* synthetic */ ExoPlayerImplInternal$$ExternalSyntheticLambda1(int i, int i2, Object obj) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ExoPlayerImplInternal exoPlayerImplInternal = (ExoPlayerImplInternal) this.f$0;
                int i = exoPlayerImplInternal.renderers[this.f$1].trackType;
                DefaultAnalyticsCollector defaultAnalyticsCollector = exoPlayerImplInternal.analyticsCollector;
                defaultAnalyticsCollector.sendEvent(defaultAnalyticsCollector.generateReadingMediaPeriodEventTime(), 1033, new DefaultAnalyticsCollector$$ExternalSyntheticLambda1(13));
                break;
            case 1:
                ((IntConsumer) this.f$0).accept(this.f$1);
                break;
            case 2:
                AudioFocusManager audioFocusManager = ((AudioFocusManager.AudioFocusListener) this.f$0).this$0;
                audioFocusManager.getClass();
                int i2 = this.f$1;
                if (i2 != -3 && i2 != -2) {
                    if (i2 == -1) {
                        ExoPlayerImpl.ComponentListener componentListener = audioFocusManager.playerControl;
                        if (componentListener != null) {
                            ExoPlayerImpl exoPlayerImpl = ExoPlayerImpl.this;
                            exoPlayerImpl.updatePlayWhenReady(-1, 2, exoPlayerImpl.getPlayWhenReady());
                        }
                        audioFocusManager.abandonAudioFocusIfHeld();
                        audioFocusManager.setAudioFocusState(1);
                        break;
                    } else if (i2 == 1) {
                        audioFocusManager.setAudioFocusState(2);
                        ExoPlayerImpl.ComponentListener componentListener2 = audioFocusManager.playerControl;
                        if (componentListener2 != null) {
                            ExoPlayerImpl exoPlayerImpl2 = ExoPlayerImpl.this;
                            exoPlayerImpl2.updatePlayWhenReady(1, 1, exoPlayerImpl2.getPlayWhenReady());
                            break;
                        }
                    } else {
                        ErrorCode$EnumUnboxingLocalUtility.m(i2, "Unknown focus change type: ", "AudioFocusManager");
                        break;
                    }
                } else {
                    if (i2 != -2) {
                        AudioAttributes audioAttributes = audioFocusManager.audioAttributes;
                        if (!(audioAttributes != null && audioAttributes.contentType == 1)) {
                            audioFocusManager.setAudioFocusState(4);
                            break;
                        }
                    }
                    ExoPlayerImpl.ComponentListener componentListener3 = audioFocusManager.playerControl;
                    if (componentListener3 != null) {
                        ExoPlayerImpl exoPlayerImpl3 = ExoPlayerImpl.this;
                        exoPlayerImpl3.updatePlayWhenReady(0, 1, exoPlayerImpl3.getPlayWhenReady());
                    }
                    audioFocusManager.setAudioFocusState(3);
                    break;
                }
                break;
            default:
                ((MediaControllerImplBase) this.f$0).pendingMaskingSequencedFutureNumbers.remove(Integer.valueOf(this.f$1));
                break;
        }
    }

    public /* synthetic */ ExoPlayerImplInternal$$ExternalSyntheticLambda1(ExoPlayerImplInternal exoPlayerImplInternal, int i, boolean z) {
        this.$r8$classId = 0;
        this.f$0 = exoPlayerImplInternal;
        this.f$1 = i;
    }
}
