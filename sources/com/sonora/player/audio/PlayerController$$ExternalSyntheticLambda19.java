package com.sonora.player.audio;

import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.library.Track;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final /* synthetic */ class PlayerController$$ExternalSyntheticLambda19 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ PlayerController f$0;

    public /* synthetic */ PlayerController$$ExternalSyntheticLambda19(PlayerController playerController, int i) {
        this.$r8$classId = i;
        this.f$0 = playerController;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                double doubleValue = ((Double) obj).doubleValue();
                double doubleValue2 = ((Double) obj2).doubleValue();
                PlayerController playerController = this.f$0;
                if (!playerController.isScrubbing) {
                    playerController.setPosition(playerController.getTrackStart() + doubleValue);
                    if (playerController.unplayableStreak > 0 && playerController.position > playerController.positionAtLoad + 1) {
                        playerController.unplayableStreak = 0;
                    }
                    double trackStart = playerController.getTrackStart();
                    if (doubleValue2 <= 0.0d) {
                        Track currentTrack = playerController.getCurrentTrack();
                        doubleValue2 = currentTrack != null ? currentTrack.duration : 0.0d;
                    }
                    double d = trackStart + doubleValue2;
                    if (Math.abs(d - playerController.duration) > 0.001d) {
                        playerController.duration = d;
                        if (playerController.isForeground) {
                            playerController.clock.update(playerController.position, d);
                        }
                    }
                    playerController.saveState();
                }
                break;
            default:
                int intValue = ((Integer) obj).intValue();
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                PlayerController playerController2 = this.f$0;
                if (booleanValue) {
                    Track currentTrack2 = playerController2.getCurrentTrack();
                    String fileName = currentTrack2 != null ? PlayerController.fileName(currentTrack2) : null;
                    if (fileName == null) {
                        fileName = "A song";
                    }
                    playerController2.setErrorMessage("“" + fileName + "” has no sound that can be played, so Sonora skipped it. The file is probably damaged or incomplete.");
                }
                if (intValue < 0) {
                    playerController2.getClass();
                } else if (intValue < playerController2.getQueue().size()) {
                    QueueModel queueModel = playerController2.model;
                    queueModel.currentIndex = intValue;
                    playerController2.publishQueue();
                    String str = (String) playerController2.getQueue().get(intValue);
                    playerController2.setCurrent(str);
                    playerController2.library.markPlayed(str);
                    queueModel.noteStarted(str, playerController2.settings.getShuffleMode());
                    playerController2.positionAtLoad = playerController2.getTrackStart();
                    playerController2.setPosition(playerController2.filePosition());
                    playerController2.pushGains();
                    playerController2.refreshNowPlaying();
                    playerController2.analyzeGainIfNeeded(str);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
