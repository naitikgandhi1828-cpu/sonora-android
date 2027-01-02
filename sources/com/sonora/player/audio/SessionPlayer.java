package com.sonora.player.audio;

import android.os.SystemClock;
import androidx.media3.common.BasePlayer;
import androidx.media3.common.MediaItem;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.ExoPlayerImpl;
import coil.size.Dimension;
import coil.util.Collections;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.settings.RepeatMode;
import com.sonora.player.settings.ShuffleMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SessionPlayer extends BasePlayer {
    public final PlayerController controller;
    public final AppSettings settings;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionPlayer(ExoPlayer player, PlayerController controller, AppSettings settings) {
        super(3, player);
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(settings, "settings");
        this.controller = controller;
        this.settings = settings;
    }

    public static ArrayList ids(List list) {
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((MediaItem) it.next()).mediaId);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((String) next).length() > 0) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void addMediaItems(List mediaItems) {
        Intrinsics.checkNotNullParameter(mediaItems, "mediaItems");
        this.controller.enqueue(ids(mediaItems), false);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void clearMediaItems() {
        PlayerController playerController = this.controller;
        playerController.stop();
        EmptyList emptyList = EmptyList.INSTANCE;
        QueueModel queueModel = playerController.model;
        queueModel.queue = emptyList;
        queueModel.unshuffledQueue = emptyList;
        queueModel.queueSourceName = "";
        queueModel.currentIndex = -1;
        playerController.publishQueue();
    }

    @Override // androidx.media3.common.Player
    public final long getMaxSeekToPreviousPosition() {
        return (long) (this.settings.getRewindOnPrevSeconds() * 1000);
    }

    @Override // androidx.media3.common.Player
    public final long getSeekBackIncrement() {
        return (long) (this.settings.getSeekStepSeconds() * 1000);
    }

    @Override // androidx.media3.common.Player
    public final long getSeekForwardIncrement() {
        return (long) (this.settings.getSeekStepSeconds() * 1000);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void moveMediaItem(int i, int i2) {
        this.controller.moveInQueue(i, i2);
    }

    @Override // androidx.media3.common.Player
    public final void moveMediaItems(int i, int i2, int i3) {
        int i4 = i2 - i;
        if (i4 <= 0) {
            return;
        }
        if (i3 > i) {
            i3 += i4;
        }
        this.controller.moveInQueue(i3, CollectionsKt.toList(Collections.until(i, i2)));
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void pause() {
        this.controller.pause();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void play() {
        this.controller.play();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void removeMediaItem(int i) {
        PlayerController playerController = this.controller;
        playerController.getClass();
        playerController.removeFromQueue(Dimension.listOf(Integer.valueOf(i)));
    }

    @Override // androidx.media3.common.Player
    public final void removeMediaItems(int i, int i2) {
        this.controller.removeFromQueue(CollectionsKt.toList(Collections.until(i, i2)));
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void replaceMediaItem(int i, MediaItem mediaItem) {
        Intrinsics.checkNotNullParameter(mediaItem, "mediaItem");
    }

    @Override // androidx.media3.common.Player
    public final void replaceMediaItems(int i, int i2, List mediaItems) {
        Intrinsics.checkNotNullParameter(mediaItems, "mediaItems");
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void seekBack() {
        PlayerController playerController = this.controller;
        double d = -playerController.settings.getSeekStepSeconds();
        if (playerController.getCurrentTrack() == null) {
            return;
        }
        playerController.seek(playerController.filePosition() + d);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void seekForward() {
        PlayerController playerController = this.controller;
        double seekStepSeconds = playerController.settings.getSeekStepSeconds();
        if (playerController.getCurrentTrack() == null) {
            return;
        }
        playerController.seek(playerController.filePosition() + seekStepSeconds);
    }

    public final void seekInTrack(long j) {
        double d = j == -9223372036854775807L ? 0.0d : j / 1000.0d;
        PlayerController playerController = this.controller;
        playerController.seek(playerController.getTrackStart() + d);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void seekTo(long j) {
        seekInTrack(j);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void seekToDefaultPosition() {
        seekInTrack(0L);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void seekToNext() {
        this.controller.next();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void seekToNextMediaItem() {
        this.controller.next();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void seekToPrevious() {
        this.controller.previous(true);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void seekToPreviousMediaItem() {
        this.controller.previous(true);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void setMediaItem(MediaItem mediaItem, long j) {
        Intrinsics.checkNotNullParameter(mediaItem, "mediaItem");
        startQueue(Dimension.listOf(mediaItem), 0, j);
    }

    @Override // androidx.media3.common.Player
    public final void setMediaItems(List mediaItems) {
        Intrinsics.checkNotNullParameter(mediaItems, "mediaItems");
        startQueue(mediaItems, 0, -9223372036854775807L);
    }

    @Override // androidx.media3.common.Player
    public final void setPlayWhenReady(boolean z) {
        PlayerController playerController = this.controller;
        if (z) {
            playerController.play();
        } else {
            playerController.pause();
        }
    }

    @Override // androidx.media3.common.Player
    public final void setPlaybackParameters(PlaybackParameters playbackParameters) {
        setPlaybackSpeed(playbackParameters.speed);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void setPlaybackSpeed(float f) {
        if (Float.isInfinite(f) || Float.isNaN(f) || f <= 0.0f) {
            return;
        }
        this.settings.setPlaybackRate(Collections.coerceIn(f, 0.25d, 4.0d));
    }

    @Override // androidx.media3.common.Player
    public final void setRepeatMode(int i) {
        this.settings.setRepeatMode(i != 1 ? i != 2 ? RepeatMode.off : RepeatMode.all : RepeatMode.one);
    }

    @Override // androidx.media3.common.Player
    public final void setShuffleModeEnabled(boolean z) {
        this.settings.setShuffleMode(z ? ShuffleMode.tracks : ShuffleMode.off);
    }

    @Override // androidx.media3.common.Player
    public final void setVolume(float f) {
    }

    public final void startQueue(List list, int i, long j) {
        ArrayList ids = ids(list);
        if (ids.isEmpty()) {
            return;
        }
        PlayerController playerController = this.controller;
        String str = playerController.pendingQueueSourceName;
        if (str == null) {
            str = "";
        }
        playerController.pendingQueueSourceName = null;
        if (i == -1) {
            i = 0;
        }
        long j2 = playerController.resumeRequestedAt;
        playerController.resumeRequestedAt = 0L;
        if (j2 == 0 || SystemClock.elapsedRealtime() - j2 >= 2000 || !ids.equals(playerController.getQueue())) {
            playerController.play(i, str, ids);
        } else {
            if (i < 0 || i >= ids.size() || (i == playerController.currentIndex$delegate.getIntValue() && playerController.getCurrentTrack() != null)) {
                playerController.play();
                return;
            }
            playerController.jump(i);
        }
        if (j == -9223372036854775807L || j <= 0) {
            return;
        }
        seekInTrack(j);
    }

    @Override // androidx.media3.common.Player
    public final void stop() {
        PlayerController playerController = this.controller;
        playerController.setPosition(playerController.filePosition());
        PlaybackEngine playbackEngine = playerController.engine;
        playbackEngine.getClass();
        playbackEngine.cancelCrossfade(true);
        playbackEngine.fade = null;
        playbackEngine.pausePending = false;
        ExoPlayerImpl exoPlayerImpl = playbackEngine.player;
        exoPlayerImpl.pause();
        exoPlayerImpl.stop();
        playbackEngine.publishPlayState();
        playerController.setPlaying(false);
        playerController.persistNow();
    }

    @Override // androidx.media3.common.Player
    public final void addMediaItems(int i, List mediaItems) {
        Intrinsics.checkNotNullParameter(mediaItems, "mediaItems");
        ArrayList ids = ids(mediaItems);
        PlayerController playerController = this.controller;
        playerController.enqueue(ids, i == playerController.currentIndex$delegate.getIntValue() + 1);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void seekTo(long j, int i) {
        int currentMediaItemIndex = ((Player) this.window).getCurrentMediaItemIndex();
        PlayerController playerController = this.controller;
        if (i == currentMediaItemIndex && playerController.getCurrentTrack() != null) {
            seekInTrack(j);
            return;
        }
        playerController.jump(i);
        if (j == -9223372036854775807L || j <= 0) {
            return;
        }
        seekInTrack(j);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void seekToDefaultPosition(int i) {
        seekTo(-9223372036854775807L, i);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void setMediaItem(MediaItem mediaItem) {
        Intrinsics.checkNotNullParameter(mediaItem, "mediaItem");
        startQueue(Dimension.listOf(mediaItem), 0, -9223372036854775807L);
    }

    @Override // androidx.media3.common.Player
    public final void setMediaItems(List mediaItems, int i, long j) {
        Intrinsics.checkNotNullParameter(mediaItems, "mediaItems");
        startQueue(mediaItems, i, j);
    }
}
