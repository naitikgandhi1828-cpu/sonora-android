package androidx.media3.session;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.view.Surface;
import androidx.activity.ComponentDialog$$ExternalSyntheticLambda1;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.BundleListRetriever;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda10;
import androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda14;
import androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda15;
import androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda17;
import androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda19;
import androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda22;
import androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda23;
import androidx.media3.session.MediaControllerImplBase;
import androidx.media3.session.MediaNotificationManager;
import coil.memory.RealStrongMemoryCache;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.sonora.player.audio.PlaybackService;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
public final class MediaController implements Player {
    public final Handler applicationHandler;
    public final MediaControllerHolder connectionCallback;
    public boolean connectionNotified;
    public final MediaControllerImplBase impl;
    public final MediaNotificationManager.MediaControllerListener listener;
    public boolean released;
    public final long timeDiffMs;
    public final Timeline.Window window;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v9, types: [androidx.media3.session.IMediaSession] */
    public MediaController(Context context, SessionToken sessionToken, Bundle bundle, MediaNotificationManager.MediaControllerListener mediaControllerListener, Looper looper, MediaControllerHolder mediaControllerHolder) {
        IMediaSession$Stub$Proxy iMediaSession$Stub$Proxy;
        Log.checkNotNull(context, "context must not be null");
        Log.checkNotNull(sessionToken, "token must not be null");
        Log.i("MediaController", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.5.1] [" + Util.DEVICE_DEBUG_INFO + "]");
        this.window = new Timeline.Window();
        this.timeDiffMs = -9223372036854775807L;
        this.listener = mediaControllerListener;
        this.applicationHandler = new Handler(looper);
        this.connectionCallback = mediaControllerHolder;
        sessionToken.impl.getClass();
        MediaControllerImplBase mediaControllerImplBase = new MediaControllerImplBase(context, this, sessionToken, bundle, looper);
        this.impl = mediaControllerImplBase;
        SessionToken sessionToken2 = mediaControllerImplBase.token;
        sessionToken2.impl.getClass();
        IBinder iBinder = sessionToken2.impl.iSession;
        Log.checkStateNotNull(iBinder);
        int i = MediaSessionStub.$r8$clinit;
        IInterface queryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaSession");
        if (queryLocalInterface == null || !(queryLocalInterface instanceof IMediaSession)) {
            IMediaSession$Stub$Proxy iMediaSession$Stub$Proxy2 = new IMediaSession$Stub$Proxy();
            iMediaSession$Stub$Proxy2.mRemote = iBinder;
            iMediaSession$Stub$Proxy = iMediaSession$Stub$Proxy2;
        } else {
            iMediaSession$Stub$Proxy = (IMediaSession) queryLocalInterface;
        }
        int obtainNextSequenceNumber = mediaControllerImplBase.sequencedFutureManager.obtainNextSequenceNumber();
        String packageName = mediaControllerImplBase.context.getPackageName();
        int myPid = Process.myPid();
        MediaController mediaController = mediaControllerImplBase.instance;
        mediaController.getClass();
        try {
            iMediaSession$Stub$Proxy.connect(mediaControllerImplBase.controllerStub, obtainNextSequenceNumber, new ConnectionRequest(1005001300, 7, packageName, myPid, new Bundle(mediaControllerImplBase.connectionHints), 0).toBundle());
        } catch (RemoteException e) {
            Log.w("MCImplBase", "Failed to call connection request.", e);
            Objects.requireNonNull(mediaController);
            mediaController.runOnApplicationLooper(new ComponentDialog$$ExternalSyntheticLambda1(16, mediaController));
        }
    }

    @Override // androidx.media3.common.Player
    public final void addListener(Player.Listener listener) {
        this.impl.listeners.add(listener);
    }

    @Override // androidx.media3.common.Player
    public final void addMediaItems(List list) {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring addMediaItems().");
        } else if (mediaControllerImplBase.isPlayerCommandAvailable(20)) {
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaControllerImplBase$$ExternalSyntheticLambda88(mediaControllerImplBase, list, 1));
            mediaControllerImplBase.addMediaItemsInternal(mediaControllerImplBase.playerInfo.timeline.getWindowCount(), list);
        }
    }

    @Override // androidx.media3.common.Player
    public final boolean canAdvertiseSession() {
        return false;
    }

    @Override // androidx.media3.common.Player
    public final void clearMediaItems() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring clearMediaItems().");
        } else if (mediaControllerImplBase.isPlayerCommandAvailable(20)) {
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaControllerImplBase$$ExternalSyntheticLambda1(mediaControllerImplBase, 4));
            mediaControllerImplBase.removeMediaItemsInternal(0, Integer.MAX_VALUE);
        }
    }

    @Override // androidx.media3.common.Player
    public final void decreaseDeviceVolume() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring decreaseDeviceVolume().");
            return;
        }
        if (mediaControllerImplBase.isPlayerCommandAvailable(26)) {
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaControllerImplBase$$ExternalSyntheticLambda1(mediaControllerImplBase, 14));
            PlayerInfo playerInfo = mediaControllerImplBase.playerInfo;
            int i = playerInfo.deviceVolume - 1;
            if (i >= playerInfo.deviceInfo.minVolume) {
                mediaControllerImplBase.playerInfo = playerInfo.copyWithDeviceVolume(i, playerInfo.deviceMuted);
                MediaControllerImplBase$$ExternalSyntheticLambda0 mediaControllerImplBase$$ExternalSyntheticLambda0 = new MediaControllerImplBase$$ExternalSyntheticLambda0(mediaControllerImplBase, i, 9);
                ListenerSet listenerSet = mediaControllerImplBase.listeners;
                listenerSet.queueEvent(30, mediaControllerImplBase$$ExternalSyntheticLambda0);
                listenerSet.flushEvents();
            }
        }
    }

    @Override // androidx.media3.common.Player
    public final Looper getApplicationLooper() {
        return this.applicationHandler.getLooper();
    }

    @Override // androidx.media3.common.Player
    public final AudioAttributes getAudioAttributes() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        return !mediaControllerImplBase.isConnected() ? AudioAttributes.DEFAULT : mediaControllerImplBase.playerInfo.audioAttributes;
    }

    @Override // androidx.media3.common.Player
    public final Player.Commands getAvailableCommands() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        return !mediaControllerImplBase.isConnected() ? Player.Commands.EMPTY : mediaControllerImplBase.intersectedPlayerCommands;
    }

    @Override // androidx.media3.common.Player
    public final int getBufferedPercentage() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (mediaControllerImplBase.isConnected()) {
            return mediaControllerImplBase.playerInfo.sessionPositionInfo.bufferedPercentage;
        }
        return 0;
    }

    @Override // androidx.media3.common.Player
    public final long getBufferedPosition() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (mediaControllerImplBase.isConnected()) {
            return mediaControllerImplBase.playerInfo.sessionPositionInfo.bufferedPositionMs;
        }
        return 0L;
    }

    @Override // androidx.media3.common.Player
    public final long getContentBufferedPosition() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (mediaControllerImplBase.isConnected()) {
            return mediaControllerImplBase.playerInfo.sessionPositionInfo.contentBufferedPositionMs;
        }
        return 0L;
    }

    @Override // androidx.media3.common.Player
    public final long getContentDuration() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (mediaControllerImplBase.isConnected()) {
            return mediaControllerImplBase.playerInfo.sessionPositionInfo.contentDurationMs;
        }
        return -9223372036854775807L;
    }

    @Override // androidx.media3.common.Player
    public final long getContentPosition() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (mediaControllerImplBase.isConnected()) {
            return mediaControllerImplBase.getContentPosition();
        }
        return 0L;
    }

    @Override // androidx.media3.common.Player
    public final int getCurrentAdGroupIndex() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (mediaControllerImplBase.isConnected()) {
            return mediaControllerImplBase.playerInfo.sessionPositionInfo.positionInfo.adGroupIndex;
        }
        return -1;
    }

    @Override // androidx.media3.common.Player
    public final int getCurrentAdIndexInAdGroup() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (mediaControllerImplBase.isConnected()) {
            return mediaControllerImplBase.playerInfo.sessionPositionInfo.positionInfo.adIndexInAdGroup;
        }
        return -1;
    }

    @Override // androidx.media3.common.Player
    public final CueGroup getCurrentCues() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        return mediaControllerImplBase.isConnected() ? mediaControllerImplBase.playerInfo.cueGroup : CueGroup.EMPTY_TIME_ZERO;
    }

    @Override // androidx.media3.common.Player
    public final long getCurrentLiveOffset() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (mediaControllerImplBase.isConnected()) {
            return mediaControllerImplBase.playerInfo.sessionPositionInfo.currentLiveOffsetMs;
        }
        return -9223372036854775807L;
    }

    @Override // androidx.media3.common.Player
    public final MediaItem getCurrentMediaItem() {
        Timeline currentTimeline = getCurrentTimeline();
        if (currentTimeline.isEmpty()) {
            return null;
        }
        return currentTimeline.getWindow(getCurrentMediaItemIndex(), this.window, 0L).mediaItem;
    }

    @Override // androidx.media3.common.Player
    public final int getCurrentMediaItemIndex() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (mediaControllerImplBase.isConnected()) {
            return MediaControllerImplBase.getCurrentMediaItemIndexInternal(mediaControllerImplBase.playerInfo);
        }
        return -1;
    }

    @Override // androidx.media3.common.Player
    public final int getCurrentPeriodIndex() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (mediaControllerImplBase.isConnected()) {
            return mediaControllerImplBase.playerInfo.sessionPositionInfo.positionInfo.periodIndex;
        }
        return -1;
    }

    @Override // androidx.media3.common.Player
    public final long getCurrentPosition() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (mediaControllerImplBase.isConnected()) {
            return mediaControllerImplBase.getCurrentPosition();
        }
        return 0L;
    }

    @Override // androidx.media3.common.Player
    public final Timeline getCurrentTimeline() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        return mediaControllerImplBase.isConnected() ? mediaControllerImplBase.playerInfo.timeline : Timeline.EMPTY;
    }

    @Override // androidx.media3.common.Player
    public final Tracks getCurrentTracks() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        return mediaControllerImplBase.isConnected() ? mediaControllerImplBase.playerInfo.currentTracks : Tracks.EMPTY;
    }

    @Override // androidx.media3.common.Player
    public final DeviceInfo getDeviceInfo() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        return !mediaControllerImplBase.isConnected() ? DeviceInfo.UNKNOWN : mediaControllerImplBase.playerInfo.deviceInfo;
    }

    @Override // androidx.media3.common.Player
    public final int getDeviceVolume() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (mediaControllerImplBase.isConnected()) {
            return mediaControllerImplBase.playerInfo.deviceVolume;
        }
        return 0;
    }

    @Override // androidx.media3.common.Player
    public final long getDuration() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (mediaControllerImplBase.isConnected()) {
            return mediaControllerImplBase.playerInfo.sessionPositionInfo.durationMs;
        }
        return -9223372036854775807L;
    }

    @Override // androidx.media3.common.Player
    public final long getMaxSeekToPreviousPosition() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (mediaControllerImplBase.isConnected()) {
            return mediaControllerImplBase.playerInfo.maxSeekToPreviousPositionMs;
        }
        return 0L;
    }

    @Override // androidx.media3.common.Player
    public final MediaMetadata getMediaMetadata() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        return mediaControllerImplBase.isConnected() ? mediaControllerImplBase.playerInfo.mediaMetadata : MediaMetadata.EMPTY;
    }

    @Override // androidx.media3.common.Player
    public final boolean getPlayWhenReady() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        return mediaControllerImplBase.isConnected() && mediaControllerImplBase.playerInfo.playWhenReady;
    }

    @Override // androidx.media3.common.Player
    public final PlaybackParameters getPlaybackParameters() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        return mediaControllerImplBase.isConnected() ? mediaControllerImplBase.playerInfo.playbackParameters : PlaybackParameters.DEFAULT;
    }

    @Override // androidx.media3.common.Player
    public final int getPlaybackState() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (mediaControllerImplBase.isConnected()) {
            return mediaControllerImplBase.playerInfo.playbackState;
        }
        return 1;
    }

    @Override // androidx.media3.common.Player
    public final int getPlaybackSuppressionReason() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (mediaControllerImplBase.isConnected()) {
            return mediaControllerImplBase.playerInfo.playbackSuppressionReason;
        }
        return 0;
    }

    @Override // androidx.media3.common.Player
    public final PlaybackException getPlayerError() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (mediaControllerImplBase.isConnected()) {
            return mediaControllerImplBase.playerInfo.playerError;
        }
        return null;
    }

    @Override // androidx.media3.common.Player
    public final MediaMetadata getPlaylistMetadata() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        return mediaControllerImplBase.isConnected() ? mediaControllerImplBase.playerInfo.playlistMetadata : MediaMetadata.EMPTY;
    }

    @Override // androidx.media3.common.Player
    public final int getRepeatMode() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (mediaControllerImplBase.isConnected()) {
            return mediaControllerImplBase.playerInfo.repeatMode;
        }
        return 0;
    }

    @Override // androidx.media3.common.Player
    public final long getSeekBackIncrement() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (mediaControllerImplBase.isConnected()) {
            return mediaControllerImplBase.playerInfo.seekBackIncrementMs;
        }
        return 0L;
    }

    @Override // androidx.media3.common.Player
    public final long getSeekForwardIncrement() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (mediaControllerImplBase.isConnected()) {
            return mediaControllerImplBase.playerInfo.seekForwardIncrementMs;
        }
        return 0L;
    }

    @Override // androidx.media3.common.Player
    public final boolean getShuffleModeEnabled() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        return mediaControllerImplBase.isConnected() && mediaControllerImplBase.playerInfo.shuffleModeEnabled;
    }

    @Override // androidx.media3.common.Player
    public final long getTotalBufferedDuration() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (mediaControllerImplBase.isConnected()) {
            return mediaControllerImplBase.playerInfo.sessionPositionInfo.totalBufferedDurationMs;
        }
        return 0L;
    }

    @Override // androidx.media3.common.Player
    public final TrackSelectionParameters getTrackSelectionParameters() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        return !mediaControllerImplBase.isConnected() ? TrackSelectionParameters.DEFAULT_WITHOUT_CONTEXT : mediaControllerImplBase.playerInfo.trackSelectionParameters;
    }

    @Override // androidx.media3.common.Player
    public final VideoSize getVideoSize() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        return mediaControllerImplBase.isConnected() ? mediaControllerImplBase.playerInfo.videoSize : VideoSize.UNKNOWN;
    }

    @Override // androidx.media3.common.Player
    public final float getVolume() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (mediaControllerImplBase.isConnected()) {
            return mediaControllerImplBase.playerInfo.volume;
        }
        return 1.0f;
    }

    @Override // androidx.media3.common.Player
    public final boolean hasNextMediaItem() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        return mediaControllerImplBase.isConnected() && mediaControllerImplBase.getNextMediaItemIndex() != -1;
    }

    @Override // androidx.media3.common.Player
    public final boolean hasPreviousMediaItem() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        return mediaControllerImplBase.isConnected() && mediaControllerImplBase.getPreviousMediaItemIndex() != -1;
    }

    @Override // androidx.media3.common.Player
    public final void increaseDeviceVolume() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring increaseDeviceVolume().");
            return;
        }
        if (mediaControllerImplBase.isPlayerCommandAvailable(26)) {
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaControllerImplBase$$ExternalSyntheticLambda1(mediaControllerImplBase, 9));
            PlayerInfo playerInfo = mediaControllerImplBase.playerInfo;
            int i = playerInfo.deviceVolume + 1;
            int i2 = playerInfo.deviceInfo.maxVolume;
            if (i2 == 0 || i <= i2) {
                mediaControllerImplBase.playerInfo = playerInfo.copyWithDeviceVolume(i, playerInfo.deviceMuted);
                MediaControllerImplBase$$ExternalSyntheticLambda0 mediaControllerImplBase$$ExternalSyntheticLambda0 = new MediaControllerImplBase$$ExternalSyntheticLambda0(mediaControllerImplBase, i, 3);
                ListenerSet listenerSet = mediaControllerImplBase.listeners;
                listenerSet.queueEvent(30, mediaControllerImplBase$$ExternalSyntheticLambda0);
                listenerSet.flushEvents();
            }
        }
    }

    @Override // androidx.media3.common.Player
    public final boolean isCommandAvailable(int i) {
        return getAvailableCommands().contains(i);
    }

    @Override // androidx.media3.common.Player
    public final boolean isCurrentMediaItemDynamic() {
        verifyApplicationThread$2();
        Timeline currentTimeline = getCurrentTimeline();
        return !currentTimeline.isEmpty() && currentTimeline.getWindow(getCurrentMediaItemIndex(), this.window, 0L).isDynamic;
    }

    @Override // androidx.media3.common.Player
    public final boolean isCurrentMediaItemLive() {
        verifyApplicationThread$2();
        Timeline currentTimeline = getCurrentTimeline();
        return !currentTimeline.isEmpty() && currentTimeline.getWindow(getCurrentMediaItemIndex(), this.window, 0L).isLive();
    }

    @Override // androidx.media3.common.Player
    public final boolean isCurrentMediaItemSeekable() {
        verifyApplicationThread$2();
        Timeline currentTimeline = getCurrentTimeline();
        return !currentTimeline.isEmpty() && currentTimeline.getWindow(getCurrentMediaItemIndex(), this.window, 0L).isSeekable;
    }

    @Override // androidx.media3.common.Player
    public final boolean isDeviceMuted() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (mediaControllerImplBase.isConnected()) {
            return mediaControllerImplBase.playerInfo.deviceMuted;
        }
        return false;
    }

    @Override // androidx.media3.common.Player
    public final boolean isLoading() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        return mediaControllerImplBase.isConnected() && mediaControllerImplBase.playerInfo.isLoading;
    }

    @Override // androidx.media3.common.Player
    public final boolean isPlaying() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        return mediaControllerImplBase.isConnected() && mediaControllerImplBase.playerInfo.isPlaying;
    }

    @Override // androidx.media3.common.Player
    public final boolean isPlayingAd() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        return mediaControllerImplBase.isConnected() && mediaControllerImplBase.playerInfo.sessionPositionInfo.isPlayingAd;
    }

    @Override // androidx.media3.common.Player
    public final void moveMediaItem(int i, int i2) {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring moveMediaItem().");
        } else if (mediaControllerImplBase.isPlayerCommandAvailable(20)) {
            Log.checkArgument(i >= 0 && i2 >= 0);
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaControllerImplBase$$ExternalSyntheticLambda14(mediaControllerImplBase, i, i2, 2));
            mediaControllerImplBase.moveMediaItemsInternal(i, i + 1, i2);
        }
    }

    @Override // androidx.media3.common.Player
    public final void moveMediaItems(final int i, final int i2, final int i3) {
        verifyApplicationThread$2();
        final MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring moveMediaItems().");
        } else if (mediaControllerImplBase.isPlayerCommandAvailable(20)) {
            Log.checkArgument(i >= 0 && i <= i2 && i3 >= 0);
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaControllerImplBase.RemoteSessionTask() { // from class: androidx.media3.session.MediaControllerImplBase$$ExternalSyntheticLambda21
                @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
                public final void run(IMediaSession iMediaSession, int i4) {
                    iMediaSession.moveMediaItems(MediaControllerImplBase.this.controllerStub, i4, i, i2, i3);
                }
            });
            mediaControllerImplBase.moveMediaItemsInternal(i, i2, i3);
        }
    }

    @Override // androidx.media3.common.Player
    public final void pause() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring pause().");
        } else if (mediaControllerImplBase.isPlayerCommandAvailable(1)) {
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaControllerImplBase$$ExternalSyntheticLambda1(mediaControllerImplBase, 8));
            mediaControllerImplBase.setPlayWhenReady(false);
        }
    }

    @Override // androidx.media3.common.Player
    public final void play() {
        android.media.session.MediaController mediaController;
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring play().");
            return;
        }
        if (!mediaControllerImplBase.isPlayerCommandAvailable(1)) {
            Log.w("MCImplBase", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
            return;
        }
        if (Util.SDK_INT >= 31 && (mediaController = mediaControllerImplBase.platformController) != null) {
            mediaController.getTransportControls().sendCustomAction("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST", (Bundle) null);
        }
        mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaControllerImplBase$$ExternalSyntheticLambda1(mediaControllerImplBase, 10));
        mediaControllerImplBase.setPlayWhenReady(true);
    }

    @Override // androidx.media3.common.Player
    public final void prepare() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring prepare().");
            return;
        }
        if (mediaControllerImplBase.isPlayerCommandAvailable(2)) {
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaControllerImplBase$$ExternalSyntheticLambda1(mediaControllerImplBase, 12));
            PlayerInfo playerInfo = mediaControllerImplBase.playerInfo;
            if (playerInfo.playbackState == 1) {
                mediaControllerImplBase.updatePlayerInfo(playerInfo.copyWithPlaybackState(playerInfo.timeline.isEmpty() ? 4 : 2, null), null, null, null, null);
            }
        }
    }

    public final void release() {
        String str;
        verifyApplicationThread$2();
        if (this.released) {
            return;
        }
        StringBuilder sb = new StringBuilder("Release ");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" [AndroidXMedia3/1.5.1] [");
        sb.append(Util.DEVICE_DEBUG_INFO);
        sb.append("] [");
        HashSet hashSet = MediaLibraryInfo.registeredModules;
        synchronized (MediaLibraryInfo.class) {
            str = MediaLibraryInfo.registeredModulesString;
        }
        sb.append(str);
        sb.append("]");
        Log.i("MediaController", sb.toString());
        this.released = true;
        Handler handler = this.applicationHandler;
        handler.removeCallbacksAndMessages(null);
        try {
            this.impl.release();
        } catch (Exception e) {
            Log.d("MediaController", "Exception while releasing impl", e);
        }
        if (!this.connectionNotified) {
            this.connectionNotified = true;
            MediaControllerHolder mediaControllerHolder = this.connectionCallback;
            mediaControllerHolder.getClass();
            mediaControllerHolder.setException(new SecurityException("Session rejected the connection request."));
            return;
        }
        Log.checkState(Looper.myLooper() == handler.getLooper());
        MediaNotificationManager.MediaControllerListener mediaControllerListener = this.listener;
        PlaybackService playbackService = mediaControllerListener.mediaSessionService;
        MediaLibraryService$MediaLibrarySession mediaLibraryService$MediaLibrarySession = mediaControllerListener.session;
        if (playbackService.isSessionAdded(mediaLibraryService$MediaLibrarySession)) {
            playbackService.removeSession(mediaLibraryService$MediaLibrarySession);
        }
        playbackService.onUpdateNotificationInternal(mediaLibraryService$MediaLibrarySession, false);
    }

    @Override // androidx.media3.common.Player
    public final void removeListener(Player.Listener listener) {
        verifyApplicationThread$2();
        this.impl.listeners.remove(listener);
    }

    @Override // androidx.media3.common.Player
    public final void removeMediaItem(int i) {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring removeMediaItem().");
        } else if (mediaControllerImplBase.isPlayerCommandAvailable(20)) {
            Log.checkArgument(i >= 0);
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaControllerImplBase$$ExternalSyntheticLambda0(mediaControllerImplBase, i, 2));
            mediaControllerImplBase.removeMediaItemsInternal(i, i + 1);
        }
    }

    @Override // androidx.media3.common.Player
    public final void removeMediaItems(int i, int i2) {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring removeMediaItems().");
        } else if (mediaControllerImplBase.isPlayerCommandAvailable(20)) {
            Log.checkArgument(i >= 0 && i2 >= i);
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaControllerImplBase$$ExternalSyntheticLambda14(mediaControllerImplBase, i, i2, 0));
            mediaControllerImplBase.removeMediaItemsInternal(i, i2);
        }
    }

    @Override // androidx.media3.common.Player
    public final void replaceMediaItem(int i, MediaItem mediaItem) {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring replaceMediaItem().");
        } else if (mediaControllerImplBase.isPlayerCommandAvailable(20)) {
            Log.checkArgument(i >= 0);
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaNotificationManager$$ExternalSyntheticLambda1(mediaControllerImplBase, i, mediaItem, 3));
            mediaControllerImplBase.replaceMediaItemsInternal(i, i + 1, ImmutableList.of((Object) mediaItem));
        }
    }

    @Override // androidx.media3.common.Player
    public final void replaceMediaItems(int i, int i2, List list) {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring replaceMediaItems().");
        } else if (mediaControllerImplBase.isPlayerCommandAvailable(20)) {
            Log.checkArgument(i >= 0 && i <= i2);
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaSessionStub$$ExternalSyntheticLambda11(mediaControllerImplBase, list, i, i2));
            mediaControllerImplBase.replaceMediaItemsInternal(i, i2, list);
        }
    }

    public final void runOnApplicationLooper(Runnable runnable) {
        Util.postOrRun(this.applicationHandler, runnable);
    }

    @Override // androidx.media3.common.Player
    public final void seekBack() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring seekBack().");
        } else if (mediaControllerImplBase.isPlayerCommandAvailable(11)) {
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaControllerImplBase$$ExternalSyntheticLambda1(mediaControllerImplBase, 6));
            mediaControllerImplBase.seekToInternalByOffset(-mediaControllerImplBase.playerInfo.seekBackIncrementMs);
        }
    }

    @Override // androidx.media3.common.Player
    public final void seekForward() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring seekForward().");
        } else if (mediaControllerImplBase.isPlayerCommandAvailable(12)) {
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaControllerImplBase$$ExternalSyntheticLambda1(mediaControllerImplBase, 1));
            mediaControllerImplBase.seekToInternalByOffset(mediaControllerImplBase.playerInfo.seekForwardIncrementMs);
        }
    }

    @Override // androidx.media3.common.Player
    public final void seekTo(long j) {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring seekTo().");
        } else if (mediaControllerImplBase.isPlayerCommandAvailable(5)) {
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaSessionStub$$ExternalSyntheticLambda60(j, mediaControllerImplBase));
            mediaControllerImplBase.seekToInternal(j, MediaControllerImplBase.getCurrentMediaItemIndexInternal(mediaControllerImplBase.playerInfo));
        }
    }

    @Override // androidx.media3.common.Player
    public final void seekToDefaultPosition() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring seekTo().");
        } else if (mediaControllerImplBase.isPlayerCommandAvailable(4)) {
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaControllerImplBase$$ExternalSyntheticLambda1(mediaControllerImplBase, 2));
            mediaControllerImplBase.seekToInternal(-9223372036854775807L, MediaControllerImplBase.getCurrentMediaItemIndexInternal(mediaControllerImplBase.playerInfo));
        }
    }

    @Override // androidx.media3.common.Player
    public final void seekToNext() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring seekToNext().");
            return;
        }
        if (mediaControllerImplBase.isPlayerCommandAvailable(9)) {
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaControllerImplBase$$ExternalSyntheticLambda1(mediaControllerImplBase, 7));
            Timeline timeline = mediaControllerImplBase.playerInfo.timeline;
            if (timeline.isEmpty() || mediaControllerImplBase.playerInfo.sessionPositionInfo.isPlayingAd) {
                return;
            }
            if (mediaControllerImplBase.getNextMediaItemIndex() != -1) {
                mediaControllerImplBase.seekToInternal(-9223372036854775807L, mediaControllerImplBase.getNextMediaItemIndex());
                return;
            }
            Timeline.Window window = timeline.getWindow(MediaControllerImplBase.getCurrentMediaItemIndexInternal(mediaControllerImplBase.playerInfo), new Timeline.Window(), 0L);
            if (window.isDynamic && window.isLive()) {
                mediaControllerImplBase.seekToInternal(-9223372036854775807L, MediaControllerImplBase.getCurrentMediaItemIndexInternal(mediaControllerImplBase.playerInfo));
            }
        }
    }

    @Override // androidx.media3.common.Player
    public final void seekToNextMediaItem() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring seekToNextMediaItem().");
        } else if (mediaControllerImplBase.isPlayerCommandAvailable(8)) {
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaControllerImplBase$$ExternalSyntheticLambda1(mediaControllerImplBase, 13));
            if (mediaControllerImplBase.getNextMediaItemIndex() != -1) {
                mediaControllerImplBase.seekToInternal(-9223372036854775807L, mediaControllerImplBase.getNextMediaItemIndex());
            }
        }
    }

    @Override // androidx.media3.common.Player
    public final void seekToPrevious() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring seekToPrevious().");
            return;
        }
        if (mediaControllerImplBase.isPlayerCommandAvailable(7)) {
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaControllerImplBase$$ExternalSyntheticLambda1(mediaControllerImplBase, 3));
            Timeline timeline = mediaControllerImplBase.playerInfo.timeline;
            if (timeline.isEmpty() || mediaControllerImplBase.playerInfo.sessionPositionInfo.isPlayingAd) {
                return;
            }
            boolean z = mediaControllerImplBase.getPreviousMediaItemIndex() != -1;
            Timeline.Window window = timeline.getWindow(MediaControllerImplBase.getCurrentMediaItemIndexInternal(mediaControllerImplBase.playerInfo), new Timeline.Window(), 0L);
            if (window.isDynamic && window.isLive()) {
                if (z) {
                    mediaControllerImplBase.seekToInternal(-9223372036854775807L, mediaControllerImplBase.getPreviousMediaItemIndex());
                }
            } else if (!z || mediaControllerImplBase.getCurrentPosition() > mediaControllerImplBase.playerInfo.maxSeekToPreviousPositionMs) {
                mediaControllerImplBase.seekToInternal(0L, MediaControllerImplBase.getCurrentMediaItemIndexInternal(mediaControllerImplBase.playerInfo));
            } else {
                mediaControllerImplBase.seekToInternal(-9223372036854775807L, mediaControllerImplBase.getPreviousMediaItemIndex());
            }
        }
    }

    @Override // androidx.media3.common.Player
    public final void seekToPreviousMediaItem() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring seekToPreviousMediaItem().");
        } else if (mediaControllerImplBase.isPlayerCommandAvailable(6)) {
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaControllerImplBase$$ExternalSyntheticLambda1(mediaControllerImplBase, 0));
            if (mediaControllerImplBase.getPreviousMediaItemIndex() != -1) {
                mediaControllerImplBase.seekToInternal(-9223372036854775807L, mediaControllerImplBase.getPreviousMediaItemIndex());
            }
        }
    }

    @Override // androidx.media3.common.Player
    public final void setAudioAttributes(AudioAttributes audioAttributes, boolean z) {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring setAudioAttributes().");
            return;
        }
        if (mediaControllerImplBase.isPlayerCommandAvailable(35)) {
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaSessionLegacyStub$$ExternalSyntheticLambda20(mediaControllerImplBase, audioAttributes, z));
            if (mediaControllerImplBase.playerInfo.audioAttributes.equals(audioAttributes)) {
                return;
            }
            mediaControllerImplBase.playerInfo = mediaControllerImplBase.playerInfo.copyWithAudioAttributes(audioAttributes);
            ExoPlayerImpl$$ExternalSyntheticLambda22 exoPlayerImpl$$ExternalSyntheticLambda22 = new ExoPlayerImpl$$ExternalSyntheticLambda22(audioAttributes, 1);
            ListenerSet listenerSet = mediaControllerImplBase.listeners;
            listenerSet.queueEvent(20, exoPlayerImpl$$ExternalSyntheticLambda22);
            listenerSet.flushEvents();
        }
    }

    @Override // androidx.media3.common.Player
    public final void setDeviceMuted(boolean z) {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring setDeviceMuted().");
            return;
        }
        if (mediaControllerImplBase.isPlayerCommandAvailable(26)) {
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaControllerImplBase$$ExternalSyntheticLambda20(mediaControllerImplBase, z, 2));
            PlayerInfo playerInfo = mediaControllerImplBase.playerInfo;
            if (playerInfo.deviceMuted != z) {
                mediaControllerImplBase.playerInfo = playerInfo.copyWithDeviceVolume(playerInfo.deviceVolume, z);
                MediaControllerImplBase$$ExternalSyntheticLambda20 mediaControllerImplBase$$ExternalSyntheticLambda20 = new MediaControllerImplBase$$ExternalSyntheticLambda20(mediaControllerImplBase, z, 3);
                ListenerSet listenerSet = mediaControllerImplBase.listeners;
                listenerSet.queueEvent(30, mediaControllerImplBase$$ExternalSyntheticLambda20);
                listenerSet.flushEvents();
            }
        }
    }

    @Override // androidx.media3.common.Player
    public final void setDeviceVolume(int i) {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring setDeviceVolume().");
            return;
        }
        if (mediaControllerImplBase.isPlayerCommandAvailable(25)) {
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaControllerImplBase$$ExternalSyntheticLambda0(mediaControllerImplBase, i, 7));
            PlayerInfo playerInfo = mediaControllerImplBase.playerInfo;
            DeviceInfo deviceInfo = playerInfo.deviceInfo;
            if (playerInfo.deviceVolume == i || deviceInfo.minVolume > i) {
                return;
            }
            int i2 = deviceInfo.maxVolume;
            if (i2 == 0 || i <= i2) {
                mediaControllerImplBase.playerInfo = playerInfo.copyWithDeviceVolume(i, playerInfo.deviceMuted);
                MediaControllerImplBase$$ExternalSyntheticLambda0 mediaControllerImplBase$$ExternalSyntheticLambda0 = new MediaControllerImplBase$$ExternalSyntheticLambda0(mediaControllerImplBase, i, 8);
                ListenerSet listenerSet = mediaControllerImplBase.listeners;
                listenerSet.queueEvent(30, mediaControllerImplBase$$ExternalSyntheticLambda0);
                listenerSet.flushEvents();
            }
        }
    }

    @Override // androidx.media3.common.Player
    public final void setMediaItem(final MediaItem mediaItem, final long j) {
        verifyApplicationThread$2();
        Log.checkNotNull(mediaItem, "mediaItems must not be null");
        final MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring setMediaItem().");
        } else if (mediaControllerImplBase.isPlayerCommandAvailable(31)) {
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaControllerImplBase.RemoteSessionTask() { // from class: androidx.media3.session.MediaControllerImplBase$$ExternalSyntheticLambda57
                @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
                public final void run(IMediaSession iMediaSession, int i) {
                    MediaControllerImplBase mediaControllerImplBase2 = MediaControllerImplBase.this;
                    mediaControllerImplBase2.getClass();
                    iMediaSession.setMediaItemWithStartPosition(mediaControllerImplBase2.controllerStub, i, mediaItem.toBundle(true), j);
                }
            });
            mediaControllerImplBase.setMediaItemsInternal(Collections.singletonList(mediaItem), -1, j, false);
        }
    }

    @Override // androidx.media3.common.Player
    public final void setMediaItems(List list) {
        verifyApplicationThread$2();
        Log.checkNotNull(list, "mediaItems must not be null");
        for (int i = 0; i < list.size(); i++) {
            Log.checkArgument("items must not contain null, index=" + i, list.get(i) != null);
        }
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring setMediaItems().");
        } else if (mediaControllerImplBase.isPlayerCommandAvailable(20)) {
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaControllerImplBase$$ExternalSyntheticLambda88(mediaControllerImplBase, list, 0));
            mediaControllerImplBase.setMediaItemsInternal(list, -1, -9223372036854775807L, true);
        }
    }

    @Override // androidx.media3.common.Player
    public final void setPlayWhenReady(boolean z) {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (mediaControllerImplBase.isConnected()) {
            if (mediaControllerImplBase.isPlayerCommandAvailable(1)) {
                mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaControllerImplBase$$ExternalSyntheticLambda20(mediaControllerImplBase, z, 4));
                mediaControllerImplBase.setPlayWhenReady(z);
            } else if (z) {
                Log.w("MCImplBase", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
            }
        }
    }

    @Override // androidx.media3.common.Player
    public final void setPlaybackParameters(PlaybackParameters playbackParameters) {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring setPlaybackParameters().");
            return;
        }
        if (mediaControllerImplBase.isPlayerCommandAvailable(13)) {
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaSessionStub$$ExternalSyntheticLambda1(mediaControllerImplBase, 11, playbackParameters));
            if (mediaControllerImplBase.playerInfo.playbackParameters.equals(playbackParameters)) {
                return;
            }
            mediaControllerImplBase.playerInfo = mediaControllerImplBase.playerInfo.copyWithPlaybackParameters(playbackParameters);
            MediaSessionStub$$ExternalSyntheticLambda29 mediaSessionStub$$ExternalSyntheticLambda29 = new MediaSessionStub$$ExternalSyntheticLambda29(playbackParameters, 2);
            ListenerSet listenerSet = mediaControllerImplBase.listeners;
            listenerSet.queueEvent(12, mediaSessionStub$$ExternalSyntheticLambda29);
            listenerSet.flushEvents();
        }
    }

    @Override // androidx.media3.common.Player
    public final void setPlaybackSpeed(float f) {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring setPlaybackSpeed().");
            return;
        }
        if (mediaControllerImplBase.isPlayerCommandAvailable(13)) {
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaSessionLegacyStub$$ExternalSyntheticLambda8(mediaControllerImplBase, f, 1));
            PlaybackParameters playbackParameters = mediaControllerImplBase.playerInfo.playbackParameters;
            if (playbackParameters.speed != f) {
                PlaybackParameters playbackParameters2 = new PlaybackParameters(f, playbackParameters.pitch);
                mediaControllerImplBase.playerInfo = mediaControllerImplBase.playerInfo.copyWithPlaybackParameters(playbackParameters2);
                MediaSessionStub$$ExternalSyntheticLambda29 mediaSessionStub$$ExternalSyntheticLambda29 = new MediaSessionStub$$ExternalSyntheticLambda29(playbackParameters2, 1);
                ListenerSet listenerSet = mediaControllerImplBase.listeners;
                listenerSet.queueEvent(12, mediaSessionStub$$ExternalSyntheticLambda29);
                listenerSet.flushEvents();
            }
        }
    }

    @Override // androidx.media3.common.Player
    public final void setPlaylistMetadata(MediaMetadata mediaMetadata) {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring setPlaylistMetadata().");
            return;
        }
        if (mediaControllerImplBase.isPlayerCommandAvailable(19)) {
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaSessionStub$$ExternalSyntheticLambda1(mediaControllerImplBase, 7, mediaMetadata));
            if (mediaControllerImplBase.playerInfo.playlistMetadata.equals(mediaMetadata)) {
                return;
            }
            mediaControllerImplBase.playerInfo = mediaControllerImplBase.playerInfo.copyWithPlaylistMetadata(mediaMetadata);
            ExoPlayerImpl$$ExternalSyntheticLambda10 exoPlayerImpl$$ExternalSyntheticLambda10 = new ExoPlayerImpl$$ExternalSyntheticLambda10(mediaMetadata, 1);
            ListenerSet listenerSet = mediaControllerImplBase.listeners;
            listenerSet.queueEvent(15, exoPlayerImpl$$ExternalSyntheticLambda10);
            listenerSet.flushEvents();
        }
    }

    @Override // androidx.media3.common.Player
    public final void setRepeatMode(int i) {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring setRepeatMode().");
            return;
        }
        if (mediaControllerImplBase.isPlayerCommandAvailable(15)) {
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaControllerImplBase$$ExternalSyntheticLambda0(mediaControllerImplBase, i, 6));
            PlayerInfo playerInfo = mediaControllerImplBase.playerInfo;
            if (playerInfo.repeatMode != i) {
                mediaControllerImplBase.playerInfo = playerInfo.copyWithRepeatMode(i);
                ExoPlayerImpl$$ExternalSyntheticLambda17 exoPlayerImpl$$ExternalSyntheticLambda17 = new ExoPlayerImpl$$ExternalSyntheticLambda17(i, 2);
                ListenerSet listenerSet = mediaControllerImplBase.listeners;
                listenerSet.queueEvent(8, exoPlayerImpl$$ExternalSyntheticLambda17);
                listenerSet.flushEvents();
            }
        }
    }

    @Override // androidx.media3.common.Player
    public final void setShuffleModeEnabled(boolean z) {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring setShuffleMode().");
            return;
        }
        if (mediaControllerImplBase.isPlayerCommandAvailable(14)) {
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaControllerImplBase$$ExternalSyntheticLambda20(mediaControllerImplBase, z, 1));
            PlayerInfo playerInfo = mediaControllerImplBase.playerInfo;
            if (playerInfo.shuffleModeEnabled != z) {
                mediaControllerImplBase.playerInfo = playerInfo.copyWithShuffleModeEnabled(z);
                ExoPlayerImpl$$ExternalSyntheticLambda19 exoPlayerImpl$$ExternalSyntheticLambda19 = new ExoPlayerImpl$$ExternalSyntheticLambda19(2, z);
                ListenerSet listenerSet = mediaControllerImplBase.listeners;
                listenerSet.queueEvent(9, exoPlayerImpl$$ExternalSyntheticLambda19);
                listenerSet.flushEvents();
            }
        }
    }

    @Override // androidx.media3.common.Player
    public final void setTrackSelectionParameters(TrackSelectionParameters trackSelectionParameters) {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring setTrackSelectionParameters().");
        }
        if (mediaControllerImplBase.isPlayerCommandAvailable(29)) {
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaSessionStub$$ExternalSyntheticLambda1(mediaControllerImplBase, 9, trackSelectionParameters));
            PlayerInfo playerInfo = mediaControllerImplBase.playerInfo;
            if (trackSelectionParameters != playerInfo.trackSelectionParameters) {
                mediaControllerImplBase.playerInfo = playerInfo.copyWithTrackSelectionParameters(trackSelectionParameters);
                ExoPlayerImpl$$ExternalSyntheticLambda23 exoPlayerImpl$$ExternalSyntheticLambda23 = new ExoPlayerImpl$$ExternalSyntheticLambda23(trackSelectionParameters, 1);
                ListenerSet listenerSet = mediaControllerImplBase.listeners;
                listenerSet.queueEvent(19, exoPlayerImpl$$ExternalSyntheticLambda23);
                listenerSet.flushEvents();
            }
        }
    }

    @Override // androidx.media3.common.Player
    public final void setVideoSurface(Surface surface) {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring setVideoSurface().");
            return;
        }
        if (mediaControllerImplBase.isPlayerCommandAvailable(27)) {
            if (mediaControllerImplBase.videoSurface != null) {
                mediaControllerImplBase.videoSurface = null;
            }
            mediaControllerImplBase.videoSurface = surface;
            MediaSessionStub$$ExternalSyntheticLambda1 mediaSessionStub$$ExternalSyntheticLambda1 = new MediaSessionStub$$ExternalSyntheticLambda1(mediaControllerImplBase, 8, surface);
            RealStrongMemoryCache realStrongMemoryCache = mediaControllerImplBase.flushCommandQueueHandler;
            if (((MediaControllerImplBase) realStrongMemoryCache.cache).iSession != null) {
                Handler handler = (Handler) realStrongMemoryCache.weakMemoryCache;
                if (!handler.hasMessages(1)) {
                    handler.sendEmptyMessage(1);
                }
            }
            ListenableFuture dispatchRemoteSessionTask = mediaControllerImplBase.dispatchRemoteSessionTask(mediaControllerImplBase.iSession, mediaSessionStub$$ExternalSyntheticLambda1, true);
            try {
                LegacyConversions.getFutureResult(dispatchRemoteSessionTask);
            } catch (ExecutionException e) {
                throw new IllegalStateException(e);
            } catch (TimeoutException e2) {
                if (dispatchRemoteSessionTask instanceof SequencedFutureManager$SequencedFuture) {
                    int i = ((SequencedFutureManager$SequencedFuture) dispatchRemoteSessionTask).sequenceNumber;
                    mediaControllerImplBase.pendingMaskingSequencedFutureNumbers.remove(Integer.valueOf(i));
                    mediaControllerImplBase.sequencedFutureManager.setFutureResult(i, new SessionResult(-1));
                }
                Log.w("MCImplBase", "Synchronous command takes too long on the session side.", e2);
            }
            int i2 = surface == null ? 0 : -1;
            Size size = mediaControllerImplBase.surfaceSize;
            if (size.width == i2 && size.height == i2) {
                return;
            }
            mediaControllerImplBase.surfaceSize = new Size(i2, i2);
            mediaControllerImplBase.listeners.sendEvent(24, new ExoPlayerImpl$$ExternalSyntheticLambda15(i2, i2, 1));
        }
    }

    @Override // androidx.media3.common.Player
    public final void setVolume(float f) {
        verifyApplicationThread$2();
        Log.checkArgument("volume must be between 0 and 1", f >= 0.0f && f <= 1.0f);
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring setVolume().");
            return;
        }
        if (mediaControllerImplBase.isPlayerCommandAvailable(24)) {
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaSessionLegacyStub$$ExternalSyntheticLambda8(mediaControllerImplBase, f, 2));
            PlayerInfo playerInfo = mediaControllerImplBase.playerInfo;
            if (playerInfo.volume != f) {
                mediaControllerImplBase.playerInfo = playerInfo.copyWithVolume(f);
                ExoPlayerImpl$$ExternalSyntheticLambda14 exoPlayerImpl$$ExternalSyntheticLambda14 = new ExoPlayerImpl$$ExternalSyntheticLambda14(f, 1);
                ListenerSet listenerSet = mediaControllerImplBase.listeners;
                listenerSet.queueEvent(22, exoPlayerImpl$$ExternalSyntheticLambda14);
                listenerSet.flushEvents();
            }
        }
    }

    @Override // androidx.media3.common.Player
    public final void stop() {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring stop().");
            return;
        }
        if (mediaControllerImplBase.isPlayerCommandAvailable(3)) {
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaControllerImplBase$$ExternalSyntheticLambda1(mediaControllerImplBase, 11));
            PlayerInfo playerInfo = mediaControllerImplBase.playerInfo;
            SessionPositionInfo sessionPositionInfo = mediaControllerImplBase.playerInfo.sessionPositionInfo;
            Player.PositionInfo positionInfo = sessionPositionInfo.positionInfo;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            SessionPositionInfo sessionPositionInfo2 = mediaControllerImplBase.playerInfo.sessionPositionInfo;
            long j = sessionPositionInfo2.durationMs;
            long j2 = sessionPositionInfo2.positionInfo.positionMs;
            int calculateBufferedPercentage = MediaUtils.calculateBufferedPercentage(j2, j);
            SessionPositionInfo sessionPositionInfo3 = mediaControllerImplBase.playerInfo.sessionPositionInfo;
            PlayerInfo copyWithSessionPositionInfo = playerInfo.copyWithSessionPositionInfo(new SessionPositionInfo(positionInfo, sessionPositionInfo.isPlayingAd, elapsedRealtime, j, j2, calculateBufferedPercentage, 0L, sessionPositionInfo3.currentLiveOffsetMs, sessionPositionInfo3.contentDurationMs, sessionPositionInfo3.positionInfo.positionMs));
            mediaControllerImplBase.playerInfo = copyWithSessionPositionInfo;
            if (copyWithSessionPositionInfo.playbackState != 1) {
                mediaControllerImplBase.playerInfo = copyWithSessionPositionInfo.copyWithPlaybackState(1, copyWithSessionPositionInfo.playerError);
                DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0 defaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0 = new DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0(20);
                ListenerSet listenerSet = mediaControllerImplBase.listeners;
                listenerSet.queueEvent(4, defaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0);
                listenerSet.flushEvents();
            }
        }
    }

    public final void verifyApplicationThread$2() {
        Log.checkState("MediaController method is called from a wrong thread. See javadoc of MediaController for details.", Looper.myLooper() == this.applicationHandler.getLooper());
    }

    @Override // androidx.media3.common.Player
    public final void addMediaItems(int i, List list) {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring addMediaItems().");
        } else if (mediaControllerImplBase.isPlayerCommandAvailable(20)) {
            Log.checkArgument(i >= 0);
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaNotificationManager$$ExternalSyntheticLambda1(mediaControllerImplBase, i, list, 2));
            mediaControllerImplBase.addMediaItemsInternal(i, list);
        }
    }

    @Override // androidx.media3.common.Player
    public final void seekTo(long j, int i) {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring seekTo().");
        } else if (mediaControllerImplBase.isPlayerCommandAvailable(10)) {
            Log.checkArgument(i >= 0);
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaSessionStub$$ExternalSyntheticLambda18(i, j, mediaControllerImplBase));
            mediaControllerImplBase.seekToInternal(j, i);
        }
    }

    @Override // androidx.media3.common.Player
    public final void seekToDefaultPosition(int i) {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring seekTo().");
        } else if (mediaControllerImplBase.isPlayerCommandAvailable(10)) {
            Log.checkArgument(i >= 0);
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaControllerImplBase$$ExternalSyntheticLambda0(mediaControllerImplBase, i, 0));
            mediaControllerImplBase.seekToInternal(-9223372036854775807L, i);
        }
    }

    @Override // androidx.media3.common.Player
    public final void setMediaItem(MediaItem mediaItem) {
        verifyApplicationThread$2();
        Log.checkNotNull(mediaItem, "mediaItems must not be null");
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring setMediaItems().");
        } else if (mediaControllerImplBase.isPlayerCommandAvailable(31)) {
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaSessionStub$$ExternalSyntheticLambda1(mediaControllerImplBase, 12, mediaItem));
            mediaControllerImplBase.setMediaItemsInternal(Collections.singletonList(mediaItem), -1, -9223372036854775807L, true);
        }
    }

    @Override // androidx.media3.common.Player
    public final void setDeviceMuted(final int i, final boolean z) {
        verifyApplicationThread$2();
        final MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring setDeviceMuted().");
            return;
        }
        if (mediaControllerImplBase.isPlayerCommandAvailable(34)) {
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaControllerImplBase.RemoteSessionTask() { // from class: androidx.media3.session.MediaControllerImplBase$$ExternalSyntheticLambda19
                @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
                public final void run(IMediaSession iMediaSession, int i2) {
                    iMediaSession.setDeviceMutedWithFlags(MediaControllerImplBase.this.controllerStub, i2, z, i);
                }
            });
            PlayerInfo playerInfo = mediaControllerImplBase.playerInfo;
            if (playerInfo.deviceMuted != z) {
                mediaControllerImplBase.playerInfo = playerInfo.copyWithDeviceVolume(playerInfo.deviceVolume, z);
                MediaControllerImplBase$$ExternalSyntheticLambda20 mediaControllerImplBase$$ExternalSyntheticLambda20 = new MediaControllerImplBase$$ExternalSyntheticLambda20(mediaControllerImplBase, z, 0);
                ListenerSet listenerSet = mediaControllerImplBase.listeners;
                listenerSet.queueEvent(30, mediaControllerImplBase$$ExternalSyntheticLambda20);
                listenerSet.flushEvents();
            }
        }
    }

    @Override // androidx.media3.common.Player
    public final void setMediaItems(final List list, final int i, final long j) {
        verifyApplicationThread$2();
        Log.checkNotNull(list, "mediaItems must not be null");
        for (int i2 = 0; i2 < list.size(); i2++) {
            Log.checkArgument("items must not contain null, index=" + i2, list.get(i2) != null);
        }
        final MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring setMediaItems().");
        } else if (mediaControllerImplBase.isPlayerCommandAvailable(20)) {
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaControllerImplBase.RemoteSessionTask() { // from class: androidx.media3.session.MediaControllerImplBase$$ExternalSyntheticLambda58
                @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
                public final void run(IMediaSession iMediaSession, int i3) {
                    MediaControllerImplBase mediaControllerImplBase2 = MediaControllerImplBase.this;
                    mediaControllerImplBase2.getClass();
                    ImmutableList.Builder builder = ImmutableList.builder();
                    int i4 = 0;
                    while (true) {
                        List list2 = list;
                        if (i4 >= list2.size()) {
                            iMediaSession.setMediaItemsWithStartIndex(mediaControllerImplBase2.controllerStub, i3, new BundleListRetriever(builder.build()), i, j);
                            return;
                        }
                        builder.add(((MediaItem) list2.get(i4)).toBundle(true));
                        i4++;
                    }
                }
            });
            mediaControllerImplBase.setMediaItemsInternal(list, i, j, false);
        }
    }

    @Override // androidx.media3.common.Player
    public final void decreaseDeviceVolume(int i) {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring decreaseDeviceVolume().");
            return;
        }
        if (mediaControllerImplBase.isPlayerCommandAvailable(34)) {
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaControllerImplBase$$ExternalSyntheticLambda0(mediaControllerImplBase, i, 10));
            PlayerInfo playerInfo = mediaControllerImplBase.playerInfo;
            int i2 = playerInfo.deviceVolume - 1;
            if (i2 >= playerInfo.deviceInfo.minVolume) {
                mediaControllerImplBase.playerInfo = playerInfo.copyWithDeviceVolume(i2, playerInfo.deviceMuted);
                MediaControllerImplBase$$ExternalSyntheticLambda0 mediaControllerImplBase$$ExternalSyntheticLambda0 = new MediaControllerImplBase$$ExternalSyntheticLambda0(mediaControllerImplBase, i2, 11);
                ListenerSet listenerSet = mediaControllerImplBase.listeners;
                listenerSet.queueEvent(30, mediaControllerImplBase$$ExternalSyntheticLambda0);
                listenerSet.flushEvents();
            }
        }
    }

    @Override // androidx.media3.common.Player
    public final void increaseDeviceVolume(int i) {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring increaseDeviceVolume().");
            return;
        }
        if (mediaControllerImplBase.isPlayerCommandAvailable(34)) {
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaControllerImplBase$$ExternalSyntheticLambda0(mediaControllerImplBase, i, 4));
            PlayerInfo playerInfo = mediaControllerImplBase.playerInfo;
            int i2 = playerInfo.deviceVolume + 1;
            int i3 = playerInfo.deviceInfo.maxVolume;
            if (i3 == 0 || i2 <= i3) {
                mediaControllerImplBase.playerInfo = playerInfo.copyWithDeviceVolume(i2, playerInfo.deviceMuted);
                MediaControllerImplBase$$ExternalSyntheticLambda0 mediaControllerImplBase$$ExternalSyntheticLambda0 = new MediaControllerImplBase$$ExternalSyntheticLambda0(mediaControllerImplBase, i2, 5);
                ListenerSet listenerSet = mediaControllerImplBase.listeners;
                listenerSet.queueEvent(30, mediaControllerImplBase$$ExternalSyntheticLambda0);
                listenerSet.flushEvents();
            }
        }
    }

    @Override // androidx.media3.common.Player
    public final void setDeviceVolume(int i, int i2) {
        verifyApplicationThread$2();
        MediaControllerImplBase mediaControllerImplBase = this.impl;
        if (!mediaControllerImplBase.isConnected()) {
            Log.w("MediaController", "The controller is not connected. Ignoring setDeviceVolume().");
            return;
        }
        if (mediaControllerImplBase.isPlayerCommandAvailable(33)) {
            mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommand(new MediaControllerImplBase$$ExternalSyntheticLambda14(mediaControllerImplBase, i, i2, 1));
            PlayerInfo playerInfo = mediaControllerImplBase.playerInfo;
            DeviceInfo deviceInfo = playerInfo.deviceInfo;
            if (playerInfo.deviceVolume == i || deviceInfo.minVolume > i) {
                return;
            }
            int i3 = deviceInfo.maxVolume;
            if (i3 == 0 || i <= i3) {
                mediaControllerImplBase.playerInfo = playerInfo.copyWithDeviceVolume(i, playerInfo.deviceMuted);
                MediaControllerImplBase$$ExternalSyntheticLambda0 mediaControllerImplBase$$ExternalSyntheticLambda0 = new MediaControllerImplBase$$ExternalSyntheticLambda0(mediaControllerImplBase, i, 1);
                ListenerSet listenerSet = mediaControllerImplBase.listeners;
                listenerSet.queueEvent(30, mediaControllerImplBase$$ExternalSyntheticLambda0);
                listenerSet.flushEvents();
            }
        }
    }
}
