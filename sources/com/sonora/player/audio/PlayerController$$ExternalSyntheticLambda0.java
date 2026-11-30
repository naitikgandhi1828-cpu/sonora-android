package com.sonora.player.audio;

import android.content.Context;
import android.content.Intent;
import androidx.activity.compose.BackHandlerKt$BackHandler$2$1$invoke$$inlined$onDispose$1;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.media3.common.Format;
import androidx.media3.exoplayer.ExoPlayerImpl;
import coil.network.HttpException;
import coil.size.Dimension;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.PlaybackEngine;
import com.sonora.player.library.Track;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.settings.RepeatMode;
import com.sonora.player.settings.ShuffleMode;
import com.sonora.player.ui.common.Haptics;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ConnectionPool;

/* loaded from: classes.dex */
public final /* synthetic */ class PlayerController$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ PlayerController f$0;

    public /* synthetic */ PlayerController$$ExternalSyntheticLambda0(PlayerController playerController, int i) {
        this.$r8$classId = i;
        this.f$0 = playerController;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ExoPlayerImpl exoPlayerImpl;
        List list;
        Object obj2;
        int i = 0;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                String it = (String) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                return this.f$0.library.track(it);
            case 1:
                Intrinsics.checkNotNullParameter((RepeatMode) obj, "it");
                PlayerController playerController = this.f$0;
                playerController.applyModes();
                playerController.pushGains();
                return Unit.INSTANCE;
            case 2:
                ((Boolean) obj).booleanValue();
                this.f$0.applyModes();
                return Unit.INSTANCE;
            case 3:
                Intrinsics.checkNotNullParameter((List) obj, "it");
                this.f$0.pushGains();
                return Unit.INSTANCE;
            case 4:
                Intrinsics.checkNotNullParameter((List) obj, "it");
                this.f$0.updateMeterTap();
                return Unit.INSTANCE;
            case OffsetKt.Right /* 5 */:
                double doubleValue = ((Double) obj).doubleValue();
                PlayerController playerController2 = this.f$0;
                if (doubleValue >= 1.0d) {
                    playerController2.restorePreampAfterSleep();
                } else {
                    Double d = playerController2.preSleepPreampDB;
                    AppSettings appSettings = playerController2.settings;
                    if (d == null) {
                        playerController2.preSleepPreampDB = Double.valueOf(appSettings.getMasterPreampDB());
                        appSettings.putString("player.preSleepPreampDB", String.valueOf(appSettings.getMasterPreampDB()));
                    }
                    appSettings.setMasterPreampDB(Math.max(-24.0d, Math.min(0.0d, doubleValue <= 0.0d ? -60.0d : Math.log10(Math.max(doubleValue, 0.001d)) * 20)));
                }
                return Unit.INSTANCE;
            case OffsetKt.End /* 6 */:
                this.f$0.handleQueueEnded(((Boolean) obj).booleanValue());
                return Unit.INSTANCE;
            case 7:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                PlayerController playerController3 = this.f$0;
                if (booleanValue) {
                    playerController3.handleQueueEnded(true);
                } else {
                    playerController3.handlePlaybackFinished();
                }
                return Unit.INSTANCE;
            case 8:
                PlayerController playerController4 = this.f$0;
                boolean booleanValue2 = ((Boolean) obj).booleanValue();
                if (playerController4.getPlayingState() != booleanValue2) {
                    playerController4.setPosition(playerController4.filePosition());
                    playerController4.setPlaying(booleanValue2);
                    playerController4.refreshNowPlaying();
                    if (booleanValue2) {
                        boolean z = PlaybackService.isRunning;
                        Context context = playerController4.context;
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (!PlaybackService.isRunning) {
                            try {
                                context.startService(new Intent(context, (Class<?>) PlaybackService.class));
                            } catch (Throwable th) {
                                ResultKt.createFailure(th);
                            }
                        }
                        ParcelableSnapshotMutableState parcelableSnapshotMutableState = AudioSessionManager.currentRouteName$delegate;
                        AudioSessionManager.refreshRoute();
                        ExoPlayerImpl exoPlayerImpl2 = playerController4.engine.player;
                        exoPlayerImpl2.verifyApplicationThread();
                        Format format = exoPlayerImpl2.audioFormat;
                        if (format != null) {
                            int i2 = format.sampleRate;
                            Integer valueOf = i2 > 0 ? Integer.valueOf(i2) : null;
                            if (valueOf != null) {
                                i = valueOf.intValue();
                            }
                        }
                        AudioSessionManager.fileSampleRate$delegate.setDoubleValue(i);
                    } else {
                        playerController4.persistNow();
                    }
                }
                return Unit.INSTANCE;
            case OffsetKt.Start /* 9 */:
                float[] levels = (float[]) obj;
                Intrinsics.checkNotNullParameter(levels, "levels");
                ConnectionPool connectionPool = this.f$0.meters;
                connectionPool.getClass();
                ((ParcelableSnapshotMutableState) connectionPool.delegate).setValue(levels);
                return Unit.INSTANCE;
            case OffsetKt.Left /* 10 */:
                Intrinsics.checkNotNullParameter((List) obj, "it");
                PlaybackEngine playbackEngine = this.f$0.engine;
                playbackEngine.getClass();
                playbackEngine.cancelCrossfade(true);
                if (!playbackEngine.settings.getCrossfadeEnabled()) {
                    try {
                        PlaybackEngine.Tail tail = playbackEngine.tail;
                        if (tail != null && (exoPlayerImpl = tail.player) != null) {
                            exoPlayerImpl.release();
                        }
                    } catch (Throwable th2) {
                        ResultKt.createFailure(th2);
                    }
                    playbackEngine.tail = null;
                }
                return Unit.INSTANCE;
            case 11:
                boolean booleanValue3 = ((Boolean) obj).booleanValue();
                ExoPlayerImpl exoPlayerImpl3 = this.f$0.engine.player;
                exoPlayerImpl3.verifyApplicationThread();
                if (!exoPlayerImpl3.playerReleased) {
                    exoPlayerImpl3.audioBecomingNoisyManager.setEnabled(booleanValue3);
                }
                return Unit.INSTANCE;
            case 12:
                ShuffleMode it2 = (ShuffleMode) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                PlayerController playerController5 = this.f$0;
                playerController5.applyModes();
                Track currentTrack = playerController5.getCurrentTrack();
                String str = currentTrack != null ? currentTrack.id : null;
                QueueModel queueModel = playerController5.model;
                queueModel.getClass();
                boolean isEmpty = queueModel.queue.isEmpty();
                QueueModel$Change$None queueModel$Change$None = QueueModel$Change$None.INSTANCE;
                if (isEmpty) {
                    obj2 = queueModel$Change$None;
                } else {
                    int ordinal = it2.ordinal();
                    if (ordinal == 0) {
                        list = queueModel.unshuffledQueue;
                    } else if (ordinal == 1) {
                        list = queueModel.shuffled(str, queueModel.unshuffledQueue);
                    } else {
                        if (ordinal != 2) {
                            throw new HttpException();
                        }
                        list = queueModel.shuffledByAlbum(str, queueModel.unshuffledQueue);
                    }
                    queueModel.queue = list;
                    queueModel.shuffleHistory = EmptyList.INSTANCE;
                    if (str != null) {
                        int indexOf = list.indexOf(str);
                        if (indexOf >= 0) {
                            queueModel.currentIndex = indexOf;
                        } else {
                            queueModel.queue = CollectionsKt.plus((Collection) Dimension.listOf(str), (Iterable) queueModel.queue);
                            queueModel.currentIndex = 0;
                        }
                    }
                    obj2 = QueueModel$Change$Reordered.INSTANCE;
                }
                if (!obj2.equals(queueModel$Change$None)) {
                    playerController5.queueChanged();
                }
                return Unit.INSTANCE;
            case 13:
                DisposableEffectScope DisposableEffect = (DisposableEffectScope) obj;
                Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
                PlayerController playerController6 = this.f$0;
                playerController6.visualizerViewers = Math.max(0, playerController6.visualizerViewers + 1);
                playerController6.updateMeterTap();
                return new BackHandlerKt$BackHandler$2$1$invoke$$inlined$onDispose$1(13, playerController6);
            case 14:
                PlayerController playerController7 = this.f$0;
                if (playerController7.getPlayingState()) {
                    playerController7.pause();
                } else {
                    playerController7.play();
                }
                Haptics.perform(1);
                return Unit.INSTANCE;
            case OffsetKt.Horizontal /* 15 */:
                double doubleValue2 = ((Double) obj).doubleValue();
                PlayerController playerController8 = this.f$0;
                playerController8.isScrubbing = false;
                playerController8.seek(doubleValue2);
                return Unit.INSTANCE;
            case 16:
                double doubleValue3 = ((Double) obj).doubleValue();
                PlayerController playerController9 = this.f$0;
                playerController9.setPosition(playerController9.getTrackStart() + doubleValue3);
                return Unit.INSTANCE;
            default:
                this.f$0.setPosition(((Double) obj).doubleValue());
                return Unit.INSTANCE;
        }
    }
}
