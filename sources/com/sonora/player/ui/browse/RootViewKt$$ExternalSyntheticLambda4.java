package com.sonora.player.ui.browse;

import androidx.compose.foundation.layout.OffsetKt;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.PlaybackService;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.audio.QueueModel;
import com.sonora.player.library.Track;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.settings.PowerMode;
import com.sonora.player.settings.RepeatMode;
import com.sonora.player.settings.ReplayGainMode;
import com.sonora.player.settings.ShuffleMode;
import com.sonora.player.ui.common.Haptics;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class RootViewKt$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ PlayerController f$0;

    public /* synthetic */ RootViewKt$$ExternalSyntheticLambda4(PlayerController playerController, int i) {
        this.$r8$classId = i;
        this.f$0 = playerController;
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0163, code lost:
    
        if (com.sonora.player.audio.PlaybackService.isRunning != false) goto L66;
     */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                break;
            case 1:
                Track currentTrack = this.f$0.getCurrentTrack();
                if (currentTrack != null) {
                    break;
                }
                break;
            case 2:
                AppSettings appSettings = this.f$0.settings;
                appSettings.getClass();
                Boolean bool = (Boolean) appSettings.gaplessEnabled$delegate.getValue(AppSettings.$$delegatedProperties[0]);
                bool.booleanValue();
                break;
            case 3:
                PlayerController playerController = this.f$0;
                ReplayGainMode replayGainMode = playerController.settings.getReplayGainMode();
                AppSettings appSettings2 = playerController.settings;
                break;
            case 4:
                PlayerController playerController2 = this.f$0;
                Boolean valueOf = Boolean.valueOf(playerController2.settings.getKeepScreenAwake());
                AppSettings appSettings3 = playerController2.settings;
                Boolean valueOf2 = Boolean.valueOf(appSettings3.getShowVisualizer());
                PowerMode powerMode = (PowerMode) appSettings3.powerMode$delegate.getValue(AppSettings.$$delegatedProperties[100]);
                Boolean bool2 = (Boolean) appSettings3.systemLowPowerMode$delegate.getValue();
                bool2.booleanValue();
                break;
            case OffsetKt.Right /* 5 */:
                PlayerController playerController3 = this.f$0;
                if (((Boolean) playerController3.sleepTimer.finishTrackFirst$delegate.getValue()).booleanValue() && playerController3.getPlayingState()) {
                    playerController3.model.stopAfterCurrent = true;
                    playerController3.applyModes();
                    playerController3.pushGains();
                } else {
                    playerController3.pause();
                    playerController3.restorePreampAfterSleep();
                }
                break;
            case OffsetKt.End /* 6 */:
                this.f$0.handlePlaybackFinished();
                break;
            case 7:
                PlayerController playerController4 = this.f$0;
                QueueModel queueModel = playerController4.model;
                break;
            case 8:
                PlayerController playerController5 = this.f$0;
                if (!playerController5.isForeground) {
                    boolean z = PlaybackService.isRunning;
                    break;
                }
                r2 = true;
                AppSettings appSettings4 = playerController5.settings;
                appSettings4.getClass();
                if (((Boolean) appSettings4.resumeOnHeadphones$delegate.getValue(AppSettings.$$delegatedProperties[6])).booleanValue() && !playerController5.getPlayingState() && playerController5.getCurrentTrack() != null && r2) {
                    playerController5.play();
                }
                break;
            case OffsetKt.Start /* 9 */:
                break;
            case OffsetKt.Left /* 10 */:
                PlayerController playerController6 = this.f$0;
                break;
            case 11:
                break;
            case 12:
                break;
            case 13:
                break;
            case 14:
                break;
            case OffsetKt.Horizontal /* 15 */:
                this.f$0.pruneQueue();
                break;
            case 16:
                break;
            case 17:
                this.f$0.setErrorMessage(null);
                break;
            case 18:
                PlayerController playerController7 = this.f$0;
                if (playerController7.getPlayingState()) {
                    playerController7.pause();
                } else {
                    playerController7.play();
                }
                Haptics.perform(1);
                break;
            case 19:
                this.f$0.next();
                Haptics.perform(1);
                break;
            case 20:
                this.f$0.setErrorMessage(null);
                break;
            case 21:
                AppSettings appSettings5 = this.f$0.settings;
                appSettings5.setShuffleMode((ShuffleMode) ShuffleMode.$ENTRIES.get((appSettings5.getShuffleMode().rawValue + 1) % 3));
                Haptics.perform(4);
                break;
            case 22:
                this.f$0.previous(true);
                Haptics.perform(1);
                break;
            case 23:
                PlayerController playerController8 = this.f$0;
                if (playerController8.getPlayingState()) {
                    playerController8.pause();
                } else {
                    playerController8.play();
                }
                Haptics.perform(1);
                break;
            case 24:
                this.f$0.next();
                Haptics.perform(1);
                break;
            case 25:
                AppSettings appSettings6 = this.f$0.settings;
                appSettings6.setRepeatMode((RepeatMode) RepeatMode.$ENTRIES.get((appSettings6.getRepeatMode().rawValue + 1) % 4));
                Haptics.perform(4);
                break;
            case 26:
                PlayerController playerController9 = this.f$0;
                double d = -playerController9.settings.getSeekStepSeconds();
                if (playerController9.getCurrentTrack() != null) {
                    playerController9.seek(playerController9.filePosition() + d);
                }
                Haptics.perform(1);
                break;
            case 27:
                PlayerController playerController10 = this.f$0;
                double seekStepSeconds = playerController10.settings.getSeekStepSeconds();
                if (playerController10.getCurrentTrack() != null) {
                    playerController10.seek(playerController10.filePosition() + seekStepSeconds);
                }
                Haptics.perform(1);
                break;
            case 28:
                this.f$0.previous(false);
                break;
            default:
                this.f$0.next();
                break;
        }
        return Unit.INSTANCE;
    }
}
